package m40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37638h {
    @Nullable
    /* renamed from: a */
    public static C35258i.a m154698a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140317a = c35258i.m140317a("css");
        if (aVarM140317a != null) {
            C35258i.f fVarM140294g = AbstractC35256g.m140294g(aVarM140317a, "selector");
            if (fVarM140294g != null) {
                C35258i.c cVarM140314k = C35258i.m140314k(Pattern.compile("[^{}\\s][^{}]*(?=\\s*\\{)"), false, false, null, C35258i.m140307c("inside", C35258i.m140316m("pseudo-element", C35258i.m140310g(Pattern.compile(":(?:after|before|first-letter|first-line|selection)|::[-\\w]+"))), C35258i.m140316m("pseudo-class", C35258i.m140310g(Pattern.compile(":[-\\w]+(?:\\(.*\\))?"))), C35258i.m140316m("class", C35258i.m140310g(Pattern.compile("\\.[-:.\\w]+"))), C35258i.m140316m("id", C35258i.m140310g(Pattern.compile("#[-:.\\w]+"))), C35258i.m140316m("attribute", C35258i.m140310g(Pattern.compile("\\[[^\\]]+\\]")))));
                fVarM140294g.mo140328a().clear();
                fVarM140294g.mo140328a().add(cVarM140314k);
            }
            AbstractC35256g.m140296i(aVarM140317a, "function", C35258i.m140316m("hexcode", C35258i.m140310g(Pattern.compile("#[\\da-f]{3,8}", 2))), C35258i.m140316m("entity", C35258i.m140310g(Pattern.compile("\\\\[\\da-f]{1,8}", 2))), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("[\\d%.]+"))));
        }
        return null;
    }
}
