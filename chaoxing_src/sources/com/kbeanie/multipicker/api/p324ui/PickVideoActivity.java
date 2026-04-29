package com.kbeanie.multipicker.api.p324ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.appcompat.app.AppCompatActivity;
import com.kbeanie.multipicker.api.C28189d;
import com.kbeanie.multipicker.api.C28200j;
import com.kbeanie.multipicker.api.InterfaceC28199i;
import com.kbeanie.multipicker.core.AbstractC28202b;
import ky.InterfaceC37278g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class PickVideoActivity extends AppCompatActivity implements InterfaceC37278g {

    /* renamed from: a */
    public C28200j f106147a;

    /* renamed from: b */
    public C28189d f106148b;

    /* renamed from: c */
    public int f106149c;

    /* renamed from: d */
    public String f106150d;

    /* renamed from: U4 */
    public final C28189d m113412U4() {
        C28189d c28189d = new C28189d(this);
        c28189d.m113450y(this);
        return c28189d;
    }

    /* renamed from: W4 */
    public final C28200j m113413W4() {
        C28200j c28200j = new C28200j(this);
        c28200j.m113450y(this);
        return c28200j;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putInt("mpl_picker_type", this.f106149c);
        bundle.putString("mpl_picker_path", this.f106150d);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    /* renamed from: O4 */
    public void m113409O4() {
        C28200j c28200jM113413W4 = m113413W4();
        this.f106147a = c28200jM113413W4;
        c28200jM113413W4.m113402C();
        this.f106147a.m113403D();
        this.f106149c = InterfaceC28199i.f106137c;
    }

    /* renamed from: Q4 */
    public void m113410Q4() {
        C28200j c28200jM113413W4 = m113413W4();
        this.f106147a = c28200jM113413W4;
        c28200jM113413W4.m113403D();
        this.f106149c = InterfaceC28199i.f106137c;
    }

    /* renamed from: T4 */
    public void m113411T4() {
        C28189d c28189dM113412U4 = m113412U4();
        this.f106148b = c28189dM113412U4;
        this.f106150d = c28189dM113412U4.m113365C();
        this.f106149c = InterfaceC28199i.f106138d;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        AbstractC28202b abstractC28202b;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1) {
            if (i11 == 6444 || i11 == 5333) {
                int i13 = this.f106149c;
                if (i13 == 5333) {
                    if (this.f106147a == null) {
                        this.f106147a = m113413W4();
                    }
                    abstractC28202b = this.f106147a;
                } else if (i13 == 6444) {
                    if (this.f106148b == null) {
                        C28189d c28189dM113412U4 = m113412U4();
                        this.f106148b = c28189dM113412U4;
                        c28189dM113412U4.m113448w(this.f106150d);
                    }
                    abstractC28202b = this.f106148b;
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
        this.f106149c = bundle.getInt("mpl_picker_type");
        this.f106150d = bundle.getString("mpl_picker_path");
    }
}
