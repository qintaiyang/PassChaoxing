package com.chaoxing.mobile.chat.p217ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.mapapi.search.core.PoiInfo;
import com.chaoxing.mobile.C8207R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.m3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9926m3 extends BaseAdapter {

    /* renamed from: a */
    public List<PoiInfo> f33166a;

    /* renamed from: b */
    public PoiInfo f33167b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.m3$a */
    public class a {

        /* renamed from: a */
        public TextView f33168a;

        /* renamed from: b */
        public TextView f33169b;

        /* renamed from: c */
        public ImageView f33170c;

        public a(View view) {
            this.f33168a = (TextView) view.findViewById(C8207R.id.tvName);
            this.f33169b = (TextView) view.findViewById(C8207R.id.tvAddress);
            this.f33170c = (ImageView) view.findViewById(C8207R.id.ivSelected);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public PoiInfo m38005a() {
        return this.f33167b;
    }

    /* renamed from: b */
    public void m38006b(PoiInfo selItem) {
        this.f33167b = selItem;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<PoiInfo> list = this.f33166a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f33166a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_map_adress, (ViewGroup) null);
            convertView.setTag(new a(convertView));
        }
        a aVar = (a) convertView.getTag();
        PoiInfo poiInfo = this.f33166a.get(position);
        aVar.f33168a.setText(poiInfo.name);
        aVar.f33169b.setText(poiInfo.address);
        if (poiInfo == this.f33167b) {
            aVar.f33170c.setVisibility(0);
            return convertView;
        }
        aVar.f33170c.setVisibility(4);
        return convertView;
    }

    public C9926m3(List<PoiInfo> list) {
        this.f33166a = list;
    }
}
