package z30;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import g40.AbstractC33245i;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.commonmark.internal.Bracket;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41866a extends AbstractC33245i {

    /* renamed from: g */
    public static final Pattern f151957g = Pattern.compile("\\[ref_(\\d+)\\]");

    @Override // g40.AbstractC33245i
    @Nullable
    /* renamed from: e */
    public Node mo134917e() {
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
        C41867b c41867b = null;
        try {
            String strSubstring = this.f127667c.substring(bracketM134924b.index, i11);
            if (!TextUtils.isEmpty(strSubstring)) {
                Matcher matcher = f151957g.matcher(strSubstring);
                if (matcher.find()) {
                    String strGroup = matcher.group(1);
                    C41867b c41867b2 = new C41867b();
                    c41867b2.m169300d(strSubstring);
                    c41867b2.m169299c(strGroup);
                    c41867b = c41867b2;
                }
            }
            if (c41867b != null) {
                Node next = bracketM134924b.node.getNext();
                while (next != null) {
                    Node next2 = next.getNext();
                    next.unlink();
                    next = next2;
                }
                bracketM134924b.node.unlink();
                m134933l();
            }
        } catch (Exception unused) {
        }
        if (c41867b != null) {
            return c41867b;
        }
        this.f127668d = i11;
        if (!this.f127669e) {
            return c41867b;
        }
        m134933l();
        return m134937q("]");
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return ']';
    }
}
