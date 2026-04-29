package anet.channel.monitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2462f {

    /* renamed from: b */
    protected long f1453b;

    /* renamed from: c */
    private final double f1454c = 40.0d;

    /* renamed from: a */
    boolean f1452a = false;

    /* renamed from: d */
    private boolean f1455d = true;

    /* renamed from: a */
    public int m1541a() {
        return 0;
    }

    /* renamed from: a */
    public boolean m1542a(double d10) {
        return d10 < 40.0d;
    }

    /* renamed from: b */
    public final boolean m1543b() {
        if (!this.f1455d) {
            return false;
        }
        if (System.currentTimeMillis() - this.f1453b <= m1541a() * 1000) {
            return true;
        }
        this.f1455d = false;
        return false;
    }
}
