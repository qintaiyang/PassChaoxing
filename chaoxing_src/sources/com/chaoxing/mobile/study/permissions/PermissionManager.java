package com.chaoxing.mobile.study.permissions;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.study.permissions.CPermissions;
import com.chaoxing.mobile.study.permissions.DialogC22658b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PermissionManager {

    /* renamed from: b */
    public static volatile PermissionManager f83703b;

    /* renamed from: a */
    public DialogC22658b f83704a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.permissions.PermissionManager$a */
    public class C22656a implements DialogC22658b.a {

        /* renamed from: a */
        public final /* synthetic */ AppCompatActivity f83706a;

        /* renamed from: b */
        public final /* synthetic */ String[] f83707b;

        /* renamed from: c */
        public final /* synthetic */ int f83708c;

        /* renamed from: d */
        public final /* synthetic */ GenericLifecycleObserver f83709d;

        public C22656a(final AppCompatActivity val$appCompatActivity, final String[] val$permissions, final int val$requestCode, final GenericLifecycleObserver val$hostLifecycleObserver) {
            this.f83706a = val$appCompatActivity;
            this.f83707b = val$permissions;
            this.f83708c = val$requestCode;
            this.f83709d = val$hostLifecycleObserver;
        }

        @Override // com.chaoxing.mobile.study.permissions.DialogC22658b.a
        /* renamed from: a */
        public void mo90723a() {
            if (PermissionManager.this.f83704a != null) {
                PermissionManager.this.f83704a.dismiss();
            }
            this.f83706a.requestPermissions(this.f83707b, this.f83708c);
        }

        @Override // com.chaoxing.mobile.study.permissions.DialogC22658b.a
        public void onDismiss() {
            this.f83706a.getLifecycle().removeObserver(this.f83709d);
        }
    }

    /* renamed from: d */
    public static PermissionManager m90719d() {
        if (f83703b == null) {
            synchronized (PermissionManager.class) {
                try {
                    if (f83703b == null) {
                        f83703b = new PermissionManager();
                    }
                } finally {
                }
            }
        }
        return f83703b;
    }

    /* renamed from: c */
    public final List<CPermissions.Permission> m90720c(String... permissions) {
        CPermissions.Permission permissionM90715a;
        ArrayList arrayList = new ArrayList();
        Application applicationM30979m = C8104e.m30969l().m30979m();
        for (String str : permissions) {
            if (ContextCompat.checkSelfPermission(applicationM30979m, str) != 0 && (permissionM90715a = CPermissions.m90715a(str)) != CPermissions.Permission.UNKNOWN && !arrayList.contains(permissionM90715a)) {
                arrayList.add(permissionM90715a);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public boolean m90721e(Activity activity, String[] permissions, int requestCode) {
        if (Build.VERSION.SDK_INT >= 23 && !CPermissions.f83702a.contains(activity.getClass()) && permissions != null && permissions.length != 0) {
            List<CPermissions.Permission> listM90720c = m90720c(permissions);
            if (!listM90720c.isEmpty() && m90722f(activity, permissions, listM90720c, requestCode)) {
                return true;
            }
        }
        return false;
    }

    @TargetApi(23)
    /* renamed from: f */
    public final boolean m90722f(Activity activity, String[] permissions, List<CPermissions.Permission> deniedPermissions, int requestCode) {
        if (!(activity instanceof AppCompatActivity)) {
            return false;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
        DialogC22658b dialogC22658b = this.f83704a;
        if (dialogC22658b != null) {
            dialogC22658b.dismiss();
            this.f83704a = null;
        }
        GenericLifecycleObserver genericLifecycleObserver = new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.study.permissions.PermissionManager.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    if (PermissionManager.this.f83704a != null) {
                        PermissionManager.this.f83704a.dismiss();
                        PermissionManager.this.f83704a = null;
                    }
                }
            }
        };
        appCompatActivity.getLifecycle().addObserver(genericLifecycleObserver);
        DialogC22658b dialogC22658b2 = new DialogC22658b(activity);
        this.f83704a = dialogC22658b2;
        dialogC22658b2.m90729e(new C22656a(appCompatActivity, permissions, requestCode, genericLifecycleObserver));
        this.f83704a.m90730f(deniedPermissions);
        return true;
    }
}
