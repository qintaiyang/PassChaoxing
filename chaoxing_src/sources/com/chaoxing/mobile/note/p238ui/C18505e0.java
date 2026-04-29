package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.note.widget.MyClassListItem;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18505e0 extends BaseAdapter {

    /* renamed from: a */
    public Context f66710a;

    /* renamed from: b */
    public List<MicroCourse> f66711b;

    /* renamed from: c */
    public boolean f66712c;

    /* renamed from: d */
    public ArrayList<MicroCourse> f66713d;

    /* renamed from: e */
    public ArrayList<MicroCourse> f66714e = new ArrayList<>();

    /* renamed from: a */
    public boolean m72619a(String url, int falg) {
        ArrayList<MicroCourse> arrayList;
        ArrayList<MicroCourse> arrayList2;
        if (falg == 0) {
            if (TextUtils.isEmpty(url) || (arrayList2 = this.f66713d) == null) {
                return false;
            }
            Iterator<MicroCourse> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(it.next().getUrl(), url)) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(url) && (arrayList = this.f66714e) != null) {
            Iterator<MicroCourse> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (C26117w.m106852d(it2.next().getUrl(), url)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m72620b(boolean choiceModel) {
        this.f66712c = choiceModel;
    }

    /* renamed from: c */
    public void m72621c(ArrayList<MicroCourse> selected_microcourses) {
        this.f66713d = selected_microcourses;
    }

    /* renamed from: d */
    public void m72622d(ArrayList<MicroCourse> mSelectedFixedItemList) {
        this.f66714e = mSelectedFixedItemList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<MicroCourse> list = this.f66711b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<MicroCourse> list = this.f66711b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null || !(convertView instanceof MyClassListItem)) {
            convertView = new MyClassListItem(this.f66710a);
        }
        MicroCourse microCourse = this.f66711b.get(position);
        MyClassListItem myClassListItem = (MyClassListItem) convertView;
        myClassListItem.setChoiceModel(this.f66712c);
        myClassListItem.setData(microCourse);
        myClassListItem.f68453c.setVisibility(0);
        if (!this.f66712c) {
            myClassListItem.f68453c.setVisibility(8);
            return convertView;
        }
        myClassListItem.f68453c.setVisibility(0);
        if (m72619a(microCourse.getUrl(), 0)) {
            myClassListItem.f68453c.setChecked(true);
            return convertView;
        }
        if (m72619a(microCourse.getUrl(), 1)) {
            myClassListItem.f68453c.setChecked(true);
            return convertView;
        }
        myClassListItem.f68453c.setChecked(false);
        return convertView;
    }

    public C18505e0(Context context, List<MicroCourse> microCourses) {
        this.f66710a = context;
        this.f66711b = microCourses;
    }
}
