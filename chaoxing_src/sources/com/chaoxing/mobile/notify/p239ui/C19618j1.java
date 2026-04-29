package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.notify.widget.ViewSummaryItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.ui.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19618j1 extends BaseAdapter {

    /* renamed from: a */
    public Context f71932a;

    /* renamed from: b */
    public boolean f71933b = false;

    /* renamed from: c */
    public int f71934c;

    /* renamed from: d */
    public String f71935d;

    /* renamed from: e */
    public ViewSummaryItem.InterfaceC19717c f71936e;

    /* renamed from: f */
    public List<Note> f71937f;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public void m77395a(boolean choiceModel) {
        this.f71933b = choiceModel;
    }

    /* renamed from: b */
    public void m77396b(List<Note> mListData) {
        this.f71937f = mListData;
    }

    /* renamed from: c */
    public void m77397c(ViewSummaryItem.InterfaceC19717c deleteItemListener) {
        this.f71936e = deleteItemListener;
    }

    /* renamed from: d */
    public void m77398d(int from) {
        this.f71934c = from;
    }

    /* renamed from: e */
    public void m77399e(String keyword) {
        this.f71935d = keyword;
    }

    /* renamed from: f */
    public final void m77400f(ViewSummaryItem viewSummaryItem, Note note) {
        viewSummaryItem.setChoiceModel(this.f71933b);
        viewSummaryItem.setFrom(this.f71934c);
        viewSummaryItem.setKeyword(this.f71935d);
        viewSummaryItem.setNote(note);
        viewSummaryItem.setDeleteItemListener(this.f71936e);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f71937f.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f71937f.get(position);
    }

    public C19618j1(Context context, List<Note> objList) {
        new ArrayList();
        this.f71932a = context;
        this.f71937f = objList;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        Object item = getItem(position);
        if (convertView == null) {
            convertView = new ViewSummaryItem(this.f71932a);
        }
        m77400f((ViewSummaryItem) convertView, (Note) item);
        return convertView;
    }
}
