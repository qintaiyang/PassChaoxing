package com.vivo.push.p486f;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import com.vivo.push.p481b.C31636q;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.AsyncTaskC31797p;
import com.vivo.push.util.C31782ag;
import com.vivo.push.util.C31787f;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.C31803v;
import com.vivo.push.util.C31805x;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31703v implements Runnable {

    /* renamed from: a */
    final /* synthetic */ InsideNotificationItem f121455a;

    /* renamed from: b */
    final /* synthetic */ C31636q f121456b;

    /* renamed from: c */
    final /* synthetic */ C31702u f121457c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31703v(C31702u c31702u, InsideNotificationItem insideNotificationItem, C31636q c31636q) {
        this.f121457c = c31702u;
        this.f121455a = insideNotificationItem;
        this.f121456b = c31636q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int type;
        NBSRunnableInstrumentation.preRunMethod(this);
        C31702u c31702u = this.f121457c;
        NotifyArriveCallbackByUser notifyArriveCallbackByUserOnNotificationMessageArrived = ((AbstractC31673aa) c31702u).f121419b.onNotificationMessageArrived(((AbstractRunnableC31762s) c31702u).f121596a, C31803v.m128154a(this.f121455a));
        int iM127794a = this.f121457c.m127794a(notifyArriveCallbackByUserOnNotificationMessageArrived);
        if (iM127794a > 0) {
            HashMap map = new HashMap();
            map.put(C27108b.f102096c, String.valueOf(this.f121456b.m127723f()));
            String strMo127953a = C31723a.m127910a().m127915e().mo127953a();
            if (!TextUtils.isEmpty(strMo127953a)) {
                map.put("remoteAppId", strMo127953a);
            }
            map.put("clientsdkver", String.valueOf(C31782ag.m128062c(((AbstractRunnableC31762s) this.f121457c).f121596a, ((AbstractRunnableC31762s) this.f121457c).f121596a.getPackageName())));
            C31787f.m128091a(iM127794a, (HashMap<String, String>) map);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        int iM127798b = this.f121457c.m127798b();
        if (iM127798b <= 0) {
            Context context = ((AbstractRunnableC31762s) this.f121457c).f121596a;
            InsideNotificationItem insideNotificationItem = this.f121455a;
            long jM127723f = this.f121456b.m127723f();
            C31702u c31702u2 = this.f121457c;
            AsyncTaskC31797p asyncTaskC31797p = new AsyncTaskC31797p(context, insideNotificationItem, jM127723f, ((AbstractC31673aa) c31702u2).f121419b.isAllowNet(((AbstractRunnableC31762s) c31702u2).f121596a), new C31704w(this), notifyArriveCallbackByUserOnNotificationMessageArrived);
            boolean zIsShowBigPicOnMobileNet = this.f121455a.isShowBigPicOnMobileNet();
            String purePicUrl = this.f121455a.getPurePicUrl();
            if (TextUtils.isEmpty(purePicUrl)) {
                purePicUrl = this.f121455a.getCoverUrl();
            }
            if (!TextUtils.isEmpty(purePicUrl)) {
                C31802u.m128148c("OnNotificationArrivedTask", "showCode=".concat(String.valueOf(zIsShowBigPicOnMobileNet)));
                if (!zIsShowBigPicOnMobileNet) {
                    C31802u.m128139a(((AbstractRunnableC31762s) this.f121457c).f121596a, "mobile net unshow");
                    NetworkInfo networkInfoM128157a = C31805x.m128157a(((AbstractRunnableC31762s) this.f121457c).f121596a);
                    if (networkInfoM128157a != null && networkInfoM128157a.getState() == NetworkInfo.State.CONNECTED && (type = networkInfoM128157a.getType()) != 1 && type == 0) {
                        this.f121455a.clearCoverUrl();
                        this.f121455a.clearPurePicUrl();
                        purePicUrl = null;
                    }
                } else {
                    C31802u.m128139a(((AbstractRunnableC31762s) this.f121457c).f121596a, "mobile net show");
                }
            }
            asyncTaskC31797p.execute(this.f121455a.getIconUrl(), purePicUrl);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        C31802u.m128143b("OnNotificationArrivedTask", "pkg name : " + ((AbstractRunnableC31762s) this.f121457c).f121596a.getPackageName() + " notify channel switch is " + iM127798b);
        C31802u.m128145b(((AbstractRunnableC31762s) this.f121457c).f121596a, "允许通知开关或者推送通知渠道开关关闭，导致通知无法展示，请到设置页打开应用通知开关 ".concat(String.valueOf(iM127798b)));
        HashMap map2 = new HashMap();
        map2.put(C27108b.f102096c, String.valueOf(this.f121456b.m127723f()));
        String strMo127953a2 = C31723a.m127910a().m127915e().mo127953a();
        if (!TextUtils.isEmpty(strMo127953a2)) {
            map2.put("remoteAppId", strMo127953a2);
        }
        C31787f.m128091a(iM127798b, (HashMap<String, String>) map2);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
