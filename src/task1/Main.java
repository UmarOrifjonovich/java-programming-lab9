package task1;

import task1.errorGenerator;

public class Main {
    public static void main(String[] args) {

        try {
            errorGenerator.generateNullPointer();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException happened. The object was null.");
            e.printStackTrace();
            System.out.println(e.toString());
        }
    }
}
