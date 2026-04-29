package com.chaoxing.mobile.contentcenter.newspaper.p221ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import java.util.List;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11460c extends BaseAdapter {

    /* renamed from: a */
    public List<RssChannelInfo> f39187a;

    /* renamed from: b */
    public LayoutInflater f39188b;

    /* renamed from: c */
    public C25836a f39189c = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.c$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ b f39190a;

        /* renamed from: b */
        public final /* synthetic */ String f39191b;

        public a(final b val$holder, final String val$path) {
            this.f39190a = val$holder;
            this.f39191b = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                this.f39190a.f39193a.setImageBitmap(loadedImage);
                C26119y.m106935m0(loadedImage, this.f39191b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.c$b */
    public class b {

        /* renamed from: a */
        public ImageView f39193a;

        /* renamed from: b */
        public TextView f39194b;

        public b() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public final void m44013a(final b holder, int position) {
        RssChannelInfo rssChannelInfo = this.f39187a.get(position);
        holder.f39194b.setText(rssChannelInfo.getChannel());
        holder.f39193a.setTag(rssChannelInfo.getImgUrl());
        String strM4697f = C3030c.m4697f(rssChannelInfo.getImgUrl());
        Bitmap bitmapM105612q = this.f39189c.m105612q(strM4697f);
        if (bitmapM105612q != null) {
            holder.f39193a.setImageBitmap(bitmapM105612q);
        } else {
            this.f39189c.m105607l(rssChannelInfo.getImgUrl(), new a(holder, strM4697f));
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f39187a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f39187a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = this.f39188b.inflate(C8207R.layout.np_recomment_fragment_layout, (ViewGroup) null);
            bVar = new b();
            bVar.f39193a = (ImageView) convertView.findViewById(C8207R.id.ivCover);
            bVar.f39194b = (TextView) convertView.findViewById(C8207R.id.tvName);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        m44013a(bVar, position);
        return convertView;
    }

    public C11460c(Context context, List<RssChannelInfo> dataList) {
        this.f39187a = dataList;
        this.f39188b = LayoutInflater.from(context);
    }
}
