package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.persistence.C11605z;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.AlreadyDropClassActivity;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import ie.C33960f;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DropCourseListViewModel extends AndroidViewModel {

    /* renamed from: a */
    public AlreadyDropClassActivity.Params f41153a;

    /* renamed from: b */
    public boolean f41154b;

    /* renamed from: c */
    public C11605z f41155c;

    /* renamed from: d */
    public MediatorLiveData<List<Resource>> f41156d;

    /* renamed from: e */
    public MediatorLiveData<Result> f41157e;

    /* renamed from: f */
    public MediatorLiveData<Result> f41158f;

    /* renamed from: g */
    public MediatorLiveData<Boolean> f41159g;

    /* renamed from: h */
    public Resource f41160h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.DropCourseListViewModel$a */
    public class C11974a implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41161a;

        public C11974a(final LiveData val$liveData) {
            this.f41161a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DropCourseListViewModel.this.f41156d.removeSource(this.f41161a);
                    if (apiResponse.f125855c.getStatus() == 0) {
                        DropCourseListViewModel.this.f41157e.postValue(apiResponse.f125855c);
                        return;
                    }
                    if (C33960f.m137131g((List) apiResponse.f125855c.getData())) {
                        DropCourseListViewModel.this.f41159g.postValue(Boolean.TRUE);
                    } else {
                        DropCourseListViewModel.this.f41159g.postValue(Boolean.FALSE);
                    }
                    DropCourseListViewModel.this.f41157e.postValue(apiResponse.f125855c);
                    DropCourseListViewModel.this.f41156d.postValue((List) apiResponse.f125855c.getData());
                    return;
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage("网络异常,获取数据失败");
                    DropCourseListViewModel.this.f41157e.postValue(result);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.DropCourseListViewModel$b */
    public class C11975b implements Observer<C32518b<Result>> {
        public C11975b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    if (apiResponse.f125855c.getStatus() == 0) {
                        DropCourseListViewModel.this.f41157e.postValue(apiResponse.f125855c);
                        return;
                    } else {
                        DropCourseListViewModel.this.f41157e.postValue(apiResponse.f125855c);
                        DropCourseListViewModel.this.m46041o();
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    Result result = new Result();
                    result.setMessage("网络异常,获取数据失败");
                    DropCourseListViewModel.this.f41157e.postValue(result);
                }
            }
        }
    }

    /* renamed from: d */
    public MediatorLiveData<List<Resource>> m46030d() {
        return this.f41156d;
    }

    /* renamed from: e */
    public void m46031e() {
        LiveData<C32518b<Result>> liveDataM44708b = this.f41155c.m44708b();
        this.f41156d.addSource(liveDataM44708b, new C11974a(liveDataM44708b));
    }

    /* renamed from: f */
    public MediatorLiveData<Boolean> m46032f() {
        return this.f41159g;
    }

    /* renamed from: g */
    public MediatorLiveData<Result> m46033g() {
        return this.f41158f;
    }

    /* renamed from: h */
    public MediatorLiveData<Result> m46034h() {
        return this.f41157e;
    }

    /* renamed from: i */
    public int m46035i() {
        return C8207R.string.already_drop_courses;
    }

    /* renamed from: k */
    public void m46037k() {
        if (this.f41154b) {
            C21097f.m83252H().m83271K(getApplication(), null);
        }
    }

    /* renamed from: l */
    public void m46038l(boolean refresh) {
        this.f41154b = refresh;
    }

    /* renamed from: m */
    public void m46039m(Resource dropCourse) {
        this.f41160h = dropCourse;
    }

    /* renamed from: n */
    public void m46040n(AlreadyDropClassActivity.Params params) {
        this.f41153a = params;
    }

    /* renamed from: o */
    public void m46041o() {
        List<Resource> value = this.f41156d.getValue();
        Iterator<Resource> it = value.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Resource next = it.next();
            if (C26117w.m106852d(next.getKey(), this.f41160h.getKey())) {
                value.remove(next);
                break;
            }
        }
        if (C33960f.m137131g(value)) {
            this.f41159g.postValue(Boolean.TRUE);
        } else {
            this.f41159g.postValue(Boolean.FALSE);
        }
        this.f41156d.postValue(value);
    }

    public DropCourseListViewModel(@NonNull Application application) {
        super(application);
        this.f41156d = new MediatorLiveData<>();
        this.f41157e = new MediatorLiveData<>();
        this.f41158f = new MediatorLiveData<>();
        this.f41159g = new MediatorLiveData<>();
        this.f41155c = C11605z.m44707c();
    }

    /* renamed from: j */
    public void m46036j(Resource dropCourse) {
        Object contents = dropCourse.getContents();
        if (contents instanceof Clazz) {
            this.f41158f.addSource(this.f41155c.m44709d(((Clazz) contents).f23564id), new C11975b());
        }
    }
}
