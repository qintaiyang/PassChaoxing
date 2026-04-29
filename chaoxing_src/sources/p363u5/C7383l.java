package p363u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p287n5.C6291b;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7383l extends AbstractC7372a {

    /* renamed from: I */
    public AiData f22975I;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: q */
    public String mo24625q() {
        AiData aiData = this.f22975I;
        return aiData != null ? TextUtils.isEmpty(aiData.getAnswer()) ? C6291b.m20996c() : this.f22975I.getAnswer() : "";
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        AiData aiData = this.f22975I;
        if (aiData != null) {
            return C7905a.m26119g(aiData);
        }
        return null;
    }

    /* renamed from: w0 */
    public AiData m24659w0() {
        return this.f22975I;
    }

    /* renamed from: x0 */
    public void m24660x0(AiData data) {
        this.f22975I = data;
    }

    public C7383l() {
        this.f22985b = MessageType.MENU;
    }
}
