package androidx.test.espresso.internal.data.model;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TestFlow {
    private final ArrayList<ScreenData> allScreenData = new ArrayList<>();
    private ScreenData head;
    private ScreenData tail;

    public final void addScreen(ScreenData screen) {
        C35645f0.m144276p(screen, "screen");
        this.allScreenData.add(screen);
        if (this.head == null) {
            this.head = screen;
        }
        ScreenData screenData = this.tail;
        if (screenData != null) {
            C35645f0.m144273m(screenData);
            screenData.addAction(new ActionData(screenData, screen));
        }
        this.tail = screen;
    }

    public final ActionData getEdge(int i11) {
        Integer index;
        ScreenData dest = this.head;
        if (dest == null) {
            return null;
        }
        C35645f0.m144273m(dest);
        resetTraversal();
        while (!dest.getActions().isEmpty()) {
            ActionData actionData = dest.getActions().get(dest.getActionIndex());
            dest.setActionIndex(dest.getActionIndex() + 1);
            if (actionData.getIndex() != null && (index = actionData.getIndex()) != null && i11 == index.intValue()) {
                return actionData;
            }
            dest = actionData.getDest();
        }
        return null;
    }

    public final ScreenData getHead() {
        return this.head;
    }

    public final int getSize() {
        return this.allScreenData.size();
    }

    public final ScreenData getTail() {
        return this.tail;
    }

    public final void resetTraversal() {
        Iterator<ScreenData> it = this.allScreenData.iterator();
        while (it.hasNext()) {
            it.next().setActionIndex(0);
        }
    }

    public final void setHead(ScreenData screenData) {
        this.head = screenData;
    }

    public final void setTail(ScreenData screenData) {
        this.tail = screenData;
    }

    public final void addScreen(ScreenData screen, ActionData action) {
        C35645f0.m144276p(screen, "screen");
        C35645f0.m144276p(action, "action");
        this.allScreenData.add(screen);
        if (this.head == null) {
            this.head = screen;
        }
        ScreenData screenData = this.tail;
        C35645f0.m144273m(screenData);
        screenData.addAction(action);
        this.tail = screen;
    }
}
