import javax.naming.Name;
import java.util.HashMap;

public class Pokemon {
    //
    final private String pokedexNum;
    private String name;
    final private double weight;

    //
    final private Nature nature;
    private HashMap<String, Double> natureMultipliers, pokeStats;
    String[] stats = {"attack", "defense", "specialAttack", "specialDefense", "speed"};

    private int level;
    private double hp, defense, specialDefense, attack, specialAttack, speed;
    final private double baseHP, baseDefense, baseSpecialDefense, baseAttack, baseSpecialAttack, baseSpeed;
    final private int IvHP, IvDefense, IvSpecialDefense, IvAttack, IvSpecialAttack, IvSpeed;
    private int EvHP, EvDefense, EvSpecialDefense, EvAttack, EvSpecialAttack, EvSpeed;

    public Pokemon(String NameOrId, int level){
        //Obtenemos las stats base del pokemon
        this.pokeStats = Pokeapi.getBaseStats(NameOrId);

        this.name = Pokeapi.getName(NameOrId);
        this.pokedexNum = Pokeapi.getPokedexNum(NameOrId);
        this.weight = Pokeapi.getWeight(NameOrId);
        this.level = level;

        this.baseHP = pokeStats.get("baseHP");
        this.baseDefense = pokeStats.get("baseDefense");
        this.baseSpecialAttack = pokeStats.get("baseSpecialAttack");
        this.baseSpecialDefense = pokeStats.get("baseSpecialDefense");
        this.baseAttack = pokeStats.get("baseSpecialDefense");
        this.baseSpeed = pokeStats.get("baseSpeed");

        //Definimos los IVs generados de forma aleatoria de 0 a 31
        this.IvHP = (int) (Math.random() * 32);
        this.IvDefense = (int) (Math.random() * 32);
        this.IvSpecialDefense = (int) (Math.random() * 32);
        this.IvAttack = (int) (Math.random() * 32);
        this.IvSpecialAttack = (int) (Math.random() * 32);
        this.IvSpeed = (int) (Math.random() * 32);

        // Se genera la naturaleza del pokemon y se definen los multipliers
        Nature[] natures = Nature.values();
        this.nature = natures[(int) (Math.random() * natures.length)];
        this.natureMultipliers = new HashMap<>();
        for (String stat : this.stats){
            this.natureMultipliers.put(stat, 1.0);
        }
        if (this.nature.upStat != null) {
            this.natureMultipliers.put(this.nature.upStat, 1.1);
        }
        if (this.nature.downStat != null){
            this.natureMultipliers.put(this.nature.downStat, 0.9);
        }
    }

    public void calcActualStats(){
        this.hp = Math.floor(((2*this.baseHP+IvHP+Math.floor(EvHP/4))*this.level)/100) + this.level + 10;
        this.defense = (Math.floor(((2*baseDefense+IvDefense+Math.floor(EvDefense/4))*this.level)/100)+5) * this.natureMultipliers.get("defense");
        this.specialDefense = (Math.floor(((2*baseSpecialDefense+IvSpecialDefense+Math.floor(EvSpecialDefense/4))*this.level)/100)+5) * this.natureMultipliers.get("specialDefense");
        this.attack = (Math.floor(((2*baseAttack+IvAttack+Math.floor(EvAttack/4))*this.level)/100)+5) * this.natureMultipliers.get("attack");
        this.specialAttack = (Math.floor(((2*baseSpecialAttack+IvSpecialAttack+Math.floor(EvSpecialAttack/4))*this.level)/100)+5) * this.natureMultipliers.get("specialAttack");
        this.speed = (Math.floor(((2*baseSpeed+IvSpeed+Math.floor(EvSpeed/4))*this.level)/100)+5) * this.natureMultipliers.get("speed");
    }

    public HashMap<String, Double> getActualStats(){}
    public HashMap<String, Double> getBaseStats(){
        return this.pokeStats;
    }
    public HashMap<String, Double> getNatureMultiplers(){
        return this.natureMultipliers;
    }
    public int getLevel() {
        return this.level;
    }
    public Nature getNature() {
        return this.nature;
    }
}
