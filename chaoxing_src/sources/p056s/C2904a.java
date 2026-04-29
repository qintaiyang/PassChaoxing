package p056s;

import android.content.Context;
import anet.channel.monitor.C2456a;
import anet.channel.monitor.C2457b;
import anet.channel.monitor.C2461f;
import anet.channel.monitor.INetworkQualityChangeListener;
import anet.channel.monitor.NetworkSpeed;
import anet.channel.util.ALog;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2904a {

    /* renamed from: a */
    public static final String f3870a = "anet.Monitor";

    /* renamed from: b */
    public static AtomicBoolean f3871b = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m4223a(INetworkQualityChangeListener iNetworkQualityChangeListener) {
        m4224b(iNetworkQualityChangeListener, null);
    }

    /* renamed from: c */
    public static NetworkSpeed m4225c() {
        NetworkSpeed networkSpeed = NetworkSpeed.Fast;
        try {
            return NetworkSpeed.valueOfCode(C2457b.m1529a().m1535b());
        } catch (Throwable th) {
            ALog.m1717e(f3870a, "getNetworkSpeed failed", null, th, new Object[0]);
            return networkSpeed;
        }
    }

    /* renamed from: f */
    public static synchronized void m4228f() {
        if (f3871b.compareAndSet(false, true)) {
            C2457b.m1529a().m1537d();
        }
    }

    @Deprecated
    /* renamed from: g */
    public static synchronized void m4229g(Context context) {
        m4228f();
    }

    /* renamed from: b */
    public static void m4224b(INetworkQualityChangeListener iNetworkQualityChangeListener, C2461f c2461f) {
        C2456a.m1524a().m1527a(iNetworkQualityChangeListener, c2461f);
    }

    /* renamed from: d */
    public static double m4226d() {
        return C2457b.m1529a().m1536c();
    }

    @Deprecated
    /* renamed from: e */
    public static anetwork.channel.monitor.speed.NetworkSpeed m4227e() {
        return anetwork.channel.monitor.speed.NetworkSpeed.valueOfCode(m4225c().getCode());
    }

    /* renamed from: h */
    public static void m4230h(INetworkQualityChangeListener iNetworkQualityChangeListener) {
        C2456a.m1524a().m1526a(iNetworkQualityChangeListener);
    }

    /* renamed from: i */
    public static void m4231i() {
        try {
            C2457b.m1529a().m1537d();
        } catch (Throwable th) {
            ALog.m1717e(f3870a, "start failed", null, th, new Object[0]);
        }
    }

    /* renamed from: j */
    public static void m4232j() {
        try {
            C2457b.m1529a().m1538e();
        } catch (Throwable th) {
            ALog.m1717e(f3870a, "stop failed", null, th, new Object[0]);
        }
    }
}
