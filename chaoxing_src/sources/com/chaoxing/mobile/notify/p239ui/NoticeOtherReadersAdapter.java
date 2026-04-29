package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.notify.bean.ExternalReadListInfo;
import com.chaoxing.mobile.notify.widget.ContentExternalView;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.widget.FriendItemView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeOtherReadersAdapter extends C24467d0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ReaderType {
        TYPE_PERSON,
        TYPE_OTRHER
    }

    public NoticeOtherReadersAdapter(Context context, List<ContactPersonInfo> list_person) {
        super(context, list_person);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (getItem(position).getType() == 11) {
            return ReaderType.TYPE_OTRHER.ordinal();
        }
        return ReaderType.TYPE_PERSON.ordinal();
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (getItemViewType(position) == ReaderType.TYPE_OTRHER.ordinal()) {
            if (convertView == null) {
                convertView = new ContentExternalView(this.f92833a);
            }
            ContentExternalView contentExternalView = (ContentExternalView) convertView;
            ContactPersonInfo item = getItem(position);
            if (item != null) {
                ExternalReadListInfo externalReadListInfo = new ExternalReadListInfo();
                externalReadListInfo.setId(item.getId());
                externalReadListInfo.setIcon(item.getPic());
                externalReadListInfo.setName(item.getName());
                externalReadListInfo.setCount(item.getResCount());
                externalReadListInfo.setConfigSort("");
                contentExternalView.setExternalText(externalReadListInfo);
            }
            return contentExternalView;
        }
        View view = super.getView(position, convertView, parent);
        if (view instanceof FriendItemView) {
            FriendItemView friendItemView = (FriendItemView) view;
            friendItemView.m100270e(false);
            ContactPersonInfo item2 = getItem(position);
            if (item2.getReaderTime() == 0) {
                friendItemView.f93236l.setVisibility(8);
                return view;
            }
            friendItemView.f93236l.setVisibility(0);
            friendItemView.f93236l.setText(C22785o0.m91434a(item2.getReaderTime()));
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ReaderType.values().length;
    }
}
