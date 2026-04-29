package com.vivo.push.p481b;

import android.text.TextUtils;
import com.vivo.push.C31653d;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.util.C31803v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31636q extends AbstractC31641v {

    /* renamed from: a */
    protected InsideNotificationItem f121356a;

    /* renamed from: b */
    private String f121357b;

    public C31636q() {
        super(4);
    }

    /* renamed from: d */
    public final InsideNotificationItem m127715d() {
        return this.f121356a;
    }

    @Override // com.vivo.push.p481b.AbstractC31641v, com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        String strM127754a = c31653d.m127754a("notification_v1");
        this.f121357b = strM127754a;
        if (TextUtils.isEmpty(strM127754a)) {
            return;
        }
        InsideNotificationItem insideNotificationItemM128153a = C31803v.m128153a(this.f121357b);
        this.f121356a = insideNotificationItemM128153a;
        if (insideNotificationItemM128153a != null) {
            insideNotificationItemM128153a.setMsgId(m127723f());
        }
    }

    /* renamed from: e */
    public final String m127716e() {
        if (!TextUtils.isEmpty(this.f121357b)) {
            return this.f121357b;
        }
        InsideNotificationItem insideNotificationItem = this.f121356a;
        if (insideNotificationItem == null) {
            return null;
        }
        return C31803v.m128155b(insideNotificationItem);
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "OnNotifyArrivedCommand";
    }

    @Override // com.vivo.push.p481b.AbstractC31641v, com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        String strM128155b = C31803v.m128155b(this.f121356a);
        this.f121357b = strM128155b;
        c31653d.m127758a("notification_v1", strM128155b);
    }
}
