package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.study.contacts.C24133R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24496w extends BaseAdapter {

    /* renamed from: a */
    public List<Clazz> f93067a;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.w$a */
    public static class a {

        /* renamed from: a */
        public View f93068a;

        /* renamed from: b */
        public TextView f93069b;

        /* renamed from: c */
        public TextView f93070c;

        /* renamed from: d */
        public TextView f93071d;

        public a(View rootView) {
            this.f93068a = rootView;
            this.f93069b = (TextView) rootView.findViewById(C24133R.id.tv_num_count);
            this.f93070c = (TextView) rootView.findViewById(C24133R.id.tvName);
            this.f93071d = (TextView) rootView.findViewById(C24133R.id.tvIntroduction);
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Clazz getItem(int position) {
        return this.f93067a.get(position);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Clazz> list = this.f93067a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public C24496w(List<Clazz> list) {
        this.f93067a = list;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        Context context = parent.getContext();
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(C24133R.layout.item_my_newforcourse, (ViewGroup) null);
            aVar = new a(convertView);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        Clazz item = getItem(position);
        Course course = item.course;
        aVar.f93070c.setText(item.name);
        aVar.f93071d.setText(course.name);
        aVar.f93069b.setText(item.studentcount + "");
        return convertView;
    }
}
