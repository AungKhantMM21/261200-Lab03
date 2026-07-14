public class Patient {

    // Fields
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;

    // Constructor
    public Patient(int id, String name, int birthYear, double height, double weight) {

        // Validate ID
        if (id > 0) {
            this.id = id;
        } else {
            this.id = 0;
        }

        // Validate name
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            this.name = "Unknown";
        }

        // Validate birth year
        if (birthYear >= 1900 && birthYear <= 2026) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = 1900;
        }

        // Validate height
        if (height >= 50 && height <= 300) {
            this.height = height;
        } else {
            this.height = 0;
        }

        // Validate weight
        if (weight >= 2 && weight <= 500) {
            this.weight = weight;
        } else {
            this.weight = 0;
        }
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    // Utility method
    public int getAge(int currentYear) {

        if (currentYear < birthYear) {
            return -1;
        }

        return currentYear - birthYear;
    }

    // Display patient details
    public void displayDetails(int currentYear) {

        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + getAge(currentYear));
        System.out.println("Patient Height (cm): " + height);
        System.out.println("Patient Weight (kg): " + weight);
    }
}