package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37644n {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154704a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140292e = AbstractC35256g.m140292e(AbstractC35256g.m140299l(c35258i, "clike"), "javascript", C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:as|async|await|break|case|catch|class|const|continue|debugger|default|delete|do|else|enum|export|extends|finally|for|from|function|get|if|implements|import|in|instanceof|interface|let|new|null|of|package|private|protected|public|return|set|static|super|switch|this|throw|try|typeof|var|void|while|with|yield)\\b"))), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("\\b(?:0[xX][\\dA-Fa-f]+|0[bB][01]+|0[oO][0-7]+|NaN|Infinity)\\b|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:[Ee][+-]?\\d+)?"))), C35258i.m140316m("function", C35258i.m140310g(Pattern.compile("[_$a-z\\xA0-\\uFFFF][$\\w\\xA0-\\uFFFF]*(?=\\s*\\()", 2))), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("-[-=]?|\\+[+=]?|!=?=?|<<?=?|>>?>?=?|=(?:==?|>)?|&[&=]?|\\|[|=]?|\\*\\*?=?|\\/=?|~|\\^=?|%=?|\\?|\\.{3}"))));
        AbstractC35256g.m140296i(aVarM140292e, "keyword", C35258i.m140316m("regex", C35258i.m140312i(Pattern.compile("((?:^|[^$\\w\\xA0-\\uFFFF.\"'\\])\\s])\\s*)\\/(\\[[^\\]\\r\\n]+]|\\\\.|[^/\\\\\\[\\r\\n])+\\/[gimyu]{0,5}(?=\\s*($|[\\r\\n,.;})\\]]))"), true, true)), C35258i.m140316m("function-variable", C35258i.m140313j(Pattern.compile("[_$a-z\\xA0-\\uFFFF][$\\w\\xA0-\\uFFFF]*(?=\\s*=\\s*(?:function\\b|(?:\\([^()]*\\)|[_$a-z\\xA0-\\uFFFF][$\\w\\xA0-\\uFFFF]*)\\s*=>))", 2), false, false, "function")), C35258i.m140316m("constant", C35258i.m140310g(Pattern.compile("\\b[A-Z][A-Z\\d_]*\\b"))));
        C35258i.f fVarM140316m = C35258i.m140316m("interpolation", new C35258i.c[0]);
        AbstractC35256g.m140296i(aVarM140292e, TypedValues.Custom.S_STRING, C35258i.m140316m("template-string", C35258i.m140314k(Pattern.compile("`(?:\\\\[\\s\\S]|\\$\\{[^}]+\\}|[^\\\\`])*`"), false, true, null, C35258i.m140307c("inside", fVarM140316m, C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140310g(Pattern.compile("[\\s\\S]+")))))));
        ArrayList arrayList = new ArrayList(aVarM140292e.mo140282a().size() + 1);
        arrayList.add(C35258i.m140316m("interpolation-punctuation", C35258i.m140313j(Pattern.compile("^\\$\\{|\\}$"), false, false, "punctuation")));
        arrayList.addAll(aVarM140292e.mo140282a());
        fVarM140316m.mo140328a().add(C35258i.m140314k(Pattern.compile("\\$\\{[^}]+\\}"), false, false, null, C35258i.m140306b("inside", arrayList)));
        C35258i.a aVarM140317a = c35258i.m140317a("markup");
        if (aVarM140317a != null) {
            AbstractC35256g.m140296i(aVarM140317a, "tag", C35258i.m140316m("script", C35258i.m140314k(Pattern.compile("(<script[\\s\\S]*?>)[\\s\\S]*?(?=<\\/script>)", 2), true, true, "language-javascript", aVarM140292e)));
        }
        return aVarM140292e;
    }
}
