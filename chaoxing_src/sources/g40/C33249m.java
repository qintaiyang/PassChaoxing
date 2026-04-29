package g40;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.Node;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.Text;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33249m extends AbstractC33245i {

    /* renamed from: g */
    public static final Pattern f127697g = Pattern.compile(" *$");

    @Override // g40.AbstractC33245i
    /* renamed from: e */
    public Node mo134917e() {
        this.f127668d++;
        Node lastChild = this.f127666b.getLastChild();
        if (lastChild instanceof Text) {
            Text text = (Text) lastChild;
            if (text.getLiteral().endsWith(" ")) {
                String literal = text.getLiteral();
                Matcher matcher = f127697g.matcher(literal);
                int iEnd = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (iEnd > 0) {
                    text.setLiteral(literal.substring(0, literal.length() - iEnd));
                }
                return iEnd >= 2 ? new HardLineBreak() : new SoftLineBreak();
            }
        }
        return new SoftLineBreak();
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return '\n';
    }
}
