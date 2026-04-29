package com.chaoxing.mobile.contentcenter.p222ui;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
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
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.contentcenter.p222ui.C11484a;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentActivity;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.fanzhou.C25727R;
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
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1126yl.C41663s;
import p1135yv.InterfaceC41779f;
import p1161zl.C41951d;
import p577fg.C33059c;
import p577fg.InterfaceC33062f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ContentCenterResourceActivity extends DefaultActivity implements View.OnClickListener, AdapterView.OnItemClickListener, AbsListView.OnScrollListener, ServiceConnection, C11484a.c {

    /* renamed from: a */
    public Activity f39254a;

    /* renamed from: b */
    public View f39255b;

    /* renamed from: c */
    public TextView f39256c;

    /* renamed from: d */
    public ImageView f39257d;

    /* renamed from: e */
    public Button f39258e;

    /* renamed from: f */
    public ListView f39259f;

    /* renamed from: g */
    public View f39260g;

    /* renamed from: h */
    public C11484a f39261h;

    /* renamed from: i */
    public Animation f39262i;

    /* renamed from: j */
    public Animation f39263j;

    /* renamed from: k */
    public Animation f39264k;

    /* renamed from: l */
    public Animation f39265l;

    /* renamed from: m */
    public List<IResourceInfo> f39266m;

    /* renamed from: n */
    public C41951d f39267n;

    /* renamed from: p */
    public ResourceCloudService.BinderC20952c f39269p;

    /* renamed from: q */
    public ArrayList<View> f39270q;

    /* renamed from: r */
    public GestureRelativeLayout f39271r;

    /* renamed from: s */
    public GestureDetector f39272s;

    /* renamed from: t */
    public boolean f39273t;

    /* renamed from: u */
    public boolean f39274u;

    /* renamed from: v */
    public InterfaceC33062f f39275v;

    /* renamed from: w */
    public String f39276w;

    /* renamed from: o */
    public final int f39268o = 0;

    /* renamed from: x */
    public C25836a f39277x = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$a */
    public class C11474a extends GestureDetectorOnGestureListenerC26105k {
        public C11474a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: f */
        public boolean mo44041f() {
            if (ContentCenterResourceActivity.this.f39270q.size() > 1) {
                ContentCenterResourceActivity.this.m44054v5(false);
            }
            return super.mo44041f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$b */
    public class C11475b extends AnimationAnimationListenerC23400a {
        public C11475b() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterResourceActivity contentCenterResourceActivity = ContentCenterResourceActivity.this;
            contentCenterResourceActivity.f39273t = false;
            if (contentCenterResourceActivity.f39275v != null) {
                ContentCenterResourceActivity.this.f39275v.mo44042a();
            }
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterResourceActivity.this.f39273t = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$c */
    public class C11476c extends AnimationAnimationListenerC23400a {

        /* renamed from: a */
        public final /* synthetic */ View f39280a;

        public C11476c(final View val$vSubContent) {
            this.f39280a = val$vSubContent;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterResourceActivity.this.m44053q5(this.f39280a);
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterResourceActivity.this.f39273t = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$d */
    public class RunnableC11477d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$vSubContent;

        public RunnableC11477d(final View val$vSubContent) {
            this.val$vSubContent = val$vSubContent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentCenterResourceActivity.this.f39271r.removeView(this.val$vSubContent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$e */
    public class C11478e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11483j f39282a;

        public C11478e(final C11483j val$holder) {
            this.f39282a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterResourceActivity.this.m44063n5(this.f39282a);
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C11483j c11483j = this.f39282a;
            if (iM168784e > c11483j.f39292b) {
                c11483j.f39293c = false;
            } else {
                c11483j.f39297g.setFooterDividersEnabled(true);
                C11483j c11483j2 = this.f39282a;
                c11483j2.f39297g.removeFooterView(c11483j2.f39301k);
            }
            View view = this.f39282a.f39294d;
            if (view != null) {
                view.setVisibility(8);
            }
            this.f39282a.f39300j = c41663s.m168782c();
            String str = this.f39282a.f39307q;
            if (str == null || !str.equals("0")) {
                return;
            }
            ContentCenterResourceActivity contentCenterResourceActivity = ContentCenterResourceActivity.this;
            C11483j c11483j3 = this.f39282a;
            contentCenterResourceActivity.m44066u5(c11483j3, c11483j3.f39302l.getCount());
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            this.f39282a.f39302l.m44078e();
            this.f39282a.f39298h.setVisibility(8);
            this.f39282a.f39297g.setFooterDividersEnabled(false);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) throws Resources.NotFoundException {
            ContentCenterResourceActivity.this.m44064s5(this.f39282a, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$f */
    public class C11479f implements InterfaceC33062f {

        /* renamed from: a */
        public final /* synthetic */ C11483j f39284a;

        public C11479f(final C11483j val$holder) {
            this.f39284a = val$holder;
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: a */
        public void mo44042a() {
            C11483j c11483j = this.f39284a;
            c11483j.f39303m.m106456f(ContentCenterResourceActivity.this.m44067w5(c11483j.f39305o, 1), "" + this.f39284a.f39306p, "" + this.f39284a.f39308r);
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: b */
        public void mo44043b() {
            this.f39284a.f39303m.m106455d(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$g */
    public class C11480g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11483j f39286a;

        public C11480g(final C11483j val$holder) {
            this.f39286a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterResourceActivity.this.m44063n5(this.f39286a);
            this.f39286a.f39297g.setFooterDividersEnabled(false);
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C11483j c11483j = this.f39286a;
            if (iM168784e > c11483j.f39292b) {
                c11483j.f39293c = false;
            }
            RelativeLayout relativeLayout = c11483j.f39298h;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.f39286a.f39300j = c41663s.m168782c();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            this.f39286a.f39297g.setFooterDividersEnabled(true);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) throws Resources.NotFoundException {
            ContentCenterResourceActivity.this.m44064s5(this.f39286a, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$h */
    public class C11481h implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f39288a;

        /* renamed from: b */
        public final /* synthetic */ C11483j f39289b;

        public C11481h(final String val$finalPath, final C11483j val$holder) {
            this.f39288a = val$finalPath;
            this.f39289b = val$holder;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f39288a);
                ContentCenterResourceActivity.this.m44063n5(this.f39289b);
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$i */
    public class RunnableC11482i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C11483j val$holder;

        public RunnableC11482i(final C11483j val$holder) {
            this.val$holder = val$holder;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$holder.f39302l.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: f5 */
    public void m44057f5(C11483j holder) {
        holder.f39293c = false;
        holder.f39294d = null;
        holder.f39298h = null;
        holder.f39291a = true;
    }

    private void injectViews() {
        this.f39271r = (GestureRelativeLayout) findViewById(C8207R.id.subscriptionContentConter);
        this.f39255b = findViewById(C8207R.id.llContentCenter);
        this.f39256c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f39259f = (ListView) findViewById(C8207R.id.lvContent);
        this.f39257d = (ImageView) findViewById(C8207R.id.btnDone);
        this.f39260g = findViewById(C8207R.id.pbContentWait);
        Button button = (Button) findViewById(C8207R.id.btnBack);
        this.f39258e = button;
        button.setVisibility(0);
        this.f39257d.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m44054v5(boolean show) {
        if (this.f39273t) {
            return;
        }
        View view = this.f39270q.get(r0.size() - 1);
        View view2 = this.f39270q.get(r1.size() - 2);
        if (show) {
            view.setVisibility(0);
            view.startAnimation(this.f39262i);
            this.f39262i.setAnimationListener(new C11475b());
            view2.startAnimation(this.f39265l);
            return;
        }
        view.clearAnimation();
        view.startAnimation(this.f39263j);
        this.f39263j.setAnimationListener(new C11476c(view));
        view2.startAnimation(this.f39264k);
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11484a.c
    /* renamed from: C0 */
    public void mo44055C0(String cataId, IResourceInfo resource) {
        String strM4697f = null;
        if (resource instanceof RssChannelInfo) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) resource;
            ResourceCloudService.BinderC20952c binderC20952c = this.f39269p;
            if (binderC20952c != null) {
                binderC20952c.m82740f(resource);
                strM4697f = C3030c.m4697f(rssChannelInfo.getImgUrl());
            }
        } else if (resource instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) resource;
            ResourceCloudService.BinderC20952c binderC20952c2 = this.f39269p;
            if (binderC20952c2 != null) {
                binderC20952c2.m82740f(resource);
                strM4697f = C3030c.m4697f(appInfo.getLogoUrl());
            }
        }
        if (C26117w.m106867s(strM4697f)) {
            return;
        }
        File file = new File(strM4697f);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11484a.c
    /* renamed from: G1 */
    public void mo44056G1(String cataId, final IResourceInfo resource, long folderId) throws Throwable {
        ResourceCloudService.BinderC20952c binderC20952c = this.f39269p;
        if (binderC20952c != null) {
            binderC20952c.m82737c(resource, folderId);
        }
        C26112r.m106749c(this.f39254a);
    }

    /* renamed from: g5 */
    public final C11483j m44058g5() {
        return (C11483j) this.f39270q.get(r0.size() - 1).getTag();
    }

    /* renamed from: h5 */
    public final void m44059h5(C11483j holder, int position, IResourceInfo resource) {
        Intent intent = new Intent(this.f39254a, (Class<?>) RssChannelContentActivity.class);
        intent.putExtra("channelInfo", (RssChannelInfo) resource);
        intent.putExtra("from", "contentCenter");
        intent.putExtra("position", position);
        intent.putExtra("cataId", this.f39276w);
        startActivityForResult(intent, 0);
    }

    /* renamed from: i5 */
    public final C11483j m44060i5(boolean isAdd) {
        C11484a c11484a = new C11484a(this.f39254a, new ArrayList());
        c11484a.m44087o(this.f39267n);
        c11484a.m44089q(this);
        C11483j c11483j = new C11483j(this, null);
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.content_center_sublist, (ViewGroup) null);
        c11483j.f39295e = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
        c11483j.f39296f = (TextView) viewInflate.findViewById(C25727R.id.tv_moreAppIsmaking);
        c11483j.f39297g = (ListView) viewInflate.findViewById(C8207R.id.lvContent);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.pbSubContentWait);
        c11483j.f39294d = viewFindViewById;
        viewFindViewById.setVisibility(0);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.btnBack);
        c11483j.f39299i = imageView;
        imageView.setVisibility(0);
        c11483j.f39299i.setOnClickListener(this);
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) c11483j.f39297g, false);
        c11483j.f39301k = viewInflate2;
        c11483j.f39298h = (RelativeLayout) viewInflate2.findViewById(C8207R.id.rlWaitMore);
        ((Button) c11483j.f39301k.findViewById(C8207R.id.btnMore)).setVisibility(8);
        c11483j.f39298h.setVisibility(8);
        c11483j.f39297g.addFooterView(c11483j.f39301k);
        c11483j.f39297g.setTag(c11483j);
        c11483j.f39297g.setFooterDividersEnabled(false);
        c11483j.f39297g.setOnScrollListener(this);
        c11483j.f39297g.setAdapter((ListAdapter) c11484a);
        c11483j.f39297g.setOnItemClickListener(this);
        c11483j.f39302l = c11484a;
        viewInflate.setTag(c11483j);
        if (isAdd) {
            this.f39271r.addView(viewInflate);
            this.f39270q.add(viewInflate);
        }
        return c11483j;
    }

    /* renamed from: j5 */
    public final void m44061j5(final C11483j holder) {
        holder.f39298h.setVisibility(0);
        C33059c c33059c = new C33059c(this.f39254a);
        holder.f39304n = c33059c;
        c33059c.m134327y(this.f39267n);
        c33059c.mo890t(new C11480g(holder));
        int i11 = holder.f39292b + 1;
        holder.f39292b = i11;
        c33059c.m106456f(m44067w5(holder.f39305o, i11), "" + holder.f39306p, "" + holder.f39308r);
    }

    /* renamed from: l5 */
    public boolean m44062l5() {
        boolean zM137136l = C33960f.m137136l(this.f39254a);
        if (!zM137136l) {
            C6518a.m23605j(this.f39254a, C25727R.string.message_no_network).m23623s();
        }
        return !zM137136l;
    }

    /* renamed from: n5 */
    public final void m44063n5(final C11483j holder) {
        runOnUiThread(new RunnableC11482i(holder));
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f39270q.size() <= 1) {
            super.onBackPressed();
            return;
        }
        InterfaceC33062f interfaceC33062f = this.f39275v;
        if (interfaceC33062f != null) {
            interfaceC33062f.mo44043b();
        }
        m44054v5(false);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f39269p = (ResourceCloudService.BinderC20952c) service;
    }

    /* renamed from: s5 */
    public final void m44064s5(final C11483j holder, Object obj) throws Resources.NotFoundException {
        String logoUrl;
        String strM4694c;
        IResourceInfo iResourceInfo = (IResourceInfo) obj;
        holder.f39302l.m44077d(iResourceInfo);
        if (iResourceInfo instanceof RssChannelInfo) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) iResourceInfo;
            rssChannelInfo.setCataId(this.f39276w);
            if (C26117w.m106865q(rssChannelInfo.getLogoUrl()) || C26117w.m106865q(rssChannelInfo.getUuid())) {
                return;
            }
            logoUrl = rssChannelInfo.getLogoUrl();
            strM4694c = C3030c.m4694c(logoUrl);
        } else if (iResourceInfo instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) iResourceInfo;
            int dimensionPixelSize = getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_width);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_height);
            String strReplace = appInfo.getLogoUrl().replace("{WIDTH}", "" + dimensionPixelSize).replace("{HEIGHT}", "" + dimensionPixelSize2);
            strM4694c = C3030c.m4694c(appInfo.getLogoUrl());
            logoUrl = strReplace;
        } else {
            logoUrl = "";
            strM4694c = logoUrl;
        }
        if (C26117w.m106865q(strM4694c) || new File(strM4694c).exists()) {
            return;
        }
        this.f39277x.m105607l(logoUrl, new C11481h(strM4694c, holder));
    }

    /* renamed from: t5 */
    public final void m44065t5(final C11483j holder) {
        C33059c c33059c = new C33059c(this.f39254a);
        holder.f39303m = c33059c;
        c33059c.m134327y(this.f39267n);
        c33059c.mo890t(new C11478e(holder));
        this.f39275v = new C11479f(holder);
    }

    /* renamed from: u5 */
    public final void m44066u5(C11483j holder, int appCount) {
        if ((C6515e.m23596a(this.f39254a).getHeight() - 48) / 80 >= appCount + 1) {
            holder.f39296f.setVisibility(0);
        } else {
            holder.f39296f.setVisibility(8);
        }
    }

    /* renamed from: w5 */
    public final String m44067w5(String url, int curpage) {
        return url.replace("p_a_g_e", "" + curpage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m44053q5(final View vSubContent) {
        m44057f5((C11483j) vSubContent.getTag());
        new Handler().post(new RunnableC11477d(vSubContent));
        this.f39273t = false;
        this.f39270q.remove(vSubContent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        if (this.f39274u && this.f39270q.size() == 1) {
            this.f39272s.onTouchEvent(ev2);
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 0 && data != null) {
            boolean booleanExtra = data.getBooleanExtra("isAdded", false);
            int intExtra = data.getIntExtra("position", -1);
            RssChannelInfo rssChannelInfo = (RssChannelInfo) data.getParcelableExtra("channelInfo");
            if (booleanExtra) {
                List<IResourceInfo> listM44081i = m44058g5().f39302l.m44081i();
                if (intExtra > -1) {
                    ((RssChannelInfo) listM44081i.get(intExtra)).setAddState(2);
                } else if (rssChannelInfo != null) {
                    String uuid = rssChannelInfo.getUuid();
                    Iterator<IResourceInfo> it = listM44081i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        IResourceInfo next = it.next();
                        if (next instanceof RssChannelInfo) {
                            RssChannelInfo rssChannelInfo2 = (RssChannelInfo) next;
                            if (rssChannelInfo2.getUuid().equals(uuid)) {
                                rssChannelInfo2.setAddState(2);
                                break;
                            }
                        }
                    }
                }
                m44058g5().f39302l.notifyDataSetChanged();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnDone || id2 == C8207R.id.btnBack) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.content_center_main);
        this.f39254a = this;
        injectViews();
        this.f39267n = C41951d.m169865o(getApplicationContext());
        this.f39262i = AnimationUtils.loadAnimation(this, C8207R.anim.slide_in_right);
        this.f39263j = AnimationUtils.loadAnimation(this, C25727R.anim.slide_out_right);
        this.f39264k = AnimationUtils.loadAnimation(this, C25727R.anim.scale_in_left);
        this.f39265l = AnimationUtils.loadAnimation(this, C25727R.anim.scale_out_left);
        this.f39257d.setOnClickListener(this);
        this.f39258e.setOnClickListener(this);
        ArrayList<View> arrayList = new ArrayList<>();
        this.f39270q = arrayList;
        arrayList.add(this.f39255b);
        this.f39266m = new ArrayList();
        C11484a c11484a = new C11484a(this, this.f39266m);
        this.f39261h = c11484a;
        c11484a.m44087o(this.f39267n);
        this.f39261h.m44089q(this);
        this.f39259f.setAdapter((ListAdapter) this.f39261h);
        this.f39259f.setOnItemClickListener(this);
        GestureDetector gestureDetector = new GestureDetector(this, new C11474a(this));
        this.f39272s = gestureDetector;
        this.f39271r.setGestureDetector(gestureDetector);
        C11483j c11483jM44060i5 = m44060i5(false);
        this.f39255b.setTag(c11483jM44060i5);
        String stringExtra = getIntent().getStringExtra("url");
        String stringExtra2 = getIntent().getStringExtra("title");
        if (C26117w.m106867s(stringExtra)) {
            stringExtra = C21883s.m87323x7(this.f39254a);
        }
        if (C26117w.m106867s(stringExtra2)) {
            this.f39256c.setText("域市场");
        } else {
            this.f39256c.setText(stringExtra2);
        }
        c11483jM44060i5.f39297g = this.f39259f;
        c11483jM44060i5.f39294d = this.f39260g;
        c11483jM44060i5.f39302l = this.f39261h;
        c11483jM44060i5.f39305o = stringExtra;
        c11483jM44060i5.f39306p = getIntent().getIntExtra("resType", -1);
        c11483jM44060i5.f39308r = getIntent().getIntExtra("isCata", 1);
        m44065t5(c11483jM44060i5);
        c11483jM44060i5.f39303m.m106456f(m44067w5(c11483jM44060i5.f39305o, 1), "" + c11483jM44060i5.f39306p, "" + c11483jM44060i5.f39308r);
        bindService(new Intent(this, (Class<?>) ResourceCloudService.class), this, 0);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unbindService(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (m44062l5()) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        C11483j c11483jM44058g5 = m44058g5();
        IResourceInfo iResourceInfo = (IResourceInfo) c11483jM44058g5.f39302l.getItem(position);
        if (iResourceInfo instanceof RssCataInfo) {
            RssCataInfo rssCataInfo = (RssCataInfo) iResourceInfo;
            C11483j c11483jM44060i5 = m44060i5(true);
            c11483jM44058g5.f39307q = rssCataInfo.getCataId();
            this.f39276w = rssCataInfo.getCataId();
            c11483jM44060i5.f39302l.m44084l(rssCataInfo.getCataId());
            c11483jM44060i5.f39305o = rssCataInfo.getChildUrl();
            c11483jM44060i5.f39306p = rssCataInfo.getResourceType();
            c11483jM44060i5.f39307q = this.f39276w;
            c11483jM44060i5.f39308r = 0;
            m44065t5(c11483jM44060i5);
            c11483jM44060i5.f39295e.setText(rssCataInfo.getCataName());
            m44054v5(true);
        } else if (iResourceInfo instanceof RssChannelInfo) {
            m44059h5(c11483jM44058g5, position, iResourceInfo);
        } else if (iResourceInfo instanceof AppInfo) {
            ((AppInfo) iResourceInfo).getAvailable();
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this.f39254a);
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
        C26112r.m106774o0(this.f39254a);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        C11483j c11483j = (C11483j) view.getTag();
        if (totalItemCount > 0 && visibleItemCount + firstVisibleItem == totalItemCount && !c11483j.f39293c) {
            c11483j.f39293c = true;
            m44061j5(c11483j);
        }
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
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterResourceActivity$j */
    public class C11483j {

        /* renamed from: a */
        public boolean f39291a;

        /* renamed from: b */
        public int f39292b;

        /* renamed from: c */
        public boolean f39293c;

        /* renamed from: d */
        public View f39294d;

        /* renamed from: e */
        public TextView f39295e;

        /* renamed from: f */
        public TextView f39296f;

        /* renamed from: g */
        public ListView f39297g;

        /* renamed from: h */
        public RelativeLayout f39298h;

        /* renamed from: i */
        public ImageView f39299i;

        /* renamed from: j */
        public int f39300j;

        /* renamed from: k */
        public View f39301k;

        /* renamed from: l */
        public C11484a f39302l;

        /* renamed from: m */
        public C33059c f39303m;

        /* renamed from: n */
        public C33059c f39304n;

        /* renamed from: o */
        public String f39305o;

        /* renamed from: p */
        public int f39306p;

        /* renamed from: q */
        public String f39307q;

        /* renamed from: r */
        public int f39308r;

        public C11483j() {
            this.f39291a = false;
            this.f39292b = 1;
            this.f39293c = true;
        }

        public /* synthetic */ C11483j(ContentCenterResourceActivity contentCenterResourceActivity, C11474a c11474a) {
            this();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
