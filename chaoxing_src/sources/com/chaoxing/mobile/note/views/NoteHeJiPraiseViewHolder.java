package com.chaoxing.mobile.note.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteHeJiPraiseItem;
import com.chaoxing.mobile.note.p238ui.NoteBookPraiseUserFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import ml.C37777n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiPraiseViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public NoteHeJiPraiseItem f68010a;

    /* renamed from: b */
    public Context f68011b;

    /* renamed from: c */
    public int f68012c;

    /* renamed from: d */
    public int f68013d;

    /* renamed from: e */
    public LinearLayout f68014e;

    /* renamed from: f */
    public Button f68015f;

    /* renamed from: g */
    public View f68016g;

    /* renamed from: h */
    public TextView f68017h;

    /* renamed from: i */
    public RelativeLayout f68018i;

    /* renamed from: j */
    public TextView f68019j;

    /* renamed from: k */
    public TextView f68020k;

    /* renamed from: l */
    public int f68021l;

    /* renamed from: m */
    public int f68022m;

    /* renamed from: n */
    public int f68023n;

    /* renamed from: o */
    public int f68024o;

    /* renamed from: p */
    public String f68025p;

    /* renamed from: q */
    public boolean f68026q;

    /* renamed from: r */
    public boolean f68027r;

    /* renamed from: s */
    public View f68028s;

    /* renamed from: t */
    public InterfaceC18694c f68029t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteHeJiPraiseViewHolder$a */
    public class ViewOnClickListenerC18692a implements View.OnClickListener {
        public ViewOnClickListenerC18692a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteHeJiPraiseViewHolder.this.f68029t != null) {
                NoteHeJiPraiseViewHolder.this.f68029t.mo70316g3();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteHeJiPraiseViewHolder$b */
    public class ViewOnClickListenerC18693b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f68031a;

        public ViewOnClickListenerC18693b(final NoteBook val$noteBook) {
            this.f68031a = val$noteBook;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f68031a != null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteBookCid", this.f68031a.getCid());
            bundle.putInt(C37777n.f139416o, this.f68031a.getPraiseCount());
            bundle.putString("s_praiseCount", this.f68031a.getS_praisecount());
            C8107h.m31046a(NoteHeJiPraiseViewHolder.this.f68011b, NoteBookPraiseUserFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteHeJiPraiseViewHolder$c */
    public interface InterfaceC18694c {
        /* renamed from: g3 */
        void mo70316g3();
    }

    /* renamed from: m */
    public final void m73937m(List<PraiseUser> praiseUserList, NoteBook noteBook, int position) throws NumberFormatException {
        this.f68015f.setOnClickListener(new ViewOnClickListenerC18692a());
        this.f68014e.setOnClickListener(new ViewOnClickListenerC18693b(noteBook));
        if (this.f68023n == 2) {
            this.f68015f.setCompoundDrawablesWithIntrinsicBounds(this.f68011b.getResources().getDrawable(C8207R.drawable.icon_topic_reply_position), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f68015f.setCompoundDrawablesWithIntrinsicBounds(this.f68011b.getResources().getDrawable(C8207R.drawable.icon_topic_reply_invert), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.f68014e.setVisibility(this.f68021l);
        this.f68017h.setVisibility(8);
        this.f68015f.setVisibility(this.f68026q ? 0 : 8);
        if (this.f68026q) {
            this.f68018i.setVisibility(0);
        } else if (this.f68014e.getVisibility() == 8) {
            this.f68018i.setVisibility(8);
        }
        this.f68015f.setEnabled(this.f68027r);
        m73942r(praiseUserList, noteBook);
    }

    /* renamed from: n */
    public void m73938n(int visibility) {
        this.f68022m = visibility;
    }

    /* renamed from: o */
    public void m73939o(NoteHeJiPraiseItem noteHeJiPraiseItem, int position) throws NumberFormatException {
        this.f68010a = noteHeJiPraiseItem;
        this.f68012c = position;
        m73937m(noteHeJiPraiseItem.getPraiseUsers(), noteHeJiPraiseItem.getNotebook(), position);
    }

    /* renamed from: p */
    public void m73940p(InterfaceC18694c onNoteHeJiOrderListener) {
        this.f68029t = onNoteHeJiOrderListener;
    }

    /* renamed from: q */
    public void m73941q(int visibility) {
        this.f68021l = visibility;
    }

    /* renamed from: r */
    public void m73942r(List<PraiseUser> praiseUserList, NoteBook noteBook) throws NumberFormatException {
        String str = "";
        if (praiseUserList == null || praiseUserList.isEmpty() || noteBook == null || !noteBook.isShowPraiseCount()) {
            this.f68019j.setText("");
            this.f68020k.setText("");
            this.f68014e.setVisibility(8);
            if (this.f68015f.getVisibility() == 8) {
                this.f68018i.setVisibility(8);
                return;
            }
            return;
        }
        this.f68014e.setVisibility(0);
        for (int i11 = 0; i11 < praiseUserList.size() && i11 < 3; i11++) {
            String uname = praiseUserList.get(i11).getUname();
            if (uname != null) {
                str = (i11 >= 2 || i11 >= praiseUserList.size() - 1) ? str + uname : str + uname + "、";
            }
        }
        this.f68019j.setText(str + " ");
        int iM73936l = m73936l(noteBook.getS_praisecount());
        if (iM73936l >= 3) {
            this.f68020k.setText(this.f68011b.getString(C8207R.string.pcenter_contents_and) + " " + noteBook.getS_praisecount() + " " + this.f68011b.getString(C8207R.string.pcenter_contents_peoplelikethis));
        } else if (iM73936l == 1) {
            this.f68020k.setText(noteBook.getS_praisecount() + " " + this.f68011b.getString(C8207R.string.pcenter_contents_peoplelikethis1));
        } else {
            this.f68020k.setText(noteBook.getS_praisecount() + " " + this.f68011b.getString(C8207R.string.pcenter_contents_peoplelikethis));
        }
        this.f68018i.setVisibility(0);
    }

    /* renamed from: s */
    public void m73943s(int count) {
        this.f68024o = count;
    }

    /* renamed from: t */
    public void m73944t(int order) {
        this.f68023n = order;
    }

    /* renamed from: u */
    public void m73945u(boolean enable) {
        this.f68027r = enable;
    }

    /* renamed from: w */
    public void m73947w(boolean show) {
        this.f68026q = show;
    }

    public NoteHeJiPraiseViewHolder(@NonNull View itemView) {
        super(itemView);
        this.f68022m = 8;
        this.f68027r = true;
        this.f68011b = itemView.getContext();
        this.f68014e = (LinearLayout) itemView.findViewById(C8207R.id.llPraiseUser);
        this.f68015f = (Button) itemView.findViewById(C8207R.id.btnReplyOrder);
        View viewFindViewById = itemView.findViewById(C8207R.id.viewLoadAll);
        this.f68016g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f68017h = (TextView) itemView.findViewById(C8207R.id.tvReplyCount);
        this.f68018i = (RelativeLayout) itemView.findViewById(C8207R.id.rlPraiseUser);
        this.f68019j = (TextView) itemView.findViewById(C8207R.id.tvPraiseUser);
        this.f68020k = (TextView) itemView.findViewById(C8207R.id.tvPraiseCount);
    }

    /* renamed from: l */
    public int m73936l(String s_praisecount) throws NumberFormatException {
        if (C26117w.m106867s(s_praisecount)) {
            return 0;
        }
        try {
            int i11 = Integer.parseInt(s_praisecount);
            if (i11 <= 1) {
                return i11;
            }
            if (i11 <= 1 || i11 > 3) {
                return 3;
            }
            return 2;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 3;
        }
    }

    /* renamed from: v */
    public void m73946v(String s_replyCount) {
    }
}
