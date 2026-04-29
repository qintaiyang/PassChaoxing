package p013ah;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ah.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0147c {

    /* renamed from: a */
    public static C0147c f491a = new C0147c();

    /* renamed from: b */
    public static final String f492b = "https://special.chaoxing.com/mobile/mooc/tocourse/";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ah.c$a */
    public class a implements C22803x0.c {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f493a;

        /* renamed from: b */
        public final /* synthetic */ Context f494b;

        /* renamed from: c */
        public final /* synthetic */ DownloadTask f495c;

        /* renamed from: d */
        public final /* synthetic */ Activity f496d;

        public a(final CustomerDialog val$dialog, final Context val$context, final DownloadTask val$task, final Activity val$activity) {
            this.f493a = val$dialog;
            this.f494b = val$context;
            this.f495c = val$task;
            this.f496d = val$activity;
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        /* renamed from: a */
        public void mo756a(File[] files) throws Throwable {
            C0147c.this.m749f(this.f494b, this.f495c.getId());
            C0147c.this.m752j(this.f496d, this.f495c);
            this.f493a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onError() {
            C0147c.this.m754l(this.f495c, this.f496d);
            this.f493a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onStart() {
            this.f493a.show();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onProgress(int progress) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ah.c$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f498a;

        /* renamed from: b */
        public final /* synthetic */ Activity f499b;

        public b(final DownloadTask val$task, final Activity val$activity) {
            this.f498a = val$task;
            this.f499b = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C0147c.this.m755m(this.f498a, this.f499b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m750g(Context context, String newName, String name, String filename) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(C12046d.m46429d(context).createDirectory(filename).getDirectory(), name);
            if (file.exists()) {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(C12046d.m46429d(context).createDirectory(filename).createDirectory("images").getDirectory(), newName)));
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i11 = bufferedInputStream2.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i11);
                            bufferedOutputStream.flush();
                        }
                        file.delete();
                        bufferedInputStream = bufferedInputStream2;
                    } catch (IOException e11) {
                        e = e11;
                        bufferedInputStream = bufferedInputStream2;
                        try {
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                            if (bufferedOutputStream == null) {
                                return;
                            }
                            bufferedOutputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            if (bufferedOutputStream != null) {
                                throw th;
                            }
                            try {
                                bufferedOutputStream.close();
                                throw th;
                            } catch (IOException e14) {
                                e14.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                        }
                        if (bufferedOutputStream != null) {
                        }
                    }
                } catch (IOException e15) {
                    e = e15;
                    bufferedOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = null;
                }
            } else {
                bufferedOutputStream = null;
            }
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            }
            if (bufferedOutputStream == null) {
                return;
            }
        } catch (IOException e17) {
            e = e17;
            bufferedOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedOutputStream = null;
        }
        try {
            bufferedOutputStream.close();
        } catch (IOException e18) {
            e18.printStackTrace();
        }
    }

    /* renamed from: j */
    public void m752j(Activity activity, DownloadTask task) {
        m753k(activity, task, -1);
    }

    /* renamed from: i */
    public static C0147c m746i() {
        return f491a;
    }

    /* renamed from: e */
    public final boolean m748e(String filename, Activity activity) {
        String absolutePath = new File(C12046d.m46429d(activity).createDirectory(filename).getDirectory(), "index.html").getAbsolutePath();
        String absolutePath2 = new File(C12046d.m46429d(activity).getDirectory(), filename).getAbsolutePath();
        String absolutePath3 = new File(C12046d.m46428c(activity).getDirectory(), filename + ".zip").getAbsolutePath();
        if (new File(absolutePath).exists()) {
            return false;
        }
        C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_localfilenotexists)).m23623s();
        File file = new File(absolutePath2);
        File file2 = new File(absolutePath3);
        if (file.exists()) {
            C22784o.m91409i(file);
        }
        if (!file2.exists()) {
            return true;
        }
        C22784o.m91409i(file2);
        return true;
    }

    /* renamed from: f */
    public final void m749f(Context context, String path) throws Throwable {
        File[] fileArrListFiles;
        File file = new File(C12046d.m46429d(context).getDirectory(), path);
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name.contains("images\\")) {
                m750g(context, name.substring(7), name, path);
                return;
            }
        }
    }

    /* renamed from: h */
    public void m751h(Activity activity, DownloadTask task, C12049g manager) {
        if (task == null) {
            return;
        }
        if (task.getDownloadState() != DownloadState.FINISHED) {
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_chapterDownload_isdownload)).m23623s();
            return;
        }
        File file = new File(C12046d.m46429d(activity).getDirectory(), task.getId());
        File file2 = new File(C12046d.m46428c(activity).getDirectory(), task.getFileName());
        if (file.exists()) {
            m752j(activity, task);
        } else if (file2.exists()) {
            m755m(task, activity);
        } else {
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_chapterDownload_localnofile)).m23623s();
            manager.m46435d(task);
        }
    }

    /* renamed from: k */
    public void m753k(Activity activity, DownloadTask task, int requestCode) {
        if (task == null || m748e(task.getId(), activity)) {
            return;
        }
        String str = "file://" + new File(C12046d.m46429d(activity).createDirectory(task.getId()).getDirectory(), "index.html").getAbsolutePath();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(task.getTitle());
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setIsOffline(1);
        webViewerParams.setExtraUrl("https://special.chaoxing.com/mobile/mooc/tocourse/" + task.getId());
        Intent intent = new Intent(activity, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra("isLocal", true);
        C23218i.f85665p = false;
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: l */
    public final void m754l(final DownloadTask task, final Activity activity) {
        CustomerDialog customerDialog = new CustomerDialog(activity);
        customerDialog.m24858C("专题解压失败，请重新点击进行解压！");
        customerDialog.m24869N(activity.getString(C8207R.string.comment_ok), new b(task, activity)).m24864I(activity.getString(C8207R.string.comment_cancle), null).show();
    }

    /* renamed from: m */
    public final void m755m(final DownloadTask task, final Activity activity) {
        if (task == null || activity == null || activity.isFinishing()) {
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        C22803x0 c22803x0 = new C22803x0();
        CustomerDialog customerDialog = new CustomerDialog(activity);
        String str = task.getFilePath() + File.separator + task.getId() + ".zip";
        customerDialog.setTitle("提示");
        customerDialog.m24858C("专题包正在解压，请耐心等待");
        customerDialog.setCancelable(false);
        c22803x0.m91568e(new a(customerDialog, applicationContext, task, activity));
        File file = new File(str);
        if (file.exists()) {
            c22803x0.m91569i(file, C12046d.m46429d(activity).getDirectory().getAbsolutePath(), "q1w2e3r4", true);
        }
    }

    /* renamed from: d */
    public boolean m747d(DownloadTask task, C12049g manager) {
        if (manager.m46450u(task.getId()) == null) {
            return true;
        }
        return false;
    }
}
