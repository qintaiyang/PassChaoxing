package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37639i {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154699a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140292e = AbstractC35256g.m140292e(AbstractC35256g.m140299l(c35258i, "clike"), "dart", C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("r?(\"\"\"|''')[\\s\\S]*?\\1"), false, true), C35258i.m140312i(Pattern.compile("r?(\"|')(?:\\\\.|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true)), C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:async|sync|yield)\\*")), C35258i.m140310g(Pattern.compile("\\b(?:abstract|assert|async|await|break|case|catch|class|const|continue|default|deferred|do|dynamic|else|enum|export|external|extends|factory|final|finally|for|get|if|implements|import|in|library|new|null|operator|part|rethrow|return|set|static|super|switch|this|throw|try|typedef|var|void|while|with|yield)\\b"))), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("\\bis!|\\b(?:as|is)\\b|\\+\\+|--|&&|\\|\\||<<=?|>>=?|~(?:\\/=?)?|[+\\-*\\/%&^|=!<>]=?|\\?"))));
        AbstractC35256g.m140296i(aVarM140292e, "function", C35258i.m140316m("metadata", C35258i.m140313j(Pattern.compile("@\\w+"), false, false, "symbol")));
        return aVarM140292e;
    }
}
