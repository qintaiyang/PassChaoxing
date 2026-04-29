package g40;

import androidx.core.net.MailTo;
import java.util.regex.Pattern;
import kotlin.text.C36700v0;
import org.commonmark.node.Link;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33237a extends AbstractC33245i {

    /* renamed from: g */
    public static final Pattern f127652g = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");

    /* renamed from: h */
    public static final Pattern f127653h = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");

    @Override // g40.AbstractC33245i
    /* renamed from: e */
    public Node mo134917e() {
        String strM134926d = m134926d(f127652g);
        if (strM134926d != null) {
            String strSubstring = strM134926d.substring(1, strM134926d.length() - 1);
            Link link = new Link(MailTo.MAILTO_SCHEME + strSubstring, null);
            link.appendChild(new Text(strSubstring));
            return link;
        }
        String strM134926d2 = m134926d(f127653h);
        if (strM134926d2 == null) {
            return null;
        }
        String strSubstring2 = strM134926d2.substring(1, strM134926d2.length() - 1);
        Link link2 = new Link(strSubstring2, null);
        link2.appendChild(new Text(strSubstring2));
        return link2;
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return C36700v0.f136561e;
    }
}
