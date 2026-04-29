package p268l6;

import android.text.TextUtils;
import com.alipay.sdk.widget.C3978d;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.aicore.request.agent.InterfaceC5356a;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.aicore.request.agent.bean.PPTOptionData;
import com.chaoxing.aicore.request.agent.bean.PPTSaveResult;
import com.chaoxing.aicore.request.agent.bean.PPTTask;
import com.chaoxing.aicore.request.agent.bean.PPTTemplateData;
import java.util.HashMap;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import p278m6.C6238e;
import p342s4.C7181c;
import p347t.C7227a;
import p352t4.C7255b;
import retrofit2.InterfaceC6804d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l6.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6139c {
    /* renamed from: a */
    public static InterfaceC6804d<AgentResponse<String>> m20619a(String id) throws JSONException {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", id);
            jSONObject.put("format", C7181c.f22540g);
            jSONObject.put("edit", C7227a.f22670j);
            jSONObject.put("files_to_zip", C7227a.f22671k);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        return ((InterfaceC5356a) C7255b.m24272e(InterfaceC5356a.f15521a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5356a.class)).m16571d(RequestBody.create(MediaType.parse("application/json"), string));
    }

    /* renamed from: b */
    public static InterfaceC6804d<AgentResponse<List<String>>> m20620b(String taskKey) throws JSONException {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("task_key", taskKey);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        return ((InterfaceC5356a) C7255b.m24272e(InterfaceC5356a.f15521a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5356a.class)).m16577j(RequestBody.create(MediaType.parse("application/json"), string));
    }

    /* renamed from: c */
    public static InterfaceC6804d<AgentResponse<PPTSaveResult>> m20621c(String taskId, String templateId) throws JSONException {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("task_id", taskId);
            jSONObject.put("template_id", templateId);
            jSONObject.put("template_type", "1");
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        return ((InterfaceC5356a) C7255b.m24272e(InterfaceC5356a.f15521a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5356a.class)).m16569b(RequestBody.create(MediaType.parse("application/json"), string));
    }

    /* renamed from: d */
    public static InterfaceC6804d<AgentResponse<PPTTask>> m20622d(String title) {
        HashMap map = new HashMap();
        map.put(C3978d.f8041v, title);
        map.put("type", "1");
        map.put("is_web_search", C7227a.f22670j);
        return ((InterfaceC5356a) C7255b.m24272e(InterfaceC5356a.f15521a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5356a.class)).m16573f(map);
    }

    /* renamed from: e */
    public static InterfaceC6804d<AgentResponse<PPTTemplateData>> m20623e(String sceneId, String styleId, String colorId) throws JSONException {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_id", sceneId);
            if (!TextUtils.isEmpty(styleId)) {
                jSONObject.put(MapBundleKey.MapObjKey.OBJ_STYLE_ID, styleId);
            }
            if (!TextUtils.isEmpty(colorId)) {
                jSONObject.put("colour_id", colorId);
            }
            jSONObject.put("page", 1);
            jSONObject.put("page_size", 10);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        return ((InterfaceC5356a) C7255b.m24272e(InterfaceC5356a.f15521a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5356a.class)).m16574g(RequestBody.create(MediaType.parse("application/json"), string));
    }

    /* renamed from: f */
    public static InterfaceC6804d<AgentResponse<PPTOptionData>> m20624f() {
        return ((InterfaceC5356a) C7255b.m24272e(InterfaceC5356a.f15521a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5356a.class)).m16570c(RequestBody.create(MediaType.parse("application/json"), new JSONObject().toString()));
    }
}
