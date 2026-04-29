package p013ah;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bh.C2974a;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e;
import com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import com.chaoxing.mobile.util.C22781m0;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1135yv.C41774a;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ah.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0145a extends BaseAdapter {

    /* renamed from: a */
    public final LayoutInflater f445a;

    /* renamed from: b */
    public final C12049g f446b;

    /* renamed from: c */
    public Activity f447c;

    /* renamed from: d */
    public List<DownloadTask> f448d;

    /* renamed from: f */
    public int f450f;

    /* renamed from: g */
    public int f451g;

    /* renamed from: h */
    public InterfaceC0146b f452h;

    /* renamed from: j */
    public boolean f454j;

    /* renamed from: e */
    public int f449e = C25727R.drawable.ic_chaoxing_default;

    /* renamed from: i */
    public ArrayList<SwipeLeftDeleteItem> f453i = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ah.a$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ boolean f455a;

        /* renamed from: b */
        public final /* synthetic */ String f456b;

        public a(final boolean val$isLocalExit, final String val$localImgPath) {
            this.f455a = val$isLocalExit;
            this.f456b = val$localImgPath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage == null || this.f455a) {
                return;
            }
            C26119y.m106935m0(loadedImage, this.f456b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ah.a$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f459a;

        public c(final DownloadTask val$task) {
            this.f459a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C0145a.this.f452h.mo740b(v11, this.f459a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ah.a$d */
    public class d implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f461a;

        public d(final DownloadTask val$task) {
            this.f461a = val$task;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C0145a.this.f452h.mo742d(v11, this.f461a);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ah.a$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f463a;

        public e(final DownloadTask val$task) {
            this.f463a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C0145a.this.f452h.mo741c(v11, this.f463a);
            Iterator it = C0145a.this.f453i.iterator();
            while (it.hasNext()) {
                ((SwipeLeftDeleteItem) it.next()).m46525g(true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ah.a$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f465a;

        public f(final DownloadTask val$task) {
            this.f465a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C0145a.this.f452h.mo739a(v11, this.f465a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ah.a$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f467a;

        public g(final DownloadTask val$task) {
            this.f467a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C0145a.this.f452h.mo740b(v11, this.f467a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ah.a$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f469a;

        public h(final DownloadTask val$task) {
            this.f469a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C0145a.this.f452h.mo741c(v11, this.f469a);
            Iterator it = C0145a.this.f453i.iterator();
            while (it.hasNext()) {
                ((SwipeLeftDeleteItem) it.next()).m46525g(true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ah.a$i */
    public class i implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f471a;

        public i(final DownloadTask val$task) {
            this.f471a = val$task;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C0145a.this.f452h.mo742d(v11, this.f471a);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ah.a$j */
    public class j implements SwipeLeftDeleteItem.InterfaceC12066b {
        public j() {
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: a */
        public void mo729a(SwipeLeftDeleteItem layout) {
            C0145a.this.f453i.add(layout);
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: b */
        public void mo730b(SwipeLeftDeleteItem layout) {
            Iterator it = C0145a.this.f453i.iterator();
            while (it.hasNext()) {
                ((SwipeLeftDeleteItem) it.next()).m46525g(true);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: c */
        public void mo731c(SwipeLeftDeleteItem layout) {
            C0145a.this.f453i.remove(layout);
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: d */
        public void mo732d(SwipeLeftDeleteItem layout) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ah.a$k */
    public class k implements InterfaceC12047e {

        /* renamed from: a */
        public final /* synthetic */ View f474a;

        /* renamed from: b */
        public final /* synthetic */ DownloadTask f475b;

        /* renamed from: c */
        public final /* synthetic */ l f476c;

        public k(final View val$convertView, final DownloadTask val$task, final l val$holder) {
            this.f474a = val$convertView;
            this.f475b = val$task;
            this.f476c = val$holder;
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: a */
        public void mo733a(String id2) {
            if (((String) this.f474a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f475b.setDownloadState(DownloadState.INITIALIZE);
                this.f476c.f485h.setMax((int) this.f475b.getTotalSize());
                this.f476c.f485h.setProgress(0);
                this.f476c.f485h.setSecondaryProgress((int) this.f475b.getFinishedSize());
                this.f476c.f484g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                this.f476c.f484g.setText(C0145a.this.f447c.getString(C8207R.string.downloadres_chapterDownload_waitsomeone));
                this.f476c.f484g.setTextColor(Color.parseColor("#FF999999"));
                this.f476c.f482e.setText("0kb/s");
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: b */
        public void mo734b(String id2) {
            if (((String) this.f474a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f475b.setDownloadState(DownloadState.PAUSE);
                this.f476c.f485h.setMax((int) this.f475b.getTotalSize());
                this.f476c.f485h.setProgress(0);
                this.f476c.f485h.setSecondaryProgress((int) this.f475b.getFinishedSize());
                this.f476c.f484g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                this.f476c.f484g.setText(C0145a.this.f447c.getString(C8207R.string.downloadres_chapterDownload_continue));
                this.f476c.f484g.setTextColor(Color.parseColor("#FF999999"));
                this.f476c.f483f.setText(C0145a.this.f447c.getString(C8207R.string.downloadres_chapterDownload_alreadypause));
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: c */
        public void mo735c(String id2) {
            if (((String) this.f474a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f475b.setDownloadState(DownloadState.PAUSE);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: d */
        public void mo736d(long finishedSize, long totalSize, int speed, String id2) {
            if (((String) this.f474a.getTag(C8207R.id.tag_task)).equals(id2)) {
                if (!C33960f.m137142r(C0145a.this.f447c) && !this.f475b.isAllowDownOnNoWifi() && C0145a.this.f454j) {
                    C0145a.this.f446b.m46448s(this.f475b);
                    C6518a.m23606k(C0145a.this.f447c, C0145a.this.f447c.getString(C8207R.string.downloadres_chapterDownload_downloadOnNowifi)).m23623s();
                }
                this.f475b.setDownloadState(DownloadState.DOWNLOADING);
                this.f475b.setFinishedSize(finishedSize);
                this.f475b.setTotalSize(totalSize);
                this.f475b.setSpeed(speed);
                this.f476c.f483f.setText(C0145a.this.m721g(finishedSize, totalSize));
                this.f476c.f482e.setText(speed + "kb/s");
                this.f476c.f485h.setMax((int) totalSize);
                this.f476c.f485h.setProgress((int) finishedSize);
                this.f476c.f484g.setBackgroundResource(C8207R.drawable.bg_btn_common_border_blue);
                this.f476c.f484g.setText(C0145a.this.f447c.getString(C8207R.string.downloadres_chapterDownload_pause));
                this.f476c.f484g.setTextColor(Color.parseColor("#FF0099FF"));
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: e */
        public void mo737e(String filepath, String id2) {
            if (((String) this.f474a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f475b.setDownloadState(DownloadState.FINISHED);
                this.f475b.setPercent(100);
                MyAndFriendsSubDataFragment.m84657yc(C0145a.this.f447c);
                this.f476c.f488k.setVisibility(8);
                this.f476c.f478a.setText(C2974a.m4387b(this.f475b.getTotalSize()));
                this.f476c.f478a.setVisibility(0);
                C0145a.this.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: f */
        public void mo738f(String id2) {
            if (((String) this.f474a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f475b.setDownloadState(DownloadState.FAILED);
                this.f476c.f485h.setMax((int) this.f475b.getTotalSize());
                this.f476c.f485h.setSecondaryProgress((int) this.f475b.getFinishedSize());
                this.f476c.f485h.setProgress(0);
                this.f476c.f484g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                this.f476c.f484g.setText(C0145a.this.f447c.getString(C8207R.string.downloadres_chapterDownload_tryagain));
                this.f476c.f484g.setTextColor(Color.parseColor("#FF999999"));
                this.f476c.f483f.setText(C0145a.this.f447c.getString(C8207R.string.downloadres_chapterDownload_alreadypause));
                C6518a.m23606k(C0145a.this.f447c, C0145a.this.f447c.getString(C8207R.string.downloadres_chapterDownload_networkError)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ah.a$l */
    public class l {

        /* renamed from: a */
        public TextView f478a;

        /* renamed from: b */
        public ImageView f479b;

        /* renamed from: c */
        public TextView f480c;

        /* renamed from: d */
        public TextView f481d;

        /* renamed from: e */
        public TextView f482e;

        /* renamed from: f */
        public TextView f483f;

        /* renamed from: g */
        public TextView f484g;

        /* renamed from: h */
        public ProgressBar f485h;

        /* renamed from: i */
        public RelativeLayout f486i;

        /* renamed from: j */
        public TextView f487j;

        /* renamed from: k */
        public RelativeLayout f488k;

        /* renamed from: l */
        public String f489l;

        public l(View itemView) {
            this.f479b = (ImageView) itemView.findViewById(C8207R.id.img_icon);
            this.f480c = (TextView) itemView.findViewById(C8207R.id.ivDownloaded);
            this.f481d = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f482e = (TextView) itemView.findViewById(C8207R.id.tvSpeed);
            this.f483f = (TextView) itemView.findViewById(C8207R.id.tvSize);
            this.f484g = (TextView) itemView.findViewById(C8207R.id.tvOptioin);
            this.f485h = (ProgressBar) itemView.findViewById(C8207R.id.pbProgress);
            this.f486i = (RelativeLayout) itemView.findViewById(C8207R.id.rlContainer);
            this.f487j = (TextView) itemView.findViewById(C8207R.id.tvDelete);
            this.f488k = (RelativeLayout) itemView.findViewById(C8207R.id.rlBtnContaioner);
            this.f478a = (TextView) itemView.findViewById(C8207R.id.rlRightTag);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ah.a$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f458a;

        static {
            int[] iArr = new int[DownloadState.values().length];
            f458a = iArr;
            try {
                iArr[DownloadState.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f458a[DownloadState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f458a[DownloadState.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f458a[DownloadState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f458a[DownloadState.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: g */
    public final String m721g(long finishedSize, long totalSize) {
        if (finishedSize == -1 || totalSize == -1) {
            return this.f447c.getString(C8207R.string.downloadres_chapterDownload_notKnow);
        }
        return C22781m0.m91388a(finishedSize) + "/" + C22781m0.m91388a(totalSize);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<DownloadTask> list = this.f448d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f448d.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        l lVar;
        DownloadTask downloadTask = this.f448d.get(position);
        if (convertView == null) {
            convertView = this.f445a.inflate(C8207R.layout.item_downloadcenter, parent, false);
            lVar = new l(convertView);
            convertView.setTag(C8207R.id.tag_view, lVar);
        } else {
            lVar = (l) convertView.getTag(C8207R.id.tag_view);
        }
        convertView.setTag(C8207R.id.tag_task, downloadTask.getId());
        if (downloadTask.getCateId() == 0) {
            m723i(convertView, lVar, downloadTask);
            return convertView;
        }
        if (downloadTask.getCateId() == 1) {
            m722h(convertView, lVar, downloadTask);
        }
        return convertView;
    }

    /* renamed from: j */
    public final void m724j(final ImageView ivLogo, String url) {
        boolean z11;
        ivLogo.setImageResource(this.f449e);
        if (C26117w.m106867s(url)) {
            return;
        }
        String strReplace = url.replace("{WIDTH}", "" + this.f450f).replace("{HEIGHT}", "" + this.f451g);
        String strM4697f = C3030c.m4697f(strReplace);
        File file = new File(strM4697f);
        if (file.exists()) {
            strReplace = Uri.fromFile(file).toString();
            z11 = true;
        } else {
            z11 = false;
        }
        String str = strReplace;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        C25836a.m105597h().m105600d(str, ivLogo, new C41774a.b().m169020o(options).m169018m(true).m169017l(), new a(z11, strM4697f), null);
    }

    /* renamed from: k */
    public final void m725k(View inflate) {
        ((SwipeLeftDeleteItem) inflate).setOnSwipeListener(new j());
    }

    /* renamed from: l */
    public final void m726l(final DownloadTask task, final l holder, final View convertView) {
        this.f446b.m46452w(task);
        this.f446b.m46451v(task, new k(convertView, task, holder));
    }

    /* renamed from: m */
    public void m727m(InterfaceC0146b downloadCenterListener) {
        this.f452h = downloadCenterListener;
    }

    /* renamed from: n */
    public void m728n(boolean needCheckNetStatus) {
        this.f454j = needCheckNetStatus;
    }

    public C0145a(Activity activity, List<DownloadTask> list) {
        this.f447c = activity;
        this.f445a = LayoutInflater.from(activity);
        this.f448d = list;
        this.f446b = C12049g.m46431n(activity);
    }

    /* renamed from: h */
    public final void m722h(View convertView, l holder, final DownloadTask task) {
        task.getTitle();
        String thumbnail = task.getThumbnail();
        String enclosure1 = task.getEnclosure1();
        m725k(convertView);
        holder.f481d.setText(enclosure1);
        m724j(holder.f479b, thumbnail);
        holder.f485h.setVisibility(8);
        holder.f484g.setVisibility(8);
        holder.f480c.setVisibility(8);
        holder.f482e.setVisibility(8);
        holder.f479b.setVisibility(0);
        holder.f483f.setText("下载章节");
        holder.f483f.setTextSize(14.0f);
        holder.f478a.setText(C2974a.m4387b(task.getTotalSize()));
        holder.f478a.setVisibility(0);
        holder.f488k.setVisibility(8);
        if (this.f452h != null) {
            holder.f486i.setOnClickListener(new c(task));
            holder.f486i.setOnLongClickListener(new d(task));
            holder.f487j.setOnClickListener(new e(task));
        }
    }

    /* renamed from: i */
    public final void m723i(View convertView, l holder, final DownloadTask task) {
        String enclosure;
        String title = task.getTitle();
        DownloadState downloadState = task.getDownloadState();
        String thumbnail = task.getThumbnail();
        long finishedSize = task.getFinishedSize();
        long totalSize = task.getTotalSize();
        int speed = task.getSpeed();
        m725k(convertView);
        holder.f484g.setVisibility(0);
        holder.f480c.setVisibility(8);
        holder.f485h.setVisibility(0);
        holder.f485h.setProgress(0);
        holder.f485h.setSecondaryProgress(0);
        holder.f483f.setVisibility(0);
        holder.f482e.setTextSize(12.0f);
        holder.f484g.setOnClickListener(null);
        holder.f488k.setVisibility(0);
        holder.f479b.setVisibility(0);
        holder.f478a.setVisibility(8);
        String strM721g = m721g(finishedSize, totalSize);
        holder.f481d.setText(title);
        m724j(holder.f479b, thumbnail);
        holder.f483f.setText(strM721g);
        holder.f482e.setText(speed + "k/s");
        int i11 = b.f458a[downloadState.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 == 5) {
                            holder.f485h.setIndeterminate(false);
                            holder.f485h.setMax((int) totalSize);
                            holder.f485h.setSecondaryProgress((int) finishedSize);
                            holder.f484g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                            holder.f484g.setText(this.f447c.getString(C8207R.string.downloadres_chapterDownload_waitsomeone));
                            holder.f484g.setTextColor(Color.parseColor("#FF999999"));
                            holder.f482e.setText("0kb/s");
                        }
                    } else {
                        holder.f485h.setVisibility(8);
                        holder.f484g.setVisibility(8);
                        holder.f480c.setVisibility(0);
                        holder.f482e.setVisibility(8);
                        if (task.getEnclosure() == null) {
                            enclosure = "未知";
                        } else {
                            enclosure = task.getEnclosure();
                        }
                        holder.f483f.setText(enclosure);
                        holder.f488k.setVisibility(8);
                        holder.f478a.setText(C2974a.m4387b(task.getTotalSize()));
                        holder.f478a.setVisibility(0);
                    }
                } else {
                    holder.f485h.setMax((int) task.getTotalSize());
                    holder.f485h.setProgress((int) task.getFinishedSize());
                    holder.f484g.setBackgroundResource(C8207R.drawable.bg_btn_common_border_blue);
                    holder.f484g.setText(this.f447c.getString(C8207R.string.downloadres_chapterDownload_pause));
                    holder.f484g.setTextColor(Color.parseColor("#FF0099FF"));
                }
            } else {
                holder.f485h.setMax((int) task.getTotalSize());
                holder.f485h.setSecondaryProgress((int) task.getFinishedSize());
                holder.f484g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                holder.f484g.setText(this.f447c.getString(C8207R.string.downloadres_chapterDownload_tryagain));
                holder.f484g.setTextColor(Color.parseColor("#FF999999"));
                holder.f483f.setText(this.f447c.getString(C8207R.string.downloadres_chapterDownload_alreadypause));
            }
        } else {
            holder.f485h.setMax((int) totalSize);
            holder.f485h.setSecondaryProgress((int) finishedSize);
            holder.f484g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
            holder.f484g.setText(this.f447c.getString(C8207R.string.downloadres_chapterDownload_continue));
            holder.f484g.setTextColor(Color.parseColor("#FF999999"));
            holder.f483f.setText(this.f447c.getString(C8207R.string.downloadres_chapterDownload_alreadypause));
        }
        m726l(task, holder, convertView);
        if (this.f452h != null) {
            holder.f484g.setOnClickListener(new f(task));
            holder.f486i.setOnClickListener(new g(task));
            holder.f487j.setOnClickListener(new h(task));
            holder.f486i.setOnLongClickListener(new i(task));
        }
    }
}
