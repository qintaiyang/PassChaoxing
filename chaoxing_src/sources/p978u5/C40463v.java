package p978u5;

import android.text.TextUtils;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40463v extends AbstractC40462u {
    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return true;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: H */
    public boolean mo164388H() {
        return true;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: M */
    public boolean mo19405M() {
        MessageStreamState messageStreamState = this.f147680F;
        return messageStreamState == MessageStreamState.interrupt || messageStreamState == MessageStreamState.close;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: q */
    public String mo164403q() {
        return this.f147723I.getContent();
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        CozeMessageData cozeMessageData = this.f147723I;
        if (cozeMessageData == null) {
            return null;
        }
        cozeMessageData.setBot_name(this.f147694l);
        return C41869a.m169307g(this.f147723I);
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: v0 */
    public String mo19434v0() {
        String reasoning_content = this.f147723I.getReasoning_content();
        if (!TextUtils.isEmpty(reasoning_content)) {
            reasoning_content = reasoning_content + "\n\n";
        }
        return reasoning_content + this.f147723I.getContent();
    }

    public C40463v(CozeMessageData data) {
        super(data);
        this.f147684b = MessageType.COZE_TEXT;
    }
}
