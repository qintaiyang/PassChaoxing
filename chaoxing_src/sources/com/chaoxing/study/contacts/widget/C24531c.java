package com.chaoxing.study.contacts.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.study.contacts.C24133R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24531c extends BaseAdapter {

    /* renamed from: a */
    public List<String> f93355a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.c$b */
    public class b {

        /* renamed from: a */
        public TextView f93356a;

        /* renamed from: b */
        public ViewGroup f93357b;

        /* renamed from: c */
        public ImageView f93358c;

        public b() {
        }
    }

    public C24531c() {
        this(false);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public C24531c(boolean showDecimalPoint) {
        this.f93355a = new ArrayList();
        for (int i11 = 1; i11 < 10; i11++) {
            this.f93355a.add(i11 + "");
        }
        if (showDecimalPoint) {
            this.f93355a.add(C3734b.f7400h);
        } else {
            this.f93355a.add("");
        }
        this.f93355a.add("0");
        this.f93355a.add("del");
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getItem(int position) {
        return this.f93355a.get(position);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f93355a.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.item_keyboard_contact, (ViewGroup) null);
            bVar = new b();
            bVar.f93356a = (TextView) convertView.findViewById(C24133R.id.tv_num_key);
            bVar.f93357b = (ViewGroup) convertView.findViewById(C24133R.id.vg_black);
            bVar.f93358c = (ImageView) convertView.findViewById(C24133R.id.iv_delete);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        String item = getItem(position);
        if ("".equals(item)) {
            bVar.f93356a.setVisibility(8);
            bVar.f93357b.setVisibility(0);
            bVar.f93358c.setVisibility(8);
            return convertView;
        }
        if ("del".equals(item)) {
            bVar.f93356a.setVisibility(8);
            bVar.f93357b.setVisibility(0);
            bVar.f93358c.setVisibility(0);
            return convertView;
        }
        bVar.f93356a.setVisibility(0);
        bVar.f93356a.setText(item);
        bVar.f93357b.setVisibility(8);
        return convertView;
    }
}
