package com.vivo.push.p481b;

import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31627h extends AbstractC31808v {

    /* renamed from: a */
    private String f121331a;

    /* renamed from: b */
    private String f121332b;

    public C31627h() {
        super(UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD);
    }

    public C31627h(String str) {
        this();
        this.f121331a = str;
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        c31653d.m127758a("MsgArriveCommand.MSG_TAG", this.f121331a);
        if (TextUtils.isEmpty(this.f121332b)) {
            return;
        }
        c31653d.m127758a("MsgArriveCommand.NODE_INFO", this.f121332b);
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        this.f121331a = c31653d.m127754a("MsgArriveCommand.MSG_TAG");
        this.f121332b = c31653d.m127754a("MsgArriveCommand.NODE_INFO");
    }

    public C31627h(String str, String str2) {
        this(str);
        this.f121332b = str2;
    }
}
