package is;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.chaoxing.fanya.common.model.Clazz;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: is.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34957c {

    /* renamed from: b */
    public static C34957c f132298b = new C34957c();

    /* renamed from: a */
    public InterfaceC34956b f132299a;

    /* renamed from: f */
    public static C34957c m138837f() {
        return f132298b;
    }

    /* renamed from: a */
    public void m138838a(Fragment fragment, String groupId, List<String> selectedMessage, int requestCode) {
        InterfaceC34956b interfaceC34956b = this.f132299a;
        if (interfaceC34956b != null) {
            interfaceC34956b.mo138830b(fragment, groupId, selectedMessage, requestCode);
        }
    }

    /* renamed from: b */
    public void m138839b(Activity mActivity, int requestCode) {
        InterfaceC34956b interfaceC34956b = this.f132299a;
        if (interfaceC34956b != null) {
            interfaceC34956b.mo138835g(mActivity, requestCode);
        }
    }

    /* renamed from: c */
    public List<Clazz> m138840c(Context context) {
        InterfaceC34956b interfaceC34956b = this.f132299a;
        return interfaceC34956b != null ? interfaceC34956b.mo138832d(context) : new ArrayList();
    }

    /* renamed from: d */
    public void m138841d(Context context, InterfaceC34955a listener) {
        InterfaceC34956b interfaceC34956b = this.f132299a;
        if (interfaceC34956b != null) {
            interfaceC34956b.mo138833e(context, listener);
        }
    }

    /* renamed from: g */
    public void m138843g(Context context) {
        InterfaceC34956b interfaceC34956b = this.f132299a;
        if (interfaceC34956b != null) {
            interfaceC34956b.mo138831c(context);
        }
    }

    /* renamed from: h */
    public void m138844h() {
        InterfaceC34956b interfaceC34956b = this.f132299a;
        if (interfaceC34956b != null) {
            interfaceC34956b.mo138829a();
        }
    }

    /* renamed from: i */
    public void m138845i(InterfaceC34956b callbacks) {
        this.f132299a = callbacks;
    }

    /* renamed from: j */
    public void m138846j() {
        InterfaceC34956b interfaceC34956b = this.f132299a;
        if (interfaceC34956b != null) {
            interfaceC34956b.mo138834f();
        }
    }

    /* renamed from: e */
    public List<String> m138842e(String groupId) {
        InterfaceC34956b interfaceC34956b;
        if (TextUtils.isEmpty(groupId) || (interfaceC34956b = this.f132299a) == null) {
            return null;
        }
        return interfaceC34956b.mo138836h(groupId);
    }
}
