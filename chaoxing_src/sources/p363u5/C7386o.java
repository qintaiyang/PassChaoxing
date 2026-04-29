package p363u5;

import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import java.util.List;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7386o extends AbstractC7372a {

    /* renamed from: I */
    public List<AiNoticeCache> f23011I;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() {
        List<AiNoticeCache> list = this.f23011I;
        return list != null ? C7905a.m26119g(list) : "";
    }

    /* renamed from: w0 */
    public List<AiNoticeCache> m24729w0() {
        return this.f23011I;
    }

    /* renamed from: x0 */
    public void m24730x0(List<AiNoticeCache> dataList) {
        this.f23011I = dataList;
    }

    public C7386o() {
        this.f22985b = MessageType.NOTIFY;
    }
}
