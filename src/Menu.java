import java.util.Scanner;
public class Menu {
    Scanner input = new Scanner(System.in);
    Pokemon Hatterene = new Pokemon("Psychic", "Fairy", "Magic Bounce", 57, 90, 95, 136, 103, 29);
    Pokemon Kingambit = new Pokemon("Dark", "Steel", "Defiant", 100, 135, 120, 60, 85, 50);
    Pokemon Whimsicott = new Pokemon("Grass", "Fairy", "Prankster", 60, 67, 85, 77, 75, 116);
    Pokemon Aerodactyl = new Pokemon("Dark", "Steel", "Defiant", 100, 135, 120, 60, 85, 50);
    public void startMenu(){
        System.out.println("""
                Welcome to my Pokemon VGC Assignment!!!
                [1] Start Game
                [2] Info
                [3] Quit""");
        int menu = input.nextInt();
        if(menu == 1){
            teamSelect();
        } else if(menu == 2){
            System.out.println("W.I.P");
        } else if(menu == 3){
            System.exit(0);

        } else{
            System.out.println("Please Pick a Viable Option!");
            startMenu();
        }


    }
    public void teamSelect(){
        System.out.println("""
                What team would you like to use!
                [1] Trick Room
                [2] Tailwind
                [3] Sun
                [4] Rain
                [5] Snow
                [6] Sand""");
        int team = input.nextInt();
        if(team == 1){
            System.out.println();
        } else if(team == 2){
            System.out.println();
        } else if(team == 3){
            System.out.println();
        } else if(team == 4){
            System.out.println();
        } else if(team == 5){
            System.out.println();
        } else if(team == 6){
            System.out.println();
        }
    }
}
