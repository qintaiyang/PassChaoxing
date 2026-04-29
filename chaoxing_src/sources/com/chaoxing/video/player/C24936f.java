package com.chaoxing.video.player;

import com.chaoxing.video.database.SSVideoPlayListBean;
import java.util.List;
import lt.C37561e;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24936f extends AbstractC24940j {
    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: g */
    public String mo102070g(int page) {
        return null;
    }

    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: d */
    public C35200b mo102069d(String url, List<SSVideoPlayListBean> playList) {
        int iM154444c = C37561e.m154444c(url, playList);
        C35200b c35200b = new C35200b();
        c35200b.m139996h(iM154444c);
        return c35200b;
    }
}
