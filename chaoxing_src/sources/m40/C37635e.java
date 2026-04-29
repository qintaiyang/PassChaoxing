package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37635e {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154695a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140292e = AbstractC35256g.m140292e(AbstractC35256g.m140299l(c35258i, "c"), "cpp", C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:alignas|alignof|asm|auto|bool|break|case|catch|char|char16_t|char32_t|class|compl|const|constexpr|const_cast|continue|decltype|default|delete|do|double|dynamic_cast|else|enum|explicit|export|extern|float|for|friend|goto|if|inline|int|int8_t|int16_t|int32_t|int64_t|uint8_t|uint16_t|uint32_t|uint64_t|long|mutable|namespace|new|noexcept|nullptr|operator|private|protected|public|register|reinterpret_cast|return|short|signed|sizeof|static|static_assert|static_cast|struct|switch|template|this|thread_local|throw|try|typedef|typeid|typename|union|unsigned|using|virtual|void|volatile|wchar_t|while)\\b"))), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("--?|\\+\\+?|!=?|<{1,2}=?|>{1,2}=?|->|:{1,2}|={1,2}|\\^|~|%|&{1,2}|\\|\\|?|\\?|\\*|\\/|\\b(?:and|and_eq|bitand|bitor|not|not_eq|or|or_eq|xor|xor_eq)\\b"))));
        AbstractC35256g.m140296i(aVarM140292e, "function", C35258i.m140316m(TypedValues.Custom.S_BOOLEAN, C35258i.m140310g(Pattern.compile("\\b(?:true|false)\\b"))));
        AbstractC35256g.m140296i(aVarM140292e, "keyword", C35258i.m140316m("class-name", C35258i.m140311h(Pattern.compile("(class\\s+)\\w+", 2), true)));
        AbstractC35256g.m140296i(aVarM140292e, TypedValues.Custom.S_STRING, C35258i.m140316m("raw-string", C35258i.m140313j(Pattern.compile("R\"([^()\\\\ ]{0,16})\\([\\s\\S]*?\\)\\1\""), false, true, TypedValues.Custom.S_STRING)));
        return aVarM140292e;
    }
}
