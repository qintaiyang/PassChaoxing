package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.view.View;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.C24492s;
import com.chaoxing.study.contacts.widget.FriendItemView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18510f1 extends C24492s {
    public C18510f1(Context mContext) {
        super(mContext);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24492s, com.chaoxing.study.contacts.p267ui.C24493t
    /* renamed from: i */
    public View mo72667i(ContactPersonInfo personInfo, View convertView) {
        View viewMo72667i = super.mo72667i(personInfo, convertView);
        if (viewMo72667i instanceof FriendItemView) {
            ((FriendItemView) viewMo72667i).f93237m.setVisibility(8);
        }
        return viewMo72667i;
    }
}
