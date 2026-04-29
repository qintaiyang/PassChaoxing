package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiSearchTextData;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.C5281m;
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
import p278m6.C6238e;
import p331r4.C6757a;
import p363u5.AbstractC7375d;
import p363u5.C7376e;
import p363u5.C7381j;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5381g extends AbstractC5404t {

    /* renamed from: c */
    public static final long f15601c = 400;

    /* renamed from: d */
    public static final C5381g f15602d = new C5381g();

    /* renamed from: b */
    public RealEventSource f15603b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.g$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ String f15604a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7375d f15605b;

        /* renamed from: c */
        public final /* synthetic */ AtomicReference f15606c;

        public a(final String val$waitMsgId, final AbstractC7375d val$askMessage, final AtomicReference val$contentRef) {
            this.f15604a = val$waitMsgId;
            this.f15605b = val$askMessage;
            this.f15606c = val$contentRef;
        }

        public void onEvent(@NonNull EventSource eventSource, @Nullable String id, @Nullable String type, @NonNull String data) {
            AiSearchTextData.Output output;
            super.onEvent(eventSource, id, type, data);
            if (TextUtils.equals(id, "1")) {
                C5381g.m16750m(this.f15604a, 1, 0L);
            } else if (TextUtils.equals(id, "2")) {
                C5381g.m16750m(this.f15604a, 2, 400L);
            }
            AiSearchTextData aiSearchTextData = (AiSearchTextData) C7905a.m26113a(data, AiSearchTextData.class);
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
                C5381g.this.m16758r(this.f15605b, this.f15604a, searchInfo);
            } else if (TextUtils.equals(id, "1")) {
                C5381g.this.m16759s(this.f15604a, aiSearchTextData.request_id, this.f15606c, searchInfo);
            } else {
                C5381g.this.m16757q(this.f15604a, this.f15606c, choice, searchInfo, TextUtils.equals(id, "2") ? 400L : 0L);
            }
        }

        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            C5381g.this.m16754t(this.f15604a);
        }

        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t9, @Nullable Response response) {
            super.onFailure(eventSource, t9, response);
            C5381g.this.m16755u(this.f15604a, eventSource);
        }
    }

    /* renamed from: w */
    public static void m16756w(AbstractC7375d askMessage, String answerId, C5403s param) {
        m16750m(answerId, 0, 0L);
        m16752o().mo16520e(askMessage, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        mo16519a(Boolean.FALSE);
        String strMo24613w0 = askMessage.mo24613w0();
        if (TextUtils.isEmpty(strMo24613w0)) {
            return;
        }
        RealEventSource realEventSource = new RealEventSource(new Request.Builder().url((requestParam == null || TextUtils.isEmpty(requestParam.f15668a)) ? "https://agent.chaoxing.com/ali-text-search/sse/events" : requestParam.f15668a).addHeader("Content-Type", "application/json").post(RequestBody.create(MediaType.parse("application/json"), m16751n(strMo24613w0))).build(), new a(waitMsgId, askMessage, new AtomicReference("")));
        this.f15603b = realEventSource;
        realEventSource.connect(C6238e.m20735c());
    }

    public C5381g() {
        super(RequesterType.searchText);
    }

    /* renamed from: l */
    public static String m16749l(String query, long time, String v9) {
        return C6757a.m22190b(query + "~1Ll09l[di%ds]s2F@#B4$M%A" + time + v9);
    }

    /* renamed from: n */
    public static String m16751n(String question) throws JSONException {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CozeBaseRequester.f15481s, question);
            jSONObject.put("time", jCurrentTimeMillis);
            jSONObject.put(DispatchConstants.VERSION, "1");
            jSONObject.put(DispatchConstants.SIGN, m16749l(question, jCurrentTimeMillis, "1"));
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* renamed from: o */
    public static C5381g m16752o() {
        return f15602d;
    }

    /* renamed from: s */
    public final void m16759s(String answerId, String requestId, AtomicReference<String> contentRef, AiSearchTextData.SearchInfo searchInfo) {
        AiData aiData = new AiData();
        aiData.setAnswerType(C5281m.f15348d);
        C7381j c7381jM16253l = MessageCenter.m16052D().m16253l(answerId, aiData);
        c7381jM16253l.m24718s0(requestId);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setMsgTag(MessageExtra.Tag.real_time_search);
        c7381jM16253l.m24679X(messageExtra);
        m16760v(c7381jM16253l, searchInfo);
        String str = contentRef.get();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MessageCenter.m16052D().m16254m(answerId, str);
    }

    /* renamed from: v */
    public final void m16760v(C7381j message, AiSearchTextData.SearchInfo searchInfo) {
        List<AiSearchTextResult> list;
        if (message == null || searchInfo == null || (list = searchInfo.search_results) == null || list.isEmpty()) {
            return;
        }
        message.m24753w0().setRealtimeSources(searchInfo.search_results);
    }

    /* renamed from: m */
    public static void m16750m(String answerId, int step, long delay) {
        AiAssistMessage aiAssistMessageM16151A0 = AiAssistMessage.m16151A0(answerId);
        aiAssistMessageM16151A0.m16171Q0(AiAnswerWaitMessage.WaitMode.search);
        aiAssistMessageM16151A0.m16172R0(step);
        MessageCenter.m16064q().m16079w(aiAssistMessageM16151A0, new MessageSetting(delay));
    }

    /* renamed from: p */
    public static void m16753p(String answerId, AiErrorMessage.ErrorType errorType) {
        if (!TextUtils.isEmpty(answerId)) {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(errorType);
            aiErrorMessageM16123c.m24680Y(answerId);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m16754t(String answerId) {
        C7381j c7381jM16246e = MessageCenter.m16052D().m16246e(answerId);
        if (c7381jM16246e != null && c7381jM16246e.m24719t() != MessageStreamState.end) {
            MessageCenter.m16052D().m16247f(answerId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m16755u(String answerId, @NonNull EventSource eventSource) {
        AiErrorMessage.ErrorType errorType;
        if (MessageCenter.m16052D().m16243b(answerId)) {
            MessageCenter.m16052D().m16247f(answerId);
            return;
        }
        if (m16899b(eventSource)) {
            errorType = AiErrorMessage.ErrorType.force_stop;
        } else {
            errorType = AiErrorMessage.ErrorType.request_error;
        }
        m16753p(answerId, errorType);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        MessageCenter.m16052D().m16248g();
        RealEventSource realEventSource = this.f15603b;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f15603b = null;
        }
    }

    /* renamed from: q */
    public final void m16757q(String answerId, AtomicReference<String> contentRef, @NonNull AiSearchTextData.Choice choice, AiSearchTextData.SearchInfo searchInfo, long delay) {
        String strSubstring;
        C7381j c7381jM16246e = MessageCenter.m16052D().m16246e(answerId);
        if (c7381jM16246e != null) {
            m16760v(c7381jM16246e, searchInfo);
            AiSearchTextData.Message message = choice.message;
            if (message != null && (strSubstring = message.content) != null) {
                String str = contentRef.get();
                contentRef.set(strSubstring);
                if (!TextUtils.isEmpty(str) && strSubstring.startsWith(str)) {
                    strSubstring = strSubstring.substring(str.length());
                }
                MessageCenter.m16052D().m16256o(answerId, strSubstring, false, new MessageSetting(delay));
            }
        }
    }

    /* renamed from: r */
    public final void m16758r(AbstractC7375d askMessage, String answerId, AiSearchTextData.SearchInfo searchInfo) {
        C7381j c7381jM16244c = MessageCenter.m16052D().m16244c(answerId);
        m16760v(c7381jM16244c, searchInfo);
        C7376e c7376eM16138r = C5281m.m16138r(String.format("Q：%s A：%s", askMessage.mo24613w0(), c7381jM16244c.m24753w0().getAnswer()));
        C5403s c5403s = new C5403s();
        c5403s.f15670c = AiCoze.relation_question.config();
        C5383i.m16766k().mo16520e(c7376eM16138r, answerId, c5403s);
    }
}
