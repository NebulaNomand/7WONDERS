// Base class
class Wonder {
    String name;
    String location;

    Wonder(String name, String location) {
        this.name = name;
        this.location = location;
    }

    // Method to be overridden
    void displayInfo() {
        System.out.println("This is a world wonder.");
    }
}

// Subclasses demonstrating polymorphism
class GreatWall extends Wonder {
    GreatWall() { super("Great Wall of China", "China"); }
    
    @Override
    void displayInfo() {
        System.out.println("Wonder: " + name + " | Location: " + location);
    }
}

class Petra extends Wonder {
    Petra() { super("Petra", "Jordan"); }
    
    @Override
    void displayInfo() {
        System.out.println("Wonder: " + name + " | Location: " + location);
    }
}

class Colosseum extends Wonder {
    Colosseum() { super("Colosseum", "Italy"); }
    
    @Override
    void displayInfo() {
        System.out.println("Wonder: " + name + " | Location: " + location);
    }
}

class ChichenItza extends Wonder {
    ChichenItza() { super("Chichén Itzá", "Mexico"); }
    
    @Override
    void displayInfo() {
        System.out.println("Wonder: " + name + " | Location: " + location);
    }
}

class MachuPicchu extends Wonder {
    MachuPicchu() { super("Machu Picchu", "Peru"); }
    
    @Override
    void displayInfo() {
        System.out.println("Wonder: " + name + " | Location: " + location);
    }
}

class TajMahal extends Wonder {
    TajMahal() { super("Taj Mahal", "India"); }
    
    @Override
    void displayInfo() {
        System.out.println("Wonder: " + name + " | Location: " + location);
    }
}
``````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````
class ChristRedeemer extends Wonder {
    ChristRedeemer() { super("Christ the Redeemer", "Brazil"); }
    
    @Override
    void displayInfo() {
        System.out.println("Wonder: " + name + " | Location: " + location);
    }
}

// Main Class
public class SevenWondersApp {
    public static void main(String[] args) {
        // Polymorphism in action: An array of 'Wonder' (parent) holding various subclasses
        Wonder[] wonders = {
            new GreatWall(),
            new Petra(),
            new Colosseum(),
            new ChichenItza(),
            new MachuPicchu(),
            new TajMahal(),
            new ChristRedeemer()
        };

        System.out.println("--- The Seven Wonders of the World ---\n");

        for (Wonder w : wonders) {
            // Java determines which displayInfo() to call at runtime
            w.displayInfo();
        }
    }
}