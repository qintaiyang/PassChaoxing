package com.chaoxing.mobile.live;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.manager.C7693j;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.LiveChatBaseHeader;
import com.chaoxing.mobile.live.LiveChatView;
import com.chaoxing.mobile.live.LiveReportView;
import com.chaoxing.mobile.live.LiveStatusView;
import com.chaoxing.mobile.live.voicelive.DanmakuTagModel;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.redpaper.RedPaperListActivity;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.videoplayer.C24946R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.Gson;
import com.ksyun.media.player.IMediaPlayer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import de.C32518b;
import de.C32535s;
import ga.C33328b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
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
import p629hj.C33640c;
import p629hj.C33641d;
import p629hj.C33642e;
import p629hj.C33644g;
import p629hj.C33647j;
import p629hj.C33648k;
import p629hj.C33649l;
import p629hj.C33650m;
import p770mj.C37762k;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LivePlayer extends RelativeLayout implements C18599q.m {

    /* renamed from: T */
    public static final int f58785T = 3856;

    /* renamed from: A */
    public int f58786A;

    /* renamed from: B */
    public AudioManager f58787B;

    /* renamed from: C */
    public boolean f58788C;

    /* renamed from: D */
    public LiveController f58789D;

    /* renamed from: E */
    public String f58790E;

    /* renamed from: F */
    public String f58791F;

    /* renamed from: G */
    public boolean f58792G;

    /* renamed from: H */
    public boolean f58793H;

    /* renamed from: I */
    public boolean f58794I;

    /* renamed from: J */
    public int f58795J;

    /* renamed from: K */
    public final Runnable f58796K;

    /* renamed from: L */
    public final Runnable f58797L;

    /* renamed from: M */
    public final TextureView.SurfaceTextureListener f58798M;

    /* renamed from: N */
    public boolean f58799N;

    /* renamed from: O */
    public final Runnable f58800O;

    /* renamed from: P */
    public final Runnable f58801P;

    /* renamed from: Q */
    public C16732w1 f58802Q;

    /* renamed from: R */
    public boolean f58803R;

    /* renamed from: S */
    public boolean f58804S;

    /* renamed from: a */
    public View f58805a;

    /* renamed from: b */
    public TextureView f58806b;

    /* renamed from: c */
    public SurfaceTexture f58807c;

    /* renamed from: d */
    public Surface f58808d;

    /* renamed from: e */
    public LiveStatusView f58809e;

    /* renamed from: f */
    public KeyboardLayout f58810f;

    /* renamed from: g */
    public LivePlayerOperationLayout f58811g;

    /* renamed from: h */
    public LiveReportView f58812h;

    /* renamed from: i */
    public LiveBrightnessView f58813i;

    /* renamed from: j */
    public LiveVolumeView f58814j;

    /* renamed from: k */
    public LiveCover f58815k;

    /* renamed from: l */
    public volatile LiveParams f58816l;

    /* renamed from: m */
    public String f58817m;

    /* renamed from: n */
    public WindowStyle f58818n;

    /* renamed from: o */
    public boolean f58819o;

    /* renamed from: p */
    public int f58820p;

    /* renamed from: q */
    public int f58821q;

    /* renamed from: r */
    public int f58822r;

    /* renamed from: s */
    public boolean f58823s;

    /* renamed from: t */
    public C18599q f58824t;

    /* renamed from: u */
    public InterfaceC16696s3 f58825u;

    /* renamed from: v */
    public final InterfaceC16627f f58826v;

    /* renamed from: w */
    public final Handler f58827w;

    /* renamed from: x */
    public final Handler f58828x;

    /* renamed from: y */
    public final Handler f58829y;

    /* renamed from: z */
    public boolean f58830z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$a */
    public class C16477a implements Observer<C32518b<String>> {
        public C16477a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$b */
    public class C16478b implements Observer<C32518b<String>> {
        public C16478b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) throws IllegalStateException {
            if (stringApiResponse == null) {
                return;
            }
            if (!stringApiResponse.m132376g()) {
                if (stringApiResponse.m132373d()) {
                    LivePlayer livePlayer = LivePlayer.this;
                    livePlayer.m63922w0(livePlayer.f58816l.getStreamName(), 3856);
                    return;
                }
                return;
            }
            try {
                String strOptString = new JSONObject(stringApiResponse.f125855c).optString("livestatus");
                if (C26117w.m106865q(strOptString)) {
                    LivePlayer livePlayer2 = LivePlayer.this;
                    livePlayer2.m63922w0(livePlayer2.f58816l.getStreamName(), 3856);
                } else {
                    LivePlayer livePlayer3 = LivePlayer.this;
                    livePlayer3.m63922w0(livePlayer3.f58816l.getStreamName(), Integer.parseInt(strOptString));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$c */
    public class RunnableC16479c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16479c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LivePlayer.this.m63878G0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$d */
    public class RunnableC16480d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16480d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LivePlayer.this.m63890S0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$e */
    public class C16481e implements Observer<C32518b<String>> {
        public C16481e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse == null) {
                return;
            }
            if (stringApiResponse.m132376g()) {
                C16622e.m64612a().m64633t(false);
                LivePlayer.this.f58828x.removeCallbacksAndMessages(null);
                LivePlayer.this.f58828x.postDelayed(LivePlayer.this.f58797L, 30000L);
            } else if (stringApiResponse.m132373d()) {
                LivePlayer.this.f58828x.removeCallbacksAndMessages(null);
                LivePlayer.this.f58828x.postDelayed(LivePlayer.this.f58797L, 30000L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$f */
    public class ViewOnClickListenerC16482f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f58834a;

        public ViewOnClickListenerC16482f(final String val$puid) {
            this.f58834a = val$puid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LivePlayer.this.m63884M0(this.f58834a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$g */
    public class ViewOnClickListenerC16483g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f58836a;

        public ViewOnClickListenerC16483g(final String val$puid) {
            this.f58836a = val$puid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LivePlayer.this.m63884M0(this.f58836a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$h */
    public class TextureViewSurfaceTextureListenerC16484h implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC16484h() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
            LivePlayer.this.f58807c = surfaceTexture;
            if (LivePlayer.this.f58808d == null) {
                LivePlayer.this.f58808d = new Surface(LivePlayer.this.f58807c);
                if (C16622e.m64612a().m64623j()) {
                    C16622e.m64612a().m64615b().setSurface(LivePlayer.this.f58808d);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().setSurface(null);
            }
            if (LivePlayer.this.f58808d != null) {
                LivePlayer.this.f58808d.release();
                LivePlayer.this.f58808d = null;
            }
            LivePlayer.this.f58807c = null;
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            if (C16622e.m64612a().m64623j() && C16622e.m64612a().m64615b().isPlaying()) {
                C16622e.m64612a().m64615b().setVideoScalingMode(1);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$i */
    public class RunnableC16485i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16485i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LivePlayer.this.m63908j1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$j */
    public class RunnableC16486j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16486j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LivePlayer.this.m63901d1(false, true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$k */
    public class ViewOnClickListenerC16487k implements View.OnClickListener {
        public ViewOnClickListenerC16487k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            EventBus.getDefault().post(new C33641d());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$l */
    public class C16488l extends C16691r3 {

        /* renamed from: a */
        public float f58840a = 0.0f;

        /* renamed from: b */
        public float f58841b = 0.0f;

        /* renamed from: c */
        public float f58842c = 0.0f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.live.LivePlayer$l$a */
        public class a implements Animation.AnimationListener {
            public a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                LivePlayer.this.f58813i.setVisibility(8);
                LivePlayer.this.f58814j.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        public C16488l() {
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: C */
        public void mo63931C() {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            super.mo63931C();
            LivePlayer.this.m63913n0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: D */
        public void mo63932D() {
            LivePlayer.this.f58789D.m63756t();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: c */
        public void mo63937c() {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            super.mo63937c();
            LivePlayer.this.m63917r0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: A */
        public void mo63929A(float percent) throws Resources.NotFoundException {
            int i11;
            super.mo63929A(percent);
            float f11 = this.f58841b;
            float f12 = this.f58842c;
            float f13 = f11 + (percent * f12 * 1.7f);
            this.f58841b = f13;
            if (f13 > f12) {
                this.f58841b = f12;
            }
            if (this.f58841b < 0.0f) {
                this.f58841b = 0.0f;
            }
            LivePlayer.this.f58787B.setStreamVolume(3, (int) this.f58841b, 0);
            LivePlayer.this.f58814j.setVolume((int) ((this.f58841b / this.f58842c) * 100.0f));
            LiveVolumeView liveVolumeView = LivePlayer.this.f58814j;
            if (this.f58841b <= 0.0f) {
                i11 = C24946R.drawable.video_volume_icon_mute;
            } else {
                i11 = C24946R.drawable.video_volume_icon;
            }
            liveVolumeView.setVolumeImage(i11);
            if (LivePlayer.this.f58814j.getVisibility() != 0) {
                LivePlayer.this.f58814j.setVisibility(0);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(LivePlayer.this.getContext(), R.anim.fade_in);
                animationLoadAnimation.setDuration(300L);
                LivePlayer.this.f58814j.startAnimation(animationLoadAnimation);
            }
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: B */
        public void mo63930B(float percent) throws Resources.NotFoundException {
            super.mo63930B(percent);
            float f11 = ((Activity) LivePlayer.this.getContext()).getWindow().getAttributes().screenBrightness;
            if (f11 <= 0.0f) {
                f11 = 0.5f;
            } else if (f11 < 0.01f) {
                f11 = 0.01f;
            }
            WindowManager.LayoutParams attributes = ((Activity) LivePlayer.this.getContext()).getWindow().getAttributes();
            float f12 = f11 + percent;
            attributes.screenBrightness = f12;
            if (f12 > 1.0f) {
                attributes.screenBrightness = 1.0f;
            } else if (f12 < 0.01f) {
                attributes.screenBrightness = 0.01f;
            }
            LivePlayer.this.f58813i.setBrightness((int) (attributes.screenBrightness * 100.0f));
            if (LivePlayer.this.f58813i.getVisibility() != 0) {
                LivePlayer.this.f58813i.setVisibility(0);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(LivePlayer.this.getContext(), R.anim.fade_in);
                animationLoadAnimation.setDuration(300L);
                LivePlayer.this.f58813i.startAnimation(animationLoadAnimation);
            }
            ((Activity) LivePlayer.this.getContext()).getWindow().setAttributes(attributes);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: E */
        public void mo63933E() {
            super.mo63933E();
            float streamVolume = LivePlayer.this.f58787B.getStreamVolume(3);
            this.f58840a = streamVolume;
            this.f58841b = streamVolume;
            this.f58842c = LivePlayer.this.f58787B.getStreamMaxVolume(3);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: F */
        public void mo63934F() {
            super.mo63934F();
            LivePlayer.this.m63912m0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: G */
        public void mo63935G() {
            super.mo63935G();
            LivePlayer.this.m63914o0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: I */
        public void mo63936I() {
            super.mo63936I();
            LivePlayer.this.m63916q0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        public void onBack() throws IllegalStateException {
            super.onBack();
            LivePlayer.this.m63909k0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: w */
        public void mo63938w() {
            super.mo63938w();
            LivePlayer.this.m63918s0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: y */
        public void mo63939y() throws Resources.NotFoundException {
            super.mo63939y();
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(LivePlayer.this.getContext(), R.anim.fade_out);
            animationLoadAnimation.setDuration(300L);
            animationLoadAnimation.setAnimationListener(new a());
            if (LivePlayer.this.f58813i.getVisibility() == 0) {
                LivePlayer.this.f58813i.startAnimation(animationLoadAnimation);
            }
            if (LivePlayer.this.f58814j.getVisibility() == 0) {
                LivePlayer.this.f58814j.startAnimation(animationLoadAnimation);
            }
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: z */
        public void mo63940z() {
            super.mo63940z();
            LivePlayer livePlayer = LivePlayer.this;
            livePlayer.m63900c1(livePlayer.f58823s);
            EventBus.getDefault().post(new C33641d());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$m */
    public class RunnableC16489m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16489m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C16622e.m64612a().m64625l() && !C16622e.m64612a().m64624k()) {
                try {
                    if (C16622e.m64612a().m64623j()) {
                        C16622e.m64612a().m64615b().softReset();
                        C16622e.m64612a().m64631r(C16622e.m64612a().m64615b().getDataSource());
                        C16622e.m64612a().m64615b().prepareAsync();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } else {
                LivePlayer.this.f58809e.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$n */
    public class C16490n extends C16681p3 {
        public C16490n() {
        }

        @Override // com.chaoxing.mobile.live.C16681p3, com.chaoxing.mobile.live.InterfaceC16676o3
        /* renamed from: X */
        public void mo63941X(boolean isChecked) {
            super.mo63941X(isChecked);
            C16622e.m64612a().m64630q(isChecked);
            if (isChecked) {
                LivePlayer.this.f58811g.getDanmakuProxy().m64746q();
            } else {
                LivePlayer.this.f58811g.getDanmakuProxy().m64736f();
            }
        }

        @Override // com.chaoxing.mobile.live.C16681p3, com.chaoxing.mobile.live.InterfaceC16676o3
        /* renamed from: a */
        public void mo63942a() {
            super.mo63942a();
            if (LivePlayer.this.f58802Q != null) {
                LivePlayer.this.f58802Q.m64911e();
            }
            LivePlayer livePlayer = LivePlayer.this;
            livePlayer.m63915p0(true, livePlayer.f58816l.getLiveId());
        }

        @Override // com.chaoxing.mobile.live.C16681p3, com.chaoxing.mobile.live.InterfaceC16676o3
        public void onClose() {
            super.onClose();
            if (LivePlayer.this.f58802Q != null) {
                LivePlayer.this.f58802Q.m64911e();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$p */
    public class C16492p implements LiveStatusView.InterfaceC16556b {
        public C16492p() {
        }

        @Override // com.chaoxing.mobile.live.LiveStatusView.InterfaceC16556b
        public void onFinish() throws IllegalStateException {
            LivePlayer.this.m63911l0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$q */
    public class C16493q extends LiveChatBaseHeader.C16446b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.live.LivePlayer$q$a */
        public class a implements Observer<C32518b<String>> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<String> stringApiResponse) {
                if (stringApiResponse == null || !stringApiResponse.m132376g()) {
                    return;
                }
                try {
                    String strOptString = new JSONObject(stringApiResponse.f125855c).optString("liveId");
                    LivePlayer.this.m63896Y0("live" + strOptString);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }

        public C16493q() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: a */
        public void mo63577a() {
            super.mo63577a();
            if (AccountManager.m97946E().m98012c0() || LivePlayer.this.f58816l == null) {
                return;
            }
            if (C26117w.m106867s(LivePlayer.this.f58816l.getLiveId())) {
                ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135220q(LivePlayer.this.f58816l.getStreamName(), LivePlayer.this.f58816l.getVdoid()).observe((LifecycleOwner) LivePlayer.this.getContext(), new a());
                return;
            }
            LivePlayer.this.m63896Y0("live" + LivePlayer.this.f58816l.getLiveId());
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: b */
        public void mo63563b() {
            super.mo63563b();
            LivePlayer.this.f58811g.m64012f().m63700U().m63617q();
            EventBus.getDefault().post(new C33649l());
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: d */
        public void mo63565d() {
            super.mo63565d();
            LivePlayer.this.f58788C = false;
            LivePlayer.this.f58811g.m64012f().m63697R0(LiveChatView.PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_KEYBOARD_HEADER_STATUS, LivePlayer.this.f58792G);
            LivePlayer.this.f58811g.m64012f().m63699T();
            LivePlayer.this.f58811g.m64012f().setBackgroundColor(LivePlayer.this.getResources().getColor(C8207R.color.bg_note_linker));
            LivePlayer.this.f58811g.m64012f().m63700U().m63606f(C8207R.drawable.live_chat_emoj).m63609i(C8207R.drawable.live_keyboard);
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: e */
        public void mo63566e(CharSequence msg) {
            String string;
            super.mo63566e(msg);
            if (WindowStyle.LARGE.equals(LivePlayer.this.f58818n)) {
                LivePlayer.this.f58804S = true;
                if (msg == null) {
                    string = "";
                } else {
                    string = msg.toString();
                }
                if (!C16605b.m64568e(string)) {
                    LivePlayer.this.f58811g.m64012f().getEditText().setText("");
                    LivePlayer.this.f58788C = false;
                    LivePlayer.this.f58811g.m64012f().m63682E0();
                    LivePlayer.this.f58811g.m64012f().m63697R0(LiveChatView.PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_DEFAULT_HEADER_STATUS, LivePlayer.this.f58792G);
                    LivePlayer.this.f58811g.m64012f().setBackground(LivePlayer.this.getResources().getDrawable(C8207R.drawable.live_bg_bottom_bar));
                    LivePlayer.this.f58811g.m64012f().m63700U().m63606f(C8207R.drawable.live_chat_big_emoj).m63609i(C8207R.drawable.live_big_keyboard);
                }
                EventBus.getDefault().post(new C33648k(msg));
            }
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: f */
        public void mo63567f() {
            super.mo63567f();
            LivePlayer.this.f58788C = true;
            LivePlayer.this.f58811g.m64012f().m63697R0(LiveChatView.PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_EMOJI_HEADER_STATUS, LivePlayer.this.f58792G);
            LivePlayer.this.f58811g.m64012f().m63698S();
            LivePlayer.this.f58811g.m64012f().setBackgroundColor(LivePlayer.this.getResources().getColor(C8207R.color.bg_note_linker));
            LivePlayer.this.f58811g.m64012f().m63700U().m63606f(C8207R.drawable.live_chat_emoj).m63609i(C8207R.drawable.live_keyboard);
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: g */
        public void mo63568g(CharSequence cs2) {
            super.mo63568g(cs2);
            LivePlayer.this.f58811g.m64012f().m63697R0(LiveChatView.PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_EDIT_HEADER_STATUS, LivePlayer.this.f58792G);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$r */
    public class C16494r implements C8162a.d {
        public C16494r() {
        }

        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean isVisible, int i11) {
            if (!isVisible && !LivePlayer.this.f58788C) {
                LivePlayer.this.f58811g.m64012f().setBackground(LivePlayer.this.getResources().getDrawable(C8207R.drawable.live_bg_bottom_bar));
                LivePlayer.this.f58811g.m64012f().m63700U().m63606f(C8207R.drawable.live_chat_big_emoj).m63609i(C8207R.drawable.live_big_keyboard);
                LivePlayer.this.f58811g.m64012f().m63697R0(LiveChatView.PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_DEFAULT_HEADER_STATUS, LivePlayer.this.f58792G);
                LivePlayer.this.f58811g.m64012f().m63682E0();
            }
            if (LivePlayer.this.f58818n == WindowStyle.LARGE) {
                int i12 = 8;
                LivePlayerOperationLayout livePlayerOperationLayoutM64009D = LivePlayer.this.f58811g.m64009D((isVisible || LivePlayer.this.f58788C) ? 8 : 0);
                if (!isVisible && !LivePlayer.this.f58788C) {
                    i12 = 0;
                }
                livePlayerOperationLayoutM64009D.m64011F(i12);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$s */
    public class C16495s implements InterfaceC37709f.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.live.LivePlayer$s$a */
        public class a implements LiveReportView.InterfaceC16549c {

            /* renamed from: a */
            public final /* synthetic */ AbstractC37394d f58852a;

            public a(final AbstractC37394d val$danmaku) {
                this.f58852a = val$danmaku;
            }

            @Override // com.chaoxing.mobile.live.LiveReportView.InterfaceC16549c
            /* renamed from: a */
            public void mo63947a() {
                LivePlayer.this.f58830z = true;
                LivePlayer.this.m63915p0(false, this.f58852a);
                LivePlayer.this.f58812h.setVisibility(8);
            }
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: c */
        public boolean mo63946c(InterfaceC37403m danmakus) {
            return false;
        }

        public C16495s() {
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: a */
        public boolean mo63944a(InterfaceC37709f view) {
            LivePlayer.this.f58812h.setVisibility(8);
            EventBus.getDefault().post(new C33641d());
            return false;
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: b */
        public boolean mo63945b(InterfaceC37403m danmakus) {
            AbstractC37394d abstractC37394dLast;
            if (LivePlayer.this.f58818n == WindowStyle.LARGE && (abstractC37394dLast = danmakus.last()) != null) {
                Object objM153638j = abstractC37394dLast.m153638j(1);
                if (!(objM153638j instanceof DanmakuTagModel) || AccountManager.m97946E().m97969F().getUid().equals(String.valueOf(((DanmakuTagModel) objM153638j).getSendUid()))) {
                    return true;
                }
                LivePlayer.this.f58812h.setContent(abstractC37394dLast.f137998c.toString());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(14);
                layoutParams.setMargins(0, (int) (((int) abstractC37394dLast.mo153641m()) + C6514d.m23592a(LivePlayer.this.getContext(), 50.0f)), 0, 0);
                LivePlayer.this.f58812h.setLayoutParams(layoutParams);
                LivePlayer.this.f58812h.setVisibility(0);
                ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setDuration(500L);
                LivePlayer.this.f58812h.setAnimation(scaleAnimation);
                LivePlayer.this.f58812h.startAnimation(scaleAnimation);
                LivePlayer.this.f58830z = false;
                LivePlayer.this.f58812h.setOnReportListener(new a(abstractC37394dLast));
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$t */
    public class C16496t implements Observer<C32518b<String>> {
        public C16496t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) throws IllegalStateException {
            if (stringApiResponse != null && stringApiResponse.m132376g()) {
                try {
                    LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(new JSONObject(stringApiResponse.f125855c).getString("data")).optString("description"), LiveParams.class);
                    LivePlayer.this.f58790E = liveParams.getCoverImgUrl();
                    LivePlayer.this.f58791F = liveParams.getYgDate();
                    LivePlayer.this.f58792G = liveParams.getReward() == 1;
                    LivePlayer.this.f58793H = liveParams.getForward() == 1;
                    LivePlayer.this.f58794I = liveParams.getShowUserCountInLivingRoom() == 1;
                    if (LivePlayer.this.f58792G || LivePlayer.this.f58793H) {
                        LivePlayer.this.m63900c1(true);
                    }
                    LivePlayer.this.f58816l.setTransferLogo(liveParams.getTransferLogo());
                    if (liveParams.getDeleteInfo() != 0) {
                        LivePlayer.this.m63877F0();
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$u */
    public class C16497u implements Observer<C32518b<String>> {
        public C16497u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$v */
    public class DialogInterfaceOnClickListenerC16498v implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC16498v() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            if (LivePlayer.this.f58825u != null) {
                C16622e.m64612a().m64638y(true);
                LivePlayer.this.f58825u.mo63738b(LivePlayer.this.f58816l);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$w */
    public class C16499w implements InterfaceC16627f {
        public C16499w() {
        }

        public /* synthetic */ C16499w(LivePlayer livePlayer, ViewOnClickListenerC16487k viewOnClickListenerC16487k) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: n */
        public void mo63950n() {
            LivePlayer.this.m63878G0();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: o */
        public void mo63951o(int errorCode, int extra) throws IllegalStateException {
            LivePlayer.this.m63878G0();
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().reload(LivePlayer.this.f58816l.getPullUrl().getRtmpPullUrl(), false);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onPrepared() throws IllegalStateException {
            LivePlayer.this.f58809e.setVisibility(8);
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64613A(C16622e.m64612a().m64615b().getVideoWidth());
                C16622e.m64612a().m64639z(C16622e.m64612a().m64615b().getVideoHeight());
                if (C16622e.m64612a().m64618e() > 0 && C16622e.m64612a().m64617d() > 0) {
                    LivePlayer livePlayer = LivePlayer.this;
                    livePlayer.setWindowStyle(livePlayer.f58818n);
                }
                C6335d.m22919d().mo22905d(C16669n1.f59435a, "Video Width : " + C16622e.m64612a().m64618e() + " Height : " + C16622e.m64612a().m64617d());
                C16622e.m64612a().m64615b().setVideoScalingMode(1);
                C16622e.m64612a().m64615b().start();
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sarNum, int sarDen) {
            if (width <= 0 || height <= 0) {
                return;
            }
            if (width == C16622e.m64612a().m64618e() && height == C16622e.m64612a().m64617d()) {
                return;
            }
            C16622e.m64612a().m64613A(mp2.getVideoWidth());
            C16622e.m64612a().m64639z(mp2.getVideoHeight());
            int i11 = C16491o.f58846a[LivePlayer.this.f58818n.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    LivePlayer.this.m63910k1();
                }
            } else if (C16622e.m64612a().m64618e() > C16622e.m64612a().m64617d()) {
                LivePlayer.this.m63893V0();
                if (LivePlayer.this.f58825u != null) {
                    LivePlayer.this.f58825u.mo63739c(LivePlayer.this.f58816l, LivePlayer.this.f58818n, LivePlayer.this.f58805a.getWidth(), LivePlayer.this.f58805a.getHeight());
                }
                if (LivePlayer.this.f58825u != null) {
                    LivePlayer.this.f58825u.mo63745i(false, false, true, false);
                }
            } else {
                EventBus.getDefault().post(new C33641d());
                LivePlayer.this.m63893V0();
                if (LivePlayer.this.f58825u != null) {
                    LivePlayer.this.f58825u.mo63739c(LivePlayer.this.f58816l, LivePlayer.this.f58818n, LivePlayer.this.f58805a.getWidth(), LivePlayer.this.f58805a.getHeight());
                }
            }
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().setVideoScalingMode(1);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: q */
        public void mo63953q() {
            LivePlayer.this.f58809e.m64311c(C8207R.color.transparent).m64312d(0).m64316h(8).m64315g(8).setVisibility(0);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: r */
        public void mo63954r() {
            LivePlayer.this.f58809e.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: s */
        public void mo63955s() {
            LivePlayer.this.f58809e.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: p */
        public void mo63952p() {
            if (C16622e.m64612a().m64615b() != null) {
                LivePlayer.this.f58809e.m64311c(C8207R.color.transparent).m64312d(0).m64316h(8).m64315g(8).setVisibility(0);
            }
        }
    }

    public LivePlayer(Context context) {
        super(context);
        this.f58818n = WindowStyle.NORMAL;
        this.f58819o = true;
        this.f58820p = 640;
        this.f58823s = true;
        this.f58826v = new C16499w(this, null);
        this.f58827w = new Handler();
        this.f58828x = new Handler();
        this.f58829y = new Handler();
        this.f58830z = true;
        this.f58788C = false;
        this.f58790E = "";
        this.f58791F = "";
        this.f58795J = 0;
        this.f58796K = new RunnableC16479c();
        this.f58797L = new RunnableC16480d();
        this.f58798M = new TextureViewSurfaceTextureListenerC16484h();
        this.f58799N = false;
        this.f58800O = new RunnableC16486j();
        this.f58801P = new RunnableC16489m();
        this.f58803R = false;
        this.f58804S = false;
        m63924y0();
    }

    /* renamed from: c1 */
    public final void m63900c1(boolean toggle) {
        m63901d1(toggle, false);
    }

    /* renamed from: v0 */
    public final JSONObject m63921v0(DanmakuTagModel t11) {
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayer$o */
    public static /* synthetic */ class C16491o {

        /* renamed from: a */
        public static final /* synthetic */ int[] f58846a;

        static {
            int[] iArr = new int[WindowStyle.values().length];
            f58846a = iArr;
            try {
                iArr[WindowStyle.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58846a[WindowStyle.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void getLiveDetail() {
        if (this.f58816l == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135220q(this.f58816l.getStreamName(), this.f58816l.getVdoid()).observe((LifecycleOwner) getContext(), new C16496t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWindowStyle(WindowStyle style) {
        int i11 = C16491o.f58846a[style.ordinal()];
        if (i11 == 1) {
            EventBus.getDefault().post(new C33641d());
            this.f58829y.postDelayed(new RunnableC16485i(), 200L);
        } else {
            if (i11 != 2) {
                return;
            }
            m63910k1();
        }
    }

    /* renamed from: A0 */
    public final void m63872A0() {
        this.f58810f.setOnClickListener(new ViewOnClickListenerC16487k());
        this.f58811g.setOnLiveOperationListener(new C16488l());
        this.f58809e.setOnLiveStatusListener(new C16492p());
        this.f58811g.m64012f().setOnLiveChatHeaderListener(new C16493q());
        C8162a.m31304d((Activity) getContext(), new C16494r());
        this.f58806b.setSurfaceTextureListener(this.f58798M);
        this.f58811g.getDanmakuProxy().m64745p(new C16495s());
        C18599q.m73213Q(this);
    }

    /* renamed from: C0 */
    public final void m63874C0() {
        this.f58820p = 640;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i11 = displayMetrics.widthPixels;
        this.f58821q = i11;
        this.f58820p = (int) ((i11 * 9.0f) / 16.0f);
    }

    /* renamed from: E0 */
    public final boolean m63876E0(LiveParams params) {
        return params != null && C26117w.m106852d(m63920u0(params), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: G0 */
    public final void m63878G0() {
        if (this.f58816l == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135217n(this.f58816l.getStreamName(), this.f58816l.getVdoid()).observe((LifecycleOwner) getContext(), new C16478b());
    }

    /* renamed from: I0 */
    public void m63880I0() {
        this.f58829y.removeCallbacksAndMessages(null);
        this.f58827w.removeCallbacksAndMessages(null);
        this.f58828x.removeCallbacksAndMessages(null);
        m63905h1();
        C16622e.m64612a().m64614B(this.f58826v);
        if (C16622e.m64612a().m64626m()) {
            C16622e.m64612a().m64628o();
        }
        this.f58811g.getDanmakuProxy().m64742m();
        C18599q.m73219f();
    }

    /* renamed from: J0 */
    public void m63881J0() {
        if (this.f58819o && C16622e.m64612a().m64623j() && C16622e.m64612a().m64625l()) {
            C16622e.m64612a().m64615b().pause();
            C16622e.m64612a().m64636w(true);
        }
        this.f58828x.removeCallbacksAndMessages(null);
        this.f58827w.removeCallbacksAndMessages(null);
        this.f58811g.getDanmakuProxy().m64741l();
    }

    /* renamed from: L0 */
    public void m63883L0(LiveParams liveParams, String subTitle, boolean isStartFromFloatView) throws LiveException {
        if (liveParams == null) {
            C6518a.m23605j(getContext(), C8207R.string.live_params_empty).m23623s();
        }
        this.f58816l = liveParams;
        this.f58817m = subTitle;
        InterfaceC16696s3 interfaceC16696s3 = this.f58825u;
        if (interfaceC16696s3 != null) {
            interfaceC16696s3.mo63745i(true, false, false, false);
        }
        setWindowStyle(WindowStyle.NORMAL);
        m63888Q0();
        m63891T0(m63920u0(this.f58816l), this.f58816l.getIconUrl(), this.f58816l.getUserName());
        if (!C16622e.m64612a().m64625l()) {
            this.f58809e.m64311c(C8207R.color.transparent).m64312d(0).m64316h(8).m64315g(8).setVisibility(0);
            m63923x0();
        }
        getLiveDetail();
        m63904g1(isStartFromFloatView);
        m63889R0(isStartFromFloatView);
    }

    /* renamed from: N0 */
    public final void m63885N0(String dataSource) {
        if (dataSource != null) {
            try {
                if (dataSource.trim().length() == 0 || !C16622e.m64612a().m64623j()) {
                    return;
                }
                C16622e.m64612a().m64631r(dataSource);
                C16622e.m64612a().m64615b().prepareAsync();
                C16622e.m64612a().m64637x(true);
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
            }
        }
    }

    /* renamed from: O0 */
    public final void m63886O0() {
        m63885N0(this.f58816l.getPullUrl().getRtmpPullUrl());
    }

    /* renamed from: Q0 */
    public final void m63888Q0() {
        this.f58811g.m64028v("", null, "", null);
        this.f58809e.setVisibility(8);
    }

    /* renamed from: R0 */
    public final void m63889R0(boolean isStartFromFloatView) {
        if (isStartFromFloatView || this.f58816l == null) {
            return;
        }
        String funconfig = this.f58816l.getFunconfig();
        if (C26117w.m106865q(funconfig)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(funconfig);
            String strOptString = jSONObject.optString("userId");
            String strOptString2 = jSONObject.optString("courseId");
            String strOptString3 = jSONObject.optString("knowledgeId");
            String strOptString4 = jSONObject.optString("jobId");
            String strOptString5 = jSONObject.optString("classId");
            if (Boolean.parseBoolean(jSONObject.optString("isjob", "false"))) {
                ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135214k(Long.parseLong(strOptString2), strOptString3, strOptString4, this.f58816l.getLiveId(), Long.parseLong(strOptString), Long.parseLong(strOptString5)).observe((LifecycleOwner) getContext(), new Observer() { // from class: com.chaoxing.mobile.live.c2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        LivePlayer.m63843d((C32518b) obj);
                    }
                });
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: S0 */
    public final void m63890S0() {
        if (this.f58816l == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        int i11 = this.f58795J;
        if (i11 != 0 && i11 != 3856 && i11 != 4) {
            ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135225v(this.f58816l.getStreamName(), this.f58816l.getVdoid(), AccountManager.m97946E().m97969F().getPuid(), C26117w.m106867s(AccountManager.m97946E().m97969F().getPic()) ? "" : AccountManager.m97946E().m97969F().getPic(), C26117w.m106867s(AccountManager.m97946E().m97969F().getName()) ? "" : AccountManager.m97946E().m97969F().getName(), C16622e.m64612a().m64621h() ? "0" : "1", C26117w.m106867s(this.f58816l.getCourseId()) ? "" : this.f58816l.getCourseId(), C26117w.m106867s(this.f58816l.getFunconfig()) ? "" : this.f58816l.getFunconfig()).observe((LifecycleOwner) getContext(), new C16481e());
        } else {
            this.f58828x.removeCallbacksAndMessages(null);
            this.f58828x.postDelayed(this.f58797L, 30000L);
        }
    }

    /* renamed from: T0 */
    public final void m63891T0(final String puid, String avatar, String anchor) {
        this.f58811g.m64028v(avatar, new ViewOnClickListenerC16482f(puid), anchor, new ViewOnClickListenerC16483g(puid));
    }

    /* renamed from: U0 */
    public void m63892U0() {
        C16732w1 c16732w1 = this.f58802Q;
        if (c16732w1 != null) {
            c16732w1.m64911e();
        }
        m63893V0();
        InterfaceC16696s3 interfaceC16696s3 = this.f58825u;
        if (interfaceC16696s3 != null) {
            interfaceC16696s3.mo63739c(this.f58816l, this.f58818n, this.f58805a.getWidth(), this.f58805a.getHeight());
        }
    }

    /* renamed from: V0 */
    public final void m63893V0() {
        this.f58818n = WindowStyle.LARGE;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels - this.f58786A;
        ViewGroup.LayoutParams layoutParams = this.f58805a.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.f58805a.setLayoutParams(layoutParams);
        this.f58805a.setBackgroundColor(getContext().getResources().getColor(C8207R.color.black));
        this.f58805a.invalidate();
        ViewGroup.LayoutParams layoutParams2 = this.f58806b.getLayoutParams();
        float f11 = i12;
        int iM64618e = (int) ((C16622e.m64612a().m64618e() / C16622e.m64612a().m64617d()) * f11);
        if (iM64618e > i11) {
            i12 = (int) (f11 * (i11 / iM64618e));
        } else {
            i11 = iM64618e;
        }
        layoutParams2.width = i11;
        layoutParams2.height = i12;
        this.f58806b.setLayoutParams(layoutParams2);
        m63895X0();
        if (C16622e.m64612a().m64620g()) {
            this.f58811g.getDanmakuProxy().m64746q();
        } else {
            this.f58811g.getDanmakuProxy().m64736f();
        }
        this.f58812h.setVisibility(this.f58830z ? 8 : 0);
        getRewardCount();
        m63900c1(true);
    }

    /* renamed from: W0 */
    public void m63894W0() {
        C16732w1 c16732w1 = this.f58802Q;
        if (c16732w1 != null) {
            c16732w1.m64911e();
        }
        m63910k1();
    }

    /* renamed from: X0 */
    public final void m63895X0() {
        this.f58806b.setVisibility(0);
    }

    /* renamed from: Y0 */
    public final void m63896Y0(String sid) {
        try {
            RedPaperParam redPaperParam = new RedPaperParam();
            redPaperParam.setAppid("1");
            redPaperParam.setName(this.f58816l.getViewerName());
            redPaperParam.setDiscription(getContext().getString(C8207R.string.live_reward));
            redPaperParam.setStype("8");
            redPaperParam.setSid(this.f58816l.getStreamName());
            redPaperParam.setLiveInfo(this.f58816l);
            Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setTitle(getContext().getString(C8207R.string.common_reward));
            webViewerParams.setUrl(C21883s.m87342yb());
            webViewerParams.setUseClientTool(2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("category", "12");
            linkedHashMap.put("puid", m63920u0(this.f58816l));
            linkedHashMap.put("sid", sid);
            linkedHashMap.put(Constants.SEND_TYPE_RES, C41243d.m166798a().m107913D(redPaperParam));
            webViewerParams.setPostFields(linkedHashMap);
            intent.putExtra("webViewerParams", webViewerParams);
            getContext().startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d1 */
    public final void m63901d1(boolean toggle, boolean isDelayedHidden) {
        Context context;
        float f11;
        Context context2;
        float f12;
        this.f58829y.removeCallbacks(this.f58800O);
        if (!toggle) {
            this.f58823s = !this.f58823s;
            this.f58811g.m64010E(8).m64029w(8).m64009D(8).m64011F(8);
            if (WindowStyle.LARGE.equals(this.f58818n)) {
                if (isDelayedHidden) {
                    this.f58811g.m64008C(8).m64006A(0).m64031y(0);
                    return;
                } else {
                    this.f58811g.m64008C(8).m64006A(8).m64031y(8);
                    this.f58815k.m63761e(8);
                    return;
                }
            }
            return;
        }
        this.f58823s = !this.f58823s;
        WindowStyle windowStyle = WindowStyle.NORMAL;
        if (windowStyle.equals(this.f58818n)) {
            this.f58811g.m64010E(0).m64030x(this.f58793H ? 0 : 8).m64029w(0).m64009D(C39327a.f143003I ? 0 : 8).m64011F(8).m64008C(8).m64006A(8).m64031y(8);
        } else if (WindowStyle.LARGE.equals(this.f58818n)) {
            this.f58811g.m64010E(0).m64030x(this.f58793H ? 0 : 8).m64029w(8).m64009D(C39327a.f143003I ? 0 : 8).m64011F(C39327a.f143003I ? 0 : 8).m64008C(8).m64006A(0).m64031y(0);
            this.f58788C = false;
            this.f58811g.m64012f().m63697R0(LiveChatView.PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_DEFAULT_HEADER_STATUS, this.f58795J != 0 && this.f58792G);
            this.f58811g.m64012f().m63682E0();
            this.f58811g.m64012f().setBackground(getResources().getDrawable(C8207R.drawable.live_bg_bottom_bar));
            this.f58811g.m64012f().m63700U().m63606f(C8207R.drawable.live_chat_big_emoj).m63609i(C8207R.drawable.live_big_keyboard);
            this.f58811g.m64012f().getEditText().requestFocus();
        }
        if (this.f58795J == 0) {
            LiveCover liveCoverM63761e = this.f58815k.m63758b(this.f58790E).m63759c(this.f58791F).m63761e(C26117w.m106867s(this.f58791F) ? 8 : 0);
            if (this.f58818n == windowStyle) {
                context = getContext();
                f11 = 10.0f;
            } else {
                context = getContext();
                f11 = 9.0f;
            }
            int iM23592a = (int) C6514d.m23592a(context, f11);
            if (this.f58818n == windowStyle) {
                context2 = getContext();
                f12 = 15.0f;
            } else {
                context2 = getContext();
                f12 = 65.0f;
            }
            liveCoverM63761e.m63760d(iM23592a, (int) C6514d.m23592a(context2, f12)).setVisibility(0);
        } else {
            this.f58815k.setVisibility(8);
        }
        this.f58829y.postDelayed(this.f58800O, 10000L);
    }

    /* renamed from: f1 */
    public final void m63903f1() {
        if (!this.f58803R) {
            this.f58811g.m64012f().m63695Q0(LiveChatView.HeaderStatus.PULL_CHAT_NOT_FORBIDDEN);
        } else {
            this.f58811g.m64012f().m63695Q0(LiveChatView.HeaderStatus.PULL_CHAT_FORBIDDEN);
            this.f58811g.m64012f().m63682E0();
        }
    }

    /* renamed from: g1 */
    public final void m63904g1(boolean isStartFromFloatView) {
        if (isStartFromFloatView || this.f58816l == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135208e(this.f58816l.getLiveId()).observe((LifecycleOwner) getContext(), new C16477a());
    }

    public TextureView getSvPlayer() {
        return this.f58806b;
    }

    /* renamed from: h1 */
    public final void m63905h1() {
        if (this.f58816l == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135216m(this.f58816l.getStreamName(), this.f58816l.getVdoid()).observe((LifecycleOwner) getContext(), new C16497u());
    }

    /* renamed from: i1 */
    public final void m63906i1(boolean isScreenShot) {
        String str = this.f58816l.getStreamName() + "_" + this.f58816l.getVdoid();
        ArrayList<Attachment> arrayList = new ArrayList<>();
        arrayList.add(C13449m.m51865z(new Gson().m107913D(this.f58816l), this.f58816l.getLiveTitle()));
        ArrayList<ForwardPictureInfo> arrayList2 = new ArrayList<>();
        if (isScreenShot) {
            ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
            if (C16622e.m64612a().m64623j()) {
                Bitmap screenShot = C16622e.m64612a().m64615b().getScreenShot();
                String strM4697f = C3030c.m4697f("live_screenshot_" + SystemClock.elapsedRealtime());
                C26119y.m106935m0(screenShot, strM4697f);
                forwardPictureInfo.setLocalPath(strM4697f);
                arrayList2.add(forwardPictureInfo);
            }
        }
        if (C7693j.m29267a().m29268b() == null) {
            this.f58824t.m73239u(11, str, arrayList, false, true, true, false, true, arrayList2, C10883e.f36868m0);
        } else {
            C7693j.m29267a().m29268b().mo29270K4(arrayList2, arrayList);
            m63899b1();
        }
    }

    @Subscribe
    public void initChatForbidden(C33642e event) {
        this.f58811g.m64012f().m63700U().m63602b().m64760i(true).m64761j(true).m64762k(true).m64758g().m64759h(C8207R.drawable.bg_live_chat_input);
    }

    /* renamed from: k0 */
    public final void m63909k0() throws IllegalStateException {
        if (WindowStyle.LARGE.equals(this.f58818n)) {
            if (C16622e.m64612a().m64618e() > C16622e.m64612a().m64617d()) {
                InterfaceC16696s3 interfaceC16696s3 = this.f58825u;
                if (interfaceC16696s3 != null) {
                    interfaceC16696s3.mo63745i(true, false, false, false);
                    return;
                }
                return;
            }
            InterfaceC16696s3 interfaceC16696s32 = this.f58825u;
            if (interfaceC16696s32 != null) {
                interfaceC16696s32.mo63745i(true, false, false, false);
            }
            setWindowStyle(WindowStyle.NORMAL);
            return;
        }
        if (!C16622e.m64612a().m64625l() || C16622e.m64612a().m64624k() || !C16622e.m64612a().m64623j() || !C16622e.m64612a().m64615b().isPlaying()) {
            m63911l0();
        } else if (this.f58825u != null) {
            this.f58819o = !C33328b.m135101a(getContext());
            this.f58825u.mo63737a(this.f58816l, this.f58817m);
        }
    }

    /* renamed from: k1 */
    public final void m63910k1() {
        this.f58818n = WindowStyle.NORMAL;
        if (C16622e.m64612a().m64618e() <= 0 || C16622e.m64612a().m64617d() <= 0) {
            int i11 = this.f58820p;
            ViewGroup.LayoutParams layoutParams = this.f58805a.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = i11;
            this.f58805a.setLayoutParams(layoutParams);
            this.f58805a.setBackgroundColor(getContext().getResources().getColor(C8207R.color.black));
            ViewGroup.LayoutParams layoutParams2 = this.f58806b.getLayoutParams();
            layoutParams2.width = (int) ((i11 * this.f58821q) / (this.f58822r - this.f58786A));
            layoutParams2.height = i11;
            this.f58806b.setLayoutParams(layoutParams2);
            m63895X0();
            this.f58805a.invalidate();
        } else {
            int iM64618e = (int) (this.f58820p * (C16622e.m64612a().m64618e() / C16622e.m64612a().m64617d()));
            int i12 = this.f58820p;
            int i13 = this.f58821q;
            if (iM64618e > i13) {
                i12 = (int) (i12 * (i13 / iM64618e));
                iM64618e = i13;
            }
            ViewGroup.LayoutParams layoutParams3 = this.f58805a.getLayoutParams();
            layoutParams3.width = -1;
            layoutParams3.height = this.f58820p;
            this.f58805a.setLayoutParams(layoutParams3);
            this.f58805a.setBackgroundColor(getContext().getResources().getColor(C8207R.color.black));
            ViewGroup.LayoutParams layoutParams4 = this.f58806b.getLayoutParams();
            layoutParams4.width = iM64618e;
            layoutParams4.height = i12;
            this.f58806b.setLayoutParams(layoutParams4);
            m63895X0();
            this.f58805a.invalidate();
        }
        this.f58830z = true;
        this.f58811g.getDanmakuProxy().m64736f();
        this.f58812h.setVisibility(8);
        m63900c1(true);
        InterfaceC16696s3 interfaceC16696s3 = this.f58825u;
        if (interfaceC16696s3 != null) {
            interfaceC16696s3.mo63739c(this.f58816l, this.f58818n, this.f58805a.getWidth(), this.f58820p);
        }
    }

    /* renamed from: o0 */
    public final void m63914o0() {
        C16709v1 c16709v1 = new C16709v1();
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        boolean z11 = displayMetrics.widthPixels > displayMetrics.heightPixels;
        c16709v1.m64809k(z11);
        c16709v1.m64811m(this.f58818n);
        c16709v1.m64812n(LiveType.PLAY);
        c16709v1.m64807i(C16622e.m64612a().m64620g());
        c16709v1.m64806h(z11 ? new int[]{this.f58820p, -1} : WindowStyle.NORMAL == this.f58818n ? new int[]{-1, (int) C6514d.m23592a(getContext(), 118.0f)} : new int[]{-1, this.f58820p});
        C16732w1 c16732w1 = new C16732w1(getContext(), c16709v1, new C16490n());
        this.f58802Q = c16732w1;
        c16732w1.m64912f();
        m63900c1(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p0 */
    public final <T> void m63915p0(boolean isLiveType, T source) {
        Intent intent = new Intent(getContext(), (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", isLiveType ? "live" : "danmaku");
        if (source instanceof String) {
            bundle.putString("sourceIdstr", String.valueOf(source));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("liveParams", new JSONObject(C41243d.m166798a().m107914E(this.f58816l, LiveParams.class)));
                bundle.putString("sourceContent", jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else if (source instanceof AbstractC37394d) {
            Object objM153638j = ((AbstractC37394d) source).m153638j(1);
            if (objM153638j instanceof DanmakuTagModel) {
                DanmakuTagModel danmakuTagModel = (DanmakuTagModel) objM153638j;
                bundle.putString("sourceIdstr", danmakuTagModel.getMessageId());
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("liveParams", new JSONObject(C41243d.m166798a().m107914E(this.f58816l, LiveParams.class)));
                    jSONObject2.putOpt("message", m63921v0(danmakuTagModel));
                    bundle.putString("sourceContent", jSONObject2.toString());
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
        intent.putExtra("args", bundle);
        getContext().startActivity(intent);
    }

    /* renamed from: q0 */
    public final void m63916q0() {
        Intent intent = new Intent(getContext(), (Class<?>) RedPaperListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("byUid", null);
        bundle.putString("byPuid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putInt("category", 12);
        bundle.putString("sid", this.f58816l.getStreamName());
        bundle.putInt("redPaperCount", Integer.parseInt(this.f58811g.getRewardCount().subSequence(0, this.f58811g.getRewardCount().length() - 1).toString()));
        intent.putExtras(bundle);
        getContext().startActivity(intent);
    }

    /* renamed from: s0 */
    public final void m63918s0() {
        WindowStyle windowStyle = WindowStyle.NORMAL;
        if (windowStyle.equals(this.f58818n)) {
            setWindowStyle(WindowStyle.LARGE);
        } else {
            setWindowStyle(windowStyle);
        }
    }

    public void setLiveController(LiveController liveController) {
        this.f58789D = liveController;
    }

    public void setOnPullListener(InterfaceC16696s3 onPullListener) {
        this.f58825u = onPullListener;
    }

    /* renamed from: t0 */
    public final void m63919t0() {
        Attachment attachmentM51838a0 = C13449m.m51838a0(this.f58816l, this.f58817m);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachmentM51838a0);
        C13449m.m51823M(getContext(), sourceData);
    }

    /* renamed from: u0 */
    public final String m63920u0(LiveParams params) {
        if (params == null) {
            return null;
        }
        return params.getPuid() + "";
    }

    @Subscribe
    public void updatePraiseCount(C33650m event) {
        this.f58811g.m64032z(event.m136015a());
    }

    @Subscribe
    public void updateVerifiableStatus(C33647j event) {
        this.f58811g.m64012f().m63695Q0(event.m136013a() ? LiveChatView.HeaderStatus.CHAT_VERIFIABLE : LiveChatView.HeaderStatus.CHAT_NOT_VERIFIABLE);
    }

    /* renamed from: w0 */
    public final void m63922w0(String liveId, int status) throws IllegalStateException {
        Context context;
        float f11;
        Context context2;
        float f12;
        this.f58795J = status;
        if (C26119y.m106919e0(getContext()) || this.f58816l == null || !C26117w.m106852d(liveId, this.f58816l.getStreamName())) {
            return;
        }
        if (status != 3856) {
            if (m63876E0(this.f58816l)) {
                return;
            }
            if (status == 0) {
                LiveCover liveCoverM63761e = this.f58815k.m63758b(this.f58790E).m63759c(this.f58791F).m63761e(C26117w.m106867s(this.f58791F) ? 8 : 0);
                WindowStyle windowStyle = this.f58818n;
                WindowStyle windowStyle2 = WindowStyle.NORMAL;
                if (windowStyle == windowStyle2) {
                    context = getContext();
                    f11 = 10.0f;
                } else {
                    context = getContext();
                    f11 = 9.0f;
                }
                int iM23592a = (int) C6514d.m23592a(context, f11);
                if (this.f58818n == windowStyle2) {
                    context2 = getContext();
                    f12 = 15.0f;
                } else {
                    context2 = getContext();
                    f12 = 65.0f;
                }
                liveCoverM63761e.m63760d(iM23592a, (int) C6514d.m23592a(context2, f12)).setVisibility(0);
                this.f58809e.setVisibility(8);
                m63897Z0();
            } else if (status == 1) {
                this.f58815k.setVisibility(8);
                if (!C16622e.m64612a().m64625l()) {
                    this.f58809e.m64311c(C8207R.color.transparent).m64312d(0).m64316h(8).m64315g(8).setVisibility(0);
                    m63886O0();
                    this.f58809e.setVisibility(8);
                }
            } else if (status == 3) {
                this.f58815k.setVisibility(8);
                this.f58809e.m64311c(C8207R.color.black).m64312d(0).m64316h(0).m64313e(C8207R.string.live_interrupting).m64315g(8).setVisibility(0);
                m63897Z0();
            } else if (status == 4) {
                this.f58815k.setVisibility(8);
                this.f58809e.m64311c(C8207R.color.black).m64312d(8).m64316h(0).m64313e(C8207R.string.live_finished).m64315g(0).setVisibility(0);
                m63897Z0();
                m63905h1();
            }
        }
        if (status == 1 || status == 4) {
            return;
        }
        this.f58827w.removeCallbacksAndMessages(null);
        this.f58827w.postDelayed(this.f58796K, 5000L);
    }

    /* renamed from: x0 */
    public final void m63923x0() {
        this.f58806b.setVisibility(8);
    }

    /* renamed from: a1 */
    private void m63838a1() throws IllegalStateException {
        m63897Z0();
        m63888Q0();
        if (this.f58825u != null) {
            C16622e.m64612a().m64638y(true);
            this.f58825u.mo63738b(this.f58816l);
        }
        setKeepScreenOn(false);
    }

    /* renamed from: B0 */
    public final void m63873B0() {
        C16622e.m64612a().m64619f(getContext());
        C16622e.m64612a().m64627n(this.f58826v);
    }

    /* renamed from: D0 */
    public final void m63875D0() {
        View.inflate(getContext(), C8207R.layout.view_player_window, this);
        this.f58810f = (KeyboardLayout) findViewById(C8207R.id.keyboard_layout);
        this.f58805a = findViewById(C8207R.id.player_content);
        this.f58806b = (TextureView) findViewById(C8207R.id.sv_player);
        LiveStatusView liveStatusView = (LiveStatusView) findViewById(C8207R.id.view_status);
        this.f58809e = liveStatusView;
        liveStatusView.setVisibility(8);
        LivePlayerOperationLayout livePlayerOperationLayout = (LivePlayerOperationLayout) findViewById(C8207R.id.operation_layout);
        this.f58811g = livePlayerOperationLayout;
        livePlayerOperationLayout.m64012f().setBackground(getResources().getDrawable(C8207R.drawable.live_bg_bottom_bar));
        this.f58811g.m64012f().m63700U().m63606f(C8207R.drawable.live_chat_big_emoj).m63609i(C8207R.drawable.live_big_keyboard);
        this.f58811g.m64012f().m63697R0(LiveChatView.PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_DEFAULT_HEADER_STATUS, this.f58792G);
        this.f58811g.m64012f().m63700U().m63602b().m64760i(false).m64761j(false).m64759h(C8207R.drawable.bg_live_chat_input2);
        this.f58811g.m64012f().setVisibility(8);
        this.f58811g.getDanmakuProxy().m64737g(5);
        LiveReportView liveReportView = (LiveReportView) findViewById(C8207R.id.view_report);
        this.f58812h = liveReportView;
        liveReportView.setVisibility(8);
        LiveBrightnessView liveBrightnessView = (LiveBrightnessView) findViewById(C8207R.id.brightness);
        this.f58813i = liveBrightnessView;
        liveBrightnessView.setVisibility(8);
        LiveVolumeView liveVolumeView = (LiveVolumeView) findViewById(C8207R.id.volume);
        this.f58814j = liveVolumeView;
        liveVolumeView.setVisibility(8);
        LiveCover liveCover = (LiveCover) findViewById(C8207R.id.live_cover);
        this.f58815k = liveCover;
        liveCover.setVisibility(8);
    }

    /* renamed from: F0 */
    public final void m63877F0() throws IllegalStateException {
        m63897Z0();
        m63888Q0();
        this.f58829y.removeCallbacksAndMessages(null);
        this.f58827w.removeCallbacksAndMessages(null);
        this.f58828x.removeCallbacksAndMessages(null);
        setKeepScreenOn(false);
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24878u(C8207R.string.live_tip);
        customerDialog.m24883z(C8207R.string.live_deleted);
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.sure, new DialogInterfaceOnClickListenerC16498v());
        customerDialog.show();
    }

    /* renamed from: H0 */
    public boolean m63879H0() throws IllegalStateException {
        m63909k0();
        return true;
    }

    /* renamed from: K0 */
    public void m63882K0() {
        if (C16622e.m64612a().m64623j() && C16622e.m64612a().m64625l()) {
            C16622e.m64612a().m64615b().start();
            C16622e.m64612a().m64636w(false);
        }
        m63878G0();
        m63890S0();
        this.f58811g.getDanmakuProxy().m64743n();
    }

    /* renamed from: M0 */
    public final void m63884M0(String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            if (C33328b.m135101a(getContext())) {
                C37762k.m155291a(getContext(), null, puid);
                m63899b1();
            } else if (!C16651j3.m64712f(getContext())) {
                C37762k.m155291a(getContext(), null, puid);
            } else {
                new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.h2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        LivePlayer livePlayer = this.f59388a;
                        livePlayer.getContext().startActivity(C33328b.m135102b(livePlayer.getContext()));
                    }
                }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.i2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        C16651j3.m64720n(this.f59398a.getContext(), false);
                    }
                }).setCancelable(false).show();
            }
        }
    }

    /* renamed from: P0 */
    public final void m63887P0() {
        EventBus.getDefault().register(this);
    }

    /* renamed from: Z0 */
    public final void m63897Z0() throws IllegalStateException {
        if (!C16622e.m64612a().m64625l()) {
            return;
        }
        if (C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64615b().stop();
        }
        C16622e.m64612a().m64637x(false);
    }

    @Override // com.chaoxing.mobile.note.util.C18599q.m
    /* renamed from: a */
    public void mo63898a() {
        if (C33328b.m135101a(getContext())) {
            m63899b1();
        }
    }

    /* renamed from: b1 */
    public final void m63899b1() {
        if (C16622e.m64612a().m64625l() && !C16622e.m64612a().m64624k() && C16622e.m64612a().m64623j() && C16622e.m64612a().m64615b().isPlaying() && this.f58825u != null) {
            this.f58819o = !C33328b.m135101a(getContext());
            this.f58825u.mo63737a(this.f58816l, this.f58817m);
        }
    }

    @Subscribe
    public void closeLive(C33640c event) {
        m63899b1();
    }

    /* renamed from: e1 */
    public final void m63902e1() {
        EventBus.getDefault().unregister(this);
    }

    public String getDanmakuTimeBySecond() {
        if (C16622e.m64612a().m64623j()) {
            return C16636g3.m64675c(C16622e.m64612a().m64615b().getCurrentPosition());
        }
        return "0";
    }

    /* renamed from: j0 */
    public void m63907j0() throws IllegalStateException {
        m63911l0();
    }

    /* renamed from: j1 */
    public final void m63908j1() {
        if (C16622e.m64612a().m64618e() > C16622e.m64612a().m64617d()) {
            InterfaceC16696s3 interfaceC16696s3 = this.f58825u;
            if (interfaceC16696s3 != null) {
                interfaceC16696s3.mo63745i(false, false, true, false);
                return;
            }
            return;
        }
        InterfaceC16696s3 interfaceC16696s32 = this.f58825u;
        if (interfaceC16696s32 != null) {
            interfaceC16696s32.mo63745i(true, false, false, false);
        }
        m63893V0();
        InterfaceC16696s3 interfaceC16696s33 = this.f58825u;
        if (interfaceC16696s33 != null) {
            interfaceC16696s33.mo63739c(this.f58816l, this.f58818n, this.f58805a.getWidth(), this.f58805a.getHeight());
        }
    }

    /* renamed from: l0 */
    public final void m63911l0() throws IllegalStateException {
        m63838a1();
    }

    /* renamed from: m0 */
    public final void m63912m0() {
        if (!AccountManager.m97946E().m98012c0()) {
            if (C33328b.m135101a(getContext())) {
                m63919t0();
                m63899b1();
            } else if (!C16651j3.m64712f(getContext())) {
                m63919t0();
            } else {
                new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.d2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        LivePlayer livePlayer = this.f59330a;
                        livePlayer.getContext().startActivity(C33328b.m135102b(livePlayer.getContext()));
                    }
                }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.e2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        C16651j3.m64720n(this.f59347a.getContext(), false);
                    }
                }).setCancelable(false).show();
            }
        }
    }

    /* renamed from: n0 */
    public final void m63913n0() {
        if (C33328b.m135101a(getContext())) {
            m63906i1(true);
        } else if (!C16651j3.m64712f(getContext())) {
            m63906i1(true);
        } else {
            new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.f2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LivePlayer livePlayer = this.f59351a;
                    livePlayer.getContext().startActivity(C33328b.m135102b(livePlayer.getContext()));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.g2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    C16651j3.m64720n(this.f59369a.getContext(), false);
                }
            }).setCancelable(false).show();
        }
    }

    @Subscribe
    public void onAddDanmakuEvent(C33638a event) {
        CharSequence charSequenceM136005b = event.m136005b();
        String strM136007d = event.m136007d();
        String strM136006c = event.m136006c();
        if (this.f58804S) {
            if (WindowStyle.LARGE.equals(this.f58818n)) {
                AbstractC37394d abstractC37394dM64733c = this.f58811g.getDanmakuProxy().m64733c(charSequenceM136005b);
                DanmakuTagModel danmakuTagModel = new DanmakuTagModel();
                danmakuTagModel.setMessageId(strM136006c);
                danmakuTagModel.setMessage(charSequenceM136005b);
                danmakuTagModel.setSendUid(strM136007d);
                abstractC37394dM64733c.m153623E(1, danmakuTagModel);
                this.f58811g.getDanmakuProxy().m64732b(abstractC37394dM64733c);
            }
            this.f58804S = false;
            return;
        }
        if (isShown() && WindowStyle.LARGE.equals(this.f58818n)) {
            AbstractC37394d abstractC37394dM64733c2 = this.f58811g.getDanmakuProxy().m64733c(event.m136005b());
            DanmakuTagModel danmakuTagModel2 = new DanmakuTagModel();
            danmakuTagModel2.setMessageId(strM136006c);
            danmakuTagModel2.setMessage(charSequenceM136005b);
            danmakuTagModel2.setSendUid(strM136007d);
            abstractC37394dM64733c2.m153623E(1, danmakuTagModel2);
            this.f58811g.getDanmakuProxy().m64732b(abstractC37394dM64733c2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m63902e1();
        super.onDetachedFromWindow();
    }

    /* renamed from: r0 */
    public final void m63917r0() {
        if (C33328b.m135101a(getContext())) {
            m63906i1(false);
        } else if (!C16651j3.m64712f(getContext())) {
            m63906i1(false);
        } else {
            new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.a2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LivePlayer livePlayer = this.f59297a;
                    livePlayer.getContext().startActivity(C33328b.m135102b(livePlayer.getContext()));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.b2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    C16651j3.m64720n(this.f59309a.getContext(), false);
                }
            }).setCancelable(false).show();
        }
    }

    @Subscribe
    public void updateChatForbidden(C33644g event) {
        this.f58803R = event.m136010a();
        m63903f1();
    }

    /* renamed from: y0 */
    public final void m63924y0() {
        m63925z0();
        m63874C0();
        m63887P0();
        m63875D0();
        m63872A0();
        m63873B0();
    }

    /* renamed from: z0 */
    public final void m63925z0() {
        this.f58787B = (AudioManager) getContext().getSystemService("audio");
        this.f58786A = C6515e.m23599d(getContext());
        this.f58824t = new C18599q(getContext());
    }

    /* renamed from: d */
    public static /* synthetic */ void m63843d(C32518b c32518b) {
    }

    private void getRewardCount() {
    }

    public LivePlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f58818n = WindowStyle.NORMAL;
        this.f58819o = true;
        this.f58820p = 640;
        this.f58823s = true;
        this.f58826v = new C16499w(this, null);
        this.f58827w = new Handler();
        this.f58828x = new Handler();
        this.f58829y = new Handler();
        this.f58830z = true;
        this.f58788C = false;
        this.f58790E = "";
        this.f58791F = "";
        this.f58795J = 0;
        this.f58796K = new RunnableC16479c();
        this.f58797L = new RunnableC16480d();
        this.f58798M = new TextureViewSurfaceTextureListenerC16484h();
        this.f58799N = false;
        this.f58800O = new RunnableC16486j();
        this.f58801P = new RunnableC16489m();
        this.f58803R = false;
        this.f58804S = false;
        m63924y0();
    }

    public LivePlayer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f58818n = WindowStyle.NORMAL;
        this.f58819o = true;
        this.f58820p = 640;
        this.f58823s = true;
        this.f58826v = new C16499w(this, null);
        this.f58827w = new Handler();
        this.f58828x = new Handler();
        this.f58829y = new Handler();
        this.f58830z = true;
        this.f58788C = false;
        this.f58790E = "";
        this.f58791F = "";
        this.f58795J = 0;
        this.f58796K = new RunnableC16479c();
        this.f58797L = new RunnableC16480d();
        this.f58798M = new TextureViewSurfaceTextureListenerC16484h();
        this.f58799N = false;
        this.f58800O = new RunnableC16486j();
        this.f58801P = new RunnableC16489m();
        this.f58803R = false;
        this.f58804S = false;
        m63924y0();
    }
}
