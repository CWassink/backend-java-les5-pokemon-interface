import java.util.Arrays;
import java.util.List;

public class GrassPokemon extends Pokemon {
    private final List<String> attacks = Arrays.asList("leafstorm", "solarbeam", "leechseed", "leaveblade");

    public GrassPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "grass");
    }

    public List<String> getAttacks() { return attacks; }

    public void leafStorm(Pokemon pokemon, Pokemon gymPokemon) {
        System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with leafstorm");

        int damage = 0;
        if (gymPokemon.getType().equals("Electric")) {
            damage = 30;
        } else if (gymPokemon.getType().equals("fire")) {
            damage = 20;
        } else if (gymPokemon.getType().equals("water")) {
            damage = 15;
        }
        else if (gymPokemon.getType().equals("grass")) {
            damage = 10;
        }
    }
    public void solarBeam(Pokemon pokemon, Pokemon gymPokemon) {
            System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with solarbeam");

            int damage = 0;
            if (gymPokemon.getType().equals("Electric")) {
                damage = 30;
            } else if (gymPokemon.getType().equals("fire")) {
                damage = 20;
            } else if (gymPokemon.getType().equals("water")) {
                damage = 15;
            } else if (gymPokemon.getType().equals("grass")) {
                damage = 10;
        }

    }
    public void leechSeed(Pokemon pokemon, Pokemon gymPokemon) {
            System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with leechseed");

            int damage = 0;
            if (gymPokemon.getType().equals("Electric")) {
                damage = 30;
            } else if (gymPokemon.getType().equals("fire")) {
                damage = 20;
            } else if (gymPokemon.getType().equals("water")) {
                damage = 15;
            } else if (gymPokemon.getType().equals("grass")) {
                damage = 10;
        }
            System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");
        pokemon.setHp(pokemon.getHp() + damage);
        System.out.println(pokemon.getName() + " heals itself for " + damage + " hp and now has " + pokemon.getHp() + " hp!");
    }

    public void leaveBlade(Pokemon pokemon, Pokemon gymPokemon) {
            System.out.println(pokemon.getName() + " attacks " + gymPokemon.getName() + " with leaveblade");

            int damage = 0;
            if (gymPokemon.getType().equals("Electric")) {
                damage = 30;
            } else if (gymPokemon.getType().equals("fire")) {
                damage = 20;
            } else if (gymPokemon.getType().equals("water")) {
                damage = 15;
            } else if (gymPokemon.getType().equals("grass")) {
                damage = 10;
        }
        System.out.println(gymPokemon.getName() + " loses " + damage + " hp");
        gymPokemon.setHp(gymPokemon.getHp() - damage);
        System.out.println(gymPokemon.getName() + " has " + gymPokemon.getHp() + " hp left");

    }
}