package io.noties.markwon.core;

import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.noties.markwon.AbstractC34190a;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34191a0;
import io.noties.markwon.InterfaceC34311k;
import io.noties.markwon.InterfaceC34313m;
import io.noties.markwon.InterfaceC34326x;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.ext.latex.C34207e;
import io.noties.markwon.image.AbstractC34303g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.text.C36700v0;
import org.commonmark.node.Block;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.BulletList;
import org.commonmark.node.Code;
import org.commonmark.node.Emphasis;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.Image;
import org.commonmark.node.IndentedCodeBlock;
import org.commonmark.node.Link;
import org.commonmark.node.ListBlock;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;
import p794nx.C38027b;
import w30.C41117b;
import x30.C41292a;
import x30.C41293b;
import x30.C41294c;
import x30.C41295d;
import x30.C41296e;
import x30.C41297f;
import x30.C41298g;
import x30.C41299h;
import x30.C41300i;
import y30.C41533j;
import y30.C41536m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.core.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34195a extends AbstractC34190a {

    /* renamed from: a */
    public final List<p> f129600a = new ArrayList(0);

    /* renamed from: b */
    public boolean f129601b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$g */
    public class g implements InterfaceC34313m.c<Text> {
        public g() {
        }

        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Text text) {
            String literal = text.getLiteral();
            interfaceC34313m.builder().m137414f(literal);
            if (!C34195a.this.f129600a.isEmpty()) {
                int length = interfaceC34313m.length() - literal.length();
                Iterator it = C34195a.this.f129600a.iterator();
                while (it.hasNext()) {
                    ((p) it.next()).m137468a(interfaceC34313m, literal, length);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$m */
    public class m implements InterfaceC34313m.c<IndentedCodeBlock> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull IndentedCodeBlock indentedCodeBlock) {
            C34195a.m137436N(interfaceC34313m, null, indentedCodeBlock.getLiteral(), indentedCodeBlock);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$p */
    public interface p {
        /* renamed from: a */
        void m137468a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull String str, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$a */
    public class a implements InterfaceC34313m.c<ThematicBreak> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull ThematicBreak thematicBreak) {
            interfaceC34313m.mo137770c(thematicBreak);
            int length = interfaceC34313m.length();
            interfaceC34313m.builder().append(C36700v0.f136563g);
            interfaceC34313m.mo137772e(thematicBreak, length);
            interfaceC34313m.mo137778k(thematicBreak);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$b */
    public class b implements InterfaceC34313m.c<Heading> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Heading heading) {
            interfaceC34313m.mo137770c(heading);
            int length = interfaceC34313m.length();
            interfaceC34313m.visitChildren(heading);
            CoreProps.f129595d.m137813h(interfaceC34313m.mo137771d(), Integer.valueOf(heading.getLevel()));
            interfaceC34313m.mo137772e(heading, length);
            interfaceC34313m.mo137778k(heading);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$c */
    public class c implements InterfaceC34313m.c<SoftLineBreak> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull SoftLineBreak softLineBreak) {
            interfaceC34313m.builder().append(C34207e.f129636e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$d */
    public class d implements InterfaceC34313m.c<HardLineBreak> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull HardLineBreak hardLineBreak) {
            interfaceC34313m.mo137775h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$e */
    public class e implements InterfaceC34313m.c<Paragraph> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Paragraph paragraph) {
            boolean zM137426C = C34195a.m137426C(paragraph);
            if (!zM137426C) {
                interfaceC34313m.mo137770c(paragraph);
            }
            int length = interfaceC34313m.length();
            interfaceC34313m.visitChildren(paragraph);
            CoreProps.f129597f.m137813h(interfaceC34313m.mo137771d(), Boolean.valueOf(zM137426C));
            interfaceC34313m.mo137772e(paragraph, length);
            if (!zM137426C) {
                interfaceC34313m.mo137778k(paragraph);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$f */
    public class f implements InterfaceC34313m.c<Link> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Link link) {
            int length = interfaceC34313m.length();
            interfaceC34313m.visitChildren(link);
            CoreProps.f129596e.m137813h(interfaceC34313m.mo137771d(), link.getDestination());
            interfaceC34313m.mo137772e(link, length);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$h */
    public class h implements InterfaceC34313m.c<StrongEmphasis> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull StrongEmphasis strongEmphasis) {
            int length = interfaceC34313m.length();
            interfaceC34313m.visitChildren(strongEmphasis);
            interfaceC34313m.mo137772e(strongEmphasis, length);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$i */
    public class i implements InterfaceC34313m.c<Emphasis> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Emphasis emphasis) {
            int length = interfaceC34313m.length();
            interfaceC34313m.visitChildren(emphasis);
            interfaceC34313m.mo137772e(emphasis, length);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$j */
    public class j implements InterfaceC34313m.c<BlockQuote> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull BlockQuote blockQuote) {
            interfaceC34313m.mo137770c(blockQuote);
            int length = interfaceC34313m.length();
            interfaceC34313m.visitChildren(blockQuote);
            interfaceC34313m.mo137772e(blockQuote, length);
            interfaceC34313m.mo137778k(blockQuote);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$k */
    public class k implements InterfaceC34313m.c<Code> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Code code) {
            int length = interfaceC34313m.length();
            interfaceC34313m.builder().append(C36700v0.f136563g).m137414f(code.getLiteral()).append(C36700v0.f136563g);
            interfaceC34313m.mo137772e(code, length);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$l */
    public class l implements InterfaceC34313m.c<FencedCodeBlock> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull FencedCodeBlock fencedCodeBlock) {
            C34195a.m137436N(interfaceC34313m, fencedCodeBlock.getInfo(), fencedCodeBlock.getLiteral(), fencedCodeBlock);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$n */
    public class n implements InterfaceC34313m.c<Image> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Image image) {
            InterfaceC34191a0 interfaceC34191a0Mo137761b = interfaceC34313m.mo137774g().m137607f().mo137761b(Image.class);
            if (interfaceC34191a0Mo137761b == null) {
                interfaceC34313m.visitChildren(image);
                return;
            }
            int length = interfaceC34313m.length();
            interfaceC34313m.visitChildren(image);
            if (length == interfaceC34313m.length()) {
                interfaceC34313m.builder().append(C38027b.f140451m);
            }
            C34216g c34216gMo137774g = interfaceC34313m.mo137774g();
            boolean z11 = image.getParent() instanceof Link;
            String strMo134002b = c34216gMo137774g.m137604c().mo134002b(image.getDestination());
            InterfaceC34326x interfaceC34326xMo137771d = interfaceC34313m.mo137771d();
            AbstractC34303g.f129803a.m137813h(interfaceC34326xMo137771d, strMo134002b);
            AbstractC34303g.f129804b.m137813h(interfaceC34326xMo137771d, Boolean.valueOf(z11));
            AbstractC34303g.f129805c.m137813h(interfaceC34326xMo137771d, null);
            interfaceC34313m.mo137768a(length, interfaceC34191a0Mo137761b.mo137403a(c34216gMo137774g, interfaceC34326xMo137771d));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.core.a$o */
    public class o implements InterfaceC34313m.c<ListItem> {
        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull ListItem listItem) {
            int length = interfaceC34313m.length();
            interfaceC34313m.visitChildren(listItem);
            Block parent = listItem.getParent();
            if (parent instanceof OrderedList) {
                OrderedList orderedList = (OrderedList) parent;
                int iM137429F = C34195a.m137429F(orderedList, listItem);
                CoreProps.f129592a.m137813h(interfaceC34313m.mo137771d(), CoreProps.ListItemType.ORDERED);
                CoreProps.f129594c.m137813h(interfaceC34313m.mo137771d(), Integer.valueOf(iM137429F));
                orderedList.setStartNumber(orderedList.getStartNumber() + 1);
            } else {
                CoreProps.f129592a.m137813h(interfaceC34313m.mo137771d(), CoreProps.ListItemType.BULLET);
                CoreProps.f129593b.m137813h(interfaceC34313m.mo137771d(), Integer.valueOf(C34195a.m137430G(listItem)));
            }
            interfaceC34313m.mo137772e(listItem, length);
            if (interfaceC34313m.mo137777j(listItem)) {
                interfaceC34313m.mo137775h();
            }
        }
    }

    /* renamed from: A */
    public static void m137424A(InterfaceC34313m.b bVar) {
        bVar.mo137780a(Image.class, new n());
    }

    /* renamed from: B */
    public static void m137425B(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(IndentedCodeBlock.class, new m());
    }

    /* renamed from: D */
    public static void m137427D(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(Link.class, new f());
    }

    /* renamed from: E */
    public static void m137428E(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(ListItem.class, new o());
    }

    /* renamed from: H */
    public static void m137431H(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(OrderedList.class, new C41117b());
    }

    /* renamed from: I */
    public static void m137432I(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(Paragraph.class, new e());
    }

    /* renamed from: J */
    public static void m137433J(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(SoftLineBreak.class, new c());
    }

    /* renamed from: K */
    public static void m137434K(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(StrongEmphasis.class, new h());
    }

    /* renamed from: M */
    public static void m137435M(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(ThematicBreak.class, new a());
    }

    @VisibleForTesting
    /* renamed from: N */
    public static void m137436N(@NonNull InterfaceC34313m interfaceC34313m, @Nullable String str, @NonNull String str2, @NonNull Node node) {
        if (str2.endsWith("\n")) {
            str2 = str2.substring(0, str2.length() - 1);
        }
        interfaceC34313m.mo137770c(node);
        int length = interfaceC34313m.length();
        interfaceC34313m.builder().append(interfaceC34313m.mo137774g().m137608g().mo136891a(str, str2));
        CoreProps.f129598g.m137813h(interfaceC34313m.mo137771d(), str);
        interfaceC34313m.mo137772e(node, length);
        interfaceC34313m.mo137778k(node);
    }

    /* renamed from: q */
    public static void m137441q(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(BlockQuote.class, new j());
    }

    /* renamed from: r */
    public static void m137442r(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(BulletList.class, new C41117b());
    }

    /* renamed from: s */
    public static void m137443s(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(Code.class, new k());
    }

    @NonNull
    /* renamed from: t */
    public static C34195a m137444t() {
        return new C34195a();
    }

    /* renamed from: u */
    public static void m137445u(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(Emphasis.class, new i());
    }

    @NonNull
    /* renamed from: v */
    public static Set<Class<? extends Block>> m137446v() {
        return new HashSet(Arrays.asList(BlockQuote.class, Heading.class, FencedCodeBlock.class, HtmlBlock.class, ThematicBreak.class, ListBlock.class, IndentedCodeBlock.class));
    }

    /* renamed from: w */
    public static void m137447w(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(FencedCodeBlock.class, new l());
    }

    /* renamed from: x */
    public static void m137448x(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(HardLineBreak.class, new d());
    }

    /* renamed from: z */
    public static void m137449z(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(Heading.class, new b());
    }

    /* renamed from: L */
    public final void m137450L(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(Text.class, new g());
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: c */
    public void mo137400c(@NonNull TextView textView) {
        if (this.f129601b || textView.getMovementMethod() != null) {
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: e */
    public void mo137401e(@NonNull InterfaceC34311k.a aVar) {
        C41293b c41293b = new C41293b();
        aVar.mo137766e(StrongEmphasis.class, new C41299h()).mo137766e(Emphasis.class, new C41295d()).mo137766e(BlockQuote.class, new C41292a()).mo137766e(Code.class, new C41294c()).mo137766e(FencedCodeBlock.class, c41293b).mo137766e(IndentedCodeBlock.class, c41293b).mo137766e(ListItem.class, new C41298g()).mo137766e(Heading.class, new C41296e()).mo137766e(Link.class, new C41297f()).mo137766e(ThematicBreak.class, new C41300i());
    }

    @NonNull
    /* renamed from: p */
    public C34195a m137451p(@NonNull p pVar) {
        this.f129600a.add(pVar);
        return this;
    }

    @NonNull
    /* renamed from: y */
    public C34195a m137452y(boolean z11) {
        this.f129601b = z11;
        return this;
    }

    /* renamed from: C */
    public static boolean m137426C(@NonNull Paragraph paragraph) {
        Block parent = paragraph.getParent();
        if (parent != null) {
            Node parent2 = parent.getParent();
            if (parent2 instanceof ListBlock) {
                return ((ListBlock) parent2).isTight();
            }
            return false;
        }
        return false;
    }

    /* renamed from: F */
    public static int m137429F(@NonNull OrderedList orderedList, @NonNull ListItem listItem) {
        Node firstChild = orderedList.getFirstChild();
        int i11 = 1;
        while (firstChild != null && firstChild != listItem) {
            firstChild = firstChild.getNext();
            i11++;
        }
        return i11;
    }

    /* renamed from: G */
    public static int m137430G(@NonNull Node node) {
        int i11 = 0;
        for (Node parent = node.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ListItem) {
                i11++;
            }
        }
        return i11;
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: d */
    public void mo288d(@NonNull InterfaceC34313m.b bVar) {
        m137450L(bVar);
        m137434K(bVar);
        m137445u(bVar);
        m137441q(bVar);
        m137443s(bVar);
        m137447w(bVar);
        m137425B(bVar);
        m137424A(bVar);
        m137442r(bVar);
        m137431H(bVar);
        m137428E(bVar);
        m137435M(bVar);
        m137449z(bVar);
        m137433J(bVar);
        m137448x(bVar);
        m137432I(bVar);
        m137427D(bVar);
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: k */
    public void mo135772k(@NonNull TextView textView, @NonNull Spanned spanned) {
        C41533j.m168024a(textView, spanned);
        if (spanned instanceof Spannable) {
            C41536m.m168029a((Spannable) spanned, textView);
        }
    }
}
