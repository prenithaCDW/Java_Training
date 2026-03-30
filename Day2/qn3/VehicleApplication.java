package qn3;
/** 
 * Abstract class Vehicle containg brand and model
 */
abstract class Vehicle {
  String brand;
  String model;
  Vehicle(String brand, String model) {
    this.brand = brand;
    this.model = model;
  }
  /** 
   * @return String
   */
  public String getBrand() {
    return brand;
}
  /** 
   * @param brand
   */
  public void setBrand(String brand) {
    this.brand = brand;
  }
  /** 
   * @return String
   */
  public String getModel() {
    return model;
  }
  /** 
   * @param model
   */
  public void setModel(String model) {
    this.model = model;
  }
  abstract void displayInfo();
}
/** 
 * Abstract class Car containg fuelType and seatingCapacity
 */
abstract class Car extends Vehicle {
  String fuelType;
  int seatingCapacity;

  Car(String brand, String model, String fuelType, int seatingCapacity) {
    super(brand, model);
    this.fuelType = fuelType;
    this.seatingCapacity = seatingCapacity;
  }

  public String getFuelType() {
    return fuelType;
}

  public void setFuelType(String fuelType) {
    this.fuelType = fuelType;
  }

  public int getSeatingCapacity() {
    return seatingCapacity;
  }

  public void setSeatingCapacity(int seatingCapacity) {
    this.seatingCapacity = seatingCapacity;
  }

  @Override
  void displayInfo() {
    System.out.println(
      "Brand: " +
        brand +
        "\nModel: " +
        model +
        "\nFuel Type: " +
        fuelType +
        "\nSeating Capacity: " +
        seatingCapacity
    );
  }
}
/** 
 * class ElectricCar containg batteryCapacity and drivingRange
 */
class ElectricCar extends Car {
  private int batteryCapacity;
  private int drivingRange;

  ElectricCar(
    String brand,
    String model,
    int batteryCapacity,
    int drivingRange
  ) {
    super(brand, model, "Electric", 4); // default seating 4 for electric car
    this.batteryCapacity = batteryCapacity;
    this.drivingRange = drivingRange;
  }

  public int getBatteryCapacity() {
    return batteryCapacity;
}

  public void setBatteryCapacity(int batteryCapacity) {
    this.batteryCapacity = batteryCapacity;
  }

  public int getDrivingRange() {
    return drivingRange;
  }

  public void setDrivingRange(int drivingRange) {
    this.drivingRange = drivingRange;
  }

  @Override
  void displayInfo() {
    super.displayInfo();
    System.out.println(
      "Battery Capacity: " +
        batteryCapacity +
        " kWh\nDriving Range: " +
        drivingRange +
        " km\n"
    );
  }
}
/** 
 * class EngineCar containg fuelCapacity and mileage
 */
class EngineCar extends Car {
  int fuelCapacity;
  int mileage;

  public int getFuelCapacity() {
    return fuelCapacity;
}

  public void setFuelCapacity(int fuelCapacity) {
    this.fuelCapacity = fuelCapacity;
  }

  public int getMileage() {
    return mileage;
}

  public void setMileage(int mileage) {
    this.mileage = mileage;
  }

  EngineCar(
    String brand,
    String model,
    int seatingCapacity,
    int fuelCapacity,
    int mileage
  ) {
    super(brand, model, "Petrol", seatingCapacity);
    this.fuelCapacity = fuelCapacity;
    this.mileage = mileage;
  }

  @Override
  void displayInfo() {
    super.displayInfo();
    System.out.println(
      "Fuel Capacity: " +
        fuelCapacity +
        " liters\nMileage: " +
        mileage +
        " km/l\n"
    );
  }
}

class VehicleApplication {
  public static void main(String[] args) {
    ElectricCar electricCar = new ElectricCar("Tesla", "Model 3", 75, 350);
    electricCar.displayInfo();
    EngineCar engineCar = new EngineCar("Toyota", "Corolla", 5, 50, 15);
    engineCar.displayInfo();
  }
}
