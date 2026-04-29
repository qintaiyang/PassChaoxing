package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import ax.C2815a;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.data.DeepSeekData;
import com.chaoxing.aicore.data.DeepSeekRef;
import com.chaoxing.aicore.persistent.message.AiAgent;
import com.chaoxing.aicore.persistent.message.C5805k;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.C8560b;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.json.JSONArray;
import org.json.JSONObject;
import p006a5.C0092b;
import p1145z4.C41869a;
import p760m5.C37656a;
import p761m6.C37667e;
import p776n4.C37868a;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;
import p909r4.C39425a;
import p942s5.C40005o;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40446e;
import p978u5.C40451j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DeepSeekRequester extends AbstractC5930t {

    /* renamed from: d */
    public static final String f17214d = "DeepSeekRequester";

    /* renamed from: e */
    public static final long f17215e = 100;

    /* renamed from: f */
    public static final long f17216f = 200;

    /* renamed from: g */
    public static final long f17217g = 7200000;

    /* renamed from: h */
    public static final DeepSeekRequester f17218h = new DeepSeekRequester();

    /* renamed from: b */
    public InterfaceC37869b<String> f17219b;

    /* renamed from: c */
    public RealEventSource f17220c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.DeepSeekRequester$a */
    public class C5877a implements InterfaceC37871d<String> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC40445d f17221a;

        /* renamed from: b */
        public final /* synthetic */ String f17222b;

        /* renamed from: c */
        public final /* synthetic */ C5929s f17223c;

        public C5877a(final AbstractC40445d val$askMessage, final String val$answerId, final C5929s val$requestParam) {
            this.f17221a = val$askMessage;
            this.f17222b = val$answerId;
            this.f17223c = val$requestParam;
        }

        @Override // p776n4.InterfaceC37871d
        public void onCancel() {
            DeepSeekRequester.this.m20160d(this.f17222b);
        }

        @Override // p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<String> data) {
            String data2;
            if (data.getData() == null) {
                data2 = "";
            } else {
                data2 = data.getData();
            }
            DeepSeekRequester.this.m19776M(data2, this.f17221a, this.f17222b, this.f17223c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.DeepSeekRequester$b */
    public class C5878b extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ String f17225a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40445d f17226b;

        /* renamed from: c */
        public final /* synthetic */ AtomicReference f17227c;

        /* renamed from: d */
        public final /* synthetic */ C5929s f17228d;

        /* renamed from: e */
        public final /* synthetic */ AtomicBoolean f17229e;

        public C5878b(final String val$answerId, final AbstractC40445d val$askMessage, final AtomicReference val$stateRef, final C5929s val$requestParam, final AtomicBoolean val$isRefComplete) {
            this.f17225a = val$answerId;
            this.f17226b = val$askMessage;
            this.f17227c = val$stateRef;
            this.f17228d = val$requestParam;
            this.f17229e = val$isRefComplete;
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            DeepSeekRequester.this.m19746H(this.f17225a);
            C6335d.m22919d().m23008u().mo22905d(DeepSeekRequester.f17214d, "onClosed:" + this.f17225a);
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onEvent(@NonNull EventSource eventSource, @Nullable String id2, @Nullable String type, @NonNull String data) {
            super.onEvent(eventSource, id2, type, data);
            C6335d.m22919d().m23008u().mo22905d(DeepSeekRequester.f17214d, "onEvent:" + this.f17225a + "::" + data);
            if (TextUtils.equals(id2, "000")) {
                DeepSeekRequester.m19763u(this.f17226b, this.f17225a, null, AiErrorMessage.ErrorType.request_error);
                return;
            }
            Object obj = this.f17227c.get();
            State state = State.over;
            if (obj != state) {
                Object obj2 = this.f17227c.get();
                State state2 = State.error;
                if (obj2 == state2) {
                    DeepSeekRequester.m19763u(this.f17226b, this.f17225a, data, AiErrorMessage.ErrorType.request_error);
                    this.f17227c.set(state);
                    return;
                }
                State stateM19764v = DeepSeekRequester.m19764v(data);
                if (stateM19764v != null) {
                    this.f17227c.set(stateM19764v);
                }
                if (stateM19764v == State.created) {
                    DeepSeekRequester.this.m19770F(this.f17226b, this.f17225a, this.f17228d);
                    return;
                }
                if (stateM19764v == State.done) {
                    DeepSeekRequester.this.m19769E(this.f17226b, this.f17225a, this.f17228d);
                    this.f17227c.set(state);
                } else if (stateM19764v != state2) {
                    DeepSeekRequester.this.m19775L(data, this.f17225a, this.f17228d, this.f17227c, this.f17229e);
                }
            }
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t11, @Nullable Response response) {
            super.onFailure(eventSource, t11, response);
            DeepSeekRequester.this.m19772I(this.f17226b, this.f17225a, eventSource);
            if (response != null) {
                C6335d.m22919d().m23008u().mo22905d(DeepSeekRequester.f17214d, "onFailure:" + this.f17225a + "::" + response);
            }
            if (t11 != null) {
                C6335d.m22919d().m23008u().mo22905d(DeepSeekRequester.f17214d, "Throwable:" + this.f17225a + "::" + t11.getMessage());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.DeepSeekRequester$c */
    public class C5879c extends C2815a<List<DeepSeekRef>> {
        public C5879c() {
        }
    }

    /* renamed from: v */
    public static State m19764v(String data) {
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

    public DeepSeekRequester() {
        super(RequesterType.deepseek);
    }

    /* renamed from: A */
    public static boolean m19744A(C5929s param) {
        return RequestExtra.f17151b.m134994b(param.f17402h) == RequestExtra.DSMode.R1;
    }

    /* renamed from: B */
    public static boolean m19745B(C5929s param) {
        return RequestExtra.f17151b.m134994b(param.f17402h) == RequestExtra.DSMode.V3;
    }

    /* renamed from: p */
    private static String m19758p(String content, long time, String v11) {
        return C39425a.m160238b(content + "~1Ll09l[di%ds]s2F@#B4$M%A" + time + v11);
    }

    /* renamed from: r */
    public static DeepSeekData m19760r(String data) {
        try {
            return (DeepSeekData) C41869a.m169301a(data, DeepSeekData.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @WorkerThread
    /* renamed from: t */
    public static String m19762t(AbstractC40445d askMessage, C5929s param, int count) throws Exception {
        JSONArray jSONArray = new JSONArray();
        List<AbstractC40454m> listM162620D = C40005o.m162620D(C0092b.m378f().m385g(), C37656a.m154718b(), System.currentTimeMillis() - 7200000, param.f17404j.name(), count);
        listM162620D.remove(askMessage);
        int size = listM162620D.size();
        while (true) {
            size--;
            if (size < 0) {
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("role", "user");
                jSONObject.put("content", askMessage.mo164391w0());
                jSONArray2.put(jSONObject);
                String strEncode = URLEncoder.encode(jSONArray2.toString());
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("text", strEncode);
                jSONObject2.put("history", jSONArray);
                jSONObject2.put("time", jCurrentTimeMillis);
                jSONObject2.put("v", "1");
                jSONObject2.put("sign", m19758p(strEncode, jCurrentTimeMillis, "1"));
                return jSONObject2.toString();
            }
            AbstractC40454m abstractC40454m = listM162620D.get(size);
            if (abstractC40454m instanceof C40446e) {
                String strMo164391w0 = ((C40446e) abstractC40454m).mo164391w0();
                if (!TextUtils.isEmpty(strMo164391w0)) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("role", "user");
                    jSONObject3.put("content", strMo164391w0);
                    jSONArray.put(jSONObject3);
                }
            } else {
                String strM19372a = C5805k.m19372a(abstractC40454m);
                if (!TextUtils.isEmpty(strM19372a)) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("role", "assistant");
                    jSONObject4.put("content", strM19372a);
                    jSONArray.put(jSONObject4);
                }
            }
        }
    }

    /* renamed from: w */
    public static DeepSeekRequester m19765w() {
        return f17218h;
    }

    /* renamed from: z */
    public static boolean m19766z(C5929s param) {
        return RequestExtra.f17152c.m134994b(param.f17402h) == Boolean.TRUE;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        InterfaceC37869b<String> interfaceC37869b = this.f17219b;
        if (interfaceC37869b != null) {
            interfaceC37869b.cancel();
            this.f17219b = null;
        }
        MessageCenter.m19312D().m19508g();
        RealEventSource realEventSource = this.f17220c;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f17220c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public void m19746H(String answerId) {
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null && c40451jM19506e.m164497t() != MessageStreamState.end) {
            MessageCenter.m19312D().m19507f(answerId);
        }
    }

    /* renamed from: P */
    public static void m19747P(AbstractC40445d askMessage) {
        askMessage.m164494r0(C37656a.m154718b());
        MessageCenter.m19324q().m19329E(askMessage, new MessageSetting(false));
    }

    /* renamed from: q */
    private static void m19759q(String answerId, int step, long delay) {
        AiAssistMessage aiAssistMessageM19411A0 = AiAssistMessage.m19411A0(answerId);
        aiAssistMessageM19411A0.m19431Q0(AiAnswerWaitMessage.WaitMode.search);
        aiAssistMessageM19411A0.m19432R0(step);
        MessageCenter.m19324q().m19339w(aiAssistMessageM19411A0, new MessageSetting(delay));
    }

    /* renamed from: s */
    private static Request m19761s(String json, C5929s param) {
        String str;
        if (m19744A(param)) {
            if (m19766z(param)) {
                str = "1";
            } else {
                str = "2";
            }
        } else if (m19766z(param)) {
            str = "3";
        } else {
            str = "4";
        }
        return new Request.Builder().url("https://agent.chaoxing.com/ali-text-search/all-model/sse/model/" + str).addHeader("Content-Type", "application/json").post(RequestBody.create(MediaType.parse("application/json"), json)).build();
    }

    /* renamed from: u */
    public static void m19763u(AbstractC40445d askMessage, String answerId, String content, AiErrorMessage.ErrorType errorType) {
        if (!TextUtils.isEmpty(answerId)) {
            askMessage.m164455V(-1);
            MessageCenter.m19324q().m19329E(askMessage, new MessageSetting(false));
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(errorType);
            aiErrorMessageM19383c.m164458Y(answerId);
            aiErrorMessageM19383c.m19438z0(content);
            aiErrorMessageM19383c.m164455V(-1);
            aiErrorMessageM19383c.m164448N(AiAgent.deepseek);
            aiErrorMessageM19383c.m164452R(askMessage.m164478j());
            aiErrorMessageM19383c.m164451Q(askMessage.mo164391w0());
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    /* renamed from: C */
    public final void m19767C(String answerId, C5929s param, DeepSeekData data) {
        MessageCenter.m19312D().m19515n(answerId, data.getContent(), false);
    }

    /* renamed from: D */
    public final void m19768D(String answerId, C5929s param, DeepSeekData data) {
        MessageCenter.m19312D().m19515n(answerId, data.getContent(), true);
    }

    /* renamed from: E */
    public final void m19769E(AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        if (m19766z(requestParam)) {
            m19777N(askMessage, answerId, requestParam);
        }
        MessageCenter.m19312D().m19504c(answerId);
    }

    /* renamed from: F */
    public final void m19770F(AbstractC40445d askMessage, String answerId, C5929s param) {
        if (m19766z(param)) {
            m19759q(answerId, 1, 0L);
        }
        AiData aiData = new AiData();
        aiData.setAnswerType(C5807m.f17075d);
        C40451j c40451jM19513l = MessageCenter.m19312D().m19513l(answerId, aiData);
        c40451jM19513l.m164494r0(C37656a.m154718b());
        c40451jM19513l.m164448N(AiAgent.deepseek);
        c40451jM19513l.m164452R(askMessage.m164478j());
        c40451jM19513l.m164451Q(askMessage.mo164391w0());
    }

    /* renamed from: G */
    public final void m19771G(String answerId, @NonNull DeepSeekData data) {
        C40451j c40451jM19506e;
        String logoUrl;
        if (!TextUtils.isEmpty(data.getContent())) {
            ArrayList arrayList = new ArrayList();
            try {
                for (DeepSeekRef deepSeekRef : (List) C41869a.m169302b(data.getContent(), new C5879c().m2969g())) {
                    if (!TextUtils.isEmpty(deepSeekRef.getTitle()) && !TextUtils.isEmpty(deepSeekRef.getUrl())) {
                        AiSearchTextResult aiSearchTextResult = new AiSearchTextResult();
                        if (TextUtils.isEmpty(deepSeekRef.getLogoUrl())) {
                            logoUrl = "";
                        } else {
                            logoUrl = deepSeekRef.getLogoUrl();
                        }
                        aiSearchTextResult.setIcon(logoUrl);
                        aiSearchTextResult.setUrl(deepSeekRef.getUrl());
                        aiSearchTextResult.setTitle(deepSeekRef.getTitle());
                        aiSearchTextResult.setSite_name(deepSeekRef.getSiteName());
                        arrayList.add(aiSearchTextResult);
                    }
                }
            } catch (Exception unused) {
            }
            if (!arrayList.isEmpty() && (c40451jM19506e = MessageCenter.m19312D().m19506e(answerId)) != null) {
                c40451jM19506e.m164531w0().setRealtimeSources(arrayList);
            }
        }
    }

    /* renamed from: I */
    public final void m19772I(AbstractC40445d askMessage, String answerId, EventSource eventSource) {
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
        m19763u(askMessage, answerId, null, errorType);
    }

    /* renamed from: J */
    public final void m19773J(String answerId, C5929s param, DeepSeekData data, AtomicBoolean isRefComplete) {
        boolean z11;
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null) {
            c40451jM19506e.m164496s0(data.getChat_id());
            if (c40451jM19506e.m164430x0() > 0) {
                c40451jM19506e.m164531w0().setThoughtChainTime(System.currentTimeMillis() - c40451jM19506e.m164430x0());
            }
        }
        if (m19745B(param) && m19766z(param)) {
            z11 = true;
        } else {
            z11 = false;
        }
        MessageSetting messageSetting = new MessageSetting();
        messageSetting.m19353g(!z11);
        MessageCenter.m19312D().m19516o(answerId, data.getContent(), false, messageSetting);
        if (c40451jM19506e != null && m19745B(param) && m19766z(param) && !isRefComplete.get()) {
            isRefComplete.set(true);
            m19778O(c40451jM19506e);
        }
    }

    /* renamed from: K */
    public final void m19774K(String answerId, C5929s param, DeepSeekData data, AtomicBoolean isRefComplete) {
        boolean z11;
        C40451j c40451jM19506e = MessageCenter.m19312D().m19506e(answerId);
        if (c40451jM19506e != null) {
            c40451jM19506e.m164496s0(data.getChat_id());
            c40451jM19506e.m164426B0(true);
        }
        if (m19744A(param) && m19766z(param)) {
            z11 = true;
        } else {
            z11 = false;
        }
        MessageSetting messageSetting = new MessageSetting();
        messageSetting.m19353g(!z11);
        MessageCenter.m19312D().m19516o(answerId, data.getContent(), true, messageSetting);
        if (c40451jM19506e != null && m19744A(param) && m19766z(param) && !isRefComplete.get()) {
            isRefComplete.set(true);
            m19778O(c40451jM19506e);
        }
    }

    /* renamed from: L */
    public final void m19775L(@NonNull String data, String answerId, C5929s requestParam, AtomicReference<State> stateRef, AtomicBoolean isRefComplete) {
        DeepSeekData deepSeekDataM19760r = m19760r(data);
        if (deepSeekDataM19760r != null) {
            if (TextUtils.equals(deepSeekDataM19760r.getType(), C8560b.f28065B)) {
                m19781y(answerId, requestParam, deepSeekDataM19760r, stateRef, isRefComplete);
            } else if (TextUtils.equals(deepSeekDataM19760r.getType(), CozeBaseRequester.f17206q)) {
                m19780x(answerId, requestParam, deepSeekDataM19760r, stateRef, isRefComplete);
            } else if (TextUtils.equals(deepSeekDataM19760r.getType(), "reference")) {
                m19771G(answerId, deepSeekDataM19760r);
            }
        }
    }

    /* renamed from: M */
    public final void m19776M(String json, AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        m19747P(askMessage);
        Request requestM19761s = m19761s(json, requestParam);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicReference atomicReference = new AtomicReference(State.non);
        C6335d.m22919d().m23008u().mo22905d(f17214d, "request:" + askMessage.mo164391w0() + "---" + answerId);
        RealEventSource realEventSource = new RealEventSource(requestM19761s, new C5878b(answerId, askMessage, atomicReference, requestParam, atomicBoolean));
        this.f17220c = realEventSource;
        realEventSource.connect(C37667e.m154746c());
    }

    /* renamed from: N */
    public final void m19777N(AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        C40446e c40446eM19398r = C5807m.m19398r(String.format("Q：%s A：%s", askMessage.mo164391w0(), MessageCenter.m19312D().m19506e(answerId).m164531w0().getAnswer()));
        C5929s c5929s = new C5929s();
        c5929s.f17397c = AiCoze.relation_question.config();
        C5909i.m20025k().mo4551e(c40446eM19398r, answerId, c5929s);
    }

    /* renamed from: O */
    public final void m19778O(AbstractC40454m message) {
        m19759q(message.m164478j(), 2, 100L);
        if (message.m164476i() == null) {
            message.m164457X(new MessageExtra());
        }
        message.m164476i().setMsgTag(MessageExtra.Tag.real_time_search);
        MessageCenter.m19324q().m19339w(message, new MessageSetting(200L));
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(final AbstractC40445d askMessage, String answerId, final C5929s requestParam) {
        if (m19766z(requestParam)) {
            m19759q(answerId, 0, 0L);
        }
        InterfaceC37869b<String> interfaceC37869bM155840a = C37868a.m155840a(new InterfaceC37870c() { // from class: com.chaoxing.aicore.request.o
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return DeepSeekRequester.m19762t(askMessage, requestParam, 20);
            }
        });
        this.f17219b = interfaceC37869bM155840a;
        interfaceC37869bM155840a.mo155842a(new C5877a(askMessage, answerId, requestParam));
    }

    /* renamed from: x */
    public final void m19780x(String answerId, C5929s param, @NonNull DeepSeekData data, AtomicReference<State> stateRef, AtomicBoolean isRefComplete) {
        State state = stateRef.get();
        State state2 = State.answer;
        if (state.isAtLeast(state2)) {
            m19767C(answerId, param, data);
        } else {
            stateRef.set(state2);
            m19773J(answerId, param, data, isRefComplete);
        }
    }

    /* renamed from: y */
    public final void m19781y(String answerId, C5929s param, @NonNull DeepSeekData data, AtomicReference<State> stateRef, AtomicBoolean isRefComplete) {
        State state = stateRef.get();
        State state2 = State.chain;
        if (state.isAtLeast(state2)) {
            m19768D(answerId, param, data);
        } else {
            stateRef.set(state2);
            m19774K(answerId, param, data, isRefComplete);
        }
    }
}
