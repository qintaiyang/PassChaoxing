package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.player.web.WebVideoPlayerActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_VIDEO_PLAYER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23090l extends AbstractC22898a {
    /* renamed from: G */
    public void m92611G(String videoListJsonString) {
        Intent intent = new Intent(m91909j(), (Class<?>) WebVideoPlayerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("videoListString", videoListJsonString);
        intent.putExtras(bundle);
        m91909j().startActivity(intent);
    }

    /* renamed from: H */
    public final void m92612H(String videoListJsonString) {
        Intent intent = new Intent(m91909j(), (Class<?>) SsvideoPlayerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("videoType", 1);
        bundle.putBoolean("canTraceAfter", true);
        bundle.putInt("moduleId", 6);
        bundle.putString("from", "webapp");
        bundle.putString("videoListString", videoListJsonString);
        intent.putExtras(bundle);
        m91909j().startActivity(intent);
    }

    public C23090l(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92611G(value);
    }
}
