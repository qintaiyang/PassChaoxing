package p1062wu;

import android.text.TextUtils;
import com.chaoxing.aicore.persistent.message.AiAgent;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.request.CozeBaseRequester;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.xuexitong.AiMessageData;
import org.json.JSONException;
import org.json.JSONObject;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;
import p978u5.C40451j;
import p978u5.C40453l;
import p978u5.C40460s;
import p978u5.C40461t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41236a {
    /* renamed from: c */
    public static AiMessageData m166768c(AiErrorMessage message) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CozeBaseRequester.f17206q, message.m19436x0());
            jSONObject.put("errorType", message.m19437y0().ordinal());
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        return m166767b(message, string, null);
    }

    /* renamed from: d */
    public static AiMessageData m166769d(C40451j message) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CozeBaseRequester.f17206q, message.m164531w0().getAnswer());
            jSONObject.put(C8560b.f28065B, message.m164531w0().getThoughtChain());
            jSONObject.put("reasonTime", message.m164531w0().getThoughtChainTime());
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        return m166767b(message, string, null);
    }

    /* renamed from: e */
    public static AiMessageData m166770e(C40453l message) {
        String strM169307g;
        try {
            strM169307g = C41869a.m169307g(message.m164437w0());
        } catch (Exception unused) {
            strM169307g = null;
        }
        return m166767b(message, strM169307g, null);
    }

    /* renamed from: f */
    public static AiMessageData m166771f(C40461t message) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CozeBaseRequester.f17206q, message.m164531w0().getAnswer());
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        return m166767b(message, string, null);
    }

    /* renamed from: a */
    public static int m166766a(AiAgent agent) {
        return (agent != AiAgent.robot && agent == AiAgent.coze) ? 1 : 0;
    }

    /* renamed from: b */
    public static AiMessageData m166767b(AbstractC40454m message, String contentJson, String extraJson) {
        AiMessageData aiMessageData = new AiMessageData();
        aiMessageData.setId(message.m164478j());
        aiMessageData.setMessageId(message.m164440B());
        aiMessageData.setMessageType(m166777l(message.m164482l()));
        aiMessageData.setConversationId(message.m164439A());
        aiMessageData.setRobotId(message.m164493r());
        aiMessageData.setContent(contentJson);
        aiMessageData.setPlatform(m166766a(message.m164460a()));
        aiMessageData.setExtraInfo(extraJson);
        aiMessageData.setCreateTime(message.m164470f());
        aiMessageData.setUpdateTime(message.m164504z());
        return aiMessageData;
    }

    /* renamed from: h */
    public static AiMessageData m166773h(C40461t message) {
        String mobileIframeUrl;
        String answer;
        String string;
        if (message instanceof C40460s) {
            mobileIframeUrl = message.m164531w0().getUrl();
            answer = null;
        } else {
            mobileIframeUrl = message.m164531w0().getMobileIframeUrl();
            answer = message.m164531w0().getAnswer();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (TextUtils.isEmpty(answer)) {
                jSONObject.put(CozeBaseRequester.f17206q, message.m164531w0().getAnswer());
            }
            jSONObject.put("url", mobileIframeUrl);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        AiMessageData aiMessageDataM166767b = m166767b(message, string, null);
        aiMessageDataM166767b.setMessageType(4);
        return aiMessageDataM166767b;
    }

    /* renamed from: i */
    public static String m166774i(AbstractC40454m message) {
        if (message instanceof C40460s) {
            return ((C40460s) message).m164531w0().getUrl();
        }
        if (message instanceof C40461t) {
            return ((C40461t) message).m164531w0().getMobileIframeUrl();
        }
        if (!(message instanceof C40453l)) {
            return "";
        }
        C40453l c40453l = (C40453l) message;
        return c40453l.m164437w0() != null ? c40453l.m164437w0().getMobileIframeUrl() : "";
    }

    /* renamed from: k */
    public static boolean m166776k(C40461t message) {
        if (!(message instanceof C40460s) || TextUtils.isEmpty(((C40460s) message).m164531w0().getUrl())) {
            return !TextUtils.isEmpty(message.m164531w0().getMobileIframeUrl());
        }
        return true;
    }

    /* renamed from: l */
    public static int m166777l(MessageType messageType) {
        if (messageType == MessageType.TEXT) {
            return 0;
        }
        if (messageType == MessageType.LLM_TEXT) {
            return 1;
        }
        if (messageType == MessageType.ERROR) {
            return 2;
        }
        return messageType == MessageType.MENU ? 3 : 0;
    }

    /* renamed from: m */
    public static AiMessageData m166778m(AbstractC40454m message) {
        if (message instanceof C40451j) {
            return m166769d((C40451j) message);
        }
        if (message instanceof C40461t) {
            C40461t c40461t = (C40461t) message;
            return m166776k(c40461t) ? m166773h(c40461t) : m166771f(c40461t);
        }
        if (message instanceof AiErrorMessage) {
            return m166768c((AiErrorMessage) message);
        }
        if (!(message instanceof C40453l)) {
            return null;
        }
        C40453l c40453l = (C40453l) message;
        return m166775j(c40453l) ? m166772g(c40453l) : m166770e(c40453l);
    }

    /* renamed from: g */
    public static AiMessageData m166772g(C40453l message) {
        String string;
        String mobileIframeUrl = message.m164437w0().getMobileIframeUrl();
        String answer = message.m164437w0().getAnswer();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", mobileIframeUrl);
            if (TextUtils.isEmpty(answer)) {
                jSONObject.put(CozeBaseRequester.f17206q, answer);
            }
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        AiMessageData aiMessageDataM166767b = m166767b(message, string, null);
        aiMessageDataM166767b.setMessageType(4);
        return aiMessageDataM166767b;
    }

    /* renamed from: j */
    public static boolean m166775j(C40453l message) {
        if (message.m164437w0() != null && !TextUtils.isEmpty(message.m164437w0().getMobileIframeUrl())) {
            return true;
        }
        return false;
    }
}
