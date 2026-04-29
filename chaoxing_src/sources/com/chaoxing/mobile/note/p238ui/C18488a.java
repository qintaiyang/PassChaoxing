package com.chaoxing.mobile.note.p238ui;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.bean.VideoDirBean;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18488a extends BaseAdapter {

    /* renamed from: a */
    public List<VideoDirBean> f66533a;

    /* renamed from: b */
    public ImageView f66534b;

    /* renamed from: c */
    public TextView f66535c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.a$a */
    public class a {

        /* renamed from: a */
        public ImageView f66536a;

        /* renamed from: b */
        public TextView f66537b;

        public a(View view) {
            this.f66536a = (ImageView) view.findViewById(C8207R.id.ivCover);
            this.f66537b = (TextView) view.findViewById(C8207R.id.tvName);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<VideoDirBean> list = this.f66533a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f66533a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_all_video_dir, (ViewGroup) null);
            convertView.setTag(new a(convertView));
        }
        m72508a((VideoDirBean) getItem(position), (a) convertView.getTag());
        return convertView;
    }

    public C18488a(List<VideoDirBean> listData) {
        this.f66533a = listData;
    }

    /* renamed from: a */
    public final void m72508a(VideoDirBean videoDirBean, a holder) {
        holder.f66537b.setText(videoDirBean.getDir().getName() + "(" + videoDirBean.getVideoList().size() + ")");
        m72509b(holder.f66536a, videoDirBean.getVideoList().get(0));
    }

    /* renamed from: b */
    public final void m72509b(ImageView ivCover, File video) {
        ComponentCallbacks2C5403c.m17354E(ivCover.getContext()).mo17592t().mo17509k(Uri.fromFile(new File(video.getPath()))).m17547m1(ivCover);
    }
}
