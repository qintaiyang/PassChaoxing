package org.scilab.forge.jlatexmath;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class MatrixAtom extends Atom {
    public static final int ALIGN = 2;
    public static final int ALIGNAT = 3;
    public static final int ALIGNED = 6;
    public static final int ALIGNEDAT = 7;
    public static final int ARRAY = 0;
    public static final int FLALIGN = 4;
    public static final int MATRIX = 1;
    public static final int SMALLMATRIX = 5;
    private boolean isPartial;
    private ArrayOfAtoms matrix;
    private int[] position;
    private boolean spaceAround;
    private int type;
    private Map<Integer, VlineAtom> vlines;
    public static SpaceAtom hsep = new SpaceAtom(0, 1.0f, 0.0f, 0.0f);
    public static SpaceAtom semihsep = new SpaceAtom(0, 0.5f, 0.0f, 0.0f);
    public static SpaceAtom vsep_in = new SpaceAtom(1, 0.0f, 1.0f, 0.0f);
    public static SpaceAtom vsep_ext_top = new SpaceAtom(1, 0.0f, 0.4f, 0.0f);
    public static SpaceAtom vsep_ext_bot = new SpaceAtom(1, 0.0f, 0.4f, 0.0f);
    private static final Box nullBox = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
    private static SpaceAtom align = new SpaceAtom(2);

    public MatrixAtom(boolean z11, ArrayOfAtoms arrayOfAtoms, String str, boolean z12) throws ParseException, NumberFormatException {
        this.vlines = new HashMap();
        this.isPartial = z11;
        this.matrix = arrayOfAtoms;
        this.type = 0;
        this.spaceAround = z12;
        parsePositions(new StringBuffer(str));
    }

    private void parsePositions(StringBuffer stringBuffer) throws ParseException, NumberFormatException {
        int pos;
        int length = stringBuffer.length();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = stringBuffer.charAt(i11);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    int i12 = i11 + 1;
                    TeXParser teXParser = new TeXParser(this.isPartial, stringBuffer.substring(i12), new TeXFormula(), false);
                    String[] optsArgs = teXParser.getOptsArgs(2, 0);
                    pos = i12 + teXParser.getPos();
                    int i13 = Integer.parseInt(optsArgs[1]);
                    String str = "";
                    for (int i14 = 0; i14 < i13; i14++) {
                        str = str + optsArgs[2];
                    }
                    stringBuffer.insert(pos, str);
                    length = stringBuffer.length();
                } else if (cCharAt == '@') {
                    int i15 = i11 + 1;
                    TeXParser teXParser2 = new TeXParser(this.isPartial, stringBuffer.substring(i15), new TeXFormula(), false);
                    Atom argument = teXParser2.getArgument();
                    this.matrix.col++;
                    int i16 = 0;
                    while (true) {
                        ArrayOfAtoms arrayOfAtoms = this.matrix;
                        if (i16 >= arrayOfAtoms.row) {
                            break;
                        }
                        arrayOfAtoms.array.get(i16).add(arrayList.size(), argument);
                        i16++;
                    }
                    arrayList.add(5);
                    pos = i15 + teXParser2.getPos();
                } else if (cCharAt == 'c') {
                    arrayList.add(2);
                } else if (cCharAt == 'l') {
                    arrayList.add(0);
                } else if (cCharAt == 'r') {
                    arrayList.add(1);
                } else if (cCharAt != '|') {
                    arrayList.add(2);
                } else {
                    int i17 = 1;
                    while (true) {
                        int i18 = i11 + 1;
                        if (i18 >= length) {
                            i11 = i18;
                            break;
                        } else {
                            if (stringBuffer.charAt(i18) != '|') {
                                break;
                            }
                            i17++;
                            i11 = i18;
                        }
                    }
                    this.vlines.put(Integer.valueOf(arrayList.size()), new VlineAtom(i17));
                }
                i11 = pos - 1;
            }
            i11++;
        }
        for (int size = arrayList.size(); size < this.matrix.col; size++) {
            arrayList.add(2);
        }
        if (arrayList.size() == 0) {
            this.position = new int[]{2};
            return;
        }
        Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
        this.position = new int[numArr.length];
        for (int i19 = 0; i19 < numArr.length; i19++) {
            this.position[i19] = numArr[i19].intValue();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01fc  */
    @Override // org.scilab.forge.jlatexmath.Atom
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Box createBox(TeXEnvironment teXEnvironment) {
        TeXEnvironment teXEnvironmentCopy;
        TeXEnvironment teXEnvironment2;
        HorizontalBox horizontalBox;
        float[] fArr;
        int i11;
        Box[] boxArr;
        boolean zHasRightVline;
        float[] fArr2;
        int i12;
        int i13;
        Atom atom;
        MatrixAtom matrixAtom = this;
        ArrayOfAtoms arrayOfAtoms = matrixAtom.matrix;
        int i14 = arrayOfAtoms.row;
        int i15 = arrayOfAtoms.col;
        Box[][] boxArr2 = (Box[][]) Array.newInstance((Class<?>) Box.class, i14, i15);
        float[] fArr3 = new float[i14];
        float[] fArr4 = new float[i14];
        float[] fArr5 = new float[i15];
        float defaultRuleThickness = teXEnvironment.getTeXFont().getDefaultRuleThickness(teXEnvironment.getStyle());
        if (matrixAtom.type == 5) {
            teXEnvironmentCopy = teXEnvironment.copy();
            teXEnvironmentCopy.setStyle(4);
        } else {
            teXEnvironmentCopy = teXEnvironment;
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < i14; i16++) {
            fArr3[i16] = 0.0f;
            fArr4[i16] = 0.0f;
            int i17 = 0;
            while (i17 < i15) {
                try {
                    atom = matrixAtom.matrix.array.get(i16).get(i17);
                } catch (Exception unused) {
                    boxArr2[i16][i17 - 1].type = 11;
                    i17 = i15 - 1;
                    atom = null;
                }
                boxArr2[i16][i17] = atom == null ? nullBox : atom.createBox(teXEnvironmentCopy);
                fArr3[i16] = Math.max(boxArr2[i16][i17].getDepth(), fArr3[i16]);
                fArr4[i16] = Math.max(boxArr2[i16][i17].getHeight(), fArr4[i16]);
                Box box = boxArr2[i16][i17];
                float[] fArr6 = fArr5;
                if (box.type != 12) {
                    fArr6[i17] = Math.max(box.getWidth(), fArr6[i17]);
                } else {
                    MulticolumnAtom multicolumnAtom = (MulticolumnAtom) atom;
                    multicolumnAtom.setRowColumn(i16, i17);
                    arrayList.add(multicolumnAtom);
                }
                i17++;
                fArr5 = fArr6;
            }
        }
        float[] fArr7 = fArr5;
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            MulticolumnAtom multicolumnAtom2 = (MulticolumnAtom) arrayList.get(i18);
            int col = multicolumnAtom2.getCol();
            int row = multicolumnAtom2.getRow();
            int skipped = multicolumnAtom2.getSkipped();
            int i19 = col;
            float f11 = 0.0f;
            while (true) {
                i13 = col + skipped;
                if (i19 >= i13) {
                    break;
                }
                f11 += fArr7[i19];
                i19++;
            }
            if (boxArr2[row][col].getWidth() > f11) {
                float width = (boxArr2[row][col].getWidth() - f11) / skipped;
                while (col < i13) {
                    fArr7[col] = fArr7[col] + width;
                    col++;
                }
            }
        }
        float f12 = 0.0f;
        for (int i21 = 0; i21 < i15; i21++) {
            f12 += fArr7[i21];
        }
        Box[] columnSep = matrixAtom.getColumnSep(teXEnvironmentCopy, f12);
        float width2 = f12;
        for (int i22 = 0; i22 < i15 + 1; i22++) {
            width2 += columnSep[i22].getWidth();
            if (matrixAtom.vlines.get(Integer.valueOf(i22)) != null) {
                width2 += matrixAtom.vlines.get(Integer.valueOf(i22)).getWidth(teXEnvironmentCopy);
            }
        }
        VerticalBox verticalBox = new VerticalBox();
        Box boxCreateBox = vsep_in.createBox(teXEnvironmentCopy);
        verticalBox.add(vsep_ext_top.createBox(teXEnvironmentCopy));
        int i23 = 0;
        while (i23 < i14) {
            HorizontalBox horizontalBox2 = new HorizontalBox();
            int skipped2 = 0;
            while (skipped2 < i15) {
                Box[] boxArr3 = columnSep;
                int i24 = boxArr2[i23][skipped2].type;
                int i25 = i14;
                if (i24 != -1) {
                    switch (i24) {
                        case 11:
                            int i26 = i23;
                            float textwidth = teXEnvironmentCopy.getTextwidth();
                            if (textwidth == Float.POSITIVE_INFINITY) {
                                textwidth = fArr7[skipped2];
                            }
                            HorizontalBox horizontalBox3 = new HorizontalBox(boxArr2[i26][skipped2], textwidth, 0);
                            skipped2 = i15 - 1;
                            horizontalBox2 = horizontalBox3;
                            boxArr = boxArr3;
                            i23 = i26;
                            i11 = i15;
                            fArr2 = fArr7;
                            break;
                        case 12:
                            int i27 = i23;
                            if (skipped2 != 0) {
                                teXEnvironment2 = teXEnvironmentCopy;
                            } else if (matrixAtom.vlines.get(0) != null) {
                                VlineAtom vlineAtom = matrixAtom.vlines.get(0);
                                vlineAtom.setHeight(fArr4[i27] + fArr3[i27] + boxCreateBox.getHeight());
                                vlineAtom.setShift(fArr3[i27] + (boxCreateBox.getHeight() / 2.0f));
                                Box boxCreateBox2 = vlineAtom.createBox(teXEnvironmentCopy);
                                teXEnvironment2 = teXEnvironmentCopy;
                                horizontalBox2.add(new HorizontalBox(boxCreateBox2, boxArr3[0].getWidth() + boxCreateBox2.getWidth(), 0));
                            } else {
                                teXEnvironment2 = teXEnvironmentCopy;
                                horizontalBox2.add(boxArr3[0]);
                            }
                            if (boxArr2[i27][skipped2].type == -1) {
                                horizontalBox2.add(new HorizontalBox(boxArr2[i27][skipped2], fArr7[skipped2], matrixAtom.position[skipped2]));
                                horizontalBox = horizontalBox2;
                                fArr = fArr7;
                                boxArr = boxArr3;
                                i23 = i27;
                                teXEnvironmentCopy = teXEnvironment2;
                                zHasRightVline = true;
                                i11 = i15;
                            } else {
                                horizontalBox = horizontalBox2;
                                fArr = fArr7;
                                i23 = i27;
                                teXEnvironmentCopy = teXEnvironment2;
                                i11 = i15;
                                Box boxGenerateMulticolumn = matrixAtom.generateMulticolumn(teXEnvironmentCopy, boxArr3, fArr, i23, skipped2);
                                boxArr = boxArr3;
                                MulticolumnAtom multicolumnAtom3 = (MulticolumnAtom) matrixAtom.matrix.array.get(i23).get(skipped2);
                                skipped2 += multicolumnAtom3.getSkipped() - 1;
                                horizontalBox.add(boxGenerateMulticolumn);
                                zHasRightVline = multicolumnAtom3.hasRightVline();
                            }
                            if (zHasRightVline) {
                                int i28 = skipped2 + 1;
                                fArr2 = fArr;
                                if (matrixAtom.vlines.get(Integer.valueOf(i28)) != null) {
                                    VlineAtom vlineAtom2 = matrixAtom.vlines.get(Integer.valueOf(i28));
                                    vlineAtom2.setHeight(fArr4[i23] + fArr3[i23] + boxCreateBox.getHeight());
                                    vlineAtom2.setShift(fArr3[i23] + (boxCreateBox.getHeight() / 2.0f));
                                    Box boxCreateBox3 = vlineAtom2.createBox(teXEnvironmentCopy);
                                    if (skipped2 < i11 - 1) {
                                        horizontalBox.add(new HorizontalBox(boxCreateBox3, boxArr[i28].getWidth() + boxCreateBox3.getWidth(), 2));
                                    } else {
                                        horizontalBox.add(new HorizontalBox(boxCreateBox3, boxArr[i28].getWidth() + boxCreateBox3.getWidth(), 1));
                                    }
                                }
                                horizontalBox2 = horizontalBox;
                                break;
                            } else {
                                fArr2 = fArr;
                            }
                            horizontalBox.add(boxArr[skipped2 + 1]);
                            horizontalBox2 = horizontalBox;
                        case 13:
                            HlineAtom hlineAtom = (HlineAtom) matrixAtom.matrix.array.get(i23).get(skipped2);
                            hlineAtom.setWidth(width2);
                            if (i23 >= 1) {
                                i12 = i23;
                                if (matrixAtom.matrix.array.get(i12 - 1).get(skipped2) instanceof HlineAtom) {
                                    horizontalBox2.add(new StrutBox(0.0f, defaultRuleThickness * 2.0f, 0.0f, 0.0f));
                                    hlineAtom.setShift(((-boxCreateBox.getHeight()) / 2.0f) + defaultRuleThickness);
                                }
                                horizontalBox2.add(hlineAtom.createBox(teXEnvironmentCopy));
                                skipped2 = i15;
                                boxArr = boxArr3;
                                i23 = i12;
                                i11 = skipped2;
                                fArr2 = fArr7;
                                break;
                            } else {
                                i12 = i23;
                            }
                            hlineAtom.setShift((-boxCreateBox.getHeight()) / 2.0f);
                            horizontalBox2.add(hlineAtom.createBox(teXEnvironmentCopy));
                            skipped2 = i15;
                            boxArr = boxArr3;
                            i23 = i12;
                            i11 = skipped2;
                            fArr2 = fArr7;
                        default:
                            fArr2 = fArr7;
                            boxArr = boxArr3;
                            i11 = i15;
                            break;
                    }
                }
                skipped2++;
                matrixAtom = this;
                columnSep = boxArr;
                i14 = i25;
                i15 = i11;
                fArr7 = fArr2;
            }
            Box[] boxArr4 = columnSep;
            int i29 = i14;
            int i31 = i15;
            float[] fArr8 = fArr7;
            HorizontalBox horizontalBox4 = horizontalBox2;
            if (boxArr2[i23][0].type != 13) {
                horizontalBox4.setHeight(fArr4[i23]);
                horizontalBox4.setDepth(fArr3[i23]);
                verticalBox.add(horizontalBox4);
                if (i23 < i29 - 1) {
                    verticalBox.add(boxCreateBox);
                }
            } else {
                verticalBox.add(horizontalBox4);
            }
            i23++;
            matrixAtom = this;
            columnSep = boxArr4;
            i14 = i29;
            i15 = i31;
            fArr7 = fArr8;
        }
        verticalBox.add(vsep_ext_bot.createBox(teXEnvironmentCopy));
        float height = verticalBox.getHeight() + verticalBox.getDepth();
        float axisHeight = teXEnvironmentCopy.getTeXFont().getAxisHeight(teXEnvironmentCopy.getStyle());
        float f13 = height / 2.0f;
        verticalBox.setHeight(f13 + axisHeight);
        verticalBox.setDepth(f13 - axisHeight);
        return verticalBox;
    }

    private Box generateMulticolumn(TeXEnvironment teXEnvironment, Box[] boxArr, float[] fArr, int i11, int i12) {
        MulticolumnAtom multicolumnAtom = (MulticolumnAtom) this.matrix.array.get(i11).get(i12);
        int skipped = multicolumnAtom.getSkipped();
        int i13 = i12;
        float width = 0.0f;
        while (i13 < (i12 + skipped) - 1) {
            float f11 = fArr[i13];
            i13++;
            width += f11 + boxArr[i13].getWidth();
            if (this.vlines.get(Integer.valueOf(i13)) != null) {
                width += this.vlines.get(Integer.valueOf(i13)).getWidth(teXEnvironment);
            }
        }
        float f12 = width + fArr[i13];
        multicolumnAtom.setWidth(multicolumnAtom.createBox(teXEnvironment).getWidth() <= f12 ? f12 : 0.0f);
        return multicolumnAtom.createBox(teXEnvironment);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Box[] getColumnSep(TeXEnvironment teXEnvironment, float f11) {
        int i11 = this.matrix.col;
        Box[] boxArr = new Box[i11 + 1];
        float textwidth = teXEnvironment.getTextwidth();
        int i12 = this.type;
        if (i12 == 6 || i12 == 7) {
            textwidth = Float.POSITIVE_INFINITY;
        }
        int i13 = 2;
        int i14 = 1;
        switch (i12) {
            case 0:
                if (this.position[0] == 5) {
                    boxArr[1] = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    i13 = 1;
                }
                if (this.spaceAround) {
                    boxArr[0] = semihsep.createBox(teXEnvironment);
                } else {
                    boxArr[0] = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
                }
                boxArr[i11] = boxArr[0];
                Box boxCreateBox = hsep.createBox(teXEnvironment);
                while (i13 < i11) {
                    if (this.position[i13] == 5) {
                        StrutBox strutBox = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
                        boxArr[i13] = strutBox;
                        i13++;
                        boxArr[i13] = strutBox;
                    } else {
                        boxArr[i13] = boxCreateBox;
                    }
                    i13++;
                }
                break;
            case 1:
            case 5:
                Box box = nullBox;
                boxArr[0] = box;
                boxArr[i11] = box;
                Box boxCreateBox2 = hsep.createBox(teXEnvironment);
                while (i14 < i11) {
                    boxArr[i14] = boxCreateBox2;
                    i14++;
                }
                break;
            case 2:
            case 6:
                Box boxCreateBox3 = align.createBox(teXEnvironment);
                Box strutBox2 = textwidth != Float.POSITIVE_INFINITY ? new StrutBox(Math.max(((textwidth - f11) - ((i11 / 2) * boxCreateBox3.getWidth())) / ((float) Math.floor((i11 + 3) / 2)), 0.0f), 0.0f, 0.0f, 0.0f) : hsep.createBox(teXEnvironment);
                boxArr[i11] = strutBox2;
                for (int i15 = 0; i15 < i11; i15++) {
                    if (i15 % 2 == 0) {
                        boxArr[i15] = strutBox2;
                    } else {
                        boxArr[i15] = boxCreateBox3;
                    }
                }
                if (textwidth == Float.POSITIVE_INFINITY) {
                    Box box2 = nullBox;
                    boxArr[0] = box2;
                    boxArr[i11] = box2;
                    break;
                }
                break;
            case 3:
            case 7:
                float fMax = textwidth != Float.POSITIVE_INFINITY ? Math.max((textwidth - f11) / 2.0f, 0.0f) : 0.0f;
                Box boxCreateBox4 = align.createBox(teXEnvironment);
                Box box3 = nullBox;
                StrutBox strutBox3 = new StrutBox(fMax, 0.0f, 0.0f, 0.0f);
                boxArr[0] = strutBox3;
                boxArr[i11] = strutBox3;
                while (i14 < i11) {
                    if (i14 % 2 == 0) {
                        boxArr[i14] = box3;
                    } else {
                        boxArr[i14] = boxCreateBox4;
                    }
                    i14++;
                }
                if (textwidth == Float.POSITIVE_INFINITY) {
                }
                break;
            case 4:
                Box boxCreateBox5 = align.createBox(teXEnvironment);
                Box strutBox4 = textwidth != Float.POSITIVE_INFINITY ? new StrutBox(Math.max(((textwidth - f11) - ((i11 / 2) * boxCreateBox5.getWidth())) / ((float) Math.floor((i11 - 1) / 2)), 0.0f), 0.0f, 0.0f, 0.0f) : hsep.createBox(teXEnvironment);
                Box box4 = nullBox;
                boxArr[0] = box4;
                boxArr[i11] = box4;
                while (i14 < i11) {
                    if (i14 % 2 == 0) {
                        boxArr[i14] = strutBox4;
                    } else {
                        boxArr[i14] = boxCreateBox5;
                    }
                    i14++;
                }
                if (textwidth == Float.POSITIVE_INFINITY) {
                }
                break;
            default:
                if (textwidth == Float.POSITIVE_INFINITY) {
                }
                break;
        }
        return boxArr;
    }

    public MatrixAtom(boolean z11, ArrayOfAtoms arrayOfAtoms, String str) {
        this(z11, arrayOfAtoms, str, false);
    }

    public MatrixAtom(ArrayOfAtoms arrayOfAtoms, String str) {
        this(false, arrayOfAtoms, str);
    }

    public MatrixAtom(boolean z11, ArrayOfAtoms arrayOfAtoms, int i11) {
        this(z11, arrayOfAtoms, i11, false);
    }

    public MatrixAtom(boolean z11, ArrayOfAtoms arrayOfAtoms, int i11, boolean z12) {
        this.vlines = new HashMap();
        this.isPartial = z11;
        this.matrix = arrayOfAtoms;
        this.type = i11;
        this.spaceAround = z12;
        if (i11 != 1 && i11 != 5) {
            this.position = new int[arrayOfAtoms.col];
            int i12 = 0;
            while (true) {
                int i13 = this.matrix.col;
                if (i12 >= i13) {
                    return;
                }
                int[] iArr = this.position;
                iArr[i12] = 1;
                int i14 = i12 + 1;
                if (i14 < i13) {
                    iArr[i14] = 0;
                }
                i12 += 2;
            }
        } else {
            this.position = new int[arrayOfAtoms.col];
            for (int i15 = 0; i15 < this.matrix.col; i15++) {
                this.position[i15] = 2;
            }
        }
    }

    public MatrixAtom(boolean z11, ArrayOfAtoms arrayOfAtoms, int i11, int i12) {
        this(z11, arrayOfAtoms, i11, i12, true);
    }

    public MatrixAtom(boolean z11, ArrayOfAtoms arrayOfAtoms, int i11, int i12, boolean z12) {
        this.vlines = new HashMap();
        this.isPartial = z11;
        this.matrix = arrayOfAtoms;
        this.type = i11;
        this.spaceAround = z12;
        this.position = new int[arrayOfAtoms.col];
        for (int i13 = 0; i13 < this.matrix.col; i13++) {
            this.position[i13] = i12;
        }
    }

    public MatrixAtom(ArrayOfAtoms arrayOfAtoms, int i11) {
        this(false, arrayOfAtoms, i11);
    }
}
