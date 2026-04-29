package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.os.Bundle;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.courseschedule.p226ui.CourseScheduleFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CURRICULUM")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23263r extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C8107h.m31046a(this.f84530a, CourseScheduleFragment.class, new Bundle());
    }

    public C23263r(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
