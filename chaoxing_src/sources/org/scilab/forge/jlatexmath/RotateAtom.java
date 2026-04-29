package org.scilab.forge.jlatexmath;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class RotateAtom extends Atom {
    private double angle;
    private Atom base;
    private int option;

    /* renamed from: x */
    private float f141537x;
    private int xunit;

    /* renamed from: y */
    private float f141538y;
    private int yunit;

    public RotateAtom(Atom atom, String str, String str2) {
        this.option = -1;
        this.type = atom.type;
        this.base = atom;
        this.angle = Double.parseDouble(str);
        this.option = RotateBox.getOrigin(str2);
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        return this.option != -1 ? new RotateBox(this.base.createBox(teXEnvironment), this.angle, this.option) : new RotateBox(this.base.createBox(teXEnvironment), this.angle, this.f141537x * SpaceAtom.getFactor(this.xunit, teXEnvironment), this.f141538y * SpaceAtom.getFactor(this.yunit, teXEnvironment));
    }

    public RotateAtom(Atom atom, double d11, String str) {
        this.option = -1;
        this.type = atom.type;
        this.base = atom;
        this.angle = d11;
        Map<String, String> map = ParseOption.parseMap(str);
        if (map.containsKey("origin")) {
            this.option = RotateBox.getOrigin(map.get("origin"));
            return;
        }
        if (map.containsKey("x")) {
            float[] length = SpaceAtom.getLength(map.get("x"));
            this.xunit = (int) length[0];
            this.f141537x = length[1];
        } else {
            this.xunit = 3;
            this.f141537x = 0.0f;
        }
        if (map.containsKey("y")) {
            float[] length2 = SpaceAtom.getLength(map.get("y"));
            this.yunit = (int) length2[0];
            this.f141538y = length2[1];
        } else {
            this.yunit = 3;
            this.f141538y = 0.0f;
        }
    }
}
