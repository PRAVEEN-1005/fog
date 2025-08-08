package org.fog.smarthealth;

import org.cloudbus.cloudsim.Storage;
import org.fog.entities.FogDevice;
import org.fog.entities.FogDeviceCharacteristics;
import org.fog.policy.AppModuleAllocationPolicy;
import org.fog.scheduler.StreamOperatorScheduler;
import org.fog.utils.FogLinearPowerModel;
import org.fog.utils.FogUtils;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class FogDeviceSetup {

    public static List<FogDevice> createDevices() {
        List<FogDevice> devices = new ArrayList<>();

        // Level 0: Cloud Device
        FogDevice cloud = createFogDevice("cloud", 10000, 8000, 100, 10000, 0, 0.01, 100, 50);
        cloud.setParentId(-1);

        // Level 1: Fog Nodes
        FogDevice fog1 = createFogDevice("fog-1", 4000, 4000, 100, 8000, 1, 0.0, 70, 40);
        fog1.setParentId(cloud.getId());
        fog1.setUplinkLatency(50);

        FogDevice fog2 = createFogDevice("fog-2", 4000, 4000, 100, 8000, 1, 0.0, 70, 40);
        fog2.setParentId(cloud.getId());
        fog2.setUplinkLatency(50);

        // Level 2: IoT Edge Devices
        FogDevice iot1 = createFogDevice("iot-1", 1000, 512, 1000, 1000, 2, 0.0, 20, 10);
        iot1.setParentId(fog1.getId());
        iot1.setUplinkLatency(5);

        FogDevice iot2 = createFogDevice("iot-2", 1000, 512, 1000, 1000, 2, 0.0, 20, 10);
        iot2.setParentId(fog2.getId());
        iot2.setUplinkLatency(5);

        devices.add(cloud);
        devices.add(fog1);
        devices.add(fog2);
        devices.add(iot1);
        devices.add(iot2);

        return devices;
    }

    private static FogDevice createFogDevice(String name, long mips, int ram, long upBw, long downBw,
                                             int level, double ratePerMips, double busyPower, double idlePower) {

        List<org.cloudbus.cloudsim.Pe> peList = new ArrayList<>();
        peList.add(new org.cloudbus.cloudsim.Pe(0, new org.cloudbus.cloudsim.provisioners.PeProvisionerSimple(mips)));

        int hostId = FogUtils.generateEntityId();
        long storage = 1000000;
        int bw = 10000;

        org.cloudbus.cloudsim.power.PowerHost host = new org.cloudbus.cloudsim.power.PowerHost(
                hostId,
                new org.cloudbus.cloudsim.provisioners.RamProvisionerSimple(ram),
                new org.cloudbus.cloudsim.provisioners.BwProvisionerSimple(bw),
                storage,
                peList,
                new StreamOperatorScheduler(peList),
                new FogLinearPowerModel(busyPower, idlePower)
        );

        List<org.cloudbus.cloudsim.Host> hostList = new ArrayList<>();
        hostList.add(host);

        FogDeviceCharacteristics characteristics = new FogDeviceCharacteristics(
                "x86", "Linux", "Xen", host, 10.0, 3.0, 0.05, 0.001, 0.0);

        FogDevice device = null;
        try {
            device = new FogDevice(name, characteristics,
                    new AppModuleAllocationPolicy(hostList),
                    new LinkedList<Storage>(), 10,
                    upBw, downBw, 0, ratePerMips);
        } catch (Exception e) {
            e.printStackTrace();
        }

        device.setLevel(level);
        return device;
    }
}
