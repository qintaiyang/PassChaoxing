package p550em;

import android.R;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import ba.C2934b;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.about.download.ApkDownloadCompleteReceiver;
import com.chaoxing.mobile.settings.about.download.DownloadInfo;
import com.chaoxing.mobile.settings.about.model.VersionInfo;
import com.chaoxing.study.account.AccountManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p540e9.SharedPreferencesC32779b;
import p921rh.C39569b;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: em.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32844p {

    /* renamed from: a */
    public static final String f126655a = "https://appswh.chaoxing.com/app/feedback/feedbackFill";

    /* renamed from: b */
    public static final String f126656b = "https://beian.miit.gov.cn";

    /* renamed from: c */
    public static final String f126657c = "https://app.chaoxing.com/";

    /* renamed from: d */
    public static final String f126658d = "https://app.chaoxing.com/t";

    /* renamed from: e */
    public static final C32846r f126659e = new C32846r();

    /* renamed from: f */
    public static final MediatorLiveData<VersionInfo> f126660f = new MediatorLiveData<>();

    /* renamed from: g */
    public static final MediatorLiveData<VersionInfo> f126661g = new MediatorLiveData<>();

    /* renamed from: h */
    public static final MutableLiveData<Long> f126662h = new MutableLiveData<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: em.p$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f126663a;

        public a(final Activity val$activity) {
            this.f126663a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C32844p.m133649f(this.f126663a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: em.p$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f126664a;

        /* renamed from: b */
        public final /* synthetic */ DownloadInfo f126665b;

        public b(final Activity val$activity, final DownloadInfo val$info) {
            this.f126664a = val$activity;
            this.f126665b = val$info;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C32844p.m133649f(this.f126664a);
            C32844p.m133656m(this.f126664a, this.f126665b);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m133644a(Fragment fragment, ApkDownloadCompleteReceiver apkDownloadCompleteReceiver, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            try {
                fragment.requireContext().unregisterReceiver(apkDownloadCompleteReceiver);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m133647d(FragmentActivity fragmentActivity, ApkDownloadCompleteReceiver apkDownloadCompleteReceiver, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            try {
                fragmentActivity.unregisterReceiver(apkDownloadCompleteReceiver);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: f */
    public static void m133649f(@NonNull Context context) {
        SharedPreferencesC32779b.m133260k(context, "aboutApkDownload").edit().clear().apply();
    }

    /* renamed from: g */
    public static void m133650g(@NonNull Context context, @NonNull String apkUrl, @NonNull String version) {
        DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(apkUrl));
        String str = "study_" + version + "_dl_" + new SimpleDateFormat("HHmmss", Locale.US).format(new Date()) + ".apk";
        request.setTitle("study_" + version + ".apk");
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str);
        request.setNotificationVisibility(1);
        request.allowScanningByMediaScanner();
        request.setVisibleInDownloadsUi(true);
        try {
            SharedPreferencesC32779b.m133260k(context, "aboutApkDownload").edit().putString(C39569b.a.f143600m, C40262a.m163454g(new DownloadInfo(downloadManager.enqueue(request), version))).apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public static LiveData<Long> m133651h() {
        return f126662h;
    }

    /* renamed from: i */
    public static DownloadInfo m133652i(@NonNull Context context) {
        String string = SharedPreferencesC32779b.m133260k(context, "aboutApkDownload").getString(C39569b.a.f143600m, null);
        if (string != null) {
            return (DownloadInfo) C40262a.m163448a(string, DownloadInfo.class);
        }
        return null;
    }

    /* renamed from: j */
    public static LiveData<VersionInfo> m133653j() {
        return f126660f;
    }

    /* renamed from: k */
    public static LiveData<VersionInfo> m133654k() {
        return f126661g;
    }

    /* renamed from: m */
    public static void m133656m(Context context, DownloadInfo info) {
        try {
            Uri uriForDownloadedFile = ((DownloadManager) context.getSystemService("download")).getUriForDownloadedFile(info.downloadId);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriForDownloadedFile, "application/vnd.android.package-archive");
            intent.addFlags(1);
            intent.addFlags(268435456);
            PackageManager packageManager = context.getPackageManager();
            if (intent.resolveActivity(packageManager) != null) {
                if (packageManager.queryIntentActivities(intent, 0).size() > 1) {
                    context.startActivity(Intent.createChooser(intent, null));
                } else {
                    context.startActivity(intent);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n */
    public static LiveData<ResponseData<VersionInfo>> m133657n(@NonNull Context context) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<ResponseData<VersionInfo>> liveDataM133664b = f126659e.m133664b(context.getPackageName(), AccountManager.m97946E().m97969F().getPuid());
        mediatorLiveData.addSource(liveDataM133664b, new Observer() { // from class: em.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C32844p.m133646c(mediatorLiveData, liveDataM133664b, (ResponseData) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: o */
    public static LiveData<ResponseData<VersionInfo>> m133658o() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<ResponseData<VersionInfo>> liveDataM133664b = f126659e.m133664b("com.chaoxing.mobile", AccountManager.m97946E().m97969F().getPuid());
        mediatorLiveData.addSource(liveDataM133664b, new Observer() { // from class: em.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C32844p.m133645b(mediatorLiveData, liveDataM133664b, (ResponseData) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: p */
    public static void m133659p(long downloadId) {
        f126662h.postValue(Long.valueOf(downloadId));
    }

    /* renamed from: q */
    public static void m133660q(@NonNull final Fragment fragment) {
        final ApkDownloadCompleteReceiver apkDownloadCompleteReceiver = new ApkDownloadCompleteReceiver();
        fragment.requireContext().registerReceiver(apkDownloadCompleteReceiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        fragment.getViewLifecycleOwner().getLifecycle().addObserver(new LifecycleEventObserver() { // from class: em.n
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                C32844p.m133644a(fragment, apkDownloadCompleteReceiver, lifecycleOwner, event);
            }
        });
    }

    /* renamed from: r */
    public static void m133661r(@NonNull final FragmentActivity activity) {
        final ApkDownloadCompleteReceiver apkDownloadCompleteReceiver = new ApkDownloadCompleteReceiver();
        activity.registerReceiver(apkDownloadCompleteReceiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        activity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: em.m
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                C32844p.m133647d(activity, apkDownloadCompleteReceiver, lifecycleOwner, event);
            }
        });
    }

    /* renamed from: s */
    public static void m133662s(@NonNull Activity activity, @NonNull DownloadInfo info) {
        CustomerDialog customerDialog = new CustomerDialog(activity);
        customerDialog.m24883z(C8207R.string.settings_text_download_last_version_complete);
        customerDialog.m24862G(R.string.cancel, new a(activity));
        customerDialog.m24867L(C8207R.string.settings_install, new b(activity, info));
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m133645b(MediatorLiveData mediatorLiveData, LiveData liveData, ResponseData responseData) {
        mediatorLiveData.removeSource(liveData);
        if (responseData.status == 1) {
            f126661g.postValue((VersionInfo) responseData.data);
        }
        mediatorLiveData.setValue(responseData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m133646c(MediatorLiveData mediatorLiveData, LiveData liveData, ResponseData responseData) {
        mediatorLiveData.removeSource(liveData);
        if (responseData.status == 1) {
            f126660f.postValue((VersionInfo) responseData.data);
        }
        mediatorLiveData.setValue(responseData);
    }

    @NonNull
    /* renamed from: l */
    public static String m133655l(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e11) {
            C2934b.m4126j().m4157d("获取版本号失败", e11);
            return "1.0.0";
        }
    }
}
