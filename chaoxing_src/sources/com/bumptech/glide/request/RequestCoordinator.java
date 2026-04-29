package com.bumptech.glide.request;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface RequestCoordinator {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        public boolean isComplete() {
            return this.isComplete;
        }

        RequestState(boolean z11) {
            this.isComplete = z11;
        }
    }

    /* renamed from: a */
    boolean mo18225a();

    /* renamed from: b */
    void mo18226b(InterfaceC5573e interfaceC5573e);

    /* renamed from: c */
    boolean mo18227c(InterfaceC5573e interfaceC5573e);

    /* renamed from: d */
    boolean mo18228d(InterfaceC5573e interfaceC5573e);

    /* renamed from: g */
    void mo18229g(InterfaceC5573e interfaceC5573e);

    RequestCoordinator getRoot();

    /* renamed from: i */
    boolean mo18230i(InterfaceC5573e interfaceC5573e);
}
