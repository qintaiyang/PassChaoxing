package com.chaoxing.mobile.fanya.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.CourseManageItem;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12312f;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseTeacherListModel extends AndroidViewModel {

    /* renamed from: a */
    public final C12312f f45587a;

    /* renamed from: a */
    public LiveData<CourseBaseResponse> m51099a(String courseId, String personId, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f45587a.m47555b(courseId, personId, owner, callback);
    }

    /* renamed from: b */
    public LiveData<List<CourseManageItem>> m51100b(String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f45587a.m47556d(courseId, owner, callback);
    }

    /* renamed from: c */
    public LiveData<CourseAuthority> m51101c(String mCourseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f45587a.m47557e(mCourseId, owner, callback);
    }

    public CourseTeacherListModel(@NonNull Application application) {
        super(application);
        this.f45587a = C12312f.m47554c(application);
    }
}
