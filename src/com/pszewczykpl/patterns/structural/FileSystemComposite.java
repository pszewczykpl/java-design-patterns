package com.pszewczykpl.patterns.structural;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Composite pattern modeling a hierarchical file system tree.
 */
public final class FileSystemComposite {

    private FileSystemComposite() {
    }

    public interface FileSystemNode {
        String getName();
        long getSizeBytes();
    }

    public static final class FileLeaf implements FileSystemNode {
        private final String name;
        private final long sizeBytes;

        public FileLeaf(String name, long sizeBytes) {
            if (sizeBytes < 0) {
                throw new IllegalArgumentException("File size cannot be negative");
            }
            this.name = name;
            this.sizeBytes = sizeBytes;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public long getSizeBytes() {
            return sizeBytes;
        }
    }

    public static final class DirectoryComposite implements FileSystemNode {
        private final String name;
        private final List<FileSystemNode> children = new ArrayList<>();

        public DirectoryComposite(String name) {
            this.name = name;
        }

        public DirectoryComposite add(FileSystemNode node) {
            children.add(node);
            return this;
        }

        public List<FileSystemNode> getChildren() {
            return Collections.unmodifiableList(children);
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public long getSizeBytes() {
            long total = 0L;
            for (FileSystemNode child : children) {
                total += child.getSizeBytes();
            }
            return total;
        }
    }
}
