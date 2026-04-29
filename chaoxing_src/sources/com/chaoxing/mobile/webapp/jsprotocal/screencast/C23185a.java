package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import ax.C2815a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.bean.ProtocalMediaData;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.screencast.controllerpanel.C24774e;
import com.chaoxing.study.screencast.controllerpanel.MediaData;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_MEDIA_SCREEN_CAST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23185a extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.a$a */
    public class a extends C2815a<List<ProtocalMediaData>> {
        public a() {
        }
    }

    /* renamed from: G */
    public final List<MediaData> m92992G(List<ProtocalMediaData> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ProtocalMediaData protocalMediaData : dataList) {
            arrayList.add(new MediaData(protocalMediaData.getMediaPath(), protocalMediaData.getMediaInfoUrl(), protocalMediaData.getMediaTitle(), protocalMediaData.getDuration(), protocalMediaData.getMediaId()));
        }
        return arrayList;
    }

    public C23185a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C33960f.m137127c(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("activeIndex");
                int iOptInt2 = jSONObject.optInt("showPanel", 1);
                if (iOptInt2 == 1) {
                    List<MediaData> listM92992G = m92992G((List) C41243d.m166798a().m107936s(jSONObject.optString("list"), new a().m2969g()));
                    if (listM92992G != null) {
                        C24774e.m101290s().m101301w(m91909j(), listM92992G, iOptInt);
                        return;
                    }
                    return;
                }
                if (iOptInt2 == 0) {
                    C24774e.m101290s().m101294o();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
