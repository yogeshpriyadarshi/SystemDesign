package lld.creational.builder;

public final class Student {
    // Mandatory fields
    private final int id;
    private final String name;

    // Optional fields
    private final String phone;
    private final String email;
    private final String department;
    private final String city;
    private final boolean active;

    // Private Constructor
    private Student(Builder builder) {
        id = builder.id;
        name = builder.name;
        phone = builder.phone;
        email = builder.email;
        department = builder.department;
        city = builder.city;
        active = builder.active;
    }

    // Static nested Builder class
    public static class Builder {
        // Mandatory fields
        private final int id;
        private final String name;

        // Optional fields
        private String phone;
        private String email;
        private String department;
        private String city;
        private boolean active;

        // Builder Constructor
        public Builder(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder active(boolean active) {
            this.active = active;
            return this;
        }

        // construct final student
        public Student build() {
            if (id < 0) {
                throw new IllegalArgumentException("Build student with valid Id");
            }
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Build student with valid name");
            }
            return new Student(this);
        }
    }

    @Override
    public String toString(){
        return "Student{"+ " name: "+ name +"/ email: "+ email + "/ phone: "+ phone + "}";
    }





}
