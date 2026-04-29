package p363u5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.persistent.message.bean.PPTData;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7387p extends AbstractC7372a {

    /* renamed from: I */
    public final PPTData f23012I;

    /* renamed from: J */
    public int f23013J = -1;

    /* renamed from: K */
    public boolean f23014K;

    /* renamed from: L */
    public int f23015L;

    /* renamed from: M */
    public int f23016M;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: H */
    public boolean mo24610H() {
        return true;
    }

    @NonNull
    /* renamed from: A0 */
    public PPTData m24731A0() {
        return this.f23012I;
    }

    /* renamed from: B0 */
    public void m24732B0(boolean isAutoDownload) {
        this.f23014K = isAutoDownload;
    }

    /* renamed from: C0 */
    public void m24733C0(int cloudSavingProgress) {
        this.f23016M = cloudSavingProgress;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: D */
    public boolean mo16183D(int childPosition) {
        MessageExtra messageExtra = this.f22994k;
        return messageExtra != null && TextUtils.equals(messageExtra.getCloudState(), "1");
    }

    /* renamed from: D0 */
    public void m24734D0(int createProgress) {
        this.f23015L = createProgress;
    }

    /* renamed from: E0 */
    public void m24735E0(int state) {
        this.f23013J = state;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: T */
    public void mo16184T(int childPosition, int state) {
        if (this.f22994k == null) {
            this.f22994k = new MessageExtra();
        }
        this.f22994k.setCloudState(String.valueOf(state));
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: q */
    public String mo24625q() {
        return this.f23012I.getStructure();
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        PPTData pPTData = this.f23012I;
        return pPTData != null ? C7905a.m26119g(pPTData) : "";
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: v0 */
    public String mo16174v0() {
        return this.f23012I.getStructure();
    }

    /* renamed from: w0 */
    public int m24736w0() {
        return this.f23016M;
    }

    /* renamed from: x0 */
    public int m24737x0() {
        return this.f23015L;
    }

    /* renamed from: y0 */
    public int m24738y0() {
        return this.f23013J;
    }

    /* renamed from: z0 */
    public boolean m24739z0() {
        return this.f23014K;
    }

    public C7387p(PPTData data) {
        this.f22985b = MessageType.PPT;
        this.f23012I = data == null ? new PPTData() : data;
    }
}
