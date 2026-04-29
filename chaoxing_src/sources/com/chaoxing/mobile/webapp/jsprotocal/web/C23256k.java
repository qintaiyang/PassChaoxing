package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer;
import com.fanzhou.p295ui.WebClient;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = WebAppWebViewer.f86104H)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23256k extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85774k = 12;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            this.f84533d.m106524G(new JSONObject(value).optString("type"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23256k(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        ValueCallback<Uri> valueCallbackM106539i;
        Uri uriFromFile;
        String strM106537g;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 12 && (valueCallbackM106539i = this.f84533d.m106539i()) != null) {
            if (data != null && resultCode == -1) {
                uriFromFile = data.getData();
            } else {
                uriFromFile = null;
            }
            if (uriFromFile == null && data == null && resultCode == -1) {
                if (this.f84533d.m106537g() == null) {
                    strM106537g = "";
                } else {
                    strM106537g = this.f84533d.m106537g();
                }
                File file = new File(strM106537g);
                if (file.exists()) {
                    uriFromFile = Uri.fromFile(file);
                    m91909j().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriFromFile));
                }
            }
            C6335d.m22919d().mo22935D("path:" + this.f84533d.m106537g() + ", " + uriFromFile);
            valueCallbackM106539i.onReceiveValue(uriFromFile);
            this.f84533d.m106523F(null);
        }
    }
}
