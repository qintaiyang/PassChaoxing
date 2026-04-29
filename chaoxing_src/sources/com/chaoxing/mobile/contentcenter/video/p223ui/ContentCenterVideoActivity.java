package com.chaoxing.mobile.contentcenter.video.p223ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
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
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.p222ui.C11485b;
import com.chaoxing.mobile.contentcenter.p222ui.C11486c;
import com.chaoxing.mobile.contentcenter.p222ui.ContentSearchActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.p292ui.C25801e;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1126yl.C41663s;
import p1135yv.InterfaceC41779f;
import p1161zl.C41951d;
import p577fg.InterfaceC33062f;
import p654ig.C33970a;
import p654ig.C33971b;
import p899qv.C39327a;
import tv.C40360c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ContentCenterVideoActivity extends DefaultActivity implements View.OnClickListener, AbsListView.OnScrollListener, GestureDetector.OnGestureListener, ServiceConnection, C11485b.e {

    /* renamed from: B */
    public static final int f39378B = 50;

    /* renamed from: C */
    public static final int f39379C = 50;

    /* renamed from: a */
    public Context f39381a;

    /* renamed from: b */
    public View f39382b;

    /* renamed from: c */
    public TextView f39383c;

    /* renamed from: d */
    public ImageView f39384d;

    /* renamed from: e */
    public ImageView f39385e;

    /* renamed from: f */
    public ListView f39386f;

    /* renamed from: g */
    public C11486c f39387g;

    /* renamed from: h */
    public C11485b f39388h;

    /* renamed from: i */
    public ArrayList<View> f39389i;

    /* renamed from: j */
    public List<RssChannelInfo> f39390j;

    /* renamed from: k */
    public C41951d f39391k;

    /* renamed from: l */
    public GestureRelativeLayout f39392l;

    /* renamed from: m */
    public List<RssCataInfo> f39393m;

    /* renamed from: n */
    public View f39394n;

    /* renamed from: o */
    public Animation f39395o;

    /* renamed from: p */
    public Animation f39396p;

    /* renamed from: q */
    public Animation f39397q;

    /* renamed from: r */
    public Animation f39398r;

    /* renamed from: s */
    public RssCataInfo f39399s;

    /* renamed from: t */
    public RssCataInfo f39400t;

    /* renamed from: u */
    public ResourceCloudService.BinderC20952c f39401u;

    /* renamed from: w */
    public boolean f39403w;

    /* renamed from: x */
    public GestureDetector f39404x;

    /* renamed from: z */
    public InterfaceC33062f f39406z;

    /* renamed from: v */
    public int f39402v = 1;

    /* renamed from: y */
    public C33971b f39405y = null;

    /* renamed from: A */
    public C25836a f39380A = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$a */
    public class C11487a extends AnimationAnimationListenerC23400a {

        /* renamed from: a */
        public final /* synthetic */ View f39407a;

        public C11487a(final View val$vSubContent) {
            this.f39407a = val$vSubContent;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterVideoActivity.this.m44145z5(this.f39407a);
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterVideoActivity.this.f39403w = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$b */
    public class RunnableC11488b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$vSubContent;

        public RunnableC11488b(final View val$vSubContent) {
            this.val$vSubContent = val$vSubContent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentCenterVideoActivity.this.f39392l.removeView(this.val$vSubContent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$c */
    public class C11489c extends GestureDetectorOnGestureListenerC26105k {
        public C11489c(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: f */
        public boolean mo44041f() {
            if (ContentCenterVideoActivity.this.f39389i.size() > 1) {
                ContentCenterVideoActivity.this.m44129A5(false);
            }
            return super.mo44041f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$d */
    public class C11490d extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11498l f39410a;

        public C11490d(final C11498l val$holder) {
            this.f39410a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (this.f39410a.f39426d) {
                return;
            }
            ContentCenterVideoActivity.this.f39387g.notifyDataSetChanged();
            View view = this.f39410a.f39433k;
            if (view != null) {
                view.setVisibility(8);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ContentCenterVideoActivity.this.f39387g.m44124b();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            if (this.f39410a.f39426d) {
                return;
            }
            ContentCenterVideoActivity.this.f39387g.m44123a((RssCataInfo) obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$e */
    public class C11491e implements AdapterView.OnItemClickListener {
        public C11491e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContentCenterVideoActivity contentCenterVideoActivity = ContentCenterVideoActivity.this;
            contentCenterVideoActivity.f39400t = (RssCataInfo) contentCenterVideoActivity.f39393m.get(position);
            ContentCenterVideoActivity contentCenterVideoActivity2 = ContentCenterVideoActivity.this;
            contentCenterVideoActivity2.m44155y5(contentCenterVideoActivity2.m44151u5());
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$f */
    public class C11492f implements AdapterView.OnItemClickListener {
        public C11492f() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
            NBSActionInstrumentation.onItemClickEnter(arg1, position);
            if (position >= ContentCenterVideoActivity.this.f39390j.size()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            RssChannelInfo rssChannelInfo = (RssChannelInfo) ContentCenterVideoActivity.this.f39390j.get(position);
            if (ContentCenterVideoActivity.this.f39387g.m44126d() == 3) {
                VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
                videoSeriesInfo.setSerid(rssChannelInfo.getUuid());
                videoSeriesInfo.setTitle(rssChannelInfo.getChannel());
                Intent intent = new Intent(ContentCenterVideoActivity.this, (Class<?>) SsvideoPlayerActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("SeriesInfo", videoSeriesInfo);
                bundle.putInt("videoType", 1);
                bundle.putInt("resourceType", rssChannelInfo.getResourceType());
                bundle.putString("from", "subscription");
                bundle.putInt("moduleId", 3);
                intent.putExtras(bundle);
                ContentCenterVideoActivity.this.startActivity(intent);
                C21234p.m83846c(ContentCenterVideoActivity.this, ResourceClassBridge.m82680F(rssChannelInfo, AccountManager.m97946E().m97969F()));
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$g */
    public class C11493g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11498l f39414a;

        public C11493g(final C11498l val$holder) {
            this.f39414a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterVideoActivity.this.f39388h.notifyDataSetChanged();
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C11498l c11498l = this.f39414a;
            if (iM168784e > c11498l.f39431i) {
                c11498l.f39432j = false;
            } else {
                c11498l.f39435m.setFooterDividersEnabled(true);
                C11498l c11498l2 = this.f39414a;
                c11498l2.f39435m.removeFooterView(c11498l2.f39437o);
            }
            View view = this.f39414a.f39433k;
            if (view != null) {
                view.setVisibility(8);
            }
            this.f39414a.f39439q = c41663s.m168782c();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ContentCenterVideoActivity.this.f39388h.m44114s();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            ContentCenterVideoActivity.this.m44146C5(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$h */
    public class C11494h implements InterfaceC33062f {

        /* renamed from: a */
        public final /* synthetic */ C11498l f39416a;

        public C11494h(final C11498l val$holder) {
            this.f39416a = val$holder;
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: a */
        public void mo44042a() {
            ContentCenterVideoActivity.this.f39405y.m106456f(C21883s.m86796N7(ContentCenterVideoActivity.this.f39400t.getCataId(), 3, this.f39416a.f39431i));
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: b */
        public void mo44043b() {
            ContentCenterVideoActivity.this.f39405y.m106455d(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$i */
    public class C11495i extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11498l f39418a;

        public C11495i(final C11498l val$holder) {
            this.f39418a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterVideoActivity.this.f39388h.notifyDataSetChanged();
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C11498l c11498l = this.f39418a;
            if (iM168784e > c11498l.f39431i) {
                c11498l.f39432j = false;
            }
            RelativeLayout relativeLayout = c11498l.f39436n;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.f39418a.f39439q = c41663s.m168782c();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            ContentCenterVideoActivity.this.m44146C5(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$j */
    public class C11496j implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f39420a;

        public C11496j(final String val$path) {
            this.f39420a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f39420a);
                ContentCenterVideoActivity.this.f39388h.notifyDataSetChanged();
            }
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$k */
    public class C11497k extends AnimationAnimationListenerC23400a {
        public C11497k() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterVideoActivity contentCenterVideoActivity = ContentCenterVideoActivity.this;
            contentCenterVideoActivity.f39403w = false;
            if (contentCenterVideoActivity.f39406z != null) {
                ContentCenterVideoActivity.this.f39406z.mo44042a();
            }
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterVideoActivity.this.f39403w = true;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        return false;
    }

    /* renamed from: t5 */
    public final C11498l m44150t5() {
        C11498l c11498lM44149s5 = m44149s5(false);
        this.f39393m = new ArrayList();
        C11486c c11486c = new C11486c(this.f39381a, this.f39393m, C8207R.layout.video_audio_cata_list_item);
        this.f39387g = c11486c;
        c11486c.m44128f(3);
        this.f39386f.setAdapter((ListAdapter) this.f39387g);
        this.f39386f.setOnItemClickListener(new C11491e());
        this.f39386f.setOnScrollListener(this);
        return c11498lM44149s5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m44129A5(boolean show) {
        if (this.f39403w) {
            return;
        }
        View view = this.f39389i.get(r0.size() - 1);
        View view2 = this.f39389i.get(r1.size() - 2);
        if (show) {
            view.setVisibility(0);
            view.startAnimation(this.f39395o);
            this.f39395o.setAnimationListener(new C11497k());
            view2.startAnimation(this.f39398r);
            return;
        }
        view.clearAnimation();
        view.startAnimation(this.f39396p);
        this.f39396p.setAnimationListener(new C11487a(view));
        view2.startAnimation(this.f39397q);
    }

    private void injectViews() {
        this.f39392l = (GestureRelativeLayout) findViewById(C8207R.id.subscriptionContentConter);
        this.f39382b = findViewById(C8207R.id.llContentCenter);
        findViewById(C8207R.id.pbContentWait);
        this.f39383c = (TextView) this.f39382b.findViewById(C8207R.id.tvTitle);
        this.f39386f = (ListView) this.f39382b.findViewById(C8207R.id.lvContent);
        ImageView imageView = (ImageView) findViewById(C8207R.id.btnBack);
        this.f39384d = imageView;
        imageView.setVisibility(0);
        ImageView imageView2 = (ImageView) findViewById(C8207R.id.btnSearch);
        this.f39385e = imageView2;
        if (C39327a.f143034l) {
            imageView2.setVisibility(0);
            this.f39385e.setOnClickListener(this);
        }
        this.f39394n = findViewById(C8207R.id.pbContentWait);
        ((TextView) findViewById(C8207R.id.tvLoading)).setText(C8207R.string.loading_videos_please_wait);
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
    /* renamed from: B0 */
    public void mo43947B0(final RssChannelInfo channelInfo, long folderId) throws Throwable {
        ResourceCloudService.BinderC20952c binderC20952c = this.f39401u;
        if (binderC20952c != null) {
            binderC20952c.m82737c(channelInfo, folderId);
        }
        C26112r.m106749c(this.f39381a);
    }

    /* renamed from: C5 */
    public final void m44146C5(Object obj) {
        RssChannelInfo rssChannelInfo = (RssChannelInfo) obj;
        this.f39388h.m44113r(rssChannelInfo);
        if (rssChannelInfo.getImgUrl() == null || rssChannelInfo.getImgUrl().equals("") || rssChannelInfo.getUuid() == null || rssChannelInfo.getUuid().equals("")) {
            return;
        }
        String strM4697f = C3030c.m4697f(rssChannelInfo.getImgUrl());
        if (C26117w.m106865q(strM4697f) || new File(strM4697f).exists()) {
            return;
        }
        this.f39380A.m105607l(rssChannelInfo.getImgUrl(), new C11496j(strM4697f));
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
    /* renamed from: d0 */
    public void mo43948d0(RssChannelInfo channelInfo) {
        ResourceCloudService.BinderC20952c binderC20952c = this.f39401u;
        if (binderC20952c == null || channelInfo == null) {
            return;
        }
        binderC20952c.m82740f(channelInfo);
        String strM4697f = C3030c.m4697f(channelInfo.getImgUrl());
        if (C26117w.m106867s(strM4697f)) {
            return;
        }
        File file = new File(strM4697f);
        if (file.exists()) {
            file.delete();
        }
    }

    /* renamed from: n5 */
    public void m44147n5(C11498l holder) {
        C40360c c40360c = holder.f39430h;
        if (c40360c != null && !c40360c.m106460k()) {
            holder.f39430h.m106455d(true);
        }
        C40360c c40360c2 = holder.f39440r;
        if (c40360c2 != null && !c40360c2.m106460k()) {
            holder.f39440r.m106455d(true);
        }
        C25801e c25801e = holder.f39438p;
        if (c25801e != null) {
            c25801e.m105358h();
        }
        holder.f39432j = false;
        holder.f39433k = null;
        holder.f39436n = null;
        holder.f39426d = true;
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f39389i.size() <= 1) {
            super.onBackPressed();
            return;
        }
        InterfaceC33062f interfaceC33062f = this.f39406z;
        if (interfaceC33062f != null) {
            interfaceC33062f.mo44043b();
        }
        m44129A5(false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        if (this.f39389i.size() > 0 && e12 != null && e22 != null) {
            boolean z11 = e22.getX() - e12.getX() > Math.abs(e22.getY() - e12.getY());
            if (e22.getX() - e12.getX() > 50.0f && Math.abs(velocityX) > 50.0f && z11) {
                onBackPressed();
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        C11498l c11498l = (C11498l) view.getTag();
        if (totalItemCount <= 1 || c11498l == null) {
            return;
        }
        if ((firstVisibleItem > 0 || totalItemCount - 1 == c11498l.f39439q) && visibleItemCount + firstVisibleItem == totalItemCount && !c11498l.f39432j) {
            c11498l.f39432j = true;
            m44152v5(c11498l);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f39401u = (ResourceCloudService.BinderC20952c) service;
    }

    /* renamed from: q5 */
    public final C11498l m44148q5() {
        return (C11498l) this.f39389i.get(r0.size() - 1).getTag();
    }

    /* renamed from: s5 */
    public final C11498l m44149s5(boolean isAdd) {
        C11498l c11498l = new C11498l(this, null);
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.content_center_sublist, (ViewGroup) null);
        c11498l.f39434l = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
        c11498l.f39423a = (Button) viewInflate.findViewById(C8207R.id.btnOpdsHome);
        c11498l.f39435m = (ListView) viewInflate.findViewById(C8207R.id.lvContent);
        c11498l.f39427e = (ImageView) viewInflate.findViewById(C8207R.id.btnSearch);
        c11498l.f39425c = (Button) viewInflate.findViewById(C8207R.id.addLibrary);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.pbSubContentWait);
        c11498l.f39433k = viewFindViewById;
        viewFindViewById.setVisibility(0);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.btnBack);
        c11498l.f39428f = imageView;
        imageView.setVisibility(0);
        c11498l.f39428f.setOnClickListener(this);
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        c11498l.f39437o = viewInflate2;
        c11498l.f39436n = (RelativeLayout) viewInflate2.findViewById(C8207R.id.rlWaitMore);
        ((Button) c11498l.f39437o.findViewById(C8207R.id.btnMore)).setVisibility(8);
        c11498l.f39436n.setVisibility(8);
        c11498l.f39435m.addFooterView(c11498l.f39437o);
        c11498l.f39435m.setTag(c11498l);
        c11498l.f39435m.setFooterDividersEnabled(false);
        c11498l.f39435m.setOnScrollListener(this);
        viewInflate.setTag(c11498l);
        if (isAdd) {
            this.f39392l.addView(viewInflate);
            this.f39389i.add(viewInflate);
        }
        return c11498l;
    }

    /* renamed from: u5 */
    public final C11498l m44151u5() {
        this.f39390j = new ArrayList();
        if (this.f39387g.m44126d() == 3) {
            this.f39388h = new C11485b(this.f39381a, this.f39390j, C8207R.layout.rss_channel_big_list_item2);
        } else {
            this.f39388h = new C11485b(this.f39381a, this.f39390j, C8207R.layout.rss_channel_list_item);
        }
        this.f39388h.m44108B(this.f39387g.m44126d());
        this.f39388h.m44109C(this.f39391k);
        this.f39388h.m44112F(this);
        C11498l c11498lM44149s5 = m44149s5(true);
        c11498lM44149s5.f39434l.setText(this.f39400t.getCataName());
        c11498lM44149s5.f39435m.setAdapter((ListAdapter) this.f39388h);
        c11498lM44149s5.f39435m.setOnItemClickListener(new C11492f());
        return c11498lM44149s5;
    }

    /* renamed from: v5 */
    public final void m44152v5(C11498l holder) {
        RssCataInfo rssCataInfo = this.f39399s;
        if (rssCataInfo == null || rssCataInfo.getResourceType() != 3 || this.f39400t == null) {
            return;
        }
        m44153w5(holder);
    }

    /* renamed from: w5 */
    public final void m44153w5(final C11498l holder) {
        RelativeLayout relativeLayout = holder.f39436n;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        C33971b c33971b = new C33971b(this.f39381a);
        c33971b.mo890t(new C11495i(holder));
        holder.f39431i++;
        c33971b.m106456f(C21883s.m86796N7(this.f39400t.getCataId(), 3, holder.f39431i));
    }

    /* renamed from: x5 */
    public final void m44154x5(final C11498l holder, boolean withAnim) {
        C33970a c33970a = new C33970a(this.f39381a);
        c33970a.mo890t(new C11490d(holder));
        if (withAnim) {
            m44129A5(true);
        }
        c33970a.m106456f(C21883s.m86753K7(3));
    }

    /* renamed from: y5 */
    public final void m44155y5(final C11498l holder) {
        C33971b c33971b = this.f39405y;
        if (c33971b != null) {
            c33971b.m106455d(true);
        }
        C33971b c33971b2 = new C33971b(this.f39381a);
        this.f39405y = c33971b2;
        c33971b2.mo890t(new C11493g(holder));
        this.f39405y.m137230y(this.f39391k);
        this.f39406z = new C11494h(holder);
        m44129A5(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m44145z5(final View vSubContent) {
        m44147n5((C11498l) vSubContent.getTag());
        new Handler().post(new RunnableC11488b(vSubContent));
        this.f39403w = false;
        this.f39389i.remove(vSubContent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        GestureDetector gestureDetector = this.f39404x;
        if (gestureDetector != null && gestureDetector.onTouchEvent(ev2)) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnBack) {
            onBackPressed();
        } else if (id2 != C8207R.id.btnMore && id2 == C8207R.id.btnSearch) {
            Intent intent = new Intent(this, (Class<?>) ContentSearchActivity.class);
            intent.putExtra("channel", 10);
            startActivity(intent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.content_center);
        this.f39381a = this;
        injectViews();
        this.f39391k = C41951d.m169865o(getApplicationContext());
        this.f39395o = AnimationUtils.loadAnimation(this, C8207R.anim.slide_in_right);
        this.f39396p = AnimationUtils.loadAnimation(this, C25727R.anim.slide_out_right);
        this.f39397q = AnimationUtils.loadAnimation(this, C25727R.anim.scale_in_left);
        this.f39398r = AnimationUtils.loadAnimation(this, C25727R.anim.scale_out_left);
        this.f39384d.setOnClickListener(this);
        this.f39389i = new ArrayList<>();
        RssCataInfo rssCataInfo = (RssCataInfo) getIntent().getParcelableExtra("cata");
        this.f39399s = rssCataInfo;
        if (rssCataInfo == null) {
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        if (rssCataInfo.getResourceType() == 3) {
            C11498l c11498lM44150t5 = m44150t5();
            c11498lM44150t5.f39433k = this.f39394n;
            m44154x5(c11498lM44150t5, false);
        }
        this.f39383c.setText(this.f39399s.getCataName());
        this.f39389i.add(this.f39382b);
        GestureDetector gestureDetector = new GestureDetector(this, new C11489c(this));
        this.f39404x = gestureDetector;
        this.f39392l.setGestureDetector(gestureDetector);
        bindService(new Intent(this, (Class<?>) ResourceCloudService.class), this, 0);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        unbindService(this);
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this.f39381a);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        C26112r.m106774o0(this.f39381a);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoActivity$l */
    public class C11498l {

        /* renamed from: a */
        public Button f39423a;

        /* renamed from: b */
        public String f39424b;

        /* renamed from: c */
        public Button f39425c;

        /* renamed from: d */
        public boolean f39426d;

        /* renamed from: e */
        public ImageView f39427e;

        /* renamed from: f */
        public ImageView f39428f;

        /* renamed from: g */
        public Button f39429g;

        /* renamed from: h */
        public C40360c f39430h;

        /* renamed from: i */
        public int f39431i;

        /* renamed from: j */
        public boolean f39432j;

        /* renamed from: k */
        public View f39433k;

        /* renamed from: l */
        public TextView f39434l;

        /* renamed from: m */
        public ListView f39435m;

        /* renamed from: n */
        public RelativeLayout f39436n;

        /* renamed from: o */
        public View f39437o;

        /* renamed from: p */
        public C25801e f39438p;

        /* renamed from: q */
        public int f39439q;

        /* renamed from: r */
        public C40360c f39440r;

        public C11498l() {
            this.f39426d = false;
            this.f39431i = 1;
            this.f39432j = true;
        }

        public /* synthetic */ C11498l(ContentCenterVideoActivity contentCenterVideoActivity, C11489c c11489c) {
            this();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e11) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
