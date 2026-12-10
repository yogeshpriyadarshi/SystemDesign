package lld.creational.builder;

class User  {
    final String name;
    final int age;
    private User(Builder b) {
        name=b.name;
        age=b.age;
    }
    static class Builder  {
        String name;
        int age;
        Builder name(String n) {
            name=n;
            return this;
        }
        Builder age(int n) {
            age=n;
            return this;
        }
        User build() {
            return new User(this);
        }
    }
}
public class Main  {
    public static void main(String[] a) {
        System.out.println(new User.Builder().name("Asha").age(25).build().name);
    }
}
