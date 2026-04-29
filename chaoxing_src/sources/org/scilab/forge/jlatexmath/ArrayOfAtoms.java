package org.scilab.forge.jlatexmath;

import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ArrayOfAtoms extends TeXFormula {
    public LinkedList<LinkedList<Atom>> array;
    public int col;
    public int row;

    public void addCol() {
        this.array.get(this.row).add(this.root);
        this.root = null;
    }

    public void checkDimensions() {
        if (this.array.getLast().size() != 0 || this.root != null) {
            addRow();
        }
        this.row = this.array.size() - 1;
        this.col = this.array.get(0).size();
        for (int i11 = 1; i11 < this.row; i11++) {
            if (this.array.get(i11).size() > this.col) {
                this.col = this.array.get(i11).size();
            }
        }
        for (int i12 = 0; i12 < this.row; i12++) {
            int size = this.array.get(i12).size();
            if (size != this.col && this.array.get(i12).get(0) != null && this.array.get(i12).get(0).type != 11) {
                LinkedList<Atom> linkedList = this.array.get(i12);
                while (size < this.col) {
                    linkedList.add(null);
                    size++;
                }
            }
        }
    }

    public VRowAtom getAsVRow() {
        VRowAtom vRowAtom = new VRowAtom();
        vRowAtom.setAddInterline(true);
        Iterator<LinkedList<Atom>> it = this.array.iterator();
        while (it.hasNext()) {
            Iterator<Atom> it2 = it.next().iterator();
            while (it2.hasNext()) {
                vRowAtom.append(it2.next());
            }
        }
        return vRowAtom;
    }

    public int getCols() {
        return this.col;
    }

    public int getRows() {
        return this.row;
    }

    public ArrayOfAtoms() {
        LinkedList<LinkedList<Atom>> linkedList = new LinkedList<>();
        this.array = linkedList;
        linkedList.add(new LinkedList<>());
        this.row = 0;
    }

    public void addCol(int i11) {
        this.array.get(this.row).add(this.root);
        for (int i12 = 1; i12 < i11 - 1; i12++) {
            this.array.get(this.row).add(null);
        }
        this.root = null;
    }

    public void addRow() {
        addCol();
        this.array.add(new LinkedList<>());
        this.row++;
    }
}
