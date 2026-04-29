package com.kbeanie.multipicker.api;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.AbstractC28203c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.api.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28200j extends AbstractC28203c {
    public C28200j(Activity activity) {
        super(activity, InterfaceC28199i.f106137c);
    }

    /* renamed from: C */
    public void m113402C() {
        this.f106168h = true;
    }

    public C28200j(Fragment fragment) {
        super(fragment, InterfaceC28199i.f106137c);
    }

    public C28200j(android.app.Fragment fragment) {
        super(fragment, InterfaceC28199i.f106137c);
    }

    /* renamed from: D */
    public void m113403D() {
        try {
            super.mo113356i();
        } catch (PickerException e11) {
            e11.printStackTrace();
            if (this.f106171l != null) {
                this.f106171l.onError(e11.getMessage());
            }
        }
    }
}
