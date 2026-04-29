package l10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l10.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37301i {
    private static final String TAG = "RKCloudRTCEngineRTCStats";
    private int nNetDelay;
    private int nRxBitrate;
    private int nRxPacketLossRate;
    private int nTxBitrate;
    private int nTxPacketLossRate;

    public C37301i(int i11, int i12, int i13, int i14, int i15) {
        this.nTxBitrate = i11;
        this.nRxBitrate = i12;
        this.nTxPacketLossRate = i13;
        this.nRxPacketLossRate = i14;
        this.nNetDelay = i15;
    }

    public int getnNetDelay() {
        return this.nNetDelay;
    }

    public int getnRxBitrate() {
        return this.nRxBitrate;
    }

    public int getnRxPacketLossRate() {
        return this.nRxPacketLossRate;
    }

    public int getnTxBitrate() {
        return this.nTxBitrate;
    }

    public int getnTxPacketLossRate() {
        return this.nTxPacketLossRate;
    }

    public void setnNetDelay(int i11) {
        this.nNetDelay = i11;
    }

    public void setnRxBitrate(int i11) {
        this.nRxBitrate = i11;
    }

    public void setnRxPacketLossRate(int i11) {
        this.nRxPacketLossRate = i11;
    }

    public void setnTxBitrate(int i11) {
        this.nTxBitrate = i11;
    }

    public void setnTxPacketLossRate(int i11) {
        this.nTxPacketLossRate = i11;
    }

    public String toString() {
        return "RKCloudRTCEngineRTCStats{nTxBitrate=" + this.nTxBitrate + ", nRxBitrate=" + this.nRxBitrate + ", nTxPacketLossRate=" + this.nTxPacketLossRate + ", nRxPacketLossRate=" + this.nRxPacketLossRate + ", nNetDelay=" + this.nNetDelay + '}';
    }

    public C37301i() {
    }
}
