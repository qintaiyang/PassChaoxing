package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_BACK_HOME")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23248d extends AbstractC22898a {
    public C23248d(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public void m93149G() {
        Intent intent = m91909j().getIntent();
        boolean booleanExtra = false;
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("isNewWebPage", false);
        }
        if (booleanExtra) {
            Intent intent2 = new Intent();
            intent2.putExtra("protocalName", m91911l());
            m91909j().setResult(-1, intent2);
            m91909j().finish();
            return;
        }
        this.f84533d.m106545o();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (data != null && mo88546b(data.getStringExtra("protocalName"))) {
            m93149G();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93149G();
    }
}
