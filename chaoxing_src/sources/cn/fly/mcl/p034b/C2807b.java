package cn.fly.mcl.p034b;

import cn.fly.commons.C2798x;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.mcl.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2807b {

    /* renamed from: a */
    private HashMap<String, Object> f3301a;

    /* renamed from: b */
    private boolean f3302b;

    public C2807b(HashMap<String, Object> map) {
        this.f3301a = map;
        this.f3302b = false;
    }

    /* renamed from: a */
    public HashMap<String, Object> m3528a() {
        return this.f3301a;
    }

    /* renamed from: a */
    private void m3526a(HashMap<String, List<String>> map, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        map.put(str, arrayList);
    }

    /* renamed from: f */
    private byte[] m3527f() {
        HashMap<String, Object> map = this.f3301a;
        return ((map == null || !map.containsKey("body")) ? "{}" : (String) this.f3301a.get("body")).getBytes();
    }

    /* renamed from: b */
    public int m3529b() throws IOException {
        HashMap<String, Object> map = this.f3301a;
        if (map != null) {
            return ((Integer) map.get(C2798x.m3412b("004b)cjcbJe"))).intValue();
        }
        return -1;
    }

    /* renamed from: c */
    public InputStream m3530c() throws IOException {
        return new ByteArrayInputStream(m3527f());
    }

    /* renamed from: d */
    public InputStream m3531d() throws IOException {
        return new ByteArrayInputStream(m3527f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public Map<String, List<String>> m3532e() throws IOException {
        HashMap map;
        HashMap map2 = new HashMap();
        m3526a(map2, "apc", String.valueOf(this.f3302b));
        HashMap<String, Object> map3 = this.f3301a;
        if (map3 != null && map3.containsKey("headers") && (map = (HashMap) this.f3301a.get("headers")) != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() instanceof String) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((String) entry.getValue());
                    map2.put(entry.getKey(), arrayList);
                } else if (entry.getValue() instanceof List) {
                    map2.put(entry.getKey(), (List) entry.getValue());
                }
            }
        }
        return map2;
    }

    public C2807b(HashMap<String, Object> map, boolean z) {
        this.f3301a = map;
        this.f3302b = z;
    }
}
