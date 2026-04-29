package cn.fly.mcl.tcp;

import cn.fly.commons.C3386m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.mcl.tcp.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3417g {

    /* renamed from: a */
    public static final String f5296a = C3386m.m6881a("004^jihkfmHg");

    /* renamed from: b */
    private static C3417g f5297b;

    /* renamed from: c */
    private List<Map<String, Object>> f5298c;

    /* renamed from: a */
    public static C3417g m7113a() {
        if (f5297b == null) {
            synchronized (C3417g.class) {
                try {
                    if (f5297b == null) {
                        f5297b = new C3417g();
                    }
                } finally {
                }
            }
        }
        return f5297b;
    }

    /* renamed from: b */
    public boolean m7116b() {
        List<Map<String, Object>> list = this.f5298c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* renamed from: b */
    public void m7115b(Map<String, Object> map) {
        List<Map<String, Object>> list = this.f5298c;
        if (list == null || !list.contains(map)) {
            return;
        }
        this.f5298c.remove(map);
    }

    /* renamed from: c */
    public List<Map<String, Object>> m7117c() {
        return this.f5298c;
    }

    private C3417g() {
    }

    /* renamed from: a */
    public void m7114a(Map<String, Object> map) {
        if (this.f5298c == null) {
            this.f5298c = new ArrayList();
        }
        this.f5298c.add(map);
    }
}
