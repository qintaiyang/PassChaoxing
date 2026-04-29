package com.vivo.push.p486f;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31715m;
import com.vivo.push.C31766t;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.p481b.C31627h;
import com.vivo.push.p481b.C31636q;
import com.vivo.push.p481b.C31643x;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31782ag;
import com.vivo.push.util.C31787f;
import com.vivo.push.util.C31802u;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31702u extends AbstractC31673aa {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.vivo.push.f.u$a */
    public interface a {
        /* renamed from: a */
        void mo127828a();

        /* renamed from: b */
        void mo127829b();
    }

    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) {
        if (abstractC31808v == null) {
            C31802u.m128134a("OnNotificationArrivedTask", "command is null");
            return;
        }
        boolean zIsEnablePush = ClientConfigManagerImpl.getInstance(this.f121596a).isEnablePush();
        C31636q c31636q = (C31636q) abstractC31808v;
        Context context = this.f121596a;
        if (!C31776aa.m128030d(context, context.getPackageName())) {
            C31643x c31643x = new C31643x(2101L);
            HashMap<String, String> map = new HashMap<>();
            map.put(C27108b.f102096c, String.valueOf(c31636q.m127723f()));
            String strMo127953a = C31723a.m127910a().m127915e().mo127953a();
            if (!TextUtils.isEmpty(strMo127953a)) {
                map.put("remoteAppId", strMo127953a);
            }
            c31643x.m127727a(map);
            C31715m.m127857a().m127873a(c31643x);
            return;
        }
        C31715m.m127857a().m127873a(new C31627h(String.valueOf(c31636q.m127723f())));
        C31802u.m128151d("OnNotificationArrivedTask", "PushMessageReceiver " + this.f121596a.getPackageName() + " isEnablePush :" + zIsEnablePush);
        if (!zIsEnablePush) {
            C31643x c31643x2 = new C31643x(1020L);
            HashMap<String, String> map2 = new HashMap<>();
            map2.put(C27108b.f102096c, String.valueOf(c31636q.m127723f()));
            String strMo127953a2 = C31723a.m127910a().m127915e().mo127953a();
            if (!TextUtils.isEmpty(strMo127953a2)) {
                map2.put("remoteAppId", strMo127953a2);
            }
            c31643x2.m127727a(map2);
            C31715m.m127857a().m127873a(c31643x2);
            return;
        }
        if (C31715m.m127857a().m127889g() && !m127797a(C31782ag.m128063c(this.f121596a), c31636q.m127716e(), c31636q.m127724g())) {
            C31643x c31643x3 = new C31643x(1021L);
            HashMap<String, String> map3 = new HashMap<>();
            map3.put(C27108b.f102096c, String.valueOf(c31636q.m127723f()));
            String strMo127953a3 = C31723a.m127910a().m127915e().mo127953a();
            if (!TextUtils.isEmpty(strMo127953a3)) {
                map3.put("remoteAppId", strMo127953a3);
            }
            c31643x3.m127727a(map3);
            C31715m.m127857a().m127873a(c31643x3);
            return;
        }
        InsideNotificationItem insideNotificationItemM127715d = c31636q.m127715d();
        if (insideNotificationItemM127715d == null) {
            C31802u.m128134a("OnNotificationArrivedTask", "notify is null");
            C31802u.m128150c(this.f121596a, "通知内容为空，" + c31636q.m127723f());
            C31787f.m128090a(c31636q.m127723f(), 1027L);
            return;
        }
        C31802u.m128151d("OnNotificationArrivedTask", "tragetType is " + insideNotificationItemM127715d.getTargetType() + " ; target is " + insideNotificationItemM127715d.getTragetContent());
        C31766t.m128012c(new RunnableC31703v(this, insideNotificationItemM127715d, c31636q));
    }

    public C31702u(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
