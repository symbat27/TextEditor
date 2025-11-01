import java.util.ArrayList;
import java.util.List;

public class TextEditor {
    private String text;
    private TextFormatStrategy textFormatStrategy;
    private List<Observer> observers;

    public TextEditor() {
        this.text = "";
        this.observers = new ArrayList<>();
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    private void notifyObservers(String event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }

    public void setTextFormatStrategy(TextFormatStrategy strategy) {
        this.textFormatStrategy = strategy;
    }

    public void editText(String newText) {
        this.text = newText;
        notifyObservers("Text Edited: " + newText);
    }

    public void applyFormatting() {
        if (textFormatStrategy != null) {
            this.text = textFormatStrategy.applyFormat(this.text);
            notifyObservers("Text Formatted: " + text);
        }
    }

    public String getText() {
        return text;
    }
}

