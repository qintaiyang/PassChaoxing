package bd;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import cd.InterfaceC3182a;
import com.chaoxing.input.C7611R;
import com.chaoxing.input.C7636j;
import com.chaoxing.input.ime.candidate.CandidateDetailView;
import com.chaoxing.input.ime.candidate.CandidateView;
import com.chaoxing.input.ime.keyboard.KeyboardBaseView;
import com.chaoxing.input.ime.keyboard.KeyboardNumberView;
import com.chaoxing.input.ime.keyboard.KeyboardQwertView;
import com.chaoxing.input.ime.keyboard.KeyboardSymbolView;
import com.chaoxing.input.ime.keyboard.MenuView;
import com.osfans.trime.core.CandidateData;
import com.osfans.trime.core.Rime;
import p1067wz.C41254c;
import p1067wz.InterfaceC41255d;
import p543ed.C32805b;
import p574fd.C33041a;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bd.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2946d extends PopupWindow {

    /* renamed from: a */
    public Context f3009a;

    /* renamed from: b */
    public C32805b f3010b;

    /* renamed from: c */
    public MenuView f3011c;

    /* renamed from: d */
    public CandidateView f3012d;

    /* renamed from: e */
    public CandidateDetailView f3013e;

    /* renamed from: f */
    public KeyboardQwertView f3014f;

    /* renamed from: g */
    public KeyboardNumberView f3015g;

    /* renamed from: h */
    public KeyboardSymbolView f3016h;

    /* renamed from: i */
    public final C33041a f3017i;

    /* renamed from: j */
    public View f3018j;

    /* renamed from: k */
    public int f3019k;

    /* renamed from: a */
    public void m4200a() {
        if (this.f3017i.m134266h()) {
            m4216q(this.f3017i.m134263c());
        }
    }

    /* renamed from: b */
    public void m4201b(C41254c c41254c) {
        if (c41254c != null && c41254c == this.f3017i.m134263c() && this.f3017i.m134266h()) {
            m4216q(this.f3017i.m134263c());
        }
    }

    /* renamed from: c */
    public void m4202c() {
        this.f3014f.mo28689c();
        this.f3015g.mo28689c();
        this.f3016h.mo28689c();
    }

    /* renamed from: d */
    public C41254c m4203d() {
        return this.f3017i.m134263c();
    }

    /* renamed from: e */
    public KeyboardBaseView m4204e(int i11) {
        return i11 == 0 ? this.f3014f : i11 == 1 ? this.f3015g : this.f3016h;
    }

    /* renamed from: g */
    public final void m4206g(View view) {
        this.f3011c = (MenuView) view.findViewById(C7611R.id.menu);
        this.f3012d = (CandidateView) view.findViewById(C7611R.id.candidate);
        this.f3013e = (CandidateDetailView) view.findViewById(C7611R.id.candidate_detail);
        this.f3014f = (KeyboardQwertView) view.findViewById(C7611R.id.keyboard_quert);
        this.f3015g = (KeyboardNumberView) view.findViewById(C7611R.id.keyboard_number);
        this.f3016h = (KeyboardSymbolView) view.findViewById(C7611R.id.keyboard_symbol);
        int iM134261g = C33041a.m134261g(this.f3009a);
        this.f3011c.setLayoutParams(new RelativeLayout.LayoutParams(-1, iM134261g));
        this.f3012d.setLayoutParams(new RelativeLayout.LayoutParams(-1, iM134261g));
        this.f3010b = new C32805b(this.f3009a);
    }

    /* renamed from: h */
    public void m4207h(@NonNull Configuration configuration) {
        if (this.f3019k != configuration.orientation) {
            m4209j();
            this.f3019k = configuration.orientation;
        }
    }

    /* renamed from: i */
    public void m4208i() {
        this.f3014f.m28694g();
    }

    /* renamed from: k */
    public void m4210k(InterfaceC3182a interfaceC3182a) {
        this.f3012d.setCandidateCallback(interfaceC3182a);
        this.f3013e.setCandidateCallback(interfaceC3182a);
    }

    /* renamed from: l */
    public void m4211l(InterfaceC41255d interfaceC41255d) {
        this.f3014f.setOnKeyboardActionListener(interfaceC41255d);
        this.f3015g.setOnKeyboardActionListener(interfaceC41255d);
        this.f3016h.setOnKeyboardActionListener(interfaceC41255d);
    }

    /* renamed from: m */
    public void m4212m(MenuView.InterfaceC7626a interfaceC7626a) {
        this.f3011c.setOnMenuClickListener(interfaceC7626a);
    }

    /* renamed from: n */
    public void m4213n(View view) {
        this.f3018j = view;
        this.f3014f.setPopupParent(view);
        this.f3017i.m134262a();
        C41254c c41254cM134264d = this.f3017i.m134264d();
        if (c41254cM134264d == null) {
            return;
        }
        this.f3017i.m134267i(c41254cM134264d);
        m4216q(c41254cM134264d);
        if (isShowing()) {
            update(getWidth(), C33041a.m134260f());
        } else {
            setHeight(C33041a.m134260f());
            showAtLocation(view, 8388691, 0, 0);
        }
    }

    /* renamed from: o */
    public void m4214o() {
        this.f3013e.m28676n(this.f3012d.getCurrentCandidateData());
    }

    /* renamed from: p */
    public void m4215p(String str) {
        C41254c c41254cM134265e = this.f3017i.m134265e(str);
        if (c41254cM134265e != null) {
            this.f3017i.m134267i(c41254cM134265e);
            m4216q(c41254cM134265e);
        }
    }

    /* renamed from: q */
    public void m4216q(C41254c c41254c) {
        boolean z11;
        if (c41254c == null) {
            return;
        }
        c41254c.m166917W(this.f3009a.getResources().getConfiguration().orientation);
        int i11 = c41254c.f149871a;
        if (i11 == 0 || i11 == 1) {
            int iM139330e = C35137c.m139330e(this.f3009a);
            int iM134260f = C33041a.m134260f() - C33041a.m134261g(this.f3009a);
            z11 = c41254c.m166908N(iM139330e) || (iM134260f > 0 && c41254c.m166907M(iM134260f));
        } else {
            int measuredHeight = this.f3014f.getMeasuredHeight() + C33041a.m134261g(this.f3009a);
            z11 = c41254c.m166942u() != measuredHeight;
            if (z11) {
                c41254c.m166912R((measuredHeight - c41254c.m166939r()) - c41254c.m166936o());
                c41254c.m166920Z(measuredHeight);
            }
        }
        KeyboardBaseView keyboardBaseViewM4204e = m4204e(c41254c.f149871a);
        if (keyboardBaseViewM4204e.getKeyboard() == null || z11) {
            keyboardBaseViewM4204e.setKeyboard(c41254c);
        }
        m4204e(0).mo28691e(c41254c.f149871a == 0);
        m4204e(1).mo28691e(c41254c.f149871a == 1);
        m4204e(2).mo28691e(c41254c.f149871a == 2);
    }

    public C2946d(Context context) {
        super(context.getApplicationContext());
        this.f3019k = -1;
        this.f3009a = context.getApplicationContext();
        setBackgroundDrawable(null);
        setClippingEnabled(false);
        setInputMethodMode(2);
        if (Build.VERSION.SDK_INT >= 23) {
            setWindowLayoutType(1003);
        }
        View viewInflate = LayoutInflater.from(context).inflate(C7611R.layout.cinput_view_keyboard_panel, (ViewGroup) null);
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-2);
        setAnimationStyle(C7611R.style.cinput_style_keyboard);
        m4206g(viewInflate);
        this.f3017i = new C33041a(context);
    }

    /* renamed from: f */
    public void m4205f() {
        dismiss();
        this.f3018j = null;
    }

    /* renamed from: j */
    public final void m4209j() {
        C7636j.m28743l().m28766z();
        this.f3013e.m28674l();
        this.f3014f.mo28690d();
        this.f3015g.mo28690d();
        this.f3016h.mo28690d();
    }

    /* renamed from: r */
    public void m4217r() {
        Rime.RimeComposition composition = Rime.getComposition();
        if (composition != null) {
            String text = composition.getText();
            this.f3010b.m133384a(text);
            if (TextUtils.isEmpty(text)) {
                this.f3010b.dismiss();
            } else {
                int[] iArr = new int[2];
                this.f3012d.getLocationOnScreen(iArr);
                int iM134259b = (iArr[1] - C33041a.m134259b(this.f3009a)) - C35137c.m139331f(this.f3009a);
                if (this.f3018j != null && !this.f3010b.isShowing()) {
                    this.f3010b.showAtLocation(this.f3018j, 8388659, 0, iM134259b);
                }
            }
        }
        CandidateData candidatesWithoutSwitch = Rime.getCandidatesWithoutSwitch();
        this.f3012d.m28680e(candidatesWithoutSwitch);
        if (this.f3013e.getVisibility() == 0) {
            this.f3013e.m28676n(candidatesWithoutSwitch);
        }
    }
}
