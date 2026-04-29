package p978u5;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.aicore.data.AiResourceData;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import p1145z4.C41869a;
import p777n5.C37876b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40459r extends AbstractC40442a {

    /* renamed from: I */
    public AiResourceData f147720I;

    /* renamed from: J */
    public int f147721J = -1;

    /* renamed from: A0 */
    public void m164526A0(int loadingState) {
        this.f147721J = loadingState;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        AiResourceData aiResourceData = this.f147720I;
        if (aiResourceData != null) {
            return C41869a.m169307g(aiResourceData);
        }
        return null;
    }

    /* renamed from: w0 */
    public AiResourceData m164527w0() {
        return this.f147720I;
    }

    /* renamed from: x0 */
    public int m164528x0() {
        return this.f147721J;
    }

    /* renamed from: y0 */
    public String m164529y0() {
        AiResourceData aiResourceData = this.f147720I;
        if (aiResourceData != null && aiResourceData.getDataList() != null && this.f147720I.getDataList().size() == 1) {
            AiResource resource = this.f147720I.getDataList().get(0).getResource();
            if (TextUtils.equals("100000019", resource.getResourceType()) && !TextUtils.isEmpty(resource.getSummary())) {
                return resource.getSummary();
            }
        }
        return null;
    }

    /* renamed from: z0 */
    public void m164530z0(AiResourceData data) {
        this.f147720I = data;
    }

    public C40459r() {
        this.f147684b = MessageType.RESOURCE;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return !TextUtils.isEmpty(m164529y0());
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: q */
    public String mo164403q() {
        String strM164529y0 = m164529y0();
        if (!TextUtils.isEmpty(strM164529y0)) {
            return strM164529y0;
        }
        AiResourceData aiResourceData = this.f147720I;
        if (aiResourceData != null && !TextUtils.isEmpty(aiResourceData.getAnswer())) {
            return this.f147720I.getAnswer();
        }
        return C37876b.m155858c();
    }
}
