package org.scilab.forge.jlatexmath;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import w80.C41157c;
import w80.InterfaceC41160f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class HorizontalBox extends Box {
    protected List<Integer> breakPositions;
    private float curPos;

    public HorizontalBox(Box box, float f11, int i11) {
        this.curPos = 0.0f;
        if (f11 == Float.POSITIVE_INFINITY) {
            add(box);
            return;
        }
        float width = f11 - box.getWidth();
        if (width <= 0.0f) {
            add(box);
            return;
        }
        if (i11 == 2 || i11 == 5) {
            StrutBox strutBox = new StrutBox(width / 2.0f, 0.0f, 0.0f, 0.0f);
            add(strutBox);
            add(box);
            add(strutBox);
            return;
        }
        if (i11 == 0) {
            add(box);
            add(new StrutBox(width, 0.0f, 0.0f, 0.0f));
        } else if (i11 != 1) {
            add(box);
        } else {
            add(new StrutBox(width, 0.0f, 0.0f, 0.0f));
            add(box);
        }
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public final void add(Box box) {
        recalculate(box);
        super.add(box);
    }

    public HorizontalBox[] split(int i11) {
        return split(i11, 1);
    }

    public HorizontalBox[] splitRemove(int i11) {
        return split(i11, 2);
    }

    private void recalculate(Box box) {
        this.width += box.getWidth();
        this.height = Math.max(this.children.size() == 0 ? Float.NEGATIVE_INFINITY : this.height, box.height - box.shift);
        this.depth = Math.max(this.children.size() != 0 ? this.depth : Float.NEGATIVE_INFINITY, box.depth + box.shift);
    }

    private HorizontalBox[] split(int i11, int i12) {
        HorizontalBox horizontalBoxCloneBox = cloneBox();
        HorizontalBox horizontalBoxCloneBox2 = cloneBox();
        for (int i13 = 0; i13 <= i11; i13++) {
            horizontalBoxCloneBox.add(this.children.get(i13));
        }
        for (int i14 = i12 + i11; i14 < this.children.size(); i14++) {
            horizontalBoxCloneBox2.add(this.children.get(i14));
        }
        if (this.breakPositions != null) {
            for (int i15 = 0; i15 < this.breakPositions.size(); i15++) {
                if (this.breakPositions.get(i15).intValue() > i11 + 1) {
                    horizontalBoxCloneBox2.addBreakPosition((this.breakPositions.get(i15).intValue() - i11) - 1);
                }
            }
        }
        return new HorizontalBox[]{horizontalBoxCloneBox, horizontalBoxCloneBox2};
    }

    public void addBreakPosition(int i11) {
        if (this.breakPositions == null) {
            this.breakPositions = new ArrayList();
        }
        this.breakPositions.add(Integer.valueOf(i11));
    }

    public HorizontalBox cloneBox() {
        HorizontalBox horizontalBox = new HorizontalBox(this.foreground, this.background);
        horizontalBox.shift = this.shift;
        return horizontalBox;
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

    @Override // org.scilab.forge.jlatexmath.Box
    public final void add(int i11, Box box) {
        recalculate(box);
        super.add(i11, box);
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        startDraw(interfaceC41160f, f11, f12);
        Iterator<Box> it = this.children.iterator();
        while (it.hasNext()) {
            Box next = it.next();
            next.draw(interfaceC41160f, f11, next.shift + f12);
            f11 += next.getWidth();
        }
        endDraw(interfaceC41160f);
    }

    public HorizontalBox(Box box) {
        this.curPos = 0.0f;
        add(box);
    }

    public HorizontalBox() {
        this.curPos = 0.0f;
    }

    public HorizontalBox(C41157c c41157c, C41157c c41157c2) {
        super(c41157c, c41157c2);
        this.curPos = 0.0f;
    }
}
