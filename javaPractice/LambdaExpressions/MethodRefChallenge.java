package edu.umass;
import java.util.*;
import java.util.function.*;

public class MethodRefChallenge{

    public static void main(String[] args){

        String[] names = {"Anna", "Bob", "Cameron", "Donald", "Eva", "Francis"};

        UnaryOperator<String> caps = String::toUpperCase;
        UnaryOperator<String> add = MethodRefChallenge::getRandInitial;
        UnaryOperator<String> rev = i -> {
            String reversed = "";
            for (int z = i.indexOf(" ") - 1; z >= 0; z--) {
                reversed += i.charAt(z);
            }
            return i += " " + reversed;
        };

        UnaryOperator<String> preserve = String::new;

        List<UnaryOperator<String>> ops = new ArrayList<>(List.of(caps, add, rev));
        applyChanges(names, ops);
    }

    public static String getRandInitial(String name){
        Random rand = new Random();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        return (name + " " + chars.charAt(rand.nextInt(25)) + ".");
    }

    public static void applyChanges(String[] names, List<UnaryOperator<String>> ops){
        List<String> nameList = Arrays.asList(names);
        for (UnaryOperator<String> function : ops) {
            nameList.replaceAll(s -> s.transform(function));
        }
        System.out.println(Arrays.toString(names));
    }
}
