package com.chaoxing.fanya.aphone.p212ui.course;

import ae.C0133a;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.StatFs;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.view.RoundProgressBar;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Attachment;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.fanya.common.model.KnowledgeShowStatus;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.video.download.C24894g;
import com.chaoxing.video.download.InterfaceC24892e;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ht.C33691f;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import l30.C37317b;
import mt.C37812b;
import p047bk.C2987b;
import p624he.C33627c;
import p716kf.C35305a;
import p716kf.C35309e;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseKnowledgeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: m */
    public static int f22210m = 22112;

    /* renamed from: n */
    public static int f22211n = 22113;

    /* renamed from: o */
    public static Map<String, C7036k> f22212o;

    /* renamed from: p */
    public static Map<String, Map<String, Map<String, Integer>>> f22213p;

    /* renamed from: a */
    public List<Knowledge> f22214a;

    /* renamed from: b */
    public Context f22215b;

    /* renamed from: c */
    public Clazz f22216c;

    /* renamed from: f */
    public InterfaceC7039n f22219f;

    /* renamed from: g */
    public C33691f f22220g;

    /* renamed from: k */
    public InterfaceC7041p f22224k;

    /* renamed from: l */
    public boolean f22225l;

    /* renamed from: d */
    public int f22217d = -1;

    /* renamed from: e */
    public String f22218e = "";

    /* renamed from: h */
    public boolean f22221h = false;

    /* renamed from: i */
    public final SparseBooleanArray f22222i = new SparseBooleanArray();

    /* renamed from: j */
    public ExecutorService f22223j = Executors.newSingleThreadExecutor();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        KNOWLEDGE_NODE,
        KNOWLEDGE_SUB
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$a */
    public class AsyncTaskC7026a extends AsyncTask<String, Void, String> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ Knowledge val$chapter;
        final /* synthetic */ C7038m val$holder;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ String doInBackground(String[] params) throws ApiDataEmptyException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strDoInBackground2;
        }

        public AsyncTaskC7026a(final Attachment val$attachment, final C7038m val$holder, final Knowledge val$chapter) {
            this.val$attachment = val$attachment;
            this.val$holder = val$holder;
            this.val$chapter = val$chapter;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public String doInBackground2(String... params) throws ApiDataEmptyException {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C35309e.m140620e().m140628k(CourseKnowledgeAdapter.this.f22216c.course.isMirror);
                C35309e.m140620e().m140627j(CourseKnowledgeAdapter.this.f22216c.course.fid);
                strM135959g = C33627c.m135959g(C35305a.m140478i(CourseKnowledgeAdapter.this.f22216c.course.isMirror == 1 ? C2987b.m4497r(CourseKnowledgeAdapter.this.f22216c.course.fid, CourseKnowledgeAdapter.this.f22216c.course.isMirror, "") : "", AccountManager.m97946E().m97969F().getPuid(), "", params[0], C35309e.m140620e().m140625h()));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C33960f.m137127c(strM135959g)) {
                ApiDataEmptyException apiDataEmptyException = new ApiDataEmptyException();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw apiDataEmptyException;
            }
            CloudMediaResponse cloudMediaResponse = (CloudMediaResponse) C0133a.m637b(strM135959g, CloudMediaResponse.class);
            if (cloudMediaResponse != null && cloudMediaResponse.getResult() && cloudMediaResponse.getData() != null) {
                String hd2 = C33960f.m137137m(cloudMediaResponse.getData().getHd()) ? cloudMediaResponse.getData().getHd() : C33960f.m137137m(cloudMediaResponse.getData().getSd()) ? cloudMediaResponse.getData().getSd() : cloudMediaResponse.getData().getMd();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return hd2;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(String s11) {
            if (C26119y.m106919e0(CourseKnowledgeAdapter.this.f22215b)) {
                return;
            }
            if (s11 != null) {
                CourseKnowledgeAdapter.this.m26062H(s11, this.val$attachment, this.val$holder, this.val$chapter);
            } else {
                C6518a.m23606k(CourseKnowledgeAdapter.this.f22215b, "获取视频下载地址失败！").m23623s();
            }
            super.onPostExecute((AsyncTaskC7026a) s11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$b */
    public class ViewOnClickListenerC7027b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f22226a;

        /* renamed from: b */
        public final /* synthetic */ Knowledge f22227b;

        /* renamed from: c */
        public final /* synthetic */ C7037l f22228c;

        public ViewOnClickListenerC7027b(final int val$position, final Knowledge val$chapter, final C7037l val$holder) {
            this.f22226a = val$position;
            this.f22227b = val$chapter;
            this.f22228c = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseKnowledgeAdapter.this.f22224k != null) {
                CourseKnowledgeAdapter.this.f22224k.mo26095a(this.f22226a, this.f22227b);
                ArrayList<Knowledge> arrayList = this.f22227b.childList;
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.f22228c.f22259f.setVisibility(0);
                    if (this.f22227b.isExpanded()) {
                        this.f22228c.f22259f.setImageResource(C8207R.drawable.group_expand_arrow_up);
                    } else {
                        this.f22228c.f22259f.setImageResource(C8207R.drawable.group_unexpand_arrow_down);
                    }
                } else {
                    this.f22228c.f22259f.setVisibility(8);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$c */
    public class ViewOnClickListenerC7028c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f22230a;

        /* renamed from: b */
        public final /* synthetic */ Knowledge f22231b;

        /* renamed from: c */
        public final /* synthetic */ C7037l f22232c;

        public ViewOnClickListenerC7028c(final int val$position, final Knowledge val$chapter, final C7037l val$holder) {
            this.f22230a = val$position;
            this.f22231b = val$chapter;
            this.f22232c = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseKnowledgeAdapter.this.f22224k != null) {
                CourseKnowledgeAdapter.this.f22224k.mo26095a(this.f22230a, this.f22231b);
                ArrayList<Knowledge> arrayList = this.f22231b.childList;
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.f22232c.f22259f.setVisibility(0);
                    if (this.f22231b.isExpanded()) {
                        this.f22232c.f22259f.setImageResource(C8207R.drawable.group_expand_arrow_up);
                    } else {
                        this.f22232c.f22259f.setImageResource(C8207R.drawable.group_unexpand_arrow_down);
                    }
                } else {
                    this.f22232c.f22259f.setVisibility(8);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$d */
    public class ViewOnClickListenerC7029d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f22234a;

        /* renamed from: b */
        public final /* synthetic */ int f22235b;

        public ViewOnClickListenerC7029d(final Knowledge val$chapter, final int val$position) {
            this.f22234a = val$chapter;
            this.f22235b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseKnowledgeAdapter.this.f22224k != null) {
                CourseKnowledgeAdapter.this.m26057C(this.f22234a, true);
                CourseKnowledgeAdapter.this.f22224k.mo26096b(this.f22235b, this.f22234a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$e */
    public class ViewOnClickListenerC7030e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f22237a;

        public ViewOnClickListenerC7030e(final Knowledge val$chapter) {
            this.f22237a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseKnowledgeAdapter.this.f22219f != null) {
                CourseKnowledgeAdapter.this.f22219f.mo26073a(this.f22237a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$f */
    public class ViewOnClickListenerC7031f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f22239a;

        /* renamed from: b */
        public final /* synthetic */ C7038m f22240b;

        public ViewOnClickListenerC7031f(final Knowledge val$chapter, final C7038m val$holder) {
            this.f22239a = val$chapter;
            this.f22240b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseKnowledgeAdapter.this.m26059E(this.f22239a, this.f22240b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$g */
    public class ViewOnClickListenerC7032g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f22242a;

        /* renamed from: b */
        public final /* synthetic */ C7038m f22243b;

        public ViewOnClickListenerC7032g(final Knowledge val$chapter, final C7038m val$holder) {
            this.f22242a = val$chapter;
            this.f22243b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseKnowledgeAdapter.this.m26060F(this.f22242a, this.f22243b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$h */
    public class ViewOnClickListenerC7033h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f22245a;

        /* renamed from: b */
        public final /* synthetic */ C7038m f22246b;

        public ViewOnClickListenerC7033h(final Knowledge val$chapter, final C7038m val$holder) {
            this.f22245a = val$chapter;
            this.f22246b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseKnowledgeAdapter.this.m26058D(this.f22245a, this.f22246b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$i */
    public class DialogInterfaceOnClickListenerC7034i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f22248a;

        /* renamed from: b */
        public final /* synthetic */ C7038m f22249b;

        public DialogInterfaceOnClickListenerC7034i(final Knowledge val$chapter, final C7038m val$holder) {
            this.f22248a = val$chapter;
            this.f22249b = val$holder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseKnowledgeAdapter.this.f22221h = true;
            CourseKnowledgeAdapter.this.m26061G(this.f22248a, this.f22249b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$j */
    public class DialogInterfaceOnClickListenerC7035j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f22251a;

        /* renamed from: b */
        public final /* synthetic */ C7038m f22252b;

        public DialogInterfaceOnClickListenerC7035j(final Knowledge val$chapter, final C7038m val$holder) {
            this.f22251a = val$chapter;
            this.f22252b = val$holder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            for (Attachment attachment : CourseKnowledgeAdapter.this.m26063I(this.f22251a)) {
                CourseKnowledgeAdapter.this.f22220g.m136357a(attachment.objectid);
                CourseKnowledgeAdapter.f22212o.remove(attachment.objectid);
                File file = new File(C39258a.m159707i(CourseKnowledgeAdapter.this.f22215b, "video", new String[0]).getDirectory(), attachment.objectid + ".mp4");
                if (file.exists()) {
                    file.delete();
                }
            }
            CourseKnowledgeAdapter.f22213p.remove(this.f22251a.f23564id);
            this.f22252b.f22273m.setVisibility(0);
            this.f22252b.f22274n.setVisibility(8);
            this.f22252b.f22275o.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$k */
    public class C7036k extends Thread {
        private int downloadSize;
        private InterfaceC24892e fileDownloadListener;
        private int fileLen;
        private String remoteFilePath;
        private String saveFileName;
        private String videoId;
        private C24894g downloader = null;
        private boolean isStop = false;

        public C7036k(InterfaceC24892e downloadListener) {
            this.fileDownloadListener = downloadListener;
        }

        public InterfaceC24892e getFileDownloadListener() {
            return this.fileDownloadListener;
        }

        public int getFileLen() {
            return this.fileLen;
        }

        public String getRemoteFilePath() {
            return this.remoteFilePath;
        }

        public long getSDCardAviailSize() {
            StatFs statFs = new StatFs(C39258a.m159706h(CourseKnowledgeAdapter.this.f22215b).getDirectory().getPath());
            long blockSize = statFs.getBlockSize();
            long availableBlocks = statFs.getAvailableBlocks();
            C6335d.m22919d().mo22909i("downloadVideo", "SDCard block size===============" + blockSize);
            C6335d.m22919d().mo22909i("downloadVideo", "SDCard available block count===============" + availableBlocks);
            return blockSize * availableBlocks;
        }

        public String getVideoId() {
            return this.videoId;
        }

        public boolean isStop() {
            return this.isStop;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (this.isStop) {
                return;
            }
            C24894g c24894g = new C24894g(CourseKnowledgeAdapter.this.f22220g, this.videoId, this.remoteFilePath, this.saveFileName, 1, this.downloadSize);
            this.downloader = c24894g;
            try {
                c24894g.m101751g(this.fileDownloadListener);
                int iM101748d = this.downloader.m101748d();
                this.fileLen = iM101748d;
                if (iM101748d <= 0) {
                    this.fileDownloadListener.mo26081c(this.videoId, null);
                    return;
                }
                this.fileDownloadListener.mo26079a(this.videoId, iM101748d);
                if (getSDCardAviailSize() < this.fileLen) {
                    this.fileDownloadListener.mo26082d(this.videoId);
                    return;
                }
                C6335d.m22919d().mo22909i("downloadVideo", "File Service fileSize " + this.fileLen);
                this.downloader.m101746b();
                if (this.downloader.m101750f()) {
                    InterfaceC24892e interfaceC24892e = this.fileDownloadListener;
                    if (interfaceC24892e != null) {
                        interfaceC24892e.onComplete(this.videoId);
                    }
                    C6335d.m22919d().mo22909i("downloadVideo", this.videoId + " download finished11111111111111111");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        public void setDownloadSize(int downloadSize) {
            this.downloadSize = downloadSize;
        }

        public void setFileDownloadListener(InterfaceC24892e fileDownloadListener) {
            this.fileDownloadListener = fileDownloadListener;
        }

        public void setRemoteFilePath(String remoteFilePath) {
            this.remoteFilePath = remoteFilePath;
        }

        public void setSaveFileName(String saveFileName) {
            this.saveFileName = saveFileName;
        }

        public void setStop(boolean stop) {
            this.isStop = stop;
        }

        public void setVideoId(String videoId) {
            this.videoId = videoId;
        }

        public void stopDownloader() {
            C24894g c24894g = this.downloader;
            if (c24894g != null) {
                c24894g.m101752h();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$n */
    public interface InterfaceC7039n {
        /* renamed from: a */
        void mo26073a(Knowledge chapter);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o */
    public class C7040o implements InterfaceC24892e {

        /* renamed from: b */
        public C7038m f22279b;

        /* renamed from: c */
        public File f22280c;

        /* renamed from: d */
        public File f22281d;

        /* renamed from: e */
        public Knowledge f22282e;

        /* renamed from: f */
        public Attachment f22283f;

        /* renamed from: g */
        public int f22284g;

        /* renamed from: h */
        public Context f22285h;

        /* renamed from: a */
        public View f22278a = this.f22278a;

        /* renamed from: a */
        public View f22278a = this.f22278a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$pro;

            public a(final int val$pro) {
                this.val$pro = val$pro;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C7040o.this.f22279b.f22276p.setProgress(this.val$pro);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$b$a */
            public class a implements DialogInterface.OnClickListener {

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @NBSInstrumented
                /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$b$a$a, reason: collision with other inner class name */
                public class RunnableC42060a implements Runnable {
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    public RunnableC42060a() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        CourseKnowledgeAdapter.this.notifyDataSetChanged();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }

                public a() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    Iterator<Map<String, Map<String, Integer>>> it = CourseKnowledgeAdapter.f22213p.values().iterator();
                    while (it.hasNext()) {
                        for (String str : it.next().keySet()) {
                            CourseKnowledgeAdapter.this.f22220g.m136357a(str);
                            File file = new File(C39258a.m159707i(CourseKnowledgeAdapter.this.f22215b, "video", new String[0]).getDirectory(), str + ".mp4");
                            File file2 = new File(C39258a.m159705g(CourseKnowledgeAdapter.this.f22215b, C39258a.f142641e, new String[0]).getDirectory(), File.separator + str + ".mp4");
                            if (file.exists()) {
                                file.delete();
                            }
                            if (file2.exists()) {
                                file2.delete();
                            }
                        }
                    }
                    CourseKnowledgeAdapter.f22213p.clear();
                    ((Activity) C7040o.this.f22285h).runOnUiThread(new RunnableC42060a());
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$b$b, reason: collision with other inner class name */
            public class DialogInterfaceOnClickListenerC42061b implements DialogInterface.OnClickListener {
                public DialogInterfaceOnClickListenerC42061b() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    CourseKnowledgeAdapter.this.f22221h = true;
                    Iterator<Map<String, Map<String, Integer>>> it = CourseKnowledgeAdapter.f22213p.values().iterator();
                    while (it.hasNext()) {
                        for (String str : it.next().keySet()) {
                            CourseKnowledgeAdapter.this.f22220g.m136357a(str);
                            File file = new File(C39258a.m159707i(CourseKnowledgeAdapter.this.f22215b, "video", new String[0]).getDirectory(), str + ".mp4");
                            File file2 = new File(C39258a.m159705g(CourseKnowledgeAdapter.this.f22215b, C39258a.f142641e, new String[0]).getDirectory(), str + ".mp4");
                            if (file.exists()) {
                                file.delete();
                            }
                            if (file2.exists()) {
                                file2.delete();
                            }
                        }
                    }
                    Iterator<String> it2 = CourseKnowledgeAdapter.f22212o.keySet().iterator();
                    while (it2.hasNext()) {
                        C7036k c7036k = CourseKnowledgeAdapter.f22212o.get(it2.next());
                        C7040o c7040o = (C7040o) c7036k.getFileDownloadListener();
                        Knowledge knowledgeM26089p = c7040o.m26089p();
                        c7040o.m26087n();
                        String remoteFilePath = c7036k.getRemoteFilePath();
                        Attachment attachmentM26085l = c7040o.m26085l();
                        C7040o c7040o2 = C7040o.this;
                        CourseKnowledgeAdapter.this.m26062H(remoteFilePath, attachmentM26085l, c7040o2.f22279b, knowledgeM26089p);
                    }
                }
            }

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (((Activity) C7040o.this.f22285h).isFinishing()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (((Activity) C7040o.this.f22285h).getParent() == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                CustomerDialog customerDialog = new CustomerDialog(((Activity) C7040o.this.f22285h).getParent());
                customerDialog.m24858C("当前为3G/4G网络，要继续吗？").m24867L(C25727R.string.dialog_confirm_button, new DialogInterfaceOnClickListenerC42061b()).m24862G(C25727R.string.dialog_cancel_button, new a());
                customerDialog.show();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6518a.m23606k(CourseKnowledgeAdapter.this.f22215b, "失去网络连接...").m23623s();
                CourseKnowledgeAdapter.this.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6518a.m23606k(CourseKnowledgeAdapter.this.f22215b, "下载文件失败！").m23623s();
                C7040o.this.f22279b.f22273m.setVisibility(0);
                C7040o.this.f22279b.f22274n.setVisibility(8);
                C7040o.this.f22279b.f22275o.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$e */
        public class e extends Thread {
            public e() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws IOException {
                if (!C37812b.m155547g().m155554h(C7040o.this.f22281d.getAbsolutePath())) {
                    C37812b.m155547g().m155552e(C7040o.this.f22285h, C7040o.this.f22281d.getAbsolutePath());
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$f */
        public class f implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$size;

            public f(final String val$size) {
                this.val$size = val$size;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C7040o.this.f22279b.f22273m.setVisibility(8);
                C7040o.this.f22279b.f22274n.setVisibility(0);
                C7040o.this.f22279b.f22275o.setVisibility(8);
                C7040o.this.f22279b.f22274n.setText(this.val$size);
                C6518a.m23606k(CourseKnowledgeAdapter.this.f22215b, "缓存后的视频，学习仍需网络，但不再消耗视频流量。").m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$g */
        public class g implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public g() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(CourseKnowledgeAdapter.this.f22215b)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (((Activity) C7040o.this.f22285h).getParent() == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                AlertDialog alertDialogCreate = new AlertDialog.Builder(((Activity) C7040o.this.f22285h).getParent()).setMessage("下载文件出错!").setPositiveButton(C25727R.string.i_know, (DialogInterface.OnClickListener) null).create();
                alertDialogCreate.show();
                C6778g.m24682d().m24683a(alertDialogCreate);
                CourseKnowledgeAdapter.f22212o.remove(C7040o.this.f22283f.objectid);
                if (C7040o.this.f22280c.exists()) {
                    C7040o.this.f22280c.delete();
                }
                C7040o.this.f22279b.f22273m.setVisibility(0);
                C7040o.this.f22279b.f22274n.setVisibility(8);
                C7040o.this.f22279b.f22275o.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$o$h */
        public class h implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public h() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(C7040o.this.f22285h)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                AlertDialog alertDialogCreate = new AlertDialog.Builder(CourseKnowledgeAdapter.this.f22215b).setMessage("内存空间不足!").setPositiveButton(C25727R.string.i_know, (DialogInterface.OnClickListener) null).create();
                alertDialogCreate.show();
                C6778g.m24682d().m24683a(alertDialogCreate);
                CourseKnowledgeAdapter.f22212o.remove(C7040o.this.f22283f.objectid);
                if (C7040o.this.f22280c.exists()) {
                    C7040o.this.f22280c.delete();
                }
                C7040o.this.f22279b.f22273m.setVisibility(0);
                C7040o.this.f22279b.f22274n.setVisibility(8);
                C7040o.this.f22279b.f22275o.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: e */
        public void mo26083e(String videoId, int exist, int total) {
            Map<String, Map<String, Integer>> map;
            Map<String, Map<String, Map<String, Integer>>> map2 = CourseKnowledgeAdapter.f22213p;
            if (map2 != null && (map = map2.get(this.f22282e.f23564id)) != null) {
                Map<String, Integer> map3 = map.get(videoId);
                map3.put("exist", Integer.valueOf(exist));
                map3.put("total", Integer.valueOf(total));
                map.put(videoId, map3);
                int iIntValue = 0;
                int iIntValue2 = 0;
                for (Map<String, Integer> map4 : map.values()) {
                    if (map4.size() == 0) {
                        map4.put("exist", 0);
                        map4.put("total", 0);
                    }
                    iIntValue += map4.get("exist").intValue();
                    iIntValue2 += map4.get("total").intValue();
                }
                ((Activity) this.f22285h).runOnUiThread(new a((int) ((iIntValue / iIntValue2) * 100.0f)));
            }
            if (C33960f.m137136l(this.f22285h)) {
                if (C33960f.m137142r(this.f22285h) || CourseKnowledgeAdapter.this.f22221h) {
                    return;
                }
                Iterator<String> it = CourseKnowledgeAdapter.f22212o.keySet().iterator();
                while (it.hasNext()) {
                    CourseKnowledgeAdapter.f22212o.get(it.next()).stopDownloader();
                }
                try {
                    ((Activity) this.f22285h).runOnUiThread(new b());
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            Iterator<String> it2 = CourseKnowledgeAdapter.f22212o.keySet().iterator();
            while (it2.hasNext()) {
                CourseKnowledgeAdapter.f22212o.get(it2.next()).stopDownloader();
            }
            Iterator<Map<String, Map<String, Integer>>> it3 = CourseKnowledgeAdapter.f22213p.values().iterator();
            while (it3.hasNext()) {
                for (String str : it3.next().keySet()) {
                    CourseKnowledgeAdapter.this.f22220g.m136357a(videoId);
                    File file = new File(C39258a.m159707i(CourseKnowledgeAdapter.this.f22215b, "video", new String[0]).getDirectory(), str + ".mp4");
                    File file2 = new File(C39258a.m159705g(CourseKnowledgeAdapter.this.f22215b, C39258a.f142641e, new String[0]).getDirectory(), str + ".mp4");
                    if (file.exists()) {
                        file.delete();
                    }
                    if (file2.exists()) {
                        file2.delete();
                    }
                }
            }
            CourseKnowledgeAdapter.f22213p.clear();
            ((Activity) this.f22285h).runOnUiThread(new c());
        }

        public C7040o(Context context, C7038m holder, Attachment attachment, Knowledge knowledge, File newFile, File temp) {
            this.f22285h = context;
            this.f22279b = holder;
            this.f22283f = attachment;
            this.f22282e = knowledge;
            this.f22281d = newFile;
            this.f22280c = temp;
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: c */
        public void mo26081c(String videoId, Exception e11) {
            try {
                ((Activity) this.f22285h).runOnUiThread(new g());
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: d */
        public void mo26082d(String videoId) {
            try {
                if (C26119y.m106919e0(this.f22285h)) {
                    return;
                }
                ((Activity) this.f22285h).runOnUiThread(new h());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: l */
        public Attachment m26085l() {
            return this.f22283f;
        }

        /* renamed from: m */
        public Context m26086m() {
            return this.f22285h;
        }

        /* renamed from: n */
        public View m26087n() {
            return this.f22278a;
        }

        /* renamed from: o */
        public C7038m m26088o() {
            return this.f22279b;
        }

        /* renamed from: p */
        public Knowledge m26089p() {
            return this.f22282e;
        }

        /* renamed from: q */
        public void m26090q(Attachment attachment) {
            this.f22283f = attachment;
        }

        /* renamed from: r */
        public void m26091r(Context context) {
            this.f22285h = context;
        }

        /* renamed from: s */
        public void m26092s(View convertView) {
            this.f22278a = convertView;
        }

        /* renamed from: t */
        public void m26093t(C7038m holder) {
            this.f22279b = holder;
        }

        /* renamed from: u */
        public void m26094u(Knowledge knowledge) {
            this.f22282e = knowledge;
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: a */
        public void mo26079a(String videoId, int length) {
            C6335d.m22919d().mo22909i("downloadVideo", "文件大小为。。。" + length);
            this.f22284g = length;
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        public void onComplete(String videoId) {
            try {
                C6335d.m22919d().mo22909i("downloadVideo", "下载完成！！！");
                if (this.f22280c.length() != this.f22284g) {
                    for (Attachment attachment : CourseKnowledgeAdapter.this.m26063I(this.f22282e)) {
                        C7036k c7036k = CourseKnowledgeAdapter.f22212o.get(attachment.objectid);
                        if (c7036k != null) {
                            c7036k.stopDownloader();
                        }
                        CourseKnowledgeAdapter.f22212o.remove(attachment.objectid);
                        CourseKnowledgeAdapter.this.f22220g.m136357a(attachment.objectid);
                        File file = new File(C39258a.m159707i(CourseKnowledgeAdapter.this.f22215b, "video", new String[0]).getDirectory(), attachment.objectid + ".mp4");
                        File file2 = new File(C39258a.m159705g(CourseKnowledgeAdapter.this.f22215b, C39258a.f142641e, new String[0]).getDirectory(), attachment.objectid + ".mp4");
                        if (file.exists()) {
                            file.delete();
                        }
                        if (file2.exists()) {
                            file2.delete();
                        }
                    }
                    CourseKnowledgeAdapter.f22213p.remove(this.f22282e.f23564id);
                    ((Activity) this.f22285h).runOnUiThread(new d());
                    return;
                }
                File parentFile = this.f22281d.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.f22280c.renameTo(this.f22281d);
                if (this.f22281d.exists()) {
                    try {
                        new e().start();
                    } catch (Exception e11) {
                        C6335d.m22919d().mo22908e("NewKnowledgeAdapter", (String) null, e11);
                    }
                }
                long length = 0;
                int i11 = 0;
                for (Attachment attachment2 : CourseKnowledgeAdapter.this.m26063I(this.f22282e)) {
                    File file3 = new File(C39258a.m159707i(CourseKnowledgeAdapter.this.f22215b, "video", new String[0]).getDirectory(), attachment2.objectid + ".mp4");
                    if (file3.exists()) {
                        i11++;
                        length += file3.length();
                    }
                }
                if (i11 == CourseKnowledgeAdapter.this.m26063I(this.f22282e).size()) {
                    String strM26056B = CourseKnowledgeAdapter.this.m26056B(length);
                    CourseKnowledgeAdapter.f22213p.remove(this.f22282e.f23564id);
                    ((Activity) this.f22285h).runOnUiThread(new f(strM26056B));
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: b */
        public void mo26080b(String videoId) {
        }

        @Override // com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: f */
        public void mo26084f(String videoId) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$p */
    public interface InterfaceC7041p {
        /* renamed from: a */
        void mo26095a(int position, Knowledge item);

        /* renamed from: b */
        void mo26096b(int position, Knowledge item);
    }

    /* renamed from: O */
    public final void m26069O(final C7038m holder, final Knowledge chapter, final int position) {
        long j11;
        int i11;
        int i12;
        String strM153568c;
        String strM153568c2;
        holder.f22264d.setBackgroundResource(0);
        holder.f22261a.setOnClickListener(new ViewOnClickListenerC7029d(chapter, position));
        holder.f22266f.setPadding(0, 0, (int) C6514d.m23592a(this.f22215b, 50.0f), 0);
        holder.f22266f.setText(chapter.name);
        holder.f22262b.setText("");
        holder.f22263c.setVisibility(0);
        holder.f22269i.setVisibility(8);
        if (C26117w.m106867s(this.f22216c.course.bulletformat) || C26117w.m106852d("Number", this.f22216c.course.bulletformat)) {
            holder.f22265e.setVisibility(0);
            holder.f22265e.setText(chapter.label);
        } else if (C26117w.m106852d("Dot", this.f22216c.course.bulletformat)) {
            holder.f22265e.setVisibility(8);
            holder.f22265e.setText("");
        }
        m26057C(chapter, false);
        holder.f22272l.setVisibility(8);
        holder.f22268h.setVisibility(4);
        holder.f22272l.setOnClickListener(new ViewOnClickListenerC7030e(chapter));
        if (m26063I(chapter).size() == 0) {
            holder.f22273m.setVisibility(8);
            holder.f22274n.setVisibility(8);
            holder.f22275o.setVisibility(8);
            j11 = 0;
        } else {
            if (C26117w.m106852d("close", chapter.status)) {
                holder.f22273m.setVisibility(8);
            } else {
                holder.f22273m.setVisibility(0);
            }
            holder.f22274n.setVisibility(8);
            holder.f22275o.setVisibility(8);
            Iterator<Attachment> it = m26063I(chapter).iterator();
            int i13 = 0;
            long length = 0;
            int i14 = 0;
            while (it.hasNext()) {
                Attachment next = it.next();
                C7036k c7036k = f22212o.get(next.objectid);
                if (c7036k != null) {
                    C7040o c7040o = (C7040o) c7036k.getFileDownloadListener();
                    c7040o.m26093t(holder);
                    c7040o.m26091r(this.f22215b);
                    c7040o.m26092s(holder.f22261a);
                }
                File file = new File(C39258a.m159707i(this.f22215b, "video", new String[0]).getDirectory(), next.objectid + ".mp4");
                Iterator<Attachment> it2 = it;
                File file2 = new File(C39258a.m159705g(this.f22215b, C39258a.f142641e, new String[0]).getDirectory(), next.objectid + ".mp4");
                if (file.exists()) {
                    i13++;
                    length += file.length();
                }
                if (file2.exists()) {
                    i14++;
                }
                it = it2;
            }
            j11 = 0;
            Map<String, Map<String, Integer>> map = f22213p.get(chapter.f23564id);
            if (map != null) {
                holder.f22273m.setVisibility(8);
                holder.f22274n.setVisibility(8);
                holder.f22275o.setVisibility(0);
                int iIntValue = 0;
                int iIntValue2 = 0;
                for (Map<String, Integer> map2 : map.values()) {
                    if (map2.size() == 0) {
                        map2.put("exist", 0);
                        map2.put("total", 0);
                    }
                    iIntValue += map2.get("exist").intValue();
                    iIntValue2 += map2.get("total").intValue();
                }
                holder.f22276p.setProgress((int) ((iIntValue / iIntValue2) * 100.0f));
            }
            if (i14 > 0) {
                i12 = 8;
                holder.f22273m.setVisibility(8);
                holder.f22274n.setVisibility(8);
                i11 = 0;
                holder.f22275o.setVisibility(0);
            } else {
                i11 = 0;
                i12 = 8;
            }
            if (i13 == m26063I(chapter).size()) {
                holder.f22274n.setVisibility(i11);
                holder.f22273m.setVisibility(i12);
                holder.f22275o.setVisibility(i12);
                holder.f22274n.setText(m26056B(length));
            }
        }
        if ((chapter.begintime == j11 && chapter.endtime == j11) || chapter.isreview == 1) {
            holder.f22267g.setVisibility(8);
        } else {
            if (DateUtils.isThisYear(new Date(chapter.begintime)) && DateUtils.isThisYear(new Date(chapter.endtime))) {
                strM153568c = C37317b.m153568c(chapter.begintime, "MM-dd HH:mm");
                strM153568c2 = C37317b.m153568c(chapter.endtime, "MM-dd HH:mm");
            } else {
                strM153568c = C37317b.m153568c(chapter.begintime, "yyyy-MM-dd HH:mm");
                strM153568c2 = C37317b.m153568c(chapter.endtime, "yyyy-MM-dd HH:mm");
            }
            holder.f22267g.setVisibility(0);
            holder.f22267g.setText("定时开放：" + strM153568c + " 至 " + strM153568c2);
        }
        if (chapter.getShowStatus() == KnowledgeShowStatus.LOCK) {
            holder.f22264d.setBackgroundResource(C8207R.drawable.locknodenew);
            holder.f22266f.setTextColor(this.f22215b.getResources().getColor(C8207R.color.CommentTextColor2));
        } else if (chapter.getShowStatus() == KnowledgeShowStatus.OPEN) {
            holder.f22263c.setVisibility(8);
            Clazz clazz = this.f22216c;
            if (clazz.state == 1 || clazz.isfiled == 1) {
                holder.f22262b.setText(chapter.unfinishcount + "");
                holder.f22263c.setVisibility(0);
                int i15 = chapter.unfinishcount;
                if (i15 > 0 && i15 <= 99) {
                    holder.f22264d.setBackgroundResource(C8207R.drawable.yellownode_one_digit_projection);
                } else if (i15 > 99 && i15 <= 999) {
                    holder.f22264d.setBackgroundResource(C8207R.drawable.yellownode_double_digit_projection);
                } else if (i15 > 999 && i15 <= 9999) {
                    holder.f22264d.setBackgroundResource(C8207R.drawable.yellownode_three_digit_projection);
                } else if (i15 > 9999) {
                    holder.f22264d.setBackgroundResource(C8207R.drawable.yellownode_four_digit_projection);
                } else {
                    holder.f22262b.setText("");
                    holder.f22266f.setTextColor(this.f22215b.getResources().getColor(C8207R.color.normal_title_color));
                }
            } else {
                holder.f22266f.setTextColor(this.f22215b.getResources().getColor(C8207R.color.normal_title_color));
            }
            if (chapter.isreview == 1) {
                holder.f22264d.setBackgroundResource(C8207R.drawable.reviewnode);
                holder.f22262b.setText("");
                holder.f22263c.setVisibility(0);
            }
        } else if (chapter.getShowStatus() == KnowledgeShowStatus.ALREADY_READ) {
            if (chapter.isreview == 1) {
                holder.f22264d.setBackgroundResource(C8207R.drawable.reviewnode);
                holder.f22262b.setText("");
                holder.f22263c.setVisibility(0);
            } else {
                holder.f22264d.setBackgroundResource(C8207R.drawable.greennodenew_projection);
                holder.f22266f.setTextColor(this.f22215b.getResources().getColor(C8207R.color.normal_title_color));
            }
        } else if (chapter.getShowStatus() == KnowledgeShowStatus.JOB_NOT_OVER) {
            holder.f22264d.setBackgroundResource(C8207R.drawable.yellownode_one_digit_projection);
            holder.f22262b.setText(chapter.unfinishcount + "");
            int i16 = chapter.unfinishcount;
            if (i16 > 0 && i16 <= 99) {
                holder.f22264d.setBackgroundResource(C8207R.drawable.yellownode_one_digit_projection);
            } else if (i16 > 99 && i16 <= 999) {
                holder.f22264d.setBackgroundResource(C8207R.drawable.yellownode_double_digit_projection);
            } else if (i16 > 999 && i16 <= 9999) {
                holder.f22264d.setBackgroundResource(C8207R.drawable.yellownode_three_digit_projection);
            } else if (i16 > 9999) {
                holder.f22264d.setBackgroundResource(C8207R.drawable.yellownode_four_digit_projection);
            } else {
                holder.f22262b.setText("");
                holder.f22266f.setTextColor(this.f22215b.getResources().getColor(C8207R.color.normal_title_color));
            }
            if (chapter.isreview == 1) {
                holder.f22264d.setBackgroundResource(C8207R.drawable.reviewnode);
                holder.f22262b.setText("");
            }
            holder.f22266f.setTextColor(this.f22215b.getResources().getColor(C8207R.color.normal_title_color));
        } else if (chapter.getShowStatus() == KnowledgeShowStatus.CAN_NOT_LOOK) {
            holder.f22264d.setBackgroundResource(C8207R.drawable.graynode);
            holder.f22266f.setTextColor(this.f22215b.getResources().getColor(C8207R.color.divider_line));
            holder.f22273m.setVisibility(8);
            holder.f22274n.setVisibility(8);
            holder.f22275o.setVisibility(8);
        }
        holder.f22273m.setOnClickListener(new ViewOnClickListenerC7031f(chapter, holder));
        holder.f22275o.setOnClickListener(new ViewOnClickListenerC7032g(chapter, holder));
        holder.f22274n.setOnClickListener(new ViewOnClickListenerC7033h(chapter, holder));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$l */
    public static class C7037l extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f22254a;

        /* renamed from: b */
        public ViewGroup f22255b;

        /* renamed from: c */
        public TextView f22256c;

        /* renamed from: d */
        public TextView f22257d;

        /* renamed from: e */
        public View f22258e;

        /* renamed from: f */
        public ImageView f22259f;

        /* renamed from: g */
        public View f22260g;

        public C7037l(View itemView) {
            super(itemView);
            this.f22254a = itemView;
            this.f22260g = itemView.findViewById(C8207R.id.divider);
            this.f22258e = itemView.findViewById(C8207R.id.full_line);
            this.f22255b = (ViewGroup) itemView.findViewById(C8207R.id.part_node);
            this.f22256c = (TextView) itemView.findViewById(C8207R.id.tv_part_index);
            this.f22257d = (TextView) itemView.findViewById(C8207R.id.tv_part_title);
            this.f22259f = (ImageView) itemView.findViewById(C8207R.id.iv_status);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeAdapter$m */
    public static class C7038m extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f22261a;

        /* renamed from: b */
        public TextView f22262b;

        /* renamed from: c */
        public ConstraintLayout f22263c;

        /* renamed from: d */
        public ImageView f22264d;

        /* renamed from: e */
        public TextView f22265e;

        /* renamed from: f */
        public TextView f22266f;

        /* renamed from: g */
        public TextView f22267g;

        /* renamed from: h */
        public View f22268h;

        /* renamed from: i */
        public RelativeLayout f22269i;

        /* renamed from: j */
        public ProgressBar f22270j;

        /* renamed from: k */
        public TextView f22271k;

        /* renamed from: l */
        public TextView f22272l;

        /* renamed from: m */
        public TextView f22273m;

        /* renamed from: n */
        public TextView f22274n;

        /* renamed from: o */
        public RelativeLayout f22275o;

        /* renamed from: p */
        public RoundProgressBar f22276p;

        /* renamed from: q */
        public View f22277q;

        public C7038m(View itemView) {
            super(itemView);
            this.f22261a = itemView;
            this.f22263c = (ConstraintLayout) itemView.findViewById(C8207R.id.cl_icon);
            this.f22264d = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f22262b = (TextView) itemView.findViewById(C8207R.id.tv_icon);
            this.f22265e = (TextView) itemView.findViewById(C8207R.id.tv_sub_index);
            this.f22266f = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f22267g = (TextView) itemView.findViewById(C8207R.id.tv_open_timing);
            this.f22268h = itemView.findViewById(C8207R.id.v_cur_item);
            this.f22269i = (RelativeLayout) itemView.findViewById(C8207R.id.job_progress);
            this.f22270j = (ProgressBar) itemView.findViewById(C8207R.id.pb_job);
            this.f22271k = (TextView) itemView.findViewById(C8207R.id.tv_job_progress);
            this.f22272l = (TextView) itemView.findViewById(C8207R.id.tv_chapter_check);
            this.f22273m = (TextView) itemView.findViewById(C8207R.id.tv_chapter_download);
            this.f22274n = (TextView) itemView.findViewById(C8207R.id.tv_chapter_remove);
            this.f22275o = (RelativeLayout) itemView.findViewById(C8207R.id.chapter_status);
            this.f22276p = (RoundProgressBar) itemView.findViewById(C8207R.id.chapter_progress);
            this.f22277q = itemView.findViewById(C8207R.id.divider);
        }
    }

    /* renamed from: B */
    public final String m26056B(long btyes) {
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.0");
        String[] strArr = {NBSSpanMetricUnit.Byte, "K", "M", "G", ExifInterface.GPS_DIRECTION_TRUE};
        float f11 = btyes;
        int i11 = 0;
        while (i11 < 4 && f11 >= 1024.0f) {
            f11 /= 1024.0f;
            i11++;
        }
        return decimalFormat.format(f11) + strArr[i11];
    }

    /* renamed from: D */
    public final void m26058D(Knowledge chapter, C7038m holder) {
        CustomerDialog customerDialog = new CustomerDialog(this.f22215b);
        customerDialog.m24858C("确定删除该缓存视频吗？").m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC7035j(chapter, holder)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: E */
    public final void m26059E(Knowledge chapter, C7038m holder) {
        if (C33960f.m137142r(this.f22215b) || this.f22221h) {
            m26061G(chapter, holder);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f22215b);
        customerDialog.m24858C(this.f22215b.getResources().getString(C8207R.string.comment_no_wifi_message_without_size)).m24867L(C8207R.string.dialog_down_course_chapter, new DialogInterfaceOnClickListenerC7034i(chapter, holder)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: G */
    public final void m26061G(final Knowledge chapter, final C7038m holder) {
        HashMap map = new HashMap();
        f22213p.put(chapter.f23564id, map);
        for (Attachment attachment : m26063I(chapter)) {
            map.put(attachment.objectid, new HashMap());
            new AsyncTaskC7026a(attachment, holder, chapter).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, attachment.objectid);
        }
    }

    /* renamed from: H */
    public final void m26062H(String address, Attachment attachment, C7038m holder, Knowledge knowledge) {
        if (f22213p != null) {
            holder.f22273m.setVisibility(8);
            holder.f22274n.setVisibility(8);
            holder.f22275o.setVisibility(0);
            C7036k c7036k = new C7036k(new C7040o(this.f22215b, holder, attachment, knowledge, new File(C39258a.m159707i(this.f22215b, "video", new String[0]).getDirectory(), attachment.objectid + ".mp4"), new File(C39258a.m159705g(this.f22215b, C39258a.f142641e, new String[0]).getDirectory(), attachment.objectid + ".mp4")));
            c7036k.setRemoteFilePath(address);
            c7036k.setVideoId(attachment.objectid);
            c7036k.setSaveFileName(new File(C39258a.m159705g(this.f22215b, C39258a.f142641e, new String[0]).getDirectory(), attachment.objectid + ".mp4").getAbsolutePath());
            c7036k.setDownloadSize(0);
            this.f22223j.execute(c7036k);
            f22212o.put(attachment.objectid, c7036k);
        }
    }

    /* renamed from: I */
    public List<Attachment> m26063I(Knowledge chapter) {
        ArrayList<Attachment> arrayList = chapter.attachmentList;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* renamed from: J */
    public int m26064J() {
        return this.f22217d;
    }

    /* renamed from: K */
    public Object m26065K(int position) {
        return this.f22214a.get(position);
    }

    /* renamed from: L */
    public final String m26066L(String id2, Account account) {
        if (!C22775j0.m91363b(this.f22215b, account.getPuid() + "_knowledge_id")) {
            return null;
        }
        return C22775j0.m91367f(this.f22215b, account.getPuid() + "_knowledge_id", null);
    }

    /* renamed from: M */
    public void m26067M(Clazz clazz) {
        this.f22216c = clazz;
    }

    /* renamed from: N */
    public final void m26068N(C7037l holder, final Knowledge chapter, final int position) {
        holder.f22255b.setVisibility(0);
        holder.f22257d.setText(chapter.name);
        if (C26117w.m106867s(this.f22216c.course.bulletformat) || C26117w.m106852d("Number", this.f22216c.course.bulletformat)) {
            holder.f22256c.setText(chapter.label);
            holder.f22256c.setVisibility(0);
        } else if (C26117w.m106852d("Dot", this.f22216c.course.bulletformat)) {
            holder.f22256c.setText("");
            holder.f22256c.setVisibility(8);
        }
        holder.f22254a.setOnClickListener(new ViewOnClickListenerC7027b(position, chapter, holder));
        holder.f22259f.setOnClickListener(new ViewOnClickListenerC7028c(position, chapter, holder));
        ArrayList<Knowledge> arrayList = chapter.childList;
        if (arrayList == null || arrayList.isEmpty()) {
            holder.f22259f.setVisibility(8);
            return;
        }
        holder.f22259f.setVisibility(0);
        if (chapter.isExpanded()) {
            holder.f22259f.setImageResource(C8207R.drawable.group_expand_arrow_up);
        } else {
            holder.f22259f.setImageResource(C8207R.drawable.group_unexpand_arrow_down);
        }
    }

    /* renamed from: P */
    public void m26070P(InterfaceC7041p onItemOptionListener) {
        this.f22224k = onItemOptionListener;
    }

    /* renamed from: Q */
    public void m26071Q(InterfaceC7039n refreshStatusListener) {
        this.f22219f = refreshStatusListener;
    }

    /* renamed from: R */
    public void m26072R(boolean showDivider) {
        this.f22225l = showDivider;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f22214a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == ItemType.KNOWLEDGE_NODE.ordinal() ? new C7037l(LayoutInflater.from(this.f22215b).inflate(C8207R.layout.item_course_knowledge_node, parent, false)) : new C7038m(LayoutInflater.from(this.f22215b).inflate(C8207R.layout.item_course_knowledge_sub, parent, false));
    }

    public CourseKnowledgeAdapter(Context context, List<Knowledge> list) {
        this.f22214a = list;
        this.f22215b = context;
        if (f22212o == null) {
            f22212o = new HashMap();
        }
        this.f22220g = C33691f.m136356e(this.f22215b);
        if (f22213p == null) {
            f22213p = new HashMap();
        }
    }

    /* renamed from: C */
    public final void m26057C(Knowledge chapter, boolean save) {
        if (chapter.getShowStatus() != KnowledgeShowStatus.CAN_NOT_LOOK) {
            Account accountM97969F = AccountManager.m97946E().m97969F();
            String strM26066L = m26066L(chapter.f23564id, accountM97969F);
            if (save) {
                C22775j0.m91371j(this.f22215b, accountM97969F.getPuid() + "_knowledge_id", chapter.f23564id);
            }
            this.f22217d = -1;
            this.f22218e = "";
            if (!C26117w.m106867s(strM26066L)) {
                int i11 = 0;
                while (true) {
                    if (i11 >= this.f22214a.size()) {
                        break;
                    }
                    Knowledge knowledge = this.f22214a.get(i11);
                    if (strM26066L.equals(knowledge.f23564id)) {
                        if (knowledge.layer > 1 && knowledge.getShowStatus() != KnowledgeShowStatus.LOCK) {
                            this.f22217d = i11;
                            this.f22218e = strM26066L;
                            return;
                        }
                    } else {
                        i11++;
                    }
                }
            }
            for (int i12 = 0; i12 < this.f22214a.size(); i12++) {
                Knowledge knowledge2 = this.f22214a.get(i12);
                if (knowledge2.layer > 1 && knowledge2.getShowStatus() != KnowledgeShowStatus.LOCK) {
                    this.f22217d = i12;
                    this.f22218e = strM26066L;
                    return;
                }
            }
        }
    }

    /* renamed from: F */
    public final void m26060F(Knowledge chapter, C7038m holder) {
        for (Attachment attachment : m26063I(chapter)) {
            C7036k c7036k = f22212o.get(attachment.objectid);
            if (c7036k != null) {
                c7036k.stopDownloader();
                c7036k.setStop(true);
            }
            f22212o.remove(attachment.objectid);
            this.f22220g.m136357a(attachment.objectid);
            File file = new File(C39258a.m159707i(this.f22215b, "video", new String[0]).getDirectory(), attachment.objectid + ".mp4");
            File file2 = new File(C39258a.m159705g(this.f22215b, C39258a.f142641e, new String[0]).getDirectory(), attachment.objectid + ".mp4");
            if (file.exists()) {
                file.delete();
            }
            if (file2.exists()) {
                file2.delete();
            }
        }
        f22213p.remove(chapter.f23564id);
        holder.f22273m.setVisibility(0);
        holder.f22274n.setVisibility(8);
        holder.f22275o.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (((Knowledge) m26065K(position)).layer == 1) {
            return ItemType.KNOWLEDGE_NODE.ordinal();
        }
        return ItemType.KNOWLEDGE_SUB.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Knowledge knowledge = (Knowledge) m26065K(position);
        if (holder instanceof C7037l) {
            m26068N((C7037l) holder, knowledge, position);
        } else {
            m26069O((C7038m) holder, knowledge, position);
        }
    }
}
