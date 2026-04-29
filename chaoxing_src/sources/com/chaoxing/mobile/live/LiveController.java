package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveController extends RelativeLayout implements InterfaceC16701t3, InterfaceC16696s3 {

    /* renamed from: a */
    public LiveStreamer f58728a;

    /* renamed from: b */
    public LivePlayer f58729b;

    /* renamed from: c */
    public InterfaceC16671n3 f58730c;

    /* renamed from: d */
    public boolean f58731d;

    /* renamed from: e */
    public boolean f58732e;

    public LiveController(Context context) {
        super(context);
    }

    /* renamed from: r */
    public void m63754r(final String showInvite, final String source, final String sourceKey) {
        this.f58732e = true;
        this.f58731d = true;
        m63747k();
        this.f58728a.m64397U0(showInvite, source, sourceKey);
    }

    public LiveController(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16696s3
    /* renamed from: a */
    public void mo63737a(LiveParams liveParams, String subTitle) {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63410a(liveParams, subTitle);
        }
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16696s3
    /* renamed from: b */
    public void mo63738b(LiveParams liveParams) {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63413d(liveParams);
        }
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16696s3
    /* renamed from: c */
    public void mo63739c(LiveParams liveParams, WindowStyle style, int width, int height) {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63411b(liveParams, style, width, height);
        }
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16701t3
    /* renamed from: d */
    public void mo63740d(LiveParams liveParams, WindowStyle style, int width, int height) {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63417h(liveParams, style, width, height);
        }
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16701t3
    /* renamed from: e */
    public void mo63741e(LiveParams params) {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63414e(params);
        }
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16701t3
    /* renamed from: f */
    public void mo63742f(boolean isForceHToV, boolean isHToVForced, boolean isForceVToH, boolean isVToHForced) {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63412c(isForceHToV, isHToVForced, isForceVToH, isVToHForced);
        }
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16701t3
    /* renamed from: g */
    public void mo63743g(LiveParams liveParams, String subTitle) {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63410a(liveParams, subTitle);
        }
    }

    public LivePlayer getLivePlayer() {
        return this.f58729b;
    }

    public LiveStreamer getLiveStreamer() {
        return this.f58728a;
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16701t3
    /* renamed from: h */
    public void mo63744h(LiveParams liveParams) {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63416g(liveParams);
        }
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16696s3
    /* renamed from: i */
    public void mo63745i(boolean isForceHToV, boolean isHToVForced, boolean isForceVToH, boolean isVToHForced) {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63412c(isForceHToV, isHToVForced, isForceVToH, isVToHForced);
        }
    }

    /* renamed from: j */
    public final void m63746j() {
        if (this.f58729b == null) {
            LivePlayer livePlayer = new LivePlayer(getContext());
            this.f58729b = livePlayer;
            livePlayer.setLiveController(this);
            this.f58729b.setOnPullListener(this);
            addView(this.f58729b);
        }
    }

    /* renamed from: k */
    public final void m63747k() {
        if (this.f58728a == null) {
            LiveStreamer liveStreamer = new LiveStreamer(getContext());
            this.f58728a = liveStreamer;
            liveStreamer.setLiveController(this);
            this.f58728a.setOnPushListener(this);
            addView(this.f58728a);
        }
    }

    /* renamed from: l */
    public boolean m63748l(LiveParams liveParams) {
        return C26117w.m106852d(liveParams.getPuid() + "", AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: m */
    public boolean m63749m() throws LiveException {
        if (this.f58732e) {
            return this.f58731d ? this.f58728a.m64392P0() : this.f58729b.m63879H0();
        }
        throw new LiveException("onStart() must be invoked before onBack()");
    }

    /* renamed from: n */
    public void m63750n() throws LiveException {
        if (!this.f58732e) {
            throw new LiveException("onStart() must be invoked before onDestroy()");
        }
        if (this.f58731d) {
            this.f58728a.m64393Q0();
            this.f58728a = null;
        } else {
            this.f58729b.m63880I0();
            this.f58729b = null;
        }
    }

    /* renamed from: o */
    public void m63751o() throws LiveException {
        if (!this.f58732e) {
            throw new LiveException("onStart() must be invoked before onPause()");
        }
        if (this.f58731d) {
            this.f58728a.m64394R0();
        } else {
            this.f58729b.m63881J0();
        }
    }

    /* renamed from: p */
    public void m63752p() throws LiveException {
        if (!this.f58732e) {
            throw new LiveException("onStart() must be invoked before onResume()");
        }
        if (this.f58731d) {
            this.f58728a.m64395S0();
        } else {
            this.f58729b.m63882K0();
        }
    }

    /* renamed from: q */
    public void m63753q(LiveParams liveParams, String subTitle, boolean isStartFromFloatView) throws LiveException {
        if (liveParams == null) {
            throw new LiveException("liveParams instance is null");
        }
        this.f58732e = true;
        boolean zM63748l = m63748l(liveParams);
        this.f58731d = zM63748l;
        if (zM63748l) {
            m63747k();
            this.f58728a.m64396T0(liveParams, subTitle, isStartFromFloatView);
        } else {
            m63746j();
            this.f58729b.m63883L0(liveParams, subTitle, isStartFromFloatView);
        }
    }

    /* renamed from: s */
    public void m63755s() {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63418i();
        }
    }

    public void setOnLiveCallback(InterfaceC16671n3 onLiveCallback) {
        this.f58730c = onLiveCallback;
    }

    public void setScreenOrientation(int orientation) {
        LiveStreamer liveStreamer = this.f58728a;
        if (liveStreamer != null) {
            liveStreamer.setScreenOrientation(orientation);
        }
    }

    /* renamed from: t */
    public void m63756t() {
        InterfaceC16671n3 interfaceC16671n3 = this.f58730c;
        if (interfaceC16671n3 != null) {
            interfaceC16671n3.mo63415f();
        }
    }

    public LiveController(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
