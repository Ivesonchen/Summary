import java.util.*;
import java.math.*;

// Abstract Filter class
abstract class Filter {
    abstract boolean apply(Directory file);
}

class SizeFilter extends Filter {
    private long minSizeInKB;

    public SizeFilter(long minSizeInKB) {
        this.minSizeInKB = minSizeInKB;
    }

    @Override
    boolean apply(Directory file) {
        return !file.isDirectory && file.sizeInKB > minSizeInKB;
    }
}

class ExtensionFilter extends Filter {
    private String extension;

    public ExtensionFilter(String extension) {
        this.extension = extension;
    }

    @Override
    boolean apply(Directory file) {
        if (file.isDirectory)
            return false;
        return file.extension != null && file.extension.equals(extension);
    }
}

class PrefixFilter extends Filter {
    private String prefix;

    public PrefixFilter(String prefix) {
        this.prefix = prefix;
    }

    @Override
    boolean apply(Directory file) {
        return !file.isDirectory && file.name.startsWith(prefix);
    }
}

class Directory {
    String name;
    String extension; // Only for files, null for directories
    long sizeInKB;
    boolean isDirectory;
    Map<String, Directory> children;

    public Directory(String name, String extension, long sizeInKB, boolean isDirectory) {
        this.name = name;
        this.extension = extension;
        this.sizeInKB = sizeInKB;
        this.isDirectory = isDirectory;
        if (isDirectory) {
            this.children = new HashMap<>();
        }
    }
}

public class FileSystem {
    private Directory root;
    private Set<String> existingFiles; // Track full file paths to prevent duplicates

    public FileSystem() {
        this.root = new Directory("/", null, 0, true);
        this.existingFiles = new HashSet<>();
    }

    private long convertToKB(String size) {
        if (size.endsWith("KB")) {
            return Long.parseLong(size.substring(0, size.length() - 2));
        } else if (size.endsWith("MB")) {
            return Long.parseLong(size.substring(0, size.length() - 2)) * 1024;
        } else {
            return Long.parseLong(size.substring(0, size.length() - 2)) * 1024 * 1024; // GB
        }
    }

    public String addFile(String fileName, String size, String path) {
        // Check if file already exists
        String fullPath = path + "/" + fileName;
        if (existingFiles.contains(fullPath)) {
            return "";
        }

        // Create directory structure if needed
        Directory directory;
        if (path.equals("/")) {
            directory = root;
        } else {
            String[] parts = path.split("/");
            Directory current = root;

            for (String part : parts) {
                if (part.isEmpty())
                    continue;

                if (!current.children.containsKey(part)) {
                    current.children.put(part, new Directory(part, null, 0, true));
                }
                current = current.children.get(part);
            }
            directory = current;
        }

        // Parse filename and extension
        int dotIndex = fileName.indexOf('.');
        String name = fileName.substring(0, dotIndex);
        String extension = fileName.substring(dotIndex + 1);

        // Convert size and create file
        long sizeInKB = convertToKB(size);
        Directory newFile = new Directory(name, extension, sizeInKB, false);

        // Add file to directory
        directory.children.put(fileName, newFile);
        existingFiles.add(fullPath);

        return fileName;
    }

    public List<String> applyFilter(String path, String filterType, String filterParam) {
        // Find directory by path
        Directory directory;
        if (path.equals("/")) {
            directory = root;
        } else {
            String[] parts = path.split("/");
            Directory current = root;

            for (String part : parts) {
                if (part.isEmpty())
                    continue;

                if (!current.children.containsKey(part)) {
                    return new ArrayList<>(); // Directory not found
                }
                current = current.children.get(part);
            }
            directory = current;
        }

        if (directory == null || !directory.isDirectory) {
            return new ArrayList<>();
        }

        Filter filter = createFilter(filterType, filterParam);
        if (filter == null) {
            return new ArrayList<>();
        }

        List<String> result = new ArrayList<>();
        findFilesRecursively(directory, filter, result);
        return result;
    }

    // Create appropriate filter based on type
    private Filter createFilter(String filterType, String filterParam) {
        switch (filterType) {
            case "SIZE":
                return new SizeFilter(convertToKB(filterParam));
            case "EXTENSION":
                return new ExtensionFilter(filterParam);
            case "PREFIX":
                return new PrefixFilter(filterParam);
            default:
                return null;
        }
    }

    private void findFilesRecursively(Directory directory, Filter filter, List<String> result) {
        if (directory.children == null)
            return;

        for (Map.Entry<String, Directory> entry : directory.children.entrySet()) {
            Directory file = entry.getValue();
            if (file.isDirectory) {
                findFilesRecursively(file, filter, result);
            } else {
                if (filter.apply(file)) {
                    result.add(file.name +  "." + file.extension);
                }
            }
        }
    }
}
