package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37641k {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m40.k$a */
    public class a implements AbstractC35256g.a {
        @Override // k40.AbstractC35256g.a
        /* renamed from: a */
        public boolean mo140300a(@NonNull C35258i.f fVar) {
            return !"class-name".equals(fVar.name());
        }
    }

    @NonNull
    /* renamed from: a */
    public static C35258i.a m154701a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140291d = AbstractC35256g.m140291d(AbstractC35256g.m140299l(c35258i, "clike"), "go", new a(), C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:break|case|chan|const|continue|default|defer|else|fallthrough|for|func|go(?:to)?|if|import|interface|map|package|range|return|select|struct|switch|type|var)\\b"))), C35258i.m140316m(TypedValues.Custom.S_BOOLEAN, C35258i.m140310g(Pattern.compile("\\b(?:_|iota|nil|true|false)\\b"))), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("[*\\/%^!=]=?|\\+[=+]?|-[=-]?|\\|[=|]?|&(?:=|&|\\^=?)?|>(?:>=?|=)?|<(?:<=?|=|-)?|:=|\\.\\.\\."))), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("(?:\\b0x[a-f\\d]+|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:e[-+]?\\d+)?)i?", 2))), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("([\"'`])(\\\\[\\s\\S]|(?!\\1)[^\\\\])*\\1"), false, true)));
        AbstractC35256g.m140296i(aVarM140291d, TypedValues.Custom.S_BOOLEAN, C35258i.m140316m("builtin", C35258i.m140310g(Pattern.compile("\\b(?:bool|byte|complex(?:64|128)|error|float(?:32|64)|rune|string|u?int(?:8|16|32|64)?|uintptr|append|cap|close|complex|copy|delete|imag|len|make|new|panic|print(?:ln)?|real|recover)\\b"))));
        return aVarM140291d;
    }
}
