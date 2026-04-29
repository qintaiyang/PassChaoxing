package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.chat.p217ui.C9983w3;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15909o0 extends C9983w3 {
    public C15909o0(Context context, List<ContactPersonInfo> objects) {
        super(context, objects);
    }

    public C15909o0(Context context, List<ContactPersonInfo> objects, boolean isClassChat) {
        super(context, objects, isClassChat);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9983w3, android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = super.getView(position, convertView, parent);
        C9983w3.b bVar = (C9983w3.b) view.getTag();
        if (m38099b(((ContactPersonInfo) getItem(position)).getPuid(), 0)) {
            bVar.f33399p.setChecked(true);
            bVar.f33399p.setButtonDrawable(C25727R.drawable.group_member_checked);
            return view;
        }
        bVar.f33399p.setChecked(false);
        bVar.f33399p.setButtonDrawable(C25727R.drawable.state_unchecked);
        return view;
    }
}
