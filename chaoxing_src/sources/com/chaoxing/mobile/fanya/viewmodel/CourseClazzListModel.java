package com.chaoxing.mobile.fanya.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.course.bean.TeacherAssignClazz;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12311e;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseClazzListModel extends AndroidViewModel {

    /* renamed from: a */
    public final C12311e f45580a;

    /* renamed from: b */
    public MediatorLiveData<CourseBaseResponse> f45581b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.viewmodel.CourseClazzListModel$a */
    public class C13275a implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f45582a;

        public C13275a(final LiveData val$liveData) {
            this.f45582a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            CourseClazzListModel.this.f45581b.removeSource(this.f45582a);
            if (apiResponse.m132376g()) {
                CourseClazzListModel.this.f45581b.postValue(apiResponse.f125855c);
            } else {
                CourseClazzListModel.this.f45581b.postValue(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.viewmodel.CourseClazzListModel$b */
    public class C13276b implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f45584a;

        public C13276b(final LiveData val$liveData) {
            this.f45584a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            CourseClazzListModel.this.f45581b.removeSource(this.f45584a);
            if (apiResponse.m132376g()) {
                CourseClazzListModel.this.f45581b.postValue(apiResponse.f125855c);
            } else {
                CourseClazzListModel.this.f45581b.postValue(null);
            }
        }
    }

    /* renamed from: b */
    public LiveData<C32518b<CourseBaseResponse>> m51090b(String courseId, String classId, String isfiled, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f45580a.m47544b(courseId, classId, isfiled, owner, callback);
    }

    /* renamed from: c */
    public LiveData<C32518b<Course>> m51091c(String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f45580a.m47545c(courseId, owner, callback);
    }

    /* renamed from: d */
    public MediatorLiveData<CourseBaseResponse> m51092d() {
        return this.f45581b;
    }

    /* renamed from: e */
    public void m51093e(String courseId, TeacherAssignClazz clazz, LifecycleOwner owner, InterfaceC22118e callback) {
        LiveData<C32518b<CourseBaseResponse>> liveDataM47547f = this.f45580a.m47547f(courseId, clazz.getId(), owner, callback);
        this.f45581b.addSource(liveDataM47547f, new C13276b(liveDataM47547f));
    }

    /* renamed from: f */
    public void m51094f(String courseId, TeacherAssignClazz clazz, LifecycleOwner owner, InterfaceC22118e callback) {
        LiveData<C32518b<CourseBaseResponse>> liveDataM47548g = this.f45580a.m47548g(courseId, clazz.getId(), owner, callback);
        this.f45581b.addSource(liveDataM47548g, new C13275a(liveDataM47548g));
    }

    public CourseClazzListModel(@NonNull Application application) {
        super(application);
        this.f45581b = new MediatorLiveData<>();
        this.f45580a = C12311e.m47543d(application);
    }
}
