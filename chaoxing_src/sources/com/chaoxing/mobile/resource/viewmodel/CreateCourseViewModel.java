package com.chaoxing.mobile.resource.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.resource.bean.CourseUnitDataList;
import com.chaoxing.mobile.resource.persistence.C21236b;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateCourseViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C21236b f79653a;

    /* renamed from: b */
    public MediatorLiveData<DataModel<CourseUnitDataList>> f79654b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.viewmodel.CreateCourseViewModel$a */
    public class C21587a implements Observer<C32518b<DataModel<CourseUnitDataList>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f79655a;

        public C21587a(final LiveData val$liveData) {
            this.f79655a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<DataModel<CourseUnitDataList>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CreateCourseViewModel.this.f79654b.removeSource(this.f79655a);
                    if (apiResponse.f125855c != null) {
                        CreateCourseViewModel.this.f79654b.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* renamed from: b */
    public void m85311b(BaseActivity activity) {
        LiveData<C32518b<DataModel<CourseUnitDataList>>> liveDataM83870b = this.f79653a.m83870b(activity);
        this.f79654b.addSource(liveDataM83870b, new C21587a(liveDataM83870b));
    }

    /* renamed from: c */
    public MediatorLiveData<DataModel<CourseUnitDataList>> m85312c() {
        return this.f79654b;
    }

    public CreateCourseViewModel(@NonNull Application application) {
        super(application);
        this.f79654b = new MediatorLiveData<>();
        this.f79653a = new C21236b();
    }
}
