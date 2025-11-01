public class TextEditorDecorator extends TextEditor {
    protected TextEditor decoratedTextEditor;

    public TextEditorDecorator(TextEditor decoratedTextEditor) {
        this.decoratedTextEditor = decoratedTextEditor;
    }

    @Override
    public void editText(String newText) {
        decoratedTextEditor.editText(newText);
    }

    @Override
    public void applyFormatting() {
        decoratedTextEditor.applyFormatting();
    }

    public void undo() {
        System.out.println("Undo operation");
    }
}
