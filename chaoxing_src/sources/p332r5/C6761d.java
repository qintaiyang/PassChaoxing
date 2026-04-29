package p332r5;

import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5281m;
import p206f5.C5844b;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.C7385n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6761d implements InterfaceC6765h {
    @Override // p332r5.InterfaceC6765h
    /* renamed from: a */
    public boolean mo16119a(AiData data) {
        if (data.getMicroApps() != null && !data.getMicroApps().isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // p332r5.InterfaceC6765h
    /* renamed from: b */
    public AbstractC7384m mo16120b(AbstractC7375d askMessage, String msgId, AiData data) {
        String robotNickname;
        C7385n c7385nM16129i = C5281m.m16129i(data);
        if (C5844b.m19697l(data.getRobotId())) {
            robotNickname = data.getRobotNickname();
        } else {
            robotNickname = null;
        }
        c7385nM16129i.m24678W(robotNickname);
        return c7385nM16129i;
    }
}
