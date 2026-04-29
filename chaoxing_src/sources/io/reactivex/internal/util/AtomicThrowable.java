package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean addThrowable(Throwable th2) {
        return ExceptionHelper.m138442a(this, th2);
    }

    public boolean isTerminated() {
        if (get() == ExceptionHelper.f132029a) {
            return true;
        }
        return false;
    }

    public Throwable terminate() {
        return ExceptionHelper.m138444c(this);
    }
}
