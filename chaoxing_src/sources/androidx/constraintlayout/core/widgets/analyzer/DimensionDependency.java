package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class DimensionDependency extends DependencyNode {
    public int wrapValue;

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
    public void resolve(int i11) {
        if (this.resolved) {
            return;
        }
        this.resolved = true;
        this.value = i11;
        for (Dependency dependency : this.dependencies) {
            dependency.update(dependency);
        }
    }

    public DimensionDependency(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof HorizontalWidgetRun) {
            this.type = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.type = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }
}
