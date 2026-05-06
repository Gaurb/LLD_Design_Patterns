package BehavioralPattern.commandDesignPattern.TextEditor.command;

public class CopyCommand implements Command {
    private final String text;

    public CopyCommand(String text) {
        this.text = text;
    }

    @Override
    public void execute() {
        System.out.println("Copying text: " + text);
    }

    @Override
    public void undo() {
        System.out.println("Undoing copy of text: " + text);
    }
}
