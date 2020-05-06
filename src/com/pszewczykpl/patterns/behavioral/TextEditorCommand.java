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

    public static final class TextBuffer {
        private final StringBuilder content = new StringBuilder();

        public void append(String text) {
            content.append(text);
        }

        public String deleteLast(int count) {
            int actual = Math.min(count, content.length());
            int start = content.length() - actual;
            String removed = content.substring(start);
            content.delete(start, content.length());
            return removed;
        }

        public String getText() {
            return content.toString();
        }
    }

    public static final class AppendCommand implements Command {
        private final TextBuffer buffer;
        private final String text;

        public AppendCommand(TextBuffer buffer, String text) {
            this.buffer = buffer;
            this.text = text;
        }

        @Override
        public void execute() {
            buffer.append(text);
        }

        @Override
        public void undo() {
            buffer.deleteLast(text.length());
        }
    }

    public static final class CommandHistory {
        private final Deque<Command> undoStack = new ArrayDeque<>();
        private final Deque<Command> redoStack = new ArrayDeque<>();

        public void run(Command command) {
            command.execute();
            undoStack.push(command);
            redoStack.clear();
        }

        public boolean undo() {
            if (undoStack.isEmpty()) {
                return false;
            }
            Command command = undoStack.pop();
            command.undo();
            redoStack.push(command);
            return true;
        }

        public boolean redo() {
            if (redoStack.isEmpty()) {
                return false;
            }
            Command command = redoStack.pop();
            command.execute();
            undoStack.push(command);
            return true;
        }
    }
}
