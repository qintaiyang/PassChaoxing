package io.noties.markwon.syntax;

import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.chaoxing.reader.epub.mark.LabelVersions;
import io.noties.markwon.syntax.Prism4jThemeBase;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import org.apache.commons.httpclient.cookie.Cookie2;
import y30.C41529f;
import y30.C41534k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.syntax.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34321b extends Prism4jThemeBase {

    /* renamed from: b */
    public final int f129836b;

    /* renamed from: c */
    public final int f129837c;

    @NonNull
    /* renamed from: i */
    public static C34321b m137799i(@ColorInt int i11, @ColorInt int i12) {
        return new C34321b(i11, i12);
    }

    @Override // i40.InterfaceC33831c
    /* renamed from: a */
    public int mo136900a() {
        return this.f129837c;
    }

    @Override // i40.InterfaceC33831c
    public int background() {
        return this.f129836b;
    }

    @Override // io.noties.markwon.syntax.Prism4jThemeBase
    /* renamed from: e */
    public void mo137793e(@NonNull String str, @NonNull String str2, @Nullable String str3, @ColorInt int i11, @NonNull SpannableStringBuilder spannableStringBuilder, int i12, int i13) {
        if ("css".equals(str) && Prism4jThemeBase.m137792h(TypedValues.Custom.S_STRING, str2, str3)) {
            super.mo137793e(str, str2, str3, -6656454, spannableStringBuilder, i12, i13);
            spannableStringBuilder.setSpan(new BackgroundColorSpan(-2130706433), i12, i13, 33);
            return;
        }
        if (Prism4jThemeBase.m137792h("namespace", str2, str3)) {
            i11 = Prism4jThemeBase.m137790c(0.7f, i11);
        }
        super.mo137793e(str, str2, str3, i11, spannableStringBuilder, i12, i13);
        if (Prism4jThemeBase.m137792h("important", str2, str3) || Prism4jThemeBase.m137792h("bold", str2, str3)) {
            spannableStringBuilder.setSpan(new C41534k(), i12, i13, 33);
        }
        if (Prism4jThemeBase.m137792h("italic", str2, str3)) {
            spannableStringBuilder.setSpan(new C41529f(), i12, i13, 33);
        }
    }

    @Override // io.noties.markwon.syntax.Prism4jThemeBase
    @NonNull
    /* renamed from: g */
    public Prism4jThemeBase.ColorHashMap mo137795g() {
        return new Prism4jThemeBase.ColorHashMap().add(-9404272, Cookie2.COMMENT, "prolog", "doctype", "cdata").add(-6710887, "punctuation").add(-6750123, "property", "tag", TypedValues.Custom.S_BOOLEAN, OPPOHomeBader.f139275e, "constant", "symbol", LabelVersions.DELETED).add(-10053376, "selector", "attr-name", TypedValues.Custom.S_STRING, "char", "builtin", "inserted").add(-6656454, "operator", "entity", "url").add(-16746582, "atrule", "attr-value", "keyword").add(-2274712, "function", "class-name").add(-1140480, "regex", "important", "variable");
    }

    public C34321b(@ColorInt int i11, @ColorInt int i12) {
        this.f129837c = i11;
        this.f129836b = i12;
    }
}
