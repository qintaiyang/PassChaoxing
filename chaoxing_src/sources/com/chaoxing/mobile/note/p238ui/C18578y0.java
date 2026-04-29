package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.viewmodel.NoteListViewModel;
import com.chaoxing.mobile.note.widget.NewNoteItem;
import com.chaoxing.mobile.note.widget.NoteBookHeJiItem;
import com.chaoxing.mobile.note.widget.NoteBookItem;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18578y0 extends BaseAdapter {

    /* renamed from: a */
    public Context f67350a;

    /* renamed from: b */
    public LayoutInflater f67351b;

    /* renamed from: d */
    public NoteBook f67353d;

    /* renamed from: e */
    public a f67354e;

    /* renamed from: f */
    public C17328d f67355f;

    /* renamed from: g */
    public boolean f67356g;

    /* renamed from: l */
    public int f67361l;

    /* renamed from: o */
    public UserFlower f67364o;

    /* renamed from: p */
    public NewNoteItem.InterfaceC18800h f67365p;

    /* renamed from: q */
    public boolean f67366q;

    /* renamed from: s */
    public boolean f67368s;

    /* renamed from: h */
    public List<Note> f67357h = new ArrayList();

    /* renamed from: i */
    public List<NoteBook> f67358i = new ArrayList();

    /* renamed from: j */
    public List<Parcelable> f67359j = new ArrayList();

    /* renamed from: k */
    public boolean f67360k = false;

    /* renamed from: m */
    public boolean f67362m = true;

    /* renamed from: n */
    public boolean f67363n = false;

    /* renamed from: r */
    public boolean f67367r = false;

    /* renamed from: c */
    public List<Parcelable> f67352c = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.y0$a */
    public interface a {
        /* renamed from: B4 */
        void mo69635B4(final Note note);

        /* renamed from: E8 */
        void mo69636E8(final Note note);

        /* renamed from: F3 */
        void mo69637F3();

        /* renamed from: G3 */
        void mo69639G3(NoteBook noteBook);

        /* renamed from: H6 */
        void mo69640H6(final Note note);

        /* renamed from: J */
        void mo69642J(NoteBook noteBook);

        /* renamed from: S2 */
        void mo69650S2(final NoteBook noteBook);

        /* renamed from: T8 */
        void mo69651T8(NoteBook noteBook);

        /* renamed from: X4 */
        void mo69655X4(final Note note);

        /* renamed from: Z7 */
        void mo69656Z7(NoteBook noteBook);

        /* renamed from: f9 */
        void mo69660f9(NoteInfo noteInfo);

        /* renamed from: h4 */
        void mo69664h4(final Note note);

        /* renamed from: k2 */
        void mo69669k2(final NoteBook noteBook);

        /* renamed from: p3 */
        void mo69673p3(final NoteBook noteBook);

        /* renamed from: s3 */
        void mo69675s3(final NoteBook noteBook);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public final boolean m73016a(Note note) {
        if (!this.f67367r) {
            List<Note> list = this.f67357h;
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
        List<Parcelable> list2 = this.f67359j;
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

    /* renamed from: b */
    public final boolean m73017b(NoteBook noteBook) {
        if (!this.f67367r) {
            List<NoteBook> list = this.f67358i;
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
        List<Parcelable> list2 = this.f67359j;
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

    /* renamed from: c */
    public void m73018c(boolean batchEdit) {
        this.f67368s = batchEdit;
    }

    /* renamed from: d */
    public void m73019d(boolean choiceModel) {
        this.f67356g = choiceModel;
    }

    /* renamed from: e */
    public void m73020e(C17328d contentItemListener) {
        this.f67355f = contentItemListener;
    }

    /* renamed from: f */
    public void m73021f(a deleteItemListener) {
        this.f67354e = deleteItemListener;
    }

    /* renamed from: g */
    public void m73022g(UserFlower friendFlowerData) {
        this.f67364o = friendFlowerData;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f67352c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f67352c.get(position);
    }

    /* renamed from: h */
    public void m73023h(int from) {
        this.f67361l = from;
    }

    /* renamed from: i */
    public void m73024i(boolean fromBatchEdit) {
        this.f67366q = fromBatchEdit;
    }

    /* renamed from: j */
    public void m73025j(List<Parcelable> listSelected) {
        this.f67359j = listSelected;
    }

    /* renamed from: k */
    public void m73026k(List<Note> listSelectedNote) {
        this.f67357h = listSelectedNote;
    }

    /* renamed from: l */
    public void m73027l(List<NoteBook> listSelectedNoteBook) {
        this.f67358i = listSelectedNoteBook;
    }

    /* renamed from: m */
    public void m73028m(boolean mixed) {
        this.f67367r = mixed;
    }

    /* renamed from: n */
    public void m73029n(NewNoteItem.InterfaceC18800h newContentItemListener) {
        this.f67365p = newContentItemListener;
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m73030o(NoteBook pNoteBook) {
        this.f67353d = pNoteBook;
    }

    /* renamed from: p */
    public void m73031p(List<Parcelable> objList) {
        this.f67352c = objList;
    }

    /* renamed from: q */
    public void m73032q(boolean searchMode) {
        this.f67360k = searchMode;
    }

    /* renamed from: r */
    public void m73033r(boolean showCount) {
        this.f67362m = showCount;
    }

    /* renamed from: s */
    public void m73034s(boolean showDragButton) {
        this.f67363n = showDragButton;
    }

    /* renamed from: t */
    public final void m73035t(NoteBookHeJiItem bookItem, final NoteBook noteBook) {
        if (noteBook == null) {
            return;
        }
        if ((!this.f67356g || this.f67361l == C10883e.f36826J) && !this.f67368s) {
            bookItem.f68629x.setVisibility(8);
        } else {
            bookItem.f68629x.setVisibility(0);
            bookItem.f68621p.setChecked(m73017b(noteBook));
        }
        bookItem.setNoteBook(noteBook);
        bookItem.setDeleteItemListener(this.f67354e);
        if (this.f67361l == C10883e.f36858h0) {
            bookItem.m74289g();
        } else {
            bookItem.setShowEditAndDelete(true);
        }
        if ((this.f67356g && this.f67361l != C10883e.f36826J) || this.f67368s) {
            bookItem.f68629x.setClickable(true);
            bookItem.f68629x.setVisibility(0);
        }
        if (TextUtils.equals(noteBook.getCid(), "-2") || TextUtils.equals(noteBook.getCid(), "-3") || TextUtils.equals(noteBook.getCid(), "-4")) {
            bookItem.m74287e();
        }
    }

    /* renamed from: u */
    public final void m73036u(NoteBookItem bookItem, final NoteBook noteBook) {
        if (noteBook == null) {
            return;
        }
        if ((!this.f67356g || this.f67361l == C10883e.f36826J) && !this.f67368s) {
            bookItem.f68659x.setVisibility(8);
        } else {
            bookItem.f68659x.setVisibility(0);
            bookItem.f68651p.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            bookItem.f68651p.setChecked(m73017b(noteBook));
        }
        bookItem.setNoteBook(noteBook);
        bookItem.setDeleteItemListener(this.f67354e);
        if (this.f67361l == C10883e.f36858h0) {
            bookItem.m74298h();
        } else {
            bookItem.setShowEditAndDelete(true);
        }
        if ((this.f67356g && this.f67361l != C10883e.f36826J) || this.f67368s) {
            bookItem.f68659x.setClickable(true);
            bookItem.f68659x.setVisibility(0);
        }
        if (TextUtils.equals(noteBook.getCid(), "-2") || TextUtils.equals(noteBook.getCid(), "-3") || TextUtils.equals(noteBook.getCid(), "-4") || TextUtils.equals(noteBook.getCid(), NoteListViewModel.f67886y)) {
            bookItem.m74296f();
            bookItem.f68651p.setButtonDrawable(C8207R.drawable.group_member_unablechecked);
            bookItem.f68659x.setClickable(false);
        }
    }

    /* renamed from: v */
    public final void m73037v(NewNoteItem noteItem, final Note note) {
        noteItem.setChoiceModel(this.f67356g);
        noteItem.m74241A(note, this.f67360k);
        if (this.f67356g || this.f67368s) {
            noteItem.f68518P.setVisibility(0);
            if (m73016a(note)) {
                noteItem.f68534o.setChecked(true);
            } else {
                noteItem.f68534o.setChecked(false);
            }
            noteItem.f68518P.setClickable(true);
        } else {
            noteItem.f68518P.setVisibility(8);
            noteItem.f68518P.setClickable(false);
        }
        noteItem.setContentItemListener(this.f67365p);
    }

    public C18578y0(Context context) {
        this.f67351b = LayoutInflater.from(context);
        this.f67350a = context;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        Object item = getItem(position);
        if (item instanceof NoteBook) {
            NoteBook noteBook = (NoteBook) item;
            if (noteBook.getCategory() == 5) {
                if (convertView == null || !(convertView instanceof NoteBookHeJiItem)) {
                    convertView = new NoteBookHeJiItem(this.f67350a);
                }
                NoteBookHeJiItem noteBookHeJiItem = (NoteBookHeJiItem) convertView;
                m73035t(noteBookHeJiItem, noteBook);
                noteBookHeJiItem.m74290h(!this.f67356g);
                noteBookHeJiItem.m74291i(false);
                return noteBookHeJiItem;
            }
            if (convertView == null || !(convertView instanceof NoteBookItem)) {
                convertView = new NoteBookItem(this.f67350a);
            }
            NoteBookItem noteBookItem = (NoteBookItem) convertView;
            m73036u(noteBookItem, noteBook);
            noteBookItem.m74300j(this.f67362m);
            noteBookItem.m74301k(this.f67363n);
            return noteBookItem;
        }
        if (item instanceof Note) {
            if (convertView == null || !(convertView instanceof NewNoteItem)) {
                convertView = new NewNoteItem(this.f67350a);
            }
            NewNoteItem newNoteItem = (NewNoteItem) convertView;
            Note note = (Note) item;
            newNoteItem.setFriendFlowerData(this.f67364o);
            if (this.f67361l == C10883e.f36858h0) {
                newNoteItem.setShowBottomBar(false);
            } else {
                newNoteItem.setShowBottomBar(true);
            }
            m73037v(newNoteItem, note);
            if (this.f67361l == C10883e.f36858h0) {
                newNoteItem.setTvNoteBookVisible(note);
            }
            if (this.f67366q) {
                newNoteItem.f68529j.setVisibility(8);
            }
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.y0$b */
    public static class b implements a {
        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: B4 */
        public void mo69635B4(Note note) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: E8 */
        public void mo69636E8(Note note) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: G3 */
        public void mo69639G3(NoteBook noteBook) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: H6 */
        public void mo69640H6(Note note) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a, com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem.InterfaceC18787c
        /* renamed from: J */
        public void mo69642J(NoteBook noteBook) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: S2 */
        public void mo69650S2(final NoteBook noteBook) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: T8 */
        public void mo69651T8(NoteBook noteBook) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: X4 */
        public void mo69655X4(Note note) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: Z7 */
        public void mo69656Z7(NoteBook noteBook) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: f9 */
        public void mo69660f9(NoteInfo noteInfo) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: h4 */
        public void mo69664h4(Note note) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: k2 */
        public void mo69669k2(NoteBook noteBook) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: p3 */
        public void mo69673p3(NoteBook noteBook) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: s3 */
        public void mo69675s3(NoteBook noteBook) {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
        /* renamed from: F3 */
        public void mo69637F3() {
        }
    }
}
