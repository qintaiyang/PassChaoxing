package com.chaoxing.mobile.webapp.jsprotocal.course;

import ae.C0133a;
import android.app.Activity;
import com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.google.gson.C26941k;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_COURSE_LIST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23007q extends AbstractC22898a {
    public C23007q(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        List<String> listM89271e = CourseStateManager.m89269d().m89271e();
        C26941k c26941k = new C26941k();
        c26941k.m108256B("data", C0133a.m636a().m107920K(listM89271e));
        m91916q(c26941k.toString());
    }
}
