package org.fog.smarthealth;

import org.fog.entities.Actuator;
import org.fog.entities.FogDevice;
import org.fog.entities.Sensor;
import org.fog.utils.distribution.DeterministicDistribution;

import java.util.ArrayList;
import java.util.List;

public class SensorActuatorSetup {

    public static List<Sensor> createSensors(List<FogDevice> devices, String appId) {
        List<Sensor> sensors = new ArrayList<>();
        int userId = 1;

        for (FogDevice device : devices) {
            if (device.getName().startsWith("iot")) {
                // Create heart rate sensor for each IoT device
                Sensor sensor = new Sensor(
                        "sensor-" + device.getName(),
                        "SENSOR",           // Matches AppEdge source in ApplicationSetup
                        userId,
                        appId,
                        new DeterministicDistribution(5.0) // emits every 5 seconds
                );
                sensor.setGatewayDeviceId(device.getId());  // Link sensor to IoT device
                sensor.setLatency(1.0);   // Network latency
                sensors.add(sensor);
            }
        }

        return sensors;
    }

    public static List<Actuator> createActuators(List<FogDevice> devices, String appId) {
        List<Actuator> actuators = new ArrayList<>();
        int userId = 1;

        for (FogDevice device : devices) {
            if (device.getName().startsWith("iot")) {
                Actuator actuator = new Actuator(
                        "actuator-" + device.getName(),
                        userId,
                        appId,
                        "ACTUATOR"          // Matches AppEdge destination
                );
                actuator.setGatewayDeviceId(device.getId());
                actuator.setLatency(1.0);
                actuators.add(actuator);
            }
        }

        return actuators;
    }
}
