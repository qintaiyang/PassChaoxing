package com.chaoxing.aicore.request;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.C5688b;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.model.AiAgentAnalysisData;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONObject;
import p006a5.C0094d;
import p1145z4.C41869a;
import p761m6.C37667e;
import p978u5.AbstractC40445d;
import p978u5.C40451j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5903c extends AbstractC5930t {

    /* renamed from: d */
    public static final C5903c f17296d = new C5903c();

    /* renamed from: b */
    public final Handler f17297b;

    /* renamed from: c */
    public RealEventSource f17298c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.c$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ AtomicBoolean f17299a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40445d f17300b;

        /* renamed from: c */
        public final /* synthetic */ String f17301c;

        /* renamed from: d */
        public final /* synthetic */ C5929s f17302d;

        public a(final AtomicBoolean val$answerEnd, final AbstractC40445d val$askMessage, final String val$answerId, final C5929s val$requestParam) {
            this.f17299a = val$answerEnd;
            this.f17300b = val$askMessage;
            this.f17301c = val$answerId;
            this.f17302d = val$requestParam;
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            if (!this.f17299a.get()) {
                C5903c.this.m19941w(this.f17301c);
            }
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onEvent(@NonNull EventSource eventSource, @Nullable String id2, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id2, type, data);
            if (this.f17299a.get()) {
                return;
            }
            AiAgentAnalysisData aiAgentAnalysisData = (AiAgentAnalysisData) C41869a.m169301a(data, AiAgentAnalysisData.class);
            if (aiAgentAnalysisData.no_answer) {
                C5903c.this.m19949v(this.f17300b, this.f17301c, this.f17302d, this.f17299a);
                return;
            }
            if (aiAgentAnalysisData.stop) {
                C5903c.this.m19945q(this.f17300b, this.f17301c, this.f17302d, aiAgentAnalysisData, this.f17299a);
            } else if (!MessageCenter.m19312D().m19503b(this.f17301c)) {
                C5903c.this.m19948u(this.f17300b, this.f17301c, this.f17302d, aiAgentAnalysisData);
            } else {
                C5903c.this.m19947t(this.f17301c, aiAgentAnalysisData);
            }
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t11, @Nullable Response response) {
            super.onFailure(eventSource, t11, response);
            if (!this.f17299a.get()) {
                C5903c.this.m19942x(this.f17300b, this.f17301c, this.f17302d, eventSource);
            }
        }
    }

    /* renamed from: r */
    public static boolean m19940r(C5929s param) {
        List<AiAnalysisFile> listM134994b;
        return (param == null || (listM134994b = RequestExtra.f17157h.m134994b(param.f17402h)) == null || listM134994b.isEmpty()) ? false : true;
    }

    /* renamed from: v */
    public final void m19949v(AbstractC40445d askMessage, String answerId, C5929s param, AtomicBoolean answerEnd) {
        answerEnd.set(true);
        m19950y(askMessage, answerId, param);
    }

    public C5903c() {
        super(RequesterType.analysis);
        this.f17297b = new Handler(Looper.getMainLooper());
    }

    /* renamed from: m */
    public static Request m19937m(String question, C5929s param) throws NoSuchAlgorithmException {
        String string;
        String str = param.f17400f;
        C5688b c5688bM19001c = C0094d.m405e().m19001c();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("session_id", str);
            jSONObject.put("question", question);
            jSONObject.put("fid", AiAccountManager.m18917c().m18919d().getFid());
            jSONObject.put("uid", AiAccountManager.m18917c().m18919d().getUid());
            jSONObject.put("product", c5688bM19001c.m19010a());
            string = jSONObject.toString();
        } catch (Exception unused) {
            string = "";
        }
        int iRound = Math.round(new Date().getTime() / 1000.0f);
        String strM18904c = C5668m.m18904c((string + "[" + c5688bM19001c.m19011b() + "][" + iRound + "]").replace("\\/", "/"));
        if (TextUtils.isEmpty(strM18904c)) {
            strM18904c = "";
        }
        return new Request.Builder().url("https://agent.chaoxing.com/api/chat/chat_docs").addHeader(AdvanceSetting.CLEAR_NOTIFICATION, strM18904c).addHeader("timestamp", iRound + "").post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string)).build();
    }

    /* renamed from: p */
    public static C5903c m19939p() {
        return f17296d;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        RealEventSource realEventSource = this.f17298c;
        if (realEventSource != null) {
            realEventSource.cancel();
        }
    }

    /* renamed from: o */
    public final void m19944o(final AbstractC40445d askMessage, final String answerId) {
        this.f17297b.post(new Runnable() { // from class: com.chaoxing.aicore.request.b
            @Override // java.lang.Runnable
            public final void run() {
                C5903c.m19930f(this.f17293a, askMessage, answerId);
            }
        });
    }

    /* renamed from: s */
    public final void m19946s(AiAgentAnalysisData data, String answerId) {
        String strSubstring = data.content;
        if (strSubstring == null) {
            strSubstring = "";
        }
        if (strSubstring.endsWith("[DONE]")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 6);
        }
        MessageCenter.m19312D().m19505d(answerId, strSubstring);
    }

    /* renamed from: u */
    public final void m19948u(AbstractC40445d askMessage, String answerId, C5929s param, AiAgentAnalysisData analysisData) {
        m19943z(askMessage, param.f17400f);
        AiData aiData = new AiData();
        aiData.setAnswerType(C5807m.f17075d);
        C40451j c40451jM19513l = MessageCenter.m19312D().m19513l(answerId, aiData);
        c40451jM19513l.m164494r0(param.f17400f);
        if (m19940r(param)) {
            MessageExtra messageExtra = new MessageExtra();
            messageExtra.setSessionStatus(1);
            messageExtra.setSessionName("文档分析");
            c40451jM19513l.m164457X(messageExtra);
        }
        if (TextUtils.isEmpty(analysisData.content)) {
            return;
        }
        MessageCenter.m19312D().m19514m(answerId, analysisData.content);
    }

    /* renamed from: y */
    public final void m19950y(AbstractC40445d askMessage, String answerId, C5929s param) {
        if (param == null || param.f17405k == null) {
            m19944o(askMessage, answerId);
        } else {
            C5909i.m20025k().mo4551e(askMessage, answerId, param.f17405k);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m19930f(C5903c c5903c, AbstractC40445d abstractC40445d, String str) {
        c5903c.getClass();
        c5903c.m20159c(abstractC40445d, str, new C5929s());
    }

    /* renamed from: n */
    public static void m19938n(String msgId, String conversationId) {
        if (!TextUtils.isEmpty(msgId)) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.request_error);
            aiErrorMessageM19383c.m164458Y(msgId);
            aiErrorMessageM19383c.m164494r0(conversationId);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m19941w(String answerId) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null && c40451jM19506e.m164497t() != MessageStreamState.end) {
            MessageCenter.m19312D().m19507f(answerId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m19942x(AbstractC40445d askMessage, String answerId, C5929s param, EventSource eventSource) {
        if (MessageCenter.m19312D().m19503b(answerId)) {
            MessageCenter.m19312D().m19507f(answerId);
        } else if (!m20158b(eventSource)) {
            if (m19940r(param)) {
                m19938n(answerId, param.f17400f);
            } else {
                m19950y(askMessage, answerId, param);
            }
        }
    }

    /* renamed from: z */
    public static void m19943z(AbstractC40445d askMessage, String conversationId) {
        if (TextUtils.isEmpty(askMessage.m164439A())) {
            askMessage.m164494r0(conversationId);
            MessageCenter.m19324q().m19329E(askMessage, new MessageSetting(false));
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        String strMo164391w0 = askMessage.mo164391w0();
        if (!TextUtils.isEmpty(strMo164391w0) && requestParam != null && !TextUtils.isEmpty(requestParam.f17400f)) {
            RealEventSource realEventSource = new RealEventSource(m19937m(strMo164391w0, requestParam), new a(new AtomicBoolean(false), askMessage, answerId, requestParam));
            this.f17298c = realEventSource;
            realEventSource.connect(C37667e.m154746c());
        }
    }

    /* renamed from: q */
    public final void m19945q(AbstractC40445d askMessage, String answerId, C5929s param, AiAgentAnalysisData analysisData, AtomicBoolean answerEnd) {
        if (MessageCenter.m19312D().m19503b(answerId)) {
            m19946s(analysisData, answerId);
        } else {
            m19949v(askMessage, answerId, param, answerEnd);
        }
    }

    /* renamed from: t */
    public final void m19947t(String answerId, AiAgentAnalysisData analysisData) {
        MessageCenter.m19312D().m19514m(answerId, analysisData.content);
    }
}
