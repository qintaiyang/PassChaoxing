package ir;

import android.app.Activity;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ir.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34953b extends AbstractC34952a {

    /* renamed from: i */
    public boolean f132291i;

    @Override // ir.AbstractC34952a
    /* renamed from: b */
    public void mo138819b() {
        if ((this.f132289c & 2) != 0) {
            this.f132287a.getWindow().setFlags(1024, 1024);
        }
        this.f132290d.mo138825a(false);
        this.f132291i = false;
    }

    @Override // ir.AbstractC34952a
    /* renamed from: c */
    public boolean mo138820c() {
        return this.f132291i;
    }

    @Override // ir.AbstractC34952a
    /* renamed from: e */
    public void mo138822e() {
        if ((this.f132289c & 1) == 0) {
            this.f132287a.getWindow().setFlags(768, 768);
        }
    }

    @Override // ir.AbstractC34952a
    /* renamed from: f */
    public void mo138823f() {
        if ((this.f132289c & 2) != 0) {
            this.f132287a.getWindow().setFlags(0, 1024);
        }
        this.f132290d.mo138825a(true);
        this.f132291i = true;
    }

    public C34953b(Activity activity, View anchorView, int flags) {
        super(activity, anchorView, flags);
        this.f132291i = true;
    }
}
