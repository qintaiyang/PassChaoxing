package p978u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiLocalDataNew;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;
import p777n5.C37876b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40452k extends AbstractC40442a {

    /* renamed from: I */
    public AiLocalDataNew f147672I;

    /* renamed from: J */
    public boolean f147673J;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: q */
    public String mo164403q() {
        AiLocalDataNew aiLocalDataNew = this.f147672I;
        return aiLocalDataNew != null ? TextUtils.isEmpty(aiLocalDataNew.getAnswer()) ? C37876b.m155858c() : this.f147672I.getAnswer() : "";
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        AiLocalDataNew aiLocalDataNew = this.f147672I;
        if (aiLocalDataNew != null) {
            return C41869a.m169307g(aiLocalDataNew);
        }
        return null;
    }

    /* renamed from: w0 */
    public AiLocalDataNew m164433w0() {
        return this.f147672I;
    }

    /* renamed from: x0 */
    public boolean m164434x0() {
        return this.f147673J;
    }

    /* renamed from: y0 */
    public void m164435y0(AiLocalDataNew data) {
        this.f147672I = data;
    }

    /* renamed from: z0 */
    public void m164436z0(boolean expand) {
        this.f147673J = expand;
    }

    public C40452k() {
        this.f147684b = MessageType.LOCAL;
    }
}
