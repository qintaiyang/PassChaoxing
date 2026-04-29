package p904r;

import anet.channel.util.ALog;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C39360c {

    /* renamed from: a */
    public static final CopyOnWriteArrayList<InterfaceC39359b> f143098a = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public static void m160108a(InterfaceC39359b interfaceC39359b) {
        CopyOnWriteArrayList<InterfaceC39359b> copyOnWriteArrayList = f143098a;
        if (copyOnWriteArrayList.contains(interfaceC39359b)) {
            return;
        }
        copyOnWriteArrayList.add(interfaceC39359b);
        ALog.m2655i("anet.InterceptorManager", "[addInterceptor]", null, "interceptors", copyOnWriteArrayList.toString());
    }

    /* renamed from: b */
    public static boolean m160109b(InterfaceC39359b interfaceC39359b) {
        return f143098a.contains(interfaceC39359b);
    }

    /* renamed from: c */
    public static InterfaceC39359b m160110c(int i11) {
        return f143098a.get(i11);
    }

    /* renamed from: d */
    public static int m160111d() {
        return f143098a.size();
    }

    /* renamed from: e */
    public static void m160112e(InterfaceC39359b interfaceC39359b) {
        CopyOnWriteArrayList<InterfaceC39359b> copyOnWriteArrayList = f143098a;
        copyOnWriteArrayList.remove(interfaceC39359b);
        ALog.m2655i("anet.InterceptorManager", "[remoteInterceptor]", null, "interceptors", copyOnWriteArrayList.toString());
    }
}
