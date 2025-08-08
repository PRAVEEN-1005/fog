# Fog-Based Smart Healthcare Simulation using iFogSim

This project simulates a fog computing architecture for healthcare monitoring using the Optimized Load Balancing (OLB) algorithm. The simulation was designed using iFogSim and demonstrates how fog nodes can process patient data locally to reduce latency, energy consumption, and cloud cost.

## Setup Instructions

1. Ensure **Java JDK 1.8** (or later) is installed.
2. Open the project folder using **IntelliJ IDEA** or **Eclipse IDE**.
3. Make sure all Java source files are placed under:  
   `src/org/fog/smarthealth/`
4. Compile and run `MainSimulation.java` to start the simulation.

## Folder Structure

- `ApplicationSetup.java` – Defines application modules and logic
- `FogDeviceSetup.java` – Configures fog nodes and their capacities
- `OLBPlacement.java` – Implements the Optimized Load Balancing logic
- `SensorActuatorSetup.java` – Sets up sensors and actuators
- `MainSimulation.java` – Entry point to run the simulation

## Requirements

- Java JDK 1.8 or later
- IntelliJ IDEA or Eclipse IDE
- Operating System: Windows or Linux
- iFogSim library integrated in the project structure
