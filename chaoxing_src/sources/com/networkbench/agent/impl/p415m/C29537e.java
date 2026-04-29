package com.networkbench.agent.impl.p415m;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.m.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C29537e {

    /* renamed from: a */
    private String f111491a;

    /* renamed from: b */
    private String f111492b;

    /* renamed from: c */
    private Long f111493c;

    /* renamed from: d */
    private String f111494d;

    /* renamed from: e */
    private String f111495e;

    /* renamed from: f */
    private Map<String, Object> f111496f;

    /* renamed from: a */
    public String m118792a() {
        return this.f111491a;
    }

    /* renamed from: b */
    public String m118793b() {
        String str = this.f111492b;
        return str == null ? "" : str;
    }

    /* renamed from: c */
    public Long m118794c() {
        Long l11 = this.f111493c;
        return Long.valueOf(l11 == null ? -1L : l11.longValue());
    }

    /* renamed from: d */
    public String m118795d() {
        String str = this.f111494d;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public String m118796e() {
        String str = this.f111495e;
        return str == null ? "" : str;
    }

    /* renamed from: f */
    public Map<String, Object> m118797f() {
        return this.f111496f;
    }

    public C29537e(String str, String str2, Long l11, String str3, String str4, Map<String, Object> map) {
        this.f111491a = str;
        this.f111492b = str2;
        this.f111493c = l11;
        this.f111494d = str3;
        this.f111495e = str4;
        if (map != null) {
            HashMap map2 = new HashMap();
            this.f111496f = map2;
            map2.putAll(map);
        }
    }
}
