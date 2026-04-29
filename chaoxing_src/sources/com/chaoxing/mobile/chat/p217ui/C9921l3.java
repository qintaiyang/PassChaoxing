package com.chaoxing.mobile.chat.p217ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8559a;
import com.chaoxing.mobile.chat.widget.ChatRecordItemView;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.hyphenate.chat.EMMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.l3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9921l3 extends BaseAdapter {

    /* renamed from: e */
    public static final long f33152e = 60000;

    /* renamed from: a */
    public List<EMMessage> f33153a;

    /* renamed from: b */
    public List<C8559a> f33154b;

    /* renamed from: c */
    public long f33155c = 0;

    /* renamed from: d */
    public ContactPersonInfo f33156d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.l3$a */
    public class a implements Comparator<EMMessage> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(EMMessage lhs, EMMessage rhs) {
            if (lhs.getMsgTime() == rhs.getMsgTime()) {
                return 0;
            }
            if (lhs.getMsgTime() < rhs.getMsgTime()) {
                return -1;
            }
            return 1;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public void m38000a(ContactPersonInfo courseUserInfo) {
        this.f33156d = courseUserInfo;
    }

    /* renamed from: b */
    public final void m38001b(List<EMMessage> emMessageList) {
        Collections.sort(emMessageList, new a());
    }

    /* renamed from: c */
    public final void m38002c(List<EMMessage> emMessageList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(emMessageList);
        m38001b(arrayList2);
        for (EMMessage eMMessage : arrayList2) {
            C8559a c8559a = new C8559a();
            c8559a.f28056a = eMMessage;
            long j11 = this.f33155c;
            if (j11 != 0 && j11 < eMMessage.getMsgTime() && eMMessage.getMsgTime() - this.f33155c <= 60000) {
                c8559a.f28058c = false;
            } else if (eMMessage.getMsgTime() == 0) {
                c8559a.f28058c = false;
            } else {
                c8559a.f28058c = true;
            }
            arrayList.add(c8559a);
            this.f33155c = eMMessage.getMsgTime();
        }
        this.f33154b = arrayList;
    }

    /* renamed from: d */
    public void m38003d() {
        m38002c(this.f33153a);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<C8559a> list = this.f33154b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f33154b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_chat_his, (ViewGroup) null);
        }
        ChatRecordItemView chatRecordItemView = (ChatRecordItemView) convertView;
        C8559a c8559a = this.f33154b.get(position);
        EMMessage eMMessage = c8559a.f28056a;
        chatRecordItemView.m38459f0(c8559a);
        if (eMMessage == null) {
            return convertView;
        }
        chatRecordItemView.setUserName(this.f33156d.getShowName(parent.getContext()));
        chatRecordItemView.setPicUrl(this.f33156d.getPic());
        return convertView;
    }

    public C9921l3(List<EMMessage> emMessageList) {
        this.f33153a = emMessageList;
    }
}
