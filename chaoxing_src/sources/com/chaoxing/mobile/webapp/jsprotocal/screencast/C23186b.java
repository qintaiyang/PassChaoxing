package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.book.AbstractC22902b;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_PROJECTOR_FILE")
@Deprecated
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23186b extends AbstractC22902b {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        Activity activity = this.f84530a;
        C6518a.m23606k(activity, activity.getResources().getString(C8207R.string.string_deprecated_js_executor)).m23623s();
    }

    public C23186b(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
