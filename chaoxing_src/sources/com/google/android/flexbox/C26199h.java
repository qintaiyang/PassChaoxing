package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.widget.CompoundButtonCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.android.flexbox.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26199h {

    /* renamed from: f */
    public static final int f100946f = 10;

    /* renamed from: g */
    public static final long f100947g = 4294967295L;

    /* renamed from: h */
    public static final /* synthetic */ boolean f100948h = false;

    /* renamed from: a */
    public final InterfaceC26195d f100949a;

    /* renamed from: b */
    public boolean[] f100950b;

    /* renamed from: c */
    @Nullable
    public int[] f100951c;

    /* renamed from: d */
    @Nullable
    public long[] f100952d;

    /* renamed from: e */
    @Nullable
    public long[] f100953e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.android.flexbox.h$b */
    public static class b {

        /* renamed from: a */
        public List<C26197f> f100954a;

        /* renamed from: b */
        public int f100955b;

        /* renamed from: a */
        public void m107589a() {
            this.f100954a = null;
            this.f100955b = 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.android.flexbox.h$c */
    public static class c implements Comparable<c> {

        /* renamed from: a */
        public int f100956a;

        /* renamed from: b */
        public int f100957b;

        public c() {
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull c another) {
            int i11 = this.f100957b;
            int i12 = another.f100957b;
            return i11 != i12 ? i11 - i12 : this.f100956a - another.f100956a;
        }

        @NonNull
        public String toString() {
            return "Order{order=" + this.f100957b + ", index=" + this.f100956a + '}';
        }
    }

    /* renamed from: N */
    public final boolean m107550N(int childIndex, int childCount, C26197f flexLine) {
        return childIndex == childCount - 1 && flexLine.m107532d() != 0;
    }

    @VisibleForTesting
    /* renamed from: S */
    public long m107555S(int widthMeasureSpec, int heightMeasureSpec) {
        return (widthMeasureSpec & 4294967295L) | (heightMeasureSpec << 32);
    }

    /* renamed from: X */
    public void m107560X() {
        m107561Y(0);
    }

    /* renamed from: c */
    public void m107565c(b result, int widthMeasureSpec, int heightMeasureSpec) throws NoSuchFieldException, SecurityException {
        m107564b(result, widthMeasureSpec, heightMeasureSpec, Integer.MAX_VALUE, 0, -1, null);
    }

    /* renamed from: d */
    public void m107566d(b result, int widthMeasureSpec, int heightMeasureSpec, int needsCalcAmount, int fromIndex, @Nullable List<C26197f> existingLines) throws NoSuchFieldException, SecurityException {
        m107564b(result, widthMeasureSpec, heightMeasureSpec, needsCalcAmount, fromIndex, -1, existingLines);
    }

    /* renamed from: e */
    public void m107567e(b result, int widthMeasureSpec, int heightMeasureSpec, int needsCalcAmount, int toIndex, List<C26197f> existingLines) throws NoSuchFieldException, SecurityException {
        m107564b(result, widthMeasureSpec, heightMeasureSpec, needsCalcAmount, 0, toIndex, existingLines);
    }

    /* renamed from: f */
    public void m107568f(b result, int widthMeasureSpec, int heightMeasureSpec) throws NoSuchFieldException, SecurityException {
        m107564b(result, heightMeasureSpec, widthMeasureSpec, Integer.MAX_VALUE, 0, -1, null);
    }

    /* renamed from: g */
    public void m107569g(b result, int widthMeasureSpec, int heightMeasureSpec, int needsCalcAmount, int fromIndex, @Nullable List<C26197f> existingLines) throws NoSuchFieldException, SecurityException {
        m107564b(result, heightMeasureSpec, widthMeasureSpec, needsCalcAmount, fromIndex, -1, existingLines);
    }

    /* renamed from: h */
    public void m107570h(b result, int widthMeasureSpec, int heightMeasureSpec, int needsCalcAmount, int toIndex, List<C26197f> existingLines) throws NoSuchFieldException, SecurityException {
        m107564b(result, heightMeasureSpec, widthMeasureSpec, needsCalcAmount, 0, toIndex, existingLines);
    }

    /* renamed from: k */
    public final List<C26197f> m107573k(List<C26197f> flexLines, int size, int totalCrossSize) {
        int i11 = (size - totalCrossSize) / 2;
        ArrayList arrayList = new ArrayList();
        C26197f c26197f = new C26197f();
        c26197f.f100931g = i11;
        int size2 = flexLines.size();
        for (int i12 = 0; i12 < size2; i12++) {
            if (i12 == 0) {
                arrayList.add(c26197f);
            }
            arrayList.add(flexLines.get(i12));
            if (i12 == flexLines.size() - 1) {
                arrayList.add(c26197f);
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public void m107578p(int widthMeasureSpec, int heightMeasureSpec) {
        m107579q(widthMeasureSpec, heightMeasureSpec, 0);
    }

    /* renamed from: y */
    public int m107587y(long longValue) {
        return (int) longValue;
    }

    /* renamed from: A */
    public final int m107537A(int widthMeasureSpec, FlexItem flexItem, int padding) {
        InterfaceC26195d interfaceC26195d = this.f100949a;
        int iMo107412h = interfaceC26195d.mo107412h(widthMeasureSpec, interfaceC26195d.getPaddingLeft() + this.f100949a.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + padding, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iMo107412h);
        return size > flexItem.getMaxWidth() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(iMo107412h)) : size < flexItem.getMinWidth() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(iMo107412h)) : iMo107412h;
    }

    /* renamed from: B */
    public final int m107538B(FlexItem flexItem, boolean isMainHorizontal) {
        return isMainHorizontal ? flexItem.getMarginBottom() : flexItem.getMarginRight();
    }

    /* renamed from: C */
    public final int m107539C(FlexItem flexItem, boolean isMainHorizontal) {
        return isMainHorizontal ? flexItem.getMarginRight() : flexItem.getMarginBottom();
    }

    /* renamed from: D */
    public final int m107540D(FlexItem flexItem, boolean isMainHorizontal) {
        return isMainHorizontal ? flexItem.getMarginTop() : flexItem.getMarginLeft();
    }

    /* renamed from: E */
    public final int m107541E(FlexItem flexItem, boolean isMainHorizontal) {
        return isMainHorizontal ? flexItem.getMarginLeft() : flexItem.getMarginTop();
    }

    /* renamed from: F */
    public final int m107542F(FlexItem flexItem, boolean isMainHorizontal) {
        return isMainHorizontal ? flexItem.getHeight() : flexItem.getWidth();
    }

    /* renamed from: G */
    public final int m107543G(FlexItem flexItem, boolean isMainHorizontal) {
        return isMainHorizontal ? flexItem.getWidth() : flexItem.getHeight();
    }

    /* renamed from: H */
    public final int m107544H(boolean isMainHorizontal) {
        return isMainHorizontal ? this.f100949a.getPaddingBottom() : this.f100949a.getPaddingEnd();
    }

    /* renamed from: I */
    public final int m107545I(boolean isMainHorizontal) {
        return isMainHorizontal ? this.f100949a.getPaddingEnd() : this.f100949a.getPaddingBottom();
    }

    /* renamed from: J */
    public final int m107546J(boolean isMainHorizontal) {
        return isMainHorizontal ? this.f100949a.getPaddingTop() : this.f100949a.getPaddingStart();
    }

    /* renamed from: K */
    public final int m107547K(boolean isMainHorizontal) {
        return isMainHorizontal ? this.f100949a.getPaddingStart() : this.f100949a.getPaddingTop();
    }

    /* renamed from: L */
    public final int m107548L(View view, boolean isMainHorizontal) {
        return isMainHorizontal ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    /* renamed from: M */
    public final int m107549M(View view, boolean isMainHorizontal) {
        return isMainHorizontal ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: O */
    public boolean m107551O(SparseIntArray orderCache) {
        int flexItemCount = this.f100949a.getFlexItemCount();
        if (orderCache.size() != flexItemCount) {
            return true;
        }
        for (int i11 = 0; i11 < flexItemCount; i11++) {
            View viewMo107406b = this.f100949a.mo107406b(i11);
            if (viewMo107406b != null && ((FlexItem) viewMo107406b.getLayoutParams()).getOrder() != orderCache.get(i11)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: P */
    public final boolean m107552P(View view, int mode, int maxSize, int currentLength, int childLength, FlexItem flexItem, int index, int indexInFlexLine, int flexLinesSize) {
        if (this.f100949a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.isWrapBefore()) {
            return true;
        }
        if (mode == 0) {
            return false;
        }
        int maxLine = this.f100949a.getMaxLine();
        if (maxLine != -1 && maxLine <= flexLinesSize + 1) {
            return false;
        }
        int iMo107411g = this.f100949a.mo107411g(view, index, indexInFlexLine);
        if (iMo107411g > 0) {
            childLength += iMo107411g;
        }
        return maxSize < currentLength + childLength;
    }

    /* renamed from: T */
    public final void m107556T(int widthMeasureSpec, int heightMeasureSpec, C26197f flexLine, int maxMainSize, int paddingAlongMainAxis, boolean calledRecursively) {
        float f11;
        int iMax;
        int minWidth;
        int i11 = flexLine.f100929e;
        float f12 = flexLine.f100935k;
        if (f12 <= 0.0f || maxMainSize > i11) {
            return;
        }
        float f13 = (i11 - maxMainSize) / f12;
        flexLine.f100929e = paddingAlongMainAxis + flexLine.f100930f;
        if (!calledRecursively) {
            flexLine.f100931g = Integer.MIN_VALUE;
        }
        int i12 = 0;
        boolean z11 = false;
        int i13 = 0;
        float f14 = 0.0f;
        while (i12 < flexLine.f100932h) {
            int i14 = flexLine.f100939o + i12;
            View viewMo107410f = this.f100949a.mo107410f(i14);
            if (viewMo107410f == null || viewMo107410f.getVisibility() == 8) {
                f11 = f13;
            } else {
                FlexItem flexItem = (FlexItem) viewMo107410f.getLayoutParams();
                int flexDirection = this.f100949a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewMo107410f.getMeasuredWidth();
                    long[] jArr = this.f100953e;
                    if (jArr != null) {
                        measuredWidth = m107587y(jArr[i14]);
                    }
                    int measuredHeight = viewMo107410f.getMeasuredHeight();
                    long[] jArr2 = this.f100953e;
                    f11 = f13;
                    if (jArr2 != null) {
                        measuredHeight = m107586x(jArr2[i14]);
                    }
                    if (!this.f100950b[i14] && flexItem.getFlexShrink() > 0.0f) {
                        float flexShrink = measuredWidth - (f11 * flexItem.getFlexShrink());
                        if (i12 == flexLine.f100932h - 1) {
                            flexShrink += f14;
                            f14 = 0.0f;
                        }
                        int iRound = Math.round(flexShrink);
                        if (iRound < flexItem.getMinWidth()) {
                            minWidth = flexItem.getMinWidth();
                            this.f100950b[i14] = true;
                            flexLine.f100935k -= flexItem.getFlexShrink();
                            z11 = true;
                        } else {
                            f14 += flexShrink - iRound;
                            double d11 = f14;
                            if (d11 > 1.0d) {
                                minWidth = iRound + 1;
                                f14 -= 1.0f;
                            } else if (d11 < -1.0d) {
                                minWidth = iRound - 1;
                                f14 += 1.0f;
                            } else {
                                minWidth = iRound;
                            }
                        }
                        int iM107588z = m107588z(heightMeasureSpec, flexItem, flexLine.f100937m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(minWidth, 1073741824);
                        viewMo107410f.measure(iMakeMeasureSpec, iM107588z);
                        int measuredWidth2 = viewMo107410f.getMeasuredWidth();
                        int measuredHeight2 = viewMo107410f.getMeasuredHeight();
                        m107562Z(i14, iMakeMeasureSpec, iM107588z, viewMo107410f);
                        this.f100949a.mo107415k(i14, viewMo107410f);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i13, measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom() + this.f100949a.mo107408d(viewMo107410f));
                    flexLine.f100929e += measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo107410f.getMeasuredHeight();
                    long[] jArr3 = this.f100953e;
                    if (jArr3 != null) {
                        measuredHeight3 = m107586x(jArr3[i14]);
                    }
                    int measuredWidth3 = viewMo107410f.getMeasuredWidth();
                    long[] jArr4 = this.f100953e;
                    if (jArr4 != null) {
                        measuredWidth3 = m107587y(jArr4[i14]);
                    }
                    if (!this.f100950b[i14] && flexItem.getFlexShrink() > 0.0f) {
                        float flexShrink2 = measuredHeight3 - (flexItem.getFlexShrink() * f13);
                        if (i12 == flexLine.f100932h - 1) {
                            flexShrink2 += f14;
                            f14 = 0.0f;
                        }
                        int iRound2 = Math.round(flexShrink2);
                        if (iRound2 < flexItem.getMinHeight()) {
                            iRound2 = flexItem.getMinHeight();
                            this.f100950b[i14] = true;
                            flexLine.f100935k -= flexItem.getFlexShrink();
                            z11 = true;
                        } else {
                            f14 += flexShrink2 - iRound2;
                            double d12 = f14;
                            if (d12 > 1.0d) {
                                iRound2++;
                                f14 -= 1.0f;
                            } else if (d12 < -1.0d) {
                                iRound2--;
                                f14 += 1.0f;
                            }
                        }
                        int iM107537A = m107537A(widthMeasureSpec, flexItem, flexLine.f100937m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo107410f.measure(iM107537A, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMo107410f.getMeasuredWidth();
                        int measuredHeight4 = viewMo107410f.getMeasuredHeight();
                        m107562Z(i14, iM107537A, iMakeMeasureSpec2, viewMo107410f);
                        this.f100949a.mo107415k(i14, viewMo107410f);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i13, measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight() + this.f100949a.mo107408d(viewMo107410f));
                    flexLine.f100929e += measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom();
                    f11 = f13;
                }
                flexLine.f100931g = Math.max(flexLine.f100931g, iMax);
                i13 = iMax;
            }
            i12++;
            f13 = f11;
        }
        if (!z11 || i11 == flexLine.f100929e) {
            return;
        }
        m107556T(widthMeasureSpec, heightMeasureSpec, flexLine, maxMainSize, paddingAlongMainAxis, true);
    }

    /* renamed from: Y */
    public void m107561Y(int fromIndex) {
        View viewMo107410f;
        if (fromIndex >= this.f100949a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f100949a.getFlexDirection();
        if (this.f100949a.getAlignItems() != 4) {
            for (C26197f c26197f : this.f100949a.getFlexLinesInternal()) {
                for (Integer num : c26197f.f100938n) {
                    View viewMo107410f2 = this.f100949a.mo107410f(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m107559W(viewMo107410f2, c26197f.f100931g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        m107558V(viewMo107410f2, c26197f.f100931g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f100951c;
        List<C26197f> flexLinesInternal = this.f100949a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i11 = iArr != null ? iArr[fromIndex] : 0; i11 < size; i11++) {
            C26197f c26197f2 = flexLinesInternal.get(i11);
            int i12 = c26197f2.f100932h;
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = c26197f2.f100939o + i13;
                if (i13 < this.f100949a.getFlexItemCount() && (viewMo107410f = this.f100949a.mo107410f(i14)) != null && viewMo107410f.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewMo107410f.getLayoutParams();
                    if (flexItem.getAlignSelf() == -1 || flexItem.getAlignSelf() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m107559W(viewMo107410f, c26197f2.f100931g, i14);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            m107558V(viewMo107410f, c26197f2.f100931g, i14);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: Z */
    public final void m107562Z(int index, int widthMeasureSpec, int heightMeasureSpec, View view) {
        long[] jArr = this.f100952d;
        if (jArr != null) {
            jArr[index] = m107555S(widthMeasureSpec, heightMeasureSpec);
        }
        long[] jArr2 = this.f100953e;
        if (jArr2 != null) {
            jArr2[index] = m107555S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* renamed from: a */
    public final void m107563a(List<C26197f> flexLines, C26197f flexLine, int viewIndex, int usedCrossSizeSoFar) {
        flexLine.f100937m = usedCrossSizeSoFar;
        this.f100949a.mo107414j(flexLine);
        flexLine.f100940p = viewIndex;
        flexLines.add(flexLine);
    }

    /* renamed from: b */
    public void m107564b(b result, int mainMeasureSpec, int crossMeasureSpec, int needsCalcAmount, int fromIndex, int toIndex, @Nullable List<C26197f> existingLines) throws NoSuchFieldException, SecurityException {
        int i11;
        b bVar;
        int i12;
        int i13;
        int i14;
        int i15;
        int iMo107412h;
        int i16;
        int i17;
        int i18;
        C26197f c26197f;
        int i19;
        int i21;
        boolean z11;
        int i22;
        boolean z12;
        int i23;
        int i24 = mainMeasureSpec;
        boolean zMo107417m = this.f100949a.mo107417m();
        int mode = View.MeasureSpec.getMode(i24);
        int size = View.MeasureSpec.getSize(i24);
        List<C26197f> arrayList = existingLines == null ? new ArrayList() : existingLines;
        result.f100954a = arrayList;
        boolean z13 = toIndex == -1;
        int iM107547K = m107547K(zMo107417m);
        int iM107545I = m107545I(zMo107417m);
        int iM107546J = m107546J(zMo107417m);
        int iM107544H = m107544H(zMo107417m);
        C26197f c26197f2 = new C26197f();
        int i25 = fromIndex;
        c26197f2.f100939o = i25;
        int i26 = iM107547K + iM107545I;
        c26197f2.f100929e = i26;
        int flexItemCount = this.f100949a.getFlexItemCount();
        boolean z14 = z13;
        C26197f c26197f3 = c26197f2;
        int i27 = 0;
        int iCombineMeasuredStates = 0;
        int i28 = 0;
        int i29 = Integer.MIN_VALUE;
        while (true) {
            if (i25 >= flexItemCount) {
                i11 = iCombineMeasuredStates;
                bVar = result;
                break;
            }
            View viewMo107410f = this.f100949a.mo107410f(i25);
            if (viewMo107410f == null) {
                if (m107550N(i25, flexItemCount, c26197f3)) {
                    m107563a(arrayList, c26197f3, i25, i27);
                }
                i12 = i26;
            } else {
                i12 = i26;
                if (viewMo107410f.getVisibility() == 8) {
                    c26197f3.f100933i++;
                    c26197f3.f100932h++;
                    if (m107550N(i25, flexItemCount, c26197f3)) {
                        m107563a(arrayList, c26197f3, i25, i27);
                    }
                } else {
                    if (viewMo107410f instanceof CompoundButton) {
                        m107584v((CompoundButton) viewMo107410f);
                    }
                    FlexItem flexItem = (FlexItem) viewMo107410f.getLayoutParams();
                    int i31 = flexItemCount;
                    if (flexItem.getAlignSelf() == 4) {
                        c26197f3.f100938n.add(Integer.valueOf(i25));
                    }
                    int iM107543G = m107543G(flexItem, zMo107417m);
                    if (flexItem.getFlexBasisPercent() != -1.0f && mode == 1073741824) {
                        iM107543G = Math.round(size * flexItem.getFlexBasisPercent());
                    }
                    if (zMo107417m) {
                        i13 = mode;
                        iMo107412h = this.f100949a.mo107412h(i24, i12 + m107541E(flexItem, true) + m107539C(flexItem, true), iM107543G);
                        i14 = size;
                        i15 = i27;
                        int iMo107407c = this.f100949a.mo107407c(crossMeasureSpec, iM107546J + iM107544H + m107540D(flexItem, true) + m107538B(flexItem, true) + i27, m107542F(flexItem, true));
                        viewMo107410f.measure(iMo107412h, iMo107407c);
                        m107562Z(i25, iMo107412h, iMo107407c, viewMo107410f);
                    } else {
                        i13 = mode;
                        i14 = size;
                        i15 = i27;
                        int iMo107412h2 = this.f100949a.mo107412h(crossMeasureSpec, iM107546J + iM107544H + m107540D(flexItem, false) + m107538B(flexItem, false) + i15, m107542F(flexItem, false));
                        int iMo107407c2 = this.f100949a.mo107407c(i24, i12 + m107541E(flexItem, false) + m107539C(flexItem, false), iM107543G);
                        viewMo107410f.measure(iMo107412h2, iMo107407c2);
                        m107562Z(i25, iMo107412h2, iMo107407c2, viewMo107410f);
                        iMo107412h = iMo107407c2;
                    }
                    this.f100949a.mo107415k(i25, viewMo107410f);
                    m107571i(viewMo107410f, i25);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewMo107410f.getMeasuredState());
                    i16 = i25;
                    int i32 = iMo107412h;
                    C26197f c26197f4 = c26197f3;
                    int i33 = i28;
                    i17 = i12;
                    i18 = i15;
                    boolean z15 = zMo107417m;
                    size = i14;
                    if (m107552P(viewMo107410f, i13, size, c26197f3.f100929e, m107549M(viewMo107410f, zMo107417m) + m107541E(flexItem, zMo107417m) + m107539C(flexItem, zMo107417m), flexItem, i16, i33, arrayList.size())) {
                        if (c26197f4.m107532d() > 0) {
                            m107563a(arrayList, c26197f4, i16 > 0 ? i16 - 1 : 0, i18);
                            i23 = i18 + c26197f4.f100931g;
                        } else {
                            i23 = i18;
                        }
                        if (z15) {
                            if (flexItem.getHeight() == -1) {
                                InterfaceC26195d interfaceC26195d = this.f100949a;
                                viewMo107410f.measure(i32, interfaceC26195d.mo107407c(crossMeasureSpec, interfaceC26195d.getPaddingTop() + this.f100949a.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i23, flexItem.getHeight()));
                                m107571i(viewMo107410f, i16);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            InterfaceC26195d interfaceC26195d2 = this.f100949a;
                            viewMo107410f.measure(interfaceC26195d2.mo107412h(crossMeasureSpec, interfaceC26195d2.getPaddingLeft() + this.f100949a.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i23, flexItem.getWidth()), i32);
                            m107571i(viewMo107410f, i16);
                        }
                        C26197f c26197f5 = new C26197f();
                        c26197f5.f100932h = 1;
                        c26197f5.f100929e = i17;
                        c26197f5.f100939o = i16;
                        i18 = i23;
                        i19 = 0;
                        c26197f = c26197f5;
                        i21 = Integer.MIN_VALUE;
                    } else {
                        c26197f = c26197f4;
                        c26197f.f100932h++;
                        i19 = i33 + 1;
                        i21 = i29;
                    }
                    c26197f.f100941q |= flexItem.getFlexGrow() != 0.0f;
                    c26197f.f100942r |= flexItem.getFlexShrink() != 0.0f;
                    int[] iArr = this.f100951c;
                    if (iArr != null) {
                        iArr[i16] = arrayList.size();
                    }
                    z11 = z15;
                    c26197f.f100929e += m107549M(viewMo107410f, z11) + m107541E(flexItem, z11) + m107539C(flexItem, z11);
                    c26197f.f100934j += flexItem.getFlexGrow();
                    c26197f.f100935k += flexItem.getFlexShrink();
                    this.f100949a.mo107405a(viewMo107410f, i16, i19, c26197f);
                    int iMax = Math.max(i21, m107548L(viewMo107410f, z11) + m107540D(flexItem, z11) + m107538B(flexItem, z11) + this.f100949a.mo107408d(viewMo107410f));
                    c26197f.f100931g = Math.max(c26197f.f100931g, iMax);
                    if (z11) {
                        if (this.f100949a.getFlexWrap() != 2) {
                            c26197f.f100936l = Math.max(c26197f.f100936l, viewMo107410f.getBaseline() + flexItem.getMarginTop());
                        } else {
                            c26197f.f100936l = Math.max(c26197f.f100936l, (viewMo107410f.getMeasuredHeight() - viewMo107410f.getBaseline()) + flexItem.getMarginBottom());
                        }
                    }
                    i22 = i31;
                    if (m107550N(i16, i22, c26197f)) {
                        m107563a(arrayList, c26197f, i16, i18);
                        i18 += c26197f.f100931g;
                    }
                    if (toIndex != -1 && arrayList.size() > 0) {
                        if (arrayList.get(arrayList.size() - 1).f100940p >= toIndex && i16 >= toIndex && !z14) {
                            i18 = -c26197f.m107529a();
                            z12 = true;
                        }
                        if (i18 <= needsCalcAmount && z12) {
                            bVar = result;
                            i11 = iCombineMeasuredStates;
                            break;
                        }
                        i29 = iMax;
                        z14 = z12;
                        i28 = i19;
                        int i34 = i16 + 1;
                        zMo107417m = z11;
                        c26197f3 = c26197f;
                        i26 = i17;
                        i27 = i18;
                        i24 = mainMeasureSpec;
                        flexItemCount = i22;
                        i25 = i34;
                        mode = i13;
                    }
                    z12 = z14;
                    if (i18 <= needsCalcAmount) {
                    }
                    i29 = iMax;
                    z14 = z12;
                    i28 = i19;
                    int i342 = i16 + 1;
                    zMo107417m = z11;
                    c26197f3 = c26197f;
                    i26 = i17;
                    i27 = i18;
                    i24 = mainMeasureSpec;
                    flexItemCount = i22;
                    i25 = i342;
                    mode = i13;
                }
            }
            i16 = i25;
            i13 = mode;
            i22 = flexItemCount;
            i18 = i27;
            z11 = zMo107417m;
            i17 = i12;
            c26197f = c26197f3;
            int i3422 = i16 + 1;
            zMo107417m = z11;
            c26197f3 = c26197f;
            i26 = i17;
            i27 = i18;
            i24 = mainMeasureSpec;
            flexItemCount = i22;
            i25 = i3422;
            mode = i13;
        }
        bVar.f100955b = i11;
    }

    /* renamed from: j */
    public void m107572j(List<C26197f> flexLines, int fromFlexItem) {
        int i11 = this.f100951c[fromFlexItem];
        if (i11 == -1) {
            i11 = 0;
        }
        if (flexLines.size() > i11) {
            flexLines.subList(i11, flexLines.size()).clear();
        }
        int[] iArr = this.f100951c;
        int length = iArr.length - 1;
        if (fromFlexItem > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, fromFlexItem, length, -1);
        }
        long[] jArr = this.f100952d;
        int length2 = jArr.length - 1;
        if (fromFlexItem > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, fromFlexItem, length2, 0L);
        }
    }

    @NonNull
    /* renamed from: l */
    public final List<c> m107574l(int childCount) {
        ArrayList arrayList = new ArrayList(childCount);
        for (int i11 = 0; i11 < childCount; i11++) {
            FlexItem flexItem = (FlexItem) this.f100949a.mo107406b(i11).getLayoutParams();
            c cVar = new c();
            cVar.f100957b = flexItem.getOrder();
            cVar.f100956a = i11;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    /* renamed from: m */
    public int[] m107575m(SparseIntArray orderCache) {
        int flexItemCount = this.f100949a.getFlexItemCount();
        return m107557U(flexItemCount, m107574l(flexItemCount), orderCache);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public int[] m107576n(View viewBeforeAdded, int indexForViewBeforeAdded, ViewGroup.LayoutParams paramsForViewBeforeAdded, SparseIntArray orderCache) {
        int flexItemCount = this.f100949a.getFlexItemCount();
        List<c> listM107574l = m107574l(flexItemCount);
        c cVar = new c();
        if (viewBeforeAdded == null || !(paramsForViewBeforeAdded instanceof FlexItem)) {
            cVar.f100957b = 1;
        } else {
            cVar.f100957b = ((FlexItem) paramsForViewBeforeAdded).getOrder();
        }
        if (indexForViewBeforeAdded == -1 || indexForViewBeforeAdded == flexItemCount || indexForViewBeforeAdded >= this.f100949a.getFlexItemCount()) {
            cVar.f100956a = flexItemCount;
        } else {
            cVar.f100956a = indexForViewBeforeAdded;
            while (indexForViewBeforeAdded < flexItemCount) {
                listM107574l.get(indexForViewBeforeAdded).f100956a++;
                indexForViewBeforeAdded++;
            }
        }
        listM107574l.add(cVar);
        return m107557U(flexItemCount + 1, listM107574l, orderCache);
    }

    /* renamed from: o */
    public void m107577o(int widthMeasureSpec, int heightMeasureSpec, int paddingAlongCrossAxis) {
        int mode;
        int size;
        int flexDirection = this.f100949a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
            int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(widthMeasureSpec);
            size = View.MeasureSpec.getSize(widthMeasureSpec);
        }
        List<C26197f> flexLinesInternal = this.f100949a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f100949a.getSumOfCrossSize() + paddingAlongCrossAxis;
            int i11 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f100931g = size - paddingAlongCrossAxis;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f100949a.getAlignContent();
                if (alignContent == 1) {
                    int i12 = size - sumOfCrossSize;
                    C26197f c26197f = new C26197f();
                    c26197f.f100931g = i12;
                    flexLinesInternal.add(0, c26197f);
                    return;
                }
                if (alignContent == 2) {
                    this.f100949a.setFlexLines(m107573k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i11 < size4) {
                        arrayList.add(flexLinesInternal.get(i11));
                        if (i11 != flexLinesInternal.size() - 1) {
                            C26197f c26197f2 = new C26197f();
                            if (i11 == flexLinesInternal.size() - 2) {
                                c26197f2.f100931g = Math.round(f11 + size3);
                                f11 = 0.0f;
                            } else {
                                c26197f2.f100931g = Math.round(size3);
                            }
                            int i13 = c26197f2.f100931g;
                            f11 += size3 - i13;
                            if (f11 > 1.0f) {
                                c26197f2.f100931g = i13 + 1;
                                f11 -= 1.0f;
                            } else if (f11 < -1.0f) {
                                c26197f2.f100931g = i13 - 1;
                                f11 += 1.0f;
                            }
                            arrayList.add(c26197f2);
                        }
                        i11++;
                    }
                    this.f100949a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f100949a.setFlexLines(m107573k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    C26197f c26197f3 = new C26197f();
                    c26197f3.f100931g = size5;
                    for (C26197f c26197f4 : flexLinesInternal) {
                        arrayList2.add(c26197f3);
                        arrayList2.add(c26197f4);
                        arrayList2.add(c26197f3);
                    }
                    this.f100949a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f12 = 0.0f;
                    while (i11 < size7) {
                        C26197f c26197f5 = flexLinesInternal.get(i11);
                        float f13 = c26197f5.f100931g + size6;
                        if (i11 == flexLinesInternal.size() - 1) {
                            f13 += f12;
                            f12 = 0.0f;
                        }
                        int iRound = Math.round(f13);
                        f12 += f13 - iRound;
                        if (f12 > 1.0f) {
                            iRound++;
                            f12 -= 1.0f;
                        } else if (f12 < -1.0f) {
                            iRound--;
                            f12 += 1.0f;
                        }
                        c26197f5.f100931g = iRound;
                        i11++;
                    }
                }
            }
        }
    }

    /* renamed from: q */
    public void m107579q(int widthMeasureSpec, int heightMeasureSpec, int fromIndex) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i11;
        int i12;
        m107580r(this.f100949a.getFlexItemCount());
        if (fromIndex >= this.f100949a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f100949a.getFlexDirection();
        int flexDirection2 = this.f100949a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(widthMeasureSpec);
            size = View.MeasureSpec.getSize(widthMeasureSpec);
            int largestMainSize = this.f100949a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f100949a.getPaddingLeft();
            paddingRight = this.f100949a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
            size = View.MeasureSpec.getSize(heightMeasureSpec);
            if (mode2 != 1073741824) {
                size = this.f100949a.getLargestMainSize();
            }
            paddingLeft = this.f100949a.getPaddingTop();
            paddingRight = this.f100949a.getPaddingBottom();
        }
        int i13 = paddingLeft + paddingRight;
        int i14 = size;
        int[] iArr = this.f100951c;
        int i15 = iArr != null ? iArr[fromIndex] : 0;
        List<C26197f> flexLinesInternal = this.f100949a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i15 < size2) {
            C26197f c26197f = flexLinesInternal.get(i15);
            int i16 = c26197f.f100929e;
            if (i16 >= i14 || !c26197f.f100941q) {
                i11 = widthMeasureSpec;
                i12 = heightMeasureSpec;
                if (i16 > i14 && c26197f.f100942r) {
                    m107556T(i11, i12, c26197f, i14, i13, false);
                }
            } else {
                i11 = widthMeasureSpec;
                i12 = heightMeasureSpec;
                m107585w(i11, i12, c26197f, i14, i13, false);
            }
            i15++;
            widthMeasureSpec = i11;
            heightMeasureSpec = i12;
        }
    }

    /* renamed from: r */
    public final void m107580r(int size) {
        boolean[] zArr = this.f100950b;
        if (zArr == null) {
            this.f100950b = new boolean[Math.max(size, 10)];
        } else if (zArr.length < size) {
            this.f100950b = new boolean[Math.max(zArr.length * 2, size)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    /* renamed from: s */
    public void m107581s(int size) {
        int[] iArr = this.f100951c;
        if (iArr == null) {
            this.f100951c = new int[Math.max(size, 10)];
        } else if (iArr.length < size) {
            this.f100951c = Arrays.copyOf(this.f100951c, Math.max(iArr.length * 2, size));
        }
    }

    /* renamed from: t */
    public void m107582t(int size) {
        long[] jArr = this.f100952d;
        if (jArr == null) {
            this.f100952d = new long[Math.max(size, 10)];
        } else if (jArr.length < size) {
            this.f100952d = Arrays.copyOf(this.f100952d, Math.max(jArr.length * 2, size));
        }
    }

    /* renamed from: u */
    public void m107583u(int size) {
        long[] jArr = this.f100953e;
        if (jArr == null) {
            this.f100953e = new long[Math.max(size, 10)];
        } else if (jArr.length < size) {
            this.f100953e = Arrays.copyOf(this.f100953e, Math.max(jArr.length * 2, size));
        }
    }

    /* renamed from: w */
    public final void m107585w(int widthMeasureSpec, int heightMeasureSpec, C26197f flexLine, int maxMainSize, int paddingAlongMainAxis, boolean calledRecursively) {
        int i11;
        float f11;
        int iMax;
        double d11;
        double d12;
        float f12 = flexLine.f100934j;
        if (f12 <= 0.0f || maxMainSize < (i11 = flexLine.f100929e)) {
            return;
        }
        float f13 = (maxMainSize - i11) / f12;
        flexLine.f100929e = paddingAlongMainAxis + flexLine.f100930f;
        if (!calledRecursively) {
            flexLine.f100931g = Integer.MIN_VALUE;
        }
        int i12 = 0;
        boolean z11 = false;
        int i13 = 0;
        float f14 = 0.0f;
        while (i12 < flexLine.f100932h) {
            int i14 = flexLine.f100939o + i12;
            View viewMo107410f = this.f100949a.mo107410f(i14);
            if (viewMo107410f == null || viewMo107410f.getVisibility() == 8) {
                f11 = f13;
                z11 = z11;
            } else {
                FlexItem flexItem = (FlexItem) viewMo107410f.getLayoutParams();
                int flexDirection = this.f100949a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    f11 = f13;
                    boolean z12 = z11;
                    int measuredWidth = viewMo107410f.getMeasuredWidth();
                    long[] jArr = this.f100953e;
                    if (jArr != null) {
                        measuredWidth = m107587y(jArr[i14]);
                    }
                    int measuredHeight = viewMo107410f.getMeasuredHeight();
                    long[] jArr2 = this.f100953e;
                    if (jArr2 != null) {
                        measuredHeight = m107586x(jArr2[i14]);
                    }
                    if (this.f100950b[i14] || flexItem.getFlexGrow() <= 0.0f) {
                        z11 = z12;
                    } else {
                        float flexGrow = measuredWidth + (flexItem.getFlexGrow() * f11);
                        if (i12 == flexLine.f100932h - 1) {
                            flexGrow += f14;
                            f14 = 0.0f;
                        }
                        int iRound = Math.round(flexGrow);
                        if (iRound > flexItem.getMaxWidth()) {
                            iRound = flexItem.getMaxWidth();
                            this.f100950b[i14] = true;
                            flexLine.f100934j -= flexItem.getFlexGrow();
                            z11 = true;
                        } else {
                            f14 += flexGrow - iRound;
                            double d13 = f14;
                            if (d13 > 1.0d) {
                                iRound++;
                                d11 = d13 - 1.0d;
                            } else {
                                if (d13 < -1.0d) {
                                    iRound--;
                                    d11 = d13 + 1.0d;
                                }
                                z11 = z12;
                            }
                            f14 = (float) d11;
                            z11 = z12;
                        }
                        int iM107588z = m107588z(heightMeasureSpec, flexItem, flexLine.f100937m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo107410f.measure(iMakeMeasureSpec, iM107588z);
                        int measuredWidth2 = viewMo107410f.getMeasuredWidth();
                        int measuredHeight2 = viewMo107410f.getMeasuredHeight();
                        m107562Z(i14, iMakeMeasureSpec, iM107588z, viewMo107410f);
                        this.f100949a.mo107415k(i14, viewMo107410f);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i13, measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom() + this.f100949a.mo107408d(viewMo107410f));
                    flexLine.f100929e += measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo107410f.getMeasuredHeight();
                    long[] jArr3 = this.f100953e;
                    if (jArr3 != null) {
                        measuredHeight3 = m107586x(jArr3[i14]);
                    }
                    int measuredWidth3 = viewMo107410f.getMeasuredWidth();
                    long[] jArr4 = this.f100953e;
                    f11 = f13;
                    boolean z13 = z11;
                    if (jArr4 != null) {
                        measuredWidth3 = m107587y(jArr4[i14]);
                    }
                    if (this.f100950b[i14] || flexItem.getFlexGrow() <= 0.0f) {
                        z11 = z13;
                    } else {
                        float flexGrow2 = measuredHeight3 + (flexItem.getFlexGrow() * f11);
                        if (i12 == flexLine.f100932h - 1) {
                            flexGrow2 += f14;
                            f14 = 0.0f;
                        }
                        int iRound2 = Math.round(flexGrow2);
                        if (iRound2 > flexItem.getMaxHeight()) {
                            iRound2 = flexItem.getMaxHeight();
                            this.f100950b[i14] = true;
                            flexLine.f100934j -= flexItem.getFlexGrow();
                            z11 = true;
                        } else {
                            f14 += flexGrow2 - iRound2;
                            double d14 = f14;
                            if (d14 > 1.0d) {
                                iRound2++;
                                d12 = d14 - 1.0d;
                            } else {
                                if (d14 < -1.0d) {
                                    iRound2--;
                                    d12 = d14 + 1.0d;
                                }
                                z11 = z13;
                            }
                            f14 = (float) d12;
                            z11 = z13;
                        }
                        int iM107537A = m107537A(widthMeasureSpec, flexItem, flexLine.f100937m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo107410f.measure(iM107537A, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMo107410f.getMeasuredWidth();
                        int measuredHeight4 = viewMo107410f.getMeasuredHeight();
                        m107562Z(i14, iM107537A, iMakeMeasureSpec2, viewMo107410f);
                        this.f100949a.mo107415k(i14, viewMo107410f);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i13, measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight() + this.f100949a.mo107408d(viewMo107410f));
                    flexLine.f100929e += measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom();
                }
                flexLine.f100931g = Math.max(flexLine.f100931g, iMax);
                i13 = iMax;
            }
            i12++;
            f13 = f11;
        }
        if (!z11 || i11 == flexLine.f100929e) {
            return;
        }
        m107585w(widthMeasureSpec, heightMeasureSpec, flexLine, maxMainSize, paddingAlongMainAxis, true);
    }

    /* renamed from: x */
    public int m107586x(long longValue) {
        return (int) (longValue >> 32);
    }

    /* renamed from: z */
    public final int m107588z(int heightMeasureSpec, FlexItem flexItem, int padding) {
        InterfaceC26195d interfaceC26195d = this.f100949a;
        int iMo107407c = interfaceC26195d.mo107407c(heightMeasureSpec, interfaceC26195d.getPaddingTop() + this.f100949a.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + padding, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iMo107407c);
        return size > flexItem.getMaxHeight() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMaxHeight(), View.MeasureSpec.getMode(iMo107407c)) : size < flexItem.getMinHeight() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(iMo107407c)) : iMo107407c;
    }

    public C26199h(InterfaceC26195d flexContainer) {
        this.f100949a = flexContainer;
    }

    /* renamed from: Q */
    public void m107553Q(View view, C26197f flexLine, int left, int top2, int right, int bottom) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f100949a.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i11 = flexLine.f100931g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3) {
                        if (alignItems != 4) {
                            return;
                        }
                    } else if (this.f100949a.getFlexWrap() != 2) {
                        int iMax = Math.max(flexLine.f100936l - view.getBaseline(), flexItem.getMarginTop());
                        view.layout(left, top2 + iMax, right, bottom + iMax);
                        return;
                    } else {
                        int iMax2 = Math.max((flexLine.f100936l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.getMarginBottom());
                        view.layout(left, top2 - iMax2, right, bottom - iMax2);
                        return;
                    }
                } else {
                    int measuredHeight = (((i11 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                    if (this.f100949a.getFlexWrap() != 2) {
                        int i12 = top2 + measuredHeight;
                        view.layout(left, i12, right, view.getMeasuredHeight() + i12);
                        return;
                    } else {
                        int i13 = top2 - measuredHeight;
                        view.layout(left, i13, right, view.getMeasuredHeight() + i13);
                        return;
                    }
                }
            } else if (this.f100949a.getFlexWrap() != 2) {
                int i14 = top2 + i11;
                view.layout(left, (i14 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), right, i14 - flexItem.getMarginBottom());
                return;
            } else {
                view.layout(left, (top2 - i11) + view.getMeasuredHeight() + flexItem.getMarginTop(), right, (bottom - i11) + view.getMeasuredHeight() + flexItem.getMarginTop());
                return;
            }
        }
        if (this.f100949a.getFlexWrap() != 2) {
            view.layout(left, top2 + flexItem.getMarginTop(), right, bottom + flexItem.getMarginTop());
        } else {
            view.layout(left, top2 - flexItem.getMarginBottom(), right, bottom - flexItem.getMarginBottom());
        }
    }

    /* renamed from: R */
    public void m107554R(View view, C26197f flexLine, boolean isRtl, int left, int top2, int right, int bottom) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f100949a.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i11 = flexLine.f100931g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3 && alignItems != 4) {
                        return;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int measuredWidth = (((i11 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                    if (!isRtl) {
                        view.layout(left + measuredWidth, top2, right + measuredWidth, bottom);
                        return;
                    } else {
                        view.layout(left - measuredWidth, top2, right - measuredWidth, bottom);
                        return;
                    }
                }
            } else if (!isRtl) {
                view.layout(((left + i11) - view.getMeasuredWidth()) - flexItem.getMarginRight(), top2, ((right + i11) - view.getMeasuredWidth()) - flexItem.getMarginRight(), bottom);
                return;
            } else {
                view.layout((left - i11) + view.getMeasuredWidth() + flexItem.getMarginLeft(), top2, (right - i11) + view.getMeasuredWidth() + flexItem.getMarginLeft(), bottom);
                return;
            }
        }
        if (!isRtl) {
            view.layout(left + flexItem.getMarginLeft(), top2, right + flexItem.getMarginLeft(), bottom);
        } else {
            view.layout(left - flexItem.getMarginRight(), top2, right - flexItem.getMarginRight(), bottom);
        }
    }

    /* renamed from: U */
    public final int[] m107557U(int childCount, List<c> orders, SparseIntArray orderCache) {
        Collections.sort(orders);
        orderCache.clear();
        int[] iArr = new int[childCount];
        int i11 = 0;
        for (c cVar : orders) {
            int i12 = cVar.f100956a;
            iArr[i11] = i12;
            orderCache.append(i12, cVar.f100957b);
            i11++;
        }
        return iArr;
    }

    /* renamed from: V */
    public final void m107558V(View view, int crossSize, int index) {
        int measuredHeight;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((crossSize - flexItem.getMarginLeft()) - flexItem.getMarginRight()) - this.f100949a.mo107408d(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.f100953e;
        if (jArr != null) {
            measuredHeight = m107586x(jArr[index]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        m107562Z(index, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f100949a.mo107415k(index, view);
    }

    /* renamed from: W */
    public final void m107559W(View view, int crossSize, int index) {
        int measuredWidth;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((crossSize - flexItem.getMarginTop()) - flexItem.getMarginBottom()) - this.f100949a.mo107408d(view), flexItem.getMinHeight()), flexItem.getMaxHeight());
        long[] jArr = this.f100953e;
        if (jArr != null) {
            measuredWidth = m107587y(jArr[index]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        m107562Z(index, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f100949a.mo107415k(index, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m107571i(View view, int index) {
        boolean z11;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z12 = true;
        if (measuredWidth < flexItem.getMinWidth()) {
            measuredWidth = flexItem.getMinWidth();
        } else if (measuredWidth > flexItem.getMaxWidth()) {
            measuredWidth = flexItem.getMaxWidth();
        } else {
            z11 = false;
            if (measuredHeight >= flexItem.getMinHeight()) {
                measuredHeight = flexItem.getMinHeight();
            } else if (measuredHeight > flexItem.getMaxHeight()) {
                measuredHeight = flexItem.getMaxHeight();
            } else {
                z12 = z11;
            }
            if (!z12) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                m107562Z(index, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.f100949a.mo107415k(index, view);
                return;
            }
            return;
        }
        z11 = true;
        if (measuredHeight >= flexItem.getMinHeight()) {
        }
        if (!z12) {
        }
    }

    /* renamed from: v */
    public final void m107584v(CompoundButton compoundButton) throws NoSuchFieldException, SecurityException {
        int minimumWidth;
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int minWidth = flexItem.getMinWidth();
        int minHeight = flexItem.getMinHeight();
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(compoundButton);
        int minimumHeight = 0;
        if (buttonDrawable == null) {
            minimumWidth = 0;
        } else {
            minimumWidth = buttonDrawable.getMinimumWidth();
        }
        if (buttonDrawable != null) {
            minimumHeight = buttonDrawable.getMinimumHeight();
        }
        if (minWidth == -1) {
            minWidth = minimumWidth;
        }
        flexItem.setMinWidth(minWidth);
        if (minHeight == -1) {
            minHeight = minimumHeight;
        }
        flexItem.setMinHeight(minHeight);
    }
}
