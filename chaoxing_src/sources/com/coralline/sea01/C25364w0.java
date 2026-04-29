package com.coralline.sea01;

import android.app.KeyguardManager;
import android.content.Context;
import com.coralline.sea01.C25351s;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25364w0 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96532a;

    /* renamed from: b */
    public final KeyguardManager f96533b;

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f96532a == null || interfaceC25349r0 == null) {
            return;
        }
        KeyguardManager keyguardManager = this.f96533b;
        if (keyguardManager == null) {
            ((C25351s.b.a) interfaceC25349r0).m103625a(new C25355t0("KeyguardManager not found"));
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", null).invoke(this.f96533b, null);
            if (objInvoke == null) {
                throw new C25355t0("OAID obtain failed");
            }
            ((C25351s.b.a) interfaceC25349r0).m103626a(objInvoke.toString());
        } catch (Exception unused) {
        }
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        KeyguardManager keyguardManager;
        if (this.f96532a == null || (keyguardManager = this.f96533b) == null) {
            return false;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("isSupported", null).invoke(this.f96533b, null);
            Objects.requireNonNull(objInvoke);
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public C25364w0(Context context) {
        this.f96532a = context;
        this.f96533b = (KeyguardManager) context.getSystemService("keyguard");
    }
}
