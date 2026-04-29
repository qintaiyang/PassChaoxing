package com.chaoxing.mobile.live;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.C16737x1;
import com.chaoxing.mobile.live.LiveChatBaseHeader;
import com.chaoxing.mobile.live.LiveChatView;
import com.chaoxing.mobile.live.LiveReportView;
import com.chaoxing.mobile.live.ViewOnClickListenerC16704u1;
import com.chaoxing.mobile.live.voicelive.DanmakuTagModel;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.redpaper.ViewReward;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.ksyun.media.streamer.capture.camera.CameraTouchHelper;
import com.ksyun.media.streamer.filter.imgtex.ImgBeautySmoothFilter;
import com.ksyun.media.streamer.filter.imgtex.ImgBeautySpecialEffectsFilter;
import com.ksyun.media.streamer.filter.imgtex.ImgFilterBase;
import com.ksyun.media.streamer.kit.KSYStreamer;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ga.C33328b;
import ie.C33967m;
import java.util.ArrayList;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import master.flame.danmaku.controller.InterfaceC37709f;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p603gj.InterfaceC33361a;
import p629hj.C33638a;
import p629hj.C33639b;
import p629hj.C33640c;
import p629hj.C33641d;
import p629hj.C33643f;
import p629hj.C33644g;
import p629hj.C33646i;
import p629hj.C33647j;
import p629hj.C33648k;
import p629hj.C33650m;
import p629hj.C33651n;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveStreamer extends RelativeLayout implements View.OnClickListener {

    /* renamed from: p1 */
    public static final String f59085p1 = "sp_key_camera_status_";

    /* renamed from: q1 */
    public static final String f59086q1 = "sp_name_live";

    /* renamed from: r1 */
    public static final int f59087r1 = 0;

    /* renamed from: s1 */
    public static final int f59088s1 = 1;

    /* renamed from: t1 */
    public static final int f59089t1 = 3856;

    /* renamed from: u1 */
    public static final int[] f59090u1 = {-1, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};

    /* renamed from: A */
    public LinearLayout f59091A;

    /* renamed from: B */
    public TextView f59092B;

    /* renamed from: C */
    public LiveChatView f59093C;

    /* renamed from: C0 */
    public final InterfaceC16642i f59094C0;

    /* renamed from: D */
    public View f59095D;

    /* renamed from: E */
    public LiveReportView f59096E;

    /* renamed from: F */
    public long f59097F;

    /* renamed from: G */
    public volatile LiveParams f59098G;

    /* renamed from: H */
    public String f59099H;

    /* renamed from: I */
    public boolean f59100I;

    /* renamed from: J */
    public WindowStyle f59101J;

    /* renamed from: K */
    public int f59102K;

    /* renamed from: L */
    public int f59103L;

    /* renamed from: M */
    public SharedPreferences f59104M;

    /* renamed from: N */
    public String f59105N;

    /* renamed from: O */
    public String f59106O;

    /* renamed from: P */
    public boolean f59107P;

    /* renamed from: P0 */
    public final Handler f59108P0;

    /* renamed from: Q */
    public boolean f59109Q;

    /* renamed from: R */
    public String f59110R;

    /* renamed from: S */
    public String f59111S;

    /* renamed from: T */
    public String f59112T;

    /* renamed from: U */
    public long f59113U;

    /* renamed from: V */
    public long f59114V;

    /* renamed from: V0 */
    public final Handler f59115V0;

    /* renamed from: W */
    public boolean f59116W;

    /* renamed from: W0 */
    public final Handler f59117W0;

    /* renamed from: X0 */
    public boolean f59118X0;

    /* renamed from: Y0 */
    public boolean f59119Y0;

    /* renamed from: Z0 */
    public LiveController f59120Z0;

    /* renamed from: a */
    public C16679p1 f59121a;

    /* renamed from: a0 */
    public ImgFilterBase f59122a0;

    /* renamed from: a1 */
    public int f59123a1;

    /* renamed from: b */
    public GLSurfaceView f59124b;

    /* renamed from: b0 */
    public C16737x1 f59125b0;

    /* renamed from: b1 */
    public boolean f59126b1;

    /* renamed from: c */
    public View f59127c;

    /* renamed from: c0 */
    public InterfaceC16701t3 f59128c0;

    /* renamed from: c1 */
    public boolean f59129c1;

    /* renamed from: d */
    public View f59130d;

    /* renamed from: d1 */
    public boolean f59131d1;

    /* renamed from: e */
    public ProgressBar f59132e;

    /* renamed from: e1 */
    public final RunnableC16579w f59133e1;

    /* renamed from: f */
    public TextView f59134f;

    /* renamed from: f1 */
    public boolean f59135f1;

    /* renamed from: g */
    public TextView f59136g;

    /* renamed from: g1 */
    public RunnableC16577u f59137g1;

    /* renamed from: h */
    public EditText f59138h;

    /* renamed from: h1 */
    public final RunnableC16576t f59139h1;

    /* renamed from: i */
    public TextView f59140i;

    /* renamed from: i1 */
    public boolean f59141i1;

    /* renamed from: j */
    public Button f59142j;

    /* renamed from: j1 */
    public final Runnable f59143j1;

    /* renamed from: k */
    public Button f59144k;

    /* renamed from: k1 */
    public final View.OnClickListener f59145k1;

    /* renamed from: l */
    public ProgressBar f59146l;

    /* renamed from: l1 */
    public final C16737x1.f f59147l1;

    /* renamed from: m */
    public RelativeLayout f59148m;

    /* renamed from: m1 */
    public PopupWindow f59149m1;

    /* renamed from: n */
    public RelativeLayout f59150n;

    /* renamed from: n1 */
    public int f59151n1;

    /* renamed from: o */
    public ImageButton f59152o;

    /* renamed from: o1 */
    public boolean f59153o1;

    /* renamed from: p */
    public ViewReward f59154p;

    /* renamed from: q */
    public SwitchButton f59155q;

    /* renamed from: r */
    public ImageButton f59156r;

    /* renamed from: s */
    public ImageButton f59157s;

    /* renamed from: t */
    public ImageButton f59158t;

    /* renamed from: u */
    public ImageButton f59159u;

    /* renamed from: v */
    public TextView f59160v;

    /* renamed from: w */
    public Button f59161w;

    /* renamed from: x */
    public Button f59162x;

    /* renamed from: y */
    public LinearLayout f59163y;

    /* renamed from: z */
    public TextView f59164z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$a */
    public class C16557a implements Observer<C32518b<String>> {
        public C16557a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse.m132376g()) {
                try {
                    String strOptString = new JSONObject(stringApiResponse.f125855c).optString("livestatus");
                    if (!C26117w.m106865q(strOptString)) {
                        LiveStreamer liveStreamer = LiveStreamer.this;
                        liveStreamer.m64435x0(liveStreamer.f59098G.getStreamName(), Integer.parseInt(strOptString));
                        return;
                    } else {
                        LiveStreamer liveStreamer2 = LiveStreamer.this;
                        liveStreamer2.m64435x0(liveStreamer2.f59098G.getStreamName(), 3856);
                        return;
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (stringApiResponse.m132373d()) {
                LiveStreamer liveStreamer3 = LiveStreamer.this;
                liveStreamer3.m64435x0(liveStreamer3.f59098G.getStreamName(), 3856);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$b */
    public class RunnableC16558b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16558b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveStreamer.this.m64391O0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$c */
    public class ViewOnClickListenerC16559c implements View.OnClickListener {
        public ViewOnClickListenerC16559c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (LiveStreamer.this.f59125b0 != null) {
                LiveStreamer.this.f59125b0.m64917e(-1, LiveStreamer.this.f59147l1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$d */
    public class C16560d implements C16737x1.f {
        public C16560d() {
        }

        @Override // com.chaoxing.mobile.live.C16737x1.f
        /* renamed from: a */
        public void mo64439a() {
            ClassCastScreenManager.m101093h().m101139w();
            LiveStreamer.this.m64409g1();
            if (LiveStreamer.this.f59128c0 != null) {
                C16637h.m64677b().m64705z(true);
                LiveStreamer.this.f59128c0.mo63744h(LiveStreamer.this.f59098G);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$e */
    public class C16561e implements ViewOnClickListenerC16704u1.a {
        public C16561e() {
        }

        @Override // com.chaoxing.mobile.live.ViewOnClickListenerC16704u1.a
        /* renamed from: a */
        public void mo64440a(LiveBeautyRatio liveBeautyRatio, int selFilterPosition) {
            if (liveBeautyRatio != null) {
                C16637h.m64677b().m64683d().specialEffectRatio = liveBeautyRatio.specialEffectRatio;
                C16637h.m64677b().m64683d().ruddyRatio = liveBeautyRatio.ruddyRatio;
                C16637h.m64677b().m64683d().whiteRatio = liveBeautyRatio.whiteRatio;
                C16637h.m64677b().m64683d().grindRatio = liveBeautyRatio.grindRatio;
            }
            C16637h.m64677b().m64700u(selFilterPosition);
            if (C16637h.m64677b().m64681a() == 0 && C16637h.m64677b().m64691l()) {
                LiveStreamer.this.f59122a0 = new ImgBeautySmoothFilter(C16637h.m64677b().m64682c().getGLRender(), LiveStreamer.this.getContext().getApplicationContext());
                LiveStreamer.this.f59122a0.setGrindRatio(C16637h.m64677b().m64683d().grindRatio);
                LiveStreamer.this.f59122a0.setWhitenRatio(C16637h.m64677b().m64683d().whiteRatio);
                LiveStreamer.this.f59122a0.setRuddyRatio(C16637h.m64677b().m64683d().ruddyRatio);
            } else {
                if (C16637h.m64677b().m64691l()) {
                    LiveStreamer.this.f59122a0 = new ImgBeautySpecialEffectsFilter(C16637h.m64677b().m64682c().getGLRender(), LiveStreamer.this.getContext().getApplicationContext(), LiveStreamer.f59090u1[C16637h.m64677b().m64681a()]);
                }
                LiveStreamer.this.f59122a0.setGrindRatio(C16637h.m64677b().m64683d().grindRatio);
                LiveStreamer.this.f59122a0.setWhitenRatio(C16637h.m64677b().m64683d().whiteRatio);
                LiveStreamer.this.f59122a0.setRuddyRatio(C16637h.m64677b().m64683d().ruddyRatio);
                ((ImgBeautySpecialEffectsFilter) LiveStreamer.this.f59122a0).setIntensity(C16637h.m64677b().m64683d().specialEffectRatio);
            }
            if (C16637h.m64677b().m64691l()) {
                C16637h.m64677b().m64682c().getImgTexFilterMgt().setFilter(LiveStreamer.this.f59122a0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$f */
    public class ViewOnClickListenerC16562f implements View.OnClickListener {
        public ViewOnClickListenerC16562f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LiveStreamer.this.f59149m1.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$g */
    public class C16563g implements PopupWindow.OnDismissListener {
        public C16563g() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            LiveStreamer.this.f59149m1 = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$h */
    public class RunnableC16564h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16564h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveStreamer.this.m64426p1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$i */
    public class C16565i implements Animator.AnimatorListener {
        public C16565i() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            LiveStreamer.this.f59140i.setVisibility(8);
            if (LiveStreamer.this.f59098G == null) {
                LiveStreamer.this.m64415k0();
            } else {
                LiveStreamer liveStreamer = LiveStreamer.this;
                liveStreamer.m64406d1(liveStreamer.f59098G, LiveStreamer.this.f59099H);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            LiveStreamer.m64339W(LiveStreamer.this);
            LiveStreamer.this.f59140i.setText(LiveStreamer.this.f59151n1 == 0 ? "GO" : String.valueOf(LiveStreamer.this.f59151n1));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            LiveStreamer.this.f59140i.setText(String.valueOf(LiveStreamer.this.f59151n1));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$j */
    public class C16566j implements Observer<C32518b<String>> {
        public C16566j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse.m132376g()) {
                try {
                    JSONObject jSONObject = new JSONObject(stringApiResponse.f125855c);
                    if (jSONObject.optInt("result") != 1) {
                        LiveStreamer.this.f59151n1 = 3;
                        LiveStreamer.this.f59153o1 = false;
                        C6518a.m23605j(LiveStreamer.this.getContext(), C8207R.string.start_live_error).m23623s();
                        return;
                    }
                    String strOptString = jSONObject.optString("data");
                    LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(strOptString, LiveParams.class);
                    Intent intent = new Intent();
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(1);
                    arrayList.add(C13449m.m51865z(strOptString, liveParams.getViewerName()));
                    intent.putParcelableArrayListExtra("attachmentList", arrayList);
                    EventBus.getDefault().post(new C33643f(arrayList));
                    LiveStreamer.this.m64406d1(liveParams, liveParams.getViewerName());
                    LiveStreamer.this.f59153o1 = false;
                    return;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    LiveStreamer.this.f59151n1 = 3;
                    LiveStreamer.this.f59153o1 = false;
                    C6518a.m23605j(LiveStreamer.this.getContext(), C8207R.string.start_live_error).m23623s();
                    return;
                }
            }
            if (stringApiResponse.m132373d()) {
                LiveStreamer.this.f59151n1 = 3;
                LiveStreamer.this.f59153o1 = false;
                C6518a.m23605j(LiveStreamer.this.getContext(), C8207R.string.start_live_error).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$k */
    public class C16567k implements CompoundButton.OnCheckedChangeListener {
        public C16567k() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
            C16637h.m64677b().m64699t(isChecked);
            if (isChecked) {
                LiveStreamer.this.f59121a.m64746q();
            } else {
                LiveStreamer.this.f59121a.m64736f();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$l */
    public class ViewOnTouchListenerC16568l implements View.OnTouchListener {
        public ViewOnTouchListenerC16568l() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            LiveStreamer.this.m64425p0();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$m */
    public class C16569m implements InterfaceC37709f.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.live.LiveStreamer$m$a */
        public class a implements LiveReportView.InterfaceC16549c {

            /* renamed from: a */
            public final /* synthetic */ AbstractC37394d f59176a;

            public a(final AbstractC37394d val$danmaku) {
                this.f59176a = val$danmaku;
            }

            @Override // com.chaoxing.mobile.live.LiveReportView.InterfaceC16549c
            /* renamed from: a */
            public void mo63947a() {
                LiveStreamer.this.f59116W = true;
                LiveStreamer.this.m64429r0(this.f59176a);
                LiveStreamer.this.f59096E.setVisibility(8);
            }
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: c */
        public boolean mo63946c(InterfaceC37403m danmakus) {
            return false;
        }

        public C16569m() {
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: a */
        public boolean mo63944a(InterfaceC37709f view) {
            LiveStreamer.m64328L(LiveStreamer.this);
            if (LiveStreamer.this.f59123a1 == 1) {
                LiveStreamer.this.f59096E.setVisibility(8);
                LiveStreamer.this.f59123a1 = 0;
            } else {
                LiveStreamer.this.f59123a1 = 0;
            }
            return false;
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: b */
        public boolean mo63945b(InterfaceC37403m danmakus) {
            if (LiveStreamer.this.f59101J == WindowStyle.LARGE) {
                LiveStreamer.m64328L(LiveStreamer.this);
                AbstractC37394d abstractC37394dLast = danmakus.last();
                if (abstractC37394dLast != null) {
                    Object objM153638j = abstractC37394dLast.m153638j(1);
                    if (!(objM153638j instanceof DanmakuTagModel) || AccountManager.m97946E().m97969F().getUid().equals(String.valueOf(((DanmakuTagModel) objM153638j).getSendUid()))) {
                        return false;
                    }
                    LiveStreamer.this.f59096E.setContent(abstractC37394dLast.f137998c.toString());
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(14);
                    layoutParams.setMargins(0, (int) (((int) abstractC37394dLast.mo153641m()) + C6514d.m23592a(LiveStreamer.this.getContext(), 50.0f)), 0, 0);
                    LiveStreamer.this.f59096E.setLayoutParams(layoutParams);
                    LiveStreamer.this.f59096E.setVisibility(0);
                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(500L);
                    LiveStreamer.this.f59096E.setAnimation(scaleAnimation);
                    LiveStreamer.this.f59096E.startAnimation(scaleAnimation);
                    LiveStreamer.this.f59116W = false;
                    LiveStreamer.this.f59096E.setOnReportListener(new a(abstractC37394dLast));
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$n */
    public class C16570n extends LiveChatBaseHeader.C16446b {
        public C16570n() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: d */
        public void mo63565d() {
            super.mo63565d();
            LiveStreamer.this.f59093C.m63695Q0(LiveChatView.HeaderStatus.STREAM_LARGE_SCREEN_KEYBOARD_HEADER_STATUS);
            LiveStreamer.this.f59093C.m63699T();
            LiveStreamer.this.m64436y0();
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: e */
        public void mo63566e(CharSequence msg) {
            String string;
            super.mo63566e(msg);
            if (WindowStyle.LARGE.equals(LiveStreamer.this.f59101J)) {
                LiveStreamer.this.f59119Y0 = true;
                if (msg == null) {
                    string = "";
                } else {
                    string = msg.toString();
                }
                if (!C16605b.m64568e(string)) {
                    LiveStreamer.this.f59093C.getEditText().setText("");
                    LiveStreamer.this.f59093C.m63695Q0(LiveChatView.HeaderStatus.STREAM_LARGE_SCREEN_DEFAULT_HEADER_STATUS);
                    LiveStreamer.this.f59093C.m63682E0();
                }
                EventBus.getDefault().post(new C33648k(msg));
            }
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: f */
        public void mo63567f() {
            super.mo63567f();
            LiveStreamer.this.f59093C.m63695Q0(LiveChatView.HeaderStatus.STREAM_LARGE_SCREEN_EMOJI_HEADER_STATUS);
            LiveStreamer.this.f59093C.m63698S();
            LiveStreamer.this.m64436y0();
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: g */
        public void mo63568g(CharSequence cs2) {
            super.mo63568g(cs2);
            LiveStreamer.this.f59093C.m63695Q0(LiveChatView.HeaderStatus.STREAM_LARGE_SCREEN_EDIT_HEADER_STATUS);
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: h */
        public void mo63569h() {
            super.mo63569h();
            LiveStreamer.this.f59118X0 = !r0.f59118X0;
            EventBus.getDefault().post(new C33639b(LiveStreamer.this.f59118X0));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$o */
    public class RunnableC16571o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16571o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveStreamer.this.m64424o1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$p */
    public class C16572p implements Observer<C32518b<String>> {
        public C16572p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            boolean z11;
            if (stringApiResponse.m132376g()) {
                try {
                    LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(new JSONObject(stringApiResponse.f125855c).getString("data")).optString("description"), LiveParams.class);
                    LiveStreamer liveStreamer = LiveStreamer.this;
                    boolean z12 = false;
                    if (liveParams.getReward() == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    liveStreamer.f59129c1 = z11;
                    LiveStreamer liveStreamer2 = LiveStreamer.this;
                    if (liveParams.getForward() == 1) {
                        z12 = true;
                    }
                    liveStreamer2.f59126b1 = z12;
                    LiveStreamer.this.f59098G.setTransferLogo(liveParams.getTransferLogo());
                    if (LiveStreamer.this.f59129c1 || LiveStreamer.this.f59126b1) {
                        LiveStreamer.this.m64412i1(true);
                    }
                    if (liveParams.getDeleteInfo() != 0) {
                        LiveStreamer.this.m64390N0();
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$q */
    public class C16573q implements Observer<C32518b<String>> {
        public C16573q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            try {
                if (stringApiResponse.m132376g()) {
                    try {
                        JSONObject jSONObject = new JSONObject(stringApiResponse.f125855c);
                        int iOptInt = jSONObject.optInt("result");
                        if (iOptInt == 1) {
                            int iOptInt2 = jSONObject.optInt("data");
                            if (LiveStreamer.this.f59101J == WindowStyle.LARGE && !LiveStreamer.this.m64388L0()) {
                                LiveStreamer.this.f59092B.setText("在线: " + iOptInt2);
                                LiveStreamer.this.f59091A.setVisibility(0);
                            } else {
                                LiveStreamer.this.f59091A.setVisibility(8);
                            }
                            LiveStreamer.this.f59131d1 = true;
                            EventBus.getDefault().post(new C33651n(true, iOptInt2));
                        } else if (iOptInt == -1) {
                            LiveStreamer.this.f59091A.setVisibility(8);
                            LiveStreamer.this.f59131d1 = false;
                            EventBus.getDefault().post(new C33651n(false, -1));
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    LiveStreamer.this.f59117W0.removeCallbacksAndMessages(null);
                    LiveStreamer.this.f59117W0.postDelayed(LiveStreamer.this.f59133e1, 10000L);
                } else if (stringApiResponse.m132373d()) {
                    LiveStreamer.this.f59117W0.removeCallbacksAndMessages(null);
                    LiveStreamer.this.f59117W0.postDelayed(LiveStreamer.this.f59133e1, 10000L);
                }
                if (stringApiResponse.f125854b == 403) {
                    LiveStreamer.this.f59091A.setVisibility(8);
                    LiveStreamer.this.f59131d1 = false;
                    EventBus.getDefault().post(new C33651n(false, -1));
                    LiveStreamer.this.f59117W0.removeCallbacksAndMessages(null);
                    LiveStreamer.this.f59117W0.postDelayed(LiveStreamer.this.f59133e1, 10000L);
                }
            } catch (Throwable th2) {
                LiveStreamer.this.f59117W0.removeCallbacksAndMessages(null);
                LiveStreamer.this.f59117W0.postDelayed(LiveStreamer.this.f59133e1, 10000L);
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$r */
    public class DialogInterfaceOnClickListenerC16574r implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC16574r() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            if (LiveStreamer.this.f59128c0 != null) {
                C16637h.m64677b().m64705z(true);
                LiveStreamer.this.f59128c0.mo63744h(LiveStreamer.this.f59098G);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$s */
    public class RunnableC16575s implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16575s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveStreamer.this.m64426p1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$t */
    public class RunnableC16576t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC16576t() {
        }

        public /* synthetic */ RunnableC16576t(LiveStreamer liveStreamer, C16567k c16567k) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveStreamer.this.m64412i1(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$u */
    public class RunnableC16577u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC16577u() {
        }

        public /* synthetic */ RunnableC16577u(LiveStreamer liveStreamer, C16567k c16567k) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveStreamer.this.m64416k1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$v */
    public class C16578v implements InterfaceC16642i {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.LiveStreamer$v$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C16637h.m64677b().m64692m() && !C26119y.m106919e0(LiveStreamer.this.getContext())) {
                    LiveStreamer.this.m64405c1();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.LiveStreamer$v$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C16637h.m64677b().m64695p() && !C16637h.m64677b().m64692m() && !C26119y.m106919e0(LiveStreamer.this.getContext())) {
                    LiveStreamer.this.m64408f1();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C16578v() {
        }

        public /* synthetic */ C16578v(LiveStreamer liveStreamer, C16567k c16567k) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: b */
        public void mo64445b() {
            LiveStreamer.this.f59146l.setVisibility(8);
            LiveStreamer.this.m64377A0();
            LiveStreamer.this.m64405c1();
            if (C16637h.m64677b().m64689j()) {
                return;
            }
            C16637h.m64677b().m64678A(SystemClock.elapsedRealtime());
            C16637h.m64677b().m64701v(true);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: c */
        public void mo64446c(int errorType, String message) {
            LiveStreamer.this.m64387K0();
            if (C26117w.m106865q(message)) {
                message = "[" + errorType + "] 推流失败";
            }
            LiveStreamer liveStreamer = LiveStreamer.this;
            liveStreamer.m64422n1(true, false, true, message, true, liveStreamer.f59145k1);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: e */
        public void mo64448e() {
            LiveStreamer.this.m64387K0();
            LiveStreamer.this.f59108P0.postDelayed(new b(), 3000L);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: a */
        public void mo64444a() {
            if (!C16637h.m64677b().m64695p() && LiveStreamer.this.f59109Q) {
                LiveStreamer.this.m64398V0();
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: d */
        public void mo64447d() {
            if (C16637h.m64677b().m64691l()) {
                C16637h.m64677b().m64682c().stopCameraPreview();
            }
            LiveStreamer.this.f59108P0.postDelayed(new a(), 5000L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamer$w */
    public class RunnableC16579w implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC16579w() {
        }

        public /* synthetic */ RunnableC16579w(LiveStreamer liveStreamer, C16567k c16567k) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveStreamer.this.m64424o1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public LiveStreamer(Context context) {
        super(context);
        this.f59100I = false;
        this.f59102K = 640;
        this.f59103L = 1;
        this.f59107P = true;
        this.f59116W = false;
        C16567k c16567k = null;
        this.f59094C0 = new C16578v(this, c16567k);
        this.f59108P0 = new Handler();
        this.f59115V0 = new Handler();
        this.f59117W0 = new Handler();
        this.f59118X0 = false;
        this.f59119Y0 = false;
        this.f59123a1 = 0;
        this.f59131d1 = false;
        this.f59133e1 = new RunnableC16579w(this, c16567k);
        this.f59135f1 = true;
        this.f59137g1 = new RunnableC16577u(this, c16567k);
        this.f59139h1 = new RunnableC16576t(this, c16567k);
        this.f59141i1 = true;
        this.f59143j1 = new RunnableC16558b();
        this.f59145k1 = new ViewOnClickListenerC16559c();
        this.f59147l1 = new C16560d();
        this.f59151n1 = 3;
        this.f59153o1 = false;
        m64379C0();
    }

    /* renamed from: f1 */
    public final void m64408f1() {
        m64401Y0(1);
        m64405c1();
        if (C16637h.m64677b().m64691l()) {
            C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "金山直播推流开始");
            C16637h.m64677b().m64682c().setUrl(this.f59098G.getPushUrl());
            C16637h.m64677b().m64682c().startStream();
        }
        C16637h.m64677b().m64679B(true);
        C16621d3.m64611e(true);
        EventBus.getDefault().post(new C33646i());
    }

    /* renamed from: g1 */
    public final void m64409g1() {
        m64401Y0(0);
        if (C16637h.m64677b().m64691l()) {
            C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "金山直播推流停止");
            C16637h.m64677b().m64682c().stopCameraPreview();
            C16637h.m64677b().m64682c().stopStream();
        }
        C16637h.m64677b().m64679B(false);
        setKeepScreenOn(false);
        C16621d3.m64611e(false);
    }

    /* renamed from: i1 */
    public final void m64412i1(boolean isControlPanelShown) {
        m64414j1(isControlPanelShown, false);
    }

    /* renamed from: n0 */
    public final void m64421n0() {
        this.f59149m1 = null;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        ViewOnClickListenerC16704u1 viewOnClickListenerC16704u1 = new ViewOnClickListenerC16704u1(getContext());
        viewOnClickListenerC16704u1.m64797f(i11 > i12, C16637h.m64677b().m64683d(), C16637h.m64677b().m64681a());
        View viewFindViewById = viewOnClickListenerC16704u1.findViewById(C8207R.id.rlo_makeup);
        viewOnClickListenerC16704u1.setFocusable(true);
        viewOnClickListenerC16704u1.setFocusableInTouchMode(true);
        PopupWindow popupWindow = new PopupWindow((View) viewOnClickListenerC16704u1, -1, -1, true);
        this.f59149m1 = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        viewOnClickListenerC16704u1.m64798g(new C16561e());
        ((LinearLayout) viewOnClickListenerC16704u1.findViewById(C8207R.id.close)).setOnClickListener(new ViewOnClickListenerC16562f());
        this.f59149m1.setOnDismissListener(new C16563g());
        this.f59149m1.setAnimationStyle(C25727R.style.popup_window);
        this.f59149m1.showAtLocation(viewFindViewById, 17, 0, 0);
    }

    /* renamed from: w0 */
    public final JSONObject m64434w0(DanmakuTagModel t11) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("sendUid", t11.getSendUid());
                jSONObject2.put("messageId", t11.getMessageId());
                if (t11.getMessage() == null) {
                    jSONObject2.put("message", "");
                    return jSONObject2;
                }
                String[] strArrSplit = t11.getMessage().toString().split("：");
                if (strArrSplit.length != 2) {
                    return jSONObject2;
                }
                jSONObject2.put("message", strArrSplit[1]);
                return jSONObject2;
            } catch (Exception e11) {
                e = e11;
                jSONObject = jSONObject2;
                e.printStackTrace();
                return jSONObject;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: L */
    public static /* synthetic */ int m64328L(LiveStreamer liveStreamer) {
        int i11 = liveStreamer.f59123a1;
        liveStreamer.f59123a1 = i11 + 1;
        return i11;
    }

    /* renamed from: W */
    public static /* synthetic */ int m64339W(LiveStreamer liveStreamer) {
        int i11 = liveStreamer.f59151n1 - 1;
        liveStreamer.f59151n1 = i11;
        return i11;
    }

    private void getLiveDetail() {
        if (this.f59098G == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135220q(this.f59098G.getStreamName(), this.f59098G.getVdoid()).observe((LifecycleOwner) getContext(), new C16572p());
    }

    private SharedPreferences getSharedPreferences() {
        if (this.f59104M == null) {
            this.f59104M = getContext().getSharedPreferences("sp_name_live", 0);
        }
        return this.f59104M;
    }

    private String getSpKeyCameraStatus() {
        return "sp_key_camera_status_" + this.f59105N;
    }

    private void setWindowStyle(WindowStyle style) {
        if (WindowStyle.NORMAL.equals(style)) {
            m64428q1();
        } else if (WindowStyle.LARGE.equals(style)) {
            EventBus.getDefault().post(new C33641d());
            this.f59108P0.postDelayed(new RunnableC16575s(), 200L);
        }
    }

    /* renamed from: A0 */
    public final void m64377A0() {
        this.f59130d.setVisibility(8);
        this.f59132e.setVisibility(8);
    }

    /* renamed from: B0 */
    public final void m64378B0() {
        this.f59108P0.removeCallbacks(this.f59137g1);
        this.f59108P0.postDelayed(this.f59137g1, 10000L);
    }

    /* renamed from: E0 */
    public final void m64381E0() {
        CameraTouchHelper cameraTouchHelper = new CameraTouchHelper();
        if (C16637h.m64677b().m64691l()) {
            cameraTouchHelper.setCameraCapture(C16637h.m64677b().m64682c().getCameraCapture());
        }
        this.f59124b.setOnTouchListener(cameraTouchHelper);
        cameraTouchHelper.setEnableZoom(true);
        cameraTouchHelper.setEnableTouchFocus(true);
    }

    /* renamed from: F0 */
    public final void m64382F0() {
        this.f59152o.setOnClickListener(this);
        this.f59156r.setOnClickListener(this);
        this.f59157s.setOnClickListener(this);
        this.f59158t.setOnClickListener(this);
        this.f59159u.setOnClickListener(this);
        this.f59160v.setOnClickListener(this);
        this.f59161w.setOnClickListener(this);
        this.f59162x.setOnClickListener(this);
        this.f59142j.setOnClickListener(this);
        this.f59144k.setOnClickListener(this);
        this.f59155q.setOnCheckedChangeListener(new C16567k());
        this.f59095D.setOnTouchListener(new ViewOnTouchListenerC16568l());
        this.f59121a.m64745p(new C16569m());
        this.f59093C.setOnLiveChatHeaderListener(new C16570n());
    }

    /* renamed from: G0 */
    public final void m64383G0() {
        this.f59121a.m64736f();
        this.f59095D.setVisibility(0);
        this.f59146l.setVisibility(8);
        this.f59130d.setVisibility(8);
        this.f59138h.setVisibility(this.f59098G != null ? 8 : 0);
        this.f59140i.setVisibility(8);
        if (this.f59098G == null || this.f59098G.getDirectBroadcast() != 1) {
            this.f59142j.setVisibility(0);
            this.f59144k.setVisibility(0);
        } else {
            this.f59142j.setVisibility(8);
            this.f59144k.setVisibility(8);
        }
        this.f59148m.setVisibility(0);
        this.f59152o.setVisibility(m64388L0() ? 8 : 0);
        this.f59154p.setVisibility(8);
        this.f59155q.setVisibility(8);
        this.f59157s.setVisibility(m64388L0() ? 8 : 0);
        this.f59158t.setVisibility(this.f59126b1 ? 0 : 8);
        this.f59159u.setVisibility(0);
        this.f59150n.setVisibility(8);
        this.f59093C.setVisibility(8);
        this.f59163y.setVisibility(8);
        this.f59091A.setVisibility(8);
        this.f59161w.setVisibility(8);
        this.f59162x.setVisibility(8);
    }

    /* renamed from: K0 */
    public final void m64387K0() {
        this.f59146l.setVisibility(0);
        if (C16637h.m64677b().m64691l()) {
            C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "金山直播推流中断");
            C16637h.m64677b().m64682c().stopCameraPreview();
            C16637h.m64677b().m64682c().stopStream();
        }
    }

    /* renamed from: L0 */
    public boolean m64388L0() {
        return this.f59098G != null && "39".equals(this.f59098G.getSource());
    }

    /* renamed from: M0 */
    public final boolean m64389M0(LiveParams liveParams) {
        return C26117w.m106852d(liveParams.getPuid() + "", this.f59105N);
    }

    /* renamed from: O0 */
    public final void m64391O0() {
        if (this.f59098G == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135217n(this.f59098G.getStreamName(), this.f59098G.getVdoid()).observe((LifecycleOwner) getContext(), new C16557a());
    }

    /* renamed from: Q0 */
    public void m64393Q0() {
        this.f59108P0.removeCallbacksAndMessages(null);
        this.f59115V0.removeCallbacksAndMessages(null);
        C16637h.m64677b().m64680C(this.f59094C0);
        if (C16637h.m64677b().m64694o()) {
            C16637h.m64677b().m64698s();
        }
        this.f59121a.m64742m();
    }

    /* renamed from: T0 */
    public void m64396T0(LiveParams liveParams, String subTitle, boolean isStartFromFloatView) throws LiveException {
        if (liveParams == null) {
            C6518a.m23605j(getContext(), C8207R.string.live_params_empty).m23623s();
        }
        this.f59098G = liveParams;
        this.f59099H = subTitle;
        this.f59100I = isStartFromFloatView;
        if (!isStartFromFloatView) {
            m64407e1();
            return;
        }
        InterfaceC16701t3 interfaceC16701t3 = this.f59128c0;
        if (interfaceC16701t3 != null) {
            interfaceC16701t3.mo63742f(true, false, false, false);
        }
        m64406d1(this.f59098G, this.f59099H);
    }

    /* renamed from: U0 */
    public void m64397U0(final String showInvite, final String source, final String sourceKey) {
        this.f59110R = showInvite;
        this.f59111S = source;
        this.f59112T = sourceKey;
        m64407e1();
    }

    /* renamed from: X0 */
    public final void m64400X0() {
        LiveController liveController = this.f59120Z0;
        if (liveController != null) {
            liveController.m63755s();
        }
    }

    /* renamed from: a1 */
    public final void m64403a1(String pUid, RedPaperParam paperParam) {
        this.f59154p.m82149i(1, null, pUid, 12, paperParam);
    }

    /* renamed from: b1 */
    public final void m64404b1() {
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setAppid("1");
        redPaperParam.setName(this.f59098G.getViewerName());
        redPaperParam.setDiscription(getContext().getString(C8207R.string.live_reward));
        redPaperParam.setStype("8");
        redPaperParam.setSid(this.f59098G.getStreamName());
        redPaperParam.setLiveInfo(this.f59098G);
        m64403a1(String.valueOf(this.f59098G.getPuid()), redPaperParam);
    }

    /* renamed from: d1 */
    public final void m64406d1(LiveParams liveParams, String subTitle) {
        this.f59098G = liveParams;
        this.f59099H = subTitle;
        this.f59109Q = false;
        this.f59125b0 = new C16737x1(getContext(), this.f59098G);
        C16637h.m64677b().m64704y(false);
        ((Activity) getContext()).getWindow().setSoftInputMode(18);
        m64385I0();
        if (this.f59100I) {
            setWindowStyle(WindowStyle.NORMAL);
        } else {
            setWindowStyle(WindowStyle.LARGE);
        }
        m64404b1();
        m64391O0();
        getLiveDetail();
        this.f59108P0.postDelayed(new RunnableC16571o(), 500L);
    }

    /* renamed from: j0 */
    public final void m64413j0() {
        this.f59093C.m63695Q0(LiveChatView.HeaderStatus.STREAM_LARGE_SCREEN_DEFAULT_HEADER_STATUS);
        this.f59093C.m63682E0();
    }

    /* renamed from: j1 */
    public final void m64414j1(boolean isControlPanelShown, boolean isManual) {
        this.f59141i1 = isControlPanelShown;
        WindowStyle windowStyle = WindowStyle.NORMAL;
        WindowStyle windowStyle2 = this.f59101J;
        if (windowStyle == windowStyle2) {
            this.f59121a.m64736f();
            this.f59095D.setVisibility(0);
            this.f59146l.setVisibility(8);
            this.f59130d.setVisibility(8);
            this.f59138h.setVisibility(8);
            this.f59140i.setVisibility(8);
            this.f59142j.setVisibility(8);
            this.f59144k.setVisibility(8);
            this.f59148m.setVisibility(isControlPanelShown ? 0 : 8);
            this.f59152o.setVisibility(0);
            this.f59154p.setVisibility(this.f59129c1 ? 0 : 8);
            if (isControlPanelShown) {
                this.f59154p.m82153m();
            }
            this.f59155q.setVisibility(8);
            this.f59157s.setVisibility(0);
            this.f59158t.setVisibility(this.f59126b1 ? 0 : 8);
            this.f59159u.setVisibility(0);
            this.f59150n.setVisibility(isControlPanelShown ? 0 : 8);
            this.f59093C.setVisibility(8);
            this.f59163y.setVisibility(8);
            this.f59091A.setVisibility(8);
            this.f59161w.setVisibility(8);
            this.f59162x.setVisibility(isControlPanelShown ? 0 : 8);
        } else if (WindowStyle.LARGE == windowStyle2) {
            if (C16637h.m64677b().m64688i()) {
                this.f59121a.m64746q();
            } else {
                this.f59121a.m64736f();
            }
            this.f59095D.setVisibility(0);
            this.f59146l.setVisibility(8);
            this.f59130d.setVisibility(8);
            this.f59138h.setVisibility(8);
            this.f59140i.setVisibility(8);
            this.f59142j.setVisibility(8);
            this.f59144k.setVisibility(8);
            this.f59148m.setVisibility(isControlPanelShown ? 0 : 8);
            this.f59152o.setVisibility(0);
            this.f59154p.setVisibility(this.f59129c1 ? 0 : 8);
            this.f59155q.setVisibility(0);
            this.f59157s.setVisibility(0);
            this.f59158t.setVisibility(this.f59126b1 ? 0 : 8);
            this.f59159u.setVisibility(0);
            this.f59150n.setVisibility(8);
            this.f59162x.setVisibility(8);
            if (isControlPanelShown) {
                this.f59093C.setVisibility(0);
                this.f59093C.getEditText().requestFocus();
                this.f59163y.setVisibility(0);
                this.f59091A.setVisibility(this.f59131d1 ? 0 : 8);
                this.f59161w.setVisibility(0);
            } else if (isManual) {
                this.f59093C.setVisibility(8);
                this.f59163y.setVisibility(8);
                this.f59091A.setVisibility(8);
                this.f59161w.setVisibility(8);
            } else {
                this.f59093C.setVisibility(0);
                this.f59093C.getEditText().requestFocus();
                this.f59163y.setVisibility(0);
                this.f59091A.setVisibility(this.f59131d1 ? 0 : 8);
                this.f59161w.setVisibility(0);
            }
        }
        if (isControlPanelShown) {
            m64437z0();
        }
        if (m64388L0()) {
            this.f59093C.setVisibility(8);
            this.f59155q.setVisibility(8);
            this.f59157s.setVisibility(8);
            this.f59158t.setVisibility(8);
            this.f59152o.setVisibility(8);
            this.f59161w.setVisibility(8);
            this.f59091A.setVisibility(8);
            this.f59163y.setVisibility(8);
        }
    }

    /* renamed from: k0 */
    public final void m64415k0() {
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135207d(this.f59111S, this.f59112T, this.f59138h.getText().toString()).observe((LifecycleOwner) getContext(), new C16566j());
    }

    /* renamed from: k1 */
    public final void m64416k1() {
        this.f59148m.setVisibility(this.f59135f1 ? 0 : 8);
        if (this.f59135f1) {
            m64378B0();
        }
        this.f59135f1 = !this.f59135f1;
    }

    /* renamed from: m0 */
    public final void m64419m0() {
        if (this.f59140i.getVisibility() == 0) {
            return;
        }
        if (C16637h.m64677b().m64693n()) {
            if (this.f59128c0 != null) {
                C16637h.m64677b().m64705z(true);
                this.f59128c0.mo63744h(this.f59098G);
                return;
            }
            return;
        }
        if (WindowStyle.LARGE.equals(this.f59101J)) {
            InterfaceC16701t3 interfaceC16701t3 = this.f59128c0;
            if (interfaceC16701t3 != null) {
                interfaceC16701t3.mo63742f(true, false, false, false);
            }
            setWindowStyle(WindowStyle.NORMAL);
            return;
        }
        if (!C16637h.m64677b().m64690k() || !C16637h.m64677b().m64695p() || !C16637h.m64677b().m64696q() || C16637h.m64677b().m64692m()) {
            C6518a.m23606k(getContext(), "直播推流异常，无法切换到悬浮窗").m23623s();
        } else if (this.f59128c0 != null) {
            this.f59107P = !C33328b.m135101a(getContext());
            this.f59128c0.mo63743g(this.f59098G, this.f59099H);
        }
    }

    /* renamed from: m1 */
    public final void m64420m1() {
        if (this.f59118X0) {
            this.f59093C.m63695Q0(LiveChatView.HeaderStatus.PUSH_LARGE_SCREEN_CHAT_FORBIDDEN);
        } else {
            this.f59093C.m63695Q0(LiveChatView.HeaderStatus.PUSH_LARGE_SCREEN_CHAT_NOT_FORBIDDEN);
        }
    }

    /* renamed from: n1 */
    public final void m64422n1(boolean visibility, boolean loading, boolean showMessage, String message, boolean showOperate, View.OnClickListener listener) {
        if (!visibility) {
            this.f59130d.setVisibility(8);
            return;
        }
        if (loading) {
            this.f59132e.setVisibility(0);
        } else {
            this.f59132e.setVisibility(8);
        }
        if (showMessage) {
            this.f59134f.setText(message);
            this.f59134f.setVisibility(0);
        } else {
            this.f59134f.setVisibility(8);
        }
        if (showOperate) {
            this.f59136g.setOnClickListener(listener);
            this.f59136g.setVisibility(0);
        } else {
            this.f59136g.setVisibility(8);
        }
        this.f59130d.setVisibility(0);
    }

    /* renamed from: o0 */
    public final void m64423o0() {
        if (this.f59140i.getVisibility() == 0) {
            return;
        }
        if (C16637h.m64677b().m64693n()) {
            if (this.f59128c0 != null) {
                C16637h.m64677b().m64705z(true);
                this.f59128c0.mo63744h(this.f59098G);
                return;
            }
            return;
        }
        C16737x1 c16737x1 = this.f59125b0;
        if (c16737x1 != null) {
            c16737x1.m64915c(this, this.f59147l1);
        }
    }

    /* renamed from: o1 */
    public final void m64424o1() {
        if (this.f59098G == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135212i(this.f59098G.getStreamName(), this.f59098G.getVdoid()).observe((LifecycleOwner) getContext(), new C16573q());
    }

    /* renamed from: p1 */
    public final void m64426p1() {
        this.f59101J = WindowStyle.LARGE;
        ViewGroup.LayoutParams layoutParams = this.f59127c.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.f59127c.setLayoutParams(layoutParams);
        this.f59127c.setBackgroundColor(getContext().getResources().getColor(C8207R.color.black));
        this.f59127c.requestLayout();
        ViewGroup.LayoutParams layoutParams2 = this.f59124b.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        this.f59124b.setLayoutParams(layoutParams2);
        this.f59124b.requestLayout();
        if (C16637h.m64677b().m64688i()) {
            this.f59121a.m64746q();
        } else {
            this.f59121a.m64736f();
        }
        this.f59096E.setVisibility(this.f59116W ? 8 : 0);
        m64412i1(true);
        InterfaceC16701t3 interfaceC16701t3 = this.f59128c0;
        if (interfaceC16701t3 != null) {
            interfaceC16701t3.mo63740d(this.f59098G, this.f59101J, this.f59127c.getWidth(), this.f59127c.getHeight());
        }
    }

    /* renamed from: q1 */
    public final void m64428q1() {
        this.f59101J = WindowStyle.NORMAL;
        if (C16637h.m64677b().m64691l()) {
            C16637h.m64677b().m64682c().setRotateDegrees(0);
        }
        ViewGroup.LayoutParams layoutParams = this.f59127c.getLayoutParams();
        int targetWidth = -1;
        layoutParams.width = -1;
        layoutParams.height = this.f59102K;
        this.f59127c.setLayoutParams(layoutParams);
        this.f59127c.setBackgroundColor(getContext().getResources().getColor(C8207R.color.black));
        ViewGroup.LayoutParams layoutParams2 = this.f59124b.getLayoutParams();
        int i11 = this.f59102K;
        if (C16637h.m64677b().m64691l()) {
            targetWidth = (int) (this.f59102K * (C16637h.m64677b().m64682c().getTargetWidth() / C16637h.m64677b().m64682c().getTargetHeight()));
            i11 = this.f59102K;
        }
        layoutParams2.width = targetWidth;
        layoutParams2.height = i11;
        this.f59124b.setLayoutParams(layoutParams2);
        this.f59121a.m64736f();
        this.f59096E.setVisibility(8);
        m64412i1(true);
        this.f59127c.invalidate();
        InterfaceC16701t3 interfaceC16701t3 = this.f59128c0;
        if (interfaceC16701t3 != null) {
            interfaceC16701t3.mo63740d(this.f59098G, this.f59101J, this.f59127c.getWidth(), this.f59102K);
        }
    }

    /* renamed from: r0 */
    public final void m64429r0(AbstractC37394d d11) {
        Intent intent = new Intent(getContext(), (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", "danmaku");
        Object objM153638j = d11.m153638j(1);
        if (objM153638j instanceof DanmakuTagModel) {
            DanmakuTagModel danmakuTagModel = (DanmakuTagModel) objM153638j;
            bundle.putString("sourceIdstr", danmakuTagModel.getMessageId());
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("liveParams", new JSONObject(C41243d.m166798a().m107914E(this.f59098G, LiveParams.class)));
                jSONObject.putOpt("message", m64434w0(danmakuTagModel));
                bundle.putString("sourceContent", jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        intent.putExtra("args", bundle);
        getContext().startActivity(intent);
    }

    /* renamed from: s0 */
    public final void m64430s0() {
        if (this.f59153o1) {
            return;
        }
        this.f59153o1 = true;
        this.f59140i.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f59140i, "scaleX", 1.0f, 0.0f);
        objectAnimatorOfFloat.setRepeatCount(3);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f59140i, "scaleY", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setRepeatCount(3);
        animatorSet.setDuration(1500L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        objectAnimatorOfFloat.addListener(new C16565i());
        animatorSet.start();
    }

    public void setLiveController(LiveController liveController) {
        this.f59120Z0 = liveController;
    }

    public void setOnPushListener(InterfaceC16701t3 onPushListener) {
        this.f59128c0 = onPushListener;
    }

    public void setScreenOrientation(int orientation) {
        this.f59156r.setImageResource(orientation == 0 ? C8207R.drawable.ic_live_toolbar_screen_orientation_portrait : C8207R.drawable.ic_live_toolbar_screen_orientation_landscape);
    }

    /* renamed from: t0 */
    public final void m64431t0() {
        this.f59103L = this.f59103L == 0 ? 1 : 0;
        getSharedPreferences().edit().putInt(getSpKeyCameraStatus(), this.f59103L).commit();
        if (C16637h.m64677b().m64691l()) {
            C16637h.m64677b().m64682c().switchCamera();
        }
    }

    /* renamed from: u0 */
    public final void m64432u0() {
        WindowStyle windowStyle = WindowStyle.NORMAL;
        if (!windowStyle.equals(this.f59101J)) {
            setWindowStyle(windowStyle);
            return;
        }
        if (C16637h.m64677b().m64691l()) {
            C16637h.m64677b().m64682c().setRotateDegrees(0);
        }
        setWindowStyle(WindowStyle.LARGE);
    }

    @Subscribe
    public void updatePraiseCount(C33650m event) {
        this.f59164z.setText("点赞: " + event.m136015a());
    }

    @Subscribe
    public void updateVerifiableStatus(C33647j event) {
        this.f59093C.m63695Q0(event.m136013a() ? LiveChatView.HeaderStatus.CHAT_VERIFIABLE : LiveChatView.HeaderStatus.CHAT_NOT_VERIFIABLE);
    }

    /* renamed from: v0 */
    public final void m64433v0() {
        Attachment attachmentM51838a0 = C13449m.m51838a0(this.f59098G, this.f59099H);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachmentM51838a0);
        C13449m.m51823M(getContext(), sourceData);
    }

    /* renamed from: z0 */
    public final void m64437z0() {
        this.f59108P0.removeCallbacks(this.f59139h1);
        this.f59108P0.postDelayed(this.f59139h1, 10000L);
    }

    private int getCameraStatus() {
        return getSharedPreferences().getInt(getSpKeyCameraStatus(), 1);
    }

    /* renamed from: C0 */
    public final void m64379C0() {
        m64380D0();
        m64399W0();
        m64386J0();
        m64384H0();
        m64381E0();
        m64382F0();
    }

    /* renamed from: D0 */
    public final void m64380D0() {
        this.f59105N = AccountManager.m97946E().m97969F().getPuid();
        this.f59106O = AccountManager.m97946E().m97969F().getName();
    }

    /* renamed from: H0 */
    public final void m64384H0() {
        C16637h.m64677b().m64687h(getContext(), C33967m.m137204k(getContext(), C16669n1.f59436b, C16669n1.f59437c + AccountManager.m97946E().m97969F().getPuid(), 2));
        C16637h.m64677b().m64682c().setDisplayPreview(this.f59124b);
        C16637h.m64677b().m64697r(this.f59094C0);
    }

    /* renamed from: I0 */
    public final void m64385I0() {
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        if (i11 > i12) {
            this.f59102K = (int) ((i12 * 9.0f) / 16.0f);
        } else {
            this.f59102K = (int) ((i11 * 9.0f) / 16.0f);
        }
    }

    /* renamed from: J0 */
    public final void m64386J0() {
        View.inflate(getContext(), C8207R.layout.view_streamer_window, this);
        this.f59127c = findViewById(C8207R.id.streamer_content);
        GLSurfaceView gLSurfaceView = (GLSurfaceView) findViewById(C8207R.id.sv_previewer);
        this.f59124b = gLSurfaceView;
        gLSurfaceView.setZOrderMediaOverlay(true);
        C16679p1 c16679p1M64731k = C16679p1.m64731k((LiveDanmakuView) findViewById(C8207R.id.danmaku_view));
        this.f59121a = c16679p1M64731k;
        c16679p1M64731k.m64737g(5);
        this.f59095D = findViewById(C8207R.id.focus_panel);
        this.f59146l = (ProgressBar) findViewById(C8207R.id.pb_push_loading);
        View viewFindViewById = findViewById(C8207R.id.status_panel);
        this.f59130d = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f59132e = (ProgressBar) findViewById(C8207R.id.pb_loading);
        this.f59134f = (TextView) findViewById(C8207R.id.tv_status);
        this.f59136g = (TextView) findViewById(C8207R.id.btn_status_operate);
        this.f59138h = (EditText) findViewById(C8207R.id.live_title);
        this.f59140i = (TextView) findViewById(C8207R.id.count_down);
        this.f59142j = (Button) findViewById(C8207R.id.start_live);
        this.f59144k = (Button) findViewById(C8207R.id.beauty_preview);
        this.f59148m = (RelativeLayout) findViewById(C8207R.id.top_bar);
        this.f59152o = (ImageButton) findViewById(C8207R.id.ibtn_left);
        this.f59154p = (ViewReward) findViewById(C8207R.id.vr_reward);
        SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.danmu_switch);
        this.f59155q = switchButton;
        switchButton.setChecked(C16637h.m64677b().m64688i());
        this.f59156r = (ImageButton) findViewById(C8207R.id.btnRotateScreen);
        this.f59157s = (ImageButton) findViewById(C8207R.id.ibtn_switch_camera);
        this.f59158t = (ImageButton) findViewById(C8207R.id.ibtn_forward);
        this.f59159u = (ImageButton) findViewById(C8207R.id.ibtn_right);
        this.f59150n = (RelativeLayout) findViewById(C8207R.id.bottom_bar);
        this.f59160v = (TextView) findViewById(C8207R.id.ibtn_zoom);
        LiveChatView liveChatView = (LiveChatView) findViewById(C8207R.id.live_chat_view);
        this.f59093C = liveChatView;
        liveChatView.m63700U().m63606f(C8207R.drawable.live_chat_big_emoj).m63609i(C8207R.drawable.live_big_keyboard);
        this.f59093C.m63695Q0(LiveChatView.HeaderStatus.STREAM_DEFAULT_HEADER_STATUS);
        this.f59093C.m63695Q0(LiveChatView.HeaderStatus.PUSH_LARGE_SCREEN_CHAT_NOT_FORBIDDEN);
        this.f59093C.setVisibility(8);
        this.f59163y = (LinearLayout) findViewById(C8207R.id.llo_streamer_praise_count);
        this.f59164z = (TextView) findViewById(C8207R.id.streamer_praise_count);
        this.f59091A = (LinearLayout) findViewById(C8207R.id.lyt_online_count);
        this.f59092B = (TextView) findViewById(C8207R.id.online_count);
        this.f59161w = (Button) findViewById(C8207R.id.beauty);
        this.f59162x = (Button) findViewById(C8207R.id.beauty_normal);
        LiveReportView liveReportView = (LiveReportView) findViewById(C8207R.id.view_report);
        this.f59096E = liveReportView;
        liveReportView.setVisibility(8);
        this.f59116W = true;
    }

    /* renamed from: N0 */
    public final void m64390N0() {
        m64409g1();
        this.f59108P0.removeCallbacksAndMessages(null);
        this.f59115V0.removeCallbacksAndMessages(null);
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24878u(C8207R.string.live_tip);
        customerDialog.m24883z(C8207R.string.live_deleted);
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.sure, new DialogInterfaceOnClickListenerC16574r());
        customerDialog.show();
    }

    /* renamed from: P0 */
    public boolean m64392P0() {
        m64419m0();
        return true;
    }

    /* renamed from: R0 */
    public void m64394R0() {
        this.f59114V = SystemClock.elapsedRealtime();
        if (this.f59107P) {
            C16637h.m64677b().m64702w(true);
            if (C16637h.m64677b().m64691l()) {
                C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "金山直播推流暂停");
                C16637h.m64677b().m64682c().onPause();
                C16637h.m64677b().m64682c().stopCameraPreview();
            }
        }
        this.f59115V0.removeCallbacksAndMessages(null);
        this.f59121a.m64741l();
    }

    /* renamed from: S0 */
    public void m64395S0() {
        this.f59113U = SystemClock.elapsedRealtime();
        if (this.f59114V != 0) {
            C16637h.m64677b().m64703x(C16637h.m64677b().m64684e() + (this.f59113U - this.f59114V));
        }
        m64405c1();
        if (C16637h.m64677b().m64691l()) {
            C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "金山直播推流恢复");
            C16637h.m64677b().m64682c().onResume();
        }
        C16637h.m64677b().m64702w(false);
        if (!C16637h.m64677b().m64693n()) {
            m64391O0();
        }
        this.f59121a.m64743n();
    }

    /* renamed from: V0 */
    public final void m64398V0() {
        if (C16637h.m64677b().m64690k()) {
            if (!C16637h.m64677b().m64695p()) {
                m64408f1();
                InterfaceC16701t3 interfaceC16701t3 = this.f59128c0;
                if (interfaceC16701t3 != null) {
                    interfaceC16701t3.mo63741e(this.f59098G);
                    return;
                }
                return;
            }
            return;
        }
        m64405c1();
    }

    /* renamed from: W0 */
    public final void m64399W0() {
        EventBus.getDefault().register(this);
    }

    /* renamed from: Y0 */
    public final void m64401Y0(int opt) {
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (classCastScreenManagerM101093h.m101129m() == 1) {
            if (opt == 1) {
                classCastScreenManagerM101093h.m101106K(this.f59098G.getPullUrl().getOriginalPullUrl(), 7);
            } else {
                classCastScreenManagerM101093h.m101140x(7);
            }
        }
    }

    /* renamed from: Z0 */
    public void m64402Z0() {
        if (C16637h.m64677b().m64691l()) {
            C16637h.m64677b().m64682c().setRotateDegrees(0);
        }
        if (C16637h.m64677b().m64693n()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f59138h.getLayoutParams();
            marginLayoutParams.setMargins(0, (int) C6514d.m23592a(getContext(), 120.0f), 0, 0);
            this.f59138h.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f59142j.getLayoutParams();
            marginLayoutParams2.bottomMargin = (int) C6514d.m23592a(getContext(), 120.0f);
            this.f59142j.setLayoutParams(marginLayoutParams2);
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f59144k.getLayoutParams();
            marginLayoutParams3.bottomMargin = (int) C6514d.m23592a(getContext(), 120.0f);
            this.f59144k.setLayoutParams(marginLayoutParams3);
        }
    }

    /* renamed from: c1 */
    public final void m64405c1() {
        this.f59103L = getCameraStatus();
        if (C16637h.m64677b().m64691l()) {
            C16637h.m64677b().m64682c().startCameraPreview(this.f59103L);
        }
    }

    @Subscribe
    public void closeLive(C33640c event) {
        m64410h1();
    }

    /* renamed from: e1 */
    public final void m64407e1() {
        C16637h.m64677b().m64704y(true);
        ((Activity) getContext()).getWindow().setSoftInputMode(34);
        m64383G0();
        m64416k1();
        if (this.f59098G != null && this.f59098G.getDirectBroadcast() == 1) {
            m64430s0();
        }
    }

    public String getDanmakuTimeBySecond() {
        if (C16637h.m64677b().m64689j()) {
            return C16636g3.m64675c((SystemClock.elapsedRealtime() - C16637h.m64677b().m64685f()) - C16637h.m64677b().m64684e());
        }
        return "0";
    }

    /* renamed from: h1 */
    public final void m64410h1() {
        if (C16637h.m64677b().m64690k() && C16637h.m64677b().m64695p() && C16637h.m64677b().m64696q() && !C16637h.m64677b().m64692m() && this.f59128c0 != null) {
            this.f59107P = !C33328b.m135101a(getContext());
            this.f59128c0.mo63743g(this.f59098G, this.f59099H);
        }
    }

    /* renamed from: i0 */
    public void m64411i0() {
        m64423o0();
    }

    /* renamed from: l0 */
    public final void m64417l0() {
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(getContext(), null, this.f59105N);
        }
    }

    /* renamed from: l1 */
    public final void m64418l1() {
        EventBus.getDefault().unregister(this);
    }

    @Subscribe
    public void onAddDanmakuEvent(C33638a event) {
        CharSequence charSequenceM136005b = event.m136005b();
        String strM136007d = event.m136007d();
        String strM136006c = event.m136006c();
        if (this.f59119Y0) {
            AbstractC37394d abstractC37394dM64733c = this.f59121a.m64733c(charSequenceM136005b);
            DanmakuTagModel danmakuTagModel = new DanmakuTagModel();
            danmakuTagModel.setMessage(charSequenceM136005b);
            danmakuTagModel.setMessageId(strM136006c);
            danmakuTagModel.setSendUid(strM136007d);
            abstractC37394dM64733c.m153623E(1, danmakuTagModel);
            this.f59121a.m64732b(abstractC37394dM64733c);
            this.f59119Y0 = false;
            return;
        }
        if (isShown() && WindowStyle.LARGE.equals(this.f59101J)) {
            AbstractC37394d abstractC37394dM64733c2 = this.f59121a.m64733c(event.m136005b());
            DanmakuTagModel danmakuTagModel2 = new DanmakuTagModel();
            danmakuTagModel2.setMessage(charSequenceM136005b);
            danmakuTagModel2.setMessageId(strM136006c);
            danmakuTagModel2.setSendUid(strM136007d);
            abstractC37394dM64733c2.m153623E(1, danmakuTagModel2);
            this.f59121a.m64732b(abstractC37394dM64733c2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (System.currentTimeMillis() - this.f59097F <= 300) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        this.f59097F = System.currentTimeMillis();
        int id2 = v11.getId();
        if (id2 == C8207R.id.ibtn_left) {
            m64419m0();
        } else if (id2 == C8207R.id.btnRotateScreen) {
            m64400X0();
        } else if (id2 == C8207R.id.ibtn_switch_camera) {
            m64431t0();
        } else if (id2 == C8207R.id.ibtn_forward) {
            m64427q0();
        } else if (id2 == C8207R.id.ibtn_right || id2 == C8207R.id.btn_status_operate) {
            m64423o0();
        } else if (id2 == C8207R.id.ibtn_zoom) {
            m64432u0();
        } else if (id2 != C8207R.id.beauty && id2 != C8207R.id.beauty_normal && id2 != C8207R.id.beauty_preview) {
            if (id2 != C8207R.id.iv_anchor && id2 != C8207R.id.tv_anchor) {
                if (id2 == C8207R.id.start_live) {
                    m64430s0();
                }
            } else {
                m64417l0();
            }
        } else {
            m64421n0();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m64418l1();
        super.onDetachedFromWindow();
    }

    /* renamed from: p0 */
    public final void m64425p0() {
        if (C16637h.m64677b().m64693n()) {
            m64416k1();
            return;
        }
        m64414j1(!this.f59141i1, true);
        EventBus.getDefault().post(new C33641d());
        if (WindowStyle.LARGE.equals(this.f59101J)) {
            m64413j0();
        }
    }

    /* renamed from: q0 */
    public final void m64427q0() {
        if (!AccountManager.m97946E().m98012c0()) {
            if (C33328b.m135101a(getContext())) {
                m64433v0();
                m64410h1();
            } else if (!C16651j3.m64712f(getContext())) {
                m64433v0();
            } else {
                new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.e3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        LiveStreamer liveStreamer = this.f59348a;
                        liveStreamer.getContext().startActivity(C33328b.m135102b(liveStreamer.getContext()));
                    }
                }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.f3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        C16651j3.m64720n(this.f59352a.getContext(), false);
                    }
                }).setCancelable(false).show();
            }
        }
    }

    public void setLandScape(boolean isReverseLandScape) {
        int i11;
        if (C16637h.m64677b().m64691l()) {
            KSYStreamer kSYStreamerM64682c = C16637h.m64677b().m64682c();
            if (isReverseLandScape) {
                i11 = 270;
            } else {
                i11 = 90;
            }
            kSYStreamerM64682c.setRotateDegrees(i11);
        }
        if (C16637h.m64677b().m64693n()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f59138h.getLayoutParams();
            marginLayoutParams.topMargin = (int) C6514d.m23592a(getContext(), 60.0f);
            this.f59138h.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f59142j.getLayoutParams();
            marginLayoutParams2.bottomMargin = (int) C6514d.m23592a(getContext(), 70.0f);
            this.f59142j.setLayoutParams(marginLayoutParams2);
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f59144k.getLayoutParams();
            marginLayoutParams3.bottomMargin = (int) C6514d.m23592a(getContext(), 70.0f);
            this.f59144k.setLayoutParams(marginLayoutParams3);
            return;
        }
        if (this.f59101J == WindowStyle.NORMAL) {
            this.f59108P0.postDelayed(new RunnableC16564h(), 200L);
        }
    }

    @Subscribe
    public void updateChatForbidden(C33644g event) {
        this.f59118X0 = event.m136010a();
        m64420m1();
    }

    /* renamed from: x0 */
    public final void m64435x0(String liveId, int status) {
        LiveStreamer liveStreamer;
        if (!C26119y.m106919e0(getContext()) && this.f59098G != null && C26117w.m106852d(liveId, this.f59098G.getStreamName())) {
            if (status != 3856) {
                if (m64389M0(this.f59098G)) {
                    if (status == 4) {
                        m64387K0();
                        liveStreamer = this;
                        liveStreamer.m64422n1(true, false, true, getResources().getString(C8207R.string.live_finish), true, this.f59145k1);
                    } else {
                        liveStreamer = this;
                        if (!C16637h.m64677b().m64695p() && status != 1) {
                            liveStreamer.f59109Q = true;
                            m64398V0();
                        }
                    }
                }
            } else {
                liveStreamer = this;
            }
            if (status != 4) {
                liveStreamer.f59115V0.removeCallbacksAndMessages(null);
                liveStreamer.f59115V0.postDelayed(liveStreamer.f59143j1, 5000L);
            }
        }
    }

    /* renamed from: y0 */
    public final void m64436y0() {
        if (getContext() instanceof Activity) {
            if ((((Activity) getContext()).getRequestedOrientation() == 0 || ((Activity) getContext()).getRequestedOrientation() == 8) && this.f59101J == WindowStyle.LARGE) {
                this.f59163y.setVisibility(8);
                this.f59091A.setVisibility(8);
                this.f59161w.setVisibility(8);
                this.f59162x.setVisibility(8);
            }
        }
    }

    public LiveStreamer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f59100I = false;
        this.f59102K = 640;
        this.f59103L = 1;
        this.f59107P = true;
        this.f59116W = false;
        C16567k c16567k = null;
        this.f59094C0 = new C16578v(this, c16567k);
        this.f59108P0 = new Handler();
        this.f59115V0 = new Handler();
        this.f59117W0 = new Handler();
        this.f59118X0 = false;
        this.f59119Y0 = false;
        this.f59123a1 = 0;
        this.f59131d1 = false;
        this.f59133e1 = new RunnableC16579w(this, c16567k);
        this.f59135f1 = true;
        this.f59137g1 = new RunnableC16577u(this, c16567k);
        this.f59139h1 = new RunnableC16576t(this, c16567k);
        this.f59141i1 = true;
        this.f59143j1 = new RunnableC16558b();
        this.f59145k1 = new ViewOnClickListenerC16559c();
        this.f59147l1 = new C16560d();
        this.f59151n1 = 3;
        this.f59153o1 = false;
        m64379C0();
    }

    public LiveStreamer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f59100I = false;
        this.f59102K = 640;
        this.f59103L = 1;
        this.f59107P = true;
        this.f59116W = false;
        C16567k c16567k = null;
        this.f59094C0 = new C16578v(this, c16567k);
        this.f59108P0 = new Handler();
        this.f59115V0 = new Handler();
        this.f59117W0 = new Handler();
        this.f59118X0 = false;
        this.f59119Y0 = false;
        this.f59123a1 = 0;
        this.f59131d1 = false;
        this.f59133e1 = new RunnableC16579w(this, c16567k);
        this.f59135f1 = true;
        this.f59137g1 = new RunnableC16577u(this, c16567k);
        this.f59139h1 = new RunnableC16576t(this, c16567k);
        this.f59141i1 = true;
        this.f59143j1 = new RunnableC16558b();
        this.f59145k1 = new ViewOnClickListenerC16559c();
        this.f59147l1 = new C16560d();
        this.f59151n1 = 3;
        this.f59153o1 = false;
        m64379C0();
    }
}
