package m40;

import androidx.annotation.NonNull;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37643m {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154703a(@NonNull C35258i c35258i) {
        C35258i.f fVarM140316m = C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:abstract|continue|for|new|switch|assert|default|goto|package|synchronized|boolean|do|if|private|this|break|double|implements|protected|throw|byte|else|import|public|throws|case|enum|instanceof|return|transient|catch|extends|int|short|try|char|final|interface|static|void|class|finally|long|strictfp|volatile|const|float|native|super|while)\\b")));
        C35258i.a aVarM140292e = AbstractC35256g.m140292e(AbstractC35256g.m140299l(c35258i, "clike"), "java", fVarM140316m, C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("\\b0b[01]+\\b|\\b0x[\\da-f]*\\.?[\\da-fp-]+\\b|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:e[+-]?\\d+)?[df]?", 2))), C35258i.m140316m("operator", C35258i.m140311h(Pattern.compile("(^|[^.])(?:\\+[+=]?|-[-=]?|!=?|<<?=?|>>?>?=?|==?|&[&=]?|\\|[|=]?|\\*=?|\\/=?|%=?|\\^=?|[?:~])", 8), true)));
        AbstractC35256g.m140296i(aVarM140292e, "function", C35258i.m140316m("annotation", C35258i.m140313j(Pattern.compile("(^|[^.])@\\w+"), true, false, "punctuation")));
        AbstractC35256g.m140296i(aVarM140292e, "class-name", C35258i.m140316m("generics", C35258i.m140314k(Pattern.compile("<\\s*\\w+(?:\\.\\w+)?(?:\\s*,\\s*\\w+(?:\\.\\w+)?)*>", 2), false, false, "function", C35258i.m140307c("inside", fVarM140316m, C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("[<>(),.:]")))))));
        return aVarM140292e;
    }
}
