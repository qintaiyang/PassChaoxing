package com.chaoxing.mobile.course.viewmodel;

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
import com.chaoxing.mobile.course.persistence.C11585k;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.resource.Resource;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseListViewModel extends AndroidViewModel {

    /* renamed from: h */
    public static final int f41105h = 0;

    /* renamed from: i */
    public static final int f41106i = 1;

    /* renamed from: j */
    public static final int f41107j = 2;

    /* renamed from: a */
    public int f41108a;

    /* renamed from: b */
    public List<Resource> f41109b;

    /* renamed from: c */
    public List<Resource> f41110c;

    /* renamed from: d */
    public List<Resource> f41111d;

    /* renamed from: e */
    public List<Resource> f41112e;

    /* renamed from: f */
    public C11585k f41113f;

    /* renamed from: g */
    public MediatorLiveData<CourseBaseResponse> f41114g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseListViewModel$a */
    public class C11961a implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41115a;

        public C11961a(final LiveData val$liveData) {
            this.f41115a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                CourseListViewModel.this.f41114g.removeSource(this.f41115a);
                CourseListViewModel.this.f41114g.postValue(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* renamed from: b */
    public void m45964b(LifecycleOwner owner, String id2, String cpi, int state) {
        LiveData<C32518b<CourseBaseResponse>> liveDataM44557b = this.f41113f.m44557b(owner, id2, cpi, state);
        this.f41114g.addSource(liveDataM44557b, new C11961a(liveDataM44557b));
    }

    /* renamed from: c */
    public List<Resource> m45965c() {
        return this.f41109b;
    }

    /* renamed from: d */
    public final void m45966d() {
        this.f41111d.clear();
        this.f41111d.addAll(this.f41112e);
        for (Resource resource : this.f41109b) {
            if (Objects.equals(resource.getCataid(), "100000017")) {
                this.f41111d.add(resource);
            } else if (resource.getContents() instanceof Clazz) {
                this.f41111d.add(resource);
            }
        }
    }

    /* renamed from: e */
    public final void m45967e() {
        this.f41110c.clear();
        for (Resource resource : this.f41109b) {
            if (Objects.equals(resource.getCataid(), "100000017")) {
                this.f41110c.add(resource);
            } else if (resource.getContents() instanceof Course) {
                this.f41110c.add(resource);
            }
        }
    }

    /* renamed from: f */
    public int m45968f() {
        return this.f41108a;
    }

    /* renamed from: g */
    public MediatorLiveData<CourseBaseResponse> m45969g() {
        return this.f41114g;
    }

    /* renamed from: h */
    public List<Resource> m45970h() {
        return this.f41111d;
    }

    /* renamed from: i */
    public List<Resource> m45971i() {
        return this.f41110c;
    }

    /* renamed from: j */
    public void m45972j(List<Resource> subResource) {
        this.f41109b.clear();
        this.f41109b.addAll(subResource);
        m45967e();
        m45966d();
    }

    /* renamed from: k */
    public void m45973k(List<Resource> mAllList) {
        this.f41109b = mAllList;
    }

    /* renamed from: l */
    public void m45974l(int mCurrentShowMode) {
        this.f41108a = mCurrentShowMode;
    }

    /* renamed from: m */
    public void m45975m(Set<Resource> excellentCourseList) {
        this.f41112e.clear();
        if (excellentCourseList == null || excellentCourseList.isEmpty()) {
            return;
        }
        this.f41112e.addAll(excellentCourseList);
    }

    /* renamed from: n */
    public void m45976n(List<Resource> mStudyList) {
        this.f41111d = mStudyList;
    }

    /* renamed from: o */
    public void m45977o(List<Resource> mTeachList) {
        this.f41110c = mTeachList;
    }

    public CourseListViewModel(@NonNull Application application) {
        super(application);
        this.f41108a = 1;
        this.f41109b = new ArrayList();
        this.f41110c = new ArrayList();
        this.f41111d = new ArrayList();
        this.f41112e = new ArrayList();
        this.f41114g = new MediatorLiveData<>();
        this.f41113f = C11585k.m44556f();
    }
}
