package g40;

import java.util.regex.Pattern;
import org.commonmark.internal.Bracket;
import org.commonmark.internal.util.Escaping;
import org.commonmark.node.Image;
import org.commonmark.node.Link;
import org.commonmark.node.LinkReferenceDefinition;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33241e extends AbstractC33245i {

    /* renamed from: g */
    public static final Pattern f127657g = C33246j.f127676p;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    @Override // g40.AbstractC33245i
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Node mo134917e() {
        String destination;
        String title;
        boolean z11;
        boolean z12 = true;
        int i11 = this.f127668d + 1;
        this.f127668d = i11;
        Bracket bracketM134924b = m134924b();
        if (bracketM134924b == null) {
            return m134937q("]");
        }
        if (!bracketM134924b.allowed) {
            m134933l();
            return m134937q("]");
        }
        if (m134931j() == '(') {
            this.f127668d++;
            m134936p();
            destination = m134928g();
            if (destination != null) {
                m134936p();
                Pattern pattern = f127657g;
                String str = this.f127667c;
                int i12 = this.f127668d;
                if (pattern.matcher(str.substring(i12 - 1, i12)).matches()) {
                    title = m134930i();
                    m134936p();
                } else {
                    title = null;
                }
                if (m134931j() == ')') {
                    this.f127668d++;
                    z11 = true;
                    if (z11) {
                        int i13 = this.f127668d;
                        m134929h();
                        int i14 = this.f127668d - i13;
                        String strSubstring = i14 > 2 ? this.f127667c.substring(i13, i14 + i13) : !bracketM134924b.bracketAfter ? this.f127667c.substring(bracketM134924b.index, i11) : null;
                        if (strSubstring != null) {
                            LinkReferenceDefinition linkReferenceDefinition = this.f127665a.getLinkReferenceDefinition(Escaping.normalizeReference(strSubstring));
                            if (linkReferenceDefinition != null) {
                                destination = linkReferenceDefinition.getDestination();
                                title = linkReferenceDefinition.getTitle();
                            } else {
                                z12 = z11;
                            }
                        }
                    }
                    if (z12) {
                        this.f127668d = i11;
                        if (!this.f127669e) {
                            return null;
                        }
                        m134933l();
                        return m134937q("]");
                    }
                    Node image = bracketM134924b.image ? new Image(destination, title) : new Link(destination, title);
                    Node next = bracketM134924b.node.getNext();
                    while (next != null) {
                        Node next2 = next.getNext();
                        image.appendChild(next);
                        next = next2;
                    }
                    m134932k(bracketM134924b.previousDelimiter);
                    AbstractC33244h.m134919a(image);
                    bracketM134924b.node.unlink();
                    m134933l();
                    if (!bracketM134924b.image) {
                        for (Bracket bracketM134924b2 = m134924b(); bracketM134924b2 != null; bracketM134924b2 = bracketM134924b2.previous) {
                            if (!bracketM134924b2.image) {
                                bracketM134924b2.allowed = false;
                            }
                        }
                    }
                    return image;
                }
                this.f127668d = i11;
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

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return ']';
    }
}
