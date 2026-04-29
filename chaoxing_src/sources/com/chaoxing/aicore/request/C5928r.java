package com.chaoxing.aicore.request;

import com.chaoxing.aicore.config.C5688b;
import com.chaoxing.aicore.coze.C5707i;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p006a5.C0094d;
import p1147z6.C41879b;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import p537e6.C32729a;
import p943s6.AbstractC40017b;
import p958t6.C40210n;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40446e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5928r {

    /* renamed from: b */
    public static final C5928r f17393b = new C5928r();

    /* renamed from: a */
    public final ConcurrentHashMap<RequesterType, AbstractC5930t> f17394a = new ConcurrentHashMap<>();

    /* renamed from: i */
    public void m20157i(C40446e askMessage) {
        askMessage.m164394z0(true);
        C5906f.m19976r().mo4551e(askMessage, UUID.randomUUID().toString(), new C5929s());
    }

    /* renamed from: b */
    public static C5928r m20149b() {
        return f17393b;
    }

    /* renamed from: c */
    public void m20151c(AbstractC40445d askMessage, String waitMsgId, @InterfaceC38909e C5929s param) {
        m20153e(RequesterType.local, askMessage, waitMsgId, param);
    }

    /* renamed from: e */
    public void m20153e(RequesterType type, AbstractC40445d askMessage, String waitMsgId, @InterfaceC38910f C5929s param) {
        if (type == RequesterType.local) {
            if (m20154f(askMessage, waitMsgId, param)) {
                return;
            }
            m20153e(type.sequenceNext(), askMessage, waitMsgId, param);
        } else if (type != RequesterType.recognition) {
            if (type == RequesterType.robot) {
                m20156h(askMessage, waitMsgId, param);
            }
        } else {
            C5688b c5688bM19001c = C0094d.m405e().m19001c();
            if (c5688bM19001c == null || !c5688bM19001c.m19014e()) {
                m20153e(type.sequenceNext(), askMessage, waitMsgId, param);
            } else {
                m20155g(askMessage, waitMsgId, param);
            }
        }
    }

    /* renamed from: a */
    public void m20150a(boolean releaseSession) {
        C40210n.m163365f().m163368b();
        C32729a.m133107f().m133109e();
        C5707i.m19141f().m19146e();
        for (AbstractC5930t abstractC5930t : this.f17394a.values()) {
            if (abstractC5930t != null) {
                abstractC5930t.mo19779a(Boolean.valueOf(releaseSession));
            }
        }
    }

    /* renamed from: d */
    public void m20152d(AbstractC40445d askMessage, String waitMsgId, @InterfaceC38909e C5929s requestParam) {
        C5903c.m19939p().mo4551e(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: f */
    public final boolean m20154f(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        AbstractC40017b<AbstractC40454m> abstractC40017bMo91623O = C41879b.m169325b().mo91623O();
        if (abstractC40017bMo91623O != null) {
            abstractC40017bMo91623O.mo4551e(askMessage, waitMsgId, requestParam);
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public final void m20155g(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        C5905e.m19955j().mo4551e(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: h */
    public void m20156h(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        C5906f.m19976r().mo4551e(askMessage, waitMsgId, requestParam);
    }
}
