package cn.fly.apc;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import cn.fly.apc.p075a.C3293c;
import cn.fly.apc.p075a.C3296f;
import cn.fly.tools.utils.AbstractC3519d;
import java.util.HashMap;
import java.util.Set;

/* renamed from: cn.fly.apc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3297b {

    /* renamed from: a */
    public static volatile boolean f4654a;

    /* renamed from: b */
    private static Context f4655b;

    /* renamed from: cn.fly.apc.b$a */
    public interface a {
        /* renamed from: a */
        C3290a mo6204a(String str, C3290a c3290a, long j11);
    }

    /* renamed from: cn.fly.apc.b$b */
    public interface b {
        /* renamed from: a */
        HashMap<String, Object> mo6205a(int i11, String str);

        /* renamed from: a */
        boolean mo6206a(String str);
    }

    /* renamed from: cn.fly.apc.b$c */
    public interface c {
        /* renamed from: a */
        void mo6207a(Bundle bundle);
    }

    /* renamed from: a */
    public static void m6199a(Context context) {
        f4655b = context.getApplicationContext();
    }

    /* renamed from: a */
    public static Context m6197a() {
        return f4655b;
    }

    static {
        C3296f.m6193a().m6196b("APC : 2021.11.07", new Object[0]);
    }

    /* renamed from: a */
    public static void m6203a(String str, a aVar) {
        f4654a = true;
        C3293c.m6179a().m6187a(str, aVar);
    }

    /* renamed from: a */
    public static C3290a m6198a(int i11, String str, String str2, C3290a c3290a, long j11) throws Throwable {
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            return C3293c.m6179a().m6182a(i11, str, str2, c3290a, j11);
        }
        C3296f.m6193a().m6196b("[sendMessage] not allow main thread to invoke", new Object[0]);
        throw new APCException("not allow main thread to invoke");
    }

    /* renamed from: a */
    public static void m6202a(AbstractC3519d<Set<String>> abstractC3519d) {
        C3293c.m6179a().m6186a(abstractC3519d);
    }

    /* renamed from: a */
    public static void m6201a(c cVar) {
        C3293c.m6179a().m6185a(cVar);
    }

    /* renamed from: a */
    public static void m6200a(b bVar) {
        C3293c.m6179a().m6184a(bVar);
    }
}
