package com.chaoxing.mobile.clouddisk.upload;

import io.reactivex.observers.AbstractC34840a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.upload.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC10815j<T> extends AbstractC34840a<T> {
    /* renamed from: c */
    public abstract void m41182c(long uploadLength, long totalLength);

    /* renamed from: e */
    public abstract void m41184e(Throwable e11);

    /* renamed from: f */
    public abstract void m41185f(T t11);

    /* renamed from: d */
    public void m41183d(long uploadLength, long totalLength) {
        m41182c(uploadLength, totalLength);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable e11) {
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
    }
}
