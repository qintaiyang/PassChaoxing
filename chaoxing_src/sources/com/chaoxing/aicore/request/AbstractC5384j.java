package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.coze.C5180h;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.CozeBaseRequester;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p278m6.C6238e;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7392u;
import p412z4.C7905a;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5384j extends CozeBaseRequester {

    /* renamed from: t */
    public RealEventSource f15616t;

    /* renamed from: u */
    public final ConcurrentHashMap<String, CozeBaseRequester.C5349a> f15617u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.j$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f15618a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f15619b;

        /* renamed from: c */
        public final /* synthetic */ C5403s f15620c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC7375d f15621d;

        /* renamed from: e */
        public final /* synthetic */ AtomicBoolean f15622e;

        /* renamed from: f */
        public final /* synthetic */ AtomicBoolean f15623f;

        public a(final AtomicReference val$cozeStateRef, final AtomicReference val$answerIdRef, final C5403s val$param, final AbstractC7375d val$askMessage, final AtomicBoolean val$isReceiveChain, final AtomicBoolean val$isReceiveDelta) {
            this.f15618a = val$cozeStateRef;
            this.f15619b = val$answerIdRef;
            this.f15620c = val$param;
            this.f15621d = val$askMessage;
            this.f15622e = val$isReceiveChain;
            this.f15623f = val$isReceiveDelta;
        }

        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            AbstractC5384j.this.mo16790P(this.f15621d, (String) this.f15619b.get(), this.f15620c);
        }

        public void onEvent(@NonNull EventSource eventSource, @Nullable String id, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id, type, data);
            CozeBaseRequester.C5350b c5350b = (CozeBaseRequester.C5350b) this.f15618a.get();
            CozeBaseRequester.Status statusM16465f = CozeBaseRequester.m16465f(data);
            if (statusM16465f != null) {
                c5350b.m16483c(statusM16465f);
                return;
            }
            String str = (String) this.f15619b.get();
            if (c5350b.m16482b() == CozeBaseRequester.Status.chat_error && AbstractC5384j.m16777G(data)) {
                AbstractC5384j.this.m16794T(this.f15620c);
                AbstractC5384j.this.mo16784J(this.f15621d, str, this.f15620c);
                return;
            }
            CozeMessageData cozeMessageDataM16772A = AbstractC5384j.m16772A(data);
            if (cozeMessageDataM16772A != null) {
                if (cozeMessageDataM16772A.getLast_error() != null && cozeMessageDataM16772A.getLast_error().getCode() > 0) {
                    AbstractC5384j.this.mo16788N(this.f15621d, str, this.f15620c, cozeMessageDataM16772A.getLast_error());
                    return;
                }
                if (c5350b.m16482b() == CozeBaseRequester.Status.msg_delta) {
                    AbstractC5384j.this.m16781F(this.f15621d, this.f15619b, this.f15620c, cozeMessageDataM16772A, this.f15622e, this.f15623f);
                    return;
                }
                if (c5350b.m16482b() == CozeBaseRequester.Status.msg_complete) {
                    AbstractC5384j.this.mo16786L(this.f15621d, str, this.f15620c, cozeMessageDataM16772A, c5350b);
                } else if (c5350b.m16482b() == CozeBaseRequester.Status.chat_finish || CozeBaseRequester.m16469j(cozeMessageDataM16772A.getStatus())) {
                    AbstractC5384j.this.m16794T(this.f15620c);
                    AbstractC5384j.this.mo16785K(this.f15621d, str, this.f15620c, cozeMessageDataM16772A);
                }
            }
        }

        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t9, @Nullable Response response) {
            super.onFailure(eventSource, t9, response);
            if (!AbstractC5384j.this.m16899b(eventSource)) {
                AbstractC5384j.this.m16794T(this.f15620c);
            }
            AbstractC5384j.this.mo16791Q(this.f15621d, (String) this.f15619b.get(), this.f15620c, eventSource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.j$b */
    public class b implements InterfaceC6808f<CozeDataModel<String>> {
        public b() {
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<CozeDataModel<String>> call, Throwable throwable) {
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<CozeDataModel<String>> call, C6807e0<CozeDataModel<String>> response) {
        }
    }

    /* renamed from: G */
    public static boolean m16777G(String data) {
        return new JSONObject(data).optInt(TombstoneParser.f24050v, 0) > 0;
    }

    /* renamed from: I */
    public abstract void mo16783I(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData);

    /* renamed from: J */
    public abstract void mo16784J(AbstractC7375d askMessage, String answerId, C5403s param);

    /* renamed from: K */
    public abstract void mo16785K(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData);

    /* renamed from: L */
    public abstract void mo16786L(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData, CozeBaseRequester.C5350b cozeState);

    /* renamed from: M */
    public abstract void mo16787M(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData);

    /* renamed from: N */
    public abstract void mo16788N(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageError messageError);

    /* renamed from: O */
    public abstract boolean mo16789O(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData);

    /* renamed from: P */
    public abstract void mo16790P(AbstractC7375d askMessage, String answerId, C5403s param);

    /* renamed from: Q */
    public abstract void mo16791Q(AbstractC7375d askMessage, String answerId, C5403s param, EventSource eventSource);

    /* renamed from: R */
    public abstract void mo16792R(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData);

    /* renamed from: S */
    public abstract void mo16793S(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData);

    /* renamed from: U */
    public void m16795U(String question, AbstractC7375d askMessage, String waitMsgId, C5403s param) {
        mo16519a(new Object[0]);
        if (param == null || param.f15670c == null || TextUtils.isEmpty(param.f15673f)) {
            return;
        }
        RealEventSource realEventSource = new RealEventSource(m16776E(question, param), new a(new AtomicReference(new CozeBaseRequester.C5350b()), new AtomicReference(waitMsgId), param, askMessage, new AtomicBoolean(), new AtomicBoolean()));
        this.f15616t = realEventSource;
        realEventSource.connect(C6238e.m20735c());
    }

    /* renamed from: A */
    public static CozeMessageData m16772A(String data) {
        try {
            return (CozeMessageData) C7905a.m26113a(data, CozeMessageData.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: B */
    public static JSONObject m16773B(AiAnalysisFile analysisFile) {
        if (analysisFile == null) {
            return null;
        }
        if (analysisFile.m15671e() == AnalysisFileType.image) {
            return m16775D(analysisFile.m15670d());
        }
        if (analysisFile.m15671e() == AnalysisFileType.file) {
            return m16774C(analysisFile.m15669c());
        }
        return null;
    }

    /* renamed from: C */
    public static JSONObject m16774C(AiAgentFile agentFile) throws JSONException {
        if (agentFile == null || TextUtils.isEmpty(agentFile.getFileId())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("uploadStatus", 0);
                jSONObject.put("objectId", agentFile.getFileId());
                jSONObject.put("name", agentFile.getName());
                jSONObject.put(AbstractC6021e.f18737m, "");
                jSONObject.put("download", "");
                jSONObject.put("size", agentFile.getLength_str());
                jSONObject.put("picUrl", agentFile.getPicUrl());
                return jSONObject;
            } catch (Exception unused) {
                return jSONObject;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: D */
    public static JSONObject m16775D(AiAgentImage agentImage) throws JSONException {
        if (agentImage == null || TextUtils.isEmpty(agentImage.getObjectid())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("uploadStatus", 0);
                jSONObject.put("objectId", agentImage.getObjectid());
                jSONObject.put("name", agentImage.getName());
                jSONObject.put(AbstractC6021e.f18737m, "");
                jSONObject.put("download", "");
                jSONObject.put("size", agentImage.getLength_str());
                jSONObject.put("picUrl", agentImage.getUrl());
                return jSONObject;
            } catch (Exception unused) {
                return jSONObject;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: E */
    public static Request m16776E(@NonNull String question, @NonNull C5403s param) throws JSONException {
        String string;
        JSONObject jSONObjectM16778V;
        JSONObject jSONObjectM16778V2;
        AiCozeConfig aiCozeConfig = param.f15670c;
        String str = param.f15673f;
        CozeCourse cozeCourseM19915b = RequestExtra.f15426d.m19915b(param.f15675h);
        try {
            String uid = AiAccountManager.m15657c().m15659d().getUid();
            String strM19915b = RequestExtra.f15427e.m19915b(param.f15675h);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("role", "user");
            jSONObject.put("content", question);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("conversationId", str);
            jSONObject2.put("userId", uid);
            jSONObject2.put("appId", aiCozeConfig.getAppId());
            jSONObject2.put("botId", aiCozeConfig.getRobotId());
            if (cozeCourseM19915b != null && !TextUtils.isEmpty(cozeCourseM19915b.getCourseName())) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("courseName", cozeCourseM19915b.getCourseName());
                jSONObject2.put("custom_variables", jSONObject3);
            } else if (!TextUtils.isEmpty(strM19915b) && (jSONObjectM16778V = m16778V(strM19915b)) != null) {
                jSONObject2.put("custom_variables", jSONObjectM16778V);
            }
            String strM19915b2 = RequestExtra.f15428f.m19915b(param.f15675h);
            if (!TextUtils.isEmpty(strM19915b2) && (jSONObjectM16778V2 = m16778V(strM19915b2)) != null) {
                jSONObject2.put("sourceInfo", jSONObjectM16778V2);
            }
            jSONObject.put("baseData", jSONObject2);
            List<AiAnalysisFile> listM19915b = RequestExtra.f15430h.m19915b(param.f15675h);
            if (listM19915b != null && !listM19915b.isEmpty()) {
                AiAnalysisFile aiAnalysisFile = listM19915b.get(0);
                Object objM16773B = m16773B(aiAnalysisFile);
                if (aiAnalysisFile != null && objM16773B != null) {
                    int i9 = aiAnalysisFile.m15671e() == AnalysisFileType.image ? 1 : 2;
                    jSONObject.put("file", objM16773B);
                    jSONObject.put("questionType", i9);
                }
            }
            jSONArray.put(jSONObject);
            string = jSONArray.toString();
        } catch (Exception unused) {
            string = "";
        }
        return C5180h.m15870f(aiCozeConfig, cozeCourseM19915b, string);
    }

    /* renamed from: V */
    public static JSONObject m16778V(String json) {
        try {
            return new JSONObject(json);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: T */
    public final void m16794T(C5403s param) {
        if (param == null || param.f15670c == null) {
            return;
        }
        this.f15617u.remove(param.f15670c.getRobotId() + "_" + param.f15673f);
    }

    /* renamed from: y */
    public void m16797y() {
        if (this.f15617u.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f15617u.keySet().iterator();
        while (it.hasNext()) {
            CozeBaseRequester.C5349a c5349aRemove = this.f15617u.remove(it.next());
            if (c5349aRemove != null) {
                m16798z(c5349aRemove.f15482a, c5349aRemove.f15484c, c5349aRemove.f15483b);
            }
        }
    }

    public AbstractC5384j(RequesterType requestType) {
        super(requestType);
        this.f15617u = new ConcurrentHashMap<>();
    }

    /* renamed from: F */
    public final void m16781F(AbstractC7375d askMessage, AtomicReference<String> answerIdRef, C5403s param, CozeMessageData messageData, AtomicBoolean isReceiveChain, AtomicBoolean isReceiveDelta) {
        String string = answerIdRef.get();
        AbstractC7392u abstractC7392uM16209e = MessageCenter.m16063o().m16209e(string);
        if (abstractC7392uM16209e == null) {
            isReceiveChain.set(false);
            isReceiveDelta.set(false);
            if (mo16789O(askMessage, string, param, messageData)) {
                m16796x(messageData.getChat_id(), param);
            }
        } else if (!TextUtils.equals(messageData.getId(), abstractC7392uM16209e.m24662B())) {
            string = UUID.randomUUID().toString();
            answerIdRef.set(string);
            isReceiveChain.set(false);
            isReceiveDelta.set(false);
            mo16789O(askMessage, string, param, messageData);
        }
        AbstractC7392u abstractC7392uM16209e2 = MessageCenter.m16063o().m16209e(string);
        if (!TextUtils.isEmpty(messageData.getReasoning_content())) {
            if (isReceiveChain.compareAndSet(false, true)) {
                mo16792R(askMessage, abstractC7392uM16209e2, param, messageData);
                return;
            } else {
                mo16783I(askMessage, abstractC7392uM16209e2, param, messageData);
                return;
            }
        }
        if (!isReceiveDelta.get() && TextUtils.isEmpty(messageData.getContent().trim())) {
            return;
        }
        if (isReceiveDelta.compareAndSet(false, true)) {
            mo16793S(askMessage, abstractC7392uM16209e2, param, messageData);
        } else {
            mo16787M(askMessage, abstractC7392uM16209e2, param, messageData);
        }
    }

    /* renamed from: H */
    public void m16782H(AiErrorMessage.ErrorType errorType, String waitMsgId, C5403s param) {
        if (!TextUtils.isEmpty(waitMsgId)) {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(errorType);
            aiErrorMessageM16123c.m24680Y(waitMsgId);
            aiErrorMessageM16123c.m24716r0(param.f15673f);
            aiErrorMessageM16123c.m24693f0(param.f15670c.getRobotId());
            aiErrorMessageM16123c.m24687c0(param.f15677j);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        m16797y();
        RealEventSource realEventSource = this.f15616t;
        if (realEventSource != null) {
            realEventSource.cancel();
        }
        this.f15616t = null;
    }

    /* renamed from: x */
    public final void m16796x(String chatId, C5403s param) {
        if (!TextUtils.isEmpty(chatId) && param != null && param.f15670c != null && !TextUtils.isEmpty(param.f15673f)) {
            CozeBaseRequester.C5349a c5349a = new CozeBaseRequester.C5349a();
            c5349a.f15482a = param.f15670c.getAppId();
            c5349a.f15483b = param.f15673f;
            c5349a.f15484c = chatId;
            this.f15617u.put(param.f15670c.getRobotId() + "_" + param.f15673f, c5349a);
        }
    }

    /* renamed from: z */
    public final void m16798z(String appId, String chatId, String conversationId) {
        if (!TextUtils.isEmpty(appId) && !TextUtils.isEmpty(chatId) && !TextUtils.isEmpty(conversationId)) {
            C5180h.m15867c(appId, chatId, conversationId).mo22261i(new b());
        }
    }
}
