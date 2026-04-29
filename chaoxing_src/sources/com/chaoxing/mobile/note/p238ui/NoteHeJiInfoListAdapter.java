package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.InterfaceC14132d;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteHeJiPraiseItem;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.views.NoteHeJiPraiseViewHolder;
import com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder;
import com.chaoxing.mobile.note.views.NoteSubReplyViewHolder;
import com.chaoxing.mobile.note.widget.HeJiListAddNoteView;
import com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem;
import com.chaoxing.mobile.note.widget.NoteHeJiInfoListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiInfoListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f64501a;

    /* renamed from: b */
    public LayoutInflater f64502b;

    /* renamed from: d */
    public NoteBook f64504d;

    /* renamed from: e */
    public C17328d f64505e;

    /* renamed from: f */
    public boolean f64506f;

    /* renamed from: k */
    public NoteBookHeJiInfoListItem.InterfaceC18815f f64511k;

    /* renamed from: l */
    public NoteHeJiInfoListItem.InterfaceC18860d f64512l;

    /* renamed from: n */
    public InterfaceC14132d f64514n;

    /* renamed from: o */
    public HeJiListAddNoteView.InterfaceC18783a f64515o;

    /* renamed from: p */
    public int f64516p;

    /* renamed from: r */
    public int f64518r;

    /* renamed from: s */
    public int f64519s;

    /* renamed from: t */
    public boolean f64520t;

    /* renamed from: u */
    public boolean f64521u;

    /* renamed from: w */
    public NoteHeJiPraiseViewHolder.InterfaceC18694c f64523w;

    /* renamed from: g */
    public List<Note> f64507g = new ArrayList();

    /* renamed from: h */
    public List<NoteBook> f64508h = new ArrayList();

    /* renamed from: i */
    public List<Parcelable> f64509i = new ArrayList();

    /* renamed from: j */
    public boolean f64510j = false;

    /* renamed from: m */
    public int f64513m = 0;

    /* renamed from: q */
    public int f64517q = 8;

    /* renamed from: v */
    public boolean f64522v = false;

    /* renamed from: c */
    public List<Parcelable> f64503c = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        NOTE,
        NOTEBOOK,
        ADDNOTEFOOTER,
        ITEM_REPLY,
        ITEM_SUB_REPLY,
        ITEM_PRAISE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListAdapter$a */
    public static class C17930a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f64524a;

        /* renamed from: b */
        public NoteBook f64525b;

        /* renamed from: c */
        public View f64526c;

        /* renamed from: d */
        public View f64527d;

        /* renamed from: e */
        public CheckBox f64528e;

        /* renamed from: f */
        public ImageView f64529f;

        /* renamed from: g */
        public NoteBookHeJiInfoListItem.InterfaceC18815f f64530g;

        /* renamed from: h */
        public RelativeLayout f64531h;

        /* renamed from: i */
        public boolean f64532i;

        /* renamed from: j */
        public TextView f64533j;

        /* renamed from: k */
        public TextView f64534k;

        /* renamed from: l */
        public boolean f64535l;

        /* renamed from: m */
        public NoteBookHeJiInfoListItem f64536m;

        /* renamed from: n */
        public View f64537n;

        /* renamed from: j */
        public void m70209j(int resid) {
            this.f64526c.setBackgroundResource(resid);
        }

        /* renamed from: k */
        public void m70210k(int color) {
            this.f64526c.setBackgroundColor(color);
        }

        /* renamed from: l */
        public void m70211l(boolean choiceModel) {
            this.f64532i = choiceModel;
            NoteBookHeJiInfoListItem noteBookHeJiInfoListItem = this.f64536m;
            if (noteBookHeJiInfoListItem != null) {
                noteBookHeJiInfoListItem.setChoiceModel(choiceModel);
            }
        }

        /* renamed from: m */
        public void m70212m(boolean cooperate) {
            this.f64535l = cooperate;
            NoteBookHeJiInfoListItem noteBookHeJiInfoListItem = this.f64536m;
            if (noteBookHeJiInfoListItem != null) {
                noteBookHeJiInfoListItem.setCooperate(cooperate);
            }
        }

        /* renamed from: n */
        public void m70213n(NoteBook noteBook, boolean isShow, boolean hasChild) {
            this.f64525b = noteBook;
            NoteBookHeJiInfoListItem noteBookHeJiInfoListItem = this.f64536m;
            if (noteBookHeJiInfoListItem != null) {
                noteBookHeJiInfoListItem.setNoteBook(noteBook);
                this.f64536m.setArrowShow(hasChild);
                this.f64536m.m74282f(isShow);
            }
        }

        /* renamed from: o */
        public void m70214o(NoteBookHeJiInfoListItem.InterfaceC18815f onHeJiClickListener) {
            this.f64530g = onHeJiClickListener;
            NoteBookHeJiInfoListItem noteBookHeJiInfoListItem = this.f64536m;
            if (noteBookHeJiInfoListItem != null) {
                noteBookHeJiInfoListItem.setOnHeJiClickListener(onHeJiClickListener);
            }
        }

        /* renamed from: p */
        public void m70215p(boolean show) {
            NoteBookHeJiInfoListItem noteBookHeJiInfoListItem = this.f64536m;
            if (noteBookHeJiInfoListItem != null) {
                noteBookHeJiInfoListItem.setShowEditAndDelete(show);
            }
        }

        public C17930a(NoteBookHeJiInfoListItem itemView) {
            super(itemView);
            this.f64536m = itemView;
            this.f64524a = itemView.f68584a;
            this.f64526c = itemView.f68586c;
            this.f64527d = itemView.f68587d;
            this.f64528e = itemView.f68588e;
            this.f64529f = itemView.f68589f;
            this.f64534k = itemView.f68596m;
            this.f64531h = itemView.f68593j;
            this.f64533j = itemView.f68595l;
            this.f64537n = itemView.f68599p;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListAdapter$b */
    public static class C17931b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f64538a;

        /* renamed from: b */
        public View f64539b;

        /* renamed from: c */
        public View f64540c;

        /* renamed from: d */
        public CheckBox f64541d;

        /* renamed from: e */
        public NoteHeJiInfoListItem.InterfaceC18860d f64542e;

        /* renamed from: f */
        public RelativeLayout f64543f;

        /* renamed from: g */
        public TextView f64544g;

        /* renamed from: h */
        public TextView f64545h;

        /* renamed from: i */
        public boolean f64546i;

        /* renamed from: j */
        public NoteHeJiInfoListItem f64547j;

        /* renamed from: k */
        public NoteInfo f64548k;

        /* renamed from: l */
        public int f64549l;

        /* renamed from: j */
        public void m70216j(boolean choiceModel) {
            this.f64546i = choiceModel;
            NoteHeJiInfoListItem noteHeJiInfoListItem = this.f64547j;
            if (noteHeJiInfoListItem != null) {
                noteHeJiInfoListItem.setChoiceModel(choiceModel);
            }
        }

        /* renamed from: k */
        public void m70217k(NoteInfo note, int position) {
            this.f64548k = note;
            this.f64549l = position;
            NoteHeJiInfoListItem noteHeJiInfoListItem = this.f64547j;
            if (noteHeJiInfoListItem != null) {
                noteHeJiInfoListItem.m74398g(note, position);
            }
        }

        /* renamed from: l */
        public void m70218l(NoteHeJiInfoListItem.InterfaceC18860d onHeJiClickListener) {
            this.f64542e = onHeJiClickListener;
            NoteHeJiInfoListItem noteHeJiInfoListItem = this.f64547j;
            if (noteHeJiInfoListItem != null) {
                noteHeJiInfoListItem.setOnNoteHeJiClickListener(onHeJiClickListener);
            }
        }

        public C17931b(NoteHeJiInfoListItem itemView) {
            super(itemView);
            this.f64547j = itemView;
            this.f64538a = itemView.f68783a;
            this.f64539b = itemView.f68785c;
            this.f64540c = itemView.f68786d;
            this.f64541d = itemView.f68787e;
            this.f64543f = itemView.f68790h;
            this.f64544g = itemView.f68792j;
            this.f64545h = itemView.f68793k;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: q */
    public boolean m70200q(int position) {
        if (position >= 0 && position <= this.f64503c.size() - 1) {
            Parcelable parcelable = this.f64503c.get(position);
            if (!(parcelable instanceof NoteBook)) {
                return false;
            }
            NoteBook noteBook = (NoteBook) parcelable;
            if (noteBook.getChildList() != null && !noteBook.getChildList().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    public boolean m70201r(int position) {
        Parcelable parcelable;
        return position >= 0 && position < this.f64503c.size() - 1 && (parcelable = this.f64503c.get(position + 1)) != null && (parcelable instanceof NoteBook);
    }

    /* renamed from: A */
    public void m70184A(NoteBook pNoteBook) {
        this.f64504d = pNoteBook;
    }

    /* renamed from: B */
    public void m70185B(List<Parcelable> objList) {
        this.f64503c = objList;
        m70198o();
    }

    /* renamed from: C */
    public void m70186C(HeJiListAddNoteView.InterfaceC18783a onAddHeJiNoteListener) {
        this.f64515o = onAddHeJiNoteListener;
    }

    /* renamed from: D */
    public void m70187D(NoteBookHeJiInfoListItem.InterfaceC18815f onHeJiClickListener) {
        this.f64511k = onHeJiClickListener;
    }

    /* renamed from: E */
    public void m70188E(NoteHeJiInfoListItem.InterfaceC18860d onNoteHeJiClickListener) {
        this.f64512l = onNoteHeJiClickListener;
    }

    /* renamed from: F */
    public void m70189F(NoteHeJiPraiseViewHolder.InterfaceC18694c onNoteHeJiOrderListener) {
        this.f64523w = onNoteHeJiOrderListener;
    }

    /* renamed from: G */
    public void m70190G(int visibility) {
        this.f64516p = visibility;
    }

    /* renamed from: H */
    public void m70191H(int count) {
        this.f64519s = count;
    }

    /* renamed from: I */
    public void m70192I(InterfaceC14132d replyListener) {
        this.f64514n = replyListener;
    }

    /* renamed from: J */
    public void m70193J(int replyOrder) {
        this.f64518r = replyOrder;
    }

    /* renamed from: K */
    public void m70194K(boolean enable) {
        this.f64521u = enable;
    }

    /* renamed from: L */
    public void m70195L(boolean searchMode) {
        this.f64510j = searchMode;
    }

    /* renamed from: N */
    public void m70196N(boolean show) {
        this.f64520t = show;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f64503c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Parcelable parcelable = this.f64503c.get(position);
        return parcelable instanceof Note ? ItemType.NOTE.ordinal() : parcelable instanceof NoteBook ? ItemType.NOTEBOOK.ordinal() : parcelable instanceof CooperateNoteReply ? ((CooperateNoteReply) parcelable).getParent_id() == -1 ? ItemType.ITEM_REPLY.ordinal() : ItemType.ITEM_SUB_REPLY.ordinal() : parcelable instanceof NoteHeJiPraiseItem ? ItemType.ITEM_PRAISE.ordinal() : ItemType.ADDNOTEFOOTER.ordinal();
    }

    /* renamed from: n */
    public Parcelable m70197n(int position) {
        if (position < 0 || position >= this.f64503c.size()) {
            return null;
        }
        return this.f64503c.get(position);
    }

    /* renamed from: o */
    public int m70198o() {
        List<Parcelable> list = this.f64503c;
        int i11 = 0;
        if (list == null || list.isEmpty()) {
            this.f64513m = 0;
            return 0;
        }
        Iterator<Parcelable> it = this.f64503c.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof NoteBook) {
                i11++;
            }
        }
        this.f64513m = i11;
        return i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == ItemType.NOTE.ordinal() ? new C17931b(new NoteHeJiInfoListItem(this.f64501a)) : viewType == ItemType.NOTEBOOK.ordinal() ? new C17930a(new NoteBookHeJiInfoListItem(this.f64501a)) : viewType == ItemType.ITEM_REPLY.ordinal() ? new NoteMainPartReplyViewHolder(LayoutInflater.from(this.f64501a).inflate(C8207R.layout.item_note_main_part_reply, parent, false)) : viewType == ItemType.ITEM_SUB_REPLY.ordinal() ? new NoteSubReplyViewHolder(LayoutInflater.from(this.f64501a).inflate(C8207R.layout.item_topic_sub_reply, parent, false)) : viewType == ItemType.ITEM_PRAISE.ordinal() ? new NoteHeJiPraiseViewHolder(LayoutInflater.from(this.f64501a).inflate(C8207R.layout.view_note_heji_praise_item, parent, false)) : new HeJiListAddNoteView(LayoutInflater.from(this.f64501a).inflate(C8207R.layout.fragment_note_heji_info_list_footer, parent, false));
    }

    /* renamed from: p */
    public boolean m70199p() {
        return this.f64522v;
    }

    /* renamed from: s */
    public void m70202s(boolean choiceModel) {
        this.f64506f = choiceModel;
    }

    /* renamed from: t */
    public void m70203t(C17328d contentItemListener) {
        this.f64505e = contentItemListener;
    }

    /* renamed from: u */
    public void m70204u(boolean cooperate) {
        this.f64522v = cooperate;
    }

    /* renamed from: v */
    public void m70205v(List<Parcelable> listSelected) {
        this.f64509i = listSelected;
    }

    /* renamed from: w */
    public void m70206w(List<Note> listSelectedNote) {
        this.f64507g = listSelectedNote;
    }

    /* renamed from: x */
    public void m70207x(List<NoteBook> listSelectedNoteBook) {
        this.f64508h = listSelectedNoteBook;
    }

    /* renamed from: y */
    public void m70208y(int visibility) {
        this.f64517q = visibility;
    }

    public NoteHeJiInfoListAdapter(Context context) {
        this.f64502b = LayoutInflater.from(context);
        this.f64501a = context;
    }

    /* renamed from: M */
    private void m70182M(NoteSubReplyViewHolder subReplyViewHolder, CooperateNoteReply item, int position) throws Resources.NotFoundException {
        subReplyViewHolder.m73997u(item, position);
        subReplyViewHolder.m74000y(this.f64514n);
    }

    /* renamed from: z */
    private void m70183z(NoteMainPartReplyViewHolder mainReplyViewHolder, CooperateNoteReply item, int position) throws Resources.NotFoundException {
        mainReplyViewHolder.m73977y(item, position);
        mainReplyViewHolder.m73962F(this.f64514n);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException, NumberFormatException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        int itemViewType = getItemViewType(position);
        if (itemViewType == ItemType.NOTE.ordinal()) {
            C17931b c17931b = (C17931b) holder;
            NoteInfo noteInfo = (NoteInfo) this.f64503c.get(position);
            c17931b.m70218l(this.f64512l);
            c17931b.m70216j(this.f64506f);
            c17931b.m70217k(noteInfo, position);
            return;
        }
        if (itemViewType == ItemType.NOTEBOOK.ordinal()) {
            C17930a c17930a = (C17930a) holder;
            NoteBook noteBook = (NoteBook) this.f64503c.get(position);
            c17930a.m70214o(this.f64511k);
            c17930a.m70211l(this.f64506f);
            c17930a.m70212m(this.f64522v);
            c17930a.m70213n(noteBook, m70201r(position), m70200q(position));
            boolean z11 = true;
            if (this.f64513m <= 1) {
                z11 = false;
            }
            c17930a.m70215p(z11);
            return;
        }
        if (itemViewType == ItemType.ITEM_REPLY.ordinal()) {
            m70183z((NoteMainPartReplyViewHolder) holder, (CooperateNoteReply) this.f64503c.get(position), position);
            return;
        }
        if (itemViewType == ItemType.ITEM_SUB_REPLY.ordinal()) {
            m70182M((NoteSubReplyViewHolder) holder, (CooperateNoteReply) this.f64503c.get(position), position);
            return;
        }
        if (itemViewType == ItemType.ITEM_PRAISE.ordinal()) {
            NoteHeJiPraiseViewHolder noteHeJiPraiseViewHolder = (NoteHeJiPraiseViewHolder) holder;
            noteHeJiPraiseViewHolder.m73941q(this.f64516p);
            noteHeJiPraiseViewHolder.m73944t(this.f64518r);
            noteHeJiPraiseViewHolder.m73943s(this.f64519s);
            noteHeJiPraiseViewHolder.m73938n(this.f64517q);
            noteHeJiPraiseViewHolder.m73945u(this.f64521u);
            noteHeJiPraiseViewHolder.m73947w(this.f64520t);
            noteHeJiPraiseViewHolder.m73940p(this.f64523w);
            noteHeJiPraiseViewHolder.m73939o((NoteHeJiPraiseItem) this.f64503c.get(position), position);
            return;
        }
        ((HeJiListAddNoteView) holder).m74170l(this.f64515o);
    }
}
