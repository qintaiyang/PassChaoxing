package cn.fly.apc;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import cn.fly.apc.p027a.C2694c;
import cn.fly.apc.p027a.C2697f;
import cn.fly.tools.utils.d;
import java.util.HashMap;
import java.util.Set;

/* renamed from: cn.fly.apc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2698b {

    /* renamed from: a */
    public static volatile boolean f2705a;

    /* renamed from: b */
    private static Context f2706b;

    /* renamed from: cn.fly.apc.b$a */
    public interface a {
        /* renamed from: a */
        C2691a mo2608a(String str, C2691a c2691a, long j2);
    }

    /* renamed from: cn.fly.apc.b$b */
    public interface b {
        /* renamed from: a */
        HashMap<String, Object> mo2609a(int i2, String str);

        /* renamed from: a */
        boolean mo2610a(String str);
    }

    /* renamed from: cn.fly.apc.b$c */
    public interface c {
        /* renamed from: a */
        void mo2611a(Bundle bundle);
    }

    /* renamed from: a */
    public static void m2603a(Context context) {
        f2706b = context.getApplicationContext();
    }

    /* renamed from: a */
    public static Context m2601a() {
        return f2706b;
    }

    static {
        C2697f.m2597a().m2600b("APC : 2021.11.07", new Object[0]);
    }

    /* renamed from: a */
    public static void m2607a(String str, a aVar) {
        f2705a = true;
        C2694c.m2583a().m2591a(str, aVar);
    }

    /* renamed from: a */
    public static C2691a m2602a(int i2, String str, String str2, C2691a c2691a, long j2) throws Throwable {
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            return C2694c.m2583a().m2586a(i2, str, str2, c2691a, j2);
        }
        C2697f.m2597a().m2600b("[sendMessage] not allow main thread to invoke", new Object[0]);
        throw new APCException("not allow main thread to invoke");
    }

    /* renamed from: a */
    public static void m2606a(d<Set<String>> dVar) {
        C2694c.m2583a().m2590a(dVar);
    }

    /* renamed from: a */
    public static void m2605a(c cVar) {
        C2694c.m2583a().m2589a(cVar);
    }

    /* renamed from: a */
    public static void m2604a(b bVar) {
        C2694c.m2583a().m2588a(bVar);
    }
}
