package com.chaoxing.mobile.resource.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.resource.persistence.C21246l;
import de.C32518b;
import okhttp3.MultipartBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddSubjectUnitViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C21246l f79652a;

    /* renamed from: a */
    public LiveData<C32518b<String>> m85309a(MultipartBody params) {
        return this.f79652a.m83913j(params);
    }

    public AddSubjectUnitViewModel(@NonNull Application application) {
        super(application);
        this.f79652a = new C21246l();
    }
}
