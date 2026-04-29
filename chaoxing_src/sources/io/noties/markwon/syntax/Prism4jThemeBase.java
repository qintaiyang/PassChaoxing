package io.noties.markwon.syntax;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import i40.InterfaceC33831c;
import java.util.HashMap;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class Prism4jThemeBase implements InterfaceC33831c {

    /* renamed from: a */
    public final ColorHashMap f129833a = mo137795g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ColorHashMap extends HashMap<String, C34319a> {
        @NonNull
        public ColorHashMap add(@ColorInt int i11, String str) {
            put(str, C34319a.m137796a(i11));
            return this;
        }

        @NonNull
        public ColorHashMap add(@ColorInt int i11, @NonNull String str, @NonNull String str2) {
            C34319a c34319aM137796a = C34319a.m137796a(i11);
            put(str, c34319aM137796a);
            put(str2, c34319aM137796a);
            return this;
        }

        @NonNull
        public ColorHashMap add(@ColorInt int i11, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            C34319a c34319aM137796a = C34319a.m137796a(i11);
            put(str, c34319aM137796a);
            put(str2, c34319aM137796a);
            put(str3, c34319aM137796a);
            return this;
        }

        @NonNull
        public ColorHashMap add(@ColorInt int i11, String... strArr) {
            C34319a c34319aM137796a = C34319a.m137796a(i11);
            for (String str : strArr) {
                put(str, c34319aM137796a);
            }
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.syntax.Prism4jThemeBase$a */
    public static class C34319a {

        /* renamed from: a */
        @ColorInt
        public final int f129834a;

        @NonNull
        /* renamed from: a */
        public static C34319a m137796a(@ColorInt int i11) {
            return new C34319a(i11);
        }

        public C34319a(@ColorInt int i11) {
            this.f129834a = i11;
        }
    }

    @NonNull
    /* renamed from: g */
    public abstract ColorHashMap mo137795g();

    @ColorInt
    /* renamed from: c */
    public static int m137790c(@FloatRange(from = 0.0d, m969to = 1.0d) float f11, @ColorInt int i11) {
        return m137791d((int) ((f11 * 255.0f) + 0.5f), i11);
    }

    /* renamed from: e */
    public void mo137793e(@NonNull String str, @NonNull String str2, @Nullable String str3, @ColorInt int i11, @NonNull SpannableStringBuilder spannableStringBuilder, int i12, int i13) {
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i11), i12, i13, 33);
    }

    @ColorInt
    /* renamed from: f */
    public int m137794f(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        C34319a c34319a = this.f129833a.get(str2);
        if (c34319a == null && str3 != null) {
            c34319a = this.f129833a.get(str3);
        }
        if (c34319a != null) {
            return c34319a.f129834a;
        }
        return 0;
    }

    @ColorInt
    /* renamed from: d */
    public static int m137791d(@IntRange(from = 0, m970to = 255) int i11, @ColorInt int i12) {
        return (i11 << 24) | (i12 & 16777215);
    }

    /* renamed from: h */
    public static boolean m137792h(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        if (!str.equals(str2) && !str.equals(str3)) {
            return false;
        }
        return true;
    }

    @Override // i40.InterfaceC33831c
    /* renamed from: b */
    public void mo136901b(@NonNull String str, @NonNull C35258i.d dVar, @NonNull SpannableStringBuilder spannableStringBuilder, int i11, int i12) {
        String strType = dVar.type();
        String strMo140322a = dVar.mo140322a();
        int iM137794f = m137794f(str, strType, strMo140322a);
        if (iM137794f != 0) {
            mo137793e(str, strType, strMo140322a, iM137794f, spannableStringBuilder, i11, i12);
        }
    }
}
