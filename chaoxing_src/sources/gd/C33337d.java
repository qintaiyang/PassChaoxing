package gd;

import com.osfans.trime.ime.enums.Keycode;
import java.util.ArrayList;
import java.util.List;
import p1067wz.C41252a;
import p1067wz.C41253b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gd.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33337d {

    /* renamed from: a */
    public List<String> f127868a;

    /* renamed from: b */
    public int f127869b;

    /* renamed from: c */
    public int f127870c;

    /* renamed from: d */
    public int f127871d;

    /* renamed from: e */
    public int f127872e;

    /* renamed from: f */
    public int f127873f;

    /* renamed from: g */
    public int f127874g;

    /* renamed from: n */
    public static C41252a m135135n(String str) {
        return new C41252a(str);
    }

    /* renamed from: b */
    public int m135136b() {
        return this.f127870c;
    }

    /* renamed from: c */
    public int m135137c() {
        return this.f127871d;
    }

    /* renamed from: d */
    public int m135138d() {
        return this.f127872e;
    }

    /* renamed from: e */
    public int m135139e() {
        return this.f127873f;
    }

    /* renamed from: f */
    public int m135140f() {
        return this.f127869b;
    }

    /* renamed from: g */
    public int m135141g() {
        return this.f127874g;
    }

    /* renamed from: h */
    public List<String> m135142h() {
        return this.f127868a;
    }

    /* renamed from: i */
    public void m135143i(int i11) {
        this.f127870c = i11;
    }

    /* renamed from: j */
    public void m135144j(int i11, int i12) {
        this.f127871d = i11;
        this.f127872e = i12;
    }

    /* renamed from: k */
    public void m135145k(int i11, int i12) {
        this.f127873f = i11;
        this.f127874g = i12;
    }

    /* renamed from: l */
    public void m135146l(int i11) {
        this.f127869b = i11;
    }

    /* renamed from: m */
    public void m135147m(List<String> list) {
        this.f127868a = list;
    }

    /* renamed from: a */
    public static C33337d m135134a(C41253b c41253b) {
        if (c41253b.m166893y() != null && Keycode.isEnglishLetterKey(c41253b.m166869c())) {
            C33337d c33337d = new C33337d();
            ArrayList arrayList = new ArrayList();
            String strM166891w = c41253b.m166891w();
            String strM166843D = c41253b.m166843D(false, 0);
            arrayList.add(strM166891w.toUpperCase());
            arrayList.add(strM166891w.toLowerCase());
            if ((c41253b.m166876g() & 1) > 0) {
                arrayList.add(0, strM166843D);
                c33337d.m135146l(0);
            } else if ((c41253b.m166876g() & 2) > 0) {
                arrayList.add(strM166843D);
                c33337d.m135146l(2);
            } else {
                arrayList.add(1, strM166843D);
                c33337d.m135146l(1);
            }
            c33337d.m135147m(arrayList);
            return c33337d;
        }
        return null;
    }
}
