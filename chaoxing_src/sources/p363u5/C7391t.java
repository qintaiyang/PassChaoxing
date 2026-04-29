package p363u5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.C5284o;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7391t extends AbstractC7372a {

    /* renamed from: I */
    public AiData f23023I;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return this.f23004u && !TextUtils.isEmpty(this.f23023I.getAnswer());
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: q */
    public String mo24625q() {
        return this.f23023I.getAnswer();
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        AiData aiData = this.f23023I;
        if (aiData != null) {
            return C7905a.m26119g(aiData);
        }
        return null;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: v0 */
    public String mo16174v0() {
        return TextUtils.equals(this.f23023I.getAnswerType(), C5281m.f15347c) ? this.f23023I.getAnswer() : "";
    }

    @NonNull
    /* renamed from: w0 */
    public AiData m24753w0() {
        return this.f23023I;
    }

    public C7391t(AiData data) {
        this.f22985b = MessageType.TEXT;
        data = data == null ? new AiData() : data;
        this.f23023I = data;
        data.setAnswerType(C5281m.f15347c);
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: H */
    public boolean mo24610H() {
        return !C5284o.m16196d(this);
    }
}
