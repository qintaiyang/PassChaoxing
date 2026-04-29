package p910r5;

import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5807m;
import p566f5.C32966b;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40455n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39447d implements InterfaceC39451h {
    @Override // p910r5.InterfaceC39451h
    /* renamed from: a */
    public boolean mo19379a(AiData data) {
        if (data.getMicroApps() != null && !data.getMicroApps().isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // p910r5.InterfaceC39451h
    /* renamed from: b */
    public AbstractC40454m mo19380b(AbstractC40445d askMessage, String msgId, AiData data) {
        String robotNickname;
        C40455n c40455nM19389i = C5807m.m19389i(data);
        if (C32966b.m134026l(data.getRobotId())) {
            robotNickname = data.getRobotNickname();
        } else {
            robotNickname = null;
        }
        c40455nM19389i.m164456W(robotNickname);
        return c40455nM19389i;
    }
}
