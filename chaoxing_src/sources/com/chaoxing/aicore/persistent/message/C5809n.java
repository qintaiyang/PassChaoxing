package com.chaoxing.aicore.persistent.message;

import android.content.Context;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import com.chaoxing.aicore.persistent.message.revert.AbstractC5826p;
import com.chaoxing.aicore.persistent.message.revert.C5811a;
import com.chaoxing.aicore.persistent.message.revert.C5812b;
import com.chaoxing.aicore.persistent.message.revert.C5813c;
import com.chaoxing.aicore.persistent.message.revert.C5814d;
import com.chaoxing.aicore.persistent.message.revert.C5815e;
import com.chaoxing.aicore.persistent.message.revert.C5816f;
import com.chaoxing.aicore.persistent.message.revert.C5817g;
import com.chaoxing.aicore.persistent.message.revert.C5818h;
import com.chaoxing.aicore.persistent.message.revert.C5819i;
import com.chaoxing.aicore.persistent.message.revert.C5820j;
import com.chaoxing.aicore.persistent.message.revert.C5821k;
import com.chaoxing.aicore.persistent.message.revert.C5822l;
import com.chaoxing.aicore.persistent.message.revert.C5823m;
import com.chaoxing.aicore.persistent.message.revert.C5824n;
import com.chaoxing.aicore.persistent.message.revert.C5825o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5809n {

    /* renamed from: a */
    public static final List<AbstractC5826p> f17095a;

    /* renamed from: b */
    public static AbstractC40454m m19452b(AiMessageCache messageCache) {
        AbstractC40454m abstractC40454mMo19460c = null;
        try {
            MessageType messageTypeValueOf = MessageType.valueOf(messageCache.getMsg_type());
            Iterator<AbstractC5826p> it = f17095a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC5826p next = it.next();
                if (next.mo19459a(messageTypeValueOf)) {
                    abstractC40454mMo19460c = next.mo19460c(messageCache);
                    break;
                }
            }
            if (abstractC40454mMo19460c != null) {
                abstractC40454mMo19460c.m164458Y(messageCache.getMsg_id());
                abstractC40454mMo19460c.m164496s0(messageCache.getS_message_id());
                abstractC40454mMo19460c.m164494r0(messageCache.getS_conversation_id());
                abstractC40454mMo19460c.m164471f0(messageCache.getRobot_id());
                abstractC40454mMo19460c.m164465c0(AiPlatform.get(messageCache.getPlatform()));
                abstractC40454mMo19460c.m164459Z(messageCache.getMsg_state());
                abstractC40454mMo19460c.m164454U(messageCache.getCreate_time());
                abstractC40454mMo19460c.m164492q0(messageCache.getUpdate_time());
                abstractC40454mMo19460c.m164491p0(messageCache.getTaskName());
                abstractC40454mMo19460c.m164489o0(messageCache.getTaskId());
                abstractC40454mMo19460c.m164457X(AbstractC5826p.m19464b(messageCache.getExtra()));
                abstractC40454mMo19460c.m164477i0(abstractC40454mMo19460c.m164488o() == AiPlatform.star);
            }
            return abstractC40454mMo19460c;
        } catch (Exception e11) {
            e11.printStackTrace();
            return abstractC40454mMo19460c;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f17095a = arrayList;
        arrayList.add(new C5819i());
        arrayList.add(new C5813c());
        arrayList.add(new C5811a());
        arrayList.add(new C5812b());
        arrayList.add(new C5814d());
        arrayList.add(new C5815e());
        arrayList.add(new C5816f());
        arrayList.add(new C5817g());
        arrayList.add(new C5818h());
        arrayList.add(new C5823m());
        arrayList.add(new C5821k());
        arrayList.add(new C5820j());
        arrayList.add(new C5822l());
        arrayList.add(new C5825o());
        arrayList.add(new C5824n());
    }

    /* renamed from: a */
    public static List<AbstractC40454m> m19451a(Context context, List<AiMessageCache> messageCacheList) {
        ArrayList arrayList = new ArrayList();
        Iterator<AiMessageCache> it = messageCacheList.iterator();
        while (it.hasNext()) {
            AbstractC40454m abstractC40454mM19452b = m19452b(it.next());
            if (abstractC40454mM19452b != null) {
                arrayList.add(abstractC40454mM19452b);
            }
        }
        return arrayList;
    }
}
