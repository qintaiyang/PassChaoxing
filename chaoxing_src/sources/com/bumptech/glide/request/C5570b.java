package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5570b implements RequestCoordinator, InterfaceC5573e {

    /* renamed from: a */
    public final Object f16512a;

    /* renamed from: b */
    @Nullable
    public final RequestCoordinator f16513b;

    /* renamed from: c */
    public volatile InterfaceC5573e f16514c;

    /* renamed from: d */
    public volatile InterfaceC5573e f16515d;

    /* renamed from: e */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f16516e;

    /* renamed from: f */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f16517f;

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: a */
    public boolean mo18225a() {
        boolean z11;
        synchronized (this.f16512a) {
            try {
                z11 = this.f16514c.mo18225a() || this.f16515d.mo18225a();
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public void mo18226b(InterfaceC5573e interfaceC5573e) {
        synchronized (this.f16512a) {
            try {
                if (interfaceC5573e.equals(this.f16514c)) {
                    this.f16516e = RequestCoordinator.RequestState.SUCCESS;
                } else if (interfaceC5573e.equals(this.f16515d)) {
                    this.f16517f = RequestCoordinator.RequestState.SUCCESS;
                }
                RequestCoordinator requestCoordinator = this.f16513b;
                if (requestCoordinator != null) {
                    requestCoordinator.mo18226b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo18227c(InterfaceC5573e interfaceC5573e) {
        boolean z11;
        synchronized (this.f16512a) {
            try {
                z11 = m18343l() && m18341j(interfaceC5573e);
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public void clear() {
        synchronized (this.f16512a) {
            try {
                RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
                this.f16516e = requestState;
                this.f16514c.clear();
                if (this.f16517f != requestState) {
                    this.f16517f = requestState;
                    this.f16515d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public boolean mo18228d(InterfaceC5573e interfaceC5573e) {
        boolean zM18344m;
        synchronized (this.f16512a) {
            zM18344m = m18344m();
        }
        return zM18344m;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: e */
    public boolean mo18236e() {
        boolean z11;
        synchronized (this.f16512a) {
            try {
                RequestCoordinator.RequestState requestState = this.f16516e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
                z11 = requestState == requestState2 && this.f16517f == requestState2;
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: f */
    public boolean mo18237f(InterfaceC5573e interfaceC5573e) {
        if (interfaceC5573e instanceof C5570b) {
            C5570b c5570b = (C5570b) interfaceC5573e;
            if (this.f16514c.mo18237f(c5570b.f16514c) && this.f16515d.mo18237f(c5570b.f16515d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: g */
    public void mo18229g(InterfaceC5573e interfaceC5573e) {
        synchronized (this.f16512a) {
            try {
                if (interfaceC5573e.equals(this.f16515d)) {
                    this.f16517f = RequestCoordinator.RequestState.FAILED;
                    RequestCoordinator requestCoordinator = this.f16513b;
                    if (requestCoordinator != null) {
                        requestCoordinator.mo18229g(this);
                    }
                    return;
                }
                this.f16516e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f16517f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f16517f = requestState2;
                    this.f16515d.mo18239h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f16512a) {
            try {
                RequestCoordinator requestCoordinator = this.f16513b;
                root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: h */
    public void mo18239h() {
        synchronized (this.f16512a) {
            try {
                RequestCoordinator.RequestState requestState = this.f16516e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f16516e = requestState2;
                    this.f16514c.mo18239h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: i */
    public boolean mo18230i(InterfaceC5573e interfaceC5573e) {
        boolean z11;
        synchronized (this.f16512a) {
            try {
                z11 = m18342k() && interfaceC5573e.equals(this.f16514c);
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public boolean isComplete() {
        boolean z11;
        synchronized (this.f16512a) {
            try {
                RequestCoordinator.RequestState requestState = this.f16516e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
                z11 = requestState == requestState2 || this.f16517f == requestState2;
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f16512a) {
            try {
                RequestCoordinator.RequestState requestState = this.f16516e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                z11 = requestState == requestState2 || this.f16517f == requestState2;
            } finally {
            }
        }
        return z11;
    }

    @GuardedBy("requestLock")
    /* renamed from: j */
    public final boolean m18341j(InterfaceC5573e interfaceC5573e) {
        RequestCoordinator.RequestState requestState = this.f16516e;
        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.FAILED;
        if (requestState != requestState2) {
            return interfaceC5573e.equals(this.f16514c);
        }
        if (!interfaceC5573e.equals(this.f16515d)) {
            return false;
        }
        RequestCoordinator.RequestState requestState3 = this.f16517f;
        return requestState3 == RequestCoordinator.RequestState.SUCCESS || requestState3 == requestState2;
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    public final boolean m18342k() {
        RequestCoordinator requestCoordinator = this.f16513b;
        return requestCoordinator == null || requestCoordinator.mo18230i(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: l */
    public final boolean m18343l() {
        RequestCoordinator requestCoordinator = this.f16513b;
        return requestCoordinator == null || requestCoordinator.mo18227c(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: m */
    public final boolean m18344m() {
        RequestCoordinator requestCoordinator = this.f16513b;
        return requestCoordinator == null || requestCoordinator.mo18228d(this);
    }

    /* renamed from: n */
    public void m18345n(InterfaceC5573e interfaceC5573e, InterfaceC5573e interfaceC5573e2) {
        this.f16514c = interfaceC5573e;
        this.f16515d = interfaceC5573e2;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public void pause() {
        synchronized (this.f16512a) {
            try {
                RequestCoordinator.RequestState requestState = this.f16516e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState == requestState2) {
                    this.f16516e = RequestCoordinator.RequestState.PAUSED;
                    this.f16514c.pause();
                }
                if (this.f16517f == requestState2) {
                    this.f16517f = RequestCoordinator.RequestState.PAUSED;
                    this.f16515d.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C5570b(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f16516e = requestState;
        this.f16517f = requestState;
        this.f16512a = obj;
        this.f16513b = requestCoordinator;
    }
}
