package org.jsoup.select;

import javax.annotation.Nullable;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Collector {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FirstFinder implements NodeFilter {
        private final Evaluator eval;

        @Nullable
        private Element evalRoot = null;

        @Nullable
        private Element match = null;

        @Nullable
        public Element find(Element element, Element element2) {
            this.evalRoot = element;
            this.match = null;
            NodeTraversor.filter(this, element2);
            return this.match;
        }

        @Override // org.jsoup.select.NodeFilter
        public NodeFilter.FilterResult head(Node node, int i11) {
            if (node instanceof Element) {
                Element element = (Element) node;
                if (this.eval.matches(this.evalRoot, element)) {
                    this.match = element;
                    return NodeFilter.FilterResult.STOP;
                }
            }
            return NodeFilter.FilterResult.CONTINUE;
        }

        @Override // org.jsoup.select.NodeFilter
        public NodeFilter.FilterResult tail(Node node, int i11) {
            return NodeFilter.FilterResult.CONTINUE;
        }

        public FirstFinder(Evaluator evaluator) {
            this.eval = evaluator;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m158152a(Evaluator evaluator, Element element, Elements elements, Node node, int i11) {
        if (node instanceof Element) {
            Element element2 = (Element) node;
            if (evaluator.matches(element, element2)) {
                elements.add(element2);
            }
        }
    }

    public static Elements collect(final Evaluator evaluator, final Element element) {
        final Elements elements = new Elements();
        NodeTraversor.traverse(new NodeVisitor() { // from class: org.jsoup.select.a
            @Override // org.jsoup.select.NodeVisitor
            public final void head(Node node, int i11) {
                Collector.m158152a(evaluator, element, elements, node, i11);
            }

            @Override // org.jsoup.select.NodeVisitor
            public /* synthetic */ void tail(Node node, int i11) {
                C38543c.m158156a(this, node, i11);
            }
        }, element);
        return elements;
    }

    @Nullable
    public static Element findFirst(Evaluator evaluator, Element element) {
        return new FirstFinder(evaluator).find(element, element);
    }

    private Collector() {
    }
}
