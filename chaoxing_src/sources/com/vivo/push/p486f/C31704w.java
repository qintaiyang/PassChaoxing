package com.vivo.push.p486f;

import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.vivo.push.C31715m;
import com.vivo.push.p486f.C31702u;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31787f;
import com.vivo.push.util.C31802u;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31704w implements C31702u.a {

    /* renamed from: a */
    final /* synthetic */ RunnableC31703v f121458a;

    public C31704w(RunnableC31703v runnableC31703v) {
        this.f121458a = runnableC31703v;
    }

    @Override // com.vivo.push.p486f.C31702u.a
    /* renamed from: b */
    public final void mo127829b() {
        HashMap map = new HashMap();
        map.put(C27108b.f102096c, String.valueOf(this.f121458a.f121456b.m127723f()));
        String strMo127953a = C31723a.m127910a().m127915e().mo127953a();
        if (!TextUtils.isEmpty(strMo127953a)) {
            map.put("remoteAppId", strMo127953a);
        }
        C31787f.m128091a(2122L, (HashMap<String, String>) map);
    }

    @Override // com.vivo.push.p486f.C31702u.a
    /* renamed from: a */
    public final void mo127828a() {
        long jM127893k = C31715m.m127857a().m127893k();
        if (jM127893k < 1400 && jM127893k != 1340) {
            C31802u.m128143b("OnNotificationArrivedTask", "引擎版本太低，不支持正向展示功能，pushEngineSDKVersion：".concat(String.valueOf(jM127893k)));
            return;
        }
        HashMap map = new HashMap();
        map.put("srt", "1");
        map.put("message_id", String.valueOf(this.f121458a.f121456b.m127723f()));
        String strMo127953a = C31723a.m127910a().m127915e().mo127953a();
        if (!TextUtils.isEmpty(strMo127953a)) {
            map.put("app_id", strMo127953a);
        }
        map.put("type", "1");
        map.put("dtp", "1");
        C31787f.m128091a(6L, (HashMap<String, String>) map);
    }
}
