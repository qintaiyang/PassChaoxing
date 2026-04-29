package com.chaoxing.aicore.persistent.message;

import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p206f5.C5844b;
import p332r5.C6758a;
import p332r5.C6759b;
import p332r5.C6760c;
import p332r5.C6761d;
import p332r5.C6762e;
import p332r5.C6763f;
import p332r5.C6764g;
import p332r5.InterfaceC6765h;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5280l implements InterfaceC6765h {

    /* renamed from: b */
    public static final C5280l f15343b = new C5280l();

    /* renamed from: a */
    public final List<InterfaceC6765h> f15344a;

    @Override // p332r5.InterfaceC6765h
    /* renamed from: a */
    public boolean mo16119a(AiData data) {
        return true;
    }

    /* renamed from: c */
    public static C5280l m16118c() {
        return f15343b;
    }

    @Override // p332r5.InterfaceC6765h
    /* renamed from: b */
    public AbstractC7384m mo16120b(AbstractC7375d askMessage, String msgId, AiData data) {
        AbstractC7384m abstractC7384mM16134n;
        if (data == null) {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.data_error);
            aiErrorMessageM16123c.m24680Y(msgId);
            return aiErrorMessageM16123c;
        }
        Iterator<InterfaceC6765h> it = this.f15344a.iterator();
        while (true) {
            if (!it.hasNext()) {
                abstractC7384mM16134n = null;
                break;
            }
            InterfaceC6765h next = it.next();
            if (next.mo16119a(data)) {
                abstractC7384mM16134n = next.mo16120b(askMessage, msgId, data);
                break;
            }
        }
        if (abstractC7384mM16134n == null) {
            abstractC7384mM16134n = C5281m.m16134n("暂不支持该类型");
        }
        abstractC7384mM16134n.m24680Y(msgId);
        abstractC7384mM16134n.m24718s0(data.getMessageId());
        abstractC7384mM16134n.m24716r0(data.getConversationId());
        abstractC7384mM16134n.m24678W(C5844b.m19697l(data.getRobotId()) ? data.getRobotNickname() : null);
        abstractC7384mM16134n.m24693f0(data.getRobotId());
        return abstractC7384mM16134n;
    }

    public C5280l() {
        ArrayList arrayList = new ArrayList();
        this.f15344a = arrayList;
        arrayList.add(new C6760c());
        arrayList.add(new C6761d());
        arrayList.add(new C6758a());
        arrayList.add(new C6759b());
        arrayList.add(new C6764g());
        arrayList.add(new C6762e());
        arrayList.add(new C6763f());
    }
}
