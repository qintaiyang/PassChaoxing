package com.chaoxing.video.player;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.video.database.SSVideoLocalVideoBean;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoPlayRecordInfo;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.download.C24893f;
import com.chaoxing.video.download.FileDownloadService;
import com.chaoxing.video.download.FileService;
import com.chaoxing.video.player.AbstractC24940j;
import com.chaoxing.video.player.C24942l;
import com.chaoxing.video.player.C24944n;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ht.C33691f;
import ht.C33692g;
import ht.C33693h;
import ht.C33694i;
import ht.C33695j;
import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import mt.C37816f;
import p694jt.AbstractC35199a;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BaseSSVideoPlayer extends DefaultFragmentActivity implements C24942l.b, SurfaceHolder.Callback, AbstractC24940j.b {

    /* renamed from: B1 */
    public static String f94834B1 = "https://learn.chaoxing.com/apis/scribe/getScribeVideoItems?dxid=%s&cpage=1&pagesize=2147483647&type=android";

    /* renamed from: C1 */
    public static final int f94835C1 = 5000;

    /* renamed from: D1 */
    public static final int f94836D1 = 0;

    /* renamed from: E1 */
    public static final int f94837E1 = 1;

    /* renamed from: F1 */
    public static final int f94838F1 = 2;

    /* renamed from: G1 */
    public static final int f94839G1 = 1000;

    /* renamed from: H1 */
    public static final int f94840H1 = 10000;

    /* renamed from: A */
    public int f94841A;

    /* renamed from: A1 */
    public int f94842A1;

    /* renamed from: B */
    public int f94843B;

    /* renamed from: C0 */
    public String f94845C0;

    /* renamed from: E */
    public String f94847E;

    /* renamed from: F */
    public String f94848F;

    /* renamed from: G */
    public int f94849G;

    /* renamed from: H */
    public int f94850H;

    /* renamed from: I */
    public View f94851I;

    /* renamed from: J */
    public RelativeLayout f94852J;

    /* renamed from: L */
    public List<SSVideoPlayListBean> f94854L;

    /* renamed from: M */
    public int f94855M;

    /* renamed from: N */
    public int f94856N;

    /* renamed from: O */
    public int f94857O;

    /* renamed from: Q */
    public int f94860Q;

    /* renamed from: Y */
    public HandlerC24927j f94871Y;

    /* renamed from: Z */
    public C24942l f94873Z;

    /* renamed from: a0 */
    public C33693h f94876a0;

    /* renamed from: a1 */
    public C24944n f94877a1;

    /* renamed from: b */
    public Context f94878b;

    /* renamed from: b0 */
    public C33692g f94879b0;

    /* renamed from: b1 */
    public C33694i f94880b1;

    /* renamed from: c */
    public TextView f94881c;

    /* renamed from: c0 */
    public C33695j f94882c0;

    /* renamed from: c1 */
    public View f94883c1;

    /* renamed from: d */
    public TextView f94884d;

    /* renamed from: d1 */
    public ImageButton f94885d1;

    /* renamed from: e */
    public TextView f94886e;

    /* renamed from: e1 */
    public ImageButton f94887e1;

    /* renamed from: f */
    public Button f94888f;

    /* renamed from: f1 */
    public ImageButton f94889f1;

    /* renamed from: g */
    public Button f94890g;

    /* renamed from: g1 */
    public View f94891g1;

    /* renamed from: h */
    public Button f94892h;

    /* renamed from: h1 */
    public View f94893h1;

    /* renamed from: i */
    public ImageButton f94894i;

    /* renamed from: i1 */
    public View f94895i1;

    /* renamed from: j */
    public ImageButton f94896j;

    /* renamed from: j1 */
    public View f94897j1;

    /* renamed from: k */
    public ImageView f94898k;

    /* renamed from: k1 */
    public TextView f94899k1;

    /* renamed from: l */
    public SurfaceView f94900l;

    /* renamed from: l1 */
    public GridView f94901l1;

    /* renamed from: m */
    public View f94902m;

    /* renamed from: m1 */
    public C24945o f94903m1;

    /* renamed from: n */
    public SeekBar f94904n;

    /* renamed from: n1 */
    public boolean f94905n1;

    /* renamed from: o */
    public SeekBar f94906o;

    /* renamed from: o1 */
    public boolean f94907o1;

    /* renamed from: p */
    public SurfaceHolder f94908p;

    /* renamed from: p1 */
    public FileDownloadService.BinderC24884b f94909p1;

    /* renamed from: q */
    public ImageButton f94910q;

    /* renamed from: q1 */
    public C33691f f94911q1;

    /* renamed from: r */
    public RelativeLayout f94912r;

    /* renamed from: r1 */
    public ServiceConnectionC24923f f94913r1;

    /* renamed from: s */
    public ImageButton f94914s;

    /* renamed from: t */
    public RelativeLayout f94916t;

    /* renamed from: u */
    public GridView f94918u;

    /* renamed from: u1 */
    public Button f94919u1;

    /* renamed from: v1 */
    public boolean f94921v1;

    /* renamed from: w1 */
    public TextView f94923w1;

    /* renamed from: y1 */
    public long f94927y1;

    /* renamed from: z */
    public AudioManager f94928z;

    /* renamed from: z1 */
    public int f94929z1;

    /* renamed from: a */
    public final String f94875a = SsvideoPlayerActivity.class.getSimpleName();

    /* renamed from: v */
    public boolean f94920v = true;

    /* renamed from: w */
    public boolean f94922w = false;

    /* renamed from: x */
    public boolean f94924x = false;

    /* renamed from: y */
    public boolean f94926y = false;

    /* renamed from: C */
    public int f94844C = 50;

    /* renamed from: D */
    public int f94846D = 0;

    /* renamed from: K */
    public SSVideoPlayListBean f94853K = null;

    /* renamed from: P */
    public boolean f94858P = true;

    /* renamed from: R */
    public boolean f94861R = false;

    /* renamed from: S */
    public boolean f94862S = false;

    /* renamed from: T */
    public boolean f94863T = false;

    /* renamed from: U */
    public boolean f94864U = false;

    /* renamed from: V */
    public VideoSeriesInfo f94865V = null;

    /* renamed from: W */
    public Intent f94867W = null;

    /* renamed from: X */
    public Bundle f94869X = null;

    /* renamed from: P0 */
    public Animation f94859P0 = null;

    /* renamed from: V0 */
    public Animation f94866V0 = null;

    /* renamed from: W0 */
    public Animation f94868W0 = null;

    /* renamed from: X0 */
    public Animation f94870X0 = null;

    /* renamed from: Y0 */
    public Animation f94872Y0 = null;

    /* renamed from: Z0 */
    public Animation f94874Z0 = null;

    /* renamed from: s1 */
    public int f94915s1 = 0;

    /* renamed from: t1 */
    public boolean f94917t1 = false;

    /* renamed from: x1 */
    public C24944n.b f94925x1 = new C24918a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$a */
    public class C24918a implements C24944n.b {
        public C24918a() {
        }

        @Override // com.chaoxing.video.player.C24944n.b
        /* renamed from: a */
        public boolean mo101852a(int position) {
            int i11 = position + 1;
            BaseSSVideoPlayer baseSSVideoPlayer = BaseSSVideoPlayer.this;
            if (i11 == baseSSVideoPlayer.f94856N) {
                return false;
            }
            if (i11 > baseSSVideoPlayer.f94857O && !baseSSVideoPlayer.f94858P) {
                return false;
            }
            baseSSVideoPlayer.f94856N = i11;
            baseSSVideoPlayer.f94853K = baseSSVideoPlayer.f94854L.get(position);
            BaseSSVideoPlayer baseSSVideoPlayer2 = BaseSSVideoPlayer.this;
            String strM102021V5 = baseSSVideoPlayer2.m102021V5(baseSSVideoPlayer2.f94853K);
            BaseSSVideoPlayer baseSSVideoPlayer3 = BaseSSVideoPlayer.this;
            baseSSVideoPlayer3.f94853K.setStrAbstract(baseSSVideoPlayer3.f94865V.abstracts);
            BaseSSVideoPlayer.this.m102038q6();
            BaseSSVideoPlayer.this.f94873Z.m102175r();
            BaseSSVideoPlayer.this.m102036o6(strM102021V5);
            C6335d.m22919d().mo22909i(BaseSSVideoPlayer.this.f94875a, "episode button clicked " + (BaseSSVideoPlayer.this.f94856N - 1));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$b */
    public class AnimationAnimationListenerC24919b implements Animation.AnimationListener {
        public AnimationAnimationListenerC24919b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            BaseSSVideoPlayer.this.f94891g1.clearAnimation();
            BaseSSVideoPlayer.this.f94905n1 = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            BaseSSVideoPlayer.this.f94891g1.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$c */
    public class AnimationAnimationListenerC24920c implements Animation.AnimationListener {
        public AnimationAnimationListenerC24920c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            BaseSSVideoPlayer.this.f94891g1.setVisibility(8);
            BaseSSVideoPlayer.this.f94891g1.clearAnimation();
            BaseSSVideoPlayer.this.f94905n1 = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$d */
    public class AnimationAnimationListenerC24921d implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ int f94933a;

        public AnimationAnimationListenerC24921d(final int val$deltaX) {
            this.f94933a = val$deltaX;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) BaseSSVideoPlayer.this.f94883c1.getLayoutParams();
            layoutParams.rightMargin += this.f94933a;
            BaseSSVideoPlayer.this.f94883c1.setLayoutParams(layoutParams);
            BaseSSVideoPlayer.this.f94883c1.clearAnimation();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$e */
    public class AnimationAnimationListenerC24922e implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ int f94935a;

        public AnimationAnimationListenerC24922e(final int val$deltaX) {
            this.f94935a = val$deltaX;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) BaseSSVideoPlayer.this.f94883c1.getLayoutParams();
            layoutParams.rightMargin -= this.f94935a;
            BaseSSVideoPlayer.this.f94883c1.setLayoutParams(layoutParams);
            BaseSSVideoPlayer.this.f94883c1.clearAnimation();
            BaseSSVideoPlayer.this.m102026b6();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$f */
    public class ServiceConnectionC24923f implements ServiceConnection {
        public ServiceConnectionC24923f() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            BaseSSVideoPlayer.this.f94909p1 = (FileDownloadService.BinderC24884b) service;
            BaseSSVideoPlayer.this.f94903m1.m102202k(BaseSSVideoPlayer.this.f94909p1);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$g */
    public class ViewOnClickListenerC24924g implements View.OnClickListener {
        public ViewOnClickListenerC24924g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C25727R.id.video_ib_play_pause) {
                if (BaseSSVideoPlayer.this.f94873Z.m102170m()) {
                    BaseSSVideoPlayer.this.m102013J5();
                } else {
                    BaseSSVideoPlayer.this.m102014K5();
                }
            } else {
                if (id2 == C25727R.id.video_ib_volume_switch) {
                    BaseSSVideoPlayer.this.f94920v = !r5.f94920v;
                    if (BaseSSVideoPlayer.this.f94920v) {
                        BaseSSVideoPlayer.this.f94896j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
                        BaseSSVideoPlayer.this.f94928z.setStreamVolume(3, (BaseSSVideoPlayer.this.f94841A * BaseSSVideoPlayer.this.f94844C) / 100, 0);
                    } else {
                        BaseSSVideoPlayer.this.f94896j.setBackgroundResource(C25727R.drawable.video_view_volume_switch_mute);
                        BaseSSVideoPlayer.this.f94928z.setStreamVolume(3, 0, 0);
                    }
                } else if (id2 == C25727R.id.video_ib_download) {
                    BaseSSVideoPlayer.this.m102015L5(BaseSSVideoPlayer.this.f94853K.getStrVideoRemoteUrl());
                } else if (id2 == C25727R.id.iv_screen_paly) {
                    BaseSSVideoPlayer.this.m102012I5();
                } else if (id2 == C25727R.id.video_list_btn) {
                    if (BaseSSVideoPlayer.this.f94916t.getVisibility() == 8) {
                        BaseSSVideoPlayer.this.f94916t.setVisibility(0);
                        BaseSSVideoPlayer.this.f94910q.setBackgroundResource(C25727R.drawable.media_list_btn_press);
                        BaseSSVideoPlayer.this.f94871Y.removeMessages(2);
                    } else {
                        BaseSSVideoPlayer.this.f94916t.setVisibility(8);
                        BaseSSVideoPlayer.this.f94910q.setBackgroundResource(C25727R.drawable.media_list_btn_normal);
                        BaseSSVideoPlayer.this.f94871Y.sendEmptyMessageDelayed(2, 5000L);
                    }
                } else if (id2 != C25727R.id.video_relativeLayout_toolbar) {
                    if (id2 == C25727R.id.ibtnMenuSummary) {
                        if (BaseSSVideoPlayer.this.f94905n1) {
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        if ((BaseSSVideoPlayer.this.f94885d1.isSelected() && BaseSSVideoPlayer.this.f94907o1) || !BaseSSVideoPlayer.this.f94907o1) {
                            BaseSSVideoPlayer baseSSVideoPlayer = BaseSSVideoPlayer.this;
                            baseSSVideoPlayer.m102008B6(baseSSVideoPlayer.f94907o1 = !baseSSVideoPlayer.f94907o1);
                        }
                        BaseSSVideoPlayer.this.m102030g6();
                    } else if (id2 == C25727R.id.ibtnMenuCatalog) {
                        if (BaseSSVideoPlayer.this.f94905n1) {
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        if ((BaseSSVideoPlayer.this.f94887e1.isSelected() && BaseSSVideoPlayer.this.f94907o1) || !BaseSSVideoPlayer.this.f94907o1) {
                            BaseSSVideoPlayer baseSSVideoPlayer2 = BaseSSVideoPlayer.this;
                            baseSSVideoPlayer2.m102008B6(baseSSVideoPlayer2.f94907o1 = !baseSSVideoPlayer2.f94907o1);
                        }
                        BaseSSVideoPlayer.this.m102023Y5();
                    } else if (id2 == C25727R.id.ibtnMenuDownload) {
                        if (BaseSSVideoPlayer.this.f94905n1) {
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        BaseSSVideoPlayer baseSSVideoPlayer3 = BaseSSVideoPlayer.this;
                        if (!baseSSVideoPlayer3.f94917t1) {
                            C6518a.m23606k(baseSSVideoPlayer3.f94878b, "暂不提供下载功能").m23623s();
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        if ((baseSSVideoPlayer3.f94889f1.isSelected() && BaseSSVideoPlayer.this.f94907o1) || !BaseSSVideoPlayer.this.f94907o1) {
                            BaseSSVideoPlayer baseSSVideoPlayer4 = BaseSSVideoPlayer.this;
                            baseSSVideoPlayer4.m102008B6(baseSSVideoPlayer4.f94907o1 = !baseSSVideoPlayer4.f94907o1);
                        }
                        BaseSSVideoPlayer.this.m102027c6();
                    } else if (id2 == C25727R.id.btnDownloadVideos) {
                        for (int i11 = 0; i11 < BaseSSVideoPlayer.this.f94903m1.getCount(); i11++) {
                            if (BaseSSVideoPlayer.this.f94903m1.m102201j(i11)) {
                                C6335d.m22919d().mo22907e(BaseSSVideoPlayer.this.f94875a, "startDownloadVideo " + i11);
                                BaseSSVideoPlayer.this.m102010D6(i11);
                            }
                        }
                        BaseSSVideoPlayer.this.f94903m1.m102194c();
                        BaseSSVideoPlayer.this.m102037p6();
                    } else if (id2 == C25727R.id.btnBack) {
                        BaseSSVideoPlayer.this.onBackPressed();
                    }
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$h */
    public class C24925h implements AdapterView.OnItemClickListener {
        public C24925h() {
        }

        /* renamed from: a */
        public final void m102047a(C24893f downloadView, SSVideoLocalVideoBean localVideoBean) {
            BaseSSVideoPlayer.this.f94909p1.m101724s(localVideoBean);
            localVideoBean.setDownloadStatus(2);
            downloadView.m101741o(2);
            BaseSSVideoPlayer.this.f94879b0.m136384u(downloadView.m101739j(), localVideoBean);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws Resources.NotFoundException {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (BaseSSVideoPlayer.this.f94909p1 == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            C24893f c24893f = (C24893f) view.getTag();
            SSVideoLocalVideoBean sSVideoLocalVideoBean = new SSVideoLocalVideoBean(BaseSSVideoPlayer.this.f94854L.get(position));
            sSVideoLocalVideoBean.setModuleId(BaseSSVideoPlayer.this.f94915s1);
            sSVideoLocalVideoBean.setLocalPath(new File(C39258a.m159707i(BaseSSVideoPlayer.this.getApplicationContext(), "video", new String[0]).getDirectory(), sSVideoLocalVideoBean.getFileName() + ".mp4").getAbsolutePath());
            if (c24893f.m101737h() == -1) {
                BaseSSVideoPlayer.this.f94903m1.m102206o(position, !BaseSSVideoPlayer.this.f94903m1.m102201j(position));
                BaseSSVideoPlayer.this.m102037p6();
            } else if (c24893f.m101737h() == 1) {
                m102047a(c24893f, sSVideoLocalVideoBean);
            } else if (c24893f.m101737h() == 2) {
                BaseSSVideoPlayer.this.f94909p1.m101726u(sSVideoLocalVideoBean, c24893f);
                sSVideoLocalVideoBean.setDownloadStatus(1);
                c24893f.m101741o(1);
                BaseSSVideoPlayer.this.f94879b0.m136384u(c24893f.m101739j(), sSVideoLocalVideoBean);
            } else if (c24893f.m101737h() == 0) {
                C6335d.m22919d().mo22907e(BaseSSVideoPlayer.this.f94875a, "onItemClick DOWNLOAD_STATUS_COMPLETE");
            } else if (c24893f.m101737h() == 3) {
                m102047a(c24893f, sSVideoLocalVideoBean);
            }
            BaseSSVideoPlayer.this.f94903m1.notifyDataSetChanged();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$i */
    public class C24926i implements SeekBar.OnSeekBarChangeListener {
        public C24926i() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            BaseSSVideoPlayer baseSSVideoPlayer = BaseSSVideoPlayer.this;
            baseSSVideoPlayer.f94922w = true;
            if (baseSSVideoPlayer.f94873Z.m102164g() == 2) {
                BaseSSVideoPlayer.this.f94871Y.removeMessages(2);
            }
            if (seekBar.getId() == C25727R.id.video_sb_process_play) {
                BaseSSVideoPlayer.this.m102031i6(seekBar.getProgress());
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            int id2 = seekBar.getId();
            if (id2 == C25727R.id.video_sb_process_play) {
                BaseSSVideoPlayer baseSSVideoPlayer = BaseSSVideoPlayer.this;
                int i11 = baseSSVideoPlayer.f94842A1;
                if (progress > i11 && !baseSSVideoPlayer.f94858P) {
                    baseSSVideoPlayer.f94904n.setProgress(i11);
                    progress = i11;
                }
                BaseSSVideoPlayer.this.m102004x6(progress);
                return;
            }
            if (id2 == C25727R.id.video_sb_volume) {
                BaseSSVideoPlayer.this.f94844C = progress;
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int id2 = seekBar.getId();
            int progress = seekBar.getProgress();
            BaseSSVideoPlayer baseSSVideoPlayer = BaseSSVideoPlayer.this;
            baseSSVideoPlayer.f94922w = false;
            if (id2 == C25727R.id.video_sb_process_play) {
                int i11 = baseSSVideoPlayer.f94842A1;
                if (progress >= i11 && !baseSSVideoPlayer.f94858P) {
                    baseSSVideoPlayer.f94873Z.m102176s(i11);
                    BaseSSVideoPlayer.this.f94902m.setVisibility(0);
                } else {
                    baseSSVideoPlayer.f94873Z.m102176s(progress);
                    BaseSSVideoPlayer.this.f94902m.setVisibility(0);
                    C6335d.m22919d().mo22909i(BaseSSVideoPlayer.this.f94875a, "lastSavedProgress before:" + BaseSSVideoPlayer.this.f94860Q);
                    BaseSSVideoPlayer.this.f94860Q = progress;
                    C6335d.m22919d().mo22909i(BaseSSVideoPlayer.this.f94875a, "lastSavedProgress after stop current:" + BaseSSVideoPlayer.this.f94860Q);
                    BaseSSVideoPlayer.this.m102032j6(progress);
                }
            } else if (id2 == C25727R.id.video_sb_volume) {
                baseSSVideoPlayer.f94844C = progress;
                BaseSSVideoPlayer.this.f94928z.setStreamVolume(3, (BaseSSVideoPlayer.this.f94841A * BaseSSVideoPlayer.this.f94844C) / 100, 0);
                if (BaseSSVideoPlayer.this.f94844C == 0) {
                    BaseSSVideoPlayer.this.f94896j.setBackgroundResource(C25727R.drawable.video_view_volume_switch_mute);
                } else {
                    BaseSSVideoPlayer.this.f94896j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
                }
            }
            if (BaseSSVideoPlayer.this.f94873Z.m102164g() == 2 && BaseSSVideoPlayer.this.f94891g1.getVisibility() == 8) {
                BaseSSVideoPlayer.this.f94871Y.sendEmptyMessageDelayed(2, 5000L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.BaseSSVideoPlayer$j */
    public class HandlerC24927j extends Handler {
        public static final int CHANGE_SERIES_INFO = 5;
        public static final int HIDE_CTRL_BAR = 2;
        public static final int PLAY_LIST_ITEM = 1;
        public static final int PLAY_LIST_OK = 0;
        public static final int READY_TO_PLAY = 3;
        public static final int SAVE_PLAY_PROGRESS = 4;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC24927j() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            String strM102021V5;
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 5) {
                                BaseSSVideoPlayer baseSSVideoPlayer = BaseSSVideoPlayer.this;
                                baseSSVideoPlayer.f94865V = (VideoSeriesInfo) msg.obj;
                                baseSSVideoPlayer.f94903m1.m102207p(BaseSSVideoPlayer.this.f94865V.getSerid());
                                BaseSSVideoPlayer.this.f94903m1.notifyDataSetChanged();
                            }
                        } else if (BaseSSVideoPlayer.this.f94924x && BaseSSVideoPlayer.this.f94926y) {
                            C6335d.m22919d().mo22935D("ready .................");
                            BaseSSVideoPlayer baseSSVideoPlayer2 = BaseSSVideoPlayer.this;
                            SSVideoPlayListBean sSVideoPlayListBean = baseSSVideoPlayer2.f94853K;
                            if (sSVideoPlayListBean != null && (strM102021V5 = baseSSVideoPlayer2.m102021V5(sSVideoPlayListBean)) != null) {
                                BaseSSVideoPlayer.this.m102036o6(strM102021V5);
                            }
                        }
                    } else {
                        BaseSSVideoPlayer.this.m102007A6(8);
                    }
                } else {
                    SSVideoPlayListBean sSVideoPlayListBean2 = (SSVideoPlayListBean) msg.obj;
                    if (sSVideoPlayListBean2 != null) {
                        sSVideoPlayListBean2.setnVideoType(1);
                        BaseSSVideoPlayer.this.m102016O5(sSVideoPlayListBean2);
                    }
                }
            } else {
                List<SSVideoPlayListBean> list = (List) msg.obj;
                if (list != null) {
                    for (SSVideoPlayListBean sSVideoPlayListBean3 : list) {
                        if (!C6782k.m24737l(sSVideoPlayListBean3.getStrVideoFileName())) {
                            sSVideoPlayListBean3.setStrVideoFileName(sSVideoPlayListBean3.getStrVideoFileName());
                        } else {
                            VideoSeriesInfo videoSeriesInfo = BaseSSVideoPlayer.this.f94865V;
                            if (videoSeriesInfo != null) {
                                sSVideoPlayListBean3.setStrVideoFileName(videoSeriesInfo.getTitle());
                            }
                        }
                        sSVideoPlayListBean3.setnVideoType(1);
                        BaseSSVideoPlayer.this.m102016O5(sSVideoPlayListBean3);
                    }
                }
                BaseSSVideoPlayer.this.f94910q.setEnabled(true);
                BaseSSVideoPlayer.this.f94910q.setBackgroundResource(C25727R.drawable.media_list_btn_normal);
                BaseSSVideoPlayer.this.m102035n6();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: C6 */
    public final void m102009C6(boolean show) {
        if (!show) {
            if (this.f94912r.getVisibility() == 0) {
                this.f94912r.setVisibility(8);
            }
            this.f94898k.setImageDrawable(null);
            this.f94898k.setVisibility(8);
            this.f94902m.setVisibility(0);
            return;
        }
        if (C37816f.f139608a) {
            this.f94898k.setImageDrawable(null);
            this.f94902m.setVisibility(0);
        } else {
            this.f94898k.setImageDrawable(null);
        }
        this.f94898k.setBackgroundColor(-16777216);
        this.f94898k.setVisibility(0);
    }

    /* renamed from: n6 */
    public void m102035n6() {
        this.f94856N = 1;
        if (getIntent().getIntExtra("position", -1) > -1) {
            this.f94856N = getIntent().getIntExtra("position", -1) + 1;
        } else {
            SSVideoPlayListBean sSVideoPlayListBeanM102017P5 = m102017P5();
            if (sSVideoPlayListBeanM102017P5 != null) {
                int iIntValue = sSVideoPlayListBeanM102017P5.getnCurrentPlay().intValue();
                this.f94856N = iIntValue;
                if (iIntValue < 1) {
                    this.f94856N = 1;
                }
                this.f94857O = sSVideoPlayListBeanM102017P5.getLastPlay();
            } else if (!this.f94854L.isEmpty()) {
                this.f94854L.get(0).setModuleId(this.f94915s1);
                this.f94876a0.m136400m(this.f94854L.get(0));
            }
        }
        int i11 = this.f94856N;
        if (i11 > this.f94857O) {
            this.f94857O = i11;
        }
        int size = this.f94854L.size();
        int i12 = this.f94856N;
        if (size < i12) {
            C6518a.m23606k(this, "当前资源不可用").m23623s();
            finish();
            m102041t6(AbstractC35199a.f133014b);
        } else {
            this.f94877a1.m102190f(i12 - 1);
            this.f94877a1.notifyDataSetChanged();
            this.f94853K = this.f94854L.get(this.f94856N - 1);
            this.f94926y = true;
            this.f94846D = m102022W5();
            this.f94871Y.sendEmptyMessage(3);
        }
    }

    @Override // com.chaoxing.video.player.C24942l.b
    public void onPrepared() {
        this.f94862S = true;
        this.f94860Q = -1000;
        this.f94929z1 = -10000;
        this.f94927y1 = SystemClock.currentThreadTimeMillis();
        if (this.f94873Z.m102168k() != 0 && this.f94873Z.m102166i() != 0) {
            m102045y6();
        }
        int iM102167j = this.f94873Z.m102167j();
        C6335d.m22919d().mo22909i(this.f94875a, "onPrepared() >>>>>>> length = " + iM102167j);
        this.f94904n.setMax(iM102167j);
        this.f94853K.setStrPlayTimes("" + iM102167j);
        String strM101985X5 = m101985X5(iM102167j);
        if (strM101985X5 != null) {
            this.f94847E = strM101985X5;
            m102004x6(this.f94846D);
        }
        m102009C6(false);
        this.f94894i.setBackgroundResource(C25727R.drawable.video_view_play);
        this.f94894i.setEnabled(true);
        this.f94904n.setEnabled(true);
        this.f94904n.setProgress(this.f94846D);
        this.f94873Z.m102176s(this.f94846D);
        if (this.f94873Z.m102164g() == 2 && this.f94891g1.getVisibility() == 8) {
            this.f94871Y.sendEmptyMessageDelayed(2, 5000L);
        }
        m102042u6(this.f94915s1, this.f94865V, this.f94853K, C37816f.f139616i);
    }

    /* renamed from: q6 */
    public void m102038q6() {
        this.f94846D = 0;
        this.f94847E = "00:00";
        this.f94886e.setText("00:00");
        this.f94884d.setText("00:00");
        this.f94904n.setProgress(0);
        this.f94904n.setEnabled(false);
        this.f94894i.setBackgroundResource(C25727R.drawable.video_view_play);
        this.f94894i.setEnabled(false);
        m102009C6(true);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        this.f94924x = false;
        if (this.f94873Z.m102170m()) {
            this.f94873Z.m102171n();
            this.f94873Z.m102181x(null);
            this.f94861R = false;
        }
    }

    private void injectViews() {
        this.f94923w1 = (TextView) findViewById(C25727R.id.video_tv_subtitle);
        this.f94881c = (TextView) findViewById(C25727R.id.video_tv_video_name);
        this.f94888f = (Button) findViewById(C25727R.id.video_ib_download);
        this.f94890g = (Button) findViewById(C25727R.id.video_ib_video_detail_info);
        this.f94894i = (ImageButton) findViewById(C25727R.id.video_ib_play_pause);
        this.f94896j = (ImageButton) findViewById(C25727R.id.video_ib_volume_switch);
        this.f94900l = (SurfaceView) findViewById(C25727R.id.video_sv_show_video);
        this.f94902m = findViewById(C25727R.id.video_pb_wait);
        this.f94884d = (TextView) findViewById(C25727R.id.video_tv_total_time);
        this.f94886e = (TextView) findViewById(C25727R.id.video_tv_current_time);
        this.f94904n = (SeekBar) findViewById(C25727R.id.video_sb_process_play);
        this.f94906o = (SeekBar) findViewById(C25727R.id.video_sb_volume);
        this.f94898k = (ImageView) findViewById(C25727R.id.video_iv_wait);
        this.f94852J = (RelativeLayout) findViewById(C25727R.id.video_relativeLayout_toolbar);
        this.f94851I = findViewById(C25727R.id.view_video_ctrl);
        ImageButton imageButton = (ImageButton) findViewById(C25727R.id.video_list_btn);
        this.f94910q = imageButton;
        imageButton.setEnabled(false);
        this.f94912r = (RelativeLayout) findViewById(C25727R.id.video_screen_paly);
        this.f94914s = (ImageButton) findViewById(C25727R.id.iv_screen_paly);
        this.f94916t = (RelativeLayout) findViewById(C25727R.id.video_list_view);
        this.f94918u = (GridView) findViewById(C25727R.id.gvConten);
        this.f94883c1 = findViewById(C25727R.id.llHandle);
        this.f94891g1 = findViewById(C25727R.id.flMenuContent);
        this.f94885d1 = (ImageButton) findViewById(C25727R.id.ibtnMenuSummary);
        this.f94887e1 = (ImageButton) findViewById(C25727R.id.ibtnMenuCatalog);
        ImageButton imageButton2 = (ImageButton) findViewById(C25727R.id.ibtnMenuDownload);
        this.f94889f1 = imageButton2;
        imageButton2.setVisibility(8);
        this.f94893h1 = findViewById(C25727R.id.llSummary);
        this.f94895i1 = findViewById(C25727R.id.llCatalog);
        this.f94897j1 = findViewById(C25727R.id.llDownload);
        this.f94899k1 = (TextView) findViewById(C25727R.id.tvSummary);
        this.f94901l1 = (GridView) findViewById(C25727R.id.gvDownloadContent);
        this.f94919u1 = (Button) findViewById(C25727R.id.btnDownloadVideos);
        this.f94892h = (Button) findViewById(C25727R.id.btnBack);
        setVolumeControlStream(3);
    }

    @Override // com.chaoxing.video.player.AbstractC24940j.b
    /* renamed from: A2 */
    public void mo101838A2(List<SSVideoPlayListBean> playList, VideoSeriesInfo seriesInfo, int totalPages, int nowPage) {
        if (seriesInfo != null) {
            this.f94871Y.obtainMessage(5, seriesInfo).sendToTarget();
        }
        if (playList == null || playList.size() <= 0) {
            return;
        }
        this.f94871Y.obtainMessage(0, playList).sendToTarget();
    }

    /* renamed from: A6 */
    public void m102007A6(final int visibility) {
        if (this.f94859P0 == null) {
            this.f94859P0 = AnimationUtils.loadAnimation(this.f94878b, C25727R.anim.slide_alpha_in_top);
        }
        if (this.f94866V0 == null) {
            this.f94866V0 = AnimationUtils.loadAnimation(this.f94878b, C25727R.anim.slide_alpha_in_bottom);
        }
        if (this.f94868W0 == null) {
            this.f94868W0 = AnimationUtils.loadAnimation(this.f94878b, C25727R.anim.slide_alpha_out_top);
        }
        if (this.f94870X0 == null) {
            this.f94870X0 = AnimationUtils.loadAnimation(this.f94878b, C25727R.anim.slide_alpha_out_bottom);
        }
        if (this.f94872Y0 == null) {
            this.f94872Y0 = AnimationUtils.loadAnimation(this.f94878b, C25727R.anim.slide_alpha_in_right);
        }
        if (this.f94874Z0 == null) {
            this.f94874Z0 = AnimationUtils.loadAnimation(this.f94878b, C25727R.anim.slide_alpha_out_right);
        }
        if (visibility == 0) {
            this.f94851I.setVisibility(visibility);
            this.f94852J.setVisibility(visibility);
            this.f94883c1.setVisibility(visibility);
            this.f94851I.startAnimation(this.f94866V0);
            this.f94852J.startAnimation(this.f94859P0);
            this.f94883c1.startAnimation(this.f94872Y0);
            return;
        }
        this.f94852J.startAnimation(this.f94868W0);
        this.f94851I.startAnimation(this.f94870X0);
        this.f94883c1.startAnimation(this.f94874Z0);
        this.f94851I.setVisibility(visibility);
        this.f94852J.setVisibility(visibility);
        this.f94883c1.setVisibility(visibility);
    }

    /* renamed from: B6 */
    public final void m102008B6(boolean isShow) {
        int iM23592a = (int) C6514d.m23592a(this, 300.0f);
        if (isShow) {
            this.f94871Y.removeMessages(2);
            m102024Z5(iM23592a, 500);
            m102028d6(iM23592a, 500);
        } else {
            m102025a6(iM23592a, 500);
            m102029e6(iM23592a, 500);
            this.f94871Y.sendEmptyMessageDelayed(2, 5000L);
        }
    }

    /* renamed from: D6 */
    public final void m102010D6(int position) {
        VideoSeriesInfo videoSeriesInfo;
        SSVideoLocalVideoBean sSVideoLocalVideoBean = new SSVideoLocalVideoBean(this.f94854L.get(position));
        sSVideoLocalVideoBean.setModuleId(this.f94915s1);
        sSVideoLocalVideoBean.setLocalPath(new File(C39258a.m159707i(getApplicationContext(), "video", new String[0]).getDirectory(), sSVideoLocalVideoBean.getFileName() + ".mp4").getAbsolutePath());
        sSVideoLocalVideoBean.setDownloadStatus(1);
        if (this.f94879b0.m136369e(sSVideoLocalVideoBean.getVideoId())) {
            this.f94879b0.m136382s(sSVideoLocalVideoBean);
            return;
        }
        this.f94879b0.m136379p(sSVideoLocalVideoBean);
        if (this.f94882c0.m136425c(sSVideoLocalVideoBean.getSeriesId()) || (videoSeriesInfo = this.f94865V) == null) {
            return;
        }
        this.f94882c0.m136430i(videoSeriesInfo);
    }

    /* renamed from: E6 */
    public void m102011E6() {
        this.f94873Z.m102183z();
        C24942l c24942l = this.f94873Z;
        if (c24942l != null) {
            c24942l.m102178u(null);
        }
        SurfaceHolder surfaceHolder = this.f94908p;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this);
        }
        this.f94864U = true;
        m102041t6(AbstractC35199a.f133014b);
    }

    /* renamed from: I5 */
    public void m102012I5() {
        this.f94912r.setVisibility(8);
        this.f94894i.setBackgroundResource(C25727R.drawable.video_view_play);
        if (this.f94873Z.m102169l()) {
            this.f94873Z.m102172o();
            C6335d.m22919d().mo22905d("tag", "clickscreenvideoplay");
        }
        this.f94861R = false;
        if (this.f94873Z.m102164g() == 2) {
            this.f94871Y.sendEmptyMessageDelayed(2, 5000L);
        }
    }

    /* renamed from: J5 */
    public void m102013J5() {
        this.f94912r.setVisibility(0);
        this.f94894i.setBackgroundResource(C25727R.drawable.video_view_pause);
        if (this.f94873Z.m102170m()) {
            this.f94873Z.m102171n();
        }
        this.f94861R = true;
        if (this.f94873Z.m102164g() == 2) {
            this.f94871Y.removeMessages(2);
        }
    }

    /* renamed from: K5 */
    public void m102014K5() {
        this.f94912r.setVisibility(8);
        this.f94894i.setBackgroundResource(C25727R.drawable.video_view_play);
        if (this.f94873Z.m102169l()) {
            this.f94873Z.m102172o();
            C6335d.m22919d().mo22905d("tag", "clickvideoplay");
        }
        this.f94861R = false;
        if (this.f94873Z.m102164g() == 2 && this.f94891g1.getVisibility() == 8) {
            this.f94871Y.sendEmptyMessageDelayed(2, 5000L);
        }
    }

    /* renamed from: L5 */
    public final void m102015L5(String m_path) {
        C33692g c33692g = this.f94879b0;
        if ((c33692g != null ? c33692g.m136374j(this.f94853K.getStrVideoId()) : null) != null) {
            C6518a.m23606k(this.f94878b, "该视频已经存在").m23617m(1).m23623s();
            return;
        }
        Intent intent = new Intent(this.f94878b, (Class<?>) FileService.class);
        Bundle bundle = new Bundle();
        bundle.putInt("op", 0);
        bundle.putSerializable("localVideoBean", new SSVideoLocalVideoBean(this.f94853K));
        intent.putExtras(bundle);
        startService(intent);
        C6518a.m23606k(this.f94878b, "视频已经开始下载").m23617m(1).m23623s();
    }

    /* renamed from: O5 */
    public final void m102016O5(final SSVideoPlayListBean playListBean) {
        int iLastIndexOf;
        VideoSeriesInfo videoSeriesInfo = this.f94865V;
        if (videoSeriesInfo != null) {
            playListBean.setStrAbstract(videoSeriesInfo.getAbstracts());
            playListBean.setStrScore(this.f94865V.getScore());
            playListBean.setStrScoreCount(this.f94865V.getScoreCount());
            playListBean.setStrCateName(this.f94865V.getSubject());
        }
        String strRemoteCoverUrl = playListBean.getStrRemoteCoverUrl();
        if (strRemoteCoverUrl != null && (iLastIndexOf = strRemoteCoverUrl.lastIndexOf(46)) != -1) {
            playListBean.setStrCoverName(playListBean.getStrVideoFileName() + strRemoteCoverUrl.substring(iLastIndexOf));
        }
        this.f94854L.add(playListBean);
    }

    /* renamed from: P5 */
    public final SSVideoPlayListBean m102017P5() {
        C33693h c33693h = this.f94876a0;
        if (c33693h == null) {
            return null;
        }
        try {
            return c33693h.m136395g(this.f94865V.getSerid());
        } catch (SQLException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: R5 */
    public ImageButton m102018R5() {
        return this.f94894i;
    }

    /* renamed from: T5 */
    public SeekBar m102019T5() {
        return this.f94904n;
    }

    /* renamed from: U5 */
    public final String m102020U5() {
        String str;
        VideoSeriesInfo videoSeriesInfo = this.f94865V;
        if (videoSeriesInfo != null) {
            if (TextUtils.isEmpty(videoSeriesInfo.getKeySpeaker())) {
                str = "";
            } else {
                str = "讲师：" + this.f94865V.getKeySpeaker() + "\n";
            }
            if (!TextUtils.isEmpty(this.f94865V.getSpeakerPosition())) {
                str = str + "职位：" + this.f94865V.getSpeakerPosition() + "\n";
            }
            if (!TextUtils.isEmpty(this.f94865V.getSpeakerIntroduction())) {
                str = str + "视频简介：" + this.f94865V.getSpeakerIntroduction() + "\n";
            }
            if (!TextUtils.isEmpty(this.f94865V.getAbstracts())) {
                str = str + "  " + this.f94865V.getAbstracts();
            }
        } else {
            str = "";
        }
        return str.trim().equals("") ? "暂无简介" : str;
    }

    /* renamed from: V5 */
    public final String m102021V5(SSVideoPlayListBean videoBean) {
        return this.f94853K.getnVideoType().intValue() == 1 ? this.f94853K.getStrVideoRemoteUrl() : this.f94853K.getStrVideoLocalPath();
    }

    /* renamed from: W5 */
    public int m102022W5() {
        C33693h c33693h;
        SSVideoPlayListBean sSVideoPlayListBeanM136395g;
        SSVideoPlayListBean sSVideoPlayListBean = this.f94853K;
        if (sSVideoPlayListBean == null || (c33693h = this.f94876a0) == null) {
            return 0;
        }
        try {
            sSVideoPlayListBeanM136395g = c33693h.m136395g(sSVideoPlayListBean.getStrSeriesId());
        } catch (SQLException e11) {
            e11.printStackTrace();
            sSVideoPlayListBeanM136395g = null;
        }
        if (sSVideoPlayListBeanM136395g != null) {
            return sSVideoPlayListBeanM136395g.getnCurrentPlayTime().intValue();
        }
        this.f94876a0.m136400m(this.f94853K);
        return 0;
    }

    /* renamed from: Y5 */
    public final void m102023Y5() {
        this.f94885d1.setSelected(false);
        this.f94889f1.setSelected(false);
        this.f94887e1.setSelected(true);
        this.f94893h1.setVisibility(8);
        this.f94895i1.setVisibility(0);
        this.f94897j1.setVisibility(8);
    }

    /* renamed from: Z5 */
    public final void m102024Z5(final int deltaX, int duration) {
        TranslateAnimation translateAnimation = new TranslateAnimation(deltaX, 0.0f, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(duration);
        translateAnimation.setAnimationListener(new AnimationAnimationListenerC24919b());
        this.f94905n1 = true;
        this.f94891g1.startAnimation(translateAnimation);
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: a3 */
    public void mo101846a3(int what) {
        if (what == 701) {
            if (this.f94873Z.m102170m()) {
                this.f94894i.setBackgroundResource(C25727R.drawable.video_view_pause);
                this.f94873Z.m102171n();
                this.f94921v1 = true;
                m102018R5().setEnabled(false);
                m102019T5().setEnabled(false);
            }
            C6335d.m22919d().mo22905d("ceshi", "开始缓存");
            this.f94902m.setVisibility(0);
            return;
        }
        if (what != 702) {
            return;
        }
        if (this.f94921v1) {
            this.f94894i.setBackgroundResource(C25727R.drawable.video_view_play);
            this.f94873Z.m102172o();
            m102018R5().setEnabled(true);
            m102019T5().setEnabled(true);
        }
        C6335d.m22919d().mo22905d("ceshi", "缓存完成");
        this.f94902m.setVisibility(8);
    }

    /* renamed from: a6 */
    public final void m102025a6(final int deltaX, int duration) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, deltaX, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(duration);
        translateAnimation.setAnimationListener(new AnimationAnimationListenerC24920c());
        this.f94905n1 = true;
        this.f94891g1.startAnimation(translateAnimation);
    }

    /* renamed from: b6 */
    public final void m102026b6() {
        this.f94885d1.setSelected(false);
        this.f94889f1.setSelected(false);
        this.f94887e1.setSelected(false);
    }

    /* renamed from: c6 */
    public final void m102027c6() {
        this.f94885d1.setSelected(false);
        this.f94889f1.setSelected(true);
        this.f94887e1.setSelected(false);
        this.f94893h1.setVisibility(8);
        this.f94895i1.setVisibility(8);
        this.f94897j1.setVisibility(0);
    }

    /* renamed from: d6 */
    public final void m102028d6(final int deltaX, int duration) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -deltaX, 0.0f, 0.0f);
        translateAnimation.setAnimationListener(new AnimationAnimationListenerC24921d(deltaX));
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(duration);
        this.f94883c1.startAnimation(translateAnimation);
    }

    /* renamed from: e6 */
    public final void m102029e6(final int deltaX, int duration) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, deltaX, 0.0f, 0.0f);
        translateAnimation.setAnimationListener(new AnimationAnimationListenerC24922e(deltaX));
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(duration);
        this.f94883c1.startAnimation(translateAnimation);
    }

    /* renamed from: g6 */
    public final void m102030g6() {
        this.f94885d1.setSelected(true);
        this.f94889f1.setSelected(false);
        this.f94887e1.setSelected(false);
        this.f94893h1.setVisibility(0);
        this.f94895i1.setVisibility(8);
        this.f94897j1.setVisibility(8);
        this.f94899k1.setText(m102020U5());
    }

    /* renamed from: j6 */
    public void m102032j6(int progress) {
        this.f94912r.setVisibility(8);
    }

    /* renamed from: k6 */
    public void m102033k6() {
        SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
        this.f94853K = sSVideoPlayListBean;
        sSVideoPlayListBean.setnVideoType(2);
        String strReplaceAll = this.f94867W.getData().getPath().replaceAll("file://", "");
        this.f94853K.setStrVideoId("" + strReplaceAll.hashCode());
        this.f94853K.setStrVideoLocalPath(strReplaceAll);
        this.f94854L.add(this.f94853K);
        File file = new File(strReplaceAll);
        if (file.exists()) {
            this.f94863T = true;
            String name = file.getName();
            this.f94853K.setStrVideoFileName(name.substring(0, name.lastIndexOf(46)));
        } else {
            C6335d.m22919d().mo22905d("testVideo", "playExternalVideo-Path:" + strReplaceAll);
        }
        this.f94926y = true;
        this.f94871Y.sendEmptyMessage(3);
    }

    /* renamed from: m6 */
    public void m102034m6() {
        SSVideoPlayListBean sSVideoPlayListBean = (SSVideoPlayListBean) this.f94869X.getSerializable("playListBean");
        this.f94853K = sSVideoPlayListBean;
        sSVideoPlayListBean.setnVideoType(0);
        this.f94853K.setModuleId(this.f94915s1);
        this.f94854L.add(this.f94853K);
        this.f94926y = true;
        this.f94871Y.sendEmptyMessage(3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        AudioManager audioManager;
        if (keyCode == 25) {
            AudioManager audioManager2 = this.f94928z;
            if (audioManager2 != null) {
                this.f94841A = audioManager2.getStreamMaxVolume(3);
                int streamVolume = this.f94928z.getStreamVolume(3) - 1;
                this.f94843B = streamVolume;
                this.f94928z.setStreamVolume(3, streamVolume, 0);
                this.f94906o.setProgress((this.f94843B * 100) / this.f94841A);
                if (this.f94843B == 0) {
                    this.f94896j.setBackgroundResource(C25727R.drawable.video_view_volume_switch_mute);
                } else {
                    this.f94896j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
                }
            }
        } else if (keyCode == 24 && (audioManager = this.f94928z) != null) {
            this.f94841A = audioManager.getStreamMaxVolume(3);
            int streamVolume2 = this.f94928z.getStreamVolume(3) + 1;
            this.f94843B = streamVolume2;
            this.f94928z.setStreamVolume(3, streamVolume2, 0);
            this.f94906o.setProgress((this.f94843B * 100) / this.f94841A);
            if (this.f94843B == 0) {
                this.f94896j.setBackgroundResource(C25727R.drawable.video_view_volume_switch_mute);
            } else {
                this.f94896j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
            }
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f94907o1) {
            this.f94907o1 = false;
            m102008B6(false);
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            if (this.f94873Z.m102164g() == 2) {
                this.f94871Y.removeMessages(2);
            }
            if (this.f94852J.getVisibility() == 8) {
                m102007A6(0);
            } else {
                m102007A6(8);
            }
        } else if (action == 1 && this.f94873Z.m102164g() == 2) {
            this.f94871Y.sendEmptyMessageDelayed(2, 5000L);
        }
        return super.onTouchEvent(event);
    }

    /* renamed from: p6 */
    public final void m102037p6() throws Resources.NotFoundException {
        Drawable drawable;
        int iM102198g = this.f94903m1.m102198g();
        if (iM102198g > 0) {
            this.f94919u1.setTextColor(getResources().getColor(C25727R.color.btn_video_download_access));
            drawable = getResources().getDrawable(C25727R.drawable.video_download);
        } else {
            this.f94919u1.setTextColor(getResources().getColor(C25727R.color.btn_video_download_forbiden));
            drawable = getResources().getDrawable(C25727R.drawable.btn_video_download_left);
        }
        drawable.setBounds(this.f94919u1.getCompoundDrawables()[0].getBounds());
        this.f94919u1.setCompoundDrawables(drawable, null, null, null);
        this.f94919u1.setText("下载（" + iM102198g + "）");
    }

    /* renamed from: r6 */
    public void m102039r6() {
        C33693h c33693h;
        SSVideoPlayListBean sSVideoPlayListBean;
        if (this.f94865V == null && (sSVideoPlayListBean = this.f94853K) != null && C26117w.m106865q(sSVideoPlayListBean.getStrSeriesId())) {
            return;
        }
        VideoSeriesInfo videoSeriesInfo = this.f94865V;
        String serid = videoSeriesInfo != null ? videoSeriesInfo.getSerid() : this.f94853K.getStrSeriesId();
        if (C26117w.m106865q(serid) || (c33693h = this.f94876a0) == null) {
            return;
        }
        int size = 0;
        try {
            SSVideoPlayListBean sSVideoPlayListBeanM136395g = c33693h.m136395g(serid);
            if (sSVideoPlayListBeanM136395g != null) {
                size = sSVideoPlayListBeanM136395g.getTotalCount();
            }
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
        if (this.f94904n.getProgress() > 0) {
            if (this.f94854L.size() > size) {
                size = this.f94854L.size();
            }
            int i11 = size;
            if (this.f94853K != null) {
                this.f94876a0.m136402o(serid, this.f94856N, this.f94904n.getProgress(), this.f94860Q, i11, this.f94915s1, this.f94853K.getStrVideoFileName());
                this.f94876a0.m136403p(serid, this.f94857O, this.f94915s1);
                m102040s6();
            }
        }
        C6335d.m22919d().mo22909i(this.f94875a, "curVideoProcess >>>>>>> " + this.f94846D);
    }

    /* renamed from: s6 */
    public void m102040s6() {
        SSVideoPlayListBean sSVideoPlayListBean;
        if (this.f94865V == null && (sSVideoPlayListBean = this.f94853K) != null && C26117w.m106865q(sSVideoPlayListBean.getStrSeriesId())) {
            return;
        }
        VideoSeriesInfo videoSeriesInfo = this.f94865V;
        String serid = videoSeriesInfo != null ? videoSeriesInfo.getSerid() : this.f94853K.getStrSeriesId();
        if (C26117w.m106865q(serid)) {
            return;
        }
        VideoPlayRecordInfo videoPlayRecordInfo = new VideoPlayRecordInfo();
        videoPlayRecordInfo.setSeriesId(serid);
        videoPlayRecordInfo.setVideoEpisode(this.f94856N - 1);
        videoPlayRecordInfo.setTotlaLength(this.f94873Z.m102167j());
        videoPlayRecordInfo.setPlayLength(this.f94904n.getProgress());
        boolean zM136419m = this.f94880b1.m136419m(videoPlayRecordInfo);
        C6335d.m22919d().mo22909i(this.f94875a, "savePlayProgress " + zM136419m);
    }

    /* renamed from: t6 */
    public void m102041t6(String action) {
        Intent intent = new Intent();
        intent.setAction(action);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: u6 */
    public final void m102042u6(int module, VideoSeriesInfo seriesinfo, SSVideoPlayListBean videoInfo, String action) {
        Intent intent = new Intent(action);
        intent.putExtra("videoId", videoInfo.getStrVideoId());
        intent.putExtra("videoName", videoInfo.getStrVideoFileName());
        if (seriesinfo != null) {
            intent.putExtra("seriesName", seriesinfo.getTitle());
            intent.putExtra("seriesId", seriesinfo.getSerid());
        }
        intent.putExtra("module", module);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: v6 */
    public void m102043v6() {
        ViewOnClickListenerC24924g viewOnClickListenerC24924g = new ViewOnClickListenerC24924g();
        this.f94890g.setOnClickListener(viewOnClickListenerC24924g);
        this.f94888f.setOnClickListener(viewOnClickListenerC24924g);
        this.f94894i.setOnClickListener(viewOnClickListenerC24924g);
        this.f94896j.setOnClickListener(viewOnClickListenerC24924g);
        this.f94904n.setOnSeekBarChangeListener(new C24926i());
        this.f94906o.setOnSeekBarChangeListener(new C24926i());
        this.f94910q.setOnClickListener(viewOnClickListenerC24924g);
        this.f94914s.setOnClickListener(viewOnClickListenerC24924g);
        this.f94852J.setOnClickListener(viewOnClickListenerC24924g);
        this.f94885d1.setOnClickListener(viewOnClickListenerC24924g);
        this.f94887e1.setOnClickListener(viewOnClickListenerC24924g);
        this.f94889f1.setOnClickListener(viewOnClickListenerC24924g);
        this.f94919u1.setOnClickListener(viewOnClickListenerC24924g);
        this.f94892h.setOnClickListener(viewOnClickListenerC24924g);
    }

    /* renamed from: w6 */
    public void m102044w6() {
        this.f94873Z.m102175r();
        m102038q6();
        if (!this.f94862S && !this.f94864U) {
            if (this.f94855M != 1) {
                if (this.f94863T) {
                    C6518a.m23606k(this.f94878b, "该视频无法播放").m23623s();
                    return;
                } else {
                    C6518a.m23606k(this.f94878b, "该视频不存在").m23623s();
                    return;
                }
            }
            String strVideoRemoteUrl = this.f94853K.getStrVideoRemoteUrl();
            if (C6782k.m24737l(strVideoRemoteUrl)) {
                C6518a.m23606k(this.f94878b, "该视频无法播放").m23623s();
                return;
            } else {
                m102036o6(strVideoRemoteUrl);
                return;
            }
        }
        if (this.f94856N + 1 > this.f94854L.size() || this.f94855M != 1) {
            return;
        }
        int i11 = this.f94856N;
        int i12 = i11 + 1;
        this.f94856N = i12;
        if (i12 > this.f94857O) {
            this.f94857O = i12;
        }
        this.f94877a1.m102190f(i11);
        this.f94877a1.notifyDataSetChanged();
        SSVideoPlayListBean sSVideoPlayListBean = this.f94854L.get(this.f94856N - 1);
        this.f94853K = sSVideoPlayListBean;
        m102036o6(m102021V5(sSVideoPlayListBean));
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: y */
    public void mo101851y(int progress) {
        if (!this.f94922w) {
            this.f94904n.setProgress(progress);
        }
        if (SystemClock.currentThreadTimeMillis() - this.f94927y1 > 1000 && this.f94902m.getVisibility() != 0) {
            this.f94902m.setVisibility(0);
        }
        if (progress - 1000 > this.f94860Q) {
            this.f94927y1 = SystemClock.currentThreadTimeMillis();
            this.f94860Q = progress;
            if (this.f94842A1 < progress) {
                this.f94842A1 = progress;
            }
            if (this.f94902m.getVisibility() == 0) {
                this.f94902m.setVisibility(4);
            }
        }
        if (progress - 10000 <= this.f94929z1 || this.f94922w) {
            return;
        }
        m102039r6();
        this.f94929z1 = progress;
    }

    /* renamed from: y6 */
    public final void m102045y6() {
        new DisplayMetrics();
        DisplayMetrics displayMetrics = getApplicationContext().getResources().getDisplayMetrics();
        this.f94849G = displayMetrics.widthPixels;
        this.f94850H = displayMetrics.heightPixels;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f94900l.getLayoutParams();
        layoutParams.width = this.f94849G;
        double dM102168k = this.f94873Z.m102168k();
        int iM102166i = (int) ((this.f94849G / dM102168k) * this.f94873Z.m102166i());
        layoutParams.height = iM102166i;
        int i11 = this.f94850H;
        if (iM102166i > i11) {
            layoutParams.height = i11;
            layoutParams.width = (int) ((i11 / this.f94873Z.m102166i()) * dM102168k);
        }
        this.f94900l.setLayoutParams(layoutParams);
        this.f94908p.setFixedSize(layoutParams.width, layoutParams.height);
    }

    /* renamed from: z6 */
    public final void m102046z6() {
        SurfaceHolder holder = this.f94900l.getHolder();
        this.f94908p = holder;
        holder.addCallback(this);
        this.f94908p.setFormat(1);
        this.f94873Z.m102181x(this.f94908p);
    }

    /* renamed from: X5 */
    private String m101985X5(int intLen) {
        return String.format("%02d:%02d", Integer.valueOf(intLen / 60000), Integer.valueOf((intLen % 60000) / 1000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x6 */
    public void m102004x6(int progress) {
        String strM101985X5 = m101985X5(progress);
        this.f94848F = strM101985X5;
        if (strM101985X5 != null && this.f94847E != null) {
            this.f94886e.setText(strM101985X5);
            this.f94884d.setText(this.f94847E);
        }
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: n */
    public void mo101850n() {
        C6335d.m22919d().mo22909i(this.f94875a, "onCompletion() >>>>>>> ");
        m102044w6();
    }

    /* renamed from: o6 */
    public void m102036o6(String videoPath) {
        C6335d.m22919d().mo22909i(this.f94875a, "videoPath = " + videoPath);
        if (videoPath == null) {
            m102044w6();
        } else {
            this.f94881c.setText(this.f94853K.getStrVideoFileName());
            this.f94873Z.m102182y(videoPath);
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m102011E6();
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (getResources().getConfiguration().orientation == 2) {
            m102045y6();
        } else if (getResources().getConfiguration().orientation == 1) {
            m102045y6();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.ssvideo_player);
        this.f94878b = this;
        this.f94871Y = new HandlerC24927j();
        Intent intent = getIntent();
        this.f94867W = intent;
        this.f94858P = intent.getBooleanExtra("canTraceAfter", true);
        this.f94915s1 = this.f94867W.getIntExtra("moduleId", 0);
        injectViews();
        m102043v6();
        C24942l c24942l = new C24942l(this.f94878b);
        this.f94873Z = c24942l;
        c24942l.m102178u(this);
        m102046z6();
        this.f94896j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
        m102038q6();
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.f94928z = audioManager;
        this.f94841A = audioManager.getStreamMaxVolume(3);
        int streamVolume = this.f94928z.getStreamVolume(3);
        this.f94843B = streamVolume;
        this.f94906o.setProgress((streamVolume * 100) / this.f94841A);
        this.f94876a0 = C33693h.m136388j(this.f94878b);
        this.f94879b0 = C33692g.m136364m(this.f94878b);
        this.f94880b1 = C33694i.m136407g(this.f94878b);
        this.f94911q1 = C33691f.m136356e(this.f94878b);
        this.f94882c0 = C33695j.m136422f(this.f94878b);
        this.f94854L = new ArrayList();
        C24944n c24944n = new C24944n(this.f94878b, this.f94854L);
        this.f94877a1 = c24944n;
        c24944n.m102191g(2);
        this.f94877a1.m102189e(this.f94925x1);
        this.f94918u.setAdapter((ListAdapter) this.f94877a1);
        C24945o c24945o = new C24945o(this.f94878b, this.f94854L);
        this.f94903m1 = c24945o;
        c24945o.m102205n(this.f94879b0);
        this.f94903m1.m102203l(this.f94911q1);
        this.f94901l1.setAdapter((ListAdapter) this.f94903m1);
        this.f94901l1.setOnItemClickListener(new C24925h());
        this.f94913r1 = new ServiceConnectionC24923f();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m102039r6();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        Intent intent = new Intent(this.f94878b, (Class<?>) FileDownloadService.class);
        startService(intent);
        bindService(intent, this.f94913r1, 0);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ServiceConnectionC24923f serviceConnectionC24923f = this.f94913r1;
        if (serviceConnectionC24923f != null) {
            unbindService(serviceConnectionC24923f);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        C6335d.m22919d().mo22935D("surfaceCreated");
        m102046z6();
        this.f94924x = true;
        C24942l c24942l = this.f94873Z;
        if (c24942l != null && c24942l.m102169l()) {
            if (!this.f94861R) {
                this.f94873Z.m102172o();
                C6335d.m22919d().mo22935D("surfaceCreated");
                return;
            }
            return;
        }
        this.f94871Y.sendEmptyMessage(3);
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: I1 */
    public void mo101842I1(String text) {
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: J */
    public void mo101843J(int currentPosition) {
    }

    /* renamed from: i6 */
    public void m102031i6(int progress) {
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: l */
    public void mo101849l(int percent) {
    }

    @Override // com.chaoxing.video.player.C24942l.b
    public void onError() {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }
}
