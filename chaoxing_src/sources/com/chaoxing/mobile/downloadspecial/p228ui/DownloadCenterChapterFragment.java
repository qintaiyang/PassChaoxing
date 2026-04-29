package com.chaoxing.mobile.downloadspecial.p228ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e;
import com.chaoxing.mobile.downloadcenter.p227ui.DownloadCenterFragment;
import com.chaoxing.mobile.downloadspecial.C12079c;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.group.dao.C14163y;
import com.chaoxing.mobile.util.C22781m0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p013ah.InterfaceC0146b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DownloadCenterChapterFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: w */
    public static final int f41658w = 1;

    /* renamed from: x */
    public static final int f41659x = 0;

    /* renamed from: y */
    public static final String f41660y = "course_detail.html";

    /* renamed from: e */
    public Activity f41661e;

    /* renamed from: f */
    public View f41662f;

    /* renamed from: g */
    public TextView f41663g;

    /* renamed from: h */
    public Button f41664h;

    /* renamed from: i */
    public ListView f41665i;

    /* renamed from: j */
    public C12079c f41666j;

    /* renamed from: k */
    public TextView f41667k;

    /* renamed from: l */
    public C12049g f41668l;

    /* renamed from: n */
    public View f41670n;

    /* renamed from: o */
    public int f41671o;

    /* renamed from: p */
    public String f41672p;

    /* renamed from: r */
    public LinearLayout f41674r;

    /* renamed from: s */
    public ImageView f41675s;

    /* renamed from: t */
    public TextView f41676t;

    /* renamed from: u */
    public ListFooter f41677u;

    /* renamed from: v */
    public int f41678v;

    /* renamed from: m */
    public List<DownloadTask> f41669m = new ArrayList();

    /* renamed from: q */
    public boolean f41673q = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$b */
    public class C12086b implements InterfaceC0146b {
        public C12086b() {
        }

        @Override // p013ah.InterfaceC0146b
        /* renamed from: b */
        public void mo740b(View view, DownloadTask task) throws InterruptedException {
            DownloadCenterChapterFragment.this.m46652B9(task);
        }

        @Override // p013ah.InterfaceC0146b
        /* renamed from: c */
        public void mo741c(View view, DownloadTask task) {
            DownloadCenterChapterFragment.this.m46664Q9(task);
        }

        @Override // p013ah.InterfaceC0146b
        /* renamed from: a */
        public void mo739a(View view, DownloadTask task) {
            DownloadCenterChapterFragment.this.m46655F9(view, task.getDownloadState(), task);
        }

        @Override // p013ah.InterfaceC0146b
        /* renamed from: d */
        public void mo742d(View v11, DownloadTask task) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$c */
    public class C12087c implements C12079c.h {
        public C12087c() {
        }

        @Override // com.chaoxing.mobile.downloadspecial.C12079c.h
        /* renamed from: a */
        public void mo46611a(DownloadTask task) {
            DownloadCenterChapterFragment.this.m46681A9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$d */
    public class C12088d implements AbsListView.OnScrollListener {
        public C12088d() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (DownloadCenterChapterFragment.this.f41677u.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    DownloadCenterChapterFragment.this.f41677u.setLoadEnable(false);
                } else {
                    DownloadCenterChapterFragment.this.f41677u.setLoadEnable(true);
                    DownloadCenterChapterFragment.this.f41677u.m107019e();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$e */
    public class DialogInterfaceOnClickListenerC12089e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41683a;

        public DialogInterfaceOnClickListenerC12089e(final DownloadTask val$task) {
            this.f41683a = val$task;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            DownloadCenterChapterFragment.this.f41668l.m46436e(this.f41683a);
            DownloadCenterChapterFragment.this.f41668l.m46435d(this.f41683a);
            DownloadCenterChapterFragment.this.f41669m.remove(this.f41683a);
            File file = new File(C12046d.m46427b(DownloadCenterChapterFragment.this.getContext()).getDirectory().getAbsolutePath() + this.f41683a.getId());
            if (file.exists()) {
                C22784o.m91409i(file);
            }
            DownloadCenterFragment.m46476Y9(DownloadCenterChapterFragment.this.f41661e);
            DownloadCenterChapterFragment.this.m46683M9();
            DownloadCenterChapterFragment.this.f41666j.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$f */
    public class DialogInterfaceOnClickListenerC12090f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12090f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$g */
    public class DialogInterfaceOnClickListenerC12091g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41686a;

        public DialogInterfaceOnClickListenerC12091g(final DownloadTask val$task) {
            this.f41686a = val$task;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            try {
                DownloadCenterChapterFragment.this.f41668l.m46433b(this.f41686a);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f41686a.setAllowDownOnNoWifi(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$h */
    public class C12092h implements C22803x0.c {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f41688a;

        /* renamed from: b */
        public final /* synthetic */ DownloadTask f41689b;

        public C12092h(final CustomerDialog val$dialog, final DownloadTask val$task) {
            this.f41688a = val$dialog;
            this.f41689b = val$task;
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        /* renamed from: a */
        public void mo756a(File[] files) throws Throwable {
            DownloadCenterChapterFragment.this.m46653C9(this.f41689b.getId());
            DownloadCenterChapterFragment.this.m46663O9(this.f41689b);
            this.f41688a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onError() {
            DownloadCenterChapterFragment.this.m46665R9(this.f41689b);
            this.f41688a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onStart() {
            this.f41688a.show();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onProgress(int progress) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$i */
    public class DialogInterfaceOnClickListenerC12093i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41691a;

        public DialogInterfaceOnClickListenerC12093i(final DownloadTask val$task) {
            this.f41691a = val$task;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DownloadCenterChapterFragment.this.m46666S9(this.f41691a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$j */
    public class C12094j implements InterfaceC12047e {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41693a;

        public C12094j(final DownloadTask val$task) {
            this.f41693a = val$task;
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: a */
        public void mo733a(String id2) {
            if (this.f41693a.getId().equals(id2)) {
                this.f41693a.setDownloadState(DownloadState.INITIALIZE);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: b */
        public void mo734b(String id2) {
            if (this.f41693a.getId().equals(id2)) {
                this.f41693a.setDownloadState(DownloadState.PAUSE);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: d */
        public void mo736d(long finishedSize, long totalSize, int speed, String id2) {
            if (this.f41693a.getId().equals(id2)) {
                this.f41693a.setDownloadState(DownloadState.DOWNLOADING);
                this.f41693a.setFinishedSize(finishedSize);
                this.f41693a.setTotalSize(totalSize);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: e */
        public void mo737e(String filepath, String id2) {
            if (this.f41693a.getId().equals(id2)) {
                this.f41693a.setDownloadState(DownloadState.FINISHED);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: f */
        public void mo738f(String id2) {
            if (this.f41693a.getId().equals(id2)) {
                this.f41693a.setDownloadState(DownloadState.FAILED);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: c */
        public void mo735c(String id2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[SYNTHETIC] */
    /* renamed from: E9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m46654E9(String newName, String name, String filename) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(C12046d.m46429d(getContext()).createDirectory(filename).getDirectory(), name);
            if (file.exists()) {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(C12046d.m46429d(getContext()).createDirectory(filename).createDirectory("images").getDirectory(), newName)));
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

    /* renamed from: A9 */
    public final synchronized void m46681A9() {
        try {
            m46683M9();
            for (DownloadTask downloadTask : this.f41669m) {
                if (downloadTask.getDownloadState() != DownloadState.DOWNLOADING && downloadTask.getDownloadState() != DownloadState.INITIALIZE) {
                }
                this.f41673q = false;
                m46682D9();
                return;
            }
            this.f41673q = true;
            m46682D9();
            DownloadCenterFragment.m46476Y9(this.f41661e);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.DownloadCenterChapterFragment$a */
    public static /* synthetic */ class C12085a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41679a;

        static {
            int[] iArr = new int[DownloadState.values().length];
            f41679a = iArr;
            try {
                iArr[DownloadState.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41679a[DownloadState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41679a[DownloadState.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41679a[DownloadState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41679a[DownloadState.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m46653C9(String path) throws Throwable {
        File[] fileArrListFiles;
        File file = new File(C12046d.m46429d(getContext()).getDirectory(), path);
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name.contains("images\\")) {
                m46654E9(name.substring(7), name, path);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m46655F9(View view, DownloadState downloadState, DownloadTask task) {
        int i11 = C12085a.f41679a[downloadState.ordinal()];
        if (i11 == 1 || i11 == 2) {
            m46685x9(task);
        } else if (i11 == 3) {
            this.f41668l.m46448s(task);
        } else if (i11 == 5) {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                textView.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                textView.setText(this.f41661e.getString(C8207R.string.downloadres_chapterDownload_continue));
                textView.setTextColor(Color.parseColor("#FF999999"));
            }
            this.f41668l.m46448s(task);
        }
        this.f41666j.notifyDataSetChanged();
    }

    /* renamed from: G9 */
    private List<DownloadTask> m46656G9(List<DownloadTask> temps) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < temps.size(); i11++) {
            DownloadTask downloadTask = temps.get(i11);
            if (downloadTask.getTotalSize() > 0 && downloadTask.getFinishedSize() == downloadTask.getTotalSize()) {
                downloadTask.setDownloadState(DownloadState.FINISHED);
                this.f41668l.m46455z(downloadTask);
            }
            arrayList.add(downloadTask);
        }
        return arrayList;
    }

    /* renamed from: H9 */
    private void m46657H9() {
        this.f41669m.clear();
        for (DownloadTask downloadTask : m46656G9(this.f41668l.m46445p(this.f41672p))) {
            m46684P9(downloadTask);
            this.f41669m.add(downloadTask);
        }
        this.f41666j.notifyDataSetChanged();
    }

    /* renamed from: J9 */
    private void m46659J9() {
        Bundle extras;
        Intent intent = this.f41661e.getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.f41671o = extras.getInt("cateId", -1);
            this.f41672p = extras.getString(C14163y.f48657h, null);
            this.f41678v = extras.getInt("from");
        }
        this.f41663g.setText(this.f41661e.getResources().getString(C8207R.string.downloadcenter_title));
        this.f41667k.setText(m46658I9());
        C12079c c12079c = new C12079c(this.f41661e, this.f41669m);
        this.f41666j = c12079c;
        c12079c.m46609m(this.f41678v != 1);
        this.f41665i.setAdapter((ListAdapter) this.f41666j);
        this.f41665i.setEmptyView(this.f41670n);
        m46657H9();
        m46681A9();
        m46683M9();
    }

    /* renamed from: K9 */
    private void m46660K9() {
        ListFooter listFooter = new ListFooter(this.f41661e);
        this.f41677u = listFooter;
        listFooter.setLoadEnable(false);
        this.f41665i.addFooterView(this.f41677u);
    }

    /* renamed from: L9 */
    private void m46661L9() {
        this.f41664h.setOnClickListener(this);
        this.f41666j.m46608l(new C12086b());
        this.f41674r.setOnClickListener(this);
        this.f41666j.m46610n(new C12087c());
        this.f41665i.setOnScrollListener(new C12088d());
    }

    /* renamed from: N9 */
    public static DownloadCenterChapterFragment m46662N9(Bundle args) {
        DownloadCenterChapterFragment downloadCenterChapterFragment = new DownloadCenterChapterFragment();
        downloadCenterChapterFragment.setArguments(args);
        return downloadCenterChapterFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m46663O9(DownloadTask task) {
        if (task == null) {
            return;
        }
        String str = "file://" + new File(C12046d.m46427b(getContext()).createDirectory(task.getId()).getDirectory(), f41660y).getAbsolutePath();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(task.getTitle());
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f41661e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra("isLocal", true);
        C23218i.f85665p = true;
        this.f41661e.startActivityForResult(intent, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m46664Q9(final DownloadTask task) {
        CustomerDialog customerDialog = new CustomerDialog(this.f41661e);
        customerDialog.m24858C(this.f41661e.getString(C8207R.string.common_delete_message));
        customerDialog.m24869N(this.f41661e.getString(C8207R.string.downloadres_chapterDownload_delete), new DialogInterfaceOnClickListenerC12089e(task)).m24864I(this.f41661e.getString(C8207R.string.downloadres_no), null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m46665R9(final DownloadTask task) {
        CustomerDialog customerDialog = new CustomerDialog(this.f41661e);
        customerDialog.m24858C("专题解压失败，请重新点击进行解压！");
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC12093i(task)).m24864I(getString(C8207R.string.comment_cancle), null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m46666S9(final DownloadTask task) {
        if (task == null) {
            return;
        }
        C22803x0 c22803x0 = new C22803x0();
        CustomerDialog customerDialog = new CustomerDialog(this.f41661e);
        customerDialog.setTitle("提示");
        customerDialog.m24858C("专题包正在解压，请耐心等待");
        customerDialog.setCancelable(false);
        c22803x0.m91568e(new C12092h(customerDialog, task));
        File file = new File(C12046d.m46426a(getContext()).getDirectory(), task.getId() + ".zip");
        if (file.exists()) {
            c22803x0.m91569i(file, C12046d.m46427b(getContext()).getDirectory().getAbsolutePath(), "q1w2e3r4", true);
        }
    }

    private void initView(View rootView) {
        this.f41663g = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f41664h = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f41667k = (TextView) rootView.findViewById(C8207R.id.tvSize);
        this.f41665i = (ListView) rootView.findViewById(C8207R.id.listview);
        this.f41670n = rootView.findViewById(C8207R.id.showEmpty);
        this.f41674r = (LinearLayout) rootView.findViewById(C8207R.id.llTop);
        this.f41675s = (ImageView) rootView.findViewById(C8207R.id.ivAllchang);
        this.f41676t = (TextView) rootView.findViewById(C8207R.id.tvAllchang);
        m46660K9();
    }

    /* renamed from: D9 */
    public final void m46682D9() {
        if (this.f41673q) {
            m46686y9();
        } else {
            m46687z9();
        }
    }

    /* renamed from: M9 */
    public final void m46683M9() {
        Iterator<DownloadTask> it = this.f41669m.iterator();
        while (it.hasNext()) {
            if (it.next().getDownloadState() != DownloadState.FINISHED) {
                this.f41674r.setVisibility(0);
                return;
            }
        }
        this.f41674r.setVisibility(8);
    }

    /* renamed from: P9 */
    public final void m46684P9(final DownloadTask task) {
        this.f41668l.m46452w(task);
        this.f41668l.m46451v(task, new C12094j(task));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        if (requestCode != 0 || data == null || (stringExtra = data.getStringExtra("taskId")) == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f41669m.size(); i11++) {
            DownloadTask downloadTask = this.f41669m.get(i11);
            if (downloadTask.getId().equals(stringExtra)) {
                this.f41669m.remove(downloadTask);
                this.f41666j.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: x9 */
    public void m46685x9(final DownloadTask task) {
        if (C33960f.m137142r(this.f41661e) || this.f41678v == 1) {
            try {
                this.f41668l.m46433b(task);
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (!C33960f.m137142r(this.f41661e) && C33960f.m137136l(this.f41661e) && task.isAllowDownOnNoWifi()) {
            try {
                this.f41668l.m46433b(task);
                return;
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        if (!C33960f.m137142r(this.f41661e) && !task.isAllowDownOnNoWifi() && C33960f.m137136l(this.f41661e)) {
            new DialogC12073b(this.f41661e).m46575o(C8207R.string.comment_no_wifi_message_without_size).m46566A(this.f41661e.getString(C8207R.string.comment_continue), new DialogInterfaceOnClickListenerC12091g(task)).m46582v(this.f41661e.getString(C8207R.string.downloadres_notAllow), new DialogInterfaceOnClickListenerC12090f()).show();
        } else {
            if (C33960f.m137142r(this.f41661e) || C33960f.m137136l(this.f41661e)) {
                return;
            }
            Activity activity = this.f41661e;
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_chapterDownload_networkError)).m23623s();
        }
    }

    /* renamed from: y9 */
    public void m46686y9() {
        this.f41675s.setBackgroundResource(C8207R.drawable.img_all_download);
        this.f41676t.setText(C8207R.string.downloadres_chapterDownload_alldownload);
    }

    /* renamed from: z9 */
    public void m46687z9() {
        this.f41675s.setBackgroundResource(C8207R.drawable.img_all_pause);
        this.f41676t.setText(C8207R.string.downloadres_chapterDownload_allpause);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m46652B9(DownloadTask task) throws InterruptedException {
        DownloadState downloadState = task.getDownloadState();
        DownloadState downloadState2 = DownloadState.FINISHED;
        if (downloadState == downloadState2) {
            File file = new File(C12046d.m46427b(getContext()).getDirectory(), task.getId());
            File file2 = new File(C12046d.m46426a(getContext()).getDirectory(), task.getFileName());
            if (file.exists()) {
                m46663O9(task);
                return;
            }
            if (file2.exists()) {
                m46666S9(task);
                return;
            }
            Activity activity = this.f41661e;
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_chapterDownload_localnofile)).m23623s();
            this.f41668l.m46435d(task);
            Iterator<DownloadTask> it = this.f41669m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DownloadTask next = it.next();
                if (task.getId().equals(next.getId())) {
                    this.f41669m.remove(next);
                    break;
                }
            }
            this.f41666j.notifyDataSetChanged();
            return;
        }
        if (task.getDownloadState() != downloadState2) {
            Activity activity2 = this.f41661e;
            C6518a.m23606k(activity2, activity2.getString(C8207R.string.downloadres_chapterDownload_isdownload)).m23623s();
        }
    }

    /* renamed from: I9 */
    private String m46658I9() {
        String strM91388a;
        long jM91389b = C22781m0.m91389b(getContext());
        long jM91390c = C22781m0.m91390c(getContext());
        String strM91388a2 = "未知";
        if (jM91389b == -1) {
            strM91388a = "未知";
        } else {
            strM91388a = C22781m0.m91388a(jM91389b);
        }
        if (jM91390c != -1) {
            strM91388a2 = C22781m0.m91388a(jM91390c);
        }
        return "总空间" + Constants.COLON_SEPARATOR + strM91388a2 + "/剩余空间" + Constants.COLON_SEPARATOR + strM91388a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f41661e = activity;
        this.f41668l = C12049g.m46431n(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            this.f41661e.finish();
        } else if (id2 == C8207R.id.llTop) {
            if (this.f41673q) {
                for (DownloadTask downloadTask : this.f41669m) {
                    if (downloadTask.getDownloadState() != DownloadState.FINISHED && (downloadTask.getTotalSize() <= 0 || downloadTask.getFinishedSize() != downloadTask.getTotalSize())) {
                        try {
                            this.f41668l.m46433b(downloadTask);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                m46657H9();
            } else {
                for (DownloadTask downloadTask2 : this.f41669m) {
                    if (downloadTask2.getDownloadState() == DownloadState.DOWNLOADING || downloadTask2.getDownloadState() == DownloadState.INITIALIZE) {
                        this.f41668l.m46448s(downloadTask2);
                        downloadTask2.setDownloadState(DownloadState.PAUSE);
                        this.f41668l.m46455z(downloadTask2);
                    }
                }
                this.f41666j.notifyDataSetChanged();
            }
            m46681A9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_downloadcenter_chapteritem, container, false);
        this.f41662f = viewInflate;
        ViewGroup viewGroup = (ViewGroup) viewInflate.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f41662f);
        }
        initView(this.f41662f);
        m46659J9();
        m46661L9();
        View view = this.f41662f;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
