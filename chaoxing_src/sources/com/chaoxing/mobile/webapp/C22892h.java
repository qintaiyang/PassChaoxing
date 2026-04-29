package com.chaoxing.mobile.webapp;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22892h extends ArrayAdapter<BottomTool> {
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = new OperationItemView(parent.getContext());
        }
        ((OperationItemView) convertView).setOperationItem((BottomTool) getItem(position));
        return convertView;
    }

    public C22892h(Context context, int textViewResourceId, List<BottomTool> objects) {
        super(context, textViewResourceId, objects);
    }
}
