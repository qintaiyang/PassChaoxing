package com.chaoxing.mobile.downloadspecial;

import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e;
import com.chaoxing.mobile.downloadcenter.p227ui.DownloadCenterFragment;
import com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import com.chaoxing.mobile.util.C22781m0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p013ah.InterfaceC0146b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.downloadspecial.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12079c extends BaseAdapter {

    /* renamed from: a */
    public final LayoutInflater f41584a;

    /* renamed from: b */
    public final C12049g f41585b;

    /* renamed from: c */
    public Activity f41586c;

    /* renamed from: d */
    public List<DownloadTask> f41587d;

    /* renamed from: e */
    public InterfaceC0146b f41588e;

    /* renamed from: f */
    public ArrayList<SwipeLeftDeleteItem> f41589f = new ArrayList<>();

    /* renamed from: g */
    public boolean f41590g = false;

    /* renamed from: h */
    public h f41591h;

    /* renamed from: i */
    public boolean f41592i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadspecial.c$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41593a;

        public a(final DownloadTask val$task) {
            this.f41593a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C12079c.this.f41588e.mo739a(v11, this.f41593a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadspecial.c$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41595a;

        public b(final DownloadTask val$task) {
            this.f41595a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C12079c.this.f41588e.mo740b(v11, this.f41595a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadspecial.c$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DownloadTask f41597a;

        public c(final DownloadTask val$task) {
            this.f41597a = val$task;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C12079c.this.f41588e.mo741c(v11, this.f41597a);
            Iterator it = C12079c.this.f41589f.iterator();
            while (it.hasNext()) {
                ((SwipeLeftDeleteItem) it.next()).m46525g(true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.c$d */
    public class d implements SwipeLeftDeleteItem.InterfaceC12066b {
        public d() {
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: a */
        public void mo729a(SwipeLeftDeleteItem layout) {
            C12079c.this.f41589f.add(layout);
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: b */
        public void mo730b(SwipeLeftDeleteItem layout) {
            Iterator it = C12079c.this.f41589f.iterator();
            while (it.hasNext()) {
                ((SwipeLeftDeleteItem) it.next()).m46525g(true);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: c */
        public void mo731c(SwipeLeftDeleteItem layout) {
            C12079c.this.f41589f.remove(layout);
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: d */
        public void mo732d(SwipeLeftDeleteItem layout) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.c$e */
    public class e implements InterfaceC12047e {

        /* renamed from: a */
        public final /* synthetic */ View f41600a;

        /* renamed from: b */
        public final /* synthetic */ DownloadTask f41601b;

        /* renamed from: c */
        public final /* synthetic */ g f41602c;

        public e(final View val$convertView, final DownloadTask val$task, final g val$holder) {
            this.f41600a = val$convertView;
            this.f41601b = val$task;
            this.f41602c = val$holder;
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: a */
        public void mo733a(String id2) {
            if (((String) this.f41600a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f41601b.setDownloadState(DownloadState.INITIALIZE);
                this.f41602c.f41612h.setMax((int) this.f41601b.getTotalSize());
                this.f41602c.f41612h.setProgress(0);
                this.f41602c.f41612h.setSecondaryProgress((int) this.f41601b.getFinishedSize());
                this.f41602c.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                this.f41602c.f41611g.setText(C12079c.this.f41586c.getString(C8207R.string.downloadres_chapterDownload_waitsomeone));
                this.f41602c.f41611g.setTextColor(Color.parseColor("#FF999999"));
                this.f41602c.f41609e.setText("0kb/s");
                if (C12079c.this.f41591h != null) {
                    C12079c.this.f41591h.mo46611a(this.f41601b);
                }
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: b */
        public void mo734b(String id2) {
            if (((String) this.f41600a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f41601b.setDownloadState(DownloadState.PAUSE);
                this.f41602c.f41612h.setMax((int) this.f41601b.getTotalSize());
                this.f41602c.f41612h.setProgress(0);
                this.f41602c.f41612h.setSecondaryProgress((int) this.f41601b.getFinishedSize());
                this.f41602c.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                this.f41602c.f41611g.setText(C12079c.this.f41586c.getString(C8207R.string.downloadres_chapterDownload_continue));
                this.f41602c.f41611g.setTextColor(Color.parseColor("#FF999999"));
                this.f41602c.f41609e.setText(C12079c.this.f41586c.getString(C8207R.string.downloadres_chapterDownload_alreadypause));
                if (C12079c.this.f41591h != null) {
                    C12079c.this.f41591h.mo46611a(this.f41601b);
                }
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: c */
        public void mo735c(String id2) {
            if (((String) this.f41600a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f41601b.setDownloadState(DownloadState.PAUSE);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: d */
        public void mo736d(long finishedSize, long totalSize, int speed, String id2) {
            if (((String) this.f41600a.getTag(C8207R.id.tag_task)).equals(id2)) {
                if (!C33960f.m137142r(C12079c.this.f41586c) && !this.f41601b.isAllowDownOnNoWifi() && C12079c.this.f41592i) {
                    C12079c.this.f41585b.m46448s(this.f41601b);
                    C6518a.m23606k(C12079c.this.f41586c, C12079c.this.f41586c.getString(C8207R.string.downloadres_chapterDownload_downloadOnNowifi)).m23623s();
                }
                this.f41601b.setDownloadState(DownloadState.DOWNLOADING);
                this.f41601b.setFinishedSize(finishedSize);
                this.f41601b.setTotalSize(totalSize);
                this.f41601b.setSpeed(speed);
                this.f41602c.f41610f.setText(C12079c.this.m46604h(finishedSize, totalSize));
                this.f41602c.f41609e.setText(speed + "kb/s");
                this.f41602c.f41612h.setMax((int) totalSize);
                this.f41602c.f41612h.setProgress((int) finishedSize);
                this.f41602c.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_common_border_blue);
                this.f41602c.f41611g.setText(C12079c.this.f41586c.getString(C8207R.string.downloadres_chapterDownload_pause));
                this.f41602c.f41611g.setTextColor(Color.parseColor("#FF0099FF"));
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: e */
        public void mo737e(String filepath, String id2) {
            if (((String) this.f41600a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f41601b.setDownloadState(DownloadState.FINISHED);
                this.f41601b.setPercent(100);
                this.f41602c.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_common_border_blue);
                this.f41602c.f41611g.setText(C12079c.this.f41586c.getString(C8207R.string.downloadres_chapterDownload_pause));
                this.f41602c.f41611g.setTextColor(Color.parseColor("#FF999999"));
                this.f41602c.f41605a.setText(C22781m0.m91388a(this.f41601b.getTotalSize()));
                this.f41602c.f41605a.setVisibility(0);
                this.f41602c.f41609e.setVisibility(8);
                MyAndFriendsSubDataFragment.m84657yc(C12079c.this.f41586c);
                DownloadCenterFragment.m46476Y9(C12079c.this.f41586c);
                C12079c.this.notifyDataSetChanged();
                if (C12079c.this.f41591h != null) {
                    C12079c.this.f41591h.mo46611a(this.f41601b);
                }
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: f */
        public void mo738f(String id2) {
            if (((String) this.f41600a.getTag(C8207R.id.tag_task)).equals(id2)) {
                this.f41601b.setDownloadState(DownloadState.FAILED);
                this.f41602c.f41612h.setMax((int) this.f41601b.getTotalSize());
                this.f41602c.f41612h.setSecondaryProgress((int) this.f41601b.getFinishedSize());
                this.f41602c.f41612h.setProgress(0);
                this.f41602c.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                this.f41602c.f41611g.setText(C12079c.this.f41586c.getString(C8207R.string.downloadres_chapterDownload_tryagain));
                this.f41602c.f41611g.setTextColor(Color.parseColor("#FF999999"));
                this.f41602c.f41609e.setText(C12079c.this.f41586c.getString(C8207R.string.downloadres_chapterDownload_alreadypause));
                C6518a.m23606k(C12079c.this.f41586c, C12079c.this.f41586c.getString(C8207R.string.downloadres_chapterDownload_networkError)).m23623s();
                if (C12079c.this.f41591h != null) {
                    C12079c.this.f41591h.mo46611a(this.f41601b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.c$g */
    public class g {

        /* renamed from: a */
        public TextView f41605a;

        /* renamed from: b */
        public ImageView f41606b;

        /* renamed from: c */
        public TextView f41607c;

        /* renamed from: d */
        public TextView f41608d;

        /* renamed from: e */
        public TextView f41609e;

        /* renamed from: f */
        public TextView f41610f;

        /* renamed from: g */
        public TextView f41611g;

        /* renamed from: h */
        public ProgressBar f41612h;

        /* renamed from: i */
        public RelativeLayout f41613i;

        /* renamed from: j */
        public TextView f41614j;

        /* renamed from: k */
        public RelativeLayout f41615k;

        /* renamed from: l */
        public String f41616l;

        public g(View itemView) {
            this.f41606b = (ImageView) itemView.findViewById(C8207R.id.img_icon);
            this.f41607c = (TextView) itemView.findViewById(C8207R.id.ivDownloaded);
            this.f41608d = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f41609e = (TextView) itemView.findViewById(C8207R.id.tvSpeed);
            this.f41610f = (TextView) itemView.findViewById(C8207R.id.tvSize);
            this.f41611g = (TextView) itemView.findViewById(C8207R.id.tvOptioin);
            this.f41612h = (ProgressBar) itemView.findViewById(C8207R.id.pbProgress);
            this.f41613i = (RelativeLayout) itemView.findViewById(C8207R.id.rlContainer);
            this.f41614j = (TextView) itemView.findViewById(C8207R.id.tvDelete);
            this.f41615k = (RelativeLayout) itemView.findViewById(C8207R.id.rlBtnContaioner);
            this.f41605a = (TextView) itemView.findViewById(C8207R.id.tvFinishSize);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.c$h */
    public interface h {
        /* renamed from: a */
        void mo46611a(DownloadTask task);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.c$f */
    public static /* synthetic */ class f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41604a;

        static {
            int[] iArr = new int[DownloadState.values().length];
            f41604a = iArr;
            try {
                iArr[DownloadState.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41604a[DownloadState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41604a[DownloadState.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41604a[DownloadState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41604a[DownloadState.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f41587d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f41587d.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        g gVar;
        DownloadTask downloadTask = this.f41587d.get(position);
        if (convertView == null) {
            convertView = this.f41584a.inflate(C8207R.layout.item_downloadcenter_chapteritem, parent, false);
            gVar = new g(convertView);
            convertView.setTag(C8207R.id.tag_view, gVar);
        } else {
            gVar = (g) convertView.getTag(C8207R.id.tag_view);
        }
        convertView.setTag(C8207R.id.tag_task, downloadTask.getId());
        m46605i(convertView, gVar, downloadTask);
        return convertView;
    }

    /* renamed from: h */
    public final String m46604h(long finishedSize, long totalSize) {
        if (finishedSize == -1 || totalSize == -1) {
            return this.f41586c.getString(C8207R.string.downloadres_chapterDownload_notKnow);
        }
        return C22781m0.m91388a(finishedSize) + "/" + C22781m0.m91388a(totalSize);
    }

    /* renamed from: j */
    public final void m46606j(View inflate) {
        ((SwipeLeftDeleteItem) inflate).setOnSwipeListener(new d());
    }

    /* renamed from: k */
    public final void m46607k(final DownloadTask task, final g holder, final View convertView) {
        this.f41585b.m46451v(task, new e(convertView, task, holder));
    }

    /* renamed from: l */
    public void m46608l(InterfaceC0146b downloadCenterListener) {
        this.f41588e = downloadCenterListener;
    }

    /* renamed from: m */
    public void m46609m(boolean needCheckNetStatus) {
        this.f41592i = needCheckNetStatus;
    }

    /* renamed from: n */
    public void m46610n(h onDownloadTaskStatusChangeListener) {
        this.f41591h = onDownloadTaskStatusChangeListener;
    }

    public C12079c(Activity activity, List<DownloadTask> list) {
        this.f41586c = activity;
        this.f41584a = LayoutInflater.from(activity);
        this.f41587d = list;
        this.f41585b = C12049g.m46431n(activity);
    }

    /* renamed from: i */
    public final void m46605i(View convertView, g holder, final DownloadTask task) {
        String title = task.getTitle();
        DownloadState downloadState = task.getDownloadState();
        long finishedSize = task.getFinishedSize();
        long totalSize = task.getTotalSize();
        int speed = task.getSpeed();
        m46606j(convertView);
        holder.f41611g.setVisibility(0);
        holder.f41607c.setVisibility(8);
        holder.f41612h.setVisibility(0);
        holder.f41612h.setProgress(0);
        holder.f41612h.setSecondaryProgress(0);
        holder.f41610f.setVisibility(0);
        holder.f41611g.setOnClickListener(null);
        holder.f41615k.setVisibility(0);
        holder.f41606b.setVisibility(8);
        holder.f41609e.setVisibility(0);
        holder.f41605a.setVisibility(8);
        holder.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
        holder.f41611g.setText(this.f41586c.getString(C8207R.string.downloadres_chapterDownload_continue));
        holder.f41611g.setTextColor(Color.parseColor("#FF999999"));
        String strM46604h = m46604h(finishedSize, totalSize);
        holder.f41608d.setText(title);
        holder.f41610f.setText(strM46604h);
        holder.f41609e.setText(speed + "k/s");
        int i11 = f.f41604a[downloadState.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 == 5) {
                            holder.f41612h.setIndeterminate(false);
                            holder.f41612h.setMax((int) totalSize);
                            holder.f41612h.setSecondaryProgress((int) finishedSize);
                            holder.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                            holder.f41611g.setText(this.f41586c.getString(C8207R.string.downloadres_chapterDownload_waitsomeone));
                            holder.f41611g.setTextColor(Color.parseColor("#FF999999"));
                            holder.f41609e.setText("0kb/s");
                        }
                    } else {
                        holder.f41605a.setText(C22781m0.m91388a(task.getTotalSize()));
                        holder.f41605a.setVisibility(0);
                        holder.f41609e.setVisibility(8);
                        holder.f41612h.setVisibility(8);
                        holder.f41611g.setVisibility(0);
                        holder.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                        holder.f41611g.setText(this.f41586c.getString(C8207R.string.downloadres_isDownloaded));
                        holder.f41611g.setTextColor(Color.parseColor("#FF999999"));
                        holder.f41607c.setVisibility(8);
                        holder.f41610f.setVisibility(8);
                    }
                } else {
                    holder.f41612h.setMax((int) task.getTotalSize());
                    holder.f41612h.setProgress((int) task.getFinishedSize());
                    holder.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_common_border_blue);
                    holder.f41611g.setText(this.f41586c.getString(C8207R.string.downloadres_chapterDownload_pause));
                    holder.f41611g.setTextColor(Color.parseColor("#FF0099FF"));
                }
            } else {
                holder.f41612h.setMax((int) task.getTotalSize());
                holder.f41612h.setSecondaryProgress((int) task.getFinishedSize());
                holder.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
                holder.f41611g.setText(this.f41586c.getString(C8207R.string.downloadres_chapterDownload_tryagain));
                holder.f41611g.setTextColor(Color.parseColor("#FF999999"));
                holder.f41610f.setText(this.f41586c.getString(C8207R.string.downloadres_chapterDownload_alreadypause));
            }
        } else {
            holder.f41612h.setMax((int) totalSize);
            holder.f41612h.setSecondaryProgress((int) finishedSize);
            holder.f41611g.setBackgroundResource(C8207R.drawable.bg_btn_downloadcenter_border_white);
            holder.f41611g.setText(this.f41586c.getString(C8207R.string.downloadres_chapterDownload_continue));
            holder.f41611g.setTextColor(Color.parseColor("#FF999999"));
            holder.f41610f.setText(this.f41586c.getString(C8207R.string.downloadres_chapterDownload_alreadypause));
        }
        m46607k(task, holder, convertView);
        if (this.f41588e != null) {
            holder.f41611g.setOnClickListener(new a(task));
            holder.f41613i.setOnClickListener(new b(task));
            holder.f41614j.setOnClickListener(new c(task));
        }
    }
}
