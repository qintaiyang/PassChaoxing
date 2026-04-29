package com.chaoxing.reader.note;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.chaoxing.core.util.C6778g;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import p584ft.C33156p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteMenuLayer extends LinearLayout {

    /* renamed from: F */
    public static final int f88559F = 1;

    /* renamed from: G */
    public static final int f88560G = 2;

    /* renamed from: A */
    public RadioGroup.OnCheckedChangeListener f88561A;

    /* renamed from: B */
    public Animation f88562B;

    /* renamed from: C */
    public Animation f88563C;

    /* renamed from: D */
    public Animation f88564D;

    /* renamed from: E */
    public Animation f88565E;

    /* renamed from: a */
    public InterfaceC23768j f88566a;

    /* renamed from: b */
    public Button f88567b;

    /* renamed from: c */
    public Button f88568c;

    /* renamed from: d */
    public Button f88569d;

    /* renamed from: e */
    public Button f88570e;

    /* renamed from: f */
    public View f88571f;

    /* renamed from: g */
    public View f88572g;

    /* renamed from: h */
    public View f88573h;

    /* renamed from: i */
    public View f88574i;

    /* renamed from: j */
    public Button f88575j;

    /* renamed from: k */
    public RadioGroup f88576k;

    /* renamed from: l */
    public RadioButton f88577l;

    /* renamed from: m */
    public RadioButton f88578m;

    /* renamed from: n */
    public RadioButton f88579n;

    /* renamed from: o */
    public RadioButton f88580o;

    /* renamed from: p */
    public RadioButton f88581p;

    /* renamed from: q */
    public RadioGroup f88582q;

    /* renamed from: r */
    public RadioButton f88583r;

    /* renamed from: s */
    public RadioButton f88584s;

    /* renamed from: t */
    public RadioButton f88585t;

    /* renamed from: u */
    public NoteLayer f88586u;

    /* renamed from: v */
    public DialogC23766h f88587v;

    /* renamed from: w */
    public HashMap<Integer, Integer> f88588w;

    /* renamed from: x */
    public int f88589x;

    /* renamed from: y */
    public View.OnClickListener f88590y;

    /* renamed from: z */
    public RadioGroup.OnCheckedChangeListener f88591z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.NoteMenuLayer$a */
    public class ViewOnClickListenerC23730a implements View.OnClickListener {
        public ViewOnClickListenerC23730a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (C25727R.id.ibtn_note_color == id2) {
                NoteMenuLayer noteMenuLayer = NoteMenuLayer.this;
                noteMenuLayer.m95926o(noteMenuLayer.f88586u, v11);
            } else if (C25727R.id.ibtn_line_size == id2) {
                NoteMenuLayer noteMenuLayer2 = NoteMenuLayer.this;
                noteMenuLayer2.m95927p(noteMenuLayer2.f88586u, v11);
            } else if (C25727R.id.ibtn_del_note == id2) {
                NoteMenuLayer noteMenuLayer3 = NoteMenuLayer.this;
                noteMenuLayer3.m95922k(noteMenuLayer3.f88586u);
            } else if (C25727R.id.ibtn_edit_link == id2) {
                NoteMenuLayer noteMenuLayer4 = NoteMenuLayer.this;
                noteMenuLayer4.m95925n(noteMenuLayer4.f88586u);
            } else if (C25727R.id.btn_note_menu_back == id2) {
                NoteMenuLayer.this.m95928q();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NoteMenuLayer$b */
    public class C23731b implements RadioGroup.OnCheckedChangeListener {
        public C23731b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == C25727R.id.rb_note_color_red) {
                NoteMenuLayer.this.setColor(-2130771968);
                return;
            }
            if (checkedId == C25727R.id.rb_note_color_grn) {
                NoteMenuLayer.this.setColor(-2143944893);
                return;
            }
            if (checkedId == C25727R.id.rb_note_color_yel) {
                NoteMenuLayer.this.setColor(-2130706688);
            } else if (checkedId == C25727R.id.rb_note_color_blue) {
                NoteMenuLayer.this.setColor(-2147483393);
            } else if (checkedId == C25727R.id.rb_note_color_purple) {
                NoteMenuLayer.this.setColor(-2132763137);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NoteMenuLayer$c */
    public class C23732c implements RadioGroup.OnCheckedChangeListener {
        public C23732c() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == C25727R.id.rb_note_line_size1) {
                NoteMenuLayer.this.setLineSize(2);
            } else if (checkedId == C25727R.id.rb_note_line_size2) {
                NoteMenuLayer.this.setLineSize(5);
            } else if (checkedId == C25727R.id.rb_note_line_size3) {
                NoteMenuLayer.this.setLineSize(10);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.NoteMenuLayer$d */
    public class ViewOnClickListenerC23733d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteLayer f88595a;

        public ViewOnClickListenerC23733d(final NoteLayer val$noteLayer) {
            this.f88595a = val$noteLayer;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteMenuLayer.this.f88587v.m96209u()) {
                this.f88595a.m95911i();
            }
            NoteMenuLayer.this.f88587v.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.NoteMenuLayer$e */
    public class ViewOnClickListenerC23734e implements View.OnClickListener {
        public ViewOnClickListenerC23734e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteMenuLayer.this.f88587v.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NoteMenuLayer$f */
    public class AnimationAnimationListenerC23735f implements Animation.AnimationListener {
        public AnimationAnimationListenerC23735f() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            NoteMenuLayer.this.f88571f.setVisibility(8);
            if (NoteMenuLayer.this.f88566a != null) {
                NoteMenuLayer.this.f88566a.mo95929a();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NoteMenuLayer$g */
    public class AnimationAnimationListenerC23736g implements Animation.AnimationListener {
        public AnimationAnimationListenerC23736g() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            NoteMenuLayer.this.f88574i.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NoteMenuLayer$h */
    public class AnimationAnimationListenerC23737h implements Animation.AnimationListener {
        public AnimationAnimationListenerC23737h() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            NoteMenuLayer.this.f88574i.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public void setRadioCheckByColor(int color) {
        switch (color) {
            case -2147483393:
                RadioButton radioButton = this.f88578m;
                if (radioButton != null) {
                    radioButton.setChecked(true);
                    break;
                }
                break;
            case -2143944893:
                RadioButton radioButton2 = this.f88581p;
                if (radioButton2 != null) {
                    radioButton2.setChecked(true);
                    break;
                }
                break;
            case -2132763137:
                RadioButton radioButton3 = this.f88580o;
                if (radioButton3 != null) {
                    radioButton3.setChecked(true);
                    break;
                }
                break;
            case -2130771968:
                RadioButton radioButton4 = this.f88577l;
                if (radioButton4 != null) {
                    radioButton4.setChecked(true);
                    break;
                }
                break;
            case -2130706688:
                RadioButton radioButton5 = this.f88579n;
                if (radioButton5 != null) {
                    radioButton5.setChecked(true);
                    break;
                }
                break;
        }
    }

    public void setRadioCheckByLineSize(int lineSize) {
        RadioButton radioButton;
        if (lineSize == 2) {
            RadioButton radioButton2 = this.f88583r;
            if (radioButton2 != null) {
                radioButton2.setChecked(true);
                return;
            }
            return;
        }
        if (lineSize != 5) {
            if (lineSize == 10 && (radioButton = this.f88585t) != null) {
                radioButton.setChecked(true);
                return;
            }
            return;
        }
        RadioButton radioButton3 = this.f88584s;
        if (radioButton3 != null) {
            radioButton3.setChecked(true);
        }
    }

    public NoteLayer getLayer() {
        return this.f88586u;
    }

    /* renamed from: l */
    public final void m95923l() {
        Button button = this.f88567b;
        if (button != null) {
            button.setOnClickListener(this.f88590y);
        }
        Button button2 = this.f88568c;
        if (button2 != null) {
            button2.setOnClickListener(this.f88590y);
        }
        Button button3 = this.f88569d;
        if (button3 != null) {
            button3.setOnClickListener(this.f88590y);
        }
        Button button4 = this.f88570e;
        if (button4 != null) {
            button4.setOnClickListener(this.f88590y);
        }
        Button button5 = this.f88575j;
        if (button5 != null) {
            button5.setOnClickListener(this.f88590y);
        }
        RadioGroup radioGroup = this.f88576k;
        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener(this.f88591z);
        }
        RadioGroup radioGroup2 = this.f88582q;
        if (radioGroup2 != null) {
            radioGroup2.setOnCheckedChangeListener(this.f88561A);
        }
    }

    /* renamed from: m */
    public void m95924m(HashMap<Integer, Integer> pageInfo, int startPage) {
        this.f88588w = pageInfo;
        this.f88589x = startPage;
    }

    /* renamed from: n */
    public final void m95925n(final NoteLayer noteLayer) {
        DialogC23766h dialogC23766h = this.f88587v;
        if (dialogC23766h == null || !dialogC23766h.isShowing()) {
            C23765g c23765g = noteLayer.getmNoteLink();
            DialogC23766h dialogC23766h2 = new DialogC23766h(getContext(), C25727R.style.MyDialog);
            this.f88587v = dialogC23766h2;
            dialogC23766h2.m96212x(this.f88588w, this.f88589x);
            this.f88587v.m96208t(c23765g);
            this.f88587v.m96211w(new ViewOnClickListenerC23733d(noteLayer));
            this.f88587v.m96210v(new ViewOnClickListenerC23734e());
            this.f88587v.setCanceledOnTouchOutside(true);
            this.f88587v.show();
            C6778g.m24682d().m24683a(this.f88587v);
        }
    }

    /* renamed from: o */
    public final void m95926o(InterfaceC23763e layer, View v11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (layer == null) {
            return;
        }
        this.f88571f.setVisibility(0);
        this.f88572g.setVisibility(0);
        this.f88573h.setVisibility(8);
        C33156p.m134675f(getContext());
        InterfaceC23768j interfaceC23768j = this.f88566a;
        if (interfaceC23768j != null) {
            interfaceC23768j.mo95929a();
        }
        this.f88563C.setAnimationListener(new AnimationAnimationListenerC23736g());
        this.f88563C.setDuration(400L);
        this.f88562B.setDuration(400L);
        this.f88571f.startAnimation(this.f88562B);
        this.f88574i.startAnimation(this.f88563C);
    }

    /* renamed from: p */
    public final void m95927p(InterfaceC23763e layer, View v11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (layer == null) {
            return;
        }
        this.f88571f.setVisibility(0);
        this.f88572g.setVisibility(8);
        this.f88573h.setVisibility(0);
        InterfaceC23768j interfaceC23768j = this.f88566a;
        if (interfaceC23768j != null) {
            interfaceC23768j.mo95929a();
        }
        C33156p.m134676g(getContext());
        this.f88563C.setAnimationListener(new AnimationAnimationListenerC23737h());
        this.f88563C.setDuration(400L);
        this.f88562B.setDuration(400L);
        this.f88571f.startAnimation(this.f88562B);
        this.f88574i.startAnimation(this.f88563C);
    }

    /* renamed from: q */
    public final void m95928q() {
        this.f88574i.setVisibility(0);
        this.f88565E.setAnimationListener(new AnimationAnimationListenerC23735f());
        this.f88564D.setDuration(400L);
        this.f88565E.setDuration(400L);
        this.f88574i.startAnimation(this.f88564D);
        this.f88571f.startAnimation(this.f88565E);
    }

    public void setColor(int color) {
        this.f88586u.setColor(color);
        if (this.f88576k != null) {
            setRadioCheckByColor(color);
        }
    }

    public void setLayer(NoteLayer layer) {
        this.f88586u = layer;
        setRadioCheckByColor(layer.getColor());
        setRadioCheckByLineSize(layer.getPenWidth());
        if (layer.f88539g == 6) {
            this.f88570e.setVisibility(0);
            Button button = this.f88568c;
            if (button != null) {
                button.setVisibility(8);
                return;
            }
            return;
        }
        Button button2 = this.f88570e;
        if (button2 != null) {
            button2.setVisibility(8);
        }
        Button button3 = this.f88568c;
        if (button3 != null) {
            button3.setVisibility(0);
        }
    }

    public void setLineSize(int lineSize) {
        this.f88586u.setPenWidth(lineSize);
        setRadioCheckByLineSize(lineSize);
    }

    public void setNoteMenuAction(InterfaceC23768j noteMenuAction) {
        this.f88566a = noteMenuAction;
    }

    public NoteMenuLayer(Context context, int layoutResId) {
        super(context);
        this.f88590y = new ViewOnClickListenerC23730a();
        this.f88591z = new C23731b();
        this.f88561A = new C23732c();
        this.f88562B = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        this.f88563C = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
        this.f88564D = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        this.f88565E = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
        setWillNotDraw(false);
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(layoutResId, this);
        this.f88574i = viewInflate.findViewById(C25727R.id.note_menu_btns);
        this.f88567b = (Button) viewInflate.findViewById(C25727R.id.ibtn_note_color);
        this.f88568c = (Button) viewInflate.findViewById(C25727R.id.ibtn_line_size);
        this.f88569d = (Button) viewInflate.findViewById(C25727R.id.ibtn_del_note);
        this.f88570e = (Button) viewInflate.findViewById(C25727R.id.ibtn_edit_link);
        this.f88571f = viewInflate.findViewById(C25727R.id.note_select_line_color_size);
        this.f88572g = viewInflate.findViewById(C25727R.id.book_note_menu_color);
        this.f88573h = viewInflate.findViewById(C25727R.id.book_note_menu_line);
        this.f88575j = (Button) viewInflate.findViewById(C25727R.id.btn_note_menu_back);
        this.f88576k = (RadioGroup) viewInflate.findViewById(C25727R.id.rg_note_color);
        this.f88577l = (RadioButton) viewInflate.findViewById(C25727R.id.rb_note_color_red);
        this.f88581p = (RadioButton) viewInflate.findViewById(C25727R.id.rb_note_color_grn);
        this.f88579n = (RadioButton) viewInflate.findViewById(C25727R.id.rb_note_color_yel);
        this.f88578m = (RadioButton) viewInflate.findViewById(C25727R.id.rb_note_color_blue);
        this.f88580o = (RadioButton) viewInflate.findViewById(C25727R.id.rb_note_color_purple);
        this.f88582q = (RadioGroup) viewInflate.findViewById(C25727R.id.rg_note_line_size);
        this.f88583r = (RadioButton) viewInflate.findViewById(C25727R.id.rb_note_line_size1);
        this.f88584s = (RadioButton) viewInflate.findViewById(C25727R.id.rb_note_line_size2);
        this.f88585t = (RadioButton) viewInflate.findViewById(C25727R.id.rb_note_line_size3);
        m95923l();
    }

    /* renamed from: k */
    public final void m95922k(InterfaceC23763e layer) {
        layer.mo95904b();
        InterfaceC23768j interfaceC23768j = this.f88566a;
        if (interfaceC23768j != null) {
            interfaceC23768j.onDelete();
        }
    }
}
