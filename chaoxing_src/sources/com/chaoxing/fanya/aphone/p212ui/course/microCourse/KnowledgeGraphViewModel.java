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
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.KnowledgeGraphActivity;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.data.KnowledgeGraphNode;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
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
public final class KnowledgeGraphViewModel extends AndroidViewModel {

    /* renamed from: a */
    public KnowledgeGraphActivity.Params f23380a;

    /* renamed from: b */
    @NotNull
    public MediatorLiveData<CourseAuthority> f23381b;

    /* renamed from: c */
    @NotNull
    public MediatorLiveData<String> f23382c;

    /* renamed from: d */
    @NotNull
    public MediatorLiveData<KnowledgeGraphNode> f23383d;

    /* renamed from: e */
    public C37768e f23384e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KnowledgeGraphViewModel(@NotNull Application application) {
        super(application);
        C35645f0.m144276p(application, "application");
        this.f23381b = new MediatorLiveData<>();
        this.f23382c = new MediatorLiveData<>();
        this.f23383d = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static final void m27318i(KnowledgeGraphViewModel knowledgeGraphViewModel, LiveData liveData, C32518b c32518b) {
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
                knowledgeGraphViewModel.f23381b.postValue(courseAuthority);
                return;
            }
            return;
        }
        knowledgeGraphViewModel.f23381b.removeSource(liveData);
        T t11 = c32518b.f125855c;
        if (t11 == 0) {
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
            knowledgeGraphViewModel.f23381b.postValue(courseAuthority);
            return;
        }
        C35645f0.m144273m(t11);
        Result result = (Result) t11;
        if (result.getStatus() != 0) {
            knowledgeGraphViewModel.f23381b.postValue(result.getData());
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
        knowledgeGraphViewModel.f23381b.postValue(courseAuthority);
    }

    /* renamed from: d */
    public final void m27320d() {
        C7362n c7362n = new C7362n();
        KnowledgeGraphActivity.Params params = this.f23380a;
        KnowledgeGraphActivity.Params params2 = null;
        if (params == null) {
            C35645f0.m144260S("mParams");
            params = null;
        }
        String cpi = params.getCpi();
        KnowledgeGraphActivity.Params params3 = this.f23380a;
        if (params3 == null) {
            C35645f0.m144260S("mParams");
            params3 = null;
        }
        String courseId = params3.getCourseId();
        KnowledgeGraphActivity.Params params4 = this.f23380a;
        if (params4 == null) {
            C35645f0.m144260S("mParams");
            params4 = null;
        }
        String clazzId = params4.getClazzId();
        KnowledgeGraphActivity.Params params5 = this.f23380a;
        if (params5 == null) {
            C35645f0.m144260S("mParams");
        } else {
            params2 = params5;
        }
        final LiveData<C35109t<CourseBaseResponse<KnowledgeGraphNode>>> liveDataM27402a = c7362n.m27402a(cpi, courseId, clazzId, params2.getTopicId());
        this.f23383d.addSource(liveDataM27402a, new Observer() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KnowledgeGraphViewModel.m27317e(this.f23433a, liveDataM27402a, (C35109t) obj);
            }
        });
    }

    @NotNull
    /* renamed from: g */
    public final MediatorLiveData<CourseAuthority> m27322g() {
        return this.f23381b;
    }

    /* renamed from: h */
    public final void m27323h(@NotNull LifecycleOwner owner, @NotNull InterfaceC22118e callback) {
        C35645f0.m144276p(owner, "owner");
        C35645f0.m144276p(callback, "callback");
        C7362n c7362n = new C7362n();
        KnowledgeGraphActivity.Params params = this.f23380a;
        KnowledgeGraphActivity.Params params2 = null;
        if (params == null) {
            C35645f0.m144260S("mParams");
            params = null;
        }
        String cpi = params.getCpi();
        KnowledgeGraphActivity.Params params3 = this.f23380a;
        if (params3 == null) {
            C35645f0.m144260S("mParams");
            params3 = null;
        }
        String courseId = params3.getCourseId();
        KnowledgeGraphActivity.Params params4 = this.f23380a;
        if (params4 == null) {
            C35645f0.m144260S("mParams");
            params4 = null;
        }
        String clazzId = params4.getClazzId();
        KnowledgeGraphActivity.Params params5 = this.f23380a;
        if (params5 == null) {
            C35645f0.m144260S("mParams");
        } else {
            params2 = params5;
        }
        final LiveData<C32518b<Result<CourseAuthority>>> liveDataM27403b = c7362n.m27403b(cpi, courseId, clazzId, C40111a.f146200j, params2.getTopicId(), owner, callback);
        this.f23381b.addSource(liveDataM27403b, new Observer() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KnowledgeGraphViewModel.m27318i(this.f23429a, liveDataM27403b, (C32518b) obj);
            }
        });
    }

    /* renamed from: j */
    public final void m27324j(@NotNull LifecycleOwner owner, @NotNull InterfaceC22118e callback) {
        C35645f0.m144276p(owner, "owner");
        C35645f0.m144276p(callback, "callback");
        C7362n c7362n = new C7362n();
        KnowledgeGraphActivity.Params params = this.f23380a;
        KnowledgeGraphActivity.Params params2 = null;
        if (params == null) {
            C35645f0.m144260S("mParams");
            params = null;
        }
        String cpi = params.getCpi();
        KnowledgeGraphActivity.Params params3 = this.f23380a;
        if (params3 == null) {
            C35645f0.m144260S("mParams");
            params3 = null;
        }
        String courseId = params3.getCourseId();
        KnowledgeGraphActivity.Params params4 = this.f23380a;
        if (params4 == null) {
            C35645f0.m144260S("mParams");
            params4 = null;
        }
        String clazzId = params4.getClazzId();
        KnowledgeGraphActivity.Params params5 = this.f23380a;
        if (params5 == null) {
            C35645f0.m144260S("mParams");
        } else {
            params2 = params5;
        }
        final LiveData<C32518b<Result<String>>> liveDataM27404c = c7362n.m27404c(cpi, courseId, clazzId, params2.getTopicId(), owner, callback);
        this.f23382c.addSource(liveDataM27404c, new Observer() { // from class: com.chaoxing.fanya.aphone.ui.course.microCourse.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KnowledgeGraphViewModel.m27319k(this.f23431a, liveDataM27404c, (C32518b) obj);
            }
        });
    }

    @NotNull
    /* renamed from: l */
    public final MediatorLiveData<String> m27325l() {
        return this.f23382c;
    }

    @NotNull
    /* renamed from: m */
    public final MediatorLiveData<KnowledgeGraphNode> m27326m() {
        return this.f23383d;
    }

    @NotNull
    /* renamed from: n */
    public final KnowledgeGraphActivity.Params m27327n() {
        KnowledgeGraphActivity.Params params = this.f23380a;
        if (params != null) {
            return params;
        }
        C35645f0.m144260S("mParams");
        return null;
    }

    /* renamed from: o */
    public final void m27328o(@NotNull KnowledgeGraphActivity.Params params) throws SQLiteException {
        C35645f0.m144276p(params, "params");
        this.f23380a = params;
        C37768e c37768eM155323q = C37768e.m155323q(getApplication());
        C35645f0.m144275o(c37768eM155323q, "getInstance(...)");
        this.f23384e = c37768eM155323q;
        KnowledgeGraphActivity.Params params2 = null;
        if (c37768eM155323q == null) {
            C35645f0.m144260S("mCourseDao");
            c37768eM155323q = null;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        KnowledgeGraphActivity.Params params3 = this.f23380a;
        if (params3 == null) {
            C35645f0.m144260S("mParams");
            params3 = null;
        }
        String strM155332o = c37768eM155323q.m155332o(uid, params3.getClazzId());
        KnowledgeGraphActivity.Params params4 = this.f23380a;
        if (params4 == null) {
            C35645f0.m144260S("mParams");
            params4 = null;
        }
        if (!TextUtils.isEmpty(params4.getCpi()) || TextUtils.isEmpty(strM155332o)) {
            return;
        }
        KnowledgeGraphActivity.Params params5 = this.f23380a;
        if (params5 == null) {
            C35645f0.m144260S("mParams");
        } else {
            params2 = params5;
        }
        C35645f0.m144273m(strM155332o);
        params2.setCpi(strM155332o);
    }

    /* renamed from: e */
    public static final void m27317e(KnowledgeGraphViewModel knowledgeGraphViewModel, LiveData liveData, C35109t c35109t) {
        if (c35109t.isSuccessful()) {
            knowledgeGraphViewModel.f23383d.removeSource(liveData);
            knowledgeGraphViewModel.f23383d.postValue(((CourseBaseResponse) c35109t.m139286g()).getData());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public static final void m27319k(KnowledgeGraphViewModel knowledgeGraphViewModel, LiveData liveData, C32518b c32518b) {
        if (!c32518b.m132375f()) {
            if (c32518b.m132376g()) {
                knowledgeGraphViewModel.f23382c.removeSource(liveData);
                T t11 = c32518b.f125855c;
                if (t11 != 0) {
                    C35645f0.m144273m(t11);
                    if (((Result) t11).getStatus() == 1) {
                        MutableLiveData mutableLiveData = knowledgeGraphViewModel.f23382c;
                        T t12 = c32518b.f125855c;
                        C35645f0.m144273m(t12);
                        mutableLiveData.postValue(((Result) t12).getData());
                        return;
                    }
                    return;
                }
                knowledgeGraphViewModel.f23382c.postValue("");
                return;
            }
            if (c32518b.m132373d()) {
                knowledgeGraphViewModel.f23382c.postValue("");
            }
        }
    }

    @NotNull
    /* renamed from: f */
    public final LiveData<C35109t<CourseBaseResponse<CozeAuth>>> m27321f(@Nullable String str, @Nullable String str2, boolean z11, @Nullable LifecycleOwner lifecycleOwner, @Nullable InterfaceC22118e interfaceC22118e) {
        LiveData<C35109t<CourseBaseResponse<CozeAuth>>> liveDataM44514e = C11582i0.m44510l().m44514e(str, str2, "s", z11, lifecycleOwner, interfaceC22118e);
        C35645f0.m144275o(liveDataM44514e, "getAiCozeAuth(...)");
        return liveDataM44514e;
    }
}
