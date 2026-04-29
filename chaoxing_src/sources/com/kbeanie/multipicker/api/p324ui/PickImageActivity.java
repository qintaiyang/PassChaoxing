package com.kbeanie.multipicker.api.p324ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.appcompat.app.AppCompatActivity;
import com.kbeanie.multipicker.api.C28188c;
import com.kbeanie.multipicker.api.C28197g;
import com.kbeanie.multipicker.api.InterfaceC28199i;
import com.kbeanie.multipicker.core.AbstractC28202b;
import ky.InterfaceC37275d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class PickImageActivity extends AppCompatActivity implements InterfaceC37275d {

    /* renamed from: a */
    public C28197g f106143a;

    /* renamed from: b */
    public C28188c f106144b;

    /* renamed from: c */
    public int f106145c;

    /* renamed from: d */
    public String f106146d;

    /* renamed from: U4 */
    public final C28188c m113407U4() {
        C28188c c28188c = new C28188c(this);
        c28188c.m113424y(this);
        return c28188c;
    }

    /* renamed from: W4 */
    public final C28197g m113408W4() {
        C28197g c28197g = new C28197g(this);
        c28197g.m113424y(this);
        return c28197g;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putInt("mpl_picker_type", this.f106145c);
        bundle.putString("mpl_picker_path", this.f106146d);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    /* renamed from: O4 */
    public void m113404O4() {
        C28188c c28188cM113407U4 = m113407U4();
        this.f106144b = c28188cM113407U4;
        this.f106146d = c28188cM113407U4.m113364D();
        this.f106145c = 4222;
    }

    /* renamed from: Q4 */
    public void m113405Q4() {
        C28197g c28197gM113408W4 = m113408W4();
        this.f106143a = c28197gM113408W4;
        c28197gM113408W4.m113389D();
        this.f106143a.m113390E();
        this.f106145c = InterfaceC28199i.f106135a;
    }

    /* renamed from: T4 */
    public void m113406T4() {
        C28197g c28197gM113408W4 = m113408W4();
        this.f106143a = c28197gM113408W4;
        c28197gM113408W4.m113390E();
        this.f106145c = InterfaceC28199i.f106135a;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        AbstractC28202b abstractC28202b;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1) {
            if (i11 == 4222 || i11 == 3111) {
                int i13 = this.f106145c;
                if (i13 == 3111) {
                    if (this.f106143a == null) {
                        this.f106143a = m113408W4();
                    }
                    abstractC28202b = this.f106143a;
                } else if (i13 == 4222) {
                    if (this.f106144b == null) {
                        C28188c c28188cM113407U4 = m113407U4();
                        this.f106144b = c28188cM113407U4;
                        c28188cM113407U4.m113423x(this.f106146d);
                    }
                    abstractC28202b = this.f106144b;
                } else {
                    abstractC28202b = null;
                }
                abstractC28202b.mo113357q(intent);
            }
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.f106145c = bundle.getInt("mpl_picker_type");
        this.f106146d = bundle.getString("mpl_picker_path");
    }
}
