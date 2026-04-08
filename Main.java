public class Main {
    public static void main(String[] args) {

        // this is where I am instantiating specific pokemons from the Pokemon class
        Pokemon pikachu = new Pokemon("Pikachu", 25, 25, new String[] {"Raichu"}, new String[] {"Thunderbolt", "Quick Attack"});
        Pokemon charmander = new Pokemon("Charmander", 15, 4, new String[] {"Charmeleon", "Charizard"}, new String[] {"Growl", "Ember"});

        // showing the same method defined in the Pokemon class but for different pokemons
        pikachu.showInfo();
        charmander.showInfo();
    }
}