package com.chaoxing.mobile.webapp.jsprotocal.p258ai;

import android.app.Activity;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;
import p007a6.C0100a;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CUSTOMER_AI_STAR")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OpenAiStarJsExecutor extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AnaFile implements Serializable {
        public String objectId;
        public String picUrl;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.ai.OpenAiStarJsExecutor$a */
    public class C22899a extends C2815a<List<AnaFile>> {
    }

    /* renamed from: I */
    public static boolean m91923I(MultiPlatformAgent agent, JSONObject jRobot, AiPlatform platform) {
        if (jRobot == null) {
            return false;
        }
        String strOptString = jRobot.optString("robotAppId");
        String strOptString2 = jRobot.optString("robotName");
        String strOptString3 = jRobot.optString("robotId");
        String strOptString4 = jRobot.optString("robotAppKey");
        if (platform == AiPlatform.robot) {
            agent.setNativeAgent(new AiRobotConfig.C5686b().m18993h(strOptString).m18994i(strOptString4).m18997l(strOptString2).m18996k(strOptString3).m18992g());
            return true;
        }
        if (platform != AiPlatform.coze) {
            return platform == AiPlatform.star;
        }
        AiCozeConfig aiCozeConfig = new AiCozeConfig();
        aiCozeConfig.setAppId(strOptString);
        aiCozeConfig.setRobotId(strOptString3);
        aiCozeConfig.setRobotName(strOptString2);
        aiCozeConfig.setUseOwnIcon(true);
        agent.setNativeAgent(aiCozeConfig);
        return true;
    }

    /* renamed from: H */
    public static List<AiAnalysisFile> m91922H(String json) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(json)) {
            try {
                for (AnaFile anaFile : (List) C41869a.m169302b(json, new C22899a().m2969g())) {
                    AiAgentImage aiAgentImage = new AiAgentImage();
                    aiAgentImage.setUrl(anaFile.picUrl);
                    aiAgentImage.setObjectid(anaFile.objectId);
                    AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(aiAgentImage, AnalysisFileType.image);
                    aiAnalysisFile.m18938l(AiAnalysisFile.UploadState.success);
                    arrayList.add(aiAnalysisFile);
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    /* renamed from: G */
    public final void m91924G(String value) throws Exception {
        String strOptString;
        List<AiAnalysisFile> listM91922H;
        JSONObject jSONObject = new JSONObject(value);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("message");
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("content");
            listM91922H = m91922H(jSONObjectOptJSONObject.optString("image"));
        } else {
            strOptString = "";
            listM91922H = null;
        }
        String strOptString2 = jSONObject.optString("custom_variables");
        String strOptString3 = jSONObject.optString("sourceInfo");
        int iOptInt = jSONObject.optInt(RemoteMessageConst.SEND_MODE, 0);
        int iOptInt2 = jSONObject.optInt("createNewCon", 0);
        int iOptInt3 = jSONObject.optInt("platform", 0);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("robotConfig");
        C0100a c0100a = new C0100a();
        c0100a.m448i(strOptString);
        c0100a.m446g(listM91922H);
        c0100a.m447h(iOptInt == 1);
        c0100a.m449j(iOptInt2 == 1);
        c0100a.m450k(strOptString2);
        c0100a.m451l(strOptString3);
        MultiPlatformAgent multiPlatformAgent = new MultiPlatformAgent();
        multiPlatformAgent.setAgentId(UUID.randomUUID().toString());
        multiPlatformAgent.setRequestConfig(c0100a);
        AiPlatform aiPlatform = AiPlatform.get(iOptInt3);
        if (aiPlatform == null) {
            aiPlatform = AiPlatform.star;
        }
        multiPlatformAgent.setPlatform(aiPlatform);
        if (m91923I(multiPlatformAgent, jSONObjectOptJSONObject2, multiPlatformAgent.getPlatform())) {
            C5993c.m20589c().m20596i(m91910k().requireActivity(), multiPlatformAgent);
        }
    }

    public OpenAiStarJsExecutor(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            m91924G(value);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
