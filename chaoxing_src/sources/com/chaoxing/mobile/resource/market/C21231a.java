package com.chaoxing.mobile.resource.market;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.List;
import me.C37736a;
import p1135yv.InterfaceC41779f;
import p1161zl.C41950c;
import p740le.C37436a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.market.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21231a extends BaseAdapter {

    /* renamed from: a */
    public Context f78042a;

    /* renamed from: b */
    public C25836a f78043b = C25836a.m105597h();

    /* renamed from: c */
    public List<Resource> f78044c;

    /* renamed from: d */
    public c f78045d;

    /* renamed from: e */
    public LayoutInflater f78046e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.market.a$a */
    public class a implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ CircleImageView f78047a;

        /* renamed from: b */
        public final /* synthetic */ String f78048b;

        public a(final CircleImageView val$appInfoLogo, final String val$finalPath) {
            this.f78047a = val$appInfoLogo;
            this.f78048b = val$finalPath;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            C21231a.this.m83829g(this.f78047a, loadedImage, "icon_logo_app", C8207R.drawable.home_icon_default);
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f78048b);
            }
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
            C21231a.this.m83829g(this.f78047a, null, "icon_logo_app", C8207R.drawable.home_icon_default);
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.market.a$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public AppInfo f78050a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.market.a$b$a */
        public class a implements DialogC21578r.h {

            /* renamed from: a */
            public final /* synthetic */ View f78052a;

            /* renamed from: b */
            public final /* synthetic */ C37736a f78053b;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.resource.market.a$b$a$a, reason: collision with other inner class name */
            public class C42130a extends C26058b {

                /* renamed from: a */
                public final /* synthetic */ long f78055a;

                public C42130a(final long val$folderId) {
                    this.f78055a = val$folderId;
                }

                @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
                public void onPostExecute(Object obj) {
                    if (C21231a.this.f78042a != null) {
                        C6518a.m23605j(C21231a.this.f78042a, C8207R.string.add_subscription_success).m23623s();
                    }
                    if (C21231a.this.f78045d != null) {
                        C21231a.this.f78045d.mo83822G1(b.this.f78050a.getCataId(), b.this.f78050a, this.f78055a);
                    }
                }
            }

            public a(final View val$v, final C37736a val$appDao) {
                this.f78052a = val$v;
                this.f78053b = val$appDao;
            }

            @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
            /* renamed from: a */
            public void mo44002a(final long folderId, Resource folder) {
                b.this.f78050a.setAdded(true);
                ((ImageView) this.f78052a).setImageResource(C8207R.drawable.channel_btn_unadd);
                C37436a c37436a = new C37436a(this.f78052a.getContext(), this.f78053b);
                c37436a.mo890t(new C42130a(folderId));
                c37436a.m106457g(b.this.f78050a);
            }
        }

        public b(AppInfo appInfo) {
            this.f78050a = appInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(final View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C37736a c37736aM155211o = C37736a.m155211o(C21231a.this.f78042a, this.f78050a.getCataId());
            if (this.f78050a.isAdded()) {
                this.f78050a.setAdded(false);
                ((ImageView) v11).setImageResource(C8207R.drawable.channel_btn_add);
                if (c37736aM155211o != null) {
                    c37736aM155211o.m155213h(this.f78050a.getAid(), AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid());
                    if (C21231a.this.f78042a != null) {
                        C6518a.m23605j(C21231a.this.f78042a, C8207R.string.cancel_subscription).m23623s();
                    }
                }
                if (C21231a.this.f78045d != null) {
                    C21231a.this.f78045d.mo83820C0(this.f78050a.getCataId(), this.f78050a);
                }
            } else {
                C21080a c21080a = new C21080a(C21231a.this.f78042a);
                c21080a.m83132d(new a(v11, c37736aM155211o));
                c21080a.m83140l();
            }
            C41950c.m169864r(v11.getContext(), System.currentTimeMillis());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.market.a$c */
    public interface c {
        /* renamed from: C0 */
        void mo83820C0(String cataId, IResourceInfo resource);

        /* renamed from: G1 */
        void mo83822G1(String cataId, IResourceInfo resource, long folderId);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.market.a$d */
    public class d {

        /* renamed from: a */
        public TextView f78057a;

        /* renamed from: b */
        public ImageView f78058b;

        /* renamed from: c */
        public CircleImageView f78059c;

        /* renamed from: d */
        public View f78060d;

        public d() {
        }
    }

    /* renamed from: d */
    public c m83826d() {
        return this.f78045d;
    }

    /* renamed from: e */
    public final void m83827e(String url, final CircleImageView appInfoLogo) throws Resources.NotFoundException {
        int dimensionPixelSize = this.f78042a.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_width);
        int dimensionPixelSize2 = this.f78042a.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_height);
        String strReplace = url.replace("{WIDTH}", "" + dimensionPixelSize).replace("{HEIGHT}", "" + dimensionPixelSize2);
        String strM4694c = C3030c.m4694c(strReplace);
        if (!C26117w.m106865q(strM4694c) && new File(strM4694c).exists()) {
            m83829g(appInfoLogo, this.f78043b.m105612q(strM4694c), "icon_logo_app", C8207R.drawable.home_icon_default);
        }
        if (C26117w.m106865q(strM4694c) || new File(strM4694c).exists()) {
            return;
        }
        this.f78043b.m105607l(strReplace, new a(appInfoLogo, strM4694c));
    }

    /* renamed from: g */
    public final void m83829g(CircleImageView view, Bitmap bmp, String name, int channelDefaultIcon) {
        if (bmp != null) {
            view.setImageBitmap(bmp);
        } else {
            view.setImageResource(channelDefaultIcon);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f78044c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f78044c.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        View viewInflate;
        d dVar;
        if (convertView == null) {
            dVar = new d();
            viewInflate = this.f78046e.inflate(C8207R.layout.app_market_item, (ViewGroup) null);
            dVar.f78057a = (TextView) viewInflate.findViewById(C8207R.id.tvAppName);
            dVar.f78059c = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAppInfoLogo);
            dVar.f78060d = viewInflate.findViewById(C8207R.id.list_line_app);
            dVar.f78058b = (ImageView) viewInflate.findViewById(C8207R.id.ivNext);
            viewInflate.setTag(dVar);
        } else {
            viewInflate = convertView;
            dVar = (d) convertView.getTag();
        }
        Resource resource = this.f78044c.get(position);
        if (!C26117w.m106852d(resource.getCataid(), "100000014")) {
            AppInfo appInfoM82701t = ResourceClassBridge.m82701t(resource);
            appInfoM82701t.setAdded(C37736a.m155211o(this.f78042a, appInfoM82701t.getCataId()).m155222r(appInfoM82701t.getAid(), AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid()));
            m83828f(appInfoM82701t, dVar, position);
            return viewInflate;
        }
        FolderInfo folderInfoM82702u = ResourceClassBridge.m82702u(resource);
        dVar.f78059c.setVisibility(0);
        dVar.f78060d.setVisibility(0);
        dVar.f78057a.setText(folderInfoM82702u.getFolderName());
        dVar.f78058b.setImageResource(C8207R.drawable.right_arrow);
        m83827e(folderInfoM82702u.getLogopath(), dVar.f78059c);
        return viewInflate;
    }

    /* renamed from: h */
    public void m83830h(c subscriptionListener) {
        this.f78045d = subscriptionListener;
    }

    public C21231a(Context context, List<Resource> resources) {
        this.f78042a = context;
        this.f78046e = LayoutInflater.from(context);
        this.f78044c = resources;
    }

    /* renamed from: f */
    public void m83828f(AppInfo appInfo, final d viewHolder, int position) throws Resources.NotFoundException {
        if (!appInfo.getAppId().equals(this.f78042a.getString(C8207R.string.site_id_my_newspaper)) && !appInfo.getAppId().equals(this.f78042a.getString(C8207R.string.site_id_my_video)) && !appInfo.getAppId().equals(this.f78042a.getString(C8207R.string.site_id_my_audio)) && !appInfo.getAppId().equals(this.f78042a.getString(C8207R.string.site_id_rss)) && !appInfo.getAppId().equals(this.f78042a.getString(C8207R.string.site_id_app))) {
            if (!C26117w.m106865q(appInfo.getCataId())) {
                if (!appInfo.isAdded()) {
                    viewHolder.f78058b.setImageResource(C8207R.drawable.channel_btn_add);
                } else {
                    viewHolder.f78058b.setImageResource(C8207R.drawable.channel_btn_unadd);
                }
                viewHolder.f78058b.setOnClickListener(new b(appInfo));
            }
        } else {
            viewHolder.f78058b.setImageResource(C8207R.drawable.right_arrow);
        }
        viewHolder.f78059c.setVisibility(0);
        viewHolder.f78060d.setVisibility(0);
        viewHolder.f78057a.setText(appInfo.getName());
        m83827e(appInfo.getLogoUrl(), viewHolder.f78059c);
    }
}
