package xs2.b;

import java.util.Stack;

class EditAction {
    String description, editedBy, editTime;

    public EditAction(String description, String editedBy, String editTime) {
        this.description = description; this.editedBy = editedBy; this.editTime = editTime;
    }
}

public class MedicalRecordHistory {
    private Stack<EditAction> editStack = new Stack<>();
    private String recordId;

    public void saveChange(EditAction action) {
        editStack.push(action);
    }

    public EditAction getLatestChange() {
        return editStack.isEmpty() ? null : editStack.peek();
    }
}
