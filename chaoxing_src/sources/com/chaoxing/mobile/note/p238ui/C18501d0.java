package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.graphics.Color;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem;
import com.chaoxing.mobile.note.widget.MoveHeJiNoteItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18501d0 extends BaseAdapter {

    /* renamed from: a */
    public Context f66680a;

    /* renamed from: c */
    public NoteBook f66682c;

    /* renamed from: d */
    public C17328d f66683d;

    /* renamed from: e */
    public boolean f66684e;

    /* renamed from: j */
    public MoveHeJiNoteBookItem.InterfaceC18787c f66689j;

    /* renamed from: k */
    public MoveHeJiNoteItem.InterfaceC18789b f66690k;

    /* renamed from: l */
    public boolean f66691l;

    /* renamed from: m */
    public int f66692m;

    /* renamed from: f */
    public List<NoteInfo> f66685f = new ArrayList();

    /* renamed from: g */
    public List<NoteBook> f66686g = new ArrayList();

    /* renamed from: h */
    public List<Parcelable> f66687h = new ArrayList();

    /* renamed from: i */
    public boolean f66688i = false;

    /* renamed from: n */
    public int f66693n = 0;

    /* renamed from: o */
    public String f66694o = "";

    /* renamed from: b */
    public List<Parcelable> f66681b = new ArrayList();

    /* renamed from: c */
    public boolean m72588c(int position) {
        Parcelable parcelable;
        return position >= 0 && position < this.f66681b.size() - 1 && (parcelable = this.f66681b.get(position + 1)) != null && (parcelable instanceof NoteBook);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public final boolean m72586a(Note note) {
        List<NoteInfo> list = this.f66685f;
        if (list == null) {
            return false;
        }
        Iterator<NoteInfo> it = list.iterator();
        while (it.hasNext()) {
            if (note.getCid().equals(it.next().getCid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m72587b(NoteBook noteBook) {
        List<NoteBook> list = this.f66686g;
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

    /* renamed from: d */
    public void m72589d(boolean canChooseNoteBook) {
        this.f66691l = canChooseNoteBook;
    }

    /* renamed from: e */
    public void m72590e(boolean choiceModel) {
        this.f66684e = choiceModel;
    }

    /* renamed from: f */
    public void m72591f(C17328d contentItemListener) {
        this.f66683d = contentItemListener;
    }

    /* renamed from: g */
    public void m72592g(List<Parcelable> listSelected) {
        this.f66687h = listSelected;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f66681b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f66681b.get(position);
    }

    /* renamed from: h */
    public void m72593h(List<NoteInfo> listSelectedNote) {
        this.f66685f = listSelectedNote;
    }

    /* renamed from: i */
    public void m72594i(List<NoteBook> listSelectedNoteBook) {
        this.f66686g = listSelectedNoteBook;
    }

    /* renamed from: j */
    public void m72595j(NoteBook pNoteBook) {
        this.f66682c = pNoteBook;
    }

    /* renamed from: k */
    public void m72596k(int noteBookHeight, String bgColor) {
        this.f66693n = noteBookHeight;
        this.f66694o = bgColor;
    }

    /* renamed from: l */
    public void m72597l(List<Parcelable> objList) {
        this.f66681b = objList;
    }

    /* renamed from: m */
    public void m72598m(MoveHeJiNoteBookItem.InterfaceC18787c onHeJiClickListener) {
        this.f66689j = onHeJiClickListener;
    }

    /* renamed from: n */
    public void m72599n(MoveHeJiNoteItem.InterfaceC18789b onNoteHeJiClickListener) {
        this.f66690k = onNoteHeJiClickListener;
    }

    /* renamed from: o */
    public void m72600o(boolean searchMode) {
        this.f66688i = searchMode;
    }

    /* renamed from: p */
    public void m72601p(int sortMode) {
        this.f66692m = sortMode;
    }

    /* renamed from: q */
    public final void m72602q(MoveHeJiNoteBookItem noteBookItem, NoteBook note) {
        ViewGroup.LayoutParams layoutParams;
        if (this.f66684e && this.f66691l) {
            noteBookItem.f68432i.setVisibility(0);
            if (m72587b(note)) {
                noteBookItem.f68428e.setChecked(true);
            } else {
                noteBookItem.f68428e.setChecked(false);
            }
            noteBookItem.f68432i.setClickable(true);
        } else {
            noteBookItem.f68432i.setVisibility(8);
            noteBookItem.f68432i.setClickable(false);
        }
        if (this.f66693n > 0 && (layoutParams = noteBookItem.f68437n.getLayoutParams()) != null) {
            layoutParams.height = this.f66693n;
        }
        if (TextUtils.isEmpty(this.f66694o)) {
            return;
        }
        noteBookItem.f68426c.setBackgroundColor(Color.parseColor(this.f66694o));
    }

    /* renamed from: r */
    public final void m72603r(MoveHeJiNoteItem noteItem, NoteInfo note) {
        if (!this.f66684e) {
            noteItem.f68447h.setVisibility(8);
            noteItem.f68447h.setClickable(false);
            return;
        }
        noteItem.f68447h.setVisibility(0);
        if (m72586a(note)) {
            noteItem.f68444e.setChecked(true);
        } else {
            noteItem.f68444e.setChecked(false);
        }
        noteItem.f68447h.setClickable(true);
    }

    public C18501d0(Context context) {
        this.f66680a = context;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        Object item = getItem(position);
        if (item instanceof NoteBook) {
            NoteBook noteBook = (NoteBook) item;
            if (convertView == null || !(convertView instanceof MoveHeJiNoteBookItem)) {
                convertView = new MoveHeJiNoteBookItem(this.f66680a);
            }
            MoveHeJiNoteBookItem moveHeJiNoteBookItem = (MoveHeJiNoteBookItem) convertView;
            moveHeJiNoteBookItem.setOnHeJiClickListener(this.f66689j);
            moveHeJiNoteBookItem.m74184d(this.f66684e, this.f66691l);
            moveHeJiNoteBookItem.setNoteBook(noteBook);
            moveHeJiNoteBookItem.m74187g(this.f66692m);
            moveHeJiNoteBookItem.m74186f(m72588c(position));
            m72602q(moveHeJiNoteBookItem, noteBook);
            return moveHeJiNoteBookItem;
        }
        if (item instanceof NoteInfo) {
            if (convertView == null || !(convertView instanceof MoveHeJiNoteItem)) {
                convertView = new MoveHeJiNoteItem(this.f66680a);
            }
            MoveHeJiNoteItem moveHeJiNoteItem = (MoveHeJiNoteItem) convertView;
            NoteInfo noteInfo = (NoteInfo) item;
            moveHeJiNoteItem.setChoiceModel(this.f66684e);
            moveHeJiNoteItem.setOnNoteHeJiClickListener(this.f66690k);
            moveHeJiNoteItem.setNote(noteInfo);
            m72603r(moveHeJiNoteItem, noteInfo);
            int i11 = this.f66692m;
            if (i11 == 2) {
                moveHeJiNoteItem.m74194g(false);
                return convertView;
            }
            if (i11 == 1) {
                moveHeJiNoteItem.m74194g(true);
            }
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
