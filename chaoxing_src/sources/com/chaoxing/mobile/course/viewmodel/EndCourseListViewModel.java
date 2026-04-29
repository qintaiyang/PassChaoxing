package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.persistence.C11562c0;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.AlreadyEndClassActivity;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import ie.C33960f;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EndCourseListViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C11562c0 f41176a;

    /* renamed from: b */
    public MediatorLiveData<List<Resource>> f41177b;

    /* renamed from: c */
    public MediatorLiveData<Result> f41178c;

    /* renamed from: d */
    public MediatorLiveData<Result> f41179d;

    /* renamed from: e */
    public MediatorLiveData<Boolean> f41180e;

    /* renamed from: f */
    public AlreadyEndClassActivity.Params f41181f;

    /* renamed from: g */
    public Resource f41182g;

    /* renamed from: h */
    public boolean f41183h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.EndCourseListViewModel$a */
    public class C11978a implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41184a;

        public C11978a(final LiveData val$liveData) {
            this.f41184a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    EndCourseListViewModel.this.f41177b.removeSource(this.f41184a);
                    if (apiResponse.f125855c.getStatus() == 0) {
                        EndCourseListViewModel.this.f41178c.postValue(apiResponse.f125855c);
                        return;
                    }
                    if (C33960f.m137131g((List) apiResponse.f125855c.getData())) {
                        EndCourseListViewModel.this.f41180e.postValue(Boolean.TRUE);
                    } else {
                        EndCourseListViewModel.this.f41180e.postValue(Boolean.FALSE);
                    }
                    EndCourseListViewModel.this.f41178c.postValue(apiResponse.f125855c);
                    EndCourseListViewModel.this.f41177b.postValue((List) apiResponse.f125855c.getData());
                    return;
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage("网络异常,获取数据失败");
                    EndCourseListViewModel.this.f41178c.postValue(result);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.EndCourseListViewModel$b */
    public class C11979b implements Observer<C32518b<Result>> {
        public C11979b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    if (apiResponse.f125855c.getStatus() == 0) {
                        EndCourseListViewModel.this.f41178c.postValue(apiResponse.f125855c);
                        return;
                    } else {
                        EndCourseListViewModel.this.f41178c.postValue(apiResponse.f125855c);
                        EndCourseListViewModel.this.m46079p();
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage("网络异常,获取数据失败");
                    EndCourseListViewModel.this.f41178c.postValue(result);
                }
            }
        }
    }

    /* renamed from: d */
    public MediatorLiveData<Boolean> m46067d() {
        return this.f41180e;
    }

    /* renamed from: e */
    public void m46068e() {
        LiveData<C32518b<Result>> liveDataM44339c = this.f41176a.m44339c(this.f41181f.getMode(), this.f41181f.getCurrentShowMode());
        this.f41177b.addSource(liveDataM44339c, new C11978a(liveDataM44339c));
    }

    /* renamed from: f */
    public MediatorLiveData<List<Resource>> m46069f() {
        return this.f41177b;
    }

    /* renamed from: g */
    public MediatorLiveData<Result> m46070g() {
        return this.f41179d;
    }

    /* renamed from: h */
    public MediatorLiveData<Result> m46071h() {
        return this.f41178c;
    }

    /* renamed from: i */
    public int m46072i() {
        AlreadyEndClassActivity.Params params = this.f41181f;
        return params != null ? params.getCurrentShowMode() == 1 ? C8207R.string.course_tea_end_footer : C8207R.string.course_stu_end_footer : C8207R.string.course_tea_end_footer;
    }

    /* renamed from: j */
    public boolean m46073j() {
        AlreadyEndClassActivity.Params params = this.f41181f;
        return params != null && params.getMode() == 26929;
    }

    /* renamed from: k */
    public void m46074k(int type, String courseId, int handle, long catalogId) {
        this.f41179d.addSource(this.f41176a.m44338b(type, courseId, handle, catalogId), new C11979b());
    }

    /* renamed from: l */
    public void m46075l() {
        if (this.f41183h) {
            C21097f.m83252H().m83271K(getApplication(), null);
        }
    }

    /* renamed from: m */
    public void m46076m(boolean refresh) {
        this.f41183h = refresh;
    }

    /* renamed from: n */
    public void m46077n(Resource resource) {
        this.f41182g = resource;
    }

    /* renamed from: o */
    public void m46078o(AlreadyEndClassActivity.Params params) {
        this.f41181f = params;
    }

    /* renamed from: p */
    public void m46079p() {
        List<Resource> value = this.f41177b.getValue();
        Iterator<Resource> it = value.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Resource next = it.next();
            if (C26117w.m106852d(next.getKey(), this.f41182g.getKey())) {
                value.remove(next);
                break;
            }
        }
        if (C33960f.m137131g(value)) {
            this.f41180e.postValue(Boolean.TRUE);
        } else {
            this.f41180e.postValue(Boolean.FALSE);
        }
        this.f41177b.postValue(value);
    }

    public EndCourseListViewModel(@NonNull Application application) {
        super(application);
        this.f41177b = new MediatorLiveData<>();
        this.f41178c = new MediatorLiveData<>();
        this.f41179d = new MediatorLiveData<>();
        this.f41180e = new MediatorLiveData<>();
        this.f41176a = C11562c0.m44337d();
    }
}
