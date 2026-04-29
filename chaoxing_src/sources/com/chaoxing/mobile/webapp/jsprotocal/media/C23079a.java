package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import com.chaoxing.mobile.subject.C22702k;
import com.chaoxing.mobile.subject.audioplayer.PlayStatus;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.io.IOException;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_AUDIO_CONTROL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23079a extends AbstractC22898a {
    public C23079a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        PlayStatus playStatus;
        if (!C26117w.m106865q(value) && (playStatus = (PlayStatus) C41243d.m166798a().m107935r(value, PlayStatus.class)) != null) {
            C22702k.m90966y(m91910k().requireContext()).m90971p(playStatus);
        }
    }
}
