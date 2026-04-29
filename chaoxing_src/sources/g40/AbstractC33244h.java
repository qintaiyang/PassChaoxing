package g40;

import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC33244h {
    /* renamed from: d */
    public static void m134922d(Node node, Node node2) {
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
                m134920b(text, text2, length);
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
        m134920b(text, text2, length);
    }

    /* renamed from: b */
    public static void m134920b(Text text, Text text2, int i11) {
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

    /* renamed from: c */
    public static void m134921c(Node node, Node node2) {
        if (node == node2 || node.getNext() == node2) {
            return;
        }
        m134922d(node.getNext(), node2.getPrevious());
    }

    /* renamed from: a */
    public static void m134919a(Node node) {
        if (node.getFirstChild() == node.getLastChild()) {
            return;
        }
        m134922d(node.getFirstChild(), node.getLastChild());
    }
}
