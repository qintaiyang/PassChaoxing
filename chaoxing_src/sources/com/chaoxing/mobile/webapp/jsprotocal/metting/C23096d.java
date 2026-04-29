package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_KETANGDUMPLOGS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23096d extends AbstractC22898a {
    public C23096d(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (LessonOnlineManager.m41732W3(m91909j()).m42105i3() != null) {
            LessonOnlineManager.m41732W3(m91909j()).m41980T8(this.f84533d);
            LessonOnlineManager.m41732W3(m91909j()).m42105i3().m43199z();
        } else if (LessonOnlineManager.m41732W3(m91909j()).m41840C4() != null) {
            LessonOnlineManager.m41732W3(m91909j()).m41980T8(this.f84533d);
            LessonOnlineManager.m41732W3(m91909j()).m41840C4().m43509h0();
        }
    }
}
