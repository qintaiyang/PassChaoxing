package com.chaoxing.mobile.main.subscribemarket.p234ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.p295ui.AbstractC26085a;
import com.fanzhou.task.C26058b;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1126yl.C41647c;
import p1161zl.C41950c;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17010a extends AbstractC26085a<RssChannelInfo> {

    /* renamed from: d */
    public C25836a f60619d;

    /* renamed from: e */
    public C41951d f60620e;

    /* renamed from: f */
    public boolean f60621f;

    /* renamed from: g */
    public b f60622g;

    /* renamed from: h */
    public boolean f60623h;

    /* renamed from: i */
    public boolean f60624i;

    /* renamed from: j */
    public int f60625j;

    /* renamed from: k */
    public int f60626k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RssChannelInfo f60627a;

        /* renamed from: b */
        public final /* synthetic */ ImageButton f60628b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.a$a$a, reason: collision with other inner class name */
        public class C42111a extends C26058b {
            public C42111a() {
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                if (C17010a.this.f60622g != null) {
                    C17010a.this.f60622g.mo65916m8(a.this.f60627a);
                }
            }
        }

        public a(final RssChannelInfo val$channelInfo, final ImageButton val$ibtnAddTmp) {
            this.f60627a = val$channelInfo;
            this.f60628b = val$ibtnAddTmp;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f60627a.getAddState() == 2) {
                this.f60627a.setAddState(0);
                this.f60628b.setImageResource(C8207R.drawable.channel_btn_add);
                if (C17010a.this.f60620e != null) {
                    C17010a.this.f60620e.m169868c(this.f60627a.getUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
                }
                if (C17010a.this.f60622g != null) {
                    C17010a.this.f60622g.mo65915d0(this.f60627a);
                }
            } else {
                this.f60627a.setAddState(2);
                this.f60628b.setImageResource(C8207R.drawable.channel_btn_unadd);
                C41647c c41647c = new C41647c(C17010a.this.f100181a, C17010a.this.f60620e);
                c41647c.mo890t(new C42111a());
                c41647c.m106457g(this.f60627a);
            }
            C41950c.m169864r(C17010a.this.f100181a, System.currentTimeMillis());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.a$b */
    public interface b {
        /* renamed from: d0 */
        void mo65915d0(RssChannelInfo channelInfo);

        /* renamed from: m8 */
        void mo65916m8(RssChannelInfo channelInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.a$c */
    public class c {

        /* renamed from: a */
        public CircleImageView f60631a;

        /* renamed from: b */
        public TextView f60632b;

        /* renamed from: c */
        public ImageButton f60633c;

        /* renamed from: d */
        public TextView f60634d;

        /* renamed from: e */
        public TextView f60635e;

        public c() {
        }

        public /* synthetic */ c(C17010a c17010a, a aVar) {
            this();
        }
    }

    public C17010a(Context context, List<RssChannelInfo> channelList) {
        super(context, channelList);
        this.f60619d = C25836a.m105597h();
        this.f60621f = false;
        this.f60623h = false;
        this.f60624i = false;
        this.f60625j = 0;
    }

    /* renamed from: e */
    public void m65924e(RssChannelInfo channelInfo) {
        this.f100182b.add(channelInfo);
    }

    /* renamed from: f */
    public void m65925f() {
        this.f100182b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public int m65926g() {
        return this.f60625j;
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null || m65928i()) {
            cVar = new c(this, null);
            convertView = this.f100183c.inflate(this.f60626k, (ViewGroup) null);
            cVar.f60631a = (CircleImageView) convertView.findViewById(C8207R.id.ivRssChannelLogo);
            cVar.f60632b = (TextView) convertView.findViewById(C8207R.id.tvRssChannelName);
            cVar.f60633c = (ImageButton) convertView.findViewById(C8207R.id.ibtnRssChannelAdd);
            cVar.f60634d = (TextView) convertView.findViewById(C8207R.id.tvRssChannelAdded);
            cVar.f60635e = (TextView) convertView.findViewById(C8207R.id.tvVideoOwner);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        RssChannelInfo rssChannelInfo = (RssChannelInfo) this.f100182b.get(position);
        Bitmap bitmapM105612q = this.f60619d.m105612q(C3030c.m4697f(rssChannelInfo.getLogoUrl()));
        cVar.f60632b.setText(rssChannelInfo.getChannel());
        cVar.f60631a.setBackgroundResource(C25727R.drawable.default_cover_bg);
        m65933n(cVar, bitmapM105612q);
        cVar.f60635e.setVisibility(0);
        if (C6782k.m24737l(rssChannelInfo.getVideoOwner())) {
            cVar.f60635e.setVisibility(8);
        } else {
            cVar.f60635e.setText("主讲人:" + rssChannelInfo.getVideoOwner());
        }
        if (rssChannelInfo.getAddState() == 2) {
            cVar.f60633c.setImageResource(C8207R.drawable.channel_btn_unadd);
            cVar.f60634d.setVisibility(8);
        } else {
            cVar.f60634d.setVisibility(8);
            cVar.f60633c.setImageResource(C8207R.drawable.channel_btn_add);
        }
        ImageButton imageButton = cVar.f60633c;
        imageButton.setOnClickListener(new a(rssChannelInfo, imageButton));
        return convertView;
    }

    /* renamed from: h */
    public b m65927h() {
        return this.f60622g;
    }

    /* renamed from: i */
    public boolean m65928i() {
        return this.f60621f;
    }

    /* renamed from: j */
    public boolean m65929j() {
        return this.f60623h;
    }

    /* renamed from: k */
    public void m65930k(boolean isAdded) {
        this.f60621f = isAdded;
    }

    /* renamed from: l */
    public void m65931l(int channel) {
        this.f60625j = channel;
    }

    /* renamed from: m */
    public void m65932m(C41951d collectionsDao) {
        this.f60620e = collectionsDao;
    }

    /* renamed from: n */
    public final void m65933n(c viewHolder, Bitmap bmp) {
        if (bmp != null) {
            viewHolder.f60631a.setImageBitmap(bmp);
        } else {
            viewHolder.f60631a.setImageBitmap(null);
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        if (this.f60623h) {
            this.f60624i = true;
        } else {
            super.notifyDataSetChanged();
            this.f60624i = false;
        }
    }

    /* renamed from: o */
    public void m65934o(boolean scrolling) {
        this.f60623h = scrolling;
        if (scrolling || !this.f60624i) {
            return;
        }
        notifyDataSetChanged();
    }

    /* renamed from: p */
    public void m65935p(b subscriptionListener) {
        this.f60622g = subscriptionListener;
    }

    public C17010a(Context context, List<RssChannelInfo> dataList, int layoutId) {
        super(context, dataList);
        this.f60619d = C25836a.m105597h();
        this.f60621f = false;
        this.f60623h = false;
        this.f60624i = false;
        this.f60625j = 0;
        this.f60626k = layoutId;
    }
}
