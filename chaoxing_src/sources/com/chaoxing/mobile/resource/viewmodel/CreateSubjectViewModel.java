package com.chaoxing.mobile.resource.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.bean.SubjectResponse;
import com.chaoxing.mobile.resource.persistence.C21246l;
import de.C32518b;
import okhttp3.MultipartBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateSubjectViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C21246l f79657a;

    /* renamed from: a */
    public LiveData<C32518b<SubjectResponse<Resource>>> m85314a(MultipartBody params) {
        return this.f79657a.m83906c(params);
    }

    /* renamed from: b */
    public LiveData<C32518b<SubjectResponse<Resource>>> m85315b(MultipartBody params) {
        return this.f79657a.m83908e(params);
    }

    public CreateSubjectViewModel(@NonNull Application application) {
        super(application);
        this.f79657a = new C21246l();
    }
}
