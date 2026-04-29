package p681jc;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.imageeditlibrary.EditorParams;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jc.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35133c {

    /* renamed from: a */
    public static InterfaceC35134d f132686a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jc.c$b */
    public static final class b {

        /* renamed from: a */
        public static final C35133c f132687a = new C35133c();
    }

    public C35133c() {
    }

    /* renamed from: a */
    public static void m139302a() {
        if (f132686a != null) {
            f132686a = null;
        }
    }

    /* renamed from: b */
    public static boolean m139303b(AppCompatActivity appCompatActivity, String str, boolean z11, String str2) {
        InterfaceC35134d interfaceC35134d = f132686a;
        if (interfaceC35134d != null) {
            return interfaceC35134d.mo60349a(appCompatActivity, str, z11, str2);
        }
        return false;
    }

    /* renamed from: e */
    public static Intent m139305e(Context context, EditorParams editorParams) {
        Intent intent = new Intent(context, (Class<?>) EditImageActivity.class);
        intent.putExtra("params", editorParams);
        return intent;
    }

    /* renamed from: c */
    public void m139306c(Context context, EditorParams editorParams, InterfaceC35134d interfaceC35134d) {
        f132686a = interfaceC35134d;
        Intent intent = new Intent(context, (Class<?>) EditImageActivity.class);
        intent.putExtra("params", editorParams);
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static C35133c m139304d() {
        return b.f132687a;
    }
}
