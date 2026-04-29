package androidx.core.text;

import android.text.Html;
import android.text.Spanned;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class HtmlKt {
    public static /* synthetic */ Spanned parseAsHtml$default(String str, int i11, Html.ImageGetter imageGetter, Html.TagHandler tagHandler, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        if ((i12 & 2) != 0) {
            imageGetter = null;
        }
        if ((i12 & 4) != 0) {
            tagHandler = null;
        }
        return HtmlCompat.fromHtml(str, i11, imageGetter, tagHandler);
    }

    public static /* synthetic */ String toHtml$default(Spanned spanned, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return HtmlCompat.toHtml(spanned, i11);
    }

    @NotNull
    public static final Spanned parseAsHtml(@NotNull String str, int i11, @Nullable Html.ImageGetter imageGetter, @Nullable Html.TagHandler tagHandler) {
        return HtmlCompat.fromHtml(str, i11, imageGetter, tagHandler);
    }

    @NotNull
    public static final String toHtml(@NotNull Spanned spanned, int i11) {
        return HtmlCompat.toHtml(spanned, i11);
    }
}
