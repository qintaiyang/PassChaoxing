package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.widget.FriendItemView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyCoursePersonNewAdapter extends C24467d0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TYPE_TAGT,
        TYPE_TAGS,
        TYPE_ITEM
    }

    public MyCoursePersonNewAdapter(Context context, List<ContactPersonInfo> list_person) {
        super(context, list_person);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        ContactPersonInfo item = getItem(position);
        if (item.getType() == 19) {
            return ItemType.TYPE_TAGT.ordinal();
        }
        if (item.getType() == 20) {
            return ItemType.TYPE_TAGS.ordinal();
        }
        return ItemType.TYPE_ITEM.ordinal();
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        int itemViewType = getItemViewType(position);
        if (itemViewType == ItemType.TYPE_TAGT.ordinal()) {
            View viewInflate = LayoutInflater.from(this.f92833a).inflate(C24133R.layout.item_tag_rv_student_classlib, parent, false);
            TextView textView = (TextView) viewInflate.findViewById(C24133R.id.tvTag);
            ContactPersonInfo item = getItem(position);
            if (item != null) {
                if (item.getResCount() > 0) {
                    textView.setText("教师(" + item.getResCount() + "人)");
                    return viewInflate;
                }
                textView.setText("教师");
            }
            return viewInflate;
        }
        if (itemViewType == ItemType.TYPE_TAGS.ordinal()) {
            View viewInflate2 = LayoutInflater.from(this.f92833a).inflate(C24133R.layout.item_tag_rv_student_classlib, parent, false);
            TextView textView2 = (TextView) viewInflate2.findViewById(C24133R.id.tvTag);
            ContactPersonInfo item2 = getItem(position);
            if (item2 != null) {
                if (item2.getResCount() > 0) {
                    textView2.setText("学生(" + item2.getResCount() + "人)");
                    return viewInflate2;
                }
                textView2.setText("学生");
            }
            return viewInflate2;
        }
        if (itemViewType == ItemType.TYPE_ITEM.ordinal()) {
            View view = super.getView(position, convertView, parent);
            ((FriendItemView) view).f93237m.setVisibility(8);
            return view;
        }
        return null;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItemType.values().length;
    }
}
