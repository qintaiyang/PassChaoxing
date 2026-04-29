package com.chaoxing.video.player;

import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoSeriesInfo;
import java.util.List;
import mt.C37814d;
import org.json.JSONArray;
import org.json.JSONObject;
import p1161zl.C41948a;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24939i extends AbstractC24940j {
    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: g */
    public String mo102070g(int page) {
        return null;
    }

    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: d */
    public C35200b mo102069d(String url, List<SSVideoPlayListBean> playList) {
        String strM155569f = C37814d.m155569f(url);
        C35200b c35200b = new C35200b();
        if (strM155569f != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM155569f);
                if (jSONObject.getInt("result") == 1) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                    if (this.f95013c == null) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("video");
                        VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
                        this.f95013c = videoSeriesInfo;
                        videoSeriesInfo.setSerid(jSONObjectOptJSONObject2.optString("videoid"));
                        this.f95013c.setTitle(jSONObjectOptJSONObject2.optString("videoname"));
                        this.f95013c.setKeywords(jSONObjectOptJSONObject2.optString("keyword"));
                        this.f95013c.setSearchtag(jSONObjectOptJSONObject2.optString("searchtag"));
                        this.f95013c.setInstitution(jSONObjectOptJSONObject2.optString("instructors"));
                        this.f95013c.setKeySpeaker(jSONObjectOptJSONObject2.optString("lecturer"));
                        this.f95013c.setSpeakerPosition(jSONObjectOptJSONObject2.optString("position"));
                        this.f95013c.setSpeakerPhoto(jSONObjectOptJSONObject2.optString("lecturercover"));
                        this.f95013c.setSpeakerIntroduction(jSONObjectOptJSONObject2.optString("instructors"));
                        this.f95013c.setSource(jSONObjectOptJSONObject2.optString("source"));
                        this.f95013c.setAbstracts(jSONObjectOptJSONObject2.optString("summary"));
                        this.f95013c.setCover(jSONObjectOptJSONObject2.optString("videocover"));
                        this.f95013c.setCoverLarge(jSONObjectOptJSONObject2.optString("videobigcover"));
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("itemList");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i11);
                            if (jSONObjectOptJSONObject3 != null) {
                                SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
                                sSVideoPlayListBean.setnCurrentPlay(1);
                                sSVideoPlayListBean.setnCurrentPlayTime(0);
                                sSVideoPlayListBean.setnVideoType(1);
                                sSVideoPlayListBean.setStrM3u8Url(jSONObjectOptJSONObject3.optString("muepath"));
                                sSVideoPlayListBean.setStrVideoId(jSONObjectOptJSONObject3.optString(C41948a.c.f152355i));
                                sSVideoPlayListBean.setStrSeriesId(this.f95013c.getSerid());
                                sSVideoPlayListBean.setStrVideoFileName(jSONObjectOptJSONObject3.optString("itemname"));
                                sSVideoPlayListBean.setStrVideoName(this.f95013c.getTitle());
                                sSVideoPlayListBean.setStrVideoRemoteUrl(jSONObjectOptJSONObject3.optString("mpepath"));
                                sSVideoPlayListBean.setStrAbstract(this.f95013c.getAbstracts());
                                sSVideoPlayListBean.setStrSpeaker(this.f95013c.getKeySpeaker());
                                sSVideoPlayListBean.setStrRemoteCoverUrl(this.f95013c.getCover());
                                playList.add(sSVideoPlayListBean);
                            }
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
