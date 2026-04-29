package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34349f;
import io.reactivex.InterfaceC34351g;
import io.reactivex.exceptions.C34348a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34429q extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f130013a;

    /* renamed from: b */
    public final InterfaceC34349f f130014b;

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        try {
            this.f130013a.mo137903d(this.f130014b.m137959a(interfaceC34337d));
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
        }
    }

    public C34429q(InterfaceC34351g interfaceC34351g, InterfaceC34349f interfaceC34349f) {
        this.f130013a = interfaceC34351g;
        this.f130014b = interfaceC34349f;
    }
}
