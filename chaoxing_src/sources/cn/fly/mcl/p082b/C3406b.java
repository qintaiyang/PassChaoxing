package cn.fly.mcl.p082b;

import cn.fly.commons.C3397x;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.mcl.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3406b {

    /* renamed from: a */
    private HashMap<String, Object> f5250a;

    /* renamed from: b */
    private boolean f5251b;

    public C3406b(HashMap<String, Object> map) {
        this.f5250a = map;
        this.f5251b = false;
    }

    /* renamed from: a */
    public HashMap<String, Object> m7058a() {
        return this.f5250a;
    }

    /* renamed from: a */
    private void m7056a(HashMap<String, List<String>> map, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        map.put(str, arrayList);
    }

    /* renamed from: f */
    private byte[] m7057f() {
        HashMap<String, Object> map = this.f5250a;
        return ((map == null || !map.containsKey("body")) ? "{}" : (String) this.f5250a.get("body")).getBytes();
    }

    /* renamed from: b */
    public int m7059b() throws IOException {
        HashMap<String, Object> map = this.f5250a;
        if (map != null) {
            return ((Integer) map.get(C3397x.m6972b("004b)cjcbJe"))).intValue();
        }
        return -1;
    }

    /* renamed from: c */
    public InputStream m7060c() throws IOException {
        return new ByteArrayInputStream(m7057f());
    }

    /* renamed from: d */
    public InputStream m7061d() throws IOException {
        return new ByteArrayInputStream(m7057f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public Map<String, List<String>> m7062e() throws IOException {
        HashMap map;
        HashMap map2 = new HashMap();
        m7056a(map2, "apc", String.valueOf(this.f5251b));
        HashMap<String, Object> map3 = this.f5250a;
        if (map3 != null && map3.containsKey("headers") && (map = (HashMap) this.f5250a.get("headers")) != null) {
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

    public C3406b(HashMap<String, Object> map, boolean z11) {
        this.f5250a = map;
        this.f5251b = z11;
    }
}
