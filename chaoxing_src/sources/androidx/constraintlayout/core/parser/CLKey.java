package androidx.constraintlayout.core.parser;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class CLKey extends CLContainer {
    private static ArrayList<String> sections;

    public static CLElement allocate(char[] cArr) {
        return new CLKey(cArr);
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        sections = arrayList;
        arrayList.add("ConstraintSets");
        sections.add("Variables");
        sections.add("Generate");
        sections.add("Transitions");
        sections.add("KeyFrames");
        sections.add("KeyAttributes");
        sections.add("KeyPositions");
        sections.add("KeyCycles");
    }

    public static CLElement allocate(String str, CLElement cLElement) {
        CLKey cLKey = new CLKey(str.toCharArray());
        cLKey.setStart(0L);
        cLKey.setEnd(str.length() - 1);
        cLKey.set(cLElement);
        return cLKey;
    }

    public CLElement getValue() {
        if (this.mElements.size() > 0) {
            return this.mElements.get(0);
        }
        return null;
    }

    public void set(CLElement cLElement) {
        if (this.mElements.size() > 0) {
            this.mElements.set(0, cLElement);
        } else {
            this.mElements.add(cLElement);
        }
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toFormattedJSON(int i11, int i12) {
        StringBuilder sb2 = new StringBuilder(getDebugName());
        addIndent(sb2, i11);
        String strContent = content();
        if (this.mElements.size() <= 0) {
            return strContent + ": <> ";
        }
        sb2.append(strContent);
        sb2.append(": ");
        if (sections.contains(strContent)) {
            i12 = 3;
        }
        if (i12 > 0) {
            sb2.append(this.mElements.get(0).toFormattedJSON(i11, i12 - 1));
        } else {
            String json = this.mElements.get(0).toJSON();
            if (json.length() + i11 < CLElement.MAX_LINE) {
                sb2.append(json);
            } else {
                sb2.append(this.mElements.get(0).toFormattedJSON(i11, i12 - 1));
            }
        }
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toJSON() {
        if (this.mElements.size() <= 0) {
            return getDebugName() + content() + ": <> ";
        }
        return getDebugName() + content() + ": " + this.mElements.get(0).toJSON();
    }

    public CLKey(char[] cArr) {
        super(cArr);
    }

    public String getName() {
        return content();
    }
}
