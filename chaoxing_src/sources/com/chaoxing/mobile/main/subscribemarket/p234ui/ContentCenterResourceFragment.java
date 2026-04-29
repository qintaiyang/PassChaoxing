package com.chaoxing.mobile.main.subscribemarket.p234ui;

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
import android.view.LayoutInflater;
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
import androidx.fragment.app.Fragment;
import bw.C3030c;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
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
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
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
import sj.C40060a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentCenterResourceFragment extends Fragment implements View.OnClickListener, AdapterView.OnItemClickListener, AbsListView.OnScrollListener, ServiceConnection, C11484a.c {

    /* renamed from: B */
    public static final int f60487B = 50;

    /* renamed from: C */
    public static final int f60488C = 50;

    /* renamed from: A */
    public Activity f60489A;

    /* renamed from: d */
    public View f60490d;

    /* renamed from: e */
    public TextView f60491e;

    /* renamed from: f */
    public ImageView f60492f;

    /* renamed from: g */
    public Button f60493g;

    /* renamed from: h */
    public ListView f60494h;

    /* renamed from: i */
    public View f60495i;

    /* renamed from: j */
    public C11484a f60496j;

    /* renamed from: k */
    public Animation f60497k;

    /* renamed from: l */
    public Animation f60498l;

    /* renamed from: m */
    public Animation f60499m;

    /* renamed from: n */
    public Animation f60500n;

    /* renamed from: o */
    public List<IResourceInfo> f60501o;

    /* renamed from: p */
    public C41951d f60502p;

    /* renamed from: r */
    public ResourceCloudService.BinderC20952c f60504r;

    /* renamed from: s */
    public ArrayList<View> f60505s;

    /* renamed from: t */
    public GestureRelativeLayout f60506t;

    /* renamed from: u */
    public GestureDetector f60507u;

    /* renamed from: v */
    public boolean f60508v;

    /* renamed from: w */
    public boolean f60509w;

    /* renamed from: x */
    public InterfaceC33062f f60510x;

    /* renamed from: y */
    public String f60511y;

    /* renamed from: q */
    public final int f60503q = 0;

    /* renamed from: z */
    public C25836a f60512z = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$a */
    public class C16989a extends GestureDetectorOnGestureListenerC26105k {
        public C16989a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: f */
        public boolean mo44041f() {
            if (ContentCenterResourceFragment.this.f60505s.size() > 1) {
                ContentCenterResourceFragment.this.m65867E9(false);
            }
            return super.mo44041f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$b */
    public class C16990b extends AnimationAnimationListenerC23400a {
        public C16990b() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterResourceFragment contentCenterResourceFragment = ContentCenterResourceFragment.this;
            contentCenterResourceFragment.f60508v = false;
            if (contentCenterResourceFragment.f60510x != null) {
                ContentCenterResourceFragment.this.f60510x.mo44042a();
            }
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterResourceFragment.this.f60508v = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$c */
    public class C16991c extends AnimationAnimationListenerC23400a {

        /* renamed from: a */
        public final /* synthetic */ View f60515a;

        public C16991c(final View val$vSubContent) {
            this.f60515a = val$vSubContent;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterResourceFragment.this.m65866A9(this.f60515a);
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterResourceFragment.this.f60508v = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$d */
    public class RunnableC16992d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$vSubContent;

        public RunnableC16992d(final View val$vSubContent) {
            this.val$vSubContent = val$vSubContent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentCenterResourceFragment.this.f60506t.removeView(this.val$vSubContent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$e */
    public class C16993e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C16998j f60517a;

        public C16993e(final C16998j val$holder) {
            this.f60517a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterResourceFragment.this.m65888y9(this.f60517a);
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C16998j c16998j = this.f60517a;
            if (iM168784e > c16998j.f60527b) {
                c16998j.f60528c = false;
            } else {
                c16998j.f60532g.setFooterDividersEnabled(true);
                C16998j c16998j2 = this.f60517a;
                c16998j2.f60532g.removeFooterView(c16998j2.f60536k);
                this.f60517a.f60528c = true;
            }
            View view = this.f60517a.f60529d;
            if (view != null) {
                view.setVisibility(8);
            }
            this.f60517a.f60535j = c41663s.m168782c();
            String str = this.f60517a.f60542q;
            if (str == null || !str.equals("0")) {
                return;
            }
            ContentCenterResourceFragment contentCenterResourceFragment = ContentCenterResourceFragment.this;
            C16998j c16998j3 = this.f60517a;
            contentCenterResourceFragment.m65881D9(c16998j3, c16998j3.f60537l.getCount());
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            this.f60517a.f60537l.m44078e();
            this.f60517a.f60533h.setVisibility(8);
            this.f60517a.f60532g.setFooterDividersEnabled(false);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) throws Resources.NotFoundException {
            ContentCenterResourceFragment.this.m65879B9(this.f60517a, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$f */
    public class C16994f implements InterfaceC33062f {

        /* renamed from: a */
        public final /* synthetic */ C16998j f60519a;

        public C16994f(final C16998j val$holder) {
            this.f60519a = val$holder;
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: a */
        public void mo44042a() {
            C16998j c16998j = this.f60519a;
            c16998j.f60538m.m106456f(ContentCenterResourceFragment.this.m65868F9(c16998j.f60540o, 1), "" + this.f60519a.f60541p, "" + this.f60519a.f60543r);
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: b */
        public void mo44043b() {
            this.f60519a.f60538m.m106455d(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$g */
    public class C16995g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C16998j f60521a;

        public C16995g(final C16998j val$holder) {
            this.f60521a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterResourceFragment.this.m65888y9(this.f60521a);
            this.f60521a.f60532g.setFooterDividersEnabled(false);
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C16998j c16998j = this.f60521a;
            if (iM168784e > c16998j.f60527b) {
                c16998j.f60528c = false;
            }
            RelativeLayout relativeLayout = c16998j.f60533h;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.f60521a.f60535j = c41663s.m168782c();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            this.f60521a.f60532g.setFooterDividersEnabled(true);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) throws Resources.NotFoundException {
            ContentCenterResourceFragment.this.m65879B9(this.f60521a, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$h */
    public class C16996h implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f60523a;

        /* renamed from: b */
        public final /* synthetic */ C16998j f60524b;

        public C16996h(final String val$finalPath, final C16998j val$holder) {
            this.f60523a = val$finalPath;
            this.f60524b = val$holder;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f60523a);
                ContentCenterResourceFragment.this.m65888y9(this.f60524b);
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
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$i */
    public class RunnableC16997i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C16998j val$holder;

        public RunnableC16997i(final C16998j val$holder) {
            this.val$holder = val$holder;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$holder.f60537l.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: r9 */
    public void m65882r9(C16998j holder) {
        holder.f60528c = false;
        holder.f60529d = null;
        holder.f60533h = null;
        holder.f60526a = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m65867E9(boolean show) {
        if (this.f60508v) {
            return;
        }
        View view = this.f60505s.get(r0.size() - 1);
        View view2 = this.f60505s.get(r1.size() - 2);
        if (show) {
            view.setVisibility(0);
            view.startAnimation(this.f60497k);
            this.f60497k.setAnimationListener(new C16990b());
            view2.startAnimation(this.f60500n);
            return;
        }
        view.clearAnimation();
        view.startAnimation(this.f60498l);
        this.f60498l.setAnimationListener(new C16991c(view));
        view2.startAnimation(this.f60499m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public String m65868F9(String url, int curpage) {
        return url.replace("p_a_g_e", "" + curpage);
    }

    /* renamed from: v9 */
    private void m65878v9(View rootView) {
        this.f60506t = (GestureRelativeLayout) rootView.findViewById(C8207R.id.subscriptionContentConter);
        this.f60490d = rootView.findViewById(C8207R.id.llContentCenter);
        this.f60491e = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f60494h = (ListView) rootView.findViewById(C8207R.id.lvContent);
        this.f60492f = (ImageView) rootView.findViewById(C8207R.id.btnDone);
        this.f60495i = rootView.findViewById(C8207R.id.pbContentWait);
        this.f60493g = (Button) rootView.findViewById(C8207R.id.btnBack);
        rootView.findViewById(C8207R.id.topBar).setVisibility(8);
        this.f60493g.setVisibility(0);
        this.f60492f.setVisibility(8);
    }

    /* renamed from: B9 */
    public final void m65879B9(final C16998j holder, Object obj) throws Resources.NotFoundException {
        String logoUrl;
        String strM4694c;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        IResourceInfo iResourceInfo = (IResourceInfo) obj;
        holder.f60537l.m44077d(iResourceInfo);
        if (iResourceInfo instanceof RssChannelInfo) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) iResourceInfo;
            rssChannelInfo.setCataId(this.f60511y);
            if (C26117w.m106865q(rssChannelInfo.getLogoUrl()) || C26117w.m106865q(rssChannelInfo.getUuid())) {
                return;
            }
            logoUrl = rssChannelInfo.getLogoUrl();
            strM4694c = C3030c.m4694c(logoUrl);
        } else if (iResourceInfo instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) iResourceInfo;
            if (isAdded()) {
                dimensionPixelSize = getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_width);
                dimensionPixelSize2 = getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_height);
            } else {
                dimensionPixelSize = 50;
                dimensionPixelSize2 = 50;
            }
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
        this.f60512z.m105607l(logoUrl, new C16996h(strM4694c, holder));
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11484a.c
    /* renamed from: C0 */
    public void mo44055C0(String cataId, IResourceInfo resource) {
        String strM4697f = resource instanceof RssChannelInfo ? C3030c.m4697f(((RssChannelInfo) resource).getImgUrl()) : resource instanceof AppInfo ? C3030c.m4697f(((AppInfo) resource).getLogoUrl()) : null;
        ResourceCloudService.BinderC20952c binderC20952c = this.f60504r;
        if (binderC20952c != null) {
            binderC20952c.m82740f(resource);
        }
        C40060a.m162805a().m162807c(resource);
        if (C26117w.m106867s(strM4697f)) {
            return;
        }
        File file = new File(strM4697f);
        if (file.exists()) {
            file.delete();
        }
    }

    /* renamed from: C9 */
    public final void m65880C9(final C16998j holder) {
        C33059c c33059c = new C33059c(this.f60489A);
        holder.f60538m = c33059c;
        c33059c.m134327y(this.f60502p);
        c33059c.mo890t(new C16993e(holder));
        this.f60510x = new C16994f(holder);
    }

    /* renamed from: D9 */
    public final void m65881D9(C16998j holder, int appCount) {
        if ((C6515e.m23596a(this.f60489A).getHeight() - 48) / 80 >= appCount + 1) {
            holder.f60531f.setVisibility(0);
        } else {
            holder.f60531f.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11484a.c
    /* renamed from: G1 */
    public void mo44056G1(String cataId, final IResourceInfo resource, long folderId) throws Throwable {
        ResourceCloudService.BinderC20952c binderC20952c = this.f60504r;
        if (binderC20952c != null) {
            binderC20952c.m82737c(resource, folderId);
        }
        C40060a.m162805a().m162807c(resource);
        C26112r.m106749c(this.f60489A);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 0 || data == null) {
            return;
        }
        boolean booleanExtra = data.getBooleanExtra("isAdded", false);
        int intExtra = data.getIntExtra("position", -1);
        RssChannelInfo rssChannelInfo = (RssChannelInfo) data.getParcelableExtra("channelInfo");
        if (booleanExtra) {
            List<IResourceInfo> listM44081i = m65883s9().f60537l.m44081i();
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
            m65883s9().f60537l.notifyDataSetChanged();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f60504r = (ResourceCloudService.BinderC20952c) service;
    }

    /* renamed from: s9 */
    public final C16998j m65883s9() {
        return (C16998j) this.f60505s.get(r0.size() - 1).getTag();
    }

    /* renamed from: t9 */
    public final void m65884t9(C16998j holder, int position, IResourceInfo resource) {
        Intent intent = new Intent(this.f60489A, (Class<?>) RssChannelContentActivity.class);
        intent.putExtra("channelInfo", (RssChannelInfo) resource);
        intent.putExtra("from", "contentCenter");
        intent.putExtra("position", position);
        intent.putExtra("cataId", this.f60511y);
        getActivity().startActivityForResult(intent, 0);
        this.f60489A.overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
    }

    /* renamed from: u9 */
    public final C16998j m65885u9(boolean isAdd) {
        C11484a c11484a = new C11484a(this.f60489A, new ArrayList());
        c11484a.m44087o(this.f60502p);
        c11484a.m44089q(this);
        C16998j c16998j = new C16998j(this, null);
        View viewInflate = LayoutInflater.from(this.f60489A).inflate(C8207R.layout.content_center_sublist, (ViewGroup) null);
        c16998j.f60530e = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
        c16998j.f60531f = (TextView) viewInflate.findViewById(C25727R.id.tv_moreAppIsmaking);
        c16998j.f60532g = (ListView) viewInflate.findViewById(C8207R.id.lvContent);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.pbSubContentWait);
        c16998j.f60529d = viewFindViewById;
        viewFindViewById.setVisibility(0);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.btnBack);
        c16998j.f60534i = imageView;
        imageView.setVisibility(0);
        c16998j.f60534i.setOnClickListener(this);
        View viewInflate2 = LayoutInflater.from(this.f60489A).inflate(C25727R.layout.listview_footer_more, (ViewGroup) c16998j.f60532g, false);
        c16998j.f60536k = viewInflate2;
        c16998j.f60533h = (RelativeLayout) viewInflate2.findViewById(C8207R.id.rlWaitMore);
        ((Button) c16998j.f60536k.findViewById(C8207R.id.btnMore)).setVisibility(8);
        c16998j.f60533h.setVisibility(8);
        c16998j.f60532g.addFooterView(c16998j.f60536k);
        c16998j.f60532g.setTag(c16998j);
        c16998j.f60532g.setFooterDividersEnabled(false);
        c16998j.f60532g.setOnScrollListener(this);
        c16998j.f60532g.setAdapter((ListAdapter) c11484a);
        c16998j.f60532g.setOnItemClickListener(this);
        c16998j.f60537l = c11484a;
        viewInflate.setTag(c16998j);
        if (isAdd) {
            this.f60506t.addView(viewInflate);
            this.f60505s.add(viewInflate);
        }
        return c16998j;
    }

    /* renamed from: w9 */
    public final void m65886w9(final C16998j holder) {
        holder.f60533h.setVisibility(0);
        C33059c c33059c = new C33059c(this.f60489A);
        holder.f60539n = c33059c;
        c33059c.m134327y(this.f60502p);
        c33059c.mo890t(new C16995g(holder));
        int i11 = holder.f60527b + 1;
        holder.f60527b = i11;
        c33059c.m106456f(m65868F9(holder.f60540o, i11), "" + holder.f60541p, "" + holder.f60543r);
    }

    /* renamed from: x9 */
    public boolean m65887x9() {
        boolean zM137136l = C33960f.m137136l(this.f60489A);
        if (!zM137136l) {
            C6518a.m23605j(this.f60489A, C25727R.string.message_no_network).m23623s();
        }
        return !zM137136l;
    }

    /* renamed from: y9 */
    public final void m65888y9(final C16998j holder) {
        this.f60489A.runOnUiThread(new RunnableC16997i(holder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m65866A9(final View vSubContent) {
        m65882r9((C16998j) vSubContent.getTag());
        new Handler().post(new RunnableC16992d(vSubContent));
        this.f60508v = false;
        this.f60505s.remove(vSubContent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C16998j c16998jM65885u9 = m65885u9(false);
        this.f60490d.setTag(c16998jM65885u9);
        String string = getArguments().getString("url");
        String string2 = getArguments().getString("title");
        if (C26117w.m106867s(string)) {
            string = C21883s.m87323x7(this.f60489A);
        }
        if (C26117w.m106867s(string2)) {
            this.f60491e.setText("域市场");
        } else {
            this.f60491e.setText(string2);
        }
        c16998jM65885u9.f60532g = this.f60494h;
        c16998jM65885u9.f60529d = this.f60495i;
        c16998jM65885u9.f60537l = this.f60496j;
        c16998jM65885u9.f60540o = string;
        c16998jM65885u9.f60541p = getArguments().getInt("resType", -1);
        c16998jM65885u9.f60543r = getArguments().getInt("isCata", 1);
        m65880C9(c16998jM65885u9);
        c16998jM65885u9.f60538m.m106456f(m65868F9(c16998jM65885u9.f60540o, 1), "" + c16998jM65885u9.f60541p, "" + c16998jM65885u9.f60543r);
        this.f60489A.bindService(new Intent(this.f60489A, (Class<?>) ResourceCloudService.class), this, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnDone || id2 == C8207R.id.btnBack) {
            this.f60489A.onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.content_center_main, (ViewGroup) null);
        this.f60489A = getActivity();
        m65878v9(viewInflate);
        this.f60502p = C41951d.m169865o(this.f60489A);
        this.f60497k = AnimationUtils.loadAnimation(this.f60489A, C8207R.anim.slide_in_right);
        this.f60498l = AnimationUtils.loadAnimation(this.f60489A, C25727R.anim.slide_out_right);
        this.f60499m = AnimationUtils.loadAnimation(this.f60489A, C25727R.anim.scale_in_left);
        this.f60500n = AnimationUtils.loadAnimation(this.f60489A, C25727R.anim.scale_out_left);
        this.f60492f.setOnClickListener(this);
        this.f60493g.setOnClickListener(this);
        ArrayList<View> arrayList = new ArrayList<>();
        this.f60505s = arrayList;
        arrayList.add(this.f60490d);
        this.f60501o = new ArrayList();
        C11484a c11484a = new C11484a(this.f60489A, this.f60501o);
        this.f60496j = c11484a;
        c11484a.m44087o(this.f60502p);
        this.f60496j.m44089q(this);
        this.f60494h.setAdapter((ListAdapter) this.f60496j);
        this.f60494h.setOnItemClickListener(this);
        Activity activity = this.f60489A;
        GestureDetector gestureDetector = new GestureDetector(activity, new C16989a(activity));
        this.f60507u = gestureDetector;
        this.f60506t.setGestureDetector(gestureDetector);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f60489A.unbindService(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (m65887x9()) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        C16998j c16998jM65883s9 = m65883s9();
        IResourceInfo iResourceInfo = (IResourceInfo) c16998jM65883s9.f60537l.getItem(position);
        if (iResourceInfo instanceof RssCataInfo) {
            RssCataInfo rssCataInfo = (RssCataInfo) iResourceInfo;
            Intent intent = new Intent(this.f60489A, (Class<?>) RssContentCenterResourceActivity.class);
            intent.putExtra("url", rssCataInfo.getChildUrl());
            intent.putExtra("title", rssCataInfo.getCataName());
            intent.putExtra("resType", rssCataInfo.getResourceType());
            intent.putExtra("isCata", 0);
            startActivity(intent);
        } else if (iResourceInfo instanceof RssChannelInfo) {
            m65884t9(c16998jM65883s9, position, iResourceInfo);
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this.f60489A);
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C26112r.m106774o0(this.f60489A);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        C16998j c16998j = (C16998j) view.getTag();
        if (totalItemCount > 0 && visibleItemCount + firstVisibleItem == totalItemCount && !c16998j.f60528c) {
            c16998j.f60528c = true;
            m65886w9(c16998j);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* renamed from: z9 */
    public void m65889z9(IResourceInfo resourceInfo) {
        C16998j c16998jM65883s9 = m65883s9();
        List<IResourceInfo> listM44081i = c16998jM65883s9.f60537l.m44081i();
        if (resourceInfo != null && (resourceInfo instanceof AppInfo)) {
            AppInfo appInfo = (AppInfo) resourceInfo;
            String appId = appInfo.getAppId();
            for (IResourceInfo iResourceInfo : listM44081i) {
                if (iResourceInfo instanceof AppInfo) {
                    AppInfo appInfo2 = (AppInfo) iResourceInfo;
                    if (appInfo2.getAppId().equals(appId)) {
                        appInfo2.setAdded(appInfo.isAdded());
                        c16998jM65883s9.f60537l.notifyDataSetChanged();
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.ContentCenterResourceFragment$j */
    public class C16998j {

        /* renamed from: a */
        public boolean f60526a;

        /* renamed from: b */
        public int f60527b;

        /* renamed from: c */
        public boolean f60528c;

        /* renamed from: d */
        public View f60529d;

        /* renamed from: e */
        public TextView f60530e;

        /* renamed from: f */
        public TextView f60531f;

        /* renamed from: g */
        public ListView f60532g;

        /* renamed from: h */
        public RelativeLayout f60533h;

        /* renamed from: i */
        public ImageView f60534i;

        /* renamed from: j */
        public int f60535j;

        /* renamed from: k */
        public View f60536k;

        /* renamed from: l */
        public C11484a f60537l;

        /* renamed from: m */
        public C33059c f60538m;

        /* renamed from: n */
        public C33059c f60539n;

        /* renamed from: o */
        public String f60540o;

        /* renamed from: p */
        public int f60541p;

        /* renamed from: q */
        public String f60542q;

        /* renamed from: r */
        public int f60543r;

        public C16998j() {
            this.f60526a = false;
            this.f60527b = 1;
            this.f60528c = true;
        }

        public /* synthetic */ C16998j(ContentCenterResourceFragment contentCenterResourceFragment, C16989a c16989a) {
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
