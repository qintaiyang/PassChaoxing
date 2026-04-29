package com.chaoxing.mobile.contentcenter.p222ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.C26058b;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import me.C37736a;
import p1126yl.C41647c;
import p1135yv.C41783j;
import p1161zl.C41950c;
import p1161zl.C41951d;
import p740le.C37436a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.contentcenter.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11484a extends BaseAdapter {

    /* renamed from: a */
    public Activity f39310a;

    /* renamed from: b */
    public List<IResourceInfo> f39311b;

    /* renamed from: c */
    public LayoutInflater f39312c;

    /* renamed from: d */
    public C41951d f39313d;

    /* renamed from: e */
    public c f39314e;

    /* renamed from: f */
    public String f39315f;

    /* renamed from: g */
    public C25836a f39316g = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.a$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ d f39317a;

        public a(final d val$viewHolder) {
            this.f39317a = val$viewHolder;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String arg0, View arg1, Bitmap bitmap) {
            if (bitmap == null) {
                this.f39317a.f39337f.setImageResource(C25727R.drawable.default_content_center);
            } else {
                this.f39317a.f39337f.setImageBitmap(bitmap);
            }
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onFailed(String arg0, View arg1, LoadingException loadingException) {
            this.f39317a.f39337f.setImageResource(C25727R.drawable.default_content_center);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.a$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public IResourceInfo f39319a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.contentcenter.ui.a$b$a */
        public class a implements DialogC21578r.h {

            /* renamed from: a */
            public final /* synthetic */ RssChannelInfo f39321a;

            /* renamed from: b */
            public final /* synthetic */ View f39322b;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.contentcenter.ui.a$b$a$a, reason: collision with other inner class name */
            public class C42087a extends C26058b {

                /* renamed from: a */
                public final /* synthetic */ long f39324a;

                public C42087a(final long val$folderId) {
                    this.f39324a = val$folderId;
                }

                @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
                public void onPostExecute(Object obj) {
                    if (C11484a.this.f39310a != null) {
                        C6518a.m23605j(C11484a.this.f39310a, C8207R.string.add_subscription_success).m23623s();
                    }
                    if (C11484a.this.f39314e != null) {
                        C11484a.this.f39314e.mo44056G1(C11484a.this.f39315f, a.this.f39321a, this.f39324a);
                    }
                }
            }

            public a(final RssChannelInfo val$channelInfo, final View val$v) {
                this.f39321a = val$channelInfo;
                this.f39322b = val$v;
            }

            @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
            /* renamed from: a */
            public void mo44002a(final long folderId, Resource folder) {
                this.f39321a.setAddState(2);
                ((ImageView) this.f39322b).setImageResource(C8207R.drawable.channel_btn_unadd);
                C41647c c41647c = new C41647c(this.f39322b.getContext(), C11484a.this.f39313d);
                c41647c.mo890t(new C42087a(folderId));
                c41647c.m106457g(this.f39321a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.contentcenter.ui.a$b$b, reason: collision with other inner class name */
        public class C42088b implements DialogC21578r.h {

            /* renamed from: a */
            public final /* synthetic */ AppInfo f39326a;

            /* renamed from: b */
            public final /* synthetic */ View f39327b;

            /* renamed from: c */
            public final /* synthetic */ C37736a f39328c;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.contentcenter.ui.a$b$b$a */
            public class a extends C26058b {

                /* renamed from: a */
                public final /* synthetic */ long f39330a;

                public a(final long val$folderId) {
                    this.f39330a = val$folderId;
                }

                @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
                public void onPostExecute(Object obj) {
                    if (C11484a.this.f39310a != null) {
                        C6518a.m23605j(C11484a.this.f39310a, C8207R.string.add_subscription_success).m23623s();
                    }
                    if (C11484a.this.f39314e != null) {
                        C11484a.this.f39314e.mo44056G1(C11484a.this.f39315f, C42088b.this.f39326a, this.f39330a);
                    }
                }
            }

            public C42088b(final AppInfo val$appInfo, final View val$v, final C37736a val$appDao) {
                this.f39326a = val$appInfo;
                this.f39327b = val$v;
                this.f39328c = val$appDao;
            }

            @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
            /* renamed from: a */
            public void mo44002a(final long folderId, Resource folder) {
                this.f39326a.setAdded(true);
                ((ImageView) this.f39327b).setImageResource(C8207R.drawable.channel_btn_unadd);
                C37436a c37436a = new C37436a(this.f39327b.getContext(), this.f39328c);
                c37436a.mo890t(new a(folderId));
                c37436a.m106457g(this.f39326a);
            }
        }

        public b(IResourceInfo resource) {
            this.f39319a = resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(final View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            IResourceInfo iResourceInfo = this.f39319a;
            if (iResourceInfo instanceof RssChannelInfo) {
                RssChannelInfo rssChannelInfo = (RssChannelInfo) iResourceInfo;
                if (rssChannelInfo.getAddState() == 2) {
                    rssChannelInfo.setAddState(0);
                    ((ImageView) v11).setImageResource(C8207R.drawable.channel_btn_add);
                    C41951d c41951d = C11484a.this.f39313d;
                    if (c41951d != null) {
                        c41951d.m169868c(rssChannelInfo.getUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
                        if (C11484a.this.f39310a != null) {
                            C6518a.m23605j(C11484a.this.f39310a, C8207R.string.cancel_subscription).m23623s();
                        }
                    }
                    if (C11484a.this.f39314e != null) {
                        C11484a.this.f39314e.mo44055C0(C11484a.this.f39315f, rssChannelInfo);
                    }
                } else {
                    C21080a c21080a = new C21080a(C11484a.this.f39310a);
                    c21080a.m83132d(new a(rssChannelInfo, v11));
                    c21080a.m83140l();
                }
            } else if (iResourceInfo instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) iResourceInfo;
                C37736a c37736aM155211o = C37736a.m155211o(C11484a.this.f39310a, appInfo.getCataId());
                if (appInfo.isAdded()) {
                    appInfo.setAdded(false);
                    ((ImageView) v11).setImageResource(C8207R.drawable.channel_btn_add);
                    if (c37736aM155211o != null) {
                        c37736aM155211o.m155213h(appInfo.getAid(), AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid());
                        if (C11484a.this.f39310a != null) {
                            C6518a.m23605j(C11484a.this.f39310a, C8207R.string.cancel_subscription).m23623s();
                        }
                    }
                    if (C11484a.this.f39314e != null) {
                        C11484a.this.f39314e.mo44055C0(C11484a.this.f39315f, appInfo);
                    }
                } else {
                    C21080a c21080a2 = new C21080a(C11484a.this.f39310a);
                    c21080a2.m83132d(new C42088b(appInfo, v11, c37736aM155211o));
                    c21080a2.m83140l();
                }
            }
            C41950c.m169864r(v11.getContext(), System.currentTimeMillis());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.a$c */
    public interface c {
        /* renamed from: C0 */
        void mo44055C0(String cataId, IResourceInfo resource);

        /* renamed from: G1 */
        void mo44056G1(String cataId, IResourceInfo resource, long folderId);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.a$d */
    public class d {

        /* renamed from: a */
        public CircleImageView f39332a;

        /* renamed from: b */
        public TextView f39333b;

        /* renamed from: c */
        public TextView f39334c;

        /* renamed from: d */
        public ImageView f39335d;

        /* renamed from: e */
        public LinearLayout f39336e;

        /* renamed from: f */
        public CircleImageView f39337f;

        /* renamed from: g */
        public CircleImageView f39338g;

        /* renamed from: h */
        public View f39339h;

        /* renamed from: i */
        public View f39340i;

        /* renamed from: j */
        public RelativeLayout f39341j;

        public d() {
        }
    }

    /* renamed from: d */
    public void m44077d(IResourceInfo resource) {
        this.f39311b.add(resource);
        notifyDataSetChanged();
    }

    /* renamed from: e */
    public void m44078e() {
        this.f39311b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public String m44079g() {
        return this.f39315f;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f39311b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f39311b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        d dVar;
        if (convertView == null) {
            dVar = new d();
            viewInflate = this.f39312c.inflate(C8207R.layout.content_center_resource_item, (ViewGroup) null);
            dVar.f39332a = (CircleImageView) viewInflate.findViewById(C8207R.id.ivResourceLogo);
            dVar.f39333b = (TextView) viewInflate.findViewById(C8207R.id.tvResourceName);
            dVar.f39335d = (ImageView) viewInflate.findViewById(C8207R.id.ibtnAdd);
            dVar.f39334c = (TextView) viewInflate.findViewById(C8207R.id.tvDescription);
            dVar.f39337f = (CircleImageView) viewInflate.findViewById(C8207R.id.iCover);
            dVar.f39336e = (LinearLayout) viewInflate.findViewById(C8207R.id.resourceLayout);
            dVar.f39341j = (RelativeLayout) viewInflate.findViewById(C8207R.id.item_space);
            dVar.f39338g = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAppInfoLogo);
            dVar.f39339h = viewInflate.findViewById(C8207R.id.list_line);
            dVar.f39340i = viewInflate.findViewById(C8207R.id.list_line_app);
            viewInflate.setTag(dVar);
        } else {
            viewInflate = convertView;
            dVar = (d) convertView.getTag();
        }
        IResourceInfo iResourceInfo = this.f39311b.get(position);
        if (iResourceInfo instanceof RssCataInfo) {
            m44085m((RssCataInfo) iResourceInfo, dVar);
            return viewInflate;
        }
        if (iResourceInfo instanceof RssChannelInfo) {
            m44086n((RssChannelInfo) iResourceInfo, dVar);
            return viewInflate;
        }
        if (iResourceInfo instanceof AppInfo) {
            m44083k((AppInfo) iResourceInfo, dVar, position);
        }
        return viewInflate;
    }

    /* renamed from: h */
    public C41951d m44080h() {
        return this.f39313d;
    }

    /* renamed from: i */
    public List<IResourceInfo> m44081i() {
        return this.f39311b;
    }

    /* renamed from: j */
    public c m44082j() {
        return this.f39314e;
    }

    /* renamed from: k */
    public void m44083k(AppInfo appInfo, final d viewHolder, int position) {
        viewHolder.f39336e.setBackgroundResource(C8207R.color.white);
        viewHolder.f39337f.setVisibility(8);
        viewHolder.f39335d.setVisibility(0);
        viewHolder.f39332a.setVisibility(8);
        viewHolder.f39338g.setVisibility(0);
        viewHolder.f39340i.setVisibility(0);
        viewHolder.f39339h.setVisibility(8);
        viewHolder.f39334c.setVisibility(8);
        Bitmap bitmapM105612q = this.f39316g.m105612q(C3030c.m4694c(appInfo.getLogoUrl()));
        viewHolder.f39333b.setText(appInfo.getName());
        m44088p(viewHolder.f39338g, bitmapM105612q, "icon_logo_app", C8207R.drawable.home_icon_default);
        viewHolder.f39335d.setOnClickListener(new b(appInfo));
        if (position == getCount() - 1) {
            viewHolder.f39340i.setVisibility(8);
        }
        if (appInfo.isAdded()) {
            viewHolder.f39341j.setVisibility(8);
            viewHolder.f39335d.setImageResource(C8207R.drawable.channel_btn_unadd);
            viewHolder.f39335d.setPadding(0, 0, (int) C6514d.m23592a(this.f39310a, 12.0f), 0);
        } else {
            viewHolder.f39341j.setVisibility(8);
            viewHolder.f39335d.setImageResource(C8207R.drawable.channel_btn_add);
            viewHolder.f39335d.setPadding(0, 0, (int) C6514d.m23592a(this.f39310a, 12.0f), 0);
        }
    }

    /* renamed from: l */
    public void m44084l(String cataId) {
        this.f39315f = cataId;
    }

    /* renamed from: m */
    public final void m44085m(RssCataInfo cataInfo, final d viewHolder) {
        viewHolder.f39336e.setBackgroundResource(C8207R.color.white);
        viewHolder.f39341j.setVisibility(0);
        viewHolder.f39335d.setImageResource(C8207R.drawable.right_arrow);
        viewHolder.f39332a.setVisibility(8);
        viewHolder.f39338g.setVisibility(8);
        viewHolder.f39340i.setVisibility(8);
        viewHolder.f39339h.setVisibility(0);
        viewHolder.f39332a.setImageResource(R.color.transparent);
        viewHolder.f39337f.setVisibility(0);
        this.f39316g.m105607l(cataInfo.getCover(), new a(viewHolder));
        viewHolder.f39334c.setVisibility(0);
        viewHolder.f39333b.setText(cataInfo.getCataName());
        viewHolder.f39334c.setText(cataInfo.getIntro());
    }

    /* renamed from: n */
    public final void m44086n(final RssChannelInfo channelInfo, d viewHolder) {
        viewHolder.f39336e.setBackgroundResource(C8207R.color.white);
        viewHolder.f39341j.setVisibility(8);
        viewHolder.f39337f.setVisibility(8);
        viewHolder.f39335d.setVisibility(0);
        viewHolder.f39335d.setImageResource(C8207R.drawable.channel_btn_add);
        viewHolder.f39332a.setVisibility(0);
        viewHolder.f39338g.setVisibility(8);
        viewHolder.f39340i.setVisibility(8);
        viewHolder.f39339h.setVisibility(0);
        viewHolder.f39334c.setVisibility(8);
        Bitmap bitmapM105612q = this.f39316g.m105612q(C3030c.m4694c(channelInfo.getLogoUrl()));
        viewHolder.f39333b.setText(channelInfo.getChannel());
        m44088p(viewHolder.f39332a, bitmapM105612q, "icon_logo_rss", R.color.transparent);
        if (channelInfo.getAddState() == 2) {
            viewHolder.f39335d.setImageResource(C8207R.drawable.channel_btn_unadd);
        } else {
            viewHolder.f39335d.setImageResource(C8207R.drawable.channel_btn_add);
        }
        viewHolder.f39335d.setOnClickListener(new b(channelInfo));
    }

    /* renamed from: o */
    public void m44087o(C41951d collectionsDao) {
        this.f39313d = collectionsDao;
    }

    /* renamed from: p */
    public final void m44088p(CircleImageView view, Bitmap bmp, String name, int channelDefaultIcon) {
        if (bmp != null) {
            view.setImageBitmap(bmp);
        } else {
            view.setImageResource(channelDefaultIcon);
        }
    }

    /* renamed from: q */
    public void m44089q(c subscriptionListener) {
        this.f39314e = subscriptionListener;
    }

    public C11484a(Activity context, List<IResourceInfo> resources) {
        this.f39310a = context;
        this.f39311b = resources;
        this.f39312c = LayoutInflater.from(context);
    }

    /* renamed from: f */
    public static int m44076f(Context context, float dpValue) {
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
