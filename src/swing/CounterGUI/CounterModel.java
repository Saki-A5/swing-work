package swing.CounterGUI;

public class CounterModel {
    private int value;

//    the constructor initializes the counter 0
    public CounterModel() {
        value = 0;
    }
    public void increment() {
        value++;
    }
    public void decrement() {
        value--;
    }

    public int getValue() {
        return value;
    }
}
