package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.C35258i;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37648r {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154708a(@NonNull C35258i c35258i) {
        return C35258i.m140307c("makefile", C35258i.m140316m(Cookie2.COMMENT, C35258i.m140311h(Pattern.compile("(^|[^\\\\])#(?:\\\\(?:\\r\\n|[\\s\\S])|[^\\\\\\r\\n])*"), true)), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("([\"'])(?:\\\\(?:\\r\\n|[\\s\\S])|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true)), C35258i.m140316m("builtin", C35258i.m140310g(Pattern.compile("\\.[A-Z][^:#=\\s]+(?=\\s*:(?!=))"))), C35258i.m140316m("symbol", C35258i.m140314k(Pattern.compile("^[^:=\\r\\n]+(?=\\s*:(?!=))", 8), false, false, null, C35258i.m140307c("inside", C35258i.m140316m("variable", C35258i.m140310g(Pattern.compile("\\$+(?:[^(){}:#=\\s]+|(?=[({]))")))))), C35258i.m140316m("variable", C35258i.m140310g(Pattern.compile("\\$+(?:[^(){}:#=\\s]+|\\([@*%<^+?][DF]\\)|(?=[({]))"))), C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("-include\\b|\\b(?:define|else|endef|endif|export|ifn?def|ifn?eq|include|override|private|sinclude|undefine|unexport|vpath)\\b")), C35258i.m140311h(Pattern.compile("(\\()(?:addsuffix|abspath|and|basename|call|dir|error|eval|file|filter(?:-out)?|findstring|firstword|flavor|foreach|guile|if|info|join|lastword|load|notdir|or|origin|patsubst|realpath|shell|sort|strip|subst|suffix|value|warning|wildcard|word(?:s|list)?)(?=[ \\t])"), true)), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("(?:::|[?:+!])?=|[|@]"))), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("[:;(){}]"))));
    }
}
