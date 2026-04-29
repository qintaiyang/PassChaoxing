package p363u5;

import androidx.annotation.NonNull;
import com.chaoxing.aicore.coze.bean.CozeMessageData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7392u extends AbstractC7372a {

    /* renamed from: I */
    public CozeMessageData f23024I;

    /* renamed from: J */
    public long f23025J;

    /* renamed from: K */
    public boolean f23026K;

    /* renamed from: L */
    public volatile boolean f23027L;

    /* renamed from: M */
    public volatile boolean f23028M;

    @NonNull
    /* renamed from: A0 */
    public CozeMessageData m24754A0() {
        return this.f23024I;
    }

    /* renamed from: B0 */
    public void m24755B0(boolean containsThought) {
        this.f23026K = containsThought;
    }

    /* renamed from: C0 */
    public void m24756C0(boolean receiveComplete) {
        this.f23028M = receiveComplete;
    }

    /* renamed from: D0 */
    public void m24757D0(boolean thoughtDisplayComplete) {
        this.f23027L = thoughtDisplayComplete;
    }

    /* renamed from: E0 */
    public void m24758E0(long thoughtStartTime) {
        this.f23025J = thoughtStartTime;
    }

    /* renamed from: w0 */
    public long m24759w0() {
        return this.f23025J;
    }

    /* renamed from: x0 */
    public boolean m24760x0() {
        return this.f23026K;
    }

    /* renamed from: y0 */
    public boolean m24761y0() {
        return this.f23028M;
    }

    /* renamed from: z0 */
    public boolean m24762z0() {
        return this.f23027L;
    }

    public AbstractC7392u(CozeMessageData data) {
        data = data == null ? new CozeMessageData() : data;
        this.f23024I = data;
        this.f22990g = data.getId();
        this.f22991h = this.f23024I.getConversation_id();
        this.f22989f = this.f23024I.getBot_id();
    }
}
