package cn.fly.tools.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: cn.fly.tools.utils.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3007h {

    /* renamed from: c */
    private static volatile C3007h f4442c;

    /* renamed from: a */
    private final SharedPreferences f4443a;

    /* renamed from: b */
    private final SharedPreferences.Editor f4444b;

    /* renamed from: a */
    public static C3007h m5029a(Context context) {
        if (f4442c == null) {
            synchronized (C3007h.class) {
                try {
                    if (f4442c == null) {
                        f4442c = new C3007h(context, "common_nsp");
                    }
                } finally {
                }
            }
        }
        return f4442c;
    }

    /* renamed from: b */
    public String m5037b(String str, String str2) {
        return this.f4443a.getString(str, str2);
    }

    /* renamed from: b */
    public int m5035b(String str, int i9) {
        return this.f4443a.getInt(str, i9);
    }

    public C3007h(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f4443a = sharedPreferences;
        this.f4444b = sharedPreferences.edit();
    }

    /* renamed from: b */
    public long m5036b(String str, long j9) {
        return this.f4443a.getLong(str, j9);
    }

    /* renamed from: b */
    public void m5038b() {
        this.f4444b.clear().apply();
    }

    /* renamed from: a */
    public void m5033a(String str, String str2) {
        this.f4444b.putString(str, str2).apply();
    }

    /* renamed from: a */
    public void m5031a(String str, int i9) {
        this.f4444b.putInt(str, i9).apply();
    }

    /* renamed from: a */
    public void m5032a(String str, long j9) {
        this.f4444b.putLong(str, j9).apply();
    }

    /* renamed from: a */
    public boolean m5034a() {
        return this.f4444b.commit();
    }

    /* renamed from: a */
    public void m5030a(String str) {
        this.f4444b.remove(str).apply();
    }
}
