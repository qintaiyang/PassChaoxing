package com.chaoxing.mobile.contentcenter.newspaper.p221ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1126yl.C41647c;
import p1135yv.C41778e;
import p1135yv.C41783j;
import p1161zl.C41950c;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11458a extends BaseAdapter {

    /* renamed from: a */
    public Context f39137a;

    /* renamed from: b */
    public List<RssChannelInfo> f39138b;

    /* renamed from: c */
    public int f39139c;

    /* renamed from: d */
    public LayoutInflater f39140d;

    /* renamed from: e */
    public C25836a f39141e;

    /* renamed from: f */
    public C41951d f39142f;

    /* renamed from: g */
    public boolean f39143g;

    /* renamed from: h */
    public d f39144h;

    /* renamed from: i */
    public int f39145i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RssChannelInfo f39146a;

        /* renamed from: b */
        public final /* synthetic */ ImageButton f39147b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.a$a$a, reason: collision with other inner class name */
        public class C42083a implements DialogC21578r.h {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.a$a$a$a, reason: collision with other inner class name */
            public class C42084a extends C26058b {

                /* renamed from: a */
                public final /* synthetic */ long f39150a;

                public C42084a(final long val$folderId) {
                    this.f39150a = val$folderId;
                }

                @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
                public void onPostExecute(Object obj) {
                    a.this.f39146a.setAddState(2);
                    a.this.f39147b.setImageResource(C8207R.drawable.channel_btn_unadd);
                    if (C11458a.this.f39137a != null) {
                        C6518a.m23605j(C11458a.this.f39137a, C8207R.string.add_subscription_success).m23623s();
                    }
                    if (C11458a.this.f39144h != null) {
                        C11458a.this.f39144h.mo43973B0(a.this.f39146a, this.f39150a);
                    }
                }
            }

            public C42083a() {
            }

            @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
            /* renamed from: a */
            public void mo44002a(final long folderId, Resource folder) {
                C41647c c41647c = new C41647c(C11458a.this.f39137a, C11458a.this.f39142f);
                c41647c.mo890t(new C42084a(folderId));
                c41647c.m106456f(a.this.f39146a);
            }
        }

        public a(final RssChannelInfo val$channelInfo, final ImageButton val$ibtnAddTmp) {
            this.f39146a = val$channelInfo;
            this.f39147b = val$ibtnAddTmp;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f39146a.getAddState() == 2) {
                this.f39146a.setAddState(0);
                this.f39147b.setImageResource(C8207R.drawable.channel_btn_add);
                if (C11458a.this.f39142f != null) {
                    C11458a.this.f39142f.m169868c(this.f39146a.getUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
                    if (C11458a.this.f39137a != null) {
                        C6518a.m23605j(C11458a.this.f39137a, C8207R.string.cancel_subscription).m23623s();
                    }
                }
                if (C11458a.this.f39144h != null) {
                    C11458a.this.f39144h.mo43974d0(this.f39146a);
                }
            } else {
                C21080a c21080a = new C21080a(C11458a.this.f39137a);
                c21080a.m83132d(new C42083a());
                c21080a.m83140l();
            }
            C41950c.m169864r(C11458a.this.f39137a, System.currentTimeMillis());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.a$b */
    public class b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f39152a;

        public b(final String val$path) {
            this.f39152a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f39152a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.a$c */
    public class c extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f39154a;

        public c(final String val$path) {
            this.f39154a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f39154a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.a$d */
    public interface d {
        /* renamed from: B0 */
        void mo43973B0(RssChannelInfo channelInfo, long folderId);

        /* renamed from: d0 */
        void mo43974d0(RssChannelInfo channelInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.a$e */
    public class e {

        /* renamed from: a */
        public ImageView f39156a;

        /* renamed from: b */
        public TextView f39157b;

        /* renamed from: c */
        public ImageButton f39158c;

        /* renamed from: d */
        public TextView f39159d;

        public e() {
        }

        public /* synthetic */ e(C11458a c11458a, a aVar) {
            this();
        }
    }

    public C11458a(Context context, List<RssChannelInfo> channelList) {
        this(context, channelList, C8207R.layout.rss_channel_big_list_item);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        e eVar;
        a aVar = null;
        if (convertView == null || m43997h()) {
            eVar = new e(this, aVar);
            convertView = this.f39140d.inflate(this.f39139c, (ViewGroup) null);
            eVar.f39156a = (ImageView) convertView.findViewById(C8207R.id.ivRssChannelLogo);
            eVar.f39157b = (TextView) convertView.findViewById(C8207R.id.tvRssChannelName);
            eVar.f39158c = (ImageButton) convertView.findViewById(C8207R.id.ibtnRssChannelAdd);
            eVar.f39159d = (TextView) convertView.findViewById(C8207R.id.tvRssChannelAdded);
            convertView.setTag(eVar);
        } else {
            eVar = (e) convertView.getTag();
        }
        RssChannelInfo rssChannelInfo = this.f39138b.get(position);
        if (m43995f(rssChannelInfo) == null) {
            eVar.f39156a.setImageDrawable(null);
        } else {
            eVar.f39156a.setImageBitmap(m43995f(rssChannelInfo));
        }
        eVar.f39157b.setText(rssChannelInfo.getChannel());
        if (rssChannelInfo.getAddState() == 2) {
            eVar.f39158c.setImageResource(C8207R.drawable.channel_btn_unadd);
            eVar.f39159d.setVisibility(8);
        } else {
            eVar.f39159d.setVisibility(8);
            eVar.f39158c.setImageResource(C8207R.drawable.channel_btn_add);
        }
        ImageButton imageButton = eVar.f39158c;
        imageButton.setOnClickListener(new a(rssChannelInfo, imageButton));
        return convertView;
    }

    public C11458a(Context context, List<RssChannelInfo> channelList, int layoutId) {
        this.f39141e = C25836a.m105597h();
        this.f39143g = false;
        this.f39137a = context;
        this.f39138b = channelList;
        this.f39139c = layoutId;
        this.f39140d = LayoutInflater.from(context);
    }

    /* renamed from: d */
    public void m43993d(RssChannelInfo channelInfo) {
        this.f39138b.add(channelInfo);
    }

    /* renamed from: e */
    public void m43994e() {
        this.f39138b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: f */
    public final Bitmap m43995f(final RssChannelInfo channelInfo) {
        if (this.f39145i <= 1) {
            String strM4694c = C3030c.m4694c(channelInfo.getImgUrl());
            Bitmap bitmapM105612q = this.f39141e.m105612q(strM4694c);
            if (bitmapM105612q == null) {
                this.f39141e.m105607l(channelInfo.getImgUrl(), new c(strM4694c));
            }
            return bitmapM105612q;
        }
        String strM4697f = C3030c.m4697f(channelInfo.getImgUrl());
        Bitmap bitmapM105612q2 = this.f39141e.m105612q(strM4697f);
        if (bitmapM105612q2 != null) {
            C41778e c41778e = new C41778e(bitmapM105612q2.getWidth(), bitmapM105612q2.getHeight());
            c41778e.m169036e(this.f39145i);
            bitmapM105612q2 = this.f39141e.m105614s(strM4697f, c41778e);
        }
        if (bitmapM105612q2 == null) {
            this.f39141e.m105607l(channelInfo.getImgUrl(), new b(strM4697f));
        }
        return bitmapM105612q2;
    }

    /* renamed from: g */
    public d m43996g() {
        return this.f39144h;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f39138b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f39138b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    /* renamed from: h */
    public boolean m43997h() {
        return this.f39143g;
    }

    /* renamed from: i */
    public void m43998i(boolean isAdded) {
        this.f39143g = isAdded;
    }

    /* renamed from: j */
    public void m43999j(int scaled) {
        this.f39145i = scaled;
    }

    /* renamed from: k */
    public void m44000k(C41951d collectionsDao) {
        this.f39142f = collectionsDao;
    }

    /* renamed from: l */
    public void m44001l(d subscriptionListener) {
        this.f39144h = subscriptionListener;
    }
}
