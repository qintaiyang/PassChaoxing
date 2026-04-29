package com.chaoxing.reader.pdz.booknote.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.pdz.booknote.widget.NoteMenuView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteMenuContentView extends LinearLayout {

    /* renamed from: D */
    public static final int f89167D = 1;

    /* renamed from: E */
    public static final int f89168E = 2;

    /* renamed from: A */
    public Animation f89169A;

    /* renamed from: B */
    public Animation f89170B;

    /* renamed from: C */
    public Animation f89171C;

    /* renamed from: a */
    public Button f89172a;

    /* renamed from: b */
    public Button f89173b;

    /* renamed from: c */
    public Button f89174c;

    /* renamed from: d */
    public Button f89175d;

    /* renamed from: e */
    public View f89176e;

    /* renamed from: f */
    public View f89177f;

    /* renamed from: g */
    public View f89178g;

    /* renamed from: h */
    public View f89179h;

    /* renamed from: i */
    public Button f89180i;

    /* renamed from: j */
    public RadioGroup f89181j;

    /* renamed from: k */
    public RadioButton f89182k;

    /* renamed from: l */
    public RadioButton f89183l;

    /* renamed from: m */
    public RadioButton f89184m;

    /* renamed from: n */
    public RadioButton f89185n;

    /* renamed from: o */
    public RadioButton f89186o;

    /* renamed from: p */
    public RadioGroup f89187p;

    /* renamed from: q */
    public RadioButton f89188q;

    /* renamed from: r */
    public RadioButton f89189r;

    /* renamed from: s */
    public RadioButton f89190s;

    /* renamed from: t */
    public HashMap<Integer, Integer> f89191t;

    /* renamed from: u */
    public int f89192u;

    /* renamed from: v */
    public NoteMenuView.InterfaceC23814b f89193v;

    /* renamed from: w */
    public View.OnClickListener f89194w;

    /* renamed from: x */
    public RadioGroup.OnCheckedChangeListener f89195x;

    /* renamed from: y */
    public RadioGroup.OnCheckedChangeListener f89196y;

    /* renamed from: z */
    public Animation f89197z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteMenuContentView$a */
    public class ViewOnClickListenerC23807a implements View.OnClickListener {
        public ViewOnClickListenerC23807a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (C23502R.id.ibtn_note_color == id2) {
                NoteMenuContentView.this.m96502k(v11);
            } else if (C23502R.id.ibtn_line_size == id2) {
                NoteMenuContentView.this.m96503l(v11);
            } else if (C23502R.id.ibtn_del_note == id2) {
                NoteMenuContentView.this.m96500i();
            } else if (C23502R.id.ibtn_edit_link != id2 && C23502R.id.btn_note_menu_back == id2) {
                NoteMenuContentView.this.m96504m();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteMenuContentView$b */
    public class C23808b implements RadioGroup.OnCheckedChangeListener {
        public C23808b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == C23502R.id.rb_note_color_red) {
                NoteMenuContentView.this.setColor(-2130771968);
                return;
            }
            if (checkedId == C23502R.id.rb_note_color_grn) {
                NoteMenuContentView.this.setColor(-2143944893);
                return;
            }
            if (checkedId == C23502R.id.rb_note_color_yel) {
                NoteMenuContentView.this.setColor(-2130706688);
            } else if (checkedId == C23502R.id.rb_note_color_blue) {
                NoteMenuContentView.this.setColor(-2147483393);
            } else if (checkedId == C23502R.id.rb_note_color_purple) {
                NoteMenuContentView.this.setColor(-2132763137);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteMenuContentView$c */
    public class C23809c implements RadioGroup.OnCheckedChangeListener {
        public C23809c() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == C23502R.id.rb_note_line_size1) {
                NoteMenuContentView.this.setLineSize(2);
            } else if (checkedId == C23502R.id.rb_note_line_size2) {
                NoteMenuContentView.this.setLineSize(5);
            } else if (checkedId == C23502R.id.rb_note_line_size3) {
                NoteMenuContentView.this.setLineSize(10);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteMenuContentView$d */
    public class AnimationAnimationListenerC23810d implements Animation.AnimationListener {
        public AnimationAnimationListenerC23810d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            NoteMenuContentView.this.f89176e.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteMenuContentView$e */
    public class AnimationAnimationListenerC23811e implements Animation.AnimationListener {
        public AnimationAnimationListenerC23811e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            NoteMenuContentView.this.f89179h.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteMenuContentView$f */
    public class AnimationAnimationListenerC23812f implements Animation.AnimationListener {
        public AnimationAnimationListenerC23812f() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            NoteMenuContentView.this.f89179h.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    private void setRadioCheckByColor(int color) {
        switch (color) {
            case -2147483393:
                RadioButton radioButton = this.f89183l;
                if (radioButton != null) {
                    radioButton.setChecked(true);
                }
                m96498g(color);
                break;
            case -2143944893:
                RadioButton radioButton2 = this.f89186o;
                if (radioButton2 != null) {
                    radioButton2.setChecked(true);
                }
                m96498g(color);
                break;
            case -2132763137:
                RadioButton radioButton3 = this.f89185n;
                if (radioButton3 != null) {
                    radioButton3.setChecked(true);
                }
                m96498g(color);
                break;
            case -2130771968:
                RadioButton radioButton4 = this.f89182k;
                if (radioButton4 != null) {
                    radioButton4.setChecked(true);
                }
                m96498g(color);
                break;
            case -2130706688:
                RadioButton radioButton5 = this.f89184m;
                if (radioButton5 != null) {
                    radioButton5.setChecked(true);
                }
                m96498g(color);
                break;
        }
    }

    private void setRadioCheckByLineSize(int lineSize) {
        if (lineSize == 2) {
            RadioButton radioButton = this.f89188q;
            if (radioButton != null) {
                radioButton.setChecked(true);
            }
            m96499h(lineSize);
            return;
        }
        if (lineSize == 5) {
            RadioButton radioButton2 = this.f89189r;
            if (radioButton2 != null) {
                radioButton2.setChecked(true);
            }
            m96499h(lineSize);
            return;
        }
        if (lineSize != 10) {
            return;
        }
        RadioButton radioButton3 = this.f89190s;
        if (radioButton3 != null) {
            radioButton3.setChecked(true);
        }
        m96499h(lineSize);
    }

    /* renamed from: g */
    public final void m96498g(int color) {
        NoteMenuView.InterfaceC23814b interfaceC23814b = this.f89193v;
        if (interfaceC23814b != null) {
            interfaceC23814b.mo96515a(color);
        }
    }

    /* renamed from: h */
    public final void m96499h(int size) {
        NoteMenuView.InterfaceC23814b interfaceC23814b = this.f89193v;
        if (interfaceC23814b != null) {
            interfaceC23814b.mo96517c(size);
        }
    }

    /* renamed from: i */
    public final void m96500i() {
        NoteMenuView.InterfaceC23814b interfaceC23814b = this.f89193v;
        if (interfaceC23814b != null) {
            interfaceC23814b.onDelete();
        }
    }

    /* renamed from: j */
    public final void m96501j() {
        Button button = this.f89174c;
        if (button != null) {
            button.setOnClickListener(this.f89194w);
        }
        RadioGroup radioGroup = this.f89181j;
        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener(this.f89195x);
        }
        RadioGroup radioGroup2 = this.f89187p;
        if (radioGroup2 != null) {
            radioGroup2.setOnCheckedChangeListener(this.f89196y);
        }
    }

    /* renamed from: k */
    public final void m96502k(View v11) {
        this.f89176e.setVisibility(0);
        this.f89177f.setVisibility(0);
        this.f89178g.setVisibility(8);
        this.f89169A.setAnimationListener(new AnimationAnimationListenerC23811e());
        this.f89169A.setDuration(400L);
        this.f89197z.setDuration(400L);
        this.f89176e.startAnimation(this.f89197z);
        this.f89179h.startAnimation(this.f89169A);
    }

    /* renamed from: l */
    public final void m96503l(View v11) {
        this.f89176e.setVisibility(0);
        this.f89177f.setVisibility(8);
        this.f89178g.setVisibility(0);
        this.f89169A.setAnimationListener(new AnimationAnimationListenerC23812f());
        this.f89169A.setDuration(400L);
        this.f89197z.setDuration(400L);
        this.f89176e.startAnimation(this.f89197z);
        this.f89179h.startAnimation(this.f89169A);
    }

    /* renamed from: m */
    public final void m96504m() {
        this.f89179h.setVisibility(0);
        this.f89171C.setAnimationListener(new AnimationAnimationListenerC23810d());
        this.f89170B.setDuration(400L);
        this.f89171C.setDuration(400L);
        this.f89179h.startAnimation(this.f89170B);
        this.f89176e.startAnimation(this.f89171C);
    }

    public void setOnNoteMenuActionListener(NoteMenuView.InterfaceC23814b onNoteMenuActionListener) {
        this.f89193v = onNoteMenuActionListener;
    }

    public NoteMenuContentView(Context context, int layoutResId) {
        super(context);
        this.f89194w = new ViewOnClickListenerC23807a();
        this.f89195x = new C23808b();
        this.f89196y = new C23809c();
        this.f89197z = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        this.f89169A = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
        this.f89170B = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        this.f89171C = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
        setWillNotDraw(false);
        View viewInflate = LayoutInflater.from(context).inflate(layoutResId, this);
        this.f89179h = viewInflate.findViewById(C23502R.id.note_menu_btns);
        this.f89174c = (Button) viewInflate.findViewById(C23502R.id.ibtn_del_note);
        this.f89177f = viewInflate.findViewById(C23502R.id.book_note_menu_color);
        this.f89181j = (RadioGroup) viewInflate.findViewById(C23502R.id.rg_note_color);
        this.f89182k = (RadioButton) viewInflate.findViewById(C23502R.id.rb_note_color_red);
        this.f89186o = (RadioButton) viewInflate.findViewById(C23502R.id.rb_note_color_grn);
        this.f89184m = (RadioButton) viewInflate.findViewById(C23502R.id.rb_note_color_yel);
        this.f89183l = (RadioButton) viewInflate.findViewById(C23502R.id.rb_note_color_blue);
        this.f89185n = (RadioButton) viewInflate.findViewById(C23502R.id.rb_note_color_purple);
        this.f89187p = (RadioGroup) viewInflate.findViewById(C23502R.id.rg_note_line_size);
        this.f89188q = (RadioButton) viewInflate.findViewById(C23502R.id.rb_note_line_size1);
        this.f89189r = (RadioButton) viewInflate.findViewById(C23502R.id.rb_note_line_size2);
        this.f89190s = (RadioButton) viewInflate.findViewById(C23502R.id.rb_note_line_size3);
        m96501j();
    }

    public void setColor(int color) {
        setRadioCheckByColor(color);
    }

    public void setLineSize(int lineSize) {
        setRadioCheckByLineSize(lineSize);
    }
}
