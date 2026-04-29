package io.noties.markwon.syntax;

import android.text.SpannableStringBuilder;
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
/* renamed from: io.noties.markwon.syntax.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34320a extends Prism4jThemeBase {

    /* renamed from: b */
    public final int f129835b;

    @NonNull
    /* renamed from: i */
    public static C34320a m137797i() {
        return new C34320a(-13816531);
    }

    @NonNull
    /* renamed from: j */
    public static C34320a m137798j(@ColorInt int i11) {
        return new C34320a(i11);
    }

    @Override // i40.InterfaceC33831c
    public int background() {
        return this.f129835b;
    }

    @Override // io.noties.markwon.syntax.Prism4jThemeBase
    @NonNull
    /* renamed from: g */
    public Prism4jThemeBase.ColorHashMap mo137795g() {
        return new Prism4jThemeBase.ColorHashMap().add(-8355712, Cookie2.COMMENT, "prolog", "cdata").add(-3377102, "delimiter", TypedValues.Custom.S_BOOLEAN, "keyword", "selector", "important", "atrule").add(-5654586, "operator", "punctuation", "attr-name").add(-1523862, "tag", "doctype", "builtin").add(-9922629, "entity", OPPOHomeBader.f139275e, "symbol").add(-6785366, "property", "constant", "variable").add(-9795751, TypedValues.Custom.S_STRING, "char").add(-4475848, "annotation").add(-5914015, "attr-value").add(-14124066, "url").add(-14739, "function").add(-13221579, "regex").add(-14072778, "inserted").add(-12039606, LabelVersions.DELETED);
    }

    public C34320a(@ColorInt int i11) {
        this.f129835b = i11;
    }

    @Override // i40.InterfaceC33831c
    /* renamed from: a */
    public int mo136900a() {
        return -5654586;
    }

    @Override // io.noties.markwon.syntax.Prism4jThemeBase
    /* renamed from: e */
    public void mo137793e(@NonNull String str, @NonNull String str2, @Nullable String str3, int i11, @NonNull SpannableStringBuilder spannableStringBuilder, int i12, int i13) {
        super.mo137793e(str, str2, str3, i11, spannableStringBuilder, i12, i13);
        if (Prism4jThemeBase.m137792h("important", str2, str3) || Prism4jThemeBase.m137792h("bold", str2, str3)) {
            spannableStringBuilder.setSpan(new C41534k(), i12, i13, 33);
        }
        if (Prism4jThemeBase.m137792h("italic", str2, str3)) {
            spannableStringBuilder.setSpan(new C41529f(), i12, i13, 33);
        }
    }
}
