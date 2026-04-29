package com.chaoxing.aicore.persistent.message;

import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p566f5.C32966b;
import p910r5.C39444a;
import p910r5.C39445b;
import p910r5.C39446c;
import p910r5.C39447d;
import p910r5.C39448e;
import p910r5.C39449f;
import p910r5.C39450g;
import p910r5.InterfaceC39451h;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5806l implements InterfaceC39451h {

    /* renamed from: b */
    public static final C5806l f17070b = new C5806l();

    /* renamed from: a */
    public final List<InterfaceC39451h> f17071a;

    @Override // p910r5.InterfaceC39451h
    /* renamed from: a */
    public boolean mo19379a(AiData data) {
        return true;
    }

    /* renamed from: c */
    public static C5806l m19378c() {
        return f17070b;
    }

    @Override // p910r5.InterfaceC39451h
    /* renamed from: b */
    public AbstractC40454m mo19380b(AbstractC40445d askMessage, String msgId, AiData data) {
        AbstractC40454m abstractC40454mM19394n;
        if (data == null) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.data_error);
            aiErrorMessageM19383c.m164458Y(msgId);
            return aiErrorMessageM19383c;
        }
        Iterator<InterfaceC39451h> it = this.f17071a.iterator();
        while (true) {
            if (!it.hasNext()) {
                abstractC40454mM19394n = null;
                break;
            }
            InterfaceC39451h next = it.next();
            if (next.mo19379a(data)) {
                abstractC40454mM19394n = next.mo19380b(askMessage, msgId, data);
                break;
            }
        }
        if (abstractC40454mM19394n == null) {
            abstractC40454mM19394n = C5807m.m19394n("暂不支持该类型");
        }
        abstractC40454mM19394n.m164458Y(msgId);
        abstractC40454mM19394n.m164496s0(data.getMessageId());
        abstractC40454mM19394n.m164494r0(data.getConversationId());
        abstractC40454mM19394n.m164456W(C32966b.m134026l(data.getRobotId()) ? data.getRobotNickname() : null);
        abstractC40454mM19394n.m164471f0(data.getRobotId());
        return abstractC40454mM19394n;
    }

    public C5806l() {
        ArrayList arrayList = new ArrayList();
        this.f17071a = arrayList;
        arrayList.add(new C39446c());
        arrayList.add(new C39447d());
        arrayList.add(new C39444a());
        arrayList.add(new C39445b());
        arrayList.add(new C39450g());
        arrayList.add(new C39448e());
        arrayList.add(new C39449f());
    }
}
