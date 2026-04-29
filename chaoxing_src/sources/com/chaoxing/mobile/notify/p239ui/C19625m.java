package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24133R;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.ui.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19625m extends BaseAdapter {

    /* renamed from: a */
    public List<Course> f71976a;

    /* renamed from: b */
    public a f71977b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.m$a */
    public interface a {
        /* renamed from: x3 */
        void mo76831x3(Course course);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.m$b */
    public static class b {

        /* renamed from: a */
        public View f71978a;

        /* renamed from: b */
        public ImageView f71979b;

        /* renamed from: c */
        public TextView f71980c;

        /* renamed from: d */
        public CheckBox f71981d;

        /* renamed from: e */
        public GroupAvatar f71982e;

        /* renamed from: f */
        public TextView f71983f;

        /* renamed from: g */
        public TextView f71984g;

        /* renamed from: h */
        public TextView f71985h;

        /* renamed from: i */
        public TextView f71986i;

        public b(View rootView) {
            this.f71978a = rootView;
            this.f71979b = (ImageView) rootView.findViewById(C8207R.id.icon_next);
            this.f71980c = (TextView) rootView.findViewById(C8207R.id.tv_num_count);
            this.f71981d = (CheckBox) rootView.findViewById(C8207R.id.cb_selected);
            this.f71982e = (GroupAvatar) rootView.findViewById(C8207R.id.ivIcon);
            this.f71983f = (TextView) rootView.findViewById(C8207R.id.tvName);
            this.f71985h = (TextView) rootView.findViewById(C8207R.id.tvIntroduction);
            this.f71986i = (TextView) rootView.findViewById(C8207R.id.vCheckArea);
            this.f71984g = (TextView) rootView.findViewById(C8207R.id.tvTagSelf);
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Course getItem(int position) {
        return this.f71976a.get(position);
    }

    /* renamed from: c */
    public void m77414c(a itemListener) {
        this.f71977b = itemListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Course> list = this.f71976a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public C19625m(List<Course> list) {
        this.f71976a = list;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        Context context = parent.getContext();
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(C24133R.layout.item_my_course, (ViewGroup) null);
            bVar = new b(convertView);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        Course item = getItem(position);
        Iterator<Clazz> it = item.clazzList.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            bVar.f71980c.setText(next.studentcount + "");
            if (next.state == 1) {
                bVar.f71984g.setVisibility(0);
            } else {
                bVar.f71984g.setVisibility(8);
            }
        }
        bVar.f71983f.setText(item.name);
        bVar.f71985h.setText(item.teacherfactor);
        bVar.f71982e.setImage(ImageUrlBuilder.m98169l(item.imageurl).m98180k(120).m98171b());
        return convertView;
    }
}
