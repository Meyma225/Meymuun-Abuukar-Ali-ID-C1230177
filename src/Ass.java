import java.util.Arrays;
import java.util.EmptyStackException;

public class Ass {
    public static void main(String[] args) {
        WordStack words= new WordStack(5);

        words.addWord("France");
        words.addWord("Germany");
        words.addWord("Chine");
        words.addWord("South Korea");

        words.addWord("India");
        words.addWord("Nepal");

        words.showStack();

        System.out.println("Top an element:"+words.toopWord());
        System.out.println("Remove elements:"+words.removeWords());

    }
}
class WordStack {
    private String[] data;
    private int pointer;

    WordStack(int size) {
        data = new String[size];
        pointer = 0;

    }

    public void addWord(String word) {
        if (pointer == data.length)
            increaseSize();
        data[pointer] = word;
        pointer++;

    }

    public String removeWords() {
        if (empty())
            throw new EmptyStackException();
        pointer--;
        String removed = data[pointer];
        data[pointer] = null;
        return removed;
    }

    public String toopWord() {
        if (empty())
            throw new EmptyStackException();
        return data[pointer - 1];
    }

    public boolean empty() {
        return (pointer == 0) ? true : false;
    }

    private void increaseSize() {
        String[] temp = new String[data.length * 2];
        int index = 0;
        while (index < data.length) {
            temp[index] = data[index];
            index++;
        }
        data = temp;
    }

    public void showStack() {
        if (empty()) {
            System.out.println("Stack is empty!!");
            return;
        }
        System.out.println("Word in stack");
        int index = 0;
        while (index < pointer) {
            System.out.println("(" + (index + 1) + ")" + data[index]);
            index++;

        }
        System.out.println();
    }
}

