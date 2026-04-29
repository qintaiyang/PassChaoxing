package com.chaoxing.video.player;

import com.chaoxing.video.database.SSVideoPlayListBean;
import java.util.List;
import lt.C37561e;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24935e extends AbstractC24940j {

    /* renamed from: h */
    public static String f94975h = "https://learn.chaoxing.com/apis/scribe/getScribeAudioItems?dxid=%s&cpage=%d&pagesize=50";

    /* renamed from: g */
    public String f94976g;

    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: g */
    public String mo102070g(int page) {
        return String.format(f94975h, this.f94976g, Integer.valueOf(page));
    }

    public C24935e(String seriesId) {
        this.f94976g = seriesId;
    }

    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: d */
    public C35200b mo102069d(String url, List<SSVideoPlayListBean> playList) {
        return C37561e.m154443b(url, playList);
    }
}
