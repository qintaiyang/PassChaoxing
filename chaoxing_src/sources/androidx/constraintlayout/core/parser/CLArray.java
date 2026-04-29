package androidx.constraintlayout.core.parser;

import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class CLArray extends CLContainer {
    public static CLElement allocate(char[] cArr) {
        return new CLArray(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toFormattedJSON(int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        String json = toJSON();
        if (i12 > 0 || json.length() + i11 >= CLElement.MAX_LINE) {
            sb2.append("[\n");
            Iterator<CLElement> it = this.mElements.iterator();
            boolean z11 = true;
            while (it.hasNext()) {
                CLElement next = it.next();
                if (z11) {
                    z11 = false;
                } else {
                    sb2.append(",\n");
                }
                addIndent(sb2, CLElement.BASE_INDENT + i11);
                sb2.append(next.toFormattedJSON(CLElement.BASE_INDENT + i11, i12 - 1));
            }
            sb2.append("\n");
            addIndent(sb2, i11);
            sb2.append("]");
        } else {
            sb2.append(json);
        }
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toJSON() {
        StringBuilder sb2 = new StringBuilder(getDebugName() + "[");
        boolean z11 = true;
        for (int i11 = 0; i11 < this.mElements.size(); i11++) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(this.mElements.get(i11).toJSON());
        }
        return ((Object) sb2) + "]";
    }

    public CLArray(char[] cArr) {
        super(cArr);
    }
}
