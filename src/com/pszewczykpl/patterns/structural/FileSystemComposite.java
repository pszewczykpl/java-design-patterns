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
}
