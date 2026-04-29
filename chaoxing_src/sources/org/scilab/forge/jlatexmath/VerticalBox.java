package org.scilab.forge.jlatexmath;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import w80.InterfaceC41160f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class VerticalBox extends Box {
    private float leftMostPos;
    private float rightMostPos;

    public VerticalBox() {
        this.leftMostPos = Float.MAX_VALUE;
        this.rightMostPos = -3.4028235E38f;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public final void add(Box box) {
        super.add(box);
        if (this.children.size() == 1) {
            this.height = box.height;
            this.depth = box.depth;
        } else {
            this.depth += box.height + box.depth;
        }
        recalculateWidth(box);
    }

    private void recalculateWidth(Box box) {
        this.leftMostPos = Math.min(this.leftMostPos, box.shift);
        float f11 = this.rightMostPos;
        float f12 = box.shift;
        float f13 = box.width;
        if (f13 <= 0.0f) {
            f13 = 0.0f;
        }
        float fMax = Math.max(f11, f12 + f13);
        this.rightMostPos = fMax;
        this.width = fMax - this.leftMostPos;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        float depth = f12 - this.height;
        Iterator<Box> it = this.children.iterator();
        while (it.hasNext()) {
            Box next = it.next();
            float height = depth + next.getHeight();
            next.draw(interfaceC41160f, (next.getShift() + f11) - this.leftMostPos, height);
            depth = height + next.getDepth();
        }
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        LinkedList<Box> linkedList = this.children;
        ListIterator<Box> listIterator = linkedList.listIterator(linkedList.size());
        int lastFontId = -1;
        while (lastFontId == -1 && listIterator.hasPrevious()) {
            lastFontId = listIterator.previous().getLastFontId();
        }
        return lastFontId;
    }

    public int getSize() {
        return this.children.size();
    }

    public VerticalBox(Box box, float f11, int i11) {
        this();
        add(box);
        if (i11 == 2) {
            float f12 = f11 / 2.0f;
            StrutBox strutBox = new StrutBox(0.0f, f12, 0.0f, 0.0f);
            super.add(0, strutBox);
            this.height += f12;
            this.depth += f12;
            super.add(strutBox);
            return;
        }
        if (i11 == 3) {
            this.depth += f11;
            super.add(new StrutBox(0.0f, f11, 0.0f, 0.0f));
        } else if (i11 == 4) {
            this.height += f11;
            super.add(0, new StrutBox(0.0f, f11, 0.0f, 0.0f));
        }
    }

    public final void add(Box box, float f11) {
        if (this.children.size() >= 1) {
            add(new StrutBox(0.0f, f11, 0.0f, 0.0f));
        }
        add(box);
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void add(int i11, Box box) {
        super.add(i11, box);
        if (i11 == 0) {
            this.depth += box.depth + this.height;
            this.height = box.height;
        } else {
            this.depth += box.height + box.depth;
        }
        recalculateWidth(box);
    }
}
