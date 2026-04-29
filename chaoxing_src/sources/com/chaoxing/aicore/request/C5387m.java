package com.chaoxing.aicore.request;

import android.app.Application;
import android.text.TextUtils;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.persistent.message.C5279k;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.platform.star.session.AiSession;
import com.chaoxing.aicore.request.CozeBaseRequester;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.sse.EventSource;
import org.json.JSONException;
import org.json.JSONObject;
import p286n4.C6284a;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;
import p286n4.InterfaceC6287d;
import p343s5.C7202o;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.AbstractC7392u;
import p363u5.C7376e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5387m extends AbstractC5384j {

    /* renamed from: x */
    public static final int f15632x = 10000;

    /* renamed from: y */
    public static final int f15633y = 10;

    /* renamed from: z */
    public static final C5387m f15634z = new C5387m();

    /* renamed from: v */
    public final ConcurrentHashMap<String, Integer> f15635v;

    /* renamed from: w */
    public InterfaceC6285b<String> f15636w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.m$a */
    public class a implements InterfaceC6287d<String> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7375d f15637a;

        /* renamed from: b */
        public final /* synthetic */ String f15638b;

        /* renamed from: c */
        public final /* synthetic */ C5403s f15639c;

        public a(final AbstractC7375d val$askMessage, final String val$waitMsgId, final C5403s val$requestParam) {
            this.f15637a = val$askMessage;
            this.f15638b = val$waitMsgId;
            this.f15639c = val$requestParam;
        }

        @Override // p286n4.InterfaceC6287d
        public void onCancel() {
            if (C5387m.this.m16815g0(this.f15638b)) {
                C5387m.m16809d0(this.f15638b, this.f15639c);
            }
        }

        @Override // p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<String> callData) {
            String data = callData.getData();
            if (!TextUtils.isEmpty(data)) {
                C5387m.this.m16795U(data, this.f15637a, this.f15638b, this.f15639c);
            } else if (C5387m.this.m16815g0(this.f15638b)) {
                C5387m.m16808c0(this.f15637a, this.f15638b);
            }
        }
    }

    /* renamed from: f0 */
    public static int m16811f0(String json) {
        try {
            return new JSONObject(json).optInt("rel", -1);
        } catch (JSONException unused) {
            return -1;
        }
    }

    public C5387m() {
        super(RequesterType.coze_relation_qa);
        this.f15635v = new ConcurrentHashMap<>();
    }

    /* renamed from: b0 */
    public static String m16807b0(int id, List<AbstractC7384m> messageList) {
        StringBuilder sb = new StringBuilder();
        for (int size = messageList.size() - 1; size >= 0; size--) {
            AbstractC7384m abstractC7384m = messageList.get(size);
            if (abstractC7384m instanceof C7376e) {
                String strM16113b = C5279k.m16113b((C7376e) abstractC7384m);
                if (!TextUtils.isEmpty(strM16113b)) {
                    sb.append(strM16113b);
                    sb.append("\n");
                }
            } else {
                String strM16112a = C5279k.m16112a(abstractC7384m);
                if (!TextUtils.isEmpty(strM16112a)) {
                    sb.append(strM16112a);
                    sb.append("\n");
                }
            }
        }
        if (sb.length() > 0) {
            sb.insert(0, String.format("<history id=\"%d\">\n", Integer.valueOf(id))).append("</history>\n");
        }
        return sb.toString();
    }

    /* renamed from: d0 */
    public static void m16809d0(String answerId, C5403s param) {
        AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.force_stop);
        aiErrorMessageM16123c.m24680Y(answerId);
        aiErrorMessageM16123c.m24716r0(param.f15673f);
        aiErrorMessageM16123c.m24693f0(param.f15670c.getRobotId());
        aiErrorMessageM16123c.m24687c0(param.f15677j);
        MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
    }

    /* renamed from: e0 */
    public static C5387m m16810e0() {
        return f15634z;
    }

    /* renamed from: h0 */
    public static void m16812h0(AbstractC7375d askMessage, String answerId, C5403s param) {
        if (TextUtils.isEmpty(param.f15673f)) {
            m16808c0(askMessage, answerId);
            return;
        }
        askMessage.m24672P(param.f15670c.getAppId());
        askMessage.m24693f0(param.f15670c.getRobotId());
        askMessage.m24716r0(param.f15673f);
        MessageCenter.m16064q().m16069E(askMessage, new MessageSetting(false));
        C5383i.m16766k().mo16520e(askMessage, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: O */
    public boolean mo16789O(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        Integer num = this.f15635v.get(answerId);
        if (num == null || num.intValue() != 0) {
            return false;
        }
        this.f15635v.put(answerId, 1);
        return true;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j, com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        InterfaceC6285b<String> interfaceC6285b = this.f15636w;
        if (interfaceC6285b != null) {
            interfaceC6285b.cancel();
            this.f15636w = null;
        }
        super.mo16519a(data);
    }

    /* renamed from: a0 */
    public final InterfaceC6285b<String> m16814a0(final AbstractC7375d askMessage, final C5403s param, final int count) {
        return C6284a.m20988a(new InterfaceC6286c() { // from class: com.chaoxing.aicore.request.l
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return C5387m.m16803W(param, count, askMessage);
            }
        });
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        if (!this.f15635v.containsKey(waitMsgId)) {
            this.f15635v.put(waitMsgId, 0);
        }
        InterfaceC6285b<String> interfaceC6285bM16814a0 = m16814a0(askMessage, requestParam, 10);
        this.f15636w = interfaceC6285bM16814a0;
        interfaceC6285bM16814a0.mo20990a(new a(askMessage, waitMsgId, requestParam));
    }

    /* renamed from: g0 */
    public final boolean m16815g0(String answerId) {
        return (answerId == null || this.f15635v.remove(answerId) == null) ? false : true;
    }

    /* renamed from: W */
    public static /* synthetic */ String m16803W(C5403s c5403s, int i9, AbstractC7375d abstractC7375d) {
        Application applicationG = a5.b.f().g();
        StringBuilder sb = new StringBuilder();
        List<AiSession> list = c5403s.f15674g;
        if (list != null && !list.isEmpty()) {
            String strName = c5403s.f15677j.name();
            List<AbstractC7384m> listM24103B = null;
            for (int i10 = 0; i10 < list.size(); i10++) {
                AiSession aiSession = list.get(i10);
                if (aiSession.isHasContext() && !TextUtils.isEmpty(aiSession.getSessionId())) {
                    if (aiSession.getType() == 3) {
                        listM24103B = C7202o.m24106E(applicationG, aiSession.getRobotId(), strName, i9);
                    } else if (aiSession.getType() == 2) {
                        listM24103B = C7202o.m24103B(applicationG, aiSession.getRobotId(), aiSession.getSessionId(), strName, i9);
                    }
                    if (listM24103B != null && !listM24103B.isEmpty()) {
                        listM24103B.remove(abstractC7375d);
                        sb.append(m16807b0(i10, listM24103B));
                    }
                }
            }
            if (sb.length() > 0) {
                sb.append("<input>\n");
                sb.append(abstractC7375d.mo24613w0());
                sb.append("</input>");
            }
            return sb.toString();
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public static void m16808c0(AbstractC7375d askMessage, String answerId) {
        C5402r.m16890b().m16892c(askMessage, answerId, new C5403s());
    }

    /* renamed from: i0 */
    public static void m16813i0(AbstractC7375d askMessage, String answerId, C5403s param) {
        C5380f.m16717r().mo16520e(askMessage, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: J */
    public void mo16784J(AbstractC7375d askMessage, String answerId, C5403s param) {
        if (m16815g0(answerId)) {
            m16808c0(askMessage, answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: K */
    public void mo16785K(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData) {
        if (m16815g0(answerId)) {
            m16808c0(askMessage, answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: L */
    public void mo16786L(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageData messageData, CozeBaseRequester.C5350b cozeState) {
        List<AiSession> list;
        if (cozeState.m16481a() == CozeBaseRequester.Status.msg_delta && TextUtils.equals(messageData.getType(), CozeBaseRequester.f15479q) && TextUtils.equals(messageData.getContent_type(), CozeBaseRequester.f15481s) && m16815g0(answerId)) {
            int iM16811f0 = m16811f0(messageData.getContent());
            if (iM16811f0 != -1 && (list = param.f15674g) != null && list.size() > iM16811f0) {
                askMessage.m24612B0(true);
                AiSession aiSession = param.f15674g.get(iM16811f0);
                if (aiSession.getType() == 2) {
                    C5403s c5403s = new C5403s();
                    c5403s.f15670c = aiSession.getCozeConfig();
                    c5403s.f15673f = aiSession.getSessionId();
                    m16812h0(askMessage, answerId, c5403s);
                    return;
                }
                if (aiSession.getType() == 3) {
                    C5403s c5403s2 = new C5403s();
                    c5403s2.f15669b = aiSession.getRobotConfig();
                    m16813i0(askMessage, answerId, c5403s2);
                    return;
                }
                m16808c0(askMessage, answerId);
                return;
            }
            m16808c0(askMessage, answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: N */
    public void mo16788N(AbstractC7375d askMessage, String answerId, C5403s param, CozeMessageError messageError) {
        if (m16815g0(answerId)) {
            m16808c0(askMessage, answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: P */
    public void mo16790P(AbstractC7375d askMessage, String answerId, C5403s param) {
        if (m16815g0(answerId)) {
            m16809d0(answerId, param);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: Q */
    public void mo16791Q(AbstractC7375d askMessage, String answerId, C5403s param, EventSource eventSource) {
        if (m16815g0(answerId)) {
            if (m16899b(eventSource)) {
                m16809d0(answerId, param);
            } else {
                m16808c0(askMessage, answerId);
            }
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: I */
    public void mo16783I(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: M */
    public void mo16787M(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: R */
    public void mo16792R(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
    }

    @Override // com.chaoxing.aicore.request.AbstractC5384j
    /* renamed from: S */
    public void mo16793S(AbstractC7375d askMessage, AbstractC7392u message, C5403s param, CozeMessageData messageData) {
    }
}
