package p978u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40451j extends C40461t {

    /* renamed from: J */
    public long f147668J;

    /* renamed from: K */
    public boolean f147669K;

    /* renamed from: L */
    public volatile boolean f147670L;

    /* renamed from: M */
    public volatile boolean f147671M;

    @Override // p978u5.C40461t, p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return true;
    }

    @Override // p978u5.C40461t, p978u5.AbstractC40454m
    /* renamed from: H */
    public boolean mo164388H() {
        return true;
    }

    /* renamed from: A0 */
    public boolean m164425A0() {
        return this.f147670L;
    }

    /* renamed from: B0 */
    public void m164426B0(boolean containsThought) {
        this.f147669K = containsThought;
    }

    /* renamed from: C0 */
    public void m164427C0(boolean thoughtDisplayComplete) {
        this.f147671M = thoughtDisplayComplete;
    }

    /* renamed from: D0 */
    public void m164428D0(boolean thoughtReceiveComplete) {
        this.f147670L = thoughtReceiveComplete;
    }

    /* renamed from: E0 */
    public void m164429E0(long thoughtStartTime) {
        this.f147668J = thoughtStartTime;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: M */
    public boolean mo19405M() {
        MessageStreamState messageStreamState = this.f147680F;
        return messageStreamState == MessageStreamState.interrupt || messageStreamState == MessageStreamState.close;
    }

    @Override // p978u5.C40461t, p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        if (this.f147722I == null) {
            AiData aiData = new AiData();
            this.f147722I = aiData;
            aiData.setAnswerType(C5807m.f17075d);
        }
        return C41869a.m169307g(this.f147722I);
    }

    @Override // p978u5.C40461t, p978u5.AbstractC40454m
    /* renamed from: v0 */
    public String mo19434v0() {
        String thoughtChain = this.f147722I.getThoughtChain();
        if (!TextUtils.isEmpty(thoughtChain)) {
            thoughtChain = thoughtChain + "\n\n";
        }
        return thoughtChain + this.f147722I.getAnswer();
    }

    /* renamed from: x0 */
    public long m164430x0() {
        return this.f147668J;
    }

    /* renamed from: y0 */
    public boolean m164431y0() {
        return this.f147669K;
    }

    /* renamed from: z0 */
    public boolean m164432z0() {
        return this.f147671M;
    }

    public C40451j(AiData data) {
        super(data);
        this.f147684b = MessageType.LLM_TEXT;
        this.f147722I.setAnswerType(C5807m.f17075d);
    }
}
