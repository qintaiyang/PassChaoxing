package com.chaoxing.libhtmleditor.p215ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.C6759c;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.libhtmleditor.manager.C7687d;
import com.chaoxing.libhtmleditor.manager.C7695l;
import com.chaoxing.mobile.chat.C8623i;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NewEditorFontSelectFragment extends BaseFragment {

    /* renamed from: A */
    public ImageView f25708A;

    /* renamed from: B */
    public ImageView f25709B;

    /* renamed from: C */
    public ImageView f25710C;

    /* renamed from: D */
    public ImageView f25711D;

    /* renamed from: E */
    public ImageView f25712E;

    /* renamed from: F */
    public ImageView f25713F;

    /* renamed from: G */
    public ImageView f25714G;

    /* renamed from: H */
    public ImageView f25715H;

    /* renamed from: I */
    public ConstraintLayout f25716I;

    /* renamed from: J */
    public List<ImageView> f25717J = new ArrayList();

    /* renamed from: K */
    public List<ImageView> f25718K = new ArrayList();

    /* renamed from: L */
    public List<TextView> f25719L = new ArrayList();

    /* renamed from: M */
    public int f25720M = 0;

    /* renamed from: N */
    public int f25721N;

    /* renamed from: O */
    public ImageView f25722O;

    /* renamed from: P */
    public LinearLayout f25723P;

    /* renamed from: Q */
    public LinearLayout f25724Q;

    /* renamed from: R */
    public LinearLayout f25725R;

    /* renamed from: e */
    public InterfaceC8031y1 f25726e;

    /* renamed from: f */
    public List<C8623i> f25727f;

    /* renamed from: g */
    public ImageView f25728g;

    /* renamed from: h */
    public ImageView f25729h;

    /* renamed from: i */
    public ImageView f25730i;

    /* renamed from: j */
    public ImageView f25731j;

    /* renamed from: k */
    public ImageView f25732k;

    /* renamed from: l */
    public ImageView f25733l;

    /* renamed from: m */
    public ImageView f25734m;

    /* renamed from: n */
    public ImageView f25735n;

    /* renamed from: o */
    public ImageView f25736o;

    /* renamed from: p */
    public ImageView f25737p;

    /* renamed from: q */
    public TextView f25738q;

    /* renamed from: r */
    public TextView f25739r;

    /* renamed from: s */
    public TextView f25740s;

    /* renamed from: t */
    public TextView f25741t;

    /* renamed from: u */
    public TextView f25742u;

    /* renamed from: v */
    public ImageView f25743v;

    /* renamed from: w */
    public ImageView f25744w;

    /* renamed from: x */
    public ImageView f25745x;

    /* renamed from: y */
    public ImageView f25746y;

    /* renamed from: z */
    public ImageView f25747z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$a */
    public class ViewOnClickListenerC7889a implements View.OnClickListener {
        public ViewOnClickListenerC7889a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_highlight);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$a0 */
    public class ViewOnClickListenerC7890a0 implements View.OnClickListener {
        public ViewOnClickListenerC7890a0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_no_order);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$b */
    public class ViewOnClickListenerC7891b implements View.OnClickListener {
        public ViewOnClickListenerC7891b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_checkbox);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$b0 */
    public class ViewOnLongClickListenerC7892b0 implements View.OnLongClickListener {
        public ViewOnLongClickListenerC7892b0() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29767N1(C7662R.string.note_richtext_font_a3);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$c */
    public class ViewOnClickListenerC7893c implements View.OnClickListener {
        public ViewOnClickListenerC7893c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_toleft);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$c0 */
    public class ViewOnLongClickListenerC7894c0 implements View.OnLongClickListener {
        public ViewOnLongClickListenerC7894c0() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29767N1(C7662R.string.note_richtext_font_a4);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$d */
    public class ViewOnClickListenerC7895d implements View.OnClickListener {
        public ViewOnClickListenerC7895d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_middle);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$d0 */
    public class ViewOnLongClickListenerC7896d0 implements View.OnLongClickListener {
        public ViewOnLongClickListenerC7896d0() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29767N1(C7662R.string.note_richtext_font_a5);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$e */
    public class ViewOnClickListenerC7897e implements View.OnClickListener {
        public ViewOnClickListenerC7897e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_toright);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$e0 */
    public class ViewOnClickListenerC7898e0 implements View.OnClickListener {
        public ViewOnClickListenerC7898e0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_bold);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$f */
    public class ViewOnClickListenerC7899f implements View.OnClickListener {
        public ViewOnClickListenerC7899f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_line_toright);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$f0 */
    public class ViewOnClickListenerC7900f0 implements View.OnClickListener {
        public ViewOnClickListenerC7900f0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_underline);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$g */
    public class ViewOnClickListenerC7901g implements View.OnClickListener {
        public ViewOnClickListenerC7901g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_line_toleft);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$g0 */
    public class ViewOnClickListenerC7902g0 implements View.OnClickListener {
        public ViewOnClickListenerC7902g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_italic);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$h */
    public class ViewOnClickListenerC7903h implements View.OnClickListener {
        public ViewOnClickListenerC7903h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_red);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$h0 */
    public class ViewOnClickListenerC7904h0 implements View.OnClickListener {
        public ViewOnClickListenerC7904h0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_line_middleline);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$i */
    public class ViewOnClickListenerC7905i implements View.OnClickListener {
        public ViewOnClickListenerC7905i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_yellow);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$j */
    public class ViewOnClickListenerC7906j implements View.OnClickListener {
        public ViewOnClickListenerC7906j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_green);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$k */
    public class ViewOnLongClickListenerC7907k implements View.OnLongClickListener {
        public ViewOnLongClickListenerC7907k() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29767N1(C7662R.string.note_richtext_font_a1);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$l */
    public class ViewOnClickListenerC7908l implements View.OnClickListener {
        public ViewOnClickListenerC7908l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_purple);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$m */
    public class ViewOnClickListenerC7909m implements View.OnClickListener {
        public ViewOnClickListenerC7909m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_gray);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$n */
    public class ViewOnClickListenerC7910n implements View.OnClickListener {
        public ViewOnClickListenerC7910n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_black);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$o */
    public class ViewOnClickListenerC7911o implements View.OnClickListener {
        public ViewOnClickListenerC7911o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_title_h1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$p */
    public class ViewOnClickListenerC7912p implements View.OnClickListener {
        public ViewOnClickListenerC7912p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_title_h2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$q */
    public class ViewOnClickListenerC7913q implements View.OnClickListener {
        public ViewOnClickListenerC7913q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_title_h3);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$r */
    public class ViewOnClickListenerC7914r implements View.OnClickListener {
        public ViewOnClickListenerC7914r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_title_h4);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$s */
    public class ViewOnClickListenerC7915s implements View.OnClickListener {
        public ViewOnClickListenerC7915s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_font_a1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$t */
    public class ViewOnClickListenerC7916t implements View.OnClickListener {
        public ViewOnClickListenerC7916t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_font_a2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$u */
    public class ViewOnClickListenerC7917u implements View.OnClickListener {
        public ViewOnClickListenerC7917u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_font_a3);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$v */
    public class ViewOnLongClickListenerC7918v implements View.OnLongClickListener {
        public ViewOnLongClickListenerC7918v() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29767N1(C7662R.string.note_richtext_font_a2);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$w */
    public class ViewOnClickListenerC7919w implements View.OnClickListener {
        public ViewOnClickListenerC7919w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_font_a4);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$x */
    public class ViewOnClickListenerC7920x implements View.OnClickListener {
        public ViewOnClickListenerC7920x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_font_a5);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$y */
    public class ViewOnClickListenerC7921y implements View.OnClickListener {
        public ViewOnClickListenerC7921y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_undo);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorFontSelectFragment$z */
    public class ViewOnClickListenerC7922z implements View.OnClickListener {
        public ViewOnClickListenerC7922z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorFontSelectFragment.this.f25726e != null) {
                NewEditorFontSelectFragment.this.f25726e.mo29798u(C7662R.string.note_richtext_redo);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView(View view) {
        this.f25716I = (ConstraintLayout) view.findViewById(C7662R.id.ll_container);
        ImageView imageView = (ImageView) view.findViewById(C7662R.id.bold);
        this.f25745x = imageView;
        imageView.setImageResource(C7662R.drawable.new_note_richtext_bold);
        ImageView imageView2 = (ImageView) view.findViewById(C7662R.id.underline);
        this.f25746y = imageView2;
        imageView2.setImageResource(C7662R.drawable.new_note_richtext_underline);
        ImageView imageView3 = (ImageView) view.findViewById(C7662R.id.italic);
        this.f25747z = imageView3;
        imageView3.setImageResource(C7662R.drawable.new_note_richtext_italic);
        ImageView imageView4 = (ImageView) view.findViewById(C7662R.id.checkbox);
        this.f25722O = imageView4;
        imageView4.setImageResource(C7662R.drawable.new_note_checkbox_select);
        ImageView imageView5 = (ImageView) view.findViewById(C7662R.id.line_middleline);
        this.f25708A = imageView5;
        imageView5.setImageResource(C7662R.drawable.new_note_richtext_line_middleline);
        ImageView imageView6 = (ImageView) view.findViewById(C7662R.id.highlighte);
        this.f25709B = imageView6;
        imageView6.setImageResource(C7662R.drawable.new_note_richtext_highlighte);
        ImageView imageView7 = (ImageView) view.findViewById(C7662R.id.toleft);
        this.f25710C = imageView7;
        imageView7.setImageResource(C7662R.drawable.new_note_richtext_toleft);
        ImageView imageView8 = (ImageView) view.findViewById(C7662R.id.middle);
        this.f25711D = imageView8;
        imageView8.setImageResource(C7662R.drawable.new_note_richtext_middle);
        ImageView imageView9 = (ImageView) view.findViewById(C7662R.id.toright);
        this.f25712E = imageView9;
        imageView9.setImageResource(C7662R.drawable.new_note_richtext_toright);
        ImageView imageView10 = (ImageView) view.findViewById(C7662R.id.line_toright);
        this.f25713F = imageView10;
        imageView10.setImageResource(C7662R.drawable.new_note_richtext_line_toright);
        ImageView imageView11 = (ImageView) view.findViewById(C7662R.id.line_toleft);
        this.f25714G = imageView11;
        imageView11.setImageResource(C7662R.drawable.new_note_richtext_line_toleft);
        this.f25715H = (ImageView) view.findViewById(C7662R.id.no_order);
        this.f25725R = (LinearLayout) view.findViewById(C7662R.id.ll_color);
        ImageView imageView12 = (ImageView) view.findViewById(C7662R.id.iv1);
        this.f25728g = imageView12;
        imageView12.setImageResource(C7662R.drawable.new_note_richtext_red);
        ImageView imageView13 = (ImageView) view.findViewById(C7662R.id.iv2);
        this.f25729h = imageView13;
        imageView13.setImageResource(C7662R.drawable.new_note_richtext_yellow);
        ImageView imageView14 = (ImageView) view.findViewById(C7662R.id.iv3);
        this.f25730i = imageView14;
        imageView14.setImageResource(C7662R.drawable.new_note_richtext_green);
        ImageView imageView15 = (ImageView) view.findViewById(C7662R.id.iv4);
        this.f25731j = imageView15;
        imageView15.setImageResource(C7662R.drawable.new_note_richtext_purple);
        ImageView imageView16 = (ImageView) view.findViewById(C7662R.id.iv5);
        this.f25732k = imageView16;
        imageView16.setImageResource(C7662R.drawable.new_note_richtext_gray);
        ImageView imageView17 = (ImageView) view.findViewById(C7662R.id.iv6);
        this.f25733l = imageView17;
        imageView17.setImageResource(C7662R.drawable.new_note_richtext_black);
        this.f25723P = (LinearLayout) view.findViewById(C7662R.id.ll_title_font);
        ImageView imageView18 = (ImageView) view.findViewById(C7662R.id.title_font1);
        this.f25734m = imageView18;
        imageView18.setImageResource(C7662R.drawable.new_note_richtext_font_h1);
        ImageView imageView19 = (ImageView) view.findViewById(C7662R.id.title_font2);
        this.f25735n = imageView19;
        imageView19.setImageResource(C7662R.drawable.new_note_richtext_font_h2);
        ImageView imageView20 = (ImageView) view.findViewById(C7662R.id.title_font3);
        this.f25736o = imageView20;
        imageView20.setImageResource(C7662R.drawable.new_note_richtext_font_h3);
        ImageView imageView21 = (ImageView) view.findViewById(C7662R.id.title_font4);
        this.f25737p = imageView21;
        imageView21.setImageResource(C7662R.drawable.new_note_richtext_font_h4);
        ImageView imageView22 = (ImageView) view.findViewById(C7662R.id.undo);
        this.f25744w = imageView22;
        imageView22.setImageResource(C7662R.drawable.new_note_richtext_undo);
        ImageView imageView23 = (ImageView) view.findViewById(C7662R.id.redo);
        this.f25743v = imageView23;
        imageView23.setImageResource(C7662R.drawable.new_note_richtext_redo);
        this.f25724Q = (LinearLayout) view.findViewById(C7662R.id.ll_content_font);
        this.f25738q = (TextView) view.findViewById(C7662R.id.content_font1);
        this.f25739r = (TextView) view.findViewById(C7662R.id.content_font2);
        this.f25740s = (TextView) view.findViewById(C7662R.id.content_font3);
        this.f25741t = (TextView) view.findViewById(C7662R.id.content_font4);
        this.f25742u = (TextView) view.findViewById(C7662R.id.content_font5);
        this.f25717J.clear();
        this.f25717J.add(this.f25733l);
        this.f25717J.add(this.f25728g);
        this.f25717J.add(this.f25729h);
        this.f25717J.add(this.f25730i);
        this.f25717J.add(this.f25731j);
        this.f25717J.add(this.f25732k);
        this.f25718K.clear();
        this.f25718K.add(this.f25734m);
        this.f25718K.add(this.f25735n);
        this.f25718K.add(this.f25736o);
        this.f25718K.add(this.f25737p);
        this.f25719L.clear();
        this.f25719L.add(this.f25738q);
        this.f25719L.add(this.f25739r);
        this.f25719L.add(this.f25740s);
        this.f25719L.add(this.f25741t);
        this.f25719L.add(this.f25742u);
        m30074r9();
        m30073q9(view);
        m30078o9(view);
    }

    /* renamed from: q9 */
    private void m30073q9(View view) {
        view.findViewById(C7662R.id.rl_bold).setOnClickListener(new ViewOnClickListenerC7898e0());
        view.findViewById(C7662R.id.rl_underline).setOnClickListener(new ViewOnClickListenerC7900f0());
        view.findViewById(C7662R.id.rl_italic).setOnClickListener(new ViewOnClickListenerC7902g0());
        view.findViewById(C7662R.id.rl_line_middleline).setOnClickListener(new ViewOnClickListenerC7904h0());
        view.findViewById(C7662R.id.rl_highlighte).setOnClickListener(new ViewOnClickListenerC7889a());
        view.findViewById(C7662R.id.rl_checkbox).setOnClickListener(new ViewOnClickListenerC7891b());
        view.findViewById(C7662R.id.rl_toleft).setOnClickListener(new ViewOnClickListenerC7893c());
        view.findViewById(C7662R.id.rl_middle).setOnClickListener(new ViewOnClickListenerC7895d());
        view.findViewById(C7662R.id.rl_toright).setOnClickListener(new ViewOnClickListenerC7897e());
        view.findViewById(C7662R.id.rl_line_toright).setOnClickListener(new ViewOnClickListenerC7899f());
        view.findViewById(C7662R.id.rl_line_toleft).setOnClickListener(new ViewOnClickListenerC7901g());
        view.findViewById(C7662R.id.rl1).setOnClickListener(new ViewOnClickListenerC7903h());
        view.findViewById(C7662R.id.rl2).setOnClickListener(new ViewOnClickListenerC7905i());
        view.findViewById(C7662R.id.rl3).setOnClickListener(new ViewOnClickListenerC7906j());
        view.findViewById(C7662R.id.rl4).setOnClickListener(new ViewOnClickListenerC7908l());
        view.findViewById(C7662R.id.rl5).setOnClickListener(new ViewOnClickListenerC7909m());
        view.findViewById(C7662R.id.rl6).setOnClickListener(new ViewOnClickListenerC7910n());
        view.findViewById(C7662R.id.rl_title_font1).setOnClickListener(new ViewOnClickListenerC7911o());
        view.findViewById(C7662R.id.rl_title_font2).setOnClickListener(new ViewOnClickListenerC7912p());
        view.findViewById(C7662R.id.rl_title_font3).setOnClickListener(new ViewOnClickListenerC7913q());
        view.findViewById(C7662R.id.rl_title_font4).setOnClickListener(new ViewOnClickListenerC7914r());
        view.findViewById(C7662R.id.rl_content_font1).setOnClickListener(new ViewOnClickListenerC7915s());
        view.findViewById(C7662R.id.rl_content_font2).setOnClickListener(new ViewOnClickListenerC7916t());
        view.findViewById(C7662R.id.rl_content_font3).setOnClickListener(new ViewOnClickListenerC7917u());
        view.findViewById(C7662R.id.rl_content_font4).setOnClickListener(new ViewOnClickListenerC7919w());
        view.findViewById(C7662R.id.rl_content_font5).setOnClickListener(new ViewOnClickListenerC7920x());
        view.findViewById(C7662R.id.rl_undo).setOnClickListener(new ViewOnClickListenerC7921y());
        view.findViewById(C7662R.id.rl_redo).setOnClickListener(new ViewOnClickListenerC7922z());
        view.findViewById(C7662R.id.rl_no_order).setOnClickListener(new ViewOnClickListenerC7890a0());
    }

    /* renamed from: r9 */
    private void m30074r9() {
        ((ViewGroup.MarginLayoutParams) this.f25716I.getLayoutParams()).height = this.f25721N;
        if (C7687d.m29162c(getContext()).m29166e() != null) {
            EditingItemStatus editingItemStatusM29166e = C7687d.m29162c(getContext()).m29166e();
            int textcolor = editingItemStatusM29166e.getTextcolor();
            if (textcolor < 0) {
                textcolor = 0;
            }
            for (int i11 = 0; i11 < this.f25717J.size(); i11++) {
                ImageView imageView = this.f25717J.get(i11);
                if (i11 == textcolor) {
                    imageView.setSelected(true);
                } else {
                    imageView.setSelected(false);
                }
            }
            int fontsize = editingItemStatusM29166e.getFontsize();
            for (int i12 = 0; i12 < this.f25719L.size(); i12++) {
                TextView textView = this.f25719L.get(i12);
                if (i12 == fontsize) {
                    textView.setTextColor(getResources().getColor(C25727R.color.chaoxing_blue));
                } else {
                    textView.setTextColor(getResources().getColor(C25727R.color.normal_black));
                }
            }
            int titleSize = editingItemStatusM29166e.getTitleSize();
            int i13 = 0;
            while (i13 < this.f25718K.size()) {
                ImageView imageView2 = this.f25718K.get(i13);
                i13++;
                if (i13 == titleSize) {
                    imageView2.setSelected(true);
                } else {
                    imageView2.setSelected(false);
                }
            }
            m30072l9(this.f25723P, 48);
            m30072l9(this.f25724Q, 48);
            m30072l9(this.f25725R, 48);
            this.f25743v.setSelected(editingItemStatusM29166e.isHasRedo());
            this.f25744w.setSelected(editingItemStatusM29166e.isHasUndo());
            this.f25745x.setSelected(editingItemStatusM29166e.isBold());
            m30072l9(this.f25745x, 48);
            this.f25746y.setSelected(editingItemStatusM29166e.isUnderline());
            m30072l9(this.f25746y, 48);
            this.f25747z.setSelected(editingItemStatusM29166e.isItalic());
            m30072l9(this.f25747z, 48);
            this.f25708A.setSelected(editingItemStatusM29166e.isStrikeThrough());
            m30072l9(this.f25708A, 48);
            this.f25709B.setSelected(editingItemStatusM29166e.isHighlight());
            m30072l9(this.f25709B, 48);
            m30072l9(this.f25722O, 48);
            this.f25710C.setSelected(editingItemStatusM29166e.getJustifyType() == 0);
            m30072l9(this.f25710C, 48);
            this.f25711D.setSelected(editingItemStatusM29166e.getJustifyType() == 1);
            m30072l9(this.f25711D, 48);
            this.f25712E.setSelected(editingItemStatusM29166e.getJustifyType() == 2);
            m30072l9(this.f25712E, 48);
            m30072l9(this.f25714G, 48);
            m30072l9(this.f25713F, 48);
            m30072l9(this.f25715H, 48);
            return;
        }
        if (C7695l.m29279c(getContext()).m29283e() != null) {
            EditingItemStatus editingItemStatusM29283e = C7695l.m29279c(getContext()).m29283e();
            int textcolor2 = editingItemStatusM29283e.getTextcolor();
            if (textcolor2 < 0) {
                textcolor2 = 0;
            }
            for (int i14 = 0; i14 < this.f25717J.size(); i14++) {
                ImageView imageView3 = this.f25717J.get(i14);
                if (i14 == textcolor2) {
                    imageView3.setSelected(true);
                } else {
                    imageView3.setSelected(false);
                }
            }
            int fontsize2 = editingItemStatusM29283e.getFontsize();
            for (int i15 = 0; i15 < this.f25719L.size(); i15++) {
                TextView textView2 = this.f25719L.get(i15);
                if (i15 == fontsize2) {
                    textView2.setTextColor(getResources().getColor(C25727R.color.chaoxing_blue));
                } else {
                    textView2.setTextColor(getResources().getColor(C25727R.color.normal_black));
                }
            }
            int titleSize2 = editingItemStatusM29283e.getTitleSize();
            int i16 = 0;
            while (i16 < this.f25718K.size()) {
                ImageView imageView4 = this.f25718K.get(i16);
                i16++;
                if (i16 == titleSize2) {
                    imageView4.setSelected(true);
                } else {
                    imageView4.setSelected(false);
                }
            }
            m30076m9(this.f25723P, 48);
            m30076m9(this.f25724Q, 48);
            m30076m9(this.f25725R, 48);
            this.f25743v.setSelected(editingItemStatusM29283e.isHasRedo());
            this.f25744w.setSelected(editingItemStatusM29283e.isHasUndo());
            this.f25745x.setSelected(editingItemStatusM29283e.isBold());
            m30072l9(this.f25745x, 48);
            this.f25746y.setSelected(editingItemStatusM29283e.isUnderline());
            m30072l9(this.f25746y, 48);
            this.f25747z.setSelected(editingItemStatusM29283e.isItalic());
            m30072l9(this.f25747z, 48);
            this.f25708A.setSelected(editingItemStatusM29283e.isStrikeThrough());
            m30072l9(this.f25708A, 48);
            this.f25709B.setSelected(editingItemStatusM29283e.isHighlight());
            m30072l9(this.f25709B, 48);
            m30072l9(this.f25722O, 48);
            this.f25710C.setSelected(editingItemStatusM29283e.getJustifyType() == 0);
            m30072l9(this.f25710C, 48);
            this.f25711D.setSelected(editingItemStatusM29283e.getJustifyType() == 1);
            m30072l9(this.f25711D, 48);
            this.f25712E.setSelected(editingItemStatusM29283e.getJustifyType() == 2);
            m30072l9(this.f25712E, 48);
            m30072l9(this.f25714G, 48);
            m30072l9(this.f25713F, 48);
            m30072l9(this.f25715H, 48);
        }
    }

    /* renamed from: k9 */
    public List<C8623i> m30075k9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8623i(C7662R.string.note_richtext_bold, C7662R.drawable.new_note_richtext_bold));
        arrayList.add(new C8623i(C7662R.string.note_richtext_underline, C7662R.drawable.new_note_richtext_underline));
        arrayList.add(new C8623i(C7662R.string.note_richtext_italic, C7662R.drawable.new_note_richtext_italic));
        arrayList.add(new C8623i(C7662R.string.note_richtext_line_middleline, C7662R.drawable.new_note_richtext_line_middleline));
        arrayList.add(new C8623i(C7662R.string.note_richtext_highlight, C7662R.drawable.new_note_richtext_highlighte));
        arrayList.add(new C8623i(C7662R.string.note_richtext_checkbox, C7662R.drawable.new_note_checkbox_select));
        arrayList.add(new C8623i(C7662R.string.note_richtext_toleft, C7662R.drawable.new_note_richtext_toleft));
        arrayList.add(new C8623i(C7662R.string.note_richtext_middle, C7662R.drawable.new_note_richtext_middle));
        arrayList.add(new C8623i(C7662R.string.note_richtext_toright, C7662R.drawable.new_note_richtext_toright));
        arrayList.add(new C8623i(C7662R.string.note_richtext_line_toright, C7662R.drawable.new_note_richtext_line_toright));
        arrayList.add(new C8623i(C7662R.string.note_richtext_line_toleft, C7662R.drawable.new_note_richtext_line_toleft));
        arrayList.add(new C8623i(C7662R.string.note_richtext_no_order, C7662R.drawable.new_note_richtext_no_order));
        return arrayList;
    }

    /* renamed from: m9 */
    public final void m30076m9(View view, int i11) {
        if (view != null) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).height = (int) (C6514d.m23592a(getActivity(), i11) + this.f25720M);
        }
    }

    /* renamed from: n9 */
    public void m30077n9(InterfaceC8031y1 interfaceC8031y1) {
        this.f25726e = interfaceC8031y1;
    }

    /* renamed from: o9 */
    public final void m30078o9(View view) {
        view.findViewById(C7662R.id.rl_content_font1).setOnLongClickListener(new ViewOnLongClickListenerC7907k());
        view.findViewById(C7662R.id.rl_content_font2).setOnLongClickListener(new ViewOnLongClickListenerC7918v());
        view.findViewById(C7662R.id.rl_content_font3).setOnLongClickListener(new ViewOnLongClickListenerC7892b0());
        view.findViewById(C7662R.id.rl_content_font4).setOnLongClickListener(new ViewOnLongClickListenerC7894c0());
        view.findViewById(C7662R.id.rl_content_font5).setOnLongClickListener(new ViewOnLongClickListenerC7896d0());
    }

    /* renamed from: p9 */
    public void m30079p9(int i11) {
        this.f25721N = i11;
        this.f25720M = (int) (((i11 - C6514d.m23592a(C6759c.m24570a(), 240.0f)) - 4.0f) / 5.0f);
        m30080s9();
    }

    /* renamed from: l9 */
    private void m30072l9(View view, int i11) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).height = (int) (C6514d.m23592a(getActivity(), i11) + this.f25720M);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f25727f = m30075k9();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7662R.layout.new_fra_operation_font, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        if (!z11) {
            m30080s9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m30080s9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: s9 */
    public void m30080s9() {
        if (isAdded()) {
            if (C7687d.m29162c(getContext()).m29166e() == null && C7695l.m29279c(getContext()).m29283e() == null) {
                return;
            }
            m30074r9();
        }
    }
}
