package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class XArrowAtom extends Atom {
    private boolean left;
    private Atom over;
    private Atom under;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Atom atom = this.over;
        Box boxCreateBox = atom != null ? atom.createBox(teXEnvironment.supStyle()) : new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        Atom atom2 = this.under;
        Box boxCreateBox2 = atom2 != null ? atom2.createBox(teXEnvironment.subStyle()) : new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        Box boxCreateBox3 = new SpaceAtom(0, 1.5f, 0.0f, 0.0f).createBox(teXEnvironment.supStyle());
        Box boxCreateBox4 = new SpaceAtom(0, 1.5f, 0.0f, 0.0f).createBox(teXEnvironment.subStyle());
        Box boxCreateBox5 = new SpaceAtom(5, 0.0f, 2.0f, 0.0f).createBox(teXEnvironment);
        float fMax = Math.max(boxCreateBox.getWidth() + (boxCreateBox3.getWidth() * 2.0f), boxCreateBox2.getWidth() + (boxCreateBox4.getWidth() * 2.0f));
        Box boxCreate = XLeftRightArrowFactory.create(this.left, teXEnvironment, fMax);
        HorizontalBox horizontalBox = new HorizontalBox(boxCreateBox, fMax, 2);
        HorizontalBox horizontalBox2 = new HorizontalBox(boxCreateBox2, fMax, 2);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(horizontalBox);
        verticalBox.add(boxCreateBox5);
        verticalBox.add(boxCreate);
        verticalBox.add(boxCreateBox5);
        verticalBox.add(horizontalBox2);
        float height = verticalBox.getHeight() + verticalBox.getDepth();
        float height2 = boxCreateBox5.getHeight() + boxCreateBox5.getDepth() + horizontalBox2.getHeight() + horizontalBox2.getDepth();
        verticalBox.setDepth(height2);
        verticalBox.setHeight(height - height2);
        return new HorizontalBox(verticalBox, verticalBox.getWidth() + (boxCreateBox5.getHeight() * 2.0f), 2);
    }

    public XArrowAtom(Atom atom, Atom atom2, boolean z11) {
        this.over = atom;
        this.under = atom2;
        this.left = z11;
    }
}
