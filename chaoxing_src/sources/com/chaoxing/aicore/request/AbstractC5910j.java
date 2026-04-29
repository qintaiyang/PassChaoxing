package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.coze.C5706h;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.C5807m;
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
import me.C37737b;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1145z4.C41869a;
import p761m6.C37667e;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40462u;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5910j extends CozeBaseRequester {

    /* renamed from: t */
    public RealEventSource f17343t;

    /* renamed from: u */
    public final ConcurrentHashMap<String, CozeBaseRequester.C5875a> f17344u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.j$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f17345a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f17346b;

        /* renamed from: c */
        public final /* synthetic */ C5929s f17347c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC40445d f17348d;

        /* renamed from: e */
        public final /* synthetic */ AtomicBoolean f17349e;

        /* renamed from: f */
        public final /* synthetic */ AtomicBoolean f17350f;

        public a(final AtomicReference val$cozeStateRef, final AtomicReference val$answerIdRef, final C5929s val$param, final AbstractC40445d val$askMessage, final AtomicBoolean val$isReceiveChain, final AtomicBoolean val$isReceiveDelta) {
            this.f17345a = val$cozeStateRef;
            this.f17346b = val$answerIdRef;
            this.f17347c = val$param;
            this.f17348d = val$askMessage;
            this.f17349e = val$isReceiveChain;
            this.f17350f = val$isReceiveDelta;
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            AbstractC5910j.this.mo20049P(this.f17348d, (String) this.f17346b.get(), this.f17347c);
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onEvent(@NonNull EventSource eventSource, @Nullable String id2, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id2, type, data);
            CozeBaseRequester.C5876b c5876b = (CozeBaseRequester.C5876b) this.f17345a.get();
            CozeBaseRequester.Status statusM19725f = CozeBaseRequester.m19725f(data);
            if (statusM19725f != null) {
                c5876b.m19743c(statusM19725f);
                return;
            }
            String str = (String) this.f17346b.get();
            if (c5876b.m19742b() == CozeBaseRequester.Status.chat_error && AbstractC5910j.m20036G(data)) {
                AbstractC5910j.this.m20053T(this.f17347c);
                AbstractC5910j.this.mo20043J(this.f17348d, str, this.f17347c);
                return;
            }
            CozeMessageData cozeMessageDataM20031A = AbstractC5910j.m20031A(data);
            if (cozeMessageDataM20031A != null) {
                if (cozeMessageDataM20031A.getLast_error() != null && cozeMessageDataM20031A.getLast_error().getCode() > 0) {
                    AbstractC5910j.this.mo20047N(this.f17348d, str, this.f17347c, cozeMessageDataM20031A.getLast_error());
                    return;
                }
                if (c5876b.m19742b() == CozeBaseRequester.Status.msg_delta) {
                    AbstractC5910j.this.m20040F(this.f17348d, this.f17346b, this.f17347c, cozeMessageDataM20031A, this.f17349e, this.f17350f);
                    return;
                }
                if (c5876b.m19742b() == CozeBaseRequester.Status.msg_complete) {
                    AbstractC5910j.this.mo20045L(this.f17348d, str, this.f17347c, cozeMessageDataM20031A, c5876b);
                } else if (c5876b.m19742b() == CozeBaseRequester.Status.chat_finish || CozeBaseRequester.m19729j(cozeMessageDataM20031A.getStatus())) {
                    AbstractC5910j.this.m20053T(this.f17347c);
                    AbstractC5910j.this.mo20044K(this.f17348d, str, this.f17347c, cozeMessageDataM20031A);
                }
            }
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t11, @Nullable Response response) {
            super.onFailure(eventSource, t11, response);
            if (!AbstractC5910j.this.m20158b(eventSource)) {
                AbstractC5910j.this.m20053T(this.f17347c);
            }
            AbstractC5910j.this.mo20050Q(this.f17348d, (String) this.f17346b.get(), this.f17347c, eventSource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.j$b */
    public class b implements InterfaceC39534f<CozeDataModel<String>> {
        public b() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CozeDataModel<String>> call, Throwable throwable) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CozeDataModel<String>> call, C39533e0<CozeDataModel<String>> response) {
        }
    }

    /* renamed from: G */
    public static boolean m20036G(String data) {
        return new JSONObject(data).optInt("code", 0) > 0;
    }

    /* renamed from: I */
    public abstract void mo20042I(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData);

    /* renamed from: J */
    public abstract void mo20043J(AbstractC40445d askMessage, String answerId, C5929s param);

    /* renamed from: K */
    public abstract void mo20044K(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData);

    /* renamed from: L */
    public abstract void mo20045L(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData, CozeBaseRequester.C5876b cozeState);

    /* renamed from: M */
    public abstract void mo20046M(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData);

    /* renamed from: N */
    public abstract void mo20047N(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageError messageError);

    /* renamed from: O */
    public abstract boolean mo20048O(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData);

    /* renamed from: P */
    public abstract void mo20049P(AbstractC40445d askMessage, String answerId, C5929s param);

    /* renamed from: Q */
    public abstract void mo20050Q(AbstractC40445d askMessage, String answerId, C5929s param, EventSource eventSource);

    /* renamed from: R */
    public abstract void mo20051R(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData);

    /* renamed from: S */
    public abstract void mo20052S(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData);

    /* renamed from: U */
    public void m20054U(String question, AbstractC40445d askMessage, String waitMsgId, C5929s param) {
        mo19779a(new Object[0]);
        if (param == null || param.f17397c == null || TextUtils.isEmpty(param.f17400f)) {
            return;
        }
        RealEventSource realEventSource = new RealEventSource(m20035E(question, param), new a(new AtomicReference(new CozeBaseRequester.C5876b()), new AtomicReference(waitMsgId), param, askMessage, new AtomicBoolean(), new AtomicBoolean()));
        this.f17343t = realEventSource;
        realEventSource.connect(C37667e.m154746c());
    }

    /* renamed from: A */
    public static CozeMessageData m20031A(String data) {
        try {
            return (CozeMessageData) C41869a.m169301a(data, CozeMessageData.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: B */
    public static JSONObject m20032B(AiAnalysisFile analysisFile) {
        if (analysisFile == null) {
            return null;
        }
        if (analysisFile.m18931e() == AnalysisFileType.image) {
            return m20034D(analysisFile.m18930d());
        }
        if (analysisFile.m18931e() == AnalysisFileType.file) {
            return m20033C(analysisFile.m18929c());
        }
        return null;
    }

    /* renamed from: C */
    public static JSONObject m20033C(AiAgentFile agentFile) {
        if (agentFile == null || TextUtils.isEmpty(agentFile.getFileId())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("uploadStatus", 0);
                jSONObject.put("objectId", agentFile.getFileId());
                jSONObject.put("name", agentFile.getName());
                jSONObject.put("data", "");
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
    public static JSONObject m20034D(AiAgentImage agentImage) {
        if (agentImage == null || TextUtils.isEmpty(agentImage.getObjectid())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("uploadStatus", 0);
                jSONObject.put("objectId", agentImage.getObjectid());
                jSONObject.put("name", agentImage.getName());
                jSONObject.put("data", "");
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
    public static Request m20035E(@NonNull String question, @NonNull C5929s param) {
        String string;
        JSONObject jSONObjectM20037V;
        JSONObject jSONObjectM20037V2;
        AiCozeConfig aiCozeConfig = param.f17397c;
        String str = param.f17400f;
        CozeCourse cozeCourseM134994b = RequestExtra.f17153d.m134994b(param.f17402h);
        try {
            String uid = AiAccountManager.m18917c().m18919d().getUid();
            String strM134994b = RequestExtra.f17154e.m134994b(param.f17402h);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("role", "user");
            jSONObject.put("content", question);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("conversationId", str);
            jSONObject2.put("userId", uid);
            jSONObject2.put(C37737b.f139172f, aiCozeConfig.getAppId());
            jSONObject2.put("botId", aiCozeConfig.getRobotId());
            if (cozeCourseM134994b != null && !TextUtils.isEmpty(cozeCourseM134994b.getCourseName())) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("courseName", cozeCourseM134994b.getCourseName());
                jSONObject2.put("custom_variables", jSONObject3);
            } else if (!TextUtils.isEmpty(strM134994b) && (jSONObjectM20037V = m20037V(strM134994b)) != null) {
                jSONObject2.put("custom_variables", jSONObjectM20037V);
            }
            String strM134994b2 = RequestExtra.f17155f.m134994b(param.f17402h);
            if (!TextUtils.isEmpty(strM134994b2) && (jSONObjectM20037V2 = m20037V(strM134994b2)) != null) {
                jSONObject2.put("sourceInfo", jSONObjectM20037V2);
            }
            jSONObject.put("baseData", jSONObject2);
            List<AiAnalysisFile> listM134994b = RequestExtra.f17157h.m134994b(param.f17402h);
            if (listM134994b != null && !listM134994b.isEmpty()) {
                AiAnalysisFile aiAnalysisFile = listM134994b.get(0);
                Object objM20032B = m20032B(aiAnalysisFile);
                if (aiAnalysisFile != null && objM20032B != null) {
                    int i11 = aiAnalysisFile.m18931e() == AnalysisFileType.image ? 1 : 2;
                    jSONObject.put("file", objM20032B);
                    jSONObject.put("questionType", i11);
                }
            }
            jSONArray.put(jSONObject);
            string = jSONArray.toString();
        } catch (Exception unused) {
            string = "";
        }
        return C5706h.m19130f(aiCozeConfig, cozeCourseM134994b, string);
    }

    /* renamed from: V */
    public static JSONObject m20037V(String json) {
        try {
            return new JSONObject(json);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: T */
    public final void m20053T(C5929s param) {
        if (param == null || param.f17397c == null) {
            return;
        }
        this.f17344u.remove(param.f17397c.getRobotId() + "_" + param.f17400f);
    }

    /* renamed from: y */
    public void m20056y() {
        if (this.f17344u.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f17344u.keySet().iterator();
        while (it.hasNext()) {
            CozeBaseRequester.C5875a c5875aRemove = this.f17344u.remove(it.next());
            if (c5875aRemove != null) {
                m20057z(c5875aRemove.f17209a, c5875aRemove.f17211c, c5875aRemove.f17210b);
            }
        }
    }

    public AbstractC5910j(RequesterType requestType) {
        super(requestType);
        this.f17344u = new ConcurrentHashMap<>();
    }

    /* renamed from: F */
    public final void m20040F(AbstractC40445d askMessage, AtomicReference<String> answerIdRef, C5929s param, CozeMessageData messageData, AtomicBoolean isReceiveChain, AtomicBoolean isReceiveDelta) {
        String string = answerIdRef.get();
        AbstractC40462u abstractC40462uM19469e = MessageCenter.m19323o().m19469e(string);
        if (abstractC40462uM19469e == null) {
            isReceiveChain.set(false);
            isReceiveDelta.set(false);
            if (mo20048O(askMessage, string, param, messageData)) {
                m20055x(messageData.getChat_id(), param);
            }
        } else if (!TextUtils.equals(messageData.getId(), abstractC40462uM19469e.m164440B())) {
            string = UUID.randomUUID().toString();
            answerIdRef.set(string);
            isReceiveChain.set(false);
            isReceiveDelta.set(false);
            mo20048O(askMessage, string, param, messageData);
        }
        AbstractC40462u abstractC40462uM19469e2 = MessageCenter.m19323o().m19469e(string);
        if (!TextUtils.isEmpty(messageData.getReasoning_content())) {
            if (isReceiveChain.compareAndSet(false, true)) {
                mo20051R(askMessage, abstractC40462uM19469e2, param, messageData);
                return;
            } else {
                mo20042I(askMessage, abstractC40462uM19469e2, param, messageData);
                return;
            }
        }
        if (!isReceiveDelta.get() && TextUtils.isEmpty(messageData.getContent().trim())) {
            return;
        }
        if (isReceiveDelta.compareAndSet(false, true)) {
            mo20052S(askMessage, abstractC40462uM19469e2, param, messageData);
        } else {
            mo20046M(askMessage, abstractC40462uM19469e2, param, messageData);
        }
    }

    /* renamed from: H */
    public void m20041H(AiErrorMessage.ErrorType errorType, String waitMsgId, C5929s param) {
        if (!TextUtils.isEmpty(waitMsgId)) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(errorType);
            aiErrorMessageM19383c.m164458Y(waitMsgId);
            aiErrorMessageM19383c.m164494r0(param.f17400f);
            aiErrorMessageM19383c.m164471f0(param.f17397c.getRobotId());
            aiErrorMessageM19383c.m164465c0(param.f17404j);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        m20056y();
        RealEventSource realEventSource = this.f17343t;
        if (realEventSource != null) {
            realEventSource.cancel();
        }
        this.f17343t = null;
    }

    /* renamed from: x */
    public final void m20055x(String chatId, C5929s param) {
        if (!TextUtils.isEmpty(chatId) && param != null && param.f17397c != null && !TextUtils.isEmpty(param.f17400f)) {
            CozeBaseRequester.C5875a c5875a = new CozeBaseRequester.C5875a();
            c5875a.f17209a = param.f17397c.getAppId();
            c5875a.f17210b = param.f17400f;
            c5875a.f17211c = chatId;
            this.f17344u.put(param.f17397c.getRobotId() + "_" + param.f17400f, c5875a);
        }
    }

    /* renamed from: z */
    public final void m20057z(String appId, String chatId, String conversationId) {
        if (!TextUtils.isEmpty(appId) && !TextUtils.isEmpty(chatId) && !TextUtils.isEmpty(conversationId)) {
            C5706h.m19127c(appId, chatId, conversationId).mo160392i(new b());
        }
    }
}
