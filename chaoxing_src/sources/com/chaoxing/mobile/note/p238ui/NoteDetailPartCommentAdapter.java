package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.InterfaceC14132d;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.note.bean.NotePartReplyContent;
import com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder;
import com.chaoxing.mobile.note.views.NoteSubReplyViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteDetailPartCommentAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: g */
    public static final int f64427g = 400;

    /* renamed from: h */
    public static final int f64428h = 450;

    /* renamed from: i */
    public static final int f64429i = 500;

    /* renamed from: a */
    public final Context f64430a;

    /* renamed from: b */
    public List<Parcelable> f64431b;

    /* renamed from: c */
    public UserAuth f64432c;

    /* renamed from: d */
    public ReplyAuth f64433d;

    /* renamed from: e */
    public OperationAuth f64434e;

    /* renamed from: f */
    public InterfaceC14132d f64435f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteDetailPartCommentAdapter$a */
    public class C17918a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f64436a;

        /* renamed from: b */
        public TextView f64437b;

        /* renamed from: c */
        public NotePartReplyContent f64438c;

        public C17918a(@NonNull View itemView) {
            super(itemView);
            this.f64436a = itemView.findViewById(C8207R.id.line);
            this.f64437b = (TextView) itemView.findViewById(C8207R.id.tvContent);
        }

        /* renamed from: l */
        public final void m70111l(NotePartReplyContent replyContent) {
            this.f64438c = replyContent;
            if (replyContent != null) {
                this.f64437b.setText(replyContent.getContent());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Parcelable> list = this.f64431b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position < 0 || position >= this.f64431b.size()) {
            return -1;
        }
        Parcelable parcelable = this.f64431b.get(position);
        return parcelable instanceof CooperateNoteReply ? ((CooperateNoteReply) parcelable).getParent_id() == -1 ? 400 : 450 : parcelable instanceof NotePartReplyContent ? 500 : 0;
    }

    /* renamed from: n */
    public void m70102n(List<Parcelable> list) {
        this.f64431b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 400) {
            return new NoteMainPartReplyViewHolder(LayoutInflater.from(this.f64430a).inflate(C8207R.layout.item_note_main_part_reply, parent, false));
        }
        if (viewType == 450) {
            return new NoteSubReplyViewHolder(LayoutInflater.from(this.f64430a).inflate(C8207R.layout.item_topic_sub_reply, parent, false));
        }
        if (viewType == 500) {
            return new C17918a(LayoutInflater.from(this.f64430a).inflate(C8207R.layout.item_note_main_part_reply_content, parent, false));
        }
        return null;
    }

    /* renamed from: p */
    public void m70104p(ReplyAuth replyAuth) {
        this.f64433d = replyAuth;
    }

    /* renamed from: q */
    public void m70105q(InterfaceC14132d replyListener) {
        this.f64435f = replyListener;
    }

    /* renamed from: s */
    public void m70107s(UserAuth userAuth) {
        this.f64432c = userAuth;
    }

    /* renamed from: t */
    public void m70108t(OperationAuth mOperationAuth) {
        this.f64434e = mOperationAuth;
    }

    public NoteDetailPartCommentAdapter(Context context) {
        this.f64430a = context;
    }

    /* renamed from: o */
    public final void m70103o(NoteMainPartReplyViewHolder mainReplyViewHolder, CooperateNoteReply item, int position) throws Resources.NotFoundException {
        mainReplyViewHolder.m73977y(item, position);
        mainReplyViewHolder.m73962F(this.f64435f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        int iM23592a = 0;
        if (holder instanceof NoteMainPartReplyViewHolder) {
            NoteMainPartReplyViewHolder noteMainPartReplyViewHolder = (NoteMainPartReplyViewHolder) holder;
            m70103o(noteMainPartReplyViewHolder, (CooperateNoteReply) this.f64431b.get(position), position);
            int itemViewType = getItemViewType(position + 1);
            noteMainPartReplyViewHolder.m73968L(this.f64432c);
            if (itemViewType == 450) {
                iM23592a = 8;
            }
            noteMainPartReplyViewHolder.m73975w(iM23592a);
            return;
        }
        if (holder instanceof NoteSubReplyViewHolder) {
            NoteSubReplyViewHolder noteSubReplyViewHolder = (NoteSubReplyViewHolder) holder;
            noteSubReplyViewHolder.m73994D(this.f64432c);
            m70106r(noteSubReplyViewHolder, (CooperateNoteReply) this.f64431b.get(position), position);
        } else if (holder instanceof C17918a) {
            C17918a c17918a = (C17918a) holder;
            c17918a.m70111l((NotePartReplyContent) this.f64431b.get(position));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c17918a.f64436a.getLayoutParams();
            if (layoutParams != null) {
                if (position != 0) {
                    iM23592a = (int) C6514d.m23592a(this.f64430a, 15.0f);
                }
                layoutParams.leftMargin = iM23592a;
            }
        }
    }

    /* renamed from: r */
    public final void m70106r(NoteSubReplyViewHolder subReplyViewHolder, CooperateNoteReply item, int position) throws Resources.NotFoundException {
        subReplyViewHolder.m73997u(item, position);
        subReplyViewHolder.m74000y(this.f64435f);
    }
}
