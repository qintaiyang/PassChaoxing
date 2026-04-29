package p363u5;

import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7377f extends AbstractC7372a {

    /* renamed from: I */
    public AiCmdData f22956I;

    /* renamed from: J */
    public boolean f22957J = true;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: M */
    public boolean mo16145M() {
        return this.f22957J;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        AiCmdData aiCmdData = this.f22956I;
        return aiCmdData != null ? C7905a.m26119g(aiCmdData) : "";
    }

    /* renamed from: w0 */
    public AiCmdData m24620w0() {
        return this.f22956I;
    }

    /* renamed from: x0 */
    public boolean m24621x0() {
        return this.f22957J;
    }

    /* renamed from: y0 */
    public void m24622y0(AiCmdData data) {
        this.f22956I = data;
    }

    /* renamed from: z0 */
    public void m24623z0(boolean isDisplay) {
        this.f22957J = isDisplay;
    }

    public C7377f() {
        this.f22985b = MessageType.CMD;
    }
}
