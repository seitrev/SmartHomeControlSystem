# Lab 06 – Smart Home Control System

## Description
This laboratory activity involves designing a simplified **Smart Home Management System** in Java.  
The system models different smart home devices, such as air conditioners, lamps, televisions, and microwaves, and demonstrates their interactions.  
The program emphasizes **polymorphism, method overriding, encapsulation**, and managing multiple objects through parent-type references.

---

## Objectives
- Implement method overriding to produce different behaviors in subclasses  
- Use polymorphic references (parent type → child object)  
- Demonstrate runtime polymorphism through dynamic binding  
- Use arrays or lists of a parent type to store different child objects

---

## Concepts Applied
- Inheritance and subclasses  
- Method overriding  
- Polymorphic references and dynamic binding  
- Arrays or lists of parent type to hold child objects  
- Encapsulation of attributes  
- Object-oriented modeling of real-world devices

---

## Project Structure
Lab06-SmartHome/
├── src/
│ ├── Device.java
│ ├── AirConditioner.java
│ ├── LampShade.java
│ ├── Television.java
│ ├── Microwave.java
│ └── SmartHome.java
└── README.md

---

### File Description
- **Device.java** – Base class for all smart home devices. Contains common attributes and methods for powering devices on/off and checking status.  
- **AirConditioner.java** – Subclass of `Device` with attributes for fan speed and temperature. Implements overridden methods to display status.  
- **LampShade.java** – Subclass of `Device` with brightness and light color attributes. Supports copying from another lamp object.  
- **Television.java** – Subclass of `Device` with channel and volume attributes. Implements status display and control.  
- **Microwave.java** – Subclass of `Device` with timer and temperature attributes. Displays device status.  
- **SmartHome.java** – Main program that:
  - Creates instances of each device  
  - Turns devices on/off using a polymorphic method  
  - Checks the number of devices currently powered on

---

## How to Run the Program
1. Save all device classes (`Device.java`, `AirConditioner.java`, `LampShade.java`, `Television.java`, `Microwave.java`) and `SmartHome.java` in the `src` folder.  
2. Open the project in a Java IDE (IntelliJ IDEA, Eclipse, or NetBeans).  
3. Run `SmartHome.java`.  
4. Observe device status updates, including turning devices on/off and reporting the number of devices powered on.

---

## System Features
- **Device Management**
  - Each device has encapsulated attributes with getters/setters  
  - Displays device status when turned on or after updating attributes  

- **Polymorphism and Overriding**
  - Base class `Device` methods are overridden in each subclass  
  - Allows each device type to behave differently while using a common interface  

- **Polymorphic Arrays**
  - Stores multiple devices in an array or list of type `Device`  
  - Methods operate on all devices regardless of specific subclass  

- **Device Control**
  - Turns all devices on or off through a single polymorphic method  
  - Counts and displays the number of devices currently powered on

---

## Notes
- Demonstrates runtime polymorphism and dynamic method binding  
- Encapsulation ensures device attributes are updated safely and displayed immediately  
- The system models real-world smart home operations, showing how different devices can be managed uniformly through a parent type
