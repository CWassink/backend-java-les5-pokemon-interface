import java.util.Arrays;
import java.util.List;

public class WaterPokemon extends Pokemon {
    private final List<String> attacks = Arrays.asList("surf", "hydropump", "hydrocanon", "raindance");

    public WaterPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "water");
    }

    public List<String> getAttacks() { return attacks; }

    public void surf(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with Surf");

        int damage = 0;
        if (gymPokemon.getType().equals("fire")) {
            damage = 30; // Meeste schade
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("grass")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 10;
        }
        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }
    public void hydroPump(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with hydropump");

        int damage = 0;
        if (gymPokemon.getType().equals("fire")) {
            damage = 30; // Meeste schade
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("grass")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 10;
        }
        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }
    public void hydroCanon(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with hydrocannon");

        int damage = 0;
        if (gymPokemon.getType().equals("fire")) {
            damage = 30; // Meeste schade
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("grass")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 10;
        }
        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }
    public void rainDance(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with rainDance");

        int damage = 0;
        if (gymPokemon.getType().equals("electric")) {
            System.out.println("has no effect on " + gymPokemon.getName());
            damage = 0;
        } else if (gymPokemon.getType().equals("grass")) {
            System.out.println("rainDance gives a boost to " + gymPokemon.getName() + "!");
            damage = -10;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 10;
        }
        if (damage > 0) {
            System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        }
        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }
}