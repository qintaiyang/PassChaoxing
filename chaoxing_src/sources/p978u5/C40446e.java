package p978u5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.data.AiAskData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40446e extends AbstractC40445d {

    /* renamed from: L */
    public final AiAskData f147653L;

    /* renamed from: M */
    public boolean f147654M;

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
    public boolean m164395C0() {
        return this.f147654M;
    }

    @NonNull
    /* renamed from: D0 */
    public AiAskData m164396D0() {
        return this.f147653L;
    }

    /* renamed from: E0 */
    public void m164397E0(boolean showEdit) {
        this.f147654M = showEdit;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        return C41869a.m169307g(this.f147653L);
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: v0 */
    public String mo19434v0() {
        return this.f147653L.getAsk();
    }

    @Override // p978u5.AbstractC40445d
    /* renamed from: w0 */
    public String mo164391w0() {
        return !TextUtils.isEmpty(this.f147650I) ? this.f147650I : this.f147653L.getAsk();
    }

    public C40446e() {
        AiAskData aiAskData = new AiAskData();
        this.f147653L = aiAskData;
        MessageType messageType = MessageType.TEXT;
        this.f147684b = messageType;
        aiAskData.setAskType(messageType.name());
    }
}
