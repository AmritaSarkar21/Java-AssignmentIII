interface Speaker {
    void speak(String text);
}
interface Translator {
    void translate(String text, String language);
}

class AIAssistant implements Speaker, Translator {
    public void speak(String text) {
        System.out.println("Speaking: " + text);
    }
    public void translate(String text, String language) {
        System.out.println("Translated to " + language + ": " + text);
    }
}

public class a3q6 {
    public static void main(String args[]) {
        AIAssistant ai = new AIAssistant();
        ai.speak("Hello");
        ai.translate("Hello", "Bengali");
    }
}