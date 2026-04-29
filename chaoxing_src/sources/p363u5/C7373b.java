package p363u5;

import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7373b extends AbstractC7375d {

    /* renamed from: L */
    public AiAgentFile f22949L;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    /* renamed from: C0 */
    public AiAgentFile m24606C0() {
        return this.f22949L;
    }

    /* renamed from: D0 */
    public void m24607D0(AiAgentFile agentFile) {
        this.f22949L = agentFile;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        AiAgentFile aiAgentFile = this.f22949L;
        return aiAgentFile != null ? C7905a.m26119g(aiAgentFile) : "";
    }

    public C7373b() {
        this.f22985b = MessageType.AGENT_FILE;
    }
}
