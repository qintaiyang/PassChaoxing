package p363u5;

import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7374c extends AbstractC7375d {

    /* renamed from: L */
    public AiAgentImage f22950L;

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
    public AiAgentImage m24608C0() {
        return this.f22950L;
    }

    /* renamed from: D0 */
    public void m24609D0(AiAgentImage agentImage) {
        this.f22950L = agentImage;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        AiAgentImage aiAgentImage = this.f22950L;
        return aiAgentImage != null ? C7905a.m26119g(aiAgentImage) : "";
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: v0 */
    public String mo16174v0() {
        return "[图片]";
    }

    public C7374c() {
        this.f22985b = MessageType.AGENT_IMAGE;
    }
}
