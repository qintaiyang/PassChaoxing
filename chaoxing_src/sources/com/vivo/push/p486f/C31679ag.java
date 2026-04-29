package com.vivo.push.p486f;

import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31715m;
import com.vivo.push.p481b.C31640u;
import com.vivo.push.p481b.C31643x;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31782ag;
import com.vivo.push.util.C31787f;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.ag */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31679ag extends AbstractC31673aa {
    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) {
        C31640u c31640u = (C31640u) abstractC31808v;
        if (C31715m.m127857a().m127889g() && !m127797a(C31782ag.m128063c(this.f121596a), c31640u.m127722e(), c31640u.m127724g())) {
            C31802u.m128151d("OnUndoMsgTask", " vertify msg is error ");
            C31643x c31643x = new C31643x(1021L);
            HashMap<String, String> map = new HashMap<>();
            map.put(C27108b.f102096c, String.valueOf(c31640u.m127723f()));
            String strMo127953a = C31723a.m127910a().m127915e().mo127953a();
            if (!TextUtils.isEmpty(strMo127953a)) {
                map.put("remoteAppId", strMo127953a);
            }
            c31643x.m127727a(map);
            C31715m.m127857a().m127873a(c31643x);
            return;
        }
        boolean zRepealNotifyById = NotifyAdapterUtil.repealNotifyById(this.f121596a, c31640u.m127721d());
        C31802u.m128151d("OnUndoMsgTask", "undo message " + c31640u.m127721d() + ", " + zRepealNotifyById);
        if (zRepealNotifyById) {
            C31802u.m128145b(this.f121596a, "回收client通知成功, 上报埋点 1031, messageId = " + c31640u.m127721d());
            C31787f.m128090a(c31640u.m127721d(), 1031L);
            return;
        }
        C31802u.m128151d("OnUndoMsgTask", "undo message fail，messageId = " + c31640u.m127721d());
        C31802u.m128150c(this.f121596a, "回收client通知失败，messageId = " + c31640u.m127721d());
    }

    public C31679ag(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
