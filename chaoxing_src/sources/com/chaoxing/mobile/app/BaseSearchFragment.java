package com.chaoxing.mobile.app;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.widget.Button;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.mobile.util.C22777k0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseSearchFragment extends BaseFragment implements InterfaceC0165e {

    /* renamed from: e */
    public boolean f27009e = false;

    /* renamed from: f */
    public InterfaceC0162b f27010f;

    /* renamed from: g */
    public String f27011g;

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f27011g = keyword;
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f27010f = listener;
        if (listener != null) {
            this.f27009e = true;
        }
    }

    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        InterfaceC0162b interfaceC0162b = this.f27010f;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(selCount);
        } else if (btnSubmit != null) {
            C22777k0.m91377a(getActivity(), btnSubmit, selCount);
        }
    }

    /* renamed from: k9 */
    public void m31677k9(ActionView btnSubmit, int selCount) {
        InterfaceC0162b interfaceC0162b = this.f27010f;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(selCount);
        } else if (btnSubmit != null) {
            C22777k0.m91378b(getActivity(), btnSubmit, selCount);
        }
    }

    /* renamed from: w8 */
    public void m31678w8() {
        InterfaceC0162b interfaceC0162b = this.f27010f;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo914w8();
        }
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
