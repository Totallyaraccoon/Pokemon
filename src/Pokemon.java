public class Pokemon {
    //pokemons typing, ability
    public String typeOne;
    public String typeTwo;
    public String ability;
    public int Hp;
    public int Atk;
    public int Def;
    public int SpAtk;
    public int SpDef;
    public int Spd;

    //monotype constructor
    public Pokemon(String typeOne, String ability, int hp, int atk, int def, int spatk, int spdef, int spd) {
        this.typeOne = typeOne;
        this.ability = ability;
        this.Hp = hp;
        this.Atk = atk;
        this.Def = def;
        this.SpAtk = spatk;
        this.SpDef = spdef;
        this.Spd = spd;
    }

    //multitype constructor
    public Pokemon(String typeOne, String typeTwo,String ability , int hp, int atk, int def, int spatk, int spdef, int spd) {
        this.typeOne = typeOne;
        this.typeTwo = typeTwo;
        this.ability = ability;
        this.Hp = hp;
        this.Atk = atk;
        this.Def = def;
        this.SpAtk = spatk;
        this.SpDef = spdef;
        this.Spd = spd;
    }




}
