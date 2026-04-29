package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.chaoxing.mobile.chat.C8623i;
import com.chaoxing.mobile.chat.widget.OperationItemView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.c4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9868c4 extends ArrayAdapter<C8623i> {
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = new OperationItemView(parent.getContext());
        }
        ((OperationItemView) convertView).setOperationItem((C8623i) getItem(position));
        return convertView;
    }

    public C9868c4(Context context, int textViewResourceId, List<C8623i> objects) {
        super(context, textViewResourceId, objects);
    }
}
