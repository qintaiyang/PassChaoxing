package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.widget.NoteBookItem;
import com.fanzhou.p295ui.AbstractC26085a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18534l1 extends AbstractC26085a<NoteBook> {

    /* renamed from: d */
    public String f66977d;

    /* renamed from: e */
    public Context f66978e;

    /* renamed from: b */
    public void m72788b(String selectedItemId) {
        this.f66977d = selectedItemId;
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = new NoteBookItem(this.f66978e);
        }
        NoteBookItem noteBookItem = (NoteBookItem) convertView;
        NoteBook noteBook = (NoteBook) getItem(position);
        noteBookItem.setNoteBook(noteBook);
        noteBookItem.f68643h.setVisibility(8);
        if (m72787a(this.f66977d, noteBook.getCid())) {
            noteBookItem.f68644i.setVisibility(0);
            noteBookItem.f68644i.setImageResource(C8207R.drawable.iv_selected);
        } else {
            noteBookItem.f68644i.setVisibility(8);
        }
        if (TextUtils.isEmpty(noteBook.getCid())) {
            noteBookItem.f68647l.setVisibility(8);
            return convertView;
        }
        noteBookItem.f68647l.setVisibility(0);
        return convertView;
    }

    public C18534l1(Context context, List<NoteBook> dataList) {
        super(context, dataList);
        this.f66978e = context;
    }

    /* renamed from: a */
    private boolean m72787a(String str1, String str2) {
        if ((TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) || TextUtils.equals(str1, str2)) {
            return true;
        }
        return false;
    }
}
