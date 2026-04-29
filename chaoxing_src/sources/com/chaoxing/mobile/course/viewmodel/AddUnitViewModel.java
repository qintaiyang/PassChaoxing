package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.course.p225ui.AddUnitActivity;
import com.chaoxing.mobile.course.persistence.C11557a;
import com.chaoxing.mobile.study.model.Data;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AddUnitViewModel extends AndroidViewModel {

    /* renamed from: a */
    public Course f41046a;

    /* renamed from: b */
    public CourseUnit f41047b;

    /* renamed from: c */
    public C11557a f41048c;

    /* renamed from: d */
    public MediatorLiveData<CourseUnit> f41049d;

    /* renamed from: e */
    public MediatorLiveData<Data> f41050e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.AddUnitViewModel$a */
    public class C11946a implements Observer<C32518b<TData<CourseUnit>>> {

        /* renamed from: a */
        public final /* synthetic */ String f41051a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f41052b;

        public C11946a(final String val$name, final LiveData val$addUnitLiveData) {
            this.f41051a = val$name;
            this.f41052b = val$addUnitLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<CourseUnit>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TData<CourseUnit> tData = apiResponse.f125855c;
                    if (tData != null && tData.getResult() == 1) {
                        if (apiResponse.f125855c.getData() != null) {
                            CourseUnit data = apiResponse.f125855c.getData();
                            data.setUnitName(this.f41051a);
                            AddUnitViewModel.this.f41049d.removeSource(this.f41052b);
                            AddUnitViewModel.this.f41049d.postValue(data);
                            return;
                        }
                        return;
                    }
                    AddUnitViewModel.this.f41049d.removeSource(this.f41052b);
                    AddUnitViewModel.this.f41049d.postValue(null);
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* renamed from: b */
    public void m45907b(AddUnitActivity addUnitActivity, String name) {
        LiveData<C32518b<TData<CourseUnit>>> liveDataM44292a = this.f41048c.m44292a(this.f41046a.f23564id, name);
        this.f41049d.addSource(liveDataM44292a, new C11946a(name, liveDataM44292a));
    }

    /* renamed from: c */
    public MediatorLiveData<CourseUnit> m45908c() {
        return this.f41049d;
    }

    /* renamed from: d */
    public Course m45909d() {
        return this.f41046a;
    }

    /* renamed from: e */
    public MediatorLiveData<Data> m45910e() {
        return this.f41050e;
    }

    /* renamed from: f */
    public CourseUnit m45911f() {
        return this.f41047b;
    }

    /* renamed from: g */
    public void m45912g(Course course) {
        this.f41046a = course;
    }

    /* renamed from: h */
    public void m45913h(CourseUnit unit) {
        this.f41047b = unit;
    }

    public AddUnitViewModel(@NonNull Application application) {
        super(application);
        this.f41049d = new MediatorLiveData<>();
        this.f41050e = new MediatorLiveData<>();
        this.f41048c = C11557a.m44291b();
    }
}
