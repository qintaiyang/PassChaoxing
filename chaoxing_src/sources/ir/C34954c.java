package ir;

import android.annotation.TargetApi;
import android.app.Activity;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(11)
/* renamed from: ir.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34954c extends C34953b {

    /* renamed from: j */
    public int f132292j;

    /* renamed from: k */
    public int f132293k;

    /* renamed from: l */
    public int f132294l;

    /* renamed from: m */
    public boolean f132295m;

    /* renamed from: n */
    public View.OnSystemUiVisibilityChangeListener f132296n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ir.c$a */
    public class a implements View.OnSystemUiVisibilityChangeListener {
        public a() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int vis) {
            if ((vis & C34954c.this.f132294l) != 0) {
                C34954c.this.f132290d.mo138825a(false);
                C34954c.this.f132295m = false;
            } else {
                C34954c c34954c = C34954c.this;
                c34954c.f132288b.setSystemUiVisibility(c34954c.f132292j);
                C34954c.this.f132290d.mo138825a(true);
                C34954c.this.f132295m = true;
            }
        }
    }

    @Override // ir.C34953b, ir.AbstractC34952a
    /* renamed from: b */
    public void mo138819b() {
        this.f132288b.setSystemUiVisibility(this.f132293k);
    }

    @Override // ir.C34953b, ir.AbstractC34952a
    /* renamed from: c */
    public boolean mo138820c() {
        return this.f132295m;
    }

    @Override // ir.C34953b, ir.AbstractC34952a
    /* renamed from: e */
    public void mo138822e() {
        this.f132288b.setOnSystemUiVisibilityChangeListener(this.f132296n);
    }

    @Override // ir.C34953b, ir.AbstractC34952a
    /* renamed from: f */
    public void mo138823f() {
        this.f132288b.setSystemUiVisibility(this.f132292j);
    }

    public C34954c(Activity activity, View anchorView, int flags) {
        super(activity, anchorView, flags);
        this.f132295m = true;
        this.f132296n = new a();
        this.f132292j = 0;
        this.f132293k = 1;
        this.f132294l = 1;
        int i11 = this.f132289c;
        if ((i11 & 2) != 0) {
            this.f132292j = 1024;
            this.f132293k = 1 | 1028;
        }
        if ((i11 & 6) != 0) {
            this.f132292j |= 512;
            this.f132293k |= 514;
            this.f132294l = 2;
        }
    }
}
