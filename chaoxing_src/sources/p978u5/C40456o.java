package p978u5;

import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import java.util.List;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40456o extends AbstractC40442a {

    /* renamed from: I */
    public List<AiNoticeCache> f147710I;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        List<AiNoticeCache> list = this.f147710I;
        return list != null ? C41869a.m169307g(list) : "";
    }

    /* renamed from: w0 */
    public List<AiNoticeCache> m164507w0() {
        return this.f147710I;
    }

    /* renamed from: x0 */
    public void m164508x0(List<AiNoticeCache> dataList) {
        this.f147710I = dataList;
    }

    public C40456o() {
        this.f147684b = MessageType.NOTIFY;
    }
}
