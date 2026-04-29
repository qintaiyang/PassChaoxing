package org.jsoup.nodes;

import com.alibaba.android.arouter.utils.C3734b;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import kotlin.text.C36700v0;
import org.jsoup.helper.ChangeNotifyingArrayList;
import org.jsoup.helper.Validate;
import org.jsoup.internal.NonnullByDefault;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.parser.Tag;
import org.jsoup.parser.TokenQueue;
import org.jsoup.select.C38542b;
import org.jsoup.select.C38543c;
import org.jsoup.select.Collector;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;
import org.jsoup.select.QueryParser;
import org.jsoup.select.Selector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NonnullByDefault
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Element extends Node {

    @Nullable
    Attributes attributes;
    List<Node> childNodes;

    @Nullable
    private WeakReference<List<Element>> shadowChildrenRef;
    private Tag tag;
    private static final List<Element> EmptyChildren = Collections.EMPTY_LIST;
    private static final Pattern ClassSplit = Pattern.compile("\\s+");
    private static final String BaseUriKey = Attributes.internalKey("baseUri");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class NodeList extends ChangeNotifyingArrayList<Node> {
        private final Element owner;

        @Override // org.jsoup.helper.ChangeNotifyingArrayList
        public void onContentsChanged() {
            this.owner.nodelistChanged();
        }

        public NodeList(Element element, int i11) {
            super(i11);
            this.owner = element;
        }
    }

    public Element(String str) {
        this(Tag.valueOf(str), "", null);
    }

    public Element appendChildren(Collection<? extends Node> collection) {
        insertChildren(-1, collection);
        return this;
    }

    public Set<String> classNames() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(ClassSplit.split(className())));
        linkedHashSet.remove("");
        return linkedHashSet;
    }

    @Nullable
    public Element closest(String str) {
        return closest(QueryParser.parse(str));
    }

    public Range endSourceRange() {
        return Range.m158151of(this, false);
    }

    public Element forEach(final Consumer<? super Element> consumer) {
        Validate.notNull(consumer);
        NodeTraversor.traverse(new NodeVisitor() { // from class: org.jsoup.nodes.b
            @Override // org.jsoup.select.NodeVisitor
            public final void head(Node node, int i11) {
                Element.m158140c(consumer, node, i11);
            }

            @Override // org.jsoup.select.NodeVisitor
            public /* synthetic */ void tail(Node node, int i11) {
                C38543c.m158156a(this, node, i11);
            }
        }, this);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Node forEachNode(Consumer consumer) {
        return forEachNode((Consumer<? super Node>) consumer);
    }

    public Elements getElementsByAttributeValueMatching(String str, Pattern pattern) {
        return Collector.collect(new Evaluator.AttributeWithValueMatching(str, pattern), this);
    }

    public Elements getElementsMatchingOwnText(Pattern pattern) {
        return Collector.collect(new Evaluator.MatchesOwn(pattern), this);
    }

    public Elements getElementsMatchingText(Pattern pattern) {
        return Collector.collect(new Evaluator.Matches(pattern), this);
    }

    public String html() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        html((Element) sbBorrowBuilder);
        String strReleaseBuilder = StringUtil.releaseBuilder(sbBorrowBuilder);
        return NodeUtils.outputSettings(this).prettyPrint() ? strReleaseBuilder.trim() : strReleaseBuilder;
    }

    /* renamed from: id */
    public String m158145id() {
        Attributes attributes = this.attributes;
        return attributes != null ? attributes.getIgnoreCase("id") : "";
    }

    public Element insertChildren(int i11, Collection<? extends Node> collection) {
        Validate.notNull(collection, "Children collection to be inserted must not be null.");
        int iChildNodeSize = childNodeSize();
        if (i11 < 0) {
            i11 += iChildNodeSize + 1;
        }
        Validate.isTrue(i11 >= 0 && i11 <= iChildNodeSize, "Insert position out of bounds.");
        addChildren(i11, (Node[]) new ArrayList(collection).toArray(new Node[0]));
        return this;
    }

    /* renamed from: is */
    public boolean m158147is(String str) {
        return m158148is(QueryParser.parse(str));
    }

    public Elements nextElementSiblings() {
        return nextElementSiblings(true);
    }

    public String ownText() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        ownText(sbBorrowBuilder);
        return StringUtil.releaseBuilder(sbBorrowBuilder).trim();
    }

    public Element prependChildren(Collection<? extends Node> collection) {
        insertChildren(0, collection);
        return this;
    }

    public Elements previousElementSiblings() {
        return nextElementSiblings(false);
    }

    public Elements select(String str) {
        return Selector.select(str, this);
    }

    @Nullable
    public Element selectFirst(String str) {
        return Selector.selectFirst(str, this);
    }

    public Elements selectXpath(String str) {
        return new Elements((List<Element>) NodeUtils.selectXpath(str, this, Element.class));
    }

    public String tagName() {
        return this.tag.getName();
    }

    public String text() {
        final StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        NodeTraversor.traverse(new NodeVisitor() { // from class: org.jsoup.nodes.Element.1
            @Override // org.jsoup.select.NodeVisitor
            public void head(Node node, int i11) {
                if (node instanceof TextNode) {
                    Element.appendNormalisedText(sbBorrowBuilder, (TextNode) node);
                } else if (node instanceof Element) {
                    Element element = (Element) node;
                    if (sbBorrowBuilder.length() > 0) {
                        if ((element.isBlock() || element.isNode(BrightRemindSetting.BRIGHT_REMIND)) && !TextNode.lastCharIsWhitespace(sbBorrowBuilder)) {
                            sbBorrowBuilder.append(C34207e.f129636e);
                        }
                    }
                }
            }

            @Override // org.jsoup.select.NodeVisitor
            public void tail(Node node, int i11) {
                if (node instanceof Element) {
                    Element element = (Element) node;
                    Node nodeNextSibling = node.nextSibling();
                    if (element.isBlock()) {
                        if (((nodeNextSibling instanceof TextNode) || ((nodeNextSibling instanceof Element) && !((Element) nodeNextSibling).tag.formatAsBlock())) && !TextNode.lastCharIsWhitespace(sbBorrowBuilder)) {
                            sbBorrowBuilder.append(C34207e.f129636e);
                        }
                    }
                }
            }
        }, this);
        return StringUtil.releaseBuilder(sbBorrowBuilder).trim();
    }

    public String val() {
        return normalName().equals("textarea") ? text() : attr("value");
    }

    public Element(Tag tag, @Nullable String str, @Nullable Attributes attributes) {
        Validate.notNull(tag);
        this.childNodes = Node.EmptyNodes;
        this.attributes = attributes;
        this.tag = tag;
        if (str != null) {
            setBaseUri(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void appendWholeText(Node node, StringBuilder sb2) {
        if (node instanceof TextNode) {
            sb2.append(((TextNode) node).getWholeText());
        } else if (node.isNode(BrightRemindSetting.BRIGHT_REMIND)) {
            sb2.append("\n");
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m158140c(Consumer consumer, Node node, int i11) {
        if (node instanceof Element) {
            consumer.accept((Element) node);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ NodeFilter.FilterResult m158141d(AtomicBoolean atomicBoolean, Node node, int i11) {
        if (!(node instanceof TextNode) || ((TextNode) node).isBlank()) {
            return NodeFilter.FilterResult.CONTINUE;
        }
        atomicBoolean.set(true);
        return NodeFilter.FilterResult.STOP;
    }

    /* renamed from: e */
    public static /* synthetic */ void m158142e(StringBuilder sb2, Node node, int i11) {
        if (node instanceof DataNode) {
            sb2.append(((DataNode) node).getWholeData());
        } else if (node instanceof Comment) {
            sb2.append(((Comment) node).getData());
        } else if (node instanceof CDataNode) {
            sb2.append(((CDataNode) node).getWholeText());
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m158143f(org.jsoup.helper.Consumer consumer, Node node, int i11) {
        if (node instanceof Element) {
            consumer.accept((Element) node);
        }
    }

    private boolean isFormatAsBlock(Document.OutputSettings outputSettings) {
        if (this.tag.isBlock()) {
            return true;
        }
        return (parent() != null && parent().tag().formatAsBlock()) || outputSettings.outline();
    }

    private boolean isInlineable(Document.OutputSettings outputSettings) {
        if (this.tag.isInline()) {
            return ((parent() != null && !parent().isBlock()) || isEffectivelyFirst() || outputSettings.outline() || isNode(BrightRemindSetting.BRIGHT_REMIND)) ? false : true;
        }
        return false;
    }

    private Elements nextElementSiblings(boolean z11) {
        Elements elements = new Elements();
        if (this.parentNode == null) {
            return elements;
        }
        elements.add(this);
        return z11 ? elements.nextAll() : elements.prevAll();
    }

    public static boolean preserveWhitespace(@Nullable Node node) {
        if (node instanceof Element) {
            Element elementParent = (Element) node;
            int i11 = 0;
            while (!elementParent.tag.preserveWhitespace()) {
                elementParent = elementParent.parent();
                i11++;
                if (i11 >= 6 || elementParent == null) {
                }
            }
            return true;
        }
        return false;
    }

    private static String searchUpForAttribute(Element element, String str) {
        while (element != null) {
            Attributes attributes = element.attributes;
            if (attributes != null && attributes.hasKey(str)) {
                return element.attributes.get(str);
            }
            element = element.parent();
        }
        return "";
    }

    public Element appendElement(String str) {
        Element element = new Element(Tag.valueOf(str, NodeUtils.parser(this).settings()), baseUri());
        appendChild(element);
        return element;
    }

    @Override // org.jsoup.nodes.Node
    public Element attr(String str, String str2) {
        super.attr(str, str2);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Attributes();
        }
        return this.attributes;
    }

    @Override // org.jsoup.nodes.Node
    public String baseUri() {
        return searchUpForAttribute(this, BaseUriKey);
    }

    @Override // org.jsoup.nodes.Node
    public int childNodeSize() {
        return this.childNodes.size();
    }

    public Elements children() {
        return new Elements(childElementsList());
    }

    public String className() {
        return attr("class").trim();
    }

    @Override // org.jsoup.nodes.Node
    public Element clearAttributes() {
        if (this.attributes != null) {
            super.clearAttributes();
            this.attributes = null;
        }
        return this;
    }

    @Nullable
    public Element closest(Evaluator evaluator) {
        Validate.notNull(evaluator);
        Element elementRoot = root();
        Element elementParent = this;
        while (!evaluator.matches(elementRoot, elementParent)) {
            elementParent = elementParent.parent();
            if (elementParent == null) {
                return null;
            }
        }
        return elementParent;
    }

    public List<DataNode> dataNodes() {
        ArrayList arrayList = new ArrayList();
        for (Node node : this.childNodes) {
            if (node instanceof DataNode) {
                arrayList.add((DataNode) node);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // org.jsoup.nodes.Node
    public Element doClone(@Nullable Node node) {
        Element element = (Element) super.doClone(node);
        Attributes attributes = this.attributes;
        element.attributes = attributes != null ? attributes.clone() : null;
        NodeList nodeList = new NodeList(element, this.childNodes.size());
        element.childNodes = nodeList;
        nodeList.addAll(this.childNodes);
        return element;
    }

    @Override // org.jsoup.nodes.Node
    public Element empty() {
        this.childNodes.clear();
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public List<Node> ensureChildNodes() {
        if (this.childNodes == Node.EmptyNodes) {
            this.childNodes = new NodeList(this, 4);
        }
        return this.childNodes;
    }

    @Override // org.jsoup.nodes.Node
    public Element filter(NodeFilter nodeFilter) {
        return (Element) super.filter(nodeFilter);
    }

    @Override // org.jsoup.nodes.Node
    public Element forEachNode(Consumer<? super Node> consumer) {
        return (Element) super.forEachNode(consumer);
    }

    public Elements getAllElements() {
        return Collector.collect(new Evaluator.AllElements(), this);
    }

    public Elements getElementsByAttributeValue(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValue(str, str2), this);
    }

    public Elements getElementsByAttributeValueContaining(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueContaining(str, str2), this);
    }

    public Elements getElementsByAttributeValueEnding(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueEnding(str, str2), this);
    }

    public Elements getElementsByAttributeValueMatching(String str, String str2) {
        try {
            return getElementsByAttributeValueMatching(str, Pattern.compile(str2));
        } catch (PatternSyntaxException e11) {
            throw new IllegalArgumentException("Pattern syntax error: " + str2, e11);
        }
    }

    public Elements getElementsByAttributeValueNot(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueNot(str, str2), this);
    }

    public Elements getElementsByAttributeValueStarting(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueStarting(str, str2), this);
    }

    public Elements getElementsByIndexEquals(int i11) {
        return Collector.collect(new Evaluator.IndexEquals(i11), this);
    }

    public Elements getElementsByIndexGreaterThan(int i11) {
        return Collector.collect(new Evaluator.IndexGreaterThan(i11), this);
    }

    public Elements getElementsByIndexLessThan(int i11) {
        return Collector.collect(new Evaluator.IndexLessThan(i11), this);
    }

    public Elements getElementsContainingOwnText(String str) {
        return Collector.collect(new Evaluator.ContainsOwnText(str), this);
    }

    public Elements getElementsContainingText(String str) {
        return Collector.collect(new Evaluator.ContainsText(str), this);
    }

    public Elements getElementsMatchingOwnText(String str) {
        try {
            return getElementsMatchingOwnText(Pattern.compile(str));
        } catch (PatternSyntaxException e11) {
            throw new IllegalArgumentException("Pattern syntax error: " + str, e11);
        }
    }

    public Elements getElementsMatchingText(String str) {
        try {
            return getElementsMatchingText(Pattern.compile(str));
        } catch (PatternSyntaxException e11) {
            throw new IllegalArgumentException("Pattern syntax error: " + str, e11);
        }
    }

    @Override // org.jsoup.nodes.Node
    public boolean hasAttributes() {
        return this.attributes != null;
    }

    public boolean hasChildNodes() {
        return this.childNodes != Node.EmptyNodes;
    }

    public boolean hasClass(String str) {
        String str2;
        Attributes attributes = this.attributes;
        if (attributes == null) {
            return false;
        }
        String ignoreCase = attributes.getIgnoreCase("class");
        int length = ignoreCase.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(ignoreCase);
            }
            int i11 = 0;
            boolean z11 = false;
            int i12 = 0;
            while (i11 < length) {
                if (!Character.isWhitespace(ignoreCase.charAt(i11))) {
                    str2 = str;
                    if (!z11) {
                        i12 = i11;
                        z11 = true;
                    }
                } else if (z11) {
                    if (i11 - i12 == length2) {
                        str2 = str;
                        if (ignoreCase.regionMatches(true, i12, str2, 0, length2)) {
                            return true;
                        }
                    } else {
                        str2 = str;
                    }
                    z11 = false;
                } else {
                    str2 = str;
                }
                i11++;
                str = str2;
            }
            String str3 = str;
            if (z11 && length - i12 == length2) {
                return ignoreCase.regionMatches(true, i12, str3, 0, length2);
            }
        }
        return false;
    }

    public boolean hasText() {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        filter(new NodeFilter() { // from class: org.jsoup.nodes.e
            @Override // org.jsoup.select.NodeFilter
            public final NodeFilter.FilterResult head(Node node, int i11) {
                return Element.m158141d(atomicBoolean, node, i11);
            }

            @Override // org.jsoup.select.NodeFilter
            public /* synthetic */ NodeFilter.FilterResult tail(Node node, int i11) {
                return C38542b.m158155a(this, node, i11);
            }
        });
        return atomicBoolean.get();
    }

    /* renamed from: id */
    public Element m158146id(String str) {
        Validate.notNull(str);
        attr("id", str);
        return this;
    }

    /* renamed from: is */
    public boolean m158148is(Evaluator evaluator) {
        return evaluator.matches(root(), this);
    }

    public boolean isBlock() {
        return this.tag.isBlock();
    }

    @Nullable
    public Element nextElementSibling() {
        if (this.parentNode == null) {
            return null;
        }
        List<Element> listChildElementsList = parent().childElementsList();
        int iIndexInList = indexInList(this, listChildElementsList) + 1;
        if (listChildElementsList.size() > iIndexInList) {
            return listChildElementsList.get(iIndexInList);
        }
        return null;
    }

    @Override // org.jsoup.nodes.Node
    public String nodeName() {
        return this.tag.getName();
    }

    @Override // org.jsoup.nodes.Node
    public String normalName() {
        return this.tag.normalName();
    }

    @Override // org.jsoup.nodes.Node
    public void outerHtmlTail(Appendable appendable, int i11, Document.OutputSettings outputSettings) throws IOException {
        if (this.childNodes.isEmpty() && this.tag.isSelfClosing()) {
            return;
        }
        if (outputSettings.prettyPrint() && !this.childNodes.isEmpty() && ((this.tag.formatAsBlock() && !preserveWhitespace(this.parentNode)) || (outputSettings.outline() && (this.childNodes.size() > 1 || (this.childNodes.size() == 1 && (this.childNodes.get(0) instanceof Element)))))) {
            indent(appendable, i11, outputSettings);
        }
        appendable.append("</").append(tagName()).append(C36700v0.f136562f);
    }

    @Override // org.jsoup.nodes.Node
    @Nullable
    public final Element parent() {
        return (Element) this.parentNode;
    }

    public Elements parents() {
        Elements elements = new Elements();
        for (Element elementParent = parent(); elementParent != null && !elementParent.isNode("#root"); elementParent = elementParent.parent()) {
            elements.add(elementParent);
        }
        return elements;
    }

    public Element prependElement(String str) {
        Element element = new Element(Tag.valueOf(str, NodeUtils.parser(this).settings()), baseUri());
        prependChild(element);
        return element;
    }

    @Nullable
    public Element previousElementSibling() {
        List<Element> listChildElementsList;
        int iIndexInList;
        if (this.parentNode != null && (iIndexInList = indexInList(this, (listChildElementsList = parent().childElementsList()))) > 0) {
            return listChildElementsList.get(iIndexInList - 1);
        }
        return null;
    }

    @Override // org.jsoup.nodes.Node
    public Element removeAttr(String str) {
        return (Element) super.removeAttr(str);
    }

    @Override // org.jsoup.nodes.Node
    public Element root() {
        return (Element) super.root();
    }

    public Elements select(Evaluator evaluator) {
        return Selector.select(evaluator, this);
    }

    @Nullable
    public Element selectFirst(Evaluator evaluator) {
        return Collector.findFirst(evaluator, this);
    }

    public <T extends Node> List<T> selectXpath(String str, Class<T> cls) {
        return NodeUtils.selectXpath(str, this, cls);
    }

    @Override // org.jsoup.nodes.Node
    public Element shallowClone() {
        Tag tag = this.tag;
        String strBaseUri = baseUri();
        Attributes attributes = this.attributes;
        return new Element(tag, strBaseUri, attributes == null ? null : attributes.clone());
    }

    public Elements siblingElements() {
        if (this.parentNode == null) {
            return new Elements(0);
        }
        List<Element> listChildElementsList = parent().childElementsList();
        Elements elements = new Elements(listChildElementsList.size() - 1);
        for (Element element : listChildElementsList) {
            if (element != this) {
                elements.add(element);
            }
        }
        return elements;
    }

    public Tag tag() {
        return this.tag;
    }

    public Element tagName(String str) {
        Validate.notEmptyParam(str, "tagName");
        this.tag = Tag.valueOf(str, NodeUtils.parser(this).settings());
        return this;
    }

    public List<TextNode> textNodes() {
        ArrayList arrayList = new ArrayList();
        for (Node node : this.childNodes) {
            if (node instanceof TextNode) {
                arrayList.add((TextNode) node);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // org.jsoup.nodes.Node
    public Element traverse(NodeVisitor nodeVisitor) {
        return (Element) super.traverse(nodeVisitor);
    }

    @Override // org.jsoup.nodes.Node
    public Element wrap(String str) {
        return (Element) super.wrap(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void appendNormalisedText(StringBuilder sb2, TextNode textNode) {
        String wholeText = textNode.getWholeText();
        if (!preserveWhitespace(textNode.parentNode) && !(textNode instanceof CDataNode)) {
            StringUtil.appendNormalisedWhitespace(sb2, wholeText, TextNode.lastCharIsWhitespace(sb2));
        } else {
            sb2.append(wholeText);
        }
    }

    private static <E extends Element> int indexInList(Element element, List<E> list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (list.get(i11) == element) {
                return i11;
            }
        }
        return 0;
    }

    public Element addClass(String str) {
        Validate.notNull(str);
        Set<String> setClassNames = classNames();
        setClassNames.add(str);
        classNames(setClassNames);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element after(String str) {
        return (Element) super.after(str);
    }

    public Element append(String str) {
        Validate.notNull(str);
        addChildren((Node[]) NodeUtils.parser(this).parseFragmentInput(str, this, baseUri()).toArray(new Node[0]));
        return this;
    }

    public Element appendChild(Node node) {
        Validate.notNull(node);
        reparentChild(node);
        ensureChildNodes();
        this.childNodes.add(node);
        node.setSiblingIndex(this.childNodes.size() - 1);
        return this;
    }

    public Element appendText(String str) {
        Validate.notNull(str);
        appendChild(new TextNode(str));
        return this;
    }

    public Element appendTo(Element element) {
        Validate.notNull(element);
        element.appendChild(this);
        return this;
    }

    public Element attr(String str, boolean z11) {
        attributes().put(str, z11);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element before(String str) {
        return (Element) super.before(str);
    }

    public Element child(int i11) {
        return childElementsList().get(i11);
    }

    public List<Element> childElementsList() {
        List<Element> list;
        if (childNodeSize() == 0) {
            return EmptyChildren;
        }
        WeakReference<List<Element>> weakReference = this.shadowChildrenRef;
        if (weakReference != null && (list = weakReference.get()) != null) {
            return list;
        }
        int size = this.childNodes.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            Node node = this.childNodes.get(i11);
            if (node instanceof Element) {
                arrayList.add((Element) node);
            }
        }
        this.shadowChildrenRef = new WeakReference<>(arrayList);
        return arrayList;
    }

    public int childrenSize() {
        return childElementsList().size();
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: clone */
    public Element mo170666clone() {
        return (Element) super.mo170666clone();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x003a, code lost:
    
        if (r3.get(0) == r6) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String cssSelector() {
        if (m158145id().length() > 0) {
            String str = "#" + TokenQueue.escapeCssIdentifier(m158145id());
            Document documentOwnerDocument = ownerDocument();
            if (documentOwnerDocument != null) {
                Elements elementsSelect = documentOwnerDocument.select(str);
                if (elementsSelect.size() == 1) {
                }
            }
            return str;
        }
        String strReplace = TokenQueue.escapeCssIdentifier(tagName()).replace("\\:", "|");
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        sbBorrowBuilder.append(strReplace);
        StringUtil.StringJoiner stringJoiner = new StringUtil.StringJoiner(C3734b.f7400h);
        Iterator<String> it = classNames().iterator();
        while (it.hasNext()) {
            stringJoiner.add(TokenQueue.escapeCssIdentifier(it.next()));
        }
        String strComplete = stringJoiner.complete();
        if (strComplete.length() > 0) {
            sbBorrowBuilder.append('.');
            sbBorrowBuilder.append(strComplete);
        }
        if (parent() != null && !(parent() instanceof Document)) {
            sbBorrowBuilder.insert(0, " > ");
            if (parent().select(sbBorrowBuilder.toString()).size() > 1) {
                sbBorrowBuilder.append(String.format(":nth-child(%d)", Integer.valueOf(elementSiblingIndex() + 1)));
            }
            return parent().cssSelector() + StringUtil.releaseBuilder(sbBorrowBuilder);
        }
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    public String data() {
        final StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        traverse(new NodeVisitor() { // from class: org.jsoup.nodes.a
            @Override // org.jsoup.select.NodeVisitor
            public final void head(Node node, int i11) {
                Element.m158142e(sbBorrowBuilder, node, i11);
            }

            @Override // org.jsoup.select.NodeVisitor
            public /* synthetic */ void tail(Node node, int i11) {
                C38543c.m158156a(this, node, i11);
            }
        });
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    public Map<String, String> dataset() {
        return attributes().dataset();
    }

    @Override // org.jsoup.nodes.Node
    public void doSetBaseUri(String str) {
        attributes().put(BaseUriKey, str);
    }

    public int elementSiblingIndex() {
        if (parent() == null) {
            return 0;
        }
        return indexInList(this, parent().childElementsList());
    }

    public Element expectFirst(String str) {
        String str2;
        Element elementSelectFirst = Selector.selectFirst(str, this);
        if (parent() != null) {
            str2 = "No elements matched the query '%s' on element '%s'.";
        } else {
            str2 = "No elements matched the query '%s' in the document.";
        }
        return (Element) Validate.ensureNotNull(elementSelectFirst, str2, str, tagName());
    }

    @Nullable
    public Element firstElementChild() {
        int iChildNodeSize = childNodeSize();
        if (iChildNodeSize == 0) {
            return null;
        }
        List<Node> listEnsureChildNodes = ensureChildNodes();
        for (int i11 = 0; i11 < iChildNodeSize; i11++) {
            Node node = listEnsureChildNodes.get(i11);
            if (node instanceof Element) {
                return (Element) node;
            }
        }
        return null;
    }

    public Element firstElementSibling() {
        if (parent() != null) {
            List<Element> listChildElementsList = parent().childElementsList();
            if (listChildElementsList.size() > 1) {
                return listChildElementsList.get(0);
            }
        }
        return this;
    }

    @Deprecated
    public Element forEach(final org.jsoup.helper.Consumer<? super Element> consumer) {
        Validate.notNull(consumer);
        NodeTraversor.traverse(new NodeVisitor() { // from class: org.jsoup.nodes.d
            @Override // org.jsoup.select.NodeVisitor
            public final void head(Node node, int i11) {
                Element.m158143f(consumer, node, i11);
            }

            @Override // org.jsoup.select.NodeVisitor
            public /* synthetic */ void tail(Node node, int i11) {
                C38543c.m158156a(this, node, i11);
            }
        }, this);
        return this;
    }

    @Nullable
    public Element getElementById(String str) {
        Validate.notEmpty(str);
        Elements elementsCollect = Collector.collect(new Evaluator.C38540Id(str), this);
        if (elementsCollect.size() > 0) {
            return elementsCollect.get(0);
        }
        return null;
    }

    public Elements getElementsByAttribute(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.Attribute(str.trim()), this);
    }

    public Elements getElementsByAttributeStarting(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.AttributeStarting(str.trim()), this);
    }

    public Elements getElementsByClass(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.Class(str), this);
    }

    public Elements getElementsByTag(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.Tag(Normalizer.normalize(str)), this);
    }

    @Nullable
    public Element lastElementChild() {
        int iChildNodeSize = childNodeSize();
        if (iChildNodeSize == 0) {
            return null;
        }
        List<Node> listEnsureChildNodes = ensureChildNodes();
        for (int i11 = iChildNodeSize - 1; i11 >= 0; i11--) {
            Node node = listEnsureChildNodes.get(i11);
            if (node instanceof Element) {
                return (Element) node;
            }
        }
        return null;
    }

    public Element lastElementSibling() {
        if (parent() != null) {
            List<Element> listChildElementsList = parent().childElementsList();
            if (listChildElementsList.size() > 1) {
                return listChildElementsList.get(listChildElementsList.size() - 1);
            }
        }
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public void nodelistChanged() {
        super.nodelistChanged();
        this.shadowChildrenRef = null;
    }

    @Override // org.jsoup.nodes.Node
    public void outerHtmlHead(Appendable appendable, int i11, Document.OutputSettings outputSettings) throws IOException {
        if (shouldIndent(outputSettings) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            indent(appendable, i11, outputSettings);
        }
        appendable.append(C36700v0.f136561e).append(tagName());
        Attributes attributes = this.attributes;
        if (attributes != null) {
            attributes.html(appendable, outputSettings);
        }
        if (this.childNodes.isEmpty() && this.tag.isSelfClosing()) {
            if (outputSettings.syntax() == Document.OutputSettings.Syntax.html && this.tag.isEmpty()) {
                appendable.append(C36700v0.f136562f);
                return;
            } else {
                appendable.append(" />");
                return;
            }
        }
        appendable.append(C36700v0.f136562f);
    }

    public Element prepend(String str) {
        Validate.notNull(str);
        addChildren(0, (Node[]) NodeUtils.parser(this).parseFragmentInput(str, this, baseUri()).toArray(new Node[0]));
        return this;
    }

    public Element prependChild(Node node) {
        Validate.notNull(node);
        addChildren(0, node);
        return this;
    }

    public Element prependText(String str) {
        Validate.notNull(str);
        prependChild(new TextNode(str));
        return this;
    }

    public Element removeClass(String str) {
        Validate.notNull(str);
        Set<String> setClassNames = classNames();
        setClassNames.remove(str);
        classNames(setClassNames);
        return this;
    }

    public boolean shouldIndent(Document.OutputSettings outputSettings) {
        if (outputSettings.prettyPrint() && isFormatAsBlock(outputSettings) && !isInlineable(outputSettings) && !preserveWhitespace(this.parentNode)) {
            return true;
        }
        return false;
    }

    public Element toggleClass(String str) {
        Validate.notNull(str);
        Set<String> setClassNames = classNames();
        if (setClassNames.contains(str)) {
            setClassNames.remove(str);
        } else {
            setClassNames.add(str);
        }
        classNames(setClassNames);
        return this;
    }

    public String wholeOwnText() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        int iChildNodeSize = childNodeSize();
        for (int i11 = 0; i11 < iChildNodeSize; i11++) {
            appendWholeText(this.childNodes.get(i11), sbBorrowBuilder);
        }
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    public String wholeText() {
        final StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        NodeTraversor.traverse(new NodeVisitor() { // from class: org.jsoup.nodes.c
            @Override // org.jsoup.select.NodeVisitor
            public final void head(Node node, int i11) {
                Element.appendWholeText(node, sbBorrowBuilder);
            }

            @Override // org.jsoup.select.NodeVisitor
            public /* synthetic */ void tail(Node node, int i11) {
                C38543c.m158156a(this, node, i11);
            }
        }, this);
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    private void ownText(StringBuilder sb2) {
        for (int i11 = 0; i11 < childNodeSize(); i11++) {
            Node node = this.childNodes.get(i11);
            if (node instanceof TextNode) {
                appendNormalisedText(sb2, (TextNode) node);
            } else if (node.isNode(BrightRemindSetting.BRIGHT_REMIND) && !TextNode.lastCharIsWhitespace(sb2)) {
                sb2.append(" ");
            }
        }
    }

    @Override // org.jsoup.nodes.Node
    public Element after(Node node) {
        return (Element) super.after(node);
    }

    @Override // org.jsoup.nodes.Node
    public Element before(Node node) {
        return (Element) super.before(node);
    }

    public Element classNames(Set<String> set) {
        Validate.notNull(set);
        if (set.isEmpty()) {
            attributes().remove("class");
            return this;
        }
        attributes().put("class", StringUtil.join(set, " "));
        return this;
    }

    public Element text(String str) {
        Validate.notNull(str);
        empty();
        Document documentOwnerDocument = ownerDocument();
        if (documentOwnerDocument != null && documentOwnerDocument.parser().isContentForTagData(normalName())) {
            appendChild(new DataNode(str));
            return this;
        }
        appendChild(new TextNode(str));
        return this;
    }

    public Element val(String str) {
        if (normalName().equals("textarea")) {
            text(str);
            return this;
        }
        attr("value", str);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public <T extends Appendable> T html(T t11) {
        int size = this.childNodes.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.childNodes.get(i11).outerHtml(t11);
        }
        return t11;
    }

    public Element html(String str) {
        empty();
        append(str);
        return this;
    }

    public Element insertChildren(int i11, Node... nodeArr) {
        Validate.notNull(nodeArr, "Children collection to be inserted must not be null.");
        int iChildNodeSize = childNodeSize();
        if (i11 < 0) {
            i11 += iChildNodeSize + 1;
        }
        Validate.isTrue(i11 >= 0 && i11 <= iChildNodeSize, "Insert position out of bounds.");
        addChildren(i11, nodeArr);
        return this;
    }

    public Element(Tag tag, @Nullable String str) {
        this(tag, str, null);
    }
}
