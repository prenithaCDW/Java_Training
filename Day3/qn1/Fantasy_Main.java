import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Actionable {
  void attack();
  void defend();
}

interface Consumable {
  void drink(GameCharacter character);
}

/**
 * abstract classes can implement but concrete subclasses have to mandatorily have the implements method
 */

abstract class GameCharacter implements Actionable {

  String name;
  int health;
  int baseAttackPower;

  /**
   * @param amount
   */
  void takeDamage(int amount) {
    health -= amount;
    if (health < 0) health = 0;
    System.out.println("Opponent Current health:" + health);
  }

  /**
   * @param amount
   */
  void heal(int amount) {
    health += amount;
    System.out.println("Current health:" + health);
  }

  /**
   * @param item
   */
  //open closed principle, can add any consumable item such as opotion,elixir but not change anything else
  abstract void useItem(Consumable item);
}

class HealthPotion implements Consumable {

  public void drink(GameCharacter character) {
    System.out.println("The " + character.name + " drinks health potion");
    character.heal(40);
  }
}

class PowerElixir implements Consumable {

  public void drink(GameCharacter character) {
    character.baseAttackPower += 35;
    System.out.println(
      "The " +
        character.name +
        "vdrinks elixir and base attack power is increased to" +
        character.baseAttackPower
    );
  }
}

class Mage extends GameCharacter {

  //derived classes maintain functionality instead of breaking it
  Mage(String name, int health, int baseAttackPower) {
    this.name = name;
    this.health = health;
    this.baseAttackPower = baseAttackPower;
  }

  @Override
  void useItem(Consumable item) {
    item.drink(this);
  }

  public void attack() {
    System.out.println(
      name + " attacks using a staff . Attack power is " + baseAttackPower
    );
  }

  public void defend() {
    System.out.println(name + " defends using a barrier");
  }
}

class Warrior extends GameCharacter {

  Warrior(String name, int health, int baseAttackPower) {
    this.name = name;
    this.health = health;
    this.baseAttackPower = baseAttackPower;
  }

  @Override
  void useItem(Consumable item) {
    item.drink(this);
  }

  public void attack() {
    System.out.println(
      name + " attacks using a rapier. Attack power is " + baseAttackPower
    );
  }

  public void defend() {
    System.out.println(name + " defends using a shield");
  }
}

class Archer extends GameCharacter {

  Archer(String name, int health, int baseAttackPower) {
    this.name = name;
    this.health = health;
    this.baseAttackPower = baseAttackPower;
  }

  @Override
  void useItem(Consumable item) {
    item.drink(this);
  }

  public void attack() {
    System.out.println(
      name +
        " attacks using a bow and arrow. Attack power is " +
        baseAttackPower
    );
  }

  public void defend() {
    System.out.println(name + " defends using a ramp");
  }
}

public class Fantasy_Main {

  public static void performAttack(
    GameCharacter attacker,
    GameCharacter defender
  ) {
    attacker.attack();
    defender.takeDamage(attacker.baseAttackPower);
  }

  public static void performDefense(GameCharacter character) {
    character.defend();
  }

  public static void performMultipleAttack(
    GameCharacter attacker,
    GameCharacter... defender
  ) {
    attacker.attack();
    for (GameCharacter defenders : defender) {
      defenders.takeDamage(attacker.baseAttackPower-30);
    }
  }

  public static GameCharacter chooseTarget(
    Scanner sc,
    GameCharacter... characters
  ) {
    System.out.println("Choose target to attack:");
    for (int i = 0; i < characters.length; i++) {
      System.out.println(
        (i + 1) +
          ". " +
          characters[i].name +
          " (HP: " +
          characters[i].health +
          ")"
      );
    }
    int choice = sc.nextInt();
    return characters[choice - 1];
  }
public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  Warrior w = new Warrior("Warrior", 285, 100);
  Mage m = new Mage("Mage", 220, 70);
  Archer a = new Archer("Archer", 200, 65);
  HealthPotion potion = new HealthPotion();
  PowerElixir elixir = new PowerElixir();

  GameCharacter[] allCharacters = { w, m, a };
  while (true) {
    for (GameCharacter current : allCharacters) {
      if (current.health <= 0) continue;

      List<GameCharacter> enemies = new ArrayList<>();
      for (GameCharacter c : allCharacters) {
        if (c != current && c.health > 0) {
          enemies.add(c);
        }
      }
      if (enemies.isEmpty()) {
        System.out.println(current.name + "wins");
        return;
      }
      System.out.println("\n" + current.name + "choose");
      System.out.println(
        "Options 1.attack 2.defend 3.Elixir 4.Potion 5.Multi Attack"
      );
      int choice = sc.nextInt();
      GameCharacter target;
      switch (choice) {
        case 1:
          target = chooseTarget(sc, enemies.toArray(new GameCharacter[0]));
          performAttack(current, target);
          if (target.health <= 0) {
            System.out.println(target.name + " Defeated Game Over");
            return;
          }
          break;
        case 2:
          performDefense(current);
          break;
        case 3:
          current.useItem(elixir);
          break;
        case 4:
          current.useItem(potion);
          break;
        case 5:
          performMultipleAttack(current, enemies.toArray(new GameCharacter[0]));
          for (GameCharacter e : enemies) {
            if (e.health < 0) {
              System.out.println(e.name + "is defeated");
              return;
            }
        }
        break;
          
        default:
          System.out.println("Invalid Choice");
          return;
      }
      System.out.println("Current status of Health");
      for (GameCharacter c : allCharacters) {
        System.out.println(c.name + ":" + c.health);
      }
    }
  }
}
}
