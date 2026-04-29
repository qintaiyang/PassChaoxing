package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import java.io.File;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26024o extends BaseAdapter {

    /* renamed from: f */
    public static final int f99855f = 1026561;

    /* renamed from: g */
    public static final String f99856g = "o";

    /* renamed from: a */
    public List<Map<String, Object>> f99857a;

    /* renamed from: b */
    public LayoutInflater f99858b;

    /* renamed from: c */
    public int f99859c;

    /* renamed from: d */
    public Context f99860d;

    /* renamed from: e */
    public C25836a f99861e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.o$a */
    public final class a {

        /* renamed from: a */
        public ImageView f99862a;

        /* renamed from: b */
        public TextView f99863b;

        /* renamed from: c */
        public TextView f99864c;

        public a() {
        }
    }

    public C26024o(Context context, List<Map<String, Object>> list) {
        this.f99861e = C25836a.m105597h();
        this.f99857a = list;
        this.f99858b = LayoutInflater.from(context);
        this.f99859c = C25727R.layout.video_search_result_list_item;
        this.f99860d = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0061  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m106272a(int position, a listItemView) {
        Bitmap bitmapM105608m;
        VideoSeriesInfo videoSeriesInfo = (VideoSeriesInfo) this.f99857a.get(position).get("videoInfo");
        if (videoSeriesInfo == null) {
            return;
        }
        listItemView.f99863b.setText(videoSeriesInfo.getTitle());
        listItemView.f99864c.setText("主讲人：" + videoSeriesInfo.getKeySpeaker());
        String strM4701j = C3030c.m4701j(videoSeriesInfo.getSerid());
        if (!C26117w.m106865q(strM4701j)) {
            File file = new File(strM4701j);
            bitmapM105608m = file.exists() ? this.f99861e.m105608m(Uri.fromFile(file).toString()) : null;
        }
        if (bitmapM105608m != null) {
            listItemView.f99862a.setImageBitmap(bitmapM105608m);
            listItemView.f99862a.setBackgroundResource(C25727R.drawable.video_cover_bg);
        } else {
            listItemView.f99862a.setBackgroundResource(C25727R.drawable.video_loading_cover);
            listItemView.f99862a.setImageDrawable(null);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f99857a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f99857a.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f99858b.inflate(this.f99859c, (ViewGroup) null);
            aVar.f99862a = (ImageView) viewInflate.findViewById(C25727R.id.ivSearchRstCover);
            aVar.f99863b = (TextView) viewInflate.findViewById(C25727R.id.tvSearchRstTitle);
            aVar.f99864c = (TextView) viewInflate.findViewById(C25727R.id.tvSearchRstAuthor);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        m106272a(position, aVar);
        return viewInflate;
    }

    public C26024o(Context context, List<Map<String, Object>> list, int layoutRes) {
        this.f99861e = C25836a.m105597h();
        this.f99857a = list;
        this.f99858b = LayoutInflater.from(context);
        this.f99859c = layoutRes;
        this.f99860d = context;
    }
}
