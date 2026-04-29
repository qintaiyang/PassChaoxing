package com.chaoxing.mobile.notify.p239ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.C8207R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.ui.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19622l extends BaseAdapter {

    /* renamed from: a */
    public List<String> f71944a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.l$b */
    public class b {

        /* renamed from: a */
        public TextView f71945a;

        /* renamed from: b */
        public ViewGroup f71946b;

        /* renamed from: c */
        public ImageView f71947c;

        public b() {
        }
    }

    public C19622l() {
        this(false);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public C19622l(boolean showDecimalPoint) {
        this.f71944a = new ArrayList();
        for (int i11 = 1; i11 < 10; i11++) {
            this.f71944a.add(i11 + "");
        }
        if (showDecimalPoint) {
            this.f71944a.add(C3734b.f7400h);
        } else {
            this.f71944a.add("");
        }
        this.f71944a.add("0");
        this.f71944a.add("del");
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getItem(int position) {
        return this.f71944a.get(position);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f71944a.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_keyboard, (ViewGroup) null);
            bVar = new b();
            bVar.f71945a = (TextView) convertView.findViewById(C8207R.id.tv_num_key);
            bVar.f71946b = (ViewGroup) convertView.findViewById(C8207R.id.vg_black);
            bVar.f71947c = (ImageView) convertView.findViewById(C8207R.id.iv_delete);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        String item = getItem(position);
        if ("".equals(item)) {
            bVar.f71945a.setVisibility(8);
            bVar.f71946b.setVisibility(0);
            bVar.f71947c.setVisibility(8);
            return convertView;
        }
        if ("del".equals(item)) {
            bVar.f71945a.setVisibility(8);
            bVar.f71946b.setVisibility(0);
            bVar.f71947c.setVisibility(0);
            return convertView;
        }
        bVar.f71945a.setVisibility(0);
        bVar.f71945a.setText(item);
        bVar.f71946b.setVisibility(8);
        return convertView;
    }
}
