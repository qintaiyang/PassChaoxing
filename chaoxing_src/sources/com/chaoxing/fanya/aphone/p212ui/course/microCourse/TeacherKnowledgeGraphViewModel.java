package com.chaoxing.fanya.aphone.p212ui.course.microCourse;

import android.app.Application;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.TeacherKnowledgeGraphActivity;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.data.KnowledgeGraphNode;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import de.C32518b;
import kotlin.jvm.internal.C35645f0;
import ml.C37768e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p678j9.C35109t;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class TeacherKnowledgeGraphViewModel extends AndroidViewModel {

    /* renamed from: a */
    public TeacherKnowledgeGraphActivity.Params f23400a;

    /* renamed from: b */
    @NotNull
    public MediatorLiveData<CourseAuthority> f23401b;

    /* renamed from: c */
    @NotNull
    public MediatorLiveData<String> f23402c;

    /* renamed from: d */
    @NotNull
    public MediatorLiveData<KnowledgeGraphNode> f23403d;

    /* renamed from: e */
    public C37768e f23404e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeacherKnowledgeGraphViewModel(@NotNull Application application) {
        super(application);
        C35645f0.m144276p(application, "application");
        this.f23401b = new MediatorLiveData<>();
        this.f23402c = new MediatorLiveData<>();
        this.f23403d = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static final void m27379i(TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel, LiveData liveData, C32518b c32518b) {
        CourseAuthority courseAuthority = new CourseAuthority();
        if (c32518b.m132375f()) {
            return;
        }
        if (!c32518b.m132376g()) {
            if (c32518b.m132373d()) {
                courseAuthority.setPhoneCourseData(1);
                courseAuthority.setPhoneChapter(1);
                courseAuthority.setPhoneExam(1);
                courseAuthority.setPhoneDiscuss(1);
                courseAuthority.setPhoneLearningRecord(1);
                courseAuthority.setPhoneMore(1);
                courseAuthority.setPhoneTask(1);
                courseAuthority.setPhoneWork(1);
                courseAuthority.setPhoneWrongQuestion(1);
                courseAuthority.setShowSelfTest(1);
                teacherKnowledgeGraphViewModel.f23401b.postValue(courseAuthority);
                return;
            }
            return;
        }
        teacherKnowledgeGraphViewModel.f23401b.removeSource(liveData);
        T t11 = c32518b.f125855c;
        if (t11 != 0) {
            C35645f0.m144273m(t11);
            teacherKnowledgeGraphViewModel.f23401b.postValue((CourseAuthority) t11);
            return;
        }
        courseAuthority.setPhoneCourseData(1);
        courseAuthority.setPhoneChapter(1);
        courseAuthority.setPhoneExam(1);
        courseAuthority.setPhoneDiscuss(1);
        courseAuthority.setPhoneLearningRecord(1);
        courseAuthority.setPhoneMore(1);
        courseAuthority.setPhoneTask(1);
        courseAuthority.setPhoneWork(1);
        courseAuthority.setPhoneWrongQuestion(1);
        courseAuthority.setShowSelfTest(1);
        teacherKnowledgeGraphViewModel.f23401b.postValue(courseAuthority);
    }

    /* renamed from: d */
    public final void m27381d() {
        C7348d0 c7348d0 = new C7348d0();
        TeacherKnowledgeGraphActivity.Params params = this.f23400a;
        TeacherKnowledgeGraphActivity.Params params2 = null;
        if (params == null) {
            C35645f0.m144260S("mParams");
            params = null;
        }
        String cpi = params.getCpi();
        TeacherKnowledgeGraphActivity.Params params3 = this.f23400a;
        if (params3 == null) {
            C35645f0.m144260S("mParams");
            params3 = null;
        }
        String courseId = params3.getCourseId();
        TeacherKnowledgeGraphActivity.Params params4 = this.f23400a;
        if (params4 == null) {
            C35645f0.m144260S("mParams");
            params4 = null;
        }
        String clazzId = params4.getClazzId();
        TeacherKnowledgeGraphActivity.Params params5 = this.f23400a;
        if (params5 == null) {
            C35645f0.m144260S("mParams");
        } else {
            params2 = params5;
        }
        final LiveData<C35109t<CourseBaseResponse<KnowledgeGraphNode>>> liveDataM27393b = c7348d0.m27393b(cpi, courseId, clazzId, params2.getTopicId());
        this.f23403d.addSource(liveDataM27393b, new Observer() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TeacherKnowledgeGraphViewModel.m27378e(this.f23414a, liveDataM27393b, (C35109t) obj);
            }
        });
    }

    @NotNull
    /* renamed from: g */
    public final MediatorLiveData<CourseAuthority> m27383g() {
        return this.f23401b;
    }

    /* renamed from: h */
    public final void m27384h(@NotNull LifecycleOwner owner, @NotNull InterfaceC22118e callback) {
        C35645f0.m144276p(owner, "owner");
        C35645f0.m144276p(callback, "callback");
        C7348d0 c7348d0 = new C7348d0();
        TeacherKnowledgeGraphActivity.Params params = this.f23400a;
        TeacherKnowledgeGraphActivity.Params params2 = null;
        if (params == null) {
            C35645f0.m144260S("mParams");
            params = null;
        }
        String cpi = params.getCpi();
        TeacherKnowledgeGraphActivity.Params params3 = this.f23400a;
        if (params3 == null) {
            C35645f0.m144260S("mParams");
            params3 = null;
        }
        String courseId = params3.getCourseId();
        TeacherKnowledgeGraphActivity.Params params4 = this.f23400a;
        if (params4 == null) {
            C35645f0.m144260S("mParams");
            params4 = null;
        }
        String clazzId = params4.getClazzId();
        TeacherKnowledgeGraphActivity.Params params5 = this.f23400a;
        if (params5 == null) {
            C35645f0.m144260S("mParams");
        } else {
            params2 = params5;
        }
        final LiveData<C32518b<CourseAuthority>> liveDataM27395d = c7348d0.m27395d(cpi, courseId, clazzId, C40111a.f146200j, params2.getTopicId(), owner, callback);
        this.f23401b.addSource(liveDataM27395d, new Observer() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TeacherKnowledgeGraphViewModel.m27379i(this.f23417a, liveDataM27395d, (C32518b) obj);
            }
        });
    }

    /* renamed from: k */
    public final void m27386k(@NotNull LifecycleOwner owner, @NotNull InterfaceC22118e callback) {
        C35645f0.m144276p(owner, "owner");
        C35645f0.m144276p(callback, "callback");
        C7348d0 c7348d0 = new C7348d0();
        TeacherKnowledgeGraphActivity.Params params = this.f23400a;
        TeacherKnowledgeGraphActivity.Params params2 = null;
        if (params == null) {
            C35645f0.m144260S("mParams");
            params = null;
        }
        String cpi = params.getCpi();
        TeacherKnowledgeGraphActivity.Params params3 = this.f23400a;
        if (params3 == null) {
            C35645f0.m144260S("mParams");
            params3 = null;
        }
        String courseId = params3.getCourseId();
        TeacherKnowledgeGraphActivity.Params params4 = this.f23400a;
        if (params4 == null) {
            C35645f0.m144260S("mParams");
            params4 = null;
        }
        String clazzId = params4.getClazzId();
        TeacherKnowledgeGraphActivity.Params params5 = this.f23400a;
        if (params5 == null) {
            C35645f0.m144260S("mParams");
        } else {
            params2 = params5;
        }
        final LiveData<C32518b<Result<String>>> liveDataM27396e = c7348d0.m27396e(cpi, courseId, clazzId, params2.getTopicId(), owner, callback);
        this.f23402c.addSource(liveDataM27396e, new Observer() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TeacherKnowledgeGraphViewModel.m27380l(this.f23420a, liveDataM27396e, (C32518b) obj);
            }
        });
    }

    @NotNull
    /* renamed from: m */
    public final MediatorLiveData<String> m27387m() {
        return this.f23402c;
    }

    @NotNull
    /* renamed from: n */
    public final MediatorLiveData<KnowledgeGraphNode> m27388n() {
        return this.f23403d;
    }

    @NotNull
    /* renamed from: o */
    public final TeacherKnowledgeGraphActivity.Params m27389o() {
        TeacherKnowledgeGraphActivity.Params params = this.f23400a;
        if (params != null) {
            return params;
        }
        C35645f0.m144260S("mParams");
        return null;
    }

    /* renamed from: p */
    public final void m27390p(@NotNull TeacherKnowledgeGraphActivity.Params params) throws SQLiteException {
        C35645f0.m144276p(params, "params");
        this.f23400a = params;
        C37768e c37768eM155323q = C37768e.m155323q(getApplication());
        C35645f0.m144275o(c37768eM155323q, "getInstance(...)");
        this.f23404e = c37768eM155323q;
        TeacherKnowledgeGraphActivity.Params params2 = null;
        if (c37768eM155323q == null) {
            C35645f0.m144260S("mCourseDao");
            c37768eM155323q = null;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        TeacherKnowledgeGraphActivity.Params params3 = this.f23400a;
        if (params3 == null) {
            C35645f0.m144260S("mParams");
            params3 = null;
        }
        String strM155332o = c37768eM155323q.m155332o(uid, params3.getClazzId());
        TeacherKnowledgeGraphActivity.Params params4 = this.f23400a;
        if (params4 == null) {
            C35645f0.m144260S("mParams");
            params4 = null;
        }
        if (!TextUtils.isEmpty(params4.getCpi()) || TextUtils.isEmpty(strM155332o)) {
            return;
        }
        TeacherKnowledgeGraphActivity.Params params5 = this.f23400a;
        if (params5 == null) {
            C35645f0.m144260S("mParams");
        } else {
            params2 = params5;
        }
        C35645f0.m144273m(strM155332o);
        params2.setCpi(strM155332o);
    }

    /* renamed from: e */
    public static final void m27378e(TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel, LiveData liveData, C35109t c35109t) {
        if (c35109t.isSuccessful()) {
            teacherKnowledgeGraphViewModel.f23403d.removeSource(liveData);
            teacherKnowledgeGraphViewModel.f23403d.postValue(((CourseBaseResponse) c35109t.m139286g()).getData());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static final void m27380l(TeacherKnowledgeGraphViewModel teacherKnowledgeGraphViewModel, LiveData liveData, C32518b c32518b) {
        if (!c32518b.m132375f()) {
            if (c32518b.m132376g()) {
                teacherKnowledgeGraphViewModel.f23402c.removeSource(liveData);
                T t11 = c32518b.f125855c;
                if (t11 != 0) {
                    C35645f0.m144273m(t11);
                    if (((Result) t11).getStatus() == 1) {
                        MutableLiveData mutableLiveData = teacherKnowledgeGraphViewModel.f23402c;
                        T t12 = c32518b.f125855c;
                        C35645f0.m144273m(t12);
                        mutableLiveData.postValue(((Result) t12).getData());
                        return;
                    }
                    return;
                }
                teacherKnowledgeGraphViewModel.f23402c.postValue("");
                return;
            }
            if (c32518b.m132373d()) {
                teacherKnowledgeGraphViewModel.f23402c.postValue("");
            }
        }
    }

    @NotNull
    /* renamed from: f */
    public final LiveData<C35109t<CourseBaseResponse<CozeAuth>>> m27382f(@Nullable String str, @Nullable String str2, boolean z11, @Nullable LifecycleOwner lifecycleOwner, @Nullable InterfaceC22118e interfaceC22118e) {
        LiveData<C35109t<CourseBaseResponse<CozeAuth>>> liveDataM44514e = C11582i0.m44510l().m44514e(str, str2, "t", z11, lifecycleOwner, interfaceC22118e);
        C35645f0.m144275o(liveDataM44514e, "getAiCozeAuth(...)");
        return liveDataM44514e;
    }

    @NotNull
    /* renamed from: j */
    public final LiveData<Result<Course>> m27385j(@Nullable Course course, @Nullable LifecycleOwner lifecycleOwner) {
        LiveData<Result<Course>> liveDataM47605y = C12315i.m47565A().m47605y(course, lifecycleOwner);
        C35645f0.m144275o(liveDataM47605y, "getCourseDetails(...)");
        return liveDataM47605y;
    }
}
