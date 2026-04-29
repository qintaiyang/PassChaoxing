package p978u5;

import androidx.annotation.NonNull;
import com.chaoxing.aicore.coze.bean.CozeMessageData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40462u extends AbstractC40442a {

    /* renamed from: I */
    public CozeMessageData f147723I;

    /* renamed from: J */
    public long f147724J;

    /* renamed from: K */
    public boolean f147725K;

    /* renamed from: L */
    public volatile boolean f147726L;

    /* renamed from: M */
    public volatile boolean f147727M;

    @NonNull
    /* renamed from: A0 */
    public CozeMessageData m164532A0() {
        return this.f147723I;
    }

    /* renamed from: B0 */
    public void m164533B0(boolean containsThought) {
        this.f147725K = containsThought;
    }

    /* renamed from: C0 */
    public void m164534C0(boolean receiveComplete) {
        this.f147727M = receiveComplete;
    }

    /* renamed from: D0 */
    public void m164535D0(boolean thoughtDisplayComplete) {
        this.f147726L = thoughtDisplayComplete;
    }

    /* renamed from: E0 */
    public void m164536E0(long thoughtStartTime) {
        this.f147724J = thoughtStartTime;
    }

    /* renamed from: w0 */
    public long m164537w0() {
        return this.f147724J;
    }

    /* renamed from: x0 */
    public boolean m164538x0() {
        return this.f147725K;
    }

    /* renamed from: y0 */
    public boolean m164539y0() {
        return this.f147727M;
    }

    /* renamed from: z0 */
    public boolean m164540z0() {
        return this.f147726L;
    }

    public AbstractC40462u(CozeMessageData data) {
        data = data == null ? new CozeMessageData() : data;
        this.f147723I = data;
        this.f147689g = data.getId();
        this.f147690h = this.f147723I.getConversation_id();
        this.f147688f = this.f147723I.getBot_id();
    }
}
