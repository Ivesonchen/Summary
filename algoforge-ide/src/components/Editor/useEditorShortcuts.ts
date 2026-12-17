import type { OnMount } from '@monaco-editor/react';
import { useLayoutEffect, useRef } from 'react';

type EditorAction = (code: string) => void;

export function useEditorShortcuts(onSave: EditorAction, onRun: EditorAction): OnMount {
  const actions = useRef({ onSave, onRun });
  useLayoutEffect(() => {
    actions.current = { onSave, onRun };
  }, [onSave, onRun]);

  // A shortcut can fire before React commits the last keystroke.
  return (editor, monaco) => {
    editor.addCommand(monaco.KeyMod.CtrlCmd | monaco.KeyCode.KeyS, () => actions.current.onSave(editor.getValue()));
    editor.addCommand(monaco.KeyMod.CtrlCmd | monaco.KeyCode.KeyR, () => actions.current.onRun(editor.getValue()));
  };
}
