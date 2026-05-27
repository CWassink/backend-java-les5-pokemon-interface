import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon {
    private final List<String> attacks = Arrays.asList("thunderpunch", "electroball", "thunder", "volttackle");

    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "electric");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    public void thunderPunch(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with thunderpunch");

        int damage = 0;
        if (gymPokemon.getType().equals("water")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("grass")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 10;
        }
        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }

    public void electroBall(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with electroball");

        int damage = 0;
        if (gymPokemon.getType().equals("water")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("grass")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 10;
        }
        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }

    public void thunder(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with thunder");

        int damage = 0;
        if (gymPokemon.getType().equals("electric")) {
            System.out.println("thunder has no effect on " + gymPokemon.getName() + " but gives a boost!");
            damage = -10;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("grass")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 15;
        }
        if (damage > 0) {
            System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        }
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }

    public void voltTackle(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with volt tackle");

        int damage = 0;
        if (gymPokemon.getType().equals("water")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("grass")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 10;
        }
        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }
}