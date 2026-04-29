package com.kbeanie.multipicker.core;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.utils.C3734b;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import i90.C33936a;
import java.io.File;
import java.util.UUID;
import ly.C37570b;
import ly.C37572d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.core.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC28202b {

    /* renamed from: i */
    public static final String f106159i = "b";

    /* renamed from: j */
    public static boolean f106160j;

    /* renamed from: a */
    public Activity f106161a;

    /* renamed from: b */
    public Fragment f106162b;

    /* renamed from: c */
    public android.app.Fragment f106163c;

    /* renamed from: d */
    public final int f106164d;

    /* renamed from: e */
    public int f106165e;

    /* renamed from: f */
    public int f106166f = 100;

    /* renamed from: g */
    public Bundle f106167g;

    /* renamed from: h */
    public boolean f106168h;

    public AbstractC28202b(Activity activity, int i11) {
        this.f106161a = activity;
        this.f106164d = i11;
        m113433g();
    }

    /* renamed from: h */
    public boolean m113434h() {
        return true;
    }

    /* renamed from: i */
    public abstract String mo113356i() throws PickerException;

    /* renamed from: q */
    public abstract void mo113357q(Intent intent);

    @TargetApi(11)
    /* renamed from: c */
    public Context m113429c() {
        Activity activity = this.f106161a;
        if (activity != null) {
            return activity;
        }
        Fragment fragment = this.f106162b;
        if (fragment != null) {
            return fragment.getActivity();
        }
        android.app.Fragment fragment2 = this.f106163c;
        if (fragment2 != null) {
            return fragment2.getActivity();
        }
        return null;
    }

    /* renamed from: d */
    public String m113430d(String str) throws PickerException {
        int i11 = this.f106166f;
        if (i11 == 100) {
            return C37570b.m154492j(str, m113429c());
        }
        if (i11 == 200) {
            return C37570b.m154491i(str, m113429c());
        }
        if (i11 == 300) {
            return C37570b.m154490h(m113429c());
        }
        if (i11 != 400) {
            return null;
        }
        return C37570b.m154493k(m113429c());
    }

    /* renamed from: e */
    public String m113431e() {
        return m113429c().getPackageName() + ".multipicker.fileprovider";
    }

    /* renamed from: f */
    public String m113432f(String str, String str2) throws PickerException {
        File file = new File(m113429c().getFilesDir(), str2.equals(Environment.DIRECTORY_MOVIES) ? "movies" : str2.equals(Environment.DIRECTORY_PICTURES) ? "pictures" : "");
        file.mkdirs();
        return new File(file.getAbsolutePath() + File.separator + UUID.randomUUID().toString() + C3734b.f7400h + str).getAbsolutePath();
    }

    /* renamed from: g */
    public final void m113433g() {
        f106160j = new C33936a(m113429c()).m137069b();
    }

    @TargetApi(11)
    /* renamed from: j */
    public void m113435j(Intent intent, int i11) {
        if (this.f106168h) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        Activity activity = this.f106161a;
        if (activity != null) {
            activity.startActivityForResult(intent, i11);
            return;
        }
        Fragment fragment = this.f106162b;
        if (fragment != null) {
            fragment.startActivityForResult(intent, i11);
            return;
        }
        android.app.Fragment fragment2 = this.f106163c;
        if (fragment2 != null) {
            fragment2.startActivityForResult(intent, i11);
        }
    }

    /* renamed from: l */
    public void m113436l(int i11) {
        this.f106166f = i11;
        if (i11 == 100) {
            m113428b();
        }
    }

    /* renamed from: m */
    public void m113437m(boolean z11) {
        new C33936a(m113429c()).m137070c(z11);
    }

    /* renamed from: n */
    public void m113438n(Bundle bundle) {
        this.f106167g = bundle;
    }

    @Deprecated
    /* renamed from: o */
    public void m113439o(String str) {
        new C33936a(m113429c()).m137071d(str);
    }

    /* renamed from: p */
    public void m113440p(int i11) {
        this.f106165e = i11;
    }

    /* renamed from: k */
    public static long m113426k(Uri uri, Context context) {
        if (uri.toString().startsWith("file")) {
            return new File(uri.getPath()).length();
        }
        if (uri.toString().startsWith("content")) {
            Cursor cursorQuery = null;
            try {
                cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
                    cursorQuery.close();
                    return j11;
                }
                cursorQuery.close();
                return 0L;
            } catch (Exception unused) {
                cursorQuery.close();
            } catch (Throwable th2) {
                cursorQuery.close();
                throw th2;
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public String m113427a(String str, String str2) throws PickerException {
        return m113430d(str2) + File.separator + UUID.randomUUID().toString() + C3734b.f7400h + str;
    }

    /* renamed from: b */
    public final void m113428b() {
        boolean z11;
        boolean z12 = false;
        if (m113429c().checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        String str = f106159i;
        C37572d.m154496a(str, "checkIfPermissionsAvailable: In Manifest(WRITE_EXTERNAL_STORAGE): " + z11);
        if (m113429c().checkCallingOrSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            z12 = true;
        }
        C37572d.m154496a(str, "checkIfPermissionsAvailable: In Manifest(READ_EXTERNAL_STORAGE): " + z12);
        if (z11 && z12) {
            return;
        }
        if (!z11) {
            C37572d.m154497b(str, "android.permission.WRITE_EXTERNAL_STORAGE permission is missing in manifest file");
        }
        if (!z12) {
            C37572d.m154497b(str, "android.permission.READ_EXTERNAL_STORAGE permission is missing in manifest file");
        }
        throw new RuntimeException("Permissions required in Manifest");
    }

    public AbstractC28202b(Fragment fragment, int i11) {
        this.f106162b = fragment;
        this.f106164d = i11;
        m113433g();
    }

    public AbstractC28202b(android.app.Fragment fragment, int i11) {
        this.f106163c = fragment;
        this.f106164d = i11;
        m113433g();
    }
}
