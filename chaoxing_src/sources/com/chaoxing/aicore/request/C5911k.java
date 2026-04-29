package com.chaoxing.aicore.request;

import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.request.CozeBaseRequester;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.sse.EventSource;
import p1145z4.C41869a;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40462u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5911k extends AbstractC5910j {

    /* renamed from: w */
    public static final C5911k f17353w = new C5911k();

    /* renamed from: v */
    public final List<String> f17354v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.k$a */
    public class a extends C2815a<List<AiRelationQuestion>> {
        public a() {
        }
    }

    /* renamed from: Z */
    public static void m20060Z(AbstractC40445d askMessage, String waitMsgId, C5929s param) {
        MessageCenter.m19324q().m19338v(AiAssistMessage.m19415y0(waitMsgId, true));
        f17353w.mo4551e(askMessage, waitMsgId, param);
    }

    public C5911k() {
        super(RequesterType.coze_rel_question);
        this.f17354v = new CopyOnWriteArrayList();
    }

    /* renamed from: X */
    public static C5911k m20059X() {
        return f17353w;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: J */
    public void mo20043J(AbstractC40445d askMessage, String answerId, C5929s param) {
        if (this.f17354v.remove(answerId)) {
            m20058W(answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: K */
    public void mo20044K(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        if (this.f17354v.remove(answerId)) {
            m20058W(answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: N */
    public void mo20047N(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageError messageError) {
        if (this.f17354v.remove(answerId)) {
            m20058W(answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: O */
    public boolean mo20048O(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        if (this.f17354v.contains(answerId)) {
            return false;
        }
        this.f17354v.add(answerId);
        return true;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: P */
    public void mo20049P(AbstractC40445d askMessage, String answerId, C5929s param) {
        if (this.f17354v.remove(answerId)) {
            m20058W(answerId);
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: Q */
    public void mo20050Q(AbstractC40445d askMessage, String answerId, C5929s param, EventSource eventSource) {
        if (this.f17354v.remove(answerId)) {
            m20058W(answerId);
        }
    }

    /* renamed from: W */
    public static void m20058W(String waitMsgId) {
        if (!TextUtils.isEmpty(waitMsgId)) {
            MessageCenter.m19324q().m19338v(AiAssistMessage.m19415y0(waitMsgId, false));
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: L */
    public void mo20045L(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData, CozeBaseRequester.C5876b cozeState) {
        List<AiRelationQuestion> listM20061Y;
        if (cozeState.m19741a() == CozeBaseRequester.Status.msg_delta && TextUtils.equals(messageData.getType(), CozeBaseRequester.f17206q) && TextUtils.equals(messageData.getContent_type(), "text") && (listM20061Y = m20061Y(messageData.getContent())) != null && this.f17354v.remove(answerId)) {
            MessageCenter.m19324q().m19338v(AiAssistMessage.m19414x0(answerId, listM20061Y));
        }
    }

    /* renamed from: Y */
    public final List<AiRelationQuestion> m20061Y(String content) {
        if (!TextUtils.isEmpty(content)) {
            try {
                return (List) C41869a.m169302b(content, new a().m2969g());
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        m20054U(askMessage.mo164391w0(), askMessage, waitMsgId, requestParam);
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
