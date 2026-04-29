package io.noties.markwon;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.InterfaceC34313m;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.BulletList;
import org.commonmark.node.Code;
import org.commonmark.node.CustomBlock;
import org.commonmark.node.CustomNode;
import org.commonmark.node.Document;
import org.commonmark.node.Emphasis;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Image;
import org.commonmark.node.IndentedCodeBlock;
import org.commonmark.node.Link;
import org.commonmark.node.LinkReferenceDefinition;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34315o implements InterfaceC34313m {

    /* renamed from: a */
    public final C34216g f129825a;

    /* renamed from: b */
    public final InterfaceC34326x f129826b;

    /* renamed from: c */
    public final C34193b0 f129827c;

    /* renamed from: d */
    public final Map<Class<? extends Node>, InterfaceC34313m.c<? extends Node>> f129828d;

    /* renamed from: e */
    public final InterfaceC34313m.a f129829e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.o$a */
    public static class a implements InterfaceC34313m.b {

        /* renamed from: a */
        public final Map<Class<? extends Node>, InterfaceC34313m.c<? extends Node>> f129830a = new HashMap();

        /* renamed from: b */
        public InterfaceC34313m.a f129831b;

        @Override // io.noties.markwon.InterfaceC34313m.b
        @NonNull
        /* renamed from: a */
        public <N extends Node> InterfaceC34313m.b mo137780a(@NonNull Class<N> cls, @Nullable InterfaceC34313m.c<? super N> cVar) {
            if (cVar == null) {
                this.f129830a.remove(cls);
                return this;
            }
            this.f129830a.put(cls, cVar);
            return this;
        }

        @Override // io.noties.markwon.InterfaceC34313m.b
        @NonNull
        /* renamed from: b */
        public InterfaceC34313m mo137781b(@NonNull C34216g c34216g, @NonNull InterfaceC34326x interfaceC34326x) {
            InterfaceC34313m.a c34192b = this.f129831b;
            if (c34192b == null) {
                c34192b = new C34192b();
            }
            return new C34315o(c34216g, interfaceC34326x, new C34193b0(), Collections.unmodifiableMap(this.f129830a), c34192b);
        }

        @Override // io.noties.markwon.InterfaceC34313m.b
        @NonNull
        /* renamed from: c */
        public InterfaceC34313m.b mo137782c(@NonNull InterfaceC34313m.a aVar) {
            this.f129831b = aVar;
            return this;
        }
    }

    @Override // org.commonmark.node.Visitor
    public void visit(BlockQuote blockQuote) {
        m137785m(blockQuote);
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: a */
    public void mo137768a(int i11, @Nullable Object obj) {
        C34193b0 c34193b0 = this.f129827c;
        C34193b0.m137407o(c34193b0, obj, i11, c34193b0.length());
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: b */
    public <N extends Node> void mo137769b(@NonNull Class<N> cls, int i11) {
        InterfaceC34191a0 interfaceC34191a0Mo137761b = this.f129825a.m137607f().mo137761b(cls);
        if (interfaceC34191a0Mo137761b != null) {
            mo137768a(i11, interfaceC34191a0Mo137761b.mo137403a(this.f129825a, this.f129826b));
        }
    }

    @Override // io.noties.markwon.InterfaceC34313m
    @NonNull
    public C34193b0 builder() {
        return this.f129827c;
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: c */
    public void mo137770c(@NonNull Node node) {
        this.f129829e.mo137404a(this, node);
    }

    @Override // io.noties.markwon.InterfaceC34313m
    public void clear() {
        this.f129826b.mo137818a();
        this.f129827c.clear();
    }

    @Override // io.noties.markwon.InterfaceC34313m
    @NonNull
    /* renamed from: d */
    public InterfaceC34326x mo137771d() {
        return this.f129826b;
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: f */
    public <N extends Node> void mo137773f(@NonNull Class<N> cls, int i11) {
        mo137768a(i11, this.f129825a.m137607f().mo137760a(cls).mo137403a(this.f129825a, this.f129826b));
    }

    @Override // io.noties.markwon.InterfaceC34313m
    @NonNull
    /* renamed from: g */
    public C34216g mo137774g() {
        return this.f129825a;
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: h */
    public void mo137775h() {
        if (this.f129827c.length() <= 0 || '\n' == this.f129827c.m137417j()) {
            return;
        }
        this.f129827c.append('\n');
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: k */
    public void mo137778k(@NonNull Node node) {
        this.f129829e.mo137405b(this, node);
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: l */
    public void mo137779l() {
        this.f129827c.append('\n');
    }

    @Override // io.noties.markwon.InterfaceC34313m
    public int length() {
        return this.f129827c.length();
    }

    /* renamed from: m */
    public final void m137785m(@NonNull Node node) {
        InterfaceC34313m.c<? extends Node> cVar = this.f129828d.get(node.getClass());
        if (cVar != null) {
            cVar.mo297a(this, node);
        } else {
            visitChildren(node);
        }
    }

    @Override // org.commonmark.node.Visitor
    public void visit(BulletList bulletList) {
        m137785m(bulletList);
    }

    public C34315o(@NonNull C34216g c34216g, @NonNull InterfaceC34326x interfaceC34326x, @NonNull C34193b0 c34193b0, @NonNull Map<Class<? extends Node>, InterfaceC34313m.c<? extends Node>> map, @NonNull InterfaceC34313m.a aVar) {
        this.f129825a = c34216g;
        this.f129826b = interfaceC34326x;
        this.f129827c = c34193b0;
        this.f129828d = map;
        this.f129829e = aVar;
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: e */
    public <N extends Node> void mo137772e(@NonNull N n11, int i11) {
        mo137769b(n11.getClass(), i11);
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: i */
    public <N extends Node> void mo137776i(@NonNull N n11, int i11) {
        mo137773f(n11.getClass(), i11);
    }

    @Override // io.noties.markwon.InterfaceC34313m
    /* renamed from: j */
    public boolean mo137777j(@NonNull Node node) {
        if (node.getNext() != null) {
            return true;
        }
        return false;
    }

    @Override // org.commonmark.node.Visitor
    public void visit(Code code) {
        m137785m(code);
    }

    @Override // io.noties.markwon.InterfaceC34313m
    public void visitChildren(@NonNull Node node) {
        Node firstChild = node.getFirstChild();
        while (firstChild != null) {
            Node next = firstChild.getNext();
            firstChild.accept(this);
            firstChild = next;
        }
    }

    @Override // org.commonmark.node.Visitor
    public void visit(Document document) {
        m137785m(document);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(Emphasis emphasis) {
        m137785m(emphasis);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(FencedCodeBlock fencedCodeBlock) {
        m137785m(fencedCodeBlock);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(HardLineBreak hardLineBreak) {
        m137785m(hardLineBreak);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(Heading heading) {
        m137785m(heading);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(ThematicBreak thematicBreak) {
        m137785m(thematicBreak);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(HtmlInline htmlInline) {
        m137785m(htmlInline);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(HtmlBlock htmlBlock) {
        m137785m(htmlBlock);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(Image image) {
        m137785m(image);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(IndentedCodeBlock indentedCodeBlock) {
        m137785m(indentedCodeBlock);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(Link link) {
        m137785m(link);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(ListItem listItem) {
        m137785m(listItem);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(OrderedList orderedList) {
        m137785m(orderedList);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(Paragraph paragraph) {
        m137785m(paragraph);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(SoftLineBreak softLineBreak) {
        m137785m(softLineBreak);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(StrongEmphasis strongEmphasis) {
        m137785m(strongEmphasis);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(Text text) {
        m137785m(text);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(LinkReferenceDefinition linkReferenceDefinition) {
        m137785m(linkReferenceDefinition);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(CustomBlock customBlock) {
        m137785m(customBlock);
    }

    @Override // org.commonmark.node.Visitor
    public void visit(CustomNode customNode) {
        m137785m(customNode);
    }
}
