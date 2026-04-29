package com.chaoxing.mobile.forward;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13443g extends BaseAdapter {

    /* renamed from: a */
    public Context f46197a;

    /* renamed from: b */
    public LayoutInflater f46198b;

    /* renamed from: c */
    public List<Resource> f46199c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.g$a */
    public static class a {

        /* renamed from: a */
        public CircleImageView f46200a;

        /* renamed from: b */
        public TextView f46201b;

        /* renamed from: c */
        public TextView f46202c;

        /* renamed from: d */
        public TextView f46203d;
    }

    /* renamed from: a */
    public final void m51784a(GroupAvatar gaIcon, String iconUrl, int defaultIcon) {
        gaIcon.setVisibility(0);
        gaIcon.mo38551e(1);
        if (C26117w.m106865q(iconUrl)) {
            gaIcon.setImageResource(defaultIcon);
        } else {
            gaIcon.m57357g(ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b(), defaultIcon);
        }
        gaIcon.mo38551e(1);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public final void m51785b(a holder, Clazz clazz) {
        C26119y.m106942q(this.f46197a, clazz.course.imageurl, holder.f46200a, C25727R.drawable.ic_chaoxing_default);
        holder.f46201b.setText(clazz.course.name);
        holder.f46201b.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f46203d.setText(str);
            holder.f46203d.setVisibility(0);
        }
        holder.f46202c.setVisibility(8);
    }

    /* renamed from: c */
    public final void m51786c(a holder, Course course) {
        C26119y.m106942q(this.f46197a, course.imageurl, holder.f46200a, C25727R.drawable.ic_chaoxing_default);
        holder.f46201b.setText(course.name);
        holder.f46201b.setVisibility(0);
        holder.f46203d.setText(course.teacherfactor);
        holder.f46203d.setVisibility(0);
        holder.f46202c.setVisibility(0);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f46199c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f46199c.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = this.f46198b.inflate(C8207R.layout.item_forward_course, (ViewGroup) null);
            aVar = new a();
            aVar.f46200a = (CircleImageView) convertView.findViewById(C8207R.id.ga_icon);
            aVar.f46201b = (TextView) convertView.findViewById(C8207R.id.tv_title);
            aVar.f46202c = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            aVar.f46203d = (TextView) convertView.findViewById(C8207R.id.tv_content);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        aVar.f46201b.setVisibility(8);
        aVar.f46203d.setVisibility(8);
        aVar.f46202c.setVisibility(8);
        Object objM82675A = ResourceClassBridge.m82675A((Resource) getItem(position));
        if (objM82675A instanceof Course) {
            m51786c(aVar, (Course) objM82675A);
            return convertView;
        }
        m51785b(aVar, (Clazz) objM82675A);
        return convertView;
    }

    public C13443g(Context context, List<Resource> courseList) {
        this.f46197a = context;
        this.f46198b = LayoutInflater.from(context);
        this.f46199c = courseList;
    }
}
