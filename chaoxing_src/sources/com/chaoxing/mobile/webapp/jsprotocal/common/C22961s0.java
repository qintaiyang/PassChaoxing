package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.p257vr.VrActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_VR_COMPONENT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22961s0 extends AbstractC22898a {
    /* renamed from: G */
    public final void m92217G(String vrParam) {
        Intent intent = new Intent(this.f84530a, (Class<?>) VrActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("vrParam", vrParam);
        bundle.putString("title", this.f84533d.m106541k().getTitle());
        intent.putExtra("args", bundle);
        this.f84530a.startActivity(intent);
    }

    public C22961s0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92217G(value);
    }
}
