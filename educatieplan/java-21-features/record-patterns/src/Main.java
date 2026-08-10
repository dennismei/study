public class Main {
    public static void main(String[] args) {
        // Records are a lightweight class used to create a compact data carrying object
        // They require only type and name fields, see TodoRecord.java
        // In many cases, records are immutable, meaning the state does nog change after creation
        TodoRecord record1 = new TodoRecord(
                "First Todo",
                "Access fields right away without casting it to a a class type first",
                false
        );

        isSameType(record1);
    }

    public static void isSameType(Object object) {
        if (object instanceof TodoRecord(String title, String description, boolean done)) {
            System.out.println("Same type!");
            System.out.println(description);

            // Previous method forced users to cast the object first and then access the fields
            // TodoRecord todoRecord = (TodoRecord) object;
            // System.out.println(todoRecord.description());
        } else {
            System.out.println("Different type!");
        }
    }
}