package p363u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.model.MessageType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7390s extends C7391t {
    @Override // p363u5.C7391t, p363u5.AbstractC7384m
    /* renamed from: q */
    public String mo24625q() {
        return TextUtils.isEmpty(this.f23023I.getUrl()) ? this.f23023I.getAnswer() : "";
    }

    public C7390s(AiData data) {
        super(data);
        this.f22985b = MessageType.RICH_TEXT;
    }
}
