package androidx.test.core.view;

import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class PointerCoordsBuilder {
    private float orientation;
    private float toolMajor;
    private float toolMinor;
    private float touchMajor;
    private float touchMinor;

    /* renamed from: x */
    private float f1830x = 0.0f;

    /* renamed from: y */
    private float f1831y = 0.0f;
    private float pressure = 1.0f;
    private float size = 1.0f;

    public static PointerCoordsBuilder newBuilder() {
        return new PointerCoordsBuilder();
    }

    public MotionEvent.PointerCoords build() {
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.x = this.f1830x;
        pointerCoords.y = this.f1831y;
        pointerCoords.pressure = this.pressure;
        pointerCoords.size = this.size;
        pointerCoords.touchMajor = this.touchMajor;
        pointerCoords.touchMinor = this.touchMinor;
        pointerCoords.toolMajor = this.toolMajor;
        pointerCoords.toolMinor = this.toolMinor;
        pointerCoords.orientation = this.orientation;
        return pointerCoords;
    }

    public PointerCoordsBuilder setCoords(float x11, float y11) {
        this.f1830x = x11;
        this.f1831y = y11;
        return this;
    }

    public PointerCoordsBuilder setOrientation(float orientation) {
        this.orientation = orientation;
        return this;
    }

    public PointerCoordsBuilder setPressure(float pressure) {
        this.pressure = pressure;
        return this;
    }

    public PointerCoordsBuilder setSize(float size) {
        this.size = size;
        return this;
    }

    public PointerCoordsBuilder setTool(float toolMajor, float toolMinor) {
        this.toolMajor = toolMajor;
        this.toolMinor = toolMinor;
        return this;
    }

    public PointerCoordsBuilder setTouch(float touchMajor, float touchMinor) {
        this.touchMajor = touchMajor;
        this.touchMinor = touchMinor;
        return this;
    }

    private PointerCoordsBuilder() {
    }
}
