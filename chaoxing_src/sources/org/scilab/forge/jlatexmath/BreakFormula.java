package org.scilab.forge.jlatexmath;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class BreakFormula {
    public static Box split(Box box, float f11, float f12) {
        return box instanceof HorizontalBox ? split((HorizontalBox) box, f11, f12) : box instanceof VerticalBox ? split((VerticalBox) box, f11, f12) : box;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Position {
        HorizontalBox hbox;
        int index;

        public Position(int i11, HorizontalBox horizontalBox) {
            this.index = i11;
            this.hbox = horizontalBox;
        }
    }

    private static float canBreak(Stack<Position> stack, HorizontalBox horizontalBox, float f11) {
        LinkedList<Box> linkedList = horizontalBox.children;
        float[] fArr = new float[linkedList.size() + 1];
        int i11 = 0;
        fArr[0] = 0.0f;
        while (i11 < linkedList.size()) {
            Box box = linkedList.get(i11);
            int i12 = i11 + 1;
            float f12 = fArr[i11] + box.width;
            fArr[i12] = f12;
            if (f12 > f11) {
                int breakPosition = getBreakPosition(horizontalBox, i11);
                if (box instanceof HorizontalBox) {
                    Stack stack2 = new Stack();
                    float fCanBreak = canBreak(stack2, (HorizontalBox) box, f11 - fArr[i11]);
                    if (fCanBreak != box.width && (fArr[i11] + fCanBreak <= f11 || breakPosition == -1)) {
                        stack.push(new Position(i11 - 1, horizontalBox));
                        stack.addAll(stack2);
                        return fArr[i11] + fCanBreak;
                    }
                }
                if (breakPosition != -1) {
                    stack.push(new Position(breakPosition, horizontalBox));
                    return fArr[breakPosition];
                }
            }
            i11 = i12;
        }
        return horizontalBox.width;
    }

    private static int getBreakPosition(HorizontalBox horizontalBox, int i11) {
        List<Integer> list = horizontalBox.breakPositions;
        if (list == null) {
            return -1;
        }
        int i12 = 0;
        if (list.size() == 1 && horizontalBox.breakPositions.get(0).intValue() <= i11) {
            return horizontalBox.breakPositions.get(0).intValue();
        }
        while (i12 < horizontalBox.breakPositions.size()) {
            if (horizontalBox.breakPositions.get(i12).intValue() > i11) {
                if (i12 == 0) {
                    return -1;
                }
                return horizontalBox.breakPositions.get(i12 - 1).intValue();
            }
            i12++;
        }
        return horizontalBox.breakPositions.get(i12 - 1).intValue();
    }

    public static Box split(HorizontalBox horizontalBox, float f11, float f12) {
        VerticalBox verticalBox = new VerticalBox();
        Stack stack = new Stack();
        Box box = null;
        HorizontalBox horizontalBox2 = horizontalBox;
        while (horizontalBox2.width > f11 && canBreak(stack, horizontalBox2, f11) != horizontalBox2.width) {
            Position position = (Position) stack.pop();
            HorizontalBox[] horizontalBoxArrSplit = position.hbox.split(position.index - 1);
            HorizontalBox horizontalBox3 = horizontalBoxArrSplit[0];
            HorizontalBox horizontalBox4 = horizontalBoxArrSplit[1];
            while (!stack.isEmpty()) {
                Position position2 = (Position) stack.pop();
                HorizontalBox[] horizontalBoxArrSplitRemove = position2.hbox.splitRemove(position2.index);
                horizontalBoxArrSplitRemove[0].add(horizontalBox3);
                horizontalBoxArrSplitRemove[1].add(0, horizontalBox4);
                horizontalBox3 = horizontalBoxArrSplitRemove[0];
                horizontalBox4 = horizontalBoxArrSplitRemove[1];
            }
            verticalBox.add(horizontalBox3, f12);
            box = horizontalBox4;
            horizontalBox2 = horizontalBox4;
        }
        if (box == null) {
            return horizontalBox2;
        }
        verticalBox.add(box, f12);
        return verticalBox;
    }

    private static Box split(VerticalBox verticalBox, float f11, float f12) {
        VerticalBox verticalBox2 = new VerticalBox();
        Iterator<Box> it = verticalBox.children.iterator();
        while (it.hasNext()) {
            verticalBox2.add(split(it.next(), f11, f12));
        }
        return verticalBox2;
    }
}
