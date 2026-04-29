package com.chaoxing.aicore.request.agent;

import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.aicore.request.agent.bean.PPTOptionData;
import com.chaoxing.aicore.request.agent.bean.PPTSaveResult;
import com.chaoxing.aicore.request.agent.bean.PPTTask;
import com.chaoxing.aicore.request.agent.bean.PPTTemplateData;
import com.chaoxing.aicore.request.model.AgentResponseData;
import com.chaoxing.aicore.request.model.AiAgentUploadResponse;
import com.chaoxing.aicore.request.model.CloudSearchResponse;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40245i;
import t80.InterfaceC40247k;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.agent.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5882a {

    /* renamed from: a */
    public static final String f17248a = "https://agent.chaoxing.com/";

    /* renamed from: b */
    public static final String f17249b = "https://literaturesearch.mh.chaoxing.com/";

    @InterfaceC40251o("api/chat/upload_docs")
    /* renamed from: a */
    InterfaceC39530d<AiAgentUploadResponse> m19827a(@InterfaceC40245i(AdvanceSetting.CLEAR_NOTIFICATION) String cn2, @InterfaceC40245i("timestamp") String timestamp, @InterfaceC40256t("json") String json, @InterfaceC40237a MultipartBody body);

    @InterfaceC40247k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC40251o("ali-text-search/aipptcn/api/design/v2/save")
    /* renamed from: b */
    InterfaceC39530d<AgentResponse<PPTSaveResult>> m19828b(@InterfaceC40237a RequestBody body);

    @InterfaceC40247k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC40251o("ali-text-search/aipptcn/api/template_component/suit/select")
    /* renamed from: c */
    InterfaceC39530d<AgentResponse<PPTOptionData>> m19829c(@InterfaceC40237a RequestBody body);

    @InterfaceC40247k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC40251o("ali-text-search/aipptcn/api/download/export/file")
    /* renamed from: d */
    InterfaceC39530d<AgentResponse<String>> m19830d(@InterfaceC40237a RequestBody body);

    @InterfaceC40247k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC40251o("ali-text-search/ai/text-to-img/custom/v2")
    /* renamed from: e */
    InterfaceC39530d<AgentResponse<List<AiAgentImage>>> m19831e(@InterfaceC40237a RequestBody body);

    @InterfaceC40251o("ali-text-search/aipptcn/api/ai/chat/v2/task")
    @InterfaceC40241e
    /* renamed from: f */
    InterfaceC39530d<AgentResponse<PPTTask>> m19832f(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40247k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC40251o("ali-text-search/aipptcn/api/template_component/suit/search")
    /* renamed from: g */
    InterfaceC39530d<AgentResponse<PPTTemplateData>> m19833g(@InterfaceC40237a RequestBody body);

    @InterfaceC40242f("")
    /* renamed from: h */
    InterfaceC39530d<CloudSearchResponse> m19834h(@InterfaceC40261y String url);

    @InterfaceC40247k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC40251o("api/intention_recognition")
    /* renamed from: i */
    InterfaceC39530d<AgentResponseData> m19835i(@InterfaceC40245i(AdvanceSetting.CLEAR_NOTIFICATION) String cn2, @InterfaceC40245i("timestamp") String timestamp, @InterfaceC40237a RequestBody json);

    @InterfaceC40247k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC40251o("ali-text-search/aipptcn/api/download/export/file/result")
    /* renamed from: j */
    InterfaceC39530d<AgentResponse<List<String>>> m19836j(@InterfaceC40237a RequestBody body);
}
