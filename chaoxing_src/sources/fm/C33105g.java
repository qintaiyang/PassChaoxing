package fm;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import ba.C2934b;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.about.model.ApkInfo;
import com.chaoxing.mobile.settings.about.model.ApkInfoPart;
import com.chaoxing.mobile.settings.about.model.VersionInfo;
import com.chaoxing.mobile.settings.about.upgrade.ConnectivityReceiver;
import com.chaoxing.mobile.settings.about.upgrade.InstallDialogFragment;
import com.chaoxing.mobile.settings.about.upgrade.UpgradeBetaDialogFragment;
import com.chaoxing.mobile.settings.about.upgrade.UpgradeDialogFragment;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.securitylib.cert.OnlineCert;
import com.danikula.videocache.file.C25457b;
import fm.C33105g;
import ie.C33960f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import p1063wv.C41243d;
import p1096xr.C41467h;
import p1161zl.C41950c;
import p540e9.SharedPreferencesC32779b;
import p550em.C32844p;
import p678j9.C35095f;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fm.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33105g {

    /* renamed from: c */
    public static final String f127330c = "UpgradeAssistant";

    /* renamed from: d */
    public static final String f127331d = "ignoreInstallVersionName";

    /* renamed from: e */
    public static volatile C33105g f127332e;

    /* renamed from: a */
    public final Context f127333a;

    /* renamed from: b */
    public final Map<FragmentActivity, ConnectivityReceiver> f127334b = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fm.g$a */
    public class a extends LiveData<ResponseData<File>> {

        /* renamed from: a */
        public boolean f127335a = false;

        /* renamed from: b */
        public final /* synthetic */ VersionInfo f127336b;

        /* renamed from: c */
        public final /* synthetic */ Context f127337c;

        public a(final VersionInfo val$versionInfo, final Context val$appContext) {
            this.f127336b = val$versionInfo;
            this.f127337c = val$appContext;
        }

        /* renamed from: a */
        public static /* synthetic */ void m134504a(a aVar, VersionInfo versionInfo, Context context) throws IOException {
            aVar.getClass();
            String downloadurl = versionInfo.getApkInfo().getDownloadurl();
            if (downloadurl == null) {
                aVar.postValue(new ResponseData(0, null, null));
                return;
            }
            String showedversion = versionInfo.getApkInfo().getShowedversion();
            File fileM134483j = C33105g.m134483j(context);
            String strM134484k = C33105g.m134484k(showedversion);
            File file = new File(fileM134483j, strM134484k);
            File file2 = new File(fileM134483j, strM134484k + C25457b.f97014d);
            try {
                if (!fileM134483j.exists()) {
                    fileM134483j.mkdirs();
                }
                C33105g.this.m134494g(fileM134483j);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    InputStream inputStreamM139172b = C35095f.m139230l(downloadurl).m139277n().m139172b();
                    try {
                        byte[] bArr = new byte[2097152];
                        while (true) {
                            int i11 = inputStreamM139172b.read(bArr);
                            if (i11 == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i11);
                            }
                        }
                        fileOutputStream.flush();
                        inputStreamM139172b.close();
                        fileOutputStream.close();
                        if (file2.renameTo(file)) {
                            aVar.postValue(new ResponseData(1, file, null));
                        } else {
                            file2.delete();
                            aVar.postValue(new ResponseData(0, null, null));
                        }
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e11) {
                C2934b.m4126j().m4157d("下载最新版失败", e11);
                try {
                    if (file2.exists()) {
                        file2.delete();
                    }
                } catch (Exception unused) {
                }
                aVar.postValue(new ResponseData(0, null, null));
            }
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f127335a) {
                return;
            }
            this.f127335a = true;
            final VersionInfo versionInfo = this.f127336b;
            final Context context = this.f127337c;
            new Thread(new Runnable() { // from class: fm.f
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    C33105g.a.m134504a(this.f127327a, versionInfo, context);
                }
            }).start();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fm.g$b */
    public class b implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f127339a;

        /* renamed from: b */
        public final /* synthetic */ ConnectivityReceiver f127340b;

        public b(final FragmentActivity val$activity, final ConnectivityReceiver val$receiver) {
            this.f127339a = val$activity;
            this.f127340b = val$receiver;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean connected) {
            if (connected.booleanValue() && C33960f.m137142r(this.f127339a)) {
                this.f127340b.m87719a().removeObserver(this);
                if (C33105g.this.f127334b.containsKey(this.f127339a)) {
                    try {
                        this.f127339a.unregisterReceiver(this.f127340b);
                        C33105g.this.f127334b.remove(this.f127339a);
                    } catch (Exception unused) {
                    }
                    C33105g.this.m134492e(this.f127339a);
                }
            }
        }
    }

    /* renamed from: p */
    public static boolean m134488p(@NonNull Context context, String versionName) {
        if (versionName != null) {
            if (SharedPreferencesC32779b.m133260k(context, C22775j0.f84151a).getBoolean("ignoreUpdateGray_" + versionName, false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final int m134495h(String[] pushVersionNames, String[] versionNames) {
        int iMin = Math.min(pushVersionNames.length, versionNames.length);
        for (int i11 = 0; i11 < iMin; i11++) {
            if (Integer.parseInt(pushVersionNames[i11]) > Integer.parseInt(versionNames[i11])) {
                return 1;
            }
            if (Integer.parseInt(pushVersionNames[i11]) < Integer.parseInt(versionNames[i11])) {
                return -1;
            }
        }
        return 0;
    }

    /* renamed from: j */
    public static File m134483j(Context context) {
        return new File(C39258a.m159704f(context).getDirectory(), "latest");
    }

    /* renamed from: k */
    public static String m134484k(String versionName) {
        return versionName + ".apk";
    }

    /* renamed from: l */
    public static void m134485l(@NonNull Context context, String versionName) {
        SharedPreferencesC32779b.m133260k(context, C22775j0.f84151a).edit().putBoolean("ignoreUpdateGray_" + versionName, true).apply();
    }

    /* renamed from: m */
    public static void m134486m(@NonNull Context context, String versionName) {
        SharedPreferencesC32779b.m133260k(context, f127330c).edit().putString(f127331d, versionName).apply();
    }

    /* renamed from: n */
    public static void m134487n(@NonNull Context context, String versionName) {
        SharedPreferencesC32779b.m133260k(context, C41950c.f152412a).edit().putString(C41950c.f152422k, versionName).apply();
    }

    /* renamed from: q */
    public static boolean m134489q(@NonNull Context context, String versionName) {
        return versionName != null && versionName.equals(SharedPreferencesC32779b.m133260k(context, f127330c).getString(f127331d, null));
    }

    /* renamed from: r */
    public static boolean m134490r(@NonNull Context context, String versionName) {
        return versionName != null && versionName.equals(SharedPreferencesC32779b.m133260k(context, C41950c.f152412a).getString(C41950c.f152422k, null));
    }

    /* renamed from: y */
    public static C33105g m134491y(@NonNull Context context) {
        if (f127332e == null) {
            synchronized (C33105g.class) {
                try {
                    if (f127332e == null) {
                        f127332e = new C33105g(context);
                    }
                } finally {
                }
            }
        }
        return f127332e;
    }

    /* renamed from: f */
    public final void m134493f(VersionInfo versionInfo) {
        if (versionInfo == null || versionInfo.getApkInfo() == null) {
            return;
        }
        String certificate = versionInfo.getApkInfo().getCertificate();
        if (TextUtils.isEmpty(certificate)) {
            return;
        }
        try {
            OnlineCert onlineCert = (OnlineCert) C41243d.m166798a().m107935r(certificate, OnlineCert.class);
            if (onlineCert != null) {
                C41467h.m167839j().m167841i(onlineCert);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u */
    public final /* synthetic */ void m134500u(FragmentActivity fragmentActivity, VersionInfo versionInfo, ResponseData responseData) {
        if (responseData.status == 1) {
            m134503x(fragmentActivity, versionInfo);
        }
    }

    /* renamed from: v */
    public final void m134501v(Activity activity, VersionInfo versionInfo) {
        Intent intent = new Intent(activity, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setShowBackBtnOnFrontPage(versionInfo.getApkInfo().getIsForcedTooltip());
        webViewerParams.setSystemBtnCanBack(versionInfo.getApkInfo().getIsForcedTooltip());
        webViewerParams.setUrl(versionInfo.getApkInfo().getTooltipUrl());
        webViewerParams.setTitle(activity.getString(C8207R.string.settings_title_upgrade_notes));
        intent.putExtra("webViewerParams", webViewerParams);
        activity.startActivity(intent);
    }

    /* renamed from: w */
    public final void m134502w(final FragmentActivity activity) {
        if (this.f127334b.containsKey(activity)) {
            return;
        }
        final ConnectivityReceiver connectivityReceiver = new ConnectivityReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        activity.registerReceiver(connectivityReceiver, intentFilter);
        activity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: fm.e
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                C33105g.m134480b(this.f127324a, activity, connectivityReceiver, lifecycleOwner, event);
            }
        });
        this.f127334b.put(activity, connectivityReceiver);
        connectivityReceiver.m87719a().observe(activity, new b(activity, connectivityReceiver));
    }

    public C33105g(Context context) {
        this.f127333a = context.getApplicationContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m134479a(C33105g c33105g, FragmentActivity fragmentActivity, ResponseData responseData) {
        c33105g.getClass();
        try {
            if (responseData.status == 1) {
                VersionInfo versionInfo = (VersionInfo) responseData.data;
                c33105g.m134493f(versionInfo);
                if (versionInfo.getApkInfo().getNeedTooltip() == 1) {
                    c33105g.m134501v(fragmentActivity, versionInfo);
                    return;
                }
                if (c33105g.m134499t(versionInfo)) {
                    UpgradeDialogFragment upgradeDialogFragmentM87731m9 = UpgradeDialogFragment.m87731m9(versionInfo);
                    upgradeDialogFragmentM87731m9.setCancelable(false);
                    upgradeDialogFragmentM87731m9.show(fragmentActivity.getSupportFragmentManager(), "UpgradeDialogFragment");
                } else if (c33105g.m134497o(versionInfo)) {
                    UpgradeBetaDialogFragment upgradeBetaDialogFragmentM87727l9 = UpgradeBetaDialogFragment.m87727l9(versionInfo);
                    upgradeBetaDialogFragmentM87727l9.setCancelable(false);
                    upgradeBetaDialogFragmentM87727l9.show(fragmentActivity.getSupportFragmentManager(), "UpgradeBetaDialogFragment");
                }
            }
        } catch (Exception e11) {
            C2934b.m4126j().m4157d("检查版本升级失败", e11);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m134480b(C33105g c33105g, FragmentActivity fragmentActivity, ConnectivityReceiver connectivityReceiver, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        c33105g.getClass();
        if (event == Lifecycle.Event.ON_DESTROY && c33105g.f127334b.containsKey(fragmentActivity)) {
            try {
                fragmentActivity.unregisterReceiver(connectivityReceiver);
                c33105g.f127334b.remove(fragmentActivity);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: e */
    public void m134492e(@NonNull final FragmentActivity activity) {
        C32844p.m133657n(activity).observe(activity, new Observer() { // from class: fm.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C33105g.m134479a(this.f127322a, activity, (ResponseData) obj);
            }
        });
    }

    /* renamed from: g */
    public final void m134494g(File dir) {
        try {
            File[] fileArrListFiles = dir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: i */
    public final LiveData<ResponseData<File>> m134496i(Context context, VersionInfo versionInfo) {
        return new a(versionInfo, context.getApplicationContext());
    }

    /* renamed from: o */
    public final boolean m134497o(VersionInfo versionInfo) {
        String partversion;
        ApkInfoPart apkInfo_part = versionInfo.getApkInfo_part();
        if (apkInfo_part == null || (partversion = apkInfo_part.getPartversion()) == null || partversion.isEmpty() || apkInfo_part.getHavePart() == 0 || m134488p(this.f127333a, partversion)) {
            return false;
        }
        String strM133655l = C32844p.m133655l(this.f127333a);
        if (strM133655l.equals(partversion)) {
            return false;
        }
        String[] strArrSplit = partversion.split("\\.");
        String[] strArrSplit2 = strM133655l.split("\\.");
        int iM134495h = m134495h(strArrSplit, strArrSplit2);
        if (iM134495h != 1 && (iM134495h != 0 || strArrSplit.length <= strArrSplit2.length)) {
            return false;
        }
        return true;
    }

    /* renamed from: s */
    public final boolean m134498s(VersionInfo versionInfo) {
        String showedversion = versionInfo.getApkInfo().getShowedversion();
        if (m134489q(this.f127333a, showedversion)) {
            return false;
        }
        String strM133655l = C32844p.m133655l(this.f127333a);
        String[] strArrSplit = showedversion.split("\\.");
        String[] strArrSplit2 = strM133655l.split("\\.");
        int iM134495h = m134495h(strArrSplit, strArrSplit2);
        if (iM134495h != 1 && (iM134495h != 0 || strArrSplit.length <= strArrSplit2.length)) {
            return false;
        }
        return true;
    }

    /* renamed from: t */
    public final boolean m134499t(VersionInfo versionInfo) {
        String version;
        ApkInfo apkInfo = versionInfo.getApkInfo();
        if (apkInfo == null || (version = apkInfo.getVersion()) == null || version.isEmpty()) {
            return false;
        }
        String strM133655l = C32844p.m133655l(this.f127333a);
        if (strM133655l.equals(version) || m134490r(this.f127333a, strM133655l)) {
            return false;
        }
        String[] strArrSplit = version.split("\\.");
        String[] strArrSplit2 = strM133655l.split("\\.");
        int iM134495h = m134495h(strArrSplit, strArrSplit2);
        if (iM134495h != 1 && (iM134495h != 0 || strArrSplit.length <= strArrSplit2.length)) {
            return false;
        }
        return true;
    }

    /* renamed from: x */
    public final void m134503x(FragmentActivity activity, VersionInfo versionInfo) {
        InstallDialogFragment installDialogFragmentM87723l9 = InstallDialogFragment.m87723l9(versionInfo);
        installDialogFragmentM87723l9.setCancelable(false);
        installDialogFragmentM87723l9.show(activity.getSupportFragmentManager(), "InstallDialogFragment");
    }
}
