package com.chaoxing.aicore.platform.robot;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiLLMData;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.platform.robot.model.RobotRefSource;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import org.json.JSONObject;
import p363u5.AbstractC7384m;
import p363u5.C7377f;
import p363u5.C7383l;
import p363u5.C7385n;
import p363u5.C7391t;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5326a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.robot.a$a */
    public class a extends ax.a<List<RobotRefSource>> {
    }

    /* renamed from: a */
    public static AiData m16349a(AbstractC7384m message) {
        if (message instanceof C7391t) {
            return ((C7391t) message).m24753w0();
        }
        if (message instanceof C7377f) {
            AiCmdData aiCmdDataM24620w0 = ((C7377f) message).m24620w0();
            if (aiCmdDataM24620w0 != null) {
                return aiCmdDataM24620w0.getData();
            }
            return null;
        }
        if (message instanceof C7383l) {
            return ((C7383l) message).m24659w0();
        }
        if (message instanceof C7385n) {
            return ((C7385n) message).m24727w0();
        }
        return null;
    }

    /* renamed from: d */
    public static List<AiSearchTextResult> m16352d(String fromSource) {
        List<RobotRefSource> list = (List) C7905a.m26114b(fromSource, new a().g());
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
    public static AiLLMData m16353e(String data) {
        AiLLMData aiLLMData = (AiLLMData) C7905a.m26113a(data, AiLLMData.class);
        m16351c(aiLLMData);
        m16354f(aiLLMData);
        return aiLLMData;
    }

    /* renamed from: b */
    public static String m16350b(AbstractC7384m message) {
        AiData aiDataM16349a = m16349a(message);
        if (aiDataM16349a == null) {
            return "";
        }
        if (TextUtils.equals(aiDataM16349a.getHitType(), "LLM")) {
            return "大模型生成";
        }
        if (!TextUtils.equals(aiDataM16349a.getHitType(), "QA")) {
            return "";
        }
        return "问答库";
    }

    /* renamed from: c */
    public static void m16351c(AiLLMData llmData) {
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
    public static void m16354f(AiLLMData llmData) {
        if (llmData.getMobileProperties() != null && !TextUtils.isEmpty(llmData.getMobileProperties().content)) {
            try {
                String strOptString = new JSONObject(llmData.getMobileProperties().content).optString("fromSource");
                if (!TextUtils.isEmpty(strOptString)) {
                    llmData.setRefSourceList(m16352d(strOptString));
                }
            } catch (Exception unused) {
            }
        }
    }
}
