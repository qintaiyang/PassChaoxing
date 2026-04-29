package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37654x {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154715a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140292e = AbstractC35256g.m140292e(AbstractC35256g.m140299l(c35258i, "clike"), "swift", C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140314k(Pattern.compile("(\"|')(\\\\(?:\\((?:[^()]|\\([^)]+\\))+\\)|\\r\\n|[\\s\\S])|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true, null, C35258i.m140307c("inside", C35258i.m140316m("interpolation", C35258i.m140314k(Pattern.compile("\\\\\\((?:[^()]|\\([^)]+\\))+\\)"), false, false, null, C35258i.m140307c("inside", C35258i.m140316m("delimiter", C35258i.m140313j(Pattern.compile("^\\\\\\(|\\)$"), false, false, "variable")))))))), C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:as|associativity|break|case|catch|class|continue|convenience|default|defer|deinit|didSet|do|dynamic(?:Type)?|else|enum|extension|fallthrough|final|for|func|get|guard|if|import|in|infix|init|inout|internal|is|lazy|left|let|mutating|new|none|nonmutating|operator|optional|override|postfix|precedence|prefix|private|protocol|public|repeat|required|rethrows|return|right|safe|self|Self|set|static|struct|subscript|super|switch|throws?|try|Type|typealias|unowned|unsafe|var|weak|where|while|willSet|__(?:COLUMN__|FILE__|FUNCTION__|LINE__))\\b"))), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("\\b(?:[\\d_]+(?:\\.[\\de_]+)?|0x[a-f0-9_]+(?:\\.[a-f0-9p_]+)?|0b[01_]+|0o[0-7_]+)\\b", 2))));
        List<C35258i.f> listMo140282a = aVarM140292e.mo140282a();
        listMo140282a.add(C35258i.m140316m("constant", C35258i.m140310g(Pattern.compile("\\b(?:nil|[A-Z_]{2,}|k[A-Z][A-Za-z_]+)\\b"))));
        listMo140282a.add(C35258i.m140316m("atrule", C35258i.m140310g(Pattern.compile("@\\b(?:IB(?:Outlet|Designable|Action|Inspectable)|class_protocol|exported|noreturn|NS(?:Copying|Managed)|objc|UIApplicationMain|auto_closure)\\b"))));
        listMo140282a.add(C35258i.m140316m("builtin", C35258i.m140310g(Pattern.compile("\\b(?:[A-Z]\\S+|abs|advance|alignof(?:Value)?|assert|contains|count(?:Elements)?|debugPrint(?:ln)?|distance|drop(?:First|Last)|dump|enumerate|equal|filter|find|first|getVaList|indices|isEmpty|join|last|lexicographicalCompare|map|max(?:Element)?|min(?:Element)?|numericCast|overlaps|partition|print(?:ln)?|reduce|reflect|reverse|sizeof(?:Value)?|sort(?:ed)?|split|startsWith|stride(?:of(?:Value)?)?|suffix|swap|toDebugString|toString|transcode|underestimateCount|unsafeBitCast|with(?:ExtendedLifetime|Unsafe(?:MutablePointers?|Pointers?)|VaList))\\b"))));
        C35258i.f fVarM140294g = AbstractC35256g.m140294g(aVarM140292e, "string/interpolation");
        C35258i.a aVarM140293f = fVarM140294g != null ? AbstractC35256g.m140293f(fVarM140294g) : null;
        if (aVarM140293f != null) {
            aVarM140293f.mo140282a().addAll(aVarM140292e.mo140282a());
        }
        return aVarM140292e;
    }
}
