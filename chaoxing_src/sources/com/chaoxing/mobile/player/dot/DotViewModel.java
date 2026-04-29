package com.chaoxing.mobile.player.dot;

import androidx.lifecycle.ViewModel;
import cl.C3198b;
import cl.InterfaceC3197a;
import com.chaoxing.mobile.player.web.model.VideoSeriesExtendInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import ie.C33964j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DotViewModel extends ViewModel {

    /* renamed from: a */
    public C3198b f75914a = new C3198b();

    /* renamed from: a */
    public final String m81728a(String puid, VideoSeriesExtendInfo seriesInfo, String videoId, int duration, int state) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(seriesInfo.getChapterId());
        stringBuffer.append(duration);
        stringBuffer.append(0);
        stringBuffer.append(videoId);
        stringBuffer.append(seriesInfo.getSeriesid());
        stringBuffer.append(state);
        stringBuffer.append(puid);
        stringBuffer.append("qK`b3XjC");
        return C33964j.m137169c(stringBuffer.toString()).toUpperCase();
    }

    /* renamed from: b */
    public void m81729b(VideoSeriesExtendInfo seriesInfo, String videoId, int duration, int state) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (puid == null) {
            puid = "";
        }
        String str = puid;
        String str2 = String.format(InterfaceC3197a.f3937b, str, seriesInfo.getSeriesid(), seriesInfo.getChapterId(), videoId, Integer.valueOf(state), Integer.valueOf(duration), m81728a(str, seriesInfo, videoId, duration, state));
        if (!C26117w.m106867s(seriesInfo.getFrom())) {
            str2 = str2 + "&_from_=" + seriesInfo.getFrom();
        }
        this.f75914a.m5553a(str2);
    }
}
