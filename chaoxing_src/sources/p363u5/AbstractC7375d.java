package p363u5;

import android.text.TextUtils;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.C5281m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7375d extends AbstractC7384m {

    /* renamed from: I */
    public String f22951I;

    /* renamed from: J */
    public boolean f22952J;

    /* renamed from: K */
    public boolean f22953K;

    /* renamed from: A0 */
    public void m24611A0(String question) {
        this.f22951I = question;
    }

    /* renamed from: B0 */
    public void m24612B0(boolean relWithPre) {
        this.f22952J = relWithPre;
    }

    /* renamed from: w0 */
    public String mo24613w0() {
        return TextUtils.isEmpty(this.f22951I) ? "" : this.f22951I;
    }

    /* renamed from: x0 */
    public boolean m24614x0() {
        return this.f22953K;
    }

    /* renamed from: y0 */
    public boolean m24615y0() {
        return this.f22952J;
    }

    /* renamed from: z0 */
    public void m24616z0(boolean json) {
        this.f22953K = json;
    }

    public AbstractC7375d() {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        this.f22986c = TextUtils.isEmpty(uid) ? C5281m.f15346b : uid;
        this.f22987d = C5281m.f15345a;
    }
}
