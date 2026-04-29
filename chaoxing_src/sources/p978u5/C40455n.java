package p978u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;
import p777n5.C37876b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40455n extends AbstractC40442a {

    /* renamed from: I */
    public AiData f147709I;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: q */
    public String mo164403q() {
        AiData aiData = this.f147709I;
        return aiData != null ? TextUtils.isEmpty(aiData.getAnswer()) ? C37876b.m155858c() : this.f147709I.getAnswer() : "";
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        AiData aiData = this.f147709I;
        if (aiData != null) {
            return C41869a.m169307g(aiData);
        }
        return null;
    }

    /* renamed from: w0 */
    public AiData m164505w0() {
        return this.f147709I;
    }

    /* renamed from: x0 */
    public void m164506x0(AiData data) {
        this.f147709I = data;
    }

    public C40455n() {
        this.f147684b = MessageType.MICRO_APP;
    }
}
