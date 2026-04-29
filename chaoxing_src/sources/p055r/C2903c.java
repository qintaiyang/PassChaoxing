package p055r;

import anet.channel.util.ALog;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2903c {

    /* renamed from: a */
    public static final CopyOnWriteArrayList<InterfaceC2902b> f3869a = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public static void m4218a(InterfaceC2902b interfaceC2902b) {
        CopyOnWriteArrayList<InterfaceC2902b> copyOnWriteArrayList = f3869a;
        if (copyOnWriteArrayList.contains(interfaceC2902b)) {
            return;
        }
        copyOnWriteArrayList.add(interfaceC2902b);
        ALog.m1719i("anet.InterceptorManager", "[addInterceptor]", null, "interceptors", copyOnWriteArrayList.toString());
    }

    /* renamed from: b */
    public static boolean m4219b(InterfaceC2902b interfaceC2902b) {
        return f3869a.contains(interfaceC2902b);
    }

    /* renamed from: c */
    public static InterfaceC2902b m4220c(int i2) {
        return f3869a.get(i2);
    }

    /* renamed from: d */
    public static int m4221d() {
        return f3869a.size();
    }

    /* renamed from: e */
    public static void m4222e(InterfaceC2902b interfaceC2902b) {
        CopyOnWriteArrayList<InterfaceC2902b> copyOnWriteArrayList = f3869a;
        copyOnWriteArrayList.remove(interfaceC2902b);
        ALog.m1719i("anet.InterceptorManager", "[remoteInterceptor]", null, "interceptors", copyOnWriteArrayList.toString());
    }
}
