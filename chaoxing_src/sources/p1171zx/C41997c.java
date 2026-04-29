package p1171zx;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.widget.TextView;
import androidx.annotation.Nullable;
import p034ay.InterfaceC2824h;
import p558ey.C32913b;
import p558ey.C32914c;
import p558ey.C32915d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C41997c {

    /* renamed from: a */
    public final TextView f152624a;

    /* renamed from: b */
    public int f152625b;

    /* renamed from: c */
    public Integer f152626c;

    /* renamed from: d */
    public Integer f152627d;

    /* renamed from: e */
    public Integer f152628e;

    /* renamed from: f */
    public Integer f152629f;

    /* renamed from: g */
    public Integer f152630g;

    /* renamed from: h */
    public int[] f152631h;

    /* renamed from: i */
    public int f152632i;

    /* renamed from: j */
    public int f152633j;

    /* renamed from: k */
    public int f152634k;

    /* renamed from: c */
    public void m170173c() {
        this.f152633j = 0;
        this.f152634k = 0;
        if (!m170185o()) {
            this.f152624a.setTextColor(this.f152625b);
        }
        TextView textView = this.f152624a;
        textView.setText(textView.getText().toString());
    }

    /* renamed from: A */
    public C41997c m170169A(int i11) {
        this.f152633j = i11;
        return this;
    }

    /* renamed from: B */
    public C41997c m170170B(int i11) {
        this.f152634k = i11;
        return this;
    }

    /* renamed from: a */
    public ColorStateList m170171a() {
        int i11;
        Integer num = this.f152626c;
        if (num == null && this.f152627d == null && this.f152628e == null && this.f152629f == null && this.f152630g == null) {
            return ColorStateList.valueOf(this.f152625b);
        }
        int[][] iArr = new int[6][];
        int[] iArr2 = new int[6];
        if (num != null) {
            iArr[0] = new int[]{16842919};
            iArr2[0] = num.intValue();
            i11 = 1;
        } else {
            i11 = 0;
        }
        Integer num2 = this.f152627d;
        if (num2 != null) {
            iArr[i11] = new int[]{16842912};
            iArr2[i11] = num2.intValue();
            i11++;
        }
        Integer num3 = this.f152628e;
        if (num3 != null) {
            iArr[i11] = new int[]{-16842910};
            iArr2[i11] = num3.intValue();
            i11++;
        }
        Integer num4 = this.f152629f;
        if (num4 != null) {
            iArr[i11] = new int[]{R.attr.state_focused};
            iArr2[i11] = num4.intValue();
            i11++;
        }
        Integer num5 = this.f152630g;
        if (num5 != null) {
            iArr[i11] = new int[]{R.attr.state_selected};
            iArr2[i11] = num5.intValue();
            i11++;
        }
        iArr[i11] = new int[0];
        iArr2[i11] = this.f152625b;
        int i12 = i11 + 1;
        if (i12 != 6) {
            int[][] iArr3 = new int[i12][];
            int[] iArr4 = new int[i12];
            System.arraycopy(iArr, 0, iArr3, 0, i12);
            System.arraycopy(iArr2, 0, iArr4, 0, i12);
            iArr = iArr3;
            iArr2 = iArr4;
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* renamed from: b */
    public SpannableString m170172b(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(charSequence);
        C32913b c32913bM133855g = m170185o() ? new C32913b().m133853e(this.f152631h).m133854f(this.f152632i).m133855g(null) : null;
        C32915d c32915dM133857e = m170186p() ? new C32915d().m133856d(this.f152633j).m133857e(this.f152634k) : null;
        if (c32913bM133855g != null && c32915dM133857e != null) {
            spannableString.setSpan(new C32914c(c32915dM133857e, c32913bM133855g), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (c32913bM133855g != null) {
            spannableString.setSpan(c32913bM133855g, 0, spannableString.length(), 33);
            return spannableString;
        }
        if (c32915dM133857e != null) {
            spannableString.setSpan(c32915dM133857e, 0, spannableString.length(), 33);
        }
        return spannableString;
    }

    @Nullable
    /* renamed from: d */
    public Integer m170174d() {
        return this.f152627d;
    }

    /* renamed from: e */
    public int m170175e() {
        return this.f152625b;
    }

    @Nullable
    /* renamed from: f */
    public Integer m170176f() {
        return this.f152628e;
    }

    @Nullable
    /* renamed from: g */
    public Integer m170177g() {
        return this.f152629f;
    }

    @Nullable
    /* renamed from: h */
    public int[] m170178h() {
        return this.f152631h;
    }

    /* renamed from: i */
    public int m170179i() {
        return this.f152632i;
    }

    @Nullable
    /* renamed from: j */
    public Integer m170180j() {
        return this.f152626c;
    }

    @Nullable
    /* renamed from: k */
    public Integer m170181k() {
        return this.f152630g;
    }

    /* renamed from: l */
    public int m170182l() {
        return this.f152633j;
    }

    /* renamed from: m */
    public int m170183m() {
        return this.f152634k;
    }

    /* renamed from: n */
    public void m170184n() {
        this.f152624a.setTextColor(m170171a());
        if (m170185o() || m170186p()) {
            TextView textView = this.f152624a;
            textView.setText(m170172b(textView.getText()));
        }
    }

    /* renamed from: o */
    public boolean m170185o() {
        int[] iArr = this.f152631h;
        return iArr != null && iArr.length > 0;
    }

    /* renamed from: p */
    public boolean m170186p() {
        return this.f152633j != 0 && this.f152634k > 0;
    }

    /* renamed from: q */
    public C41997c m170187q(Integer num) {
        this.f152627d = num;
        return this;
    }

    /* renamed from: r */
    public C41997c m170188r(int i11) {
        this.f152625b = i11;
        return this;
    }

    /* renamed from: s */
    public C41997c m170189s(Integer num) {
        this.f152628e = num;
        return this;
    }

    /* renamed from: t */
    public C41997c m170190t(Integer num) {
        this.f152629f = num;
        return this;
    }

    /* renamed from: w */
    public C41997c m170193w(int[] iArr) {
        this.f152631h = iArr;
        return this;
    }

    /* renamed from: x */
    public C41997c m170194x(int i11) {
        this.f152632i = i11;
        return this;
    }

    /* renamed from: y */
    public C41997c m170195y(Integer num) {
        this.f152626c = num;
        return this;
    }

    /* renamed from: z */
    public C41997c m170196z(Integer num) {
        this.f152630g = num;
        return this;
    }

    public C41997c(TextView textView, TypedArray typedArray, InterfaceC2824h interfaceC2824h) {
        this.f152624a = textView;
        this.f152625b = typedArray.getColor(interfaceC2824h.mo3034g(), textView.getTextColors().getDefaultColor());
        if (typedArray.hasValue(interfaceC2824h.mo3030K())) {
            this.f152626c = Integer.valueOf(typedArray.getColor(interfaceC2824h.mo3030K(), this.f152625b));
        }
        if (interfaceC2824h.mo3032c0() > 0 && typedArray.hasValue(interfaceC2824h.mo3032c0())) {
            this.f152627d = Integer.valueOf(typedArray.getColor(interfaceC2824h.mo3032c0(), this.f152625b));
        }
        if (typedArray.hasValue(interfaceC2824h.mo3037v())) {
            this.f152628e = Integer.valueOf(typedArray.getColor(interfaceC2824h.mo3037v(), this.f152625b));
        }
        if (typedArray.hasValue(interfaceC2824h.mo3036q())) {
            this.f152629f = Integer.valueOf(typedArray.getColor(interfaceC2824h.mo3036q(), this.f152625b));
        }
        if (typedArray.hasValue(interfaceC2824h.mo3029E())) {
            this.f152630g = Integer.valueOf(typedArray.getColor(interfaceC2824h.mo3029E(), this.f152625b));
        }
        if (typedArray.hasValue(interfaceC2824h.mo3028B()) && typedArray.hasValue(interfaceC2824h.mo3031P())) {
            if (typedArray.hasValue(interfaceC2824h.mo3027A())) {
                this.f152631h = new int[]{typedArray.getColor(interfaceC2824h.mo3028B(), this.f152625b), typedArray.getColor(interfaceC2824h.mo3027A(), this.f152625b), typedArray.getColor(interfaceC2824h.mo3031P(), this.f152625b)};
            } else {
                this.f152631h = new int[]{typedArray.getColor(interfaceC2824h.mo3028B(), this.f152625b), typedArray.getColor(interfaceC2824h.mo3031P(), this.f152625b)};
            }
        }
        this.f152632i = typedArray.getColor(interfaceC2824h.mo3038x(), 0);
        if (typedArray.hasValue(interfaceC2824h.mo3033d())) {
            this.f152633j = typedArray.getColor(interfaceC2824h.mo3033d(), 0);
        }
        if (typedArray.hasValue(interfaceC2824h.mo3035i0())) {
            this.f152634k = typedArray.getDimensionPixelSize(interfaceC2824h.mo3035i0(), 0);
        }
    }

    /* renamed from: u */
    public C41997c m170191u(int i11, int i12) {
        return m170193w(new int[]{i11, i12});
    }

    /* renamed from: v */
    public C41997c m170192v(int i11, int i12, int i13) {
        return m170193w(new int[]{i11, i12, i13});
    }
}
