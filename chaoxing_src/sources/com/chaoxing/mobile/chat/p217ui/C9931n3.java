package com.chaoxing.mobile.chat.p217ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.mapapi.search.core.PoiInfo;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22796u;
import com.fanzhou.util.C26117w;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.n3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9931n3 extends BaseAdapter {

    /* renamed from: a */
    public List<PoiInfo> f33193a;

    /* renamed from: b */
    public PoiInfo f33194b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.n3$a */
    public static class a {

        /* renamed from: a */
        public TextView f33195a;

        /* renamed from: b */
        public TextView f33196b;

        /* renamed from: c */
        public ImageView f33197c;

        public a(View view) {
            this.f33195a = (TextView) view.findViewById(C8207R.id.tvName);
            this.f33196b = (TextView) view.findViewById(C8207R.id.tvAddress);
            this.f33197c = (ImageView) view.findViewById(C8207R.id.ivSelected);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public PoiInfo m38022a() {
        return this.f33194b;
    }

    /* renamed from: b */
    public void m38023b(PoiInfo selItem) {
        this.f33194b = selItem;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<PoiInfo> list = this.f33193a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f33193a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_map_adress, (ViewGroup) null);
            convertView.setTag(new a(convertView));
        }
        a aVar = (a) convertView.getTag();
        PoiInfo poiInfo = this.f33193a.get(position);
        C22796u.m91479f(aVar.f33195a, poiInfo.name);
        if (C26117w.m106867s(poiInfo.address)) {
            aVar.f33196b.setVisibility(8);
        } else {
            aVar.f33196b.setText(poiInfo.address);
            aVar.f33196b.setVisibility(0);
        }
        if (poiInfo == this.f33194b) {
            aVar.f33197c.setVisibility(0);
            return convertView;
        }
        aVar.f33197c.setVisibility(4);
        return convertView;
    }

    public C9931n3(List<PoiInfo> list) {
        this.f33193a = list;
    }
}
