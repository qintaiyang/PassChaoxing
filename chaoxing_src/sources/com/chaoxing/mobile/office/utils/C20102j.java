package com.chaoxing.mobile.office.utils;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.bean.FaceDataUploadResult;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final /* synthetic */ class C20102j implements Observer {

    /* renamed from: a */
    public final /* synthetic */ MediatorLiveData f73821a;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f73821a.postValue((FaceDataUploadResult) obj);
    }
}
