package com.chaoxing.mobile.fanya.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import de.C32518b;
import java.util.List;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherCourseModel extends AndroidViewModel {

    /* renamed from: a */
    public final C12315i f45590a;

    /* renamed from: b */
    public MediatorLiveData<Result> f45591b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.viewmodel.TeacherCourseModel$a */
    public class C13277a implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f45592a;

        public C13277a(final LiveData val$liveData) {
            this.f45592a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                return;
            }
            TeacherCourseModel.this.f45591b.removeSource(this.f45592a);
            TeacherCourseModel.this.f45591b.postValue(response.f125855c);
        }
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m51106b(boolean checkMissionStatus, int missionControlStatus, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f45590a.m47593m(checkMissionStatus, missionControlStatus, owner, callback);
    }

    /* renamed from: c */
    public void m51107c(LifecycleOwner owner, Course course, String chatId, String clazzName) {
        LiveData<C32518b<Result>> liveDataM47596p = this.f45590a.m47596p(course.f23564id, chatId, clazzName);
        this.f45591b.addSource(liveDataM47596p, new C13277a(liveDataM47596p));
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m51108d(String courseId, InterfaceC22118e callback, LifecycleOwner owner) {
        return this.f45590a.m47597q(courseId, owner, callback);
    }

    /* renamed from: e */
    public LiveData<C32518b<CourseBaseResponse>> m51109e(Course course, String classId, int isfiled, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f45590a.m47600t(course, classId, isfiled, owner, callback);
    }

    /* renamed from: g */
    public LiveData<CourseAuthority> m51111g(String mCourseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f45590a.m47602v(mCourseId, owner, callback);
    }

    /* renamed from: h */
    public LiveData<Result<Course>> m51112h(Course mCourse, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f45590a.m47578C(mCourse, owner, callback);
    }

    /* renamed from: i */
    public LiveData<Result<Course>> m51113i(Course course, LifecycleOwner owner) {
        return this.f45590a.m47605y(course, owner);
    }

    /* renamed from: j */
    public LiveData<C32518b<Result>> m51114j(Course course) {
        return this.f45590a.m47606z(course);
    }

    /* renamed from: k */
    public MediatorLiveData<Result> m51115k() {
        return this.f45591b;
    }

    /* renamed from: l */
    public LiveData<CloudMediaResponse> m51116l(String objectid) {
        return this.f45590a.m47581F(objectid);
    }

    /* renamed from: m */
    public void m51117m(String courseId, int isMirror, String fid, String clazzIds) {
        this.f45590a.m47582G(courseId, isMirror, fid, clazzIds);
    }

    /* renamed from: n */
    public LiveData<C32518b<DataModel<CourseQrCode>>> m51118n(Clazz clazz, String courseId) {
        return this.f45590a.m47601u(clazz, courseId);
    }

    /* renamed from: o */
    public LiveData<List<Clazz>> m51119o(List<Clazz> clazzes, String keyword) {
        return this.f45590a.m47590O(clazzes, keyword);
    }

    /* renamed from: p */
    public void m51120p(MediatorLiveData<Result> createChatClazzLiveData) {
        this.f45591b = createChatClazzLiveData;
    }

    public TeacherCourseModel(@NonNull Application application) {
        super(application);
        this.f45591b = new MediatorLiveData<>();
        this.f45590a = C12315i.m47565A();
    }

    /* renamed from: f */
    public LiveData<C35109t<CourseBaseResponse<CozeAuth>>> m51110f(String courseId, boolean isStudent, LifecycleOwner lifecycleOwner, InterfaceC22118e callback) {
        return C11582i0.m44510l().m44514e(courseId, "", "t", isStudent, lifecycleOwner, callback);
    }
}
