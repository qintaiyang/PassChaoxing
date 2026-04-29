package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37632b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m40.b$a */
    public class a implements AbstractC35256g.a {
        @Override // k40.AbstractC35256g.a
        /* renamed from: a */
        public boolean mo140300a(@NonNull C35258i.f fVar) {
            String strName = fVar.name();
            if (!"class-name".equals(strName) && !TypedValues.Custom.S_BOOLEAN.equals(strName)) {
                return true;
            }
            return false;
        }
    }

    @NonNull
    /* renamed from: a */
    public static C35258i.a m154692a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140291d = AbstractC35256g.m140291d(AbstractC35256g.m140299l(c35258i, "clike"), "c", new a(), C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:_Alignas|_Alignof|_Atomic|_Bool|_Complex|_Generic|_Imaginary|_Noreturn|_Static_assert|_Thread_local|asm|typeof|inline|auto|break|case|char|const|continue|default|do|double|else|enum|extern|float|for|goto|if|int|long|register|return|short|signed|sizeof|static|struct|switch|typedef|union|unsigned|void|volatile|while)\\b"))), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("-[>-]?|\\+\\+?|!=?|<<?=?|>>?=?|==?|&&?|\\|\\|?|[~^%?*\\/]"))), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("(?:\\b0x[\\da-f]+|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:e[+-]?\\d+)?)[ful]*", 2))));
        AbstractC35256g.m140296i(aVarM140291d, TypedValues.Custom.S_STRING, C35258i.m140316m("macro", C35258i.m140314k(Pattern.compile("(^\\s*)#\\s*[a-z]+(?:[^\\r\\n\\\\]|\\\\(?:\\r\\n|[\\s\\S]))*", 10), true, false, "property", C35258i.m140307c("inside", C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140311h(Pattern.compile("(#\\s*include\\s*)(?:<.+?>|(\"|')(?:\\\\?.)+?\\2)"), true)), C35258i.m140316m("directive", C35258i.m140313j(Pattern.compile("(#\\s*)\\b(?:define|defined|elif|else|endif|error|ifdef|ifndef|if|import|include|line|pragma|undef|using)\\b"), true, false, "keyword"))))), C35258i.m140316m("constant", C35258i.m140310g(Pattern.compile("\\b(?:__FILE__|__LINE__|__DATE__|__TIME__|__TIMESTAMP__|__func__|EOF|NULL|SEEK_CUR|SEEK_END|SEEK_SET|stdin|stdout|stderr)\\b"))));
        return aVarM140291d;
    }
}
