package com.vivo.push.restructure.p488a;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UnvarnishedMessage;
import com.vivo.push.restructure.request.p492a.C31750a;
import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.C31803v;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31740b implements InterfaceC31724a {

    /* renamed from: a */
    private Intent f121552a;

    /* renamed from: c */
    private C31750a f121554c;

    /* renamed from: e */
    private InsideNotificationItem f121556e;

    /* renamed from: f */
    private UnvarnishedMessage f121557f;

    /* renamed from: b */
    private String f121553b = "";

    /* renamed from: d */
    private String f121555d = "";

    /* renamed from: o */
    private InsideNotificationItem m127951o() {
        InsideNotificationItem insideNotificationItem = this.f121556e;
        if (insideNotificationItem != null) {
            return insideNotificationItem;
        }
        Intent intent = this.f121552a;
        InsideNotificationItem insideNotificationItemM128153a = null;
        if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra("notification_v1");
                if (stringExtra != null && (insideNotificationItemM128153a = C31803v.m128153a(stringExtra)) != null) {
                    insideNotificationItemM128153a.setMsgId(Long.parseLong(mo127919a()));
                }
            } catch (Exception e11) {
                C31802u.m128134a("ReceivedMessageImpl", "getNotificationMessage " + e11.getMessage());
            }
        }
        this.f121556e = insideNotificationItemM128153a;
        return insideNotificationItemM128153a;
    }

    /* renamed from: p */
    private UnvarnishedMessage m127952p() {
        UnvarnishedMessage unvarnishedMessage = this.f121557f;
        if (unvarnishedMessage != null) {
            return unvarnishedMessage;
        }
        Intent intent = this.f121552a;
        UnvarnishedMessage unvarnishedMessage2 = null;
        if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra("msg_v1");
                if (!TextUtils.isEmpty(stringExtra)) {
                    UnvarnishedMessage unvarnishedMessage3 = new UnvarnishedMessage(stringExtra);
                    try {
                        unvarnishedMessage3.setMsgId(Long.parseLong(mo127919a()));
                        unvarnishedMessage2 = unvarnishedMessage3;
                    } catch (Exception e11) {
                        e = e11;
                        unvarnishedMessage2 = unvarnishedMessage3;
                        C31802u.m128134a("ReceivedMessageImpl", "getTransmissionMessage " + e.getMessage());
                        this.f121557f = unvarnishedMessage2;
                        return unvarnishedMessage2;
                    }
                }
            } catch (Exception e12) {
                e = e12;
            }
        }
        this.f121557f = unvarnishedMessage2;
        return unvarnishedMessage2;
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: a */
    public final String mo127919a() {
        Bundle extras;
        Intent intent = this.f121552a;
        long j11 = (intent == null || (extras = intent.getExtras()) == null) ? 0L : extras.getLong("notify_id", 0L);
        return j11 != 0 ? String.valueOf(j11) : "";
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: b */
    public final Intent mo127920b() {
        return this.f121552a;
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: c */
    public final String mo127921c() {
        if (TextUtils.isEmpty(this.f121553b)) {
            this.f121553b = this.f121552a.getStringExtra("req_id");
        }
        return this.f121553b;
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: d */
    public final long mo127922d() {
        Intent intent = this.f121552a;
        if (intent != null) {
            return intent.getLongExtra("ipc_start_time", 0L);
        }
        return 0L;
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: e */
    public final boolean mo127923e() {
        Intent intent = this.f121552a;
        if (intent != null) {
            return intent.getBooleanExtra("core_support_monitor", false);
        }
        return false;
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: f */
    public final boolean mo127924f() {
        Bundle extras;
        Intent intent = this.f121552a;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        return extras.getBoolean("client_collect_node", false);
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: h */
    public final C31750a mo127926h() {
        String stringExtra;
        C31751a c31751a;
        if (this.f121554c == null && (stringExtra = this.f121552a.getStringExtra("cf_content")) != null) {
            try {
                c31751a = new C31751a(stringExtra);
            } catch (JSONException unused) {
                c31751a = null;
            }
            if (c31751a != null) {
                this.f121554c = C31750a.f121570a.mo127773a(c31751a);
            }
        }
        return this.f121554c;
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: i */
    public final String mo127927i() {
        if (TextUtils.isEmpty(this.f121555d)) {
            this.f121555d = this.f121552a.getStringExtra("content");
        }
        return this.f121555d;
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: j */
    public final int mo127928j() {
        Intent intent = this.f121552a;
        if (intent == null) {
            return -1;
        }
        int intExtra = intent.getIntExtra("command", -1);
        return intExtra < 0 ? this.f121552a.getIntExtra("method", -1) : intExtra;
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: k */
    public final int mo127929k() {
        if (this.f121552a == null) {
            return 0;
        }
        if (m127949m() && m127951o() != null) {
            return m127951o().getTargetType();
        }
        if (!m127950n() || m127952p() == null) {
            return 0;
        }
        return m127952p().getTargetType();
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: l */
    public final String mo127930l() {
        return this.f121552a == null ? "" : (!m127949m() || m127951o() == null) ? (!m127950n() || m127952p() == null) ? "" : m127952p().getTragetContent() : m127951o().getTragetContent();
    }

    public C31740b(Intent intent) {
        this.f121552a = intent;
    }

    /* renamed from: m */
    private boolean m127949m() {
        if (mo127928j() == 4) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    private boolean m127950n() {
        if (mo127928j() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.vivo.push.restructure.p488a.InterfaceC31724a
    /* renamed from: g */
    public final boolean mo127925g() {
        C31750a c31750aMo127926h = mo127926h();
        if (c31750aMo127926h != null && c31750aMo127926h.m127980a() == 2018) {
            return true;
        }
        return false;
    }
}
