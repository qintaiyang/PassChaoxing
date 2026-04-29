package com.vivo.push.p481b;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31653d;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.util.C31803v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31635p extends AbstractC31808v {

    /* renamed from: a */
    private String f121346a;

    /* renamed from: b */
    private String f121347b;

    /* renamed from: c */
    private byte[] f121348c;

    /* renamed from: d */
    private long f121349d;

    /* renamed from: e */
    private InsideNotificationItem f121350e;

    /* renamed from: f */
    private String f121351f;

    /* renamed from: g */
    private String f121352g;

    /* renamed from: h */
    private Uri f121353h;

    /* renamed from: i */
    private String f121354i;

    /* renamed from: j */
    private Bundle f121355j;

    public C31635p(String str, long j11, InsideNotificationItem insideNotificationItem) {
        super(5);
        this.f121346a = str;
        this.f121349d = j11;
        this.f121350e = insideNotificationItem;
    }

    /* renamed from: c */
    public final void m127705c(String str) {
        this.f121352g = str;
    }

    /* renamed from: d */
    public final String m127706d() {
        return this.f121346a;
    }

    /* renamed from: e */
    public final long m127708e() {
        return this.f121349d;
    }

    /* renamed from: e */
    private static Uri m127702e(String str) {
        try {
            return Uri.parse(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public final void m127703a(Uri uri) {
        this.f121353h = uri;
    }

    /* renamed from: b */
    public final void m127704b(String str) {
        this.f121351f = str;
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        c31653d.m127758a("package_name", this.f121346a);
        c31653d.m127756a("notify_id", this.f121349d);
        c31653d.m127758a("notification_v1", C31803v.m128155b(this.f121350e));
        c31653d.m127758a("open_pkg_name", this.f121347b);
        c31653d.m127761a("open_pkg_name_encode", this.f121348c);
        c31653d.m127758a("notify_action", this.f121351f);
        c31653d.m127758a("notify_componet_pkg", this.f121352g);
        c31653d.m127758a("notify_componet_class_name", this.f121354i);
        Uri uri = this.f121353h;
        if (uri != null) {
            c31653d.m127758a("notify_uri_data", uri.toString());
        }
    }

    /* renamed from: d */
    public final void m127707d(String str) {
        this.f121354i = str;
    }

    /* renamed from: f */
    public final InsideNotificationItem m127709f() {
        return this.f121350e;
    }

    /* renamed from: g */
    public final String m127710g() {
        return this.f121351f;
    }

    /* renamed from: h */
    public final String m127711h() {
        return this.f121352g;
    }

    /* renamed from: i */
    public final String m127712i() {
        return this.f121354i;
    }

    /* renamed from: j */
    public final Uri m127713j() {
        return this.f121353h;
    }

    /* renamed from: k */
    public final Bundle m127714k() {
        if (this.f121355j == null) {
            return null;
        }
        Bundle bundle = new Bundle(this.f121355j);
        try {
            bundle.remove("command_type");
            bundle.remove("security_avoid_pull");
            bundle.remove("security_avoid_pull_rsa");
            bundle.remove("security_avoid_rsa_public_key");
            bundle.remove("security_avoid_rsa_public_key");
            bundle.remove("notify_action");
            bundle.remove("notify_componet_pkg");
            bundle.remove("notify_componet_class_name");
            bundle.remove("notification_v1");
            bundle.remove("command");
            bundle.remove("package_name");
            bundle.remove("method");
            return bundle;
        } catch (Exception e11) {
            e11.printStackTrace();
            return bundle;
        }
    }

    @Override // com.vivo.push.AbstractC31808v
    public final String toString() {
        return "OnNotificationClickCommand";
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        this.f121346a = c31653d.m127754a("package_name");
        this.f121349d = c31653d.m127763b("notify_id", -1L);
        this.f121347b = c31653d.m127754a("open_pkg_name");
        this.f121348c = c31653d.m127765b("open_pkg_name_encode");
        this.f121351f = c31653d.m127754a("notify_action");
        this.f121352g = c31653d.m127754a("notify_componet_pkg");
        this.f121354i = c31653d.m127754a("notify_componet_class_name");
        String strM127754a = c31653d.m127754a("notification_v1");
        if (!TextUtils.isEmpty(strM127754a)) {
            this.f121350e = C31803v.m128153a(strM127754a);
        }
        InsideNotificationItem insideNotificationItem = this.f121350e;
        if (insideNotificationItem != null) {
            insideNotificationItem.setMsgId(this.f121349d);
        }
        String strM127754a2 = c31653d.m127754a("notify_uri_data");
        if (!TextUtils.isEmpty(strM127754a2)) {
            this.f121353h = m127702e(strM127754a2);
        }
        this.f121355j = c31653d.m127764b();
    }

    public C31635p() {
        super(5);
    }
}
