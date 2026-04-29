package e20;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import i20.InterfaceC33812e;
import i20.InterfaceC33813f;
import i20.InterfaceC33814g;
import i20.InterfaceC33815h;
import i20.InterfaceC33816i;
import i20.InterfaceC33818k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e20.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC32703g {
    /* renamed from: A */
    InterfaceC32703g mo121820A(boolean z11);

    /* renamed from: B */
    boolean mo121822B(int i11);

    /* renamed from: C */
    InterfaceC32703g mo121824C();

    /* renamed from: D */
    InterfaceC32703g mo121826D(@IdRes int i11);

    /* renamed from: E */
    InterfaceC32703g mo121828E();

    /* renamed from: F */
    InterfaceC32703g mo121830F(boolean z11);

    /* renamed from: G */
    InterfaceC32703g mo121832G(@NonNull InterfaceC32700d interfaceC32700d);

    /* renamed from: H */
    InterfaceC32703g mo121834H(int i11);

    /* renamed from: I */
    InterfaceC32703g mo121836I(int i11);

    /* renamed from: J */
    InterfaceC32703g mo121837J(@NonNull View view, int i11, int i12);

    /* renamed from: K */
    InterfaceC32703g mo121838K();

    /* renamed from: L */
    InterfaceC32703g mo121839L(@FloatRange(from = 1.0d, m969to = 10.0d) float f11);

    /* renamed from: M */
    boolean mo121840M();

    /* renamed from: N */
    InterfaceC32703g mo121841N(InterfaceC33812e interfaceC33812e);

    /* renamed from: O */
    InterfaceC32703g mo121842O();

    /* renamed from: P */
    InterfaceC32703g mo121843P(@NonNull Interpolator interpolator);

    /* renamed from: Q */
    InterfaceC32703g mo121844Q(boolean z11);

    /* renamed from: R */
    InterfaceC32703g mo121845R(@NonNull InterfaceC32700d interfaceC32700d, int i11, int i12);

    /* renamed from: S */
    boolean mo121846S();

    /* renamed from: T */
    InterfaceC32703g mo121847T(@NonNull View view);

    /* renamed from: U */
    InterfaceC32703g mo121848U(InterfaceC33815h interfaceC33815h);

    /* renamed from: V */
    InterfaceC32703g mo121849V();

    /* renamed from: W */
    InterfaceC32703g mo121850W(float f11);

    /* renamed from: X */
    InterfaceC32703g mo121851X(float f11);

    /* renamed from: Y */
    InterfaceC32703g mo121852Y(@IdRes int i11);

    /* renamed from: Z */
    InterfaceC32703g mo121853Z(int i11);

    /* renamed from: a */
    InterfaceC32703g mo121854a(boolean z11);

    /* renamed from: a0 */
    boolean mo121855a0();

    /* renamed from: b */
    InterfaceC32703g mo121856b(boolean z11);

    /* renamed from: b0 */
    InterfaceC32703g mo121857b0(boolean z11);

    /* renamed from: c */
    InterfaceC32703g mo121858c(InterfaceC33818k interfaceC33818k);

    /* renamed from: c0 */
    InterfaceC32703g mo121859c0(boolean z11);

    /* renamed from: d */
    boolean mo121860d();

    /* renamed from: d0 */
    InterfaceC32703g mo121861d0(boolean z11);

    /* renamed from: e */
    InterfaceC32703g mo121862e(boolean z11);

    /* renamed from: e0 */
    InterfaceC32703g mo121863e0(InterfaceC33813f interfaceC33813f);

    /* renamed from: f */
    InterfaceC32703g mo121864f(InterfaceC33816i interfaceC33816i);

    /* renamed from: f0 */
    InterfaceC32703g mo121865f0(boolean z11);

    /* renamed from: g */
    InterfaceC32703g mo121866g(InterfaceC33814g interfaceC33814g);

    /* renamed from: g0 */
    InterfaceC32703g mo121867g0(float f11);

    @NonNull
    ViewGroup getLayout();

    @Nullable
    InterfaceC32699c getRefreshFooter();

    @Nullable
    InterfaceC32700d getRefreshHeader();

    @NonNull
    RefreshState getState();

    /* renamed from: h */
    InterfaceC32703g mo121868h(@FloatRange(from = 0.0d, m969to = 1.0d) float f11);

    /* renamed from: h0 */
    InterfaceC32703g mo121869h0(int i11, boolean z11, Boolean bool);

    /* renamed from: i */
    boolean mo121870i(int i11);

    /* renamed from: i0 */
    InterfaceC32703g mo121871i0(boolean z11);

    boolean isLoading();

    /* renamed from: j */
    InterfaceC32703g mo121872j(boolean z11);

    /* renamed from: j0 */
    InterfaceC32703g mo121873j0(boolean z11);

    /* renamed from: k */
    InterfaceC32703g mo121874k(float f11);

    /* renamed from: k0 */
    InterfaceC32703g mo121875k0(int i11);

    /* renamed from: l */
    InterfaceC32703g mo121876l(@IdRes int i11);

    /* renamed from: l0 */
    InterfaceC32703g mo121877l0(@FloatRange(from = 1.0d, m969to = 10.0d) float f11);

    /* renamed from: m */
    InterfaceC32703g mo121878m(boolean z11);

    /* renamed from: m0 */
    boolean mo121879m0(int i11, int i12, float f11, boolean z11);

    /* renamed from: n */
    InterfaceC32703g mo121880n(int i11);

    /* renamed from: n0 */
    InterfaceC32703g mo121881n0(boolean z11);

    /* renamed from: o */
    InterfaceC32703g mo121882o();

    /* renamed from: o0 */
    InterfaceC32703g mo121883o0(int i11, boolean z11, boolean z12);

    /* renamed from: p */
    InterfaceC32703g mo121884p(boolean z11);

    /* renamed from: p0 */
    InterfaceC32703g mo121885p0(@NonNull InterfaceC32699c interfaceC32699c);

    /* renamed from: q */
    boolean mo121886q(int i11, int i12, float f11, boolean z11);

    /* renamed from: q0 */
    InterfaceC32703g mo121887q0(@FloatRange(from = 0.0d, m969to = 1.0d) float f11);

    /* renamed from: r */
    InterfaceC32703g mo121888r(@FloatRange(from = 0.0d, m969to = 1.0d) float f11);

    /* renamed from: r0 */
    InterfaceC32703g mo121889r0(int i11);

    /* renamed from: s */
    InterfaceC32703g mo121890s(boolean z11);

    /* renamed from: s0 */
    InterfaceC32703g mo121891s0(@IdRes int i11);

    InterfaceC32703g setPrimaryColors(@ColorInt int... iArr);

    /* renamed from: t */
    InterfaceC32703g mo121892t(@ColorRes int... iArr);

    /* renamed from: u */
    InterfaceC32703g mo121893u(int i11);

    /* renamed from: v */
    InterfaceC32703g mo121894v(boolean z11);

    /* renamed from: w */
    InterfaceC32703g mo121895w(boolean z11);

    /* renamed from: x */
    boolean mo121896x();

    /* renamed from: y */
    InterfaceC32703g mo121897y(boolean z11);

    /* renamed from: z */
    InterfaceC32703g mo121898z(@NonNull InterfaceC32699c interfaceC32699c, int i11, int i12);
}
