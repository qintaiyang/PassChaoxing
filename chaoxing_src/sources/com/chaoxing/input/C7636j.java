package com.chaoxing.input;

import ad.C0128f;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import bd.C2946d;
import cd.InterfaceC3182a;
import com.chaoxing.input.ime.keyboard.MenuView;
import com.osfans.trime.core.Rime;
import com.osfans.trime.ime.enums.Keycode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p1067wz.C41252a;
import p1067wz.C41254c;
import p1067wz.InterfaceC41255d;
import p1152zc.C41920a;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.input.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7636j implements InterfaceC3182a, InterfaceC41255d, MenuView.InterfaceC7626a {

    /* renamed from: d */
    public static volatile C7636j f24693d = null;

    /* renamed from: e */
    public static final String f24694e = "^(\\{[^{}]+\\}).*$";

    /* renamed from: f */
    public static final String f24695f = "^((\\{Escape\\})?[^{}]+).*$";

    /* renamed from: g */
    public static final String f24696g = "[-_]";

    /* renamed from: a */
    public final C7617f f24697a = new C7617f();

    /* renamed from: b */
    public C2946d f24698b;

    /* renamed from: c */
    public boolean f24699c;

    /* renamed from: x */
    public final boolean m28764x(int i11, int i12) {
        this.f24699c = false;
        boolean zOnKey = Rime.onKey(C41252a.m166820j(i11, i12));
        m28763w();
        if (zOnKey) {
            this.f24699c = true;
            return true;
        }
        if (i11 != 66 && i11 != 4 && i11 != 111) {
            this.f24699c = true;
        }
        return false;
    }

    /* renamed from: l */
    public static C7636j m28743l() {
        if (f24693d == null) {
            synchronized (C7636j.class) {
                try {
                    if (f24693d == null) {
                        f24693d = new C7636j();
                    }
                } finally {
                }
            }
        }
        return f24693d;
    }

    /* renamed from: A */
    public void m28744A(View view) {
        C2946d c2946d = this.f24698b;
        if (c2946d != null) {
            c2946d.m4213n(view);
        }
    }

    @Override // p1067wz.InterfaceC41255d
    /* renamed from: e */
    public void mo28747e(C41252a c41252a) {
        if (c41252a == null) {
            return;
        }
        if (!TextUtils.isEmpty(c41252a.m166825e())) {
            m28756p(c41252a.m166825e());
            return;
        }
        C41254c c41254cM4203d = this.f24698b.m4203d();
        String strM166832m = c41252a.m166832m(c41254cM4203d != null && c41254cM4203d.m166902H());
        if (!TextUtils.isEmpty(strM166832m)) {
            if (Rime.isComposing() && "'".equals(strM166832m) && !m28750i()) {
                return;
            }
            onText(strM166832m);
            return;
        }
        if (!Rime.isEnAsciiMode() && Keycode.isEnglishUpperLetterKey(c41252a.m166823c())) {
            Rime.onKey(C41252a.m166820j(c41252a.m166823c(), 0));
            Rime.commitComposition();
            m28763w();
            return;
        }
        int iM166823c = c41252a.m166823c();
        if (iM166823c == 95) {
            if (Rime.isComposing()) {
                Rime.commitComposition();
                m28763w();
            }
            Rime.toggleOption(c41252a.m166833n());
            return;
        }
        if (iM166823c == 212) {
            if (Rime.isComposing()) {
                Rime.commitComposition();
                m28763w();
            }
            m28760t(c41252a);
            return;
        }
        if (c41252a.m166827g() == 0) {
            mo28746a(c41252a.m166823c(), c41254cM4203d != null ? c41254cM4203d.m166933l() : 0);
        } else {
            mo28746a(c41252a.m166823c(), c41252a.m166827g());
        }
    }

    @Override // cd.InterfaceC3182a
    /* renamed from: f */
    public void mo5466f() {
        this.f24698b.m4214o();
    }

    /* renamed from: g */
    public void m28748g(C41254c c41254c) {
        this.f24698b.m4201b(c41254c);
    }

    /* renamed from: h */
    public void m28749h(AppCompatActivity appCompatActivity, C7620i c7620i) {
        if (this.f24698b == null) {
            this.f24698b = new C2946d(appCompatActivity.getApplicationContext());
        }
        this.f24698b.m4210k(this);
        this.f24698b.m4211l(this);
        this.f24698b.m4212m(this);
        this.f24697a.m28650a(appCompatActivity, c7620i);
    }

    /* renamed from: m */
    public C7620i m28753m() {
        return this.f24697a.m28652c();
    }

    /* renamed from: n */
    public void m28754n() {
        C2946d c2946d = this.f24698b;
        if (c2946d != null) {
            c2946d.m4205f();
        }
        if (C0128f.m628i()) {
            m28751j();
        }
    }

    @Override // p1067wz.InterfaceC41255d
    public void onRelease(int i11) {
        if (this.f24699c) {
            Rime.onKey(C41252a.m166820j(i11, Rime.META_RELEASE_ON));
            m28763w();
        }
    }

    /* renamed from: r */
    public void m28758r(@NonNull Configuration configuration) {
        C2946d c2946d = this.f24698b;
        if (c2946d != null) {
            c2946d.m4207h(configuration);
        }
    }

    /* renamed from: s */
    public void m28759s(String str, boolean z11) {
        C2946d c2946d = this.f24698b;
        if (c2946d != null) {
            c2946d.m4208i();
        }
    }

    /* renamed from: t */
    public void m28760t(C41252a c41252a) {
        if (this.f24698b != null) {
            if (c41252a == null || TextUtils.isEmpty(c41252a.m166830k())) {
                this.f24698b.m4200a();
            } else {
                this.f24698b.m4215p(c41252a.m166830k());
            }
        }
    }

    /* renamed from: v */
    public final void m28762v() {
        this.f24697a.m28651b();
        C2946d c2946d = this.f24698b;
        if (c2946d != null) {
            c2946d.m4202c();
        }
        this.f24698b = null;
        f24693d = null;
    }

    /* renamed from: y */
    public void m28765y() {
        C2946d c2946d = this.f24698b;
        if (c2946d != null) {
            c2946d.m4217r();
        }
    }

    /* renamed from: B */
    public void m28745B(AppCompatActivity appCompatActivity) {
        m28751j();
        this.f24697a.m28654e(appCompatActivity);
        if (!this.f24697a.m28653d()) {
            m28762v();
        }
    }

    @Override // p1067wz.InterfaceC41255d
    /* renamed from: a */
    public void mo28746a(int i11, int i12) {
        if (m28764x(i11, i12)) {
            return;
        }
        this.f24699c = false;
        if ((i12 == 1 || i12 == 0) && i11 >= Keycode.A.ordinal()) {
            String symbolLabell = Keycode.getSymbolLabell(Keycode.valueOf(i11));
            if (symbolLabell.length() == 1) {
                m28756p(symbolLabell);
                return;
            }
        }
        if (Keycode.isEnglishLetterKey(i11)) {
            m28756p(Keycode.valueOf(i11).name());
            return;
        }
        if (Keycode.space.ordinal() == i11) {
            m28756p(" ");
            return;
        }
        String symbolLabell2 = Keycode.getSymbolLabell(Keycode.valueOf(i11));
        if (!TextUtils.isEmpty(symbolLabell2)) {
            m28756p(symbolLabell2);
        } else {
            int[] stdKeyEvent = Keycode.toStdKeyEvent(i11, i12);
            m28757q(stdKeyEvent[0], stdKeyEvent[1]);
        }
    }

    @Override // com.chaoxing.input.ime.keyboard.MenuView.InterfaceC7626a
    /* renamed from: b */
    public void mo28707b(View view) {
        m28752k();
    }

    @Override // cd.InterfaceC3182a
    /* renamed from: c */
    public void mo5464c(C41252a c41252a) {
        mo28747e(c41252a);
    }

    @Override // cd.InterfaceC3182a
    /* renamed from: d */
    public void mo5465d(Rime.RimeCandidate rimeCandidate, int i11) {
        if (!Rime.isComposing()) {
            if (i11 >= 0) {
                Rime.toggleOption(i11);
                m28765y();
                return;
            }
            return;
        }
        if (!C41920a.m169506a().m169507b().m169539c() && i11 <= 9) {
            if (i11 == 9) {
                m28764x(7, 0);
                return;
            } else {
                m28764x(i11 + 8, 0);
                return;
            }
        }
        if (Rime.selectCandidate(i11)) {
            m28763w();
        }
    }

    /* renamed from: i */
    public final boolean m28750i() {
        String text;
        Rime.RimeComposition composition = Rime.getComposition();
        if (composition == null || (text = composition.getText()) == null || !text.endsWith("'")) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public final void m28751j() {
        Rime.clearComposition();
        m28765y();
    }

    /* renamed from: k */
    public void m28752k() {
        C7620i c7620iM28753m = m28753m();
        if (c7620iM28753m != null) {
            c7620iM28753m.m28657d();
        }
    }

    /* renamed from: o */
    public boolean m28755o() {
        C7620i c7620iM28753m = m28753m();
        if (c7620iM28753m != null && c7620iM28753m.isActive()) {
            return true;
        }
        return false;
    }

    @Override // p1067wz.InterfaceC41255d
    public void onText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (!C35137c.m139333h(charSequence) && Rime.isComposing()) {
            Rime.commitComposition();
            m28763w();
        }
        while (true) {
            if (TextUtils.isEmpty(charSequence)) {
                break;
            }
            Matcher matcher = Pattern.compile(f24695f).matcher(charSequence);
            Matcher matcher2 = Pattern.compile(f24694e).matcher(charSequence);
            String str = "";
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                if (strGroup != null) {
                    str = strGroup;
                }
                Rime.onText(str);
                if (!m28763w() && !Rime.isComposing()) {
                    m28756p(str);
                }
                m28765y();
            } else if (matcher2.matches()) {
                String strGroup2 = matcher2.group(1);
                if (strGroup2 != null) {
                    str = strGroup2;
                }
                mo28747e(new C41252a(str));
            } else {
                String strSubstring = String.valueOf(charSequence).substring(0, 1);
                mo28747e(new C41252a(strSubstring));
                charSequence = String.valueOf(charSequence).substring(strSubstring.length());
            }
        }
        this.f24699c = false;
    }

    /* renamed from: p */
    public final void m28756p(String str) {
        C7620i c7620iM28753m = m28753m();
        if (c7620iM28753m != null) {
            c7620iM28753m.m28658e(str);
        }
    }

    /* renamed from: q */
    public final void m28757q(int i11, int i12) {
        C7620i c7620iM28753m = m28753m();
        if (c7620iM28753m != null) {
            c7620iM28753m.m28659f(i11, i12);
        }
    }

    /* renamed from: u */
    public void m28761u(View view, boolean z11) {
        C7620i c7620iM28753m = m28753m();
        if (c7620iM28753m != null) {
            if (z11) {
                c7620iM28753m.mo28647a(view);
                return;
            } else {
                c7620iM28753m.mo28648b();
                return;
            }
        }
        if (!z11) {
            m28754n();
        }
    }

    /* renamed from: w */
    public final boolean m28763w() {
        boolean commit = Rime.getCommit();
        if (commit) {
            m28756p(Rime.getCommitText());
        }
        m28765y();
        return commit;
    }

    /* renamed from: z */
    public void m28766z() {
        m28754n();
        m28752k();
    }

    @Override // p1067wz.InterfaceC41255d
    public void onPress(int i11) {
    }
}
