package com.chaoxing.aicore.request;

import com.chaoxing.aicore.config.C5162b;
import com.chaoxing.aicore.coze.C5181i;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p196e6.C5798a;
import p344s6.AbstractC7213b;
import p354t6.C7290n;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.C7376e;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5402r {

    /* renamed from: b */
    public static final C5402r f15666b = new C5402r();

    /* renamed from: a */
    public final ConcurrentHashMap<RequesterType, AbstractC5404t> f15667a = new ConcurrentHashMap<>();

    /* renamed from: i */
    public void m16898i(C7376e askMessage) {
        askMessage.m24616z0(true);
        C5380f.m16717r().mo16520e(askMessage, UUID.randomUUID().toString(), new C5403s());
    }

    /* renamed from: b */
    public static C5402r m16890b() {
        return f15666b;
    }

    /* renamed from: c */
    public void m16892c(AbstractC7375d askMessage, String waitMsgId, @p40.e C5403s param) {
        m16894e(RequesterType.local, askMessage, waitMsgId, param);
    }

    /* renamed from: e */
    public void m16894e(RequesterType type, AbstractC7375d askMessage, String waitMsgId, @p40.f C5403s param) {
        if (type == RequesterType.local) {
            if (m16895f(askMessage, waitMsgId, param)) {
                return;
            }
            m16894e(type.sequenceNext(), askMessage, waitMsgId, param);
        } else if (type != RequesterType.recognition) {
            if (type == RequesterType.robot) {
                m16897h(askMessage, waitMsgId, param);
            }
        } else {
            C5162b c5162bM15741c = a5.d.e().m15741c();
            if (c5162bM15741c == null || !c5162bM15741c.m15754e()) {
                m16894e(type.sequenceNext(), askMessage, waitMsgId, param);
            } else {
                m16896g(askMessage, waitMsgId, param);
            }
        }
    }

    /* renamed from: a */
    public void m16891a(boolean releaseSession) {
        C7290n.m24471f().m24474b();
        C5798a.m19532f().m19534e();
        C5181i.m15881f().m15886e();
        for (AbstractC5404t abstractC5404t : this.f15667a.values()) {
            if (abstractC5404t != null) {
                abstractC5404t.mo16519a(Boolean.valueOf(releaseSession));
            }
        }
    }

    /* renamed from: d */
    public void m16893d(AbstractC7375d askMessage, String waitMsgId, @p40.e C5403s requestParam) {
        C5377c.m16680p().mo16520e(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: f */
    public final boolean m16895f(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        AbstractC7213b<AbstractC7384m> abstractC7213bMo26147O = C7910b.m26178b().mo26147O();
        if (abstractC7213bMo26147O != null) {
            abstractC7213bMo26147O.mo16520e(askMessage, waitMsgId, requestParam);
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public final void m16896g(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        C5379e.m16696j().mo16520e(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: h */
    public void m16897h(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        C5380f.m16717r().mo16520e(askMessage, waitMsgId, requestParam);
    }
}
