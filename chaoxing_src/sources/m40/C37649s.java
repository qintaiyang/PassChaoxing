package m40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37649s {
    /* renamed from: a */
    public static void m154709a(@Nullable C35258i.a aVar, @NonNull C35258i.f fVar, @NonNull C35258i.f fVar2) {
        if (aVar != null) {
            aVar.mo140282a().add(fVar);
            aVar.mo140282a().add(fVar2);
        }
    }

    @NonNull
    /* renamed from: b */
    public static C35258i.a m154710b(@NonNull C35258i c35258i) {
        C35258i.a aVarM140292e = AbstractC35256g.m140292e(AbstractC35256g.m140299l(c35258i, "markup"), "markdown", new C35258i.f[0]);
        C35258i.f fVarM140316m = C35258i.m140316m("bold", C35258i.m140314k(Pattern.compile("(^|[^\\\\])(\\*\\*|__)(?:(?:\\r?\\n|\\r)(?!\\r?\\n|\\r)|.)+?\\2"), true, false, null, C35258i.m140307c("inside", C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("^\\*\\*|^__|\\*\\*$|__$"))))));
        C35258i.f fVarM140316m2 = C35258i.m140316m("italic", C35258i.m140314k(Pattern.compile("(^|[^\\\\])([*_])(?:(?:\\r?\\n|\\r)(?!\\r?\\n|\\r)|.)+?\\2"), true, false, null, C35258i.m140307c("inside", C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("^[*_]|[*_]$"))))));
        C35258i.f fVarM140316m3 = C35258i.m140316m("url", C35258i.m140314k(Pattern.compile("!?\\[[^\\]]+\\](?:\\([^\\s)]+(?:[\\t ]+\"(?:\\\\.|[^\"\\\\])*\")?\\)| ?\\[[^\\]\\n]*\\])"), false, false, null, C35258i.m140307c("inside", C35258i.m140316m("variable", C35258i.m140311h(Pattern.compile("(!?\\[)[^\\]]+(?=\\]$)"), true)), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140310g(Pattern.compile("\"(?:\\\\.|[^\"\\\\])*\"(?=\\)$)"))))));
        AbstractC35256g.m140296i(aVarM140292e, "prolog", C35258i.m140316m("blockquote", C35258i.m140310g(Pattern.compile("^>(?:[\\t ]*>)*", 8))), C35258i.m140316m("code", C35258i.m140313j(Pattern.compile("^(?: {4}|\\t).+", 8), false, false, "keyword"), C35258i.m140313j(Pattern.compile("``.+?``|`[^`\\n]+`"), false, false, "keyword")), C35258i.m140316m("title", C35258i.m140314k(Pattern.compile("\\w+.*(?:\\r?\\n|\\r)(?:==+|--+)"), false, false, "important", C35258i.m140307c("inside", C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("==+$|--+$"))))), C35258i.m140314k(Pattern.compile("(^\\s*)#+.+", 8), true, false, "important", C35258i.m140307c("inside", C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("^#+|#+$")))))), C35258i.m140316m("hr", C35258i.m140313j(Pattern.compile("(^\\s*)([*-])(?:[\\t ]*\\2){2,}(?=\\s*$)", 8), true, false, "punctuation")), C35258i.m140316m("list", C35258i.m140313j(Pattern.compile("(^\\s*)(?:[*+-]|\\d+\\.)(?=[\\t ].)", 8), true, false, "punctuation")), C35258i.m140316m("url-reference", C35258i.m140314k(Pattern.compile("!?\\[[^\\]]+\\]:[\\t ]+(?:\\S+|<(?:\\\\.|[^>\\\\])+>)(?:[\\t ]+(?:\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\((?:\\\\.|[^)\\\\])*\\)))?"), false, false, "url", C35258i.m140307c("inside", C35258i.m140316m("variable", C35258i.m140311h(Pattern.compile("^(!?\\[)[^\\]]+"), true)), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140310g(Pattern.compile("(?:\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\((?:\\\\.|[^)\\\\])*\\))$"))), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("^[\\[\\]!:]|[<>]")))))), fVarM140316m, fVarM140316m2, fVarM140316m3);
        m154709a(AbstractC35256g.m140293f(fVarM140316m), fVarM140316m3, fVarM140316m2);
        m154709a(AbstractC35256g.m140293f(fVarM140316m2), fVarM140316m3, fVarM140316m);
        return aVarM140292e;
    }
}
