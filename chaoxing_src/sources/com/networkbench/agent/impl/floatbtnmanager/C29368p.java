package com.networkbench.agent.impl.floatbtnmanager;

import android.text.TextUtils;
import com.networkbench.agent.impl.data.p392a.C29251a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29368p {

    /* renamed from: k */
    private static final String f110961k = "\\.";

    /* renamed from: a */
    public C29251a f110962a;

    /* renamed from: b */
    private String f110963b;

    /* renamed from: c */
    private String f110964c;

    /* renamed from: d */
    private String f110965d;

    /* renamed from: e */
    private String f110966e;

    /* renamed from: f */
    private String f110967f;

    /* renamed from: g */
    private String f110968g;

    /* renamed from: h */
    private String f110969h;

    /* renamed from: i */
    private String f110970i;

    /* renamed from: j */
    private String f110971j;

    /* renamed from: a */
    public String m118210a() {
        return this.f110963b;
    }

    /* renamed from: b */
    public void m118213b(String str) {
        this.f110971j = str;
        String[] strArrSplit = str.split(f110961k);
        if (strArrSplit == null || strArrSplit.length != 2) {
            m118215c("0");
        } else {
            m118215c(strArrSplit[1]);
        }
    }

    /* renamed from: c */
    public void m118215c(String str) {
        this.f110963b = str;
    }

    /* renamed from: d */
    public void m118217d(String str) {
        if (str == null) {
            str = "";
        }
        this.f110964c = str;
    }

    /* renamed from: e */
    public String m118218e() {
        return this.f110966e;
    }

    /* renamed from: f */
    public String m118220f() {
        return this.f110969h;
    }

    /* renamed from: g */
    public String m118222g() {
        if (TextUtils.isEmpty(this.f110967f)) {
            this.f110967f = this.f110964c;
        }
        return this.f110967f;
    }

    /* renamed from: h */
    public void m118225h(String str) {
        this.f110967f = str;
    }

    /* renamed from: a */
    public void m118211a(String str) {
        this.f110969h = str;
    }

    /* renamed from: c */
    public String m118214c() {
        return this.f110964c;
    }

    /* renamed from: d */
    public String m118216d() {
        return this.f110965d;
    }

    /* renamed from: e */
    public void m118219e(String str) {
        this.f110965d = str;
    }

    /* renamed from: f */
    public void m118221f(String str) {
        this.f110966e = str;
    }

    /* renamed from: h */
    public String m118224h() {
        return this.f110970i;
    }

    /* renamed from: i */
    public void m118226i(String str) {
        this.f110970i = str;
    }

    public String toString() {
        return "appId:" + this.f110963b + ", className:" + this.f110964c + ", methodName:" + this.f110965d + ", optTypeId:" + this.f110966e + ", vcName:" + this.f110967f + ", acName:" + this.f110968g + ", token:" + this.f110969h + ", imgPath:" + this.f110970i;
    }

    /* renamed from: g */
    public void m118223g(String str) {
        this.f110968g = str;
    }

    /* renamed from: b */
    public String m118212b() {
        if (TextUtils.isEmpty(this.f110968g)) {
            this.f110968g = this.f110965d;
        }
        return this.f110968g;
    }
}
