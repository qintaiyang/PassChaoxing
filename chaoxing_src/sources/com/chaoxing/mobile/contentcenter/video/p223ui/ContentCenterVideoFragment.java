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
import androidx.annotation.Nullable;
import bw.C3030c;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.p222ui.C11485b;
import com.chaoxing.mobile.contentcenter.p222ui.C11486c;
import com.chaoxing.mobile.contentcenter.p222ui.ContentSearchActivity;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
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
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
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
public class ContentCenterVideoFragment extends ChildFragment implements View.OnClickListener, AbsListView.OnScrollListener, GestureDetector.OnGestureListener, ServiceConnection, C11485b.e {

    /* renamed from: I */
    public static final int f39442I = 50;

    /* renamed from: J */
    public static final int f39443J = 50;

    /* renamed from: A */
    public RssCataInfo f39444A;

    /* renamed from: B */
    public ResourceCloudService.BinderC20952c f39445B;

    /* renamed from: D */
    public boolean f39447D;

    /* renamed from: E */
    public GestureDetector f39448E;

    /* renamed from: G */
    public InterfaceC33062f f39450G;

    /* renamed from: h */
    public Context f39452h;

    /* renamed from: i */
    public View f39453i;

    /* renamed from: j */
    public TextView f39454j;

    /* renamed from: k */
    public ImageView f39455k;

    /* renamed from: l */
    public ImageView f39456l;

    /* renamed from: m */
    public ListView f39457m;

    /* renamed from: n */
    public C11486c f39458n;

    /* renamed from: o */
    public C11485b f39459o;

    /* renamed from: p */
    public ArrayList<View> f39460p;

    /* renamed from: q */
    public List<RssChannelInfo> f39461q;

    /* renamed from: r */
    public C41951d f39462r;

    /* renamed from: s */
    public GestureRelativeLayout f39463s;

    /* renamed from: t */
    public List<RssCataInfo> f39464t;

    /* renamed from: u */
    public View f39465u;

    /* renamed from: v */
    public Animation f39466v;

    /* renamed from: w */
    public Animation f39467w;

    /* renamed from: x */
    public Animation f39468x;

    /* renamed from: y */
    public Animation f39469y;

    /* renamed from: z */
    public RssCataInfo f39470z;

    /* renamed from: C */
    public int f39446C = 1;

    /* renamed from: F */
    public C33971b f39449F = null;

    /* renamed from: H */
    public C25836a f39451H = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$a */
    public class C11499a extends AnimationAnimationListenerC23400a {

        /* renamed from: a */
        public final /* synthetic */ View f39471a;

        public C11499a(final View val$vSubContent) {
            this.f39471a = val$vSubContent;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterVideoFragment.this.m44173da(this.f39471a);
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterVideoFragment.this.f39447D = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$b */
    public class RunnableC11500b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$vSubContent;

        public RunnableC11500b(final View val$vSubContent) {
            this.val$vSubContent = val$vSubContent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentCenterVideoFragment.this.f39463s.removeView(this.val$vSubContent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$c */
    public class C11501c extends GestureDetectorOnGestureListenerC26105k {
        public C11501c(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: f */
        public boolean mo44041f() {
            if (ContentCenterVideoFragment.this.f39460p.size() > 1) {
                ContentCenterVideoFragment.this.m44174ea(false);
            }
            return super.mo44041f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$d */
    public class C11502d extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11510l f39474a;

        public C11502d(final C11510l val$holder) {
            this.f39474a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (this.f39474a.f39490d) {
                return;
            }
            ContentCenterVideoFragment.this.f39458n.notifyDataSetChanged();
            View view = this.f39474a.f39497k;
            if (view != null) {
                view.setVisibility(8);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ContentCenterVideoFragment.this.f39458n.m44124b();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            if (this.f39474a.f39490d) {
                return;
            }
            ContentCenterVideoFragment.this.f39458n.m44123a((RssCataInfo) obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$e */
    public class C11503e implements AdapterView.OnItemClickListener {
        public C11503e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContentCenterVideoFragment contentCenterVideoFragment = ContentCenterVideoFragment.this;
            contentCenterVideoFragment.f39444A = (RssCataInfo) contentCenterVideoFragment.f39464t.get(position);
            ContentCenterVideoFragment contentCenterVideoFragment2 = ContentCenterVideoFragment.this;
            contentCenterVideoFragment2.m44184ca(contentCenterVideoFragment2.m44180X9());
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$f */
    public class C11504f implements AdapterView.OnItemClickListener {
        public C11504f() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
            NBSActionInstrumentation.onItemClickEnter(arg1, position);
            if (position >= ContentCenterVideoFragment.this.f39461q.size()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            RssChannelInfo rssChannelInfo = (RssChannelInfo) ContentCenterVideoFragment.this.f39461q.get(position);
            if (ContentCenterVideoFragment.this.f39458n.m44126d() == 3) {
                VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
                videoSeriesInfo.setSerid(rssChannelInfo.getUuid());
                videoSeriesInfo.setTitle(rssChannelInfo.getChannel());
                Intent intent = new Intent(ContentCenterVideoFragment.this.f39452h, (Class<?>) SsvideoPlayerActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("SeriesInfo", videoSeriesInfo);
                bundle.putInt("videoType", 1);
                bundle.putInt("resourceType", rssChannelInfo.getResourceType());
                bundle.putString("from", "subscription");
                bundle.putInt("moduleId", 3);
                intent.putExtras(bundle);
                ContentCenterVideoFragment.this.startActivity(intent);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$g */
    public class C11505g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11510l f39478a;

        public C11505g(final C11510l val$holder) {
            this.f39478a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterVideoFragment.this.f39459o.notifyDataSetChanged();
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C11510l c11510l = this.f39478a;
            if (iM168784e > c11510l.f39495i) {
                c11510l.f39496j = false;
            } else {
                c11510l.f39499m.setFooterDividersEnabled(true);
                C11510l c11510l2 = this.f39478a;
                c11510l2.f39499m.removeFooterView(c11510l2.f39501o);
            }
            View view = this.f39478a.f39497k;
            if (view != null) {
                view.setVisibility(8);
            }
            this.f39478a.f39503q = c41663s.m168782c();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ContentCenterVideoFragment.this.f39459o.m44114s();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            ContentCenterVideoFragment.this.m44175fa(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$h */
    public class C11506h implements InterfaceC33062f {

        /* renamed from: a */
        public final /* synthetic */ C11510l f39480a;

        public C11506h(final C11510l val$holder) {
            this.f39480a = val$holder;
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: a */
        public void mo44042a() {
            ContentCenterVideoFragment.this.f39449F.m106456f(C21883s.m86796N7(ContentCenterVideoFragment.this.f39444A.getCataId(), 3, this.f39480a.f39495i));
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: b */
        public void mo44043b() {
            ContentCenterVideoFragment.this.f39449F.m106455d(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$i */
    public class C11507i extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11510l f39482a;

        public C11507i(final C11510l val$holder) {
            this.f39482a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterVideoFragment.this.f39459o.notifyDataSetChanged();
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C11510l c11510l = this.f39482a;
            if (iM168784e > c11510l.f39495i) {
                c11510l.f39496j = false;
            }
            RelativeLayout relativeLayout = c11510l.f39500n;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.f39482a.f39503q = c41663s.m168782c();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            ContentCenterVideoFragment.this.m44175fa(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$j */
    public class C11508j implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f39484a;

        public C11508j(final String val$path) {
            this.f39484a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f39484a);
                ContentCenterVideoFragment.this.f39459o.notifyDataSetChanged();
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
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$k */
    public class C11509k extends AnimationAnimationListenerC23400a {
        public C11509k() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterVideoFragment contentCenterVideoFragment = ContentCenterVideoFragment.this;
            contentCenterVideoFragment.f39447D = false;
            if (contentCenterVideoFragment.f39450G != null) {
                ContentCenterVideoFragment.this.f39450G.mo44042a();
            }
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterVideoFragment.this.f39447D = true;
        }
    }

    /* renamed from: W9 */
    public final C11510l m44179W9() {
        C11510l c11510lM44178V9 = m44178V9(false);
        this.f39464t = new ArrayList();
        C11486c c11486c = new C11486c(this.f39452h, this.f39464t, C8207R.layout.video_audio_cata_list_item);
        this.f39458n = c11486c;
        c11486c.m44128f(3);
        this.f39457m.setAdapter((ListAdapter) this.f39458n);
        this.f39457m.setOnItemClickListener(new C11503e());
        this.f39457m.setOnScrollListener(this);
        return c11510lM44178V9;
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

    /* renamed from: Y9 */
    private void m44172Y9(View rootView) {
        this.f39463s = (GestureRelativeLayout) rootView.findViewById(C8207R.id.subscriptionContentConter);
        View viewFindViewById = rootView.findViewById(C8207R.id.llContentCenter);
        this.f39453i = viewFindViewById;
        this.f39454j = (TextView) viewFindViewById.findViewById(C8207R.id.tvTitle);
        this.f39457m = (ListView) this.f39453i.findViewById(C8207R.id.lvContent);
        ImageView imageView = (ImageView) rootView.findViewById(C8207R.id.btnBack);
        this.f39455k = imageView;
        imageView.setVisibility(0);
        ImageView imageView2 = (ImageView) rootView.findViewById(C8207R.id.btnSearch);
        this.f39456l = imageView2;
        if (C39327a.f143034l) {
            imageView2.setVisibility(0);
            this.f39456l.setOnClickListener(this);
        }
        this.f39465u = rootView.findViewById(C8207R.id.pbContentWait);
        ((TextView) rootView.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.loading_videos_please_wait);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m44174ea(boolean show) {
        if (this.f39447D) {
            return;
        }
        View view = this.f39460p.get(r0.size() - 1);
        View view2 = this.f39460p.get(r1.size() - 2);
        if (show) {
            view.setVisibility(0);
            view.startAnimation(this.f39466v);
            this.f39466v.setAnimationListener(new C11509k());
            view2.startAnimation(this.f39469y);
            return;
        }
        view.clearAnimation();
        view.startAnimation(this.f39467w);
        this.f39467w.setAnimationListener(new C11499a(view));
        view2.startAnimation(this.f39468x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m44175fa(Object obj) {
        RssChannelInfo rssChannelInfo = (RssChannelInfo) obj;
        this.f39459o.m44113r(rssChannelInfo);
        if (rssChannelInfo.getImgUrl() == null || rssChannelInfo.getImgUrl().equals("") || rssChannelInfo.getUuid() == null || rssChannelInfo.getUuid().equals("")) {
            return;
        }
        String strM4697f = C3030c.m4697f(rssChannelInfo.getImgUrl());
        if (C26117w.m106865q(strM4697f) || new File(strM4697f).exists()) {
            return;
        }
        this.f39451H.m105607l(rssChannelInfo.getImgUrl(), new C11508j(strM4697f));
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
    /* renamed from: B0 */
    public void mo43947B0(RssChannelInfo channelInfo, long folderId) throws Throwable {
        ResourceCloudService.BinderC20952c binderC20952c = this.f39445B;
        if (binderC20952c != null) {
            binderC20952c.m82737c(channelInfo, folderId);
        }
        C26112r.m106749c(this.f39452h);
    }

    /* renamed from: T9 */
    public void m44176T9(C11510l holder) {
        C40360c c40360c = holder.f39494h;
        if (c40360c != null && !c40360c.m106460k()) {
            holder.f39494h.m106455d(true);
        }
        C40360c c40360c2 = holder.f39504r;
        if (c40360c2 != null && !c40360c2.m106460k()) {
            holder.f39504r.m106455d(true);
        }
        C25801e c25801e = holder.f39502p;
        if (c25801e != null) {
            c25801e.m105358h();
        }
        holder.f39496j = false;
        holder.f39497k = null;
        holder.f39500n = null;
        holder.f39490d = true;
    }

    /* renamed from: U9 */
    public final C11510l m44177U9() {
        return (C11510l) this.f39460p.get(r0.size() - 1).getTag();
    }

    /* renamed from: V9 */
    public final C11510l m44178V9(boolean isAdd) {
        C11510l c11510l = new C11510l(this, null);
        View viewInflate = LayoutInflater.from(this.f39452h).inflate(C8207R.layout.content_center_sublist, (ViewGroup) null);
        c11510l.f39498l = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
        c11510l.f39487a = (Button) viewInflate.findViewById(C8207R.id.btnOpdsHome);
        c11510l.f39499m = (ListView) viewInflate.findViewById(C8207R.id.lvContent);
        c11510l.f39491e = (ImageView) viewInflate.findViewById(C8207R.id.btnSearch);
        c11510l.f39489c = (Button) viewInflate.findViewById(C8207R.id.addLibrary);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.pbSubContentWait);
        c11510l.f39497k = viewFindViewById;
        viewFindViewById.setVisibility(0);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.btnBack);
        c11510l.f39492f = imageView;
        imageView.setVisibility(0);
        c11510l.f39492f.setOnClickListener(this);
        View viewInflate2 = LayoutInflater.from(this.f39452h).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        c11510l.f39501o = viewInflate2;
        c11510l.f39500n = (RelativeLayout) viewInflate2.findViewById(C8207R.id.rlWaitMore);
        ((Button) c11510l.f39501o.findViewById(C8207R.id.btnMore)).setVisibility(8);
        c11510l.f39500n.setVisibility(8);
        c11510l.f39499m.addFooterView(c11510l.f39501o);
        c11510l.f39499m.setTag(c11510l);
        c11510l.f39499m.setFooterDividersEnabled(false);
        c11510l.f39499m.setOnScrollListener(this);
        viewInflate.setTag(c11510l);
        if (isAdd) {
            this.f39463s.addView(viewInflate);
            this.f39460p.add(viewInflate);
        }
        return c11510l;
    }

    /* renamed from: X9 */
    public final C11510l m44180X9() {
        this.f39461q = new ArrayList();
        if (this.f39458n.m44126d() == 3) {
            this.f39459o = new C11485b(this.f39452h, this.f39461q, C8207R.layout.rss_channel_big_list_item2);
        } else {
            this.f39459o = new C11485b(this.f39452h, this.f39461q, C8207R.layout.rss_channel_list_item);
        }
        this.f39459o.m44108B(this.f39458n.m44126d());
        this.f39459o.m44109C(this.f39462r);
        this.f39459o.m44112F(this);
        C11510l c11510lM44178V9 = m44178V9(true);
        c11510lM44178V9.f39498l.setText(this.f39444A.getCataName());
        c11510lM44178V9.f39499m.setAdapter((ListAdapter) this.f39459o);
        c11510lM44178V9.f39499m.setOnItemClickListener(new C11504f());
        return c11510lM44178V9;
    }

    /* renamed from: Z9 */
    public final void m44181Z9(C11510l holder) {
        RssCataInfo rssCataInfo = this.f39470z;
        if (rssCataInfo == null || rssCataInfo.getResourceType() != 3 || this.f39444A == null) {
            return;
        }
        m44182aa(holder);
    }

    /* renamed from: aa */
    public final void m44182aa(final C11510l holder) {
        holder.f39500n.setVisibility(0);
        C33971b c33971b = new C33971b(this.f39452h);
        c33971b.mo890t(new C11507i(holder));
        holder.f39495i++;
        c33971b.m106456f(C21883s.m86796N7(this.f39444A.getCataId(), 3, holder.f39495i));
    }

    /* renamed from: ba */
    public final void m44183ba(final C11510l holder, boolean withAnim) {
        C33970a c33970a = new C33970a(this.f39452h);
        c33970a.mo890t(new C11502d(holder));
        if (withAnim) {
            m44174ea(true);
        }
        c33970a.m106456f(C21883s.m86753K7(3));
    }

    /* renamed from: ca */
    public final void m44184ca(final C11510l holder) {
        C33971b c33971b = this.f39449F;
        if (c33971b != null) {
            c33971b.m106455d(true);
        }
        C33971b c33971b2 = new C33971b(this.f39452h);
        this.f39449F = c33971b2;
        c33971b2.mo890t(new C11505g(holder));
        this.f39449F.m137230y(this.f39462r);
        this.f39450G = new C11506h(holder);
        m44174ea(true);
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
    /* renamed from: d0 */
    public void mo43948d0(RssChannelInfo channelInfo) {
        ResourceCloudService.BinderC20952c binderC20952c = this.f39445B;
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

    @Override // com.chaoxing.core.ChildFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        if (this.f39460p.size() <= 1) {
            super.mo24536n9();
            return;
        }
        InterfaceC33062f interfaceC33062f = this.f39450G;
        if (interfaceC33062f != null) {
            interfaceC33062f.mo44043b();
        }
        m44174ea(false);
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f39452h.unbindService(this);
        super.onDestroy();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        if (this.f39460p.size() > 0 && e12 != null && e22 != null) {
            boolean z11 = e22.getX() - e12.getX() > Math.abs(e22.getY() - e12.getY());
            if (e22.getX() - e12.getX() > 50.0f && Math.abs(velocityX) > 50.0f && z11) {
                mo24536n9();
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        C11510l c11510l = (C11510l) view.getTag();
        if (totalItemCount <= 1 || c11510l == null) {
            return;
        }
        if ((firstVisibleItem > 0 || totalItemCount - 1 == c11510l.f39503q) && visibleItemCount + firstVisibleItem == totalItemCount && !c11510l.f39496j) {
            c11510l.f39496j = true;
            m44181Z9(c11510l);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f39445B = (ResourceCloudService.BinderC20952c) service;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m44173da(final View vSubContent) {
        m44176T9((C11510l) vSubContent.getTag());
        new Handler().post(new RunnableC11500b(vSubContent));
        this.f39447D = false;
        this.f39460p.remove(vSubContent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnBack) {
            mo24536n9();
        } else if (id2 != C8207R.id.btnMore && id2 == C8207R.id.btnSearch) {
            Intent intent = new Intent(this.f39452h, (Class<?>) ContentSearchActivity.class);
            intent.putExtra("channel", 10);
            startActivity(intent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.content_center, (ViewGroup) null);
        this.f39452h = getActivity();
        m44172Y9(viewInflate);
        this.f39462r = C41951d.m169865o(this.f39452h.getApplicationContext());
        this.f39466v = AnimationUtils.loadAnimation(this.f39452h, C8207R.anim.slide_in_right);
        this.f39467w = AnimationUtils.loadAnimation(this.f39452h, C25727R.anim.slide_out_right);
        this.f39468x = AnimationUtils.loadAnimation(this.f39452h, C25727R.anim.scale_in_left);
        this.f39469y = AnimationUtils.loadAnimation(this.f39452h, C25727R.anim.scale_out_left);
        this.f39455k.setOnClickListener(this);
        this.f39460p = new ArrayList<>();
        RssCataInfo rssCataInfo = (RssCataInfo) getArguments().getParcelable("cata");
        this.f39470z = rssCataInfo;
        if (rssCataInfo != null && rssCataInfo.getResourceType() == 3) {
            C11510l c11510lM44179W9 = m44179W9();
            c11510lM44179W9.f39497k = this.f39465u;
            m44183ba(c11510lM44179W9, false);
        }
        this.f39454j.setText(this.f39470z.getCataName());
        this.f39460p.add(this.f39453i);
        Context context = this.f39452h;
        GestureDetector gestureDetector = new GestureDetector(context, new C11501c(context));
        this.f39448E = gestureDetector;
        this.f39463s.setGestureDetector(gestureDetector);
        this.f39452h.bindService(new Intent(this.f39452h, (Class<?>) ResourceCloudService.class), this, 0);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this.f39452h);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C26112r.m106774o0(this.f39452h);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.video.ui.ContentCenterVideoFragment$l */
    public class C11510l {

        /* renamed from: a */
        public Button f39487a;

        /* renamed from: b */
        public String f39488b;

        /* renamed from: c */
        public Button f39489c;

        /* renamed from: d */
        public boolean f39490d;

        /* renamed from: e */
        public ImageView f39491e;

        /* renamed from: f */
        public ImageView f39492f;

        /* renamed from: g */
        public Button f39493g;

        /* renamed from: h */
        public C40360c f39494h;

        /* renamed from: i */
        public int f39495i;

        /* renamed from: j */
        public boolean f39496j;

        /* renamed from: k */
        public View f39497k;

        /* renamed from: l */
        public TextView f39498l;

        /* renamed from: m */
        public ListView f39499m;

        /* renamed from: n */
        public RelativeLayout f39500n;

        /* renamed from: o */
        public View f39501o;

        /* renamed from: p */
        public C25801e f39502p;

        /* renamed from: q */
        public int f39503q;

        /* renamed from: r */
        public C40360c f39504r;

        public C11510l() {
            this.f39490d = false;
            this.f39495i = 1;
            this.f39496j = true;
        }

        public /* synthetic */ C11510l(ContentCenterVideoFragment contentCenterVideoFragment, C11501c c11501c) {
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
