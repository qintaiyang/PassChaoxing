package com.chaoxing.library.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import be.C2947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EventLiveData<T> extends MutableLiveData<T> {

    /* renamed from: a */
    public final String f26555a;

    /* renamed from: a */
    public String m31318a() {
        return this.f26555a;
    }

    public EventLiveData(String key) {
        this.f26555a = key;
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(@NonNull Observer<? super T> observer) {
        super.removeObserver(observer);
        if (!hasObservers()) {
            C2947a.m4220d(this.f26555a);
        }
    }
}
