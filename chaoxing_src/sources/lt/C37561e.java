package lt;

import com.baidu.platform.comapi.map.MapController;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.umeng.analytics.pro.C30836f;
import java.util.ArrayList;
import java.util.List;
import mt.C37814d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41948a;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lt.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37561e {
    /* renamed from: b */
    public static C35200b m154443b(String url, List<SSVideoPlayListBean> playList) {
        C35200b c35200b = new C35200b();
        String strM155569f = C37814d.m155569f(url);
        if (strM155569f != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM155569f);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("audioItemList");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pageInfo");
                if (jSONArrayOptJSONArray != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject2 != null) {
                            SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
                            sSVideoPlayListBean.setStrSeriesId(jSONObjectOptJSONObject2.optString("audioDxid"));
                            sSVideoPlayListBean.setStrVideoId(jSONObjectOptJSONObject2.optString(C41948a.c.f152355i));
                            sSVideoPlayListBean.setStrVideoRemoteUrl(jSONObjectOptJSONObject2.optString("audioAddr"));
                            sSVideoPlayListBean.setStrVideoName(jSONObjectOptJSONObject2.optInt(MapController.ITEM_LAYER_TAG) + "");
                            playList.add(sSVideoPlayListBean);
                        }
                    }
                }
                if (jSONObjectOptJSONObject != null) {
                    c35200b.m139996h(jSONObjectOptJSONObject.optInt(C30836f.f118393t));
                    c35200b.m139993e(jSONObjectOptJSONObject.optInt("count"));
                    c35200b.m139994f(jSONObjectOptJSONObject.optInt("cpage"));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return c35200b;
            }
        }
        return c35200b;
    }

    /* renamed from: a */
    public static List<SSVideoPlayListBean> m154442a(String url) {
        String strM155569f = C37814d.m155569f(url);
        if (strM155569f == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strM155569f).optJSONArray("audioItemList");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
                        sSVideoPlayListBean.setStrSeriesId(jSONObjectOptJSONObject.optString("audioDxid"));
                        sSVideoPlayListBean.setStrVideoId(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        sSVideoPlayListBean.setStrVideoRemoteUrl(jSONObjectOptJSONObject.optString("audioAddr"));
                        sSVideoPlayListBean.setnVideoType(1);
                        arrayList.add(sSVideoPlayListBean);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: c */
    public static int m154444c(String url, List<SSVideoPlayListBean> playList) {
        String strM155569f = C37814d.m155569f(url);
        if (strM155569f == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(strM155569f);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
                    sSVideoPlayListBean.setStrSeriesId(jSONObjectOptJSONObject.optString("videoDxid"));
                    sSVideoPlayListBean.setStrVideoId(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                    sSVideoPlayListBean.setStrVideoRemoteUrl(jSONObjectOptJSONObject.optString("movAddre"));
                    sSVideoPlayListBean.setStrM3u8Url(jSONObjectOptJSONObject.optString("m3u8Addre"));
                    sSVideoPlayListBean.setnVideoType(1);
                    playList.add(sSVideoPlayListBean);
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return 1;
    }
}
