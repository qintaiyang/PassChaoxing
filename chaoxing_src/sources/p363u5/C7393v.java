package p363u5;

import android.text.TextUtils;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7393v extends AbstractC7392u {
    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return true;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: H */
    public boolean mo24610H() {
        return true;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: M */
    public boolean mo16145M() {
        MessageStreamState messageStreamState = this.f22981F;
        return messageStreamState == MessageStreamState.interrupt || messageStreamState == MessageStreamState.close;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: q */
    public String mo24625q() {
        return this.f23024I.getContent();
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        CozeMessageData cozeMessageData = this.f23024I;
        if (cozeMessageData == null) {
            return null;
        }
        cozeMessageData.setBot_name(this.f22995l);
        return C7905a.m26119g(this.f23024I);
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: v0 */
    public String mo16174v0() {
        String reasoning_content = this.f23024I.getReasoning_content();
        if (!TextUtils.isEmpty(reasoning_content)) {
            reasoning_content = reasoning_content + "\n\n";
        }
        return reasoning_content + this.f23024I.getContent();
    }

    public C7393v(CozeMessageData data) {
        super(data);
        this.f22985b = MessageType.COZE_TEXT;
    }
}
