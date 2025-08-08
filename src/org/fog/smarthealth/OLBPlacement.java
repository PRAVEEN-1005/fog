package org.fog.smarthealth;

import org.fog.application.Application;
import org.fog.entities.FogDevice;
import org.fog.placement.ModuleMapping;

import java.util.List;

public class OLBPlacement {

    public static ModuleMapping placeModules(List<FogDevice> devices, Application app) {
        ModuleMapping mapping = ModuleMapping.createModuleMapping();

        // Assign monitor module to all IoT devices
        for (FogDevice device : devices) {
            if (device.getName().startsWith("iot")) {
                mapping.addModuleToDevice("monitor", device.getName());
            }
        }

//        Place "analyzer" module on the device with highest available MIPS among fog/cloud

        String bestDevice = null;
        int maxMips = -1;

        for (FogDevice device : devices) {
            if (device.getName().startsWith("fog") || device.getName().equals("cloud")) {
                int mips = device.getHost().getTotalMips();
                if (mips > maxMips) {
                    maxMips = mips;
                    bestDevice = device.getName();
                }
            }
        }

        if (bestDevice != null) {
            mapping.addModuleToDevice("analyzer", bestDevice);
        }

        return mapping;
    }
}
