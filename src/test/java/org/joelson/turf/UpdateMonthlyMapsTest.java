package org.joelson.turf;

import org.joelson.turf.warded.HeatmapTest;
import org.joelson.turf.warded.MonthlyCircleVisits;
import org.joelson.turf.warded.MonthlyVisitTest;
import org.joelson.turf.warded.TakeDistributionTest;
import org.joelson.turf.warded.TakenZoneTest;
import org.joelson.turf.warded.UntakenStockholmZoneTest;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class UpdateMonthlyMapsTest {

    @Test
    public void updateMonthlyVisitsMapsTest() throws IOException {
        new TakenZoneTest().verifyTakenZonesTest();
        new UntakenStockholmZoneTest().generateStockholmTakeMap();
        new MonthlyVisitTest().combinedCircleWardedVisitHeatmapTest();
        new TakeDistributionTest().circleVisitTakeDistributionTest();
        new TakenZoneTest().takenStockholmPurpleTest();
        new HeatmapTest().circleVisitsHeatmap();
        MonthlyCircleVisits.createVisitsBaseFile();
    }
}
