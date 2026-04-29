package p978u5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.persistent.message.bean.PPTData;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40457p extends AbstractC40442a {

    /* renamed from: I */
    public final PPTData f147711I;

    /* renamed from: J */
    public int f147712J = -1;

    /* renamed from: K */
    public boolean f147713K;

    /* renamed from: L */
    public int f147714L;

    /* renamed from: M */
    public int f147715M;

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

    @NonNull
    /* renamed from: A0 */
    public PPTData m164509A0() {
        return this.f147711I;
    }

    /* renamed from: B0 */
    public void m164510B0(boolean isAutoDownload) {
        this.f147713K = isAutoDownload;
    }

    /* renamed from: C0 */
    public void m164511C0(int cloudSavingProgress) {
        this.f147715M = cloudSavingProgress;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: D */
    public boolean mo19443D(int childPosition) {
        MessageExtra messageExtra = this.f147693k;
        return messageExtra != null && TextUtils.equals(messageExtra.getCloudState(), "1");
    }

    /* renamed from: D0 */
    public void m164512D0(int createProgress) {
        this.f147714L = createProgress;
    }

    /* renamed from: E0 */
    public void m164513E0(int state) {
        this.f147712J = state;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: T */
    public void mo19444T(int childPosition, int state) {
        if (this.f147693k == null) {
            this.f147693k = new MessageExtra();
        }
        this.f147693k.setCloudState(String.valueOf(state));
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: q */
    public String mo164403q() {
        return this.f147711I.getStructure();
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        PPTData pPTData = this.f147711I;
        return pPTData != null ? C41869a.m169307g(pPTData) : "";
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: v0 */
    public String mo19434v0() {
        return this.f147711I.getStructure();
    }

    /* renamed from: w0 */
    public int m164514w0() {
        return this.f147715M;
    }

    /* renamed from: x0 */
    public int m164515x0() {
        return this.f147714L;
    }

    /* renamed from: y0 */
    public int m164516y0() {
        return this.f147712J;
    }

    /* renamed from: z0 */
    public boolean m164517z0() {
        return this.f147713K;
    }

    public C40457p(PPTData data) {
        this.f147684b = MessageType.PPT;
        this.f147711I = data == null ? new PPTData() : data;
    }
}
