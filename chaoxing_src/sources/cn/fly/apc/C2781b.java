package cn.fly.apc;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import cn.fly.apc.p042a.C2777c;
import cn.fly.apc.p042a.C2780f;
import cn.fly.tools.utils.AbstractC3003d;
import java.util.HashMap;
import java.util.Set;

/* renamed from: cn.fly.apc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2781b {

    /* renamed from: a */
    public static volatile boolean f2947a;

    /* renamed from: b */
    private static Context f2948b;

    /* renamed from: cn.fly.apc.b$a */
    public interface a {
        /* renamed from: a */
        C2774a mo2913a(String str, C2774a c2774a, long j9);
    }

    /* renamed from: cn.fly.apc.b$b */
    public interface b {
        /* renamed from: a */
        HashMap<String, Object> mo2914a(int i9, String str);

        /* renamed from: a */
        boolean mo2915a(String str);
    }

    /* renamed from: cn.fly.apc.b$c */
    public interface c {
        /* renamed from: a */
        void mo2916a(Bundle bundle);
    }

    /* renamed from: a */
    public static void m2908a(Context context) {
        f2948b = context.getApplicationContext();
    }

    /* renamed from: a */
    public static Context m2906a() {
        return f2948b;
    }

    static {
        C2780f.m2902a().m2905b("APC : 2021.11.07", new Object[0]);
    }

    /* renamed from: a */
    public static void m2912a(String str, a aVar) {
        f2947a = true;
        C2777c.m2888a().m2896a(str, aVar);
    }

    /* renamed from: a */
    public static C2774a m2907a(int i9, String str, String str2, C2774a c2774a, long j9) throws Throwable {
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            return C2777c.m2888a().m2891a(i9, str, str2, c2774a, j9);
        }
        C2780f.m2902a().m2905b("[sendMessage] not allow main thread to invoke", new Object[0]);
        throw new APCException("not allow main thread to invoke");
    }

    /* renamed from: a */
    public static void m2911a(AbstractC3003d<Set<String>> abstractC3003d) {
        C2777c.m2888a().m2895a(abstractC3003d);
    }

    /* renamed from: a */
    public static void m2910a(c cVar) {
        C2777c.m2888a().m2894a(cVar);
    }

    /* renamed from: a */
    public static void m2909a(b bVar) {
        C2777c.m2888a().m2893a(bVar);
    }
}
