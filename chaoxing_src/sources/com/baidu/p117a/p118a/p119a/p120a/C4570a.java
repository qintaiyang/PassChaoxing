package com.baidu.p117a.p118a.p119a.p120a;

import android.content.Context;
import com.baidu.p121b.C4592c;
import com.baidu.p121b.C4619f;
import com.baidu.p121b.C4623g;
import com.baidu.p121b.C4624h;
import com.baidu.p121b.p130e.C4618a;

/* renamed from: com.baidu.a.a.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4570a {

    /* renamed from: a */
    private static volatile C4570a f9951a;

    /* renamed from: b */
    private final Context f9952b;

    /* renamed from: c */
    private C4624h f9953c;

    /* renamed from: d */
    private C4623g f9954d;

    /* renamed from: e */
    private C4592c f9955e;

    /* renamed from: f */
    private C4624h.a f9956f;

    /* renamed from: g */
    private C4624h.a f9957g;

    /* renamed from: h */
    private long f9958h;

    /* renamed from: a */
    private C4624h.a m12338a() {
        C4624h.a aVar = this.f9957g;
        if (aVar != null) {
            return aVar;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f9958h) > 3600000) {
            this.f9957g = m12342b();
            this.f9958h = jCurrentTimeMillis;
        }
        C4624h.a aVar2 = this.f9957g;
        if (aVar2 != null) {
            return aVar2;
        }
        if (this.f9956f == null) {
            this.f9957g = m12345d(null);
        }
        return this.f9957g;
    }

    /* renamed from: b */
    public static C4570a m12341b(Context context) {
        C4570a c4570a;
        synchronized (C4619f.class) {
            try {
                if (f9951a == null) {
                    f9951a = new C4570a(context);
                }
                c4570a = f9951a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4570a;
    }

    /* renamed from: a */
    public static String m12339a(Context context) {
        String strM12608b;
        synchronized (C4570a.class) {
            strM12608b = m12341b(context).m12338a().m12608b();
        }
        return strM12608b;
    }

    /* renamed from: b */
    private C4624h.a m12342b() {
        return m12343b((String) null);
    }

    /* renamed from: c */
    private C4624h.a m12344c(String str) {
        C4619f c4619fM12590a = this.f9954d.m12590a(str);
        if (c4619fM12590a != null) {
            return this.f9953c.m12598a(c4619fM12590a);
        }
        return null;
    }

    /* renamed from: d */
    private C4624h.a m12345d(String str) {
        return this.f9953c.m12599c(str);
    }

    private C4570a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f9952b = applicationContext;
        this.f9955e = new C4592c();
        this.f9953c = new C4624h(applicationContext, new C4618a(applicationContext), this.f9955e);
        this.f9954d = new C4623g(applicationContext, this.f9955e);
    }

    /* renamed from: a */
    public static void m12340a(String str) {
        C4624h.m12595b(str);
    }

    /* renamed from: b */
    private C4624h.a m12343b(String str) {
        C4624h.a aVarM12597a = this.f9953c.m12597a();
        return aVarM12597a == null ? m12344c(str) : aVarM12597a;
    }
}
