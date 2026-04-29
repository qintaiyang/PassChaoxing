package p363u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiIntentListData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p287n5.C6291b;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7380i extends AbstractC7372a {

    /* renamed from: I */
    public AiIntentListData f22968I;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: q */
    public String mo24625q() {
        AiIntentListData aiIntentListData = this.f22968I;
        return aiIntentListData != null ? TextUtils.isEmpty(aiIntentListData.getAnswer()) ? C6291b.m20996c() : this.f22968I.getAnswer() : "";
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        AiIntentListData aiIntentListData = this.f22968I;
        if (aiIntentListData != null) {
            return C7905a.m26119g(aiIntentListData);
        }
        return null;
    }

    /* renamed from: w0 */
    public AiIntentListData m24645w0() {
        return this.f22968I;
    }

    /* renamed from: x0 */
    public void m24646x0(AiIntentListData data) {
        this.f22968I = data;
    }

    public C7380i() {
        this.f22985b = MessageType.INTENT_LIST;
    }
}
