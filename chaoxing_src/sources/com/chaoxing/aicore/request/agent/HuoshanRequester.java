package com.chaoxing.aicore.request.agent;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.AbstractC5930t;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.CozeBaseRequester;
import com.chaoxing.aicore.request.RequesterType;
import com.chaoxing.aicore.request.agent.bean.HuoshanData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.C8560b;
import java.net.URLEncoder;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1145z4.C41869a;
import p760m5.C37656a;
import p761m6.C37667e;
import p909r4.C39425a;
import p921rh.C39569b;
import p978u5.AbstractC40445d;
import p978u5.C40451j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HuoshanRequester extends AbstractC5930t {

    /* renamed from: c */
    public static final String f17240c = "HuoshanRequester";

    /* renamed from: d */
    public static final HuoshanRequester f17241d = new HuoshanRequester();

    /* renamed from: b */
    public RealEventSource f17242b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.HuoshanRequester$a */
    public class C5881a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ String f17243a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40445d f17244b;

        /* renamed from: c */
        public final /* synthetic */ AtomicReference f17245c;

        /* renamed from: d */
        public final /* synthetic */ C5929s f17246d;

        public C5881a(final String val$answerId, final AbstractC40445d val$askMessage, final AtomicReference val$stateRef, final C5929s val$requestParam) {
            this.f17243a = val$answerId;
            this.f17244b = val$askMessage;
            this.f17245c = val$stateRef;
            this.f17246d = val$requestParam;
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            HuoshanRequester.this.m19800B(this.f17243a);
            C6335d.m22919d().m23008u().mo22905d(HuoshanRequester.f17240c, "onClosed:" + this.f17243a);
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onEvent(@NonNull EventSource eventSource, @Nullable String id2, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id2, type, data);
            C6335d.m22919d().m23008u().mo22905d(HuoshanRequester.f17240c, "onEvent:" + this.f17243a + "::" + data);
            if (TextUtils.equals(id2, "000")) {
                HuoshanRequester.m19815s(this.f17244b, this.f17243a, null, AiErrorMessage.ErrorType.request_error);
                return;
            }
            Object obj = this.f17245c.get();
            State state = State.over;
            if (obj != state) {
                Object obj2 = this.f17245c.get();
                State state2 = State.error;
                if (obj2 == state2) {
                    HuoshanRequester.m19815s(this.f17244b, this.f17243a, data, AiErrorMessage.ErrorType.request_error);
                    this.f17245c.set(state);
                    return;
                }
                State stateM19816t = HuoshanRequester.m19816t(data);
                if (stateM19816t != null) {
                    this.f17245c.set(stateM19816t);
                }
                if (stateM19816t == state2) {
                    return;
                }
                if (stateM19816t == State.created) {
                    HuoshanRequester.this.m19819A(this.f17243a, this.f17246d);
                } else if (stateM19816t == State.done) {
                    HuoshanRequester.this.m19818z(this.f17244b, this.f17243a, this.f17246d);
                    this.f17245c.set(state);
                } else {
                    HuoshanRequester.this.m19822F(data, this.f17243a, this.f17246d, this.f17245c);
                }
            }
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t11, @Nullable Response response) {
            super.onFailure(eventSource, t11, response);
            HuoshanRequester.this.m19801C(this.f17244b, this.f17243a, eventSource);
            if (response != null) {
                C6335d.m22919d().m23008u().mo22905d(HuoshanRequester.f17240c, "onFailure:" + this.f17243a + "::" + response);
            }
            if (t11 != null) {
                C6335d.m22919d().m23008u().mo22905d(HuoshanRequester.f17240c, "Throwable:" + this.f17243a + "::" + t11.getMessage());
            }
        }
    }

    /* renamed from: p */
    public static JSONObject m19812p(List<AiAnalysisFile> fileList) throws JSONException {
        if (fileList == null || fileList.isEmpty()) {
            return null;
        }
        AiAnalysisFile aiAnalysisFile = fileList.get(0);
        if (aiAnalysisFile.m18931e() != AnalysisFileType.image) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", aiAnalysisFile.m18930d().getUrl());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(C39569b.a.f143593f, jSONObject);
        jSONObject2.put("type", C39569b.a.f143593f);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("role", "user");
        jSONObject3.put("content", jSONObject2);
        return jSONObject3;
    }

    /* renamed from: t */
    public static State m19816t(String data) {
        if (data == null) {
            return null;
        }
        switch (data) {
        }
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        non,
        created,
        chain,
        answer,
        done,
        error,
        over;

        public boolean isAtLeast(State state) {
            if (compareTo(state) >= 0) {
                return true;
            }
            return false;
        }
    }

    public HuoshanRequester() {
        super(RequesterType.agent_huoshan);
    }

    /* renamed from: n */
    private static String m19810n(String content, long time, String v11) {
        return C39425a.m160238b(content + "~1Ll09l[di%ds]s2F@#B4$M%A" + time + v11);
    }

    /* renamed from: o */
    public static HuoshanData m19811o(String data) {
        try {
            return (HuoshanData) C41869a.m169301a(data, HuoshanData.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: q */
    public static Request m19813q(AbstractC40445d askMessage, C5929s param) {
        String string;
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(m19814r(askMessage));
            JSONObject jSONObjectM19812p = m19812p(RequestExtra.f17157h.m134994b(param.f17402h));
            if (jSONObjectM19812p != null) {
                jSONArray.put(jSONObjectM19812p);
            }
            String strEncode = URLEncoder.encode(jSONArray.toString());
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("text", strEncode);
            jSONObject.put("time", jCurrentTimeMillis);
            jSONObject.put("v", "1");
            jSONObject.put("sign", m19810n(strEncode, jCurrentTimeMillis, "1"));
            string = jSONObject.toString();
        } catch (Exception unused) {
            string = "";
        }
        return new Request.Builder().url("https://agent.chaoxing.com/ali-text-search/deepseek-bot/sse/vl").addHeader("Content-Type", "application/json").post(RequestBody.create(MediaType.parse("application/json"), string)).build();
    }

    /* renamed from: r */
    public static JSONObject m19814r(AbstractC40445d askMessage) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("text", askMessage.mo164391w0());
        jSONObject.put("type", "text");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("role", "user");
        jSONObject2.put("content", jSONObject);
        return jSONObject2;
    }

    /* renamed from: u */
    public static HuoshanRequester m19817u() {
        return f17241d;
    }

    /* renamed from: A */
    public final void m19819A(String answerId, C5929s param) {
        AiData aiData = new AiData();
        aiData.setAnswerType(C5807m.f17075d);
        MessageCenter.m19312D().m19513l(answerId, aiData).m164494r0(C37656a.m154718b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void m19800B(String answerId) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null && c40451jM19506e.m164497t() != MessageStreamState.end) {
            MessageCenter.m19312D().m19507f(answerId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public void m19801C(AbstractC40445d askMessage, String answerId, EventSource eventSource) {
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
        m19815s(askMessage, answerId, null, errorType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public static void m19815s(AbstractC40445d askMessage, String answerId, String content, AiErrorMessage.ErrorType errorType) {
        if (!TextUtils.isEmpty(answerId)) {
            askMessage.m164455V(-1);
            MessageCenter.m19324q().m19329E(askMessage, new MessageSetting(false));
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(errorType);
            aiErrorMessageM19383c.m164458Y(answerId);
            aiErrorMessageM19383c.m19438z0(content);
            aiErrorMessageM19383c.m164455V(-1);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public void m19818z(AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        MessageCenter.m19312D().m19504c(answerId);
    }

    /* renamed from: D */
    public final void m19820D(String answerId, C5929s param, HuoshanData data) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null) {
            c40451jM19506e.m164496s0(data.getChat_id());
            if (c40451jM19506e.m164430x0() > 0) {
                c40451jM19506e.m164531w0().setThoughtChainTime(System.currentTimeMillis() - c40451jM19506e.m164430x0());
            }
        }
        MessageCenter.m19312D().m19516o(answerId, data.getContent(), false, new MessageSetting());
    }

    /* renamed from: E */
    public final void m19821E(String answerId, C5929s param, HuoshanData data) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null) {
            c40451jM19506e.m164496s0(data.getChat_id());
            c40451jM19506e.m164426B0(true);
        }
        MessageCenter.m19312D().m19516o(answerId, data.getContent(), true, new MessageSetting());
    }

    /* renamed from: F */
    public final void m19822F(@NonNull String data, String answerId, C5929s requestParam, AtomicReference<State> stateRef) {
        HuoshanData huoshanDataM19811o = m19811o(data);
        if (huoshanDataM19811o != null) {
            if (TextUtils.equals(huoshanDataM19811o.getType(), C8560b.f28065B)) {
                m19824w(answerId, requestParam, huoshanDataM19811o, stateRef);
            } else if (TextUtils.equals(huoshanDataM19811o.getType(), CozeBaseRequester.f17206q)) {
                m19823v(answerId, requestParam, huoshanDataM19811o, stateRef);
            }
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        MessageCenter.m19312D().m19508g();
        RealEventSource realEventSource = this.f17242b;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f17242b = null;
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        Request requestM19813q = m19813q(askMessage, requestParam);
        AtomicReference atomicReference = new AtomicReference(State.non);
        C6335d.m22919d().m23008u().mo22905d(f17240c, "request:" + askMessage.mo164391w0() + "---" + answerId);
        RealEventSource realEventSource = new RealEventSource(requestM19813q, new C5881a(answerId, askMessage, atomicReference, requestParam));
        this.f17242b = realEventSource;
        realEventSource.connect(C37667e.m154746c());
    }

    /* renamed from: v */
    public final void m19823v(String answerId, C5929s param, @NonNull HuoshanData data, AtomicReference<State> stateRef) {
        State state = stateRef.get();
        State state2 = State.answer;
        if (state.isAtLeast(state2)) {
            m19825x(answerId, param, data);
        } else {
            stateRef.set(state2);
            m19820D(answerId, param, data);
        }
    }

    /* renamed from: w */
    public final void m19824w(String answerId, C5929s param, @NonNull HuoshanData data, AtomicReference<State> stateRef) {
        State state = stateRef.get();
        State state2 = State.chain;
        if (state.isAtLeast(state2)) {
            m19826y(answerId, param, data);
        } else {
            stateRef.set(state2);
            m19821E(answerId, param, data);
        }
    }

    /* renamed from: x */
    public final void m19825x(String answerId, C5929s param, HuoshanData data) {
        MessageCenter.m19312D().m19515n(answerId, data.getContent(), false);
    }

    /* renamed from: y */
    public final void m19826y(String answerId, C5929s param, HuoshanData data) {
        MessageCenter.m19312D().m19515n(answerId, data.getContent(), true);
    }
}
