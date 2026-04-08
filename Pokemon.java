public class Pokemon {
    // this is the fields of the Pokemon class
    String name;
    int level;
    int pokedexNumber;
    String[] evolutions;
    String[] attacks;

    // this is the constructor of the Pokemon class
    public Pokemon(String name, int level, int pokedexNumber, String[] evolutions, String[] attacks) {
        this.name = name;
        this.level = level;
        this.pokedexNumber = pokedexNumber;
        this.evolutions = evolutions;
        this.attacks = attacks;
    }

    // this is just a single method of the Pokemon class
    public void showInfo() {
        System.out.println(name + " | Level: " + level + " | Dex#: " + pokedexNumber);
        System.out.println("Evolutions: " + String.join(", ", evolutions));
        System.out.println("Attacks: " + String.join(", ", attacks));
    }
}