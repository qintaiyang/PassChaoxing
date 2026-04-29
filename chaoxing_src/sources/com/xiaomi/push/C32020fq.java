package com.xiaomi.push;

import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32020fq extends AbstractC32018fo {

    /* renamed from: a */
    private int f122782a;

    /* renamed from: a */
    private a f122783a;

    /* renamed from: a */
    private b f122784a;

    /* renamed from: b */
    private String f122785b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.fq$a */
    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.fq$b */
    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public C32020fq(b bVar) {
        this.f122784a = b.available;
        this.f122785b = null;
        this.f122782a = Integer.MIN_VALUE;
        this.f122783a = null;
        m129759a(bVar);
    }

    @Override // com.xiaomi.push.AbstractC32018fo
    /* renamed from: a */
    public Bundle mo129708a() {
        Bundle bundleMo129708a = super.mo129708a();
        b bVar = this.f122784a;
        if (bVar != null) {
            bundleMo129708a.putString("ext_pres_type", bVar.toString());
        }
        String str = this.f122785b;
        if (str != null) {
            bundleMo129708a.putString("ext_pres_status", str);
        }
        int i11 = this.f122782a;
        if (i11 != Integer.MIN_VALUE) {
            bundleMo129708a.putInt("ext_pres_prio", i11);
        }
        a aVar = this.f122783a;
        if (aVar != null && aVar != a.available) {
            bundleMo129708a.putString("ext_pres_mode", aVar.toString());
        }
        return bundleMo129708a;
    }

    public C32020fq(Bundle bundle) {
        super(bundle);
        this.f122784a = b.available;
        this.f122785b = null;
        this.f122782a = Integer.MIN_VALUE;
        this.f122783a = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f122784a = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.f122785b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.f122782a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f122783a = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    /* renamed from: a */
    public void m129759a(b bVar) {
        if (bVar != null) {
            this.f122784a = bVar;
            return;
        }
        throw new NullPointerException("Type cannot be null");
    }

    /* renamed from: a */
    public void m129760a(String str) {
        this.f122785b = str;
    }

    /* renamed from: a */
    public void m129757a(int i11) {
        if (i11 >= -128 && i11 <= 128) {
            this.f122782a = i11;
            return;
        }
        throw new IllegalArgumentException("Priority value " + i11 + " is not valid. Valid range is -128 through 128.");
    }

    /* renamed from: a */
    public void m129758a(a aVar) {
        this.f122783a = aVar;
    }

    @Override // com.xiaomi.push.AbstractC32018fo
    /* renamed from: a */
    public String mo129710a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<presence");
        if (m129756p() != null) {
            sb2.append(" xmlns=\"");
            sb2.append(m129756p());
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
        if (this.f122784a != null) {
            sb2.append(" type=\"");
            sb2.append(this.f122784a);
            sb2.append("\"");
        }
        sb2.append(">");
        if (this.f122785b != null) {
            sb2.append("<status>");
            sb2.append(C32027fx.m129782a(this.f122785b));
            sb2.append("</status>");
        }
        if (this.f122782a != Integer.MIN_VALUE) {
            sb2.append("<priority>");
            sb2.append(this.f122782a);
            sb2.append("</priority>");
        }
        a aVar = this.f122783a;
        if (aVar != null && aVar != a.available) {
            sb2.append("<show>");
            sb2.append(this.f122783a);
            sb2.append("</show>");
        }
        sb2.append(m129754o());
        C32022fs c32022fsM129739a = m129739a();
        if (c32022fsM129739a != null) {
            sb2.append(c32022fsM129739a.m129763a());
        }
        sb2.append("</presence>");
        return sb2.toString();
    }
}
