package com.chaoxing.mobile.downloadcenter.p227ui;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import bh.C2974a;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.bookmark.Bookmark;
import com.chaoxing.mobile.common.LabelHeader;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.downloadspecial.p228ui.DownloadCenterChapterActivity;
import com.chaoxing.mobile.group.dao.C14163y;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import com.chaoxing.mobile.util.C22781m0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.widget.ListFooter;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p013ah.C0145a;
import p013ah.InterfaceC0146b;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DownloadCenterFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: s */
    public static final int f41482s = 1;

    /* renamed from: t */
    public static final int f41483t = 1;

    /* renamed from: u */
    public static final String f41484u = "action_broadcast_receiver_refresh_data";

    /* renamed from: v */
    public static final String f41485v = "https://special.chaoxing.com/mobile/mooc/tocourse/";

    /* renamed from: w */
    public static final int f41486w = 2;

    /* renamed from: e */
    public Activity f41487e;

    /* renamed from: f */
    public View f41488f;

    /* renamed from: g */
    public TextView f41489g;

    /* renamed from: h */
    public Button f41490h;

    /* renamed from: i */
    public ListView f41491i;

    /* renamed from: j */
    public C0145a f41492j;

    /* renamed from: k */
    public TextView f41493k;

    /* renamed from: l */
    public C12049g f41494l;

    /* renamed from: m */
    public ArrayList<DownloadTask> f41495m = new ArrayList<>();

    /* renamed from: n */
    public View f41496n;

    /* renamed from: o */
    public C41381a f41497o;

    /* renamed from: p */
    public ListFooter f41498p;

    /* renamed from: q */
    public int f41499q;

    /* renamed from: r */
    public RefreshFolderReceiver f41500r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class RefreshFolderReceiver extends BroadcastReceiver {
        public RefreshFolderReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (DownloadCenterFragment.this.isAdded()) {
                DownloadCenterFragment.this.m46509Q9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$a */
    public class DialogInterfaceOnClickListenerC12054a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41502a;

        public DialogInterfaceOnClickListenerC12054a(final DownloadTask val$task) {
            this.f41502a = val$task;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DownloadCenterFragment.this.m46518ea(this.f41502a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$c */
    public class ViewOnClickListenerC12056c implements View.OnClickListener {
        public ViewOnClickListenerC12056c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(DownloadCenterFragment.this.f41487e, (Class<?>) BookShelf.class);
            intent.putExtra("title", DownloadCenterFragment.this.getString(C8207R.string.downloadcenter_bookmark));
            DownloadCenterFragment.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$d */
    public class C12057d implements InterfaceC0146b {
        public C12057d() {
        }

        @Override // p013ah.InterfaceC0146b
        /* renamed from: b */
        public void mo740b(View view, DownloadTask task) throws InterruptedException {
            DownloadCenterFragment.this.m46496D9(task);
        }

        @Override // p013ah.InterfaceC0146b
        /* renamed from: c */
        public void mo741c(View view, DownloadTask task) {
            DownloadCenterFragment.this.m46516ba(task);
        }

        @Override // p013ah.InterfaceC0146b
        /* renamed from: d */
        public void mo742d(View v11, DownloadTask task) {
            DownloadCenterFragment.this.m46511S9();
        }

        @Override // p013ah.InterfaceC0146b
        /* renamed from: a */
        public void mo739a(View view, DownloadTask task) {
            DownloadCenterFragment.this.m46503K9(view, task.getDownloadState(), task);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$e */
    public class C12058e implements AbsListView.OnScrollListener {
        public C12058e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (DownloadCenterFragment.this.f41498p.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    DownloadCenterFragment.this.f41498p.setLoadEnable(false);
                } else {
                    DownloadCenterFragment.this.f41498p.setLoadEnable(true);
                    DownloadCenterFragment.this.f41498p.m107019e();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$f */
    public class DialogInterfaceOnClickListenerC12059f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41508a;

        public DialogInterfaceOnClickListenerC12059f(final DownloadTask val$task) {
            this.f41508a = val$task;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            if (this.f41508a.getCateId() == 0) {
                DownloadCenterFragment.this.m46505M9(this.f41508a);
            } else if (this.f41508a.getCateId() == 1) {
                DownloadCenterFragment.this.m46502J9(this.f41508a);
            }
            if (DownloadCenterFragment.this.f41495m.isEmpty()) {
                DownloadCenterFragment.this.f41496n.setVisibility(0);
            } else {
                DownloadCenterFragment.this.f41496n.setVisibility(8);
            }
            DownloadCenterFragment.this.f41492j.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$g */
    public class RunnableC12060g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ DownloadTask val$task;

        public RunnableC12060g(final DownloadTask val$task) {
            this.val$task = val$task;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Bookmark> listM167633f0 = DownloadCenterFragment.this.f41497o.m167633f0();
            if (listM167633f0 != null) {
                for (Bookmark bookmark : listM167633f0) {
                    if (bookmark.getId().contains(this.val$task.getId())) {
                        DownloadCenterFragment.this.f41497o.m167635h(bookmark.getId());
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$h */
    public class DialogInterfaceOnClickListenerC12061h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12061h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$i */
    public class DialogInterfaceOnClickListenerC12062i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41511a;

        public DialogInterfaceOnClickListenerC12062i(final DownloadTask val$task) {
            this.f41511a = val$task;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DownloadCenterFragment.this.m46499G9(this.f41511a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$j */
    public class RunnableC12063j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12063j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            DownloadCenterFragment.this.f41491i.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$k */
    public class C12064k implements C22803x0.c {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f41513a;

        /* renamed from: b */
        public final /* synthetic */ DownloadTask f41514b;

        public C12064k(final CustomerDialog val$dialog, final DownloadTask val$task) {
            this.f41513a = val$dialog;
            this.f41514b = val$task;
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        /* renamed from: a */
        public void mo756a(File[] files) throws Throwable {
            if (DownloadCenterFragment.this.isAdded()) {
                DownloadCenterFragment.this.m46498F9(this.f41514b.getId());
                DownloadCenterFragment.this.m46513X9(this.f41514b);
                this.f41513a.dismiss();
            }
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onError() {
            DownloadCenterFragment.this.m46517ca(this.f41514b);
            this.f41513a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onStart() {
            this.f41513a.show();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onProgress(int progress) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[SYNTHETIC] */
    /* renamed from: H9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m46500H9(String newName, String name, String filename) throws Throwable {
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

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws InterruptedException {
        ArrayList parcelableArrayListExtra;
        String stringExtra;
        if (requestCode == 1) {
            if (data == null || (stringExtra = data.getStringExtra("taskId")) == null) {
                return;
            }
            for (int i11 = 0; i11 < this.f41495m.size(); i11++) {
                DownloadTask downloadTask = this.f41495m.get(i11);
                if (downloadTask.getId().equals(stringExtra)) {
                    this.f41495m.remove(downloadTask);
                    this.f41492j.notifyDataSetChanged();
                    return;
                }
            }
            return;
        }
        if (requestCode != 2 || resultCode != -1 || data == null || (parcelableArrayListExtra = data.getParcelableArrayListExtra("select")) == null || parcelableArrayListExtra.isEmpty()) {
            return;
        }
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            DownloadTask downloadTask2 = (DownloadTask) it.next();
            if (downloadTask2.getCateId() == 0) {
                m46505M9(downloadTask2);
            } else if (downloadTask2.getCateId() == 1) {
                m46502J9(downloadTask2);
            }
            if (this.f41495m.isEmpty()) {
                this.f41496n.setVisibility(0);
            } else {
                this.f41496n.setVisibility(8);
            }
            this.f41492j.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.DownloadCenterFragment$b */
    public static /* synthetic */ class C12055b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41504a;

        static {
            int[] iArr = new int[DownloadState.values().length];
            f41504a = iArr;
            try {
                iArr[DownloadState.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41504a[DownloadState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41504a[DownloadState.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41504a[DownloadState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41504a[DownloadState.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: U9 */
    private void m46474U9() {
        ListFooter listFooter = new ListFooter(this.f41487e);
        this.f41498p = listFooter;
        listFooter.setLoadEnable(false);
        this.f41491i.addFooterView(this.f41498p);
    }

    /* renamed from: W9 */
    public static DownloadCenterFragment m46475W9(Bundle data) {
        DownloadCenterFragment downloadCenterFragment = new DownloadCenterFragment();
        if (data != null) {
            downloadCenterFragment.setArguments(data);
        }
        return downloadCenterFragment;
    }

    /* renamed from: Y9 */
    public static void m46476Y9(Activity activity) {
        if (activity == null) {
            return;
        }
        LocalBroadcastManager.getInstance(activity).sendBroadcast(new Intent(f41484u));
    }

    /* renamed from: da */
    private void m46477da() {
        int firstVisiblePosition = this.f41491i.getFirstVisiblePosition();
        int lastVisiblePosition = this.f41491i.getLastVisiblePosition();
        if (firstVisiblePosition == 0) {
            return;
        }
        if (lastVisiblePosition > 10) {
            this.f41491i.setSelection(10);
        }
        this.f41491i.postDelayed(new RunnableC12063j(), 20L);
    }

    private void initView(View rootView) {
        rootView.findViewById(C8207R.id.titleBar).setOnClickListener(this);
        this.f41489g = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f41490h = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f41493k = (TextView) rootView.findViewById(C8207R.id.tvSize);
        this.f41491i = (ListView) rootView.findViewById(C8207R.id.listview);
        this.f41496n = rootView.findViewById(C8207R.id.showEmpty);
        LabelHeader labelHeader = new LabelHeader(getActivity());
        labelHeader.setIcon(C8207R.drawable.ic_book_shelf);
        labelHeader.setLabel(getString(C8207R.string.downloadcenter_bookmark));
        labelHeader.m41459f();
        labelHeader.setLabelTextColor(-13421773);
        labelHeader.setOnClickListener(new ViewOnClickListenerC12056c());
        this.f41491i.addHeaderView(labelHeader);
        m46474U9();
    }

    /* renamed from: C9 */
    public void m46495C9(final DownloadTask task) {
        if (C33960f.m137142r(this.f41487e)) {
            try {
                this.f41494l.m46433b(task);
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (!C33960f.m137142r(this.f41487e) && C33960f.m137136l(this.f41487e) && task.isAllowDownOnNoWifi()) {
            try {
                this.f41494l.m46433b(task);
                return;
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        if (!C33960f.m137142r(this.f41487e) && !task.isAllowDownOnNoWifi() && C33960f.m137136l(this.f41487e)) {
            m46515aa(task);
        } else {
            if (C33960f.m137142r(this.f41487e) || C33960f.m137136l(this.f41487e)) {
                return;
            }
            Activity activity = this.f41487e;
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_chapterDownload_networkError)).m23623s();
        }
    }

    /* renamed from: E9 */
    public final boolean m46497E9(String filename) {
        String absolutePath = new File(C12046d.m46429d(getContext()).createDirectory(filename).getDirectory(), "index.html").getAbsolutePath();
        String absolutePath2 = new File(C12046d.m46429d(getContext()).getDirectory(), filename).getAbsolutePath();
        String absolutePath3 = new File(C12046d.m46428c(getContext()).getDirectory(), filename + ".zip").getAbsolutePath();
        if (new File(absolutePath).exists()) {
            return false;
        }
        Activity activity = this.f41487e;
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

    /* renamed from: F9 */
    public final void m46498F9(String path) throws Throwable {
        File[] fileArrListFiles;
        File file = new File(C12046d.m46429d(getContext()).getDirectory(), path);
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name.contains("images\\")) {
                m46500H9(name.substring(7), name, path);
                return;
            }
        }
    }

    /* renamed from: G9 */
    public final void m46499G9(DownloadTask task) {
        try {
            this.f41494l.m46433b(task);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        task.setAllowDownOnNoWifi(true);
    }

    /* renamed from: I9 */
    public final void m46501I9(DownloadTask task) {
        Intent intent = new Intent(this.f41487e, (Class<?>) DownloadCenterChapterActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(C14163y.f48657h, task.getEnclosure());
        bundle.putInt("cateId", 1);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: J9 */
    public final void m46502J9(DownloadTask task) throws InterruptedException {
        for (DownloadTask downloadTask : this.f41494l.m46445p(task.getEnclosure())) {
            if (downloadTask != null) {
                this.f41494l.m46448s(downloadTask);
                this.f41494l.m46435d(downloadTask);
                this.f41494l.m46436e(downloadTask);
                File file = new File(C12046d.m46427b(getContext()).getDirectory().getAbsolutePath() + downloadTask.getId());
                if (file.exists()) {
                    C22784o.m91409i(file);
                }
                this.f41497o.m167635h(downloadTask.getEnclosure() + downloadTask.getId());
                this.f41495m.remove(task);
            }
        }
    }

    /* renamed from: K9 */
    public final void m46503K9(View view, DownloadState downloadState, DownloadTask task) {
        int i11 = C12055b.f41504a[downloadState.ordinal()];
        if (i11 == 1 || i11 == 2) {
            m46495C9(task);
        } else if (i11 == 3) {
            this.f41494l.m46448s(task);
        } else if (i11 == 5) {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                textView.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                textView.setText(this.f41487e.getString(C8207R.string.downloadres_chapterDownload_continue));
                textView.setTextColor(Color.parseColor("#FF999999"));
            }
            this.f41494l.m46448s(task);
        }
        this.f41492j.notifyDataSetChanged();
    }

    /* renamed from: L9 */
    public final void m46504L9(DownloadTask task) throws InterruptedException {
        if (task == null) {
            return;
        }
        if (task.getDownloadState() != DownloadState.FINISHED) {
            Activity activity = this.f41487e;
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_chapterDownload_isdownload)).m23623s();
            return;
        }
        File file = new File(C12046d.m46429d(getContext()).getDirectory(), task.getId());
        File file2 = new File(C12046d.m46428c(getContext()).getDirectory(), task.getFileName());
        if (file.exists()) {
            m46513X9(task);
            return;
        }
        if (file2.exists()) {
            m46518ea(task);
            return;
        }
        Activity activity2 = this.f41487e;
        C6518a.m23606k(activity2, activity2.getString(C8207R.string.downloadres_chapterDownload_localnofile)).m23623s();
        this.f41494l.m46435d(task);
        Iterator<DownloadTask> it = this.f41495m.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DownloadTask next = it.next();
            if (task.getId().equals(next.getId())) {
                this.f41495m.remove(next);
                break;
            }
        }
        this.f41492j.notifyDataSetChanged();
    }

    /* renamed from: M9 */
    public final void m46505M9(DownloadTask task) throws InterruptedException {
        this.f41494l.m46448s(task);
        this.f41494l.m46436e(task);
        this.f41494l.m46435d(task);
        this.f41495m.remove(task);
        File file = new File(C12046d.m46429d(getContext()).getDirectory(), task.getId());
        if (file.exists()) {
            C22784o.m91409i(file);
        }
        m46507O9(task);
        MyAndFriendsSubDataFragment.m84657yc(this.f41487e);
    }

    /* renamed from: N9 */
    public final List<DownloadTask> m46506N9(List<DownloadTask> tasks) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < tasks.size()) {
            DownloadTask downloadTask = tasks.get(i11);
            if (downloadTask.getCateId() == 1) {
                Iterator it = arrayList.iterator();
                boolean z11 = false;
                while (it.hasNext()) {
                    if (((DownloadTask) it.next()).getEnclosure().equals(downloadTask.getEnclosure())) {
                        z11 = true;
                    }
                }
                if (z11) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            DownloadTask downloadTask2 = (DownloadTask) it2.next();
                            if (downloadTask.getEnclosure().equals(downloadTask2.getEnclosure())) {
                                downloadTask2.setSum(downloadTask2.getSum() + 1);
                                if (downloadTask.getDownloadState() == DownloadState.FINISHED) {
                                    downloadTask2.setCount(downloadTask2.getCount() + 1);
                                }
                                downloadTask2.setTotalSize(downloadTask2.getTotalSize() + downloadTask.getFinishedSize());
                                tasks.remove(downloadTask);
                                i11--;
                            }
                        }
                    }
                } else {
                    downloadTask.setSum(1);
                    if (downloadTask.getDownloadState() == DownloadState.FINISHED) {
                        downloadTask.setCount(1);
                    }
                    arrayList.add(downloadTask);
                }
            }
            i11++;
        }
        return tasks;
    }

    /* renamed from: O9 */
    public final void m46507O9(final DownloadTask task) {
        new Thread(new RunnableC12060g(task)).start();
    }

    /* renamed from: P9 */
    public final List<DownloadTask> m46508P9(List<DownloadTask> temps) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < temps.size(); i11++) {
            DownloadTask downloadTask = temps.get(i11);
            if (downloadTask.getTotalSize() > 0 && downloadTask.getFinishedSize() == downloadTask.getTotalSize()) {
                downloadTask.setDownloadState(DownloadState.FINISHED);
                this.f41494l.m46455z(downloadTask);
            }
            arrayList.add(downloadTask);
        }
        return arrayList;
    }

    /* renamed from: Q9 */
    public final void m46509Q9() {
        this.f41495m.clear();
        List<DownloadTask> listM46438h = this.f41494l.m46438h();
        if (listM46438h != null && !listM46438h.isEmpty()) {
            Collections.reverse(listM46438h);
            this.f41495m.addAll(m46508P9(m46506N9(listM46438h)));
            this.f41492j.notifyDataSetChanged();
        }
        if (listM46438h.isEmpty()) {
            this.f41496n.setVisibility(0);
        } else {
            this.f41496n.setVisibility(8);
        }
    }

    /* renamed from: R9 */
    public final String m46510R9() {
        String string = getString(C8207R.string.downloadcenter_Capacity);
        String string2 = getString(C8207R.string.downloadcenter_Available);
        long jM91389b = C22781m0.m91389b(getContext());
        long jM91390c = C22781m0.m91390c(getContext());
        String strM91388a = jM91389b != -1 ? C22781m0.m91388a(jM91389b) : "未知";
        return string + Constants.COLON_SEPARATOR + (jM91390c != -1 ? C22781m0.m91388a(jM91390c) : "未知") + "/" + string2 + Constants.COLON_SEPARATOR + strM91388a;
    }

    /* renamed from: S9 */
    public final void m46511S9() {
        Intent intent = new Intent(getActivity(), (Class<?>) DownloadCenterEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("lists", this.f41495m);
        intent.putExtras(bundle);
        startActivityForResult(intent, 2);
    }

    /* renamed from: V9 */
    public final void m46512V9() {
        this.f41490h.setOnClickListener(this);
        this.f41492j.m727m(new C12057d());
        m46514Z9();
        this.f41491i.setOnScrollListener(new C12058e());
    }

    /* renamed from: X9 */
    public final void m46513X9(DownloadTask task) {
        if (task == null || m46497E9(task.getId())) {
            return;
        }
        String str = "file://" + new File(C12046d.m46429d(getContext()).createDirectory(task.getId()).getDirectory(), "index.html").getAbsolutePath();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(task.getTitle());
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setIsOffline(1);
        webViewerParams.setExtraUrl("https://special.chaoxing.com/mobile/mooc/tocourse/" + task.getId());
        Intent intent = new Intent(this.f41487e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra("isLocal", true);
        C23218i.f85665p = false;
        this.f41487e.startActivityForResult(intent, 1);
        C20740h.m82046l().m82052f(C6759c.m24570a(), task);
    }

    /* renamed from: Z9 */
    public final void m46514Z9() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f41484u);
        this.f41500r = new RefreshFolderReceiver();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f41500r, intentFilter);
    }

    /* renamed from: ba */
    public final void m46516ba(final DownloadTask task) {
        CustomerDialog customerDialog = new CustomerDialog(this.f41487e);
        customerDialog.m24858C(this.f41487e.getString(C8207R.string.downloadres_chapterDownload_isDeleteItem));
        customerDialog.m24869N(this.f41487e.getString(C8207R.string.downloadres_chapterDownload_delete), new DialogInterfaceOnClickListenerC12059f(task)).m24864I(this.f41487e.getString(C8207R.string.downloadres_no), null).show();
    }

    /* renamed from: ca */
    public final void m46517ca(final DownloadTask task) {
        CustomerDialog customerDialog = new CustomerDialog(this.f41487e);
        customerDialog.m24858C("专题解压失败，请重新点击进行解压！");
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC12054a(task)).m24864I(getString(C8207R.string.comment_cancle), null).show();
    }

    /* renamed from: ea */
    public final void m46518ea(final DownloadTask task) {
        if (task == null) {
            return;
        }
        C22803x0 c22803x0 = new C22803x0();
        CustomerDialog customerDialog = new CustomerDialog(this.f41487e);
        String str = task.getFilePath() + File.separator + task.getId() + ".zip";
        customerDialog.setTitle("提示");
        customerDialog.m24858C("专题包正在解压，请耐心等待");
        customerDialog.setCancelable(false);
        c22803x0.m91568e(new C12064k(customerDialog, task));
        File file = new File(str);
        if (file.exists()) {
            c22803x0.m91569i(file, C12046d.m46429d(getContext()).getDirectory().getAbsolutePath(), "q1w2e3r4", true);
        }
    }

    /* renamed from: T9 */
    private void m46473T9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f41499q = arguments.getInt("from");
        }
        this.f41489g.setText(this.f41487e.getResources().getString(C8207R.string.downloadcenter_title));
        this.f41493k.setText(m46510R9());
        C0145a c0145a = new C0145a(this.f41487e, this.f41495m);
        this.f41492j = c0145a;
        boolean z11 = true;
        if (this.f41499q == 1) {
            z11 = false;
        }
        c0145a.m728n(z11);
        this.f41491i.setAdapter((ListAdapter) this.f41492j);
        m46509Q9();
    }

    /* renamed from: D9 */
    public final void m46496D9(DownloadTask task) throws InterruptedException {
        if (task.getCateId() == 0) {
            m46504L9(task);
        } else if (task.getCateId() == 1) {
            m46501I9(task);
        }
    }

    /* renamed from: aa */
    public final void m46515aa(final DownloadTask task) {
        if (!isAdded()) {
            return;
        }
        long totalSize = task.getTotalSize();
        if (totalSize > C28841g.f108546e) {
            new DialogC12073b(this.f41487e).m46576p(String.format(getString(C8207R.string.comment_no_wifi_message), C2974a.m4387b(totalSize))).m46566A(this.f41487e.getString(C8207R.string.comment_continue), new DialogInterfaceOnClickListenerC12062i(task)).m46582v(this.f41487e.getString(C8207R.string.downloadres_notAllow), new DialogInterfaceOnClickListenerC12061h()).show();
        } else {
            m46499G9(task);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f41487e = activity;
        this.f41494l = C12049g.m46431n(activity);
        this.f41497o = new C41381a(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            this.f41487e.finish();
        } else if (id2 == C8207R.id.titleBar) {
            m46477da();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_downloadcenter, container, false);
        this.f41488f = viewInflate;
        ViewGroup viewGroup = (ViewGroup) viewInflate.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f41488f);
        }
        initView(this.f41488f);
        m46473T9();
        m46512V9();
        View view = this.f41488f;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f41500r);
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
