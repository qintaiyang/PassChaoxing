package p363u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7381j extends C7391t {

    /* renamed from: J */
    public long f22969J;

    /* renamed from: K */
    public boolean f22970K;

    /* renamed from: L */
    public volatile boolean f22971L;

    /* renamed from: M */
    public volatile boolean f22972M;

    @Override // p363u5.C7391t, p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return true;
    }

    @Override // p363u5.C7391t, p363u5.AbstractC7384m
    /* renamed from: H */
    public boolean mo24610H() {
        return true;
    }

    /* renamed from: A0 */
    public boolean m24647A0() {
        return this.f22971L;
    }

    /* renamed from: B0 */
    public void m24648B0(boolean containsThought) {
        this.f22970K = containsThought;
    }

    /* renamed from: C0 */
    public void m24649C0(boolean thoughtDisplayComplete) {
        this.f22972M = thoughtDisplayComplete;
    }

    /* renamed from: D0 */
    public void m24650D0(boolean thoughtReceiveComplete) {
        this.f22971L = thoughtReceiveComplete;
    }

    /* renamed from: E0 */
    public void m24651E0(long thoughtStartTime) {
        this.f22969J = thoughtStartTime;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: M */
    public boolean mo16145M() {
        MessageStreamState messageStreamState = this.f22981F;
        return messageStreamState == MessageStreamState.interrupt || messageStreamState == MessageStreamState.close;
    }

    @Override // p363u5.C7391t, p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        if (this.f23023I == null) {
            AiData aiData = new AiData();
            this.f23023I = aiData;
            aiData.setAnswerType(C5281m.f15348d);
        }
        return C7905a.m26119g(this.f23023I);
    }

    @Override // p363u5.C7391t, p363u5.AbstractC7384m
    /* renamed from: v0 */
    public String mo16174v0() {
        String thoughtChain = this.f23023I.getThoughtChain();
        if (!TextUtils.isEmpty(thoughtChain)) {
            thoughtChain = thoughtChain + "\n\n";
        }
        return thoughtChain + this.f23023I.getAnswer();
    }

    /* renamed from: x0 */
    public long m24652x0() {
        return this.f22969J;
    }

    /* renamed from: y0 */
    public boolean m24653y0() {
        return this.f22970K;
    }

    /* renamed from: z0 */
    public boolean m24654z0() {
        return this.f22972M;
    }

    public C7381j(AiData data) {
        super(data);
        this.f22985b = MessageType.LLM_TEXT;
        this.f23023I.setAnswerType(C5281m.f15348d);
    }
}
