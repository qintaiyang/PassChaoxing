package org.commonmark.internal;

import androidx.core.net.MailTo;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.commonmark.internal.inline.AsteriskDelimiterProcessor;
import org.commonmark.internal.inline.UnderscoreDelimiterProcessor;
import org.commonmark.internal.util.Escaping;
import org.commonmark.internal.util.Html5Entities;
import org.commonmark.internal.util.LinkScanner;
import org.commonmark.internal.util.Parsing;
import org.commonmark.node.Code;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Image;
import org.commonmark.node.Link;
import org.commonmark.node.LinkReferenceDefinition;
import org.commonmark.node.Node;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.Text;
import org.commonmark.parser.InlineParser;
import org.commonmark.parser.InlineParserContext;
import org.commonmark.parser.delimiter.DelimiterProcessor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class InlineParserImpl implements InlineParser {
    private static final String ASCII_PUNCTUATION = "!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~";
    private static final String CDATA = "<!\\[CDATA\\[[\\s\\S]*?\\]\\]>";
    private static final String DECLARATION = "<![A-Z]+\\s+[^>]*>";
    private static final String HTMLCOMMENT = "<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->";
    private static final String HTMLTAG = "(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)";
    private static final String PROCESSINGINSTRUCTION = "[<][?].*?[?][>]";
    private final InlineParserContext context;
    private final BitSet delimiterCharacters;
    private final Map<Character, DelimiterProcessor> delimiterProcessors;
    private int index;
    private String input;
    private Bracket lastBracket;
    private Delimiter lastDelimiter;
    private final BitSet specialCharacters;
    private static final Pattern PUNCTUATION = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    private static final Pattern HTML_TAG = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    private static final Pattern ESCAPABLE = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    private static final Pattern ENTITY_HERE = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    private static final Pattern TICKS = Pattern.compile("`+");
    private static final Pattern TICKS_HERE = Pattern.compile("^`+");
    private static final Pattern EMAIL_AUTOLINK = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    private static final Pattern AUTOLINK = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    private static final Pattern SPNL = Pattern.compile("^ *(?:\n *)?");
    private static final Pattern UNICODE_WHITESPACE_CHAR = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    private static final Pattern WHITESPACE = Pattern.compile("\\s+");
    private static final Pattern FINAL_SPACE = Pattern.compile(" *$");

    private void mergeTextNodesInclusive(Node node, Node node2) {
        Text text = null;
        Text text2 = null;
        int length = 0;
        while (node != null) {
            if (node instanceof Text) {
                text2 = (Text) node;
                if (text == null) {
                    text = text2;
                }
                length += text2.getLiteral().length();
            } else {
                mergeIfNeeded(text, text2, length);
                text = null;
                text2 = null;
                length = 0;
            }
            if (node == node2) {
                break;
            } else {
                node = node.getNext();
            }
        }
        mergeIfNeeded(text, text2, length);
    }

    private Text text(String str, int i11, int i12) {
        return new Text(str.substring(i11, i12));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DelimiterData {
        final boolean canClose;
        final boolean canOpen;
        final int count;

        public DelimiterData(int i11, boolean z11, boolean z12) {
            this.count = i11;
            this.canOpen = z11;
            this.canClose = z12;
        }
    }

    private void addBracket(Bracket bracket) {
        Bracket bracket2 = this.lastBracket;
        if (bracket2 != null) {
            bracket2.bracketAfter = true;
        }
        this.lastBracket = bracket;
    }

    public static BitSet calculateDelimiterCharacters(Set<Character> set) {
        BitSet bitSet = new BitSet();
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(it.next().charValue());
        }
        return bitSet;
    }

    public static Map<Character, DelimiterProcessor> calculateDelimiterProcessors(List<DelimiterProcessor> list) {
        HashMap map = new HashMap();
        addDelimiterProcessors(Arrays.asList(new AsteriskDelimiterProcessor(), new UnderscoreDelimiterProcessor()), map);
        addDelimiterProcessors(list, map);
        return map;
    }

    public static BitSet calculateSpecialCharacters(BitSet bitSet) {
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        return bitSet2;
    }

    private String match(Pattern pattern) {
        if (this.index >= this.input.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.input);
        matcher.region(this.index, this.input.length());
        if (!matcher.find()) {
            return null;
        }
        this.index = matcher.end();
        return matcher.group();
    }

    private void mergeIfNeeded(Text text, Text text2, int i11) {
        if (text == null || text2 == null || text == text2) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(i11);
        sb2.append(text.getLiteral());
        Node next = text.getNext();
        Node next2 = text2.getNext();
        while (next != next2) {
            sb2.append(((Text) next).getLiteral());
            Node next3 = next.getNext();
            next.unlink();
            next = next3;
        }
        text.setLiteral(sb2.toString());
    }

    private void mergeTextNodesBetweenExclusive(Node node, Node node2) {
        if (node == node2 || node.getNext() == node2) {
            return;
        }
        mergeTextNodesInclusive(node.getNext(), node2.getPrevious());
    }

    private Node parseAutolink() {
        String strMatch = match(EMAIL_AUTOLINK);
        if (strMatch != null) {
            String strSubstring = strMatch.substring(1, strMatch.length() - 1);
            Link link = new Link(MailTo.MAILTO_SCHEME + strSubstring, null);
            link.appendChild(new Text(strSubstring));
            return link;
        }
        String strMatch2 = match(AUTOLINK);
        if (strMatch2 == null) {
            return null;
        }
        String strSubstring2 = strMatch2.substring(1, strMatch2.length() - 1);
        Link link2 = new Link(strSubstring2, null);
        link2.appendChild(new Text(strSubstring2));
        return link2;
    }

    private Node parseBackslash() {
        this.index++;
        if (peek() == '\n') {
            HardLineBreak hardLineBreak = new HardLineBreak();
            this.index++;
            return hardLineBreak;
        }
        if (this.index < this.input.length()) {
            Pattern pattern = ESCAPABLE;
            String str = this.input;
            int i11 = this.index;
            if (pattern.matcher(str.substring(i11, i11 + 1)).matches()) {
                String str2 = this.input;
                int i12 = this.index;
                Text text = text(str2, i12, i12 + 1);
                this.index++;
                return text;
            }
        }
        return text("\\");
    }

    private Node parseBackticks() {
        String strMatch;
        String strMatch2 = match(TICKS_HERE);
        if (strMatch2 == null) {
            return null;
        }
        int i11 = this.index;
        do {
            strMatch = match(TICKS);
            if (strMatch == null) {
                this.index = i11;
                return text(strMatch2);
            }
        } while (!strMatch.equals(strMatch2));
        Code code = new Code();
        String strReplace = this.input.substring(i11, this.index - strMatch2.length()).replace('\n', C34207e.f129636e);
        if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && Parsing.hasNonSpace(strReplace)) {
            strReplace = strReplace.substring(1, strReplace.length() - 1);
        }
        code.setLiteral(strReplace);
        return code;
    }

    private Node parseBang() {
        int i11 = this.index;
        this.index = i11 + 1;
        if (peek() != '[') {
            return text("!");
        }
        this.index++;
        Text text = text("![");
        addBracket(Bracket.image(text, i11 + 1, this.lastBracket, this.lastDelimiter));
        return text;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Node parseCloseBracket() {
        String destination;
        String title;
        boolean z11;
        boolean z12 = true;
        int i11 = this.index + 1;
        this.index = i11;
        Bracket bracket = this.lastBracket;
        if (bracket == null) {
            return text("]");
        }
        if (!bracket.allowed) {
            removeLastBracket();
            return text("]");
        }
        String strSubstring = null;
        if (peek() == '(') {
            this.index++;
            spnl();
            destination = parseLinkDestination();
            if (destination != null) {
                spnl();
                Pattern pattern = WHITESPACE;
                String str = this.input;
                int i12 = this.index;
                if (pattern.matcher(str.substring(i12 - 1, i12)).matches()) {
                    title = parseLinkTitle();
                    spnl();
                } else {
                    title = null;
                }
                if (peek() == ')') {
                    this.index++;
                    z11 = true;
                    if (z11) {
                        int i13 = this.index;
                        parseLinkLabel();
                        int i14 = this.index - i13;
                        if (i14 > 2) {
                            strSubstring = this.input.substring(i13, i14 + i13);
                        } else if (!bracket.bracketAfter) {
                            strSubstring = this.input.substring(bracket.index, i11);
                        }
                        if (strSubstring != null) {
                            LinkReferenceDefinition linkReferenceDefinition = this.context.getLinkReferenceDefinition(Escaping.normalizeReference(strSubstring));
                            if (linkReferenceDefinition != null) {
                                destination = linkReferenceDefinition.getDestination();
                                title = linkReferenceDefinition.getTitle();
                            } else {
                                z12 = z11;
                            }
                        }
                    }
                    if (z12) {
                        this.index = i11;
                        removeLastBracket();
                        return text("]");
                    }
                    Node image = bracket.image ? new Image(destination, title) : new Link(destination, title);
                    Node next = bracket.node.getNext();
                    while (next != null) {
                        Node next2 = next.getNext();
                        image.appendChild(next);
                        next = next2;
                    }
                    processDelimiters(bracket.previousDelimiter);
                    mergeChildTextNodes(image);
                    bracket.node.unlink();
                    removeLastBracket();
                    if (!bracket.image) {
                        for (Bracket bracket2 = this.lastBracket; bracket2 != null; bracket2 = bracket2.previous) {
                            if (!bracket2.image) {
                                bracket2.allowed = false;
                            }
                        }
                    }
                    return image;
                }
                this.index = i11;
            } else {
                title = null;
            }
        } else {
            destination = null;
            title = null;
        }
        z11 = false;
        if (z11) {
        }
        if (z12) {
        }
    }

    private Node parseEntity() {
        String strMatch = match(ENTITY_HERE);
        if (strMatch != null) {
            return text(Html5Entities.entityToString(strMatch));
        }
        return null;
    }

    private Node parseHtmlInline() {
        String strMatch = match(HTML_TAG);
        if (strMatch == null) {
            return null;
        }
        HtmlInline htmlInline = new HtmlInline();
        htmlInline.setLiteral(strMatch);
        return htmlInline;
    }

    private String parseLinkDestination() {
        int iScanLinkDestination = LinkScanner.scanLinkDestination(this.input, this.index);
        if (iScanLinkDestination == -1) {
            return null;
        }
        String strSubstring = peek() == '<' ? this.input.substring(this.index + 1, iScanLinkDestination - 1) : this.input.substring(this.index, iScanLinkDestination);
        this.index = iScanLinkDestination;
        return Escaping.unescapeString(strSubstring);
    }

    private String parseLinkTitle() {
        int iScanLinkTitle = LinkScanner.scanLinkTitle(this.input, this.index);
        if (iScanLinkTitle == -1) {
            return null;
        }
        String strSubstring = this.input.substring(this.index + 1, iScanLinkTitle - 1);
        this.index = iScanLinkTitle;
        return Escaping.unescapeString(strSubstring);
    }

    private Node parseNewline(Node node) {
        this.index++;
        if (node instanceof Text) {
            Text text = (Text) node;
            if (text.getLiteral().endsWith(" ")) {
                String literal = text.getLiteral();
                Matcher matcher = FINAL_SPACE.matcher(literal);
                int iEnd = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (iEnd > 0) {
                    text.setLiteral(literal.substring(0, literal.length() - iEnd));
                }
                return iEnd >= 2 ? new HardLineBreak() : new SoftLineBreak();
            }
        }
        return new SoftLineBreak();
    }

    private Node parseOpenBracket() {
        int i11 = this.index;
        this.index = i11 + 1;
        Text text = text("[");
        addBracket(Bracket.link(text, i11, this.lastBracket, this.lastDelimiter));
        return text;
    }

    private Node parseString() {
        int i11 = this.index;
        int length = this.input.length();
        while (true) {
            int i12 = this.index;
            if (i12 == length || this.specialCharacters.get(this.input.charAt(i12))) {
                break;
            }
            this.index++;
        }
        int i13 = this.index;
        if (i11 != i13) {
            return text(this.input, i11, i13);
        }
        return null;
    }

    private char peek() {
        if (this.index < this.input.length()) {
            return this.input.charAt(this.index);
        }
        return (char) 0;
    }

    private void processDelimiters(Delimiter delimiter) {
        boolean z11;
        HashMap map = new HashMap();
        Delimiter delimiter2 = this.lastDelimiter;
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
            DelimiterProcessor delimiterProcessor = this.delimiterProcessors.get(Character.valueOf(c11));
            if (!delimiter2.canClose || delimiterProcessor == null) {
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
                    removeDelimitersBetween(delimiter4, delimiter2);
                    mergeTextNodesBetweenExclusive(text, text2);
                    delimiterProcessor.process(text, text2, delimiterUse);
                    if (delimiter4.length == 0) {
                        removeDelimiterAndNode(delimiter4);
                    }
                    if (delimiter2.length == 0) {
                        Delimiter delimiter5 = delimiter2.next;
                        removeDelimiterAndNode(delimiter2);
                        delimiter2 = delimiter5;
                    }
                } else {
                    if (!z11) {
                        map.put(Character.valueOf(c11), delimiter2.previous);
                        if (!delimiter2.canOpen) {
                            removeDelimiterKeepNode(delimiter2);
                        }
                    }
                    delimiter2 = delimiter2.next;
                }
            }
        }
        while (true) {
            Delimiter delimiter6 = this.lastDelimiter;
            if (delimiter6 == null || delimiter6 == delimiter) {
                return;
            } else {
                removeDelimiterKeepNode(delimiter6);
            }
        }
    }

    private void removeDelimiter(Delimiter delimiter) {
        Delimiter delimiter2 = delimiter.previous;
        if (delimiter2 != null) {
            delimiter2.next = delimiter.next;
        }
        Delimiter delimiter3 = delimiter.next;
        if (delimiter3 == null) {
            this.lastDelimiter = delimiter2;
        } else {
            delimiter3.previous = delimiter2;
        }
    }

    private void removeDelimiterAndNode(Delimiter delimiter) {
        delimiter.node.unlink();
        removeDelimiter(delimiter);
    }

    private void removeDelimitersBetween(Delimiter delimiter, Delimiter delimiter2) {
        Delimiter delimiter3 = delimiter2.previous;
        while (delimiter3 != null && delimiter3 != delimiter) {
            Delimiter delimiter4 = delimiter3.previous;
            removeDelimiterKeepNode(delimiter3);
            delimiter3 = delimiter4;
        }
    }

    private void removeLastBracket() {
        this.lastBracket = this.lastBracket.previous;
    }

    private DelimiterData scanDelimiters(DelimiterProcessor delimiterProcessor, char c11) {
        boolean z11;
        int i11 = this.index;
        boolean z12 = false;
        int i12 = 0;
        while (peek() == c11) {
            i12++;
            this.index++;
        }
        if (i12 < delimiterProcessor.getMinLength()) {
            this.index = i11;
            return null;
        }
        String strSubstring = i11 == 0 ? "\n" : this.input.substring(i11 - 1, i11);
        char cPeek = peek();
        String strValueOf = cPeek != 0 ? String.valueOf(cPeek) : "\n";
        Pattern pattern = PUNCTUATION;
        boolean zMatches = pattern.matcher(strSubstring).matches();
        Pattern pattern2 = UNICODE_WHITESPACE_CHAR;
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
        this.index = i11;
        return new DelimiterData(i12, z11, z12);
    }

    private void spnl() {
        match(SPNL);
    }

    private Text text(String str) {
        return new Text(str);
    }

    public int parseLinkLabel() {
        if (this.index < this.input.length() && this.input.charAt(this.index) == '[') {
            int i11 = this.index + 1;
            int iScanLinkLabelContent = LinkScanner.scanLinkLabelContent(this.input, i11);
            int i12 = iScanLinkLabelContent - i11;
            if (iScanLinkLabelContent != -1 && i12 <= 999 && iScanLinkLabelContent < this.input.length() && this.input.charAt(iScanLinkLabelContent) == ']') {
                this.index = iScanLinkLabelContent + 1;
                return i12 + 2;
            }
        }
        return 0;
    }

    public void reset(String str) {
        this.input = str;
        this.index = 0;
        this.lastDelimiter = null;
        this.lastBracket = null;
    }

    public InlineParserImpl(InlineParserContext inlineParserContext) {
        Map<Character, DelimiterProcessor> mapCalculateDelimiterProcessors = calculateDelimiterProcessors(inlineParserContext.getCustomDelimiterProcessors());
        this.delimiterProcessors = mapCalculateDelimiterProcessors;
        BitSet bitSetCalculateDelimiterCharacters = calculateDelimiterCharacters(mapCalculateDelimiterProcessors.keySet());
        this.delimiterCharacters = bitSetCalculateDelimiterCharacters;
        this.specialCharacters = calculateSpecialCharacters(bitSetCalculateDelimiterCharacters);
        this.context = inlineParserContext;
    }

    private static void addDelimiterProcessorForChar(char c11, DelimiterProcessor delimiterProcessor, Map<Character, DelimiterProcessor> map) {
        if (map.put(Character.valueOf(c11), delimiterProcessor) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c11 + "'");
    }

    private static void addDelimiterProcessors(Iterable<DelimiterProcessor> iterable, Map<Character, DelimiterProcessor> map) {
        StaggeredDelimiterProcessor staggeredDelimiterProcessor;
        for (DelimiterProcessor delimiterProcessor : iterable) {
            char openingCharacter = delimiterProcessor.getOpeningCharacter();
            char closingCharacter = delimiterProcessor.getClosingCharacter();
            if (openingCharacter == closingCharacter) {
                DelimiterProcessor delimiterProcessor2 = map.get(Character.valueOf(openingCharacter));
                if (delimiterProcessor2 != null && delimiterProcessor2.getOpeningCharacter() == delimiterProcessor2.getClosingCharacter()) {
                    if (delimiterProcessor2 instanceof StaggeredDelimiterProcessor) {
                        staggeredDelimiterProcessor = (StaggeredDelimiterProcessor) delimiterProcessor2;
                    } else {
                        StaggeredDelimiterProcessor staggeredDelimiterProcessor2 = new StaggeredDelimiterProcessor(openingCharacter);
                        staggeredDelimiterProcessor2.add(delimiterProcessor2);
                        staggeredDelimiterProcessor = staggeredDelimiterProcessor2;
                    }
                    staggeredDelimiterProcessor.add(delimiterProcessor);
                    map.put(Character.valueOf(openingCharacter), staggeredDelimiterProcessor);
                } else {
                    addDelimiterProcessorForChar(openingCharacter, delimiterProcessor, map);
                }
            } else {
                addDelimiterProcessorForChar(openingCharacter, delimiterProcessor, map);
                addDelimiterProcessorForChar(closingCharacter, delimiterProcessor, map);
            }
        }
    }

    private void mergeChildTextNodes(Node node) {
        if (node.getFirstChild() == node.getLastChild()) {
            return;
        }
        mergeTextNodesInclusive(node.getFirstChild(), node.getLastChild());
    }

    private Node parseDelimiters(DelimiterProcessor delimiterProcessor, char c11) {
        DelimiterData delimiterDataScanDelimiters = scanDelimiters(delimiterProcessor, c11);
        if (delimiterDataScanDelimiters == null) {
            return null;
        }
        int i11 = delimiterDataScanDelimiters.count;
        int i12 = this.index;
        int i13 = i12 + i11;
        this.index = i13;
        Text text = text(this.input, i12, i13);
        Delimiter delimiter = new Delimiter(text, c11, delimiterDataScanDelimiters.canOpen, delimiterDataScanDelimiters.canClose, this.lastDelimiter);
        this.lastDelimiter = delimiter;
        delimiter.length = i11;
        delimiter.originalLength = i11;
        Delimiter delimiter2 = delimiter.previous;
        if (delimiter2 != null) {
            delimiter2.next = delimiter;
        }
        return text;
    }

    private Node parseInline(Node node) {
        Node newline;
        char cPeek = peek();
        if (cPeek == 0) {
            return null;
        }
        if (cPeek != '\n') {
            if (cPeek != '!') {
                if (cPeek != '&') {
                    if (cPeek != '<') {
                        if (cPeek != '`') {
                            switch (cPeek) {
                                case '[':
                                    newline = parseOpenBracket();
                                    break;
                                case '\\':
                                    newline = parseBackslash();
                                    break;
                                case ']':
                                    newline = parseCloseBracket();
                                    break;
                                default:
                                    if (this.delimiterCharacters.get(cPeek)) {
                                        newline = parseDelimiters(this.delimiterProcessors.get(Character.valueOf(cPeek)), cPeek);
                                        break;
                                    } else {
                                        newline = parseString();
                                        break;
                                    }
                            }
                        } else {
                            newline = parseBackticks();
                        }
                    } else {
                        newline = parseAutolink();
                        if (newline == null) {
                            newline = parseHtmlInline();
                        }
                    }
                } else {
                    newline = parseEntity();
                }
            } else {
                newline = parseBang();
            }
        } else {
            newline = parseNewline(node);
        }
        if (newline != null) {
            return newline;
        }
        this.index++;
        return text(String.valueOf(cPeek));
    }

    private void removeDelimiterKeepNode(Delimiter delimiter) {
        removeDelimiter(delimiter);
    }

    @Override // org.commonmark.parser.InlineParser
    public void parse(String str, Node node) {
        reset(str.trim());
        Node inline = null;
        while (true) {
            inline = parseInline(inline);
            if (inline != null) {
                node.appendChild(inline);
            } else {
                processDelimiters(null);
                mergeChildTextNodes(node);
                return;
            }
        }
    }
}
