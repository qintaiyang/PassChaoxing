package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.note.widget.NoteBookHeJiItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18560s0 extends BaseAdapter {

    /* renamed from: a */
    public Context f67144a;

    /* renamed from: b */
    public LayoutInflater f67145b;

    /* renamed from: d */
    public NoteBook f67147d;

    /* renamed from: e */
    public C18578y0.a f67148e;

    /* renamed from: f */
    public boolean f67149f;

    /* renamed from: i */
    public int f67152i;

    /* renamed from: m */
    public boolean f67156m;

    /* renamed from: g */
    public List<NoteBook> f67150g = new ArrayList();

    /* renamed from: h */
    public boolean f67151h = false;

    /* renamed from: j */
    public boolean f67153j = true;

    /* renamed from: k */
    public boolean f67154k = false;

    /* renamed from: l */
    public boolean f67155l = false;

    /* renamed from: n */
    public boolean f67157n = true;

    /* renamed from: c */
    public List<NoteBook> f67146c = new ArrayList();

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public final boolean m72899a(NoteBook noteBook) {
        List<NoteBook> list;
        if (this.f67155l || (list = this.f67150g) == null) {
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

    /* renamed from: b */
    public void m72900b(boolean batchEdit) {
        this.f67156m = batchEdit;
    }

    /* renamed from: c */
    public void m72901c(boolean choiceModel) {
        this.f67149f = choiceModel;
    }

    /* renamed from: d */
    public void m72902d(C18578y0.a deleteItemListener) {
        this.f67148e = deleteItemListener;
    }

    /* renamed from: e */
    public void m72903e(int from) {
        this.f67152i = from;
    }

    /* renamed from: f */
    public void m72904f(List<NoteBook> listSelectedNoteBook) {
        this.f67150g = listSelectedNoteBook;
    }

    /* renamed from: g */
    public void m72905g(boolean mixed) {
        this.f67155l = mixed;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f67146c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f67146c.get(position);
    }

    /* renamed from: h */
    public void m72906h(boolean my2) {
        this.f67157n = my2;
    }

    /* renamed from: i */
    public void m72907i(NoteBook pNoteBook) {
        this.f67147d = pNoteBook;
    }

    /* renamed from: j */
    public void m72908j(List<NoteBook> objList) {
        this.f67146c = objList;
    }

    /* renamed from: k */
    public void m72909k(boolean searchMode) {
        this.f67151h = searchMode;
    }

    /* renamed from: l */
    public final void m72910l(NoteBookHeJiItem bookItem, final NoteBook noteBook) {
        if (noteBook == null) {
            return;
        }
        if ((!this.f67149f || this.f67152i == C10883e.f36826J) && !this.f67156m) {
            bookItem.f68629x.setVisibility(8);
        } else {
            bookItem.f68629x.setVisibility(0);
            bookItem.f68621p.setChecked(m72899a(noteBook));
        }
        bookItem.setNoteBook(noteBook);
        bookItem.setDeleteItemListener(this.f67148e);
        if (this.f67152i == C10883e.f36858h0) {
            bookItem.m74289g();
        } else {
            bookItem.setShowEditAndDelete(true);
        }
        if ((this.f67149f && this.f67152i != C10883e.f36826J) || this.f67156m) {
            bookItem.f68629x.setClickable(true);
            bookItem.f68629x.setVisibility(0);
        }
        if (TextUtils.equals(noteBook.getCid(), "-2") || TextUtils.equals(noteBook.getCid(), "-3") || TextUtils.equals(noteBook.getCid(), "-4")) {
            bookItem.m74287e();
        }
    }

    public C18560s0(Context context) {
        this.f67145b = LayoutInflater.from(context);
        this.f67144a = context;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        Object item = getItem(position);
        if (convertView == null || !(convertView instanceof NoteBookHeJiItem)) {
            convertView = new NoteBookHeJiItem(this.f67144a);
        }
        NoteBookHeJiItem noteBookHeJiItem = (NoteBookHeJiItem) convertView;
        m72910l(noteBookHeJiItem, (NoteBook) item);
        if (this.f67157n) {
            noteBookHeJiItem.m74290h(!this.f67149f);
        } else {
            noteBookHeJiItem.m74290h(false);
        }
        noteBookHeJiItem.m74291i(this.f67154k);
        return convertView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
