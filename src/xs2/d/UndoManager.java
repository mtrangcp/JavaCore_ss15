package xs2.d;

import java.util.Stack;

class InputAction {
    String fieldName, oldValue, newValue, actionTime;

    public InputAction(String field, String oldVal, String newVal, String time) {
        this.fieldName = field; this.oldValue = oldVal;
        this.newValue = newVal; this.actionTime = time;
    }
}

public class UndoManager {
    private Stack<InputAction> undoStack = new Stack<>();
    private final int maxUndoSteps = 20;

    public void recordAction(InputAction action) {
        if (undoStack.size() >= maxUndoSteps) {
            undoStack.remove(0);
        }
        undoStack.push(action);
    }

    public InputAction undo() {
        return undoStack.isEmpty() ? null : undoStack.pop();
    }
}
