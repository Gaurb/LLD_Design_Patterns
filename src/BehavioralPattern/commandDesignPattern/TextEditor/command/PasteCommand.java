package BehavioralPattern.commandDesignPattern.TextEditor.command;

public class PasteCommand implements Command{


    public PasteCommand() {

    }

    @Override
    public void execute() {
       // Implementation for pasting text into the text editor
    }

    @Override
    public void undo() {
        // Implementation for undoing the paste action);
    }
}
