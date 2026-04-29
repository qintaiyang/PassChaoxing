package com.chaoxing.mobile.resource.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.resource.bean.SubjectList;
import com.chaoxing.mobile.resource.bean.SubjectResponse;
import com.chaoxing.mobile.resource.bean.SubjectResponse2;
import com.chaoxing.mobile.resource.persistence.C21246l;
import de.C32518b;
import okhttp3.MultipartBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C21246l f79669a;

    /* renamed from: a */
    public LiveData<C32518b<SubjectResponse>> m85338a(String sujectId, String nodeId) {
        return this.f79669a.m83909f(sujectId, nodeId);
    }

    /* renamed from: b */
    public LiveData<C32518b<SubjectList>> m85339b(String id2) {
        return this.f79669a.m83905b(id2);
    }

    /* renamed from: c */
    public LiveData<C32518b<SubjectResponse2>> m85340c(MultipartBody params) {
        return this.f79669a.m83911h(params);
    }

    /* renamed from: d */
    public LiveData<C32518b<SubjectResponse2>> m85341d(MultipartBody params) {
        return this.f79669a.m83912i(params);
    }

    /* renamed from: e */
    public LiveData<C32518b<String>> m85342e(MultipartBody params) {
        return this.f79669a.m83916m(params);
    }

    public SubjectViewModel(@NonNull Application application) {
        super(application);
        this.f79669a = new C21246l();
    }
}
