package com.reward_project.music.util;

import org.junit.jupiter.api.Test;
import org.locationtech.jts.geom.Coordinate;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GeoUtilTest {

    @Test
    void buildCornerArcKeepEnds() {
        Coordinate p0 = new Coordinate(116.322011, 39.961802);
        Coordinate p1 = new Coordinate(116.352081, 39.961802);
        Coordinate p2 = new Coordinate(116.352081, 39.951393);

        // 沿两条边各退多少「度」：这里先试 0.001，看效果再调
        double offset = 0.001;
        int segments = 8;

        List<Coordinate> res =
                GeoUtil.buildCornerArcKeepEnds(p0, p1, p2, offset, segments);

        assertNotNull(res);
        assertTrue(res.size() > 3, "有弧线点，数量应大于 3");

        // 起点终点必须是 P0 / P2
        assertEquals(p0.x, res.get(0).x);
        assertEquals(p0.y, res.get(0).y);
        Coordinate last = res.get(res.size() - 1);
        assertEquals(p2.x, last.x);
        assertEquals(p2.y, last.y);

        // 打印成 GeoJSON coordinates，直接复制去 L7 看效果
        System.out.println("\"coordinates\": [");
        for (int i = 0; i < res.size(); i++) {
            Coordinate c = res.get(i);
            String line = String.format("  [%.6f, %.6f]", c.x, c.y);
            if (i != res.size() - 1) line += ",";
            System.out.println(line);
        }
        System.out.println("]");
    }
    @Test
    void roundPolylineRightAnglesTest() {
        List<Coordinate> coords = new ArrayList<>();
        coords.add(new Coordinate(116.322011, 39.961802)); // 起点
        coords.add(new Coordinate(116.352081, 39.961802)); // 直角1
        coords.add(new Coordinate(116.352081, 39.951393)); // 直角2
        coords.add(new Coordinate(116.360000, 39.951393)); // 再来一个直角
        // ... 可以继续加更多点

        double offset = 0.0008;  // 圆角“很小”，像你第三张图那种
        int segments = 8;

        List<Coordinate> result =
                GeoUtil.roundPolylineRightAngles(coords, offset, segments);

        // 打印成 GeoJSON coordinates，直接复制到 L7 里看
        System.out.println("\"coordinates\": [");
        for (int i = 0; i < result.size(); i++) {
            Coordinate c = result.get(i);
            String line = String.format("  [%.6f, %.6f]", c.x, c.y);
            if (i != result.size() - 1) line += ",";
            System.out.println(line);
        }
        System.out.println("]");
    }


}
