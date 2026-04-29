package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.widget.FriendItemSortView;
import com.chaoxing.study.contacts.widget.PersonGroupItemView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24494u extends BaseAdapter {

    /* renamed from: a */
    public Context f93051a;

    /* renamed from: b */
    public LayoutInflater f93052b;

    /* renamed from: c */
    public List<Parcelable> f93053c;

    /* renamed from: d */
    public List<ContactPersonInfo> f93054d;

    /* renamed from: e */
    public int f93055e;

    public C24494u(Context context) {
        this.f93054d = new ArrayList();
        this.f93055e = 0;
        this.f93052b = LayoutInflater.from(context);
        this.f93051a = context;
        this.f93053c = new ArrayList();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public List<ContactPersonInfo> m100159a() {
        return this.f93054d;
    }

    /* renamed from: c */
    public void m100161c(List<ContactPersonInfo> listSelected_contactPerson) {
        this.f93054d = listSelected_contactPerson;
    }

    /* renamed from: d */
    public void m100162d(List<Parcelable> objList) {
        this.f93053c = objList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f93053c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f93053c.get(position);
    }

    /* renamed from: b */
    public boolean m100160b(String uid) {
        List<ContactPersonInfo> list;
        if (!TextUtils.isEmpty(uid) && (list = this.f93054d) != null) {
            Iterator<ContactPersonInfo> it = list.iterator();
            while (it.hasNext()) {
                if (uid.equals(it.next().getUid())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i11, View view, ViewGroup viewGroup) {
        View viewInflate;
        Object item = getItem(i11);
        if (item instanceof PersonGroup) {
            if (view != null) {
                boolean z11 = view instanceof PersonGroupItemView;
                viewInflate = view;
                if (!z11) {
                    viewInflate = LayoutInflater.from(this.f93051a).inflate(C24133R.layout.fragment_person_group_item, (ViewGroup) null);
                }
            }
            PersonGroupItemView personGroupItemView = (PersonGroupItemView) viewInflate;
            PersonGroup personGroup = (PersonGroup) item;
            personGroupItemView.setPersonInfo(personGroup);
            personGroupItemView.f93292c.setText(personGroup.getName());
            TextView textView = personGroupItemView.f93295f;
            String str = "";
            if (personGroup.getCnt() > 0) {
                str = personGroup.getCnt() + "";
            }
            textView.setText(str);
            if (this.f93055e == 9) {
                personGroupItemView.f93296g.setVisibility(0);
                personGroupItemView.f93295f.setVisibility(8);
                personGroupItemView.f93297h.setVisibility(8);
                return personGroupItemView;
            }
            personGroupItemView.f93296g.setVisibility(8);
            return personGroupItemView;
        }
        View view2 = view;
        if (item instanceof ContactPersonInfo) {
            if (view != null) {
                boolean z12 = view instanceof FriendItemSortView;
                View viewInflate2 = view;
                if (!z12) {
                    viewInflate2 = LayoutInflater.from(this.f93051a).inflate(C24133R.layout.activity_sort_myfriends_item, (ViewGroup) null);
                }
                FriendItemSortView friendItemSortView = (FriendItemSortView) viewInflate2;
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) item;
                friendItemSortView.m100263e(contactPersonInfo, true);
                friendItemSortView.f93203b.setVisibility(0);
                friendItemSortView.f93211j.setVisibility(8);
                if (m100160b(contactPersonInfo.getUid())) {
                    friendItemSortView.f93203b.setChecked(true);
                    return friendItemSortView;
                }
                friendItemSortView.f93203b.setChecked(false);
                view2 = friendItemSortView;
            }
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    public C24494u(Context context, int sort_Key) {
        this.f93054d = new ArrayList();
        this.f93055e = 0;
        this.f93052b = LayoutInflater.from(context);
        this.f93051a = context;
        this.f93053c = new ArrayList();
        this.f93055e = sort_Key;
    }
}
