package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30839i {

    /* renamed from: b */
    private static SQLiteOpenHelper f118470b;

    /* renamed from: d */
    private static Context f118471d;

    /* renamed from: a */
    private AtomicInteger f118472a;

    /* renamed from: c */
    private SQLiteDatabase f118473c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.i$a */
    public static class a {

        /* renamed from: a */
        private static final C30839i f118474a = new C30839i();

        private a() {
        }
    }

    /* renamed from: a */
    public static C30839i m125632a(Context context) {
        if (f118471d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f118471d = applicationContext;
            f118470b = C30838h.m125621a(applicationContext);
        }
        return a.f118474a;
    }

    /* renamed from: b */
    public synchronized void m125634b() {
        try {
            if (this.f118472a.decrementAndGet() == 0) {
                this.f118473c.close();
            }
        } catch (Throwable unused) {
        }
    }

    private C30839i() {
        this.f118472a = new AtomicInteger();
    }

    /* renamed from: a */
    public synchronized SQLiteDatabase m125633a() {
        try {
            if (this.f118472a.incrementAndGet() == 1) {
                this.f118473c = f118470b.getWritableDatabase();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f118473c;
    }
}
