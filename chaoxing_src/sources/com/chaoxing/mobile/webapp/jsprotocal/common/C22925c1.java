package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26119y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SHOW_KEYBOARD")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22925c1 extends AbstractC22898a {
    public C22925c1(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26119y.m106919e0(m91909j())) {
            InputMethodManager inputMethodManager = (InputMethodManager) m91909j().getSystemService("input_method");
            WebView webViewM106541k = this.f84533d.m106541k();
            webViewM106541k.setFocusable(true);
            inputMethodManager.showSoftInput(webViewM106541k, 1);
        }
    }
}
