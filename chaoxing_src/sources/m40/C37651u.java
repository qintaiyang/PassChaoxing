package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37651u {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154712a(@NonNull C35258i c35258i) {
        return C35258i.m140307c("python", C35258i.m140316m(Cookie2.COMMENT, C35258i.m140311h(Pattern.compile("(^|[^\\\\])#.*"), true)), C35258i.m140316m("triple-quoted-string", C35258i.m140313j(Pattern.compile("(\"\"\"|''')[\\s\\S]+?\\1"), false, true, TypedValues.Custom.S_STRING)), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("(\"|')(?:\\\\.|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true)), C35258i.m140316m("function", C35258i.m140311h(Pattern.compile("((?:^|\\s)def[ \\t]+)[a-zA-Z_]\\w*(?=\\s*\\()"), true)), C35258i.m140316m("class-name", C35258i.m140311h(Pattern.compile("(\\bclass\\s+)\\w+", 2), true)), C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:as|assert|async|await|break|class|continue|def|del|elif|else|except|exec|finally|for|from|global|if|import|in|is|lambda|nonlocal|pass|print|raise|return|try|while|with|yield)\\b"))), C35258i.m140316m("builtin", C35258i.m140310g(Pattern.compile("\\b(?:__import__|abs|all|any|apply|ascii|basestring|bin|bool|buffer|bytearray|bytes|callable|chr|classmethod|cmp|coerce|compile|complex|delattr|dict|dir|divmod|enumerate|eval|execfile|file|filter|float|format|frozenset|getattr|globals|hasattr|hash|help|hex|id|input|int|intern|isinstance|issubclass|iter|len|list|locals|long|map|max|memoryview|min|next|object|oct|open|ord|pow|property|range|raw_input|reduce|reload|repr|reversed|round|set|setattr|slice|sorted|staticmethod|str|sum|super|tuple|type|unichr|unicode|vars|xrange|zip)\\b"))), C35258i.m140316m(TypedValues.Custom.S_BOOLEAN, C35258i.m140310g(Pattern.compile("\\b(?:True|False|None)\\b"))), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("(?:\\b(?=\\d)|\\B(?=\\.))(?:0[bo])?(?:(?:\\d|0x[\\da-f])[\\da-f]*\\.?\\d*|\\.\\d+)(?:e[+-]?\\d+)?j?\\b", 2))), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("[-+%=]=?|!=|\\*\\*?=?|\\/\\/?=?|<[<=>]?|>[=>]?|[&|^~]|\\b(?:or|and|not)\\b"))), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("[{}\\[\\];(),.:]"))));
    }
}
