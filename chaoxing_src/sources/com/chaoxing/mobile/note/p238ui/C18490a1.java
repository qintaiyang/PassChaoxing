package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.widget.FriendItemView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18490a1 extends C24467d0 {
    public C18490a1(Context context, List list_person) {
        super(context, list_person);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = super.getView(position, convertView, parent);
        if (view instanceof FriendItemView) {
            FriendItemView friendItemView = (FriendItemView) view;
            friendItemView.m100270e(false);
            ContactPersonInfo item = getItem(position);
            if (item.getInsertTime() == 0) {
                friendItemView.f93236l.setVisibility(8);
                return view;
            }
            friendItemView.f93236l.setVisibility(0);
            friendItemView.f93236l.setText(C22785o0.m91434a(item.getInsertTime()));
        }
        return view;
    }
}
