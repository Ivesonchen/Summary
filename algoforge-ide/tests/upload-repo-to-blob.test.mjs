import assert from 'node:assert/strict';
import { mkdtemp, rm, writeFile } from 'node:fs/promises';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import test from 'node:test';
import { BlobServiceClient } from '@azure/storage-blob';
import { createStudyStore } from '../server/studyStore.mjs';

test('uploading lessons prunes stale code but preserves study progress', async (t) => {
  const root = await mkdtemp(join(tmpdir(), 'argo-upload-'));
  t.after(() => rm(root, { recursive: true }));
  await writeFile(join(root, 'solution.md'), 'Updated lesson');
  process.env.LOCAL_REPO_ROOT = root;
  process.env.FILE_SOURCE = 'blob';
  process.env.AZURE_STORAGE_CONNECTION_STRING = 'UseDevelopmentStorage=true';

  const blobs = new Map([['old.java', Buffer.from('Outdated solution')]]);
  const container = {
    async createIfNotExists() {},
    getBlockBlobClient: (name) => ({ uploadData: async (data) => blobs.set(name, data) }),
    getBlobClient: (name) => ({ downloadToBuffer: async () => blobs.get(name) }),
    async *listBlobsFlat() {
      for (const name of blobs.keys()) yield { name };
    },
    deleteBlob: async (name) => blobs.delete(name),
  };
  t.mock.method(BlobServiceClient, 'fromConnectionString', () => ({ getContainerClient: () => container }));
  const study = await createStudyStore();
  const entries = [{ path: 'Categories/Array/2 Sum', reviewCount: 2 }];
  await study.set(entries);

  await import('../scripts/upload-repo-to-blob.mjs');
  assert.equal(blobs.get('solution.md').toString(), 'Updated lesson');
  assert.equal(blobs.has('old.java'), false);
  assert.deepEqual(await study.get(), entries);
});
