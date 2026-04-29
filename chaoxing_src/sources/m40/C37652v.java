package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37652v {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m40.v$a */
    public class a implements AbstractC35256g.a {
        @Override // k40.AbstractC35256g.a
        /* renamed from: a */
        public boolean mo140300a(@NonNull C35258i.f fVar) {
            String strName = fVar.name();
            if (!"class-name".equals(strName) && !"function".equals(strName)) {
                return true;
            }
            return false;
        }
    }

    @NonNull
    /* renamed from: a */
    public static C35258i.a m154713a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140291d = AbstractC35256g.m140291d(AbstractC35256g.m140299l(c35258i, "java"), "scala", new a(), C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("<-|=>|\\b(?:abstract|case|catch|class|def|do|else|extends|final|finally|for|forSome|if|implicit|import|lazy|match|new|null|object|override|package|private|protected|return|sealed|self|super|this|throw|trait|try|type|val|var|while|with|yield)\\b"))), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("\"\"\"[\\s\\S]*?\"\"\""), false, true), C35258i.m140312i(Pattern.compile("(\"|')(?:\\\\.|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true)), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("\\b0x[\\da-f]*\\.?[\\da-f]+|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:e\\d+)?[dfl]?", 2))));
        aVarM140291d.mo140282a().add(C35258i.m140316m("symbol", C35258i.m140310g(Pattern.compile("'[^\\d\\s\\\\]\\w*"))));
        AbstractC35256g.m140296i(aVarM140291d, OPPOHomeBader.f139275e, C35258i.m140316m("builtin", C35258i.m140310g(Pattern.compile("\\b(?:String|Int|Long|Short|Byte|Boolean|Double|Float|Char|Any|AnyRef|AnyVal|Unit|Nothing)\\b"))));
        return aVarM140291d;
    }
}
