package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import java.util.List;
import p363u5.AbstractC7384m;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5298n extends AbstractC5300p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.revert.n$a */
    public class a extends ax.a<List<AiNoticeCache>> {
        public a() {
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: a */
    public boolean mo16199a(MessageType messageType) {
        return messageType == MessageType.NOTIFY;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: c */
    public AbstractC7384m mo16200c(AiMessageCache messageCache) throws Exception {
        List list = (List) C7905a.m26114b(messageCache.getMsg(), new a().g());
        if (list != null) {
            return C5281m.m16130j(list);
        }
        return null;
    }
}
