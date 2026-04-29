package cn.fly.mcl.p049b;

import cn.fly.commons.C2881x;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.mcl.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2890b {

    /* renamed from: a */
    private HashMap<String, Object> f3543a;

    /* renamed from: b */
    private boolean f3544b;

    public C2890b(HashMap<String, Object> map) {
        this.f3543a = map;
        this.f3544b = false;
    }

    /* renamed from: a */
    public HashMap<String, Object> m3767a() {
        return this.f3543a;
    }

    /* renamed from: a */
    private void m3765a(HashMap<String, List<String>> map, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        map.put(str, arrayList);
    }

    /* renamed from: f */
    private byte[] m3766f() {
        HashMap<String, Object> map = this.f3543a;
        return ((map == null || !map.containsKey("body")) ? "{}" : (String) this.f3543a.get("body")).getBytes();
    }

    /* renamed from: b */
    public int m3768b() throws IOException {
        HashMap<String, Object> map = this.f3543a;
        if (map != null) {
            return ((Integer) map.get(C2881x.m3681b("004b)cjcbJe"))).intValue();
        }
        return -1;
    }

    /* renamed from: c */
    public InputStream m3769c() throws IOException {
        return new ByteArrayInputStream(m3766f());
    }

    /* renamed from: d */
    public InputStream m3770d() throws IOException {
        return new ByteArrayInputStream(m3766f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public Map<String, List<String>> m3771e() throws IOException {
        HashMap map;
        HashMap map2 = new HashMap();
        m3765a(map2, "apc", String.valueOf(this.f3544b));
        HashMap<String, Object> map3 = this.f3543a;
        if (map3 != null && map3.containsKey("headers") && (map = (HashMap) this.f3543a.get("headers")) != null) {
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

    public C2890b(HashMap<String, Object> map, boolean z9) {
        this.f3543a = map;
        this.f3544b = z9;
    }
}
