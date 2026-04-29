package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHAPTER_TRANSFOR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23136d extends AbstractC22898a {
    public C23136d(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(17);
        sourceData.setCourseJson(value);
        C13449m.m51823M(this.f84530a, sourceData);
    }
}
