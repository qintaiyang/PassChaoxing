package com.kbeanie.multipicker.api;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.AbstractC28201a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.api.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28188c extends AbstractC28201a {
    public C28188c(Activity activity) {
        super(activity, 4222);
    }

    public C28188c(Fragment fragment) {
        super(fragment, 4222);
    }

    public C28188c(android.app.Fragment fragment) {
        super(fragment, 4222);
    }

    /* renamed from: D */
    public String m113364D() {
        try {
            return mo113356i();
        } catch (PickerException e11) {
            e11.printStackTrace();
            if (this.f106158q != null) {
                this.f106158q.onError(e11.getMessage());
                return null;
            }
            return null;
        }
    }

    public C28188c(Activity activity, String str) {
        super(activity, 4222);
        m113423x(str);
    }

    public C28188c(Fragment fragment, String str) {
        super(fragment, 4222);
        m113423x(str);
    }

    public C28188c(android.app.Fragment fragment, String str) {
        super(fragment, 4222);
        m113423x(str);
    }
}
