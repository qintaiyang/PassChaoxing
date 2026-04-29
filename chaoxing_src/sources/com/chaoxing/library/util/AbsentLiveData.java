package com.chaoxing.library.util;

import androidx.lifecycle.LiveData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AbsentLiveData<T> extends LiveData {
    private AbsentLiveData() {
        postValue(null);
    }

    /* renamed from: a */
    public static <T> LiveData<T> m31320a() {
        return new AbsentLiveData();
    }

    /* renamed from: b */
    public static <T> LiveData<T> m31321b(T data) {
        return new AbsentLiveData(data);
    }

    public AbsentLiveData(T data) {
        postValue(data);
    }
}
