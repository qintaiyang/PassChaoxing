package kotlin.text;

import androidx.exifinterface.media.ExifInterface;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.collections.C35396m0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import q50.InterfaceC39210l;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,404:1\n1803#2,3:405\n*S KotlinDebug\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n*L\n21#1:405,3\n*E\n"})
/* renamed from: kotlin.text.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36695t {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt$fromInt$1$1\n*L\n1#1,404:1\n*E\n"})
    /* renamed from: kotlin.text.t$a */
    public static final class a<T> implements InterfaceC39210l<T, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ int f136538a;

        public a(int i11) {
            this.f136538a = i11;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Boolean; */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Enum r32) {
            InterfaceC36671h interfaceC36671h = (InterfaceC36671h) r32;
            return Boolean.valueOf((this.f136538a & interfaceC36671h.getMask()) == interfaceC36671h.getValue());
        }
    }

    /* renamed from: g */
    public static final /* synthetic */ <T extends Enum<T> & InterfaceC36671h> Set<T> m150483g(int i11) {
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        EnumSet enumSetAllOf = EnumSet.allOf(Enum.class);
        C35645f0.m144273m(enumSetAllOf);
        C35645f0.m144283w();
        C35396m0.m142722S0(enumSetAllOf, new a(i11));
        Set<T> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        C35645f0.m144275o(setUnmodifiableSet, "unmodifiableSet(...)");
        return setUnmodifiableSet;
    }

    /* renamed from: f */
    public static final InterfaceC36687p m150482f(Matcher matcher, int i11, CharSequence charSequence) {
        if (!matcher.find(i11)) {
            return null;
        }
        return new C36689q(matcher, charSequence);
    }

    /* renamed from: h */
    public static final InterfaceC36687p m150484h(Matcher matcher, CharSequence charSequence) {
        if (!matcher.matches()) {
            return null;
        }
        return new C36689q(matcher, charSequence);
    }

    /* renamed from: i */
    public static final C41568l m150485i(MatchResult matchResult) {
        return C41577u.m168316W1(matchResult.start(), matchResult.end());
    }

    /* renamed from: j */
    public static final C41568l m150486j(MatchResult matchResult, int i11) {
        return C41577u.m168316W1(matchResult.start(i11), matchResult.end(i11));
    }

    /* renamed from: k */
    public static final int m150487k(Iterable<? extends InterfaceC36671h> iterable) {
        Iterator<? extends InterfaceC36671h> it = iterable.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= it.next().getValue();
        }
        return value;
    }
}
