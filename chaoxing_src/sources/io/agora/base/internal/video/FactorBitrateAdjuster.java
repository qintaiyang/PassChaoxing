package io.agora.base.internal.video;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class FactorBitrateAdjuster extends BaseBitrateAdjuster {
    public static final int FACTOR_BASE = 1000;
    public static final int FACTOR_LEVEL1 = 950;
    private int factorLevel;

    private double getBitrateAdjustmentScale() {
        return this.factorLevel / 1000.0d;
    }

    public FactorBitrateAdjuster(int i11) {
        this.factorLevel = 1000;
        if (i11 == 950) {
            this.factorLevel = FACTOR_LEVEL1;
        }
    }

    @Override // io.agora.base.internal.video.BaseBitrateAdjuster, io.agora.base.internal.video.BitrateAdjuster
    public void setTargets(int i11, int i12) {
        super.setTargets(i11, i12);
        this.targetBitrateBps = (int) (this.targetBitrateBps * getBitrateAdjustmentScale());
    }
}
