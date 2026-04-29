package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.xiaomi.mipush.sdk.Constants;
import java.util.regex.Pattern;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37645o {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154705a(@NonNull C35258i c35258i) {
        return C35258i.m140307c("json", C35258i.m140316m("property", C35258i.m140310g(Pattern.compile("\"(?:\\\\.|[^\\\\\"\\r\\n])*\"(?=\\s*:)", 2))), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("\"(?:\\\\.|[^\\\\\"\\r\\n])*\"(?!\\s*:)"), false, true)), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("\\b0x[\\dA-Fa-f]+\\b|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:[Ee][+-]?\\d+)?"))), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("[{}\\[\\]);,]"))), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile(Constants.COLON_SEPARATOR))), C35258i.m140316m(TypedValues.Custom.S_BOOLEAN, C35258i.m140310g(Pattern.compile("\\b(?:true|false)\\b", 2))), C35258i.m140316m("null", C35258i.m140310g(Pattern.compile("\\bnull\\b", 2))));
    }
}
