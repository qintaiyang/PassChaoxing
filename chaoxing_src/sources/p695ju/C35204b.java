package p695ju;

import android.content.Context;
import com.chaoxing.xingyun.apm.monitor.performance.C25190a;
import p898qu.C39325b;
import p898qu.InterfaceC39324a;
import p969tu.C40356c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ju.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35204b {

    /* renamed from: f */
    public static final C35204b f133031f = new C35204b();

    /* renamed from: a */
    public Context f133032a;

    /* renamed from: b */
    public boolean f133033b;

    /* renamed from: c */
    public String f133034c = "";

    /* renamed from: d */
    public boolean f133035d;

    /* renamed from: e */
    public InterfaceC35205c f133036e;

    /* renamed from: b */
    public static InterfaceC35205c m140025b() {
        return f133031f.f133036e;
    }

    /* renamed from: c */
    public static boolean m140026c() {
        return f133031f.f133035d;
    }

    /* renamed from: d */
    public static Context m140027d() {
        return f133031f.f133032a;
    }

    /* renamed from: e */
    public static String m140028e() {
        return f133031f.f133034c;
    }

    /* renamed from: f */
    public static boolean m140029f() {
        return f133031f.f133033b;
    }

    /* renamed from: m */
    public static C35204b m140030m(Context context) {
        C35204b c35204b = f133031f;
        c35204b.f133032a = context.getApplicationContext();
        return c35204b;
    }

    /* renamed from: g */
    public C35204b m140031g(boolean isDebug) {
        f133031f.f133033b = isDebug;
        return this;
    }

    /* renamed from: h */
    public C35204b m140032h(String deviceId) {
        f133031f.f133034c = deviceId;
        return this;
    }

    /* renamed from: i */
    public C35204b m140033i(boolean enableMonitorNet) {
        this.f133035d = enableMonitorNet;
        return this;
    }

    /* renamed from: k */
    public C35204b m140035k(InterfaceC35205c callback) {
        this.f133036e = callback;
        return this;
    }

    /* renamed from: l */
    public void m140036l() {
        new Thread(new Runnable() { // from class: ju.a
            @Override // java.lang.Runnable
            public final void run() {
                C35204b.m140024a(this.f133030a);
            }
        }).start();
    }

    /* renamed from: a */
    public static /* synthetic */ void m140024a(C35204b c35204b) {
        c35204b.getClass();
        C25190a.m102869a().m102873e();
        if (c35204b.f133035d) {
            C40356c.m163959g().m163962i();
        }
    }

    /* renamed from: j */
    public C35204b m140034j(InterfaceC39324a netFilter) {
        C39325b.m160054b().m160055a(netFilter);
        return this;
    }
}
