package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.C35258i;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37647q {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154707a(@NonNull C35258i c35258i) {
        Pattern patternCompile = Pattern.compile("\\\\(?:[^a-z()\\[\\]]|[a-z*]+)", 2);
        C35258i.a aVarM140307c = C35258i.m140307c("inside", C35258i.m140316m("equation-command", C35258i.m140313j(patternCompile, false, false, "regex")));
        return C35258i.m140307c("latex", C35258i.m140316m(Cookie2.COMMENT, C35258i.m140310g(Pattern.compile("%.*", 8))), C35258i.m140316m("cdata", C35258i.m140311h(Pattern.compile("(\\\\begin\\{((?:verbatim|lstlisting)\\*?)\\})[\\s\\S]*?(?=\\\\end\\{\\2\\})"), true)), C35258i.m140316m("equation", C35258i.m140314k(Pattern.compile("\\$(?:\\\\[\\s\\S]|[^\\\\$])*\\$|\\\\\\([\\s\\S]*?\\\\\\)|\\\\\\[[\\s\\S]*?\\\\\\]"), false, false, TypedValues.Custom.S_STRING, aVarM140307c), C35258i.m140314k(Pattern.compile("(\\\\begin\\{((?:equation|math|eqnarray|align|multline|gather)\\*?)\\})[\\s\\S]*?(?=\\\\end\\{\\2\\})"), true, false, TypedValues.Custom.S_STRING, aVarM140307c)), C35258i.m140316m("keyword", C35258i.m140311h(Pattern.compile("(\\\\(?:begin|end|ref|cite|label|usepackage|documentclass)(?:\\[[^\\]]+\\])?\\{)[^}]+(?=\\})"), true)), C35258i.m140316m("url", C35258i.m140311h(Pattern.compile("(\\\\url\\{)[^}]+(?=\\})"), true)), C35258i.m140316m("headline", C35258i.m140313j(Pattern.compile("(\\\\(?:part|chapter|section|subsection|frametitle|subsubsection|paragraph|subparagraph|subsubparagraph|subsubsubparagraph)\\*?(?:\\[[^\\]]+\\])?\\{)[^}]+(?=\\}(?:\\[[^\\]]+\\])?)"), true, false, "class-name")), C35258i.m140316m("function", C35258i.m140313j(patternCompile, false, false, "selector")), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("[\\[\\]{}&]"))));
    }
}
