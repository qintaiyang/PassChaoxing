package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson2.C3841a;
import com.chaoxing.fanya.aphone.view.AsyncImageView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7319c extends BaseExpandableListAdapter {

    /* renamed from: a */
    public Context f23283a;

    /* renamed from: b */
    public ArrayList<Course> f23284b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.c$b */
    public class b {

        /* renamed from: a */
        public LinearLayout f23285a;

        /* renamed from: b */
        public TextView f23286b;

        /* renamed from: c */
        public View f23287c;

        public b() {
        }

        /* renamed from: d */
        public void m27205d(View convertView) {
            this.f23285a = (LinearLayout) convertView.findViewById(C8207R.id.ll_class_name);
            this.f23286b = (TextView) convertView.findViewById(C8207R.id.tv_class_name);
            this.f23287c = convertView.findViewById(C8207R.id.last_class_line);
            convertView.setTag(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.c$c */
    public class c {

        /* renamed from: a */
        public AsyncImageView f23289a;

        /* renamed from: b */
        public TextView f23290b;

        /* renamed from: c */
        public TextView f23291c;

        public c() {
        }

        /* renamed from: d */
        public void m27209d(View convertView) {
            this.f23289a = (AsyncImageView) convertView.findViewById(C8207R.id.iv_course);
            this.f23290b = (TextView) convertView.findViewById(C8207R.id.tv_course_name);
            this.f23291c = (TextView) convertView.findViewById(C8207R.id.tv_teacher_name);
            convertView.setTag(this);
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int groupPosition, int childPosition) {
        return childPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Clazz getChild(int groupPosition, int childPosition) {
        return this.f23284b.get(groupPosition).clazzList.get(childPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Course getGroup(int groupPosition) {
        return this.f23284b.get(groupPosition);
    }

    /* renamed from: c */
    public ArrayList<Course> m27200c() {
        return this.f23284b;
    }

    /* renamed from: d */
    public void m27201d(ArrayList<Course> listCourse) {
        this.f23284b = listCourse;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f23283a).inflate(C8207R.layout.item_class_name, (ViewGroup) null);
            bVar = new b();
            bVar.m27205d(convertView);
        } else {
            bVar = (b) convertView.getTag();
        }
        Clazz child = getChild(groupPosition, childPosition);
        if (childPosition == getChildrenCount(groupPosition) - 1) {
            bVar.f23287c.setVisibility(0);
        } else {
            bVar.f23287c.setVisibility(8);
        }
        bVar.f23285a.setVisibility(0);
        bVar.f23286b.setText(child.name);
        return convertView;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        ArrayList<Clazz> arrayList = this.f23284b.get(groupPosition).clazzList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        ArrayList<Course> arrayList = this.f23284b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f23283a).inflate(C8207R.layout.item_class_course, (ViewGroup) null);
            cVar = new c();
            cVar.m27209d(convertView);
        } else {
            cVar = (c) convertView.getTag();
        }
        Course course = this.f23284b.get(groupPosition);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(course.teacherfactor)) {
            sb2.append(course.teacherfactor);
        }
        String strM98171b = course.imageurl;
        if (!TextUtils.isEmpty(strM98171b)) {
            strM98171b = ImageUrlBuilder.m98169l(strM98171b).m98180k(C3841a.f7738g).m98174e(202).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
        }
        cVar.f23289a.setImageUrl(strM98171b);
        if (!TextUtils.isEmpty(course.provideschool)) {
            sb2.append("\t\t" + course.provideschool);
        }
        cVar.f23291c.setText(sb2.toString());
        cVar.f23290b.setText(course.name);
        convertView.setClickable(true);
        return convertView;
    }

    public C7319c(Context mContext) {
        this.f23283a = mContext;
    }
}
