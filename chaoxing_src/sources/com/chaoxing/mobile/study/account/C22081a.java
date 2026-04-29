package com.chaoxing.mobile.study.account;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.study.account.AccountManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.account.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22081a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.a$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f81508a;

        public a(final String val$ignoreUrl) {
            this.f81508a = val$ignoreUrl;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.cancel();
            AccountManager.m97946E().m97980K0(this.f81508a, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.a$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Object f81509a;

        /* renamed from: b */
        public final /* synthetic */ String f81510b;

        public b(final Object val$host, final String val$bindUrl) {
            this.f81509a = val$host;
            this.f81510b = val$bindUrl;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.cancel();
            Object obj = this.f81509a;
            if (obj instanceof Activity) {
                C22674c.m90871b((Activity) obj, null, this.f81510b);
            } else if (obj instanceof Fragment) {
                C22674c.m90873d((Fragment) obj, null, this.f81510b);
            }
        }
    }

    /* renamed from: a */
    public static void m88004a(Object host, final String bindUrl, final String ignoreUrl) {
        CustomerDialog customerDialog = new CustomerDialog(host instanceof Activity ? (Context) host : host instanceof Fragment ? ((Fragment) host).getContext() : null);
        customerDialog.setTitle(C8207R.string.string_account_bind_student_id_title);
        customerDialog.m24883z(C8207R.string.string_account_bind_student_id_message);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.string_account_bind_student_id_cancel, new a(ignoreUrl));
        customerDialog.m24867L(C8207R.string.string_account_bind_student_id_ok, new b(host, bindUrl));
    }

    /* renamed from: b */
    public static void m88005b(Activity activity, final String bindUrl, final String ignoreUrl) {
        m88004a(activity, bindUrl, ignoreUrl);
    }

    /* renamed from: c */
    public static void m88006c(Fragment fragment, final String bindUrl, final String ignoreUrl) {
        m88004a(fragment, bindUrl, ignoreUrl);
    }
}
