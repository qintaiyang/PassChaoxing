package com.tencent.p447mm.opensdk.diffdev.p449a;

import com.tencent.p447mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p447mm.opensdk.diffdev.OAuthListener;
import com.tencent.p447mm.opensdk.utils.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30355b implements OAuthListener {

    /* renamed from: f */
    final /* synthetic */ C30354a f115570f;

    public C30355b(C30354a c30354a) {
        this.f115570f = c30354a;
    }

    @Override // com.tencent.p447mm.opensdk.diffdev.OAuthListener
    public final void onAuthGotQrcode(String str, byte[] bArr) {
        Log.m122978d("MicroMsg.SDK.ListenerWrapper", "onAuthGotQrcode, qrcodeImgPath = ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f115570f.f115567c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((OAuthListener) it.next()).onAuthGotQrcode(str, bArr);
        }
    }

    @Override // com.tencent.p447mm.opensdk.diffdev.OAuthListener
    public final void onQrcodeScanned() {
        Log.m122978d("MicroMsg.SDK.ListenerWrapper", "onQrcodeScanned");
        if (this.f115570f.handler != null) {
            this.f115570f.handler.post(new RunnableC30356c(this));
        }
    }

    @Override // com.tencent.p447mm.opensdk.diffdev.OAuthListener
    public final void onAuthFinish(OAuthErrCode oAuthErrCode, String str) {
        Log.m122978d("MicroMsg.SDK.ListenerWrapper", String.format("onAuthFinish, errCode = %s, authCode = %s", oAuthErrCode.toString(), str));
        C30354a.m122968c(this.f115570f);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f115570f.f115567c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((OAuthListener) it.next()).onAuthFinish(oAuthErrCode, str);
        }
    }
}
