package com.chaoxing.videoplayer.base;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.p270db.C24978a;
import com.chaoxing.videoplayer.playermanager.C25003e;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import p1061wt.C41235b;
import p1168zt.C41985a;
import p791nt.InterfaceC38010c;
import p791nt.InterfaceC38013f;
import p791nt.InterfaceC38015h;
import yt.C41763a;
import yt.C41764b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class ABSVideoControlView extends ABSVideoView implements View.OnClickListener, View.OnTouchListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: A1 */
    public View f95096A1;

    /* renamed from: B1 */
    public View f95097B1;

    /* renamed from: C0 */
    public int f95098C0;

    /* renamed from: C1 */
    public View f95099C1;

    /* renamed from: D1 */
    public View f95100D1;

    /* renamed from: E1 */
    public View f95101E1;

    /* renamed from: F1 */
    public SeekBar f95102F1;

    /* renamed from: G1 */
    public SeekBar f95103G1;

    /* renamed from: H1 */
    public TextView f95104H1;

    /* renamed from: I1 */
    public TextView f95105I1;

    /* renamed from: J1 */
    public ImageView f95106J1;

    /* renamed from: K1 */
    public ImageView f95107K1;

    /* renamed from: L1 */
    public ImageView f95108L1;

    /* renamed from: M1 */
    public ImageView f95109M1;

    /* renamed from: N1 */
    public TextView f95110N1;

    /* renamed from: O1 */
    public TextView f95111O1;

    /* renamed from: P0 */
    public int f95112P0;

    /* renamed from: P1 */
    public TextView f95113P1;

    /* renamed from: Q1 */
    public TextView f95114Q1;

    /* renamed from: R1 */
    public TextView f95115R1;

    /* renamed from: S1 */
    public TextView f95116S1;

    /* renamed from: T1 */
    public boolean f95117T1;

    /* renamed from: U1 */
    public ViewGroup f95118U1;

    /* renamed from: V0 */
    public int f95119V0;

    /* renamed from: V1 */
    public ViewGroup f95120V1;

    /* renamed from: W0 */
    public int f95121W0;

    /* renamed from: W1 */
    public ViewGroup f95122W1;

    /* renamed from: X0 */
    public int f95123X0;

    /* renamed from: X1 */
    public ViewGroup f95124X1;

    /* renamed from: Y0 */
    public float f95125Y0;

    /* renamed from: Y1 */
    public ViewGroup f95126Y1;

    /* renamed from: Z0 */
    public float f95127Z0;

    /* renamed from: Z1 */
    public RelativeLayout f95128Z1;

    /* renamed from: a0 */
    public int f95129a0;

    /* renamed from: a1 */
    public float f95130a1;

    /* renamed from: a2 */
    public View f95131a2;

    /* renamed from: b0 */
    public int f95132b0;

    /* renamed from: b1 */
    public float f95133b1;

    /* renamed from: b2 */
    public View f95134b2;

    /* renamed from: c0 */
    public int f95135c0;

    /* renamed from: c1 */
    public float f95136c1;

    /* renamed from: c2 */
    public View f95137c2;

    /* renamed from: d1 */
    public boolean f95138d1;

    /* renamed from: d2 */
    public RelativeLayout f95139d2;

    /* renamed from: e1 */
    public boolean f95140e1;

    /* renamed from: e2 */
    public RelativeLayout f95141e2;

    /* renamed from: f1 */
    public boolean f95142f1;

    /* renamed from: f2 */
    public RelativeLayout f95143f2;

    /* renamed from: g1 */
    public boolean f95144g1;

    /* renamed from: g2 */
    public Timer f95145g2;

    /* renamed from: h1 */
    public boolean f95146h1;

    /* renamed from: h2 */
    public Timer f95147h2;

    /* renamed from: i1 */
    public boolean f95148i1;

    /* renamed from: i2 */
    public C24963i f95149i2;

    /* renamed from: j1 */
    public boolean f95150j1;

    /* renamed from: j2 */
    public InterfaceC38010c f95151j2;

    /* renamed from: k1 */
    public boolean f95152k1;

    /* renamed from: k2 */
    public C24962h f95153k2;

    /* renamed from: l1 */
    public boolean f95154l1;

    /* renamed from: l2 */
    public InterfaceC38015h f95155l2;

    /* renamed from: m1 */
    public boolean f95156m1;

    /* renamed from: m2 */
    public C41235b f95157m2;

    /* renamed from: n1 */
    public boolean f95158n1;

    /* renamed from: n2 */
    public Handler f95159n2;

    /* renamed from: o1 */
    public boolean f95160o1;

    /* renamed from: o2 */
    public View.OnClickListener f95161o2;

    /* renamed from: p1 */
    public boolean f95162p1;

    /* renamed from: p2 */
    public GestureDetector f95163p2;

    /* renamed from: q1 */
    public boolean f95164q1;

    /* renamed from: q2 */
    public int f95165q2;

    /* renamed from: r1 */
    public boolean f95166r1;

    /* renamed from: r2 */
    public int f95167r2;

    /* renamed from: s1 */
    public boolean f95168s1;

    /* renamed from: s2 */
    public Runnable f95169s2;

    /* renamed from: t1 */
    public boolean f95170t1;

    /* renamed from: t2 */
    public Runnable f95171t2;

    /* renamed from: u1 */
    public boolean f95172u1;

    /* renamed from: v1 */
    public boolean f95173v1;

    /* renamed from: w1 */
    public boolean f95174w1;

    /* renamed from: x1 */
    public ViewGroup f95175x1;

    /* renamed from: y1 */
    public View f95176y1;

    /* renamed from: z1 */
    public View f95177z1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoControlView$a */
    public class ViewOnClickListenerC24955a implements View.OnClickListener {
        public ViewOnClickListenerC24955a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ABSVideoControlView aBSVideoControlView = ABSVideoControlView.this;
            int i11 = aBSVideoControlView.f95203g;
            if (i11 != 6 && i11 != 7) {
                aBSVideoControlView.mo102230X0();
                ABSVideoControlView aBSVideoControlView2 = ABSVideoControlView.this;
                InterfaceC38010c interfaceC38010c = aBSVideoControlView2.f95151j2;
                if (interfaceC38010c != null) {
                    interfaceC38010c.mo80643a(v11, aBSVideoControlView2.f95160o1);
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoControlView$b */
    public class RunnableC24956b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24956b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int measuredWidth;
            NBSRunnableInstrumentation.preRunMethod(this);
            C41985a c41985a = ABSVideoControlView.this.f95091b;
            int measuredHeight = 32;
            int i11 = 60;
            if (c41985a != null) {
                float fM170023e = c41985a.m170023e();
                if (fM170023e != 90.0f && fM170023e != 270.0f) {
                    measuredWidth = ABSVideoControlView.this.f95091b.m170024f().getMeasuredHeight();
                } else {
                    measuredWidth = ABSVideoControlView.this.f95091b.m170024f().getMeasuredWidth();
                    i11 = 80;
                }
                if (measuredWidth > 0) {
                    measuredHeight = 32 + ((ABSVideoControlView.this.getMeasuredHeight() - measuredWidth) / 2);
                }
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ABSVideoControlView.this.f95116S1.getLayoutParams();
            layoutParams.setMargins(i11, 0, i11, measuredHeight);
            ABSVideoControlView.this.f95116S1.setLayoutParams(layoutParams);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoControlView$c */
    public class C24957c extends GestureDetector.SimpleOnGestureListener {
        public C24957c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            ABSVideoControlView.this.mo89883w1();
            return super.onDoubleTap(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            ABSVideoControlView aBSVideoControlView = ABSVideoControlView.this;
            if (!aBSVideoControlView.f95142f1 && !aBSVideoControlView.f95140e1 && !aBSVideoControlView.f95146h1) {
                aBSVideoControlView.mo102269b1();
            }
            return super.onSingleTapConfirmed(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            super.onLongPress(e11);
            InterfaceC38013f interfaceC38013f = ABSVideoControlView.this.f95198K;
            if (interfaceC38013f != null) {
                interfaceC38013f.mo80638c(e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoControlView$d */
    public class RunnableC24958d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$percent;

        public RunnableC24958d(final int val$percent) {
            this.val$percent = val$percent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ABSVideoControlView aBSVideoControlView = ABSVideoControlView.this;
            int i11 = aBSVideoControlView.f95203g;
            if (i11 != 0 && i11 != 1) {
                int i12 = this.val$percent;
                if (i12 != 0) {
                    aBSVideoControlView.setSecondaryProgressAndText(i12);
                    ABSVideoControlView.this.f95207k = this.val$percent;
                    C41764b.m168903h("Net speed: " + ABSVideoControlView.this.getNetSpeedText() + " percent " + this.val$percent);
                }
                ABSVideoControlView aBSVideoControlView2 = ABSVideoControlView.this;
                SeekBar seekBar = aBSVideoControlView2.f95102F1;
                if (seekBar != null && aBSVideoControlView2.f95216t && aBSVideoControlView2.f95217u && this.val$percent == 0 && seekBar.getProgress() >= ABSVideoControlView.this.f95102F1.getMax() - 1) {
                    ABSVideoControlView.this.m102266Y0();
                }
                ABSVideoControlView aBSVideoControlView3 = ABSVideoControlView.this;
                SeekBar seekBar2 = aBSVideoControlView3.f95103G1;
                if (seekBar2 != null && aBSVideoControlView3.f95216t && aBSVideoControlView3.f95217u && this.val$percent == 0 && seekBar2.getProgress() >= ABSVideoControlView.this.f95103G1.getMax() - 1) {
                    ABSVideoControlView.this.m102266Y0();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoControlView$e */
    public class RunnableC24959e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24959e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ABSVideoControlView.this.m102278k1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoControlView$f */
    public class RunnableC24960f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24960f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ABSVideoControlView.this.mo81227M0();
            ABSVideoControlView aBSVideoControlView = ABSVideoControlView.this;
            aBSVideoControlView.m102283n1(aBSVideoControlView.f95109M1, 8);
            ABSVideoControlView aBSVideoControlView2 = ABSVideoControlView.this;
            if (aBSVideoControlView2.f95150j1 && aBSVideoControlView2.f95215s && aBSVideoControlView2.f95144g1) {
                C41763a.m168886l(aBSVideoControlView2.f95192E);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoControlView$g */
    public class RunnableC24961g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24961g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ABSVideoControlView.this.m102267Z0()) {
                if (!C41763a.m168889o(ABSVideoControlView.this.getContext())) {
                    C6518a.m23605j(ABSVideoControlView.this.getContext(), C24946R.string.net_connection_closed_message).m23623s();
                } else if (!C41763a.m168890p(ABSVideoControlView.this.getContext())) {
                    ABSVideoControlView.this.mo81229a();
                    ABSVideoControlView.this.mo102289t1();
                }
            }
            ABSVideoControlView aBSVideoControlView = ABSVideoControlView.this;
            InterfaceC38013f interfaceC38013f = aBSVideoControlView.f95198K;
            if (interfaceC38013f != null) {
                interfaceC38013f.mo80943C(aBSVideoControlView.f95193F, new Object[0]);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoControlView$h */
    public class C24962h extends TimerTask {
        private C24962h() {
        }

        public /* synthetic */ C24962h(ABSVideoControlView aBSVideoControlView, ViewOnClickListenerC24955a viewOnClickListenerC24955a) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ABSVideoControlView aBSVideoControlView = ABSVideoControlView.this;
            int i11 = aBSVideoControlView.f95203g;
            if (i11 == 0 || i11 == 7 || i11 == 6 || aBSVideoControlView.getActivityContext() == null) {
                return;
            }
            ABSVideoControlView.this.f95159n2.post(ABSVideoControlView.this.f95171t2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoControlView$i */
    public class C24963i extends TimerTask {
        private C24963i() {
        }

        public /* synthetic */ C24963i(ABSVideoControlView aBSVideoControlView, ViewOnClickListenerC24955a viewOnClickListenerC24955a) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ABSVideoControlView aBSVideoControlView = ABSVideoControlView.this;
            int i11 = aBSVideoControlView.f95203g;
            if (i11 == 2 || i11 == 5) {
                aBSVideoControlView.f95159n2.post(ABSVideoControlView.this.f95169s2);
            }
        }
    }

    public ABSVideoControlView(@NonNull Context context) {
        super(context);
        this.f95135c0 = 10;
        this.f95119V0 = -1;
        this.f95121W0 = -1;
        this.f95123X0 = 3500;
        this.f95133b1 = -1.0f;
        this.f95136c1 = 5.0f;
        this.f95138d1 = false;
        this.f95140e1 = false;
        this.f95142f1 = false;
        this.f95144g1 = false;
        this.f95146h1 = false;
        this.f95148i1 = false;
        this.f95150j1 = true;
        this.f95152k1 = true;
        this.f95154l1 = false;
        this.f95156m1 = true;
        this.f95164q1 = false;
        this.f95166r1 = false;
        this.f95168s1 = false;
        this.f95170t1 = false;
        this.f95172u1 = true;
        this.f95173v1 = true;
        this.f95174w1 = true;
        this.f95117T1 = true;
        this.f95159n2 = new Handler(Looper.getMainLooper());
        this.f95163p2 = new GestureDetector(getContext().getApplicationContext(), new C24957c());
        this.f95165q2 = 100;
        this.f95167r2 = 300;
        this.f95169s2 = new RunnableC24959e();
        this.f95171t2 = new RunnableC24960f();
    }

    /* renamed from: A0 */
    public abstract void mo102247A0();

    /* renamed from: B0 */
    public abstract void mo81218B0();

    /* renamed from: C0 */
    public abstract void mo90098C0();

    /* renamed from: H0 */
    public abstract void mo102249H0();

    /* renamed from: I0 */
    public abstract void mo102250I0();

    /* renamed from: J0 */
    public abstract void mo102251J0();

    /* renamed from: M0 */
    public abstract void mo81227M0();

    /* renamed from: N0 */
    public void m102254N0() {
        setStateAndUi(0);
    }

    /* renamed from: b1 */
    public abstract void mo102269b1();

    /* renamed from: c1 */
    public abstract void mo102270c1();

    public abstract int getBottomLandViewId();

    public abstract int getBottomPortViewId();

    public abstract int getControlContainerId();

    public abstract int getTopViewId();

    /* renamed from: o1 */
    public abstract void mo102285o1(float percent);

    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f95170t1 = true;
        int progress = seekBar.getProgress();
        InterfaceC38013f interfaceC38013f = this.f95198K;
        if (interfaceC38013f != null) {
            interfaceC38013f.mo80947l(this.f95193F, Integer.valueOf(progress));
        }
    }

    /* renamed from: p1 */
    public abstract void mo102286p1();

    /* renamed from: q1 */
    public abstract void mo81243q1(float deltaX, String seekTime, int seekTimePosition, String totalTime, int totalTimeDuration);

    /* renamed from: r1 */
    public abstract void mo102287r1();

    /* renamed from: s1 */
    public abstract void mo102288s1(float deltaY, int volumePercent);

    public void setSeekRatio(float seekRatio) {
        if (seekRatio < 0.0f) {
            return;
        }
        this.f95136c1 = seekRatio;
    }

    /* renamed from: t1 */
    public abstract void mo102289t1();

    /* renamed from: w0 */
    public abstract void mo90116w0();

    /* renamed from: x0 */
    public abstract void mo102293x0();

    /* renamed from: y0 */
    public abstract void mo90120y0();

    /* renamed from: z0 */
    public abstract void mo81256z0();

    /* renamed from: A1 */
    public void mo81216A1() {
        int i11;
        if (this.f95142f1) {
            if (this.f95098C0 < 0) {
                this.f95098C0 = 0;
            }
            if (this.f95098C0 > getDuration()) {
                this.f95098C0 = getDuration();
            }
        }
        mo102250I0();
        mo102251J0();
        mo102249H0();
        if (!this.f95142f1 || getVideoManager() == null || ((i11 = this.f95203g) != 2 && i11 != 5)) {
            if (this.f95146h1) {
                if (this.f95198K == null || !m102303H()) {
                    return;
                }
                C41764b.m168903h("onTouchScreenSeekLight");
                this.f95198K.mo156601u(this.f95193F, this.f95195H, this);
                return;
            }
            if (this.f95140e1 && this.f95198K != null && m102303H()) {
                C41764b.m168903h("onTouchScreenSeekVolume");
                this.f95198K.mo156603y(this.f95193F, this.f95195H, this);
                return;
            }
            return;
        }
        try {
            getVideoManager().seekTo(this.f95098C0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        SeekBar seekBar = this.f95102F1;
        if (seekBar != null) {
            seekBar.setProgress(this.f95098C0);
        }
        SeekBar seekBar2 = this.f95103G1;
        if (seekBar2 != null) {
            seekBar2.setProgress(this.f95098C0);
        }
        if (this.f95198K == null || !m102303H()) {
            return;
        }
        C41764b.m168903h("onTouchScreenSeekPosition");
        this.f95198K.mo156595g(this.f95193F, this.f95195H, this);
    }

    /* renamed from: D0 */
    public void m102248D0() {
        RelativeLayout relativeLayout = this.f95128Z1;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    /* renamed from: E0 */
    public void mo81222E0() {
        if (TextUtils.isEmpty(this.f95194G)) {
            C41764b.m168900e("********" + getResources().getString(C24946R.string.no_url));
            return;
        }
        InterfaceC38013f interfaceC38013f = this.f95198K;
        if (interfaceC38013f != null) {
            interfaceC38013f.mo156592B(this.f95193F, this.f95195H, this);
            C6335d.m22919d().mo22905d("playerStatus", this.f95203g + "");
        }
        if (getVideoManager() != null) {
            this.f95210n = getVideoManager().getCurrentPosition() + 15000;
            getVideoManager().seekTo(this.f95210n);
        }
    }

    /* renamed from: F0 */
    public void mo81225F0() {
        if (TextUtils.isEmpty(this.f95194G)) {
            C41764b.m168900e("********" + getResources().getString(C24946R.string.no_url));
            return;
        }
        InterfaceC38013f interfaceC38013f = this.f95198K;
        if (interfaceC38013f != null) {
            interfaceC38013f.mo156598p(this.f95193F, this.f95195H, this);
            C6335d.m22919d().mo22905d("playerStatus", this.f95203g + "");
        }
        try {
            if (getVideoManager() != null) {
                this.f95210n = getVideoManager().getCurrentPosition() - 15000;
                getVideoManager().seekTo(this.f95210n);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22905d("playerStatus_Exception", "5_videoPause" + e11.getMessage());
        }
    }

    /* renamed from: G0 */
    public void mo81226G0() {
        if (TextUtils.isEmpty(this.f95194G)) {
            C41764b.m168900e("********" + getResources().getString(C24946R.string.no_url));
            return;
        }
        int i11 = this.f95203g;
        if (i11 == 0 || i11 == 7) {
            if (m102259S0()) {
                mo102289t1();
                return;
            }
            m102326m0();
        } else if (i11 == 2) {
            try {
                C6335d.m22919d().mo22905d("playerStatus_before", this.f95203g + "");
                mo81229a();
            } catch (Exception e11) {
                e11.printStackTrace();
                C6335d.m22919d().mo22905d("playerStatus_Exception", e11.getMessage());
            }
            if (this.f95203g == 5 && this.f95198K != null && m102303H()) {
                if (this.f95215s) {
                    C41764b.m168903h("onClickStopFullscreen");
                    this.f95198K.mo80945i(this.f95193F, this.f95195H, this);
                } else {
                    C41764b.m168903h("onClickStop");
                    this.f95198K.mo80944D(this.f95193F, this.f95195H, this);
                }
            }
        } else if (i11 == 5) {
            if (this.f95198K != null && m102303H()) {
                if (this.f95215s) {
                    C41764b.m168903h("onClickResumeFullscreen");
                    this.f95198K.mo80951x(this.f95193F, this.f95195H, this);
                } else {
                    C41764b.m168903h("onClickResume");
                    this.f95198K.mo80949r(this.f95193F, this.f95195H, this);
                }
            }
            if (!this.f95217u && !this.f95222z) {
                mo102280l0();
            }
            try {
                getVideoManager().start();
                setStateAndUi(2);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        } else if (i11 == 6) {
            m102326m0();
        }
        C6335d.m22919d().mo22905d("playerStatus", this.f95203g + "");
    }

    /* renamed from: K0 */
    public void m102252K0() {
        ImageView imageView = this.f95107K1;
        if (imageView != null) {
            imageView.performClick();
            return;
        }
        ImageView imageView2 = this.f95106J1;
        if (imageView2 != null) {
            imageView2.performClick();
        }
    }

    /* renamed from: L0 */
    public final void m102253L0() {
        CacheConfig cacheConfig = this.f95213q;
        if (cacheConfig == null || cacheConfig.getCacheMode() != 2) {
            return;
        }
        m102298B();
    }

    /* renamed from: O0 */
    public boolean m102255O0() {
        return this.f95150j1;
    }

    /* renamed from: P0 */
    public boolean m102256P0() {
        return this.f95162p1;
    }

    /* renamed from: Q0 */
    public boolean m102257Q0() {
        return this.f95152k1;
    }

    /* renamed from: S0 */
    public boolean m102259S0() {
        String str = this.f95193F;
        return (str == null || str.startsWith("file") || this.f95193F.startsWith("android.resource") || C41763a.m168890p(getContext()) || !this.f95152k1 || getVideoManager().mo102339d(this.f95192E.getApplicationContext(), this.f95214r)) ? false : true;
    }

    /* renamed from: T0 */
    public boolean m102260T0() {
        return this.f95154l1;
    }

    /* renamed from: U0 */
    public boolean m102261U0() {
        return this.f95156m1;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: W */
    public void mo102263W(String state) {
        this.f95159n2.postDelayed(new RunnableC24961g(), 1500L);
    }

    /* renamed from: X0 */
    public void mo102230X0() {
        if (this.f95160o1) {
            this.f95109M1.setImageResource(C24946R.drawable.ic_video_unlock);
            this.f95160o1 = false;
        } else {
            this.f95109M1.setImageResource(C24946R.drawable.ic_video_lock);
            this.f95160o1 = true;
            mo81227M0();
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: Y */
    public void mo102265Y() {
        if (this.f95164q1) {
            super.m102324j0(this.f95193F, this.f95213q, this.f95199L, this.f95195H);
        }
        super.mo102265Y();
    }

    /* renamed from: Y0 */
    public void m102266Y0() {
        SeekBar seekBar = this.f95102F1;
        if (seekBar != null && this.f95111O1 != null && this.f95110N1 != null) {
            seekBar.setProgress(0);
            this.f95102F1.setSecondaryProgress(0);
            SeekBar seekBar2 = this.f95103G1;
            if (seekBar2 != null) {
                seekBar2.setProgress(0);
                this.f95103G1.setSecondaryProgress(0);
            }
            this.f95110N1.setText(C41763a.m168895u(0));
        }
        SeekBar seekBar3 = this.f95103G1;
        if (seekBar3 == null || this.f95114Q1 == null || this.f95113P1 == null) {
            return;
        }
        seekBar3.setProgress(0);
        this.f95103G1.setSecondaryProgress(0);
        this.f95113P1.setText(C41763a.m168895u(0));
    }

    /* renamed from: Z0 */
    public boolean m102267Z0() {
        String str = this.f95193F;
        return (str == null || str.startsWith("file") || this.f95193F.startsWith("android.resource") || !this.f95152k1 || getVideoManager().mo102339d(this.f95192E.getApplicationContext(), this.f95214r)) ? false : true;
    }

    /* renamed from: a1 */
    public void m102268a1(float percent) {
        float f11 = ((Activity) this.f95192E).getWindow().getAttributes().screenBrightness;
        this.f95133b1 = f11;
        if (f11 <= 0.0f) {
            this.f95133b1 = 0.5f;
        } else if (f11 < 0.01f) {
            this.f95133b1 = 0.01f;
        }
        WindowManager.LayoutParams attributes = ((Activity) this.f95192E).getWindow().getAttributes();
        float f12 = this.f95133b1 + percent;
        attributes.screenBrightness = f12;
        if (f12 > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (f12 < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        mo102285o1(attributes.screenBrightness);
        ((Activity) this.f95192E).getWindow().setAttributes(attributes);
    }

    /* renamed from: d1 */
    public void m102271d1() {
        SeekBar seekBar = this.f95102F1;
        if (seekBar != null && this.f95111O1 != null && this.f95110N1 != null) {
            seekBar.setProgress(0);
            this.f95102F1.setSecondaryProgress(0);
            this.f95110N1.setText(C41763a.m168895u(0));
            this.f95111O1.setText(C41763a.m168895u(0));
        }
        SeekBar seekBar2 = this.f95103G1;
        if (seekBar2 == null || this.f95114Q1 == null || this.f95113P1 == null) {
            return;
        }
        seekBar2.setProgress(0);
        this.f95103G1.setSecondaryProgress(0);
        this.f95113P1.setText(C41763a.m168895u(0));
        this.f95114Q1.setText(C41763a.m168895u(0));
    }

    /* renamed from: e1 */
    public final void m102272e1() {
        if (this.f95220x) {
            this.f95094e = getRenderProxy().m170026i();
        }
    }

    /* renamed from: f1 */
    public void m102273f1(View thumb) {
        RelativeLayout relativeLayout = this.f95128Z1;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.f95128Z1.addView(thumb, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    /* renamed from: g1 */
    public void m102274g1(int state) {
        if (state == 0) {
            mo90120y0();
            m102290u0();
            return;
        }
        if (state == 1) {
            mo90098C0();
            mo81248u1();
            return;
        }
        if (state == 2) {
            mo81218B0();
            mo81248u1();
            return;
        }
        if (state == 3) {
            mo102247A0();
            return;
        }
        if (state == 5) {
            mo81256z0();
            m102290u0();
        } else if (state == 6) {
            mo90116w0();
            m102290u0();
        } else {
            if (state != 7) {
                return;
            }
            mo102293x0();
        }
    }

    public ImageView getBackButton() {
        return this.f95108L1;
    }

    public int getDismissControlTime() {
        return this.f95123X0;
    }

    public int getEnlargeImageRes() {
        int i11 = this.f95121W0;
        return i11 == -1 ? C24946R.drawable.video_enlarge : i11;
    }

    public ViewGroup getLeftContainer() {
        return this.f95122W1;
    }

    public ViewGroup getLoadingContainer() {
        return this.f95126Y1;
    }

    public View getLoadingView() {
        return this.f95101E1;
    }

    public RelativeLayout getMarkView() {
        return this.f95141e2;
    }

    public View getRewindNextButton() {
        return this.f95096A1;
    }

    public View getRewindPreButton() {
        return this.f95177z1;
    }

    public ViewGroup getRightContainer() {
        return this.f95124X1;
    }

    public float getSeekRatio() {
        return this.f95136c1;
    }

    public RelativeLayout getSelfLayout() {
        return this.f95143f2;
    }

    public View getShotScreenButton() {
        return this.f95137c2;
    }

    public int getShrinkImageRes() {
        int i11 = this.f95119V0;
        return i11 == -1 ? C24946R.drawable.video_shrink : i11;
    }

    public TextView getSpeedButton() {
        return this.f95104H1;
    }

    public View getStartButton() {
        return this.f95176y1;
    }

    public View getThumbImageView() {
        return this.f95100D1;
    }

    public RelativeLayout getThumbImageViewLayout() {
        return this.f95128Z1;
    }

    public TextView getTitleTextView() {
        return this.f95115R1;
    }

    public TextView getTvSubtitles() {
        return this.f95116S1;
    }

    public RelativeLayout getUpperView() {
        return this.f95139d2;
    }

    public View getmBottomStart() {
        return this.f95097B1;
    }

    /* renamed from: h1 */
    public void mo81233h1(int progress, int currentTime, int totalTime) {
        if (this.f95170t1) {
            return;
        }
        InterfaceC38015h interfaceC38015h = this.f95155l2;
        if (interfaceC38015h != null && this.f95203g == 2) {
            interfaceC38015h.mo80710b(progress, currentTime, totalTime);
        }
        if (progress != 0) {
            SeekBar seekBar = this.f95102F1;
            if (seekBar != null) {
                seekBar.setProgress(progress);
            }
            SeekBar seekBar2 = this.f95103G1;
            if (seekBar2 != null) {
                seekBar2.setProgress(progress);
            }
        }
        TextView textView = this.f95111O1;
        if (textView != null) {
            textView.setText(C41763a.m168895u(totalTime));
        }
        TextView textView2 = this.f95114Q1;
        if (textView2 != null) {
            textView2.setText(C41763a.m168895u(totalTime));
        }
        if (currentTime > 0) {
            TextView textView3 = this.f95110N1;
            if (textView3 != null) {
                textView3.setText(C41763a.m168895u(currentTime));
            }
            if (this.f95114Q1 != null) {
                this.f95113P1.setText(C41763a.m168895u(currentTime));
            }
        }
    }

    /* renamed from: i1 */
    public void m102276i1(int delay, int period) {
        this.f95165q2 = delay;
        this.f95167r2 = period;
    }

    /* renamed from: j1 */
    public final void m102277j1() {
        if (this.f95116S1 == null || this.f95091b.m170024f() == null) {
            return;
        }
        this.f95116S1.postDelayed(new RunnableC24956b(), 100L);
    }

    @Override // p791nt.InterfaceC38009b
    /* renamed from: l */
    public void mo102279l(final int percent) {
        post(new RunnableC24958d(percent));
    }

    /* renamed from: l1 */
    public boolean m102281l1(String url, CacheConfig cacheConfig, Map<String, String> mapHeadData, String title) {
        this.f95193F = url;
        this.f95213q = cacheConfig;
        this.f95164q1 = true;
        this.f95195H = title;
        this.f95199L = mapHeadData;
        if (m102303H() && System.currentTimeMillis() - this.f95211o < C23470c.f86893b) {
            return false;
        }
        this.f95194G = "waiting";
        this.f95203g = 0;
        return true;
    }

    /* renamed from: m1 */
    public void m102282m1(View view, boolean enable) {
        if (view != null) {
            view.setEnabled(enable);
        }
    }

    /* renamed from: n1 */
    public void m102283n1(View view, int visibility) {
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.f95198K != null && m102303H()) {
            if (m102304I()) {
                C41764b.m168903h("onClickSeekbarFullscreen");
                this.f95198K.mo80950v(this.f95193F, this.f95195H, this);
            } else {
                C41764b.m168903h("onClickSeekbar");
                this.f95198K.mo80948n(this.f95193F, this.f95195H, this);
            }
        }
        if (getVideoManager() != null && this.f95217u) {
            try {
                getVideoManager().seekTo(seekBar.getProgress());
            } catch (Exception e11) {
                C41764b.m168905j(e11.toString());
            }
        }
        this.f95170t1 = false;
    }

    public void setBottombarVisibility(boolean isShow) {
        ViewGroup viewGroup = this.f95120V1;
        if (viewGroup != null) {
            viewGroup.setVisibility(isShow ? 0 : 8);
        }
        this.f95174w1 = isShow;
    }

    public void setDismissControlTime(int dismissControlTime) {
        this.f95123X0 = dismissControlTime;
    }

    public void setEnlargeImageRes(int mEnlargeImageRes) {
        this.f95121W0 = mEnlargeImageRes;
    }

    public void setFullscreenButtonImage(int res) {
        ImageView imageView = this.f95106J1;
        if (imageView != null) {
            imageView.setImageResource(getEnlargeImageRes());
        }
        ImageView imageView2 = this.f95107K1;
        if (imageView2 != null) {
            imageView2.setImageResource(getShrinkImageRes());
        }
    }

    public void setFullscreenButtonListener(View.OnClickListener listener) {
        ImageView imageView = this.f95106J1;
        if (imageView != null) {
            imageView.setOnClickListener(listener);
        }
        ImageView imageView2 = this.f95107K1;
        if (imageView2 != null) {
            imageView2.setOnClickListener(listener);
        }
    }

    public void setFullscreenButtonVisibility(int visibility) {
        ImageView imageView = this.f95106J1;
        if (imageView != null) {
            imageView.setVisibility(visibility);
        }
        ImageView imageView2 = this.f95107K1;
        if (imageView2 != null) {
            imageView2.setVisibility(visibility);
        }
    }

    public void setHideKey(boolean hideKey) {
        this.f95150j1 = hideKey;
    }

    public void setIsTouchWiget(boolean isTouchWiget) {
        this.f95154l1 = isTouchWiget;
    }

    public void setIsTouchWigetFull(boolean isTouchWigetFull) {
        this.f95156m1 = isTouchWigetFull;
    }

    public void setLockClickListener(InterfaceC38010c lockClickListener) {
        this.f95151j2 = lockClickListener;
    }

    public void setNeedLockFull(boolean needLoadFull) {
        this.f95162p1 = needLoadFull;
    }

    public void setNeedShowWifiTip(boolean needShowWifiTip) {
        this.f95152k1 = needShowWifiTip;
    }

    public void setSecondaryProgressAndText(int secProgress) {
        InterfaceC38015h interfaceC38015h = this.f95155l2;
        if (interfaceC38015h != null && this.f95203g == 2) {
            interfaceC38015h.mo89884a(secProgress);
        }
        if (getVideoManager().mo102341f() > 0) {
            secProgress = getVideoManager().mo102341f();
        }
        if (secProgress > 94) {
            secProgress = 100;
        }
        setSecondaryProgress(secProgress);
    }

    public void setShotScreenButtonListener(View.OnClickListener shotScreenButtonListener) {
        this.f95161o2 = shotScreenButtonListener;
        if (shotScreenButtonListener != null) {
            this.f95137c2.setOnClickListener(shotScreenButtonListener);
        }
    }

    public void setShowCenterPlayButton(boolean isShow) {
        this.f95168s1 = isShow;
    }

    public void setShowDefaultNetChangedTip(boolean show) {
        this.f95172u1 = show;
    }

    public void setShowSubtitle(boolean showSubtitle) {
        this.f95117T1 = showSubtitle;
    }

    public void setShrinkImageRes(int mShrinkImageRes) {
        this.f95119V0 = mShrinkImageRes;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    public void setStateAndUi(int state) {
        TextView textView;
        TextView textView2;
        this.f95203g = state;
        if ((state == 0 && m102303H()) || state == 6 || state == 7) {
            this.f95188A = false;
        }
        int i11 = this.f95203g;
        if (i11 == 0) {
            if (m102303H()) {
                C41764b.m168903h(hashCode() + "------------------------------ dismiss CURRENT_STATE_NORMAL");
                m102291v0();
                getVideoManager().mo102360y();
                mo102241u();
                this.f95207k = 0;
                this.f95211o = 0L;
            }
            AudioManager audioManager = this.f95190C;
            if (audioManager != null) {
                audioManager.abandonAudioFocus(this.f95202O);
            }
            m102319a0();
        } else if (i11 == 1) {
            m102271d1();
        } else if (i11 != 2) {
            if (i11 == 5) {
                C41764b.m168903h(hashCode() + "------------------------------ CURRENT_STATE_PAUSE");
                m102291v0();
            } else if (i11 == 6) {
                C41764b.m168903h(hashCode() + "------------------------------ dismiss CURRENT_STATE_AUTO_COMPLETE");
                m102291v0();
                int duration = getDuration();
                SeekBar seekBar = this.f95102F1;
                if (seekBar != null) {
                    seekBar.setProgress(duration);
                }
                SeekBar seekBar2 = this.f95103G1;
                if (seekBar2 != null) {
                    seekBar2.setProgress(duration);
                }
                TextView textView3 = this.f95110N1;
                if (textView3 != null && (textView2 = this.f95111O1) != null) {
                    textView3.setText(textView2.getText());
                }
                if (this.f95113P1 != null && (textView = this.f95114Q1) != null) {
                    String string = textView.getText().toString();
                    this.f95113P1.setText(string.substring(string.indexOf("/") + 1));
                }
                TextView textView4 = this.f95116S1;
                if (textView4 != null) {
                    textView4.setText("");
                }
            } else if (i11 == 7 && m102303H()) {
                getVideoManager().mo102360y();
            }
        } else if (m102303H()) {
            C41764b.m168903h(hashCode() + "------------------------------ CURRENT_STATE_PLAYING");
            m102292v1();
        }
        m102274g1(state);
    }

    public void setSubtitleText(int currentTime) {
        if (!this.f95117T1) {
            this.f95116S1.setVisibility(8);
            return;
        }
        this.f95116S1.setVisibility(8);
        C41235b c41235b = this.f95157m2;
        if (c41235b == null) {
            return;
        }
        String strM166756i = c41235b.m166756i(currentTime);
        if (TextUtils.isEmpty(strM166756i)) {
            this.f95116S1.setVisibility(8);
        } else {
            this.f95116S1.setText(Html.fromHtml(strM166756i));
            this.f95116S1.setVisibility(0);
        }
    }

    public void setThumbImageView(View view) {
        if (this.f95128Z1 != null) {
            this.f95100D1 = view;
            m102273f1(view);
        }
    }

    public void setThumbPlay(boolean thumbPlay) {
        this.f95158n1 = thumbPlay;
    }

    public void setTopbarVisibility(boolean isShow) {
        ViewGroup viewGroup = this.f95118U1;
        if (viewGroup != null) {
            viewGroup.setVisibility(isShow ? 0 : 8);
        }
        this.f95173v1 = isShow;
    }

    public void setVideoProgressListener(InterfaceC38015h videoProgressListener) {
        this.f95155l2 = videoProgressListener;
    }

    /* renamed from: u0 */
    public void m102290u0() {
        Timer timer = this.f95147h2;
        if (timer != null) {
            timer.cancel();
            this.f95147h2 = null;
        }
        C24962h c24962h = this.f95153k2;
        if (c24962h != null) {
            c24962h.cancel();
            this.f95153k2 = null;
        }
    }

    /* renamed from: v0 */
    public void m102291v0() {
        Timer timer = this.f95145g2;
        if (timer != null) {
            timer.cancel();
            this.f95145g2 = null;
        }
        C24963i c24963i = this.f95149i2;
        if (c24963i != null) {
            c24963i.cancel();
            this.f95149i2 = null;
        }
    }

    /* renamed from: w1 */
    public void mo89883w1() {
        if (this.f95217u) {
            mo81226G0();
        }
    }

    /* renamed from: x1 */
    public void mo81253x1(float x11, float y11) {
        this.f95125Y0 = x11;
        this.f95127Z0 = y11;
        this.f95130a1 = 0.0f;
        this.f95140e1 = false;
        this.f95142f1 = false;
        this.f95144g1 = false;
        this.f95146h1 = false;
        this.f95148i1 = true;
        m102283n1(this.f95122W1, 8);
        m102283n1(this.f95124X1, 8);
        m102283n1(this.f95126Y1, 8);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: F */
    public void mo81224F(Context context) {
        RelativeLayout relativeLayout;
        super.mo81224F(context);
        this.f95175x1 = (ViewGroup) findViewById(C24946R.id.rlControl);
        View.inflate(context, getControlContainerId(), this.f95175x1);
        this.f95118U1 = (ViewGroup) findViewById(C24946R.id.layout_top);
        View.inflate(context, getTopViewId(), this.f95118U1);
        this.f95120V1 = (ViewGroup) findViewById(C24946R.id.layout_bottom);
        if (getBottomPortViewId() > 0) {
            View.inflate(context, getBottomPortViewId(), this.f95120V1);
            this.f95131a2 = findViewById(C24946R.id.bottom_port);
        }
        if (getBottomLandViewId() > 0) {
            View.inflate(context, getBottomLandViewId(), this.f95120V1);
            this.f95134b2 = findViewById(C24946R.id.bottom_land);
        }
        if (m102258R0()) {
            this.f95131a2.setVisibility(0);
            this.f95134b2.setVisibility(8);
        } else {
            this.f95131a2.setVisibility(8);
            this.f95134b2.setVisibility(0);
        }
        this.f95122W1 = (ViewGroup) findViewById(C24946R.id.layout_left);
        this.f95124X1 = (ViewGroup) findViewById(C24946R.id.layout_right);
        this.f95126Y1 = (ViewGroup) findViewById(C24946R.id.layout_loading);
        this.f95176y1 = findViewById(C24946R.id.start);
        if (m102258R0()) {
            this.f95176y1.setVisibility(0);
        } else {
            this.f95176y1.setVisibility(8);
        }
        this.f95177z1 = findViewById(C24946R.id.rewind_pre);
        this.f95096A1 = findViewById(C24946R.id.rewind_next);
        View viewFindViewById = findViewById(C24946R.id.bottom_start);
        this.f95097B1 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f95115R1 = (TextView) findViewById(C24946R.id.title);
        this.f95108L1 = (ImageView) findViewById(C24946R.id.back);
        this.f95116S1 = (TextView) findViewById(C24946R.id.tv_subtitle);
        this.f95106J1 = (ImageView) findViewById(C24946R.id.fullScreen);
        this.f95107K1 = (ImageView) findViewById(C24946R.id.land_fullScreen);
        this.f95102F1 = (SeekBar) findViewById(C24946R.id.progress);
        this.f95110N1 = (TextView) findViewById(C24946R.id.current);
        this.f95111O1 = (TextView) findViewById(C24946R.id.total);
        this.f95128Z1 = (RelativeLayout) findViewById(C24946R.id.thumb);
        this.f95109M1 = (ImageView) findViewById(C24946R.id.lock_screen);
        this.f95101E1 = findViewById(C24946R.id.loading);
        this.f95104H1 = (TextView) findViewById(C24946R.id.speed);
        View viewFindViewById2 = findViewById(C24946R.id.land_start);
        this.f95099C1 = viewFindViewById2;
        viewFindViewById2.setVisibility(0);
        this.f95103G1 = (SeekBar) findViewById(C24946R.id.land_progress);
        this.f95113P1 = (TextView) findViewById(C24946R.id.land_current_time);
        this.f95114Q1 = (TextView) findViewById(C24946R.id.land_total_time);
        this.f95137c2 = findViewById(C24946R.id.shot_screen);
        this.f95139d2 = (RelativeLayout) findViewById(C24946R.id.rlTop);
        this.f95141e2 = (RelativeLayout) findViewById(C24946R.id.rlMark);
        this.f95105I1 = (TextView) findViewById(C24946R.id.clarity);
        this.f95102F1.setEnabled(false);
        this.f95103G1.setEnabled(false);
        this.f95143f2 = (RelativeLayout) findViewById(C24946R.id.rlSelf);
        if (!isInEditMode()) {
            View view = this.f95176y1;
            if (view != null) {
                view.setOnClickListener(this);
            }
            View view2 = this.f95177z1;
            if (view2 != null) {
                view2.setOnClickListener(this);
            }
            View view3 = this.f95096A1;
            if (view3 != null) {
                view3.setOnClickListener(this);
            }
            View view4 = this.f95097B1;
            if (view4 != null) {
                view4.setOnClickListener(this);
            }
            View view5 = this.f95099C1;
            if (view5 != null) {
                view5.setOnClickListener(this);
            }
            ImageView imageView = this.f95106J1;
            if (imageView != null) {
                imageView.setOnClickListener(this);
                this.f95106J1.setOnTouchListener(this);
            }
            ImageView imageView2 = this.f95107K1;
            if (imageView2 != null) {
                imageView2.setOnClickListener(this);
                this.f95107K1.setOnTouchListener(this);
            }
            SeekBar seekBar = this.f95102F1;
            if (seekBar != null) {
                seekBar.setOnSeekBarChangeListener(this);
            }
            SeekBar seekBar2 = this.f95103G1;
            if (seekBar2 != null) {
                seekBar2.setOnSeekBarChangeListener(this);
            }
            ViewGroup viewGroup = this.f95120V1;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
            ViewGroup viewGroup2 = this.f95092c;
            if (viewGroup2 != null) {
                viewGroup2.setOnClickListener(this);
                this.f95092c.setOnTouchListener(this);
            }
            SeekBar seekBar3 = this.f95102F1;
            if (seekBar3 != null) {
                seekBar3.setOnTouchListener(this);
            }
            SeekBar seekBar4 = this.f95103G1;
            if (seekBar4 != null) {
                seekBar4.setOnTouchListener(this);
            }
            RelativeLayout relativeLayout2 = this.f95128Z1;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
            if (this.f95100D1 != null && !this.f95215s && (relativeLayout = this.f95128Z1) != null) {
                relativeLayout.removeAllViews();
                m102273f1(this.f95100D1);
            }
            ImageView imageView3 = this.f95108L1;
            if (imageView3 != null) {
                imageView3.setOnClickListener(this);
            }
            ImageView imageView4 = this.f95109M1;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
                this.f95109M1.setOnClickListener(new ViewOnClickListenerC24955a());
            }
            this.f95112P0 = C41763a.m168877c(getActivityContext(), 50.0f);
            TextView textView = this.f95104H1;
            if (textView != null) {
                textView.setOnClickListener(this);
            }
            TextView textView2 = this.f95105I1;
            if (textView2 != null) {
                textView2.setOnClickListener(this);
            }
        }
    }

    /* renamed from: R0 */
    public boolean m102258R0() {
        if (!(getContext() instanceof Activity)) {
            return true;
        }
        if (((Activity) getContext()).getRequestedOrientation() != 0 && ((Activity) getContext()).getRequestedOrientation() != 8) {
            return true;
        }
        return false;
    }

    /* renamed from: V0 */
    public void m102262V0(String subtitleUrl) {
        C41235b c41235bM166753g = C41235b.m166753g();
        this.f95157m2 = c41235bM166753g;
        if (!c41235bM166753g.m166759l()) {
            this.f95157m2.m166757j(getContext(), subtitleUrl);
        } else {
            this.f95157m2.m166754f();
            this.f95157m2.m166757j(getContext(), subtitleUrl);
        }
    }

    /* renamed from: W0 */
    public void m102264W0(String subtitleUrl, String name) {
        C41235b c41235bM166753g = C41235b.m166753g();
        this.f95157m2 = c41235bM166753g;
        if (!c41235bM166753g.m166759l()) {
            this.f95157m2.m166758k(getContext(), subtitleUrl, name);
        } else {
            this.f95157m2.m166754f();
            this.f95157m2.m166758k(getContext(), subtitleUrl, name);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: Z */
    public void mo81228Z() {
        C25003e.m102587h0();
        m102319a0();
        C24978a.m102440b().m102441a();
        this.f95198K = null;
        C41235b c41235b = this.f95157m2;
        if (c41235b != null) {
            c41235b.m166762o();
        }
        m102253L0();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: d */
    public void mo81231d() {
        m102272e1();
        super.mo81231d();
        if (this.f95160o1) {
            mo102230X0();
            this.f95109M1.setVisibility(8);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSTextureRenderView, au.InterfaceC2810c
    /* renamed from: g */
    public void mo2950g(Surface surface, int width, int height) {
        super.mo2950g(surface, width, height);
        m102277j1();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: h0 */
    public boolean mo102275h0(String url, CacheConfig cacheConfig, String title) {
        TextView textView;
        if (super.mo102275h0(url, cacheConfig, title)) {
            if (title != null && (textView = this.f95115R1) != null) {
                textView.setText(title);
            }
            ImageView imageView = this.f95106J1;
            if (imageView != null) {
                imageView.setImageResource(getEnlargeImageRes());
            }
            ImageView imageView2 = this.f95107K1;
            if (imageView2 != null) {
                imageView2.setImageResource(getShrinkImageRes());
                return true;
            }
            return true;
        }
        return false;
    }

    /* renamed from: k1 */
    public void m102278k1() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        mo81233h1(currentPositionWhenPlaying, currentPositionWhenPlaying, getDuration());
        setSubtitleText(currentPositionWhenPlaying);
        mo102270c1();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: l0 */
    public void mo102280l0() {
        super.mo102280l0();
        m102277j1();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: o */
    public void mo102284o(int what, int extra) {
        super.mo102284o(what, extra);
        if (this.f95160o1) {
            mo102230X0();
            this.f95109M1.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m102308M()) {
            m102292v1();
            mo81248u1();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (this.f95150j1 && this.f95215s) {
            C41763a.m168886l(this.f95192E);
        }
        if (id2 == C24946R.id.start) {
            mo81226G0();
        } else if (id2 == C24946R.id.rewind_pre) {
            mo81225F0();
        } else if (id2 == C24946R.id.rewind_next) {
            mo81222E0();
        } else if (id2 != C24946R.id.bottom_start && id2 != C24946R.id.land_start) {
            int i11 = C24946R.id.surface_container;
            if (id2 == i11 && this.f95203g == 7) {
                if (this.f95198K != null) {
                    C41764b.m168903h("onClickStartError");
                    this.f95198K.mo156600t(this.f95193F, this.f95195H, this);
                }
                mo102265Y();
            } else if (id2 == i11) {
                if (this.f95198K != null && m102303H()) {
                    if (this.f95215s) {
                        C41764b.m168903h("onClickBlankFullscreen");
                        this.f95198K.mo80642s(this.f95193F, this.f95195H, this);
                    } else {
                        C41764b.m168903h("onClickBlank");
                        this.f95198K.mo80641m(this.f95193F, this.f95195H, this);
                    }
                }
                if (m102308M()) {
                    mo81248u1();
                }
            } else if (id2 == C24946R.id.speed) {
                mo102287r1();
            } else if (id2 == C24946R.id.clarity) {
                mo102286p1();
            }
        } else {
            mo81226G0();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C41764b.m168903h(hashCode() + "------------------------------ dismiss onDetachedFromWindow");
        m102291v0();
        m102290u0();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    public void onPrepared() {
        int duration = getDuration();
        this.f95102F1.setMax(duration);
        this.f95103G1.setMax(duration);
        super.onPrepared();
        this.f95102F1.setEnabled(true);
        this.f95103G1.setEnabled(true);
        if (this.f95203g != 1) {
            return;
        }
        m102292v1();
        C41764b.m168903h(hashCode() + "------------------------------ surface_container onPrepared");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        int id2 = v11.getId();
        float x11 = event.getX();
        float y11 = event.getY();
        if (this.f95215s && this.f95160o1 && this.f95162p1) {
            mo102269b1();
            mo81248u1();
            return true;
        }
        if (id2 == C24946R.id.fullScreen) {
            return false;
        }
        if (id2 == C24946R.id.surface_container) {
            int action = event.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        float f11 = x11 - this.f95125Y0;
                        float f12 = y11 - this.f95127Z0;
                        float fAbs = Math.abs(f11);
                        float fAbs2 = Math.abs(f12);
                        boolean z11 = this.f95215s;
                        if (((z11 && this.f95156m1) || (this.f95154l1 && !z11)) && !this.f95142f1 && !this.f95140e1 && !this.f95146h1) {
                            m102294z1(fAbs, fAbs2);
                        }
                        mo90121y1(f11, f12, y11);
                    }
                } else {
                    if (m102308M()) {
                        mo81248u1();
                    }
                    mo81216A1();
                    C41764b.m168903h(hashCode() + "------------------------------ surface_container ACTION_UP");
                    if (this.f95150j1 && this.f95144g1) {
                        return true;
                    }
                }
            } else {
                mo81253x1(x11, y11);
            }
            this.f95163p2.onTouchEvent(event);
        } else if (id2 == C24946R.id.progress) {
            int action2 = event.getAction();
            if (action2 != 0) {
                if (action2 != 1) {
                    if (action2 == 2) {
                    }
                } else {
                    mo81248u1();
                    C41764b.m168903h(hashCode() + "------------------------------ progress ACTION_UP");
                    m102292v1();
                    for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                    this.f95133b1 = -1.0f;
                }
            } else {
                m102290u0();
            }
            m102291v0();
            for (ViewParent parent2 = getParent(); parent2 != null; parent2 = parent2.getParent()) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
        }
        return false;
    }

    public void setSecondaryProgress(int secProgress) {
        int duration = (secProgress * getDuration()) / 100;
        if (this.f95102F1 != null && duration != 0 && !getVideoManager().mo102361z()) {
            this.f95102F1.setSecondaryProgress(duration);
        }
        if (this.f95103G1 != null && duration != 0 && !getVideoManager().mo102361z()) {
            this.f95103G1.setSecondaryProgress(duration);
        }
    }

    public void setShotscreenEnable(Boolean shotscreenEnable) {
        this.f95166r1 = shotscreenEnable.booleanValue();
    }

    @Override // com.chaoxing.videoplayer.base.ABSTextureRenderView
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        super.setSmallVideoTextureView(onTouchListener);
        this.f95128Z1.setOnTouchListener(onTouchListener);
    }

    /* renamed from: u1 */
    public void mo81248u1() {
        m102290u0();
        this.f95147h2 = new Timer();
        C24962h c24962h = new C24962h(this, null);
        this.f95153k2 = c24962h;
        this.f95147h2.schedule(c24962h, this.f95123X0);
    }

    /* renamed from: v1 */
    public void m102292v1() {
        m102291v0();
        this.f95145g2 = new Timer();
        C24963i c24963i = new C24963i(this, null);
        this.f95149i2 = c24963i;
        this.f95145g2.schedule(c24963i, this.f95165q2, this.f95167r2);
    }

    /* renamed from: y1 */
    public void mo90121y1(float deltaX, float deltaY, float y11) {
        int i11;
        int i12;
        if (C41763a.m168881g((Activity) getActivityContext())) {
            i11 = this.f95206j;
        } else {
            i11 = this.f95205i;
        }
        if (C41763a.m168881g((Activity) getActivityContext())) {
            i12 = this.f95205i;
        } else {
            i12 = this.f95206j;
        }
        boolean z11 = this.f95142f1;
        if (z11) {
            int duration = getDuration();
            int i13 = (int) (this.f95129a0 + (((duration * deltaX) / i11) / this.f95136c1));
            this.f95098C0 = i13;
            if (i13 > duration) {
                this.f95098C0 = duration;
            }
            mo81243q1(deltaX, C41763a.m168895u(this.f95098C0), this.f95098C0, C41763a.m168895u(duration), duration);
            return;
        }
        if (this.f95140e1) {
            float f11 = -deltaY;
            float f12 = i12;
            this.f95190C.setStreamVolume(3, this.f95132b0 + ((int) (((this.f95190C.getStreamMaxVolume(3) * f11) * 3.0f) / f12)), 0);
            mo102288s1(-f11, (int) (((this.f95132b0 * 100) / r11) + (((3.0f * f11) * 100.0f) / f12)));
            return;
        }
        if (!z11 && this.f95146h1 && Math.abs(deltaY) > this.f95135c0) {
            m102268a1(((-deltaY) * 3.0f) / i12);
            this.f95127Z0 = y11;
        }
    }

    /* renamed from: z1 */
    public void m102294z1(float absDeltaX, float absDeltaY) {
        int i11;
        boolean z11;
        boolean z12;
        if (C41763a.m168881g((Activity) getActivityContext())) {
            i11 = this.f95206j;
        } else {
            i11 = this.f95205i;
        }
        int i12 = this.f95135c0;
        if (absDeltaX <= i12 && absDeltaY <= i12) {
            return;
        }
        if (absDeltaX >= i12) {
            if (Math.abs(C41763a.m168883i(getContext()) - this.f95125Y0) > this.f95112P0) {
                this.f95142f1 = true;
                this.f95129a0 = getCurrentPositionWhenPlaying();
                return;
            } else {
                this.f95144g1 = true;
                return;
            }
        }
        if (Math.abs(C41763a.m168882h(getContext()) - this.f95127Z0) > this.f95112P0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f95148i1) {
            if (this.f95125Y0 < i11 * 0.5f && z11) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f95146h1 = z12;
            this.f95148i1 = false;
        }
        if (!this.f95146h1) {
            this.f95140e1 = z11;
            this.f95132b0 = this.f95190C.getStreamVolume(3);
        }
        this.f95144g1 = !z11;
    }

    public ABSVideoControlView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f95135c0 = 10;
        this.f95119V0 = -1;
        this.f95121W0 = -1;
        this.f95123X0 = 3500;
        this.f95133b1 = -1.0f;
        this.f95136c1 = 5.0f;
        this.f95138d1 = false;
        this.f95140e1 = false;
        this.f95142f1 = false;
        this.f95144g1 = false;
        this.f95146h1 = false;
        this.f95148i1 = false;
        this.f95150j1 = true;
        this.f95152k1 = true;
        this.f95154l1 = false;
        this.f95156m1 = true;
        this.f95164q1 = false;
        this.f95166r1 = false;
        this.f95168s1 = false;
        this.f95170t1 = false;
        this.f95172u1 = true;
        this.f95173v1 = true;
        this.f95174w1 = true;
        this.f95117T1 = true;
        this.f95159n2 = new Handler(Looper.getMainLooper());
        this.f95163p2 = new GestureDetector(getContext().getApplicationContext(), new C24957c());
        this.f95165q2 = 100;
        this.f95167r2 = 300;
        this.f95169s2 = new RunnableC24959e();
        this.f95171t2 = new RunnableC24960f();
    }

    public ABSVideoControlView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95135c0 = 10;
        this.f95119V0 = -1;
        this.f95121W0 = -1;
        this.f95123X0 = 3500;
        this.f95133b1 = -1.0f;
        this.f95136c1 = 5.0f;
        this.f95138d1 = false;
        this.f95140e1 = false;
        this.f95142f1 = false;
        this.f95144g1 = false;
        this.f95146h1 = false;
        this.f95148i1 = false;
        this.f95150j1 = true;
        this.f95152k1 = true;
        this.f95154l1 = false;
        this.f95156m1 = true;
        this.f95164q1 = false;
        this.f95166r1 = false;
        this.f95168s1 = false;
        this.f95170t1 = false;
        this.f95172u1 = true;
        this.f95173v1 = true;
        this.f95174w1 = true;
        this.f95117T1 = true;
        this.f95159n2 = new Handler(Looper.getMainLooper());
        this.f95163p2 = new GestureDetector(getContext().getApplicationContext(), new C24957c());
        this.f95165q2 = 100;
        this.f95167r2 = 300;
        this.f95169s2 = new RunnableC24959e();
        this.f95171t2 = new RunnableC24960f();
    }

    public ABSVideoControlView(Context context, boolean fullFlag) {
        super(context, Boolean.valueOf(fullFlag));
        this.f95135c0 = 10;
        this.f95119V0 = -1;
        this.f95121W0 = -1;
        this.f95123X0 = 3500;
        this.f95133b1 = -1.0f;
        this.f95136c1 = 5.0f;
        this.f95138d1 = false;
        this.f95140e1 = false;
        this.f95142f1 = false;
        this.f95144g1 = false;
        this.f95146h1 = false;
        this.f95148i1 = false;
        this.f95150j1 = true;
        this.f95152k1 = true;
        this.f95154l1 = false;
        this.f95156m1 = true;
        this.f95164q1 = false;
        this.f95166r1 = false;
        this.f95168s1 = false;
        this.f95170t1 = false;
        this.f95172u1 = true;
        this.f95173v1 = true;
        this.f95174w1 = true;
        this.f95117T1 = true;
        this.f95159n2 = new Handler(Looper.getMainLooper());
        this.f95163p2 = new GestureDetector(getContext().getApplicationContext(), new C24957c());
        this.f95165q2 = 100;
        this.f95167r2 = 300;
        this.f95169s2 = new RunnableC24959e();
        this.f95171t2 = new RunnableC24960f();
    }

    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
    }
}
