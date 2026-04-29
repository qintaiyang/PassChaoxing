package com.baidu.p084a.p085a.p086a.p087a;

import android.content.Context;
import com.baidu.p088b.C4066c;
import com.baidu.p088b.C4093f;
import com.baidu.p088b.C4097g;
import com.baidu.p088b.C4098h;
import com.baidu.p088b.p097e.C4092a;

/* renamed from: com.baidu.a.a.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4044a {

    /* renamed from: a */
    private static volatile C4044a f8224a;

    /* renamed from: b */
    private final Context f8225b;

    /* renamed from: c */
    private C4098h f8226c;

    /* renamed from: d */
    private C4097g f8227d;

    /* renamed from: e */
    private C4066c f8228e;

    /* renamed from: f */
    private C4098h.a f8229f;

    /* renamed from: g */
    private C4098h.a f8230g;

    /* renamed from: h */
    private long f8231h;

    /* renamed from: a */
    private C4098h.a m9057a() {
        C4098h.a aVar = this.f8230g;
        if (aVar != null) {
            return aVar;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f8231h) > 3600000) {
            this.f8230g = m9061b();
            this.f8231h = jCurrentTimeMillis;
        }
        C4098h.a aVar2 = this.f8230g;
        if (aVar2 != null) {
            return aVar2;
        }
        if (this.f8229f == null) {
            this.f8230g = m9064d(null);
        }
        return this.f8230g;
    }

    /* renamed from: b */
    public static C4044a m9060b(Context context) {
        C4044a c4044a;
        synchronized (C4093f.class) {
            try {
                if (f8224a == null) {
                    f8224a = new C4044a(context);
                }
                c4044a = f8224a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4044a;
    }

    /* renamed from: a */
    public static String m9058a(Context context) {
        String strM9327b;
        synchronized (C4044a.class) {
            strM9327b = m9060b(context).m9057a().m9327b();
        }
        return strM9327b;
    }

    /* renamed from: b */
    private C4098h.a m9061b() {
        return m9062b((String) null);
    }

    /* renamed from: c */
    private C4098h.a m9063c(String str) {
        C4093f c4093fM9309a = this.f8227d.m9309a(str);
        if (c4093fM9309a != null) {
            return this.f8226c.m9317a(c4093fM9309a);
        }
        return null;
    }

    /* renamed from: d */
    private C4098h.a m9064d(String str) {
        return this.f8226c.m9318c(str);
    }

    private C4044a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f8225b = applicationContext;
        this.f8228e = new C4066c();
        this.f8226c = new C4098h(applicationContext, new C4092a(applicationContext), this.f8228e);
        this.f8227d = new C4097g(applicationContext, this.f8228e);
    }

    /* renamed from: a */
    public static void m9059a(String str) {
        C4098h.m9314b(str);
    }

    /* renamed from: b */
    private C4098h.a m9062b(String str) {
        C4098h.a aVarM9316a = this.f8226c.m9316a();
        return aVarM9316a == null ? m9063c(str) : aVarM9316a;
    }
}
