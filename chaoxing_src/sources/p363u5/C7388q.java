package p363u5;

import com.chaoxing.aicore.persistent.message.model.MessageType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7388q extends AbstractC7372a {

    /* renamed from: I */
    public int f23017I = 0;

    /* renamed from: J */
    public int f23018J = 0;

    /* renamed from: K */
    public int f23019K = -1;

    /* renamed from: L */
    public boolean f23020L;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: M */
    public boolean mo16145M() {
        return false;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        return null;
    }

    /* renamed from: A0 */
    public void m24740A0(int loadingState) {
        this.f23017I = loadingState;
    }

    /* renamed from: B0 */
    public void m24741B0(int maxStep) {
        this.f23019K = maxStep;
    }

    /* renamed from: C0 */
    public void m24742C0(boolean realProcess) {
        this.f23020L = realProcess;
    }

    /* renamed from: D0 */
    public void m24743D0(int step) {
        this.f23018J = step;
    }

    /* renamed from: w0 */
    public int m24744w0() {
        return this.f23017I;
    }

    /* renamed from: x0 */
    public int m24745x0() {
        return this.f23019K;
    }

    /* renamed from: y0 */
    public int m24746y0() {
        return this.f23018J;
    }

    /* renamed from: z0 */
    public boolean m24747z0() {
        return this.f23020L;
    }

    public C7388q() {
        this.f22985b = MessageType.ANSWER_AI_RECOMMEND_WAIT;
    }
}
