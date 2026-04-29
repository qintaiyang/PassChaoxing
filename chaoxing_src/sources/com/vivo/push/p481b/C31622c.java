package com.vivo.push.p481b;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31653d;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31622c extends AbstractC31808v {

    /* renamed from: a */
    private String f121321a;

    /* renamed from: b */
    private String f121322b;

    /* renamed from: c */
    private long f121323c;

    /* renamed from: d */
    private int f121324d;

    /* renamed from: e */
    private int f121325e;

    /* renamed from: f */
    private String f121326f;

    /* renamed from: g */
    private String f121327g;

    /* renamed from: h */
    private String f121328h;

    /* renamed from: b */
    public final void m127678b(int i11) {
        this.f121325e = i11;
    }

    /* renamed from: c */
    public final void m127680c(String str) {
        this.f121328h = str;
    }

    /* renamed from: d */
    public final int m127681d() {
        return this.f121325e;
    }

    /* renamed from: e */
    public final void m127683e() {
        this.f121326f = null;
    }

    /* renamed from: a */
    public final int m127677a(Context context) {
        if (this.f121324d == -1) {
            String strM128163a = this.f121322b;
            if (TextUtils.isEmpty(strM128163a)) {
                C31802u.m128134a("BaseAppCommand", "pkg name is null");
                strM128163a = m128163a();
                if (TextUtils.isEmpty(strM128163a)) {
                    C31802u.m128134a("BaseAppCommand", "src is null");
                    return -1;
                }
            }
            this.f121324d = C31776aa.m128026b(context, strM128163a);
            if (!TextUtils.isEmpty(this.f121326f)) {
                this.f121324d = 2;
            }
        }
        return this.f121324d;
    }

    /* renamed from: b */
    public final void m127679b(String str) {
        this.f121321a = str;
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public void mo127674c(C31653d c31653d) {
        c31653d.m127758a("req_id", this.f121321a);
        c31653d.m127758a("package_name", this.f121322b);
        c31653d.m127756a("sdk_version", 341L);
        c31653d.m127755a("PUSH_APP_STATUS", this.f121324d);
        if (!TextUtils.isEmpty(this.f121326f)) {
            c31653d.m127758a("BaseAppCommand.EXTRA__HYBRIDVERSION", this.f121326f);
        }
        c31653d.m127758a("BaseAppCommand.EXTRA_APPID", this.f121328h);
        c31653d.m127758a("BaseAppCommand.EXTRA_APPKEY", this.f121327g);
    }

    /* renamed from: d */
    public final void m127682d(String str) {
        this.f121327g = str;
    }

    /* renamed from: f */
    public final String m127684f() {
        return this.f121321a;
    }

    @Override // com.vivo.push.AbstractC31808v
    public String toString() {
        return "BaseAppCommand";
    }

    public C31622c(int i11, String str) {
        super(i11);
        this.f121323c = -1L;
        this.f121324d = -1;
        this.f121321a = null;
        this.f121322b = str;
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public void mo127675d(C31653d c31653d) {
        this.f121321a = c31653d.m127754a("req_id");
        this.f121322b = c31653d.m127754a("package_name");
        this.f121323c = c31653d.m127763b("sdk_version", 0L);
        this.f121324d = c31653d.m127762b("PUSH_APP_STATUS", 0);
        this.f121326f = c31653d.m127754a("BaseAppCommand.EXTRA__HYBRIDVERSION");
        this.f121328h = c31653d.m127754a("BaseAppCommand.EXTRA_APPID");
        this.f121327g = c31653d.m127754a("BaseAppCommand.EXTRA_APPKEY");
    }
}
