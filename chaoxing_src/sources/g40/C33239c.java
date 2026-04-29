package g40;

import io.noties.markwon.ext.latex.C34207e;
import java.util.regex.Pattern;
import org.commonmark.internal.util.Parsing;
import org.commonmark.node.Code;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33239c extends AbstractC33245i {

    /* renamed from: g */
    public static final Pattern f127655g = Pattern.compile("`+");

    /* renamed from: h */
    public static final Pattern f127656h = Pattern.compile("^`+");

    @Override // g40.AbstractC33245i
    /* renamed from: e */
    public Node mo134917e() {
        String strM134926d;
        String strM134926d2 = m134926d(f127656h);
        if (strM134926d2 == null) {
            return null;
        }
        int i11 = this.f127668d;
        do {
            try {
                strM134926d = m134926d(f127655g);
            } catch (Exception unused) {
            }
            if (strM134926d == null) {
                this.f127668d = i11;
                return m134937q(strM134926d2);
            }
        } while (!strM134926d.equals(strM134926d2));
        Code code = new Code();
        String strReplace = this.f127667c.substring(i11, this.f127668d - strM134926d2.length()).replace('\n', C34207e.f129636e);
        if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && Parsing.hasNonSpace(strReplace)) {
            strReplace = strReplace.substring(1, strReplace.length() - 1);
        }
        code.setLiteral(strReplace);
        return code;
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return '`';
    }
}
