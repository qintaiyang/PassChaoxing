package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class MulticolumnAtom extends Atom {
    protected int afterVlines;
    protected int align;
    protected int beforeVlines;
    protected int col;
    protected Atom cols;

    /* renamed from: n */
    protected int f141526n;
    protected int row;

    /* renamed from: w */
    protected float f141527w = 0.0f;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.f141527w == 0.0f ? this.cols.createBox(teXEnvironment) : new HorizontalBox(this.cols.createBox(teXEnvironment), this.f141527w, this.align);
        boxCreateBox.type = 12;
        return boxCreateBox;
    }

    public int getCol() {
        return this.col;
    }

    public int getRow() {
        return this.row;
    }

    public int getSkipped() {
        return this.f141526n;
    }

    public boolean hasRightVline() {
        return this.afterVlines != 0;
    }

    public void setRowColumn(int i11, int i12) {
        this.row = i11;
        this.col = i12;
    }

    public void setWidth(float f11) {
        this.f141527w = f11;
    }

    public MulticolumnAtom(int i11, String str, Atom atom) {
        this.f141526n = i11 < 1 ? 1 : i11;
        this.cols = atom;
        this.align = parseAlign(str);
    }

    private int parseAlign(String str) {
        int length = str.length();
        int i11 = 0;
        int i12 = 2;
        boolean z11 = true;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != 'c') {
                if (cCharAt != 'l') {
                    if (cCharAt != 'r') {
                        if (cCharAt == '|') {
                            if (z11) {
                                this.beforeVlines = 1;
                            } else {
                                this.afterVlines = 1;
                            }
                            while (true) {
                                int i13 = i11 + 1;
                                if (i13 < length) {
                                    if (str.charAt(i13) != '|') {
                                        break;
                                    }
                                    if (z11) {
                                        this.beforeVlines++;
                                    } else {
                                        this.afterVlines++;
                                    }
                                    i11 = i13;
                                } else {
                                    i11 = i13;
                                    break;
                                }
                            }
                        }
                        i11++;
                    } else {
                        i12 = 1;
                    }
                } else {
                    i12 = 0;
                }
            } else {
                i12 = 2;
            }
            z11 = false;
            i11++;
        }
        return i12;
    }
}
