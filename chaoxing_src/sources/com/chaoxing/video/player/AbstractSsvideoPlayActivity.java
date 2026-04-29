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
import androidx.appcompat.app.AppCompatActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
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
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import gt.C33410b;
import ht.C33691f;
import ht.C33692g;
import ht.C33693h;
import ht.C33694i;
import ht.C33695j;
import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import mt.C37812b;
import mt.C37815e;
import mt.C37816f;
import p694jt.AbstractC35199a;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AbstractSsvideoPlayActivity extends AppCompatActivity implements C24942l.b, SurfaceHolder.Callback, AbstractC24940j.b {

    /* renamed from: C1 */
    public static String f94650C1 = "https://learn.chaoxing.com/apis/scribe/getScribeVideoItems?dxid=%s&cpage=1&pagesize=2147483647&type=android";

    /* renamed from: D1 */
    public static final int f94651D1 = 5000;

    /* renamed from: E1 */
    public static final int f94652E1 = 0;

    /* renamed from: F1 */
    public static final int f94653F1 = 1;

    /* renamed from: G1 */
    public static final int f94654G1 = 2;

    /* renamed from: H1 */
    public static final int f94655H1 = 1000;

    /* renamed from: I1 */
    public static final int f94656I1 = 10000;

    /* renamed from: A */
    public int f94657A;

    /* renamed from: A1 */
    public int f94658A1;

    /* renamed from: B */
    public int f94659B;

    /* renamed from: B1 */
    public int f94660B1;

    /* renamed from: C0 */
    public String f94662C0;

    /* renamed from: E */
    public String f94664E;

    /* renamed from: F */
    public String f94665F;

    /* renamed from: G */
    public int f94666G;

    /* renamed from: H */
    public int f94667H;

    /* renamed from: I */
    public View f94668I;

    /* renamed from: J */
    public RelativeLayout f94669J;

    /* renamed from: L */
    public List<SSVideoPlayListBean> f94671L;

    /* renamed from: M */
    public int f94672M;

    /* renamed from: N */
    public int f94673N;

    /* renamed from: O */
    public int f94674O;

    /* renamed from: Q */
    public int f94677Q;

    /* renamed from: Y */
    public HandlerC24905j f94688Y;

    /* renamed from: Z */
    public C24942l f94690Z;

    /* renamed from: a0 */
    public C33693h f94693a0;

    /* renamed from: a1 */
    public C24944n f94694a1;

    /* renamed from: b */
    public Context f94695b;

    /* renamed from: b0 */
    public C33692g f94696b0;

    /* renamed from: b1 */
    public C33694i f94697b1;

    /* renamed from: c */
    public TextView f94698c;

    /* renamed from: c0 */
    public C33695j f94699c0;

    /* renamed from: c1 */
    public View f94700c1;

    /* renamed from: d */
    public TextView f94701d;

    /* renamed from: d1 */
    public ImageButton f94702d1;

    /* renamed from: e */
    public TextView f94703e;

    /* renamed from: e1 */
    public ImageButton f94704e1;

    /* renamed from: f */
    public Button f94705f;

    /* renamed from: f1 */
    public ImageButton f94706f1;

    /* renamed from: g */
    public Button f94707g;

    /* renamed from: g1 */
    public View f94708g1;

    /* renamed from: h */
    public Button f94709h;

    /* renamed from: h1 */
    public View f94710h1;

    /* renamed from: i */
    public ImageButton f94711i;

    /* renamed from: i1 */
    public View f94712i1;

    /* renamed from: j */
    public ImageButton f94713j;

    /* renamed from: j1 */
    public View f94714j1;

    /* renamed from: k */
    public ImageView f94715k;

    /* renamed from: k1 */
    public TextView f94716k1;

    /* renamed from: l */
    public SurfaceView f94717l;

    /* renamed from: l1 */
    public GridView f94718l1;

    /* renamed from: m */
    public View f94719m;

    /* renamed from: m1 */
    public C24945o f94720m1;

    /* renamed from: n */
    public SeekBar f94721n;

    /* renamed from: n1 */
    public boolean f94722n1;

    /* renamed from: o */
    public SeekBar f94723o;

    /* renamed from: o1 */
    public boolean f94724o1;

    /* renamed from: p */
    public SurfaceHolder f94725p;

    /* renamed from: p1 */
    public FileDownloadService.BinderC24884b f94726p1;

    /* renamed from: q */
    public ImageButton f94727q;

    /* renamed from: q1 */
    public C33691f f94728q1;

    /* renamed from: r */
    public RelativeLayout f94729r;

    /* renamed from: r1 */
    public ServiceConnectionC24901f f94730r1;

    /* renamed from: s */
    public ImageButton f94731s;

    /* renamed from: t */
    public RelativeLayout f94733t;

    /* renamed from: u */
    public GridView f94735u;

    /* renamed from: u1 */
    public Button f94736u1;

    /* renamed from: v1 */
    public boolean f94738v1;

    /* renamed from: w1 */
    public String f94740w1;

    /* renamed from: x1 */
    public boolean f94742x1;

    /* renamed from: z */
    public AudioManager f94745z;

    /* renamed from: z1 */
    public long f94746z1;

    /* renamed from: a */
    public final String f94692a = SsvideoPlayerActivity.class.getSimpleName();

    /* renamed from: v */
    public boolean f94737v = true;

    /* renamed from: w */
    public boolean f94739w = false;

    /* renamed from: x */
    public boolean f94741x = false;

    /* renamed from: y */
    public boolean f94743y = false;

    /* renamed from: C */
    public int f94661C = 50;

    /* renamed from: D */
    public int f94663D = 0;

    /* renamed from: K */
    public SSVideoPlayListBean f94670K = null;

    /* renamed from: P */
    public boolean f94675P = true;

    /* renamed from: R */
    public boolean f94678R = false;

    /* renamed from: S */
    public boolean f94679S = false;

    /* renamed from: T */
    public boolean f94680T = false;

    /* renamed from: U */
    public boolean f94681U = false;

    /* renamed from: V */
    public VideoSeriesInfo f94682V = null;

    /* renamed from: W */
    public Intent f94684W = null;

    /* renamed from: X */
    public Bundle f94686X = null;

    /* renamed from: P0 */
    public Animation f94676P0 = null;

    /* renamed from: V0 */
    public Animation f94683V0 = null;

    /* renamed from: W0 */
    public Animation f94685W0 = null;

    /* renamed from: X0 */
    public Animation f94687X0 = null;

    /* renamed from: Y0 */
    public Animation f94689Y0 = null;

    /* renamed from: Z0 */
    public Animation f94691Z0 = null;

    /* renamed from: s1 */
    public int f94732s1 = 0;

    /* renamed from: t1 */
    public boolean f94734t1 = false;

    /* renamed from: y1 */
    public C24944n.b f94744y1 = new C24897b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$a */
    public class RunnableC24896a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$videoPath;

        public RunnableC24896a(final String val$videoPath, final Context val$context) {
            this.val$videoPath = val$videoPath;
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C37812b.m155547g().m155554h(this.val$videoPath)) {
                AbstractSsvideoPlayActivity.this.f94738v1 = true;
                if (AbstractSsvideoPlayActivity.this.f94742x1) {
                    AbstractSsvideoPlayActivity.this.f94740w1 = new File(C39258a.m159705g(this.val$context, C39258a.f142641e, new String[0]).getDirectory(), C37816f.f139619l).getAbsolutePath();
                } else {
                    AbstractSsvideoPlayActivity.this.f94740w1 = C37812b.m155547g().m155550c(this.val$context, this.val$videoPath);
                }
            } else {
                AbstractSsvideoPlayActivity.this.f94738v1 = false;
                AbstractSsvideoPlayActivity.this.f94740w1 = this.val$videoPath;
            }
            AbstractSsvideoPlayActivity.this.f94743y = true;
            AbstractSsvideoPlayActivity.this.f94688Y.sendEmptyMessage(3);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$b */
    public class C24897b implements C24944n.b {
        @Override // com.chaoxing.video.player.C24944n.b
        /* renamed from: a */
        public boolean mo101852a(int position) {
            int i11 = position + 1;
            if (i11 == AbstractSsvideoPlayActivity.this.f94673N) {
                return false;
            }
            if (i11 > AbstractSsvideoPlayActivity.this.f94674O && !AbstractSsvideoPlayActivity.this.f94675P) {
                return false;
            }
            AbstractSsvideoPlayActivity.this.f94673N = i11;
            AbstractSsvideoPlayActivity abstractSsvideoPlayActivity = AbstractSsvideoPlayActivity.this;
            abstractSsvideoPlayActivity.f94670K = (SSVideoPlayListBean) abstractSsvideoPlayActivity.f94671L.get(AbstractSsvideoPlayActivity.this.f94673N - 1);
            AbstractSsvideoPlayActivity abstractSsvideoPlayActivity2 = AbstractSsvideoPlayActivity.this;
            String strM101820q6 = abstractSsvideoPlayActivity2.m101820q6(abstractSsvideoPlayActivity2.f94670K);
            AbstractSsvideoPlayActivity abstractSsvideoPlayActivity3 = AbstractSsvideoPlayActivity.this;
            if (abstractSsvideoPlayActivity3.f94682V != null) {
                abstractSsvideoPlayActivity3.f94670K.setStrAbstract(AbstractSsvideoPlayActivity.this.f94682V.abstracts);
            }
            AbstractSsvideoPlayActivity.this.m101764G6();
            AbstractSsvideoPlayActivity.this.f94690Z.m102175r();
            AbstractSsvideoPlayActivity.this.m101760E6(strM101820q6);
            C6335d.m22919d().mo22909i(AbstractSsvideoPlayActivity.this.f94692a, "episode button clicked " + (AbstractSsvideoPlayActivity.this.f94673N - 1));
            return true;
        }

        public C24897b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$c */
    public class AnimationAnimationListenerC24898c implements Animation.AnimationListener {
        public AnimationAnimationListenerC24898c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractSsvideoPlayActivity.this.f94708g1.clearAnimation();
            AbstractSsvideoPlayActivity.this.f94722n1 = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            AbstractSsvideoPlayActivity.this.f94708g1.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$d */
    public class AnimationAnimationListenerC24899d implements Animation.AnimationListener {
        public AnimationAnimationListenerC24899d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractSsvideoPlayActivity.this.f94708g1.setVisibility(8);
            AbstractSsvideoPlayActivity.this.f94708g1.clearAnimation();
            AbstractSsvideoPlayActivity.this.f94722n1 = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$e */
    public class AnimationAnimationListenerC24900e implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ int f94750a;

        public AnimationAnimationListenerC24900e(final int val$deltaX) {
            this.f94750a = val$deltaX;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) AbstractSsvideoPlayActivity.this.f94700c1.getLayoutParams();
            layoutParams.rightMargin += this.f94750a;
            AbstractSsvideoPlayActivity.this.f94700c1.setLayoutParams(layoutParams);
            AbstractSsvideoPlayActivity.this.f94700c1.clearAnimation();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$f */
    public class ServiceConnectionC24901f implements ServiceConnection {
        public ServiceConnectionC24901f() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            AbstractSsvideoPlayActivity.this.f94726p1 = (FileDownloadService.BinderC24884b) service;
            AbstractSsvideoPlayActivity.this.f94720m1.m102202k(AbstractSsvideoPlayActivity.this.f94726p1);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$g */
    public class ViewOnClickListenerC24902g implements View.OnClickListener {
        public ViewOnClickListenerC24902g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C25727R.id.video_ib_play_pause) {
                if (AbstractSsvideoPlayActivity.this.f94690Z.m102170m()) {
                    AbstractSsvideoPlayActivity.this.f94729r.setVisibility(0);
                    AbstractSsvideoPlayActivity.this.f94711i.setBackgroundResource(C25727R.drawable.video_view_pause);
                    AbstractSsvideoPlayActivity.this.f94690Z.m102171n();
                    AbstractSsvideoPlayActivity.this.f94678R = true;
                    if (AbstractSsvideoPlayActivity.this.f94690Z.m102164g() == 2) {
                        AbstractSsvideoPlayActivity.this.f94688Y.removeMessages(2);
                    }
                } else {
                    AbstractSsvideoPlayActivity.this.f94729r.setVisibility(8);
                    AbstractSsvideoPlayActivity.this.f94711i.setBackgroundResource(C25727R.drawable.video_view_play);
                    AbstractSsvideoPlayActivity.this.f94690Z.m102172o();
                    AbstractSsvideoPlayActivity.this.f94678R = false;
                    if (AbstractSsvideoPlayActivity.this.f94690Z.m102164g() == 2 && AbstractSsvideoPlayActivity.this.f94708g1.getVisibility() == 8) {
                        AbstractSsvideoPlayActivity.this.f94688Y.sendEmptyMessageDelayed(2, 5000L);
                    }
                }
            } else if (id2 == C25727R.id.video_ib_volume_switch) {
                AbstractSsvideoPlayActivity.this.f94737v = !r8.f94737v;
                if (AbstractSsvideoPlayActivity.this.f94737v) {
                    AbstractSsvideoPlayActivity.this.f94713j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
                    AbstractSsvideoPlayActivity.this.f94745z.setStreamVolume(3, (AbstractSsvideoPlayActivity.this.f94657A * AbstractSsvideoPlayActivity.this.f94661C) / 100, 0);
                } else {
                    AbstractSsvideoPlayActivity.this.f94713j.setBackgroundResource(C25727R.drawable.video_view_volume_switch_mute);
                    AbstractSsvideoPlayActivity.this.f94745z.setStreamVolume(3, 0, 0);
                }
            } else if (id2 == C25727R.id.video_ib_download) {
                AbstractSsvideoPlayActivity.this.m101814m6(AbstractSsvideoPlayActivity.this.f94670K.getStrVideoRemoteUrl());
            } else if (id2 == C25727R.id.iv_screen_paly) {
                AbstractSsvideoPlayActivity.this.f94729r.setVisibility(8);
                AbstractSsvideoPlayActivity.this.f94711i.setBackgroundResource(C25727R.drawable.video_view_play);
                AbstractSsvideoPlayActivity.this.f94690Z.m102172o();
                AbstractSsvideoPlayActivity.this.f94678R = false;
                if (AbstractSsvideoPlayActivity.this.f94690Z.m102164g() == 2) {
                    AbstractSsvideoPlayActivity.this.f94688Y.sendEmptyMessageDelayed(2, 5000L);
                }
            } else if (id2 == C25727R.id.video_list_btn) {
                if (AbstractSsvideoPlayActivity.this.f94733t.getVisibility() == 8) {
                    AbstractSsvideoPlayActivity.this.f94733t.setVisibility(0);
                    AbstractSsvideoPlayActivity.this.f94727q.setBackgroundResource(C25727R.drawable.media_list_btn_press);
                    AbstractSsvideoPlayActivity.this.f94688Y.removeMessages(2);
                } else {
                    AbstractSsvideoPlayActivity.this.f94733t.setVisibility(8);
                    AbstractSsvideoPlayActivity.this.f94727q.setBackgroundResource(C25727R.drawable.media_list_btn_normal);
                    AbstractSsvideoPlayActivity.this.f94688Y.sendEmptyMessageDelayed(2, 5000L);
                }
            } else if (id2 != C25727R.id.video_relativeLayout_toolbar) {
                if (id2 == C25727R.id.ibtnMenuSummary) {
                    if (AbstractSsvideoPlayActivity.this.f94722n1) {
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    if ((AbstractSsvideoPlayActivity.this.f94702d1.isSelected() && AbstractSsvideoPlayActivity.this.f94724o1) || !AbstractSsvideoPlayActivity.this.f94724o1) {
                        AbstractSsvideoPlayActivity abstractSsvideoPlayActivity = AbstractSsvideoPlayActivity.this;
                        abstractSsvideoPlayActivity.m101787U6(abstractSsvideoPlayActivity.f94724o1 = !abstractSsvideoPlayActivity.f94724o1);
                    }
                    AbstractSsvideoPlayActivity.this.m101756A6();
                } else if (id2 == C25727R.id.ibtnMenuCatalog) {
                    if (AbstractSsvideoPlayActivity.this.f94722n1) {
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    if ((AbstractSsvideoPlayActivity.this.f94704e1.isSelected() && AbstractSsvideoPlayActivity.this.f94724o1) || !AbstractSsvideoPlayActivity.this.f94724o1) {
                        AbstractSsvideoPlayActivity abstractSsvideoPlayActivity2 = AbstractSsvideoPlayActivity.this;
                        abstractSsvideoPlayActivity2.m101787U6(abstractSsvideoPlayActivity2.f94724o1 = !abstractSsvideoPlayActivity2.f94724o1);
                    }
                    AbstractSsvideoPlayActivity.this.m101825t6();
                } else if (id2 == C25727R.id.ibtnMenuDownload) {
                    if (AbstractSsvideoPlayActivity.this.f94722n1) {
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    AbstractSsvideoPlayActivity abstractSsvideoPlayActivity3 = AbstractSsvideoPlayActivity.this;
                    if (!abstractSsvideoPlayActivity3.f94734t1) {
                        C6518a.m23606k(abstractSsvideoPlayActivity3.f94695b, "暂不提供下载功能").m23623s();
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    if ((abstractSsvideoPlayActivity3.f94706f1.isSelected() && AbstractSsvideoPlayActivity.this.f94724o1) || !AbstractSsvideoPlayActivity.this.f94724o1) {
                        AbstractSsvideoPlayActivity abstractSsvideoPlayActivity4 = AbstractSsvideoPlayActivity.this;
                        abstractSsvideoPlayActivity4.m101787U6(abstractSsvideoPlayActivity4.f94724o1 = !abstractSsvideoPlayActivity4.f94724o1);
                    }
                    AbstractSsvideoPlayActivity.this.m101833x6();
                } else if (id2 == C25727R.id.btnDownloadVideos) {
                    for (int i11 = 0; i11 < AbstractSsvideoPlayActivity.this.f94720m1.getCount(); i11++) {
                        if (AbstractSsvideoPlayActivity.this.f94720m1.m102201j(i11)) {
                            C6335d.m22919d().mo22907e(AbstractSsvideoPlayActivity.this.f94692a, "startDownloadVideo " + i11);
                            AbstractSsvideoPlayActivity.this.m101792W6(i11);
                        }
                    }
                    AbstractSsvideoPlayActivity.this.f94720m1.m102194c();
                    AbstractSsvideoPlayActivity.this.m101762F6();
                } else if (id2 == C25727R.id.btnBack) {
                    AbstractSsvideoPlayActivity.this.onBackPressed();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$h */
    public class C24903h implements AdapterView.OnItemClickListener {
        public C24903h() {
        }

        /* renamed from: a */
        public final void m101853a(C24893f downloadView, SSVideoLocalVideoBean localVideoBean) {
            AbstractSsvideoPlayActivity.this.f94726p1.m101724s(localVideoBean);
            localVideoBean.setDownloadStatus(2);
            downloadView.m101741o(2);
            AbstractSsvideoPlayActivity.this.f94696b0.m136384u(downloadView.m101739j(), localVideoBean);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws Resources.NotFoundException {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (AbstractSsvideoPlayActivity.this.f94726p1 == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            C24893f c24893f = (C24893f) view.getTag();
            SSVideoLocalVideoBean sSVideoLocalVideoBean = new SSVideoLocalVideoBean((SSVideoPlayListBean) AbstractSsvideoPlayActivity.this.f94671L.get(position));
            sSVideoLocalVideoBean.setModuleId(AbstractSsvideoPlayActivity.this.f94732s1);
            sSVideoLocalVideoBean.setLocalPath(new File(C39258a.m159707i(AbstractSsvideoPlayActivity.this.getApplicationContext(), "video", new String[0]).getDirectory(), sSVideoLocalVideoBean.getFileName() + ".mp4").getAbsolutePath());
            if (c24893f.m101737h() == -1) {
                AbstractSsvideoPlayActivity.this.f94720m1.m102206o(position, !AbstractSsvideoPlayActivity.this.f94720m1.m102201j(position));
                AbstractSsvideoPlayActivity.this.m101762F6();
            } else if (c24893f.m101737h() == 1) {
                m101853a(c24893f, sSVideoLocalVideoBean);
            } else if (c24893f.m101737h() == 2) {
                AbstractSsvideoPlayActivity.this.f94726p1.m101726u(sSVideoLocalVideoBean, c24893f);
                sSVideoLocalVideoBean.setDownloadStatus(1);
                c24893f.m101741o(1);
                AbstractSsvideoPlayActivity.this.f94696b0.m136384u(c24893f.m101739j(), sSVideoLocalVideoBean);
            } else if (c24893f.m101737h() == 0) {
                C6335d.m22919d().mo22907e(AbstractSsvideoPlayActivity.this.f94692a, "onItemClick DOWNLOAD_STATUS_COMPLETE");
            } else if (c24893f.m101737h() == 3) {
                m101853a(c24893f, sSVideoLocalVideoBean);
            }
            AbstractSsvideoPlayActivity.this.f94720m1.notifyDataSetChanged();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$i */
    public class C24904i implements SeekBar.OnSeekBarChangeListener {
        public C24904i() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            AbstractSsvideoPlayActivity.this.f94739w = true;
            if (AbstractSsvideoPlayActivity.this.f94690Z.m102164g() == 2) {
                AbstractSsvideoPlayActivity.this.f94688Y.removeMessages(2);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            int id2 = seekBar.getId();
            if (id2 == C25727R.id.video_sb_process_play) {
                AbstractSsvideoPlayActivity.this.m101778Q6(progress);
            } else if (id2 == C25727R.id.video_sb_volume) {
                AbstractSsvideoPlayActivity.this.f94661C = progress;
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int id2 = seekBar.getId();
            int progress = seekBar.getProgress();
            if (id2 == C25727R.id.video_sb_process_play) {
                AbstractSsvideoPlayActivity abstractSsvideoPlayActivity = AbstractSsvideoPlayActivity.this;
                if (progress < abstractSsvideoPlayActivity.f94660B1 || abstractSsvideoPlayActivity.f94675P) {
                    AbstractSsvideoPlayActivity.this.f94690Z.m102176s(progress);
                    AbstractSsvideoPlayActivity.this.f94719m.setVisibility(0);
                    C6335d.m22919d().mo22909i(AbstractSsvideoPlayActivity.this.f94692a, "lastSavedProgress before:" + AbstractSsvideoPlayActivity.this.f94677Q);
                    AbstractSsvideoPlayActivity.this.f94677Q = progress;
                    C6335d.m22919d().mo22909i(AbstractSsvideoPlayActivity.this.f94692a, "lastSavedProgress after stop current:" + AbstractSsvideoPlayActivity.this.f94677Q);
                }
            } else if (id2 == C25727R.id.video_sb_volume) {
                AbstractSsvideoPlayActivity.this.f94661C = progress;
                AbstractSsvideoPlayActivity.this.f94745z.setStreamVolume(3, (AbstractSsvideoPlayActivity.this.f94657A * AbstractSsvideoPlayActivity.this.f94661C) / 100, 0);
                if (AbstractSsvideoPlayActivity.this.f94661C == 0) {
                    AbstractSsvideoPlayActivity.this.f94713j.setBackgroundResource(C25727R.drawable.video_view_volume_switch_mute);
                } else {
                    AbstractSsvideoPlayActivity.this.f94713j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
                }
            }
            AbstractSsvideoPlayActivity.this.f94739w = false;
            if (AbstractSsvideoPlayActivity.this.f94690Z.m102164g() == 2 && AbstractSsvideoPlayActivity.this.f94708g1.getVisibility() == 8) {
                AbstractSsvideoPlayActivity.this.f94688Y.sendEmptyMessageDelayed(2, 5000L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.AbstractSsvideoPlayActivity$j */
    public class HandlerC24905j extends Handler {
        public static final int CHANGE_SERIES_INFO = 5;
        public static final int HIDE_CTRL_BAR = 2;
        public static final int PLAY_LIST_ITEM = 1;
        public static final int PLAY_LIST_OK = 0;
        public static final int READY_TO_PLAY = 3;
        public static final int SAVE_PLAY_PROGRESS = 4;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC24905j() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        AbstractSsvideoPlayActivity.this.m101784T6(8);
                    } else if (i11 != 3) {
                        if (i11 == 5) {
                            AbstractSsvideoPlayActivity abstractSsvideoPlayActivity = AbstractSsvideoPlayActivity.this;
                            abstractSsvideoPlayActivity.f94682V = (VideoSeriesInfo) msg.obj;
                            abstractSsvideoPlayActivity.f94720m1.m102207p(AbstractSsvideoPlayActivity.this.f94682V.getSerid());
                            AbstractSsvideoPlayActivity.this.f94720m1.notifyDataSetChanged();
                        }
                    } else if (AbstractSsvideoPlayActivity.this.f94741x && AbstractSsvideoPlayActivity.this.f94743y) {
                        C6335d.m22919d().mo22935D("ready .................");
                        if (AbstractSsvideoPlayActivity.this.f94670K != null) {
                            AbstractSsvideoPlayActivity abstractSsvideoPlayActivity2 = AbstractSsvideoPlayActivity.this;
                            String strM101820q6 = abstractSsvideoPlayActivity2.m101820q6(abstractSsvideoPlayActivity2.f94670K);
                            if (!TextUtils.isEmpty(strM101820q6)) {
                                AbstractSsvideoPlayActivity.this.m101760E6(strM101820q6);
                            }
                        }
                    }
                } else {
                    SSVideoPlayListBean sSVideoPlayListBean = (SSVideoPlayListBean) msg.obj;
                    if (sSVideoPlayListBean != null) {
                        sSVideoPlayListBean.setnVideoType(1);
                    }
                }
            } else {
                List<SSVideoPlayListBean> list = (List) msg.obj;
                if (list != null) {
                    for (SSVideoPlayListBean sSVideoPlayListBean2 : list) {
                        if (!C6782k.m24737l(sSVideoPlayListBean2.getStrVideoFileName())) {
                            sSVideoPlayListBean2.setStrVideoFileName(sSVideoPlayListBean2.getStrVideoFileName());
                        } else if (!C6782k.m24737l(sSVideoPlayListBean2.getStrVideoName())) {
                            sSVideoPlayListBean2.setStrVideoFileName(sSVideoPlayListBean2.getStrVideoName());
                        } else {
                            VideoSeriesInfo videoSeriesInfo = AbstractSsvideoPlayActivity.this.f94682V;
                            if (videoSeriesInfo != null) {
                                sSVideoPlayListBean2.setStrVideoFileName(videoSeriesInfo.getTitle());
                            }
                        }
                        sSVideoPlayListBean2.setnVideoType(1);
                        AbstractSsvideoPlayActivity.this.m101816n6(sSVideoPlayListBean2);
                    }
                }
                AbstractSsvideoPlayActivity.this.f94727q.setEnabled(true);
                AbstractSsvideoPlayActivity.this.f94727q.setBackgroundResource(C25727R.drawable.media_list_btn_normal);
                AbstractSsvideoPlayActivity.this.m101758D6();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D6 */
    public void m101758D6() {
        this.f94673N = 1;
        if (getIntent().getIntExtra("position", -1) > -1) {
            this.f94673N = getIntent().getIntExtra("position", -1) + 1;
        } else {
            SSVideoPlayListBean sSVideoPlayListBeanM101817o6 = m101817o6();
            if (sSVideoPlayListBeanM101817o6 != null) {
                int iIntValue = sSVideoPlayListBeanM101817o6.getnCurrentPlay().intValue();
                this.f94673N = iIntValue;
                if (iIntValue < 1) {
                    this.f94673N = 1;
                }
                this.f94674O = sSVideoPlayListBeanM101817o6.getLastPlay();
            } else if (!this.f94671L.isEmpty()) {
                this.f94671L.get(0).setModuleId(this.f94732s1);
                this.f94693a0.m136400m(this.f94671L.get(0));
            }
        }
        int i11 = this.f94673N;
        if (i11 > this.f94674O) {
            this.f94674O = i11;
        }
        int size = this.f94671L.size();
        int i12 = this.f94673N;
        if (size < i12) {
            C6518a.m23606k(this, "当前资源不可用").m23623s();
            finish();
            m101844L6(AbstractC35199a.f133014b);
            return;
        }
        this.f94694a1.m102190f(i12 - 1);
        this.f94694a1.notifyDataSetChanged();
        this.f94670K = this.f94671L.get(this.f94673N - 1);
        this.f94743y = true;
        this.f94663D = m101821r6();
        C6335d.m22919d().mo22935D("playOnlineVideo <<<<<<<<<<");
        this.f94688Y.sendEmptyMessage(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G6 */
    public void m101764G6() {
        this.f94663D = 0;
        this.f94664E = "00:00";
        this.f94703e.setText("00:00");
        this.f94701d.setText("00:00");
        this.f94721n.setProgress(0);
        this.f94721n.setEnabled(false);
        this.f94711i.setBackgroundResource(C25727R.drawable.video_view_pause);
        this.f94711i.setEnabled(false);
        m101789V6(true);
    }

    /* renamed from: V6 */
    private void m101789V6(boolean show) {
        if (!show) {
            if (this.f94729r.getVisibility() == 0) {
                this.f94729r.setVisibility(8);
            }
            this.f94715k.setImageDrawable(null);
            this.f94715k.setVisibility(8);
            this.f94719m.setVisibility(0);
            return;
        }
        if (C37816f.f139608a) {
            this.f94715k.setImageResource(C25727R.drawable.audio_view_loading);
            this.f94719m.setVisibility(0);
        } else {
            this.f94715k.setImageResource(C25727R.drawable.video_view_loading);
        }
        this.f94715k.setBackgroundColor(-16777216);
        this.f94715k.setVisibility(8);
    }

    @Override // com.chaoxing.video.player.C24942l.b
    public void onPrepared() {
        this.f94679S = true;
        this.f94677Q = -1000;
        this.f94658A1 = -10000;
        this.f94746z1 = SystemClock.currentThreadTimeMillis();
        if (this.f94690Z.m102168k() != 0 && this.f94690Z.m102166i() != 0) {
            m101780R6();
        }
        int iM102167j = this.f94690Z.m102167j();
        C6335d.m22919d().mo22909i(this.f94692a, "onPrepared() >>>>>>> length = " + iM102167j);
        this.f94721n.setMax(iM102167j);
        this.f94670K.setStrPlayTimes("" + iM102167j);
        String strM101823s6 = m101823s6(iM102167j);
        if (strM101823s6 != null) {
            this.f94664E = strM101823s6;
            m101778Q6(this.f94663D);
        }
        m101789V6(false);
        this.f94711i.setBackgroundResource(C25727R.drawable.video_view_play);
        this.f94711i.setEnabled(true);
        this.f94721n.setEnabled(true);
        this.f94721n.setProgress(this.f94663D);
        this.f94690Z.m102176s(this.f94663D);
        if (this.f94690Z.m102164g() == 2 && this.f94708g1.getVisibility() == 8) {
            this.f94688Y.sendEmptyMessageDelayed(2, 5000L);
        }
        m101771M6(this.f94732s1, this.f94682V, this.f94670K, C37816f.f139616i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A6 */
    public void m101756A6() {
        this.f94702d1.setSelected(true);
        this.f94706f1.setSelected(false);
        this.f94704e1.setSelected(false);
        this.f94710h1.setVisibility(0);
        this.f94712i1.setVisibility(8);
        this.f94714j1.setVisibility(8);
        this.f94716k1.setText(m101818p6());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F6 */
    public void m101762F6() throws Resources.NotFoundException {
        Drawable drawable;
        int iM102198g = this.f94720m1.m102198g();
        if (iM102198g > 0) {
            this.f94736u1.setTextColor(getResources().getColor(C25727R.color.btn_video_download_access));
            drawable = getResources().getDrawable(C25727R.drawable.video_download);
        } else {
            this.f94736u1.setTextColor(getResources().getColor(C25727R.color.btn_video_download_forbiden));
            drawable = getResources().getDrawable(C25727R.drawable.btn_video_download_left);
        }
        drawable.setBounds(this.f94736u1.getCompoundDrawables()[0].getBounds());
        this.f94736u1.setCompoundDrawables(drawable, null, null, null);
        this.f94736u1.setText("下载（" + iM102198g + "）");
    }

    /* renamed from: K6 */
    private void m101769K6() {
        if (this.f94682V == null) {
            return;
        }
        VideoPlayRecordInfo videoPlayRecordInfo = new VideoPlayRecordInfo();
        videoPlayRecordInfo.setSeriesId(this.f94682V.getSerid());
        videoPlayRecordInfo.setVideoEpisode(this.f94673N - 1);
        videoPlayRecordInfo.setTotlaLength(this.f94690Z.m102167j());
        videoPlayRecordInfo.setPlayLength(this.f94721n.getProgress());
        boolean zM136419m = this.f94697b1.m136419m(videoPlayRecordInfo);
        C6335d.m22919d().mo22909i(this.f94692a, "savePlayProgress " + zM136419m);
    }

    /* renamed from: M6 */
    private void m101771M6(int module, VideoSeriesInfo seriesinfo, SSVideoPlayListBean videoInfo, String action) {
        Intent intent = new Intent(action);
        intent.putExtra("videoId", videoInfo.getStrVideoId());
        intent.putExtra("videoName", videoInfo.getStrVideoFileName());
        if (seriesinfo != null) {
            intent.putExtra("seriesName", seriesinfo.getTitle());
            intent.putExtra("seriesId", seriesinfo.getSerid());
        }
        intent.putExtra("module", module);
        sendBroadcast(intent);
    }

    /* renamed from: N6 */
    private void m101772N6() {
        ViewOnClickListenerC24902g viewOnClickListenerC24902g = new ViewOnClickListenerC24902g();
        this.f94707g.setOnClickListener(viewOnClickListenerC24902g);
        this.f94705f.setOnClickListener(viewOnClickListenerC24902g);
        this.f94711i.setOnClickListener(viewOnClickListenerC24902g);
        this.f94713j.setOnClickListener(viewOnClickListenerC24902g);
        this.f94721n.setOnSeekBarChangeListener(new C24904i());
        this.f94723o.setOnSeekBarChangeListener(new C24904i());
        this.f94727q.setOnClickListener(viewOnClickListenerC24902g);
        this.f94731s.setOnClickListener(viewOnClickListenerC24902g);
        this.f94669J.setOnClickListener(viewOnClickListenerC24902g);
        this.f94702d1.setOnClickListener(viewOnClickListenerC24902g);
        this.f94704e1.setOnClickListener(viewOnClickListenerC24902g);
        this.f94706f1.setOnClickListener(viewOnClickListenerC24902g);
        this.f94736u1.setOnClickListener(viewOnClickListenerC24902g);
        this.f94709h.setOnClickListener(viewOnClickListenerC24902g);
    }

    /* renamed from: P6 */
    private void m101776P6() {
        this.f94690Z.m102175r();
        m101764G6();
        if (!this.f94679S && !this.f94681U) {
            if (this.f94672M != 1) {
                if (this.f94680T) {
                    C6518a.m23606k(this.f94695b, "该视频无法播放").m23623s();
                    return;
                } else {
                    C6518a.m23606k(this.f94695b, "该视频不存在").m23623s();
                    return;
                }
            }
            String strVideoRemoteUrl = this.f94670K.getStrVideoRemoteUrl();
            if (C6782k.m24737l(strVideoRemoteUrl)) {
                C6518a.m23606k(this.f94695b, "该视频无法播放").m23623s();
                return;
            } else {
                m101760E6(strVideoRemoteUrl);
                return;
            }
        }
        if (this.f94673N + 1 > this.f94671L.size() || this.f94672M != 1) {
            return;
        }
        int i11 = this.f94673N;
        int i12 = i11 + 1;
        this.f94673N = i12;
        if (i12 > this.f94674O) {
            this.f94674O = i12;
        }
        this.f94694a1.m102190f(i11);
        this.f94694a1.notifyDataSetChanged();
        SSVideoPlayListBean sSVideoPlayListBean = this.f94671L.get(this.f94673N - 1);
        this.f94670K = sSVideoPlayListBean;
        m101760E6(m101820q6(sSVideoPlayListBean));
    }

    /* renamed from: R6 */
    private void m101780R6() {
        new DisplayMetrics();
        DisplayMetrics displayMetrics = getApplicationContext().getResources().getDisplayMetrics();
        this.f94666G = displayMetrics.widthPixels;
        this.f94667H = displayMetrics.heightPixels;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f94717l.getLayoutParams();
        layoutParams.width = this.f94666G;
        double dM102168k = this.f94690Z.m102168k();
        int iM102166i = (int) ((this.f94666G / dM102168k) * this.f94690Z.m102166i());
        layoutParams.height = iM102166i;
        int i11 = this.f94667H;
        if (iM102166i > i11) {
            layoutParams.height = i11;
            layoutParams.width = (int) ((i11 / this.f94690Z.m102166i()) * dM102168k);
        }
        this.f94717l.setLayoutParams(layoutParams);
        this.f94725p.setFixedSize(layoutParams.width, layoutParams.height);
    }

    /* renamed from: S6 */
    private void m101781S6() {
        SurfaceHolder holder = this.f94717l.getHolder();
        this.f94725p = holder;
        holder.addCallback(this);
        this.f94725p.setFormat(1);
        this.f94690Z.m102181x(this.f94725p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T6 */
    public void m101784T6(final int visibility) {
        if (this.f94676P0 == null) {
            this.f94676P0 = AnimationUtils.loadAnimation(this.f94695b, C25727R.anim.slide_alpha_in_top);
        }
        if (this.f94683V0 == null) {
            this.f94683V0 = AnimationUtils.loadAnimation(this.f94695b, C25727R.anim.slide_alpha_in_bottom);
        }
        if (this.f94685W0 == null) {
            this.f94685W0 = AnimationUtils.loadAnimation(this.f94695b, C25727R.anim.slide_alpha_out_top);
        }
        if (this.f94687X0 == null) {
            this.f94687X0 = AnimationUtils.loadAnimation(this.f94695b, C25727R.anim.slide_alpha_out_bottom);
        }
        if (this.f94689Y0 == null) {
            this.f94689Y0 = AnimationUtils.loadAnimation(this.f94695b, C25727R.anim.slide_alpha_in_right);
        }
        if (this.f94691Z0 == null) {
            this.f94691Z0 = AnimationUtils.loadAnimation(this.f94695b, C25727R.anim.slide_alpha_out_right);
        }
        if (visibility == 0) {
            this.f94668I.setVisibility(visibility);
            this.f94669J.setVisibility(visibility);
            this.f94700c1.setVisibility(visibility);
            this.f94668I.startAnimation(this.f94683V0);
            this.f94669J.startAnimation(this.f94676P0);
            this.f94700c1.startAnimation(this.f94689Y0);
            return;
        }
        this.f94669J.startAnimation(this.f94685W0);
        this.f94668I.startAnimation(this.f94687X0);
        this.f94700c1.startAnimation(this.f94691Z0);
        this.f94668I.setVisibility(visibility);
        this.f94669J.setVisibility(visibility);
        this.f94700c1.setVisibility(visibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U6 */
    public void m101787U6(boolean isShow) {
        int iM23592a = (int) C6514d.m23592a(this, 300.0f);
        if (isShow) {
            this.f94688Y.removeMessages(2);
            m101827u6(iM23592a, 500);
            m101835y6(iM23592a, 500);
        } else {
            m101829v6(iM23592a, 500);
            m101837z6(iM23592a, 500);
            this.f94688Y.sendEmptyMessageDelayed(2, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W6 */
    public void m101792W6(int position) {
        VideoSeriesInfo videoSeriesInfo;
        SSVideoLocalVideoBean sSVideoLocalVideoBean = new SSVideoLocalVideoBean(this.f94671L.get(position));
        sSVideoLocalVideoBean.setModuleId(this.f94732s1);
        sSVideoLocalVideoBean.setLocalPath(new File(C39258a.m159707i(getApplicationContext(), "video", new String[0]).getDirectory(), sSVideoLocalVideoBean.getFileName() + ".mp4").getAbsolutePath());
        sSVideoLocalVideoBean.setDownloadStatus(1);
        if (this.f94696b0.m136369e(sSVideoLocalVideoBean.getVideoId())) {
            this.f94696b0.m136382s(sSVideoLocalVideoBean);
            return;
        }
        this.f94696b0.m136379p(sSVideoLocalVideoBean);
        if (this.f94699c0.m136425c(sSVideoLocalVideoBean.getSeriesId()) || (videoSeriesInfo = this.f94682V) == null) {
            return;
        }
        this.f94699c0.m136430i(videoSeriesInfo);
    }

    private void injectViews() {
        this.f94698c = (TextView) findViewById(C25727R.id.video_tv_video_name);
        this.f94705f = (Button) findViewById(C25727R.id.video_ib_download);
        this.f94707g = (Button) findViewById(C25727R.id.video_ib_video_detail_info);
        this.f94711i = (ImageButton) findViewById(C25727R.id.video_ib_play_pause);
        this.f94713j = (ImageButton) findViewById(C25727R.id.video_ib_volume_switch);
        this.f94717l = (SurfaceView) findViewById(C25727R.id.video_sv_show_video);
        this.f94719m = findViewById(C25727R.id.video_pb_wait);
        this.f94701d = (TextView) findViewById(C25727R.id.video_tv_total_time);
        this.f94703e = (TextView) findViewById(C25727R.id.video_tv_current_time);
        this.f94721n = (SeekBar) findViewById(C25727R.id.video_sb_process_play);
        this.f94723o = (SeekBar) findViewById(C25727R.id.video_sb_volume);
        this.f94715k = (ImageView) findViewById(C25727R.id.video_iv_wait);
        this.f94669J = (RelativeLayout) findViewById(C25727R.id.video_relativeLayout_toolbar);
        this.f94668I = findViewById(C25727R.id.view_video_ctrl);
        ImageButton imageButton = (ImageButton) findViewById(C25727R.id.video_list_btn);
        this.f94727q = imageButton;
        imageButton.setEnabled(false);
        this.f94729r = (RelativeLayout) findViewById(C25727R.id.video_screen_paly);
        this.f94731s = (ImageButton) findViewById(C25727R.id.iv_screen_paly);
        this.f94733t = (RelativeLayout) findViewById(C25727R.id.video_list_view);
        this.f94735u = (GridView) findViewById(C25727R.id.gvConten);
        this.f94700c1 = findViewById(C25727R.id.llHandle);
        this.f94708g1 = findViewById(C25727R.id.flMenuContent);
        this.f94702d1 = (ImageButton) findViewById(C25727R.id.ibtnMenuSummary);
        this.f94704e1 = (ImageButton) findViewById(C25727R.id.ibtnMenuCatalog);
        ImageButton imageButton2 = (ImageButton) findViewById(C25727R.id.ibtnMenuDownload);
        this.f94706f1 = imageButton2;
        imageButton2.setVisibility(8);
        this.f94710h1 = findViewById(C25727R.id.llSummary);
        this.f94712i1 = findViewById(C25727R.id.llCatalog);
        this.f94714j1 = findViewById(C25727R.id.llDownload);
        this.f94716k1 = (TextView) findViewById(C25727R.id.tvSummary);
        this.f94718l1 = (GridView) findViewById(C25727R.id.gvDownloadContent);
        this.f94736u1 = (Button) findViewById(C25727R.id.btnDownloadVideos);
        this.f94709h = (Button) findViewById(C25727R.id.btnBack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m6 */
    public void m101814m6(String m_path) {
        C33692g c33692g = this.f94696b0;
        if ((c33692g != null ? c33692g.m136374j(this.f94670K.getStrVideoId()) : null) != null) {
            C6518a.m23606k(this.f94695b, "该视频已经存在").m23617m(1).m23623s();
            return;
        }
        Intent intent = new Intent(this.f94695b, (Class<?>) FileService.class);
        Bundle bundle = new Bundle();
        bundle.putInt("op", 0);
        bundle.putSerializable("localVideoBean", new SSVideoLocalVideoBean(this.f94670K));
        intent.putExtras(bundle);
        startService(intent);
        C6518a.m23606k(this.f94695b, "视频已经开始下载").m23617m(1).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n6 */
    public void m101816n6(final SSVideoPlayListBean playListBean) {
        int iLastIndexOf;
        VideoSeriesInfo videoSeriesInfo = this.f94682V;
        if (videoSeriesInfo != null) {
            playListBean.setStrAbstract(videoSeriesInfo.getAbstracts());
            playListBean.setStrScore(this.f94682V.getScore());
            playListBean.setStrScoreCount(this.f94682V.getScoreCount());
            playListBean.setStrCateName(this.f94682V.getSubject());
        }
        String strRemoteCoverUrl = playListBean.getStrRemoteCoverUrl();
        if (strRemoteCoverUrl != null && (iLastIndexOf = strRemoteCoverUrl.lastIndexOf(46)) != -1) {
            playListBean.setStrCoverName(playListBean.getStrVideoFileName() + strRemoteCoverUrl.substring(iLastIndexOf));
        }
        this.f94671L.add(playListBean);
    }

    /* renamed from: o6 */
    private SSVideoPlayListBean m101817o6() {
        C33693h c33693h = this.f94693a0;
        if (c33693h == null) {
            return null;
        }
        try {
            return c33693h.m136395g(this.f94682V.getSerid());
        } catch (SQLException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: p6 */
    private String m101818p6() {
        String str;
        VideoSeriesInfo videoSeriesInfo = this.f94682V;
        if (videoSeriesInfo != null) {
            if (TextUtils.isEmpty(videoSeriesInfo.getKeySpeaker())) {
                str = "";
            } else {
                str = "讲师：" + this.f94682V.getKeySpeaker() + "\n";
            }
            if (!TextUtils.isEmpty(this.f94682V.getSpeakerPosition())) {
                str = str + "职位：" + this.f94682V.getSpeakerPosition() + "\n";
            }
            if (!TextUtils.isEmpty(this.f94682V.getSpeakerIntroduction())) {
                str = str + "讲师简介：" + this.f94682V.getSpeakerIntroduction() + "\n";
            }
            if (!TextUtils.isEmpty(this.f94682V.getAbstracts())) {
                str = str + "  " + this.f94682V.getAbstracts();
            }
        } else {
            str = "";
        }
        return str.trim().equals("") ? "暂无简介" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q6 */
    public String m101820q6(SSVideoPlayListBean videoBean) {
        return this.f94670K.getnVideoType().intValue() == 1 ? this.f94670K.getStrVideoRemoteUrl() : this.f94738v1 ? this.f94740w1 : this.f94670K.getStrVideoLocalPath();
    }

    /* renamed from: r6 */
    private int m101821r6() {
        C33693h c33693h;
        SSVideoPlayListBean sSVideoPlayListBeanM136395g;
        SSVideoPlayListBean sSVideoPlayListBean = this.f94670K;
        if (sSVideoPlayListBean == null || (c33693h = this.f94693a0) == null) {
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
        this.f94693a0.m136400m(this.f94670K);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t6 */
    public void m101825t6() {
        this.f94702d1.setSelected(false);
        this.f94706f1.setSelected(false);
        this.f94704e1.setSelected(true);
        this.f94710h1.setVisibility(8);
        this.f94712i1.setVisibility(0);
        this.f94714j1.setVisibility(8);
    }

    /* renamed from: u6 */
    private void m101827u6(final int deltaX, int duration) {
        TranslateAnimation translateAnimation = new TranslateAnimation(deltaX, 0.0f, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(duration);
        translateAnimation.setAnimationListener(new AnimationAnimationListenerC24898c());
        this.f94722n1 = true;
        this.f94708g1.startAnimation(translateAnimation);
    }

    /* renamed from: v6 */
    private void m101829v6(final int deltaX, int duration) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, deltaX, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(duration);
        translateAnimation.setAnimationListener(new AnimationAnimationListenerC24899d());
        this.f94722n1 = true;
        this.f94708g1.startAnimation(translateAnimation);
    }

    /* renamed from: w6 */
    private void m101831w6() {
        this.f94702d1.setSelected(false);
        this.f94706f1.setSelected(false);
        this.f94704e1.setSelected(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x6 */
    public void m101833x6() {
        this.f94702d1.setSelected(false);
        this.f94706f1.setSelected(true);
        this.f94704e1.setSelected(false);
        this.f94710h1.setVisibility(8);
        this.f94712i1.setVisibility(8);
        this.f94714j1.setVisibility(0);
    }

    /* renamed from: y6 */
    private void m101835y6(final int deltaX, int duration) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -deltaX, 0.0f, 0.0f);
        translateAnimation.setAnimationListener(new AnimationAnimationListenerC24900e(deltaX));
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(duration);
        this.f94700c1.startAnimation(translateAnimation);
    }

    /* renamed from: z6 */
    private void m101837z6(final int deltaX, int duration) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f94700c1.getLayoutParams();
        layoutParams.rightMargin -= deltaX;
        this.f94700c1.setLayoutParams(layoutParams);
        this.f94700c1.clearAnimation();
        m101831w6();
    }

    @Override // com.chaoxing.video.player.AbstractC24940j.b
    /* renamed from: A2 */
    public void mo101838A2(List<SSVideoPlayListBean> playList, VideoSeriesInfo seriesInfo, int totalPages, int nowPage) {
        if (seriesInfo != null) {
            this.f94688Y.obtainMessage(5, seriesInfo).sendToTarget();
        }
        if (playList == null || playList.size() <= 0) {
            return;
        }
        this.f94688Y.obtainMessage(0, playList).sendToTarget();
    }

    /* renamed from: B6 */
    public void m101839B6() {
        SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
        this.f94670K = sSVideoPlayListBean;
        sSVideoPlayListBean.setnVideoType(2);
        String strReplaceAll = this.f94684W.getData().getPath().replaceAll("file://", "");
        this.f94670K.setStrVideoId("" + strReplaceAll.hashCode());
        this.f94670K.setStrVideoLocalPath(strReplaceAll);
        this.f94671L.add(this.f94670K);
        File file = new File(strReplaceAll);
        if (file.exists()) {
            this.f94680T = true;
            String name = file.getName();
            this.f94670K.setStrVideoFileName(name.substring(0, name.lastIndexOf(46)));
            m101847j6(file.getAbsolutePath());
            return;
        }
        C6335d.m22919d().mo22905d("testVideo", "playExternalVideo-Path:" + strReplaceAll);
    }

    /* renamed from: C6 */
    public void m101840C6() {
        SSVideoPlayListBean sSVideoPlayListBean = (SSVideoPlayListBean) this.f94686X.getSerializable("playListBean");
        this.f94670K = sSVideoPlayListBean;
        sSVideoPlayListBean.setnVideoType(0);
        this.f94670K.setModuleId(this.f94732s1);
        this.f94671L.add(this.f94670K);
        File file = new File(m101820q6(this.f94670K));
        if (file.exists()) {
            m101847j6(file.getAbsolutePath());
        }
    }

    /* renamed from: H6 */
    public void m101841H6() {
        C33693h c33693h;
        VideoSeriesInfo videoSeriesInfo = this.f94682V;
        if (videoSeriesInfo == null || (c33693h = this.f94693a0) == null) {
            return;
        }
        int size = 0;
        try {
            SSVideoPlayListBean sSVideoPlayListBeanM136395g = c33693h.m136395g(videoSeriesInfo.getSerid());
            if (sSVideoPlayListBeanM136395g != null) {
                size = sSVideoPlayListBeanM136395g.getTotalCount();
            }
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
        if (this.f94721n.getProgress() > 0) {
            if (this.f94671L.size() > size) {
                size = this.f94671L.size();
            }
            int i11 = size;
            if (this.f94670K != null) {
                this.f94693a0.m136402o(this.f94682V.getSerid(), this.f94673N, this.f94721n.getProgress(), this.f94677Q, i11, this.f94732s1, this.f94670K.getStrVideoFileName());
                this.f94693a0.m136403p(this.f94682V.getSerid(), this.f94674O, this.f94732s1);
                m101769K6();
            }
        }
        C6335d.m22919d().mo22909i(this.f94692a, "curVideoProcess >>>>>>> " + this.f94663D);
    }

    /* renamed from: L6 */
    public void m101844L6(String action) {
        Intent intent = new Intent();
        intent.setAction(action);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: X6 */
    public void mo101845X6() {
        this.f94690Z.m102183z();
        C24942l c24942l = this.f94690Z;
        if (c24942l != null) {
            c24942l.m102178u(null);
        }
        SurfaceHolder surfaceHolder = this.f94725p;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this);
        }
        this.f94681U = true;
        m101844L6(AbstractC35199a.f133014b);
        m101848k6();
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: a3 */
    public void mo101846a3(int what) {
        if (what == 701) {
            if (this.f94690Z.m102170m()) {
                this.f94711i.setBackgroundResource(C25727R.drawable.video_view_pause);
                this.f94690Z.m102171n();
            }
            this.f94719m.setVisibility(0);
            C6335d.m22919d().mo22905d("ceshi", "开始缓存");
            return;
        }
        if (what != 702) {
            return;
        }
        if (!this.f94690Z.m102170m() && !this.f94678R) {
            this.f94711i.setBackgroundResource(C25727R.drawable.video_view_play);
            this.f94690Z.m102172o();
        }
        this.f94719m.setVisibility(8);
        C6335d.m22919d().mo22905d("ceshi", "缓存完成");
    }

    /* renamed from: k6 */
    public final void m101848k6() {
        if (TextUtils.isEmpty(this.f94740w1)) {
            return;
        }
        File file = new File(C39258a.m159705g(this, C39258a.f142641e, new String[0]).getDirectory(), C37816f.f139619l);
        if (file.exists() && this.f94738v1) {
            C37812b.m155547g().m155551d(file.getAbsolutePath());
        }
    }

    @Override // com.chaoxing.video.player.C24942l.b
    public void onError() {
        if (this.f94681U) {
            return;
        }
        String strM101820q6 = m101820q6(this.f94670K);
        this.f94690Z.m102175r();
        m101789V6(true);
        m101760E6(strM101820q6);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        AudioManager audioManager;
        if (keyCode == 25) {
            AudioManager audioManager2 = this.f94745z;
            if (audioManager2 != null) {
                this.f94657A = audioManager2.getStreamMaxVolume(3);
                int streamVolume = this.f94745z.getStreamVolume(3) - 1;
                this.f94659B = streamVolume;
                this.f94745z.setStreamVolume(3, streamVolume, 0);
                this.f94723o.setProgress((this.f94659B * 100) / this.f94657A);
                if (this.f94659B == 0) {
                    this.f94713j.setBackgroundResource(C25727R.drawable.video_view_volume_switch_mute);
                } else {
                    this.f94713j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
                }
            }
        } else if (keyCode == 24 && (audioManager = this.f94745z) != null) {
            this.f94657A = audioManager.getStreamMaxVolume(3);
            int streamVolume2 = this.f94745z.getStreamVolume(3) + 1;
            this.f94659B = streamVolume2;
            this.f94745z.setStreamVolume(3, streamVolume2, 0);
            this.f94723o.setProgress((this.f94659B * 100) / this.f94657A);
            if (this.f94659B == 0) {
                this.f94713j.setBackgroundResource(C25727R.drawable.video_view_volume_switch_mute);
            } else {
                this.f94713j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
            }
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f94724o1) {
            this.f94724o1 = false;
            m101787U6(false);
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            if (this.f94690Z.m102164g() == 2) {
                this.f94688Y.removeMessages(2);
            }
            if (this.f94669J.getVisibility() == 8) {
                m101784T6(0);
            } else {
                m101784T6(8);
            }
        } else if (action == 1 && this.f94690Z.m102164g() == 2 && this.f94690Z.m102170m()) {
            this.f94688Y.sendEmptyMessageDelayed(2, 5000L);
        }
        return super.onTouchEvent(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E6 */
    public void m101760E6(final String videoPath) {
        C6335d.m22919d().mo22909i(this.f94692a, "videoPath = " + videoPath);
        if (videoPath == null) {
            m101776P6();
            return;
        }
        this.f94698c.setText(this.f94670K.getStrVideoFileName());
        this.f94690Z.m102182y(videoPath);
        C33410b.m135348a().m135350c(this, videoPath, getSupportLoaderManager(), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q6 */
    public void m101778Q6(int progress) {
        String strM101823s6 = m101823s6(progress);
        this.f94665F = strM101823s6;
        if (strM101823s6 != null && this.f94664E != null) {
            this.f94703e.setText(strM101823s6);
            this.f94701d.setText(this.f94664E);
        }
    }

    /* renamed from: s6 */
    private String m101823s6(int intLen) {
        return String.format("%02d:%02d", Integer.valueOf(intLen / 60000), Integer.valueOf((intLen % 60000) / 1000));
    }

    /* renamed from: j6 */
    public final void m101847j6(final String videoPath) {
        C37815e.m155571b(new RunnableC24896a(videoPath, getApplicationContext()));
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: n */
    public void mo101850n() {
        C6335d.m22919d().mo22909i(this.f94692a, "onCompletion() >>>>>>> ");
        this.f94693a0.m136391c(this.f94670K.getStrSeriesId());
        m101776P6();
        m101848k6();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        mo101845X6();
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (getResources().getConfiguration().orientation == 2) {
            m101780R6();
        } else if (getResources().getConfiguration().orientation == 1) {
            m101780R6();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.ssvideo_player);
        this.f94695b = this;
        this.f94688Y = new HandlerC24905j();
        Intent intent = getIntent();
        this.f94684W = intent;
        this.f94675P = intent.getBooleanExtra("canTraceAfter", true);
        this.f94732s1 = this.f94684W.getIntExtra("moduleId", 0);
        injectViews();
        m101772N6();
        C24942l c24942l = new C24942l(this.f94695b);
        this.f94690Z = c24942l;
        c24942l.m102178u(this);
        m101781S6();
        this.f94713j.setBackgroundResource(C25727R.drawable.video_view_volume_switch);
        m101764G6();
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.f94745z = audioManager;
        this.f94657A = audioManager.getStreamMaxVolume(3);
        int streamVolume = this.f94745z.getStreamVolume(3);
        this.f94659B = streamVolume;
        this.f94723o.setProgress((streamVolume * 100) / this.f94657A);
        this.f94693a0 = C33693h.m136388j(this.f94695b);
        this.f94696b0 = C33692g.m136364m(this.f94695b);
        this.f94697b1 = C33694i.m136407g(this.f94695b);
        this.f94728q1 = C33691f.m136356e(this.f94695b);
        this.f94699c0 = C33695j.m136422f(this.f94695b);
        this.f94671L = new ArrayList();
        C24944n c24944n = new C24944n(this.f94695b, this.f94671L);
        this.f94694a1 = c24944n;
        c24944n.m102191g(2);
        this.f94694a1.m102189e(this.f94744y1);
        this.f94735u.setAdapter((ListAdapter) this.f94694a1);
        C24945o c24945o = new C24945o(this.f94695b, this.f94671L);
        this.f94720m1 = c24945o;
        c24945o.m102205n(this.f94696b0);
        this.f94720m1.m102203l(this.f94728q1);
        this.f94718l1.setAdapter((ListAdapter) this.f94720m1);
        this.f94718l1.setOnItemClickListener(new C24903h());
        this.f94730r1 = new ServiceConnectionC24901f();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C33410b.m135348a().m135349b(this, 3);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m101841H6();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        this.f94742x1 = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        Intent intent = new Intent(this.f94695b, (Class<?>) FileDownloadService.class);
        startService(intent);
        bindService(intent, this.f94730r1, 0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        unbindService(this.f94730r1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        this.f94742x1 = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        C6335d.m22919d().mo22935D("surfaceCreated");
        this.f94741x = true;
        m101781S6();
        C24942l c24942l = this.f94690Z;
        if (c24942l != null && c24942l.m102169l()) {
            if (!this.f94678R) {
                this.f94690Z.m102172o();
            }
        } else {
            C6335d.m22919d().mo22935D("surfaceCreated <<<<<<<<<<");
            this.f94688Y.sendEmptyMessage(3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        C6335d.m22919d().mo22935D("surfaceDestroyed <<<<<<<<<<");
        this.f94741x = false;
        this.f94690Z.m102181x(null);
        if (this.f94690Z.m102170m()) {
            this.f94711i.setBackgroundResource(C25727R.drawable.video_view_pause);
            this.f94690Z.m102171n();
            this.f94690Z.m102181x(null);
            this.f94678R = true;
            C6335d.m22919d().mo22935D("surfaceDestroyed >>>>>>>>>>>");
        }
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: y */
    public void mo101851y(int progress) {
        C6335d.m22919d().mo22909i(this.f94692a, "onPlayProgress time = " + (progress / 1000));
        if (!this.f94739w) {
            this.f94721n.setProgress(progress);
        }
        if (SystemClock.currentThreadTimeMillis() - this.f94746z1 > 1000 && this.f94719m.getVisibility() != 0) {
            this.f94719m.setVisibility(0);
        }
        if (progress - 1000 > this.f94677Q) {
            this.f94746z1 = SystemClock.currentThreadTimeMillis();
            this.f94677Q = progress;
            if (this.f94660B1 < progress) {
                this.f94660B1 = progress;
            }
            if (this.f94719m.getVisibility() == 0) {
                this.f94719m.setVisibility(4);
            }
        }
        if (progress - 10000 > this.f94658A1 && !this.f94739w) {
            m101841H6();
            this.f94658A1 = progress;
        }
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: I1 */
    public void mo101842I1(String text) {
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: J */
    public void mo101843J(int currentPosition) {
    }

    @Override // com.chaoxing.video.player.C24942l.b
    /* renamed from: l */
    public void mo101849l(int percent) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }
}
