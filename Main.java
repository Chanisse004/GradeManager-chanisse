public class Main {

    public static void main(String[] args) {

        GradeManager manager = new GradeManager(5);

        try {
            manager.addGrade(85);
            manager.addGrade(90);
            manager.addGrade(78);
            manager.addGrade(95);
            manager.addGrade(88);
            manager.addGrade(120);

        } catch (InvalidGradeException e) {
            System.out.println("InvalidGradeException: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        } finally {
            System.out.println("Grade input process completed.\n");
        }

        manager.displayGrades();

        try {
            System.out.println("Average grade: " + manager.calculateAverage());
            System.out.println("Highest grade: " + manager.getHighestGrade());
            System.out.println("Lowest grade: " + manager.getLowestGrade());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        manager.sortGrades();
        manager.displayGrades();

        int searchGrade = 90;
        System.out.println(
                "Searching for grade " + searchGrade + ": " +
                        (manager.searchGrade(searchGrade) ? "Found" : "Not Found")
        );
    }
}
