package com.baidu.location.p135b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.location.ServiceC4716f;

/* renamed from: com.baidu.location.b.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4693r {

    /* renamed from: a */
    private static Object f11054a = new Object();

    /* renamed from: b */
    private static C4693r f11055b;

    /* renamed from: c */
    private SharedPreferences f11056c;

    /* renamed from: d */
    private SharedPreferences f11057d = null;

    /* renamed from: a */
    public synchronized long m13123a(String str, long j11) {
        SharedPreferences sharedPreferences = this.f11056c;
        if (sharedPreferences != null) {
            try {
                j11 = sharedPreferences.getLong(str, j11);
            } catch (Exception unused) {
            }
        }
        return j11;
    }

    /* renamed from: b */
    public SharedPreferences m13125b(Context context) {
        if (this.f11057d == null && context != null) {
            try {
                this.f11057d = context.getSharedPreferences("MapCoreServicePregck", 0);
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f11057d = null;
            }
        }
        return this.f11057d;
    }

    /* renamed from: a */
    public static SharedPreferences m13121a(Context context) {
        if (context != null) {
            try {
                return context.getSharedPreferences("MapCoreServicePreIA", 0);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public synchronized void m13126b(String str, long j11) {
        SharedPreferences sharedPreferences = this.f11056c;
        if (sharedPreferences != null) {
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(str, j11);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public C4693r() {
        this.f11056c = null;
        if (ServiceC4716f.getServiceContext() != null) {
            this.f11056c = m13121a(ServiceC4716f.getServiceContext());
        }
    }

    /* renamed from: a */
    public static C4693r m13122a() {
        C4693r c4693r;
        synchronized (f11054a) {
            try {
                if (f11055b == null) {
                    f11055b = new C4693r();
                }
                c4693r = f11055b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4693r;
    }

    /* renamed from: b */
    public synchronized void m13127b(String str, String str2) {
        SharedPreferences sharedPreferences = this.f11056c;
        if (sharedPreferences != null) {
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(str, str2);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public synchronized String m13124a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f11056c;
        if (sharedPreferences != null) {
            try {
                str2 = sharedPreferences.getString(str, str2);
            } catch (Exception unused) {
            }
        }
        return str2;
    }
}
