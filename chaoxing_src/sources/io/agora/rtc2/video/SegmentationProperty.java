package io.agora.rtc2.video;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SegmentationProperty {
    public static final int SEG_MODEL_AI = 1;
    public static final int SEG_MODEL_GREEN = 2;
    public float greenCapacity;
    public int modelType;

    public SegmentationProperty() {
        this.modelType = 1;
        this.greenCapacity = 0.5f;
    }

    public SegmentationProperty(int modelType, float greenCapacity) {
        this.modelType = modelType;
        this.greenCapacity = greenCapacity;
    }
}
