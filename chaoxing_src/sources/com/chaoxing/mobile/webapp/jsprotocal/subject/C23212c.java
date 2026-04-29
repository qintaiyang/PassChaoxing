package com.chaoxing.mobile.webapp.jsprotocal.subject;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.resource.p246ui.CreateSubjectActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CREATE_SPECIAL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23212c extends AbstractC22898a {
    /* renamed from: G */
    private void m93089G() {
        if (this.f84530a.isFinishing()) {
            return;
        }
        Intent intent = new Intent(this.f84530a, (Class<?>) CreateSubjectActivity.class);
        intent.putExtra("type", CreateSubjectActivity.f78502A);
        this.f84530a.startActivity(intent);
    }

    public C23212c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m93089G();
    }
}
