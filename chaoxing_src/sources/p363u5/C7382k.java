package p363u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiLocalDataNew;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p287n5.C6291b;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7382k extends AbstractC7372a {

    /* renamed from: I */
    public AiLocalDataNew f22973I;

    /* renamed from: J */
    public boolean f22974J;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: q */
    public String mo24625q() {
        AiLocalDataNew aiLocalDataNew = this.f22973I;
        return aiLocalDataNew != null ? TextUtils.isEmpty(aiLocalDataNew.getAnswer()) ? C6291b.m20996c() : this.f22973I.getAnswer() : "";
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        AiLocalDataNew aiLocalDataNew = this.f22973I;
        if (aiLocalDataNew != null) {
            return C7905a.m26119g(aiLocalDataNew);
        }
        return null;
    }

    /* renamed from: w0 */
    public AiLocalDataNew m24655w0() {
        return this.f22973I;
    }

    /* renamed from: x0 */
    public boolean m24656x0() {
        return this.f22974J;
    }

    /* renamed from: y0 */
    public void m24657y0(AiLocalDataNew data) {
        this.f22973I = data;
    }

    /* renamed from: z0 */
    public void m24658z0(boolean expand) {
        this.f22974J = expand;
    }

    public C7382k() {
        this.f22985b = MessageType.LOCAL;
    }
}
