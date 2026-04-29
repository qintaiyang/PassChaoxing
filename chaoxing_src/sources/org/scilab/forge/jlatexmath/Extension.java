package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class Extension {
    private final Char bottom;
    private final Char middle;
    private final Char repeat;

    /* renamed from: top, reason: collision with root package name */
    private final Char f152738top;

    public Char getBottom() {
        return this.bottom;
    }

    public Char getMiddle() {
        return this.middle;
    }

    public Char getRepeat() {
        return this.repeat;
    }

    public Char getTop() {
        return this.f152738top;
    }

    public boolean hasBottom() {
        return this.bottom != null;
    }

    public boolean hasMiddle() {
        return this.middle != null;
    }

    public boolean hasTop() {
        return this.f152738top != null;
    }

    public Extension(Char r12, Char r22, Char r32, Char r42) {
        this.f152738top = r12;
        this.middle = r22;
        this.repeat = r32;
        this.bottom = r42;
    }
}
