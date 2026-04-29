package com.chaoxing.aicore.request;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5142m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.C5162b;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.model.AiAgentAnalysisData;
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
import org.json.JSONException;
import org.json.JSONObject;
import p278m6.C6238e;
import p363u5.AbstractC7375d;
import p363u5.C7381j;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5377c extends AbstractC5404t {

    /* renamed from: d */
    public static final C5377c f15569d = new C5377c();

    /* renamed from: b */
    public final Handler f15570b;

    /* renamed from: c */
    public RealEventSource f15571c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.c$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ AtomicBoolean f15572a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7375d f15573b;

        /* renamed from: c */
        public final /* synthetic */ String f15574c;

        /* renamed from: d */
        public final /* synthetic */ C5403s f15575d;

        public a(final AtomicBoolean val$answerEnd, final AbstractC7375d val$askMessage, final String val$answerId, final C5403s val$requestParam) {
            this.f15572a = val$answerEnd;
            this.f15573b = val$askMessage;
            this.f15574c = val$answerId;
            this.f15575d = val$requestParam;
        }

        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            if (!this.f15572a.get()) {
                C5377c.this.m16682w(this.f15574c);
            }
        }

        public void onEvent(@NonNull EventSource eventSource, @Nullable String id, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id, type, data);
            if (this.f15572a.get()) {
                return;
            }
            AiAgentAnalysisData aiAgentAnalysisData = (AiAgentAnalysisData) C7905a.m26113a(data, AiAgentAnalysisData.class);
            if (aiAgentAnalysisData.no_answer) {
                C5377c.this.m16690v(this.f15573b, this.f15574c, this.f15575d, this.f15572a);
                return;
            }
            if (aiAgentAnalysisData.stop) {
                C5377c.this.m16686q(this.f15573b, this.f15574c, this.f15575d, aiAgentAnalysisData, this.f15572a);
            } else if (!MessageCenter.m16052D().m16243b(this.f15574c)) {
                C5377c.this.m16689u(this.f15573b, this.f15574c, this.f15575d, aiAgentAnalysisData);
            } else {
                C5377c.this.m16688t(this.f15574c, aiAgentAnalysisData);
            }
        }

        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t9, @Nullable Response response) {
            super.onFailure(eventSource, t9, response);
            if (!this.f15572a.get()) {
                C5377c.this.m16683x(this.f15573b, this.f15574c, this.f15575d, eventSource);
            }
        }
    }

    /* renamed from: r */
    public static boolean m16681r(C5403s param) {
        List<AiAnalysisFile> listM19915b;
        return (param == null || (listM19915b = RequestExtra.f15430h.m19915b(param.f15675h)) == null || listM19915b.isEmpty()) ? false : true;
    }

    /* renamed from: v */
    public final void m16690v(AbstractC7375d askMessage, String answerId, C5403s param, AtomicBoolean answerEnd) {
        answerEnd.set(true);
        m16691y(askMessage, answerId, param);
    }

    public C5377c() {
        super(RequesterType.analysis);
        this.f15570b = new Handler(Looper.getMainLooper());
    }

    /* renamed from: m */
    public static Request m16678m(String question, C5403s param) throws JSONException, NoSuchAlgorithmException {
        String string;
        String str = param.f15673f;
        C5162b c5162bM15741c = a5.d.e().m15741c();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("session_id", str);
            jSONObject.put("question", question);
            jSONObject.put("fid", AiAccountManager.m15657c().m15659d().getFid());
            jSONObject.put("uid", AiAccountManager.m15657c().m15659d().getUid());
            jSONObject.put("product", c5162bM15741c.m15750a());
            string = jSONObject.toString();
        } catch (Exception unused) {
            string = "";
        }
        int iRound = Math.round(new Date().getTime() / 1000.0f);
        String strM15644c = C5142m.m15644c((string + "[" + c5162bM15741c.m15751b() + "][" + iRound + "]").replace("\\/", "/"));
        if (TextUtils.isEmpty(strM15644c)) {
            strM15644c = "";
        }
        return new Request.Builder().url("https://agent.chaoxing.com/api/chat/chat_docs").addHeader("cn", strM15644c).addHeader("timestamp", iRound + "").post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string)).build();
    }

    /* renamed from: p */
    public static C5377c m16680p() {
        return f15569d;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        RealEventSource realEventSource = this.f15571c;
        if (realEventSource != null) {
            realEventSource.cancel();
        }
    }

    /* renamed from: o */
    public final void m16685o(final AbstractC7375d askMessage, final String answerId) {
        this.f15570b.post(new Runnable() { // from class: com.chaoxing.aicore.request.b
            @Override // java.lang.Runnable
            public final void run() {
                C5377c.m16671f(this.f15566a, askMessage, answerId);
            }
        });
    }

    /* renamed from: s */
    public final void m16687s(AiAgentAnalysisData data, String answerId) {
        String strSubstring = data.content;
        if (strSubstring == null) {
            strSubstring = "";
        }
        if (strSubstring.endsWith("[DONE]")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 6);
        }
        MessageCenter.m16052D().m16245d(answerId, strSubstring);
    }

    /* renamed from: u */
    public final void m16689u(AbstractC7375d askMessage, String answerId, C5403s param, AiAgentAnalysisData analysisData) {
        m16684z(askMessage, param.f15673f);
        AiData aiData = new AiData();
        aiData.setAnswerType(C5281m.f15348d);
        C7381j c7381jM16253l = MessageCenter.m16052D().m16253l(answerId, aiData);
        c7381jM16253l.m24716r0(param.f15673f);
        if (m16681r(param)) {
            MessageExtra messageExtra = new MessageExtra();
            messageExtra.setSessionStatus(1);
            messageExtra.setSessionName("文档分析");
            c7381jM16253l.m24679X(messageExtra);
        }
        if (TextUtils.isEmpty(analysisData.content)) {
            return;
        }
        MessageCenter.m16052D().m16254m(answerId, analysisData.content);
    }

    /* renamed from: y */
    public final void m16691y(AbstractC7375d askMessage, String answerId, C5403s param) {
        if (param == null || param.f15678k == null) {
            m16685o(askMessage, answerId);
        } else {
            C5383i.m16766k().mo16520e(askMessage, answerId, param.f15678k);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m16671f(C5377c c5377c, AbstractC7375d abstractC7375d, String str) {
        c5377c.getClass();
        c5377c.m16900c(abstractC7375d, str, new C5403s());
    }

    /* renamed from: n */
    public static void m16679n(String msgId, String conversationId) {
        if (!TextUtils.isEmpty(msgId)) {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.request_error);
            aiErrorMessageM16123c.m24680Y(msgId);
            aiErrorMessageM16123c.m24716r0(conversationId);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m16682w(String answerId) {
        C7381j c7381jM16246e = MessageCenter.m16052D().m16246e(answerId);
        if (c7381jM16246e != null && c7381jM16246e.m24719t() != MessageStreamState.end) {
            MessageCenter.m16052D().m16247f(answerId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m16683x(AbstractC7375d askMessage, String answerId, C5403s param, EventSource eventSource) {
        if (MessageCenter.m16052D().m16243b(answerId)) {
            MessageCenter.m16052D().m16247f(answerId);
        } else if (!m16899b(eventSource)) {
            if (m16681r(param)) {
                m16679n(answerId, param.f15673f);
            } else {
                m16691y(askMessage, answerId, param);
            }
        }
    }

    /* renamed from: z */
    public static void m16684z(AbstractC7375d askMessage, String conversationId) {
        if (TextUtils.isEmpty(askMessage.m24661A())) {
            askMessage.m24716r0(conversationId);
            MessageCenter.m16064q().m16069E(askMessage, new MessageSetting(false));
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String answerId, C5403s requestParam) {
        String strMo24613w0 = askMessage.mo24613w0();
        if (!TextUtils.isEmpty(strMo24613w0) && requestParam != null && !TextUtils.isEmpty(requestParam.f15673f)) {
            RealEventSource realEventSource = new RealEventSource(m16678m(strMo24613w0, requestParam), new a(new AtomicBoolean(false), askMessage, answerId, requestParam));
            this.f15571c = realEventSource;
            realEventSource.connect(C6238e.m20735c());
        }
    }

    /* renamed from: q */
    public final void m16686q(AbstractC7375d askMessage, String answerId, C5403s param, AiAgentAnalysisData analysisData, AtomicBoolean answerEnd) {
        if (MessageCenter.m16052D().m16243b(answerId)) {
            m16687s(analysisData, answerId);
        } else {
            m16690v(askMessage, answerId, param, answerEnd);
        }
    }

    /* renamed from: t */
    public final void m16688t(String answerId, AiAgentAnalysisData analysisData) {
        MessageCenter.m16052D().m16254m(answerId, analysisData.content);
    }
}
