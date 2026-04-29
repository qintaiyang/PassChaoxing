package org.scilab.forge.jlatexmath;

import java.util.BitSet;
import java.util.LinkedList;
import java.util.ListIterator;
import org.scilab.forge.jlatexmath.dynamic.DynamicAtom;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class RowAtom extends Atom implements Row {
    private static BitSet binSet;
    private static BitSet ligKernSet;
    protected LinkedList<Atom> elements;
    public boolean lookAtLastAtom;
    private Dummy previousAtom;

    public RowAtom() {
        this.elements = new LinkedList<>();
        this.lookAtLastAtom = false;
        this.previousAtom = null;
    }

    static {
        BitSet bitSet = new BitSet(16);
        binSet = bitSet;
        bitSet.set(2);
        binSet.set(1);
        binSet.set(3);
        binSet.set(4);
        binSet.set(6);
        BitSet bitSet2 = new BitSet(16);
        ligKernSet = bitSet2;
        bitSet2.set(0);
        ligKernSet.set(1);
        ligKernSet.set(2);
        ligKernSet.set(3);
        ligKernSet.set(4);
        ligKernSet.set(5);
        ligKernSet.set(6);
    }

    public final void add(Atom atom) {
        if (atom != null) {
            this.elements.add(atom);
        }
    }

    public Atom getLastAtom() {
        return this.elements.size() != 0 ? this.elements.removeLast() : new SpaceAtom(3, 0.0f, 0.0f, 0.0f);
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getLeftType() {
        if (this.elements.size() == 0) {
            return 0;
        }
        return this.elements.get(0).getLeftType();
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getRightType() {
        if (this.elements.size() == 0) {
            return 0;
        }
        return this.elements.get(r0.size() - 1).getRightType();
    }

    @Override // org.scilab.forge.jlatexmath.Row
    public void setPreviousAtom(Dummy dummy) {
        this.previousAtom = dummy;
    }

    private void changeToOrd(Dummy dummy, Dummy dummy2, Atom atom) {
        if (dummy.getLeftType() == 2 && (dummy2 == null || binSet.get(dummy2.getRightType()) || atom == null)) {
            dummy.setType(0);
            return;
        }
        if (atom != null && dummy.getRightType() == 2) {
            int leftType = atom.getLeftType();
            if (leftType == 3 || leftType == 5 || leftType == 6) {
                dummy.setType(0);
            }
        }
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        float kern;
        Dummy dummy;
        TeXFont teXFont = teXEnvironment.getTeXFont();
        HorizontalBox horizontalBox = new HorizontalBox(teXEnvironment.getColor(), teXEnvironment.getBackground());
        teXEnvironment.reset();
        ListIterator<Atom> listIterator = this.elements.listIterator();
        int i11 = 0;
        while (true) {
            Atom next = null;
            if (listIterator.hasNext()) {
                Atom next2 = listIterator.next();
                i11++;
                boolean z11 = false;
                while (next2 instanceof BreakMarkAtom) {
                    if (!z11) {
                        z11 = true;
                    }
                    if (!listIterator.hasNext()) {
                        break;
                    }
                    next2 = listIterator.next();
                    i11++;
                }
                if (next2 instanceof DynamicAtom) {
                    DynamicAtom dynamicAtom = (DynamicAtom) next2;
                    if (dynamicAtom.getInsertMode()) {
                        next2 = dynamicAtom.getAtom();
                        if (next2 instanceof RowAtom) {
                            int i12 = i11 - 1;
                            this.elements.remove(i12);
                            this.elements.addAll(i12, ((RowAtom) next2).elements);
                            listIterator = this.elements.listIterator(i12);
                            next2 = listIterator.next();
                        }
                    }
                }
                Dummy dummy2 = new Dummy(next2);
                if (listIterator.hasNext()) {
                    next = listIterator.next();
                    listIterator.previous();
                }
                changeToOrd(dummy2, this.previousAtom, next);
                while (listIterator.hasNext() && dummy2.getRightType() == 0 && dummy2.isCharSymbol()) {
                    Atom next3 = listIterator.next();
                    int i13 = i11 + 1;
                    if ((next3 instanceof CharSymbol) && ligKernSet.get(next3.getLeftType())) {
                        dummy2.markAsTextSymbol();
                        CharFont charFont = dummy2.getCharFont(teXFont);
                        CharFont charFont2 = ((CharSymbol) next3).getCharFont(teXFont);
                        CharFont ligature = teXFont.getLigature(charFont, charFont2);
                        if (ligature == null) {
                            kern = teXFont.getKern(charFont, charFont2, teXEnvironment.getStyle());
                            listIterator.previous();
                            break;
                        }
                        dummy2.changeAtom(new FixedCharAtom(ligature));
                        i11 = i13;
                    } else {
                        listIterator.previous();
                        break;
                    }
                }
                kern = 0.0f;
                if (listIterator.previousIndex() != 0 && (dummy = this.previousAtom) != null && !dummy.isKern() && !dummy2.isKern()) {
                    horizontalBox.add(Glue.get(this.previousAtom.getRightType(), dummy2.getLeftType(), teXEnvironment));
                }
                dummy2.setPreviousAtom(this.previousAtom);
                Box boxCreateBox = dummy2.createBox(teXEnvironment);
                if (dummy2.isCharInMathMode() && (boxCreateBox instanceof CharBox)) {
                    ((CharBox) boxCreateBox).addItalicCorrectionToWidth();
                }
                if (z11 || ((next2 instanceof CharAtom) && Character.isDigit(((CharAtom) next2).getCharacter()))) {
                    horizontalBox.addBreakPosition(horizontalBox.children.size());
                }
                horizontalBox.add(boxCreateBox);
                teXEnvironment.setLastFontId(boxCreateBox.getLastFontId());
                if (Math.abs(kern) > 1.0E-7f) {
                    horizontalBox.add(new StrutBox(kern, 0.0f, 0.0f, 0.0f));
                }
                if (!dummy2.isKern()) {
                    this.previousAtom = dummy2;
                }
            } else {
                this.previousAtom = null;
                return horizontalBox;
            }
        }
    }

    public RowAtom(Atom atom) {
        LinkedList<Atom> linkedList = new LinkedList<>();
        this.elements = linkedList;
        this.lookAtLastAtom = false;
        this.previousAtom = null;
        if (atom != null) {
            if (atom instanceof RowAtom) {
                linkedList.addAll(((RowAtom) atom).elements);
            } else {
                linkedList.add(atom);
            }
        }
    }
}
