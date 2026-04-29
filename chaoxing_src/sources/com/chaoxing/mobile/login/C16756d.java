package com.chaoxing.mobile.login;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity;
import com.chaoxing.study.account.AccountManager;
import com.taobao.accs.common.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16756d {

    /* renamed from: a */
    public static final int f59637a = -1;

    /* renamed from: b */
    public static final int f59638b = 0;

    /* renamed from: c */
    public static final int f59639c = 1;

    /* renamed from: d */
    public static String f59640d = null;

    /* renamed from: e */
    public static int f59641e = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.d$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f59642a;

        public a(final Context val$context) {
            this.f59642a = val$context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C16756d.m64949b(this.f59642a);
        }
    }

    /* renamed from: b */
    public static void m64949b(Context context) {
        Intent intent = new Intent(context, (Class<?>) PersonEmailPhoneEditActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(Constants.KEY_USER_ID, AccountManager.m97946E().m97969F());
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: c */
    public static void m64950c(final Context context) {
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24858C("应国家法规对于账号实名的要求，进行下一步操作前，请先绑定手机。");
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, null);
        customerDialog.m24869N("去绑定", new a(context));
        customerDialog.show();
    }
}
