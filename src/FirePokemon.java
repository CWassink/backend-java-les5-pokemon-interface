import java.util.Arrays;
import java.util.List;

public class FirePokemon extends Pokemon{
    private final List<String> attacks = Arrays.asList("inferno", "pyroball", "firelash", "flamethrower");

    public FirePokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "fire");
    }
    public List<String> getAttacks() {
        return attacks;
    }

    public void inferno(Pokemon pokemon, Pokemon gymPokemon)  {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with inferno");

        int damage = 0;
        if (gymPokemon.getType().equals("grass")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 10;
        }

        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }
    public void pyroBall(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with pyroball");

        int damage = 0;
        if (gymPokemon.getType().equals("grass")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 10;
        }

        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }

    public void fireLash(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with firelash");

        int damage = 0;
        if (gymPokemon.getType().equals("grass")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 10;
        }

        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }

    public void flameThrower(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with flamethrower");

        int damage = 0;
        if (gymPokemon.getType().equals("grass")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("electric")) {
            damage = 15;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 10;
        }

        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
    }
}



