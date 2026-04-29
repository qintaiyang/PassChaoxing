package com.xiaomi.push;

import android.os.Bundle;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32017fn extends AbstractC32018fo {

    /* renamed from: a */
    private boolean f122754a;

    /* renamed from: b */
    private String f122755b;

    /* renamed from: b */
    private boolean f122756b;

    /* renamed from: c */
    private String f122757c;

    /* renamed from: d */
    private String f122758d;

    /* renamed from: e */
    private String f122759e;

    /* renamed from: f */
    private String f122760f;

    /* renamed from: g */
    private String f122761g;

    /* renamed from: h */
    private String f122762h;

    /* renamed from: i */
    private String f122763i;

    /* renamed from: j */
    private String f122764j;

    /* renamed from: k */
    private String f122765k;

    /* renamed from: l */
    private String f122766l;

    public C32017fn() {
        this.f122755b = null;
        this.f122757c = null;
        this.f122754a = false;
        this.f122763i = "";
        this.f122764j = "";
        this.f122765k = "";
        this.f122766l = "";
        this.f122756b = false;
    }

    /* renamed from: a */
    public void m129717a(boolean z11) {
        this.f122754a = z11;
    }

    /* renamed from: b */
    public String m129718b() {
        return this.f122755b;
    }

    /* renamed from: c */
    public String m129721c() {
        return this.f122762h;
    }

    /* renamed from: d */
    public String m129723d() {
        return this.f122763i;
    }

    /* renamed from: e */
    public String m129725e() {
        return this.f122764j;
    }

    @Override // com.xiaomi.push.AbstractC32018fo
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C32017fn c32017fn = (C32017fn) obj;
            if (!super.equals(c32017fn)) {
                return false;
            }
            String str = this.f122760f;
            if (str == null ? c32017fn.f122760f != null : !str.equals(c32017fn.f122760f)) {
                return false;
            }
            String str2 = this.f122758d;
            if (str2 == null ? c32017fn.f122758d != null : !str2.equals(c32017fn.f122758d)) {
                return false;
            }
            String str3 = this.f122759e;
            if (str3 == null ? c32017fn.f122759e != null : !str3.equals(c32017fn.f122759e)) {
                return false;
            }
            String str4 = this.f122757c;
            if (str4 == null ? c32017fn.f122757c != null : !str4.equals(c32017fn.f122757c)) {
                return false;
            }
            if (this.f122755b == c32017fn.f122755b) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public String m129727f() {
        return this.f122765k;
    }

    /* renamed from: g */
    public String m129729g() {
        return this.f122766l;
    }

    /* renamed from: h */
    public void m129732h(String str) {
        this.f122760f = str;
    }

    /* renamed from: a */
    public void m129715a(String str) {
        this.f122762h = str;
    }

    /* renamed from: b */
    public void m129719b(String str) {
        this.f122763i = str;
    }

    /* renamed from: c */
    public void m129722c(String str) {
        this.f122764j = str;
    }

    /* renamed from: d */
    public void m129724d(String str) {
        this.f122765k = str;
    }

    /* renamed from: e */
    public void m129726e(String str) {
        this.f122766l = str;
    }

    /* renamed from: f */
    public void m129728f(String str) {
        this.f122755b = str;
    }

    /* renamed from: g */
    public void m129730g(String str) {
        this.f122759e = str;
    }

    /* renamed from: h */
    public String m129731h() {
        return this.f122758d;
    }

    @Override // com.xiaomi.push.AbstractC32018fo
    public int hashCode() {
        String str = this.f122755b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f122760f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f122757c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f122758d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f122759e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    /* renamed from: i */
    public void m129733i(String str) {
        this.f122757c = str;
    }

    /* renamed from: j */
    public void m129734j(String str) {
        this.f122758d = str;
    }

    /* renamed from: a */
    public void m129716a(String str, String str2) {
        this.f122760f = str;
        this.f122761g = str2;
    }

    /* renamed from: b */
    public void m129720b(boolean z11) {
        this.f122756b = z11;
    }

    @Override // com.xiaomi.push.AbstractC32018fo
    /* renamed from: a */
    public Bundle mo129708a() {
        Bundle bundleMo129708a = super.mo129708a();
        if (!TextUtils.isEmpty(this.f122755b)) {
            bundleMo129708a.putString("ext_msg_type", this.f122755b);
        }
        String str = this.f122758d;
        if (str != null) {
            bundleMo129708a.putString("ext_msg_lang", str);
        }
        String str2 = this.f122759e;
        if (str2 != null) {
            bundleMo129708a.putString("ext_msg_sub", str2);
        }
        String str3 = this.f122760f;
        if (str3 != null) {
            bundleMo129708a.putString("ext_msg_body", str3);
        }
        if (!TextUtils.isEmpty(this.f122761g)) {
            bundleMo129708a.putString("ext_body_encode", this.f122761g);
        }
        String str4 = this.f122757c;
        if (str4 != null) {
            bundleMo129708a.putString("ext_msg_thread", str4);
        }
        String str5 = this.f122762h;
        if (str5 != null) {
            bundleMo129708a.putString("ext_msg_appid", str5);
        }
        if (this.f122754a) {
            bundleMo129708a.putBoolean("ext_msg_trans", true);
        }
        if (!TextUtils.isEmpty(this.f122763i)) {
            bundleMo129708a.putString("ext_msg_seq", this.f122763i);
        }
        if (!TextUtils.isEmpty(this.f122764j)) {
            bundleMo129708a.putString("ext_msg_mseq", this.f122764j);
        }
        if (!TextUtils.isEmpty(this.f122765k)) {
            bundleMo129708a.putString("ext_msg_fseq", this.f122765k);
        }
        if (this.f122756b) {
            bundleMo129708a.putBoolean("ext_msg_encrypt", true);
        }
        if (!TextUtils.isEmpty(this.f122766l)) {
            bundleMo129708a.putString("ext_msg_status", this.f122766l);
        }
        return bundleMo129708a;
    }

    public C32017fn(Bundle bundle) {
        super(bundle);
        this.f122755b = null;
        this.f122757c = null;
        this.f122754a = false;
        this.f122763i = "";
        this.f122764j = "";
        this.f122765k = "";
        this.f122766l = "";
        this.f122756b = false;
        this.f122755b = bundle.getString("ext_msg_type");
        this.f122758d = bundle.getString("ext_msg_lang");
        this.f122757c = bundle.getString("ext_msg_thread");
        this.f122759e = bundle.getString("ext_msg_sub");
        this.f122760f = bundle.getString("ext_msg_body");
        this.f122761g = bundle.getString("ext_body_encode");
        this.f122762h = bundle.getString("ext_msg_appid");
        this.f122754a = bundle.getBoolean("ext_msg_trans", false);
        this.f122756b = bundle.getBoolean("ext_msg_encrypt", false);
        this.f122763i = bundle.getString("ext_msg_seq");
        this.f122764j = bundle.getString("ext_msg_mseq");
        this.f122765k = bundle.getString("ext_msg_fseq");
        this.f122766l = bundle.getString("ext_msg_status");
    }

    @Override // com.xiaomi.push.AbstractC32018fo
    /* renamed from: a */
    public String mo129710a() {
        C32022fs c32022fsM129739a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<message");
        if (m129756p() != null) {
            sb2.append(" xmlns=\"");
            sb2.append(m129756p());
            sb2.append("\"");
        }
        if (this.f122758d != null) {
            sb2.append(" xml:lang=\"");
            sb2.append(m129731h());
            sb2.append("\"");
        }
        if (m129745j() != null) {
            sb2.append(" id=\"");
            sb2.append(m129745j());
            sb2.append("\"");
        }
        if (m129748l() != null) {
            sb2.append(" to=\"");
            sb2.append(C32027fx.m129782a(m129748l()));
            sb2.append("\"");
        }
        if (!TextUtils.isEmpty(m129723d())) {
            sb2.append(" seq=\"");
            sb2.append(m129723d());
            sb2.append("\"");
        }
        if (!TextUtils.isEmpty(m129725e())) {
            sb2.append(" mseq=\"");
            sb2.append(m129725e());
            sb2.append("\"");
        }
        if (!TextUtils.isEmpty(m129727f())) {
            sb2.append(" fseq=\"");
            sb2.append(m129727f());
            sb2.append("\"");
        }
        if (!TextUtils.isEmpty(m129729g())) {
            sb2.append(" status=\"");
            sb2.append(m129729g());
            sb2.append("\"");
        }
        if (m129750m() != null) {
            sb2.append(" from=\"");
            sb2.append(C32027fx.m129782a(m129750m()));
            sb2.append("\"");
        }
        if (m129746k() != null) {
            sb2.append(" chid=\"");
            sb2.append(C32027fx.m129782a(m129746k()));
            sb2.append("\"");
        }
        if (this.f122754a) {
            sb2.append(" transient=\"true\"");
        }
        if (!TextUtils.isEmpty(this.f122762h)) {
            sb2.append(" appid=\"");
            sb2.append(m129721c());
            sb2.append("\"");
        }
        if (!TextUtils.isEmpty(this.f122755b)) {
            sb2.append(" type=\"");
            sb2.append(this.f122755b);
            sb2.append("\"");
        }
        if (this.f122756b) {
            sb2.append(" s=\"1\"");
        }
        sb2.append(">");
        if (this.f122759e != null) {
            sb2.append("<subject>");
            sb2.append(C32027fx.m129782a(this.f122759e));
            sb2.append("</subject>");
        }
        if (this.f122760f != null) {
            sb2.append("<body");
            if (!TextUtils.isEmpty(this.f122761g)) {
                sb2.append(" encode=\"");
                sb2.append(this.f122761g);
                sb2.append("\"");
            }
            sb2.append(">");
            sb2.append(C32027fx.m129782a(this.f122760f));
            sb2.append("</body>");
        }
        if (this.f122757c != null) {
            sb2.append("<thread>");
            sb2.append(this.f122757c);
            sb2.append("</thread>");
        }
        if ("error".equalsIgnoreCase(this.f122755b) && (c32022fsM129739a = m129739a()) != null) {
            sb2.append(c32022fsM129739a.m129763a());
        }
        sb2.append(m129754o());
        sb2.append("</message>");
        return sb2.toString();
    }
}
