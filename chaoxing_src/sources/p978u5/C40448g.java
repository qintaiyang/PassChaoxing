package p978u5;

import android.net.Uri;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.model.MessageType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40448g extends C40461t {

    /* renamed from: J */
    public Uri f147657J;

    /* renamed from: K */
    public String f147658K;

    /* renamed from: A0 */
    public void m164402A0(Uri uri) {
        this.f147657J = uri;
    }

    @Override // p978u5.C40461t, p978u5.AbstractC40454m
    /* renamed from: q */
    public String mo164403q() {
        return this.f147658K;
    }

    /* renamed from: x0 */
    public String m164404x0() {
        return this.f147658K;
    }

    /* renamed from: y0 */
    public Uri m164405y0() {
        return this.f147657J;
    }

    /* renamed from: z0 */
    public void m164406z0(String content) {
        this.f147658K = content;
    }

    public C40448g(AiData data) {
        super(data);
        this.f147684b = MessageType.COMMEND;
    }
}
