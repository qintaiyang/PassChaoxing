package com.vivo.push;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31808v {

    /* renamed from: a */
    private int f121693a;

    /* renamed from: b */
    private String f121694b;

    /* renamed from: a */
    public final String m128163a() {
        return this.f121694b;
    }

    /* renamed from: b */
    public final int m128167b() {
        return this.f121693a;
    }

    /* renamed from: c */
    public abstract void mo127674c(C31653d c31653d);

    /* renamed from: c */
    public boolean mo127725c() {
        return false;
    }

    /* renamed from: d */
    public abstract void mo127675d(C31653d c31653d);

    /* renamed from: e */
    private void m128162e(C31653d c31653d) {
        c31653d.m127755a("command", this.f121693a);
        c31653d.m127758a("client_pkgname", this.f121694b);
        mo127674c(c31653d);
    }

    /* renamed from: a */
    public final void m128166a(String str) {
        this.f121694b = str;
    }

    /* renamed from: b */
    public final void m128168b(Intent intent) {
        C31653d c31653dM127752a = C31653d.m127752a(intent);
        if (c31653dM127752a == null) {
            C31802u.m128143b("PushCommand", "bundleWapper is null");
            return;
        }
        c31653dM127752a.m127755a("method", this.f121693a);
        m128162e(c31653dM127752a);
        Bundle bundleM127764b = c31653dM127752a.m127764b();
        if (bundleM127764b != null) {
            intent.putExtras(bundleM127764b);
        }
    }

    public AbstractC31808v(int i11) {
        this.f121693a = -1;
        if (i11 >= 0) {
            this.f121693a = i11;
            return;
        }
        throw new IllegalArgumentException("PushCommand: the value of command must > 0.");
    }

    /* renamed from: a */
    public final void m128164a(Intent intent) {
        C31653d c31653dM127752a = C31653d.m127752a(intent);
        if (c31653dM127752a == null) {
            C31802u.m128143b("PushCommand", "bundleWapper is null");
            return;
        }
        m128165a(c31653dM127752a);
        Bundle bundleM127764b = c31653dM127752a.m127764b();
        if (bundleM127764b != null) {
            intent.putExtras(bundleM127764b);
        }
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: a */
    public final void m128165a(C31653d c31653d) {
        String strM128170a = C31810x.m128170a(this.f121693a);
        if (strM128170a == null) {
            strM128170a = "";
        }
        c31653d.m127758a("method", strM128170a);
        m128162e(c31653d);
    }

    /* renamed from: b */
    public final void m128169b(C31653d c31653d) {
        String strM127753a = c31653d.m127753a();
        if (!TextUtils.isEmpty(strM127753a)) {
            this.f121694b = strM127753a;
        } else {
            this.f121694b = c31653d.m127754a("client_pkgname");
        }
        mo127675d(c31653d);
    }
}
