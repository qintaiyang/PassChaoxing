package p363u5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.data.AiAskData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7376e extends AbstractC7375d {

    /* renamed from: L */
    public final AiAskData f22954L;

    /* renamed from: M */
    public boolean f22955M;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: H */
    public boolean mo24610H() {
        return true;
    }

    /* renamed from: C0 */
    public boolean m24617C0() {
        return this.f22955M;
    }

    @NonNull
    /* renamed from: D0 */
    public AiAskData m24618D0() {
        return this.f22954L;
    }

    /* renamed from: E0 */
    public void m24619E0(boolean showEdit) {
        this.f22955M = showEdit;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        return C7905a.m26119g(this.f22954L);
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: v0 */
    public String mo16174v0() {
        return this.f22954L.getAsk();
    }

    @Override // p363u5.AbstractC7375d
    /* renamed from: w0 */
    public String mo24613w0() {
        return !TextUtils.isEmpty(this.f22951I) ? this.f22951I : this.f22954L.getAsk();
    }

    public C7376e() {
        AiAskData aiAskData = new AiAskData();
        this.f22954L = aiAskData;
        MessageType messageType = MessageType.TEXT;
        this.f22985b = messageType;
        aiAskData.setAskType(messageType.name());
    }
}
