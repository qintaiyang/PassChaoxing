package com.chaoxing.mobile.office.utils;

import android.app.Activity;
import android.app.AlertDialog;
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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20095g1 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.g1$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ c f73775a;

        /* renamed from: b */
        public final /* synthetic */ boolean f73776b;

        public a(final c val$callback, final boolean val$isForceQuit) {
            this.f73775a = val$callback;
            this.f73776b = val$isForceQuit;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            c cVar = this.f73775a;
            if (cVar != null) {
                if (this.f73776b) {
                    cVar.mo79097c();
                } else {
                    dialog.dismiss();
                    this.f73775a.onCancel();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.g1$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f73777a;

        /* renamed from: b */
        public final /* synthetic */ Object f73778b;

        /* renamed from: c */
        public final /* synthetic */ int f73779c;

        /* renamed from: d */
        public final /* synthetic */ Activity f73780d;

        /* renamed from: e */
        public final /* synthetic */ c f73781e;

        /* renamed from: f */
        public final /* synthetic */ String f73782f;

        public b(final boolean val$openLocationPermission, final Object val$host, final int val$requestCode, final Activity val$activity, final c val$callback, final String val$permission) {
            this.f73777a = val$openLocationPermission;
            this.f73778b = val$host;
            this.f73779c = val$requestCode;
            this.f73780d = val$activity;
            this.f73781e = val$callback;
            this.f73782f = val$permission;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (this.f73777a) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", this.f73780d.getPackageName(), null));
                C20095g1.m79335f(this.f73778b, intent, this.f73779c);
            } else {
                C20095g1.m79335f(this.f73778b, new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), this.f73779c);
            }
            c cVar = this.f73781e;
            if (cVar != null) {
                cVar.mo79095a(this.f73782f);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.g1$c */
    public interface c {
        /* renamed from: a */
        void mo79095a(String permission);

        /* renamed from: b */
        void mo79096b(String permission);

        /* renamed from: c */
        void mo79097c();

        void onCancel();
    }

    /* renamed from: c */
    public static void m79332c(Fragment fragment, String permission, String rationale, int requestCode, c callback) {
        m79333d(fragment, permission, rationale, requestCode, callback, false, true);
    }

    /* renamed from: e */
    public static Activity m79334e(@NonNull Object host) {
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

    /* renamed from: f */
    public static void m79335f(@NonNull Object object, Intent intent, int requestCode) {
        if (object instanceof Activity) {
            ((Activity) object).startActivityForResult(intent, requestCode);
        } else if (object instanceof Fragment) {
            ((Fragment) object).startActivityForResult(intent, requestCode);
        } else if (object instanceof android.app.Fragment) {
            ((android.app.Fragment) object).startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: b */
    public static void m79331b(Activity activity, String permission, String rationale, int requestCode, c callback, boolean isForceQuit, boolean openLocationPermission) {
        m79333d(activity, permission, rationale, requestCode, callback, isForceQuit, openLocationPermission);
    }

    @MainThread
    /* renamed from: d */
    public static void m79333d(final Object host, final String permission, String rationale, final int requestCode, final c callback, boolean isForceQuit, boolean openLocationPermission) {
        int i11;
        Activity activityM79334e = m79334e(host);
        if (activityM79334e != null && !C26117w.m106865q(permission)) {
            if (openLocationPermission && ContextCompat.checkSelfPermission(activityM79334e, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                if (callback != null) {
                    callback.mo79096b(permission);
                    return;
                }
                return;
            }
            View viewInflate = LayoutInflater.from(activityM79334e).inflate(C8207R.layout.dialog_ask_permission, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C8207R.id.tv_rationale)).setText(rationale);
            ((CheckBox) viewInflate.findViewById(C8207R.id.cb_dont_ask)).setVisibility(8);
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(activityM79334e).setTitle(C8207R.string.permission_settings).setView(viewInflate).setPositiveButton(C8207R.string.public_settings, new b(openLocationPermission, host, requestCode, activityM79334e, callback, permission));
            if (isForceQuit) {
                i11 = C8207R.string.logout;
            } else {
                i11 = C8207R.string.comment_cancle;
            }
            positiveButton.setNegativeButton(i11, new a(callback, isForceQuit)).setCancelable(false).create().show();
            return;
        }
        if (callback != null) {
            callback.mo79096b(permission);
        }
    }
}
