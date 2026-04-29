package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBookHeJiInfoListItem extends LinearLayout {

    /* renamed from: a */
    public TextView f68584a;

    /* renamed from: b */
    public NoteBook f68585b;

    /* renamed from: c */
    public View f68586c;

    /* renamed from: d */
    public View f68587d;

    /* renamed from: e */
    public CheckBox f68588e;

    /* renamed from: f */
    public ImageView f68589f;

    /* renamed from: g */
    public RelativeLayout f68590g;

    /* renamed from: h */
    public Context f68591h;

    /* renamed from: i */
    public InterfaceC18815f f68592i;

    /* renamed from: j */
    public RelativeLayout f68593j;

    /* renamed from: k */
    public boolean f68594k;

    /* renamed from: l */
    public TextView f68595l;

    /* renamed from: m */
    public TextView f68596m;

    /* renamed from: n */
    public ImageView f68597n;

    /* renamed from: o */
    public View f68598o;

    /* renamed from: p */
    public View f68599p;

    /* renamed from: q */
    public boolean f68600q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem$a */
    public class ViewOnClickListenerC18810a implements View.OnClickListener {
        public ViewOnClickListenerC18810a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookHeJiInfoListItem.this.f68592i != null) {
                NoteBookHeJiInfoListItem.this.f68592i.mo70295J(NoteBookHeJiInfoListItem.this.f68585b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem$b */
    public class ViewOnClickListenerC18811b implements View.OnClickListener {
        public ViewOnClickListenerC18811b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteBookHeJiInfoListItem.this.f68592i != null) {
                NoteBookHeJiInfoListItem.this.f68592i.mo70299N0(NoteBookHeJiInfoListItem.this.f68585b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem$c */
    public class ViewOnClickListenerC18812c implements View.OnClickListener {
        public ViewOnClickListenerC18812c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteBookHeJiInfoListItem.this.f68592i != null) {
                NoteBookHeJiInfoListItem.this.f68592i.mo70298M3(NoteBookHeJiInfoListItem.this.f68585b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem$d */
    public class ViewOnClickListenerC18813d implements View.OnClickListener {
        public ViewOnClickListenerC18813d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteBookHeJiInfoListItem.this.f68592i != null) {
                NoteBookHeJiInfoListItem.this.f68592i.mo70324t5(NoteBookHeJiInfoListItem.this.f68585b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem$e */
    public class ViewOnClickListenerC18814e implements View.OnClickListener {
        public ViewOnClickListenerC18814e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookHeJiInfoListItem.this.f68592i != null) {
                NoteBookHeJiInfoListItem.this.f68592i.mo70319m6(NoteBookHeJiInfoListItem.this.f68585b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem$f */
    public interface InterfaceC18815f {
        /* renamed from: J */
        void mo70295J(NoteBook noteBook);

        /* renamed from: M3 */
        void mo70298M3(NoteBook noteBook);

        /* renamed from: N0 */
        void mo70299N0(NoteBook noteBook);

        /* renamed from: m6 */
        void mo70319m6(NoteBook noteBook);

        /* renamed from: t5 */
        void mo70324t5(NoteBook noteBook);
    }

    public NoteBookHeJiInfoListItem(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m74279c() {
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_notebook_heji_info, this);
        this.f68586c = findViewById(C8207R.id.itemContainer);
        this.f68599p = findViewById(C8207R.id.line);
        this.f68584a = (TextView) findViewById(C8207R.id.tvName);
        this.f68597n = (ImageView) findViewById(C8207R.id.iv_arrow);
        this.f68598o = findViewById(C8207R.id.ll_name);
        this.f68597n.setVisibility(8);
        this.f68587d = findViewById(C8207R.id.viewFront);
        this.f68588e = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f68589f = (ImageView) findViewById(C8207R.id.iv_add);
        this.f68590g = (RelativeLayout) findViewById(C8207R.id.rl_Add);
        this.f68595l = (TextView) findViewById(C8207R.id.tvEdit);
        this.f68596m = (TextView) findViewById(C8207R.id.tvDelete);
        this.f68593j = (RelativeLayout) findViewById(C8207R.id.rlCheckContainer);
    }

    public NoteBookHeJiInfoListItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68591h = context;
        m74279c();
    }

    /* renamed from: d */
    public boolean m74280d() {
        NoteBook noteBook = this.f68585b;
        return noteBook != null && TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: e */
    public final void m74281e() {
        this.f68593j.setOnClickListener(new ViewOnClickListenerC18810a());
        this.f68590g.setOnClickListener(new ViewOnClickListenerC18811b());
        this.f68595l.setOnClickListener(new ViewOnClickListenerC18812c());
        this.f68596m.setOnClickListener(new ViewOnClickListenerC18813d());
        this.f68598o.setOnClickListener(new ViewOnClickListenerC18814e());
    }

    /* renamed from: f */
    public void m74282f(boolean isShow) {
        this.f68599p.setVisibility(isShow ? 0 : 8);
    }

    public NoteBook getNoteBook() {
        return this.f68585b;
    }

    public void setArrowShow(boolean isShow) {
        if (isShow) {
            this.f68597n.setVisibility(0);
        } else {
            this.f68597n.setVisibility(8);
        }
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f68594k = choiceModel;
    }

    public void setCooperate(boolean cooperate) {
        this.f68600q = cooperate;
    }

    public void setNoteBook(NoteBook noteBook) {
        this.f68585b = noteBook;
        C22796u.m91479f(this.f68584a, noteBook.getName());
        this.f68584a.setText(noteBook.getName());
        if (this.f68594k) {
            this.f68590g.setVisibility(8);
        } else if (m74280d() || this.f68600q) {
            this.f68590g.setVisibility(0);
        } else {
            this.f68590g.setVisibility(8);
        }
        if (noteBook.isExpend()) {
            this.f68597n.setImageResource(C8207R.drawable.icon_note_heji_arrow);
        } else {
            this.f68597n.setImageResource(C8207R.drawable.icon_note_heji_arrow_shouji);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68598o.getLayoutParams();
        if (marginLayoutParams != null) {
            if (noteBook.getHejiLevel() == 1) {
                marginLayoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 15.0f);
            } else if (noteBook.getHejiLevel() == 2) {
                marginLayoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 33.0f);
            } else if (noteBook.getHejiLevel() == 3) {
                marginLayoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 51.0f);
            } else if (noteBook.getHejiLevel() == 4) {
                marginLayoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 69.0f);
            }
            this.f68598o.setLayoutParams(marginLayoutParams);
        }
        m74281e();
    }

    public void setOnHeJiClickListener(InterfaceC18815f onHeJiClickListener) {
        this.f68592i = onHeJiClickListener;
    }

    public void setShowEditAndDelete(boolean show) {
        int i11;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68586c.getLayoutParams();
        this.f68595l.setVisibility(0);
        if (show) {
            this.f68596m.setVisibility(0);
            i11 = 148;
        } else {
            this.f68596m.setVisibility(8);
            i11 = 74;
        }
        marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(getContext(), i11)) - 1.0f);
        this.f68586c.setLayoutParams(marginLayoutParams);
    }
}
