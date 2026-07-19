import java.util.*;
 
public class TextEditor {
    private String content = "";
    private final Deque<String> undoStack = new ArrayDeque<>();
    private final Deque<String> redoStack = new ArrayDeque<>();
 
    private void saveForUndo() { undoStack.push(content); redoStack.clear(); }
 
    public void type(String text) {
        saveForUndo();
        content += text;
        System.out.println("  Typed '" + text + "'  -> '" + content + "'");
    }
 
    public void delete(int n) {
        saveForUndo();
        content = content.substring(0, Math.max(0, content.length() - n));
        System.out.println("  Deleted " + n + " chars  -> '" + content + "'");
    }
 
    public void undo() {
        if (undoStack.isEmpty()) { System.out.println("  Nothing to undo"); return; }
        redoStack.push(content);
        content = undoStack.pop();
        System.out.println("  Undo  -> '" + content + "'");
    }
 
    public void redo() {
        if (redoStack.isEmpty()) { System.out.println("  Nothing to redo"); return; }
        undoStack.push(content);
        content = redoStack.pop();
        System.out.println("  Redo  -> '" + content + "'");
    }
 
    public void print() { System.out.println("  Current: '" + content + "'"); }
    public int undoLevels() { return undoStack.size(); }
 
    public static void main(String[] args) {
        var ed = new TextEditor();
        ed.type("Hello");
        ed.type(" World");
        ed.type("!");
        System.out.println("Undo levels: " + ed.undoLevels());
        ed.undo();
        ed.undo();
        ed.redo();
        ed.print();
    }
}
