package com.chaoxing.mobile.fanya.persistence;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.bean.AIAssistantImage;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.chaoxing.mobile.course.bean.ResponseStatus;
import com.chaoxing.mobile.course.bean.TimeTipGreeting;
import com.chaoxing.mobile.course.bean.ZhiBoStatus;
import com.chaoxing.mobile.course.curriculum.bean.ChaoXingClass;
import com.chaoxing.mobile.course.curriculum.bean.TecentMeeting;
import com.chaoxing.mobile.courseschedule.InterfaceC12011b;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.model.HasPermissionTeacherAndType;
import com.chaoxing.mobile.webapp.bean.CourseBottomPanel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.ResponseBody;
import p684jg.InterfaceC35144c;
import p746lm.InterfaceC37476b;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.persistence.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12310d {

    /* renamed from: a */
    public Context f42281a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.d$a */
    public class a extends AbstractC33340c<Result> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            Result result = new Result();
            result.setRawData(responseBody.string());
            DataParser.parseObject(C12310d.this.f42281a, result, ClassTask.class);
            return result;
        }
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m47524b(String courseId, String clazzId, String chapterData) {
        return ((InterfaceC37476b) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, "https://study-api.chaoxing.com/").m160426g(InterfaceC37476b.class)).m154034a(courseId, clazzId, chapterData);
    }

    /* renamed from: c */
    public LiveData<C32518b<String>> m47525c(String puid, String lessonId, String lessonConfigUuid, String courseNoteCid, String curriculumId) {
        InterfaceC12011b interfaceC12011b = (InterfaceC12011b) C32535s.m132434f(InterfaceC12011b.f41301a).m160426g(InterfaceC12011b.class);
        if (TextUtils.isEmpty(curriculumId)) {
            curriculumId = "";
        }
        return interfaceC12011b.m46277a(puid, lessonId, lessonConfigUuid, courseNoteCid, curriculumId);
    }

    /* renamed from: d */
    public LiveData<C32518b<DataModel<String>>> m47526d(String puid, String fid) {
        return ((InterfaceC12011b) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC12011b.class)).m46284h(puid, fid);
    }

    /* renamed from: e */
    public LiveData<C32518b<DataModel<ChaoXingClass>>> m47527e(String courseId, String classId, String className, String puid) {
        return ((InterfaceC12011b) C32535s.m132434f(InterfaceC12011b.f41301a).m160426g(InterfaceC12011b.class)).m46287k(courseId, classId, className, puid);
    }

    /* renamed from: f */
    public LiveData<C32518b<DataModel<TecentMeeting>>> m47528f(String className, String puid) {
        return ((InterfaceC12011b) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC12011b.class)).m46283g(1, className, puid, System.currentTimeMillis() / 1000, (System.currentTimeMillis() + 86400000) / 1000, AccountManager.m97946E().m97969F().getFid());
    }

    /* renamed from: g */
    public LiveData<C32518b<String>> m47529g(String puid, String lessonId, String lessonConfigUuid, String location, String onlineLocation, String meetCode, int updateLocationType, String curriculumId) {
        return ((InterfaceC12011b) C32535s.m132434f(InterfaceC12011b.f41301a).m160426g(InterfaceC12011b.class)).m46279c(puid, lessonId, lessonConfigUuid, location, onlineLocation, meetCode, updateLocationType, TextUtils.isEmpty(curriculumId) ? "" : curriculumId);
    }

    /* renamed from: h */
    public LiveData<C32518b<String>> m47530h(String puid, String lessonId, String lessonConfigUuid, String teachPlanPPTObjectId, String teachPlanId, String teachPlanName, String curriculumId) {
        return ((InterfaceC12011b) C32535s.m132434f(InterfaceC12011b.f41301a).m160426g(InterfaceC12011b.class)).m46286j(puid, lessonId, lessonConfigUuid, teachPlanPPTObjectId, teachPlanId, teachPlanName, TextUtils.isEmpty(curriculumId) ? "" : curriculumId);
    }

    /* renamed from: i */
    public LiveData<C32518b<DataModel<CourseBottomPanel>>> m47531i(String courseId, String clazzId, String mappingCourse) {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35144c.class)).m139431r(courseId, clazzId, mappingCourse);
    }

    /* renamed from: j */
    public LiveData<C32518b<ResponseStatus<AIAssistantImage>>> m47532j(String unitId, String courseId, String enc) {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125886a, InterfaceC35144c.f132709a).m160426g(InterfaceC35144c.class)).m139432s(unitId, courseId, enc);
    }

    /* renamed from: k */
    public LiveData<C32518b<DataModel<HasPermissionTeacherAndType>>> m47533k(String fid, String courseId) {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146621k).m160426g(InterfaceC35144c.class)).m139427n(fid, courseId, "COURSEID", "courseId");
    }

    /* renamed from: l */
    public LiveData<C32518b<ResponseStatus<AIAssistantImage>>> m47534l(String unitId, String mirrorCourseId, String enc) {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125886a, InterfaceC35144c.f132709a).m160426g(InterfaceC35144c.class)).m139407F(unitId, mirrorCourseId, enc);
    }

    /* renamed from: m */
    public LiveData<C32518b<ResponseStatus<TimeTipGreeting>>> m47535m() {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125886a, InterfaceC35144c.f132709a).m160426g(InterfaceC35144c.class)).m139418e();
    }

    /* renamed from: n */
    public LiveData<C32518b<DataModel<CourseBottomPanel>>> m47536n(String courseId, String clazzId) {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35144c.class)).m139437x(courseId, clazzId);
    }

    /* renamed from: o */
    public LiveData<C32518b<ResponseStatus<TimeTipGreeting>>> m47537o() {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125886a, InterfaceC35144c.f132709a).m160426g(InterfaceC35144c.class)).m139419f();
    }

    /* renamed from: p */
    public LiveData<C32518b<TMsg<Curriculum>>> m47538p(String puid, String lessonConfigUuid, String lessonId, String curriculumId) {
        InterfaceC12011b interfaceC12011b = (InterfaceC12011b) C32535s.m132434f(InterfaceC12011b.f41301a).m160426g(InterfaceC12011b.class);
        if (TextUtils.isEmpty(curriculumId)) {
            curriculumId = "";
        }
        return interfaceC12011b.m46282f(puid, lessonConfigUuid, lessonId, curriculumId);
    }

    /* renamed from: q */
    public LiveData<C32518b<DataModel<ZhiBoStatus>>> m47539q(String lessonConfigUuid, String lessonId, String curriculumId) {
        InterfaceC12011b interfaceC12011b = (InterfaceC12011b) C32535s.m132434f(InterfaceC12011b.f41301a).m160426g(InterfaceC12011b.class);
        if (TextUtils.isEmpty(curriculumId)) {
            curriculumId = "";
        }
        return interfaceC12011b.m46278b(lessonConfigUuid, lessonId, curriculumId);
    }

    /* renamed from: r */
    public LiveData<C32518b<DataModel>> m47540r(HashMap<String, String> map) {
        return ((InterfaceC12011b) C32535s.m132434f(InterfaceC12011b.f41301a).m160426g(InterfaceC12011b.class)).m46285i(map);
    }

    public C12310d(Context context) {
        this.f42281a = context;
    }
}
