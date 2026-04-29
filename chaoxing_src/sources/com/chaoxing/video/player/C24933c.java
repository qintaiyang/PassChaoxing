package com.chaoxing.video.player;

import com.chaoxing.video.database.SSVideoPlayListBean;
import ht.C33688c;
import java.util.List;
import mt.C37814d;
import org.json.JSONArray;
import org.json.JSONObject;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24933c extends AbstractC24940j {
    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: g */
    public String mo102070g(int page) {
        return null;
    }

    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: d */
    public C35200b mo102069d(String url, List<SSVideoPlayListBean> playList) {
        C35200b c35200b = new C35200b();
        c35200b.m139996h(0);
        String strM155569f = C37814d.m155569f(url);
        if (strM155569f != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM155569f);
                c35200b.m139996h(jSONObject.getInt("resultcount"));
                JSONArray jSONArray = jSONObject.getJSONArray("result");
                if (jSONArray != null) {
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject != null) {
                            SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
                            sSVideoPlayListBean.setnCurrentPlay(1);
                            sSVideoPlayListBean.setnCurrentPlayTime(0);
                            sSVideoPlayListBean.setnVideoType(1);
                            sSVideoPlayListBean.setStrM3u8Url(jSONObjectOptJSONObject.getString("m3u8"));
                            sSVideoPlayListBean.setStrPlayTimes(jSONObjectOptJSONObject.getString(C33688c.d.f128922o));
                            sSVideoPlayListBean.setStrRemoteCoverUrl(jSONObjectOptJSONObject.getString("coverurl"));
                            sSVideoPlayListBean.setStrScore(jSONObjectOptJSONObject.getString(C33688c.d.f128924q));
                            sSVideoPlayListBean.setStrScoreCount(jSONObjectOptJSONObject.getString("scorecount"));
                            sSVideoPlayListBean.setStrSeriesId(jSONObjectOptJSONObject.getString("seriesid"));
                            sSVideoPlayListBean.setStrSpeaker(jSONObjectOptJSONObject.getString("owner"));
                            sSVideoPlayListBean.setStrCateId(jSONObjectOptJSONObject.getString("cateid"));
                            sSVideoPlayListBean.setStrVideoId(jSONObjectOptJSONObject.getString("id"));
                            sSVideoPlayListBean.setStrVideoName(jSONObjectOptJSONObject.getString("series"));
                            sSVideoPlayListBean.setStrVideoFileName(jSONObjectOptJSONObject.getString("title"));
                            sSVideoPlayListBean.setStrVideoRemoteUrl(jSONObjectOptJSONObject.getString("url1"));
                            playList.add(sSVideoPlayListBean);
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return c35200b;
            }
        }
        return c35200b;
    }
}
