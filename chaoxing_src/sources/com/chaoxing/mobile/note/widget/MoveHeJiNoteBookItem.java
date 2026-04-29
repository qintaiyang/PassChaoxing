package com.chaoxing.mobile.note.widget;

import android.content.Context;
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
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MoveHeJiNoteBookItem extends LinearLayout {

    /* renamed from: a */
    public TextView f68424a;

    /* renamed from: b */
    public NoteBook f68425b;

    /* renamed from: c */
    public View f68426c;

    /* renamed from: d */
    public View f68427d;

    /* renamed from: e */
    public CheckBox f68428e;

    /* renamed from: f */
    public ImageView f68429f;

    /* renamed from: g */
    public Context f68430g;

    /* renamed from: h */
    public InterfaceC18787c f68431h;

    /* renamed from: i */
    public RelativeLayout f68432i;

    /* renamed from: j */
    public boolean f68433j;

    /* renamed from: k */
    public boolean f68434k;

    /* renamed from: l */
    public ImageView f68435l;

    /* renamed from: m */
    public View f68436m;

    /* renamed from: n */
    public LinearLayout f68437n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem$a */
    public class ViewOnClickListenerC18785a implements View.OnClickListener {
        public ViewOnClickListenerC18785a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MoveHeJiNoteBookItem.this.f68431h != null) {
                MoveHeJiNoteBookItem.this.f68431h.mo69642J(MoveHeJiNoteBookItem.this.f68425b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem$b */
    public class ViewOnClickListenerC18786b implements View.OnClickListener {
        public ViewOnClickListenerC18786b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (MoveHeJiNoteBookItem.this.f68431h != null) {
                MoveHeJiNoteBookItem.this.f68431h.mo69647N0(MoveHeJiNoteBookItem.this.f68425b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem$c */
    public interface InterfaceC18787c {
        /* renamed from: J */
        void mo69642J(NoteBook noteBook);

        /* renamed from: N0 */
        void mo69647N0(NoteBook noteBook);
    }

    public MoveHeJiNoteBookItem(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m74183c() {
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_notebook_heji_move, this);
        this.f68426c = findViewById(C8207R.id.itemContainer);
        this.f68437n = (LinearLayout) findViewById(C8207R.id.ll_content);
        this.f68424a = (TextView) findViewById(C8207R.id.tvName);
        this.f68427d = findViewById(C8207R.id.viewFront);
        this.f68428e = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f68429f = (ImageView) findViewById(C8207R.id.iv_add);
        this.f68435l = (ImageView) findViewById(C8207R.id.iv_sort);
        View viewFindViewById = findViewById(C8207R.id.line);
        this.f68436m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f68432i = (RelativeLayout) findViewById(C8207R.id.rlCheckContainer);
    }

    public MoveHeJiNoteBookItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68430g = context;
        m74183c();
    }

    /* renamed from: d */
    public void m74184d(boolean choiceModel, boolean canChooseNoteBook) {
        this.f68433j = choiceModel;
        this.f68434k = canChooseNoteBook;
    }

    /* renamed from: e */
    public final void m74185e() {
        this.f68432i.setOnClickListener(new ViewOnClickListenerC18785a());
        this.f68429f.setOnClickListener(new ViewOnClickListenerC18786b());
    }

    /* renamed from: f */
    public void m74186f(boolean isShow) {
        this.f68436m.setVisibility(isShow ? 0 : 8);
    }

    /* renamed from: g */
    public void m74187g(int sortMode) {
        if (sortMode > 0) {
            this.f68435l.setVisibility(sortMode == 2 ? 0 : 8);
            this.f68429f.setVisibility(8);
        }
    }

    public NoteBook getNoteBook() {
        return this.f68425b;
    }

    public void setNoteBook(NoteBook noteBook) {
        this.f68425b = noteBook;
        C22796u.m91479f(this.f68424a, noteBook.getName());
        this.f68424a.setText(noteBook.getName());
        if (this.f68433j) {
            this.f68429f.setVisibility(8);
        } else {
            this.f68429f.setVisibility(0);
        }
        if (this.f68434k) {
            this.f68432i.setVisibility(0);
        } else {
            this.f68432i.setVisibility(8);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68424a.getLayoutParams();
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
            this.f68424a.setLayoutParams(marginLayoutParams);
        }
        m74185e();
    }

    public void setOnHeJiClickListener(InterfaceC18787c onHeJiClickListener) {
        this.f68431h = onHeJiClickListener;
    }
}
