package com.chaoxing.mobile.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.chaoxing.mobile.util.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22767f0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.f0$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CheckBox f84136a;

        /* renamed from: b */
        public final /* synthetic */ Activity f84137b;

        /* renamed from: c */
        public final /* synthetic */ String f84138c;

        /* renamed from: d */
        public final /* synthetic */ c f84139d;

        public a(final CheckBox val$cbDontAsk, final Activity val$activity, final String val$permission, final c val$callback) {
            this.f84136a = val$cbDontAsk;
            this.f84137b = val$activity;
            this.f84138c = val$permission;
            this.f84139d = val$callback;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (this.f84136a.isChecked()) {
                C22767f0.m91333c(this.f84137b, this.f84138c);
            }
            c cVar = this.f84139d;
            if (cVar != null) {
                cVar.mo57054b(this.f84138c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.f0$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f84140a;

        /* renamed from: b */
        public final /* synthetic */ Object f84141b;

        /* renamed from: c */
        public final /* synthetic */ int f84142c;

        /* renamed from: d */
        public final /* synthetic */ c f84143d;

        /* renamed from: e */
        public final /* synthetic */ String f84144e;

        public b(final Activity val$activity, final Object val$host, final int val$requestCode, final c val$callback, final String val$permission) {
            this.f84140a = val$activity;
            this.f84141b = val$host;
            this.f84142c = val$requestCode;
            this.f84143d = val$callback;
            this.f84144e = val$permission;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", this.f84140a.getPackageName(), null));
            C22767f0.m91339i(this.f84141b, intent, this.f84142c);
            c cVar = this.f84143d;
            if (cVar != null) {
                cVar.mo57053a(this.f84144e);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.f0$c */
    public interface c {
        /* renamed from: a */
        void mo57053a(String permission);

        /* renamed from: b */
        void mo57054b(String permission);
    }

    /* renamed from: c */
    public static void m91333c(Context context, String permission) {
        C22775j0.m91369h(context, permission, 0);
    }

    /* renamed from: g */
    public static int m91337g(Context context, String permission) {
        return C22775j0.m91364c(context, permission, -1);
    }

    /* renamed from: h */
    public static Activity m91338h(@NonNull Object host) {
        if (host instanceof Activity) {
            return (Activity) host;
        }
        if (host instanceof Fragment) {
            return ((Fragment) host).getActivity();
        }
        if (host instanceof android.app.Fragment) {
            return ((android.app.Fragment) host).getActivity();
        }
        return null;
    }

    /* renamed from: i */
    public static void m91339i(@NonNull Object object, Intent intent, int requestCode) {
        if (object instanceof Activity) {
            ((Activity) object).startActivityForResult(intent, requestCode);
        } else if (object instanceof Fragment) {
            ((Fragment) object).startActivityForResult(intent, requestCode);
        } else if (object instanceof android.app.Fragment) {
            ((android.app.Fragment) object).startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: d */
    public static void m91334d(Activity activity, String permission, String rationale, int requestCode, c callback) {
        m91336f(activity, permission, rationale, requestCode, callback);
    }

    /* renamed from: e */
    public static void m91335e(Fragment fragment, String permission, String rationale, int requestCode, c callback) {
        m91336f(fragment, permission, rationale, requestCode, callback);
    }

    @MainThread
    /* renamed from: f */
    public static void m91336f(final Object host, final String permission, String rationale, final int requestCode, final c callback) {
        Activity activityM91338h = m91338h(host);
        if (activityM91338h != null && !C26117w.m106865q(permission)) {
            if (m91337g(activityM91338h, permission) == 0) {
                if (callback != null) {
                    callback.mo57054b(permission);
                    return;
                }
                return;
            } else {
                View viewInflate = LayoutInflater.from(activityM91338h).inflate(C8207R.layout.dialog_ask_permission, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(C8207R.id.tv_rationale)).setText(rationale);
                new AlertDialog.Builder(activityM91338h).setTitle(C8207R.string.permission_settings).setView(viewInflate).setPositiveButton(C8207R.string.public_settings, new b(activityM91338h, host, requestCode, callback, permission)).setNegativeButton(C8207R.string.public_cancel, new a((CheckBox) viewInflate.findViewById(C8207R.id.cb_dont_ask), activityM91338h, permission, callback)).setCancelable(false).create().show();
                return;
            }
        }
        if (callback != null) {
            callback.mo57054b(permission);
        }
    }
}
