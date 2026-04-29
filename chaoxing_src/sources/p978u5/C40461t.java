package p978u5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5810o;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40461t extends AbstractC40442a {

    /* renamed from: I */
    public AiData f147722I;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return this.f147703u && !TextUtils.isEmpty(this.f147722I.getAnswer());
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: q */
    public String mo164403q() {
        return this.f147722I.getAnswer();
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        AiData aiData = this.f147722I;
        if (aiData != null) {
            return C41869a.m169307g(aiData);
        }
        return null;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: v0 */
    public String mo19434v0() {
        return TextUtils.equals(this.f147722I.getAnswerType(), "TEXT") ? this.f147722I.getAnswer() : "";
    }

    @NonNull
    /* renamed from: w0 */
    public AiData m164531w0() {
        return this.f147722I;
    }

    public C40461t(AiData data) {
        this.f147684b = MessageType.TEXT;
        data = data == null ? new AiData() : data;
        this.f147722I = data;
        data.setAnswerType("TEXT");
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: H */
    public boolean mo164388H() {
        return !C5810o.m19456d(this);
    }
}
