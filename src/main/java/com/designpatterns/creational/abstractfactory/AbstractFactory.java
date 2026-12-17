package com.designpatterns.creational.abstractfactory;

public class AbstractFactory {
    public static void main(String[] args) {
        Application app = new Application(new WindowsGUIFActory());
        app.getText().render();
        app.getButton().render();

        app = new Application(new LinuxGUIFActory());
        app.getText().render();
        app.getButton().render();
    }
}

// ---------------------------------------------
// Factory Methods
// ---------------------------------------------
interface Button {
    public void render();
}

interface Text {
    public void render();
}

class ButtonWindows implements Button {
    @Override
    public void render() {
        System.out.println("render windows button");
    }
}

class TextWindows implements Text {
    @Override
    public void render() {
        System.out.println("render windows text");
    }
}

class ButtonLinux implements Button {
    @Override
    public void render() {
        System.out.println("render linux button");
    }
}

class TextLinux implements Text {
    @Override
    public void render() {
        System.out.println("render linux text");
    }
}

interface GUIFactory {
    public Button renderButton();

    public Text renderText();
}

class WindowsGUIFActory implements GUIFactory {

    @Override
    public Button renderButton() {
        return new ButtonWindows();
    }

    @Override
    public Text renderText() {
        return new TextWindows();
    }

}

class LinuxGUIFActory implements GUIFactory {

    @Override
    public Button renderButton() {
        return new ButtonLinux();
    }

    @Override
    public Text renderText() {
        return new TextLinux();
    }

}

// ---------------------------------------------
// Abstract Factory
// ---------------------------------------------

class Application {
    private Button button;
    private Text text;

    public Application(GUIFactory factory) {
        this.button = factory.renderButton();
        this.text = factory.renderText();
    }

    public Button getButton() {
        return button;
    }

    public Text getText() {
        return text;
    }
}