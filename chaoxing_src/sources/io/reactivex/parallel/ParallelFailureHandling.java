package io.reactivex.parallel;

import r40.InterfaceC39428c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum ParallelFailureHandling implements InterfaceC39428c<Long, Throwable, ParallelFailureHandling> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    @Override // r40.InterfaceC39428c
    public ParallelFailureHandling apply(Long l11, Throwable th2) {
        return this;
    }
}
