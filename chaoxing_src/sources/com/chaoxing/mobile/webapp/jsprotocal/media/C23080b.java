package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import com.chaoxing.mobile.subject.C22702k;
import com.chaoxing.mobile.subject.audioplayer.AudioList;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.io.IOException;
import java.util.ArrayList;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_AUDIO_PLAYER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23080b extends AbstractC22898a {

    /* renamed from: k */
    public int f85182k;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (value == null || value.length() == 0) {
            return;
        }
        AudioList audioList = (AudioList) C41243d.m166798a().m107935r(value, AudioList.class);
        this.f85182k = audioList.getPlayerDisplayType();
        if (audioList.getList() == null) {
            audioList.setList(new ArrayList());
        }
        C22702k.m90966y(m91910k().requireContext()).m90970o(m91910k().requireActivity(), audioList);
    }

    public C23080b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85182k = -1;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() throws IllegalStateException {
        super.destory();
        if (this.f85182k == 1) {
            C22702k.m90966y(m91910k().requireContext()).m90975v();
        }
    }
}
