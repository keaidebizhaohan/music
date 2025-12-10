package com.reward_project.music.util;

import org.locationtech.jts.geom.Coordinate;

import java.util.ArrayList;
import java.util.List;


/**
 * 将折线中所有直角拐点替换为圆弧段的工具类。
 *
 * @author bizhaohan
 * @version 1.0
 * @company xxxx
 * @date 2025/12/09
 */
public class GeoUtil {

    /**
     * 给定三点 P0-P1-P2，在拐角 P1 处生成一段小圆弧，
     * 返回的结果中会保留 P0 和 P2：
     *   [ P0, 弧线若干点..., P2 ]
     *
     * 参数 offset 表示：在两条边上各退多少距离作为圆弧的切点。
     * offset 越小，圆角越“紧”，越接近你画的第三种效果。
     *
     * @param p0      拐角前一点
     * @param p1      拐角顶点
     * @param p2      拐角后一点
     * @param offset  沿两条边各退的距离（单位与坐标一致：米/经纬度等）
     * @param segments 圆弧分成多少段，越大越平滑
     * @return [P0, 弧线点..., P2]；如果无法构造（如几乎成直线），返回 null
     */
    /**
     * 单个拐点圆角化：
     *  - 输入三个点 P0-P1-P2
     *  - 如果 P1 近似直角拐点，就在两条边上各退 offset，构造一个小圆弧
     *  - 返回 [P0, 弧线若干点..., P2]
     *  - 如果不是直角，返回 null（外层逻辑保持原折线不变）
     */
    public static List<Coordinate> buildCornerArcKeepEnds(Coordinate p0,
                                                          Coordinate p1,
                                                          Coordinate p2,
                                                          double offset,
                                                          int segments) {

        double v1x = p1.x - p0.x;
        double v1y = p1.y - p0.y;
        double v2x = p2.x - p1.x;
        double v2y = p2.y - p1.y;

        double len1 = Math.hypot(v1x, v1y);
        double len2 = Math.hypot(v2x, v2y);
        if (len1 == 0 || len2 == 0 || offset <= 0) {
            return null;
        }

        // 单位向量
        double u1x = v1x / len1;
        double u1y = v1y / len1;
        double u2x = v2x / len2;
        double u2y = v2y / len2;

        // 内部夹角：从 -u1 到 u2
        double ix = -u1x;
        double iy = -u1y;
        double jx = u2x;
        double jy = u2y;
        double cosTheta = ix * jx + iy * jy;
        if (cosTheta > 1.0) cosTheta = 1.0;
        if (cosTheta < -1.0) cosTheta = -1.0;
        double theta = Math.acos(cosTheta);   // 0 ~ π

        // 只处理“近似直角”的拐点（比如 70°~110°）
        double right = Math.PI / 2.0;
        double maxDiff = Math.toRadians(20);   // 允许偏差 ±20°
        if (theta < (right - maxDiff) || theta > (right + maxDiff)) {
            return null; // 不是直角拐点，不动
        }

        // 角度太极端也不处理
        if (theta < 1e-3 || Math.abs(theta - Math.PI) < 1e-3) {
            return null;
        }

        // 不要退太远，防止超过边长一半
        double maxOffset = Math.min(len1, len2) * 0.49;
        if (offset > maxOffset) offset = maxOffset;
        if (offset <= 0) return null;

        double halfTheta = theta / 2.0;
        double tanHalf = Math.tan(halfTheta);
        double sinHalf = Math.sin(halfTheta);
        if (Math.abs(tanHalf) < 1e-6 || Math.abs(sinHalf) < 1e-6) {
            return null;
        }

        // offset 已经给定 → 反推圆半径 r、圆心距 d
        double r = offset / tanHalf;
        double d = r / sinHalf;

        // 切点 Q1（沿 P0->P1 反方向退 offset）
        Coordinate q1 = new Coordinate(
                p1.x - u1x * offset,
                p1.y - u1y * offset
        );
        // 切点 Q2（沿 P1->P2 方向前进 offset）
        Coordinate q2 = new Coordinate(
                p1.x + u2x * offset,
                p1.y + u2y * offset
        );

        // 圆心在角平分线方向上：(-u1 + u2) 归一化后乘 d
        double mx = ix + jx;
        double my = iy + jy;
        double mlen = Math.hypot(mx, my);
        if (mlen == 0) return null;
        mx /= mlen;
        my /= mlen;

        double cx = p1.x + mx * d;
        double cy = p1.y + my * d;

        // 极角
        double angle1 = Math.atan2(q1.y - cy, q1.x - cx);
        double angle2 = Math.atan2(q2.y - cy, q2.x - cx);

        // 走最短弧
        double delta = angle2 - angle1;
        if (delta > Math.PI) {
            delta -= 2 * Math.PI;
        } else if (delta < -Math.PI) {
            delta += 2 * Math.PI;
        }

        if (segments < 1) segments = 1;

        List<Coordinate> res = new ArrayList<>();
        // 起点 P0 保留
        res.add(new Coordinate(p0.x, p0.y));

        // 插值出弧线点
        for (int i = 0; i <= segments; i++) {
            double t = (double) i / segments;
            double ang = angle1 + delta * t;
            double x = cx + r * Math.cos(ang);
            double y = cy + r * Math.sin(ang);

            // 防止重复点
            Coordinate last = res.get(res.size() - 1);
            if (Math.abs(last.x - x) < 1e-12 && Math.abs(last.y - y) < 1e-12) {
                continue;
            }
            res.add(new Coordinate(x, y));
        }

        // 保证弧最后一个点是 Q2
        res.set(res.size() - 1, q2);

        // 终点 P2 保留
        res.add(new Coordinate(p2.x, p2.y));

        return res;
    }
    /**
     * 对一整条折线做圆角处理：
     *  - 输入：P0, P1, ..., Pn
     *  - 所有“近似直角”的 P[i] 都会被一个小圆角替代
     *  - P0、Pn 保留不动
     *
     * @param coords   原始折线点列表
     * @param offset   沿两条边各退多少距离（控制圆角大小）
     * @param segments 每个圆角分成多少段
     * @return         新折线点列表
     */
    public static List<Coordinate> roundPolylineRightAngles(List<Coordinate> coords,
                                                            double offset,
                                                            int segments) {
        if (coords == null || coords.size() < 3) {
            return coords == null ? null : new ArrayList<>(coords);
        }

        List<Coordinate> result = new ArrayList<>();
        // 起点保留
        result.add(new Coordinate(coords.get(0).x, coords.get(0).y));

        // 中间的每一个点都当成拐点试一试
        for (int i = 1; i < coords.size() - 1; i++) {
            Coordinate p0 = coords.get(i - 1);
            Coordinate p1 = coords.get(i);
            Coordinate p2 = coords.get(i + 1);

            List<Coordinate> arc =
                    buildCornerArcKeepEnds(p0, p1, p2, offset, segments);

            if (arc == null) {
                // 不是直角（或构造失败），原样保留这个点
                result.add(new Coordinate(p1.x, p1.y));
            } else {
                // arc = [P0, 弧点..., P2]，我们只要中间那段（去掉 P0、P2）
                for (int k = 1; k < arc.size() - 1; k++) {
                    Coordinate c = arc.get(k);
                    Coordinate last = result.get(result.size() - 1);
                    if (Math.abs(last.x - c.x) < 1e-12 &&
                            Math.abs(last.y - c.y) < 1e-12) {
                        continue;
                    }
                    result.add(new Coordinate(c.x, c.y));
                }
            }
        }

        // 终点保留
        Coordinate last = coords.get(coords.size() - 1);
        result.add(new Coordinate(last.x, last.y));

        return result;
    }


}
