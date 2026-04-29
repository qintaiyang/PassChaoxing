package com.chaoxing.mobile.common;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CommonLiveData<T> extends MutableLiveData<T> {

    /* renamed from: a */
    public LiveData<T> f36691a;

    /* renamed from: b */
    public Observer<T> f36692b = new C10863a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.CommonLiveData$a */
    public class C10863a implements Observer<T> {
        public C10863a() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable T t11) {
            CommonLiveData.this.setValue(t11);
        }
    }

    /* renamed from: a */
    public void m41415a(LiveData<T> liveData) {
        LiveData<T> liveData2 = this.f36691a;
        if (liveData2 != null) {
            liveData2.removeObserver(this.f36692b);
        }
        this.f36691a = liveData;
        if (liveData != null) {
            liveData.observeForever(this.f36692b);
        }
    }
}
