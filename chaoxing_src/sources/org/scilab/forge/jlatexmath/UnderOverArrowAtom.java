package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class UnderOverArrowAtom extends Atom {
    private Atom base;
    private boolean dble;
    private boolean left;
    private boolean over;

    public UnderOverArrowAtom(Atom atom, boolean z11, boolean z12) {
        this.dble = false;
        this.base = atom;
        this.left = z11;
        this.over = z12;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreate;
        float f11;
        Atom atom = this.base;
        Box boxCreateBox = atom != null ? atom.createBox(teXEnvironment) : new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        float width = new SpaceAtom(3, 1.0f, 0.0f, 0.0f).createBox(teXEnvironment).getWidth();
        if (this.dble) {
            boxCreate = XLeftRightArrowFactory.create(teXEnvironment, boxCreateBox.getWidth());
            f11 = width * 4.0f;
        } else {
            boxCreate = XLeftRightArrowFactory.create(this.left, teXEnvironment, boxCreateBox.getWidth());
            f11 = -width;
        }
        VerticalBox verticalBox = new VerticalBox();
        if (this.over) {
            verticalBox.add(boxCreate);
            verticalBox.add(new HorizontalBox(boxCreateBox, boxCreate.getWidth(), 2));
            float depth = verticalBox.getDepth() + verticalBox.getHeight();
            verticalBox.setDepth(boxCreateBox.getDepth());
            verticalBox.setHeight(depth - boxCreateBox.getDepth());
            return verticalBox;
        }
        verticalBox.add(new HorizontalBox(boxCreateBox, boxCreate.getWidth(), 2));
        verticalBox.add(new StrutBox(0.0f, f11, 0.0f, 0.0f));
        verticalBox.add(boxCreate);
        verticalBox.setDepth((verticalBox.getDepth() + verticalBox.getHeight()) - boxCreateBox.getHeight());
        verticalBox.setHeight(boxCreateBox.getHeight());
        return verticalBox;
    }

    public UnderOverArrowAtom(Atom atom, boolean z11) {
        this.left = false;
        this.base = atom;
        this.over = z11;
        this.dble = true;
    }
}
