package androidx.test.core.view;

import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class PointerPropertiesBuilder {

    /* renamed from: id */
    private int f1832id;
    private int toolType;

    public static PointerPropertiesBuilder newBuilder() {
        return new PointerPropertiesBuilder();
    }

    public MotionEvent.PointerProperties build() {
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = this.f1832id;
        pointerProperties.toolType = this.toolType;
        return pointerProperties;
    }

    public PointerPropertiesBuilder setId(int id2) {
        this.f1832id = id2;
        return this;
    }

    public PointerPropertiesBuilder setToolType(int toolType) {
        this.toolType = toolType;
        return this;
    }

    private PointerPropertiesBuilder() {
    }
}
