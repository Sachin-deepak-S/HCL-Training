package day03;

public class GenericListDemo {
    public static void main(String[] args) {
        PracticeList<Integer> scores = new PracticeList<>();
        scores.add(86);
        scores.add(92);

        PracticeList<String> subjects = new PracticeList<>();
        subjects.add("Java");
        subjects.add("SQL");

        for (int index = 0; index < scores.size(); index++) {
            System.out.println(subjects.get(index) + ": " + scores.get(index));
        }
    }
}
