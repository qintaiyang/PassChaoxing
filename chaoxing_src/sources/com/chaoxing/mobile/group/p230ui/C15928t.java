package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.common.AlbumBucket;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.nostra13.universalimageloader.core.download.ImageDownloader;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15928t extends BaseAdapter {

    /* renamed from: b */
    public Context f56600b;

    /* renamed from: d */
    public List<AlbumBucket> f56602d;

    /* renamed from: a */
    public final String f56599a = getClass().getSimpleName();

    /* renamed from: c */
    public DisplayMetrics f56601c = new DisplayMetrics();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.t$b */
    public class b {

        /* renamed from: a */
        public ImageView f56603a;

        /* renamed from: b */
        public ImageView f56604b;

        /* renamed from: c */
        public TextView f56605c;

        /* renamed from: d */
        public TextView f56606d;

        public b() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f56600b).inflate(C8207R.layout.plugin_camera_select_folder, (ViewGroup) null);
            bVar = new b();
            bVar.f56603a = (ImageView) convertView.findViewById(C8207R.id.ivFolderCover);
            bVar.f56605c = (TextView) convertView.findViewById(C8207R.id.folderName);
            bVar.f56606d = (TextView) convertView.findViewById(C8207R.id.filenum);
            bVar.f56603a.setAdjustViewBounds(true);
            bVar.f56603a.setScaleType(ImageView.ScaleType.FIT_XY);
            bVar.f56604b = (ImageView) convertView.findViewById(C8207R.id.selected_tip);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        AlbumBucket albumBucket = this.f56602d.get(position);
        String str = "";
        if (albumBucket != null) {
            List<AlbumItem> imageList = albumBucket.getImageList();
            String mediaPath = (imageList == null || imageList.isEmpty()) ? "android_hybrid_camera_default" : imageList.get(imageList.size() - 1).getMediaPath();
            bVar.f56605c.setText(albumBucket.getBucketName());
            bVar.f56606d.setText("" + albumBucket.getCount());
            str = mediaPath;
        }
        if (AlbumFragment.f50308T == position) {
            bVar.f56604b.setVisibility(0);
        } else {
            bVar.f56604b.setVisibility(8);
        }
        if (C26117w.m106865q(str)) {
            bVar.f56603a.setImageResource(C8207R.drawable.plugin_camera_no_pictures);
            return convertView;
        }
        ComponentCallbacks2C5403c.m17354E(this.f56600b).load(ImageDownloader.Scheme.FILE.wrap(str)).m17547m1(bVar.f56603a);
        return convertView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<AlbumBucket> list = this.f56602d;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f56602d.size();
    }

    public C15928t(Context context, List<AlbumBucket> contentList) {
        this.f56600b = context;
        ((Activity) this.f56600b).getWindowManager().getDefaultDisplay().getMetrics(this.f56601c);
        this.f56602d = contentList;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return Integer.valueOf(position);
    }
}
