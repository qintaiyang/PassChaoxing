package cn.fly.commons;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: cn.fly.commons.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2872o {

    /* renamed from: a */
    private static C2872o f3413a;

    /* renamed from: b */
    private HashMap<String, Object> f3414b;

    /* renamed from: a */
    public static C2872o m3607a() {
        if (f3413a == null) {
            synchronized (C2872o.class) {
                try {
                    if (f3413a == null) {
                        f3413a = new C2872o();
                    }
                } finally {
                }
            }
        }
        return f3413a;
    }

    /* renamed from: b */
    public HashMap<String, Object> m3612b() {
        return this.f3414b;
    }

    private C2872o() {
        HashMap<String, Object> mapM3610c = m3610c();
        this.f3414b = mapM3610c;
        if (mapM3610c == null) {
            this.f3414b = new HashMap<>();
        }
        ArrayList<FlyProduct> arrayListM3130b = C2805ad.m3130b();
        if (arrayListM3130b != null && !arrayListM3130b.isEmpty()) {
            Iterator<FlyProduct> it = arrayListM3130b.iterator();
            while (it.hasNext()) {
                FlyProduct next = it.next();
                if (!this.f3414b.containsKey(next.getProductTag())) {
                    this.f3414b.put(next.getProductTag(), 0);
                }
            }
        }
    }

    /* renamed from: c */
    private HashMap<String, Object> m3610c() {
        try {
            return C2806ae.m3141b().m3179h();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m3611a(FlyProduct flyProduct, int i9) {
        if (flyProduct != null) {
            this.f3414b.put(flyProduct.getProductTag(), Integer.valueOf(i9));
            m3609a(this.f3414b);
        }
    }

    /* renamed from: a */
    private void m3609a(HashMap<String, Object> map) {
        try {
            C2806ae.m3141b().m3163b(map);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static String m3608a(String str) {
        return C2875r.m3626a(str, 99);
    }
}
