package androidx.constraintlayout.core.widgets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Rectangle {
    public int height;
    public int width;

    /* renamed from: x */
    public int f1488x;

    /* renamed from: y */
    public int f1489y;

    public boolean contains(int i11, int i12) {
        int i13;
        int i14 = this.f1488x;
        return i11 >= i14 && i11 < i14 + this.width && i12 >= (i13 = this.f1489y) && i12 < i13 + this.height;
    }

    public int getCenterX() {
        return (this.f1488x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f1489y + this.height) / 2;
    }

    public void grow(int i11, int i12) {
        this.f1488x -= i11;
        this.f1489y -= i12;
        this.width += i11 * 2;
        this.height += i12 * 2;
    }

    public boolean intersects(Rectangle rectangle) {
        int i11;
        int i12;
        int i13 = this.f1488x;
        int i14 = rectangle.f1488x;
        return i13 >= i14 && i13 < i14 + rectangle.width && (i11 = this.f1489y) >= (i12 = rectangle.f1489y) && i11 < i12 + rectangle.height;
    }

    public void setBounds(int i11, int i12, int i13, int i14) {
        this.f1488x = i11;
        this.f1489y = i12;
        this.width = i13;
        this.height = i14;
    }
}
