package g40;

import java.util.regex.Pattern;
import kotlin.text.C36700v0;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33243g extends AbstractC33245i {

    /* renamed from: g */
    public static final String f127659g = "<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->";

    /* renamed from: h */
    public static final String f127660h = "[<][?].*?[?][>]";

    /* renamed from: i */
    public static final String f127661i = "<![A-Z]+\\s+[^>]*>";

    /* renamed from: j */
    public static final String f127662j = "<!\\[CDATA\\[[\\s\\S]*?\\]\\]>";

    /* renamed from: k */
    public static final String f127663k = "(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)";

    /* renamed from: l */
    public static final Pattern f127664l = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    @Override // g40.AbstractC33245i
    /* renamed from: e */
    public Node mo134917e() {
        String strM134926d = m134926d(f127664l);
        if (strM134926d == null) {
            return null;
        }
        HtmlInline htmlInline = new HtmlInline();
        htmlInline.setLiteral(strM134926d);
        return htmlInline;
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return C36700v0.f136561e;
    }
}
