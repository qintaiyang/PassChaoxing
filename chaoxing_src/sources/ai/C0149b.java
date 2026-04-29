package ai;

import bi.C2977b;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupImage;
import com.chaoxing.mobile.messagecenter.C17164c;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.taobao.accs.common.Constants;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ai.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0149b {
    /* renamed from: a */
    public static Result<Group> m760a(String ss2) {
        Result<Group> result = new Result<>();
        if (C26117w.m106867s(ss2)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.optInt("result") != 1) {
                result.setStatus(0);
                result.setMessage(jSONObject.optString("errorMsg"));
                result.setErrorCode(jSONObject.optInt(Constants.KEY_ERROR_CODE));
                return result;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            Group group = new Group();
            group.setBbsid(jSONObjectOptJSONObject.optString("bbsid"));
            group.setName(jSONObjectOptJSONObject.optString("name"));
            group.setId(jSONObjectOptJSONObject.optString("id"));
            group.setMem_count(jSONObjectOptJSONObject.optInt("allMemCount"));
            group.setLogo_img((GroupImage) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.optString(C17164c.c.f61354o), GroupImage.class));
            group.setPhotoList(C2977b.m4395b(jSONObjectOptJSONObject.optString("photoList"), String.class));
            result.setMessage(jSONObject.optString("msg"));
            result.setData(group);
            result.setStatus(1);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }
}
