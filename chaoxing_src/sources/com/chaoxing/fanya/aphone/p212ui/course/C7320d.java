package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alibaba.fastjson2.C3841a;
import com.chaoxing.fanya.aphone.view.AsyncImageView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7320d extends BaseAdapter {

    /* renamed from: a */
    public Context f23293a;

    /* renamed from: b */
    public ArrayList<Clazz> f23294b;

    /* renamed from: c */
    public ArrayList<Course> f23295c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.d$b */
    public class b {

        /* renamed from: a */
        public AsyncImageView f23296a;

        /* renamed from: b */
        public TextView f23297b;

        /* renamed from: c */
        public LinearLayout f23298c;

        /* renamed from: d */
        public ProgressBar f23299d;

        /* renamed from: e */
        public TextView f23300e;

        /* renamed from: f */
        public TextView f23301f;

        public b() {
        }
    }

    /* renamed from: a */
    public ArrayList<Clazz> m27210a() {
        return this.f23294b;
    }

    /* renamed from: b */
    public ArrayList<Course> m27211b() {
        return this.f23295c;
    }

    /* renamed from: c */
    public void m27212c(ArrayList<Clazz> listClazz) {
        this.f23294b = listClazz;
    }

    /* renamed from: d */
    public void m27213d(ArrayList<Course> listCourse) {
        this.f23295c = listCourse;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int size;
        ArrayList<Clazz> arrayList = this.f23294b;
        if (arrayList == null || arrayList.isEmpty()) {
            ArrayList<Course> arrayList2 = this.f23295c;
            if (arrayList2 == null) {
                return 0;
            }
            size = arrayList2.size();
        } else {
            size = this.f23294b.size();
        }
        return size + 2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int pos) {
        if (pos + 3 > getCount()) {
            return null;
        }
        ArrayList<Clazz> arrayList = this.f23294b;
        return (arrayList == null || arrayList.isEmpty()) ? this.f23295c.get(pos) : this.f23294b.get(pos);
    }

    @Override // android.widget.Adapter
    public long getItemId(int pos) {
        if (pos + 3 > getCount()) {
            return -1L;
        }
        ArrayList<Clazz> arrayList = this.f23294b;
        return (arrayList == null || arrayList.isEmpty()) ? Long.parseLong(this.f23295c.get(pos).f23564id) : Long.parseLong(this.f23294b.get(pos).f23564id);
    }

    @Override // android.widget.Adapter
    public View getView(int pos, View itemView, ViewGroup pView) {
        int i11;
        b bVar;
        if (pos + 1 == getCount() || ((i11 = pos + 2) == getCount() && pos % 2 == 0)) {
            return LayoutInflater.from(this.f23293a).inflate(C8207R.layout.main_bottom_placeholder, (ViewGroup) null);
        }
        if (itemView == null || itemView.getTag() == null) {
            itemView = LayoutInflater.from(this.f23293a).inflate(C8207R.layout.item_course_recommend, (ViewGroup) null);
            bVar = new b();
            bVar.f23296a = (AsyncImageView) itemView.findViewById(C8207R.id.icon);
            bVar.f23297b = (TextView) itemView.findViewById(C8207R.id.title);
            bVar.f23298c = (LinearLayout) itemView.findViewById(C8207R.id.ll_progress);
            bVar.f23299d = (ProgressBar) itemView.findViewById(C8207R.id.pb_job);
            bVar.f23300e = (TextView) itemView.findViewById(C8207R.id.tv_job_progress);
            bVar.f23301f = (TextView) itemView.findViewById(C8207R.id.creator);
            itemView.setTag(bVar);
        } else {
            bVar = (b) itemView.getTag();
        }
        if (i11 == getCount()) {
            itemView.setVisibility(4);
            pos--;
        } else {
            itemView.setVisibility(0);
        }
        ArrayList<Clazz> arrayList = this.f23294b;
        Course course = (arrayList == null || arrayList.isEmpty()) ? this.f23295c.get(pos) : this.f23294b.get(pos).course;
        String str = "";
        if (!TextUtils.isEmpty(course.teacherfactor)) {
            str = "" + course.teacherfactor;
        }
        String strM98171b = course.imageurl;
        if (!TextUtils.isEmpty(strM98171b)) {
            strM98171b = ImageUrlBuilder.m98169l(strM98171b).m98180k(C3841a.f7738g).m98174e(202).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
        }
        bVar.f23296a.setImageUrl(strM98171b);
        bVar.f23297b.setText(course.name);
        if (!TextUtils.isEmpty(course.provideschool)) {
            str = str + "(" + course.provideschool + ")";
        }
        bVar.f23301f.setText(str);
        return itemView;
    }

    public C7320d(Context context) {
        this.f23293a = context;
    }
}
