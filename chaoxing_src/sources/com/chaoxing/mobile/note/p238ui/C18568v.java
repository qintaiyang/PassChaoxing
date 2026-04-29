package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.widget.NewHeJiItem;
import com.chaoxing.mobile.note.widget.NewNoteItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18568v extends BaseAdapter {

    /* renamed from: a */
    public Context f67278a;

    /* renamed from: b */
    public LayoutInflater f67279b;

    /* renamed from: d */
    public NoteBook f67281d;

    /* renamed from: e */
    public C17328d f67282e;

    /* renamed from: f */
    public boolean f67283f;

    /* renamed from: g */
    public List<Note> f67284g = new ArrayList();

    /* renamed from: h */
    public List<NoteBook> f67285h = new ArrayList();

    /* renamed from: i */
    public List<Parcelable> f67286i = new ArrayList();

    /* renamed from: c */
    public List<Parcelable> f67280c = new ArrayList();

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public void m72983a(boolean choiceModel) {
        this.f67283f = choiceModel;
    }

    /* renamed from: b */
    public void m72984b(C17328d contentItemListener) {
        this.f67282e = contentItemListener;
    }

    /* renamed from: c */
    public void m72985c(List<Parcelable> listSelected) {
        this.f67286i = listSelected;
    }

    /* renamed from: d */
    public void m72986d(List<Note> listSelectedNote) {
        this.f67284g = listSelectedNote;
    }

    /* renamed from: e */
    public void m72987e(List<NoteBook> listSelectedNoteBook) {
        this.f67285h = listSelectedNoteBook;
    }

    /* renamed from: f */
    public void m72988f(NoteBook pNoteBook) {
        this.f67281d = pNoteBook;
    }

    /* renamed from: g */
    public void m72989g(List<Parcelable> objList) {
        this.f67280c = objList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f67280c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f67280c.get(position);
    }

    public C18568v(Context context) {
        this.f67279b = LayoutInflater.from(context);
        this.f67278a = context;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        Object item = getItem(position);
        if (item instanceof NoteBook) {
            if (convertView == null || !(convertView instanceof NewHeJiItem)) {
                convertView = new NewHeJiItem(this.f67278a);
            }
            return (NewHeJiItem) convertView;
        }
        if (item instanceof Note) {
            if (convertView == null || !(convertView instanceof NewNoteItem)) {
                convertView = new NewNoteItem(this.f67278a);
            }
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
