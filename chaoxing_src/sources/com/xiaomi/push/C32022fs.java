package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fs */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32022fs {

    /* renamed from: a */
    private int f122802a;

    /* renamed from: a */
    private String f122803a;

    /* renamed from: a */
    private List<C32015fl> f122804a;

    /* renamed from: b */
    private String f122805b;

    /* renamed from: c */
    private String f122806c;

    /* renamed from: d */
    private String f122807d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.fs$a */
    public static class a {

        /* renamed from: a */
        public static final a f122808a = new a("internal-server-error");

        /* renamed from: b */
        public static final a f122809b = new a("forbidden");

        /* renamed from: c */
        public static final a f122810c = new a("bad-request");

        /* renamed from: d */
        public static final a f122811d = new a("conflict");

        /* renamed from: e */
        public static final a f122812e = new a("feature-not-implemented");

        /* renamed from: f */
        public static final a f122813f = new a("gone");

        /* renamed from: g */
        public static final a f122814g = new a("item-not-found");

        /* renamed from: h */
        public static final a f122815h = new a("jid-malformed");

        /* renamed from: i */
        public static final a f122816i = new a("not-acceptable");

        /* renamed from: j */
        public static final a f122817j = new a("not-allowed");

        /* renamed from: k */
        public static final a f122818k = new a("not-authorized");

        /* renamed from: l */
        public static final a f122819l = new a("payment-required");

        /* renamed from: m */
        public static final a f122820m = new a("recipient-unavailable");

        /* renamed from: n */
        public static final a f122821n = new a("redirect");

        /* renamed from: o */
        public static final a f122822o = new a("registration-required");

        /* renamed from: p */
        public static final a f122823p = new a("remote-server-error");

        /* renamed from: q */
        public static final a f122824q = new a("remote-server-not-found");

        /* renamed from: r */
        public static final a f122825r = new a("remote-server-timeout");

        /* renamed from: s */
        public static final a f122826s = new a("resource-constraint");

        /* renamed from: t */
        public static final a f122827t = new a("service-unavailable");

        /* renamed from: u */
        public static final a f122828u = new a("subscription-required");

        /* renamed from: v */
        public static final a f122829v = new a("undefined-condition");

        /* renamed from: w */
        public static final a f122830w = new a("unexpected-request");

        /* renamed from: x */
        public static final a f122831x = new a("request-timeout");

        /* renamed from: a */
        private String f122832a;

        public String toString() {
            return this.f122832a;
        }

        public a(String str) {
            this.f122832a = str;
        }
    }

    public C32022fs(a aVar) {
        this.f122804a = null;
        m129761a(aVar);
        this.f122807d = null;
    }

    /* renamed from: a */
    private void m129761a(a aVar) {
        this.f122805b = aVar.f122832a;
    }

    /* renamed from: a */
    public Bundle m129762a() {
        Bundle bundle = new Bundle();
        String str = this.f122803a;
        if (str != null) {
            bundle.putString("ext_err_type", str);
        }
        bundle.putInt("ext_err_code", this.f122802a);
        String str2 = this.f122806c;
        if (str2 != null) {
            bundle.putString("ext_err_reason", str2);
        }
        String str3 = this.f122805b;
        if (str3 != null) {
            bundle.putString("ext_err_cond", str3);
        }
        String str4 = this.f122807d;
        if (str4 != null) {
            bundle.putString("ext_err_msg", str4);
        }
        List<C32015fl> list = this.f122804a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            Iterator<C32015fl> it = this.f122804a.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                Bundle bundleM129699a = it.next().m129699a();
                if (bundleM129699a != null) {
                    bundleArr[i11] = bundleM129699a;
                    i11++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f122805b;
        if (str != null) {
            sb2.append(str);
        }
        sb2.append("(");
        sb2.append(this.f122802a);
        sb2.append(")");
        if (this.f122807d != null) {
            sb2.append(" ");
            sb2.append(this.f122807d);
        }
        return sb2.toString();
    }

    public C32022fs(int i11, String str, String str2, String str3, String str4, List<C32015fl> list) {
        this.f122802a = i11;
        this.f122803a = str;
        this.f122806c = str2;
        this.f122805b = str3;
        this.f122807d = str4;
        this.f122804a = list;
    }

    public C32022fs(Bundle bundle) {
        this.f122804a = null;
        this.f122802a = bundle.getInt("ext_err_code");
        if (bundle.containsKey("ext_err_type")) {
            this.f122803a = bundle.getString("ext_err_type");
        }
        this.f122805b = bundle.getString("ext_err_cond");
        this.f122806c = bundle.getString("ext_err_reason");
        this.f122807d = bundle.getString("ext_err_msg");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f122804a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                C32015fl c32015flM129696a = C32015fl.m129696a((Bundle) parcelable);
                if (c32015flM129696a != null) {
                    this.f122804a.add(c32015flM129696a);
                }
            }
        }
    }

    /* renamed from: a */
    public String m129763a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<error code=\"");
        sb2.append(this.f122802a);
        sb2.append("\"");
        if (this.f122803a != null) {
            sb2.append(" type=\"");
            sb2.append(this.f122803a);
            sb2.append("\"");
        }
        if (this.f122806c != null) {
            sb2.append(" reason=\"");
            sb2.append(this.f122806c);
            sb2.append("\"");
        }
        sb2.append(">");
        if (this.f122805b != null) {
            sb2.append("<");
            sb2.append(this.f122805b);
            sb2.append(" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\"/>");
        }
        if (this.f122807d != null) {
            sb2.append("<text xml:lang=\"en\" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\">");
            sb2.append(this.f122807d);
            sb2.append("</text>");
        }
        Iterator<C32015fl> it = m129764a().iterator();
        while (it.hasNext()) {
            sb2.append(it.next().mo129707d());
        }
        sb2.append("</error>");
        return sb2.toString();
    }

    /* renamed from: a */
    public synchronized List<C32015fl> m129764a() {
        List<C32015fl> list = this.f122804a;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return Collections.unmodifiableList(list);
    }
}
