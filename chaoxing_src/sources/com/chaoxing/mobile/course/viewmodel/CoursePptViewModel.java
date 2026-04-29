package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.persistence.C11600u;
import com.chaoxing.mobile.fanya.ClassPPT;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CoursePptViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C11600u f41152a;

    /* renamed from: a */
    public LiveData<C32518b<DataModel<ClassPPT>>> m46026a(String courseId, String teachPlanId, String paid) {
        return this.f41152a.m44675a(courseId, teachPlanId, paid);
    }

    public CoursePptViewModel(@NonNull Application application) {
        super(application);
        this.f41152a = C11600u.m44674b();
    }
}
