package p978u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.model.MessageType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40460s extends C40461t {
    @Override // p978u5.C40461t, p978u5.AbstractC40454m
    /* renamed from: q */
    public String mo164403q() {
        return TextUtils.isEmpty(this.f147722I.getUrl()) ? this.f147722I.getAnswer() : "";
    }

    public C40460s(AiData data) {
        super(data);
        this.f147684b = MessageType.RICH_TEXT;
    }
}
