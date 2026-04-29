package com.chaoxing.mobile.note.widget;

import android.R;
import android.content.ClipData;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import bi.C2979d;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.p238ui.NoteReaderFragment;
import com.chaoxing.mobile.note.widget.ViewNoteBody;
import com.chaoxing.mobile.util.C22789q0;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Date;
import ml.C37777n;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBodyTopItem extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public Context f68556a;

    /* renamed from: b */
    public LayoutInflater f68557b;

    /* renamed from: c */
    public TextView f68558c;

    /* renamed from: d */
    public TextView f68559d;

    /* renamed from: e */
    public TextView f68560e;

    /* renamed from: f */
    public TextView f68561f;

    /* renamed from: g */
    public TextView f68562g;

    /* renamed from: h */
    public TextView f68563h;

    /* renamed from: i */
    public Button f68564i;

    /* renamed from: j */
    public TextView f68565j;

    /* renamed from: k */
    public C24207u f68566k;

    /* renamed from: l */
    public boolean f68567l;

    /* renamed from: m */
    public boolean f68568m;

    /* renamed from: n */
    public ViewNoteBody.InterfaceC18969u f68569n;

    /* renamed from: o */
    public NoteInfo f68570o;

    /* renamed from: p */
    public boolean f68571p;

    /* renamed from: q */
    public int f68572q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBodyTopItem$a */
    public class ViewOnClickListenerC18801a implements View.OnClickListener {
        public ViewOnClickListenerC18801a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoteBody.InterfaceC18969u interfaceC18969u = NoteBodyTopItem.this.f68569n;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71866b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBodyTopItem$b */
    public class ViewOnClickListenerC18802b implements View.OnClickListener {
        public ViewOnClickListenerC18802b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteBodyTopItem.this.m74270j(-1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBodyTopItem$c */
    public class ViewOnLongClickListenerC18803c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18803c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (NoteBodyTopItem.this.f68570o != null && !TextUtils.isEmpty(NoteBodyTopItem.this.f68570o.getTitle())) {
                NoteBodyTopItem.this.m74274n();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBodyTopItem$d */
    public class ViewOnClickListenerC18804d implements View.OnClickListener {
        public ViewOnClickListenerC18804d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoteBody.InterfaceC18969u interfaceC18969u = NoteBodyTopItem.this.f68569n;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71870f();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBodyTopItem$e */
    public class ViewOnClickListenerC18805e implements View.OnClickListener {
        public ViewOnClickListenerC18805e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoteBody.InterfaceC18969u interfaceC18969u = NoteBodyTopItem.this.f68569n;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71869e();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBodyTopItem$f */
    public class C18806f extends C22789q0.b {
        public C18806f() {
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: d */
        public void mo38480d(String url) {
            NoteBodyTopItem.this.f68567l = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBodyTopItem$g */
    public class ViewOnClickListenerC18807g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f68579a;

        public ViewOnClickListenerC18807g(final NoteInfo val$note) {
            this.f68579a = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f68579a.getCanClickReadCount() != 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteId", this.f68579a.getCid());
            bundle.putInt(C37777n.f139418q, this.f68579a.getReadPersonCount());
            bundle.putString("s_readcount", this.f68579a.getS_readcount());
            C8107h.m31046a(NoteBodyTopItem.this.f68556a, NoteReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBodyTopItem$h */
    public class C18808h implements PopupWindow.OnDismissListener {
        public C18808h() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            NoteBodyTopItem.this.f68560e.setBackgroundColor(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBodyTopItem$i */
    public class ViewOnClickListenerC18809i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f68582a;

        public ViewOnClickListenerC18809i(final PopupWindow val$pw) {
            this.f68582a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f68582a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f68582a.dismiss();
            }
            NoteBodyTopItem.this.m74269i();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public NoteBodyTopItem(Context context) {
        super(context);
        this.f68567l = false;
        this.f68568m = true;
        this.f68571p = false;
        m74273m(context);
    }

    /* renamed from: l */
    public void m74272l() {
        setOrientation(1);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f68556a);
        this.f68557b = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8207R.layout.view_note_body_new_header, this);
        this.f68558c = (TextView) findViewById(C8207R.id.tvAuthor);
        this.f68559d = (TextView) findViewById(C8207R.id.tvPublishTime);
        this.f68561f = (TextView) findViewById(C8207R.id.tv_read_count);
        this.f68562g = (TextView) findViewById(C8207R.id.tv_delete);
        this.f68563h = (TextView) findViewById(C8207R.id.tv_edit);
        this.f68560e = (TextView) findViewById(C8207R.id.tvTitle);
        this.f68564i = (Button) findViewById(C8207R.id.btnPraise);
        this.f68565j = (TextView) findViewById(C8207R.id.tv_praise_count);
        this.f68566k = C24207u.m98746M(this.f68556a);
        this.f68564i.setOnClickListener(new ViewOnClickListenerC18801a());
        this.f68563h.setOnClickListener(new ViewOnClickListenerC18802b());
        this.f68560e.setOnClickListener(this);
        this.f68560e.setOnLongClickListener(new ViewOnLongClickListenerC18803c());
        this.f68562g.setOnClickListener(new ViewOnClickListenerC18804d());
    }

    public void setPraiseState(int state) {
        if (state == 0) {
            this.f68564i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f68564i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: h */
    public void m74268h(int pos) {
        if (this.f68571p) {
            m74270j(pos);
            return;
        }
        ViewNoteBody.InterfaceC18969u interfaceC18969u = this.f68569n;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71872h();
        }
    }

    /* renamed from: i */
    public final void m74269i() {
        C32778a c32778aM133243c = C32778a.m133243c(this.f68556a);
        String strTrim = this.f68560e.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            strTrim = "";
        }
        c32778aM133243c.m133251i(ClipData.newPlainText(null, strTrim));
        C6518a.m23605j(this.f68556a, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: j */
    public final void m74270j(int pos) {
        ViewNoteBody.InterfaceC18969u interfaceC18969u = this.f68569n;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71865a(pos);
        }
    }

    /* renamed from: k */
    public final String m74271k(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: m */
    public final void m74273m(Context context) {
        this.f68556a = context;
        m74272l();
    }

    /* renamed from: n */
    public final void m74274n() {
        ViewNoteBody.InterfaceC18969u interfaceC18969u = this.f68569n;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71872h();
        }
        if (this.f68570o == null || C26117w.m106865q(this.f68560e.getText().toString())) {
            return;
        }
        this.f68560e.setBackgroundColor(Color.parseColor("#FF999999"));
        View viewInflate = this.f68557b.inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f68556a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C18808h());
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(this.f68556a.getString(C8207R.string.topiclist_code_Copy));
        button.setOnClickListener(new ViewOnClickListenerC18809i(popupWindow));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (this.f68560e.getVisibility() == 0) {
            this.f68560e.getGlobalVisibleRect(rect);
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(this, 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: o */
    public void m74275o(int count) {
        if (count <= 0) {
            this.f68565j.setVisibility(8);
        } else {
            this.f68565j.setText(C2979d.m4410a(count));
            this.f68565j.setVisibility(8);
        }
    }

    /* renamed from: p */
    public void m74276p(NoteInfo noteInfo) {
        if (noteInfo == null || !noteInfo.isShowPraiseCount2()) {
            this.f68565j.setVisibility(8);
        } else {
            this.f68565j.setText(noteInfo.getShowSpraisecount());
            this.f68565j.setVisibility(8);
        }
    }

    public void setData(final NoteInfo note) {
        String createrName;
        OperationAuth operationAuth;
        this.f68570o = note;
        C24207u c24207u = this.f68566k;
        if (c24207u != null) {
            createrName = c24207u.m98815b0(note.getCreaterId() + "", note.getCreaterName());
        } else {
            createrName = note.getCreaterName();
        }
        this.f68558c.setText(createrName);
        this.f68558c.setOnClickListener(new ViewOnClickListenerC18805e());
        this.f68559d.setText(m74271k(note.getCreateTime()));
        this.f68560e.setMovementMethod(LinkMovementMethod.getInstance());
        C22789q0.m91452e(getContext(), this.f68560e, note.getTitle(), new C18806f());
        if (this.f68568m && (note.getOpenedState() == 0 || note.getOpenedState() == 1 || note.getOpenedState() == 2)) {
            if (!TextUtils.isEmpty(note.getTitle())) {
                this.f68560e.append(" ");
            }
            SpannableString spannableString = new SpannableString(" ");
            Drawable drawable = note.getOpenedState() == 0 ? getResources().getDrawable(C8207R.drawable.ic_private_dynamic) : note.getOpenedState() == 2 ? getResources().getDrawable(C8207R.drawable.ic_part_share) : note.getOpenedState() == 1 ? getResources().getDrawable(C8207R.drawable.ic_friend_share) : null;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                spannableString.setSpan(new ImageSpan(drawable, 1), 0, 1, 17);
                this.f68560e.append(spannableString);
                if (TextUtils.isEmpty(note.getTitle())) {
                    this.f68560e.append(" ");
                }
            }
        }
        if (note.getEditStatus() != 2) {
            this.f68571p = true;
        }
        if (this.f68571p) {
            this.f68562g.setVisibility(0);
            this.f68563h.setVisibility(0);
        }
        UserAuth userAuth = this.f68570o.getUserAuth();
        if (userAuth != null && (operationAuth = userAuth.getOperationAuth()) != null && operationAuth.getDelete() == 1) {
            this.f68562g.setVisibility(0);
        }
        if (note.isShowReadCount()) {
            this.f68561f.setTextColor(note.getCanClickReadCount() == 1 ? -16737793 : -6710887);
        } else {
            this.f68561f.setTextColor(-6710887);
        }
        if (note.isShowReadCount()) {
            this.f68561f.setText(this.f68556a.getString(C8207R.string.topiclist_code_Read) + note.getS_readcount());
            this.f68561f.setOnClickListener(new ViewOnClickListenerC18807g(note));
        } else {
            this.f68561f.setText("");
            this.f68561f.setOnClickListener(null);
        }
        if (this.f68572q == C10883e.f36861j) {
            return;
        }
        if (this.f68570o.getIsPraise() == 0) {
            this.f68564i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f68564i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        m74276p(this.f68570o);
    }

    public void setFrom(int from) {
        this.f68572q = from;
    }

    public void setNoteBodyListener(ViewNoteBody.InterfaceC18969u noteBodyListener) {
        this.f68569n = noteBodyListener;
    }

    public void setShowSign(boolean showSign) {
        this.f68568m = showSign;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.tvTitle) {
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else if (this.f68567l) {
                this.f68567l = false;
            } else {
                m74268h(-2);
                ViewNoteBody.InterfaceC18969u interfaceC18969u = this.f68569n;
                if (interfaceC18969u != null) {
                    interfaceC18969u.mo71872h();
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public NoteBodyTopItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68567l = false;
        this.f68568m = true;
        this.f68571p = false;
        m74273m(context);
    }
}
