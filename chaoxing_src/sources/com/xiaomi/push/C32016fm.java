package com.xiaomi.push;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32016fm extends AbstractC32018fo {

    /* renamed from: a */
    private a f122746a;

    /* renamed from: a */
    private final Map<String, String> f122747a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.fm$a */
    public static class a {

        /* renamed from: a */
        public static final a f122748a = new a(C40592d.f148095f);

        /* renamed from: b */
        public static final a f122749b = new a(C40592d.f148097h);

        /* renamed from: c */
        public static final a f122750c = new a("result");

        /* renamed from: d */
        public static final a f122751d = new a("error");

        /* renamed from: e */
        public static final a f122752e = new a("command");

        /* renamed from: a */
        private String f122753a;

        /* renamed from: a */
        public static a m129714a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            a aVar = f122748a;
            if (aVar.toString().equals(lowerCase)) {
                return aVar;
            }
            a aVar2 = f122749b;
            if (aVar2.toString().equals(lowerCase)) {
                return aVar2;
            }
            a aVar3 = f122751d;
            if (aVar3.toString().equals(lowerCase)) {
                return aVar3;
            }
            a aVar4 = f122750c;
            if (aVar4.toString().equals(lowerCase)) {
                return aVar4;
            }
            a aVar5 = f122752e;
            if (aVar5.toString().equals(lowerCase)) {
                return aVar5;
            }
            return null;
        }

        public String toString() {
            return this.f122753a;
        }

        private a(String str) {
            this.f122753a = str;
        }
    }

    public C32016fm() {
        this.f122746a = a.f122748a;
        this.f122747a = new HashMap();
    }

    /* renamed from: a */
    public synchronized void m129712a(Map<String, String> map) {
        this.f122747a.putAll(map);
    }

    /* renamed from: b */
    public String mo129713b() {
        return null;
    }

    /* renamed from: a */
    public a m129709a() {
        return this.f122746a;
    }

    public C32016fm(Bundle bundle) {
        super(bundle);
        this.f122746a = a.f122748a;
        this.f122747a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.f122746a = a.m129714a(bundle.getString("ext_iq_type"));
        }
    }

    /* renamed from: a */
    public void m129711a(a aVar) {
        if (aVar == null) {
            this.f122746a = a.f122748a;
        } else {
            this.f122746a = aVar;
        }
    }

    @Override // com.xiaomi.push.AbstractC32018fo
    /* renamed from: a */
    public Bundle mo129708a() {
        Bundle bundleMo129708a = super.mo129708a();
        a aVar = this.f122746a;
        if (aVar != null) {
            bundleMo129708a.putString("ext_iq_type", aVar.toString());
        }
        return bundleMo129708a;
    }

    @Override // com.xiaomi.push.AbstractC32018fo
    /* renamed from: a */
    public String mo129710a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<iq ");
        if (m129745j() != null) {
            sb2.append("id=\"" + m129745j() + "\" ");
        }
        if (m129748l() != null) {
            sb2.append("to=\"");
            sb2.append(C32027fx.m129782a(m129748l()));
            sb2.append("\" ");
        }
        if (m129750m() != null) {
            sb2.append("from=\"");
            sb2.append(C32027fx.m129782a(m129750m()));
            sb2.append("\" ");
        }
        if (m129746k() != null) {
            sb2.append("chid=\"");
            sb2.append(C32027fx.m129782a(m129746k()));
            sb2.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f122747a.entrySet()) {
            sb2.append(C32027fx.m129782a(entry.getKey()));
            sb2.append("=\"");
            sb2.append(C32027fx.m129782a(entry.getValue()));
            sb2.append("\" ");
        }
        if (this.f122746a == null) {
            sb2.append("type=\"get\">");
        } else {
            sb2.append("type=\"");
            sb2.append(m129709a());
            sb2.append("\">");
        }
        String strMo129713b = mo129713b();
        if (strMo129713b != null) {
            sb2.append(strMo129713b);
        }
        sb2.append(m129754o());
        C32022fs c32022fsM129739a = m129739a();
        if (c32022fsM129739a != null) {
            sb2.append(c32022fsM129739a.m129763a());
        }
        sb2.append("</iq>");
        return sb2.toString();
    }
}
