package com.chaoxing.video.player;

import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24943m extends AbstractC24940j {

    /* renamed from: g */
    public String f95050g;

    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: g */
    public String mo102070g(int page) {
        return null;
    }

    @Override // com.chaoxing.video.player.AbstractC24940j
    /* renamed from: d */
    public C35200b mo102069d(String url, List<SSVideoPlayListBean> playList) {
        C35200b c35200b = new C35200b();
        this.f95013c = new VideoSeriesInfo();
        try {
            JSONObject jSONObject = new JSONObject(this.f95050g);
            this.f95013c.setTitle(jSONObject.optString("title"));
            this.f95013c.setSerid(jSONObject.optString("seriesid"));
            if (C26117w.m106867s(this.f95013c.getSerid())) {
                this.f95013c.setSerid(C26104j.m106657c(this.f95050g));
            }
            boolean z11 = true;
            if (jSONObject.optInt("candownload") != 1) {
                z11 = false;
            }
            this.f95014d = z11;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("videolist");
            if (jSONArrayOptJSONArray == null) {
                String strOptString = jSONObject.optString("videoItemUrl");
                if (!C26117w.m106867s(strOptString)) {
                    this.f95050g = C26107m.m106675h(strOptString);
                    jSONArrayOptJSONArray = new JSONObject(this.f95050g).optJSONArray("videolist");
                }
            }
            m102184l(playList, jSONArrayOptJSONArray);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        c35200b.m139996h(playList.size());
        return c35200b;
    }

    /* renamed from: l */
    public final void m102184l(List<SSVideoPlayListBean> playList, JSONArray jsonArray) {
        if (jsonArray != null) {
            for (int i11 = 0; i11 < jsonArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jsonArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
                    sSVideoPlayListBean.setStrVideoRemoteUrl(jSONObjectOptJSONObject.optString("videopathmp4"));
                    sSVideoPlayListBean.setStrVideoName(jSONObjectOptJSONObject.optString("title"));
                    sSVideoPlayListBean.setStrSeriesId(this.f95013c.getSerid());
                    playList.add(sSVideoPlayListBean);
                }
            }
        }
    }

    public C24943m(String jsonString) {
        this.f95050g = jsonString;
    }
}
