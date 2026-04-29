package com.chaoxing.mobile.office;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.mapapi.search.core.PoiInfo;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22766f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20023j0 extends BaseAdapter {

    /* renamed from: a */
    public final List<PoiInfo> f73599a;

    /* renamed from: b */
    public PoiInfo f73600b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.j0$a */
    public static class a {

        /* renamed from: a */
        public final View f73601a;

        /* renamed from: b */
        public final TextView f73602b;

        /* renamed from: c */
        public final TextView f73603c;

        /* renamed from: d */
        public final ImageView f73604d;

        public a(View view) {
            this.f73602b = (TextView) view.findViewById(C8207R.id.tvName);
            this.f73603c = (TextView) view.findViewById(C8207R.id.tvAddress);
            this.f73604d = (ImageView) view.findViewById(C8207R.id.ivSelected);
            this.f73601a = view;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public PoiInfo m79080a() {
        return this.f73600b;
    }

    /* renamed from: b */
    public void m79081b(PoiInfo selItem) {
        this.f73600b = selItem;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<PoiInfo> list = this.f73599a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f73599a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_near_location_view, (ViewGroup) null);
            aVar = new a(convertView);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        if (!C22766f.m91330a(this.f73599a)) {
            PoiInfo poiInfo = this.f73599a.get(position);
            if (position == 0) {
                aVar.f73602b.setText(String.format(aVar.f73601a.getContext().getResources().getString(C8207R.string.location_current_position), poiInfo.name));
            } else {
                aVar.f73602b.setText(poiInfo.name);
            }
            aVar.f73603c.setText(poiInfo.address);
            if (poiInfo == this.f73600b) {
                aVar.f73604d.setVisibility(0);
                return convertView;
            }
            aVar.f73604d.setVisibility(4);
        }
        return convertView;
    }

    public C20023j0(List<PoiInfo> list) {
        this.f73599a = list;
    }
}
