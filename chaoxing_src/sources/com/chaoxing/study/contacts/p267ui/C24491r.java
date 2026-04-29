package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.widget.ContactTeamItemView;
import ie.C33960f;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24491r extends BaseAdapter {

    /* renamed from: a */
    public final Context f92954a;

    /* renamed from: b */
    public final ArrayList<ContactsDepartmentInfo> f92955b;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (C33960f.m137131g(this.f92955b)) {
            return 0;
        }
        return this.f92955b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        if (C33960f.m137131g(this.f92955b)) {
            return null;
        }
        return this.f92955b.get(position);
    }

    public C24491r(Context mContext, ArrayList<ContactsDepartmentInfo> list) {
        this.f92954a = mContext;
        this.f92955b = list;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws NumberFormatException {
        boolean z11;
        Object item = getItem(position);
        if (item instanceof ContactsDepartmentInfo) {
            if (convertView == null) {
                convertView = new ContactTeamItemView(this.f92954a);
            }
            ContactTeamItemView contactTeamItemView = (ContactTeamItemView) convertView;
            ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) item;
            contactTeamItemView.f93113a.setText(contactsDepartmentInfo.getName());
            try {
                int i11 = Integer.parseInt(AccountManager.m97946E().m97969F().getUid());
                int i12 = 0;
                if (contactsDepartmentInfo.getCustom() == 1 && contactsDepartmentInfo.getCreatorid() == i11) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                TextView textView = contactTeamItemView.f93114b;
                if (contactsDepartmentInfo.getLevel() != 1 || !z11) {
                    i12 = 8;
                }
                textView.setVisibility(i12);
                return contactTeamItemView;
            } catch (NumberFormatException e11) {
                throw new RuntimeException(e11);
            }
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
