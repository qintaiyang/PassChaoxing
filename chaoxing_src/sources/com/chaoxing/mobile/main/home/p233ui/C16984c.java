package com.chaoxing.mobile.main.home.p233ui;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.main.home.p233ui.C16986e;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.util.List;
import p1126yl.C41650f;
import p1126yl.C41659o;
import p1135yv.C41783j;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.home.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16984c extends C16986e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.c$a */
    public class a extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ RssChannelInfo f60451a;

        public a(final RssChannelInfo val$channelInfo) {
            this.f60451a = val$channelInfo;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj instanceof C41659o) {
                C41659o c41659o = (C41659o) obj;
                if (!C26117w.m106852d(this.f60451a.getImgUrl(), c41659o.m168753c())) {
                    this.f60451a.setImgUrl(c41659o.m168753c());
                    C41951d c41951dM169865o = C41951d.m169865o(C16984c.this.f60465i);
                    RssCollectionsInfo rssCollectionsInfoM169881q = c41951dM169865o.m169881q(this.f60451a.getUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
                    rssCollectionsInfoM169881q.setCover(c41659o.m168753c());
                    c41951dM169865o.m169888x(rssCollectionsInfoM169881q);
                }
                C16984c.this.m65854q(c41659o.m168753c());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.c$b */
    public class b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f60453a;

        public b(final String val$url) {
            this.f60453a = val$url;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, C3030c.m4694c(this.f60453a));
                C16984c.this.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.c$c */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int action = event.getAction();
            C16986e.f fVar = (C16986e.f) v11.getTag();
            if (action == 0) {
                fVar.f60473b.setImageDrawable(new ColorDrawable(Integer.MIN_VALUE));
                return false;
            }
            if (action == 1 || action == 3) {
                fVar.f60473b.setImageResource(R.color.transparent);
                return false;
            }
            return false;
        }
    }

    public C16984c(Context context, List<IResourceInfo> channelList) {
        super(context, channelList, C8207R.layout.rss_item);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: g */
    public Bitmap mo65853g(IResourceInfo resourceInfo) {
        Bitmap bitmapM105612q = null;
        if (resourceInfo instanceof RssChannelInfo) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) resourceInfo;
            if (!C26117w.m106867s(rssChannelInfo.getImgUrl())) {
                bitmapM105612q = this.f60459c.m105612q(C3030c.m4694c(rssChannelInfo.getImgUrl()));
            }
            if (bitmapM105612q == null) {
                if (C26117w.m106865q(rssChannelInfo.getImgUrl())) {
                    C41650f c41650f = new C41650f();
                    c41650f.mo890t(new a(rssChannelInfo));
                    c41650f.m106456f(rssChannelInfo.getUuid());
                    return bitmapM105612q;
                }
                m65854q(rssChannelInfo.getImgUrl());
            }
        }
        return bitmapM105612q;
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: h */
    public void mo65843h(C16986e.f viewHolder) {
        viewHolder.f60474c.setText("");
        viewHolder.f60474c.setBackgroundResource(R.color.transparent);
        viewHolder.f60473b.setBackgroundResource(R.color.transparent);
        viewHolder.f60472a.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        viewHolder.f60472a.setImageResource(C25727R.drawable.bookshelf_add);
        viewHolder.f60472a.setBackgroundResource(C25727R.drawable.bookshelf_add_bg_xml);
        viewHolder.f60477f.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: j */
    public void mo65851j(C16986e.f viewHolder, Bitmap bmp) {
        viewHolder.f60472a.setScaleType(ImageView.ScaleType.CENTER_CROP);
        viewHolder.f60472a.setBackgroundResource(C25727R.drawable.default_cover_bg);
        if (this.f60460d) {
            viewHolder.f60477f.setVisibility(0);
        } else {
            viewHolder.f60477f.setVisibility(8);
        }
        if (bmp != null) {
            viewHolder.f60472a.setImageBitmap(bmp);
        } else {
            viewHolder.f60472a.setImageBitmap(null);
        }
        viewHolder.f60473b.setBackgroundResource(R.color.transparent);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: o */
    public void mo65846o(View convertView) {
        convertView.setOnTouchListener(new c());
    }

    /* renamed from: q */
    public final void m65854q(final String url) {
        this.f60459c.m105604i(url, null, new b(url));
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e
    /* renamed from: e */
    public void mo65842e(View convertView, C16986e.f viewHolder) {
        super.mo65842e(convertView, viewHolder);
    }
}
