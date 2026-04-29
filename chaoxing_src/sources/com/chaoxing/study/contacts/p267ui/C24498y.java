package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.widget.FriendItemView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24498y extends C24467d0 {
    public C24498y(Context context, List<ContactPersonInfo> list_person) {
        super(context, list_person);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = super.getView(position, convertView, parent);
        FriendItemView friendItemView = (FriendItemView) view;
        if (this.f92842j.equals(getItem(position).getPuid())) {
            friendItemView.f93237m.setVisibility(8);
        }
        return view;
    }
}
