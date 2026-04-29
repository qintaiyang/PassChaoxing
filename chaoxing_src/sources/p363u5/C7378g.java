package p363u5;

import android.net.Uri;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.model.MessageType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7378g extends C7391t {

    /* renamed from: J */
    public Uri f22958J;

    /* renamed from: K */
    public String f22959K;

    /* renamed from: A0 */
    public void m24624A0(Uri uri) {
        this.f22958J = uri;
    }

    @Override // p363u5.C7391t, p363u5.AbstractC7384m
    /* renamed from: q */
    public String mo24625q() {
        return this.f22959K;
    }

    /* renamed from: x0 */
    public String m24626x0() {
        return this.f22959K;
    }

    /* renamed from: y0 */
    public Uri m24627y0() {
        return this.f22958J;
    }

    /* renamed from: z0 */
    public void m24628z0(String content) {
        this.f22959K = content;
    }

    public C7378g(AiData data) {
        super(data);
        this.f22985b = MessageType.COMMEND;
    }
}
