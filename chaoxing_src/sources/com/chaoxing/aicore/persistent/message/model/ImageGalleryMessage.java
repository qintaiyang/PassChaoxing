package com.chaoxing.aicore.persistent.message.model;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiAgentImage;
import java.util.HashMap;
import java.util.List;
import p1145z4.C41869a;
import p978u5.AbstractC40442a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ImageGalleryMessage extends AbstractC40442a {

    /* renamed from: I */
    public List<AiAgentImage> f17092I;

    /* renamed from: J */
    public CreateState f17093J = CreateState.loading;

    /* renamed from: K */
    public int f17094K;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CreateState {
        loading,
        failed,
        success
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    /* renamed from: A0 */
    public void m19441A0(List<AiAgentImage> imageList) {
        this.f17092I = imageList;
    }

    /* renamed from: B0 */
    public void m19442B0(int progress) {
        this.f17094K = progress;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: D */
    public boolean mo19443D(int childPosition) {
        MessageExtra messageExtra = this.f147693k;
        if (messageExtra == null || messageExtra.getCloudStates() == null) {
            return false;
        }
        return TextUtils.equals(this.f147693k.getCloudStates().get(childPosition + ""), "1");
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: T */
    public void mo19444T(int childPosition, int state) {
        if (this.f147693k == null) {
            this.f147693k = new MessageExtra();
        }
        if (this.f147693k.getCloudStates() == null) {
            this.f147693k.setCloudStates(new HashMap<>());
        }
        this.f147693k.getCloudStates().put(String.valueOf(childPosition), String.valueOf(state));
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        List<AiAgentImage> list = this.f17092I;
        return list != null ? C41869a.m169307g(list) : "";
    }

    /* renamed from: w0 */
    public CreateState m19445w0() {
        return this.f17093J;
    }

    /* renamed from: x0 */
    public List<AiAgentImage> m19446x0() {
        return this.f17092I;
    }

    /* renamed from: y0 */
    public int m19447y0() {
        return this.f17094K;
    }

    /* renamed from: z0 */
    public void m19448z0(CreateState createState) {
        this.f17093J = createState;
    }

    public ImageGalleryMessage() {
        this.f147684b = MessageType.IMAGE_GALLERY;
    }
}
