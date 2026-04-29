package kotlin.text;

import h50.C33553k;
import h50.InterfaceC33546d;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;
import kotlin.InterfaceC36762y0;
import kotlin.collections.C35378g0;
import kotlin.collections.C35396m0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.AbstractC36629o;
import kotlin.sequences.C36633q;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/Regex\n+ 2 Regex.kt\nkotlin/text/RegexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,404:1\n24#2,3:405\n1#3:408\n*S KotlinDebug\n*F\n+ 1 Regex.kt\nkotlin/text/Regex\n*L\n105#1:405,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Regex implements Serializable {

    @NotNull
    public static final C36653a Companion = new C36653a(null);

    @Nullable
    private Set<? extends RegexOption> _options;

    @NotNull
    private final Pattern nativePattern;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Serialized implements Serializable {

        @NotNull
        public static final C36652a Companion = new C36652a(null);
        private static final long serialVersionUID = 0;
        private final int flags;

        @NotNull
        private final String pattern;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.text.Regex$Serialized$a */
        public static final class C36652a {
            public /* synthetic */ C36652a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C36652a() {
            }
        }

        public Serialized(@NotNull String pattern, int i11) {
            C35645f0.m144276p(pattern, "pattern");
            this.pattern = pattern;
            this.flags = i11;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.pattern, this.flags);
            C35645f0.m144275o(patternCompile, "compile(...)");
            return new Regex(patternCompile);
        }

        public final int getFlags() {
            return this.flags;
        }

        @NotNull
        public final String getPattern() {
            return this.pattern;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.Regex$a */
    public static final class C36653a {
        public /* synthetic */ C36653a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36653a() {
        }

        /* renamed from: b */
        public final int m149699b(int i11) {
            return (i11 & 2) != 0 ? i11 | 64 : i11;
        }

        @NotNull
        /* renamed from: c */
        public final String m149700c(@NotNull String literal) {
            C35645f0.m144276p(literal, "literal");
            String strQuote = Pattern.quote(literal);
            C35645f0.m144275o(strQuote, "quote(...)");
            return strQuote;
        }

        @NotNull
        /* renamed from: d */
        public final String m149701d(@NotNull String literal) {
            C35645f0.m144276p(literal, "literal");
            String strQuoteReplacement = Matcher.quoteReplacement(literal);
            C35645f0.m144275o(strQuoteReplacement, "quoteReplacement(...)");
            return strQuoteReplacement;
        }

        @NotNull
        /* renamed from: e */
        public final Regex m149702e(@NotNull String literal) {
            C35645f0.m144276p(literal, "literal");
            return new Regex(literal, RegexOption.LITERAL);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt$fromInt$1$1\n*L\n1#1,404:1\n*E\n"})
    /* renamed from: kotlin.text.Regex$b */
    public static final class C36654b implements InterfaceC39210l<RegexOption, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ int f136433a;

        public C36654b(int i11) {
            this.f136433a = i11;
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(RegexOption regexOption) {
            RegexOption regexOption2 = regexOption;
            return Boolean.valueOf((this.f136433a & regexOption2.getMask()) == regexOption2.getValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.Regex$findAll$2 */
    public static final /* synthetic */ class C366552 extends FunctionReferenceImpl implements InterfaceC39210l<InterfaceC36687p, InterfaceC36687p> {
        public static final C366552 INSTANCE = new C366552();

        public C366552() {
            super(1, InterfaceC36687p.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // q50.InterfaceC39210l
        public final InterfaceC36687p invoke(InterfaceC36687p p02) {
            C35645f0.m144276p(p02, "p0");
            return p02.next();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlin.text.Regex$splitToSequence$1", m135786f = "Regex.kt", m135787i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, m135788l = {280, 288, 292}, m135789m = "invokeSuspend", m135790n = {"$this$sequence", "matcher", "$this$sequence", "matcher", "nextStart", "splitCount", "$this$sequence", "matcher", "nextStart", "splitCount"}, m135791s = {"L$0", "L$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
    /* renamed from: kotlin.text.Regex$splitToSequence$1 */
    public static final class C366561 extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super String>, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $limit;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C366561(CharSequence charSequence, int i11, InterfaceC35446e<? super C366561> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$input = charSequence;
            this.$limit = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            C366561 c366561 = Regex.this.new C366561(this.$input, this.$limit, interfaceC35446e);
            c366561.L$0 = obj;
            return c366561;
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(AbstractC36629o<? super String> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C366561) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00b0, code lost:
        
            if (r0.mo149569a(r4, r10) != r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00ce, code lost:
        
            if (r0.mo149569a(r2, r10) == r1) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0076 -> B:22:0x0077). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i11;
            Matcher matcher;
            int i12;
            String string;
            AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
            Object objM143544l = C35460b.m143544l();
            int i13 = this.label;
            if (i13 == 0) {
                C35328a1.m140697n(obj);
                Matcher matcher2 = Regex.this.nativePattern.matcher(this.$input);
                if (this.$limit != 1 && matcher2.find()) {
                    i11 = 0;
                    matcher = matcher2;
                    i12 = 0;
                    string = this.$input.subSequence(i11, matcher.start()).toString();
                    this.L$0 = abstractC36629o;
                    this.L$1 = matcher;
                    this.I$0 = i11;
                    this.I$1 = i12;
                    this.label = 2;
                    if (abstractC36629o.mo149569a(string, this) != objM143544l) {
                    }
                    return objM143544l;
                }
                String string2 = this.$input.toString();
                this.L$0 = C33553k.m135813a(abstractC36629o);
                this.L$1 = C33553k.m135813a(matcher2);
                this.label = 1;
            } else if (i13 == 1) {
                C35328a1.m140697n(obj);
            } else {
                if (i13 != 2) {
                    if (i13 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C35328a1.m140697n(obj);
                    return C35487h2.f133515a;
                }
                int i14 = this.I$1;
                matcher = (Matcher) this.L$1;
                C35328a1.m140697n(obj);
                int iEnd = matcher.end();
                int i15 = i14 + 1;
                if (i15 == this.$limit - 1 && matcher.find()) {
                    i11 = iEnd;
                    i12 = i15;
                    string = this.$input.subSequence(i11, matcher.start()).toString();
                    this.L$0 = abstractC36629o;
                    this.L$1 = matcher;
                    this.I$0 = i11;
                    this.I$1 = i12;
                    this.label = 2;
                    if (abstractC36629o.mo149569a(string, this) != objM143544l) {
                        i14 = i12;
                        int iEnd2 = matcher.end();
                        int i152 = i14 + 1;
                        if (i152 == this.$limit - 1) {
                        }
                        CharSequence charSequence = this.$input;
                        String string3 = charSequence.subSequence(iEnd2, charSequence.length()).toString();
                        this.L$0 = C33553k.m135813a(abstractC36629o);
                        this.L$1 = C33553k.m135813a(matcher);
                        this.I$0 = iEnd2;
                        this.I$1 = i152;
                        this.label = 3;
                    }
                    return objM143544l;
                }
                CharSequence charSequence2 = this.$input;
                String string32 = charSequence2.subSequence(iEnd2, charSequence2.length()).toString();
                this.L$0 = C33553k.m135813a(abstractC36629o);
                this.L$1 = C33553k.m135813a(matcher);
                this.I$0 = iEnd2;
                this.I$1 = i152;
                this.label = 3;
            }
            return C35487h2.f133515a;
        }
    }

    @InterfaceC36762y0
    public Regex(@NotNull Pattern nativePattern) {
        C35645f0.m144276p(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    @NotNull
    public final String replace(@NotNull CharSequence input, @NotNull String replacement) {
        C35645f0.m144276p(input, "input");
        C35645f0.m144276p(replacement, "replacement");
        String strReplaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        C35645f0.m144275o(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public static /* synthetic */ InterfaceC36687p find$default(Regex regex, CharSequence charSequence, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return regex.find(charSequence, i11);
    }

    public static /* synthetic */ InterfaceC36625m findAll$default(Regex regex, CharSequence charSequence, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return regex.findAll(charSequence, i11);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    public static /* synthetic */ List split$default(Regex regex, CharSequence charSequence, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return regex.split(charSequence, i11);
    }

    public static /* synthetic */ InterfaceC36625m splitToSequence$default(Regex regex, CharSequence charSequence, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return regex.splitToSequence(charSequence, i11);
    }

    private final Object writeReplace() {
        String strPattern = this.nativePattern.pattern();
        C35645f0.m144275o(strPattern, "pattern(...)");
        return new Serialized(strPattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(@NotNull CharSequence input) {
        C35645f0.m144276p(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    @Nullable
    public final InterfaceC36687p find(@NotNull CharSequence input, int i11) {
        C35645f0.m144276p(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        C35645f0.m144275o(matcher, "matcher(...)");
        return C36695t.m150482f(matcher, i11, input);
    }

    @NotNull
    public final InterfaceC36625m<InterfaceC36687p> findAll(@NotNull final CharSequence input, final int i11) {
        C35645f0.m144276p(input, "input");
        if (i11 >= 0 && i11 <= input.length()) {
            return SequencesKt__SequencesKt.m149295v(new InterfaceC39199a() { // from class: kotlin.text.s
                @Override // q50.InterfaceC39199a
                public final Object invoke() {
                    return this.f136531a.find(input, i11);
                }
            }, C366552.INSTANCE);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i11 + ", input length: " + input.length());
    }

    @NotNull
    public final Set<RegexOption> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        int iFlags = this.nativePattern.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(RegexOption.class);
        C35645f0.m144273m(enumSetAllOf);
        C35396m0.m142722S0(enumSetAllOf, new C36654b(iFlags));
        Set<RegexOption> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        C35645f0.m144275o(setUnmodifiableSet, "unmodifiableSet(...)");
        this._options = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @NotNull
    public final String getPattern() {
        String strPattern = this.nativePattern.pattern();
        C35645f0.m144275o(strPattern, "pattern(...)");
        return strPattern;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @Nullable
    public final InterfaceC36687p matchAt(@NotNull CharSequence input, int i11) {
        C35645f0.m144276p(input, "input");
        Matcher matcherRegion = this.nativePattern.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i11, input.length());
        if (!matcherRegion.lookingAt()) {
            return null;
        }
        C35645f0.m144273m(matcherRegion);
        return new C36689q(matcherRegion, input);
    }

    @Nullable
    public final InterfaceC36687p matchEntire(@NotNull CharSequence input) {
        C35645f0.m144276p(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        C35645f0.m144275o(matcher, "matcher(...)");
        return C36695t.m150484h(matcher, input);
    }

    public final boolean matches(@NotNull CharSequence input) {
        C35645f0.m144276p(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    public final boolean matchesAt(@NotNull CharSequence input, int i11) {
        C35645f0.m144276p(input, "input");
        return this.nativePattern.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i11, input.length()).lookingAt();
    }

    @NotNull
    public final String replace(@NotNull CharSequence input, @NotNull InterfaceC39210l<? super InterfaceC36687p, ? extends CharSequence> transform) {
        C35645f0.m144276p(input, "input");
        C35645f0.m144276p(transform, "transform");
        int iIntValue = 0;
        InterfaceC36687p interfaceC36687pFind$default = find$default(this, input, 0, 2, null);
        if (interfaceC36687pFind$default == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            sb2.append(input, iIntValue, interfaceC36687pFind$default.getRange().getStart().intValue());
            sb2.append(transform.invoke(interfaceC36687pFind$default));
            iIntValue = interfaceC36687pFind$default.getRange().getEndInclusive().intValue() + 1;
            interfaceC36687pFind$default = interfaceC36687pFind$default.next();
            if (iIntValue >= length) {
                break;
            }
        } while (interfaceC36687pFind$default != null);
        if (iIntValue < length) {
            sb2.append(input, iIntValue, length);
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @NotNull
    public final String replaceFirst(@NotNull CharSequence input, @NotNull String replacement) {
        C35645f0.m144276p(input, "input");
        C35645f0.m144276p(replacement, "replacement");
        String strReplaceFirst = this.nativePattern.matcher(input).replaceFirst(replacement);
        C35645f0.m144275o(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    @NotNull
    public final List<String> split(@NotNull CharSequence input, int i11) {
        C35645f0.m144276p(input, "input");
        C36680l0.m150187h5(i11);
        Matcher matcher = this.nativePattern.matcher(input);
        if (i11 == 1 || !matcher.find()) {
            return C35378g0.m142517l(input.toString());
        }
        ArrayList arrayList = new ArrayList(i11 > 0 ? C41577u.m168251B(i11, 10) : 10);
        int i12 = i11 - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i12 >= 0 && arrayList.size() == i12) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.6")
    @NotNull
    public final InterfaceC36625m<String> splitToSequence(@NotNull CharSequence input, int i11) {
        C35645f0.m144276p(input, "input");
        C36680l0.m150187h5(i11);
        return C36633q.m149599b(new C366561(input, i11, null));
    }

    @NotNull
    public final Pattern toPattern() {
        return this.nativePattern;
    }

    @NotNull
    public String toString() {
        String string = this.nativePattern.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(@NotNull String pattern) {
        C35645f0.m144276p(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        C35645f0.m144275o(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(@NotNull String pattern, @NotNull RegexOption option) {
        C35645f0.m144276p(pattern, "pattern");
        C35645f0.m144276p(option, "option");
        Pattern patternCompile = Pattern.compile(pattern, Companion.m149699b(option.getValue()));
        C35645f0.m144275o(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(@NotNull String pattern, @NotNull Set<? extends RegexOption> options) {
        C35645f0.m144276p(pattern, "pattern");
        C35645f0.m144276p(options, "options");
        Pattern patternCompile = Pattern.compile(pattern, Companion.m149699b(C36695t.m150487k(options)));
        C35645f0.m144275o(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
