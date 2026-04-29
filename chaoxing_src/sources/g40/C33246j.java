package g40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.commonmark.internal.Bracket;
import org.commonmark.internal.Delimiter;
import org.commonmark.internal.inline.AsteriskDelimiterProcessor;
import org.commonmark.internal.inline.UnderscoreDelimiterProcessor;
import org.commonmark.internal.util.Escaping;
import org.commonmark.internal.util.LinkScanner;
import org.commonmark.node.LinkReferenceDefinition;
import org.commonmark.node.Node;
import org.commonmark.node.Text;
import org.commonmark.parser.InlineParser;
import org.commonmark.parser.InlineParserContext;
import org.commonmark.parser.InlineParserFactory;
import org.commonmark.parser.delimiter.DelimiterProcessor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33246j implements InlineParser, InterfaceC33247k {

    /* renamed from: k */
    public static final String f127671k = "!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~";

    /* renamed from: l */
    public static final Pattern f127672l = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");

    /* renamed from: m */
    public static final Pattern f127673m = Pattern.compile("^ *(?:\n *)?");

    /* renamed from: n */
    public static final Pattern f127674n = Pattern.compile("^[\\p{Zs}\t\r\n\f]");

    /* renamed from: o */
    public static final Pattern f127675o = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");

    /* renamed from: p */
    public static final Pattern f127676p = Pattern.compile("\\s+");

    /* renamed from: a */
    public final InlineParserContext f127677a;

    /* renamed from: b */
    public final boolean f127678b;

    /* renamed from: c */
    public final BitSet f127679c;

    /* renamed from: d */
    public final Map<Character, List<AbstractC33245i>> f127680d;

    /* renamed from: e */
    public final Map<Character, DelimiterProcessor> f127681e;

    /* renamed from: f */
    public Node f127682f;

    /* renamed from: g */
    public String f127683g;

    /* renamed from: h */
    public int f127684h;

    /* renamed from: i */
    public Delimiter f127685i;

    /* renamed from: j */
    public Bracket f127686j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g40.j$b */
    public interface b {
        @NonNull
        /* renamed from: a */
        b mo134967a(boolean z11);

        @NonNull
        /* renamed from: b */
        b mo134968b(@NonNull DelimiterProcessor delimiterProcessor);

        @NonNull
        InlineParserFactory build();

        @NonNull
        /* renamed from: d */
        b mo134969d(@NonNull AbstractC33245i abstractC33245i);

        @NonNull
        /* renamed from: e */
        b mo134970e(@NonNull Class<? extends AbstractC33245i> cls);

        @NonNull
        /* renamed from: f */
        b mo134971f(@NonNull Class<? extends DelimiterProcessor> cls);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g40.j$c */
    public static class c implements b, d {

        /* renamed from: a */
        public final List<AbstractC33245i> f127690a = new ArrayList(3);

        /* renamed from: b */
        public final List<DelimiterProcessor> f127691b = new ArrayList(3);

        /* renamed from: c */
        public boolean f127692c;

        @Override // g40.C33246j.d
        @NonNull
        /* renamed from: c */
        public b mo134972c() {
            this.f127692c = true;
            this.f127690a.addAll(Arrays.asList(new C33237a(), new C33238b(), new C33239c(), new C33240d(), new C33241e(), new C33242f(), new C33243g(), new C33249m(), new C33250n()));
            this.f127691b.addAll(Arrays.asList(new AsteriskDelimiterProcessor(), new UnderscoreDelimiterProcessor()));
            return this;
        }

        @Override // g40.C33246j.b
        @NonNull
        /* renamed from: a */
        public b mo134967a(boolean z11) {
            this.f127692c = z11;
            return this;
        }

        @Override // g40.C33246j.b
        @NonNull
        /* renamed from: b */
        public b mo134968b(@NonNull DelimiterProcessor delimiterProcessor) {
            this.f127691b.add(delimiterProcessor);
            return this;
        }

        @Override // g40.C33246j.b
        @NonNull
        public InlineParserFactory build() {
            return new e(this.f127692c, this.f127690a, this.f127691b);
        }

        @Override // g40.C33246j.b
        @NonNull
        /* renamed from: d */
        public b mo134969d(@NonNull AbstractC33245i abstractC33245i) {
            this.f127690a.add(abstractC33245i);
            return this;
        }

        @Override // g40.C33246j.b
        @NonNull
        /* renamed from: e */
        public b mo134970e(@NonNull Class<? extends AbstractC33245i> cls) {
            int size = this.f127690a.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (cls.equals(this.f127690a.get(i11).getClass())) {
                    this.f127690a.remove(i11);
                    return this;
                }
            }
            return this;
        }

        @Override // g40.C33246j.b
        @NonNull
        /* renamed from: f */
        public b mo134971f(@NonNull Class<? extends DelimiterProcessor> cls) {
            int size = this.f127691b.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (cls.equals(this.f127691b.get(i11).getClass())) {
                    this.f127691b.remove(i11);
                    return this;
                }
            }
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g40.j$d */
    public interface d extends b {
        @NonNull
        /* renamed from: c */
        b mo134972c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g40.j$a */
    public static class a {

        /* renamed from: a */
        public final int f127687a;

        /* renamed from: b */
        public final boolean f127688b;

        /* renamed from: c */
        public final boolean f127689c;

        public a(int i11, boolean z11, boolean z12) {
            this.f127687a = i11;
            this.f127689c = z11;
            this.f127688b = z12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g40.j$e */
    public static class e implements InlineParserFactory {

        /* renamed from: a */
        public final boolean f127693a;

        /* renamed from: b */
        public final List<AbstractC33245i> f127694b;

        /* renamed from: c */
        public final List<DelimiterProcessor> f127695c;

        public e(boolean z11, @NonNull List<AbstractC33245i> list, @NonNull List<DelimiterProcessor> list2) {
            this.f127693a = z11;
            this.f127694b = list;
            this.f127695c = list2;
        }

        @Override // org.commonmark.parser.InlineParserFactory
        public InlineParser create(InlineParserContext inlineParserContext) {
            int size;
            List arrayList;
            List<DelimiterProcessor> customDelimiterProcessors = inlineParserContext.getCustomDelimiterProcessors();
            if (customDelimiterProcessors != null) {
                size = customDelimiterProcessors.size();
            } else {
                size = 0;
            }
            if (size > 0) {
                arrayList = new ArrayList(size + this.f127695c.size());
                arrayList.addAll(this.f127695c);
                arrayList.addAll(customDelimiterProcessors);
            } else {
                arrayList = this.f127695c;
            }
            return new C33246j(inlineParserContext, this.f127693a, this.f127694b, arrayList);
        }
    }

    /* renamed from: A */
    private void m134939A(String str) {
        this.f127683g = str;
        this.f127684h = 0;
        this.f127685i = null;
        this.f127686j = null;
    }

    /* renamed from: o */
    private static Map<Character, DelimiterProcessor> m134942o(List<DelimiterProcessor> list) {
        HashMap map = new HashMap();
        m134941n(list, map);
        return map;
    }

    @NonNull
    /* renamed from: p */
    public static Map<Character, List<AbstractC33245i>> m134943p(@NonNull List<AbstractC33245i> list) {
        HashMap map = new HashMap(list.size());
        for (AbstractC33245i abstractC33245i : list) {
            char cMo134918o = abstractC33245i.mo134918o();
            List arrayList = (List) map.get(Character.valueOf(cMo134918o));
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                map.put(Character.valueOf(cMo134918o), arrayList);
            }
            arrayList.add(abstractC33245i);
        }
        return map;
    }

    @NonNull
    /* renamed from: q */
    public static BitSet m134944q(Set<Character> set, Set<Character> set2) {
        BitSet bitSet = new BitSet();
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(it.next().charValue());
        }
        Iterator<Character> it2 = set2.iterator();
        while (it2.hasNext()) {
            bitSet.set(it2.next().charValue());
        }
        return bitSet;
    }

    @NonNull
    /* renamed from: r */
    public static b m134945r() {
        return new c().mo134972c();
    }

    @NonNull
    /* renamed from: s */
    public static d m134946s() {
        return new c();
    }

    /* renamed from: B */
    public final a m134947B(DelimiterProcessor delimiterProcessor, char c11) {
        boolean z11;
        int i11 = this.f127684h;
        boolean z12 = false;
        int i12 = 0;
        while (peek() == c11) {
            i12++;
            this.f127684h++;
        }
        if (i12 < delimiterProcessor.getMinLength()) {
            this.f127684h = i11;
            return null;
        }
        String strSubstring = i11 == 0 ? "\n" : this.f127683g.substring(i11 - 1, i11);
        char cPeek = peek();
        String strValueOf = cPeek != 0 ? String.valueOf(cPeek) : "\n";
        Pattern pattern = f127672l;
        boolean zMatches = pattern.matcher(strSubstring).matches();
        Pattern pattern2 = f127674n;
        boolean zMatches2 = pattern2.matcher(strSubstring).matches();
        boolean zMatches3 = pattern.matcher(strValueOf).matches();
        boolean zMatches4 = pattern2.matcher(strValueOf).matches();
        boolean z13 = !zMatches4 && (!zMatches3 || zMatches2 || zMatches);
        boolean z14 = !zMatches2 && (!zMatches || zMatches4 || zMatches3);
        if (c11 == '_') {
            z11 = z13 && (!z14 || zMatches);
            if (z14 && (!z13 || zMatches3)) {
                z12 = true;
            }
        } else {
            boolean z15 = z13 && c11 == delimiterProcessor.getOpeningCharacter();
            if (z14 && c11 == delimiterProcessor.getClosingCharacter()) {
                z12 = true;
            }
            z11 = z15;
        }
        this.f127684h = i11;
        return new a(i12, z11, z12);
    }

    @Override // g40.InterfaceC33247k
    /* renamed from: a */
    public void mo134948a(Delimiter delimiter) {
        boolean z11;
        HashMap map = new HashMap();
        Delimiter delimiter2 = this.f127685i;
        while (delimiter2 != null) {
            Delimiter delimiter3 = delimiter2.previous;
            if (delimiter3 == delimiter) {
                break;
            } else {
                delimiter2 = delimiter3;
            }
        }
        while (delimiter2 != null) {
            char c11 = delimiter2.delimiterChar;
            DelimiterProcessor delimiterProcessor = this.f127681e.get(Character.valueOf(c11));
            if (!delimiter2.canClose() || delimiterProcessor == null) {
                delimiter2 = delimiter2.next;
            } else {
                char openingCharacter = delimiterProcessor.getOpeningCharacter();
                Delimiter delimiter4 = delimiter2.previous;
                int delimiterUse = 0;
                boolean z12 = false;
                while (delimiter4 != null && delimiter4 != delimiter && delimiter4 != map.get(Character.valueOf(c11))) {
                    if (delimiter4.canOpen && delimiter4.delimiterChar == openingCharacter) {
                        delimiterUse = delimiterProcessor.getDelimiterUse(delimiter4, delimiter2);
                        z12 = true;
                        if (delimiterUse > 0) {
                            z11 = true;
                            break;
                        }
                    }
                    delimiter4 = delimiter4.previous;
                }
                z11 = z12;
                z12 = false;
                if (z12) {
                    Text text = delimiter4.node;
                    Text text2 = delimiter2.node;
                    delimiter4.length -= delimiterUse;
                    delimiter2.length -= delimiterUse;
                    text.setLiteral(text.getLiteral().substring(0, text.getLiteral().length() - delimiterUse));
                    text2.setLiteral(text2.getLiteral().substring(0, text2.getLiteral().length() - delimiterUse));
                    m134966z(delimiter4, delimiter2);
                    AbstractC33244h.m134921c(text, text2);
                    delimiterProcessor.process(text, text2, delimiterUse);
                    if (delimiter4.length == 0) {
                        m134964x(delimiter4);
                    }
                    if (delimiter2.length == 0) {
                        Delimiter delimiter5 = delimiter2.next;
                        m134964x(delimiter2);
                        delimiter2 = delimiter5;
                    }
                } else {
                    if (!z11) {
                        map.put(Character.valueOf(c11), delimiter2.previous);
                        if (!delimiter2.canOpen) {
                            m134965y(delimiter2);
                        }
                    }
                    delimiter2 = delimiter2.next;
                }
            }
        }
        while (true) {
            Delimiter delimiter6 = this.f127685i;
            if (delimiter6 == null || delimiter6 == delimiter) {
                return;
            } else {
                m134965y(delimiter6);
            }
        }
    }

    @Override // g40.InterfaceC33247k
    @Nullable
    /* renamed from: b */
    public String mo134949b(@NonNull Pattern pattern) {
        if (this.f127684h >= this.f127683g.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.f127683g);
        matcher.region(this.f127684h, this.f127683g.length());
        if (!matcher.find()) {
            return null;
        }
        this.f127684h = matcher.end();
        return matcher.group();
    }

    @Override // g40.InterfaceC33247k
    @NonNull
    public Node block() {
        return this.f127682f;
    }

    @Override // g40.InterfaceC33247k
    /* renamed from: c */
    public void mo134950c() {
        mo134949b(f127673m);
    }

    @Override // g40.InterfaceC33247k
    /* renamed from: d */
    public void mo134951d(Bracket bracket) {
        Bracket bracket2 = this.f127686j;
        if (bracket2 != null) {
            bracket2.bracketAfter = true;
        }
        this.f127686j = bracket;
    }

    @Override // g40.InterfaceC33247k
    /* renamed from: e */
    public Bracket mo134952e() {
        return this.f127686j;
    }

    @Override // g40.InterfaceC33247k
    @Nullable
    /* renamed from: f */
    public String mo134953f() {
        int iScanLinkTitle = LinkScanner.scanLinkTitle(this.f127683g, this.f127684h);
        if (iScanLinkTitle == -1) {
            return null;
        }
        String strSubstring = this.f127683g.substring(this.f127684h + 1, iScanLinkTitle - 1);
        this.f127684h = iScanLinkTitle;
        return Escaping.unescapeString(strSubstring);
    }

    @Override // g40.InterfaceC33247k
    @Nullable
    /* renamed from: g */
    public String mo134954g() {
        int iScanLinkDestination = LinkScanner.scanLinkDestination(this.f127683g, this.f127684h);
        if (iScanLinkDestination == -1) {
            return null;
        }
        String strSubstring = peek() == '<' ? this.f127683g.substring(this.f127684h + 1, iScanLinkDestination - 1) : this.f127683g.substring(this.f127684h, iScanLinkDestination);
        this.f127684h = iScanLinkDestination;
        return Escaping.unescapeString(strSubstring);
    }

    @Override // g40.InterfaceC33247k
    @Nullable
    public LinkReferenceDefinition getLinkReferenceDefinition(String str) {
        if (this.f127678b) {
            return this.f127677a.getLinkReferenceDefinition(str);
        }
        return null;
    }

    @Override // g40.InterfaceC33247k
    @NonNull
    /* renamed from: h */
    public String mo134955h() {
        return this.f127683g;
    }

    @Override // g40.InterfaceC33247k
    /* renamed from: i */
    public int mo134956i() {
        if (this.f127684h < this.f127683g.length() && this.f127683g.charAt(this.f127684h) == '[') {
            int i11 = this.f127684h + 1;
            int iScanLinkLabelContent = LinkScanner.scanLinkLabelContent(this.f127683g, i11);
            int i12 = iScanLinkLabelContent - i11;
            if (iScanLinkLabelContent != -1 && i12 <= 999 && iScanLinkLabelContent < this.f127683g.length() && this.f127683g.charAt(iScanLinkLabelContent) == ']') {
                this.f127684h = iScanLinkLabelContent + 1;
                return i12 + 2;
            }
        }
        return 0;
    }

    @Override // g40.InterfaceC33247k
    public int index() {
        return this.f127684h;
    }

    @Override // g40.InterfaceC33247k
    /* renamed from: j */
    public Delimiter mo134957j() {
        return this.f127685i;
    }

    @Override // g40.InterfaceC33247k
    /* renamed from: k */
    public void mo134958k() {
        Bracket bracket = this.f127686j;
        if (bracket != null) {
            this.f127686j = bracket.previous;
        }
    }

    @Override // g40.InterfaceC33247k
    @NonNull
    /* renamed from: l */
    public Text mo134959l(@NonNull String str, int i11, int i12) {
        return new Text(str.substring(i11, i12));
    }

    @Override // g40.InterfaceC33247k
    public char peek() {
        if (this.f127684h < this.f127683g.length()) {
            return this.f127683g.charAt(this.f127684h);
        }
        return (char) 0;
    }

    @Override // g40.InterfaceC33247k
    public void setIndex(int i11) {
        this.f127684h = i11;
    }

    @Override // g40.InterfaceC33247k
    @NonNull
    public Text text(@NonNull String str) {
        return new Text(str);
    }

    /* renamed from: v */
    public final Node m134962v() {
        int i11 = this.f127684h;
        int length = this.f127683g.length();
        while (true) {
            int i12 = this.f127684h;
            if (i12 == length || this.f127679c.get(this.f127683g.charAt(i12))) {
                break;
            }
            this.f127684h++;
        }
        int i13 = this.f127684h;
        if (i11 != i13) {
            return mo134959l(this.f127683g, i11, i13);
        }
        return null;
    }

    /* renamed from: w */
    public final void m134963w(Delimiter delimiter) {
        Delimiter delimiter2 = delimiter.previous;
        if (delimiter2 != null) {
            delimiter2.next = delimiter.next;
        }
        Delimiter delimiter3 = delimiter.next;
        if (delimiter3 == null) {
            this.f127685i = delimiter2;
        } else {
            delimiter3.previous = delimiter2;
        }
    }

    /* renamed from: x */
    public final void m134964x(Delimiter delimiter) {
        delimiter.node.unlink();
        m134963w(delimiter);
    }

    /* renamed from: z */
    public final void m134966z(Delimiter delimiter, Delimiter delimiter2) {
        Delimiter delimiter3 = delimiter2.previous;
        while (delimiter3 != null && delimiter3 != delimiter) {
            Delimiter delimiter4 = delimiter3.previous;
            m134965y(delimiter3);
            delimiter3 = delimiter4;
        }
    }

    public C33246j(@NonNull InlineParserContext inlineParserContext, boolean z11, @NonNull List<AbstractC33245i> list, @NonNull List<DelimiterProcessor> list2) {
        this.f127677a = inlineParserContext;
        this.f127678b = z11;
        Map<Character, List<AbstractC33245i>> mapM134943p = m134943p(list);
        this.f127680d = mapM134943p;
        Map<Character, DelimiterProcessor> mapM134942o = m134942o(list2);
        this.f127681e = mapM134942o;
        this.f127679c = m134944q(mapM134943p.keySet(), mapM134942o.keySet());
    }

    /* renamed from: m */
    public static void m134940m(char c11, DelimiterProcessor delimiterProcessor, Map<Character, DelimiterProcessor> map) {
        if (map.put(Character.valueOf(c11), delimiterProcessor) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c11 + "'");
    }

    /* renamed from: n */
    public static void m134941n(Iterable<DelimiterProcessor> iterable, Map<Character, DelimiterProcessor> map) {
        C33251o c33251o;
        for (DelimiterProcessor delimiterProcessor : iterable) {
            char openingCharacter = delimiterProcessor.getOpeningCharacter();
            char closingCharacter = delimiterProcessor.getClosingCharacter();
            if (openingCharacter == closingCharacter) {
                DelimiterProcessor delimiterProcessor2 = map.get(Character.valueOf(openingCharacter));
                if (delimiterProcessor2 != null && delimiterProcessor2.getOpeningCharacter() == delimiterProcessor2.getClosingCharacter()) {
                    if (delimiterProcessor2 instanceof C33251o) {
                        c33251o = (C33251o) delimiterProcessor2;
                    } else {
                        C33251o c33251o2 = new C33251o(openingCharacter);
                        c33251o2.m134980a(delimiterProcessor2);
                        c33251o = c33251o2;
                    }
                    c33251o.m134980a(delimiterProcessor);
                    map.put(Character.valueOf(openingCharacter), c33251o);
                } else {
                    m134940m(openingCharacter, delimiterProcessor, map);
                }
            } else {
                m134940m(openingCharacter, delimiterProcessor, map);
                m134940m(closingCharacter, delimiterProcessor, map);
            }
        }
    }

    @Override // org.commonmark.parser.InlineParser
    public void parse(String str, Node node) {
        m134939A(str.trim());
        this.f127682f = node;
        while (true) {
            Node nodeM134961u = m134961u();
            if (nodeM134961u != null) {
                node.appendChild(nodeM134961u);
            } else {
                mo134948a(null);
                AbstractC33244h.m134919a(node);
                return;
            }
        }
    }

    @Nullable
    /* renamed from: t */
    public final Node m134960t(DelimiterProcessor delimiterProcessor, char c11) {
        a aVarM134947B = m134947B(delimiterProcessor, c11);
        if (aVarM134947B == null) {
            return null;
        }
        int i11 = aVarM134947B.f127687a;
        int i12 = this.f127684h;
        int i13 = i12 + i11;
        this.f127684h = i13;
        Text textMo134959l = mo134959l(this.f127683g, i12, i13);
        Delimiter delimiter = new Delimiter(textMo134959l, c11, aVarM134947B.f127689c, aVarM134947B.f127688b, this.f127685i);
        this.f127685i = delimiter;
        delimiter.length = i11;
        delimiter.originalLength = i11;
        Delimiter delimiter2 = delimiter.previous;
        if (delimiter2 != null) {
            delimiter2.next = delimiter;
        }
        return textMo134959l;
    }

    @Nullable
    /* renamed from: u */
    public final Node m134961u() {
        List<AbstractC33245i> list;
        boolean z11;
        char cPeek = peek();
        Node nodeM134962v = null;
        if (cPeek == 0) {
            return null;
        }
        if (this.f127686j != null && cPeek == '\\') {
            list = null;
        } else {
            list = this.f127680d.get(Character.valueOf(cPeek));
        }
        if (list != null) {
            int i11 = this.f127684h;
            for (int i12 = 0; i12 < list.size(); i12++) {
                AbstractC33245i abstractC33245i = list.get(i12);
                if (i12 == list.size() - 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                abstractC33245i.m134935n(z11);
                nodeM134962v = abstractC33245i.m134927f(this);
                if (nodeM134962v != null) {
                    break;
                }
                this.f127684h = i11;
            }
        } else {
            DelimiterProcessor delimiterProcessor = this.f127681e.get(Character.valueOf(cPeek));
            if (delimiterProcessor != null) {
                nodeM134962v = m134960t(delimiterProcessor, cPeek);
            } else {
                nodeM134962v = m134962v();
            }
        }
        if (nodeM134962v != null) {
            return nodeM134962v;
        }
        this.f127684h++;
        return text(String.valueOf(cPeek));
    }

    /* renamed from: y */
    public final void m134965y(Delimiter delimiter) {
        m134963w(delimiter);
    }
}
