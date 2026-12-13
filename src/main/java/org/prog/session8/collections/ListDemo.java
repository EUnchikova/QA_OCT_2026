package org.prog.session8.collections;

import org.prog.session7.object.Bike;
import org.prog.session8.MyPhoneException;
import org.prog.session8.Phone;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//TODO: Create list of Apple or Android phones (10 items)
//TODO: Assign color and model to each phone in that list
//TODO: * - come up with idea how tp randomize color
//TODO: Write MyPhoneException (extends RuntimeException)
//TODO: for each phone - if phone has null model or null color - throw MyPhoneException

public class ListDemo {
public static void main(String[] args) {
    String[] colors = { "red", "green", "blue", "yellow" };
    Random random = new Random();
    List<Phone> phones = new ArrayList<Phone>();
    for(int i=0;i<10;i++) {
        Phone phone = new Phone();
        phone.model  = "Model"+i;
        phone.color = colors[random.nextInt(colors.length)];
        phones.add(phone);
    }
    phones.get(5).color = null;
    for (Phone phone : phones) {
        if(phone.model == null || phone.color == null) {
            throw new MyPhoneException("Phone has null model or null color");
        }
        System.out.println(phone.model + " - " + phone.color);
    }
}
}
