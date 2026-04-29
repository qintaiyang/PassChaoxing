package org.webrtc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class DynamicBitrateAdjuster extends BaseBitrateAdjuster {
    private static final double BITRATE_ADJUSTMENT_MAX_SCALE = 4.0d;
    private static final double BITRATE_ADJUSTMENT_SEC = 3.0d;
    private static final int BITRATE_ADJUSTMENT_STEPS = 20;
    private static final double BITS_PER_BYTE = 8.0d;
    private int bitrateAdjustmentScaleExp;
    private double deviationBytes;
    private double timeSinceLastAdjustmentMs;

    private double getBitrateAdjustmentScale() {
        return Math.pow(BITRATE_ADJUSTMENT_MAX_SCALE, this.bitrateAdjustmentScaleExp / 20.0d);
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public int getAdjustedBitrateBps() {
        return (int) (this.targetBitrateBps * getBitrateAdjustmentScale());
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void reportEncodedFrame(int i11) {
        int i12 = this.targetFps;
        if (i12 == 0) {
            return;
        }
        double d11 = this.targetBitrateBps / BITS_PER_BYTE;
        double d12 = i12;
        double d13 = this.deviationBytes + (i11 - (d11 / d12));
        this.deviationBytes = d13;
        this.timeSinceLastAdjustmentMs += 1000.0d / d12;
        double d14 = 3.0d * d11;
        double dMin = Math.min(d13, d14);
        this.deviationBytes = dMin;
        double dMax = Math.max(dMin, -d14);
        this.deviationBytes = dMax;
        if (this.timeSinceLastAdjustmentMs <= 3000.0d) {
            return;
        }
        if (dMax > d11) {
            int i13 = this.bitrateAdjustmentScaleExp - ((int) ((dMax / d11) + 0.5d));
            this.bitrateAdjustmentScaleExp = i13;
            this.bitrateAdjustmentScaleExp = Math.max(i13, -20);
            this.deviationBytes = d11;
        } else {
            double d15 = -d11;
            if (dMax < d15) {
                int i14 = this.bitrateAdjustmentScaleExp + ((int) (((-dMax) / d11) + 0.5d));
                this.bitrateAdjustmentScaleExp = i14;
                this.bitrateAdjustmentScaleExp = Math.min(i14, 20);
                this.deviationBytes = d15;
            }
        }
        this.timeSinceLastAdjustmentMs = 0.0d;
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void setTargets(int i11, int i12) {
        int i13 = this.targetBitrateBps;
        if (i13 > 0 && i11 < i13) {
            this.deviationBytes = (this.deviationBytes * i11) / i13;
        }
        super.setTargets(i11, i12);
    }
}
