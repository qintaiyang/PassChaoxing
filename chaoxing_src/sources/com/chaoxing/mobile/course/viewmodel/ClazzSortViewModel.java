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
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.fanya.persistence.C12311e;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzSortViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<Clazz>> f41060a;

    /* renamed from: b */
    public List<Clazz> f41061b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.ClazzSortViewModel$a */
    public class C11948a implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f41062a;

        /* renamed from: b */
        public final /* synthetic */ LifecycleOwner f41063b;

        public C11948a(final String val$courseid, final LifecycleOwner val$owner) {
            this.f41062a = val$courseid;
            this.f41063b = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ClazzSortViewModel.this.m45934e(this.f41062a, this.f41063b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.ClazzSortViewModel$b */
    public class C11949b implements Observer<C32518b<Course>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41065a;

        public C11949b(final LiveData val$liveData) {
            this.f41065a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Course> response) {
            if (response.m132375f()) {
                return;
            }
            ClazzSortViewModel.this.f41060a.removeSource(this.f41065a);
            Course course = response.f125855c;
            if (course != null && course.clazzList != null) {
                ClazzSortViewModel.this.f41061b.clear();
                ClazzSortViewModel.this.f41061b.addAll(course.clazzList);
                ClazzSortViewModel.this.f41060a.setValue(ClazzSortViewModel.this.f41061b);
                return;
            }
            ClazzSortViewModel.this.f41060a.setValue(null);
        }
    }

    /* renamed from: c */
    private String m45932c() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Clazz> it = this.f41061b.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().f23564id);
            sb2.append(",");
        }
        int iLastIndexOf = sb2.lastIndexOf(",");
        return (iLastIndexOf <= 0 || iLastIndexOf != sb2.length() + (-1)) ? sb2.toString() : sb2.substring(0, iLastIndexOf);
    }

    /* renamed from: d */
    public List<Clazz> m45933d() {
        return this.f41061b;
    }

    /* renamed from: f */
    public LiveData<List<Clazz>> m45935f() {
        return this.f41060a;
    }

    public ClazzSortViewModel(@NonNull Application application) {
        super(application);
        this.f41060a = new MediatorLiveData<>();
        this.f41061b = new ArrayList();
    }

    /* renamed from: e */
    public void m45934e(String courseid, LifecycleOwner owner) {
        LiveData<C32518b<Course>> liveDataM47545c = C12311e.m47543d(getApplication()).m47545c(courseid, owner, new C11948a(courseid, owner));
        this.f41060a.addSource(liveDataM47545c, new C11949b(liveDataM47545c));
    }

    /* renamed from: g */
    public LiveData<C32518b<DataModel>> m45936g(String courseId) {
        return C11563d.m44343l().m44364w(courseId, "", m45932c());
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
