package org.example;

import java.util.ArrayList;
import java.util.List;

public class Users {
    private List<User> users;
    private static int nextId = 1;

    public Users() {
        this.users = new ArrayList<>();
    }

    public void addUser(String username, int age, User.Gender gender) {
        User user = new User(nextId++, username, age, gender);
        users.add(user);
    }

    public void displayUsers() {
        if (users.isEmpty()) {
            System.out.println("Список пользователей пуст.");
            return;
        }
        System.out.println("Список всех пользователей:");
        for (User user : users) {
            System.out.println(user);
        }
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public void displayMales() {
        List<User> males = getMales();
        if (males.isEmpty()) {
            System.out.println("Мужчин в списке нет.");
            return;
        }
        System.out.println("Список мужчин:");
        for (User user : males) {
            System.out.println(user);
        }
    }


    public List<User> getMales() {
        List<User> males = new ArrayList<>();
        for (User user : users) {
            if (user.getGender() == User.Gender.MALE) {
                males.add(user);
            }
        }
        return males;
    }


    public void displayFemales() {
        List<User> females = getFemales();
        if (females.isEmpty()) {
            System.out.println("Женщин в списке нет.");
            return;
        }
        System.out.println("Список женщин:");
        for (User user : females) {
            System.out.println(user);
        }
    }


    public List<User> getFemales() {
        List<User> females = new ArrayList<>();
        for (User user : users) {
            if (user.getGender() == User.Gender.FEMALE) {
                females.add(user);
            }
        }
        return females;
    }

    public int getTotalCount() {
        return users.size();
    }


    public double getAverageAge() {
        if (users.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (User user : users) {
            totalAge += user.getAge();
        }
        return (double) totalAge / users.size();
    }
}

