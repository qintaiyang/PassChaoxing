package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC37633c {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154693a(@NonNull C35258i c35258i) {
        return C35258i.m140307c("clike", C35258i.m140316m(Cookie2.COMMENT, C35258i.m140311h(Pattern.compile("(^|[^\\\\])\\/\\*[\\s\\S]*?(?:\\*\\/|$)"), true), C35258i.m140312i(Pattern.compile("(^|[^\\\\:])\\/\\/.*"), true, true)), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("([\"'])(?:\\\\(?:\\r\\n|[\\s\\S])|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true)), C35258i.m140316m("class-name", C35258i.m140314k(Pattern.compile("((?:\\b(?:class|interface|extends|implements|trait|instanceof|new)\\s+)|(?:catch\\s+\\())[\\w.\\\\]+"), true, false, null, C35258i.m140307c("inside", C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("[.\\\\]")))))), C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:if|else|while|do|for|return|in|instanceof|function|new|try|throw|catch|finally|null|break|continue)\\b"))), C35258i.m140316m(TypedValues.Custom.S_BOOLEAN, C35258i.m140310g(Pattern.compile("\\b(?:true|false)\\b"))), C35258i.m140316m("function", C35258i.m140310g(Pattern.compile("[a-z0-9_]+(?=\\()", 2))), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("\\b0x[\\da-f]+\\b|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:e[+-]?\\d+)?", 2))), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("--?|\\+\\+?|!=?=?|<=?|>=?|==?=?|&&?|\\|\\|?|\\?|\\*|\\/|~|\\^|%"))), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("[{}\\[\\];(),.:]"))));
    }
}
