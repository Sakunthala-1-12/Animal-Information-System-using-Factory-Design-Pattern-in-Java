import java.util.Scanner;

interface AnimalInfo {
    void displayInfo();
}

class Panda implements AnimalInfo {
    public void displayInfo() {
        System.out.println("Animal Name   : Panda");
        System.out.println("Sound         : Bleats, Honks");
        System.out.println("Food          : Bamboo");
        System.out.println("Identity      : Black-and-white bear native to China");
        System.out.println("Stay Place    : Bamboo Forests");
        System.out.println("Adult Age     : 5-7 years");
        System.out.println("Daily Routine : Eat bamboo, sleep, climb trees");
        System.out.println("Lifespan      : 20-30 years");
        System.out.println("Group Name    : Sleuth");
    }
}

class Bison implements AnimalInfo {
    public void displayInfo() {
        System.out.println("Animal Name   : Bison");
        System.out.println("Sound         : Grunts");
        System.out.println("Food          : Grass, Shrubs");
        System.out.println("Identity      : Largest land mammal in North America");
        System.out.println("Stay Place    : Grasslands");
        System.out.println("Adult Age     : 2-3 years");
        System.out.println("Daily Routine : Graze, travel in herds, rest");
        System.out.println("Lifespan      : 15-25 years");
        System.out.println("Group Name    : Herd");
    }
}

class Fox implements AnimalInfo {
    public void displayInfo() {
        System.out.println("Animal Name   : Fox");
        System.out.println("Sound         : Bark, Scream");
        System.out.println("Food          : Small animals, fruits");
        System.out.println("Identity      : Intelligent and adaptable mammal");
        System.out.println("Stay Place    : Forests and Grasslands");
        System.out.println("Adult Age     : 1 year");
        System.out.println("Daily Routine : Hunt, explore, rest in dens");
        System.out.println("Lifespan      : 3-10 years");
        System.out.println("Group Name    : Skulk");
    }
}

class Octopus implements AnimalInfo {
    public void displayInfo() {
        System.out.println("Animal Name   : Octopus");
        System.out.println("Sound         : Clicks");
        System.out.println("Food          : Crabs, Fish, Shellfish");
        System.out.println("Identity      : Highly intelligent marine animal");
        System.out.println("Stay Place    : Oceans and Coral Reefs");
        System.out.println("Adult Age     : 1-2 years");
        System.out.println("Daily Routine : Hunt, hide, camouflage");
        System.out.println("Lifespan      : 1-5 years");
        System.out.println("Group Name    : Consortium");
    }
}

class Anaconda implements AnimalInfo {
    public void displayInfo() {
        System.out.println("Animal Name   : Anaconda");
        System.out.println("Sound         : Hiss");
        System.out.println("Food          : Fish, Birds, Mammals");
        System.out.println("Identity      : One of the world's largest snakes");
        System.out.println("Stay Place    : Swamps and Rivers");
        System.out.println("Adult Age     : 3-4 years");
        System.out.println("Daily Routine : Swim, hunt, rest");
        System.out.println("Lifespan      : 10-30 years");
        System.out.println("Group Name    : Bed");
    }
}

class Rhino implements AnimalInfo {
    public void displayInfo() {
        System.out.println("Animal Name   : Rhino");
        System.out.println("Sound         : Snort, Grunt");
        System.out.println("Food          : Grass, Leaves");
        System.out.println("Identity      : Large herbivorous mammal with horn");
        System.out.println("Stay Place    : Savannas and Grasslands");
        System.out.println("Adult Age     : 6-8 years");
        System.out.println("Daily Routine : Graze, wallow in mud, rest");
        System.out.println("Lifespan      : 35-50 years");
        System.out.println("Group Name    : Crash");
    }
}

class Demogorgon implements AnimalInfo {
    public void displayInfo() {
        System.out.println("Animal Name   : Demogorgon");
        System.out.println("Sound         : Roar");
        System.out.println("Food          : Meat");
        System.out.println("Identity      : Fictional monster from Stranger Things");
        System.out.println("Stay Place    : Upside Down");
        System.out.println("Adult Age     : Unknown");
        System.out.println("Daily Routine : Hunt and roam");
        System.out.println("Lifespan      : Unknown");
        System.out.println("Group Name    : Pack");
    }
}

class AnimalFactory {

    public AnimalInfo getAnimal(String name) {

        if (name.equalsIgnoreCase("Panda"))
            return new Panda();

        else if (name.equalsIgnoreCase("Bison"))
            return new Bison();

        else if (name.equalsIgnoreCase("Fox"))
            return new Fox();

        else if (name.equalsIgnoreCase("Octopus"))
            return new Octopus();

        else if (name.equalsIgnoreCase("Anaconda"))
            return new Anaconda();

        else if (name.equalsIgnoreCase("Rhino"))
            return new Rhino();

        else if (name.equalsIgnoreCase("Demogorgon"))
            return new Demogorgon();

        return null;
    }
}

public class Animals {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AnimalFactory factory = new AnimalFactory();

        System.out.print("Enter First Animal: ");
        String firstAnimal = sc.nextLine();

        System.out.print("Enter Second Animal: ");
        String secondAnimal = sc.nextLine();

        AnimalInfo a1 = factory.getAnimal(firstAnimal);
        AnimalInfo a2 = factory.getAnimal(secondAnimal);

        System.out.println("\n========== FIRST ANIMAL ==========");
        if (a1 != null)
            a1.displayInfo();
        else
            System.out.println("Animal Not Found!");

        System.out.println("\n========== SECOND ANIMAL ==========");
        if (a2 != null)
            a2.displayInfo();
        else
            System.out.println("Animal Not Found!");

        sc.close();
    }
}