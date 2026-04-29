package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ReplayController extends RelativeLayout implements InterfaceC16696s3 {

    /* renamed from: a */
    public LiveReplay f59276a;

    /* renamed from: b */
    public InterfaceC16706u3 f59277b;

    public ReplayController(Context context) {
        super(context);
        m64544d();
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16696s3
    /* renamed from: a */
    public void mo63737a(LiveParams liveParams, String subTitle) {
        InterfaceC16706u3 interfaceC16706u3 = this.f59277b;
        if (interfaceC16706u3 != null) {
            interfaceC16706u3.mo64538a(liveParams, subTitle);
        }
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16696s3
    /* renamed from: b */
    public void mo63738b(LiveParams liveParams) {
        InterfaceC16706u3 interfaceC16706u3 = this.f59277b;
        if (interfaceC16706u3 != null) {
            interfaceC16706u3.mo64541d(liveParams);
        }
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16696s3
    /* renamed from: c */
    public void mo63739c(LiveParams liveParams, WindowStyle style, int width, int height) {
        InterfaceC16706u3 interfaceC16706u3 = this.f59277b;
        if (interfaceC16706u3 != null) {
            interfaceC16706u3.mo64539b(liveParams, style, width, height);
        }
    }

    /* renamed from: d */
    public final void m64544d() {
        LiveReplay liveReplay = new LiveReplay(getContext());
        this.f59276a = liveReplay;
        liveReplay.setOnPullListener(this);
        addView(this.f59276a);
    }

    /* renamed from: e */
    public boolean m64545e() {
        return this.f59276a.m64172j1();
    }

    /* renamed from: f */
    public void m64546f() {
        this.f59276a.m64173k1();
    }

    /* renamed from: g */
    public void m64547g() throws IllegalStateException {
        this.f59276a.m64174l1();
    }

    public LiveReplay getReplay() {
        return this.f59276a;
    }

    /* renamed from: h */
    public void m64548h() throws IllegalStateException {
        this.f59276a.m64175m1();
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16696s3
    /* renamed from: i */
    public void mo63745i(boolean isForceHToV, boolean isHToVForced, boolean isForceVToH, boolean isVToHForced) {
        InterfaceC16706u3 interfaceC16706u3 = this.f59277b;
        if (interfaceC16706u3 != null) {
            interfaceC16706u3.mo64540c(isForceHToV, isHToVForced, isForceVToH, isVToHForced);
        }
    }

    /* renamed from: j */
    public void m64549j(LiveParams liveParams, String subTitle, boolean isStartFromFloatView) throws LiveException {
        if (liveParams == null) {
            throw new LiveException("liveParams is null");
        }
        this.f59276a.m64176n1(liveParams, subTitle, isStartFromFloatView);
    }

    public void setOnReplayCallback(InterfaceC16706u3 onReplayCallback) {
        this.f59277b = onReplayCallback;
    }

    public ReplayController(Context context, AttributeSet attrs) {
        super(context, attrs);
        m64544d();
    }

    public ReplayController(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m64544d();
    }
}
