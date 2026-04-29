package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.bean.CourseChat;
import com.chaoxing.mobile.course.persistence.C11578g0;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import ml.C37768e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OneKeyChatViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<Clazz>> f41192a;

    /* renamed from: b */
    public List<Clazz> f41193b;

    /* renamed from: c */
    public String f41194c;

    /* renamed from: d */
    public String f41195d;

    /* renamed from: e */
    public String f41196e;

    /* renamed from: b */
    public List<Clazz> m46090b() {
        return this.f41193b;
    }

    /* renamed from: c */
    public LiveData<List<Clazz>> m46091c() {
        return this.f41192a;
    }

    /* renamed from: d */
    public void m46092d(String clazzId) {
        this.f41194c = clazzId;
    }

    /* renamed from: e */
    public void m46093e(String clazzName) {
        this.f41196e = clazzName;
    }

    /* renamed from: f */
    public void m46094f(String courseId) {
        this.f41195d = courseId;
    }

    public OneKeyChatViewModel(@NonNull Application application) {
        super(application);
        this.f41192a = new MediatorLiveData<>();
        this.f41193b = new ArrayList();
    }

    /* renamed from: a */
    public LiveData<C32518b<DataModel<CourseChat>>> m46089a(String chatName) {
        return C11578g0.m44466b().m44467a(chatName, this.f41194c, this.f41195d, C37768e.m155323q(getApplication()).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f41195d));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
