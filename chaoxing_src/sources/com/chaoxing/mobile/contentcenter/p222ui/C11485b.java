package com.chaoxing.mobile.contentcenter.p222ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.C21248r;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.loader.Result;
import com.fanzhou.p295ui.AbstractC26085a;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1126yl.C41647c;
import p1161zl.C41950c;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.contentcenter.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11485b extends AbstractC26085a<RssChannelInfo> {

    /* renamed from: d */
    public C25836a f39343d;

    /* renamed from: e */
    public C41951d f39344e;

    /* renamed from: f */
    public boolean f39345f;

    /* renamed from: g */
    public e f39346g;

    /* renamed from: h */
    public boolean f39347h;

    /* renamed from: i */
    public boolean f39348i;

    /* renamed from: j */
    public int f39349j;

    /* renamed from: k */
    public int f39350k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.b$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f39351a;

        /* renamed from: b */
        public final /* synthetic */ RssChannelInfo f39352b;

        /* renamed from: c */
        public final /* synthetic */ ImageButton f39353c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.contentcenter.ui.b$a$a, reason: collision with other inner class name */
        public class C42089a implements C21593y.m {
            public C42089a() {
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (((Activity) C11485b.this.f100181a).isFinishing()) {
                    return;
                }
                C6518a.m23606k(C11485b.this.f100181a, result.getMessage()).m23623s();
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
                a.this.f39352b.setAddState(0);
                a.this.f39353c.setImageResource(C8207R.drawable.channel_btn_add);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.contentcenter.ui.b$a$b */
        public class b implements DialogC21578r.h {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.contentcenter.ui.b$a$b$a, reason: collision with other inner class name */
            public class C42090a extends C26058b {

                /* renamed from: a */
                public final /* synthetic */ long f39357a;

                public C42090a(final long val$folderId) {
                    this.f39357a = val$folderId;
                }

                @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
                public void onPostExecute(Object obj) {
                    if (C11485b.this.f100181a != null) {
                        C6518a.m23605j(C11485b.this.f100181a, C8207R.string.add_subscription_success).m23623s();
                    }
                    if (C11485b.this.f39346g != null) {
                        C11485b.this.f39346g.mo43947B0(a.this.f39352b, this.f39357a);
                    }
                }
            }

            public b() {
            }

            @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
            /* renamed from: a */
            public void mo44002a(final long folderId, Resource folder) {
                a.this.f39352b.setAddState(2);
                a.this.f39353c.setImageResource(C8207R.drawable.channel_btn_unadd);
                C41647c c41647c = new C41647c(C11485b.this.f100181a, C11485b.this.f39344e);
                c41647c.mo890t(new C42090a(folderId));
                c41647c.m106457g(a.this.f39352b);
            }
        }

        public a(final Resource val$resource, final RssChannelInfo val$channelInfo, final ImageButton val$ibtnAddTmp) {
            this.f39351a = val$resource;
            this.f39352b = val$channelInfo;
            this.f39353c = val$ibtnAddTmp;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f39351a != null) {
                this.f39352b.setAddState(0);
                this.f39353c.setImageResource(C8207R.drawable.channel_btn_add);
                C21593y.m85389o(C11485b.this.f100181a, this.f39351a, new C42089a());
            } else {
                if (this.f39352b.getAddState() == 2) {
                    this.f39352b.setAddState(0);
                    this.f39353c.setImageResource(C8207R.drawable.channel_btn_add);
                    if (C11485b.this.f39344e != null) {
                        C11485b.this.f39344e.m169868c(this.f39352b.getUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
                        if (C11485b.this.f100181a != null) {
                            C6518a.m23605j(C11485b.this.f100181a, C8207R.string.cancel_subscription).m23623s();
                        }
                    }
                    if (C11485b.this.f39346g != null) {
                        C11485b.this.f39346g.mo43948d0(this.f39352b);
                    }
                } else {
                    C21080a c21080a = new C21080a(C11485b.this.f100181a);
                    c21080a.m83132d(new b());
                    c21080a.m83140l();
                }
                C41950c.m169864r(C11485b.this.f100181a, System.currentTimeMillis());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.b$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.b$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f39360a;

        public c(final Resource val$resource) {
            this.f39360a = val$resource;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C11485b.this.m44115t(this.f39360a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.b$d */
    public class d implements C21593y.m {
        public d() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) {
            if (!(C11485b.this.f100181a instanceof Activity) || ((Activity) C11485b.this.f100181a).isFinishing()) {
                return;
            }
            if (result.getStatus() == 1) {
                C6518a.m23606k(C11485b.this.f100181a, "操作成功").m23623s();
            } else {
                C6518a.m23606k(C11485b.this.f100181a, result.getMessage()).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.b$e */
    public interface e {
        /* renamed from: B0 */
        void mo43947B0(RssChannelInfo channelInfo, long folderId);

        /* renamed from: d0 */
        void mo43948d0(RssChannelInfo channelInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.b$f */
    public class f {

        /* renamed from: a */
        public ImageView f39363a;

        /* renamed from: b */
        public TextView f39364b;

        /* renamed from: c */
        public ImageButton f39365c;

        /* renamed from: d */
        public TextView f39366d;

        /* renamed from: e */
        public TextView f39367e;

        public f() {
        }

        public /* synthetic */ f(C11485b c11485b, a aVar) {
            this();
        }
    }

    public C11485b(Context context, List<RssChannelInfo> channelList) {
        super(context, channelList);
        this.f39343d = C25836a.m105597h();
        this.f39345f = false;
        this.f39347h = false;
        this.f39348i = false;
        this.f39349j = 0;
    }

    /* renamed from: A */
    public void m44107A(boolean isAdded) {
        this.f39345f = isAdded;
    }

    /* renamed from: B */
    public void m44108B(int channel) {
        this.f39349j = channel;
    }

    /* renamed from: C */
    public void m44109C(C41951d collectionsDao) {
        this.f39344e = collectionsDao;
    }

    /* renamed from: D */
    public final void m44110D(f viewHolder, Bitmap bmp) {
        if (bmp != null) {
            viewHolder.f39363a.setImageBitmap(bmp);
        } else {
            viewHolder.f39363a.setImageBitmap(null);
        }
    }

    /* renamed from: E */
    public void m44111E(boolean scrolling) {
        this.f39347h = scrolling;
        if (scrolling || !this.f39348i) {
            return;
        }
        notifyDataSetChanged();
    }

    /* renamed from: F */
    public void m44112F(e subscriptionListener) {
        this.f39346g = subscriptionListener;
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        f fVar;
        if (convertView == null || m44118w()) {
            fVar = new f(this, null);
            convertView = this.f100183c.inflate(this.f39350k, (ViewGroup) null);
            fVar.f39363a = (ImageView) convertView.findViewById(C8207R.id.ivRssChannelLogo);
            fVar.f39364b = (TextView) convertView.findViewById(C8207R.id.tvRssChannelName);
            fVar.f39365c = (ImageButton) convertView.findViewById(C8207R.id.ibtnRssChannelAdd);
            fVar.f39366d = (TextView) convertView.findViewById(C8207R.id.tvRssChannelAdded);
            fVar.f39367e = (TextView) convertView.findViewById(C8207R.id.tvVideoOwner);
            convertView.setTag(fVar);
        } else {
            fVar = (f) convertView.getTag();
        }
        RssChannelInfo rssChannelInfo = (RssChannelInfo) this.f100182b.get(position);
        Bitmap bitmapM105612q = this.f39343d.m105612q(C3030c.m4697f(rssChannelInfo.getImgUrl()));
        fVar.f39364b.setText(rssChannelInfo.getChannel());
        if (this.f39349j == 3) {
            fVar.f39363a.setBackgroundResource(C25727R.drawable.default_cover_bg);
            m44110D(fVar, bitmapM105612q);
            fVar.f39367e.setVisibility(0);
            if (C6782k.m24737l(rssChannelInfo.getVideoOwner())) {
                fVar.f39367e.setVisibility(8);
            } else {
                fVar.f39367e.setText("主讲人:" + rssChannelInfo.getVideoOwner());
            }
        }
        Resource resourceM82678D = ResourceClassBridge.m82678D(rssChannelInfo);
        if (resourceM82678D != null) {
            if (C21586v.m85231G(this.f100181a).m85251D(resourceM82678D.getCataid(), resourceM82678D.getKey()) != null) {
                fVar.f39365c.setImageResource(C8207R.drawable.channel_btn_unadd);
                fVar.f39366d.setVisibility(8);
            } else {
                fVar.f39366d.setVisibility(8);
                fVar.f39365c.setImageResource(C8207R.drawable.channel_btn_add);
            }
        } else if (rssChannelInfo.getAddState() == 2) {
            fVar.f39365c.setImageResource(C8207R.drawable.channel_btn_unadd);
            fVar.f39366d.setVisibility(8);
        } else {
            fVar.f39366d.setVisibility(8);
            fVar.f39365c.setImageResource(C8207R.drawable.channel_btn_add);
        }
        ImageButton imageButton = fVar.f39365c;
        imageButton.setOnClickListener(new a(resourceM82678D, rssChannelInfo, imageButton));
        return convertView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        if (this.f39347h) {
            this.f39348i = true;
        } else {
            super.notifyDataSetChanged();
            this.f39348i = false;
        }
    }

    /* renamed from: r */
    public void m44113r(RssChannelInfo channelInfo) {
        this.f100182b.add(channelInfo);
    }

    /* renamed from: s */
    public void m44114s() {
        this.f100182b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: t */
    public final void m44115t(final Resource resource) {
        C21593y.m85393s(this.f100181a, resource, new d());
    }

    /* renamed from: u */
    public int m44116u() {
        return this.f39349j;
    }

    /* renamed from: v */
    public e m44117v() {
        return this.f39346g;
    }

    /* renamed from: w */
    public boolean m44118w() {
        return this.f39345f;
    }

    /* renamed from: x */
    public boolean m44119x() {
        return this.f39347h;
    }

    /* renamed from: y */
    public final void m44120y(final Resource resource, C21248r.a callback) {
        C21248r.m83930a((Activity) this.f100181a, callback);
    }

    /* renamed from: z */
    public final void m44121z(final Resource resource) {
        CustomerDialog customerDialog = new CustomerDialog(this.f100181a);
        String string = this.f100181a.getString(C8207R.string.something_xuexitong_isremoveclloction, "(>﹏<)");
        if (C26117w.m106852d(resource.getCataid(), "100000001") && C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
            string = this.f100181a.getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)");
        }
        customerDialog.m24858C(string);
        customerDialog.m24864I(this.f100181a.getString(C8207R.string.something_xuexitong_cancle), new b());
        customerDialog.m24869N(this.f100181a.getString(C8207R.string.something_xuexitong_ok), new c(resource));
        customerDialog.show();
    }

    public C11485b(Context context, List<RssChannelInfo> dataList, int layoutId) {
        super(context, dataList);
        this.f39343d = C25836a.m105597h();
        this.f39345f = false;
        this.f39347h = false;
        this.f39348i = false;
        this.f39349j = 0;
        this.f39350k = layoutId;
    }
}
