package p1062wu;

import androidx.annotation.NonNull;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.AiAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5806l;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.request.CozeBaseRequester;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.xuexitong.AiMessageData;
import org.json.JSONException;
import org.json.JSONObject;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;
import p978u5.C40453l;
import p978u5.C40460s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wu.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41237b {
    /* renamed from: e */
    public static AbstractC40454m m166783e(AiMessageData messageData) {
        C40453l c40453lM19388h = null;
        try {
            c40453lM19388h = C5807m.m19388h((AiData) C41869a.m169301a(messageData.getContent(), AiData.class));
            m166786h(c40453lM19388h, messageData);
            return c40453lM19388h;
        } catch (Exception unused) {
            return c40453lM19388h;
        }
    }

    /* renamed from: a */
    public static AbstractC40454m m166779a(@NonNull String json) {
        try {
            return m166788j((AiMessageData) C41869a.m169301a(json, AiMessageData.class));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static AbstractC40454m m166781c(AiMessageData messageData) {
        AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.force_stop);
        try {
            JSONObject jSONObject = new JSONObject(messageData.getContent());
            String strOptString = jSONObject.optString(CozeBaseRequester.f17206q);
            AiErrorMessage.ErrorType errorType = AiErrorMessage.ErrorType.getErrorType(jSONObject.optInt("errorType"));
            if (errorType != null) {
                aiErrorMessageM19383c.m19433A0(errorType);
            }
            aiErrorMessageM19383c.m19438z0(strOptString);
        } catch (JSONException unused) {
        }
        m166786h(aiErrorMessageM19383c, messageData);
        return aiErrorMessageM19383c;
    }

    /* renamed from: d */
    public static AbstractC40454m m166782d(AiMessageData messageData) {
        AiData aiData = new AiData();
        aiData.setAnswerType("TEXT");
        aiData.setMessageId(messageData.getMessageId());
        aiData.setConversationId(messageData.getConversationId());
        aiData.setRobotId(messageData.getRobotId());
        try {
            JSONObject jSONObject = new JSONObject(messageData.getContent());
            String strOptString = jSONObject.optString(CozeBaseRequester.f17206q);
            String strOptString2 = jSONObject.optString(C8560b.f28065B);
            long jOptLong = jSONObject.optLong("reasonTime");
            aiData.setAnswer(strOptString);
            aiData.setThoughtChain(strOptString2);
            aiData.setThoughtChainTime(jOptLong);
        } catch (JSONException unused) {
        }
        AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(null, messageData.getId(), aiData);
        m166786h(abstractC40454mMo19380b, messageData);
        return abstractC40454mMo19380b;
    }

    /* renamed from: f */
    public static AbstractC40454m m166784f(AiMessageData messageData) {
        C40460s c40460sM19392l = C5807m.m19392l(new AiData());
        try {
            AiData aiData = (AiData) C41869a.m169301a(messageData.getContent(), AiData.class);
            c40460sM19392l.m164531w0().setUrl(aiData.getUrl());
            c40460sM19392l.m164531w0().setTitle(aiData.getAnswer());
        } catch (Exception unused) {
        }
        m166786h(c40460sM19392l, messageData);
        return c40460sM19392l;
    }

    /* renamed from: g */
    public static AbstractC40454m m166785g(AiMessageData messageData) {
        AiData aiData = new AiData();
        aiData.setAnswerType("TEXT");
        aiData.setMessageId(messageData.getMessageId());
        aiData.setConversationId(messageData.getConversationId());
        aiData.setRobotId(messageData.getRobotId());
        try {
            aiData.setAnswer(new JSONObject(messageData.getContent()).optString(CozeBaseRequester.f17206q));
        } catch (JSONException unused) {
        }
        AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(null, messageData.getId(), aiData);
        m166786h(abstractC40454mMo19380b, messageData);
        return abstractC40454mMo19380b;
    }

    /* renamed from: i */
    public static AiAgent m166787i(int platform) {
        return platform == 0 ? AiAgent.robot : platform == 1 ? AiAgent.coze : platform == 2 ? AiAgent.deepseek : AiAgent.robot;
    }

    /* renamed from: b */
    public static AbstractC40454m m166780b(@NonNull String msgId, @NonNull String json) {
        return C41239d.m166794a(msgId, json);
    }

    /* renamed from: h */
    public static void m166786h(AbstractC40454m message, AiMessageData messageData) {
        message.m164458Y(messageData.getId());
        message.m164496s0(messageData.getMessageId());
        message.m164494r0(messageData.getConversationId());
        message.m164471f0(messageData.getRobotId());
        message.m164448N(m166787i(messageData.getPlatform()));
        message.m164465c0(AiPlatform.cx_chat);
        message.m164454U(messageData.getCreateTime());
        message.m164492q0(messageData.getUpdateTime());
    }

    /* renamed from: j */
    public static AbstractC40454m m166788j(@NonNull AiMessageData data) {
        if (data.getMessageType() == 0) {
            return m166785g(data);
        }
        if (data.getMessageType() == 1) {
            return m166782d(data);
        }
        if (data.getMessageType() == 2) {
            return m166781c(data);
        }
        if (data.getMessageType() == 3) {
            return m166783e(data);
        }
        if (data.getMessageType() == 4) {
            return m166784f(data);
        }
        return null;
    }
}
