package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.opencourse.CourseInfoBean;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "FORWORD_COURSE_INFO")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23006p extends AbstractC22898a {
    public C23006p(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        CourseInfoBean courseInfoBean = (CourseInfoBean) C41243d.m166798a().m107935r(value, CourseInfoBean.class);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(21);
        sourceData.setCourseInfoBean(courseInfoBean);
        C13449m.m51823M(this.f84530a, sourceData);
    }
}
