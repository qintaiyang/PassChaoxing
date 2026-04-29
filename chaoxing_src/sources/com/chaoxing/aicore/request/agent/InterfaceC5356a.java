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
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.InterfaceC6804d;
import t80.InterfaceC7305a;
import t80.InterfaceC7308d;
import t80.InterfaceC7309e;
import t80.InterfaceC7310f;
import t80.InterfaceC7313i;
import t80.InterfaceC7315k;
import t80.InterfaceC7319o;
import t80.InterfaceC7324t;
import t80.InterfaceC7329y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.agent.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5356a {

    /* renamed from: a */
    public static final String f15521a = "https://agent.chaoxing.com/";

    /* renamed from: b */
    public static final String f15522b = "https://literaturesearch.mh.chaoxing.com/";

    @InterfaceC7319o("api/chat/upload_docs")
    /* renamed from: a */
    InterfaceC6804d<AiAgentUploadResponse> m16568a(@InterfaceC7313i("cn") String cn2, @InterfaceC7313i("timestamp") String timestamp, @InterfaceC7324t("json") String json, @InterfaceC7305a MultipartBody body);

    @InterfaceC7315k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC7319o("ali-text-search/aipptcn/api/design/v2/save")
    /* renamed from: b */
    InterfaceC6804d<AgentResponse<PPTSaveResult>> m16569b(@InterfaceC7305a RequestBody body);

    @InterfaceC7315k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC7319o("ali-text-search/aipptcn/api/template_component/suit/select")
    /* renamed from: c */
    InterfaceC6804d<AgentResponse<PPTOptionData>> m16570c(@InterfaceC7305a RequestBody body);

    @InterfaceC7315k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC7319o("ali-text-search/aipptcn/api/download/export/file")
    /* renamed from: d */
    InterfaceC6804d<AgentResponse<String>> m16571d(@InterfaceC7305a RequestBody body);

    @InterfaceC7315k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC7319o("ali-text-search/ai/text-to-img/custom/v2")
    /* renamed from: e */
    InterfaceC6804d<AgentResponse<List<AiAgentImage>>> m16572e(@InterfaceC7305a RequestBody body);

    @InterfaceC7319o("ali-text-search/aipptcn/api/ai/chat/v2/task")
    @InterfaceC7309e
    /* renamed from: f */
    InterfaceC6804d<AgentResponse<PPTTask>> m16573f(@InterfaceC7308d Map<String, String> params);

    @InterfaceC7315k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC7319o("ali-text-search/aipptcn/api/template_component/suit/search")
    /* renamed from: g */
    InterfaceC6804d<AgentResponse<PPTTemplateData>> m16574g(@InterfaceC7305a RequestBody body);

    @InterfaceC7310f("")
    /* renamed from: h */
    InterfaceC6804d<CloudSearchResponse> m16575h(@InterfaceC7329y String url);

    @InterfaceC7315k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC7319o("api/intention_recognition")
    /* renamed from: i */
    InterfaceC6804d<AgentResponseData> m16576i(@InterfaceC7313i("cn") String cn2, @InterfaceC7313i("timestamp") String timestamp, @InterfaceC7305a RequestBody json);

    @InterfaceC7315k({"Content-Type: application/json;charset=UTF-8"})
    @InterfaceC7319o("ali-text-search/aipptcn/api/download/export/file/result")
    /* renamed from: j */
    InterfaceC6804d<AgentResponse<List<String>>> m16577j(@InterfaceC7305a RequestBody body);
}
