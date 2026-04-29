package cn.fly.mcl.tcp;

import cn.fly.commons.C2870m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.mcl.tcp.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2901g {

    /* renamed from: a */
    public static final String f3589a = C2870m.m3590a("004^jihkfmHg");

    /* renamed from: b */
    private static C2901g f3590b;

    /* renamed from: c */
    private List<Map<String, Object>> f3591c;

    /* renamed from: a */
    public static C2901g m3822a() {
        if (f3590b == null) {
            synchronized (C2901g.class) {
                try {
                    if (f3590b == null) {
                        f3590b = new C2901g();
                    }
                } finally {
                }
            }
        }
        return f3590b;
    }

    /* renamed from: b */
    public boolean m3825b() {
        List<Map<String, Object>> list = this.f3591c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* renamed from: b */
    public void m3824b(Map<String, Object> map) {
        List<Map<String, Object>> list = this.f3591c;
        if (list == null || !list.contains(map)) {
            return;
        }
        this.f3591c.remove(map);
    }

    /* renamed from: c */
    public List<Map<String, Object>> m3826c() {
        return this.f3591c;
    }

    private C2901g() {
    }

    /* renamed from: a */
    public void m3823a(Map<String, Object> map) {
        if (this.f3591c == null) {
            this.f3591c = new ArrayList();
        }
        this.f3591c.add(map);
    }
}
