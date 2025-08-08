package org.fog.smarthealth;

import org.cloudbus.cloudsim.core.CloudSim;
import org.fog.application.Application;
import org.fog.entities.Actuator;
import org.fog.entities.FogDevice;
import org.fog.entities.Sensor;
import org.fog.placement.Controller;
import org.fog.placement.ModuleMapping;
import org.fog.placement.ModulePlacementMapping;

import java.util.List;

public class MainSimulation {

    public static void main(String[] args) {

        try {
            System.out.println("Initialising Smart Healthcare Simulation...");

            // Step 1: Initialize CloudSim
            int numUsers = 1;
            CloudSim.init(numUsers, null, false);

            String appId = "smart_healthcare";

            // Step 2: Create devices
            List<FogDevice> devices = FogDeviceSetup.createDevices();

            // Step 3: Define application
            Application application = ApplicationSetup.createApplication(appId);

            // Step 4: Setup sensors and actuators
            List<Sensor> sensors = SensorActuatorSetup.createSensors(devices, appId);
            List<Actuator> actuators = SensorActuatorSetup.createActuators(devices, appId);

            // Step 5: Module placement using OLB
            ModuleMapping moduleMapping = OLBPlacement.placeModules(devices, application);

            // Step 6: Controller setup
            Controller controller = new Controller("master-controller", devices, sensors, actuators);
            controller.submitApplication(application, new ModulePlacementMapping(devices, application, moduleMapping));

            // Step 7: Run simulation
            long startRealTime = System.currentTimeMillis();

            CloudSim.startSimulation();
            CloudSim.stopSimulation();

            long endRealTime = System.currentTimeMillis();

            // Step 8: Log final report
            System.out.println(" Actual Simulation Duration: " + (endRealTime - startRealTime) + " ms");
            System.out.println(" Smart Healthcare Simulation Finished Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println(" Error during simulation.");
        }
    }
}
