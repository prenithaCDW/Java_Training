import java.util.ArrayList;
import java.util.Scanner;

interface ExtendedSecurity{
  
}
//BUILDER PATTERN
//product-object being built, builder->abstract interface, concrete builder->implements the builder steps
class SecuritySystem{

  //final to make it immutable
  private final boolean hasAlarm;
  private final int numberOfCameras;
  private final int numberOfSensors;

  /**
   * @return boolean
   */
  public boolean isHasAlarm() {
    return hasAlarm;
  }

  /**
   * @return int
   */
  public int getNumberOfCameras() {
    return numberOfCameras;
  }

  /**
   * @return int
   */
  public int getNumberOfSensors() {
    return numberOfSensors;
  }

  //private construcuctor copies values from builder into user,only ineer class can cal it so process is controlled
  SecuritySystem(Builder builder) {
    this.hasAlarm = builder.hasAlarm;
    this.numberOfCameras = builder.numberOfCameras;
    this.numberOfSensors = builder.numberOfSensors;
  }

  public void activate() {
    System.out.println("Base Security System Activated.");
  }

  //nesting class so only security system can use ,static ensures no user object to create builder
  
}

class Builder {

    boolean hasAlarm;
    int numberOfCameras;
    int numberOfSensors;

    public Builder alaram(boolean hasAlarm) {
      this.hasAlarm = hasAlarm;
      return this;
    }

    public Builder camera(int count) {
      this.numberOfCameras = count;
      return this;
    }

    public Builder sensor(int count) {
      this.numberOfSensors = count;
      return this;
    }

    public SecuritySystem build() {
      if (
        numberOfCameras < 0 || numberOfSensors < 0
      ) throw new IllegalArgumentException("Count cannot be negative");
      return new SecuritySystem(this);
    }

    @Override
    public String toString() {
      return (
        "Security System [hasAlarm=" +
        hasAlarm +
        ", numberOfCameras=" +
        numberOfCameras +
        ", numberOfSensors=" +
        numberOfSensors +
        "]"
      );
    }
  }

//FACTORY PATTERN
//product interface for factory class
interface Device {
  void turnOn();
  void turnOff();
}

//concrete product
class SmartLight implements Device {

  @Override
  public void turnOff() {
    System.out.println("Light turned OFF");
  }

  @Override
  public void turnOn() {
    System.out.println("Light turned ON");
  }

  public String toString() {
    return "SmartLight []";
  }
}

class SmartThermostat implements Device {

  @Override
  public void turnOff() {
    System.out.println("Thermostat turned OFF");
  }

  @Override
  public void turnOn() {
    System.out.println("Thermostat turned ON");
  }

  @Override
  public String toString() {
    return "SmartThermostat []";
  }
}

class SmartTelevision implements Device {

  @Override
  public void turnOff() {
    System.out.println("Television turned OFF");
  }

  @Override
  public void turnOn() {
    System.out.println("Television turned ON");
  }

  @Override
  public String toString() {
    return "SmartTelevision []";
  }
}

//creator
interface Factory {
  Device createDevice(String deviceType);
}

//Factory class->concrete creator
class DeviceFactory implements Factory {

  public Device createDevice(String deviceType) {
    if (deviceType == null) throw new IllegalArgumentException(
      "Device type cannot be null"
    );
    switch (deviceType.toLowerCase()) {
      case "light":
        return new SmartLight();
      case "thermostat":
        return new SmartThermostat();
      case "television":
        return new SmartTelevision();
      default:
        throw new IllegalArgumentException("Device is unkown in smart system");
    }
  }
}

//SINGLETON PATTERN
//Singleton class
class SmartHomeHub {

  //static so memory allocated only once
  private static SmartHomeHub smart_home_hub_instance;

  //iniitiaise construcotr so not default so only one instance
  private SmartHomeHub() {}

  //factory method to access singleton object
  public static SmartHomeHub getInstance() {
    if (smart_home_hub_instance == null) smart_home_hub_instance =
      new SmartHomeHub();
    return smart_home_hub_instance;
  }

  private ArrayList<Device> devices_array = new ArrayList<>();

  public ArrayList<Device> getDevices_array() {
    return devices_array;
  }

  public void addDevice(Device device) {
    if (device == null) {
      System.out.println("Cannot add null device");
      return;
    }
    devices_array.add(device);

    System.out.println(device + " is added to the Smart Home Hub");
  }

  SecuritySystem system;

  public void addSystem(SecuritySystem system) {
    this.system = system;
    System.out.println("Security System configured successfully.");
  }
}

public class SmartHome {

  private static final Scanner sc = new Scanner(System.in);

  public static void configureSystem(SmartHomeHub hub) {
    System.out.println("Give true or false for enabling alaram");
    boolean alaram = sc.nextBoolean();
    sc.nextLine();
    System.out.println("Give non negative number of alarms");
    int cameras = sc.nextInt();
    sc.nextLine();
    System.out.println("Give non negative number of sensors");
    int sensors = sc.nextInt();
    sc.nextLine();
    SecuritySystem sys = new Builder()
      .alaram(alaram)
      .camera(cameras)
      .sensor(sensors)
      .build();
    hub.addSystem(sys);
    System.out.println("System is configured");
  }

  public static void main(String[] args) {
    SmartHomeHub hub = SmartHomeHub.getInstance();
    Factory factory = new DeviceFactory();
    String input = "";
    while (true) {
      System.out.println(
        "Enter device to add in Smart Home: 1.Light 2:Thermostat 3: Television 4.Configure Security System 5.Automate 6.exit.\nChoose an option: "
      );
      input = sc.nextLine();

      switch (input) {
        case "1":
        case "Light":
          Device light = factory.createDevice("light");
          hub.addDevice(light);
          light.turnOn();
          light.turnOff();
          break;
        case "2":
        case "Thermostat":
          Device thermo = factory.createDevice("thermostat");
          hub.addDevice(thermo);
          thermo.turnOn();
          thermo.turnOff();
          break;
        case "3":
        case "Television":
          Device tv = factory.createDevice("television");
          hub.addDevice(tv);
          tv.turnOn();
          tv.turnOff();
          break;
        case "4":
        case "Configure Security System":
          configureSystem(hub);
          break;
        case "5":
        case "Automate":
          System.out.println("Automating all devices...");
          ArrayList<Device> allDevices = hub.getDevices_array();
          for (Device d : allDevices) {
            System.out.println("Operating " + d.toString());
            d.turnOn();
            d.turnOff();
          }
            break;
        case "6":
        case "exit":
          System.out.println("Exit the system");
          return;
        default:
          System.out.println("Options are not valid");
      }
    }
  }
}
