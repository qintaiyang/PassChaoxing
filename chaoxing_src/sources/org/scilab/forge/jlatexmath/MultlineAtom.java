package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class MultlineAtom extends Atom {
    public static final int GATHER = 1;
    public static final int GATHERED = 2;
    public static final int MULTLINE = 0;
    public static SpaceAtom vsep_in = new SpaceAtom(1, 0.0f, 1.0f, 0.0f);
    private ArrayOfAtoms column;
    private boolean isPartial;
    private int type;

    public MultlineAtom(boolean z11, ArrayOfAtoms arrayOfAtoms, int i11) {
        this.isPartial = z11;
        this.column = arrayOfAtoms;
        this.type = i11;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        int i11;
        ArrayOfAtoms arrayOfAtoms;
        int i12;
        float textwidth = teXEnvironment.getTextwidth();
        if (textwidth != Float.POSITIVE_INFINITY) {
            int i13 = 2;
            if (this.type != 2) {
                VerticalBox verticalBox = new VerticalBox();
                Atom atom = this.column.array.get(0).get(0);
                if (this.type == 1) {
                    i11 = 2;
                } else {
                    i11 = 0;
                }
                int i14 = atom.alignment;
                if (i14 != -1) {
                    i11 = i14;
                }
                verticalBox.add(new HorizontalBox(atom.createBox(teXEnvironment), textwidth, i11));
                Box boxCreateBox = vsep_in.createBox(teXEnvironment);
                int i15 = 1;
                while (true) {
                    arrayOfAtoms = this.column;
                    i12 = arrayOfAtoms.row;
                    if (i15 >= i12 - 1) {
                        break;
                    }
                    Atom atom2 = arrayOfAtoms.array.get(i15).get(0);
                    int i16 = atom2.alignment;
                    if (i16 == -1) {
                        i16 = 2;
                    }
                    verticalBox.add(boxCreateBox);
                    verticalBox.add(new HorizontalBox(atom2.createBox(teXEnvironment), textwidth, i16));
                    i15++;
                }
                if (i12 > 1) {
                    Atom atom3 = arrayOfAtoms.array.get(i12 - 1).get(0);
                    if (this.type != 1) {
                        i13 = 1;
                    }
                    int i17 = atom3.alignment;
                    if (i17 != -1) {
                        i13 = i17;
                    }
                    verticalBox.add(boxCreateBox);
                    verticalBox.add(new HorizontalBox(atom3.createBox(teXEnvironment), textwidth, i13));
                }
                float height = (verticalBox.getHeight() + verticalBox.getDepth()) / 2.0f;
                verticalBox.setHeight(height);
                verticalBox.setDepth(height);
                return verticalBox;
            }
        }
        return new MatrixAtom(this.isPartial, this.column, "").createBox(teXEnvironment);
    }

    public MultlineAtom(ArrayOfAtoms arrayOfAtoms, int i11) {
        this(false, arrayOfAtoms, i11);
    }
}
