package cn.fly.commons;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: cn.fly.commons.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2789o {

    /* renamed from: a */
    private static C2789o f3171a;

    /* renamed from: b */
    private HashMap<String, Object> f3172b;

    /* renamed from: a */
    public static C2789o m3335a() {
        if (f3171a == null) {
            synchronized (C2789o.class) {
                try {
                    if (f3171a == null) {
                        f3171a = new C2789o();
                    }
                } finally {
                }
            }
        }
        return f3171a;
    }

    /* renamed from: b */
    public HashMap<String, Object> m3340b() {
        return this.f3172b;
    }

    private C2789o() {
        HashMap<String, Object> mapM3338c = m3338c();
        this.f3172b = mapM3338c;
        if (mapM3338c == null) {
            this.f3172b = new HashMap<>();
        }
        ArrayList<FlyProduct> arrayListM2835b = C2722ad.m2835b();
        if (arrayListM2835b != null && !arrayListM2835b.isEmpty()) {
            Iterator<FlyProduct> it = arrayListM2835b.iterator();
            while (it.hasNext()) {
                FlyProduct next = it.next();
                if (!this.f3172b.containsKey(next.getProductTag())) {
                    this.f3172b.put(next.getProductTag(), 0);
                }
            }
        }
    }

    /* renamed from: c */
    private HashMap<String, Object> m3338c() {
        try {
            return C2723ae.m2847b().m2885h();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m3339a(FlyProduct flyProduct, int i2) {
        if (flyProduct != null) {
            this.f3172b.put(flyProduct.getProductTag(), Integer.valueOf(i2));
            m3337a(this.f3172b);
        }
    }

    /* renamed from: a */
    private void m3337a(HashMap<String, Object> map) {
        try {
            C2723ae.m2847b().m2869b(map);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static String m3336a(String str) {
        return C2792r.m3354a(str, 99);
    }
}
