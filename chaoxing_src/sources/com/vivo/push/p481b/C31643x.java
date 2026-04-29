package com.vivo.push.p481b;

import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import com.heytap.mcssdk.constant.C27108b;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31653d;
import com.vivo.push.util.C31802u;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31643x extends AbstractC31808v {

    /* renamed from: a */
    private HashMap<String, String> f121367a;

    /* renamed from: b */
    private long f121368b;

    public C31643x() {
        super(UIMsg.MsgDefine.MSG_ONLINE_UPDATA);
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        this.f121367a = (HashMap) c31653d.m127767d("ReporterCommand.EXTRA_PARAMS");
        this.f121368b = c31653d.m127763b("ReporterCommand.EXTRA_REPORTER_TYPE", this.f121368b);
    }

    public C31643x(long j11) {
        this();
        this.f121368b = j11;
    }

    /* renamed from: a */
    public final void m127727a(HashMap<String, String> map) {
        this.f121367a = map;
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        c31653d.m127757a("ReporterCommand.EXTRA_PARAMS", this.f121367a);
        c31653d.m127756a("ReporterCommand.EXTRA_REPORTER_TYPE", this.f121368b);
    }

    @Override // com.vivo.push.AbstractC31808v
    public final String toString() {
        return "ReporterCommand（" + this.f121368b + ")";
    }

    /* renamed from: d */
    public final void m127728d() {
        if (this.f121367a == null) {
            C31802u.m128151d("ReporterCommand", "reportParams is empty");
            return;
        }
        StringBuilder sb2 = new StringBuilder("report message reportType:");
        sb2.append(this.f121368b);
        sb2.append(",msgId:");
        String str = this.f121367a.get(C27108b.f102096c);
        if (TextUtils.isEmpty(str)) {
            str = this.f121367a.get("message_id");
        }
        sb2.append(str);
        C31802u.m128151d("ReporterCommand", sb2.toString());
    }
}
