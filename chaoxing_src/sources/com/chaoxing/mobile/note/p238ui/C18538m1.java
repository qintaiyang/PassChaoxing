package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.note.C17327c;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.widget.ShareCommomLogItemView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18538m1 extends BaseAdapter {

    /* renamed from: a */
    public List<Parcelable> f66994a;

    /* renamed from: b */
    public C17327c f66995b;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Parcelable getItem(int position) {
        return this.f66994a.get(position);
    }

    /* renamed from: c */
    public void m72797c(C17327c contentItemListener) {
        this.f66995b = contentItemListener;
    }

    /* renamed from: d */
    public void m72798d(List<Parcelable> list) {
        this.f66994a = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Parcelable> list = this.f66994a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public C18538m1(Context context) {
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        NoteInfo noteInfo = (NoteInfo) getItem(position);
        if (convertView == null || !(convertView instanceof ShareCommomLogItemView)) {
            convertView = new ShareCommomLogItemView(parent.getContext());
        }
        ShareCommomLogItemView shareCommomLogItemView = (ShareCommomLogItemView) convertView;
        shareCommomLogItemView.setNoteInfo(noteInfo);
        shareCommomLogItemView.setContentItemListener(this.f66995b);
        shareCommomLogItemView.m74466d();
        return shareCommomLogItemView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
