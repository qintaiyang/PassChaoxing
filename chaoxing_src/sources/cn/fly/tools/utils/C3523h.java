package cn.fly.tools.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: cn.fly.tools.utils.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3523h {

    /* renamed from: c */
    private static volatile C3523h f6149c;

    /* renamed from: a */
    private final SharedPreferences f6150a;

    /* renamed from: b */
    private final SharedPreferences.Editor f6151b;

    /* renamed from: a */
    public static C3523h m8320a(Context context) {
        if (f6149c == null) {
            synchronized (C3523h.class) {
                try {
                    if (f6149c == null) {
                        f6149c = new C3523h(context, "common_nsp");
                    }
                } finally {
                }
            }
        }
        return f6149c;
    }

    /* renamed from: b */
    public String m8328b(String str, String str2) {
        return this.f6150a.getString(str, str2);
    }

    /* renamed from: b */
    public int m8326b(String str, int i11) {
        return this.f6150a.getInt(str, i11);
    }

    public C3523h(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f6150a = sharedPreferences;
        this.f6151b = sharedPreferences.edit();
    }

    /* renamed from: b */
    public long m8327b(String str, long j11) {
        return this.f6150a.getLong(str, j11);
    }

    /* renamed from: b */
    public void m8329b() {
        this.f6151b.clear().apply();
    }

    /* renamed from: a */
    public void m8324a(String str, String str2) {
        this.f6151b.putString(str, str2).apply();
    }

    /* renamed from: a */
    public void m8322a(String str, int i11) {
        this.f6151b.putInt(str, i11).apply();
    }

    /* renamed from: a */
    public void m8323a(String str, long j11) {
        this.f6151b.putLong(str, j11).apply();
    }

    /* renamed from: a */
    public boolean m8325a() {
        return this.f6151b.commit();
    }

    /* renamed from: a */
    public void m8321a(String str) {
        this.f6151b.remove(str).apply();
    }
}
