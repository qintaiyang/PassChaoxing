package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24133R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24497x extends BaseAdapter {

    /* renamed from: a */
    public List<Clazz> f93072a;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.x$a */
    public static class a {

        /* renamed from: a */
        public View f93073a;

        /* renamed from: b */
        public TextView f93074b;

        /* renamed from: c */
        public CheckBox f93075c;

        /* renamed from: d */
        public GroupAvatar f93076d;

        /* renamed from: e */
        public TextView f93077e;

        /* renamed from: f */
        public TextView f93078f;

        /* renamed from: g */
        public TextView f93079g;

        /* renamed from: h */
        public TextView f93080h;

        public a(View rootView) {
            this.f93073a = rootView;
            this.f93074b = (TextView) rootView.findViewById(C24133R.id.tv_num_count);
            this.f93075c = (CheckBox) rootView.findViewById(C24133R.id.cb_selected);
            this.f93076d = (GroupAvatar) rootView.findViewById(C24133R.id.ivIcon);
            this.f93077e = (TextView) rootView.findViewById(C24133R.id.tvName);
            this.f93079g = (TextView) rootView.findViewById(C24133R.id.tvIntroduction);
            this.f93080h = (TextView) rootView.findViewById(C24133R.id.vCheckArea);
            this.f93078f = (TextView) rootView.findViewById(C24133R.id.tvTagSelf);
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Clazz getItem(int position) {
        return this.f93072a.get(position);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Clazz> list = this.f93072a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public C24497x(List<Clazz> list) {
        this.f93072a = list;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        Context context = parent.getContext();
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(C24133R.layout.item_my_newcourse, (ViewGroup) null);
            aVar = new a(convertView);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        Clazz item = getItem(position);
        aVar.f93077e.setText(item.course.name);
        aVar.f93079g.setText(item.name);
        if (item.studentcount > 0) {
            aVar.f93074b.setText(item.studentcount + "");
        }
        if (item.state == 1) {
            aVar.f93078f.setVisibility(0);
        } else {
            aVar.f93078f.setVisibility(8);
        }
        aVar.f93076d.setImage(ImageUrlBuilder.m98169l(item.course.imageurl).m98180k(120).m98171b());
        return convertView;
    }
}
