package com.chaoxing.aicore.persistent.message;

import android.content.Context;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import com.chaoxing.aicore.persistent.message.revert.AbstractC5300p;
import com.chaoxing.aicore.persistent.message.revert.C5285a;
import com.chaoxing.aicore.persistent.message.revert.C5286b;
import com.chaoxing.aicore.persistent.message.revert.C5287c;
import com.chaoxing.aicore.persistent.message.revert.C5288d;
import com.chaoxing.aicore.persistent.message.revert.C5289e;
import com.chaoxing.aicore.persistent.message.revert.C5290f;
import com.chaoxing.aicore.persistent.message.revert.C5291g;
import com.chaoxing.aicore.persistent.message.revert.C5292h;
import com.chaoxing.aicore.persistent.message.revert.C5293i;
import com.chaoxing.aicore.persistent.message.revert.C5294j;
import com.chaoxing.aicore.persistent.message.revert.C5295k;
import com.chaoxing.aicore.persistent.message.revert.C5296l;
import com.chaoxing.aicore.persistent.message.revert.C5297m;
import com.chaoxing.aicore.persistent.message.revert.C5298n;
import com.chaoxing.aicore.persistent.message.revert.C5299o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5283n {

    /* renamed from: a */
    public static final List<AbstractC5300p> f15368a;

    /* renamed from: b */
    public static AbstractC7384m m16192b(AiMessageCache messageCache) {
        AbstractC7384m abstractC7384mMo16200c = null;
        try {
            MessageType messageTypeValueOf = MessageType.valueOf(messageCache.getMsg_type());
            Iterator<AbstractC5300p> it = f15368a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC5300p next = it.next();
                if (next.mo16199a(messageTypeValueOf)) {
                    abstractC7384mMo16200c = next.mo16200c(messageCache);
                    break;
                }
            }
            if (abstractC7384mMo16200c != null) {
                abstractC7384mMo16200c.m24680Y(messageCache.getMsg_id());
                abstractC7384mMo16200c.m24718s0(messageCache.getS_message_id());
                abstractC7384mMo16200c.m24716r0(messageCache.getS_conversation_id());
                abstractC7384mMo16200c.m24693f0(messageCache.getRobot_id());
                abstractC7384mMo16200c.m24687c0(AiPlatform.get(messageCache.getPlatform()));
                abstractC7384mMo16200c.m24681Z(messageCache.getMsg_state());
                abstractC7384mMo16200c.m24676U(messageCache.getCreate_time());
                abstractC7384mMo16200c.m24714q0(messageCache.getUpdate_time());
                abstractC7384mMo16200c.m24713p0(messageCache.getTaskName());
                abstractC7384mMo16200c.m24711o0(messageCache.getTaskId());
                abstractC7384mMo16200c.m24679X(AbstractC5300p.m16204b(messageCache.getExtra()));
                abstractC7384mMo16200c.m24699i0(abstractC7384mMo16200c.m24710o() == AiPlatform.star);
            }
            return abstractC7384mMo16200c;
        } catch (Exception e10) {
            e10.printStackTrace();
            return abstractC7384mMo16200c;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f15368a = arrayList;
        arrayList.add(new C5293i());
        arrayList.add(new C5287c());
        arrayList.add(new C5285a());
        arrayList.add(new C5286b());
        arrayList.add(new C5288d());
        arrayList.add(new C5289e());
        arrayList.add(new C5290f());
        arrayList.add(new C5291g());
        arrayList.add(new C5292h());
        arrayList.add(new C5297m());
        arrayList.add(new C5295k());
        arrayList.add(new C5294j());
        arrayList.add(new C5296l());
        arrayList.add(new C5299o());
        arrayList.add(new C5298n());
    }

    /* renamed from: a */
    public static List<AbstractC7384m> m16191a(Context context, List<AiMessageCache> messageCacheList) {
        ArrayList arrayList = new ArrayList();
        Iterator<AiMessageCache> it = messageCacheList.iterator();
        while (it.hasNext()) {
            AbstractC7384m abstractC7384mM16192b = m16192b(it.next());
            if (abstractC7384mM16192b != null) {
                arrayList.add(abstractC7384mM16192b);
            }
        }
        return arrayList;
    }
}
