package p978u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiIntentListData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;
import p777n5.C37876b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40450i extends AbstractC40442a {

    /* renamed from: I */
    public AiIntentListData f147667I;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: q */
    public String mo164403q() {
        AiIntentListData aiIntentListData = this.f147667I;
        return aiIntentListData != null ? TextUtils.isEmpty(aiIntentListData.getAnswer()) ? C37876b.m155858c() : this.f147667I.getAnswer() : "";
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        AiIntentListData aiIntentListData = this.f147667I;
        if (aiIntentListData != null) {
            return C41869a.m169307g(aiIntentListData);
        }
        return null;
    }

    /* renamed from: w0 */
    public AiIntentListData m164423w0() {
        return this.f147667I;
    }

    /* renamed from: x0 */
    public void m164424x0(AiIntentListData data) {
        this.f147667I = data;
    }

    public C40450i() {
        this.f147684b = MessageType.INTENT_LIST;
    }
}
