package com.chaoxing.mobile.course.viewmodel;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.course.persistence.C11594o0;
import com.chaoxing.mobile.course.persistence.C11598s;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.TeacherCourseManageResponse;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.resource.bean.CourseUnitDataList;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.fanzhou.loader.Result;
import de.C32518b;
import java.util.HashMap;
import java.util.Objects;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseManageViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<Course> f41117a;

    /* renamed from: b */
    public MediatorLiveData<CourseAuthority> f41118b;

    /* renamed from: c */
    public MediatorLiveData<Result> f41119c;

    /* renamed from: d */
    public MediatorLiveData<Result> f41120d;

    /* renamed from: e */
    public MediatorLiveData<Result> f41121e;

    /* renamed from: f */
    public MediatorLiveData<Result> f41122f;

    /* renamed from: g */
    public MediatorLiveData<Result> f41123g;

    /* renamed from: h */
    public MediatorLiveData<TeacherCourseManageResponse> f41124h;

    /* renamed from: i */
    public MediatorLiveData<ResponseData2<CourseUnitDataList>> f41125i;

    /* renamed from: j */
    public MediatorLiveData<ResponseData2> f41126j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$a */
    public class C11962a implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41127a;

        public C11962a(final LiveData val$liveData) {
            this.f41127a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseManageViewModel.this.f41119c.removeSource(this.f41127a);
                    if (apiResponse.f125855c != null) {
                        CourseManageViewModel.this.f41119c.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage(apiResponse.f125856d.getMessage());
                    CourseManageViewModel.this.f41119c.postValue(result);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$b */
    public class C11963b implements Observer<C35109t<ResponseData2<CourseUnitDataList>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41129a;

        public C11963b(final LiveData val$liveData) {
            this.f41129a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData2<CourseUnitDataList>> apiResponse) {
            if (apiResponse.isSuccessful()) {
                CourseManageViewModel.this.f41125i.removeSource(this.f41129a);
                if (apiResponse.m139286g() != null) {
                    CourseManageViewModel.this.f41125i.postValue(apiResponse.m139286g());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$c */
    public class C11964c implements Observer<C35109t<ResponseData2>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41131a;

        public C11964c(final LiveData val$liveData) {
            this.f41131a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData2> apiResponse) {
            if (apiResponse.isSuccessful()) {
                CourseManageViewModel.this.f41126j.removeSource(this.f41131a);
                CourseManageViewModel.this.f41126j.postValue(apiResponse.m139286g());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$d */
    public class C11965d implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f41133a;

        /* renamed from: b */
        public final /* synthetic */ Course f41134b;

        public C11965d(final LifecycleOwner val$owner, final Course val$course) {
            this.f41133a = val$owner;
            this.f41134b = val$course;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseManageViewModel.this.m46007s(this.f41133a, this.f41134b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$e */
    public class C11966e implements Observer<C32518b<Data<Course>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41136a;

        /* renamed from: b */
        public final /* synthetic */ Course f41137b;

        public C11966e(final LiveData val$sourceData, final Course val$course) {
            this.f41136a = val$sourceData;
            this.f41137b = val$course;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data<Course>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseManageViewModel.this.f41117a.removeSource(this.f41136a);
                    Data<Course> data = apiResponse.f125855c;
                    if (data != null && data.getResult() == 1) {
                        Course course = (Course) apiResponse.f125855c.getData();
                        Course course2 = this.f41137b;
                        course.isMirror = course2.isMirror;
                        course.fid = course2.fid;
                        CourseManageViewModel.this.f41117a.postValue(course);
                        return;
                    }
                    CourseManageViewModel.this.f41117a.postValue(null);
                    return;
                }
                if (apiResponse.m132373d()) {
                    CourseManageViewModel.this.f41117a.postValue(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$f */
    public class C11967f implements Observer<CourseAuthority> {
        public C11967f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            CourseManageViewModel.this.f41118b.postValue(courseAuthority);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$g */
    public class C11968g implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41140a;

        public C11968g(final LiveData val$liveData) {
            this.f41140a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseManageViewModel.this.f41119c.removeSource(this.f41140a);
                    if (apiResponse.f125855c != null) {
                        CourseManageViewModel.this.f41119c.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage(apiResponse.f125856d.getMessage());
                    CourseManageViewModel.this.f41119c.postValue(result);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$h */
    public class C11969h implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41142a;

        public C11969h(final LiveData val$liveData) {
            this.f41142a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseManageViewModel.this.f41120d.removeSource(this.f41142a);
                    if (apiResponse.f125855c != null) {
                        CourseManageViewModel.this.f41120d.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage(apiResponse.f125856d.getMessage());
                    CourseManageViewModel.this.f41120d.postValue(result);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$i */
    public class C11970i implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41144a;

        public C11970i(final LiveData val$liveData) {
            this.f41144a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseManageViewModel.this.f41121e.removeSource(this.f41144a);
                    if (apiResponse.f125855c != null) {
                        CourseManageViewModel.this.f41121e.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage(apiResponse.f125856d.getMessage());
                    CourseManageViewModel.this.f41121e.postValue(result);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$j */
    public class C11971j implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41146a;

        public C11971j(final LiveData val$liveData) {
            this.f41146a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseManageViewModel.this.f41122f.removeSource(this.f41146a);
                    if (apiResponse.f125855c != null) {
                        CourseManageViewModel.this.f41122f.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage(apiResponse.f125856d.getMessage());
                    CourseManageViewModel.this.f41122f.postValue(result);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$k */
    public class C11972k implements Observer<C32518b<TeacherCourseManageResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41148a;

        public C11972k(final LiveData val$liveData) {
            this.f41148a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TeacherCourseManageResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseManageViewModel.this.f41124h.removeSource(this.f41148a);
                    TeacherCourseManageResponse teacherCourseManageResponse = apiResponse.f125855c;
                    if (teacherCourseManageResponse != null && teacherCourseManageResponse.getResult() == 1) {
                        CourseManageViewModel.this.f41124h.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseManageViewModel$l */
    public class C11973l implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41150a;

        public C11973l(final LiveData val$liveData) {
            this.f41150a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseManageViewModel.this.f41123g.removeSource(this.f41150a);
                    if (apiResponse.f125855c != null) {
                        CourseManageViewModel.this.f41123g.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage(apiResponse.f125856d.getMessage());
                    CourseManageViewModel.this.f41123g.postValue(result);
                }
            }
        }
    }

    /* renamed from: B */
    public MediatorLiveData<TeacherCourseManageResponse> m45990B() {
        return this.f41124h;
    }

    /* renamed from: D */
    public MediatorLiveData<ResponseData2<CourseUnitDataList>> m45992D() {
        return this.f41125i;
    }

    /* renamed from: F */
    public void m45994F(MediatorLiveData<CourseAuthority> mAuthorityLiveData) {
        this.f41118b = mAuthorityLiveData;
    }

    /* renamed from: G */
    public void m45995G(MediatorLiveData<Course> mCourseInfoLiveData) {
        this.f41117a = mCourseInfoLiveData;
    }

    /* renamed from: H */
    public void m45996H(MediatorLiveData<Result> mTaskPublishLiveData) {
        this.f41119c = mTaskPublishLiveData;
    }

    /* renamed from: I */
    public void m45997I(MediatorLiveData<Result> mTaskSaveLiveData) {
        this.f41120d = mTaskSaveLiveData;
    }

    /* renamed from: J */
    public void m45998J(CourseUnitDataList.CourseUnit selectUnit) {
        if (this.f41125i.getValue().getData() != null) {
            for (CourseUnitDataList.CourseUnit courseUnit : this.f41125i.getValue().getData().getSelectlist()) {
                if (Objects.equals(selectUnit.getFid(), courseUnit.getFid())) {
                    courseUnit.setSelected(1);
                    return;
                }
            }
        }
    }

    /* renamed from: o */
    public MediatorLiveData<CourseAuthority> m46003o() {
        return this.f41118b;
    }

    /* renamed from: p */
    public MediatorLiveData<Result> m46004p() {
        return this.f41122f;
    }

    /* renamed from: q */
    public MediatorLiveData<Result> m46005q() {
        return this.f41121e;
    }

    /* renamed from: t */
    public MediatorLiveData<Course> m46008t() {
        return this.f41117a;
    }

    /* renamed from: v */
    public MediatorLiveData<Result> m46010v() {
        return this.f41123g;
    }

    /* renamed from: w */
    public MediatorLiveData<ResponseData2> m46011w() {
        return this.f41126j;
    }

    /* renamed from: x */
    public MediatorLiveData<Result> m46012x() {
        return this.f41119c;
    }

    /* renamed from: z */
    public MediatorLiveData<Result> m46014z() {
        return this.f41120d;
    }

    public CourseManageViewModel(@NonNull Application application) {
        super(application);
        this.f41117a = new MediatorLiveData<>();
        this.f41118b = new MediatorLiveData<>();
        this.f41119c = new MediatorLiveData<>();
        this.f41120d = new MediatorLiveData<>();
        this.f41121e = new MediatorLiveData<>();
        this.f41122f = new MediatorLiveData<>();
        this.f41123g = new MediatorLiveData<>();
        this.f41124h = new MediatorLiveData<>();
        this.f41125i = new MediatorLiveData<>();
        this.f41126j = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    public void m45989A(Activity activity, Course course) {
        LiveData<C32518b<Result>> liveDataM44660o = C11598s.m44653m().m44660o((LifecycleOwner) activity, course);
        this.f41120d.addSource(liveDataM44660o, new C11969h(liveDataM44660o));
    }

    /* renamed from: C */
    public void m45991C(LifecycleOwner owner, Course course) {
        LiveData<C32518b<TeacherCourseManageResponse>> liveDataM44661p = C11598s.m44653m().m44661p(course);
        this.f41124h.addSource(liveDataM44661p, new C11972k(liveDataM44661p));
    }

    /* renamed from: E */
    public void m45993E(LifecycleOwner owner, Course course, boolean isChecked) {
        LiveData<C32518b<Result>> liveDataM44654h = C11598s.m44653m().m44654h(owner, course, isChecked);
        this.f41122f.addSource(liveDataM44654h, new C11971j(liveDataM44654h));
    }

    /* renamed from: k */
    public void m45999k(HashMap<String, String> map) {
        LiveData<C35109t<ResponseData2>> liveDataM44655i = C11598s.m44653m().m44655i(map);
        this.f41126j.addSource(liveDataM44655i, new C11964c(liveDataM44655i));
    }

    /* renamed from: l */
    public void m46000l(LifecycleOwner owner, Course course, int activityTranMode) {
        LiveData<C32518b<Result>> liveDataM44656j = C11598s.m44653m().m44656j(owner, course, activityTranMode);
        this.f41119c.addSource(liveDataM44656j, new C11962a(liveDataM44656j));
    }

    /* renamed from: m */
    public void m46001m(LifecycleOwner owner, Course course, boolean isChecked) {
        LiveData<C32518b<Result>> liveDataM44657k = C11598s.m44653m().m44657k(owner, course, isChecked);
        this.f41121e.addSource(liveDataM44657k, new C11970i(liveDataM44657k));
    }

    /* renamed from: n */
    public void m46002n(LifecycleOwner owner, Course course) {
        LiveData<C32518b<Result>> liveDataM44658l = C11598s.m44653m().m44658l(owner, course);
        this.f41123g.addSource(liveDataM44658l, new C11973l(liveDataM44658l));
    }

    /* renamed from: r */
    public void m46006r(LifecycleOwner activity, Course course, InterfaceC22118e callback) {
        this.f41118b.addSource(C12315i.m47565A().m47602v(course.f23564id, activity, callback), new C11967f());
    }

    /* renamed from: s */
    public void m46007s(LifecycleOwner owner, Course course) {
        LiveData<C32518b<Data<Course>>> liveDataM44635f = C11594o0.m44630i().m44635f(getApplication(), AccountManager.m97946E().m97969F().getPuid(), course.f23564id, owner, new C11965d(owner, course));
        this.f41117a.addSource(liveDataM44635f, new C11966e(liveDataM44635f, course));
    }

    /* renamed from: u */
    public void m46009u(HashMap<String, String> map) {
        LiveData<C35109t<ResponseData2<CourseUnitDataList>>> liveDataM44662q = C11598s.m44653m().m44662q(map);
        this.f41125i.addSource(liveDataM44662q, new C11963b(liveDataM44662q));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    public void m46013y(Activity activity, Course course) {
        LiveData<C32518b<Result>> liveDataM44659n = C11598s.m44653m().m44659n((LifecycleOwner) activity, course);
        this.f41119c.addSource(liveDataM44659n, new C11968g(liveDataM44659n));
    }
}
