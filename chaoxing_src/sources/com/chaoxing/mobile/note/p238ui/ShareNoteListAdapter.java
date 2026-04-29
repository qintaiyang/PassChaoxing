package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.ShareNoteBook;
import com.chaoxing.mobile.note.widget.NoteBookItem;
import com.chaoxing.mobile.note.widget.ShareNoteItemView;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareNoteListAdapter extends BaseAdapter {

    /* renamed from: a */
    public List<Parcelable> f65556a;

    /* renamed from: b */
    public ShareNoteItemView.InterfaceC18927h f65557b;

    /* renamed from: e */
    public boolean f65560e;

    /* renamed from: c */
    public boolean f65558c = false;

    /* renamed from: f */
    public List<Note> f65561f = new ArrayList();

    /* renamed from: g */
    public List<NoteBook> f65562g = new ArrayList();

    /* renamed from: h */
    public List<Parcelable> f65563h = new ArrayList();

    /* renamed from: i */
    public boolean f65564i = false;

    /* renamed from: d */
    public String f65559d = AccountManager.m97946E().m97969F().getUid();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        NOTE_BOOK,
        NOTE_INFO
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Parcelable getItem(int position) {
        return this.f65556a.get(position);
    }

    /* renamed from: c */
    public boolean m71316c() {
        return this.f65560e;
    }

    /* renamed from: d */
    public final boolean m71317d(Note note) {
        if (!this.f65564i) {
            List<Note> list = this.f65561f;
            if (list == null) {
                return false;
            }
            Iterator<Note> it = list.iterator();
            while (it.hasNext()) {
                if (note.getCid().equals(it.next().getCid())) {
                    return true;
                }
            }
            return false;
        }
        List<Parcelable> list2 = this.f65563h;
        if (list2 == null) {
            return false;
        }
        for (Parcelable parcelable : list2) {
            if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                if (note.getCid().equals(((Note) parcelable).getCid())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m71318e(ShareNoteBook noteBook) {
        if (!this.f65564i) {
            List<NoteBook> list = this.f65562g;
            if (list == null) {
                return false;
            }
            Iterator<NoteBook> it = list.iterator();
            while (it.hasNext()) {
                if (noteBook.getCid().equals(it.next().getCid())) {
                    return true;
                }
            }
            return false;
        }
        List<Parcelable> list2 = this.f65563h;
        if (list2 == null) {
            return false;
        }
        for (Parcelable parcelable : list2) {
            if ((parcelable instanceof NoteBook) && noteBook.getCid().equals(((NoteBook) parcelable).getCid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m71319f(boolean choiceModel) {
        this.f65560e = choiceModel;
    }

    /* renamed from: g */
    public void m71320g(ShareNoteItemView.InterfaceC18927h contentItemListener) {
        this.f65557b = contentItemListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Parcelable> list = this.f65556a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void m71321h(boolean fromNoteBook) {
        this.f65558c = fromNoteBook;
    }

    /* renamed from: i */
    public void m71322i(List<Parcelable> list) {
        this.f65556a = list;
    }

    /* renamed from: j */
    public void m71323j(List<Parcelable> listSelected) {
        this.f65563h = listSelected;
    }

    /* renamed from: k */
    public void m71324k(List<Note> listSelectedNote) {
        this.f65561f = listSelectedNote;
    }

    /* renamed from: l */
    public void m71325l(List<NoteBook> listSelectedNoteBook) {
        this.f65562g = listSelectedNoteBook;
    }

    /* renamed from: m */
    public void m71326m(boolean mixed) {
        this.f65564i = mixed;
    }

    /* renamed from: n */
    public final void m71327n(NoteBookItem bookItem, ShareNoteBook noteBook) {
        if (noteBook == null) {
            return;
        }
        bookItem.setNoteBook(noteBook);
        if (!this.f65560e) {
            bookItem.f68659x.setClickable(false);
            bookItem.f68659x.setVisibility(8);
        } else {
            bookItem.f68651p.setChecked(m71318e(noteBook));
            bookItem.f68659x.setClickable(true);
            bookItem.f68659x.setVisibility(0);
        }
    }

    /* renamed from: o */
    public final void m71328o(ShareNoteItemView noteItem, NoteInfo noteInfo) {
        noteItem.setChoiceModel(this.f65560e);
        noteItem.setNoteInfo(noteInfo);
        if (!this.f65560e) {
            noteItem.f69200D.setVisibility(8);
            noteItem.f69200D.setClickable(false);
            return;
        }
        noteItem.f69200D.setVisibility(0);
        if (m71317d(noteInfo)) {
            noteItem.f69201E.setChecked(true);
        } else {
            noteItem.f69201E.setChecked(false);
        }
        noteItem.f69200D.setClickable(true);
    }

    public ShareNoteListAdapter(Context context) {
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (getItem(position) instanceof ShareNoteBook) {
            return ViewType.NOTE_BOOK.ordinal();
        }
        return ViewType.NOTE_INFO.ordinal();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (getItemViewType(position) == ViewType.NOTE_BOOK.ordinal()) {
            if (convertView == null) {
                convertView = new NoteBookItem(parent.getContext());
            }
            NoteBookItem noteBookItem = (NoteBookItem) convertView;
            ShareNoteBook shareNoteBook = (ShareNoteBook) getItem(position);
            noteBookItem.f68649n.setVisibility(0);
            m71327n(noteBookItem, shareNoteBook);
            return convertView;
        }
        if (convertView == null) {
            convertView = new ShareNoteItemView(parent.getContext());
        }
        ShareNoteItemView shareNoteItemView = (ShareNoteItemView) convertView;
        shareNoteItemView.setFromNoteBook(this.f65558c);
        NoteInfo noteInfo = (NoteInfo) getItem(position);
        shareNoteItemView.setContentItemListener(this.f65557b);
        m71328o(shareNoteItemView, noteInfo);
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ViewType.values().length;
    }
}
