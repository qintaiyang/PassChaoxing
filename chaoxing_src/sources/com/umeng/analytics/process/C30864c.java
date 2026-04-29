package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.process.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30864c {

    /* renamed from: a */
    private static C30864c f118736a;

    /* renamed from: b */
    private ConcurrentHashMap<String, a> f118737b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private Context f118738c;

    /* renamed from: a */
    public static C30864c m125836a(Context context) {
        if (f118736a == null) {
            synchronized (C30864c.class) {
                try {
                    if (f118736a == null) {
                        f118736a = new C30864c();
                    }
                } finally {
                }
            }
        }
        C30864c c30864c = f118736a;
        c30864c.f118738c = context;
        return c30864c;
    }

    /* renamed from: b */
    public synchronized void m125839b(String str) {
        m125837c(str).m125842b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.process.c$a */
    public static class a {

        /* renamed from: a */
        private AtomicInteger f118739a = new AtomicInteger();

        /* renamed from: b */
        private SQLiteOpenHelper f118740b;

        /* renamed from: c */
        private SQLiteDatabase f118741c;

        /* renamed from: a */
        public static a m125840a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            a aVar = new a();
            aVar.f118740b = C30863b.m125832a(appContext, str);
            return aVar;
        }

        /* renamed from: b */
        public synchronized void m125842b() {
            try {
                if (this.f118739a.decrementAndGet() == 0) {
                    this.f118741c.close();
                }
            } catch (Throwable unused) {
            }
        }

        private a() {
        }

        /* renamed from: a */
        public synchronized SQLiteDatabase m125841a() {
            try {
                if (this.f118739a.incrementAndGet() == 1) {
                    this.f118741c = this.f118740b.getWritableDatabase();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f118741c;
        }
    }

    /* renamed from: c */
    private a m125837c(String str) {
        if (this.f118737b.get(str) != null) {
            return this.f118737b.get(str);
        }
        a aVarM125840a = a.m125840a(this.f118738c, str);
        this.f118737b.put(str, aVarM125840a);
        return aVarM125840a;
    }

    private C30864c() {
    }

    /* renamed from: a */
    public synchronized SQLiteDatabase m125838a(String str) {
        return m125837c(str).m125841a();
    }
}
