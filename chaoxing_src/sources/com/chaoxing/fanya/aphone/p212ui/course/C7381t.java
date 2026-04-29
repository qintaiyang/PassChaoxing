package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.common.utils.DateUtils;
import com.chaoxing.fanya.common.model.StudentMission;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7381t extends BaseAdapter {

    /* renamed from: a */
    public List<StudentMission> f23471a;

    /* renamed from: b */
    public Context f23472b;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.t$a */
    public static class a {

        /* renamed from: a */
        public ImageView f23473a;

        /* renamed from: b */
        public TextView f23474b;

        /* renamed from: c */
        public TextView f23475c;

        /* renamed from: d */
        public TextView f23476d;

        public a(View convertView) {
            this.f23475c = (TextView) convertView.findViewById(C8207R.id.tv_mission_content);
            this.f23474b = (TextView) convertView.findViewById(C8207R.id.tv_mission_name);
            this.f23473a = (ImageView) convertView.findViewById(C8207R.id.iv_mission);
            this.f23476d = (TextView) convertView.findViewById(C8207R.id.mission_time);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f23471a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f23471a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f23472b).inflate(C8207R.layout.student_mission_item, (ViewGroup) null);
            aVar = new a(convertView);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        StudentMission studentMission = this.f23471a.get(position);
        String nameOne = studentMission.getNameOne();
        String nameTwo = studentMission.getNameTwo();
        aVar.f23474b.setText(nameOne);
        aVar.f23475c.setText(nameTwo);
        if (C26117w.m106867s(nameTwo)) {
            aVar.f23475c.setVisibility(8);
        }
        C26119y.m106940p(this.f23472b, studentMission.getPicUrl(), aVar.f23473a);
        aVar.f23476d.setText(DateUtils.getDateTime(studentMission.getStartTime().longValue()));
        return convertView;
    }

    public C7381t(List<StudentMission> missionList, Context mContext) {
        this.f23471a = missionList;
        this.f23472b = mContext;
    }
}
