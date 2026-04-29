package androidx.core.graphics;

import android.graphics.Point;
import android.graphics.PointF;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PointKt {
    public static final int component1(@NotNull Point point) {
        return point.x;
    }

    public static final int component2(@NotNull Point point) {
        return point.y;
    }

    @NotNull
    public static final Point div(@NotNull Point point, float f11) {
        return new Point(Math.round(point.x / f11), Math.round(point.y / f11));
    }

    @NotNull
    public static final Point minus(@NotNull Point point, @NotNull Point point2) {
        Point point3 = new Point(point.x, point.y);
        point3.offset(-point2.x, -point2.y);
        return point3;
    }

    @NotNull
    public static final Point plus(@NotNull Point point, @NotNull Point point2) {
        Point point3 = new Point(point.x, point.y);
        point3.offset(point2.x, point2.y);
        return point3;
    }

    @NotNull
    public static final Point times(@NotNull Point point, float f11) {
        return new Point(Math.round(point.x * f11), Math.round(point.y * f11));
    }

    @NotNull
    public static final Point unaryMinus(@NotNull Point point) {
        return new Point(-point.x, -point.y);
    }

    public static final float component1(@NotNull PointF pointF) {
        return pointF.x;
    }

    public static final float component2(@NotNull PointF pointF) {
        return pointF.y;
    }

    @NotNull
    public static final PointF div(@NotNull PointF pointF, float f11) {
        return new PointF(pointF.x / f11, pointF.y / f11);
    }

    @NotNull
    public static final PointF times(@NotNull PointF pointF, float f11) {
        return new PointF(pointF.x * f11, pointF.y * f11);
    }

    @NotNull
    public static final Point toPoint(@NotNull PointF pointF) {
        return new Point((int) pointF.x, (int) pointF.y);
    }

    @NotNull
    public static final PointF toPointF(@NotNull Point point) {
        return new PointF(point);
    }

    @NotNull
    public static final PointF unaryMinus(@NotNull PointF pointF) {
        return new PointF(-pointF.x, -pointF.y);
    }

    @NotNull
    public static final PointF minus(@NotNull PointF pointF, @NotNull PointF pointF2) {
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(-pointF2.x, -pointF2.y);
        return pointF3;
    }

    @NotNull
    public static final PointF plus(@NotNull PointF pointF, @NotNull PointF pointF2) {
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(pointF2.x, pointF2.y);
        return pointF3;
    }

    @NotNull
    public static final Point minus(@NotNull Point point, int i11) {
        Point point2 = new Point(point.x, point.y);
        int i12 = -i11;
        point2.offset(i12, i12);
        return point2;
    }

    @NotNull
    public static final Point plus(@NotNull Point point, int i11) {
        Point point2 = new Point(point.x, point.y);
        point2.offset(i11, i11);
        return point2;
    }

    @NotNull
    public static final PointF minus(@NotNull PointF pointF, float f11) {
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        float f12 = -f11;
        pointF2.offset(f12, f12);
        return pointF2;
    }

    @NotNull
    public static final PointF plus(@NotNull PointF pointF, float f11) {
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        pointF2.offset(f11, f11);
        return pointF2;
    }
}
