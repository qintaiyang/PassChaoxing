package com.chaoxing.libhtmleditor.p215ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditorFontSelectFragment extends BaseFragment {

    /* renamed from: A */
    public ImageView f25382A;

    /* renamed from: B */
    public ImageView f25383B;

    /* renamed from: C */
    public ImageView f25384C;

    /* renamed from: D */
    public TextView f25385D;

    /* renamed from: E */
    public ConstraintLayout f25386E;

    /* renamed from: F */
    public List<ImageView> f25387F = new ArrayList();

    /* renamed from: G */
    public List<ImageView> f25388G = new ArrayList();

    /* renamed from: H */
    public int f25389H = 0;

    /* renamed from: I */
    public int f25390I;

    /* renamed from: J */
    public ImageView f25391J;

    /* renamed from: e */
    public InterfaceC8031y1 f25392e;

    /* renamed from: f */
    public List<C8623i> f25393f;

    /* renamed from: g */
    public ImageView f25394g;

    /* renamed from: h */
    public ImageView f25395h;

    /* renamed from: i */
    public ImageView f25396i;

    /* renamed from: j */
    public ImageView f25397j;

    /* renamed from: k */
    public ImageView f25398k;

    /* renamed from: l */
    public ImageView f25399l;

    /* renamed from: m */
    public ImageView f25400m;

    /* renamed from: n */
    public ImageView f25401n;

    /* renamed from: o */
    public ImageView f25402o;

    /* renamed from: p */
    public ImageView f25403p;

    /* renamed from: q */
    public ImageView f25404q;

    /* renamed from: r */
    public ImageView f25405r;

    /* renamed from: s */
    public ImageView f25406s;

    /* renamed from: t */
    public ImageView f25407t;

    /* renamed from: u */
    public ImageView f25408u;

    /* renamed from: v */
    public ImageView f25409v;

    /* renamed from: w */
    public ImageView f25410w;

    /* renamed from: x */
    public ImageView f25411x;

    /* renamed from: y */
    public ImageView f25412y;

    /* renamed from: z */
    public ImageView f25413z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$a */
    public class ViewOnClickListenerC7793a implements View.OnClickListener {
        public ViewOnClickListenerC7793a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_line_toright);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$b */
    public class ViewOnClickListenerC7794b implements View.OnClickListener {
        public ViewOnClickListenerC7794b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_line_toleft);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$c */
    public class ViewOnClickListenerC7795c implements View.OnClickListener {
        public ViewOnClickListenerC7795c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_red);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$d */
    public class ViewOnClickListenerC7796d implements View.OnClickListener {
        public ViewOnClickListenerC7796d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_yellow);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$e */
    public class ViewOnClickListenerC7797e implements View.OnClickListener {
        public ViewOnClickListenerC7797e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_green);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$f */
    public class ViewOnClickListenerC7798f implements View.OnClickListener {
        public ViewOnClickListenerC7798f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_purple);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$g */
    public class ViewOnClickListenerC7799g implements View.OnClickListener {
        public ViewOnClickListenerC7799g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_gray);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$h */
    public class ViewOnClickListenerC7800h implements View.OnClickListener {
        public ViewOnClickListenerC7800h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_black);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$i */
    public class ViewOnClickListenerC7801i implements View.OnClickListener {
        public ViewOnClickListenerC7801i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_font_a1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$j */
    public class ViewOnClickListenerC7802j implements View.OnClickListener {
        public ViewOnClickListenerC7802j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_font_a2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$k */
    public class ViewOnClickListenerC7803k implements View.OnClickListener {
        public ViewOnClickListenerC7803k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_bold);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$l */
    public class ViewOnClickListenerC7804l implements View.OnClickListener {
        public ViewOnClickListenerC7804l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_font_a3);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$m */
    public class ViewOnClickListenerC7805m implements View.OnClickListener {
        public ViewOnClickListenerC7805m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_font_a4);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$n */
    public class ViewOnClickListenerC7806n implements View.OnClickListener {
        public ViewOnClickListenerC7806n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_undo);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$o */
    public class ViewOnClickListenerC7807o implements View.OnClickListener {
        public ViewOnClickListenerC7807o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_redo);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$p */
    public class ViewOnClickListenerC7808p implements View.OnClickListener {
        public ViewOnClickListenerC7808p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_no_order);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$q */
    public class ViewOnClickListenerC7809q implements View.OnClickListener {
        public ViewOnClickListenerC7809q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_underline);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$r */
    public class ViewOnClickListenerC7810r implements View.OnClickListener {
        public ViewOnClickListenerC7810r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_italic);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$s */
    public class ViewOnClickListenerC7811s implements View.OnClickListener {
        public ViewOnClickListenerC7811s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_line_middleline);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$t */
    public class ViewOnClickListenerC7812t implements View.OnClickListener {
        public ViewOnClickListenerC7812t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_highlight);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$u */
    public class ViewOnClickListenerC7813u implements View.OnClickListener {
        public ViewOnClickListenerC7813u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_checkbox);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$v */
    public class ViewOnClickListenerC7814v implements View.OnClickListener {
        public ViewOnClickListenerC7814v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_toleft);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$w */
    public class ViewOnClickListenerC7815w implements View.OnClickListener {
        public ViewOnClickListenerC7815w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_middle);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorFontSelectFragment$x */
    public class ViewOnClickListenerC7816x implements View.OnClickListener {
        public ViewOnClickListenerC7816x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorFontSelectFragment.this.f25392e != null) {
                EditorFontSelectFragment.this.f25392e.mo29798u(C7662R.string.note_richtext_toright);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView(View view) {
        this.f25385D = (TextView) view.findViewById(C7662R.id.tv_label_text_color);
        this.f25386E = (ConstraintLayout) view.findViewById(C7662R.id.ll_container);
        ImageView imageView = (ImageView) view.findViewById(C7662R.id.bold);
        this.f25406s = imageView;
        imageView.setImageResource(C7662R.drawable.note_richtext_bold);
        ImageView imageView2 = (ImageView) view.findViewById(C7662R.id.underline);
        this.f25407t = imageView2;
        imageView2.setImageResource(C7662R.drawable.note_richtext_underline);
        ImageView imageView3 = (ImageView) view.findViewById(C7662R.id.italic);
        this.f25408u = imageView3;
        imageView3.setImageResource(C7662R.drawable.note_richtext_italic);
        ImageView imageView4 = (ImageView) view.findViewById(C7662R.id.checkbox);
        this.f25391J = imageView4;
        imageView4.setImageResource(C7662R.drawable.note_checkbox_select);
        ImageView imageView5 = (ImageView) view.findViewById(C7662R.id.line_middleline);
        this.f25409v = imageView5;
        imageView5.setImageResource(C7662R.drawable.note_richtext_line_middleline);
        ImageView imageView6 = (ImageView) view.findViewById(C7662R.id.highlighte);
        this.f25410w = imageView6;
        imageView6.setImageResource(C7662R.drawable.note_richtext_highlighte);
        ImageView imageView7 = (ImageView) view.findViewById(C7662R.id.toleft);
        this.f25411x = imageView7;
        imageView7.setImageResource(C7662R.drawable.note_richtext_toleft);
        ImageView imageView8 = (ImageView) view.findViewById(C7662R.id.middle);
        this.f25412y = imageView8;
        imageView8.setImageResource(C7662R.drawable.note_richtext_middle);
        ImageView imageView9 = (ImageView) view.findViewById(C7662R.id.toright);
        this.f25413z = imageView9;
        imageView9.setImageResource(C7662R.drawable.note_richtext_toright);
        ImageView imageView10 = (ImageView) view.findViewById(C7662R.id.line_toright);
        this.f25382A = imageView10;
        imageView10.setImageResource(C7662R.drawable.note_richtext_line_toright);
        ImageView imageView11 = (ImageView) view.findViewById(C7662R.id.line_toleft);
        this.f25383B = imageView11;
        imageView11.setImageResource(C7662R.drawable.note_richtext_line_toleft);
        this.f25384C = (ImageView) view.findViewById(C7662R.id.no_order);
        ImageView imageView12 = (ImageView) view.findViewById(C7662R.id.iv1);
        this.f25394g = imageView12;
        imageView12.setImageResource(C7662R.drawable.note_richtext_red);
        ImageView imageView13 = (ImageView) view.findViewById(C7662R.id.iv2);
        this.f25395h = imageView13;
        imageView13.setImageResource(C7662R.drawable.note_richtext_yellow);
        ImageView imageView14 = (ImageView) view.findViewById(C7662R.id.iv3);
        this.f25396i = imageView14;
        imageView14.setImageResource(C7662R.drawable.note_richtext_green);
        ImageView imageView15 = (ImageView) view.findViewById(C7662R.id.iv4);
        this.f25397j = imageView15;
        imageView15.setImageResource(C7662R.drawable.note_richtext_purple);
        ImageView imageView16 = (ImageView) view.findViewById(C7662R.id.iv5);
        this.f25398k = imageView16;
        imageView16.setImageResource(C7662R.drawable.note_richtext_gray);
        ImageView imageView17 = (ImageView) view.findViewById(C7662R.id.iv6);
        this.f25399l = imageView17;
        imageView17.setImageResource(C7662R.drawable.note_richtext_black);
        ImageView imageView18 = (ImageView) view.findViewById(C7662R.id.font1);
        this.f25400m = imageView18;
        imageView18.setImageResource(C7662R.drawable.note_richtext_font_a1);
        ImageView imageView19 = (ImageView) view.findViewById(C7662R.id.font2);
        this.f25401n = imageView19;
        imageView19.setImageResource(C7662R.drawable.note_richtext_font_a2);
        ImageView imageView20 = (ImageView) view.findViewById(C7662R.id.font3);
        this.f25402o = imageView20;
        imageView20.setImageResource(C7662R.drawable.note_richtext_font_a3);
        ImageView imageView21 = (ImageView) view.findViewById(C7662R.id.font4);
        this.f25403p = imageView21;
        imageView21.setImageResource(C7662R.drawable.note_richtext_font_a4);
        ImageView imageView22 = (ImageView) view.findViewById(C7662R.id.undo);
        this.f25405r = imageView22;
        imageView22.setImageResource(C7662R.drawable.note_richtext_undo);
        ImageView imageView23 = (ImageView) view.findViewById(C7662R.id.redo);
        this.f25404q = imageView23;
        imageView23.setImageResource(C7662R.drawable.note_richtext_redo);
        this.f25387F.clear();
        this.f25387F.add(this.f25399l);
        this.f25387F.add(this.f25394g);
        this.f25387F.add(this.f25395h);
        this.f25387F.add(this.f25396i);
        this.f25387F.add(this.f25397j);
        this.f25387F.add(this.f25398k);
        this.f25388G.clear();
        this.f25388G.add(this.f25400m);
        this.f25388G.add(this.f25401n);
        this.f25388G.add(this.f25402o);
        this.f25388G.add(this.f25403p);
        m29737p9();
        m29736o9(view);
    }

    /* renamed from: k9 */
    public List<C8623i> m29732k9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8623i(C7662R.string.note_richtext_bold, C7662R.drawable.note_richtext_bold));
        arrayList.add(new C8623i(C7662R.string.note_richtext_underline, C7662R.drawable.note_richtext_underline));
        arrayList.add(new C8623i(C7662R.string.note_richtext_italic, C7662R.drawable.note_richtext_italic));
        arrayList.add(new C8623i(C7662R.string.note_richtext_line_middleline, C7662R.drawable.note_richtext_line_middleline));
        arrayList.add(new C8623i(C7662R.string.note_richtext_highlight, C7662R.drawable.note_richtext_highlighte));
        arrayList.add(new C8623i(C7662R.string.note_richtext_checkbox, C7662R.drawable.note_checkbox_select));
        arrayList.add(new C8623i(C7662R.string.note_richtext_toleft, C7662R.drawable.note_richtext_toleft));
        arrayList.add(new C8623i(C7662R.string.note_richtext_middle, C7662R.drawable.note_richtext_middle));
        arrayList.add(new C8623i(C7662R.string.note_richtext_toright, C7662R.drawable.note_richtext_toright));
        arrayList.add(new C8623i(C7662R.string.note_richtext_line_toright, C7662R.drawable.note_richtext_line_toright));
        arrayList.add(new C8623i(C7662R.string.note_richtext_line_toleft, C7662R.drawable.note_richtext_line_toleft));
        arrayList.add(new C8623i(C7662R.string.note_richtext_no_order, C7662R.drawable.note_richtext_no_order));
        return arrayList;
    }

    /* renamed from: m9 */
    public void m29734m9(InterfaceC8031y1 interfaceC8031y1) {
        this.f25392e = interfaceC8031y1;
    }

    /* renamed from: n9 */
    public void m29735n9(int i11) {
        this.f25390I = i11;
        this.f25389H = (int) ((i11 - C6514d.m23592a(C6759c.m24570a(), 213.0f)) / 4.0f);
        m29738q9();
    }

    /* renamed from: o9 */
    public final void m29736o9(View view) {
        view.findViewById(C7662R.id.rl_bold).setOnClickListener(new ViewOnClickListenerC7803k());
        view.findViewById(C7662R.id.rl_underline).setOnClickListener(new ViewOnClickListenerC7809q());
        view.findViewById(C7662R.id.rl_italic).setOnClickListener(new ViewOnClickListenerC7810r());
        view.findViewById(C7662R.id.rl_line_middleline).setOnClickListener(new ViewOnClickListenerC7811s());
        view.findViewById(C7662R.id.rl_highlighte).setOnClickListener(new ViewOnClickListenerC7812t());
        view.findViewById(C7662R.id.rl_checkbox).setOnClickListener(new ViewOnClickListenerC7813u());
        view.findViewById(C7662R.id.rl_toleft).setOnClickListener(new ViewOnClickListenerC7814v());
        view.findViewById(C7662R.id.rl_middle).setOnClickListener(new ViewOnClickListenerC7815w());
        view.findViewById(C7662R.id.rl_toright).setOnClickListener(new ViewOnClickListenerC7816x());
        view.findViewById(C7662R.id.rl_line_toright).setOnClickListener(new ViewOnClickListenerC7793a());
        view.findViewById(C7662R.id.rl_line_toleft).setOnClickListener(new ViewOnClickListenerC7794b());
        view.findViewById(C7662R.id.rl1).setOnClickListener(new ViewOnClickListenerC7795c());
        view.findViewById(C7662R.id.rl2).setOnClickListener(new ViewOnClickListenerC7796d());
        view.findViewById(C7662R.id.rl3).setOnClickListener(new ViewOnClickListenerC7797e());
        view.findViewById(C7662R.id.rl4).setOnClickListener(new ViewOnClickListenerC7798f());
        view.findViewById(C7662R.id.rl5).setOnClickListener(new ViewOnClickListenerC7799g());
        view.findViewById(C7662R.id.rl6).setOnClickListener(new ViewOnClickListenerC7800h());
        view.findViewById(C7662R.id.rl_font1).setOnClickListener(new ViewOnClickListenerC7801i());
        view.findViewById(C7662R.id.rl_font2).setOnClickListener(new ViewOnClickListenerC7802j());
        view.findViewById(C7662R.id.rl_font3).setOnClickListener(new ViewOnClickListenerC7804l());
        view.findViewById(C7662R.id.rl_font4).setOnClickListener(new ViewOnClickListenerC7805m());
        view.findViewById(C7662R.id.rl_undo).setOnClickListener(new ViewOnClickListenerC7806n());
        view.findViewById(C7662R.id.rl_redo).setOnClickListener(new ViewOnClickListenerC7807o());
        view.findViewById(C7662R.id.rl_no_order).setOnClickListener(new ViewOnClickListenerC7808p());
    }

    /* renamed from: p9 */
    public final void m29737p9() {
        ((ViewGroup.MarginLayoutParams) this.f25386E.getLayoutParams()).height = this.f25390I;
        float f11 = this.f25389H / 3;
        ((ViewGroup.MarginLayoutParams) this.f25385D.getLayoutParams()).topMargin = (int) (C6514d.m23592a(getContext(), 18.0f) + f11);
        if (C7687d.m29162c(getContext()).m29166e() != null) {
            EditingItemStatus editingItemStatusM29166e = C7687d.m29162c(getContext()).m29166e();
            int textcolor = editingItemStatusM29166e.getTextcolor();
            if (textcolor < 0) {
                textcolor = 0;
            }
            for (int i11 = 0; i11 < this.f25387F.size(); i11++) {
                ImageView imageView = this.f25387F.get(i11);
                if (i11 == textcolor) {
                    imageView.setSelected(true);
                } else {
                    imageView.setSelected(false);
                }
                ViewGroup viewGroup = (ViewGroup) imageView.getParent();
                if (viewGroup != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
                    marginLayoutParams.topMargin = (int) (C6514d.m23592a(getContext(), 10.0f) + f11);
                    marginLayoutParams.bottomMargin = (int) (C6514d.m23592a(getContext(), 10.0f) + f11);
                }
            }
            int fontsize = editingItemStatusM29166e.getFontsize();
            for (int i12 = 0; i12 < this.f25388G.size(); i12++) {
                ImageView imageView2 = this.f25388G.get(i12);
                if (i12 == fontsize) {
                    imageView2.setSelected(true);
                } else {
                    imageView2.setSelected(false);
                }
                m29733l9(imageView2, 51);
            }
            this.f25404q.setSelected(editingItemStatusM29166e.isHasRedo());
            m29733l9(this.f25404q, 51);
            this.f25405r.setSelected(editingItemStatusM29166e.isHasUndo());
            m29733l9(this.f25405r, 51);
            this.f25406s.setSelected(editingItemStatusM29166e.isBold());
            m29733l9(this.f25406s, 40);
            this.f25407t.setSelected(editingItemStatusM29166e.isUnderline());
            m29733l9(this.f25407t, 40);
            this.f25408u.setSelected(editingItemStatusM29166e.isItalic());
            m29733l9(this.f25408u, 40);
            this.f25409v.setSelected(editingItemStatusM29166e.isStrikeThrough());
            m29733l9(this.f25409v, 40);
            this.f25410w.setSelected(editingItemStatusM29166e.isHighlight());
            m29733l9(this.f25410w, 40);
            m29733l9(this.f25391J, 40);
            this.f25411x.setSelected(editingItemStatusM29166e.getJustifyType() == 0);
            m29733l9(this.f25411x, 40);
            this.f25412y.setSelected(editingItemStatusM29166e.getJustifyType() == 1);
            m29733l9(this.f25412y, 40);
            this.f25413z.setSelected(editingItemStatusM29166e.getJustifyType() == 2);
            m29733l9(this.f25413z, 40);
            m29733l9(this.f25383B, 40);
            m29733l9(this.f25382A, 40);
            m29733l9(this.f25384C, 40);
            return;
        }
        if (C7695l.m29279c(getContext()).m29283e() != null) {
            EditingItemStatus editingItemStatusM29283e = C7695l.m29279c(getContext()).m29283e();
            int textcolor2 = editingItemStatusM29283e.getTextcolor();
            if (textcolor2 < 0) {
                textcolor2 = 0;
            }
            for (int i13 = 0; i13 < this.f25387F.size(); i13++) {
                ImageView imageView3 = this.f25387F.get(i13);
                if (i13 == textcolor2) {
                    imageView3.setSelected(true);
                } else {
                    imageView3.setSelected(false);
                }
                ViewGroup viewGroup2 = (ViewGroup) imageView3.getParent();
                if (viewGroup2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
                    marginLayoutParams2.topMargin = (int) (C6514d.m23592a(getContext(), 10.0f) + f11);
                    marginLayoutParams2.bottomMargin = (int) (C6514d.m23592a(getContext(), 10.0f) + f11);
                }
            }
            int fontsize2 = editingItemStatusM29283e.getFontsize();
            for (int i14 = 0; i14 < this.f25388G.size(); i14++) {
                ImageView imageView4 = this.f25388G.get(i14);
                if (i14 == fontsize2) {
                    imageView4.setSelected(true);
                } else {
                    imageView4.setSelected(false);
                }
                m29733l9(imageView4, 51);
            }
            this.f25404q.setSelected(editingItemStatusM29283e.isHasRedo());
            m29733l9(this.f25404q, 51);
            this.f25405r.setSelected(editingItemStatusM29283e.isHasUndo());
            m29733l9(this.f25405r, 51);
            this.f25406s.setSelected(editingItemStatusM29283e.isBold());
            m29733l9(this.f25406s, 40);
            this.f25407t.setSelected(editingItemStatusM29283e.isUnderline());
            m29733l9(this.f25407t, 40);
            this.f25408u.setSelected(editingItemStatusM29283e.isItalic());
            m29733l9(this.f25408u, 40);
            this.f25409v.setSelected(editingItemStatusM29283e.isStrikeThrough());
            m29733l9(this.f25409v, 40);
            this.f25410w.setSelected(editingItemStatusM29283e.isHighlight());
            m29733l9(this.f25410w, 40);
            m29733l9(this.f25391J, 40);
            this.f25411x.setSelected(editingItemStatusM29283e.getJustifyType() == 0);
            m29733l9(this.f25411x, 40);
            this.f25412y.setSelected(editingItemStatusM29283e.getJustifyType() == 1);
            m29733l9(this.f25412y, 40);
            this.f25413z.setSelected(editingItemStatusM29283e.getJustifyType() == 2);
            m29733l9(this.f25413z, 40);
            m29733l9(this.f25383B, 40);
            m29733l9(this.f25382A, 40);
            m29733l9(this.f25384C, 40);
        }
    }

    /* renamed from: l9 */
    public final void m29733l9(View view, int i11) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).height = (int) (C6514d.m23592a(getActivity(), i11) + this.f25389H);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f25393f = m29732k9();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7662R.layout.fra_operation_font, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        if (!z11) {
            m29738q9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m29738q9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: q9 */
    public void m29738q9() {
        if (isAdded()) {
            if (C7687d.m29162c(getContext()).m29166e() == null && C7695l.m29279c(getContext()).m29283e() == null) {
                return;
            }
            m29737p9();
        }
    }
}
