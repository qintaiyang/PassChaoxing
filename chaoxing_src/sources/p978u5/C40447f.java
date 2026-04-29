package p978u5;

import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40447f extends AbstractC40442a {

    /* renamed from: I */
    public AiCmdData f147655I;

    /* renamed from: J */
    public boolean f147656J = true;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: M */
    public boolean mo19405M() {
        return this.f147656J;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        AiCmdData aiCmdData = this.f147655I;
        return aiCmdData != null ? C41869a.m169307g(aiCmdData) : "";
    }

    /* renamed from: w0 */
    public AiCmdData m164398w0() {
        return this.f147655I;
    }

    /* renamed from: x0 */
    public boolean m164399x0() {
        return this.f147656J;
    }

    /* renamed from: y0 */
    public void m164400y0(AiCmdData data) {
        this.f147655I = data;
    }

    /* renamed from: z0 */
    public void m164401z0(boolean isDisplay) {
        this.f147656J = isDisplay;
    }

    public C40447f() {
        this.f147684b = MessageType.CMD;
    }
}
