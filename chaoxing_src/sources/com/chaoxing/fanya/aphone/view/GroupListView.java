package com.chaoxing.fanya.aphone.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupListView extends ExpandableListView {
    @Override // android.widget.ExpandableListView, android.widget.AbsListView, android.widget.AdapterView
    public boolean performItemClick(View v11, int position, long id2) {
        return true;
    }

    public GroupListView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.widget.ExpandableListView
    public void setAdapter(ExpandableListAdapter adapter) {
        super.setAdapter(adapter);
        if (adapter != null) {
            int groupCount = adapter.getGroupCount();
            for (int i11 = 0; i11 < groupCount; i11++) {
                expandGroup(i11);
            }
        }
    }
}
