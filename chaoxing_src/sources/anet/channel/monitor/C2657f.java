package anet.channel.monitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2657f {

    /* renamed from: b */
    protected long f2183b;

    /* renamed from: c */
    private final double f2184c = 40.0d;

    /* renamed from: a */
    boolean f2182a = false;

    /* renamed from: d */
    private boolean f2185d = true;

    /* renamed from: a */
    public int m2477a() {
        return 0;
    }

    /* renamed from: a */
    public boolean m2478a(double d11) {
        return d11 < 40.0d;
    }

    /* renamed from: b */
    public final boolean m2479b() {
        if (!this.f2185d) {
            return false;
        }
        if (System.currentTimeMillis() - this.f2183b <= m2477a() * 1000) {
            return true;
        }
        this.f2185d = false;
        return false;
    }
}
