package com.chaoxing.mobile.fanya.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12309c;
import com.chaoxing.mobile.fanya.viewmodel.ClassStudentListViewModel;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassStudentListViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C12309c f45558a;

    /* renamed from: b */
    public MediatorLiveData<CourseBaseResponse> f45559b;

    /* renamed from: c */
    public MediatorLiveData<Boolean> f45560c;

    /* renamed from: c */
    public void m51033c(LifecycleOwner owner, String groupId, String courseId, String classId, String personId) {
        final LiveData<C32518b<CourseBaseResponse>> liveDataM47519c = this.f45558a.m47519c(owner, groupId, courseId, classId, personId);
        this.f45559b.addSource(liveDataM47519c, new Observer() { // from class: qh.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ClassStudentListViewModel.m51032b(this.f142825a, liveDataM47519c, (C32518b) obj);
            }
        });
    }

    /* renamed from: d */
    public MediatorLiveData<CourseBaseResponse> m51034d() {
        return this.f45559b;
    }

    /* renamed from: e */
    public MediatorLiveData<Boolean> m51035e() {
        return this.f45560c;
    }

    /* renamed from: f */
    public void m51036f(LifecycleOwner owner, String groupId, String courseId, String classId, String personId) {
        final LiveData<C32518b<CourseBaseResponse>> liveDataM47520d = this.f45558a.m47520d(owner, groupId, courseId, classId, personId);
        this.f45559b.addSource(liveDataM47520d, new Observer() { // from class: qh.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ClassStudentListViewModel.m51031a(this.f142827a, liveDataM47520d, (C32518b) obj);
            }
        });
    }

    public ClassStudentListViewModel(@NonNull Application application) {
        super(application);
        this.f45559b = new MediatorLiveData<>();
        this.f45560c = new MediatorLiveData<>();
        this.f45558a = new C12309c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m51031a(ClassStudentListViewModel classStudentListViewModel, LiveData liveData, C32518b c32518b) {
        classStudentListViewModel.getClass();
        if (c32518b.m132375f()) {
            classStudentListViewModel.f45560c.postValue(Boolean.TRUE);
            return;
        }
        if (c32518b.m132376g()) {
            if (c32518b.f125855c != 0) {
                classStudentListViewModel.f45559b.removeSource(liveData);
                classStudentListViewModel.f45559b.postValue((CourseBaseResponse) c32518b.f125855c);
                classStudentListViewModel.f45560c.postValue(Boolean.FALSE);
                return;
            }
            return;
        }
        if (c32518b.m132373d()) {
            classStudentListViewModel.f45560c.postValue(Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m51032b(ClassStudentListViewModel classStudentListViewModel, LiveData liveData, C32518b c32518b) {
        classStudentListViewModel.getClass();
        if (c32518b.m132375f()) {
            classStudentListViewModel.f45560c.postValue(Boolean.TRUE);
            return;
        }
        if (c32518b.m132376g()) {
            if (c32518b.f125855c != 0) {
                classStudentListViewModel.f45559b.removeSource(liveData);
                classStudentListViewModel.f45559b.postValue((CourseBaseResponse) c32518b.f125855c);
                classStudentListViewModel.f45560c.postValue(Boolean.FALSE);
                return;
            }
            return;
        }
        if (c32518b.m132373d()) {
            classStudentListViewModel.f45560c.postValue(Boolean.TRUE);
        }
    }
}
