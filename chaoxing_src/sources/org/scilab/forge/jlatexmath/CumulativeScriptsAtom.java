package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class CumulativeScriptsAtom extends Atom {
    private Atom base;
    private RowAtom sub;
    private RowAtom sup;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        return new ScriptsAtom(this.base, this.sub, this.sup).createBox(teXEnvironment);
    }

    public CumulativeScriptsAtom(Atom atom, Atom atom2, Atom atom3) {
        if (atom instanceof CumulativeScriptsAtom) {
            CumulativeScriptsAtom cumulativeScriptsAtom = (CumulativeScriptsAtom) atom;
            this.base = cumulativeScriptsAtom.base;
            cumulativeScriptsAtom.sup.add(atom3);
            cumulativeScriptsAtom.sub.add(atom2);
            this.sup = cumulativeScriptsAtom.sup;
            this.sub = cumulativeScriptsAtom.sub;
            return;
        }
        if (atom == null) {
            this.base = new PhantomAtom(new CharAtom('M', "mathnormal"), false, true, true);
        } else {
            this.base = atom;
        }
        this.sup = new RowAtom(atom3);
        this.sub = new RowAtom(atom2);
    }
}
