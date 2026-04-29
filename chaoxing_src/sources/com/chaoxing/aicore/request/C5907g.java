package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiSearchTextData;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONException;
import org.json.JSONObject;
import p1145z4.C41869a;
import p761m6.C37667e;
import p909r4.C39425a;
import p978u5.AbstractC40445d;
import p978u5.C40446e;
import p978u5.C40451j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5907g extends AbstractC5930t {

    /* renamed from: c */
    public static final long f17328c = 400;

    /* renamed from: d */
    public static final C5907g f17329d = new C5907g();

    /* renamed from: b */
    public RealEventSource f17330b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.g$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ String f17331a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40445d f17332b;

        /* renamed from: c */
        public final /* synthetic */ AtomicReference f17333c;

        public a(final String val$waitMsgId, final AbstractC40445d val$askMessage, final AtomicReference val$contentRef) {
            this.f17331a = val$waitMsgId;
            this.f17332b = val$askMessage;
            this.f17333c = val$contentRef;
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onEvent(@NonNull EventSource eventSource, @Nullable String id2, @Nullable String type, @NonNull String data) {
            AiSearchTextData.Output output;
            super.onEvent(eventSource, id2, type, data);
            if (TextUtils.equals(id2, "1")) {
                C5907g.m20009m(this.f17331a, 1, 0L);
            } else if (TextUtils.equals(id2, "2")) {
                C5907g.m20009m(this.f17331a, 2, 400L);
            }
            AiSearchTextData aiSearchTextData = (AiSearchTextData) C41869a.m169301a(data, AiSearchTextData.class);
            if (aiSearchTextData == null || (output = aiSearchTextData.output) == null) {
                return;
            }
            AiSearchTextData.SearchInfo searchInfo = output.search_info;
            List<AiSearchTextData.Choice> list = output.choices;
            if (list == null || list.isEmpty()) {
                return;
            }
            AiSearchTextData.Choice choice = list.get(0);
            if (TextUtils.equals(choice.finish_reason, "stop")) {
                C5907g.this.m20017r(this.f17332b, this.f17331a, searchInfo);
            } else if (TextUtils.equals(id2, "1")) {
                C5907g.this.m20018s(this.f17331a, aiSearchTextData.request_id, this.f17333c, searchInfo);
            } else {
                C5907g.this.m20016q(this.f17331a, this.f17333c, choice, searchInfo, TextUtils.equals(id2, "2") ? 400L : 0L);
            }
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            C5907g.this.m20013t(this.f17331a);
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t11, @Nullable Response response) {
            super.onFailure(eventSource, t11, response);
            C5907g.this.m20014u(this.f17331a, eventSource);
        }
    }

    /* renamed from: w */
    public static void m20015w(AbstractC40445d askMessage, String answerId, C5929s param) {
        m20009m(answerId, 0, 0L);
        m20011o().mo4551e(askMessage, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        mo19779a(Boolean.FALSE);
        String strMo164391w0 = askMessage.mo164391w0();
        if (TextUtils.isEmpty(strMo164391w0)) {
            return;
        }
        RealEventSource realEventSource = new RealEventSource(new Request.Builder().url((requestParam == null || TextUtils.isEmpty(requestParam.f17395a)) ? "https://agent.chaoxing.com/ali-text-search/sse/events" : requestParam.f17395a).addHeader("Content-Type", "application/json").post(RequestBody.create(MediaType.parse("application/json"), m20010n(strMo164391w0))).build(), new a(waitMsgId, askMessage, new AtomicReference("")));
        this.f17330b = realEventSource;
        realEventSource.connect(C37667e.m154746c());
    }

    public C5907g() {
        super(RequesterType.searchText);
    }

    /* renamed from: l */
    public static String m20008l(String query, long time, String v11) {
        return C39425a.m160238b(query + "~1Ll09l[di%ds]s2F@#B4$M%A" + time + v11);
    }

    /* renamed from: n */
    public static String m20010n(String question) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("text", question);
            jSONObject.put("time", jCurrentTimeMillis);
            jSONObject.put("v", "1");
            jSONObject.put("sign", m20008l(question, jCurrentTimeMillis, "1"));
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* renamed from: o */
    public static C5907g m20011o() {
        return f17329d;
    }

    /* renamed from: s */
    public final void m20018s(String answerId, String requestId, AtomicReference<String> contentRef, AiSearchTextData.SearchInfo searchInfo) {
        AiData aiData = new AiData();
        aiData.setAnswerType(C5807m.f17075d);
        C40451j c40451jM19513l = MessageCenter.m19312D().m19513l(answerId, aiData);
        c40451jM19513l.m164496s0(requestId);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setMsgTag(MessageExtra.Tag.real_time_search);
        c40451jM19513l.m164457X(messageExtra);
        m20019v(c40451jM19513l, searchInfo);
        String str = contentRef.get();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MessageCenter.m19312D().m19514m(answerId, str);
    }

    /* renamed from: v */
    public final void m20019v(C40451j message, AiSearchTextData.SearchInfo searchInfo) {
        List<AiSearchTextResult> list;
        if (message == null || searchInfo == null || (list = searchInfo.search_results) == null || list.isEmpty()) {
            return;
        }
        message.m164531w0().setRealtimeSources(searchInfo.search_results);
    }

    /* renamed from: m */
    public static void m20009m(String answerId, int step, long delay) {
        AiAssistMessage aiAssistMessageM19411A0 = AiAssistMessage.m19411A0(answerId);
        aiAssistMessageM19411A0.m19431Q0(AiAnswerWaitMessage.WaitMode.search);
        aiAssistMessageM19411A0.m19432R0(step);
        MessageCenter.m19324q().m19339w(aiAssistMessageM19411A0, new MessageSetting(delay));
    }

    /* renamed from: p */
    public static void m20012p(String answerId, AiErrorMessage.ErrorType errorType) {
        if (!TextUtils.isEmpty(answerId)) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(errorType);
            aiErrorMessageM19383c.m164458Y(answerId);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m20013t(String answerId) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null && c40451jM19506e.m164497t() != MessageStreamState.end) {
            MessageCenter.m19312D().m19507f(answerId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m20014u(String answerId, @NonNull EventSource eventSource) {
        AiErrorMessage.ErrorType errorType;
        if (MessageCenter.m19312D().m19503b(answerId)) {
            MessageCenter.m19312D().m19507f(answerId);
            return;
        }
        if (m20158b(eventSource)) {
            errorType = AiErrorMessage.ErrorType.force_stop;
        } else {
            errorType = AiErrorMessage.ErrorType.request_error;
        }
        m20012p(answerId, errorType);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        MessageCenter.m19312D().m19508g();
        RealEventSource realEventSource = this.f17330b;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f17330b = null;
        }
    }

    /* renamed from: q */
    public final void m20016q(String answerId, AtomicReference<String> contentRef, @NonNull AiSearchTextData.Choice choice, AiSearchTextData.SearchInfo searchInfo, long delay) {
        String strSubstring;
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null) {
            m20019v(c40451jM19506e, searchInfo);
            AiSearchTextData.Message message = choice.message;
            if (message != null && (strSubstring = message.content) != null) {
                String str = contentRef.get();
                contentRef.set(strSubstring);
                if (!TextUtils.isEmpty(str) && strSubstring.startsWith(str)) {
                    strSubstring = strSubstring.substring(str.length());
                }
                MessageCenter.m19312D().m19516o(answerId, strSubstring, false, new MessageSetting(delay));
            }
        }
    }

    /* renamed from: r */
    public final void m20017r(AbstractC40445d askMessage, String answerId, AiSearchTextData.SearchInfo searchInfo) {
        C40451j c40451jM19504c = MessageCenter.m19312D().m19504c(answerId);
        m20019v(c40451jM19504c, searchInfo);
        C40446e c40446eM19398r = C5807m.m19398r(String.format("Q：%s A：%s", askMessage.mo164391w0(), c40451jM19504c.m164531w0().getAnswer()));
        C5929s c5929s = new C5929s();
        c5929s.f17397c = AiCoze.relation_question.config();
        C5909i.m20025k().mo4551e(c40446eM19398r, answerId, c5929s);
    }
}
