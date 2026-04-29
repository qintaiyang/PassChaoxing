package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37642l {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154702a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140292e = AbstractC35256g.m140292e(AbstractC35256g.m140299l(c35258i, "clike"), "groovy", C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:as|def|in|abstract|assert|boolean|break|byte|case|catch|char|class|const|continue|default|do|double|else|enum|extends|final|finally|float|for|goto|if|implements|import|instanceof|int|interface|long|native|new|package|private|protected|public|return|short|static|strictfp|super|switch|synchronized|this|throw|throws|trait|transient|try|void|volatile|while)\\b"))), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("(\"\"\"|''')[\\s\\S]*?\\1|(?:\\$\\/)(?:\\$\\/\\$|[\\s\\S])*?\\/\\$"), false, true), C35258i.m140312i(Pattern.compile("([\"'\\/])(?:\\\\.|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true)), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("\\b(?:0b[01_]+|0x[\\da-f_]+(?:\\.[\\da-f_p\\-]+)?|[\\d_]+(?:\\.[\\d_]+)?(?:e[+-]?[\\d]+)?)[glidf]?\\b", 2))), C35258i.m140316m("operator", C35258i.m140311h(Pattern.compile("(^|[^.])(?:~|==?~?|\\?[.:]?|\\*(?:[.=]|\\*=?)?|\\.[@&]|\\.\\.<|\\.{1,2}(?!\\.)|-[-=>]?|\\+[+=]?|!=?|<(?:<=?|=>?)?|>(?:>>?=?|=)?|&[&=]?|\\|[|=]?|\\/=?|\\^=?|%=?)"), true)), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("\\.+|[{}\\[\\];(),:$]"))));
        AbstractC35256g.m140296i(aVarM140292e, TypedValues.Custom.S_STRING, C35258i.m140316m("shebang", C35258i.m140313j(Pattern.compile("#!.+"), false, false, Cookie2.COMMENT)));
        AbstractC35256g.m140296i(aVarM140292e, "punctuation", C35258i.m140316m("spock-block", C35258i.m140310g(Pattern.compile("\\b(?:setup|given|when|then|and|cleanup|expect|where):"))));
        AbstractC35256g.m140296i(aVarM140292e, "function", C35258i.m140316m("annotation", C35258i.m140313j(Pattern.compile("(^|[^.])@\\w+"), true, false, "punctuation")));
        return aVarM140292e;
    }
}
