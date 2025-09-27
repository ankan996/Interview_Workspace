package Map;

import java.lang.ref.WeakReference;

public class GarbageCollector {
    public static void main(String[] args) {
        /*Phone phone = new Phone("Apple", "16 pro max");
        System.out.println(phone);
        phone = null;
        System.out.println(phone);*/
        Phone phone = new Phone("Nokia", "105");
        System.out.println(phone);
        WeakReference<Phone> phoneWeakReference = new WeakReference<>(new Phone("Apple", "16 pro max"));
        System.out.println(phoneWeakReference.get());
        System.gc();
        try{
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(phoneWeakReference.get());
        System.out.println(phone);
    }
}

class Phone {
    String brand;
    String model;

    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}