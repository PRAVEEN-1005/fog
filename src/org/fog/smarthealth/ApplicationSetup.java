package org.fog.smarthealth;

import org.fog.application.AppEdge;
import org.fog.application.AppLoop;
import org.fog.application.Application;
import org.fog.application.selectivity.FractionalSelectivity;
import org.fog.entities.Tuple;

import java.util.ArrayList;
import java.util.List;

public class ApplicationSetup {

    public static Application createApplication(String appId) {

        Application app = Application.createApplication(appId, 1);  // userId = 1

        // 1. Define application modules
        app.addAppModule("monitor", 10);    // Light module (fog/IoT)
        app.addAppModule("analyzer", 20);   // Heavy module (fog/cloud)

        // 2. Define tuple flow between modules
        app.addAppEdge("SENSOR", "monitor", 1000, 200, "HeartRateData", Tuple.UP, AppEdge.SENSOR);
        app.addAppEdge("monitor", "analyzer", 1500, 400, "AnalyzedData", Tuple.UP, AppEdge.MODULE);
        app.addAppEdge("analyzer", "ACTUATOR", 500, 100, "Alert", Tuple.DOWN, AppEdge.ACTUATOR);

        // 3. Define processing logic at each module
        app.addTupleMapping("monitor", "HeartRateData", "AnalyzedData", new FractionalSelectivity(1.0));
        app.addTupleMapping("analyzer", "AnalyzedData", "Alert", new FractionalSelectivity(0.5));

        // 4. Define processing loop for monitoring delay
        List<AppLoop> loops = new ArrayList<>();
        loops.add(new AppLoop(new ArrayList<String>() {{
            add("monitor");
            add("analyzer");
        }}));
        app.setLoops(loops);

        return app;
    }
}
