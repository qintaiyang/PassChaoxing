package com.umeng.message.proguard;

import com.umeng.umzid.IZIDCompletionCallback;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.g6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31105g6 implements IZIDCompletionCallback {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f119920a;

    /* renamed from: b */
    public final /* synthetic */ CountDownLatch f119921b;

    public C31105g6(AtomicReference atomicReference, CountDownLatch countDownLatch) {
        this.f119920a = atomicReference;
        this.f119921b = countDownLatch;
    }

    @Override // com.umeng.umzid.IZIDCompletionCallback
    public final void onFailure(String str, String str2) {
        try {
            this.f119921b.countDown();
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.umzid.IZIDCompletionCallback
    public final void onSuccess(String str) {
        try {
            this.f119920a.set(str);
            this.f119921b.countDown();
        } catch (Throwable unused) {
        }
    }
}
