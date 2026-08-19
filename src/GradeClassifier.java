public class GradeClassifier {
    public String classify(int score) {
        if (score < 0 || score > 100) {
            return "INVALID";
        }

        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public int countPass(int[] scores) {
        int count = 0;
        for (int score : scores) {
            if (classify(score).equals("A") || classify(score).equals("B") || classify(score).equals("C") || classify(score).equals("D")) {
                count++;
            }
        }
        return count;
    }
}
