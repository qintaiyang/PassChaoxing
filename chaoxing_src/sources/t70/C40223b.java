package t70;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.widget.CheckedTextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C40223b {

    /* renamed from: a */
    public int f146519a;

    /* renamed from: b */
    public boolean f146520b;

    /* renamed from: c */
    public boolean f146521c;

    /* renamed from: d */
    public boolean f146522d;

    /* renamed from: e */
    public boolean f146523e;

    /* renamed from: f */
    public int f146524f;

    /* renamed from: g */
    public CharSequence f146525g;

    /* renamed from: h */
    public Drawable f146526h;

    /* renamed from: i */
    public Drawable f146527i;

    /* renamed from: j */
    public Drawable f146528j;

    /* renamed from: k */
    public Drawable f146529k;

    public C40223b() {
        this.f146520b = true;
        this.f146521c = true;
        this.f146522d = false;
        this.f146523e = true;
    }

    /* renamed from: a */
    public Drawable m163401a() {
        return this.f146529k;
    }

    /* renamed from: b */
    public Drawable m163402b() {
        return this.f146526h;
    }

    /* renamed from: c */
    public Drawable m163403c() {
        return this.f146528j;
    }

    /* renamed from: d */
    public Drawable m163404d() {
        return this.f146527i;
    }

    /* renamed from: e */
    public int m163405e() {
        return this.f146519a;
    }

    /* renamed from: f */
    public CharSequence m163406f() {
        return this.f146525g;
    }

    /* renamed from: g */
    public int m163407g() {
        return this.f146524f;
    }

    /* renamed from: h */
    public boolean m163408h() {
        return this.f146523e;
    }

    /* renamed from: i */
    public boolean m163409i() {
        return this.f146522d;
    }

    /* renamed from: j */
    public boolean m163410j() {
        return this.f146520b;
    }

    /* renamed from: k */
    public final boolean m163411k() {
        return this.f146521c;
    }

    /* renamed from: l */
    public void m163412l(boolean z11) {
        this.f146523e = z11;
    }

    /* renamed from: m */
    public void m163413m(boolean z11) {
        if (this.f146523e) {
            this.f146522d = z11;
        }
    }

    /* renamed from: n */
    public void m163414n(Drawable drawable) {
        this.f146529k = drawable;
    }

    /* renamed from: o */
    public void m163415o(Drawable drawable) {
        this.f146526h = drawable;
    }

    /* renamed from: p */
    public void m163416p(Drawable drawable) {
        this.f146528j = drawable;
    }

    /* renamed from: q */
    public void m163417q(Drawable drawable) {
        this.f146527i = drawable;
    }

    /* renamed from: r */
    public void m163418r(boolean z11) {
        this.f146520b = z11;
    }

    /* renamed from: s */
    public void m163419s(int i11) {
        this.f146519a = i11;
    }

    /* renamed from: t */
    public void m163420t(CharSequence charSequence) {
        this.f146525g = charSequence;
    }

    /* renamed from: u */
    public void m163421u(int i11) {
        this.f146524f = i11;
    }

    /* renamed from: v */
    public final void m163422v(boolean z11) {
        this.f146521c = z11;
    }

    /* renamed from: w */
    public void m163423w() {
        m163413m(!this.f146522d);
    }

    /* renamed from: x */
    public void m163424x(CheckedTextView checkedTextView) {
        int i11 = this.f146524f;
        if (i11 > 0) {
            checkedTextView.setText(i11);
        } else {
            checkedTextView.setText(this.f146525g);
        }
        checkedTextView.setEnabled(this.f146520b);
        checkedTextView.setChecked(this.f146522d);
        checkedTextView.setCompoundDrawablesWithIntrinsicBounds(this.f146526h, this.f146527i, this.f146528j, this.f146529k);
    }

    public C40223b(int i11) {
        this();
        this.f146524f = i11;
    }

    public C40223b(CharSequence charSequence) {
        this();
        this.f146525g = charSequence;
    }

    public C40223b(MenuItem menuItem) {
        this.f146519a = menuItem.getItemId();
        this.f146525g = menuItem.getTitle();
        this.f146520b = menuItem.isEnabled();
        this.f146521c = menuItem.isVisible();
        this.f146522d = menuItem.isChecked();
        this.f146523e = menuItem.isCheckable();
        int order = menuItem.getOrder();
        if (order == 0) {
            this.f146526h = menuItem.getIcon();
            return;
        }
        if (order == 1) {
            this.f146527i = menuItem.getIcon();
        } else if (order == 2) {
            this.f146528j = menuItem.getIcon();
        } else {
            if (order != 3) {
                return;
            }
            this.f146529k = menuItem.getIcon();
        }
    }
}
