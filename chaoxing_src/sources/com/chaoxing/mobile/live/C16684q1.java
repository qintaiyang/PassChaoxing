package com.chaoxing.mobile.live;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16684q1 extends BaseAdapter {

    /* renamed from: d */
    public static final String[] f59467d = {"原图", "小清新", "靓丽", "甜美", "怀旧", "蓝调", "老照片", "樱花", "樱花(补光)", "红润(补光)", "阳光(补光)", "红润", "阳光", "自然"};

    /* renamed from: e */
    public static final int[] f59468e = {C8207R.drawable.live_se_orig, C8207R.drawable.live_se_freshy, C8207R.drawable.live_se_beauty, C8207R.drawable.live_se_sweety, C8207R.drawable.live_se_sepia, C8207R.drawable.live_se_blue, C8207R.drawable.live_se_nostalgia, C8207R.drawable.live_se_sakura, C8207R.drawable.live_se_sakura_night, C8207R.drawable.live_se_ruddy_night, C8207R.drawable.live_se_sunshine_night, C8207R.drawable.live_se_ruddy, C8207R.drawable.live_se_sunshine, C8207R.drawable.live_se_nature};

    /* renamed from: a */
    public Context f59469a;

    /* renamed from: b */
    public int f59470b = 1;

    /* renamed from: c */
    public boolean f59471c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.q1$b */
    public class b {

        /* renamed from: a */
        public TextView f59472a;

        /* renamed from: b */
        public ImageView f59473b;

        public b() {
        }
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public void m64768b(int selPosition) {
        this.f59470b = selPosition;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f59467d.length;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            if (this.f59471c) {
                convertView = LayoutInflater.from(this.f59469a).inflate(C8207R.layout.item_view_filter_landscape, (ViewGroup) null);
                bVar = new b();
                bVar.f59472a = (TextView) convertView.findViewById(C8207R.id.filter_title);
                bVar.f59473b = (ImageView) convertView.findViewById(C8207R.id.filter_image);
                convertView.setTag(bVar);
            } else {
                convertView = LayoutInflater.from(this.f59469a).inflate(C8207R.layout.item_view_filter_portrait, (ViewGroup) null);
                bVar = new b();
                bVar.f59472a = (TextView) convertView.findViewById(C8207R.id.filter_title);
                bVar.f59473b = (ImageView) convertView.findViewById(C8207R.id.filter_image);
                convertView.setTag(bVar);
            }
        } else {
            bVar = (b) convertView.getTag();
        }
        bVar.f59472a.setText(f59467d[position]);
        bVar.f59473b.setBackgroundResource(f59468e[position]);
        if (this.f59471c) {
            bVar.f59472a.setTextColor(this.f59469a.getResources().getColor(C8207R.color.white));
            if (position == this.f59470b) {
                bVar.f59472a.setTypeface(Typeface.defaultFromStyle(1));
                return convertView;
            }
            bVar.f59472a.setTypeface(Typeface.defaultFromStyle(0));
            return convertView;
        }
        bVar.f59472a.setTextColor(this.f59469a.getResources().getColor(C8207R.color.color_333333));
        if (position == this.f59470b) {
            bVar.f59472a.setTypeface(Typeface.defaultFromStyle(1));
            return convertView;
        }
        bVar.f59472a.setTypeface(Typeface.defaultFromStyle(0));
        return convertView;
    }

    public C16684q1(Context context, boolean isLandScape) {
        this.f59469a = context;
        this.f59471c = isLandScape;
    }
}
