package p735l6;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.aicore.request.agent.InterfaceC5882a;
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
import p761m6.C37667e;
import p951t.C40111a;
import p956t4.C40159b;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l6.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37335c {
    /* renamed from: a */
    public static InterfaceC39530d<AgentResponse<String>> m153598a(String id2) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", id2);
            jSONObject.put("format", "ppt");
            jSONObject.put("edit", C40111a.f146200j);
            jSONObject.put("files_to_zip", "false");
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        return ((InterfaceC5882a) C40159b.m163172e(InterfaceC5882a.f17248a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5882a.class)).m19830d(RequestBody.create(MediaType.parse("application/json"), string));
    }

    /* renamed from: b */
    public static InterfaceC39530d<AgentResponse<List<String>>> m153599b(String taskKey) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("task_key", taskKey);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        return ((InterfaceC5882a) C40159b.m163172e(InterfaceC5882a.f17248a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5882a.class)).m19836j(RequestBody.create(MediaType.parse("application/json"), string));
    }

    /* renamed from: c */
    public static InterfaceC39530d<AgentResponse<PPTSaveResult>> m153600c(String taskId, String templateId) {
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
        return ((InterfaceC5882a) C40159b.m163172e(InterfaceC5882a.f17248a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5882a.class)).m19828b(RequestBody.create(MediaType.parse("application/json"), string));
    }

    /* renamed from: d */
    public static InterfaceC39530d<AgentResponse<PPTTask>> m153601d(String title) {
        HashMap map = new HashMap();
        map.put("title", title);
        map.put("type", "1");
        map.put("is_web_search", C40111a.f146200j);
        return ((InterfaceC5882a) C40159b.m163172e(InterfaceC5882a.f17248a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5882a.class)).m19832f(map);
    }

    /* renamed from: e */
    public static InterfaceC39530d<AgentResponse<PPTTemplateData>> m153602e(String sceneId, String styleId, String colorId) {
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
        return ((InterfaceC5882a) C40159b.m163172e(InterfaceC5882a.f17248a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5882a.class)).m19833g(RequestBody.create(MediaType.parse("application/json"), string));
    }

    /* renamed from: f */
    public static InterfaceC39530d<AgentResponse<PPTOptionData>> m153603f() {
        return ((InterfaceC5882a) C40159b.m163172e(InterfaceC5882a.f17248a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5882a.class)).m19829c(RequestBody.create(MediaType.parse("application/json"), new JSONObject().toString()));
    }
}
