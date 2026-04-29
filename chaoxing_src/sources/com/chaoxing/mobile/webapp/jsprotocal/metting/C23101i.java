package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferenceys.C11442b;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_RETURN_KETANG")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23101i extends AbstractC22898a {

    /* renamed from: k */
    public static final String f85253k = "ClientMeetingReopenJsExecutor";

    /* renamed from: l */
    public static long f85254l;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (m92620G(1000L)) {
            C6335d.m22919d().m23008u().mo22907e(f85253k, "isFastClick,return");
            return;
        }
        Activity activityM30980n = this.f84530a;
        if (activityM30980n == null || activityM30980n.isFinishing() || this.f84530a.isDestroyed()) {
            activityM30980n = C8104e.m30969l().m30980n();
        }
        if (activityM30980n == null) {
            C6335d.m22919d().m23008u().mo22907e(f85253k, "activityCurrent null");
            return;
        }
        try {
            LessonOnlineManager.m41729V3().m42197s7();
            C11442b.m43900g(activityM30980n);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f85253k, e11);
        }
    }

    public C23101i(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public boolean m92620G(long millis) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f85254l < millis) {
            return true;
        }
        f85254l = jCurrentTimeMillis;
        return false;
    }
}
