package com.chaoxing.mobile.chat.p217ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ChatRecordSearchByAttachmentBean;
import com.chaoxing.mobile.chat.widget.ChatRecordSearchDateHeader;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9932o extends BaseAdapter {

    /* renamed from: a */
    public List<ChatRecordSearchByAttachmentBean> f33198a;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ChatRecordSearchByAttachmentBean> list = this.f33198a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f33198a.get(position);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return this.f33198a.get(position).m32362d().ordinal();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        C9909j3 c9909j3;
        View view;
        TextView chatRecordSearchDateHeader;
        ChatRecordSearchByAttachmentBean chatRecordSearchByAttachmentBean = this.f33198a.get(position);
        if (chatRecordSearchByAttachmentBean.m32362d() == ChatRecordSearchByAttachmentBean.ItemType.TYPE_LABEL) {
            if (convertView == null) {
                chatRecordSearchDateHeader = new ChatRecordSearchDateHeader(parent.getContext());
                view = chatRecordSearchDateHeader;
            } else {
                view = convertView;
                chatRecordSearchDateHeader = (TextView) convertView;
            }
            chatRecordSearchDateHeader.setText(chatRecordSearchByAttachmentBean.m32363e());
            return view;
        }
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_chat_record_search_by_attachment, (ViewGroup) null);
            c9909j3 = new C9909j3(convertView);
            convertView.setTag(c9909j3);
        } else {
            c9909j3 = (C9909j3) convertView.getTag();
        }
        c9909j3.m37991e(chatRecordSearchByAttachmentBean);
        return convertView;
    }

    public C9932o(List<ChatRecordSearchByAttachmentBean> list) {
        this.f33198a = list;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ChatRecordSearchByAttachmentBean.ItemType.values().length;
    }
}
