package com.chaoxing.aicore.request;

import android.app.Application;
import android.text.TextUtils;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.persistent.message.C5805k;
import com.chaoxing.aicore.persistent.message.C5807m;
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
import p006a5.C0092b;
import p776n4.C37868a;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;
import p942s5.C40005o;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.AbstractC40462u;
import p978u5.C40446e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5913m extends AbstractC5910j {

    /* renamed from: x */
    public static final int f17359x = 10000;

    /* renamed from: y */
    public static final int f17360y = 10;

    /* renamed from: z */
    public static final C5913m f17361z = new C5913m();

    /* renamed from: v */
    public final ConcurrentHashMap<String, Integer> f17362v;

    /* renamed from: w */
    public InterfaceC37869b<String> f17363w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.m$a */
    public class a implements InterfaceC37871d<String> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC40445d f17364a;

        /* renamed from: b */
        public final /* synthetic */ String f17365b;

        /* renamed from: c */
        public final /* synthetic */ C5929s f17366c;

        public a(final AbstractC40445d val$askMessage, final String val$waitMsgId, final C5929s val$requestParam) {
            this.f17364a = val$askMessage;
            this.f17365b = val$waitMsgId;
            this.f17366c = val$requestParam;
        }

        @Override // p776n4.InterfaceC37871d
        public void onCancel() {
            if (C5913m.this.m20074g0(this.f17365b)) {
                C5913m.m20068d0(this.f17365b, this.f17366c);
            }
        }

        @Override // p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<String> callData) {
            String data = callData.getData();
            if (!TextUtils.isEmpty(data)) {
                C5913m.this.m20054U(data, this.f17364a, this.f17365b, this.f17366c);
            } else if (C5913m.this.m20074g0(this.f17365b)) {
                C5913m.m20067c0(this.f17364a, this.f17365b);
            }
        }
    }

    /* renamed from: f0 */
    public static int m20070f0(String json) {
        try {
            return new JSONObject(json).optInt("rel", -1);
        } catch (JSONException unused) {
            return -1;
        }
    }

    public C5913m() {
        super(RequesterType.coze_relation_qa);
        this.f17362v = new ConcurrentHashMap<>();
    }

    /* renamed from: b0 */
    public static String m20066b0(int id2, List<AbstractC40454m> messageList) {
        StringBuilder sb2 = new StringBuilder();
        for (int size = messageList.size() - 1; size >= 0; size--) {
            AbstractC40454m abstractC40454m = messageList.get(size);
            if (abstractC40454m instanceof C40446e) {
                String strM19373b = C5805k.m19373b((C40446e) abstractC40454m);
                if (!TextUtils.isEmpty(strM19373b)) {
                    sb2.append(strM19373b);
                    sb2.append("\n");
                }
            } else {
                String strM19372a = C5805k.m19372a(abstractC40454m);
                if (!TextUtils.isEmpty(strM19372a)) {
                    sb2.append(strM19372a);
                    sb2.append("\n");
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.insert(0, String.format("<history id=\"%d\">\n", Integer.valueOf(id2))).append("</history>\n");
        }
        return sb2.toString();
    }

    /* renamed from: d0 */
    public static void m20068d0(String answerId, C5929s param) {
        AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.force_stop);
        aiErrorMessageM19383c.m164458Y(answerId);
        aiErrorMessageM19383c.m164494r0(param.f17400f);
        aiErrorMessageM19383c.m164471f0(param.f17397c.getRobotId());
        aiErrorMessageM19383c.m164465c0(param.f17404j);
        MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
    }

    /* renamed from: e0 */
    public static C5913m m20069e0() {
        return f17361z;
    }

    /* renamed from: h0 */
    public static void m20071h0(AbstractC40445d askMessage, String answerId, C5929s param) {
        if (TextUtils.isEmpty(param.f17400f)) {
            m20067c0(askMessage, answerId);
            return;
        }
        askMessage.m164450P(param.f17397c.getAppId());
        askMessage.m164471f0(param.f17397c.getRobotId());
        askMessage.m164494r0(param.f17400f);
        MessageCenter.m19324q().m19329E(askMessage, new MessageSetting(false));
        C5909i.m20025k().mo4551e(askMessage, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: O */
    public boolean mo20048O(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        Integer num = this.f17362v.get(answerId);
        if (num == null || num.intValue() != 0) {
            return false;
        }
        this.f17362v.put(answerId, 1);
        return true;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j, com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        InterfaceC37869b<String> interfaceC37869b = this.f17363w;
        if (interfaceC37869b != null) {
            interfaceC37869b.cancel();
            this.f17363w = null;
        }
        super.mo19779a(data);
    }

    /* renamed from: a0 */
    public final InterfaceC37869b<String> m20073a0(final AbstractC40445d askMessage, final C5929s param, final int count) {
        return C37868a.m155840a(new InterfaceC37870c() { // from class: com.chaoxing.aicore.request.l
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return C5913m.m20062W(param, count, askMessage);
            }
        });
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        if (!this.f17362v.containsKey(waitMsgId)) {
            this.f17362v.put(waitMsgId, 0);
        }
        InterfaceC37869b<String> interfaceC37869bM20073a0 = m20073a0(askMessage, requestParam, 10);
        this.f17363w = interfaceC37869bM20073a0;
        interfaceC37869bM20073a0.mo155842a(new a(askMessage, waitMsgId, requestParam));
    }

    /* renamed from: g0 */
    public final boolean m20074g0(String answerId) {
        return (answerId == null || this.f17362v.remove(answerId) == null) ? false : true;
    }

    /* renamed from: W */
    public static /* synthetic */ String m20062W(C5929s c5929s, int i11, AbstractC40445d abstractC40445d) {
        Application applicationM385g = C0092b.m378f().m385g();
        StringBuilder sb2 = new StringBuilder();
        List<AiSession> list = c5929s.f17401g;
        if (list != null && !list.isEmpty()) {
            String strName = c5929s.f17404j.name();
            List<AbstractC40454m> listM162618B = null;
            for (int i12 = 0; i12 < list.size(); i12++) {
                AiSession aiSession = list.get(i12);
                if (aiSession.isHasContext() && !TextUtils.isEmpty(aiSession.getSessionId())) {
                    if (aiSession.getType() == 3) {
                        listM162618B = C40005o.m162621E(applicationM385g, aiSession.getRobotId(), strName, i11);
                    } else if (aiSession.getType() == 2) {
                        listM162618B = C40005o.m162618B(applicationM385g, aiSession.getRobotId(), aiSession.getSessionId(), strName, i11);
                    }
                    if (listM162618B != null && !listM162618B.isEmpty()) {
                        listM162618B.remove(abstractC40445d);
                        sb2.append(m20066b0(i12, listM162618B));
                    }
                }
            }
            if (sb2.length() > 0) {
                sb2.append("<input>\n");
                sb2.append(abstractC40445d.mo164391w0());
                sb2.append("</input>");
            }
            return sb2.toString();
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public static void m20067c0(AbstractC40445d askMessage, String answerId) {
        C5928r.m20149b().m20151c(askMessage, answerId, new C5929s());
    }

    /* renamed from: i0 */
    public static void m20072i0(AbstractC40445d askMessage, String answerId, C5929s param) {
        C5906f.m19976r().mo4551e(askMessage, answerId, param);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: J */
    public void mo20043J(AbstractC40445d askMessage, String answerId, C5929s param) {
        if (m20074g0(answerId)) {
            m20067c0(askMessage, answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: K */
    public void mo20044K(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        if (m20074g0(answerId)) {
            m20067c0(askMessage, answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: L */
    public void mo20045L(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData, CozeBaseRequester.C5876b cozeState) {
        List<AiSession> list;
        if (cozeState.m19741a() == CozeBaseRequester.Status.msg_delta && TextUtils.equals(messageData.getType(), CozeBaseRequester.f17206q) && TextUtils.equals(messageData.getContent_type(), "text") && m20074g0(answerId)) {
            int iM20070f0 = m20070f0(messageData.getContent());
            if (iM20070f0 != -1 && (list = param.f17401g) != null && list.size() > iM20070f0) {
                askMessage.m164390B0(true);
                AiSession aiSession = param.f17401g.get(iM20070f0);
                if (aiSession.getType() == 2) {
                    C5929s c5929s = new C5929s();
                    c5929s.f17397c = aiSession.getCozeConfig();
                    c5929s.f17400f = aiSession.getSessionId();
                    m20071h0(askMessage, answerId, c5929s);
                    return;
                }
                if (aiSession.getType() == 3) {
                    C5929s c5929s2 = new C5929s();
                    c5929s2.f17396b = aiSession.getRobotConfig();
                    m20072i0(askMessage, answerId, c5929s2);
                    return;
                }
                m20067c0(askMessage, answerId);
                return;
            }
            m20067c0(askMessage, answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: N */
    public void mo20047N(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageError messageError) {
        if (m20074g0(answerId)) {
            m20067c0(askMessage, answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: P */
    public void mo20049P(AbstractC40445d askMessage, String answerId, C5929s param) {
        if (m20074g0(answerId)) {
            m20068d0(answerId, param);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: Q */
    public void mo20050Q(AbstractC40445d askMessage, String answerId, C5929s param, EventSource eventSource) {
        if (m20074g0(answerId)) {
            if (m20158b(eventSource)) {
                m20068d0(answerId, param);
            } else {
                m20067c0(askMessage, answerId);
            }
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: I */
    public void mo20042I(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData) {
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: M */
    public void mo20046M(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData) {
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: R */
    public void mo20051R(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData) {
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: S */
    public void mo20052S(AbstractC40445d askMessage, AbstractC40462u message, C5929s param, CozeMessageData messageData) {
    }
}
