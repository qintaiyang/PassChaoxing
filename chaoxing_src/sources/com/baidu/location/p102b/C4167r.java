package com.baidu.location.p102b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.location.ServiceC4190f;

/* renamed from: com.baidu.location.b.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4167r {

    /* renamed from: a */
    private static Object f9327a = new Object();

    /* renamed from: b */
    private static C4167r f9328b;

    /* renamed from: c */
    private SharedPreferences f9329c;

    /* renamed from: d */
    private SharedPreferences f9330d = null;

    /* renamed from: a */
    public synchronized long m9842a(String str, long j9) {
        SharedPreferences sharedPreferences = this.f9329c;
        if (sharedPreferences != null) {
            try {
                j9 = sharedPreferences.getLong(str, j9);
            } catch (Exception unused) {
            }
        }
        return j9;
    }

    /* renamed from: b */
    public SharedPreferences m9844b(Context context) {
        if (this.f9330d == null && context != null) {
            try {
                this.f9330d = context.getSharedPreferences("MapCoreServicePregck", 0);
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f9330d = null;
            }
        }
        return this.f9330d;
    }

    /* renamed from: a */
    public static SharedPreferences m9840a(Context context) {
        if (context != null) {
            try {
                return context.getSharedPreferences("MapCoreServicePreIA", 0);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public synchronized void m9845b(String str, long j9) {
        SharedPreferences sharedPreferences = this.f9329c;
        if (sharedPreferences != null) {
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(str, j9);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public C4167r() {
        this.f9329c = null;
        if (ServiceC4190f.getServiceContext() != null) {
            this.f9329c = m9840a(ServiceC4190f.getServiceContext());
        }
    }

    /* renamed from: a */
    public static C4167r m9841a() {
        C4167r c4167r;
        synchronized (f9327a) {
            try {
                if (f9328b == null) {
                    f9328b = new C4167r();
                }
                c4167r = f9328b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4167r;
    }

    /* renamed from: b */
    public synchronized void m9846b(String str, String str2) {
        SharedPreferences sharedPreferences = this.f9329c;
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
    public synchronized String m9843a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f9329c;
        if (sharedPreferences != null) {
            try {
                str2 = sharedPreferences.getString(str, str2);
            } catch (Exception unused) {
            }
        }
        return str2;
    }
}
