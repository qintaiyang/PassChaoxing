package androidx.test.espresso.internal.data.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ScreenData {
    private int actionIndex;
    private final ArrayList<ActionData> actions = new ArrayList<>();
    private final ArrayList<TestArtifact> artifacts = new ArrayList<>();
    private final ArrayList<ViewData> views = new ArrayList<>();

    public final void addAction(ActionData action) {
        C35645f0.m144276p(action, "action");
        this.actions.add(action);
    }

    public final void addArtifact(TestArtifact artifact) {
        C35645f0.m144276p(artifact, "artifact");
        this.artifacts.add(artifact);
    }

    public final void addViewData(ViewData viewData) {
        C35645f0.m144276p(viewData, "viewData");
        this.views.add(viewData);
    }

    public final int getActionIndex() {
        return this.actionIndex;
    }

    public final List<ActionData> getActions() {
        return C35411r0.m143288a6(this.actions);
    }

    public final List<TestArtifact> getArtifacts() {
        return C35411r0.m143288a6(this.artifacts);
    }

    public final List<ViewData> getViews() {
        return C35411r0.m143288a6(this.views);
    }

    public final void setActionIndex(int i11) {
        this.actionIndex = i11;
    }
}
