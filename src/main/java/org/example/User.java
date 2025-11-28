package org.example;

public class User {
    private int id;
    private String username;
    private int age;
    private Gender gender;

    public enum Gender {
        MALE("мужской"),
        FEMALE("женский");

        private final String description;

        Gender(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    public User(int id, String username, int age, Gender gender) {
        this.id = id;
        this.username = username;
        this.age = age;
        this.gender = gender;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getAge() {
        return age;
    }

    public Gender getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username + "', age=" + age + ", gender=" + gender.getDescription() + "}";
    }
}

