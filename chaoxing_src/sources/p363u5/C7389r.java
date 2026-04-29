package p363u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.aicore.data.AiResourceData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p287n5.C6291b;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7389r extends AbstractC7372a {

    /* renamed from: I */
    public AiResourceData f23021I;

    /* renamed from: J */
    public int f23022J = -1;

    /* renamed from: A0 */
    public void m24748A0(int loadingState) {
        this.f23022J = loadingState;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        AiResourceData aiResourceData = this.f23021I;
        if (aiResourceData != null) {
            return C7905a.m26119g(aiResourceData);
        }
        return null;
    }

    /* renamed from: w0 */
    public AiResourceData m24749w0() {
        return this.f23021I;
    }

    /* renamed from: x0 */
    public int m24750x0() {
        return this.f23022J;
    }

    /* renamed from: y0 */
    public String m24751y0() {
        AiResourceData aiResourceData = this.f23021I;
        if (aiResourceData != null && aiResourceData.getDataList() != null && this.f23021I.getDataList().size() == 1) {
            AiResource resource = this.f23021I.getDataList().get(0).getResource();
            if (TextUtils.equals(AiResource.RESOURCE_CATA_CLOUND_DISK, resource.getResourceType()) && !TextUtils.isEmpty(resource.getSummary())) {
                return resource.getSummary();
            }
        }
        return null;
    }

    /* renamed from: z0 */
    public void m24752z0(AiResourceData data) {
        this.f23021I = data;
    }

    public C7389r() {
        this.f22985b = MessageType.RESOURCE;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return !TextUtils.isEmpty(m24751y0());
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: q */
    public String mo24625q() {
        String strM24751y0 = m24751y0();
        if (!TextUtils.isEmpty(strM24751y0)) {
            return strM24751y0;
        }
        AiResourceData aiResourceData = this.f23021I;
        if (aiResourceData != null && !TextUtils.isEmpty(aiResourceData.getAnswer())) {
            return this.f23021I.getAnswer();
        }
        return C6291b.m20996c();
    }
}
