package com.kbeanie.multipicker.api;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.AbstractC28201a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.api.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28197g extends AbstractC28201a {
    public C28197g(Activity activity) {
        super(activity, InterfaceC28199i.f106135a);
    }

    /* renamed from: D */
    public void m113389D() {
        this.f106168h = true;
    }

    public C28197g(Fragment fragment) {
        super(fragment, InterfaceC28199i.f106135a);
    }

    public C28197g(android.app.Fragment fragment) {
        super(fragment, InterfaceC28199i.f106135a);
    }

    /* renamed from: E */
    public void m113390E() {
        try {
            super.mo113356i();
        } catch (PickerException e11) {
            e11.printStackTrace();
            if (this.f106158q != null) {
                this.f106158q.onError(e11.getMessage());
            }
        }
    }
}
