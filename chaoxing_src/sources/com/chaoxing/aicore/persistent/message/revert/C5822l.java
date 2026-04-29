package com.chaoxing.aicore.persistent.message.revert;

import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import java.util.List;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5822l extends AbstractC5826p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.revert.l$a */
    public class a extends C2815a<List<AiAgentImage>> {
        public a() {
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: a */
    public boolean mo19459a(MessageType messageType) {
        return messageType == MessageType.IMAGE_GALLERY;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: c */
    public AbstractC40454m mo19460c(AiMessageCache messageCache) throws Exception {
        ImageGalleryMessage.CreateState createState;
        List list = (List) C41869a.m169302b(messageCache.getMsg(), new a().m2969g());
        ImageGalleryMessage imageGalleryMessageM19400t = C5807m.m19400t(messageCache.getMsg_id(), list);
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(((AiAgentImage) list.get(0)).getUrl())) {
            createState = ImageGalleryMessage.CreateState.success;
        } else {
            createState = ImageGalleryMessage.CreateState.failed;
        }
        imageGalleryMessageM19400t.m19448z0(createState);
        return imageGalleryMessageM19400t;
    }
}
