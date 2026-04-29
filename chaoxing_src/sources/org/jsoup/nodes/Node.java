package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.select.C38543c;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class Node implements Cloneable {
    static final List<Node> EmptyNodes = Collections.EMPTY_LIST;
    static final String EmptyString = "";

    @Nullable
    Node parentNode;
    int siblingIndex;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OuterHtmlVisitor implements NodeVisitor {
        private final Appendable accum;
        private final Document.OutputSettings out;

        @Override // org.jsoup.select.NodeVisitor
        public void head(Node node, int i11) {
            try {
                node.outerHtmlHead(this.accum, i11, this.out);
            } catch (IOException e11) {
                throw new SerializationException(e11);
            }
        }

        public OuterHtmlVisitor(Appendable appendable, Document.OutputSettings outputSettings) {
            this.accum = appendable;
            this.out = outputSettings;
            outputSettings.prepareEncoder();
        }

        @Override // org.jsoup.select.NodeVisitor
        public void tail(Node node, int i11) {
            if (!node.nodeName().equals("#text")) {
                try {
                    node.outerHtmlTail(this.accum, i11, this.out);
                } catch (IOException e11) {
                    throw new SerializationException(e11);
                }
            }
        }
    }

    public static boolean isNode(@Nullable Node node, String str) {
        return node != null && node.normalName().equals(str);
    }

    public void addChildren(Node... nodeArr) {
        List<Node> listEnsureChildNodes = ensureChildNodes();
        for (Node node : nodeArr) {
            reparentChild(node);
            listEnsureChildNodes.add(node);
            node.setSiblingIndex(listEnsureChildNodes.size() - 1);
        }
    }

    public Node after(String str) {
        addSiblingHtml(this.siblingIndex + 1, str);
        return this;
    }

    public String attr(String str) {
        Validate.notNull(str);
        if (!hasAttributes()) {
            return "";
        }
        String ignoreCase = attributes().getIgnoreCase(str);
        return ignoreCase.length() > 0 ? ignoreCase : str.startsWith("abs:") ? absUrl(str.substring(4)) : "";
    }

    public abstract Attributes attributes();

    public abstract String baseUri();

    public Node before(String str) {
        addSiblingHtml(this.siblingIndex, str);
        return this;
    }

    public abstract int childNodeSize();

    public abstract void doSetBaseUri(String str);

    public abstract Node empty();

    public abstract List<Node> ensureChildNodes();

    public Node forEachNode(final Consumer<? super Node> consumer) {
        Validate.notNull(consumer);
        NodeTraversor.traverse(new NodeVisitor() { // from class: org.jsoup.nodes.g
            @Override // org.jsoup.select.NodeVisitor
            public final void head(Node node, int i11) {
                consumer.accept(node);
            }

            @Override // org.jsoup.select.NodeVisitor
            public /* synthetic */ void tail(Node node, int i11) {
                C38543c.m158156a(this, node, i11);
            }
        }, this);
        return this;
    }

    public abstract boolean hasAttributes();

    public abstract String nodeName();

    public String outerHtml() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        outerHtml(sbBorrowBuilder);
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    public abstract void outerHtmlHead(Appendable appendable, int i11, Document.OutputSettings outputSettings) throws IOException;

    public abstract void outerHtmlTail(Appendable appendable, int i11, Document.OutputSettings outputSettings) throws IOException;

    public Node root() {
        Node node = this;
        while (true) {
            Node node2 = node.parentNode;
            if (node2 == null) {
                return node;
            }
            node = node2;
        }
    }

    public Node shallowClone() {
        return doClone(null);
    }

    public Range sourceRange() {
        return Range.m158151of(this, true);
    }

    public Node after(Node node) {
        Validate.notNull(node);
        Validate.notNull(this.parentNode);
        if (node.parentNode == this.parentNode) {
            node.remove();
        }
        this.parentNode.addChildren(this.siblingIndex + 1, node);
        return this;
    }

    public Node before(Node node) {
        Validate.notNull(node);
        Validate.notNull(this.parentNode);
        if (node.parentNode == this.parentNode) {
            node.remove();
        }
        this.parentNode.addChildren(this.siblingIndex, node);
        return this;
    }

    @Override // 
    /* renamed from: clone */
    public Node mo170666clone() {
        Node nodeDoClone = doClone(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(nodeDoClone);
        while (!linkedList.isEmpty()) {
            Node node = (Node) linkedList.remove();
            int iChildNodeSize = node.childNodeSize();
            for (int i11 = 0; i11 < iChildNodeSize; i11++) {
                List<Node> listEnsureChildNodes = node.ensureChildNodes();
                Node nodeDoClone2 = listEnsureChildNodes.get(i11).doClone(node);
                listEnsureChildNodes.set(i11, nodeDoClone2);
                linkedList.add(nodeDoClone2);
            }
        }
        return nodeDoClone;
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj;
    }

    public boolean hasParent() {
        return this.parentNode != null;
    }

    public boolean hasSameValue(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return outerHtml().equals(((Node) obj).outerHtml());
    }

    public void indent(Appendable appendable, int i11, Document.OutputSettings outputSettings) throws IOException {
        appendable.append('\n').append(StringUtil.padding(i11 * outputSettings.indentAmount(), outputSettings.maxPaddingWidth()));
    }

    public final boolean isEffectivelyFirst() {
        int i11 = this.siblingIndex;
        if (i11 == 0) {
            return true;
        }
        if (i11 == 1) {
            Node nodePreviousSibling = previousSibling();
            if ((nodePreviousSibling instanceof TextNode) && ((TextNode) nodePreviousSibling).isBlank()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isNode(String str) {
        return normalName().equals(str);
    }

    @Nullable
    public Node nextSibling() {
        Node node = this.parentNode;
        if (node == null) {
            return null;
        }
        List<Node> listEnsureChildNodes = node.ensureChildNodes();
        int i11 = this.siblingIndex + 1;
        if (listEnsureChildNodes.size() > i11) {
            return listEnsureChildNodes.get(i11);
        }
        return null;
    }

    @Nullable
    public Node parent() {
        return this.parentNode;
    }

    @Nullable
    public final Node parentNode() {
        return this.parentNode;
    }

    @Nullable
    public Node previousSibling() {
        Node node = this.parentNode;
        if (node != null && this.siblingIndex > 0) {
            return node.ensureChildNodes().get(this.siblingIndex - 1);
        }
        return null;
    }

    public void remove() {
        Node node = this.parentNode;
        if (node != null) {
            node.removeChild(this);
        }
    }

    public void removeChild(Node node) {
        Validate.isTrue(node.parentNode == this);
        int i11 = node.siblingIndex;
        ensureChildNodes().remove(i11);
        reindexChildren(i11);
        node.parentNode = null;
    }

    public void replaceChild(Node node, Node node2) {
        Validate.isTrue(node.parentNode == this);
        Validate.notNull(node2);
        if (node == node2) {
            return;
        }
        Node node3 = node2.parentNode;
        if (node3 != null) {
            node3.removeChild(node2);
        }
        int i11 = node.siblingIndex;
        ensureChildNodes().set(i11, node2);
        node2.parentNode = this;
        node2.setSiblingIndex(i11);
        node.parentNode = null;
    }

    public void setSiblingIndex(int i11) {
        this.siblingIndex = i11;
    }

    public int siblingIndex() {
        return this.siblingIndex;
    }

    public List<Node> siblingNodes() {
        Node node = this.parentNode;
        if (node == null) {
            return Collections.EMPTY_LIST;
        }
        List<Node> listEnsureChildNodes = node.ensureChildNodes();
        ArrayList arrayList = new ArrayList(listEnsureChildNodes.size() - 1);
        for (Node node2 : listEnsureChildNodes) {
            if (node2 != this) {
                arrayList.add(node2);
            }
        }
        return arrayList;
    }

    @Nullable
    public Node unwrap() {
        Validate.notNull(this.parentNode);
        Node nodeFirstChild = firstChild();
        this.parentNode.addChildren(this.siblingIndex, childNodesAsArray());
        remove();
        return nodeFirstChild;
    }

    private void addSiblingHtml(int i11, String str) {
        Element element;
        Validate.notNull(str);
        Validate.notNull(this.parentNode);
        if (parent() instanceof Element) {
            element = (Element) parent();
        } else {
            element = null;
        }
        this.parentNode.addChildren(i11, (Node[]) NodeUtils.parser(this).parseFragmentInput(str, element, baseUri()).toArray(new Node[0]));
    }

    private Element getDeepChild(Element element) {
        while (element.childrenSize() > 0) {
            element = element.childElementsList().get(0);
        }
        return element;
    }

    private void reindexChildren(int i11) {
        int iChildNodeSize = childNodeSize();
        if (iChildNodeSize != 0) {
            List<Node> listEnsureChildNodes = ensureChildNodes();
            while (i11 < iChildNodeSize) {
                listEnsureChildNodes.get(i11).setSiblingIndex(i11);
                i11++;
            }
        }
    }

    public String absUrl(String str) {
        Validate.notEmpty(str);
        if (hasAttributes() && attributes().hasKeyIgnoreCase(str)) {
            return StringUtil.resolve(baseUri(), attributes().getIgnoreCase(str));
        }
        return "";
    }

    public int attributesSize() {
        if (hasAttributes()) {
            return attributes().size();
        }
        return 0;
    }

    public Node childNode(int i11) {
        return ensureChildNodes().get(i11);
    }

    public List<Node> childNodes() {
        if (childNodeSize() == 0) {
            return EmptyNodes;
        }
        List<Node> listEnsureChildNodes = ensureChildNodes();
        ArrayList arrayList = new ArrayList(listEnsureChildNodes.size());
        arrayList.addAll(listEnsureChildNodes);
        return Collections.unmodifiableList(arrayList);
    }

    public Node[] childNodesAsArray() {
        return (Node[]) ensureChildNodes().toArray(new Node[0]);
    }

    public List<Node> childNodesCopy() {
        List<Node> listEnsureChildNodes = ensureChildNodes();
        ArrayList arrayList = new ArrayList(listEnsureChildNodes.size());
        Iterator<Node> it = listEnsureChildNodes.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo170666clone());
        }
        return arrayList;
    }

    public Node clearAttributes() {
        if (hasAttributes()) {
            Iterator<Attribute> it = attributes().iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
        }
        return this;
    }

    public Node doClone(@Nullable Node node) {
        int i11;
        Document documentOwnerDocument;
        try {
            Node node2 = (Node) super.clone();
            node2.parentNode = node;
            if (node == null) {
                i11 = 0;
            } else {
                i11 = this.siblingIndex;
            }
            node2.siblingIndex = i11;
            if (node == null && !(this instanceof Document) && (documentOwnerDocument = ownerDocument()) != null) {
                Document documentShallowClone = documentOwnerDocument.shallowClone();
                node2.parentNode = documentShallowClone;
                documentShallowClone.ensureChildNodes().add(node2);
            }
            return node2;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    public Node filter(NodeFilter nodeFilter) {
        Validate.notNull(nodeFilter);
        NodeTraversor.filter(nodeFilter, this);
        return this;
    }

    @Nullable
    public Node firstChild() {
        if (childNodeSize() == 0) {
            return null;
        }
        return ensureChildNodes().get(0);
    }

    @Deprecated
    public Node forEachNode(final org.jsoup.helper.Consumer<? super Node> consumer) {
        Validate.notNull(consumer);
        NodeTraversor.traverse(new NodeVisitor() { // from class: org.jsoup.nodes.f
            @Override // org.jsoup.select.NodeVisitor
            public final void head(Node node, int i11) {
                consumer.accept(node);
            }

            @Override // org.jsoup.select.NodeVisitor
            public /* synthetic */ void tail(Node node, int i11) {
                C38543c.m158156a(this, node, i11);
            }
        }, this);
        return this;
    }

    public boolean hasAttr(String str) {
        Validate.notNull(str);
        if (!hasAttributes()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (attributes().hasKeyIgnoreCase(strSubstring) && !absUrl(strSubstring).isEmpty()) {
                return true;
            }
        }
        return attributes().hasKeyIgnoreCase(str);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public <T extends Appendable> T html(T t11) {
        outerHtml(t11);
        return t11;
    }

    @Nullable
    public Node lastChild() {
        int iChildNodeSize = childNodeSize();
        if (iChildNodeSize == 0) {
            return null;
        }
        return ensureChildNodes().get(iChildNodeSize - 1);
    }

    public String normalName() {
        return nodeName();
    }

    @Nullable
    public Document ownerDocument() {
        Node nodeRoot = root();
        if (nodeRoot instanceof Document) {
            return (Document) nodeRoot;
        }
        return null;
    }

    public Node removeAttr(String str) {
        Validate.notNull(str);
        if (hasAttributes()) {
            attributes().removeIgnoreCase(str);
        }
        return this;
    }

    public void reparentChild(Node node) {
        node.setParentNode(this);
    }

    public void replaceWith(Node node) {
        Validate.notNull(node);
        Validate.notNull(this.parentNode);
        this.parentNode.replaceChild(this, node);
    }

    public void setBaseUri(String str) {
        Validate.notNull(str);
        doSetBaseUri(str);
    }

    public void setParentNode(Node node) {
        Validate.notNull(node);
        Node node2 = this.parentNode;
        if (node2 != null) {
            node2.removeChild(this);
        }
        this.parentNode = node;
    }

    public String toString() {
        return outerHtml();
    }

    public Node traverse(NodeVisitor nodeVisitor) {
        Validate.notNull(nodeVisitor);
        NodeTraversor.traverse(nodeVisitor, this);
        return this;
    }

    public Node wrap(String str) {
        Element element;
        Validate.notEmpty(str);
        Node node = this.parentNode;
        if (node != null && (node instanceof Element)) {
            element = (Element) node;
        } else if (this instanceof Element) {
            element = (Element) this;
        } else {
            element = null;
        }
        List<Node> fragmentInput = NodeUtils.parser(this).parseFragmentInput(str, element, baseUri());
        Node node2 = fragmentInput.get(0);
        if (node2 instanceof Element) {
            Element element2 = (Element) node2;
            Element deepChild = getDeepChild(element2);
            Node node3 = this.parentNode;
            if (node3 != null) {
                node3.replaceChild(this, element2);
            }
            deepChild.addChildren(this);
            if (fragmentInput.size() > 0) {
                for (int i11 = 0; i11 < fragmentInput.size(); i11++) {
                    Node node4 = fragmentInput.get(i11);
                    if (element2 != node4) {
                        Node node5 = node4.parentNode;
                        if (node5 != null) {
                            node5.removeChild(node4);
                        }
                        element2.after(node4);
                    }
                }
            }
        }
        return this;
    }

    public void outerHtml(Appendable appendable) {
        NodeTraversor.traverse(new OuterHtmlVisitor(appendable, NodeUtils.outputSettings(this)), this);
    }

    public void addChildren(int i11, Node... nodeArr) {
        Validate.notNull(nodeArr);
        if (nodeArr.length == 0) {
            return;
        }
        List<Node> listEnsureChildNodes = ensureChildNodes();
        Node nodeParent = nodeArr[0].parent();
        if (nodeParent != null && nodeParent.childNodeSize() == nodeArr.length) {
            List<Node> listEnsureChildNodes2 = nodeParent.ensureChildNodes();
            int length = nodeArr.length;
            while (true) {
                int i12 = length - 1;
                if (length > 0) {
                    if (nodeArr[i12] != listEnsureChildNodes2.get(i12)) {
                        break;
                    } else {
                        length = i12;
                    }
                } else {
                    boolean z11 = childNodeSize() == 0;
                    nodeParent.empty();
                    listEnsureChildNodes.addAll(i11, Arrays.asList(nodeArr));
                    int length2 = nodeArr.length;
                    while (true) {
                        int i13 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        }
                        nodeArr[i13].parentNode = this;
                        length2 = i13;
                    }
                    if (z11 && nodeArr[0].siblingIndex == 0) {
                        return;
                    }
                    reindexChildren(i11);
                    return;
                }
            }
        }
        Validate.noNullElements(nodeArr);
        for (Node node : nodeArr) {
            reparentChild(node);
        }
        listEnsureChildNodes.addAll(i11, Arrays.asList(nodeArr));
        reindexChildren(i11);
    }

    public Node attr(String str, String str2) {
        attributes().putIgnoreCase(NodeUtils.parser(this).settings().normalizeAttribute(str), str2);
        return this;
    }

    public void nodelistChanged() {
    }
}
