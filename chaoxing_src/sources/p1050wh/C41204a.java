package p1050wh;

import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.forward.ForwardActivity;
import com.chaoxing.mobile.forward.ForwardParams;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.InterfaceC13435a;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32535s;
import java.util.List;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41204a {

    /* renamed from: a */
    public static final int f149611a = 0;

    /* renamed from: b */
    public static final int f149612b = 1;

    /* renamed from: c */
    public static final int f149613c = 2;

    /* renamed from: d */
    public static final int f149614d = 3;

    /* renamed from: e */
    public static final int f149615e = 4;

    /* renamed from: f */
    public static final int f149616f = 5;

    /* renamed from: g */
    public static final int f149617g = 6;

    /* renamed from: h */
    public static final int f149618h = 7;

    /* renamed from: i */
    public static final int f149619i = 8;

    /* renamed from: j */
    public static final int f149620j = 9;

    /* renamed from: k */
    public static final int f149621k = 10;

    /* renamed from: l */
    public static final int f149622l = 11;

    /* renamed from: m */
    public static final int f149623m = 12;

    /* renamed from: n */
    public static final int f149624n = 13;

    /* renamed from: o */
    public static final int f149625o = 14;

    /* renamed from: p */
    public static final int f149626p = 15;

    /* renamed from: q */
    public static final int f149627q = 16;

    /* renamed from: r */
    public static final int f149628r = 17;

    /* renamed from: s */
    public static C41204a f149629s = new C41204a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wh.a$a */
    public class a implements InterfaceC39534f<ResponseBody> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            if (response.m160417g()) {
                try {
                    response.m160413a().string();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
        }
    }

    /* renamed from: b */
    public final int m166583b(String option) {
        if (option != null && !C26117w.m106865q(option)) {
            if (C26117w.m106852d(option, ForwardActivity.f45702C0)) {
                return 11;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45713T)) {
                return 1;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45715V)) {
                return 2;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45717W)) {
                return 3;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45721Y)) {
                return 7;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45729c0)) {
                return 5;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45727b0)) {
                return 15;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45723Z)) {
                return 8;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45725a0)) {
                return 9;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45711P0)) {
                return 12;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45716V0)) {
                return 13;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45718W0)) {
                return 14;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45720X0)) {
                return 10;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45722Y0)) {
                return 4;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45724Z0)) {
                return 16;
            }
            if (C26117w.m106852d(option, ForwardActivity.f45726a1)) {
                return 17;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static C41204a m166582a() {
        return f149629s;
    }

    /* renamed from: c */
    public void m166584c(ForwardParams params, int type) {
        List<ForwardPictureInfo> pictureInfoList;
        if (params == null) {
            return;
        }
        if (params.getForwardMode() != 2) {
            List<Attachment> attachmentList = params.getAttachmentList();
            if (attachmentList == null || attachmentList.isEmpty()) {
                return;
            }
            m166586e(C41243d.m166798a().m107913D(attachmentList), AccountManager.m97946E().m97969F().getPuid(), type);
            return;
        }
        SourceData sourceData = params.getSourceData();
        if (sourceData == null || (pictureInfoList = sourceData.getPictureInfoList()) == null || pictureInfoList.isEmpty()) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (ForwardPictureInfo forwardPictureInfo : pictureInfoList) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("attachmentType", 49);
                JSONObject jSONObject2 = new JSONObject();
                if (C26117w.m106867s(forwardPictureInfo.getImgUrl())) {
                    jSONObject2.put("native", 1);
                } else {
                    jSONObject2.put("url", forwardPictureInfo.getImgUrl());
                    jSONObject2.put("native", 0);
                }
                jSONObject.put("att_image", jSONObject2);
                jSONArray.put(jSONObject);
            }
            m166586e(jSONArray.toString(), AccountManager.m97946E().m97969F().getPuid(), type);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public void m166586e(String sourceInfo, String puid, int destinationType) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("destinationType", destinationType);
            m166587f(sourceInfo, puid, jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f */
    public void m166587f(String sourceInfo, String puid, String destination) {
        try {
            ((InterfaceC13435a) C32535s.m132432d(C2986a.f3178d, true).m160426g(InterfaceC13435a.class)).m51756a(puid, sourceInfo, destination).mo160392i(new a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public void m166585d(ForwardParams params, String option) {
        m166584c(params, m166583b(option));
    }
}
