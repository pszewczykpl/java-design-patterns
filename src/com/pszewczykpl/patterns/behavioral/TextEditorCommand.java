package com.pszewczykpl.patterns.behavioral;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Command pattern supporting undo and redo operations on a text buffer.
 */
public final class TextEditorCommand {

    private TextEditorCommand() {
    }

    public interface Command {
        void execute();
        void undo();
    }
}
