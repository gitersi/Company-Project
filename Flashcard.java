public class Flashcard {
    private String front;
    private String back;
    private int level;
    //level will range from 1-5
    //will be used to implement spaced repetition system (SRS)
    //while reviewing flashcards

    public Flashcard () {
        front = "";
        back = "";
        level = 1;
    }

    public Flashcard(String front, String back) {
        this.front = front;
        this.back = back;
        level = 1;
    }

    public String getFront() {
        return front;
    }

    public String getBack() {
        return back;
    }

    public int getLevel() {
        return level;
    }

    public void setFront(String front) {
        this.front = front;
    }

    public void setBack(String back) {
        this.back = back;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String toString() {
        return "Front: " + front + "\nBack: " + back + "\n";
    }
}
