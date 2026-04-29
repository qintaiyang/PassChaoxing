package g40;

import org.commonmark.internal.Bracket;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33240d extends AbstractC33245i {
    @Override // g40.AbstractC33245i
    /* renamed from: e */
    public Node mo134917e() {
        int i11 = this.f127668d;
        this.f127668d = i11 + 1;
        if (m134931j() != '[') {
            return null;
        }
        this.f127668d++;
        Text textM134937q = m134937q("![");
        m134923a(Bracket.image(textM134937q, i11 + 1, m134924b(), m134925c()));
        return textM134937q;
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return '!';
    }
}
