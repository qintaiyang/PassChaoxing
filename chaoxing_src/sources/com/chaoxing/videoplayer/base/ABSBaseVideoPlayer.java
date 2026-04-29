package com.chaoxing.videoplayer.base;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.videoplayer.C24946R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p1168zt.ViewOnTouchListenerC41990f;
import yt.C41763a;
import yt.C41764b;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class ABSBaseVideoPlayer extends ABSVideoControlView {

    /* renamed from: A2 */
    public boolean f95073A2;

    /* renamed from: B2 */
    public boolean f95074B2;

    /* renamed from: C2 */
    public boolean f95075C2;

    /* renamed from: D2 */
    public boolean f95076D2;

    /* renamed from: E2 */
    public View f95077E2;

    /* renamed from: F2 */
    public C41769g f95078F2;

    /* renamed from: G2 */
    public View.OnClickListener f95079G2;

    /* renamed from: H2 */
    public Runnable f95080H2;

    /* renamed from: u2 */
    public int f95081u2;

    /* renamed from: v2 */
    public int[] f95082v2;

    /* renamed from: w2 */
    public int[] f95083w2;

    /* renamed from: x2 */
    public boolean f95084x2;

    /* renamed from: y2 */
    public boolean f95085y2;

    /* renamed from: z2 */
    public boolean f95086z2;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSBaseVideoPlayer$a */
    public class ViewOnClickListenerC24947a implements View.OnClickListener {
        public ViewOnClickListenerC24947a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ABSBaseVideoPlayer.this.m102214H1();
            ABSBaseVideoPlayer.this.mo102296b0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSBaseVideoPlayer$b */
    public class RunnableC24948b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ABSBaseVideoPlayer val$absVideoPlayer;
        final /* synthetic */ FrameLayout val$frameLayout;
        final /* synthetic */ boolean val$isLockLand;
        final /* synthetic */ boolean val$isVertical;

        public RunnableC24948b(final boolean val$isVertical, final boolean val$isLockLand, final ABSBaseVideoPlayer val$absVideoPlayer, final FrameLayout val$frameLayout) {
            this.val$isVertical = val$isVertical;
            this.val$isLockLand = val$isLockLand;
            this.val$absVideoPlayer = val$absVideoPlayer;
            this.val$frameLayout = val$frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C41764b.m168903h("GSYVideoBase resolveFullVideoShow isVerticalFullByVideoSize " + this.val$isVertical);
            if (!this.val$isVertical && this.val$isLockLand && ABSBaseVideoPlayer.this.f95078F2.m168964o() != 1) {
                ABSBaseVideoPlayer.this.f95078F2.m168974y();
            }
            this.val$absVideoPlayer.setVisibility(0);
            this.val$frameLayout.setVisibility(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSBaseVideoPlayer$c */
    public class RunnableC24949c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24949c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ABSBaseVideoPlayer.this.m102209B1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSBaseVideoPlayer$d */
    public class RunnableC24950d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ABSVideoPlayer val$absVideoPlayer;
        final /* synthetic */ View val$oldF;
        final /* synthetic */ ViewGroup val$vp;

        public RunnableC24950d(final View val$oldF, final ViewGroup val$vp, final ABSVideoPlayer val$absVideoPlayer) {
            this.val$oldF = val$oldF;
            this.val$vp = val$vp;
            this.val$absVideoPlayer = val$absVideoPlayer;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ABSBaseVideoPlayer.this.mo102232Y1(this.val$oldF, this.val$vp, this.val$absVideoPlayer);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSBaseVideoPlayer$e */
    public class RunnableC24951e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24951e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            int i12;
            NBSRunnableInstrumentation.preRunMethod(this);
            ABSVideoPlayer fullWindowPlayer = ABSBaseVideoPlayer.this.getFullWindowPlayer();
            if (fullWindowPlayer != null && (i11 = fullWindowPlayer.f95203g) != (i12 = ABSBaseVideoPlayer.this.f95203g) && i11 == 3 && i12 != 1) {
                fullWindowPlayer.setStateAndUi(i12);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSBaseVideoPlayer$f */
    public class ViewOnClickListenerC24952f implements View.OnClickListener {
        public ViewOnClickListenerC24952f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ABSBaseVideoPlayer aBSBaseVideoPlayer = ABSBaseVideoPlayer.this;
            View.OnClickListener onClickListener = aBSBaseVideoPlayer.f95079G2;
            if (onClickListener == null) {
                aBSBaseVideoPlayer.m102212F1();
            } else {
                onClickListener.onClick(v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSBaseVideoPlayer$g */
    public class ViewOnClickListenerC24953g implements View.OnClickListener {
        public ViewOnClickListenerC24953g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ABSBaseVideoPlayer aBSBaseVideoPlayer = ABSBaseVideoPlayer.this;
            View.OnClickListener onClickListener = aBSBaseVideoPlayer.f95079G2;
            if (onClickListener == null) {
                aBSBaseVideoPlayer.m102212F1();
            } else {
                onClickListener.onClick(v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSBaseVideoPlayer$h */
    public class RunnableC24954h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ABSBaseVideoPlayer val$absVideoPlayer;
        final /* synthetic */ Context val$context;
        final /* synthetic */ FrameLayout val$frameLayout;
        final /* synthetic */ ViewGroup val$vp;

        public RunnableC24954h(final ViewGroup val$vp, final Context val$context, final ABSBaseVideoPlayer val$absVideoPlayer, final FrameLayout val$frameLayout) {
            this.val$vp = val$vp;
            this.val$context = val$context;
            this.val$absVideoPlayer = val$absVideoPlayer;
            this.val$frameLayout = val$frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TransitionManager.beginDelayedTransition(this.val$vp);
            ABSBaseVideoPlayer.this.m102231X1(this.val$context, this.val$absVideoPlayer, this.val$frameLayout);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ABSBaseVideoPlayer(Context context, Boolean fullFlag) {
        super(context, fullFlag.booleanValue());
        this.f95084x2 = false;
        this.f95085y2 = false;
        this.f95086z2 = true;
        this.f95073A2 = true;
        this.f95074B2 = true;
        this.f95075C2 = false;
        this.f95076D2 = false;
        this.f95080H2 = new RunnableC24951e();
    }

    /* renamed from: F1 */
    public void m102212F1() {
        int iM168962m;
        this.f95215s = false;
        C41769g c41769g = this.f95078F2;
        if (c41769g != null) {
            iM168962m = c41769g.m168962m();
            this.f95078F2.m168958C(false);
            C41769g c41769g2 = this.f95078F2;
            if (c41769g2 != null) {
                c41769g2.m168973x();
                this.f95078F2 = null;
            }
        } else {
            iM168962m = 0;
        }
        if (!this.f95086z2) {
            iM168962m = 0;
        }
        ViewGroup viewGroup = getViewGroup();
        View viewFindViewById = viewGroup.findViewById(getFullId());
        if (viewFindViewById != null) {
            ((ABSVideoPlayer) viewFindViewById).f95215s = false;
        }
        viewGroup.postDelayed(new RunnableC24949c(), iM168962m);
    }

    /* renamed from: S1 */
    public void m102225S1(Activity activity, Configuration newConfig, C41769g orientationUtils) throws NoSuchMethodException, SecurityException {
        m102226T1(activity, newConfig, orientationUtils, true, true);
    }

    public abstract int getFullId();

    public abstract int getSmallId();

    /* renamed from: C1 */
    public void mo90099C1(boolean isPort) {
        if (isPort) {
            View view = this.f95131a2;
            if (view != null) {
                view.setVisibility(0);
                View view2 = this.f95134b2;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                View view3 = this.f95134b2;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            }
            ImageView imageView = this.f95109M1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            this.f95176y1.setVisibility(0);
        } else {
            View view4 = this.f95134b2;
            if (view4 != null) {
                view4.setVisibility(0);
                View view5 = this.f95131a2;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
            } else {
                View view6 = this.f95131a2;
                if (view6 != null) {
                    view6.setVisibility(0);
                }
            }
            ImageView imageView2 = this.f95109M1;
            if (imageView2 != null && this.f95162p1) {
                imageView2.setVisibility(0);
            }
            this.f95176y1.setVisibility(8);
        }
        ViewGroup viewGroup = this.f95122W1;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            this.f95122W1.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.f95124X1;
        if (viewGroup2 == null || viewGroup2.getVisibility() != 0) {
            return;
        }
        this.f95124X1.setVisibility(8);
    }

    /* renamed from: D1 */
    public void m102210D1() {
        C41769g c41769g;
        if (this.f95215s) {
            boolean zM102223Q1 = m102223Q1();
            C41764b.m168903h("GSYVideoBase onPrepared isVerticalFullByVideoSize " + zM102223Q1);
            if (!zM102223Q1 || (c41769g = this.f95078F2) == null) {
                return;
            }
            c41769g.m168962m();
        }
    }

    /* renamed from: E1 */
    public void m102211E1() {
        removeCallbacks(this.f95080H2);
        postDelayed(this.f95080H2, 500L);
    }

    /* renamed from: G1 */
    public void mo102213G1(ABSBaseVideoPlayer from, ABSBaseVideoPlayer to2) {
        to2.f95217u = from.f95217u;
        to2.f95191D = from.f95191D;
        to2.f95204h = from.f95204h;
        to2.f95093d = from.f95093d;
        to2.f95152k1 = from.f95152k1;
        to2.f95119V0 = from.f95119V0;
        to2.f95121W0 = from.f95121W0;
        to2.f95095f = from.f95095f;
        to2.f95220x = from.f95220x;
        to2.f95123X0 = from.f95123X0;
        to2.f95136c1 = from.f95136c1;
        to2.f95218v = from.f95218v;
        to2.f95196I = from.f95196I;
        to2.f95074B2 = from.f95074B2;
        to2.f95208l = from.f95208l;
        to2.f95079G2 = from.f95079G2;
        to2.f95155l2 = from.f95155l2;
        to2.f95188A = from.f95188A;
        to2.f95222z = from.f95222z;
        to2.f95221y = from.f95221y;
        to2.f95189B = from.f95189B;
        to2.f95198K = from.f95198K;
        to2.f95084x2 = from.f95084x2;
        to2.f95085y2 = from.f95085y2;
        to2.f95076D2 = from.f95076D2;
        to2.f95168s1 = from.f95168s1;
        to2.f95094e = from.f95094e;
        to2.f95082v2 = from.f95082v2;
        to2.f95083w2 = from.f95083w2;
        if (from.f95164q1) {
            to2.m102281l1(from.f95193F, from.f95213q, from.f95199L, from.f95195H);
            to2.f95194G = from.f95194G;
        } else {
            to2.m102324j0(from.f95193F, from.f95213q, from.f95199L, from.f95195H);
        }
        to2.setLooping(from.m102306K());
        to2.setIsTouchWigetFull(from.f95156m1);
        to2.m102321d0(from.getSpeed(), from.f95219w);
        to2.setStateAndUi(from.f95203g);
    }

    /* renamed from: I1 */
    public boolean m102215I1() {
        return this.f95076D2;
    }

    /* renamed from: J1 */
    public boolean m102216J1() {
        return this.f95084x2;
    }

    /* renamed from: K1 */
    public boolean m102217K1() {
        return this.f95085y2;
    }

    /* renamed from: L1 */
    public boolean m102218L1() {
        return this.f95075C2;
    }

    /* renamed from: M1 */
    public boolean m102219M1() {
        boolean z11 = this.f95075C2;
        if (m102215I1()) {
            return true;
        }
        return z11;
    }

    /* renamed from: N1 */
    public boolean m102220N1() {
        if (this.f95076D2) {
            return false;
        }
        return this.f95073A2;
    }

    /* renamed from: O1 */
    public boolean m102221O1() {
        return this.f95074B2;
    }

    /* renamed from: P1 */
    public boolean m102222P1() {
        return this.f95086z2;
    }

    /* renamed from: U1 */
    public void m102227U1(ABSBaseVideoPlayer absVideoPlayer) {
        if (absVideoPlayer.f95203g == 5 && absVideoPlayer.f95091b != null && this.f95220x) {
            Bitmap bitmap = absVideoPlayer.f95093d;
            if (bitmap != null && !bitmap.isRecycled() && this.f95220x) {
                this.f95093d = absVideoPlayer.f95093d;
                return;
            }
            if (this.f95220x) {
                try {
                    m102239s();
                } catch (Exception e11) {
                    e11.printStackTrace();
                    this.f95093d = null;
                }
            }
        }
    }

    /* renamed from: V1 */
    public void m102228V1() {
        if (this.f95203g != 5 || this.f95091b == null) {
            return;
        }
        Bitmap bitmap = this.f95093d;
        if ((bitmap == null || bitmap.isRecycled()) && this.f95220x) {
            try {
                m102239s();
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f95093d = null;
            }
        }
    }

    /* renamed from: Y1 */
    public void mo102232Y1(View oldF, ViewGroup vp2, ABSVideoPlayer absVideoPlayer) {
        if (oldF != null && oldF.getParent() != null) {
            vp2.removeView((ViewGroup) oldF.getParent());
        }
        this.f95203g = getVideoManager().mo102345j();
        if (absVideoPlayer != null) {
            mo102213G1(absVideoPlayer, this);
        }
        getVideoManager().mo102352q(getVideoManager().mo102346k());
        getVideoManager().mo102353r(null);
        setStateAndUi(this.f95203g);
        m102237q();
        this.f95211o = System.currentTimeMillis();
        if (this.f95198K != null) {
            C41764b.m168900e("onQuitFullscreen");
            this.f95198K.mo80709e(this.f95193F, this.f95195H, this);
        }
        this.f95215s = false;
        if (this.f95150j1) {
            C41763a.m168893s(this.f95192E, this.f95081u2);
        }
        C41763a.m168894t(this.f95192E, this.f95084x2, this.f95085y2);
        setFullscreenButtonImage(getEnlargeImageRes());
    }

    /* renamed from: Z1 */
    public final void m102233Z1(Context context, boolean statusBar, boolean actionBar) {
        getLocationOnScreen(this.f95082v2);
        int iM168884j = C41763a.m168884j(context);
        int iM168878d = C41763a.m168878d((Activity) context);
        if (statusBar) {
            int[] iArr = this.f95082v2;
            iArr[1] = iArr[1] - iM168884j;
        }
        if (actionBar) {
            int[] iArr2 = this.f95082v2;
            iArr2[1] = iArr2[1] - iM168878d;
        }
        this.f95083w2[0] = getWidth();
        this.f95083w2[1] = getHeight();
    }

    /* renamed from: b2 */
    public ABSBaseVideoPlayer mo81230b2(final Context context, final boolean actionBar, final boolean statusBar) throws NoSuchMethodException, SecurityException {
        ABSBaseVideoPlayer aBSBaseVideoPlayer;
        Exception exc;
        this.f95081u2 = ((Activity) context).getWindow().getDecorView().getSystemUiVisibility();
        C41763a.m168887m(context, actionBar, statusBar);
        if (this.f95150j1) {
            C41763a.m168886l(context);
        }
        this.f95084x2 = actionBar;
        this.f95085y2 = statusBar;
        this.f95082v2 = new int[2];
        this.f95083w2 = new int[2];
        ViewGroup viewGroup = getViewGroup();
        m102229W1(viewGroup, getFullId());
        m102228V1();
        if (this.f95092c.getChildCount() > 0) {
            this.f95092c.removeAllViews();
        }
        m102233Z1(context, statusBar, actionBar);
        m102291v0();
        try {
            try {
                getClass().getConstructor(Context.class, Boolean.class);
                try {
                    aBSBaseVideoPlayer = (ABSBaseVideoPlayer) getClass().getConstructor(Context.class, Boolean.class).newInstance(getActivityContext(), Boolean.TRUE);
                } catch (Exception e11) {
                    exc = e11;
                    exc.printStackTrace();
                    return null;
                }
            } catch (Exception e12) {
                e = e12;
                exc = e;
                exc.printStackTrace();
                return null;
            }
        } catch (Exception unused) {
            aBSBaseVideoPlayer = (ABSBaseVideoPlayer) getClass().getConstructor(Context.class).newInstance(getActivityContext());
        }
        ABSBaseVideoPlayer aBSBaseVideoPlayer2 = aBSBaseVideoPlayer;
        aBSBaseVideoPlayer2.setId(getFullId());
        aBSBaseVideoPlayer2.setIfCurrentIsFullscreen(true);
        aBSBaseVideoPlayer2.setVideoAllCallBack(this.f95198K);
        mo102213G1(this, aBSBaseVideoPlayer2);
        aBSBaseVideoPlayer2.setFullscreenButtonImage(getShrinkImageRes());
        aBSBaseVideoPlayer2.setFullscreenButtonListener(new ViewOnClickListenerC24952f());
        if (aBSBaseVideoPlayer2.getBackButton() != null) {
            aBSBaseVideoPlayer2.getBackButton().setVisibility(0);
            aBSBaseVideoPlayer2.getBackButton().setOnClickListener(new ViewOnClickListenerC24953g());
        }
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-16777216);
        try {
            if (this.f95086z2) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(getWidth(), getHeight());
                int[] iArr = this.f95082v2;
                layoutParams2.setMargins(iArr[0], iArr[1], 0, 0);
                frameLayout.addView(aBSBaseVideoPlayer2, layoutParams2);
                viewGroup.addView(frameLayout, layoutParams);
                postDelayed(new RunnableC24954h(viewGroup, context, aBSBaseVideoPlayer2, frameLayout), 300L);
            } else {
                frameLayout.addView(aBSBaseVideoPlayer2, new FrameLayout.LayoutParams(getWidth(), getHeight()));
                viewGroup.addView(frameLayout, layoutParams);
                aBSBaseVideoPlayer2.setVisibility(4);
                frameLayout.setVisibility(4);
                m102231X1(context, aBSBaseVideoPlayer2, frameLayout);
            }
            aBSBaseVideoPlayer2.m102237q();
            aBSBaseVideoPlayer2.f95103G1.setEnabled(true);
            aBSBaseVideoPlayer2.m102292v1();
            getVideoManager().mo102353r(this);
            getVideoManager().mo102352q(aBSBaseVideoPlayer2);
            m102211E1();
            return aBSBaseVideoPlayer2;
        } catch (Exception e13) {
            e = e13;
            exc = e;
            exc.printStackTrace();
            return null;
        }
    }

    public int getSaveBeforeFullSystemUiVisibility() {
        return this.f95081u2;
    }

    public void setAutoFullWithSize(boolean autoFullWithSize) {
        this.f95076D2 = autoFullWithSize;
    }

    public void setBackFromFullScreenListener(View.OnClickListener backFromFullScreenListener) {
        this.f95079G2 = backFromFullScreenListener;
    }

    public void setFullHideActionBar(boolean actionBar) {
        this.f95084x2 = actionBar;
    }

    public void setFullHideStatusBar(boolean statusBar) {
        this.f95085y2 = statusBar;
    }

    public void setLockLand(boolean lockLand) {
        this.f95075C2 = lockLand;
    }

    public void setRotateViewAuto(boolean rotateViewAuto) {
        this.f95073A2 = rotateViewAuto;
        C41769g c41769g = this.f95078F2;
        if (c41769g != null) {
            c41769g.m168958C(rotateViewAuto);
        }
    }

    public void setRotateWithSystem(boolean rotateWithSystem) {
        this.f95074B2 = rotateWithSystem;
    }

    public void setSaveBeforeFullSystemUiVisibility(int systemUiVisibility) {
        this.f95081u2 = systemUiVisibility;
    }

    public void setShowFullAnimation(boolean showFullAnimation) {
        this.f95086z2 = showFullAnimation;
    }

    @Override // com.chaoxing.videoplayer.base.ABSTextureRenderView
    /* renamed from: w */
    public void mo102236w() {
        SeekBar seekBar = this.f95102F1;
        if (seekBar != null) {
            seekBar.setOnTouchListener(null);
            this.f95102F1.setVisibility(4);
        }
        SeekBar seekBar2 = this.f95103G1;
        if (seekBar2 != null) {
            seekBar2.setOnTouchListener(null);
            this.f95103G1.setVisibility(4);
        }
        ImageView imageView = this.f95106J1;
        if (imageView != null) {
            imageView.setOnTouchListener(null);
            this.f95106J1.setVisibility(4);
        }
        TextView textView = this.f95110N1;
        if (textView != null) {
            textView.setVisibility(4);
        }
        ViewGroup viewGroup = this.f95092c;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
        }
        View view = this.f95077E2;
        if (view != null) {
            view.setVisibility(0);
            this.f95077E2.setOnClickListener(new ViewOnClickListenerC24947a());
        }
    }

    private ViewGroup getViewGroup() {
        return (ViewGroup) C41763a.m168892r(getContext()).findViewById(R.id.content);
    }

    /* renamed from: B1 */
    public void m102209B1() {
        ViewGroup viewGroup = getViewGroup();
        View viewFindViewById = viewGroup.findViewById(getFullId());
        if (viewFindViewById != null) {
            ABSVideoPlayer aBSVideoPlayer = (ABSVideoPlayer) viewFindViewById;
            m102227U1(aBSVideoPlayer);
            if (this.f95086z2) {
                TransitionManager.beginDelayedTransition(viewGroup);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aBSVideoPlayer.getLayoutParams();
                int[] iArr = this.f95082v2;
                layoutParams.setMargins(iArr[0], iArr[1], 0, 0);
                int[] iArr2 = this.f95083w2;
                layoutParams.width = iArr2[0];
                layoutParams.height = iArr2[1];
                layoutParams.gravity = 0;
                aBSVideoPlayer.setLayoutParams(layoutParams);
                viewGroup.postDelayed(new RunnableC24950d(viewFindViewById, viewGroup, aBSVideoPlayer), 400L);
                return;
            }
            mo102232Y1(viewFindViewById, viewGroup, aBSVideoPlayer);
            return;
        }
        mo102232Y1(null, viewGroup, null);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: F */
    public void mo81224F(Context context) {
        super.mo81224F(context);
        this.f95077E2 = findViewById(C24946R.id.small_close);
    }

    /* renamed from: H1 */
    public void m102214H1() {
        ViewGroup viewGroup = getViewGroup();
        ABSVideoPlayer aBSVideoPlayer = (ABSVideoPlayer) viewGroup.findViewById(getSmallId());
        m102229W1(viewGroup, getSmallId());
        this.f95203g = getVideoManager().mo102345j();
        if (aBSVideoPlayer != null) {
            mo102213G1(aBSVideoPlayer, this);
        }
        getVideoManager().mo102352q(getVideoManager().mo102346k());
        getVideoManager().mo102353r(null);
        setStateAndUi(this.f95203g);
        m102237q();
        this.f95211o = System.currentTimeMillis();
        if (this.f95198K != null) {
            C41764b.m168903h("onQuitSmallWidget");
            this.f95198K.mo156602w(this.f95193F, this.f95195H, this);
        }
    }

    /* renamed from: Q1 */
    public boolean m102223Q1() {
        if (m102224R1() && m102215I1()) {
            return true;
        }
        return false;
    }

    /* renamed from: R1 */
    public boolean m102224R1() {
        int currentVideoHeight = getCurrentVideoHeight();
        int currentVideoWidth = getCurrentVideoWidth();
        C41764b.m168903h("GSYVideoBase isVerticalVideo  videoHeight " + currentVideoHeight + " videoWidth " + currentVideoWidth);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("GSYVideoBase isVerticalVideo  mRotate ");
        sb2.append(this.f95095f);
        C41764b.m168903h(sb2.toString());
        if (currentVideoHeight > 0 && currentVideoWidth > 0) {
            int i11 = this.f95095f;
            if (i11 != 90 && i11 != 270) {
                if (currentVideoHeight <= currentVideoWidth) {
                    return false;
                }
                return true;
            }
            if (currentVideoWidth > currentVideoHeight) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: T1 */
    public void m102226T1(Activity activity, Configuration newConfig, C41769g orientationUtils, boolean hideActionBar, boolean hideStatusBar) throws NoSuchMethodException, SecurityException {
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 2) {
            if (!m102304I()) {
                mo81230b2(activity, hideActionBar, hideStatusBar);
            }
        } else {
            if (m102304I() && !m102223Q1()) {
                mo102295A(activity);
            }
            if (orientationUtils != null) {
                orientationUtils.m168958C(true);
            }
        }
    }

    /* renamed from: W1 */
    public final void m102229W1(ViewGroup vp2, int id2) {
        View viewFindViewById = vp2.findViewById(id2);
        if (viewFindViewById != null && viewFindViewById.getParent() != null) {
            vp2.removeView((ViewGroup) viewFindViewById.getParent());
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: X0 */
    public void mo102230X0() {
        super.mo102230X0();
        if (!this.f95160o1) {
            C41769g c41769g = this.f95078F2;
            if (c41769g != null) {
                c41769g.m168958C(m102220N1());
                return;
            }
            return;
        }
        C41769g c41769g2 = this.f95078F2;
        if (c41769g2 != null) {
            c41769g2.m168958C(false);
        }
    }

    /* renamed from: X1 */
    public void m102231X1(Context context, final ABSBaseVideoPlayer absVideoPlayer, final FrameLayout frameLayout) {
        ABSBaseVideoPlayer aBSBaseVideoPlayer;
        ABSBaseVideoPlayer aBSBaseVideoPlayer2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) absVideoPlayer.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.gravity = 17;
        absVideoPlayer.setLayoutParams(layoutParams);
        absVideoPlayer.setIfCurrentIsFullscreen(true);
        C41769g c41769g = new C41769g((Activity) context, absVideoPlayer);
        this.f95078F2 = c41769g;
        c41769g.m168958C(m102220N1());
        this.f95078F2.m168960E(this.f95074B2);
        absVideoPlayer.f95078F2 = this.f95078F2;
        boolean zM102223Q1 = m102223Q1();
        boolean zM102219M1 = m102219M1();
        if (m102222P1()) {
            aBSBaseVideoPlayer = this;
            aBSBaseVideoPlayer2 = absVideoPlayer;
            postDelayed(aBSBaseVideoPlayer.new RunnableC24948b(zM102223Q1, zM102219M1, aBSBaseVideoPlayer2, frameLayout), 300L);
        } else {
            aBSBaseVideoPlayer = this;
            aBSBaseVideoPlayer2 = absVideoPlayer;
            if (!zM102223Q1 && zM102219M1) {
                aBSBaseVideoPlayer.f95078F2.m168974y();
            }
            aBSBaseVideoPlayer2.setVisibility(0);
            frameLayout.setVisibility(0);
        }
        if (aBSBaseVideoPlayer.f95198K != null) {
            C41764b.m168900e("onEnterFullscreen");
            aBSBaseVideoPlayer.f95198K.mo156599q(aBSBaseVideoPlayer.f95193F, aBSBaseVideoPlayer.f95195H, aBSBaseVideoPlayer2);
        }
        aBSBaseVideoPlayer.f95215s = true;
        m102211E1();
    }

    /* renamed from: a2 */
    public ABSBaseVideoPlayer m102234a2(Point size, final boolean actionBar, final boolean statusBar) {
        ViewGroup viewGroup = getViewGroup();
        m102229W1(viewGroup, getSmallId());
        if (this.f95092c.getChildCount() > 0) {
            this.f95092c.removeAllViews();
        }
        try {
            ABSBaseVideoPlayer aBSBaseVideoPlayer = (ABSBaseVideoPlayer) getClass().getConstructor(Context.class).newInstance(getActivityContext());
            aBSBaseVideoPlayer.setId(getSmallId());
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = new FrameLayout(this.f95192E);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(size.x, size.y);
            int iM168883i = C41763a.m168883i(this.f95192E) - size.x;
            int iM168882h = C41763a.m168882h(this.f95192E) - size.y;
            if (actionBar) {
                iM168882h -= C41763a.m168878d((Activity) this.f95192E);
            }
            if (statusBar) {
                iM168882h -= C41763a.m168884j(this.f95192E);
            }
            layoutParams2.setMargins(iM168883i, iM168882h, 0, 0);
            frameLayout.addView(aBSBaseVideoPlayer, layoutParams2);
            viewGroup.addView(frameLayout, layoutParams);
            mo102213G1(this, aBSBaseVideoPlayer);
            aBSBaseVideoPlayer.setIsTouchWiget(false);
            aBSBaseVideoPlayer.m102237q();
            aBSBaseVideoPlayer.mo102269b1();
            aBSBaseVideoPlayer.setVideoAllCallBack(this.f95198K);
            aBSBaseVideoPlayer.setSmallVideoTextureView(new ViewOnTouchListenerC41990f(aBSBaseVideoPlayer, iM168883i, iM168882h));
            getVideoManager().mo102353r(this);
            getVideoManager().mo102352q(aBSBaseVideoPlayer);
            if (this.f95198K != null) {
                C41764b.m168900e("onEnterSmallWidget");
                this.f95198K.mo156593a(this.f95193F, this.f95195H, aBSBaseVideoPlayer);
            }
            return aBSBaseVideoPlayer;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: b */
    public void mo102235b(int what, int extra) {
        super.mo102235b(what, extra);
        if (what == getVideoManager().mo102348m()) {
            m102210D1();
        }
    }

    /* renamed from: f */
    public void mo90101f() {
        m102212F1();
    }

    public ABSBaseVideoPlayer getCurrentPlayer() {
        if (getFullWindowPlayer() != null) {
            return getFullWindowPlayer();
        }
        if (getSmallWindowPlayer() != null) {
            return getSmallWindowPlayer();
        }
        return this;
    }

    public ABSVideoPlayer getFullWindowPlayer() {
        View viewFindViewById = ((ViewGroup) C41763a.m168892r(getContext()).findViewById(R.id.content)).findViewById(getFullId());
        if (viewFindViewById != null) {
            return (ABSVideoPlayer) viewFindViewById;
        }
        return null;
    }

    public ABSVideoPlayer getSmallWindowPlayer() {
        View viewFindViewById = ((ViewGroup) C41763a.m168892r(getContext()).findViewById(R.id.content)).findViewById(getSmallId());
        if (viewFindViewById != null) {
            return (ABSVideoPlayer) viewFindViewById;
        }
        return null;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    public void onPrepared() {
        super.onPrepared();
        m102210D1();
    }

    public ABSBaseVideoPlayer(Context context) {
        super(context);
        this.f95084x2 = false;
        this.f95085y2 = false;
        this.f95086z2 = true;
        this.f95073A2 = true;
        this.f95074B2 = true;
        this.f95075C2 = false;
        this.f95076D2 = false;
        this.f95080H2 = new RunnableC24951e();
    }

    public ABSBaseVideoPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f95084x2 = false;
        this.f95085y2 = false;
        this.f95086z2 = true;
        this.f95073A2 = true;
        this.f95074B2 = true;
        this.f95075C2 = false;
        this.f95076D2 = false;
        this.f95080H2 = new RunnableC24951e();
    }

    public ABSBaseVideoPlayer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95084x2 = false;
        this.f95085y2 = false;
        this.f95086z2 = true;
        this.f95073A2 = true;
        this.f95074B2 = true;
        this.f95075C2 = false;
        this.f95076D2 = false;
        this.f95080H2 = new RunnableC24951e();
    }
}
