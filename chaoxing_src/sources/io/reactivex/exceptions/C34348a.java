package io.reactivex.exceptions;

import io.reactivex.internal.util.ExceptionHelper;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.exceptions.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34348a {
    /* renamed from: b */
    public static void m137958b(@InterfaceC38909e Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    public C34348a() {
        throw new IllegalStateException("No instances!");
    }

    @InterfaceC38909e
    /* renamed from: a */
    public static RuntimeException m137957a(@InterfaceC38909e Throwable th2) {
        throw ExceptionHelper.m138447f(th2);
    }
}
