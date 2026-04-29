package com.chaoxing.aicore.platform.robot;

import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiLLMData;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.platform.robot.model.RobotRefSource;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import org.json.JSONObject;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;
import p978u5.C40447f;
import p978u5.C40453l;
import p978u5.C40455n;
import p978u5.C40461t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5852a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.robot.a$a */
    public class a extends C2815a<List<RobotRefSource>> {
    }

    /* renamed from: a */
    public static AiData m19609a(AbstractC40454m message) {
        if (message instanceof C40461t) {
            return ((C40461t) message).m164531w0();
        }
        if (message instanceof C40447f) {
            AiCmdData aiCmdDataM164398w0 = ((C40447f) message).m164398w0();
            if (aiCmdDataM164398w0 != null) {
                return aiCmdDataM164398w0.getData();
            }
            return null;
        }
        if (message instanceof C40453l) {
            return ((C40453l) message).m164437w0();
        }
        if (message instanceof C40455n) {
            return ((C40455n) message).m164505w0();
        }
        return null;
    }

    /* renamed from: d */
    public static List<AiSearchTextResult> m19612d(String fromSource) {
        List<RobotRefSource> list = (List) C41869a.m169302b(fromSource, new a().m2969g());
        TreeMap treeMap = new TreeMap();
        for (RobotRefSource robotRefSource : list) {
            String documentName = TextUtils.isEmpty(robotRefSource.getFileId()) ? robotRefSource.getDocumentName() : robotRefSource.getFileId();
            if (!TextUtils.isEmpty(documentName)) {
                AiSearchTextResult aiSearchTextResult = (AiSearchTextResult) treeMap.get(documentName);
                if (aiSearchTextResult == null) {
                    aiSearchTextResult = new AiSearchTextResult();
                    aiSearchTextResult.setFieldId(robotRefSource.getFileId());
                    aiSearchTextResult.setTitle(robotRefSource.getDocumentName());
                    treeMap.put(documentName, aiSearchTextResult);
                }
                if (aiSearchTextResult.getRefSourceList() == null) {
                    aiSearchTextResult.setRefSourceList(new ArrayList());
                }
                aiSearchTextResult.getRefSourceList().add(robotRefSource);
            }
        }
        return new ArrayList(treeMap.values());
    }

    /* renamed from: e */
    public static AiLLMData m19613e(String data) {
        AiLLMData aiLLMData = (AiLLMData) C41869a.m169301a(data, AiLLMData.class);
        m19611c(aiLLMData);
        m19614f(aiLLMData);
        return aiLLMData;
    }

    /* renamed from: b */
    public static String m19610b(AbstractC40454m message) {
        AiData aiDataM19609a = m19609a(message);
        if (aiDataM19609a == null) {
            return "";
        }
        if (TextUtils.equals(aiDataM19609a.getHitType(), "LLM")) {
            return "大模型生成";
        }
        if (!TextUtils.equals(aiDataM19609a.getHitType(), "QA")) {
            return "";
        }
        return "问答库";
    }

    /* renamed from: c */
    public static void m19611c(AiLLMData llmData) {
        if (!TextUtils.isEmpty(llmData.getAnswer())) {
            try {
                JSONObject jSONObject = new JSONObject(llmData.getAnswer());
                String strOptString = jSONObject.optString("flag");
                String strOptString2 = jSONObject.optString("responseText");
                llmData.setStop(TextUtils.equals("stop", strOptString));
                llmData.setInterrupt(TextUtils.equals("interrupt", strOptString));
                llmData.setParticleText(strOptString2);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: f */
    public static void m19614f(AiLLMData llmData) {
        if (llmData.getMobileProperties() != null && !TextUtils.isEmpty(llmData.getMobileProperties().content)) {
            try {
                String strOptString = new JSONObject(llmData.getMobileProperties().content).optString("fromSource");
                if (!TextUtils.isEmpty(strOptString)) {
                    llmData.setRefSourceList(m19612d(strOptString));
                }
            } catch (Exception unused) {
            }
        }
    }
}
