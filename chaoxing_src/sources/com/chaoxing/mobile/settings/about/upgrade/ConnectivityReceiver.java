package com.chaoxing.mobile.settings.about.upgrade;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ConnectivityReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public final MutableLiveData<Boolean> f81186a = new MutableLiveData<>();

    /* renamed from: a */
    public LiveData<Boolean> m87719a() {
        return this.f81186a;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.f81186a.postValue(Boolean.valueOf(C33960f.m137136l(context)));
    }
}
