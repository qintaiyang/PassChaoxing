package org.jsoup.nodes;

import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import java.io.IOException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TextNode extends LeafNode {
    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ String attr(String str) {
        return super.attr(str);
    }

    public String text() {
        return StringUtil.normaliseWhitespace(getWholeText());
    }

    public static String stripLeadingWhitespace(String str) {
        return str.replaceFirst("^\\s+", "");
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Node attr(String str, String str2) {
        return super.attr(str, str2);
    }

    @Override // org.jsoup.nodes.Node
    public String nodeName() {
        return "#text";
    }

    public TextNode text(String str) {
        coreValue(str);
        return this;
    }

    public TextNode(String str) {
        this.value = str;
    }

    public static TextNode createFromEncoded(String str) {
        return new TextNode(Entities.unescape(str));
    }

    public static boolean lastCharIsWhitespace(StringBuilder sb2) {
        if (sb2.length() != 0 && sb2.charAt(sb2.length() - 1) == ' ') {
            return true;
        }
        return false;
    }

    public static String normaliseWhitespace(String str) {
        return StringUtil.normaliseWhitespace(str);
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ String absUrl(String str) {
        return super.absUrl(str);
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ String baseUri() {
        return super.baseUri();
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ int childNodeSize() {
        return super.childNodeSize();
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: clone */
    public TextNode mo170666clone() {
        return (TextNode) super.mo170666clone();
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Node empty() {
        return super.empty();
    }

    public String getWholeText() {
        return coreValue();
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ boolean hasAttr(String str) {
        return super.hasAttr(str);
    }

    public boolean isBlank() {
        return StringUtil.isBlank(coreValue());
    }

    @Override // org.jsoup.nodes.Node
    public void outerHtmlHead(Appendable appendable, int i11, Document.OutputSettings outputSettings) throws IOException {
        Element element;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean zPrettyPrint = outputSettings.prettyPrint();
        Node node = this.parentNode;
        if (node instanceof Element) {
            element = (Element) node;
        } else {
            element = null;
        }
        boolean z16 = true;
        if (zPrettyPrint && !Element.preserveWhitespace(node)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (element != null && (element.tag().isBlock() || element.tag().formatAsBlock())) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z11) {
            if ((z12 && this.siblingIndex == 0) || (this.parentNode instanceof Document)) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (!z12 || nextSibling() != null) {
                z16 = false;
            }
            Node nodeNextSibling = nextSibling();
            Node nodePreviousSibling = previousSibling();
            boolean zIsBlank = isBlank();
            if ((((nodeNextSibling instanceof Element) && ((Element) nodeNextSibling).shouldIndent(outputSettings)) || (((nodeNextSibling instanceof TextNode) && ((TextNode) nodeNextSibling).isBlank()) || ((nodePreviousSibling instanceof Element) && (((Element) nodePreviousSibling).isBlock() || nodePreviousSibling.isNode(BrightRemindSetting.BRIGHT_REMIND))))) && zIsBlank) {
                return;
            }
            if ((this.siblingIndex == 0 && element != null && element.tag().formatAsBlock() && !zIsBlank) || ((outputSettings.outline() && siblingNodes().size() > 0 && !zIsBlank) || (this.siblingIndex > 0 && Node.isNode(nodePreviousSibling, BrightRemindSetting.BRIGHT_REMIND)))) {
                indent(appendable, i11, outputSettings);
            }
            z13 = z15;
            z14 = z16;
        } else {
            z13 = false;
            z14 = false;
        }
        Entities.escape(appendable, coreValue(), outputSettings, false, z11, z13, z14);
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Node removeAttr(String str) {
        return super.removeAttr(str);
    }

    public TextNode splitText(int i11) {
        boolean z11;
        boolean z12;
        String strCoreValue = coreValue();
        if (i11 >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        Validate.isTrue(z11, "Split offset must be not be negative");
        if (i11 < strCoreValue.length()) {
            z12 = true;
        } else {
            z12 = false;
        }
        Validate.isTrue(z12, "Split offset must not be greater than current text length");
        String strSubstring = strCoreValue.substring(0, i11);
        String strSubstring2 = strCoreValue.substring(i11);
        text(strSubstring);
        TextNode textNode = new TextNode(strSubstring2);
        Node node = this.parentNode;
        if (node != null) {
            node.addChildren(siblingIndex() + 1, textNode);
        }
        return textNode;
    }

    @Override // org.jsoup.nodes.Node
    public String toString() {
        return outerHtml();
    }

    @Override // org.jsoup.nodes.Node
    public void outerHtmlTail(Appendable appendable, int i11, Document.OutputSettings outputSettings) throws IOException {
    }
}
