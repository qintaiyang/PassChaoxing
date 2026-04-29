package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5578j implements RequestCoordinator, InterfaceC5573e {

    /* renamed from: a */
    @Nullable
    public final RequestCoordinator f16537a;

    /* renamed from: b */
    public final Object f16538b;

    /* renamed from: c */
    public volatile InterfaceC5573e f16539c;

    /* renamed from: d */
    public volatile InterfaceC5573e f16540d;

    /* renamed from: e */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f16541e;

    /* renamed from: f */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f16542f;

    /* renamed from: g */
    @GuardedBy("requestLock")
    public boolean f16543g;

    @GuardedBy("requestLock")
    /* renamed from: j */
    private boolean m18379j() {
        RequestCoordinator requestCoordinator = this.f16537a;
        return requestCoordinator == null || requestCoordinator.mo18230i(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    private boolean m18380k() {
        RequestCoordinator requestCoordinator = this.f16537a;
        return requestCoordinator == null || requestCoordinator.mo18227c(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: l */
    private boolean m18381l() {
        RequestCoordinator requestCoordinator = this.f16537a;
        return requestCoordinator == null || requestCoordinator.mo18228d(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: a */
    public boolean mo18225a() {
        boolean z11;
        synchronized (this.f16538b) {
            try {
                z11 = this.f16540d.mo18225a() || this.f16539c.mo18225a();
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public void mo18226b(InterfaceC5573e interfaceC5573e) {
        synchronized (this.f16538b) {
            try {
                if (interfaceC5573e.equals(this.f16540d)) {
                    this.f16542f = RequestCoordinator.RequestState.SUCCESS;
                    return;
                }
                this.f16541e = RequestCoordinator.RequestState.SUCCESS;
                RequestCoordinator requestCoordinator = this.f16537a;
                if (requestCoordinator != null) {
                    requestCoordinator.mo18226b(this);
                }
                if (!this.f16542f.isComplete()) {
                    this.f16540d.clear();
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
        synchronized (this.f16538b) {
            try {
                z11 = m18380k() && interfaceC5573e.equals(this.f16539c) && !mo18225a();
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public void clear() {
        synchronized (this.f16538b) {
            this.f16543g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f16541e = requestState;
            this.f16542f = requestState;
            this.f16540d.clear();
            this.f16539c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public boolean mo18228d(InterfaceC5573e interfaceC5573e) {
        boolean z11;
        synchronized (this.f16538b) {
            try {
                z11 = m18381l() && (interfaceC5573e.equals(this.f16539c) || this.f16541e != RequestCoordinator.RequestState.SUCCESS);
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: e */
    public boolean mo18236e() {
        boolean z11;
        synchronized (this.f16538b) {
            z11 = this.f16541e == RequestCoordinator.RequestState.CLEARED;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: f */
    public boolean mo18237f(InterfaceC5573e interfaceC5573e) {
        if (interfaceC5573e instanceof C5578j) {
            C5578j c5578j = (C5578j) interfaceC5573e;
            if (this.f16539c != null ? this.f16539c.mo18237f(c5578j.f16539c) : c5578j.f16539c == null) {
                if (this.f16540d == null) {
                    if (c5578j.f16540d == null) {
                        return true;
                    }
                } else if (this.f16540d.mo18237f(c5578j.f16540d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: g */
    public void mo18229g(InterfaceC5573e interfaceC5573e) {
        synchronized (this.f16538b) {
            try {
                if (!interfaceC5573e.equals(this.f16539c)) {
                    this.f16542f = RequestCoordinator.RequestState.FAILED;
                    return;
                }
                this.f16541e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f16537a;
                if (requestCoordinator != null) {
                    requestCoordinator.mo18229g(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f16538b) {
            try {
                RequestCoordinator requestCoordinator = this.f16537a;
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
        synchronized (this.f16538b) {
            try {
                this.f16543g = true;
                try {
                    if (this.f16541e != RequestCoordinator.RequestState.SUCCESS) {
                        RequestCoordinator.RequestState requestState = this.f16542f;
                        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState != requestState2) {
                            this.f16542f = requestState2;
                            this.f16540d.mo18239h();
                        }
                    }
                    if (this.f16543g) {
                        RequestCoordinator.RequestState requestState3 = this.f16541e;
                        RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState3 != requestState4) {
                            this.f16541e = requestState4;
                            this.f16539c.mo18239h();
                        }
                    }
                    this.f16543g = false;
                } catch (Throwable th2) {
                    this.f16543g = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: i */
    public boolean mo18230i(InterfaceC5573e interfaceC5573e) {
        boolean z11;
        synchronized (this.f16538b) {
            try {
                z11 = m18379j() && interfaceC5573e.equals(this.f16539c) && this.f16541e != RequestCoordinator.RequestState.PAUSED;
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public boolean isComplete() {
        boolean z11;
        synchronized (this.f16538b) {
            z11 = this.f16541e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f16538b) {
            z11 = this.f16541e == RequestCoordinator.RequestState.RUNNING;
        }
        return z11;
    }

    /* renamed from: m */
    public void m18382m(InterfaceC5573e interfaceC5573e, InterfaceC5573e interfaceC5573e2) {
        this.f16539c = interfaceC5573e;
        this.f16540d = interfaceC5573e2;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public void pause() {
        synchronized (this.f16538b) {
            try {
                if (!this.f16542f.isComplete()) {
                    this.f16542f = RequestCoordinator.RequestState.PAUSED;
                    this.f16540d.pause();
                }
                if (!this.f16541e.isComplete()) {
                    this.f16541e = RequestCoordinator.RequestState.PAUSED;
                    this.f16539c.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C5578j(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f16541e = requestState;
        this.f16542f = requestState;
        this.f16538b = obj;
        this.f16537a = requestCoordinator;
    }
}
