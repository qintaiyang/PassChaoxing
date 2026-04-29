package com.chaoxing.mobile.webapp;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.libhtmleditor.manager.C7686c;
import com.chaoxing.libhtmleditor.widget.GridPagerAdapter;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CommonEditorBottomOptionsPanel extends LinearLayout implements View.OnClickListener {

    /* renamed from: V0 */
    public static String f84344V0 = "PANEL_OPERATE";

    /* renamed from: W0 */
    public static String f84345W0 = "PANEL_AUDIO";

    /* renamed from: X0 */
    public static String f84346X0 = "PANEL_CAMERA";

    /* renamed from: Y0 */
    public static String f84347Y0 = "PANEL_A";

    /* renamed from: Z0 */
    public static String f84348Z0 = "PANEL_OL";

    /* renamed from: A */
    public ImageView f84349A;

    /* renamed from: B */
    public ImageView f84350B;

    /* renamed from: C */
    public ImageView f84351C;

    /* renamed from: C0 */
    public View f84352C0;

    /* renamed from: D */
    public ImageView f84353D;

    /* renamed from: E */
    public ImageView f84354E;

    /* renamed from: F */
    public ImageView f84355F;

    /* renamed from: G */
    public ImageView f84356G;

    /* renamed from: H */
    public ImageView f84357H;

    /* renamed from: I */
    public ImageView f84358I;

    /* renamed from: J */
    public ImageView f84359J;

    /* renamed from: K */
    public ImageView f84360K;

    /* renamed from: L */
    public ImageView f84361L;

    /* renamed from: M */
    public ImageView f84362M;

    /* renamed from: N */
    public ImageView f84363N;

    /* renamed from: O */
    public ImageView f84364O;

    /* renamed from: P */
    public TextView f84365P;

    /* renamed from: P0 */
    public View f84366P0;

    /* renamed from: Q */
    public ConstraintLayout f84367Q;

    /* renamed from: R */
    public int f84368R;

    /* renamed from: S */
    public int f84369S;

    /* renamed from: T */
    public RelativeLayout f84370T;

    /* renamed from: U */
    public List<BottomTool> f84371U;

    /* renamed from: V */
    public List<PannelTopBntInfo> f84372V;

    /* renamed from: W */
    public LinearLayout f84373W;

    /* renamed from: a */
    public InterfaceC22847g f84374a;

    /* renamed from: a0 */
    public LinearLayout f84375a0;

    /* renamed from: b */
    public boolean f84376b;

    /* renamed from: b0 */
    public View f84377b0;

    /* renamed from: c */
    public boolean f84378c;

    /* renamed from: c0 */
    public View f84379c0;

    /* renamed from: d */
    public RightConfig f84380d;

    /* renamed from: e */
    public PannelTopConfig f84381e;

    /* renamed from: f */
    public View f84382f;

    /* renamed from: g */
    public ImageView f84383g;

    /* renamed from: h */
    public ImageView f84384h;

    /* renamed from: i */
    public ImageView f84385i;

    /* renamed from: j */
    public ViewPager f84386j;

    /* renamed from: k */
    public CirclePageIndicator f84387k;

    /* renamed from: l */
    public HorizontalScrollView f84388l;

    /* renamed from: m */
    public View f84389m;

    /* renamed from: n */
    public View f84390n;

    /* renamed from: o */
    public Handler f84391o;

    /* renamed from: p */
    public List<ImageView> f84392p;

    /* renamed from: q */
    public List<ImageView> f84393q;

    /* renamed from: r */
    public ImageView f84394r;

    /* renamed from: s */
    public ImageView f84395s;

    /* renamed from: t */
    public ImageView f84396t;

    /* renamed from: u */
    public ImageView f84397u;

    /* renamed from: v */
    public ImageView f84398v;

    /* renamed from: w */
    public ImageView f84399w;

    /* renamed from: x */
    public ImageView f84400x;

    /* renamed from: y */
    public ImageView f84401y;

    /* renamed from: z */
    public ImageView f84402z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel$a */
    public class ViewOnClickListenerC22841a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PanelTopItem f84403a;

        /* renamed from: b */
        public final /* synthetic */ PannelTopBntInfo f84404b;

        public ViewOnClickListenerC22841a(final PanelTopItem val$item, final PannelTopBntInfo val$topBntInfo) {
            this.f84403a = val$item;
            this.f84404b = val$topBntInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CommonEditorBottomOptionsPanel.this.m91755v(this.f84403a, this.f84404b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel$b */
    public class ViewOnClickListenerC22842b implements View.OnClickListener {
        public ViewOnClickListenerC22842b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CommonEditorBottomOptionsPanel.this.m91748o();
            if (CommonEditorBottomOptionsPanel.this.f84374a != null) {
                CommonEditorBottomOptionsPanel.this.f84374a.mo91767c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel$c */
    public class C22843c implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C22892h f84407a;

        public C22843c(final C22892h val$expressionAdapter) {
            this.f84407a = val$expressionAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            BottomTool bottomTool = (BottomTool) this.f84407a.getItem(position);
            if (CommonEditorBottomOptionsPanel.this.f84374a != null) {
                CommonEditorBottomOptionsPanel.this.f84374a.mo91765a(bottomTool);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel$d */
    public class RunnableC22844d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC22844d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonEditorBottomOptionsPanel.this.f84370T.addView(CommonEditorBottomOptionsPanel.this.f84390n, new ViewGroup.LayoutParams(-1, CommonEditorBottomOptionsPanel.this.f84369S));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel$e */
    public class RunnableC22845e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC22845e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonEditorBottomOptionsPanel.this.f84370T.addView(CommonEditorBottomOptionsPanel.this.f84382f, new ViewGroup.LayoutParams(-1, CommonEditorBottomOptionsPanel.this.f84369S));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel$f */
    public interface InterfaceC22846f {
        /* renamed from: a */
        void m91760a(View view, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel$g */
    public interface InterfaceC22847g {
        /* renamed from: D */
        void mo91761D();

        /* renamed from: H */
        void mo91762H(boolean select);

        /* renamed from: L */
        void mo91763L(boolean select);

        /* renamed from: M */
        void mo91764M();

        /* renamed from: a */
        void mo91765a(BottomTool item);

        /* renamed from: b */
        void mo91766b(RightConfig config);

        /* renamed from: c */
        void mo91767c();

        /* renamed from: d */
        void mo91768d();

        /* renamed from: e */
        void mo91769e(String msg);

        /* renamed from: u */
        void mo91770u(int operation);
    }

    public CommonEditorBottomOptionsPanel(Context context) {
        super(context);
        this.f84391o = new Handler();
        this.f84392p = new ArrayList();
        this.f84393q = new ArrayList();
        this.f84368R = 0;
        this.f84369S = (int) C6514d.m23592a(C6759c.m24570a(), 220.0f);
        this.f84372V = new ArrayList();
        m91754u(context);
    }

    /* renamed from: g */
    public final void m91740g() {
        for (int i11 = 0; i11 < this.f84373W.getChildCount(); i11++) {
            View childAt = this.f84373W.getChildAt(i11);
            if (childAt instanceof PanelTopItem) {
                PanelTopItem panelTopItem = (PanelTopItem) childAt;
                if (TextUtils.equals(f84347Y0, panelTopItem.f84438c.getName())) {
                    panelTopItem.f84436a.setSelected(false);
                    return;
                }
            }
        }
    }

    /* renamed from: h */
    public final void m91741h() {
        View childAt;
        if (this.f84370T.getChildCount() > 0) {
            RelativeLayout relativeLayout = this.f84370T;
            childAt = relativeLayout.getChildAt(relativeLayout.getChildCount() - 1);
        } else {
            childAt = null;
        }
        if (childAt == null) {
            InterfaceC22847g interfaceC22847g = this.f84374a;
            if (interfaceC22847g != null) {
                interfaceC22847g.mo91768d();
            }
            if (C7686c.m29146c(getContext()).m29150e() == null) {
                if (C7686c.m29146c(getContext()).m29148b() == null) {
                    C7686c.m29146c(getContext()).m29153h(new EditingItemStatus());
                }
                C7686c.m29146c(getContext()).m29151f();
                m91759z();
            }
            this.f84391o.postDelayed(new RunnableC22845e(), 200L);
            return;
        }
        if (childAt.equals(this.f84382f)) {
            m91748o();
            InterfaceC22847g interfaceC22847g2 = this.f84374a;
            if (interfaceC22847g2 != null) {
                interfaceC22847g2.mo91767c();
                return;
            }
            return;
        }
        if (C7686c.m29146c(getContext()).m29150e() == null) {
            if (C7686c.m29146c(getContext()).m29148b() == null) {
                C7686c.m29146c(getContext()).m29153h(new EditingItemStatus());
            }
            C7686c.m29146c(getContext()).m29151f();
            m91759z();
        }
        setKeyboardImage(true);
        this.f84370T.addView(this.f84382f, new ViewGroup.LayoutParams(-1, this.f84369S));
        if (childAt.equals(this.f84390n)) {
            this.f84370T.removeView(childAt);
        }
    }

    /* renamed from: i */
    public final void m91742i() {
        if (this.f84374a != null) {
            ToolType toolType = ToolType.cx_record;
            BottomTool bottomToolM91745l = m91745l(toolType.name());
            if (bottomToolM91745l == null) {
                bottomToolM91745l = new BottomTool();
                bottomToolM91745l.setName(toolType.name());
            }
            this.f84374a.mo91765a(bottomToolM91745l);
        }
    }

    /* renamed from: j */
    public final void m91743j() {
        if (this.f84374a != null) {
            ToolType toolType = ToolType.cx_camera;
            BottomTool bottomToolM91745l = m91745l(toolType.name());
            if (bottomToolM91745l == null) {
                bottomToolM91745l = new BottomTool();
                bottomToolM91745l.setName(toolType.name());
            }
            this.f84374a.mo91765a(bottomToolM91745l);
        }
    }

    /* renamed from: l */
    public final BottomTool m91745l(String name) {
        List<BottomTool> list = this.f84371U;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (BottomTool bottomTool : this.f84371U) {
            if (TextUtils.equals(bottomTool.getName(), name)) {
                return bottomTool;
            }
        }
        return null;
    }

    /* renamed from: m */
    public final String m91746m(String msg) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msgType", msg);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: n */
    public boolean m91747n() {
        return this.f84370T.getChildCount() > 0;
    }

    /* renamed from: p */
    public void m91749p(boolean showToolBar, RightConfig config, PannelTopConfig topConfig, boolean showBackground) {
        this.f84376b = showToolBar;
        this.f84378c = showBackground;
        this.f84380d = config;
        this.f84381e = topConfig;
        this.f84372V.clear();
        m91753t();
    }

    public void setKeyboardImage(boolean canClose) {
        if (canClose) {
            this.f84383g.setImageResource(C7662R.drawable.note_open_keyboard);
        } else {
            this.f84383g.setImageResource(C7662R.drawable.note_open_keyboard_icon);
        }
    }

    public void setOnItemOperateListener(InterfaceC22847g onItemOperateListener) {
        this.f84374a = onItemOperateListener;
    }

    public void setOptions(List<BottomTool> options) {
        this.f84371U = options;
    }

    public void setPanelHeight(int height) throws Resources.NotFoundException {
        this.f84369S = height;
        float f11 = height;
        m91751r((int) (f11 - C6514d.m23592a(C6759c.m24570a(), 20.0f)));
        this.f84368R = (int) ((f11 - C6514d.m23592a(C6759c.m24570a(), 213.0f)) / 4.0f);
        m91759z();
    }

    /* renamed from: t */
    public final void m91753t() {
        this.f84373W.removeAllViews();
        PannelTopConfig pannelTopConfig = this.f84381e;
        if (pannelTopConfig != null) {
            int showAudio = pannelTopConfig.getShowAudio();
            int showCamera = this.f84381e.getShowCamera();
            int showOl = this.f84381e.getShowOl();
            int showA = this.f84381e.getShowA();
            this.f84372V.add(new PannelTopBntInfo(f84344V0));
            if (showAudio == 1) {
                this.f84372V.add(new PannelTopBntInfo(f84345W0));
            }
            if (showCamera == 1) {
                this.f84372V.add(new PannelTopBntInfo(f84346X0));
            }
            if (showA == 1) {
                this.f84372V.add(new PannelTopBntInfo(f84347Y0));
            }
            if (showOl == 1) {
                this.f84372V.add(new PannelTopBntInfo(f84348Z0));
            }
            if (this.f84381e.getTopBntInfos() != null && !this.f84381e.getTopBntInfos().isEmpty()) {
                this.f84372V.addAll(this.f84381e.getTopBntInfos());
            }
        }
        int width = (int) ((C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 72.0f)) / 5.0f);
        List<PannelTopBntInfo> list = this.f84372V;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (PannelTopBntInfo pannelTopBntInfo : this.f84372V) {
            PanelTopItem panelTopItem = new PanelTopItem(getContext());
            panelTopItem.setData(pannelTopBntInfo);
            panelTopItem.setOnClickListener(new ViewOnClickListenerC22841a(panelTopItem, pannelTopBntInfo));
            this.f84373W.addView(panelTopItem, new LinearLayout.LayoutParams(width, -1));
        }
    }

    /* renamed from: x */
    public void m91757x(boolean isShow) {
        if (isShow) {
            this.f84377b0.setVisibility(0);
            this.f84366P0.setVisibility(0);
            this.f84352C0.setVisibility(0);
            this.f84379c0.setVisibility(8);
            return;
        }
        this.f84377b0.setVisibility(8);
        this.f84366P0.setVisibility(8);
        this.f84352C0.setVisibility(8);
        this.f84379c0.setVisibility(8);
    }

    /* renamed from: y */
    public void m91758y(EditingItemStatus editingItemStatus) {
        if (editingItemStatus == null || this.f84373W == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f84373W.getChildCount(); i11++) {
            View childAt = this.f84373W.getChildAt(i11);
            if (childAt instanceof PanelTopItem) {
                PanelTopItem panelTopItem = (PanelTopItem) childAt;
                if (TextUtils.equals(f84348Z0, panelTopItem.f84438c.getName())) {
                    panelTopItem.f84436a.setSelected(editingItemStatus.getOrderedListType() == 1);
                    return;
                }
            }
        }
    }

    /* renamed from: k */
    public final void m91744k() {
        View childAt;
        m91740g();
        if (this.f84370T.getChildCount() > 0) {
            RelativeLayout relativeLayout = this.f84370T;
            childAt = relativeLayout.getChildAt(relativeLayout.getChildCount() - 1);
        } else {
            childAt = null;
        }
        if (childAt == null) {
            InterfaceC22847g interfaceC22847g = this.f84374a;
            if (interfaceC22847g != null) {
                interfaceC22847g.mo91768d();
            }
            this.f84391o.postDelayed(new RunnableC22844d(), 200L);
            return;
        }
        if (!childAt.equals(this.f84390n)) {
            setKeyboardImage(true);
            this.f84370T.addView(this.f84390n, new ViewGroup.LayoutParams(-1, this.f84369S));
            if (childAt.equals(this.f84382f)) {
                this.f84370T.removeView(childAt);
                return;
            }
            return;
        }
        m91748o();
        InterfaceC22847g interfaceC22847g2 = this.f84374a;
        if (interfaceC22847g2 != null) {
            interfaceC22847g2.mo91767c();
        }
    }

    /* renamed from: o */
    public void m91748o() {
        m91740g();
        this.f84370T.removeAllViews();
        InterfaceC22847g interfaceC22847g = this.f84374a;
        if (interfaceC22847g != null) {
            interfaceC22847g.mo91761D();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC22847g interfaceC22847g;
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 != C8207R.id.btn_dismiss) {
            if (id2 == C8207R.id.btn_right) {
                InterfaceC22847g interfaceC22847g2 = this.f84374a;
                if (interfaceC22847g2 != null) {
                    interfaceC22847g2.mo91766b(this.f84380d);
                }
            } else if (id2 == C8207R.id.llkeyboard) {
                InterfaceC22847g interfaceC22847g3 = this.f84374a;
                if (interfaceC22847g3 != null) {
                    interfaceC22847g3.mo91764M();
                }
            } else if (id2 == C7662R.id.rl_bold) {
                InterfaceC22847g interfaceC22847g4 = this.f84374a;
                if (interfaceC22847g4 != null) {
                    interfaceC22847g4.mo91770u(C7662R.string.note_richtext_bold);
                }
            } else if (id2 == C7662R.id.rl_underline) {
                InterfaceC22847g interfaceC22847g5 = this.f84374a;
                if (interfaceC22847g5 != null) {
                    interfaceC22847g5.mo91770u(C7662R.string.note_richtext_underline);
                }
            } else if (id2 == C7662R.id.rl_italic) {
                InterfaceC22847g interfaceC22847g6 = this.f84374a;
                if (interfaceC22847g6 != null) {
                    interfaceC22847g6.mo91770u(C7662R.string.note_richtext_italic);
                }
            } else if (id2 == C7662R.id.rl_line_middleline) {
                InterfaceC22847g interfaceC22847g7 = this.f84374a;
                if (interfaceC22847g7 != null) {
                    interfaceC22847g7.mo91770u(C7662R.string.note_richtext_line_middleline);
                }
            } else if (id2 == C7662R.id.rl_highlighte) {
                InterfaceC22847g interfaceC22847g8 = this.f84374a;
                if (interfaceC22847g8 != null) {
                    interfaceC22847g8.mo91770u(C7662R.string.note_richtext_highlight);
                }
            } else if (id2 == C7662R.id.rl_checkbox) {
                InterfaceC22847g interfaceC22847g9 = this.f84374a;
                if (interfaceC22847g9 != null) {
                    interfaceC22847g9.mo91770u(C7662R.string.note_richtext_checkbox);
                }
            } else if (id2 == C7662R.id.rl_toleft) {
                InterfaceC22847g interfaceC22847g10 = this.f84374a;
                if (interfaceC22847g10 != null) {
                    interfaceC22847g10.mo91770u(C7662R.string.note_richtext_toleft);
                }
            } else if (id2 == C8207R.id.rl_middle) {
                InterfaceC22847g interfaceC22847g11 = this.f84374a;
                if (interfaceC22847g11 != null) {
                    interfaceC22847g11.mo91770u(C7662R.string.note_richtext_middle);
                }
            } else if (id2 == C7662R.id.rl_toright) {
                InterfaceC22847g interfaceC22847g12 = this.f84374a;
                if (interfaceC22847g12 != null) {
                    interfaceC22847g12.mo91770u(C7662R.string.note_richtext_toright);
                }
            } else if (id2 == C7662R.id.rl_line_toright) {
                InterfaceC22847g interfaceC22847g13 = this.f84374a;
                if (interfaceC22847g13 != null) {
                    interfaceC22847g13.mo91770u(C7662R.string.note_richtext_line_toright);
                }
            } else if (id2 == C7662R.id.rl_line_toleft) {
                InterfaceC22847g interfaceC22847g14 = this.f84374a;
                if (interfaceC22847g14 != null) {
                    interfaceC22847g14.mo91770u(C7662R.string.note_richtext_line_toleft);
                }
            } else if (id2 == C7662R.id.rl_no_order) {
                InterfaceC22847g interfaceC22847g15 = this.f84374a;
                if (interfaceC22847g15 != null) {
                    interfaceC22847g15.mo91770u(C7662R.string.note_richtext_no_order);
                }
            } else if (id2 == C7662R.id.rl_font1) {
                InterfaceC22847g interfaceC22847g16 = this.f84374a;
                if (interfaceC22847g16 != null) {
                    interfaceC22847g16.mo91770u(C7662R.string.note_richtext_font_a1);
                }
            } else if (id2 == C7662R.id.rl_font2) {
                InterfaceC22847g interfaceC22847g17 = this.f84374a;
                if (interfaceC22847g17 != null) {
                    interfaceC22847g17.mo91770u(C7662R.string.note_richtext_font_a2);
                }
            } else if (id2 == C7662R.id.rl_font3) {
                InterfaceC22847g interfaceC22847g18 = this.f84374a;
                if (interfaceC22847g18 != null) {
                    interfaceC22847g18.mo91770u(C7662R.string.note_richtext_font_a3);
                }
            } else if (id2 == C7662R.id.rl_font4) {
                InterfaceC22847g interfaceC22847g19 = this.f84374a;
                if (interfaceC22847g19 != null) {
                    interfaceC22847g19.mo91770u(C7662R.string.note_richtext_font_a4);
                }
            } else if (id2 == C7662R.id.rl_undo) {
                InterfaceC22847g interfaceC22847g20 = this.f84374a;
                if (interfaceC22847g20 != null) {
                    interfaceC22847g20.mo91770u(C7662R.string.note_richtext_undo);
                }
            } else if (id2 == C7662R.id.rl_redo) {
                InterfaceC22847g interfaceC22847g21 = this.f84374a;
                if (interfaceC22847g21 != null) {
                    interfaceC22847g21.mo91770u(C7662R.string.note_richtext_redo);
                }
            } else if (id2 == C8207R.id.rl6) {
                InterfaceC22847g interfaceC22847g22 = this.f84374a;
                if (interfaceC22847g22 != null) {
                    interfaceC22847g22.mo91770u(C7662R.string.note_richtext_black);
                }
            } else if (id2 == C8207R.id.rl1) {
                InterfaceC22847g interfaceC22847g23 = this.f84374a;
                if (interfaceC22847g23 != null) {
                    interfaceC22847g23.mo91770u(C7662R.string.note_richtext_red);
                }
            } else if (id2 == C8207R.id.rl2) {
                InterfaceC22847g interfaceC22847g24 = this.f84374a;
                if (interfaceC22847g24 != null) {
                    interfaceC22847g24.mo91770u(C7662R.string.note_richtext_yellow);
                }
            } else if (id2 == C8207R.id.rl3) {
                InterfaceC22847g interfaceC22847g25 = this.f84374a;
                if (interfaceC22847g25 != null) {
                    interfaceC22847g25.mo91770u(C7662R.string.note_richtext_green);
                }
            } else if (id2 == C8207R.id.rl4) {
                InterfaceC22847g interfaceC22847g26 = this.f84374a;
                if (interfaceC22847g26 != null) {
                    interfaceC22847g26.mo91770u(C7662R.string.note_richtext_purple);
                }
            } else if (id2 == C8207R.id.rl5 && (interfaceC22847g = this.f84374a) != null) {
                interfaceC22847g.mo91770u(C7662R.string.note_richtext_gray);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q */
    public final void m91750q(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C7662R.layout.fra_operation_font, (ViewGroup) null);
        this.f84382f = viewInflate;
        ((RelativeLayout) viewInflate.findViewById(C7662R.id.rl_bold)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_underline)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_italic)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_line_middleline)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_highlighte)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_checkbox)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_toleft)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C8207R.id.rl_middle)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_toright)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_line_toright)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_line_toleft)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_no_order)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_font1)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_font2)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_font3)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_font4)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_undo)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C7662R.id.rl_redo)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C8207R.id.rl6)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C8207R.id.rl1)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C8207R.id.rl2)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C8207R.id.rl3)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C8207R.id.rl4)).setOnClickListener(this);
        ((RelativeLayout) this.f84382f.findViewById(C8207R.id.rl5)).setOnClickListener(this);
        this.f84367Q = (ConstraintLayout) this.f84382f.findViewById(C7662R.id.ll_container);
        this.f84365P = (TextView) this.f84382f.findViewById(C7662R.id.tv_label_text_color);
        ImageView imageView = (ImageView) this.f84382f.findViewById(C7662R.id.bold);
        this.f84353D = imageView;
        imageView.setImageResource(C7662R.drawable.note_richtext_bold);
        ImageView imageView2 = (ImageView) this.f84382f.findViewById(C7662R.id.underline);
        this.f84354E = imageView2;
        imageView2.setImageResource(C7662R.drawable.note_richtext_underline);
        ImageView imageView3 = (ImageView) this.f84382f.findViewById(C7662R.id.italic);
        this.f84355F = imageView3;
        imageView3.setImageResource(C7662R.drawable.note_richtext_italic);
        ImageView imageView4 = (ImageView) this.f84382f.findViewById(C7662R.id.checkbox);
        this.f84364O = imageView4;
        imageView4.setImageResource(C7662R.drawable.note_checkbox_select);
        ImageView imageView5 = (ImageView) this.f84382f.findViewById(C7662R.id.line_middleline);
        this.f84356G = imageView5;
        imageView5.setImageResource(C7662R.drawable.note_richtext_line_middleline);
        ImageView imageView6 = (ImageView) this.f84382f.findViewById(C7662R.id.highlighte);
        this.f84357H = imageView6;
        imageView6.setImageResource(C7662R.drawable.note_richtext_highlighte);
        ImageView imageView7 = (ImageView) this.f84382f.findViewById(C7662R.id.toleft);
        this.f84358I = imageView7;
        imageView7.setImageResource(C7662R.drawable.note_richtext_toleft);
        ImageView imageView8 = (ImageView) this.f84382f.findViewById(C7662R.id.middle);
        this.f84359J = imageView8;
        imageView8.setImageResource(C7662R.drawable.note_richtext_middle);
        ImageView imageView9 = (ImageView) this.f84382f.findViewById(C7662R.id.toright);
        this.f84360K = imageView9;
        imageView9.setImageResource(C7662R.drawable.note_richtext_toright);
        ImageView imageView10 = (ImageView) this.f84382f.findViewById(C7662R.id.line_toright);
        this.f84361L = imageView10;
        imageView10.setImageResource(C7662R.drawable.note_richtext_line_toright);
        ImageView imageView11 = (ImageView) this.f84382f.findViewById(C7662R.id.line_toleft);
        this.f84362M = imageView11;
        imageView11.setImageResource(C7662R.drawable.note_richtext_line_toleft);
        this.f84363N = (ImageView) this.f84382f.findViewById(C7662R.id.no_order);
        ImageView imageView12 = (ImageView) this.f84382f.findViewById(C7662R.id.iv1);
        this.f84394r = imageView12;
        imageView12.setImageResource(C7662R.drawable.note_richtext_red);
        ImageView imageView13 = (ImageView) this.f84382f.findViewById(C7662R.id.iv2);
        this.f84395s = imageView13;
        imageView13.setImageResource(C7662R.drawable.note_richtext_yellow);
        ImageView imageView14 = (ImageView) this.f84382f.findViewById(C7662R.id.iv3);
        this.f84396t = imageView14;
        imageView14.setImageResource(C7662R.drawable.note_richtext_green);
        ImageView imageView15 = (ImageView) this.f84382f.findViewById(C7662R.id.iv4);
        this.f84397u = imageView15;
        imageView15.setImageResource(C7662R.drawable.note_richtext_purple);
        ImageView imageView16 = (ImageView) this.f84382f.findViewById(C7662R.id.iv5);
        this.f84398v = imageView16;
        imageView16.setImageResource(C7662R.drawable.note_richtext_gray);
        ImageView imageView17 = (ImageView) this.f84382f.findViewById(C7662R.id.iv6);
        this.f84399w = imageView17;
        imageView17.setImageResource(C7662R.drawable.note_richtext_black);
        ImageView imageView18 = (ImageView) this.f84382f.findViewById(C7662R.id.font1);
        this.f84400x = imageView18;
        imageView18.setImageResource(C7662R.drawable.note_richtext_font_a1);
        ImageView imageView19 = (ImageView) this.f84382f.findViewById(C7662R.id.font2);
        this.f84401y = imageView19;
        imageView19.setImageResource(C7662R.drawable.note_richtext_font_a2);
        ImageView imageView20 = (ImageView) this.f84382f.findViewById(C7662R.id.font3);
        this.f84402z = imageView20;
        imageView20.setImageResource(C7662R.drawable.note_richtext_font_a3);
        ImageView imageView21 = (ImageView) this.f84382f.findViewById(C7662R.id.font4);
        this.f84349A = imageView21;
        imageView21.setImageResource(C7662R.drawable.note_richtext_font_a4);
        ImageView imageView22 = (ImageView) this.f84382f.findViewById(C7662R.id.undo);
        this.f84351C = imageView22;
        imageView22.setImageResource(C7662R.drawable.note_richtext_undo);
        ImageView imageView23 = (ImageView) this.f84382f.findViewById(C7662R.id.redo);
        this.f84350B = imageView23;
        imageView23.setImageResource(C7662R.drawable.note_richtext_redo);
        this.f84392p.clear();
        this.f84392p.add(this.f84399w);
        this.f84392p.add(this.f84394r);
        this.f84392p.add(this.f84395s);
        this.f84392p.add(this.f84396t);
        this.f84392p.add(this.f84397u);
        this.f84392p.add(this.f84398v);
        this.f84393q.clear();
        this.f84393q.add(this.f84400x);
        this.f84393q.add(this.f84401y);
        this.f84393q.add(this.f84402z);
        this.f84393q.add(this.f84349A);
    }

    /* renamed from: r */
    public void m91751r(int gridViewHeight) throws Resources.NotFoundException {
        List<BottomTool> list;
        int i11;
        int iM23592a;
        if (!C26119y.m106919e0(getContext()) && (list = this.f84371U) != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int size = ((this.f84371U.size() - 1) / 8) + 1;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            int i12 = 0;
            if (gridViewHeight > 0) {
                int iM23592a2 = (int) C6514d.m23592a(getContext(), 77.0f);
                iM23592a = (int) C6514d.m23592a(getContext(), 7.0f);
                i11 = (gridViewHeight - ((iM23592a2 + (iM23592a * 2)) * 2)) / 6;
            } else {
                i11 = 0;
                iM23592a = 0;
            }
            while (i12 < size) {
                View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.fra_operation_sub, (ViewGroup) null);
                GridView gridView = (GridView) C6783l.m24761k(viewInflate, C25727R.id.gv_operation);
                if (i11 > 0) {
                    gridView.setVerticalSpacing((iM23592a * 2) + i11);
                    gridView.setPadding(gridView.getLeft(), (i11 * 2) + iM23592a, gridView.getRight(), (i11 * 3) + iM23592a);
                }
                Context context = getContext();
                List<BottomTool> list2 = this.f84371U;
                int i13 = i12 * 8;
                i12++;
                C22892h c22892h = new C22892h(context, 1, list2.subList(i13, Math.min(list2.size(), i12 * 8)));
                gridView.setAdapter((ListAdapter) c22892h);
                gridView.setOnItemClickListener(new C22843c(c22892h));
                arrayList.add(viewInflate);
            }
            GridPagerAdapter gridPagerAdapter = new GridPagerAdapter(arrayList);
            this.f84386j.setOffscreenPageLimit(10);
            this.f84386j.setAdapter(gridPagerAdapter);
            this.f84387k.setViewPager(this.f84386j);
            if (size == 1) {
                this.f84387k.setVisibility(4);
            }
        }
    }

    /* renamed from: s */
    public final void m91752s(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.fra_editor_operation, (ViewGroup) null);
        this.f84390n = viewInflate;
        this.f84386j = (ViewPager) viewInflate.findViewById(C8207R.id.viewPager);
        this.f84387k = (CirclePageIndicator) this.f84390n.findViewById(C8207R.id.vIndicator);
    }

    /* renamed from: u */
    public void m91754u(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_common_editor_panel, this);
        this.f84373W = (LinearLayout) findViewById(C8207R.id.ll_top);
        this.f84377b0 = findViewById(C8207R.id.line1);
        this.f84379c0 = findViewById(C8207R.id.voiceline);
        this.f84352C0 = findViewById(C8207R.id.vg_bottom);
        this.f84366P0 = findViewById(C8207R.id.line2);
        this.f84388l = (HorizontalScrollView) findViewById(C8207R.id.horizonScrollView);
        this.f84370T = (RelativeLayout) findViewById(C8207R.id.rlcontainer);
        this.f84375a0 = (LinearLayout) viewInflate.findViewById(C8207R.id.llkeyboard);
        ImageView imageView = (ImageView) viewInflate.findViewById(C7662R.id.iv_keyboard_hidden);
        this.f84383g = imageView;
        imageView.setImageResource(C7662R.drawable.note_open_keyboard);
        this.f84375a0.setOnClickListener(this);
        m91752s(context);
        m91750q(context);
        viewInflate.setOnClickListener(new ViewOnClickListenerC22842b());
    }

    /* renamed from: v */
    public final void m91755v(PanelTopItem item, PannelTopBntInfo topBntInfo) {
        InterfaceC22847g interfaceC22847g;
        InterfaceC22847g interfaceC22847g2;
        if (!TextUtils.isEmpty(topBntInfo.getName())) {
            if (TextUtils.equals(topBntInfo.getName(), f84344V0)) {
                m91744k();
                return;
            }
            if (TextUtils.equals(topBntInfo.getName(), f84345W0)) {
                m91742i();
                return;
            }
            if (TextUtils.equals(topBntInfo.getName(), f84346X0)) {
                m91743j();
                return;
            }
            if (TextUtils.equals(topBntInfo.getName(), f84347Y0)) {
                item.f84436a.setSelected(true);
                m91741h();
                return;
            } else {
                if (TextUtils.equals(topBntInfo.getName(), f84348Z0) && (interfaceC22847g2 = this.f84374a) != null) {
                    interfaceC22847g2.mo91763L(item.f84436a.isSelected());
                    return;
                }
                return;
            }
        }
        if (!TextUtils.isEmpty(topBntInfo.getMsgType()) && (interfaceC22847g = this.f84374a) != null) {
            interfaceC22847g.mo91769e(m91746m(topBntInfo.getMsgType()));
        }
    }

    /* renamed from: w */
    public final void m91756w(View view, int height) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).height = (int) (C6514d.m23592a(getContext(), height) + this.f84368R);
        }
    }

    /* renamed from: z */
    public void m91759z() {
        boolean z11;
        boolean z12;
        if (C7686c.m29146c(getContext()).m29150e() != null) {
            ((ViewGroup.MarginLayoutParams) this.f84367Q.getLayoutParams()).height = this.f84369S;
            float f11 = this.f84368R / 3;
            ((ViewGroup.MarginLayoutParams) this.f84365P.getLayoutParams()).topMargin = (int) (C6514d.m23592a(getContext(), 18.0f) + f11);
            if (C7686c.m29146c(getContext()).m29150e() != null) {
                EditingItemStatus editingItemStatusM29150e = C7686c.m29146c(getContext()).m29150e();
                int textcolor = editingItemStatusM29150e.getTextcolor();
                boolean z13 = false;
                if (textcolor < 0) {
                    textcolor = 0;
                }
                for (int i11 = 0; i11 < this.f84392p.size(); i11++) {
                    ImageView imageView = this.f84392p.get(i11);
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
                int fontsize = editingItemStatusM29150e.getFontsize();
                for (int i12 = 0; i12 < this.f84393q.size(); i12++) {
                    ImageView imageView2 = this.f84393q.get(i12);
                    if (i12 == fontsize) {
                        imageView2.setSelected(true);
                    } else {
                        imageView2.setSelected(false);
                    }
                    m91756w(imageView2, 51);
                }
                this.f84350B.setSelected(editingItemStatusM29150e.isHasRedo());
                m91756w(this.f84350B, 51);
                this.f84351C.setSelected(editingItemStatusM29150e.isHasUndo());
                m91756w(this.f84351C, 51);
                this.f84353D.setSelected(editingItemStatusM29150e.isBold());
                m91756w(this.f84353D, 40);
                this.f84354E.setSelected(editingItemStatusM29150e.isUnderline());
                m91756w(this.f84354E, 40);
                this.f84355F.setSelected(editingItemStatusM29150e.isItalic());
                m91756w(this.f84355F, 40);
                this.f84356G.setSelected(editingItemStatusM29150e.isStrikeThrough());
                m91756w(this.f84356G, 40);
                this.f84357H.setSelected(editingItemStatusM29150e.isHighlight());
                m91756w(this.f84357H, 40);
                m91756w(this.f84364O, 40);
                ImageView imageView3 = this.f84358I;
                if (editingItemStatusM29150e.getJustifyType() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                imageView3.setSelected(z11);
                m91756w(this.f84358I, 40);
                ImageView imageView4 = this.f84359J;
                if (editingItemStatusM29150e.getJustifyType() == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                imageView4.setSelected(z12);
                m91756w(this.f84359J, 40);
                ImageView imageView5 = this.f84360K;
                if (editingItemStatusM29150e.getJustifyType() == 2) {
                    z13 = true;
                }
                imageView5.setSelected(z13);
                m91756w(this.f84360K, 40);
                m91756w(this.f84362M, 40);
                m91756w(this.f84361L, 40);
                m91756w(this.f84363N, 40);
            }
        }
    }

    public CommonEditorBottomOptionsPanel(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f84391o = new Handler();
        this.f84392p = new ArrayList();
        this.f84393q = new ArrayList();
        this.f84368R = 0;
        this.f84369S = (int) C6514d.m23592a(C6759c.m24570a(), 220.0f);
        this.f84372V = new ArrayList();
        m91754u(context);
    }

    public CommonEditorBottomOptionsPanel(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f84391o = new Handler();
        this.f84392p = new ArrayList();
        this.f84393q = new ArrayList();
        this.f84368R = 0;
        this.f84369S = (int) C6514d.m23592a(C6759c.m24570a(), 220.0f);
        this.f84372V = new ArrayList();
        m91754u(context);
    }
}
