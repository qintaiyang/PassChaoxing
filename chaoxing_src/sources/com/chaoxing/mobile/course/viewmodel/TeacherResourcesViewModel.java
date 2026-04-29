package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.model.CourseResourceDataListResponse;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.persistence.C11602w;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import de.C32518b;
import java.util.List;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherResourcesViewModel extends AndroidViewModel {

    /* renamed from: h */
    public static final int f41245h = 100;

    /* renamed from: a */
    public int f41246a;

    /* renamed from: b */
    public boolean f41247b;

    /* renamed from: c */
    public String f41248c;

    /* renamed from: d */
    public C11602w f41249d;

    /* renamed from: e */
    public MediatorLiveData<List<Resource>> f41250e;

    /* renamed from: f */
    public MediatorLiveData<DataModel<String>> f41251f;

    /* renamed from: g */
    public MediatorLiveData<CourseAuthority> f41252g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherResourcesViewModel$a */
    public class C11994a implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f41253a;

        /* renamed from: b */
        public final /* synthetic */ String f41254b;

        public C11994a(final LifecycleOwner val$owner, final String val$courseId) {
            this.f41253a = val$owner;
            this.f41254b = val$courseId;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherResourcesViewModel.this.m46168i(this.f41253a, this.f41254b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherResourcesViewModel$b */
    public class C11995b implements Observer<CourseAuthority> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41256a;

        public C11995b(final LiveData val$liveData) {
            this.f41256a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            TeacherResourcesViewModel.this.f41252g.removeSource(this.f41256a);
            TeacherResourcesViewModel.this.f41252g.postValue(courseAuthority);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherResourcesViewModel$c */
    public class C11996c implements Observer<C32518b<CourseResourceDataListResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41258a;

        public C11996c(final LiveData val$liveData) {
            this.f41258a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseResourceDataListResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseResourceDataListResponse courseResourceDataListResponse = apiResponse.f125855c;
                    if (courseResourceDataListResponse != null) {
                        boolean z11 = true;
                        if (courseResourceDataListResponse.getResult() == 1) {
                            TeacherResourcesViewModel.this.f41248c = apiResponse.f125855c.get_from_();
                            List<Resource> data = apiResponse.f125855c.getData();
                            TeacherResourcesViewModel teacherResourcesViewModel = TeacherResourcesViewModel.this;
                            if (apiResponse.f125855c.getLoadMore() != 1) {
                                z11 = false;
                            }
                            teacherResourcesViewModel.f41247b = z11;
                            if (data != null) {
                                TeacherResourcesViewModel.this.f41250e.removeSource(this.f41258a);
                                TeacherResourcesViewModel.this.f41250e.postValue(data);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherResourcesViewModel$d */
    public class C11997d implements Observer<C35109t<DataModel<String>>> {
        public C11997d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<DataModel<String>> response) {
            if (response.isSuccessful()) {
                TeacherResourcesViewModel.this.f41251f.postValue(response.m139286g());
            } else {
                TeacherResourcesViewModel.this.f41251f.postValue(null);
            }
        }
    }

    /* renamed from: f */
    public void m46165f(LifecycleOwner viewLifecycleOwner, String fid, String courseId) {
        this.f41249d.m44679a(fid, courseId).observe(viewLifecycleOwner, new C11997d());
    }

    /* renamed from: g */
    public LiveData<C32518b<CourseBaseResponse>> m46166g(LifecycleOwner owner, String courseId, String batchDeleteDataIds, String unitId, InterfaceC22118e callback) {
        return this.f41249d.m44680b(owner, courseId, batchDeleteDataIds, unitId, callback);
    }

    /* renamed from: h */
    public MediatorLiveData<CourseAuthority> m46167h() {
        return this.f41252g;
    }

    /* renamed from: j */
    public int m46169j() {
        return this.f41246a;
    }

    /* renamed from: k */
    public MediatorLiveData<List<Resource>> m46170k() {
        return this.f41250e;
    }

    /* renamed from: l */
    public void m46171l(LifecycleOwner owner, String courseId, String rootId, String personId, String unitId, boolean isBusiness, boolean isFromKnowledgeGraph, String microTopicId, InterfaceC22118e callback) {
        MediatorLiveData<List<Resource>> mediatorLiveData = this.f41250e;
        String dataId = "";
        if (mediatorLiveData != null && mediatorLiveData.getValue() != null) {
            dataId = this.f41250e.getValue().get(this.f41250e.getValue().size() - 1).getDataId();
        }
        LiveData<C32518b<CourseResourceDataListResponse>> liveDataM44681d = this.f41249d.m44681d(owner, courseId, rootId, personId, unitId, this.f41246a, isBusiness, dataId, isFromKnowledgeGraph, microTopicId, callback);
        this.f41250e.addSource(liveDataM44681d, new C11996c(liveDataM44681d));
    }

    /* renamed from: m */
    public MediatorLiveData<DataModel<String>> m46172m() {
        return this.f41251f;
    }

    /* renamed from: n */
    public String m46173n() {
        return this.f41248c;
    }

    /* renamed from: o */
    public boolean m46174o() {
        return this.f41247b;
    }

    /* renamed from: p */
    public void m46175p(MediatorLiveData<CourseAuthority> mAuthorityLiveData) {
        this.f41252g = mAuthorityLiveData;
    }

    /* renamed from: q */
    public void m46176q(int mCurrentPage) {
        this.f41246a = mCurrentPage;
    }

    /* renamed from: r */
    public void m46177r(boolean mHasMoreData) {
        this.f41247b = mHasMoreData;
    }

    /* renamed from: s */
    public void m46178s(String _from) {
        this.f41248c = _from;
    }

    /* renamed from: t */
    public LiveData<C32518b<CourseBaseResponse>> m46179t(LifecycleOwner owner, String courseId, String sortDataIds, String unitId, InterfaceC22118e callback) {
        return this.f41249d.m44682e(owner, courseId, sortDataIds, unitId, callback);
    }

    public TeacherResourcesViewModel(@NonNull Application application) {
        super(application);
        this.f41246a = 1;
        this.f41247b = true;
        this.f41248c = "";
        this.f41250e = new MediatorLiveData<>();
        this.f41251f = new MediatorLiveData<>();
        this.f41252g = new MediatorLiveData<>();
        this.f41249d = C11602w.m44678c();
    }

    /* renamed from: i */
    public void m46168i(LifecycleOwner owner, String courseId) {
        LiveData<CourseAuthority> liveDataM47602v = C12315i.m47565A().m47602v(courseId, owner, new C11994a(owner, courseId));
        this.f41252g.addSource(liveDataM47602v, new C11995b(liveDataM47602v));
    }
}
