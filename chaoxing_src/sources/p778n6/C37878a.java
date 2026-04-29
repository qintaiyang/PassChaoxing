package p778n6;

import android.text.TextUtils;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.coze.bean.CozeMessageError;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.AbstractC5910j;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.CozeBaseRequester;
import com.chaoxing.aicore.request.RequesterType;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40462u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37878a extends AbstractC5910j {

    /* renamed from: w */
    public static final C37878a f139906w = new C37878a();

    /* renamed from: v */
    public final List<String> f139907v;

    public C37878a() {
        super(RequesterType.coze_summery);
        this.f139907v = new CopyOnWriteArrayList();
    }

    /* renamed from: X */
    public static C37878a m155864X() {
        return f139906w;
    }

    /* renamed from: Y */
    private boolean m155865Y(String answerId) {
        return answerId != null && this.f139907v.remove(answerId);
    }

    /* renamed from: Z */
    public static void m155866Z(String answerId, C5929s param, String summery) {
        String strM134994b = RequestExtra.f17163n.m134994b(param.f17402h);
        List<AiAnalysisFile> listM134994b = RequestExtra.f17157h.m134994b(param.f17402h);
        m155867a0(answerId, (listM134994b == null || listM134994b.isEmpty()) ? null : listM134994b.get(0).m18930d().getLocalUri(), strM134994b, summery, param.f17404j);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: O */
    public boolean mo20048O(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        if (this.f139907v.contains(answerId)) {
            return false;
        }
        this.f139907v.add(answerId);
        return true;
    }

    /* renamed from: a0 */
    public static void m155867a0(String answerId, String uri, String from, String summery, AiPlatform platform) {
        AiAssistMessage aiAssistMessageM19416z0 = AiAssistMessage.m19416z0(answerId, uri, summery, from);
        aiAssistMessageM19416z0.m164465c0(platform);
        MessageCenter.m19324q().m19338v(aiAssistMessageM19416z0);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: J */
    public void mo20043J(AbstractC40445d askMessage, String answerId, C5929s param) {
        if (m155865Y(answerId)) {
            m155866Z(answerId, param, "");
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: K */
    public void mo20044K(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData) {
        if (m155865Y(answerId)) {
            m155866Z(answerId, param, "");
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: L */
    public void mo20045L(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageData messageData, CozeBaseRequester.C5876b cozeState) {
        if (cozeState.m19741a() == CozeBaseRequester.Status.msg_delta && TextUtils.equals(messageData.getType(), CozeBaseRequester.f17206q) && TextUtils.equals(messageData.getContent_type(), "text") && m155865Y(answerId)) {
            m155866Z(answerId, param, messageData.getContent());
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: N */
    public void mo20047N(AbstractC40445d askMessage, String answerId, C5929s param, CozeMessageError messageError) {
        if (m155865Y(answerId)) {
            m155866Z(answerId, param, "");
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: P */
    public void mo20049P(AbstractC40445d askMessage, String answerId, C5929s param) {
        if (m155865Y(answerId)) {
            m155866Z(answerId, param, "");
        }
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j
    /* renamed from: Q */
    public void mo20050Q(AbstractC40445d askMessage, String answerId, C5929s param, EventSource eventSource) {
        if (m155865Y(answerId)) {
            m155866Z(answerId, param, "");
        }
    }

    /* renamed from: W */
    public void m155868W() {
        m20056y();
        RealEventSource realEventSource = this.f17343t;
        if (realEventSource != null) {
            realEventSource.cancel();
        }
        this.f17343t = null;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5910j, com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        super.mo19779a(data);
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
