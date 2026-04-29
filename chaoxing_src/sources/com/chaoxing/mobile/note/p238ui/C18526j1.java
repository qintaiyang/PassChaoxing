package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.content.ClipData;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import bi.C2979d;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteDetailHeader;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.widget.ViewNoteBody;
import com.chaoxing.mobile.util.C22789q0;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.text.SimpleDateFormat;
import java.util.Date;
import ml.C37777n;
import p1099xu.AbstractC41484a;
import p540e9.C32778a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18526j1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public LayoutInflater f66894c;

    /* renamed from: d */
    public C24207u f66895d;

    /* renamed from: g */
    public ViewNoteBody.InterfaceC18969u f66898g;

    /* renamed from: i */
    public Note f66900i;

    /* renamed from: j */
    public C17337i f66901j;

    /* renamed from: k */
    public int f66902k;

    /* renamed from: e */
    public boolean f66896e = false;

    /* renamed from: f */
    public boolean f66897f = true;

    /* renamed from: h */
    public boolean f66899h = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j1$a */
    public class a implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f66903a;

        public a(final NoteInfo val$noteInfo) {
            this.f66903a = val$noteInfo;
        }

        /* renamed from: a */
        public Note m72758a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67335w = C17337i.m67293t(C18526j1.this.f150820a.getApplicationContext()).m67335w(this.f66903a.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67335w;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM72758a = m72758a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM72758a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.j1$b */
    public class b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f66905a;

        public b(final TextView val$mTvTitle) {
            this.f66905a = val$mTvTitle;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f66905a.setBackgroundColor(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j1$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f66907a;

        /* renamed from: b */
        public final /* synthetic */ TextView f66908b;

        public c(final PopupWindow val$pw, final TextView val$mTvTitle) {
            this.f66907a = val$pw;
            this.f66908b = val$mTvTitle;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f66907a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f66907a.dismiss();
            }
            C18526j1.this.m72746o(this.f66908b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j1$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoteBody.InterfaceC18969u interfaceC18969u = C18526j1.this.f66898g;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71866b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j1$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C18526j1.this.m72747p(-1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j1$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18526j1.this.f66896e) {
                C18526j1.this.f66896e = false;
            } else {
                C18526j1.this.m72744m(-2);
                ViewNoteBody.InterfaceC18969u interfaceC18969u = C18526j1.this.f66898g;
                if (interfaceC18969u != null) {
                    interfaceC18969u.mo71872h();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j1$g */
    public class g implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f66913a;

        /* renamed from: b */
        public final /* synthetic */ BaseViewHolder f66914b;

        public g(final NoteInfo val$note, final BaseViewHolder val$baseViewHolder) {
            this.f66913a = val$note;
            this.f66914b = val$baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            NoteInfo noteInfo = this.f66913a;
            if (noteInfo != null && !TextUtils.isEmpty(noteInfo.getTitle())) {
                C18526j1.this.m72749r(this.f66913a, this.f66914b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j1$h */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoteBody.InterfaceC18969u interfaceC18969u = C18526j1.this.f66898g;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71870f();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j1$i */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoteBody.InterfaceC18969u interfaceC18969u = C18526j1.this.f66898g;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71869e();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.j1$j */
    public class j extends C22789q0.b {
        public j() {
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: d */
        public void mo38480d(String url) {
            C18526j1.this.f66896e = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.j1$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f66919a;

        public k(final NoteInfo val$note) {
            this.f66919a = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f66919a.getCanClickReadCount() != 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteId", this.f66919a.getCid());
            bundle.putInt(C37777n.f139418q, this.f66919a.getReadPersonCount());
            bundle.putString("s_readcount", this.f66919a.getS_readcount());
            C8107h.m31046a(C18526j1.this.f150820a, NoteReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.j1$l */
    public class l implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ TextView f66921a;

        /* renamed from: b */
        public final /* synthetic */ TextView f66922b;

        /* renamed from: c */
        public final /* synthetic */ NoteInfo f66923c;

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            OperationAuth operationAuth;
            if (note != null) {
                if (note.getEditStatus() != 2) {
                    C18526j1.this.f66899h = true;
                }
                if (C18526j1.this.f66899h) {
                    this.f66921a.setVisibility(0);
                    this.f66922b.setVisibility(0);
                }
            }
            UserAuth userAuth = this.f66923c.getUserAuth();
            if (userAuth == null || (operationAuth = userAuth.getOperationAuth()) == null || operationAuth.getDelete() != 1) {
                return;
            }
            this.f66921a.setVisibility(0);
        }

        public l(final TextView val$tv_delete, final TextView val$tv_edit, final NoteInfo val$noteInfo) {
            this.f66921a = val$tv_delete;
            this.f66922b = val$tv_edit;
            this.f66923c = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.view_note_body_new_header;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 500;
    }

    /* renamed from: m */
    public void m72744m(int pos) {
        if (this.f66899h) {
            m72747p(pos);
            return;
        }
        ViewNoteBody.InterfaceC18969u interfaceC18969u = this.f66898g;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71872h();
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        this.f66895d = C24207u.m98746M(this.f150820a);
        this.f66901j = C17337i.m67293t(this.f150820a);
        this.f66894c = LayoutInflater.from(this.f150820a);
        m72750s(((NoteDetailHeader) parcelable).getmNote(), baseViewHolder);
    }

    /* renamed from: o */
    public final void m72746o(TextView mTvTitle) {
        C32778a c32778aM133243c = C32778a.m133243c(this.f150820a);
        String strTrim = mTvTitle.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            strTrim = "";
        }
        c32778aM133243c.m133251i(ClipData.newPlainText(null, strTrim));
        C6518a.m23605j(this.f150820a, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: p */
    public final void m72747p(int pos) {
        ViewNoteBody.InterfaceC18969u interfaceC18969u = this.f66898g;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71865a(pos);
        }
    }

    /* renamed from: q */
    public final String m72748q(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: r */
    public final void m72749r(Note note, BaseViewHolder baseViewHolder) {
        ViewNoteBody.InterfaceC18969u interfaceC18969u = this.f66898g;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71872h();
        }
        if (note == null) {
            return;
        }
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvTitle);
        if (C26117w.m106865q(textView.getText().toString())) {
            return;
        }
        textView.setBackgroundColor(Color.parseColor("#FF999999"));
        View viewInflate = this.f66894c.inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f150820a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new b(textView));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(this.f150820a.getString(C8207R.string.topiclist_code_Copy));
        button.setOnClickListener(new c(popupWindow, textView));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (textView.getVisibility() == 0) {
            textView.getGlobalVisibleRect(rect);
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(this.f150820a, 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(baseViewHolder.m18685q(), 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: s */
    public void m72750s(final NoteInfo note, BaseViewHolder baseViewHolder) {
        String createrName;
        if (note == null) {
            return;
        }
        Button button = (Button) baseViewHolder.m18688t(C8207R.id.btnPraise);
        button.setOnClickListener(new d());
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_edit);
        textView.setOnClickListener(new e());
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvTitle);
        textView2.setOnClickListener(new f());
        textView2.setOnLongClickListener(new g(note, baseViewHolder));
        TextView textView3 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_delete);
        textView3.setOnClickListener(new h());
        C24207u c24207u = this.f66895d;
        if (c24207u != null) {
            createrName = c24207u.m98815b0(note.getCreaterId() + "", note.getCreaterName());
        } else {
            createrName = note.getCreaterName();
        }
        TextView textView4 = (TextView) baseViewHolder.m18688t(C8207R.id.tvAuthor);
        textView4.setText(createrName);
        textView4.setOnClickListener(new i());
        if (this.f66902k == C10883e.f36858h0) {
            textView4.setTextColor(-6710887);
            textView4.setOnClickListener(null);
        }
        ((TextView) baseViewHolder.m18688t(C8207R.id.tvPublishTime)).setText(m72748q(note.getCreateTime()));
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        C22789q0.m91452e(this.f150820a, textView2, note.getTitle(), new j());
        if (this.f66897f && (note.getOpenedState() == 0 || note.getOpenedState() == 1 || note.getOpenedState() == 2)) {
            if (!TextUtils.isEmpty(note.getTitle())) {
                textView2.append(" ");
            }
            SpannableString spannableString = new SpannableString(" ");
            Drawable drawable = note.getOpenedState() == 0 ? this.f150820a.getResources().getDrawable(C8207R.drawable.ic_private_dynamic) : note.getOpenedState() == 2 ? this.f150820a.getResources().getDrawable(C8207R.drawable.ic_part_share) : note.getOpenedState() == 1 ? this.f150820a.getResources().getDrawable(C8207R.drawable.ic_friend_share) : null;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                spannableString.setSpan(new ImageSpan(drawable, 1), 0, 1, 17);
                textView2.append(spannableString);
                if (TextUtils.isEmpty(note.getTitle())) {
                    textView2.append(" ");
                }
            }
        }
        m72755x(note, textView, textView3);
        TextView textView5 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_read_count);
        textView5.setText(this.f150820a.getString(C8207R.string.topiclist_code_Read) + note.getS_readcount());
        if (!note.isShowReadCount() || this.f66902k == C10883e.f36858h0) {
            textView5.setTextColor(-6710887);
        } else {
            textView5.setTextColor(note.getCanClickReadCount() == 1 ? -16737793 : -6710887);
        }
        if (!note.isShowReadCount() || this.f66902k == C10883e.f36858h0) {
            textView5.setText("");
            textView5.setOnClickListener(null);
        } else {
            textView5.setOnClickListener(new k(note));
        }
        if (this.f66902k == C10883e.f36861j) {
            return;
        }
        if (note.getIsPraise() == 0) {
            button.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            button.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        m72757z(note, baseViewHolder);
    }

    /* renamed from: t */
    public void m72751t(int from) {
        this.f66902k = from;
    }

    /* renamed from: u */
    public void m72752u(ViewNoteBody.InterfaceC18969u noteBodyListener) {
        this.f66898g = noteBodyListener;
    }

    /* renamed from: v */
    public void m72753v(int state, BaseViewHolder baseViewHolder) {
        Button button = (Button) baseViewHolder.m18688t(C8207R.id.btnPraise);
        if (state == 0) {
            button.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            button.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: w */
    public void m72754w(boolean showSign) {
        this.f66897f = showSign;
    }

    /* renamed from: x */
    public final void m72755x(NoteInfo noteInfo, TextView tv_edit, TextView tv_delete) {
        tv_delete.setVisibility(8);
        tv_edit.setVisibility(8);
        if (this.f150820a instanceof LifecycleOwner) {
            C40496a.m164886b().mo31222a(new a(noteInfo)).mo31204a((LifecycleOwner) this.f150820a, new l(tv_delete, tv_edit, noteInfo));
        }
    }

    /* renamed from: y */
    public void m72756y(int count, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_praise_count);
        if (count <= 0) {
            textView.setVisibility(8);
        } else {
            textView.setText(C2979d.m4411b(count));
            textView.setVisibility(8);
        }
    }

    /* renamed from: z */
    public void m72757z(NoteInfo noteInfo, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_praise_count);
        if (noteInfo == null || !noteInfo.isShowPraiseCount2()) {
            textView.setVisibility(8);
        } else {
            textView.setText(noteInfo.getShowSpraisecount());
            textView.setVisibility(8);
        }
    }
}
