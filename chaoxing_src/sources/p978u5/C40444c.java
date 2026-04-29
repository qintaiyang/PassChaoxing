package p978u5;

import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40444c extends AbstractC40445d {

    /* renamed from: L */
    public AiAgentImage f147649L;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: H */
    public boolean mo164388H() {
        return true;
    }

    /* renamed from: C0 */
    public AiAgentImage m164386C0() {
        return this.f147649L;
    }

    /* renamed from: D0 */
    public void m164387D0(AiAgentImage agentImage) {
        this.f147649L = agentImage;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        AiAgentImage aiAgentImage = this.f147649L;
        return aiAgentImage != null ? C41869a.m169307g(aiAgentImage) : "";
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: v0 */
    public String mo19434v0() {
        return "[图片]";
    }

    public C40444c() {
        this.f147684b = MessageType.AGENT_IMAGE;
    }
}
