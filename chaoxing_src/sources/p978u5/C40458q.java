package p978u5;

import com.chaoxing.aicore.persistent.message.model.MessageType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40458q extends AbstractC40442a {

    /* renamed from: I */
    public int f147716I = 0;

    /* renamed from: J */
    public int f147717J = 0;

    /* renamed from: K */
    public int f147718K = -1;

    /* renamed from: L */
    public boolean f147719L;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: M */
    public boolean mo19405M() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        return null;
    }

    /* renamed from: A0 */
    public void m164518A0(int loadingState) {
        this.f147716I = loadingState;
    }

    /* renamed from: B0 */
    public void m164519B0(int maxStep) {
        this.f147718K = maxStep;
    }

    /* renamed from: C0 */
    public void m164520C0(boolean realProcess) {
        this.f147719L = realProcess;
    }

    /* renamed from: D0 */
    public void m164521D0(int step) {
        this.f147717J = step;
    }

    /* renamed from: w0 */
    public int m164522w0() {
        return this.f147716I;
    }

    /* renamed from: x0 */
    public int m164523x0() {
        return this.f147718K;
    }

    /* renamed from: y0 */
    public int m164524y0() {
        return this.f147717J;
    }

    /* renamed from: z0 */
    public boolean m164525z0() {
        return this.f147719L;
    }

    public C40458q() {
        this.f147684b = MessageType.ANSWER_AI_RECOMMEND_WAIT;
    }
}
