package com.chaoxing.beacon;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BeaconViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MutableLiveData<Boolean> f20056a;

    /* renamed from: a */
    public MutableLiveData<Boolean> m23630a() {
        return this.f20056a;
    }

    /* renamed from: b */
    public void m23631b(Boolean bool) {
        this.f20056a.setValue(bool);
    }

    public BeaconViewModel(@NonNull Application application) {
        super(application);
        this.f20056a = new MutableLiveData<>();
    }
}
