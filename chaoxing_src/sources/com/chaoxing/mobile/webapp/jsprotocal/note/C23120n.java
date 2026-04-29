package com.chaoxing.mobile.webapp.jsprotocal.note;

import ae.C0133a;
import android.app.Activity;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ne.C37913i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ATTACHMENT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23120n extends AbstractC22898a {
    public C23120n(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    private void m92647G(String value) {
        Attachment attachment;
        if (!C26117w.m106865q(value) && (attachment = (Attachment) C0133a.m637b(value, Attachment.class)) != null) {
            C37913i.m155997r(this.f84530a, attachment);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92647G(value);
    }
}
