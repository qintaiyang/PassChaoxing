package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class Dummy {

    /* renamed from: el */
    private Atom f141511el;
    private boolean textSymbol = false;
    private int type = -1;

    public void changeAtom(FixedCharAtom fixedCharAtom) {
        this.textSymbol = false;
        this.type = -1;
        this.f141511el = fixedCharAtom;
    }

    public void markAsTextSymbol() {
        this.textSymbol = true;
    }

    public Box createBox(TeXEnvironment teXEnvironment) {
        if (this.textSymbol) {
            ((CharSymbol) this.f141511el).markAsTextSymbol();
        }
        Box boxCreateBox = this.f141511el.createBox(teXEnvironment);
        if (this.textSymbol) {
            ((CharSymbol) this.f141511el).removeMark();
        }
        return boxCreateBox;
    }

    public CharFont getCharFont(TeXFont teXFont) {
        return ((CharSymbol) this.f141511el).getCharFont(teXFont);
    }

    public int getLeftType() {
        int i11 = this.type;
        return i11 >= 0 ? i11 : this.f141511el.getLeftType();
    }

    public int getRightType() {
        int i11 = this.type;
        return i11 >= 0 ? i11 : this.f141511el.getRightType();
    }

    public int getType() {
        return this.type;
    }

    public boolean isCharInMathMode() {
        Atom atom = this.f141511el;
        return (atom instanceof CharAtom) && ((CharAtom) atom).isMathMode();
    }

    public boolean isCharSymbol() {
        return this.f141511el instanceof CharSymbol;
    }

    public boolean isKern() {
        return this.f141511el instanceof SpaceAtom;
    }

    public void setPreviousAtom(Dummy dummy) {
        Cloneable cloneable = this.f141511el;
        if (cloneable instanceof Row) {
            ((Row) cloneable).setPreviousAtom(dummy);
        }
    }

    public void setType(int i11) {
        this.type = i11;
    }

    public Dummy(Atom atom) {
        this.f141511el = atom;
    }
}
