package io.reactivex.disposables;

import io.reactivex.internal.util.ExceptionHelper;
import p40.InterfaceC38909e;
import r40.InterfaceC39426a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class ActionDisposable extends ReferenceDisposable<InterfaceC39426a> {
    private static final long serialVersionUID = -8219729196779211169L;

    @Override // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(@InterfaceC38909e InterfaceC39426a interfaceC39426a) {
        try {
            interfaceC39426a.run();
        } catch (Throwable th2) {
            throw ExceptionHelper.m138447f(th2);
        }
    }

    public ActionDisposable(InterfaceC39426a interfaceC39426a) {
        super(interfaceC39426a);
    }
}
