package p978u5;

import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40443b extends AbstractC40445d {

    /* renamed from: L */
    public AiAgentFile f147648L;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    /* renamed from: C0 */
    public AiAgentFile m164384C0() {
        return this.f147648L;
    }

    /* renamed from: D0 */
    public void m164385D0(AiAgentFile agentFile) {
        this.f147648L = agentFile;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        AiAgentFile aiAgentFile = this.f147648L;
        return aiAgentFile != null ? C41869a.m169307g(aiAgentFile) : "";
    }

    public C40443b() {
        this.f147684b = MessageType.AGENT_FILE;
    }
}
