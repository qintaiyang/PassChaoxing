package g40;

import java.util.regex.Pattern;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33238b extends AbstractC33245i {

    /* renamed from: g */
    public static final Pattern f127654g = C33246j.f127675o;

    @Override // g40.AbstractC33245i
    /* renamed from: e */
    public Node mo134917e() {
        this.f127668d++;
        if (m134931j() == '\n') {
            HardLineBreak hardLineBreak = new HardLineBreak();
            this.f127668d++;
            return hardLineBreak;
        }
        if (m134931j() == '(' || m134931j() == '[') {
            return null;
        }
        if (this.f127668d < this.f127667c.length()) {
            Pattern pattern = f127654g;
            String str = this.f127667c;
            int i11 = this.f127668d;
            if (pattern.matcher(str.substring(i11, i11 + 1)).matches()) {
                String str2 = this.f127667c;
                int i12 = this.f127668d;
                Text textM134938r = m134938r(str2, i12, i12 + 1);
                this.f127668d++;
                return textM134938r;
            }
        }
        return m134937q("\\");
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return '\\';
    }
}
