package anet.channel.monitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public enum NetworkSpeed {
    Slow("弱网络", 1),
    Fast("强网络", 5);


    /* renamed from: a */
    private final String f2146a;

    /* renamed from: b */
    private final int f2147b;

    public static NetworkSpeed valueOfCode(int i11) {
        return i11 == 1 ? Slow : Fast;
    }

    public int getCode() {
        return this.f2147b;
    }

    public String getDesc() {
        return this.f2146a;
    }

    NetworkSpeed(String str, int i11) {
        this.f2146a = str;
        this.f2147b = i11;
    }
}
