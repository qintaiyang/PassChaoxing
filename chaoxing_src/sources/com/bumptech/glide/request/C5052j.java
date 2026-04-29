package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5052j implements RequestCoordinator, InterfaceC5047e {

    /* renamed from: a */
    @Nullable
    public final RequestCoordinator f14810a;

    /* renamed from: b */
    public final Object f14811b;

    /* renamed from: c */
    public volatile InterfaceC5047e f14812c;

    /* renamed from: d */
    public volatile InterfaceC5047e f14813d;

    /* renamed from: e */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f14814e;

    /* renamed from: f */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f14815f;

    /* renamed from: g */
    @GuardedBy("requestLock")
    public boolean f14816g;

    @GuardedBy("requestLock")
    /* renamed from: j */
    private boolean m15109j() {
        RequestCoordinator requestCoordinator = this.f14810a;
        return requestCoordinator == null || requestCoordinator.mo14960i(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    private boolean m15110k() {
        RequestCoordinator requestCoordinator = this.f14810a;
        return requestCoordinator == null || requestCoordinator.mo14957c(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: l */
    private boolean m15111l() {
        RequestCoordinator requestCoordinator = this.f14810a;
        return requestCoordinator == null || requestCoordinator.mo14958d(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.InterfaceC5047e
    /* renamed from: a */
    public boolean mo14955a() {
        boolean z9;
        synchronized (this.f14811b) {
            try {
                z9 = this.f14813d.mo14955a() || this.f14812c.mo14955a();
            } finally {
            }
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public void mo14956b(InterfaceC5047e interfaceC5047e) {
        synchronized (this.f14811b) {
            try {
                if (interfaceC5047e.equals(this.f14813d)) {
                    this.f14815f = RequestCoordinator.RequestState.SUCCESS;
                    return;
                }
                this.f14814e = RequestCoordinator.RequestState.SUCCESS;
                RequestCoordinator requestCoordinator = this.f14810a;
                if (requestCoordinator != null) {
                    requestCoordinator.mo14956b(this);
                }
                if (!this.f14815f.isComplete()) {
                    this.f14813d.clear();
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
        synchronized (this.f14811b) {
            try {
                z9 = m15110k() && interfaceC5047e.equals(this.f14812c) && !mo14955a();
            } finally {
            }
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    public void clear() {
        synchronized (this.f14811b) {
            this.f14816g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f14814e = requestState;
            this.f14815f = requestState;
            this.f14813d.clear();
            this.f14812c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public boolean mo14958d(InterfaceC5047e interfaceC5047e) {
        boolean z9;
        synchronized (this.f14811b) {
            try {
                z9 = m15111l() && (interfaceC5047e.equals(this.f14812c) || this.f14814e != RequestCoordinator.RequestState.SUCCESS);
            } finally {
            }
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    /* renamed from: e */
    public boolean mo14966e() {
        boolean z9;
        synchronized (this.f14811b) {
            z9 = this.f14814e == RequestCoordinator.RequestState.CLEARED;
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    /* renamed from: f */
    public boolean mo14967f(InterfaceC5047e interfaceC5047e) {
        if (interfaceC5047e instanceof C5052j) {
            C5052j c5052j = (C5052j) interfaceC5047e;
            if (this.f14812c != null ? this.f14812c.mo14967f(c5052j.f14812c) : c5052j.f14812c == null) {
                if (this.f14813d == null) {
                    if (c5052j.f14813d == null) {
                        return true;
                    }
                } else if (this.f14813d.mo14967f(c5052j.f14813d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: g */
    public void mo14959g(InterfaceC5047e interfaceC5047e) {
        synchronized (this.f14811b) {
            try {
                if (!interfaceC5047e.equals(this.f14812c)) {
                    this.f14815f = RequestCoordinator.RequestState.FAILED;
                    return;
                }
                this.f14814e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f14810a;
                if (requestCoordinator != null) {
                    requestCoordinator.mo14959g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f14811b) {
            try {
                RequestCoordinator requestCoordinator = this.f14810a;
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
        synchronized (this.f14811b) {
            try {
                this.f14816g = true;
                try {
                    if (this.f14814e != RequestCoordinator.RequestState.SUCCESS) {
                        RequestCoordinator.RequestState requestState = this.f14815f;
                        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState != requestState2) {
                            this.f14815f = requestState2;
                            this.f14813d.mo14969h();
                        }
                    }
                    if (this.f14816g) {
                        RequestCoordinator.RequestState requestState3 = this.f14814e;
                        RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState3 != requestState4) {
                            this.f14814e = requestState4;
                            this.f14812c.mo14969h();
                        }
                    }
                    this.f14816g = false;
                } catch (Throwable th) {
                    this.f14816g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: i */
    public boolean mo14960i(InterfaceC5047e interfaceC5047e) {
        boolean z9;
        synchronized (this.f14811b) {
            try {
                z9 = m15109j() && interfaceC5047e.equals(this.f14812c) && this.f14814e != RequestCoordinator.RequestState.PAUSED;
            } finally {
            }
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    public boolean isComplete() {
        boolean z9;
        synchronized (this.f14811b) {
            z9 = this.f14814e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z9;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    public boolean isRunning() {
        boolean z9;
        synchronized (this.f14811b) {
            z9 = this.f14814e == RequestCoordinator.RequestState.RUNNING;
        }
        return z9;
    }

    /* renamed from: m */
    public void m15112m(InterfaceC5047e interfaceC5047e, InterfaceC5047e interfaceC5047e2) {
        this.f14812c = interfaceC5047e;
        this.f14813d = interfaceC5047e2;
    }

    @Override // com.bumptech.glide.request.InterfaceC5047e
    public void pause() {
        synchronized (this.f14811b) {
            try {
                if (!this.f14815f.isComplete()) {
                    this.f14815f = RequestCoordinator.RequestState.PAUSED;
                    this.f14813d.pause();
                }
                if (!this.f14814e.isComplete()) {
                    this.f14814e = RequestCoordinator.RequestState.PAUSED;
                    this.f14812c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C5052j(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f14814e = requestState;
        this.f14815f = requestState;
        this.f14811b = obj;
        this.f14810a = requestCoordinator;
    }
}
