package java_abstraction;

public abstract class Vehicle {
    
    // কনস্ট্রাক্টর
    public Vehicle() {
        System.out.println("Vehicle is Created.");
    }

    // অ্যাবস্ট্রাক্ট মেথড (কোনো বডি নেই)
    public abstract void move();

    // নন-অ্যাবস্ট্রাক্ট বা কংক্রিট মেথড (বডি আছে)
    public void carry() {
        System.out.println("All Vehicle carry loads");
    }
}

// চাইল্ড ক্লাস
public class Car extends Vehicle {
    
    // অ্যাবস্ট্রাক্ট মেথডের বাস্তবায়ন
    @Override
    public void move() {
        System.out.println("Car moves faster.");
    }

    public static void main(String[] args) {
        // Vehicle v = new Vehicle(); // এটি করলে এরর দেখাবে, কারণ অ্যাবস্ট্রাক্ট ক্লাসের অবজেক্ট হয় না
        
        Car c1 = new Car(); // চাইল্ড ক্লাসের অবজেক্ট তৈরি হলে আগে প্যারেন্ট ক্লাসের কনস্ট্রাক্টর কল হয়
        c1.move();
        c1.carry();
    }
}