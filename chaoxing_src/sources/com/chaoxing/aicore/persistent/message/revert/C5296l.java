package com.chaoxing.aicore.persistent.message.revert;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import java.util.List;
import p363u5.AbstractC7384m;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5296l extends AbstractC5300p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.revert.l$a */
    public class a extends ax.a<List<AiAgentImage>> {
        public a() {
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: a */
    public boolean mo16199a(MessageType messageType) {
        return messageType == MessageType.IMAGE_GALLERY;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: c */
    public AbstractC7384m mo16200c(AiMessageCache messageCache) throws Exception {
        ImageGalleryMessage.CreateState createState;
        List list = (List) C7905a.m26114b(messageCache.getMsg(), new a().g());
        ImageGalleryMessage imageGalleryMessageM16140t = C5281m.m16140t(messageCache.getMsg_id(), list);
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(((AiAgentImage) list.get(0)).getUrl())) {
            createState = ImageGalleryMessage.CreateState.success;
        } else {
            createState = ImageGalleryMessage.CreateState.failed;
        }
        imageGalleryMessageM16140t.m16188z0(createState);
        return imageGalleryMessageM16140t;
    }
}
