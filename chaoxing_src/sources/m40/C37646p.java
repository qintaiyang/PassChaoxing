package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37646p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m40.p$a */
    public class a implements AbstractC35256g.a {
        @Override // k40.AbstractC35256g.a
        /* renamed from: a */
        public boolean mo140300a(@NonNull C35258i.f fVar) {
            return !"class-name".equals(fVar.name());
        }
    }

    @NonNull
    /* renamed from: a */
    public static C35258i.a m154706a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140291d = AbstractC35256g.m140291d(AbstractC35256g.m140299l(c35258i, "clike"), "kotlin", new a(), C35258i.m140316m("keyword", C35258i.m140311h(Pattern.compile("(^|[^.])\\b(?:abstract|actual|annotation|as|break|by|catch|class|companion|const|constructor|continue|crossinline|data|do|dynamic|else|enum|expect|external|final|finally|for|fun|get|if|import|in|infix|init|inline|inner|interface|internal|is|lateinit|noinline|null|object|open|operator|out|override|package|private|protected|public|reified|return|sealed|set|super|suspend|tailrec|this|throw|to|try|typealias|val|var|vararg|when|where|while)\\b"), true)), C35258i.m140316m("function", C35258i.m140310g(Pattern.compile("\\w+(?=\\s*\\()")), C35258i.m140311h(Pattern.compile("(\\.)\\w+(?=\\s*\\{)"), true)), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("\\b(?:0[xX][\\da-fA-F]+(?:_[\\da-fA-F]+)*|0[bB][01]+(?:_[01]+)*|\\d+(?:_\\d+)*(?:\\.\\d+(?:_\\d+)*)?(?:[eE][+-]?\\d+(?:_\\d+)*)?[fFL]?)\\b"))), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("\\+[+=]?|-[-=>]?|==?=?|!(?:!|==?)?|[\\/*%<>]=?|[?:]:?|\\.\\.|&&|\\|\\||\\b(?:and|inv|or|shl|shr|ushr|xor)\\b"))));
        AbstractC35256g.m140296i(aVarM140291d, TypedValues.Custom.S_STRING, C35258i.m140316m("raw-string", C35258i.m140313j(Pattern.compile("(\"\"\"|''')[\\s\\S]*?\\1"), false, false, TypedValues.Custom.S_STRING)));
        AbstractC35256g.m140296i(aVarM140291d, "keyword", C35258i.m140316m("annotation", C35258i.m140313j(Pattern.compile("\\B@(?:\\w+:)?(?:[A-Z]\\w*|\\[[^\\]]+\\])"), false, false, "builtin")));
        AbstractC35256g.m140296i(aVarM140291d, "function", C35258i.m140316m("label", C35258i.m140313j(Pattern.compile("\\w+@|@\\w+"), false, false, "symbol")));
        ArrayList arrayList = new ArrayList(aVarM140291d.mo140282a().size() + 1);
        arrayList.add(C35258i.m140316m("delimiter", C35258i.m140313j(Pattern.compile("^\\$\\{|\\}$"), false, false, "variable")));
        arrayList.addAll(aVarM140291d.mo140282a());
        C35258i.a aVarM140307c = C35258i.m140307c("inside", C35258i.m140316m("interpolation", C35258i.m140314k(Pattern.compile("\\$\\{[^}]+\\}"), false, false, null, C35258i.m140306b("inside", arrayList)), C35258i.m140313j(Pattern.compile("\\$\\w+"), false, false, "variable")));
        C35258i.f fVarM140294g = AbstractC35256g.m140294g(aVarM140291d, TypedValues.Custom.S_STRING);
        C35258i.f fVarM140294g2 = AbstractC35256g.m140294g(aVarM140291d, "raw-string");
        if (fVarM140294g == null || fVarM140294g2 == null) {
            throw new RuntimeException("Unexpected state, cannot find `string` and/or `raw-string` tokens inside kotlin grammar");
        }
        C35258i.c cVar = fVarM140294g.mo140328a().get(0);
        C35258i.c cVar2 = fVarM140294g2.mo140328a().get(0);
        fVarM140294g.mo140328a().add(C35258i.m140314k(cVar.mo140304e(), cVar.mo140305f(), cVar.mo140302c(), cVar.mo140301a(), aVarM140307c));
        fVarM140294g2.mo140328a().add(C35258i.m140314k(cVar2.mo140304e(), cVar2.mo140305f(), cVar2.mo140302c(), cVar2.mo140301a(), aVarM140307c));
        fVarM140294g.mo140328a().remove(0);
        fVarM140294g2.mo140328a().remove(0);
        return aVarM140291d;
    }
}
