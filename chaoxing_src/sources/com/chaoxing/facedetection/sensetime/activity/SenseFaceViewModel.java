package com.chaoxing.facedetection.sensetime.activity;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseFaceViewModel extends AndroidViewModel {

    /* renamed from: a */
    public boolean f21706a;

    /* renamed from: b */
    public boolean f21707b;

    /* renamed from: c */
    public final MutableLiveData<Boolean> f21708c;

    /* renamed from: a */
    public MutableLiveData<Boolean> m25448a() {
        return this.f21708c;
    }

    /* renamed from: b */
    public boolean m25449b() {
        return this.f21708c.getValue() == Boolean.TRUE;
    }

    /* renamed from: c */
    public boolean m25450c() {
        return this.f21707b;
    }

    /* renamed from: d */
    public boolean m25451d() {
        return this.f21706a;
    }

    /* renamed from: e */
    public void m25452e(boolean z11) {
        this.f21707b = z11;
    }

    /* renamed from: f */
    public void m25453f(boolean z11) {
        this.f21706a = z11;
    }

    public SenseFaceViewModel(@NonNull Application application) {
        super(application);
        this.f21708c = new MutableLiveData<>();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
