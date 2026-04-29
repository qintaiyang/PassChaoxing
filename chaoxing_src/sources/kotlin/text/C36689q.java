package kotlin.text;

import j50.C35071n;
import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.collections.AbstractC35343b;
import kotlin.collections.AbstractC35368d;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36689q;
import kotlin.text.InterfaceC36687p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36689q implements InterfaceC36687p {

    /* renamed from: a */
    @NotNull
    public final Matcher f136520a;

    /* renamed from: b */
    @NotNull
    public final CharSequence f136521b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36683n f136522c;

    /* renamed from: d */
    @Nullable
    public List<String> f136523d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.q$a */
    public static final class a extends AbstractC35368d<String> {
        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return contains((String) obj);
            }
            return false;
        }

        public a() {
        }

        public /* bridge */ boolean contains(String str) {
            return super.contains((Object) str);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String get(int i11) {
            String strGroup = C36689q.this.m150287e().group(i11);
            return strGroup == null ? "" : strGroup;
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return C36689q.this.m150287e().groupCount() + 1;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return m150289h((String) obj);
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return m150290i((String) obj);
            }
            return -1;
        }

        /* renamed from: h */
        public /* bridge */ int m150289h(String str) {
            return super.indexOf(str);
        }

        /* renamed from: i */
        public /* bridge */ int m150290i(String str) {
            return super.lastIndexOf(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.q$b */
    public static final class b extends AbstractC35343b<C36681m> implements InterfaceC36685o {
        @Override // kotlin.text.InterfaceC36683n
        public C36681m get(int i11) {
            C41568l c41568lM150486j = C36695t.m150486j(C36689q.this.m150287e(), i11);
            if (c41568lM150486j.getStart().intValue() < 0) {
                return null;
            }
            String strGroup = C36689q.this.m150287e().group(i11);
            C35645f0.m144275o(strGroup, "group(...)");
            return new C36681m(strGroup, c41568lM150486j);
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        public b() {
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof C36681m) {
                return m150293h((C36681m) obj);
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC35343b
        public int getSize() {
            return C36689q.this.m150287e().groupCount() + 1;
        }

        /* renamed from: i */
        public static final C36681m m150292i(b bVar, int i11) {
            return bVar.get(i11);
        }

        /* renamed from: h */
        public /* bridge */ boolean m150293h(C36681m c36681m) {
            return super.contains(c36681m);
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.lang.Iterable
        public Iterator<C36681m> iterator() {
            return SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(C35381h0.m142536K(this)), new InterfaceC39210l() { // from class: kotlin.text.r
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return C36689q.b.m150292i(this.f136527a, ((Integer) obj).intValue());
                }
            }).iterator();
        }

        @Override // kotlin.text.InterfaceC36685o
        public C36681m get(String name) {
            C35645f0.m144276p(name, "name");
            return C35071n.f132556a.mo139111c(C36689q.this.m150287e(), name);
        }
    }

    public C36689q(@NotNull Matcher matcher, @NotNull CharSequence input) {
        C35645f0.m144276p(matcher, "matcher");
        C35645f0.m144276p(input, "input");
        this.f136520a = matcher;
        this.f136521b = input;
        this.f136522c = new b();
    }

    @Override // kotlin.text.InterfaceC36687p
    @NotNull
    /* renamed from: b */
    public InterfaceC36683n mo150271b() {
        return this.f136522c;
    }

    @Override // kotlin.text.InterfaceC36687p
    @NotNull
    /* renamed from: c */
    public List<String> mo150272c() {
        if (this.f136523d == null) {
            this.f136523d = new a();
        }
        List<String> list = this.f136523d;
        C35645f0.m144273m(list);
        return list;
    }

    /* renamed from: e */
    public final MatchResult m150287e() {
        return this.f136520a;
    }

    @Override // kotlin.text.InterfaceC36687p
    @NotNull
    /* renamed from: a */
    public InterfaceC36687p.b mo150270a() {
        return InterfaceC36687p.a.m150273a(this);
    }

    @Override // kotlin.text.InterfaceC36687p
    @NotNull
    public C41568l getRange() {
        return C36695t.m150485i(m150287e());
    }

    @Override // kotlin.text.InterfaceC36687p
    @NotNull
    public String getValue() {
        String strGroup = m150287e().group();
        C35645f0.m144275o(strGroup, "group(...)");
        return strGroup;
    }

    @Override // kotlin.text.InterfaceC36687p
    @Nullable
    public InterfaceC36687p next() {
        int i11;
        int iEnd = m150287e().end();
        if (m150287e().end() == m150287e().start()) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        int i12 = iEnd + i11;
        if (i12 <= this.f136521b.length()) {
            Matcher matcher = this.f136520a.pattern().matcher(this.f136521b);
            C35645f0.m144275o(matcher, "matcher(...)");
            return C36695t.m150482f(matcher, i12, this.f136521b);
        }
        return null;
    }
}
