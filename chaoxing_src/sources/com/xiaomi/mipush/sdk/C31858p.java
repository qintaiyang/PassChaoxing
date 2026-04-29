package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31858p {

    /* renamed from: a */
    private static volatile C31858p f121849a;

    /* renamed from: a */
    private Context f121850a;

    /* renamed from: a */
    private List<C31856n> f121851a = new ArrayList();

    /* renamed from: a */
    public static C31858p m128467a(Context context) {
        if (f121849a == null) {
            synchronized (C31858p.class) {
                try {
                    if (f121849a == null) {
                        f121849a = new C31858p(context);
                    }
                } finally {
                }
            }
        }
        return f121849a;
    }

    /* renamed from: b */
    public void m128473b(String str) {
        synchronized (this.f121851a) {
            try {
                C31856n c31856n = new C31856n();
                c31856n.f121846a = str;
                if (this.f121851a.contains(c31856n)) {
                    Iterator<C31856n> it = this.f121851a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C31856n next = it.next();
                        if (c31856n.equals(next)) {
                            c31856n = next;
                            break;
                        }
                    }
                }
                c31856n.f121845a++;
                this.f121851a.remove(c31856n);
                this.f121851a.add(c31856n);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public void m128474c(String str) {
        synchronized (this.f121851a) {
            try {
                C31856n c31856n = new C31856n();
                c31856n.f121846a = str;
                if (this.f121851a.contains(c31856n)) {
                    this.f121851a.remove(c31856n);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private C31858p(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f121850a = applicationContext;
        if (applicationContext == null) {
            this.f121850a = context;
        }
    }

    /* renamed from: a */
    public void m128471a(String str) {
        synchronized (this.f121851a) {
            try {
                C31856n c31856n = new C31856n();
                c31856n.f121845a = 0;
                c31856n.f121846a = str;
                if (this.f121851a.contains(c31856n)) {
                    this.f121851a.remove(c31856n);
                }
                this.f121851a.add(c31856n);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public int m128468a(String str) {
        synchronized (this.f121851a) {
            try {
                C31856n c31856n = new C31856n();
                c31856n.f121846a = str;
                if (this.f121851a.contains(c31856n)) {
                    for (C31856n c31856n2 : this.f121851a) {
                        if (c31856n2.equals(c31856n)) {
                            return c31856n2.f121845a;
                        }
                    }
                }
                return 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public boolean m128472a(String str) {
        synchronized (this.f121851a) {
            try {
                C31856n c31856n = new C31856n();
                c31856n.f121846a = str;
                return this.f121851a.contains(c31856n);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public synchronized String m128469a(EnumC31864v enumC31864v) {
        return this.f121850a.getSharedPreferences("mipush_extra", 0).getString(enumC31864v.name(), "");
    }

    /* renamed from: a */
    public synchronized void m128470a(EnumC31864v enumC31864v, String str) {
        SharedPreferences sharedPreferences = this.f121850a.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(enumC31864v.name(), str).apply();
    }
}
