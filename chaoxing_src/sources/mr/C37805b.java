package mr;

import android.content.Context;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mr.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37805b {

    /* renamed from: b */
    public static C37805b f139536b = new C37805b();

    /* renamed from: a */
    public InterfaceC37804a f139537a;

    /* renamed from: a */
    public static C37805b m155475a() {
        return f139536b;
    }

    /* renamed from: b */
    public void m155476b(Context context, String str) {
        InterfaceC37804a interfaceC37804a = this.f139537a;
        if (interfaceC37804a != null) {
            interfaceC37804a.mo5545b(context, str);
        }
    }

    /* renamed from: c */
    public void m155477c(Context context, String str) {
        try {
            String string = new JSONObject(str).getString("description");
            InterfaceC37804a interfaceC37804a = this.f139537a;
            if (interfaceC37804a != null) {
                interfaceC37804a.mo5544a(context, string);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public void m155478d(InterfaceC37804a interfaceC37804a) {
        this.f139537a = interfaceC37804a;
    }

    /* renamed from: e */
    public void m155479e(Context context, String str) {
        InterfaceC37804a interfaceC37804a = this.f139537a;
        if (interfaceC37804a != null) {
            interfaceC37804a.mo5547d(context, str);
        }
    }

    /* renamed from: f */
    public void m155480f(Context context, RemindBean remindBean) {
        InterfaceC37804a interfaceC37804a = this.f139537a;
        if (interfaceC37804a != null) {
            interfaceC37804a.mo5546c(context, remindBean);
        }
    }
}
