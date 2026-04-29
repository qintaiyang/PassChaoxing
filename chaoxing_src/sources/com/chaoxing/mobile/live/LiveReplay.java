package com.chaoxing.mobile.live;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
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
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.LiveCXIMFragment;
import com.chaoxing.mobile.live.LiveChatBaseHeader;
import com.chaoxing.mobile.live.LiveChatView;
import com.chaoxing.mobile.live.LiveDanmakuService;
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
import com.ksyun.media.player.KSYMediaPlayer;
import com.ksyun.media.player.p329d.C28264d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import de.C32518b;
import de.C32535s;
import ga.C33328b;
import ie.C33960f;
import ie.C33964j;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import master.flame.danmaku.controller.InterfaceC37709f;
import o70.AbstractC38110a;
import okhttp3.ResponseBody;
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
import p629hj.C33642e;
import p629hj.C33644g;
import p629hj.C33647j;
import p629hj.C33648k;
import p629hj.C33649l;
import p629hj.C33650m;
import p770mj.C37762k;
import p879qb.C39268c;
import p899qv.C39327a;
import p963tb.C40267b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveReplay extends RelativeLayout implements LiveCXIMFragment.InterfaceC16424j0, C18599q.m {

    /* renamed from: A */
    public final Handler f58923A;

    /* renamed from: B */
    public final Handler f58924B;

    /* renamed from: C */
    public final Handler f58925C;

    /* renamed from: C0 */
    public final KSYMediaPlayer.OnAudioPCMListener f58926C0;

    /* renamed from: D */
    public final Handler f58927D;

    /* renamed from: E */
    public boolean f58928E;

    /* renamed from: F */
    public int f58929F;

    /* renamed from: G */
    public AudioManager f58930G;

    /* renamed from: H */
    public AbstractC38110a f58931H;

    /* renamed from: I */
    public boolean f58932I;

    /* renamed from: J */
    public boolean f58933J;

    /* renamed from: K */
    public final TextureView.SurfaceTextureListener f58934K;

    /* renamed from: L */
    public boolean f58935L;

    /* renamed from: M */
    public final SeekBar.OnSeekBarChangeListener f58936M;

    /* renamed from: N */
    public final Runnable f58937N;

    /* renamed from: O */
    public final Runnable f58938O;

    /* renamed from: P */
    public boolean f58939P;

    /* renamed from: P0 */
    public final Runnable f58940P0;

    /* renamed from: Q */
    public boolean f58941Q;

    /* renamed from: R */
    public double f58942R;

    /* renamed from: S */
    public int f58943S;

    /* renamed from: T */
    public int f58944T;

    /* renamed from: U */
    public int f58945U;

    /* renamed from: V */
    public LiveDanmakuService.BinderC16461a f58946V;

    /* renamed from: V0 */
    public C16732w1 f58947V0;

    /* renamed from: W */
    public final ServiceConnection f58948W;

    /* renamed from: W0 */
    public boolean f58949W0;

    /* renamed from: X0 */
    public final AtomicLong f58950X0;

    /* renamed from: a */
    public View f58951a;

    /* renamed from: a0 */
    public boolean f58952a0;

    /* renamed from: b */
    public TextureView f58953b;

    /* renamed from: b0 */
    public long f58954b0;

    /* renamed from: c */
    public Surface f58955c;

    /* renamed from: c0 */
    public final Runnable f58956c0;

    /* renamed from: d */
    public LiveStatusView f58957d;

    /* renamed from: e */
    public KeyboardLayout f58958e;

    /* renamed from: f */
    public LiveReplayOperationLayout f58959f;

    /* renamed from: g */
    public LiveChatView f58960g;

    /* renamed from: h */
    public LiveReportView f58961h;

    /* renamed from: i */
    public LiveBrightnessView f58962i;

    /* renamed from: j */
    public LiveVolumeView f58963j;

    /* renamed from: k */
    public LiveProgressView f58964k;

    /* renamed from: l */
    public volatile LiveParams f58965l;

    /* renamed from: m */
    public String f58966m;

    /* renamed from: n */
    public int f58967n;

    /* renamed from: o */
    public int f58968o;

    /* renamed from: p */
    public WindowStyle f58969p;

    /* renamed from: q */
    public int f58970q;

    /* renamed from: r */
    public boolean f58971r;

    /* renamed from: s */
    public int f58972s;

    /* renamed from: t */
    public boolean f58973t;

    /* renamed from: u */
    public boolean f58974u;

    /* renamed from: v */
    public boolean f58975v;

    /* renamed from: w */
    public boolean f58976w;

    /* renamed from: x */
    public InterfaceC16696s3 f58977x;

    /* renamed from: y */
    public C18599q f58978y;

    /* renamed from: z */
    public final InterfaceC16627f f58979z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$a */
    public class RunnableC16512a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16512a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveReplay.this.m64057I1(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$b */
    public class ServiceConnectionC16513b implements ServiceConnection {
        public ServiceConnectionC16513b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            LiveReplay.this.f58946V = (LiveDanmakuService.BinderC16461a) service;
            LiveReplay.this.f58946V.m63768f(LiveReplay.this.f58931H, LiveReplay.this.f58965l);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            LiveReplay.this.f58946V = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$c */
    public class C16514c implements Observer<C32518b<String>> {
        public C16514c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) throws IllegalStateException {
            if (stringApiResponse == null) {
                LiveReplay.this.getReplayStartJumpTime();
                return;
            }
            if (!stringApiResponse.m132376g()) {
                if (stringApiResponse.m132373d()) {
                    LiveReplay.this.getReplayStartJumpTime();
                    return;
                }
                return;
            }
            try {
                LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(new JSONObject(C26117w.m106865q(stringApiResponse.f125855c) ? "" : stringApiResponse.f125855c).getString("data")).optString("description"), LiveParams.class);
                LiveReplay.this.f58939P = liveParams.getReward() == 1;
                LiveReplay.this.f58952a0 = liveParams.getForward() == 1;
                LiveReplay.this.f58954b0 = liveParams.getWatchMoment() * 1000;
                LiveReplay.this.f58965l.setTransferLogo(liveParams.getTransferLogo());
                if (LiveReplay.this.f58939P || LiveReplay.this.f58952a0) {
                    LiveReplay.this.m64057I1(true);
                }
                if (liveParams.getDeleteInfo() != 0) {
                    LiveReplay.this.m64114i1();
                } else {
                    LiveReplay.this.getReplayStartJumpTime();
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$d */
    public class DialogInterfaceOnClickListenerC16515d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC16515d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            if (LiveReplay.this.f58977x != null) {
                C16632g.m64641a().m64642A(true);
                LiveReplay.this.f58977x.mo63738b(LiveReplay.this.f58965l);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$e */
    public class C16516e implements Observer<C32518b<String>> {
        public C16516e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$f */
    public class RunnableC16517f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16517f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveReplay.this.m64147v1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$g */
    public class C16518g implements Observer<C32518b<String>> {
        public C16518g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse == null) {
                return;
            }
            if (stringApiResponse.m132376g()) {
                C16632g.m64641a().m64666u(false);
                LiveReplay.this.f58925C.removeCallbacksAndMessages(null);
                LiveReplay.this.f58925C.postDelayed(LiveReplay.this.f58956c0, 30000L);
            } else if (stringApiResponse.m132373d()) {
                LiveReplay.this.f58925C.removeCallbacksAndMessages(null);
                LiveReplay.this.f58925C.postDelayed(LiveReplay.this.f58956c0, 30000L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$h */
    public class C16519h implements KSYMediaPlayer.OnAudioPCMListener {
        public C16519h() {
        }

        @Override // com.ksyun.media.player.KSYMediaPlayer.OnAudioPCMListener
        public void onAudioPCMAvailable(IMediaPlayer mp2, ByteBuffer buffer, long timestamp, int channels, int samplerate, int fmt) {
            C6335d.m22919d().mo22905d("LiveReplay", "onAudioPCMAvailable timestamp " + timestamp + " channels: " + channels + " samplerate: " + samplerate + " fmt: " + fmt);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$i */
    public class ViewOnClickListenerC16520i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f58986a;

        public ViewOnClickListenerC16520i(final String val$puid) {
            this.f58986a = val$puid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LiveReplay.this.m64127o1(this.f58986a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$j */
    public class ViewOnClickListenerC16521j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f58988a;

        public ViewOnClickListenerC16521j(final String val$puid) {
            this.f58988a = val$puid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LiveReplay.this.m64127o1(this.f58988a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$k */
    public class ViewOnClickListenerC16522k implements View.OnClickListener {
        public ViewOnClickListenerC16522k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LiveReplay.this.m64163N0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$l */
    public class RunnableC16523l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16523l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C16632g.m64641a().m64657l() && !LiveReplay.this.f58971r) {
                try {
                    if (C16632g.m64641a().m64656k()) {
                        if (!C16632g.m64641a().m64658m()) {
                            LiveReplay.this.m64130p1(C16632g.m64641a().m64647b().getDataSource());
                        } else {
                            C16632g.m64641a().m64647b().reload(C16632g.m64641a().m64647b().getDataSource(), false);
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } else {
                LiveReplay.this.f58957d.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$m */
    public class RunnableC16524m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16524m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveReplay.this.m64070N1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$n */
    public class C16525n extends C16681p3 {
        public C16525n() {
        }

        @Override // com.chaoxing.mobile.live.C16681p3, com.chaoxing.mobile.live.InterfaceC16676o3
        /* renamed from: V */
        public boolean mo64184V() {
            return LiveReplay.this.f58945U != 0;
        }

        @Override // com.chaoxing.mobile.live.C16681p3, com.chaoxing.mobile.live.InterfaceC16676o3
        /* renamed from: W */
        public void mo64185W(String speed) {
            super.mo64185W(speed);
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64643B(speed);
                C16632g.m64641a().m64647b().setSpeed(Float.parseFloat(speed));
            }
        }

        @Override // com.chaoxing.mobile.live.C16681p3, com.chaoxing.mobile.live.InterfaceC16676o3
        /* renamed from: X */
        public void mo63941X(boolean isChecked) {
            super.mo63941X(isChecked);
            C16632g.m64641a().m64663r(isChecked);
            if (isChecked) {
                LiveReplay.this.f58959f.getDanmakuProxy().m64746q();
            } else {
                LiveReplay.this.f58959f.getDanmakuProxy().m64736f();
            }
        }

        @Override // com.chaoxing.mobile.live.C16681p3, com.chaoxing.mobile.live.InterfaceC16676o3
        /* renamed from: a */
        public void mo63942a() {
            super.mo63942a();
            if (LiveReplay.this.f58947V0 != null) {
                LiveReplay.this.f58947V0.m64911e();
            }
            LiveReplay liveReplay = LiveReplay.this;
            liveReplay.m64075Q0(true, liveReplay.f58965l.getLiveId());
        }

        @Override // com.chaoxing.mobile.live.C16681p3, com.chaoxing.mobile.live.InterfaceC16676o3
        public void onClose() {
            super.onClose();
            if (LiveReplay.this.f58947V0 != null) {
                LiveReplay.this.f58947V0.m64911e();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$o */
    public class C16526o implements Observer<C32518b<String>> {
        public C16526o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse != null && stringApiResponse.m132376g()) {
                try {
                    int i11 = new JSONObject(stringApiResponse.f125855c).getInt("liveId");
                    LiveReplay.this.m64047E1("live" + i11);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$p */
    public class C16527p implements Observer<C32518b<String>> {
        public C16527p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            long jIntValue;
            if (stringApiResponse == null) {
                if (LiveReplay.this.f58941Q) {
                    long jM64560a = C16604a4.m64560a(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId());
                    if (C16604a4.m64562c(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId())) {
                        LiveReplay.this.f58950X0.set(LiveReplay.this.f58954b0);
                    } else {
                        AtomicLong atomicLong = LiveReplay.this.f58950X0;
                        if (jM64560a <= 0) {
                            jM64560a = LiveReplay.this.f58954b0;
                        }
                        atomicLong.set(jM64560a);
                    }
                }
                LiveReplay.this.m64133q1();
                return;
            }
            try {
                if (!stringApiResponse.m132376g()) {
                    if (stringApiResponse.m132373d()) {
                        if (LiveReplay.this.f58941Q) {
                            long jM64560a2 = C16604a4.m64560a(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId());
                            if (C16604a4.m64562c(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId())) {
                                LiveReplay.this.f58950X0.set(LiveReplay.this.f58954b0);
                            } else {
                                AtomicLong atomicLong2 = LiveReplay.this.f58950X0;
                                if (jM64560a2 <= 0) {
                                    jM64560a2 = LiveReplay.this.f58954b0;
                                }
                                atomicLong2.set(jM64560a2);
                            }
                        }
                        LiveReplay.this.m64133q1();
                        return;
                    }
                    return;
                }
                try {
                    jIntValue = ((Integer) new JSONObject(C26117w.m106865q(stringApiResponse.f125855c) ? "" : stringApiResponse.f125855c).get("videoStartTime")).intValue() * 1000;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    if (LiveReplay.this.f58941Q) {
                        long jM64560a3 = C16604a4.m64560a(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId());
                        if (C16604a4.m64562c(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId())) {
                            LiveReplay.this.f58950X0.set(LiveReplay.this.f58954b0 > 0 ? LiveReplay.this.f58954b0 : 0L);
                        } else if (jM64560a3 > 0) {
                            LiveReplay.this.f58950X0.set(jM64560a3);
                        } else if (LiveReplay.this.f58954b0 <= 0) {
                            LiveReplay.this.f58950X0.set(0L);
                        }
                    } else {
                        LiveReplay.this.f58950X0.set(0L);
                    }
                }
                if (LiveReplay.this.f58941Q) {
                    long jM64560a4 = C16604a4.m64560a(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId());
                    if (C16604a4.m64562c(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId())) {
                        AtomicLong atomicLong3 = LiveReplay.this.f58950X0;
                        if (LiveReplay.this.f58954b0 > 0) {
                            jIntValue = LiveReplay.this.f58954b0;
                        }
                        atomicLong3.set(jIntValue);
                    } else if (jM64560a4 > 0) {
                        LiveReplay.this.f58950X0.set(jM64560a4);
                    } else if (LiveReplay.this.f58954b0 > 0) {
                        LiveReplay.this.f58950X0.set(LiveReplay.this.f58954b0);
                    } else {
                        LiveReplay.this.f58950X0.set(jIntValue);
                    }
                } else {
                    LiveReplay.this.f58950X0.set(jIntValue);
                }
                LiveReplay.this.m64133q1();
            } catch (Throwable th2) {
                if (LiveReplay.this.f58941Q) {
                    long jM64560a5 = C16604a4.m64560a(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId());
                    if (C16604a4.m64562c(LiveReplay.this.getContext(), LiveReplay.this.f58965l.getLiveId())) {
                        LiveReplay.this.f58950X0.set(LiveReplay.this.f58954b0 > 0 ? LiveReplay.this.f58954b0 : 0L);
                    } else if (jM64560a5 > 0) {
                        LiveReplay.this.f58950X0.set(jM64560a5);
                    } else if (LiveReplay.this.f58954b0 > 0) {
                        LiveReplay.this.f58950X0.set(LiveReplay.this.f58954b0);
                    } else {
                        LiveReplay.this.f58950X0.set(0L);
                    }
                } else {
                    LiveReplay.this.f58950X0.set(0L);
                }
                LiveReplay.this.m64133q1();
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$q */
    public class C16528q implements InterfaceC39534f<ResponseBody> {
        public C16528q() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> apiResponse, Throwable t11) {
            C16632g.m64641a().m64668w(false);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            C16632g.m64641a().m64668w(response.m160417g());
            if (response.m160417g()) {
                EventBus.getDefault().post(new C39268c(LiveReplay.this.f58965l));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$r */
    public class ViewOnTouchListenerC16529r implements View.OnTouchListener {
        public ViewOnTouchListenerC16529r() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View v11, MotionEvent event) {
            return !LiveReplay.this.m64170f1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$s */
    public class C16530s implements InterfaceC37709f.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.live.LiveReplay$s$a */
        public class a implements LiveReportView.InterfaceC16549c {

            /* renamed from: a */
            public final /* synthetic */ AbstractC37394d f58997a;

            public a(final AbstractC37394d val$danmaku) {
                this.f58997a = val$danmaku;
            }

            @Override // com.chaoxing.mobile.live.LiveReportView.InterfaceC16549c
            /* renamed from: a */
            public void mo63947a() {
                LiveReplay.this.f58928E = true;
                LiveReplay.this.m64075Q0(false, this.f58997a);
                LiveReplay.this.f58961h.setVisibility(8);
            }
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: c */
        public boolean mo63946c(InterfaceC37403m danmakus) {
            return false;
        }

        public C16530s() {
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: a */
        public boolean mo63944a(InterfaceC37709f view) {
            LiveReplay.this.m64163N0();
            return false;
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: b */
        public boolean mo63945b(InterfaceC37403m danmakus) {
            AbstractC37394d abstractC37394dLast;
            if (LiveReplay.this.f58969p == WindowStyle.LARGE && (abstractC37394dLast = danmakus.last()) != null) {
                Object objM153638j = abstractC37394dLast.m153638j(1);
                if (!(objM153638j instanceof DanmakuTagModel) || AccountManager.m97946E().m97969F().getUid().equals(String.valueOf(((DanmakuTagModel) objM153638j).getSendUid()))) {
                    return true;
                }
                LiveReplay.this.f58961h.setContent(abstractC37394dLast.f137998c.toString());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(14);
                layoutParams.setMargins(0, (int) (((int) abstractC37394dLast.mo153641m()) + C6514d.m23592a(LiveReplay.this.getContext(), 50.0f)), 0, 0);
                LiveReplay.this.f58961h.setLayoutParams(layoutParams);
                LiveReplay.this.f58961h.setVisibility(0);
                ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setDuration(500L);
                LiveReplay.this.f58961h.setAnimation(scaleAnimation);
                LiveReplay.this.f58961h.startAnimation(scaleAnimation);
                LiveReplay.this.f58928E = false;
                LiveReplay.this.f58961h.setOnReportListener(new a(abstractC37394dLast));
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$t */
    public class C16531t extends C16691r3 {

        /* renamed from: a */
        public float f58999a = 0.0f;

        /* renamed from: b */
        public float f59000b = 0.0f;

        /* renamed from: c */
        public float f59001c = 0.0f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.live.LiveReplay$t$a */
        public class a implements Animation.AnimationListener {
            public a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                LiveReplay.this.f58962i.setVisibility(8);
                LiveReplay.this.f58963j.setVisibility(8);
                LiveReplay.this.f58964k.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        public C16531t() {
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: C */
        public void mo63931C() {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            super.mo63931C();
            LiveReplay.this.m64064L0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: D */
        public void mo63932D() {
            TextureView textureView = LiveReplay.this.f58953b;
            float width = textureView.getWidth();
            float height = textureView.getHeight();
            if (width == 0.0f || height == 0.0f) {
                return;
            }
            View view = (View) textureView.getParent();
            float width2 = view.getWidth();
            float height2 = view.getHeight();
            float rotation = (textureView.getRotation() + 90.0f) % 360.0f;
            textureView.setRotation(rotation);
            float fMin = (rotation == 90.0f || rotation == 270.0f) ? Math.min(width2 / height, height2 / width) : Math.min(width2 / width, height2 / height);
            textureView.setScaleX(fMin);
            textureView.setScaleY(fMin);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: c */
        public void mo63937c() {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            super.mo63937c();
            LiveReplay.this.m64080T0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: A */
        public void mo63929A(float percent) throws Resources.NotFoundException {
            int i11;
            super.mo63929A(percent);
            float f11 = this.f59000b;
            float f12 = this.f59001c;
            float f13 = f11 + (percent * f12 * 1.7f);
            this.f59000b = f13;
            if (f13 > f12) {
                this.f59000b = f12;
            }
            if (this.f59000b < 0.0f) {
                this.f59000b = 0.0f;
            }
            LiveReplay.this.f58930G.setStreamVolume(3, (int) this.f59000b, 0);
            LiveReplay.this.f58963j.setVolume((int) ((this.f59000b / this.f59001c) * 100.0f));
            LiveVolumeView liveVolumeView = LiveReplay.this.f58963j;
            if (this.f59000b <= 0.0f) {
                i11 = C24946R.drawable.video_volume_icon_mute;
            } else {
                i11 = C24946R.drawable.video_volume_icon;
            }
            liveVolumeView.setVolumeImage(i11);
            if (LiveReplay.this.f58963j.getVisibility() != 0) {
                LiveReplay.this.f58963j.setVisibility(0);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(LiveReplay.this.getContext(), R.anim.fade_in);
                animationLoadAnimation.setDuration(300L);
                LiveReplay.this.f58963j.startAnimation(animationLoadAnimation);
            }
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: B */
        public void mo63930B(float percent) throws Resources.NotFoundException {
            super.mo63930B(percent);
            float f11 = ((Activity) LiveReplay.this.getContext()).getWindow().getAttributes().screenBrightness;
            if (f11 <= 0.0f) {
                f11 = 0.5f;
            } else if (f11 < 0.01f) {
                f11 = 0.01f;
            }
            WindowManager.LayoutParams attributes = ((Activity) LiveReplay.this.getContext()).getWindow().getAttributes();
            float f12 = f11 + percent;
            attributes.screenBrightness = f12;
            if (f12 > 1.0f) {
                attributes.screenBrightness = 1.0f;
            } else if (f12 < 0.01f) {
                attributes.screenBrightness = 0.01f;
            }
            LiveReplay.this.f58962i.setBrightness((int) (attributes.screenBrightness * 100.0f));
            if (LiveReplay.this.f58962i.getVisibility() != 0) {
                LiveReplay.this.f58962i.setVisibility(0);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(LiveReplay.this.getContext(), R.anim.fade_in);
                animationLoadAnimation.setDuration(300L);
                LiveReplay.this.f58962i.startAnimation(animationLoadAnimation);
            }
            ((Activity) LiveReplay.this.getContext()).getWindow().setAttributes(attributes);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: E */
        public void mo63933E() {
            super.mo63933E();
            float streamVolume = LiveReplay.this.f58930G.getStreamVolume(3);
            this.f58999a = streamVolume;
            this.f59000b = streamVolume;
            this.f59001c = LiveReplay.this.f58930G.getStreamMaxVolume(3);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: F */
        public void mo63934F() {
            super.mo63934F();
            LiveReplay.this.m64061K0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: G */
        public void mo63935G() {
            super.mo63935G();
            LiveReplay.this.m64067M0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: H */
        public void mo64188H() throws IllegalStateException {
            super.mo64188H();
            LiveReplay.this.m64164O0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: I */
        public void mo63936I() {
            super.mo63936I();
            LiveReplay.this.m64078S0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: a */
        public void mo64189a() {
            super.mo64189a();
            LiveReplay.this.m64167R0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: b */
        public void mo64190b() {
            super.mo64190b();
            LiveReplay.this.m64165P0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        public void onBack() throws IllegalStateException {
            super.onBack();
            LiveReplay.this.m64053H0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        public void onPlay() throws IllegalStateException {
            super.onPlay();
            LiveReplay.this.m64164O0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        public void onProgress(float percent) throws IllegalStateException, Resources.NotFoundException {
            int i11;
            super.onProgress(percent);
            if (C16632g.m64641a().m64659n() && C16632g.m64641a().m64656k()) {
                long currentPosition = C16632g.m64641a().m64647b().getCurrentPosition();
                long duration = C16632g.m64641a().m64647b().getDuration();
                long j11 = currentPosition + ((long) ((percent * duration) / 7.0d));
                if (j11 > duration) {
                    j11 = duration;
                }
                if (j11 < 0) {
                    j11 = 0;
                }
                C16632g.m64641a().m64647b().seekTo(j11, true);
                LiveReplay.this.setVideoProgress((int) j11);
                LiveReplay.this.f58959f.getDanmakuProxy().m64744o(j11);
                LiveReplay.this.f58964k.setCurrentTime(C16636g3.m64673a(j11));
                LiveReplay.this.f58964k.setTotalTime(" / " + C16636g3.m64673a(duration));
                LiveProgressView liveProgressView = LiveReplay.this.f58964k;
                if (percent > 0.0f) {
                    i11 = C24946R.drawable.video_forward_icon;
                } else {
                    i11 = C24946R.drawable.video_backward_icon;
                }
                liveProgressView.setProgressImage(i11);
                if (LiveReplay.this.f58964k.getVisibility() != 0) {
                    LiveReplay.this.f58964k.setVisibility(0);
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(LiveReplay.this.getContext(), R.anim.fade_in);
                    animationLoadAnimation.setDuration(300L);
                    LiveReplay.this.f58964k.startAnimation(animationLoadAnimation);
                }
            }
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: w */
        public void mo63938w() {
            super.mo63938w();
            LiveReplay.this.m64082U0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: x */
        public void mo64191x() {
            super.mo64191x();
            LiveReplay.this.m64162J0();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: y */
        public void mo63939y() throws Resources.NotFoundException {
            super.mo63939y();
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(LiveReplay.this.getContext(), R.anim.fade_out);
            animationLoadAnimation.setDuration(300L);
            animationLoadAnimation.setAnimationListener(new a());
            if (LiveReplay.this.f58962i.getVisibility() == 0) {
                LiveReplay.this.f58962i.startAnimation(animationLoadAnimation);
            }
            if (LiveReplay.this.f58963j.getVisibility() == 0) {
                LiveReplay.this.f58963j.startAnimation(animationLoadAnimation);
            }
            if (LiveReplay.this.f58964k.getVisibility() == 0) {
                LiveReplay.this.f58964k.startAnimation(animationLoadAnimation);
            }
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: z */
        public void mo63940z() {
            super.mo63940z();
            LiveReplay liveReplay = LiveReplay.this;
            liveReplay.m64057I1(liveReplay.f58974u);
            EventBus.getDefault().post(new C33641d());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$u */
    public class C16532u extends LiveChatBaseHeader.C16446b {
        public C16532u() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: d */
        public void mo63565d() {
            super.mo63565d();
            LiveReplay.this.m64057I1(false);
            if (LiveReplay.this.f58975v) {
                LiveReplay.this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_KEYBOARD_HEADER_STATUS);
            } else {
                LiveReplay.this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_LARGE_SCREEN_KEYBOARD_HEADER_STATUS);
            }
            LiveReplay.this.f58960g.m63699T();
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: e */
        public void mo63566e(CharSequence msg) {
            String string;
            super.mo63566e(msg);
            if (WindowStyle.LARGE.equals(LiveReplay.this.f58969p)) {
                LiveReplay.this.f58932I = true;
                if (msg == null) {
                    string = "";
                } else {
                    string = msg.toString();
                }
                if (!C16605b.m64568e(string)) {
                    LiveReplay.this.f58960g.getEditText().setText("");
                    LiveReplay.this.f58960g.m63682E0();
                    if (LiveReplay.this.f58975v) {
                        LiveReplay.this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_DEFAULT_HEADER_STATUS);
                    } else {
                        LiveReplay.this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_LARGE_SCREEN_DEFAULT_HEADER_STATUS);
                    }
                }
                EventBus.getDefault().post(new C33648k(msg));
            }
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: f */
        public void mo63567f() {
            super.mo63567f();
            if (LiveReplay.this.f58975v) {
                LiveReplay.this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_EMOJI_HEADER_STATUS);
            } else {
                LiveReplay.this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_LARGE_SCREEN_EMOJI_HEADER_STATUS);
            }
            LiveReplay.this.f58960g.m63698S();
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: g */
        public void mo63568g(CharSequence cs2) {
            super.mo63568g(cs2);
            if (LiveReplay.this.f58975v) {
                LiveReplay.this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_EDIT_HEADER_STATUS);
            } else {
                LiveReplay.this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_LARGE_SCREEN_EDIT_HEADER_STATUS);
            }
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: h */
        public void mo63569h() {
            super.mo63569h();
            LiveReplay.this.f58933J = !r0.f58933J;
            EventBus.getDefault().post(new C33639b(LiveReplay.this.f58933J));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$v */
    public class C16533v implements LiveStatusView.InterfaceC16556b {
        public C16533v() {
        }

        @Override // com.chaoxing.mobile.live.LiveStatusView.InterfaceC16556b
        public void onFinish() throws IllegalStateException {
            LiveReplay.this.m64056I0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$w */
    public class TextureViewSurfaceTextureListenerC16534w implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC16534w() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            if (LiveReplay.this.f58955c == null) {
                LiveReplay.this.f58955c = new Surface(surfaceTexture);
                if (C16632g.m64641a().m64656k()) {
                    C16632g.m64641a().m64647b().setSurface(LiveReplay.this.f58955c);
                    C16632g.m64641a().m64647b().setVideoScalingMode(1);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().setSurface(null);
            }
            if (LiveReplay.this.f58955c != null) {
                LiveReplay.this.f58955c.release();
                LiveReplay.this.f58955c = null;
                return true;
            }
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            if (C16632g.m64641a().m64656k() && C16632g.m64641a().m64647b().isPlaying()) {
                C16632g.m64641a().m64647b().setVideoScalingMode(1);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$x */
    public class C16535x implements SeekBar.OnSeekBarChangeListener {
        public C16535x() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (fromUser) {
                LiveReplay.this.f58972s = progress;
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) throws IllegalStateException {
            if (LiveReplay.this.m64170f1() && C16632g.m64641a().m64659n()) {
                if (C16632g.m64641a().m64656k()) {
                    C16632g.m64641a().m64647b().seekTo(LiveReplay.this.f58972s, true);
                }
                LiveReplay liveReplay = LiveReplay.this;
                liveReplay.setVideoProgress(liveReplay.f58972s);
                LiveReplay.this.f58959f.getDanmakuProxy().m64744o(LiveReplay.this.f58972s);
                if (!C16632g.m64641a().m64656k() || LiveReplay.this.f58972s < C16632g.m64641a().m64647b().getDuration()) {
                    LiveReplay.this.f58935L = false;
                    return;
                }
                LiveReplay.this.f58935L = true;
                C16632g.m64641a().m64667v(true);
                LiveReplay.this.m64174l1();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$y */
    public class RunnableC16536y implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16536y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveReplay.this.m64158C1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplay$z */
    public class C16537z implements InterfaceC16627f {
        public C16537z() {
        }

        public /* synthetic */ C16537z(LiveReplay liveReplay, ViewOnClickListenerC16522k viewOnClickListenerC16522k) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: o */
        public void mo63951o(int errorCode, int extra) {
            LiveReplay.this.m64177s1();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sarNum, int sarDen) {
            if (width <= 0 || height <= 0) {
                return;
            }
            if (width == C16632g.m64641a().m64650e() && height == C16632g.m64641a().m64649d()) {
                return;
            }
            C16632g.m64641a().m64645D(mp2.getVideoWidth());
            C16632g.m64641a().m64644C(mp2.getVideoHeight());
            if (C16632g.m64641a().m64650e() > 0 && C16632g.m64641a().m64649d() > 0) {
                if (!WindowStyle.LARGE.equals(LiveReplay.this.f58969p)) {
                    LiveReplay.this.m64072O1();
                } else if (C16632g.m64641a().m64650e() > C16632g.m64641a().m64649d()) {
                    LiveReplay.this.m64038A1();
                    if (LiveReplay.this.f58977x != null) {
                        LiveReplay.this.f58977x.mo63739c(LiveReplay.this.f58965l, LiveReplay.this.f58969p, LiveReplay.this.f58951a.getWidth(), LiveReplay.this.f58951a.getHeight());
                    }
                    if (LiveReplay.this.f58977x != null) {
                        LiveReplay.this.f58977x.mo63745i(false, false, true, false);
                    }
                } else {
                    EventBus.getDefault().post(new C33641d());
                    LiveReplay.this.m64038A1();
                    if (LiveReplay.this.f58977x != null) {
                        LiveReplay.this.f58977x.mo63739c(LiveReplay.this.f58965l, LiveReplay.this.f58969p, LiveReplay.this.f58951a.getWidth(), LiveReplay.this.f58951a.getHeight());
                    }
                }
            }
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().setVideoScalingMode(1);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: q */
        public void mo63953q() {
            LiveReplay.this.f58957d.m64311c(C8207R.color.transparent).m64312d(0).m64316h(8).m64315g(8).setVisibility(0);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: r */
        public void mo63954r() {
            LiveReplay.this.f58957d.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: s */
        public void mo63955s() {
            LiveReplay.this.f58957d.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: n */
        public void mo63950n() throws IllegalStateException {
            if (!C16632g.m64641a().m64658m()) {
                LiveReplay.this.m64050F1();
                C16632g.m64641a().m64669x(true);
                LiveReplay.this.m64177s1();
            } else if (!LiveReplay.this.f58935L) {
                LiveReplay.this.f58935L = true;
                C16632g.m64641a().m64667v(true);
                if (C16632g.m64641a().m64656k()) {
                    LiveReplay.this.setVideoProgress((int) C16632g.m64641a().m64647b().getDuration());
                }
                LiveReplay.this.m64174l1();
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onPrepared() throws IllegalStateException {
            C16632g.m64641a().m64671z(true);
            C16632g.m64641a().m64670y(true);
            LiveReplay.this.f58957d.setVisibility(8);
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64645D(C16632g.m64641a().m64647b().getVideoWidth());
                C16632g.m64641a().m64644C(C16632g.m64641a().m64647b().getVideoHeight());
                if (C16632g.m64641a().m64650e() > 0 && C16632g.m64641a().m64649d() > 0) {
                    LiveReplay liveReplay = LiveReplay.this;
                    liveReplay.setWindowStyle(liveReplay.f58969p);
                }
                C6335d.m22919d().mo22907e(C16669n1.f59435a, "Video Width : " + C16632g.m64641a().m64650e() + " Height : " + C16632g.m64641a().m64649d());
                C16632g.m64641a().m64647b().setVideoScalingMode(1);
                C16632g.m64641a().m64647b().start();
                long duration = C16632g.m64641a().m64647b().getDuration();
                if (LiveReplay.this.f58950X0.get() <= 0 || LiveReplay.this.f58950X0.get() >= duration) {
                    LiveReplay.this.setVideoProgress(0);
                    return;
                }
                LiveReplay liveReplay2 = LiveReplay.this;
                liveReplay2.setVideoProgress((int) liveReplay2.f58950X0.get());
                C16632g.m64641a().m64647b().seekTo(LiveReplay.this.f58950X0.get(), true);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: p */
        public void mo63952p() throws IllegalStateException {
            if (C16632g.m64641a().m64656k()) {
                LiveReplay.this.f58957d.m64311c(C8207R.color.transparent).m64312d(0).m64316h(8).m64315g(8).setVisibility(0);
                C16632g.m64641a().m64647b().reload(C16632g.m64641a().m64647b().getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
            }
        }
    }

    public LiveReplay(Context context) {
        super(context);
        this.f58969p = WindowStyle.NORMAL;
        this.f58970q = 640;
        this.f58972s = 0;
        this.f58973t = true;
        this.f58974u = true;
        this.f58979z = new C16537z(this, null);
        this.f58923A = new Handler();
        this.f58924B = new Handler();
        this.f58925C = new Handler();
        this.f58927D = new Handler();
        this.f58928E = true;
        this.f58932I = false;
        this.f58933J = false;
        this.f58934K = new TextureViewSurfaceTextureListenerC16534w();
        this.f58935L = false;
        this.f58936M = new C16535x();
        this.f58937N = new RunnableC16536y();
        this.f58938O = new RunnableC16512a();
        this.f58939P = false;
        this.f58942R = 0.9d;
        this.f58945U = 1;
        this.f58948W = new ServiceConnectionC16513b();
        this.f58956c0 = new RunnableC16517f();
        this.f58926C0 = new C16519h();
        this.f58940P0 = new RunnableC16523l();
        this.f58949W0 = false;
        this.f58950X0 = new AtomicLong();
        m64090Y0();
    }

    /* renamed from: X0 */
    private JSONObject m64088X0(DanmakuTagModel t11) {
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

    /* renamed from: C1 */
    public final void m64158C1() {
        setVideoProgress(-1);
    }

    /* renamed from: w1 */
    public final void m64178w1() {
        m64179x1(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A1 */
    public void m64038A1() {
        this.f58969p = WindowStyle.LARGE;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels - this.f58929F;
        ViewGroup.LayoutParams layoutParams = this.f58951a.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.f58951a.setLayoutParams(layoutParams);
        this.f58951a.invalidate();
        ViewGroup.LayoutParams layoutParams2 = this.f58953b.getLayoutParams();
        float f11 = i12;
        int iM64650e = (int) ((C16632g.m64641a().m64650e() / C16632g.m64641a().m64649d()) * f11);
        if (iM64650e > i11) {
            i12 = (int) (f11 * (i11 / iM64650e));
        } else {
            i11 = iM64650e;
        }
        layoutParams2.width = i11;
        layoutParams2.height = i12;
        this.f58953b.setLayoutParams(layoutParams2);
        if (C16632g.m64641a().m64652g()) {
            this.f58959f.getDanmakuProxy().m64746q();
        } else {
            this.f58959f.getDanmakuProxy().m64736f();
        }
        this.f58961h.setVisibility(this.f58928E ? 8 : 0);
        getRewardCount();
        m64057I1(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E1 */
    public void m64047E1(String sid) {
        try {
            RedPaperParam redPaperParam = new RedPaperParam();
            redPaperParam.setAppid("1");
            redPaperParam.setName(this.f58965l.getViewerName());
            redPaperParam.setDiscription(getContext().getString(C8207R.string.live_reward));
            redPaperParam.setStype("8");
            redPaperParam.setSid(this.f58965l.getStreamName());
            redPaperParam.setLiveInfo(this.f58965l);
            Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setTitle(getContext().getString(C8207R.string.common_reward));
            webViewerParams.setUrl(C21883s.m87342yb());
            webViewerParams.setUseClientTool(2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("category", "12");
            linkedHashMap.put("puid", m64086W0(this.f58965l));
            linkedHashMap.put("sid", sid);
            linkedHashMap.put(Constants.SEND_TYPE_RES, C41243d.m166798a().m107913D(redPaperParam));
            webViewerParams.setPostFields(linkedHashMap);
            intent.putExtra("webViewerParams", webViewerParams);
            getContext().startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public void m64053H0() throws IllegalStateException {
        if (!WindowStyle.LARGE.equals(this.f58969p)) {
            if (!C16632g.m64641a().m64658m() || !C16632g.m64641a().m64657l()) {
                m64056I0();
                return;
            } else {
                if (this.f58977x != null) {
                    this.f58973t = !C33328b.m135101a(getContext());
                    this.f58977x.mo63737a(this.f58965l, this.f58966m);
                    return;
                }
                return;
            }
        }
        if (C16632g.m64641a().m64650e() > C16632g.m64641a().m64649d()) {
            InterfaceC16696s3 interfaceC16696s3 = this.f58977x;
            if (interfaceC16696s3 != null) {
                interfaceC16696s3.mo63745i(true, false, false, false);
                return;
            }
            return;
        }
        InterfaceC16696s3 interfaceC16696s32 = this.f58977x;
        if (interfaceC16696s32 != null) {
            interfaceC16696s32.mo63745i(true, false, false, false);
        }
        setWindowStyle(WindowStyle.NORMAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I1 */
    public void m64057I1(boolean toggle) {
        this.f58923A.removeCallbacks(this.f58938O);
        this.f58974u = !this.f58974u;
        if (!toggle) {
            this.f58959f.m64261b0(8).m64239F(8).m64256W(8).m64250Q(8).m64242I(8).m64259Z(8).m64264e0(8);
            return;
        }
        if (WindowStyle.NORMAL.equals(this.f58969p)) {
            this.f58959f.m64261b0(0).m64239F(0).m64258Y(8).m64247N(0).m64243J(this.f58952a0 ? 0 : 8).m64260a0(0).m64241H(0).m64263d0(0).m64252S(8).m64265f0(0).m64256W(8).m64250Q(8).m64242I(8).m64259Z(C39327a.f143003I ? 0 : 8).m64264e0(8);
        } else if (WindowStyle.LARGE.equals(this.f58969p)) {
            this.f58959f.m64261b0(0).m64239F(0).m64258Y(this.f58939P ? 0 : 8).m64254U(this.f58975v ? C8207R.drawable.live_gray_reward : C8207R.drawable.live_reward).m64243J(this.f58952a0 ? 0 : 8).m64257X(!this.f58975v).m64247N(0).m64260a0(0).m64241H(0).m64263d0(0).m64252S(0).m64248O(this.f58975v ? C8207R.drawable.live_chat_gray_praise : C8207R.drawable.live_chat_praise).m64251R(!this.f58975v).m64265f0(8).m64256W(this.f58939P ? 0 : 8).m64250Q(0).m64242I(0).m64259Z(C39327a.f143003I ? 0 : 8).m64264e0(C39327a.f143003I ? 0 : 8);
        }
        this.f58923A.postDelayed(this.f58938O, 10000L);
    }

    /* renamed from: K1 */
    private void m64062K1() {
        if (!this.f58933J) {
            if (this.f58975v) {
                this.f58960g.m63695Q0(LiveChatView.HeaderStatus.PUSH_CHAT_NOT_FORBIDDEN);
                return;
            } else {
                this.f58960g.m63695Q0(LiveChatView.HeaderStatus.PULL_CHAT_NOT_FORBIDDEN);
                return;
            }
        }
        if (this.f58975v) {
            this.f58960g.m63695Q0(LiveChatView.HeaderStatus.PUSH_CHAT_FORBIDDEN);
        } else {
            this.f58960g.m63695Q0(LiveChatView.HeaderStatus.PULL_CHAT_FORBIDDEN);
            this.f58960g.m63682E0();
        }
    }

    /* renamed from: L1 */
    private void m64065L1(boolean isStartFromFloatView) {
        if (isStartFromFloatView || this.f58965l == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135208e(this.f58965l.getLiveId()).observe((LifecycleOwner) getContext(), new C16516e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m64067M0() {
        C16709v1 c16709v1 = new C16709v1();
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        boolean z11 = displayMetrics.widthPixels > displayMetrics.heightPixels;
        c16709v1.m64809k(z11);
        c16709v1.m64811m(this.f58969p);
        c16709v1.m64812n(LiveType.REPLAY);
        c16709v1.m64810l(C16632g.m64641a().m64648c());
        c16709v1.m64807i(C16632g.m64641a().m64652g());
        c16709v1.m64806h(z11 ? new int[]{(int) ((r1 / 2) + C6514d.m23592a(getContext(), 35.0f)), -1} : WindowStyle.NORMAL == this.f58969p ? new int[]{-1, this.f58970q} : new int[]{-1, (int) (this.f58970q + C6514d.m23592a(getContext(), 25.0f))});
        c16709v1.m64808j(this.f58941Q);
        C16732w1 c16732w1 = new C16732w1(getContext(), c16709v1, new C16525n());
        this.f58947V0 = c16732w1;
        c16732w1.m64912f();
        m64057I1(false);
    }

    /* renamed from: M1 */
    private void m64068M1(boolean isScreenShot) {
        String str = this.f58965l.getStreamName() + "_" + this.f58965l.getVdoid();
        ArrayList<Attachment> arrayList = new ArrayList<>(1);
        arrayList.add(C13449m.m51865z(new Gson().m107913D(this.f58965l), this.f58965l.getLiveTitle()));
        ArrayList<ForwardPictureInfo> arrayList2 = new ArrayList<>();
        if (isScreenShot) {
            ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
            if (C16632g.m64641a().m64656k()) {
                Bitmap screenShot = C16632g.m64641a().m64647b().getScreenShot();
                String strM4697f = C3030c.m4697f("live_screenshot_" + SystemClock.elapsedRealtime());
                C26119y.m106935m0(screenShot, strM4697f);
                forwardPictureInfo.setLocalPath(strM4697f);
                arrayList2.add(forwardPictureInfo);
            }
        }
        if (C7693j.m29267a().m29268b() == null) {
            this.f58978y.m73239u(11, str, arrayList, false, true, true, false, true, arrayList2, C10883e.f36868m0);
        } else {
            C7693j.m29267a().m29268b().mo29270K4(arrayList2, arrayList);
            m64054H1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O1 */
    public void m64072O1() {
        this.f58969p = WindowStyle.NORMAL;
        if (C16632g.m64641a().m64650e() <= 0 || C16632g.m64641a().m64649d() <= 0) {
            ViewGroup.LayoutParams layoutParams = this.f58951a.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = this.f58970q;
            this.f58951a.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f58953b.getLayoutParams();
            int i11 = this.f58970q;
            layoutParams2.width = (int) ((i11 * this.f58967n) / (this.f58968o - this.f58929F));
            layoutParams2.height = i11;
            this.f58953b.setLayoutParams(layoutParams2);
            this.f58953b.setVisibility(0);
            this.f58951a.invalidate();
        } else {
            int iM64650e = (int) (this.f58970q * (C16632g.m64641a().m64650e() / C16632g.m64641a().m64649d()));
            int i12 = this.f58970q;
            int i13 = this.f58967n;
            if (iM64650e > i13) {
                i12 = (int) (i12 * (i13 / iM64650e));
                iM64650e = i13;
            }
            ViewGroup.LayoutParams layoutParams3 = this.f58951a.getLayoutParams();
            layoutParams3.width = -1;
            layoutParams3.height = this.f58970q;
            this.f58951a.setLayoutParams(layoutParams3);
            this.f58951a.invalidate();
            ViewGroup.LayoutParams layoutParams4 = this.f58953b.getLayoutParams();
            layoutParams4.width = iM64650e;
            layoutParams4.height = i12;
            this.f58953b.setLayoutParams(layoutParams4);
            this.f58953b.setVisibility(0);
        }
        this.f58959f.getDanmakuProxy().m64736f();
        this.f58960g.setVisibility(8);
        this.f58928E = true;
        this.f58961h.setVisibility(8);
        m64057I1(true);
        InterfaceC16696s3 interfaceC16696s3 = this.f58977x;
        if (interfaceC16696s3 != null) {
            interfaceC16696s3.mo63739c(this.f58965l, this.f58969p, this.f58951a.getWidth(), this.f58970q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q0 */
    public <T> void m64075Q0(boolean isLiveType, T source) {
        Intent intent = new Intent(getContext(), (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", isLiveType ? "live" : "danmaku");
        if (source instanceof String) {
            bundle.putString("sourceIdstr", String.valueOf(source));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("liveParams", new JSONObject(C41243d.m166798a().m107914E(this.f58965l, LiveParams.class)));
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
                    jSONObject2.putOpt("liveParams", new JSONObject(C41243d.m166798a().m107914E(this.f58965l, LiveParams.class)));
                    jSONObject2.putOpt("message", m64088X0(danmakuTagModel));
                    bundle.putString("sourceContent", jSONObject2.toString());
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
        intent.putExtra("args", bundle);
        getContext().startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public void m64078S0() {
        Intent intent = new Intent(getContext(), (Class<?>) RedPaperListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("byUid", null);
        bundle.putString("byPuid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putInt("category", 12);
        bundle.putString("sid", this.f58965l.getStreamName());
        bundle.putInt("redPaperCount", Integer.parseInt(this.f58959f.getRewardCount().subSequence(0, this.f58959f.getRewardCount().length() - 1).toString()));
        intent.putExtras(bundle);
        getContext().startActivity(intent);
    }

    /* renamed from: V0 */
    private void m64084V0() {
        Attachment attachmentM51838a0 = C13449m.m51838a0(this.f58965l, this.f58966m);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachmentM51838a0);
        C13449m.m51823M(getContext(), sourceData);
    }

    /* renamed from: b1 */
    private void m64096b1() {
        this.f58958e.setOnClickListener(new ViewOnClickListenerC16522k());
        this.f58959f.setOnSeekBarTouchListener(new ViewOnTouchListenerC16529r());
        this.f58959f.setOnSeekBarChangeListener(this.f58936M);
        this.f58959f.getDanmakuProxy().m64745p(new C16530s());
        this.f58959f.setOnLiveOperationListener(new C16531t());
        this.f58960g.setOnLiveChatHeaderListener(new C16532u());
        this.f58953b.setSurfaceTextureListener(this.f58934K);
        this.f58957d.setOnLiveStatusListener(new C16533v());
        C18599q.m73213Q(this);
    }

    /* renamed from: d */
    public static /* synthetic */ void m64100d(LiveReplay liveReplay, boolean z11, C32518b c32518b) {
        if (c32518b != null) {
            liveReplay.getClass();
            if (!c32518b.m132376g() && !c32518b.m132373d()) {
                return;
            }
        }
        liveReplay.f58927D.removeCallbacksAndMessages(null);
        if (z11) {
            return;
        }
        liveReplay.f58927D.postDelayed(new RunnableC16680p2(liveReplay), 30000L);
    }

    /* renamed from: g1 */
    private boolean m64109g1(LiveParams params) {
        return params != null && C26117w.m106852d(m64086W0(params), AccountManager.m97946E().m97969F().getPuid());
    }

    private void getLiveDetail() {
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135220q(this.f58965l.getStreamName(), this.f58965l.getVdoid()).observe((LifecycleOwner) getContext(), new C16514c());
    }

    private String getReplayUrl() {
        if (this.f58965l == null || this.f58965l.getDownUrl() == null) {
            return null;
        }
        return this.f58965l.getDownUrl().getM3u8Url();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p1 */
    public void m64130p1(String dataSource) {
        if (dataSource != null) {
            try {
                if (dataSource.trim().length() == 0 || !C16632g.m64641a().m64656k()) {
                    return;
                }
                C16632g.m64641a().m64664s(dataSource);
                C16632g.m64641a().m64647b().setOnAudioPCMAvailableListener(this.f58926C0);
                C16632g.m64641a().m64647b().prepareAsync();
                C16632g.m64641a().m64669x(true);
                this.f58959f.m64246M(C8207R.drawable.live_replay_pause);
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWindowStyle(WindowStyle style) {
        if (!WindowStyle.LARGE.equals(style)) {
            m64072O1();
        } else {
            EventBus.getDefault().post(new C33641d());
            this.f58923A.postDelayed(new RunnableC16524m(), 200L);
        }
    }

    /* renamed from: t1 */
    private void m64141t1() {
        this.f58923A.removeCallbacksAndMessages(this.f58940P0);
        this.f58971r = false;
        this.f58959f.m64237D("", null, "", null);
        if (this.f58975v) {
            this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_DEFAULT_HEADER_STATUS);
        } else {
            this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_LARGE_SCREEN_DEFAULT_HEADER_STATUS);
            this.f58960g.m63700U().m63602b().m64760i(false).m64761j(false).m64759h(C8207R.drawable.bg_live_chat_input2);
        }
        this.f58957d.setVisibility(8);
    }

    /* renamed from: u1 */
    private void m64144u1(boolean isStartFromFloatView) {
        if (isStartFromFloatView || this.f58965l == null) {
            return;
        }
        String funconfig = this.f58965l.getFunconfig();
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
                ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135214k(Long.parseLong(strOptString2), strOptString3, strOptString4, this.f58965l.getLiveId(), Long.parseLong(strOptString), Long.parseLong(strOptString5)).observe((LifecycleOwner) getContext(), new Observer() { // from class: com.chaoxing.mobile.live.j2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        LiveReplay.m64112i((C32518b) obj);
                    }
                });
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v1 */
    public void m64147v1() {
        if (this.f58965l == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135225v(this.f58965l.getStreamName(), this.f58965l.getVdoid(), AccountManager.m97946E().m97969F().getPuid(), C26117w.m106867s(AccountManager.m97946E().m97969F().getPic()) ? "" : AccountManager.m97946E().m97969F().getPic(), C26117w.m106867s(AccountManager.m97946E().m97969F().getName()) ? "" : AccountManager.m97946E().m97969F().getName(), C16632g.m64641a().m64653h() ? "0" : "1", C26117w.m106867s(this.f58965l.getCourseId()) ? "" : this.f58965l.getCourseId(), C26117w.m106867s(this.f58965l.getFunconfig()) ? "" : this.f58965l.getFunconfig()).observe((LifecycleOwner) getContext(), new C16518g());
    }

    /* renamed from: y1 */
    private void m64154y1(final String puid, String avatar, String anchor) {
        this.f58959f.m64237D(avatar, new ViewOnClickListenerC16520i(puid), anchor, new ViewOnClickListenerC16521j(puid));
    }

    /* renamed from: B1 */
    public void m64157B1() {
        C16732w1 c16732w1 = this.f58947V0;
        if (c16732w1 != null) {
            c16732w1.m64911e();
        }
        m64072O1();
    }

    /* renamed from: D1 */
    public final void m64159D1() {
        if (this.f58965l == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132429a().m135171f(3000L).m135168c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135210g(this.f58965l.getStreamName()).observe((LifecycleOwner) getContext(), new C16527p());
    }

    /* renamed from: J0 */
    public final void m64162J0() {
        this.f58959f.m64261b0(8).m64239F(8).m64256W(8).m64250Q(8).m64242I(8);
        if (this.f58975v) {
            this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_DEFAULT_HEADER_STATUS);
        } else {
            this.f58960g.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_LARGE_SCREEN_DEFAULT_HEADER_STATUS);
        }
        this.f58960g.m63699T();
        this.f58960g.setVisibility(0);
    }

    /* renamed from: N0 */
    public final void m64163N0() {
        this.f58961h.setVisibility(8);
        this.f58960g.setVisibility(8);
        EventBus.getDefault().post(new C33641d());
    }

    /* renamed from: P0 */
    public final void m64165P0() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        this.f58959f.m64266g0(scaleAnimation);
        EventBus.getDefault().post(new C33649l());
    }

    /* renamed from: P1 */
    public final void m64166P1() {
        WindowStyle windowStyle = this.f58969p;
        WindowStyle windowStyle2 = WindowStyle.NORMAL;
        if (windowStyle.equals(windowStyle2)) {
            setWindowStyle(WindowStyle.LARGE);
        } else {
            setWindowStyle(windowStyle2);
        }
    }

    /* renamed from: a1 */
    public final void m64168a1() {
        String funconfig = this.f58965l.getFunconfig();
        if (C26117w.m106865q(funconfig)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(funconfig);
            String strOptString = jSONObject.optString("userId");
            String strOptString2 = jSONObject.optString("classId");
            String strOptString3 = jSONObject.optString("courseId");
            String strOptString4 = jSONObject.optString("rt");
            String strOptString5 = jSONObject.optString("jobId");
            if (C26117w.m106852d(jSONObject.optString("livesetenc"), C33964j.m137169c(strOptString + "_" + strOptString2 + "_" + strOptString3 + "_" + strOptString4 + "_" + strOptString5 + "_Lf2ria0vt2se1t")) && !C26117w.m106865q(strOptString4)) {
                this.f58942R = Double.parseDouble(strOptString4);
            }
            this.f58941Q = Boolean.parseBoolean(jSONObject.optString("isjob", "false"));
            this.f58943S = jSONObject.optInt("isNotDrag", 0);
            this.f58944T = jSONObject.optInt(C28264d.f106600ap, 0);
            this.f58945U = jSONObject.optInt("ds", 1);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d1 */
    public final void m64169d1() {
        this.f58970q = 640;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i11 = displayMetrics.widthPixels;
        this.f58967n = i11;
        this.f58970q = (int) ((i11 * 9.0f) / 16.0f);
    }

    /* renamed from: f1 */
    public final boolean m64170f1() {
        return this.f58943S == 0;
    }

    /* renamed from: h1 */
    public final void m64171h1() {
        if (!this.f58941Q || C16632g.m64641a().m64655j() || this.f58965l == null) {
            return;
        }
        String funconfig = this.f58965l.getFunconfig();
        if (C26117w.m106865q(funconfig)) {
            return;
        }
        try {
            String strOptString = new JSONObject(funconfig).optString("jobFinishedUrl");
            if (C26117w.m106865q(strOptString)) {
                return;
            }
            ((InterfaceC33361a) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC33361a.class)).m135222s(strOptString).mo160392i(new C16528q());
        } catch (JSONException e11) {
            e11.printStackTrace();
            C16632g.m64641a().m64668w(false);
        }
    }

    @Subscribe
    public void initChatForbidden(C33642e event) {
        if (this.f58975v) {
            return;
        }
        this.f58960g.m63700U().m63602b().m64760i(true).m64761j(true).m64762k(true).m64758g().m64759h(C8207R.drawable.bg_live_chat_input);
    }

    /* renamed from: k1 */
    public void m64173k1() {
        if (this.f58976w) {
            getContext().unbindService(this.f58948W);
            this.f58976w = false;
        }
        this.f58959f.getDanmakuProxy().m64742m();
        this.f58923A.removeCallbacksAndMessages(null);
        this.f58925C.removeCallbacksAndMessages(null);
        this.f58924B.removeCallbacksAndMessages(null);
        this.f58927D.removeCallbacksAndMessages(null);
        C16632g.m64641a().m64646E(this.f58979z);
        if (C16632g.m64641a().m64660o()) {
            C16632g.m64641a().m64662q();
        }
        C18599q.m73219f();
    }

    /* renamed from: l1 */
    public void m64174l1() throws IllegalStateException {
        if (this.f58973t && C16632g.m64641a().m64656k() && C16632g.m64641a().m64657l()) {
            C16632g.m64641a().m64647b().pause();
            this.f58971r = true;
        }
        this.f58959f.m64246M(C8207R.drawable.live_replay_start);
        this.f58925C.removeCallbacksAndMessages(null);
        this.f58959f.getDanmakuProxy().m64741l();
    }

    /* renamed from: n1 */
    public void m64176n1(LiveParams liveParams, String subTitle, boolean isStartFromFloatView) throws LiveException {
        if (liveParams == null) {
            C6518a.m23605j(getContext(), C8207R.string.live_params_empty).m23623s();
        }
        this.f58965l = liveParams;
        this.f58966m = subTitle;
        m64168a1();
        this.f58975v = m64109g1(this.f58965l);
        InterfaceC16696s3 interfaceC16696s3 = this.f58977x;
        if (interfaceC16696s3 != null) {
            interfaceC16696s3.mo63745i(true, false, false, false);
        }
        WindowStyle windowStyle = WindowStyle.NORMAL;
        setWindowStyle(windowStyle);
        m64141t1();
        m64154y1(m64086W0(this.f58965l), this.f58965l.getIconUrl(), this.f58965l.getUserName());
        setWindowStyle(windowStyle);
        if (!C16632g.m64641a().m64657l()) {
            this.f58957d.m64311c(C8207R.color.transparent).m64312d(0).m64316h(8).m64315g(8).setVisibility(0);
        }
        if (C16632g.m64641a().m64657l()) {
            if (C16632g.m64641a().m64654i()) {
                this.f58959f.m64246M(C8207R.drawable.live_replay_start);
                this.f58971r = true;
            } else {
                this.f58959f.m64246M(C8207R.drawable.live_replay_pause);
                this.f58971r = false;
            }
            m64158C1();
        }
        getLiveDetail();
        m64178w1();
        m64065L1(isStartFromFloatView);
        m64144u1(isStartFromFloatView);
        getContext().bindService(new Intent(getContext(), (Class<?>) LiveDanmakuService.class), this.f58948W, 1);
        this.f58976w = true;
    }

    /* renamed from: s1 */
    public final void m64177s1() {
        this.f58923A.removeCallbacksAndMessages(this.f58940P0);
        if (!C16632g.m64641a().m64657l() || this.f58971r) {
            return;
        }
        this.f58957d.m64311c(C8207R.color.transparent).m64312d(0).m64316h(8).m64315g(8).setVisibility(0);
        this.f58923A.postDelayed(this.f58940P0, 3000L);
    }

    public void setOnPullListener(InterfaceC16696s3 onPullListener) {
        this.f58977x = onPullListener;
    }

    @Subscribe
    public void updatePraiseCount(C33650m event) {
        this.f58959f.m64249P(event.m136015a());
    }

    @Subscribe
    public void updateVerifiableStatus(C33647j event) {
        this.f58960g.m63695Q0(event.m136013a() ? LiveChatView.HeaderStatus.CHAT_VERIFIABLE : LiveChatView.HeaderStatus.CHAT_NOT_VERIFIABLE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x1 */
    public final void m64179x1(final boolean z11) {
        long j11;
        if (this.f58965l != null && this.f58941Q && C16632g.m64641a().m64656k()) {
            if (z11) {
                j11 = 0;
            } else {
                long jFloor = C16632g.m64641a().m64656k() ? (long) Math.floor(C16632g.m64641a().m64647b().getCurrentPosition() / 1000.0d) : 0L;
                if (jFloor == 0) {
                    this.f58927D.removeCallbacksAndMessages(null);
                    this.f58927D.postDelayed(new RunnableC16680p2(this), 30000L);
                    return;
                }
                j11 = jFloor;
            }
            if (C16632g.m64641a().m64656k()) {
                long jM64560a = C16604a4.m64560a(getContext(), this.f58965l.getLiveId());
                long currentPosition = C16632g.m64641a().m64647b().getCurrentPosition();
                long duration = C16632g.m64641a().m64647b().getDuration();
                if (currentPosition <= jM64560a && currentPosition < duration) {
                    return;
                } else {
                    C16604a4.m64563d(getContext(), this.f58965l.getLiveId(), z11 ? 0L : C16632g.m64641a().m64647b().getCurrentPosition());
                }
            }
            ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135206c(this.f58965l.getLiveId(), this.f58965l.getStreamName(), this.f58965l.getVdoid(), j11, this.f58941Q ? 1 : 0).observe((LifecycleOwner) getContext(), new Observer() { // from class: com.chaoxing.mobile.live.q2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LiveReplay.m64100d(this.f59475a, z11, (C32518b) obj);
                }
            });
        }
    }

    /* renamed from: z1 */
    public void m64180z1() {
        C16732w1 c16732w1 = this.f58947V0;
        if (c16732w1 != null) {
            c16732w1.m64911e();
        }
        m64038A1();
        InterfaceC16696s3 interfaceC16696s3 = this.f58977x;
        if (interfaceC16696s3 != null) {
            interfaceC16696s3.mo63739c(this.f58965l, this.f58969p, this.f58951a.getWidth(), this.f58951a.getHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F1 */
    public void m64050F1() throws IllegalStateException {
        C16632g.m64641a().m64669x(false);
        C16632g.m64641a().m64670y(false);
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().stop();
        }
        setKeepScreenOn(false);
        this.f58959f.m64246M(C8207R.drawable.live_replay_start);
    }

    /* renamed from: H1 */
    private void m64054H1() {
        if (C16632g.m64641a().m64658m() && C16632g.m64641a().m64656k() && C16632g.m64641a().m64647b().isPlaying() && this.f58977x != null) {
            this.f58973t = !C33328b.m135101a(getContext());
            this.f58977x.mo63737a(this.f58965l, this.f58966m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public void m64056I0() throws IllegalStateException {
        if (C16632g.m64641a().m64656k() && C16632g.m64641a().m64657l()) {
            C16604a4.m64563d(getContext(), this.f58965l.getLiveId(), C16632g.m64641a().m64647b().getCurrentPosition());
        }
        m64161G1();
    }

    /* renamed from: J1 */
    private void m64059J1() {
        EventBus.getDefault().unregister(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public void m64061K0() {
        if (!AccountManager.m97946E().m98012c0()) {
            if (C33328b.m135101a(getContext())) {
                m64084V0();
                m64054H1();
            } else if (!C16651j3.m64712f(getContext())) {
                m64084V0();
            } else {
                new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.n2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        LiveReplay liveReplay = this.f59438a;
                        liveReplay.getContext().startActivity(C33328b.m135102b(liveReplay.getContext()));
                    }
                }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.o2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        C16651j3.m64720n(this.f59444a.getContext(), false);
                    }
                }).setCancelable(false).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public void m64064L0() {
        if (C33328b.m135101a(getContext())) {
            m64068M1(true);
        } else if (!C16651j3.m64712f(getContext())) {
            m64068M1(true);
        } else {
            new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.r2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LiveReplay liveReplay = this.f59484a;
                    liveReplay.getContext().startActivity(C33328b.m135102b(liveReplay.getContext()));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.s2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    C16651j3.m64720n(this.f59495a.getContext(), false);
                }
            }).setCancelable(false).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N1 */
    public void m64070N1() {
        if (C16632g.m64641a().m64650e() > C16632g.m64641a().m64649d()) {
            InterfaceC16696s3 interfaceC16696s3 = this.f58977x;
            if (interfaceC16696s3 != null) {
                interfaceC16696s3.mo63745i(false, false, true, false);
                return;
            }
            return;
        }
        InterfaceC16696s3 interfaceC16696s32 = this.f58977x;
        if (interfaceC16696s32 != null) {
            interfaceC16696s32.mo63745i(true, false, false, false);
        }
        m64038A1();
        InterfaceC16696s3 interfaceC16696s33 = this.f58977x;
        if (interfaceC16696s33 != null) {
            interfaceC16696s33.mo63739c(this.f58965l, this.f58969p, this.f58951a.getWidth(), this.f58951a.getHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public void m64080T0() {
        if (C33328b.m135101a(getContext())) {
            m64068M1(false);
        } else if (!C16651j3.m64712f(getContext())) {
            m64068M1(false);
        } else {
            new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.t2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LiveReplay liveReplay = this.f59499a;
                    liveReplay.getContext().startActivity(C33328b.m135102b(liveReplay.getContext()));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.k2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    C16651j3.m64720n(this.f59418a.getContext(), false);
                }
            }).setCancelable(false).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public void m64082U0() {
        m64166P1();
    }

    /* renamed from: W0 */
    private String m64086W0(LiveParams liveParams) {
        if (liveParams.getPuid() == 0) {
            return "";
        }
        return liveParams.getPuid() + "";
    }

    /* renamed from: Y0 */
    private void m64090Y0() {
        m64092Z0();
        m64169d1();
        m64136r1();
        m64104e1();
        m64096b1();
        m64099c1();
    }

    /* renamed from: Z0 */
    private void m64092Z0() {
        this.f58930G = (AudioManager) getContext().getSystemService("audio");
        this.f58929F = C6515e.m23599d(getContext());
        this.f58978y = new C18599q(getContext());
    }

    /* renamed from: c1 */
    private void m64099c1() {
        C16632g.m64641a().m64651f(getContext());
        C16632g.m64641a().m64661p(this.f58979z);
    }

    /* renamed from: e1 */
    private void m64104e1() {
        View.inflate(getContext(), C8207R.layout.view_replay_window, this);
        this.f58958e = (KeyboardLayout) findViewById(C8207R.id.keyboard_layout);
        this.f58951a = findViewById(C8207R.id.player_content);
        this.f58953b = (TextureView) findViewById(C8207R.id.sv_player);
        LiveStatusView liveStatusView = (LiveStatusView) findViewById(C8207R.id.view_status);
        this.f58957d = liveStatusView;
        liveStatusView.setVisibility(8);
        this.f58959f = (LiveReplayOperationLayout) findViewById(C8207R.id.replay_operation);
        this.f58931H = new C16674o1(getContext());
        this.f58959f.getDanmakuProxy().m64739i(5, this.f58931H);
        LiveChatView liveChatView = (LiveChatView) findViewById(C8207R.id.live_chat_view);
        this.f58960g = liveChatView;
        liveChatView.setBackgroundColor(getResources().getColor(C8207R.color.bg_note_linker));
        this.f58960g.setVisibility(8);
        LiveReportView liveReportView = (LiveReportView) findViewById(C8207R.id.view_report);
        this.f58961h = liveReportView;
        liveReportView.setVisibility(8);
        LiveBrightnessView liveBrightnessView = (LiveBrightnessView) findViewById(C8207R.id.brightness);
        this.f58962i = liveBrightnessView;
        liveBrightnessView.setVisibility(8);
        LiveVolumeView liveVolumeView = (LiveVolumeView) findViewById(C8207R.id.volume);
        this.f58963j = liveVolumeView;
        liveVolumeView.setVisibility(8);
        LiveProgressView liveProgressView = (LiveProgressView) findViewById(C8207R.id.progress_view);
        this.f58964k = liveProgressView;
        liveProgressView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getReplayStartJumpTime() {
        if (!C16632g.m64641a().m64657l()) {
            m64159D1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i1 */
    public void m64114i1() throws IllegalStateException {
        m64050F1();
        m64141t1();
        this.f58923A.removeCallbacksAndMessages(null);
        this.f58925C.removeCallbacksAndMessages(null);
        this.f58924B.removeCallbacksAndMessages(null);
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24878u(C8207R.string.live_tip);
        customerDialog.m24883z(C8207R.string.live_deleted);
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.sure, new DialogInterfaceOnClickListenerC16515d());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o1 */
    public void m64127o1(String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            if (C33328b.m135101a(getContext())) {
                C37762k.m155291a(getContext(), null, puid);
                m64054H1();
            } else if (!C16651j3.m64712f(getContext())) {
                C37762k.m155291a(getContext(), null, puid);
            } else {
                new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.l2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        LiveReplay liveReplay = this.f59423a;
                        liveReplay.getContext().startActivity(C33328b.m135102b(liveReplay.getContext()));
                    }
                }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.m2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        C16651j3.m64720n(this.f59428a.getContext(), false);
                    }
                }).setCancelable(false).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q1 */
    public void m64133q1() {
        m64130p1(getReplayUrl());
    }

    /* renamed from: r1 */
    private void m64136r1() {
        EventBus.getDefault().register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVideoProgress(int currentProgress) {
        long currentPosition;
        if (C16632g.m64641a().m64656k()) {
            long duration = C16632g.m64641a().m64647b().getDuration();
            if (currentProgress >= 0) {
                currentPosition = currentProgress;
            } else {
                currentPosition = C16632g.m64641a().m64647b().getCurrentPosition();
            }
            this.f58959f.m64244K((int) duration).m64253T((int) currentPosition).m64240G(C16636g3.m64673a(currentPosition)).m64262c0(C16636g3.m64673a(duration));
            if (currentPosition >= duration) {
                this.f58924B.removeCallbacks(this.f58937N);
                m64179x1(true);
            } else {
                this.f58924B.removeCallbacks(this.f58937N);
                this.f58924B.postDelayed(this.f58937N, 1000L);
            }
            if (currentPosition > 0 && duration > 0 && currentPosition >= duration * this.f58942R) {
                m64171h1();
            }
        }
    }

    /* renamed from: G0 */
    public void m64160G0() throws IllegalStateException {
        m64056I0();
    }

    /* renamed from: G1 */
    public void m64161G1() throws IllegalStateException {
        m64050F1();
        m64141t1();
        this.f58925C.removeCallbacksAndMessages(this.f58956c0);
        if (this.f58977x != null) {
            C16632g.m64641a().m64642A(true);
            this.f58977x.mo63738b(this.f58965l);
        }
    }

    /* renamed from: O0 */
    public final void m64164O0() throws IllegalStateException {
        if (!C16632g.m64641a().m64657l()) {
            if (C16632g.m64641a().m64656k()) {
                m64130p1(C16632g.m64641a().m64647b().getDataSource());
            }
        } else {
            if (this.f58971r) {
                C16632g.m64641a().m64667v(false);
                if (this.f58935L) {
                    this.f58935L = false;
                    if (C16632g.m64641a().m64656k()) {
                        C16632g.m64641a().m64647b().seekTo(0L, true);
                    }
                    setVideoProgress(0);
                } else {
                    m64158C1();
                }
                m64175m1();
                return;
            }
            C16632g.m64641a().m64667v(true);
            m64174l1();
        }
    }

    /* renamed from: R0 */
    public final void m64167R0() {
        if (AccountManager.m97946E().m98012c0() || this.f58965l == null) {
            return;
        }
        if (C26117w.m106867s(this.f58965l.getLiveId())) {
            ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135220q(this.f58965l.getStreamName(), this.f58965l.getVdoid()).observe((LifecycleOwner) getContext(), new C16526o());
            return;
        }
        m64047E1("live" + this.f58965l.getLiveId());
    }

    @Override // com.chaoxing.mobile.note.util.C18599q.m
    /* renamed from: a */
    public void mo63898a() {
        if (C33328b.m135101a(getContext())) {
            m64054H1();
        }
    }

    @Subscribe
    public void closeLive(C33640c event) {
        m64054H1();
    }

    @Override // com.chaoxing.mobile.live.LiveCXIMFragment.InterfaceC16424j0
    public String getDanMuTime() {
        if (C16632g.m64641a().m64656k()) {
            return C16636g3.m64675c(C16632g.m64641a().m64647b().getCurrentPosition());
        }
        return "0";
    }

    /* renamed from: j1 */
    public boolean m64172j1() throws IllegalStateException {
        m64053H0();
        return true;
    }

    /* renamed from: m1 */
    public void m64175m1() throws IllegalStateException {
        if (C16632g.m64641a().m64654i()) {
            return;
        }
        if (C16632g.m64641a().m64656k() && C16632g.m64641a().m64657l()) {
            C16632g.m64641a().m64647b().start();
            this.f58971r = false;
        }
        this.f58959f.m64246M(C8207R.drawable.live_replay_pause);
        this.f58959f.getDanmakuProxy().m64743n();
        m64147v1();
    }

    @Subscribe
    public void onAddDanmakuEvent(C33638a event) {
        CharSequence charSequenceM136005b = event.m136005b();
        String strM136007d = event.m136007d();
        String strM136006c = event.m136006c();
        if (this.f58932I) {
            if (WindowStyle.LARGE.equals(this.f58969p)) {
                AbstractC37394d abstractC37394dM64733c = this.f58959f.getDanmakuProxy().m64733c(charSequenceM136005b);
                DanmakuTagModel danmakuTagModel = new DanmakuTagModel();
                danmakuTagModel.setMessageId(strM136006c);
                danmakuTagModel.setMessage(charSequenceM136005b);
                danmakuTagModel.setSendUid(strM136007d);
                abstractC37394dM64733c.m153623E(1, danmakuTagModel);
                this.f58959f.getDanmakuProxy().m64732b(abstractC37394dM64733c);
            }
            this.f58932I = false;
            return;
        }
        if (isShown() && WindowStyle.LARGE.equals(this.f58969p)) {
            AbstractC37394d abstractC37394dM64733c2 = this.f58959f.getDanmakuProxy().m64733c(event.m136005b());
            DanmakuTagModel danmakuTagModel2 = new DanmakuTagModel();
            danmakuTagModel2.setMessageId(strM136006c);
            danmakuTagModel2.setMessage(charSequenceM136005b);
            danmakuTagModel2.setSendUid(strM136007d);
            abstractC37394dM64733c2.m153623E(1, danmakuTagModel2);
            this.f58959f.getDanmakuProxy().m64732b(abstractC37394dM64733c2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m64059J1();
        super.onDetachedFromWindow();
    }

    @Subscribe
    public void updateChatForbidden(C33644g event) {
        this.f58933J = event.m136010a();
        m64062K1();
    }

    /* renamed from: i */
    public static /* synthetic */ void m64112i(C32518b c32518b) {
    }

    private void getRewardCount() {
    }

    public LiveReplay(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f58969p = WindowStyle.NORMAL;
        this.f58970q = 640;
        this.f58972s = 0;
        this.f58973t = true;
        this.f58974u = true;
        this.f58979z = new C16537z(this, null);
        this.f58923A = new Handler();
        this.f58924B = new Handler();
        this.f58925C = new Handler();
        this.f58927D = new Handler();
        this.f58928E = true;
        this.f58932I = false;
        this.f58933J = false;
        this.f58934K = new TextureViewSurfaceTextureListenerC16534w();
        this.f58935L = false;
        this.f58936M = new C16535x();
        this.f58937N = new RunnableC16536y();
        this.f58938O = new RunnableC16512a();
        this.f58939P = false;
        this.f58942R = 0.9d;
        this.f58945U = 1;
        this.f58948W = new ServiceConnectionC16513b();
        this.f58956c0 = new RunnableC16517f();
        this.f58926C0 = new C16519h();
        this.f58940P0 = new RunnableC16523l();
        this.f58949W0 = false;
        this.f58950X0 = new AtomicLong();
        m64090Y0();
    }

    public LiveReplay(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f58969p = WindowStyle.NORMAL;
        this.f58970q = 640;
        this.f58972s = 0;
        this.f58973t = true;
        this.f58974u = true;
        this.f58979z = new C16537z(this, null);
        this.f58923A = new Handler();
        this.f58924B = new Handler();
        this.f58925C = new Handler();
        this.f58927D = new Handler();
        this.f58928E = true;
        this.f58932I = false;
        this.f58933J = false;
        this.f58934K = new TextureViewSurfaceTextureListenerC16534w();
        this.f58935L = false;
        this.f58936M = new C16535x();
        this.f58937N = new RunnableC16536y();
        this.f58938O = new RunnableC16512a();
        this.f58939P = false;
        this.f58942R = 0.9d;
        this.f58945U = 1;
        this.f58948W = new ServiceConnectionC16513b();
        this.f58956c0 = new RunnableC16517f();
        this.f58926C0 = new C16519h();
        this.f58940P0 = new RunnableC16523l();
        this.f58949W0 = false;
        this.f58950X0 = new AtomicLong();
        m64090Y0();
    }
}
