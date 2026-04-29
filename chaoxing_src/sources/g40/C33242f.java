package g40;

import java.util.regex.Pattern;
import kotlin.text.C36700v0;
import org.commonmark.internal.util.Html5Entities;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33242f extends AbstractC33245i {

    /* renamed from: g */
    public static final Pattern f127658g = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // g40.AbstractC33245i
    /* renamed from: e */
    public Node mo134917e() {
        String strM134926d = m134926d(f127658g);
        if (strM134926d != null) {
            return m134937q(Html5Entities.entityToString(strM134926d));
        }
        return null;
    }

    @Override // g40.AbstractC33245i
    /* renamed from: o */
    public char mo134918o() {
        return C36700v0.f136560d;
    }
}
