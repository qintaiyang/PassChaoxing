package p963tb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.VerifyCodeActivity;
import com.fanzhou.util.C26117w;
import ie.C33968n;
import ie.InterfaceC33958d;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tb.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40269d {

    /* renamed from: a */
    public static final int f146639a = 26744;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tb.d$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ Context f146640a;

        /* renamed from: b */
        public final /* synthetic */ String f146641b;

        /* renamed from: c */
        public final /* synthetic */ boolean f146642c;

        public a(final Context val$context, final String val$json, final boolean val$isRefresh) {
            this.f146640a = val$context;
            this.f146641b = val$json;
            this.f146642c = val$isRefresh;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            C40269d.m163485c(this.f146640a, new JSONObject(this.f146641b), this.f146642c);
        }
    }

    /* renamed from: a */
    public static void m163483a(final Context context, final String json) {
        m163484b(context, json, false);
    }

    /* renamed from: b */
    public static void m163484b(final Context context, final String json, final boolean isRefresh) {
        C33968n.m137221b(new a(context, json, isRefresh));
    }

    /* renamed from: c */
    public static void m163485c(Context context, JSONObject response, boolean isRefresh) {
        if (C26117w.m106867s(response.optString("error"))) {
            return;
        }
        String strOptString = response.optString("error_description");
        String strOptString2 = response.optString("unlock_form_path");
        String strOptString3 = response.optString("unlock_form_ucodename");
        String strOptString4 = response.optString("verify_png_path");
        Intent intent = new Intent(context, (Class<?>) VerifyCodeActivity.class);
        intent.putExtra("description", strOptString);
        intent.putExtra("path", strOptString2);
        intent.putExtra("imgUrl", strOptString4);
        intent.putExtra("name", strOptString3);
        if (C26117w.m106867s(strOptString4)) {
            C6518a.m23606k(context, strOptString).m23623s();
            return;
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        } else if (isRefresh) {
            ((Activity) context).startActivityForResult(intent, f146639a);
        } else {
            context.startActivity(intent);
        }
    }
}
