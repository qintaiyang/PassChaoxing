package com.kbeanie.multipicker.api;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.AbstractC28203c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.api.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28189d extends AbstractC28203c {
    public C28189d(Activity activity) {
        super(activity, InterfaceC28199i.f106138d);
    }

    public C28189d(Fragment fragment) {
        super(fragment, InterfaceC28199i.f106138d);
    }

    public C28189d(android.app.Fragment fragment) {
        super(fragment, InterfaceC28199i.f106138d);
    }

    /* renamed from: C */
    public String m113365C() {
        try {
            return super.mo113356i();
        } catch (PickerException e11) {
            e11.printStackTrace();
            if (this.f106171l != null) {
                this.f106171l.onError(e11.getMessage());
                return null;
            }
            return null;
        }
    }

    public C28189d(Activity activity, String str) {
        super(activity, InterfaceC28199i.f106138d);
        m113448w(str);
    }

    public C28189d(Fragment fragment, String str) {
        super(fragment, InterfaceC28199i.f106138d);
        m113448w(str);
    }

    public C28189d(android.app.Fragment fragment, String str) {
        super(fragment, InterfaceC28199i.f106138d);
        m113448w(str);
    }
}
