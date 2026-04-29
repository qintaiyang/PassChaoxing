package cn.fly.commons;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: cn.fly.commons.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3388o {

    /* renamed from: a */
    private static C3388o f5120a;

    /* renamed from: b */
    private HashMap<String, Object> f5121b;

    /* renamed from: a */
    public static C3388o m6898a() {
        if (f5120a == null) {
            synchronized (C3388o.class) {
                try {
                    if (f5120a == null) {
                        f5120a = new C3388o();
                    }
                } finally {
                }
            }
        }
        return f5120a;
    }

    /* renamed from: b */
    public HashMap<String, Object> m6903b() {
        return this.f5121b;
    }

    private C3388o() {
        HashMap<String, Object> mapM6901c = m6901c();
        this.f5121b = mapM6901c;
        if (mapM6901c == null) {
            this.f5121b = new HashMap<>();
        }
        ArrayList<FlyProduct> arrayListM6421b = C3321ad.m6421b();
        if (arrayListM6421b != null && !arrayListM6421b.isEmpty()) {
            Iterator<FlyProduct> it = arrayListM6421b.iterator();
            while (it.hasNext()) {
                FlyProduct next = it.next();
                if (!this.f5121b.containsKey(next.getProductTag())) {
                    this.f5121b.put(next.getProductTag(), 0);
                }
            }
        }
    }

    /* renamed from: c */
    private HashMap<String, Object> m6901c() {
        try {
            return C3322ae.m6432b().m6470h();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m6902a(FlyProduct flyProduct, int i11) {
        if (flyProduct != null) {
            this.f5121b.put(flyProduct.getProductTag(), Integer.valueOf(i11));
            m6900a(this.f5121b);
        }
    }

    /* renamed from: a */
    private void m6900a(HashMap<String, Object> map) {
        try {
            C3322ae.m6432b().m6454b(map);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static String m6899a(String str) {
        return C3391r.m6917a(str, 99);
    }
}
