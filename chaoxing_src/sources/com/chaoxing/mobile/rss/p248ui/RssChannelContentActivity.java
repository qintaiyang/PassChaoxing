package com.chaoxing.mobile.rss.p248ui;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.viewpager.widget.ViewPager;
import bw.C3030c;
import com.alipay.sdk.widget.C4504d;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.group.C16017x;
import com.chaoxing.mobile.group.p230ui.TopicListActivity;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssNewsDetailInfo;
import com.chaoxing.mobile.rss.RssSiteInfo;
import com.chaoxing.mobile.rss.p248ui.C21882a;
import com.chaoxing.mobile.rss.p248ui.NewRssArticleFragment;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import p1126yl.C41647c;
import p1126yl.C41648d;
import p1126yl.C41649e;
import p1126yl.C41655k;
import p1126yl.C41656l;
import p1126yl.C41663s;
import p1126yl.C41666v;
import p1135yv.C41783j;
import p1161zl.C41950c;
import p1161zl.C41951d;
import p1161zl.C41954g;
import p1161zl.C41955h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssChannelContentActivity extends DefaultFragmentActivity implements ServiceConnection, AbsListView.OnScrollListener, C21882a.b, ViewPager.OnPageChangeListener, View.OnClickListener, PullToRefreshListView.InterfaceC26152c, NewRssArticleFragment.OnAddRssSubscriptionListener {

    /* renamed from: A */
    public int f80599A;

    /* renamed from: B */
    public String f80600B;

    /* renamed from: C */
    public RssNewsDetailInfo f80601C;

    /* renamed from: C0 */
    public C41655k f80602C0;

    /* renamed from: D */
    public View f80603D;

    /* renamed from: F */
    public GestureDetector f80605F;

    /* renamed from: G */
    public C41951d f80606G;

    /* renamed from: H */
    public Context f80607H;

    /* renamed from: I */
    public View f80608I;

    /* renamed from: J */
    public ViewPager f80609J;

    /* renamed from: K */
    public RssViewPagerFragmentAdapter f80610K;

    /* renamed from: M */
    public boolean f80612M;

    /* renamed from: N */
    public boolean f80613N;

    /* renamed from: O */
    public boolean f80614O;

    /* renamed from: P */
    public ViewFlipper f80615P;

    /* renamed from: R */
    public ImageView f80618R;

    /* renamed from: S */
    public View f80619S;

    /* renamed from: V0 */
    public boolean f80623V0;

    /* renamed from: W0 */
    public C41656l f80625W0;

    /* renamed from: X */
    public ResourceCloudService.BinderC20952c f80626X;

    /* renamed from: X0 */
    public C41649e f80627X0;

    /* renamed from: Y */
    public C41955h f80628Y;

    /* renamed from: Y0 */
    public C41649e f80629Y0;

    /* renamed from: Z */
    public C41666v f80630Z;

    /* renamed from: Z0 */
    public C41656l f80631Z0;

    /* renamed from: a */
    public View f80632a;

    /* renamed from: a0 */
    public C41648d f80633a0;

    /* renamed from: b */
    public RelativeLayout f80635b;

    /* renamed from: b0 */
    public C41648d f80636b0;

    /* renamed from: c */
    public Button f80638c;

    /* renamed from: c0 */
    public C41655k f80639c0;

    /* renamed from: d */
    public View f80640d;

    /* renamed from: e */
    public TextView f80641e;

    /* renamed from: f */
    public LinearLayout f80642f;

    /* renamed from: g */
    public TextView f80643g;

    /* renamed from: h */
    public TextView f80644h;

    /* renamed from: i */
    public TextView f80645i;

    /* renamed from: j */
    public View f80646j;

    /* renamed from: k */
    public ImageView f80647k;

    /* renamed from: l */
    public Button f80648l;

    /* renamed from: m */
    public TextView f80649m;

    /* renamed from: n */
    public PullToRefreshListView f80650n;

    /* renamed from: o */
    public GestureRelativeLayout f80651o;

    /* renamed from: p */
    public View f80652p;

    /* renamed from: q */
    public C21882a f80653q;

    /* renamed from: r */
    public List<RssChannelItemInfo> f80654r;

    /* renamed from: s */
    public ArrayList<RssChannelItemInfo> f80655s;

    /* renamed from: t */
    public C41954g f80656t;

    /* renamed from: u */
    public RssChannelInfo f80657u;

    /* renamed from: w */
    public String f80659w;

    /* renamed from: z */
    public int f80662z;

    /* renamed from: v */
    public int f80658v = 1;

    /* renamed from: x */
    public boolean f80660x = true;

    /* renamed from: y */
    public boolean f80661y = false;

    /* renamed from: E */
    public final String f80604E = "RssChannelContentActivity";

    /* renamed from: L */
    public boolean f80611L = false;

    /* renamed from: Q */
    public boolean f80617Q = false;

    /* renamed from: T */
    public boolean f80620T = false;

    /* renamed from: U */
    public final int f80621U = 1;

    /* renamed from: V */
    public final int f80622V = 2;

    /* renamed from: W */
    public boolean f80624W = false;

    /* renamed from: P0 */
    public boolean f80616P0 = false;

    /* renamed from: a1 */
    public String f80634a1 = "";

    /* renamed from: b1 */
    public C25836a f80637b1 = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$a */
    public class C21863a extends C26058b {

        /* renamed from: a */
        public List<RssChannelItemInfo> f80663a;

        public C21863a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (RssChannelContentActivity.this.f80617Q) {
                return;
            }
            RssChannelContentActivity.this.m86549k6(this.f80663a);
            C41663s c41663s = (C41663s) obj;
            if (c41663s == null) {
                RssChannelContentActivity.m86514n5(RssChannelContentActivity.this);
            } else if (c41663s.m168784e() > RssChannelContentActivity.this.f80658v) {
                RssChannelContentActivity.this.f80660x = false;
            } else if (c41663s.m168784e() > 0) {
                RssChannelContentActivity.this.f80611L = true;
            }
            RssChannelContentActivity.this.f80635b.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssChannelContentActivity.this.m86550m6(this.f80663a, obj);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            this.f80663a = new ArrayList();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$b */
    public class C21864b extends C26058b {

        /* renamed from: a */
        public List<RssChannelItemInfo> f80665a;

        public C21864b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (RssChannelContentActivity.this.f80617Q) {
                return;
            }
            RssChannelContentActivity.this.m86549k6(this.f80665a);
            C41663s c41663s = (C41663s) obj;
            if (c41663s == null) {
                RssChannelContentActivity.m86514n5(RssChannelContentActivity.this);
                RssChannelContentActivity.this.f80660x = false;
                if (!C33960f.m137136l(RssChannelContentActivity.this.f80607H)) {
                    C6518a.m23605j(RssChannelContentActivity.this.f80607H, C25727R.string.message_no_network).m23623s();
                }
            } else if (c41663s.m168784e() > RssChannelContentActivity.this.f80658v) {
                RssChannelContentActivity.this.f80660x = false;
                if (!C33960f.m137136l(RssChannelContentActivity.this.f80607H)) {
                    C6518a.m23605j(RssChannelContentActivity.this.f80607H, C8207R.string.message_cache_without_network).m23623s();
                }
            } else if (c41663s.m168784e() > 0) {
                RssChannelContentActivity.this.f80611L = true;
            }
            RssChannelContentActivity.this.f80635b.setVisibility(8);
            C6335d.m22919d().mo22909i("RssChannelContentActivity", "loadMoreRssChannelContentOnLine onPostExecute");
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssChannelContentActivity.this.m86550m6(this.f80665a, obj);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            this.f80665a = new ArrayList();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$c */
    public class AnimationAnimationListenerC21865c implements Animation.AnimationListener {
        public AnimationAnimationListenerC21865c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            RssChannelContentActivity.this.f80609J.setOnPageChangeListener(RssChannelContentActivity.this);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            RssChannelContentActivity.this.f80609J.setOnPageChangeListener(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$d */
    public class C21866d extends TimerTask {
        public C21866d() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            RssChannelContentActivity.this.f80614O = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$e */
    public class C21867e extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f80668a;

        public C21867e(final String val$path) {
            this.f80668a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f80668a);
                RssChannelContentActivity.this.f80653q.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$f */
    public class C21868f extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f80670a;

        public C21868f(final String val$path) {
            this.f80670a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f80670a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$g */
    public class RunnableC21869g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21869g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RssChannelContentActivity.this.m86553p6();
            if (RssChannelContentActivity.this.f80659w != null && !RssChannelContentActivity.this.f80659w.equals("")) {
                RssChannelContentActivity rssChannelContentActivity = RssChannelContentActivity.this;
                rssChannelContentActivity.m86552o6(rssChannelContentActivity.f80659w);
                RssChannelContentActivity.this.f80642f.setVisibility(0);
                RssChannelContentActivity.this.f80645i.setVisibility(0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$h */
    public class C21870h extends C26058b {

        /* renamed from: a */
        public List<RssChannelItemInfo> f80672a;

        public C21870h() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (RssChannelContentActivity.this.f80617Q) {
                return;
            }
            RssChannelContentActivity.this.m86547i6(this.f80672a);
            C41663s c41663s = (C41663s) obj;
            RssChannelContentActivity.this.f80660x = false;
            if (c41663s == null || c41663s.m168780a() <= 0) {
                return;
            }
            RssChannelContentActivity.this.f80652p.setVisibility(8);
            if (this.f80672a.size() > 0) {
                RssChannelContentActivity.this.f80650n.setFooterDividersEnabled(true);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssChannelContentActivity.this.m86548j6(this.f80672a, obj);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            RssChannelContentActivity.this.f80653q.m86588d();
            this.f80672a = new ArrayList();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$i */
    public class C21871i extends C26058b {

        /* renamed from: a */
        public List<RssChannelItemInfo> f80674a;

        public C21871i() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (RssChannelContentActivity.this.f80617Q) {
                return;
            }
            C41663s c41663s = (C41663s) obj;
            if (c41663s != null) {
                if (c41663s.m168780a() == 0 && RssChannelContentActivity.this.f80653q.getCount() == 0) {
                    C6518a.m23605j(RssChannelContentActivity.this.f80607H, C8207R.string.message_no_data).m23623s();
                }
                RssChannelContentActivity.this.f80659w = c41663s.m168783d();
                if (RssChannelContentActivity.this.f80657u.getAddState() == 2 && RssChannelContentActivity.this.f80659w != null && !RssChannelContentActivity.this.f80659w.equals("")) {
                    RssChannelContentActivity rssChannelContentActivity = RssChannelContentActivity.this;
                    rssChannelContentActivity.m86552o6(rssChannelContentActivity.f80659w);
                    RssChannelContentActivity.this.f80645i.setVisibility(0);
                    RssChannelContentActivity.this.f80642f.setVisibility(0);
                }
                if (this.f80674a.size() > 0) {
                    RssChannelContentActivity.this.f80650n.setFooterDividersEnabled(true);
                }
            } else if (RssChannelContentActivity.this.f80653q.getCount() == 0 && !C33960f.m137136l(RssChannelContentActivity.this.f80607H)) {
                C6518a.m23605j(RssChannelContentActivity.this.f80607H, C25727R.string.message_no_network).m23623s();
            }
            RssChannelContentActivity.this.f80660x = false;
            RssChannelContentActivity.this.f80652p.setVisibility(8);
            if (this.f80674a.size() > 0) {
                RssChannelContentActivity.this.m86554r6();
                RssChannelContentActivity.this.m86549k6(this.f80674a);
            }
            if (RssChannelContentActivity.this.f80650n.m107122f()) {
                RssChannelContentActivity.this.f80650n.m107125i();
            }
            RssChannelContentActivity.this.f80623V0 = false;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssChannelContentActivity.this.m86548j6(this.f80674a, obj);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            this.f80674a = new ArrayList();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$j */
    public class C21872j extends C26058b {

        /* renamed from: a */
        public List<RssChannelItemInfo> f80676a;

        public C21872j() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (RssChannelContentActivity.this.f80617Q) {
                return;
            }
            RssChannelContentActivity.this.m86549k6(this.f80676a);
            C41663s c41663s = (C41663s) obj;
            RssChannelContentActivity.this.f80660x = false;
            if (c41663s == null || c41663s.m168780a() <= 0) {
                return;
            }
            RssChannelContentActivity.this.f80652p.setVisibility(8);
            if (this.f80676a.size() > 0) {
                RssChannelContentActivity.this.f80650n.setFooterDividersEnabled(true);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            RssChannelContentActivity.this.f80653q.m86588d();
            this.f80676a = new ArrayList();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssChannelContentActivity.this.m86550m6(this.f80676a, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$k */
    public class C21873k implements InterfaceC26057a {

        /* renamed from: a */
        public List<RssChannelItemInfo> f80678a;

        public C21873k() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (RssChannelContentActivity.this.f80617Q) {
                return;
            }
            C41663s c41663s = (C41663s) obj;
            if (c41663s != null && c41663s.m168780a() == 0 && RssChannelContentActivity.this.f80653q.getCount() == 0) {
                C6518a.m23605j(RssChannelContentActivity.this.f80607H, C8207R.string.message_no_data).m23623s();
            }
            if (this.f80678a.size() > 0) {
                RssChannelContentActivity.this.m86554r6();
                RssChannelContentActivity.this.m86549k6(this.f80678a);
                RssChannelContentActivity.this.f80650n.setFooterDividersEnabled(true);
            }
            RssChannelContentActivity.this.f80660x = false;
            RssChannelContentActivity.this.f80652p.setVisibility(8);
            if (RssChannelContentActivity.this.f80650n.m107122f()) {
                RssChannelContentActivity.this.f80650n.m107125i();
            }
            RssChannelContentActivity.this.f80623V0 = false;
            C6335d.m22919d().mo22909i("RssChannelContentActivity", "loadRssChannelContentOnLine onPostExecute");
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            this.f80678a = new ArrayList();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssChannelContentActivity.this.m86550m6(this.f80678a, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$l */
    public class C21874l extends GestureDetectorOnGestureListenerC26105k {
        public C21874l(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            RssChannelContentActivity.this.m86516q6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$m */
    public class C21875m implements DialogC21578r.h {
        public C21875m() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
        /* renamed from: a */
        public void mo44002a(long folderId, Resource folder) {
            RssChannelContentActivity.this.m86527I5(folderId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$n */
    public class C21876n extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ long f80682a;

        public C21876n(final long val$folderId) {
            this.f80682a = val$folderId;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) throws Throwable {
            RssChannelContentActivity.this.f80657u.setAddState(2);
            if (RssChannelContentActivity.this.f80659w != null && !RssChannelContentActivity.this.f80659w.equals("")) {
                RssChannelContentActivity rssChannelContentActivity = RssChannelContentActivity.this;
                rssChannelContentActivity.m86552o6(rssChannelContentActivity.f80659w);
                RssChannelContentActivity.this.f80642f.setVisibility(0);
                RssChannelContentActivity.this.f80645i.setVisibility(0);
            }
            C41950c.m169864r(RssChannelContentActivity.this.f80607H, System.currentTimeMillis());
            RssChannelContentActivity.this.f80661y = true;
            if (RssChannelContentActivity.this.f80626X != null) {
                RssChannelContentActivity.this.f80626X.m82737c(RssChannelContentActivity.this.f80657u, this.f80682a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$o */
    public class C21877o extends C26058b {

        /* renamed from: a */
        public List<RssChannelItemInfo> f80684a;

        public C21877o() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (RssChannelContentActivity.this.f80617Q) {
                return;
            }
            RssChannelContentActivity.this.m86547i6(this.f80684a);
            C41663s c41663s = (C41663s) obj;
            if (c41663s == null) {
                RssChannelContentActivity.m86514n5(RssChannelContentActivity.this);
            } else if (c41663s.m168784e() > RssChannelContentActivity.this.f80658v) {
                RssChannelContentActivity.this.f80660x = false;
            } else if (c41663s.m168784e() > 0) {
                RssChannelContentActivity.this.f80611L = true;
            }
            RssChannelContentActivity.this.f80635b.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            this.f80684a = new ArrayList();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssChannelContentActivity.this.m86548j6(this.f80684a, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentActivity$p */
    public class C21878p extends C26058b {

        /* renamed from: a */
        public List<RssChannelItemInfo> f80686a;

        public C21878p() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (RssChannelContentActivity.this.f80617Q) {
                return;
            }
            RssChannelContentActivity.this.m86547i6(this.f80686a);
            C41663s c41663s = (C41663s) obj;
            if (c41663s == null) {
                RssChannelContentActivity.m86514n5(RssChannelContentActivity.this);
                if (!C33960f.m137136l(RssChannelContentActivity.this.f80607H)) {
                    C6518a.m23605j(RssChannelContentActivity.this.f80607H, C25727R.string.message_no_network).m23623s();
                }
            } else if (c41663s.m168784e() > RssChannelContentActivity.this.f80658v) {
                RssChannelContentActivity.this.f80660x = false;
                if (!C33960f.m137136l(RssChannelContentActivity.this.f80607H)) {
                    C6518a.m23605j(RssChannelContentActivity.this.f80607H, C8207R.string.message_cache_without_network).m23623s();
                }
            } else if (c41663s.m168784e() > 0) {
                RssChannelContentActivity.this.f80611L = true;
            }
            RssChannelContentActivity.this.f80635b.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            this.f80686a = new ArrayList();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssChannelContentActivity.this.m86548j6(this.f80686a, obj);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        if (state == 1) {
            this.f80613N = true;
        } else if (state == 2) {
            this.f80613N = false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) throws UnsupportedEncodingException {
        if (position == 0 && positionOffsetPixels == 0 && this.f80612M && this.f80613N && !this.f80614O) {
            C6518a.m23606k(this, getString(C8207R.string.message_fisrt_article)).m23623s();
            this.f80614O = true;
            m86551n6();
        } else if (position == this.f80655s.size() - 1 && positionOffsetPixels == 0 && !this.f80660x) {
            this.f80660x = true;
            m86534T5();
        } else if (position == this.f80655s.size() - 1 && positionOffsetPixels == 0 && this.f80660x && this.f80611L && this.f80613N) {
            C6518a.m23605j(this.f80607H, C8207R.string.message_last_article).m23623s();
        }
        if (position != 0) {
            this.f80614O = false;
        }
    }

    /* renamed from: r6 */
    public final void m86554r6() {
        this.f80616P0 = true;
        this.f80653q.m86588d();
        this.f80610K.m86580e();
        this.f80653q.notifyDataSetChanged();
        this.f80610K.notifyDataSetChanged();
        this.f80658v = 1;
        this.f80611L = false;
        C41648d c41648d = this.f80633a0;
        if (c41648d != null) {
            c41648d.m106455d(true);
        }
        C41648d c41648d2 = this.f80636b0;
        if (c41648d2 != null) {
            c41648d2.m106455d(true);
        }
        C41655k c41655k = this.f80639c0;
        if (c41655k != null) {
            c41655k.m106455d(true);
        }
        C41655k c41655k2 = this.f80602C0;
        if (c41655k2 != null) {
            c41655k2.m106455d(true);
        }
    }

    private void injectViews() {
        this.f80650n = (PullToRefreshListView) findViewById(C8207R.id.lvRssChannelContent);
        this.f80652p = findViewById(C8207R.id.pbRssChannelContentWait);
        this.f80651o = (GestureRelativeLayout) findViewById(C8207R.id.mrlContainer);
        View viewFindViewById = findViewById(C8207R.id.activityTitle);
        this.f80646j = viewFindViewById;
        viewFindViewById.setVisibility(0);
        ImageView imageView = (ImageView) findViewById(C8207R.id.btnDone);
        this.f80647k = imageView;
        imageView.setVisibility(8);
        this.f80641e = (TextView) findViewById(C8207R.id.btnAdd);
        this.f80649m = (TextView) findViewById(C8207R.id.tvTitle);
        Button button = (Button) findViewById(C8207R.id.btnBack);
        this.f80648l = button;
        button.setVisibility(0);
        this.f80648l.setOnClickListener(this);
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.rss_channel_content_header, (ViewGroup) null);
        this.f80640d = viewInflate;
        this.f80642f = (LinearLayout) viewInflate.findViewById(C8207R.id.llDate);
        this.f80643g = (TextView) this.f80640d.findViewById(C8207R.id.tvMonth);
        this.f80644h = (TextView) this.f80640d.findViewById(C8207R.id.tvYear);
        this.f80645i = (TextView) this.f80640d.findViewById(C8207R.id.tvDay);
        this.f80650n.setOnRefreshListener(this);
        this.f80650n.mo107119c();
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) this.f80650n, false);
        this.f80632a = viewInflate2;
        this.f80635b = (RelativeLayout) viewInflate2.findViewById(C8207R.id.rlWaitMore);
        this.f80638c = (Button) this.f80632a.findViewById(C8207R.id.btnMore);
        this.f80650n.addFooterView(this.f80632a);
        this.f80650n.setFooterDividersEnabled(false);
        this.f80638c.setVisibility(8);
        this.f80635b.setVisibility(8);
    }

    /* renamed from: n5 */
    public static /* synthetic */ int m86514n5(RssChannelContentActivity rssChannelContentActivity) {
        int i11 = rssChannelContentActivity.f80658v - 1;
        rssChannelContentActivity.f80658v = i11;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q6 */
    public void m86516q6() {
        Intent intent = new Intent();
        intent.putExtra("isAdded", this.f80661y);
        intent.putExtra("channelInfo", this.f80657u);
        intent.putExtra("position", this.f80662z);
        setResult(-1, intent);
        finish();
        this.f80617Q = true;
    }

    /* renamed from: G5 */
    public final void m86525G5(C41656l npOnlineTask) {
        if (npOnlineTask != null) {
            if (!npOnlineTask.m106460k()) {
                npOnlineTask.m106455d(true);
            }
            npOnlineTask.mo890t(null);
        }
    }

    /* renamed from: H5 */
    public final void m86526H5(C41649e rssOnlineTask) {
        if (rssOnlineTask != null) {
            C6335d.m22919d().mo22909i("RssChannelContentActivity", "cancelRssOnlineLoadTask");
            if (!rssOnlineTask.m106460k()) {
                rssOnlineTask.m106455d(true);
            }
            rssOnlineTask.mo890t(null);
        }
    }

    /* renamed from: I5 */
    public final void m86527I5(final long folderId) {
        C6518a.m23605j(this.f80607H, C8207R.string.add_subscription).m23623s();
        m86553p6();
        this.f80657u.setAddState(1);
        C41647c c41647c = new C41647c(this, this.f80606G);
        c41647c.mo890t(new C21876n(folderId));
        c41647c.m106456f(this.f80657u);
        C26112r.m106749c(this.f80607H);
    }

    @Override // com.chaoxing.mobile.rss.p248ui.C21882a.b
    /* renamed from: J2 */
    public void mo86528J2(RssChannelItemInfo itemInfo, int position) throws Resources.NotFoundException {
        if (itemInfo != null && position >= 0 && position < this.f80654r.size()) {
            this.f80599A = position;
            String id2 = itemInfo.getId();
            C41954g c41954g = this.f80656t;
            if (c41954g != null) {
                RssSiteInfo rssSiteInfoM169921i = c41954g.m169921i(id2);
                String alreadyReadedUsers = rssSiteInfoM169921i != null ? rssSiteInfoM169921i.getAlreadyReadedUsers() : null;
                if (alreadyReadedUsers == null || !alreadyReadedUsers.contains(AccountManager.m97946E().m97969F().getUid())) {
                    this.f80656t.m169928p(id2, AccountManager.m97946E().m97969F().getUid());
                }
            }
            this.f80612M = true;
            if (this.f80609J == null) {
                m86498P5();
                this.f80615P.addView(this.f80608I);
            }
            this.f80605F = null;
            this.f80609J.setCurrentItem(position);
            m86557u6();
        }
    }

    /* renamed from: J5 */
    public final void m86529J5() {
        if (this.f80605F == null) {
            GestureDetector gestureDetector = new GestureDetector(this, new C21874l(this));
            this.f80605F = gestureDetector;
            this.f80651o.setGestureDetector(gestureDetector);
        }
    }

    /* renamed from: L5 */
    public final void m86531L5() {
        this.f80655s = new ArrayList<>();
        RssViewPagerFragmentAdapter rssViewPagerFragmentAdapter = new RssViewPagerFragmentAdapter(getSupportFragmentManager(), this.f80655s, this);
        this.f80610K = rssViewPagerFragmentAdapter;
        rssViewPagerFragmentAdapter.m86584i(this.f80657u.getUuid());
        this.f80610K.m86583h(this.f80600B);
    }

    /* renamed from: O5 */
    public final void m86532O5() {
        this.f80649m.setText(this.f80657u.getChannel());
        String stringExtra = getIntent().getStringExtra("from");
        if (stringExtra != null && !stringExtra.equals("") && (stringExtra == "contentCenter" || stringExtra.equals("contentCenter"))) {
            this.f80662z = getIntent().getIntExtra("position", -1);
            this.f80600B = getIntent().getStringExtra("cataId");
        }
        int addState = this.f80657u.getAddState();
        this.f80641e.setVisibility(0);
        if (addState != 0) {
            m86553p6();
        } else if (C41951d.m169865o(this).m169870e(this.f80657u.getUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid())) {
            m86553p6();
        } else {
            this.f80641e.setText("收藏");
        }
    }

    /* renamed from: R5 */
    public final void m86533R5() {
        if (this.f80657u.getResourceType() == 2) {
            C6335d.m22919d().mo22909i("RssChannelContentActivity", "now channel is newspaper");
            m86541a6();
        } else {
            C6335d.m22919d().mo22909i("RssChannelContentActivity", "now channel is rss");
            m86544d6();
        }
    }

    /* renamed from: T5 */
    public void m86534T5() throws UnsupportedEncodingException {
        if (this.f80657u.getResourceType() == 2) {
            m86535U5();
        } else {
            m86538X5();
        }
    }

    /* renamed from: U5 */
    public final void m86535U5() throws UnsupportedEncodingException {
        if (this.f80616P0) {
            m86537W5();
        } else {
            m86536V5();
        }
    }

    /* renamed from: V5 */
    public final void m86536V5() {
        this.f80635b.setVisibility(0);
        this.f80658v++;
        C41655k c41655k = new C41655k();
        this.f80602C0 = c41655k;
        c41655k.mo890t(new C21877o());
        this.f80602C0.m168726C(this.f80656t);
        this.f80602C0.m168725B(this.f80658v);
        this.f80602C0.m106456f(new String[0]);
    }

    /* renamed from: W5 */
    public final void m86537W5() throws UnsupportedEncodingException {
        String strEncode;
        this.f80635b.setVisibility(0);
        this.f80658v++;
        this.f80631Z0 = new C41656l(this.f80607H);
        try {
            strEncode = URLEncoder.encode(this.f80634a1, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            String str = this.f80634a1;
            e11.printStackTrace();
            strEncode = str;
        }
        String str2 = String.format(C8510b0.f27892R, this.f80657u.getUuid(), Integer.valueOf(this.f80658v), strEncode);
        this.f80631Z0.mo890t(new C21878p());
        this.f80631Z0.m168733A(this.f80656t);
        this.f80631Z0.m168738z(this.f80658v);
        this.f80631Z0.m106456f(str2, this.f80657u.getChannel());
    }

    /* renamed from: X5 */
    public final void m86538X5() {
        if (this.f80616P0) {
            m86540Z5();
        } else {
            m86539Y5();
        }
    }

    /* renamed from: Y5 */
    public final void m86539Y5() {
        this.f80635b.setVisibility(0);
        this.f80658v++;
        C41648d c41648d = new C41648d();
        this.f80636b0 = c41648d;
        c41648d.mo890t(new C21863a());
        this.f80636b0.m168645C(this.f80656t);
        this.f80636b0.m168644B(this.f80658v);
        this.f80636b0.m106456f(new String[0]);
    }

    /* renamed from: a6 */
    public final void m86541a6() {
        boolean z11 = this.f80656t.m169919f() > 0;
        if (z11) {
            m86542b6();
        }
        if (C33960f.m137136l(this.f80607H)) {
            m86543c6();
        } else {
            if (z11) {
                return;
            }
            C6518a.m23605j(this.f80607H, C25727R.string.message_no_network).m23623s();
            this.f80652p.setVisibility(8);
        }
    }

    /* renamed from: b6 */
    public final void m86542b6() {
        C41655k c41655k = new C41655k();
        this.f80639c0 = c41655k;
        c41655k.mo890t(new C21870h());
        this.f80639c0.m168726C(this.f80656t);
        this.f80639c0.m106456f(new String[0]);
    }

    /* renamed from: c6 */
    public final void m86543c6() {
        m86525G5(this.f80625W0);
        this.f80623V0 = true;
        String str = String.format(C8510b0.f27892R, this.f80657u.getUuid(), 1, "");
        C6335d.m22919d().mo22909i("RssChannelContentActivity", "loadNPChannelContentOnLine url:" + str);
        C41656l c41656l = new C41656l(this);
        this.f80625W0 = c41656l;
        c41656l.mo890t(new C21871i());
        this.f80625W0.m168733A(this.f80656t);
        this.f80625W0.m106456f(str, this.f80657u.getChannel());
    }

    /* renamed from: d6 */
    public final void m86544d6() {
        boolean z11 = this.f80656t.m169919f() > 0;
        if (z11) {
            m86545e6();
        }
        if (C33960f.m137136l(this.f80607H)) {
            m86546g6();
        } else {
            if (z11) {
                return;
            }
            C6518a.m23605j(this.f80607H, C25727R.string.message_no_network).m23623s();
            this.f80652p.setVisibility(8);
        }
    }

    /* renamed from: e6 */
    public final void m86545e6() {
        C41648d c41648d = new C41648d();
        this.f80633a0 = c41648d;
        c41648d.mo890t(new C21872j());
        this.f80633a0.m168645C(this.f80656t);
        this.f80633a0.m106456f(new String[0]);
    }

    @Override // com.chaoxing.mobile.rss.ui.NewRssArticleFragment.OnAddRssSubscriptionListener
    public int getOnItemClickPosition() {
        return this.f80599A;
    }

    /* renamed from: i6 */
    public final void m86547i6(List<RssChannelItemInfo> tempChannelList) {
        this.f80653q.m86587c(tempChannelList);
        this.f80653q.notifyDataSetChanged();
        this.f80610K.m86579d(tempChannelList);
        this.f80610K.notifyDataSetChanged();
        tempChannelList.clear();
    }

    /* renamed from: j6 */
    public final void m86548j6(List<RssChannelItemInfo> tempChannelList, Object obj) {
        RssChannelItemInfo rssChannelItemInfo = (RssChannelItemInfo) obj;
        tempChannelList.add(rssChannelItemInfo);
        if (!C26115u.m106829l(rssChannelItemInfo.getReVersion())) {
            this.f80634a1 = rssChannelItemInfo.getReVersion();
        }
        String iphCover = rssChannelItemInfo.getIphCover();
        String strM4696e = C3030c.m4696e(rssChannelItemInfo.getId());
        if (C26117w.m106865q(strM4696e) || new File(strM4696e).exists()) {
            return;
        }
        this.f80637b1.m105607l(iphCover, new C21868f(strM4696e));
    }

    /* renamed from: k6 */
    public final void m86549k6(final List<RssChannelItemInfo> tempChannelList) {
        this.f80653q.m86587c(tempChannelList);
        this.f80610K.m86579d(tempChannelList);
        this.f80653q.notifyDataSetChanged();
        this.f80610K.notifyDataSetChanged();
        tempChannelList.clear();
    }

    /* renamed from: m6 */
    public final void m86550m6(List<RssChannelItemInfo> tempChannelList, Object obj) {
        RssChannelItemInfo rssChannelItemInfo = (RssChannelItemInfo) obj;
        if (rssChannelItemInfo == null || tempChannelList == null) {
            return;
        }
        tempChannelList.add(rssChannelItemInfo);
        String strM4696e = C3030c.m4696e(rssChannelItemInfo.getId());
        if (C26117w.m106865q(strM4696e) || new File(strM4696e).exists()) {
            return;
        }
        this.f80637b1.m105607l(rssChannelItemInfo.getIphCover(), new C21867e(strM4696e));
    }

    /* renamed from: n6 */
    public final void m86551n6() {
        new Timer().schedule(new C21866d(), C23470c.f86893b);
    }

    /* renamed from: o6 */
    public final void m86552o6(String pubDate) {
        String[] strArrSplit = pubDate.split("\\.");
        if (strArrSplit.length == 3) {
            this.f80643g.setText(strArrSplit[1] + "月");
            this.f80644h.setText(strArrSplit[0]);
            this.f80645i.setText(strArrSplit[2]);
        }
    }

    @Override // com.chaoxing.mobile.rss.ui.NewRssArticleFragment.OnAddRssSubscriptionListener
    public void onAddChannel(final RssChannelInfo channelInfo, String cataId, int poistion, long folderId) throws Throwable {
        C41950c.m169864r(this.f80607H, System.currentTimeMillis());
        this.f80661y = true;
        ResourceCloudService.BinderC20952c binderC20952c = this.f80626X;
        if (binderC20952c != null) {
            binderC20952c.m82737c(channelInfo, folderId);
        }
        if (channelInfo.getUuid().equals(this.f80657u.getUuid())) {
            this.f80657u.setAddState(2);
            this.f80642f.post(new RunnableC21869g());
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f80620T) {
            this.f80620T = false;
            this.f80612M = true;
            m86558v6();
        } else {
            if (!this.f80612M) {
                m86516q6();
                return;
            }
            this.f80612M = false;
            m86556t6();
            this.f80653q.notifyDataSetChanged();
            m86529J5();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        String id2 = this.f80655s.get(position).getId();
        String alreadyReadedUsers = this.f80656t.m169921i(id2).getAlreadyReadedUsers();
        if (alreadyReadedUsers == null || !alreadyReadedUsers.contains(AccountManager.m97946E().m97969F().getUid())) {
            this.f80656t.m169928p(id2, AccountManager.m97946E().m97969F().getUid());
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) throws UnsupportedEncodingException {
        int i11 = firstVisibleItem + visibleItemCount;
        if (totalItemCount != i11 || totalItemCount <= 2 || this.f80660x || this.f80623V0) {
            if (totalItemCount == i11 && this.f80611L) {
                C6518a.m23605j(this.f80607H, C8207R.string.message_last_article).m23623s();
                return;
            }
            return;
        }
        C6335d.m22919d().mo22909i("RssChannelContentActivity", "onScroll totalItemCount:" + totalItemCount + ", firstVisibleItem:" + firstVisibleItem + ", visibleItemCount:" + visibleItemCount);
        this.f80660x = true;
        m86534T5();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f80626X = (ResourceCloudService.BinderC20952c) service;
    }

    /* renamed from: p6 */
    public final void m86553p6() {
        this.f80641e.setVisibility(8);
    }

    /* renamed from: s6 */
    public void m86555s6() {
        this.f80615P.setInAnimation(this, R.anim.fade_in);
        this.f80615P.setOutAnimation(this, R.anim.fade_out);
        this.f80615P.showNext();
    }

    /* renamed from: t6 */
    public final void m86556t6() {
        this.f80615P.setInAnimation(this, C25727R.anim.scale_in_left);
        this.f80615P.setOutAnimation(this, C25727R.anim.slide_out_right);
        this.f80615P.showPrevious();
    }

    /* renamed from: u6 */
    public final void m86557u6() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, C8207R.anim.slide_in_right);
        animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC21865c());
        this.f80615P.setInAnimation(animationLoadAnimation);
        this.f80615P.setOutAnimation(this, C25727R.anim.scale_out_left);
        this.f80615P.showNext();
    }

    /* renamed from: v6 */
    public final void m86558v6() {
        this.f80615P.setInAnimation(this, R.anim.fade_in);
        this.f80615P.setOutAnimation(this, R.anim.fade_out);
        this.f80615P.showPrevious();
    }

    /* renamed from: w6 */
    public final void m86559w6() {
        Intent intent = new Intent(this, (Class<?>) TopicListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupInfo4Res", C16017x.m62016a(this.f80657u.getUuid(), C16017x.f57234k, this.f80657u.getChannel()));
        bundle.putInt("from", 5);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: P5 */
    private void m86498P5() throws Resources.NotFoundException {
        C41955h c41955hM169929d = C41955h.m169929d(getApplicationContext());
        this.f80628Y = c41955hM169929d;
        C41666v c41666vM169932c = c41955hM169929d.m169932c(AccountManager.m97946E().m97969F().getUid());
        this.f80630Z = c41666vM169932c;
        if (c41666vM169932c == null) {
            C41666v c41666v = new C41666v();
            this.f80630Z = c41666v;
            c41666v.m168812e(2);
            this.f80630Z.m168814g(AccountManager.m97946E().m97969F().getUid());
            this.f80628Y.m169934f(this.f80630Z);
        }
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.rss_channel_content_viewpager, (ViewGroup) null);
        this.f80608I = viewInflate;
        ViewPager viewPager = (ViewPager) viewInflate.findViewById(C8207R.id.vpReadContent);
        this.f80609J = viewPager;
        viewPager.setOnPageChangeListener(this);
        this.f80609J.setAdapter(this.f80610K);
    }

    /* renamed from: K5 */
    public final void m86530K5() {
        this.f80657u = (RssChannelInfo) getIntent().getParcelableExtra("channelInfo");
        this.f80656t = C41954g.m169913g(getApplicationContext(), this.f80657u.getUuid());
        this.f80654r = new ArrayList();
        C21882a c21882a = new C21882a(this, this.f80654r);
        this.f80653q = c21882a;
        c21882a.m86590f(this.f80657u.getChannel());
        this.f80653q.m86593i(this.f80656t);
        this.f80653q.m86592h(this);
        this.f80650n.setAdapter((BaseAdapter) this.f80653q);
        this.f80650n.setOnScrollListener(this);
    }

    /* renamed from: Z5 */
    public final void m86540Z5() {
        C6335d.m22919d().mo22909i("RssChannelContentActivity", "loadMoreRssChannelContentOnLine");
        this.f80635b.setVisibility(0);
        this.f80658v++;
        this.f80629Y0 = new C41649e(this.f80607H);
        String str = String.format(C8510b0.f27881L0, this.f80657u.getUuid(), Integer.valueOf(this.f80658v));
        this.f80629Y0.mo890t(new C21864b());
        this.f80629Y0.m168652A(this.f80656t);
        this.f80629Y0.m168658z(this.f80658v);
        this.f80629Y0.m106456f(str, this.f80657u.getChannel());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g6 */
    public final void m86546g6() {
        String imgUrl;
        C6335d.m22919d().mo22909i("RssChannelContentActivity", "loadRssChannelContentOnLine");
        this.f80623V0 = true;
        if (this.f80657u.getResourceType() != 17 && this.f80657u.getResourceType() != 16) {
            imgUrl = String.format(C8510b0.f27881L0, this.f80657u.getUuid(), 1);
        } else {
            imgUrl = this.f80657u.getImgUrl();
        }
        C6335d.m22919d().mo22909i("RssChannelContentActivity", "" + imgUrl);
        C41649e c41649e = new C41649e(this.f80607H);
        this.f80627X0 = c41649e;
        c41649e.mo890t(new C21873k());
        this.f80627X0.m168652A(this.f80656t);
        this.f80627X0.m106456f(imgUrl, this.f80657u.getChannel());
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && (resultCode == 0 || resultCode == -1)) {
            this.f80653q.notifyDataSetChanged();
        }
        if (requestCode == 200) {
            this.f80624W = false;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws UnsupportedEncodingException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnMore) {
            m86534T5();
        } else if (id2 == C8207R.id.btnAdd) {
            if (C26117w.m106852d(this.f80641e.getText().toString(), getString(C25727R.string.discuss_to_group))) {
                m86559w6();
            } else {
                C21080a c21080a = new C21080a(this);
                c21080a.m83132d(new C21875m());
                c21080a.m83140l();
            }
        } else if (id2 == C8207R.id.btnBack) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f80603D = LayoutInflater.from(this).inflate(C8207R.layout.rss_channel_content, (ViewGroup) null);
        setContentView(C8207R.layout.rss_channel_content_viewflipper);
        ViewFlipper viewFlipper = (ViewFlipper) findViewById(C8207R.id.vfRssContent);
        this.f80615P = viewFlipper;
        viewFlipper.addView(this.f80603D);
        this.f80607H = this;
        this.f80606G = C41951d.m169865o(getApplicationContext());
        injectViews();
        m86529J5();
        m86530K5();
        m86532O5();
        m86531L5();
        m86533R5();
        this.f80641e.setOnClickListener(this);
        bindService(new Intent(this, (Class<?>) ResourceCloudService.class), this, 0);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unbindService(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this);
    }

    @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
    public void onRefresh() {
        C6335d.m22919d().mo22909i("RssChannelContentActivity", C4504d.f9762p);
        this.f80660x = false;
        this.f80658v = 1;
        if (this.f80623V0) {
            this.f80623V0 = false;
            m86525G5(this.f80625W0);
            m86526H5(this.f80627X0);
        }
        m86525G5(this.f80631Z0);
        m86526H5(this.f80629Y0);
        if (this.f80657u.getResourceType() == 2) {
            C6335d.m22919d().mo22909i("RssChannelContentActivity", "now channel is newspaper");
            m86543c6();
        } else {
            C6335d.m22919d().mo22909i("RssChannelContentActivity", "now channel is rss");
            m86546g6();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        C26112r.m106774o0(this);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
