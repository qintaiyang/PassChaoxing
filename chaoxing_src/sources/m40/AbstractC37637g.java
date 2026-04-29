package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.mcssdk.constant.C27108b;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC37637g {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154697a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140293f;
        C35258i.a aVarM140307c = C35258i.m140307c("css", C35258i.m140316m(Cookie2.COMMENT, C35258i.m140310g(Pattern.compile("\\/\\*[\\s\\S]*?\\*\\/"))), C35258i.m140316m("atrule", C35258i.m140314k(Pattern.compile("@[\\w-]+?.*?(?:;|(?=\\s*\\{))", 2), false, false, null, C35258i.m140307c("inside", C35258i.m140316m(C27108b.f102109p, C35258i.m140310g(Pattern.compile("@[\\w-]+")))))), C35258i.m140316m("url", C35258i.m140310g(Pattern.compile("url\\((?:([\"'])(?:\\\\(?:\\r\\n|[\\s\\S])|(?!\\1)[^\\\\\\r\\n])*\\1|.*?)\\)", 2))), C35258i.m140316m("selector", C35258i.m140310g(Pattern.compile("[^{}\\s][^{};]*?(?=\\s*\\{)"))), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("(\"|')(?:\\\\(?:\\r\\n|[\\s\\S])|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true)), C35258i.m140316m("property", C35258i.m140310g(Pattern.compile("[-_a-z\\xA0-\\uFFFF][-\\w\\xA0-\\uFFFF]*(?=\\s*:)", 2))), C35258i.m140316m("important", C35258i.m140310g(Pattern.compile("\\B!important\\b", 2))), C35258i.m140316m("function", C35258i.m140310g(Pattern.compile("[-a-z0-9]+(?=\\()", 2))), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("[(){};:]"))));
        C35258i.a aVarM140293f2 = AbstractC35256g.m140293f(aVarM140307c.mo140282a().get(1));
        if (aVarM140293f2 != null) {
            for (C35258i.f fVar : aVarM140307c.mo140282a()) {
                if (!"atrule".equals(fVar.name())) {
                    aVarM140293f2.mo140282a().add(fVar);
                }
            }
        }
        C35258i.a aVarM140317a = c35258i.m140317a("markup");
        if (aVarM140317a != null) {
            AbstractC35256g.m140296i(aVarM140317a, "tag", C35258i.m140316m("style", C35258i.m140314k(Pattern.compile("(<style[\\s\\S]*?>)[\\s\\S]*?(?=<\\/style>)", 2), true, true, "language-css", aVarM140307c)));
            C35258i.f fVarM140294g = AbstractC35256g.m140294g(aVarM140317a, "tag");
            if (fVarM140294g != null) {
                aVarM140293f = AbstractC35256g.m140293f(fVarM140294g);
                if (aVarM140293f != null) {
                    aVarM140293f = AbstractC35256g.m140288a(aVarM140293f);
                }
            } else {
                aVarM140293f = null;
            }
            AbstractC35256g.m140296i(aVarM140317a, "tag/attr-value", C35258i.m140316m("style-attr", C35258i.m140314k(Pattern.compile("\\s*style=(\"|')(?:\\\\[\\s\\S]|(?!\\1)[^\\\\])*\\1", 2), false, false, "language-css", C35258i.m140307c("inside", C35258i.m140316m("attr-name", C35258i.m140314k(Pattern.compile("^\\s*style", 2), false, false, null, aVarM140293f)), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("^\\s*=\\s*['\"]|['\"]\\s*$"))), C35258i.m140316m("attr-value", C35258i.m140314k(Pattern.compile(".+", 2), false, false, null, aVarM140307c))))));
        }
        return aVarM140307c;
    }
}
