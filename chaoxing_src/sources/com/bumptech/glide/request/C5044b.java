package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5044b implements RequestCoordinator, InterfaceC5047e {

    /* renamed from: a */
    public final Object f14785a;

    /* renamed from: b */
    @Nullable
    public final RequestCoordinator f14786b;

    /* renamed from: c */
    public volatile InterfaceC5047e f14787c;

    /* renamed from: d */
    public volatile InterfaceC5047e f14788d;

    /* renamed from: e */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f14789e;

    /* renamed from: f */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f14790f;

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.InterfaceC5047e
    /* renamed from: a */
    public boolean mo14955a() {
        boolean z9;
        synchronized (this.f14785a) {
            try {
                z9 = this.f14787c.mo14955a() || this.f14788d.mo14955a();
            } finally {
            }
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public void mo14956b(InterfaceC5047e interfaceC5047e) {
        synchronized (this.f14785a) {
            try {
                if (interfaceC5047e.equals(this.f14787c)) {
                    this.f14789e = RequestCoordinator.RequestState.SUCCESS;
                } else if (interfaceC5047e.equals(this.f14788d)) {
                    this.f14790f = RequestCoordinator.RequestState.SUCCESS;
                }
                RequestCoordinator requestCoordinator = this.f14786b;
                if (requestCoordinator != null) {
                    requestCoordinator.mo14956b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo14957c(InterfaceC5047e interfaceC5047e) {
        boolean z9;
        synchronized (this.f14785a) {
            try {
                z9 = m15073l() && m15071j(interfaceC5047e);
            } finally {
            }
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    public void clear() {
        synchronized (this.f14785a) {
            try {
                RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
                this.f14789e = requestState;
                this.f14787c.clear();
                if (this.f14790f != requestState) {
                    this.f14790f = requestState;
                    this.f14788d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public boolean mo14958d(InterfaceC5047e interfaceC5047e) {
        boolean zM15074m;
        synchronized (this.f14785a) {
            zM15074m = m15074m();
        }
        return zM15074m;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    /* renamed from: e */
    public boolean mo14966e() {
        boolean z9;
        synchronized (this.f14785a) {
            try {
                RequestCoordinator.RequestState requestState = this.f14789e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
                z9 = requestState == requestState2 && this.f14790f == requestState2;
            } finally {
            }
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    /* renamed from: f */
    public boolean mo14967f(InterfaceC5047e interfaceC5047e) {
        if (interfaceC5047e instanceof C5044b) {
            C5044b c5044b = (C5044b) interfaceC5047e;
            if (this.f14787c.mo14967f(c5044b.f14787c) && this.f14788d.mo14967f(c5044b.f14788d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: g */
    public void mo14959g(InterfaceC5047e interfaceC5047e) {
        synchronized (this.f14785a) {
            try {
                if (interfaceC5047e.equals(this.f14788d)) {
                    this.f14790f = RequestCoordinator.RequestState.FAILED;
                    RequestCoordinator requestCoordinator = this.f14786b;
                    if (requestCoordinator != null) {
                        requestCoordinator.mo14959g(this);
                    }
                    return;
                }
                this.f14789e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f14790f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f14790f = requestState2;
                    this.f14788d.mo14969h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f14785a) {
            try {
                RequestCoordinator requestCoordinator = this.f14786b;
                root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    /* renamed from: h */
    public void mo14969h() {
        synchronized (this.f14785a) {
            try {
                RequestCoordinator.RequestState requestState = this.f14789e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f14789e = requestState2;
                    this.f14787c.mo14969h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: i */
    public boolean mo14960i(InterfaceC5047e interfaceC5047e) {
        boolean z9;
        synchronized (this.f14785a) {
            try {
                z9 = m15072k() && interfaceC5047e.equals(this.f14787c);
            } finally {
            }
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    public boolean isComplete() {
        boolean z9;
        synchronized (this.f14785a) {
            try {
                RequestCoordinator.RequestState requestState = this.f14789e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
                z9 = requestState == requestState2 || this.f14790f == requestState2;
            } finally {
            }
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    public boolean isRunning() {
        boolean z9;
        synchronized (this.f14785a) {
            try {
                RequestCoordinator.RequestState requestState = this.f14789e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                z9 = requestState == requestState2 || this.f14790f == requestState2;
            } finally {
            }
        }
        return z9;
    }

    @GuardedBy("requestLock")
    /* renamed from: j */
    public final boolean m15071j(InterfaceC5047e interfaceC5047e) {
        RequestCoordinator.RequestState requestState = this.f14789e;
        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.FAILED;
        if (requestState != requestState2) {
            return interfaceC5047e.equals(this.f14787c);
        }
        if (!interfaceC5047e.equals(this.f14788d)) {
            return false;
        }
        RequestCoordinator.RequestState requestState3 = this.f14790f;
        return requestState3 == RequestCoordinator.RequestState.SUCCESS || requestState3 == requestState2;
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    public final boolean m15072k() {
        RequestCoordinator requestCoordinator = this.f14786b;
        return requestCoordinator == null || requestCoordinator.mo14960i(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: l */
    public final boolean m15073l() {
        RequestCoordinator requestCoordinator = this.f14786b;
        return requestCoordinator == null || requestCoordinator.mo14957c(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: m */
    public final boolean m15074m() {
        RequestCoordinator requestCoordinator = this.f14786b;
        return requestCoordinator == null || requestCoordinator.mo14958d(this);
    }

    /* renamed from: n */
    public void m15075n(InterfaceC5047e interfaceC5047e, InterfaceC5047e interfaceC5047e2) {
        this.f14787c = interfaceC5047e;
        this.f14788d = interfaceC5047e2;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    public void pause() {
        synchronized (this.f14785a) {
            try {
                RequestCoordinator.RequestState requestState = this.f14789e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState == requestState2) {
                    this.f14789e = RequestCoordinator.RequestState.PAUSED;
                    this.f14787c.pause();
                }
                if (this.f14790f == requestState2) {
                    this.f14790f = RequestCoordinator.RequestState.PAUSED;
                    this.f14788d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C5044b(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f14789e = requestState;
        this.f14790f = requestState;
        this.f14785a = obj;
        this.f14786b = requestCoordinator;
    }
}
