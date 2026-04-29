package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.FilterItemBean;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13230x0 extends BaseAdapter {

    /* renamed from: a */
    public Context f45341a;

    /* renamed from: b */
    public List<FilterItemBean> f45342b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.x0$a */
    public static class a {

        /* renamed from: a */
        public TextView f45343a;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    /* renamed from: a */
    public void m50862a(boolean fold, final List<FilterItemBean> tempData) {
        if (tempData == null || tempData.size() == 0) {
            return;
        }
        this.f45342b.clear();
        if (fold) {
            this.f45342b.add(tempData.get(0));
            this.f45342b.add(tempData.get(1));
            this.f45342b.add(tempData.get(2));
        } else {
            this.f45342b.addAll(tempData);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f45342b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return this.f45342b.get(i11);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = LayoutInflater.from(this.f45341a).inflate(C8207R.layout.filter_item, (ViewGroup) null);
            aVar.f45343a = (TextView) viewInflate.findViewById(C8207R.id.tv_name);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        FilterItemBean filterItemBean = this.f45342b.get(position);
        aVar.f45343a.setText(filterItemBean.getName());
        if (filterItemBean.getFilterType() == 4) {
            aVar.f45343a.setBackgroundResource(C25727R.drawable.blue_border_corner_0099ff_circle_4);
            aVar.f45343a.setTextColor(this.f45341a.getResources().getColor(C8207R.color.blue_0099ff));
            return viewInflate;
        }
        if (filterItemBean.isChecked()) {
            aVar.f45343a.setBackgroundResource(C25727R.drawable.filter_item_checked);
            aVar.f45343a.setTextColor(this.f45341a.getResources().getColor(C8207R.color.blue_0099ff));
            return viewInflate;
        }
        aVar.f45343a.setBackgroundResource(C25727R.drawable.filter_item_normal);
        aVar.f45343a.setTextColor(this.f45341a.getResources().getColor(C8207R.color.color_333333));
        return viewInflate;
    }

    public C13230x0(Context context) {
        this.f45341a = context;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
