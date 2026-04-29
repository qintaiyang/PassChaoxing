package cn.fly.mcl.tcp;

import cn.fly.commons.C2787m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.mcl.tcp.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2818g {

    /* renamed from: a */
    public static final String f3347a = C2787m.m3318a("004^jihkfmHg");

    /* renamed from: b */
    private static C2818g f3348b;

    /* renamed from: c */
    private List<Map<String, Object>> f3349c;

    /* renamed from: a */
    public static C2818g m3590a() {
        if (f3348b == null) {
            synchronized (C2818g.class) {
                try {
                    if (f3348b == null) {
                        f3348b = new C2818g();
                    }
                } finally {
                }
            }
        }
        return f3348b;
    }

    /* renamed from: b */
    public boolean m3593b() {
        List<Map<String, Object>> list = this.f3349c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* renamed from: b */
    public void m3592b(Map<String, Object> map) {
        List<Map<String, Object>> list = this.f3349c;
        if (list == null || !list.contains(map)) {
            return;
        }
        this.f3349c.remove(map);
    }

    /* renamed from: c */
    public List<Map<String, Object>> m3594c() {
        return this.f3349c;
    }

    private C2818g() {
    }

    /* renamed from: a */
    public void m3591a(Map<String, Object> map) {
        if (this.f3349c == null) {
            this.f3349c = new ArrayList();
        }
        this.f3349c.add(map);
    }
}
