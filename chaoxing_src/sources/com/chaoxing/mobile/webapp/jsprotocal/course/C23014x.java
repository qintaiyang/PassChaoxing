package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.bean.ChapterDetails;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_COURSE_KNOWLEDGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23014x extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.x$a */
    public class a implements Observer<Course> {

        /* renamed from: a */
        public final /* synthetic */ ChapterDetails f84926a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.x$a$a, reason: collision with other inner class name */
        public class C42157a implements Observer<Course> {
            public C42157a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable Course course) {
                if (course == null || C26119y.m106919e0(C23014x.this.f84530a)) {
                    return;
                }
                course.isMirror = a.this.f84926a.getIsMirror();
                Intent intent = new Intent(C23014x.this.f84530a, (Class<?>) ChapterDetailActivity.class);
                if (a.this.f84926a.getActiveIndex() <= a.this.f84926a.getChapterList().size() - 1) {
                    intent.putExtra("knowledgeId", a.this.f84926a.getChapterList().get(a.this.f84926a.getActiveIndex()).getId());
                }
                intent.putExtra("courseId", course.f23564id);
                intent.putExtra("comefrom", "teacher");
                intent.putExtra("isMirror", course.isMirror);
                C23014x.this.f84530a.startActivity(intent);
            }
        }

        public a(final ChapterDetails val$chapterDetails) {
            this.f84926a = val$chapterDetails;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            Course course2 = new Course();
            course2.f23564id = this.f84926a.getId();
            C6932e.m25629k(C23014x.this.f84530a, course2.f23564id, C23014x.this.m91910k(), new C42157a());
        }
    }

    /* renamed from: K */
    public final void m92355K(ChapterDetails chapterDetails) {
        Course course = new Course();
        course.f23564id = chapterDetails.getId();
        course.isMirror = chapterDetails.getIsMirror();
        course.fid = chapterDetails.getFid();
        C6932e.m25631m(m91909j(), course.f23564id, course.fid, course.isMirror, m91910k(), false, new a(chapterDetails));
    }

    public C23014x(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        ChapterDetails chapterDetails;
        if (!C26117w.m106867s(value) && (chapterDetails = (ChapterDetails) C41243d.m166798a().m107935r(value, ChapterDetails.class)) != null && chapterDetails.getChapterList() != null && !chapterDetails.getChapterList().isEmpty()) {
            m92355K(chapterDetails);
        }
    }
}
