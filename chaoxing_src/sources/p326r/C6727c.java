package p326r;

import anet.channel.util.ALog;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C6727c {

    /* renamed from: a */
    public static final CopyOnWriteArrayList<InterfaceC6726b> f20285a = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public static void m22133a(InterfaceC6726b interfaceC6726b) {
        CopyOnWriteArrayList<InterfaceC6726b> copyOnWriteArrayList = f20285a;
        if (copyOnWriteArrayList.contains(interfaceC6726b)) {
            return;
        }
        copyOnWriteArrayList.add(interfaceC6726b);
        ALog.m1719i("anet.InterceptorManager", "[addInterceptor]", null, "interceptors", copyOnWriteArrayList.toString());
    }

    /* renamed from: b */
    public static boolean m22134b(InterfaceC6726b interfaceC6726b) {
        return f20285a.contains(interfaceC6726b);
    }

    /* renamed from: c */
    public static InterfaceC6726b m22135c(int i9) {
        return f20285a.get(i9);
    }

    /* renamed from: d */
    public static int m22136d() {
        return f20285a.size();
    }

    /* renamed from: e */
    public static void m22137e(InterfaceC6726b interfaceC6726b) {
        CopyOnWriteArrayList<InterfaceC6726b> copyOnWriteArrayList = f20285a;
        copyOnWriteArrayList.remove(interfaceC6726b);
        ALog.m1719i("anet.InterceptorManager", "[remoteInterceptor]", null, "interceptors", copyOnWriteArrayList.toString());
    }
}
