package command;

public interface Command {
    void execute();
    String getDescription();   // Повертання опису команди для меню "Help"
}