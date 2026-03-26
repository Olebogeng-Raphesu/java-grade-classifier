public class Main {
    public static void main(String[] args) {

        int score = 82;
        double baseSalary = 25000.00;
        String rating = "";
        double bonusPct = 0;

        if (score < 0 || score > 100) {
            System.out.println("Invalid input. Please enter a number between 0 and 100.");
            return;
        } else if (score >= 90) {
            rating = "Outstanding";
            bonusPct = 0.20;
        } else if (score >= 75) {
            rating = "Exceeds";
            bonusPct = 0.10;
        } else if (score >= 60) {
            rating = "Meets";
            bonusPct = 0.05;
        } else {
            rating = "Needs Improvement";
            bonusPct = 0.0;
        }

        double bonusAmount = baseSalary * bonusPct;

        System.out.println(
                "Rating: " + rating +
                        " | Bonus: " + (int) (bonusPct * 100) + "%" +
                        " | Bonus amount: R" + String.format("%.2f", bonusAmount)
        );
    }
}