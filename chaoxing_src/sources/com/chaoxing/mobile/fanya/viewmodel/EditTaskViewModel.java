package com.chaoxing.mobile.fanya.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12313g;
import com.chaoxing.mobile.fanya.viewmodel.EditTaskViewModel;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditTaskViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C12313g f45588a;

    /* renamed from: b */
    public MediatorLiveData<CourseBaseResponse> f45589b;

    /* renamed from: b */
    public MediatorLiveData<CourseBaseResponse> m51103b() {
        return this.f45589b;
    }

    /* renamed from: c */
    public void m51104c(String aid, String newName) {
        this.f45589b.addSource(this.f45588a.m47562a(aid, newName), new Observer() { // from class: qh.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EditTaskViewModel.m51102a(this.f142829a, (C32518b) obj);
            }
        });
    }

    public EditTaskViewModel(@NonNull Application application) {
        super(application);
        this.f45589b = new MediatorLiveData<>();
        this.f45588a = new C12313g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m51102a(EditTaskViewModel editTaskViewModel, C32518b c32518b) {
        editTaskViewModel.getClass();
        if (!c32518b.m132375f()) {
            if (c32518b.m132376g()) {
                T t11 = c32518b.f125855c;
                if (t11 != 0) {
                    editTaskViewModel.f45589b.postValue((CourseBaseResponse) t11);
                    return;
                }
                return;
            }
            if (c32518b.m132373d()) {
                CourseBaseResponse courseBaseResponse = new CourseBaseResponse();
                courseBaseResponse.setErrorMsg("重命名失败");
                editTaskViewModel.f45589b.postValue(courseBaseResponse);
            }
        }
    }
}
