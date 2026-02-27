public class main {

    public static void main(String[] args) {
        System.out.println(Pokeapi.getBaseStats("Bulbasaur"));
        String[] types = Pokeapi.getTypes("1");
        for (String type:types){
            System.out.println(type);
        }
        System.out.println(Pokeapi.getName("1"));

        System.out.println("\n\n");
        //Pokemon bulbasaur = new Pokemon("1");
    }
}
