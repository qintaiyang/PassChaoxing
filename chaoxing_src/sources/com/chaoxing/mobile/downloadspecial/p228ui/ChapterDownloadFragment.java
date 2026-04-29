package com.chaoxing.mobile.downloadspecial.p228ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bh.C2974a;
import ch.C3192b;
import com.android.common.utils.CommonUtils;
import com.baidu.platform.comapi.map.MapController;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.document.Book;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e;
import com.chaoxing.mobile.downloadcenter.p227ui.DownloadCenterFragment;
import com.chaoxing.mobile.downloadspecial.C12080d;
import com.chaoxing.mobile.downloadspecial.ChapterDecoration;
import com.chaoxing.mobile.downloadspecial.ChapterDownloadAdapter;
import com.chaoxing.mobile.downloadspecial.bean.ChildrenBean;
import com.chaoxing.mobile.util.C22781m0;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p064cb.C3170a;
import p509d9.InterfaceC32467c;
import p516dh.C32591b;
import p584ft.C33162v;
import sa.C40040e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ChapterDownloadFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: E */
    public static final int f41622E = 0;

    /* renamed from: F */
    public static final int f41623F = 1;

    /* renamed from: G */
    public static final String f41624G = "from";

    /* renamed from: A */
    public TextView f41625A;

    /* renamed from: e */
    public Activity f41629e;

    /* renamed from: f */
    public View f41630f;

    /* renamed from: g */
    public TextView f41631g;

    /* renamed from: h */
    public RecyclerView f41632h;

    /* renamed from: i */
    public TextView f41633i;

    /* renamed from: j */
    public TextView f41634j;

    /* renamed from: k */
    public View f41635k;

    /* renamed from: l */
    public Button f41636l;

    /* renamed from: m */
    public ChapterDownloadAdapter f41637m;

    /* renamed from: n */
    public ChapterDecoration f41638n;

    /* renamed from: q */
    public C12049g f41641q;

    /* renamed from: r */
    public String f41642r;

    /* renamed from: s */
    public String f41643s;

    /* renamed from: u */
    public String f41645u;

    /* renamed from: v */
    public String f41646v;

    /* renamed from: w */
    public TextView f41647w;

    /* renamed from: y */
    public Button f41649y;

    /* renamed from: z */
    public View f41650z;

    /* renamed from: o */
    public ArrayList<ChildrenBean> f41639o = new ArrayList<>();

    /* renamed from: p */
    public ArrayList<ChildrenBean> f41640p = new ArrayList<>();

    /* renamed from: t */
    public int f41644t = 0;

    /* renamed from: x */
    public int f41648x = 0;

    /* renamed from: B */
    public boolean f41626B = false;

    /* renamed from: C */
    public BookDownloadProvider f41627C = new BookDownloadProvider();

    /* renamed from: D */
    public boolean f41628D = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.ChapterDownloadFragment$a */
    public class C12081a implements C12080d.a {
        public C12081a() {
        }

        @Override // com.chaoxing.mobile.downloadspecial.C12080d.a
        /* renamed from: a */
        public void mo46615a(ArrayList<ChildrenBean> lists, String msg) {
            if (ChapterDownloadFragment.this.isAdded()) {
                ChapterDownloadFragment.this.f41635k.setVisibility(8);
                ChapterDownloadFragment.this.m46647w9(lists);
                ChapterDownloadFragment.this.m46643s9();
                ChapterDownloadFragment.this.f41637m.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.downloadspecial.C12080d.a
        public void error(String msg) {
            C6518a.m23606k(ChapterDownloadFragment.this.f41629e, msg).m23623s();
            ChapterDownloadFragment.this.f41635k.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.downloadspecial.C12080d.a
        public void start() {
            ChapterDownloadFragment.this.f41635k.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.ChapterDownloadFragment$b */
    public class C12082b implements ChapterDownloadAdapter.InterfaceC12069c {
        public C12082b() {
        }

        @Override // com.chaoxing.mobile.downloadspecial.ChapterDownloadAdapter.InterfaceC12069c
        /* renamed from: a */
        public void mo46547a(ChildrenBean chapterItem) {
            if (ChapterDownloadFragment.this.f41648x == 0 && (chapterItem.getDownUrl() == null || chapterItem.isDownload() || TextUtils.isEmpty(chapterItem.getDownUrl()))) {
                C6518a.m23606k(ChapterDownloadFragment.this.f41629e, "此章节暂不可下载!").m23623s();
            } else {
                ChapterDownloadFragment.this.f41640p.add(chapterItem);
                ChapterDownloadFragment.this.m46643s9();
            }
        }

        @Override // com.chaoxing.mobile.downloadspecial.ChapterDownloadAdapter.InterfaceC12069c
        /* renamed from: b */
        public void mo46548b(ChildrenBean chapterItem) {
            ChapterDownloadFragment.this.f41640p.remove(chapterItem);
            ChapterDownloadFragment.this.m46643s9();
        }

        @Override // com.chaoxing.mobile.downloadspecial.ChapterDownloadAdapter.InterfaceC12069c
        /* renamed from: c */
        public void mo46549c(ChildrenBean chapterItem) {
            if (ChapterDownloadFragment.this.f41648x == 0) {
                C6518a.m23606k(ChapterDownloadFragment.this.f41629e, "此章节暂不可下载!").m23623s();
            } else if (ChapterDownloadFragment.this.f41648x == 1) {
                ChapterDownloadFragment.this.f41640p.add(chapterItem);
                ChapterDownloadFragment.this.m46643s9();
            }
        }

        @Override // com.chaoxing.mobile.downloadspecial.ChapterDownloadAdapter.InterfaceC12069c
        /* renamed from: d */
        public boolean mo46550d(ChildrenBean chapterItem) {
            return ChapterDownloadFragment.this.f41640p.contains(chapterItem);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.ChapterDownloadFragment$c */
    public class DialogInterfaceOnClickListenerC12083c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12083c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            ChapterDownloadFragment.this.m46630A9(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.ui.ChapterDownloadFragment$d */
    public class C12084d implements InterfaceC12047e {

        /* renamed from: a */
        public ChildrenBean f41654a;

        /* renamed from: b */
        public DownloadState f41655b = DownloadState.FINISHED;

        public C12084d(ChildrenBean item) {
            this.f41654a = item;
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: a */
        public void mo733a(String id2) {
            if (id2.equals(this.f41654a.getId() + "")) {
                m46651g(DownloadState.INITIALIZE);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: b */
        public void mo734b(String id2) {
            if (id2.equals(this.f41654a.getId() + "")) {
                m46651g(DownloadState.PAUSE);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: c */
        public void mo735c(String id2) {
            if (id2.equals(this.f41654a.getId() + "")) {
                m46651g(DownloadState.PAUSE);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: d */
        public void mo736d(long finishedSize, long totalSize, int speed, String id2) {
            if (id2.equals(this.f41654a.getId() + "")) {
                m46651g(DownloadState.DOWNLOADING);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: e */
        public void mo737e(String filepath, String id2) {
            DownloadTask task;
            if (id2.equals(this.f41654a.getId() + "")) {
                if (this.f41654a.getPosition() >= 0 && (task = this.f41654a.getTask()) != null) {
                    task.setDownloadState(DownloadState.FINISHED);
                    if (task.getDownloadState() != this.f41655b) {
                        this.f41655b = task.getDownloadState();
                        ChapterDownloadFragment.this.f41637m.notifyDataSetChanged();
                    }
                }
                DownloadCenterFragment.m46476Y9(ChapterDownloadFragment.this.f41629e);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: f */
        public void mo738f(String id2) {
            if (id2.equals(this.f41654a.getId() + "")) {
                m46651g(DownloadState.FAILED);
            }
        }

        /* renamed from: g */
        public final void m46651g(DownloadState initialize) {
            DownloadTask task;
            int position = this.f41654a.getPosition();
            if (position < 0 || (task = this.f41654a.getTask()) == null) {
                return;
            }
            task.setDownloadState(initialize);
            if (initialize != this.f41655b) {
                ChapterDownloadFragment.this.f41637m.notifyItemChanged(position);
                this.f41655b = initialize;
            }
        }
    }

    /* renamed from: A9 */
    public final void m46630A9(boolean allowDownloadOnNoWifi) throws InterruptedException {
        ChapterDownloadFragment chapterDownloadFragment;
        JSONException jSONException;
        this.f41628D = true;
        try {
        } catch (JSONException e11) {
            e = e11;
            chapterDownloadFragment = this;
        }
        if (TextUtils.isEmpty(this.f41642r)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(this.f41642r);
        String string = jSONObject.getString("key");
        JSONObject jSONObject2 = jSONObject.getJSONObject("content");
        String string2 = jSONObject2.getString("logopath");
        long j11 = jSONObject.getLong("packageSize");
        String string3 = jSONObject.getString("downUrl");
        String strM46633D9 = m46633D9(string);
        this.f41643s = jSONObject2.getString("appname");
        String string4 = jSONObject2.getJSONObject("otherConfig").getString("author");
        if (m46619K9()) {
            try {
                if (m46635F9()) {
                    m46650z9(string2, j11, strM46633D9, allowDownloadOnNoWifi);
                } else {
                    m46631B9(string2, string3, strM46633D9, string4, allowDownloadOnNoWifi);
                }
                chapterDownloadFragment = this;
            } catch (JSONException e12) {
                jSONException = e12;
                chapterDownloadFragment = this;
                jSONException.printStackTrace();
                chapterDownloadFragment.f41628D = false;
            }
        } else {
            chapterDownloadFragment = this;
            try {
                chapterDownloadFragment.m46650z9(string2, j11, strM46633D9, allowDownloadOnNoWifi);
            } catch (JSONException e13) {
                e = e13;
                jSONException = e;
                jSONException.printStackTrace();
                chapterDownloadFragment.f41628D = false;
            }
        }
        chapterDownloadFragment.f41628D = false;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: z9 */
    public final void m46650z9(String logoPath, long packageSize, String id2, boolean allowDownloadOnNoWifi) throws InterruptedException {
        int i11 = 0;
        while (i11 < this.f41640p.size()) {
            ChildrenBean childrenBean = this.f41640p.get(i11);
            if (childrenBean.getTask() == null && !childrenBean.isDownload()) {
                DownloadTask downloadTask = new DownloadTask(childrenBean.getId() + "", childrenBean.getDownUrl(), C12046d.m46426a(getContext()).getDirectory().getAbsolutePath(), childrenBean.getId() + ".zip", childrenBean.getName(), logoPath, id2, this.f41643s, 1);
                childrenBean.setTask(downloadTask);
                childrenBean.setDownload(true);
                m46638O9(childrenBean.getId());
                downloadTask.setContent(this.f41642r);
                this.f41640p.remove(i11);
                int i12 = i11 - 1;
                if (this.f41648x == 0) {
                    this.f41644t++;
                }
                try {
                } catch (Exception e11) {
                    C6518a.m23606k(this.f41629e, "下载链接异常！！").m23623s();
                    e11.printStackTrace();
                }
                if (m46644t9(packageSize)) {
                    return;
                }
                this.f41641q.m46453x(downloadTask);
                i11 = i12;
            }
            i11++;
        }
        if (m46619K9()) {
            C32591b.m132518l(this.f41629e).m132520g(C32591b.m132517i(this.f41645u, null, 1));
            this.f41626B = true;
        }
        Book bookM162768v = C40040e.m162768v(this.f41642r);
        if (bookM162768v == null) {
            return;
        }
        if (allowDownloadOnNoWifi) {
            C3170a.m5386c().m5387a(bookM162768v.ssid);
        }
        bookM162768v.book_source = 13;
        bookM162768v.completed = 1;
        C6619i c6619i = new C6619i(getActivity());
        if (!c6619i.isExist(bookM162768v.ssid)) {
            c6619i.insert(bookM162768v);
        }
        this.f41627C.m25056u(getActivity(), String.valueOf(bookM162768v.ssid), bookM162768v.cover, C33162v.m134756v(getContext(), bookM162768v));
        this.f41637m.notifyDataSetChanged();
        m46622R9();
    }

    /* renamed from: I9 */
    private void m46617I9() {
        this.f41636l.setOnClickListener(this);
        this.f41633i.setOnClickListener(this);
        this.f41650z.setOnClickListener(this);
        this.f41637m.m46545t(new C12082b());
    }

    /* renamed from: J9 */
    private void m46618J9() {
        this.f41636l = (Button) this.f41630f.findViewById(C8207R.id.btnLeft);
        this.f41631g = (TextView) this.f41630f.findViewById(C8207R.id.tvTitle);
        this.f41632h = (RecyclerView) this.f41630f.findViewById(C8207R.id.listView);
        this.f41634j = (TextView) this.f41630f.findViewById(C8207R.id.tvDownload);
        this.f41635k = this.f41630f.findViewById(C8207R.id.vsWait);
        TextView textView = (TextView) this.f41630f.findViewById(C8207R.id.btnLeft2);
        this.f41633i = textView;
        textView.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        this.f41633i.setVisibility(0);
        this.f41650z = this.f41630f.findViewById(C8207R.id.edit_container);
        this.f41649y = (Button) this.f41630f.findViewById(C8207R.id.btnRight);
        this.f41625A = (TextView) this.f41630f.findViewById(C8207R.id.tvSize);
        this.f41649y.setOnClickListener(this);
        m46643s9();
    }

    /* renamed from: K9 */
    private boolean m46619K9() {
        return this.f41640p.size() == this.f41639o.size() - this.f41644t;
    }

    /* renamed from: L9 */
    public static ChapterDownloadFragment m46620L9(Bundle bundle) {
        ChapterDownloadFragment chapterDownloadFragment = new ChapterDownloadFragment();
        chapterDownloadFragment.setArguments(bundle);
        return chapterDownloadFragment;
    }

    /* renamed from: R9 */
    private void m46622R9() {
        Intent intent = new Intent(this.f41629e, (Class<?>) BookShelf.class);
        intent.putExtra("title", getString(C8207R.string.downloadcenter_bookmark));
        startActivity(intent);
        Activity activity = this.f41629e;
        C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_addtodownloadcneterforchapter)).m23623s();
    }

    /* renamed from: B9 */
    public final void m46631B9(String logoPath, String downUrl, String id2, String mAuthor, boolean allowDownloadOnNoWifi) {
        try {
            Book bookM162768v = C40040e.m162768v(this.f41642r);
            if (bookM162768v == null) {
                return;
            }
            C3170a.m5386c().m5387a(bookM162768v.ssid);
            bookM162768v.book_source = 12;
            this.f41627C.m25044i(bookM162768v, new C6619i(getActivity()));
            this.f41627C.m25056u(getActivity(), String.valueOf(bookM162768v.ssid), bookM162768v.cover, C33162v.m134756v(getContext(), bookM162768v));
            this.f41626B = true;
            m46622R9();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: C9 */
    public void m46632C9() {
        if (this.f41648x == 0 && TextUtils.isEmpty(this.f41642r)) {
            return;
        }
        C12080d c12080d = new C12080d(C21883s.m87213q2(this.f41645u));
        c12080d.m46614w(new C12081a());
        c12080d.m106456f(new Void[0]);
    }

    /* renamed from: D9 */
    public final String m46633D9(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: E9 */
    public final void m46634E9() {
        if (this.f41640p.isEmpty()) {
            return;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("list", this.f41640p);
        bundle.putString(C3192b.f3927f, this.f41645u);
        bundle.putString(MapController.ITEM_LAYER_TAG, this.f41646v);
        intent.putExtras(bundle);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    /* renamed from: F9 */
    public final boolean m46635F9() {
        Iterator<ChildrenBean> it = this.f41639o.iterator();
        while (it.hasNext()) {
            if (it.next().isDownload()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: M9 */
    public final void m46637M9() {
        ArrayList<ChildrenBean> arrayList = this.f41639o;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f41637m.notifyDataSetChanged();
        for (int i11 = 0; i11 < this.f41639o.size(); i11++) {
            ChildrenBean childrenBean = this.f41639o.get(i11);
            DownloadTask task = childrenBean.getTask();
            if (task != null && task.getDownloadState() != DownloadState.FINISHED) {
                this.f41641q.m46432a(task);
                this.f41641q.m46451v(task, new C12084d(childrenBean));
            }
        }
    }

    /* renamed from: O9 */
    public final void m46638O9(int id2) {
        Iterator<ChildrenBean> it = this.f41639o.iterator();
        while (it.hasNext()) {
            ChildrenBean next = it.next();
            if (next.getId() == id2) {
                next.setDownload(true);
                return;
            }
        }
    }

    /* renamed from: Q9 */
    public final void m46640Q9() {
        Iterator<ChildrenBean> it = this.f41640p.iterator();
        long packSize = 0;
        while (it.hasNext()) {
            ChildrenBean next = it.next();
            if (!next.isDownload()) {
                packSize += next.getPackSize();
            }
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f41629e);
        customerDialog.m24858C(String.format(getString(C8207R.string.comment_no_wifi_message), C2974a.m4387b(packSize)));
        customerDialog.m24867L(C8207R.string.comment_continue, new DialogInterfaceOnClickListenerC12083c()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("result", this.f41626B);
        this.f41629e.setResult(-1, intent);
        this.f41629e.finish();
        return true;
    }

    /* renamed from: q9 */
    public void m46641q9() {
        if (this.f41640p.isEmpty()) {
            this.f41649y.setText(getString(C8207R.string.comment_sure));
            this.f41649y.setTextColor(getResources().getColor(C8207R.color.gray_color));
            return;
        }
        this.f41649y.setText(getString(C8207R.string.comment_sure) + "(" + this.f41640p.size() + ")");
        this.f41649y.setTextColor(getResources().getColor(C8207R.color.normal_blue));
    }

    /* renamed from: r9 */
    public final void m46642r9() {
        Iterator<ChildrenBean> it = this.f41640p.iterator();
        long packSize = 0;
        while (it.hasNext()) {
            packSize += it.next().getPackSize();
        }
        if (packSize == 0) {
            this.f41634j.setTextColor(this.f41629e.getResources().getColor(C8207R.color.gray_color));
            this.f41625A.setVisibility(8);
            this.f41650z.setBackgroundColor(Color.parseColor("#F9F9F9"));
            this.f41650z.setClickable(false);
            this.f41634j.setText(getString(C8207R.string.comment_ok));
            return;
        }
        this.f41634j.setTextColor(-1);
        this.f41625A.setVisibility(0);
        this.f41650z.setBackgroundColor(getResources().getColor(C8207R.color.normal_blue));
        this.f41650z.setClickable(true);
        String strM4387b = C2974a.m4387b(packSize);
        this.f41625A.setText("(" + strM4387b + ")");
    }

    /* renamed from: s9 */
    public final void m46643s9() {
        if (this.f41640p.size() != this.f41639o.size() - this.f41644t || this.f41640p.size() == 0) {
            this.f41633i.setText(this.f41629e.getString(C8207R.string.downloadres_selectAll));
        } else {
            this.f41633i.setText(this.f41629e.getString(C8207R.string.downloadres_cancle_selectAll));
        }
        int i11 = this.f41648x;
        if (i11 == 1) {
            m46641q9();
        } else if (i11 == 0) {
            m46642r9();
        }
    }

    /* renamed from: u9 */
    public final void m46645u9() throws InterruptedException {
        if (C33960f.m137142r(this.f41629e)) {
            m46630A9(false);
            return;
        }
        if (!C33960f.m137136l(this.f41629e)) {
            Activity activity = this.f41629e;
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_Network_connection_exception)).m23623s();
            return;
        }
        Iterator<ChildrenBean> it = this.f41640p.iterator();
        long packSize = 0;
        while (it.hasNext()) {
            packSize += it.next().getPackSize();
        }
        if (packSize > C28841g.f108546e) {
            m46640Q9();
        } else {
            m46630A9(true);
        }
    }

    /* renamed from: w9 */
    public void m46647w9(ArrayList<ChildrenBean> lists) {
        List<DownloadTask> listM46438h;
        String str = this.f41645u;
        if (str != null) {
            listM46438h = this.f41641q.m46445p(str);
            m46636H9(listM46438h);
        } else {
            listM46438h = this.f41641q.m46438h();
        }
        if (listM46438h == null) {
            return;
        }
        Iterator<ChildrenBean> it = lists.iterator();
        while (it.hasNext()) {
            m46646v9(it.next(), listM46438h);
        }
        m46637M9();
    }

    /* renamed from: x9 */
    public final void m46648x9() {
        try {
            if (TextUtils.isEmpty(this.f41642r)) {
                return;
            }
            this.f41645u = m46633D9(new JSONObject(this.f41642r).getString("key"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y9 */
    public final void m46649y9(Bundle argument) {
        this.f41645u = argument.getString(C3192b.f3927f);
        this.f41646v = argument.getString(MapController.ITEM_LAYER_TAG);
    }

    /* renamed from: G9 */
    private void m46616G9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.f41642r = arguments.getString("value");
        int i11 = arguments.getInt("from", 0);
        this.f41648x = i11;
        if (i11 == 0) {
            m46648x9();
            this.f41650z.setVisibility(0);
            this.f41649y.setVisibility(8);
            this.f41631g.setText(this.f41629e.getString(C8207R.string.downloadres_chapterDownload_title));
        } else if (i11 == 1) {
            this.f41649y.setVisibility(0);
            this.f41650z.setVisibility(8);
            this.f41649y.setVisibility(0);
            this.f41649y.setText(getString(C8207R.string.comment_done));
            this.f41649y.setTextColor(getResources().getColor(C8207R.color.gray_color));
            m46649y9(arguments);
            String string = arguments.getString("title");
            if (TextUtils.isEmpty(string)) {
                string = getString(C8207R.string.downloadres_chapterdownload_selectres_title);
            }
            this.f41631g.setText(string);
        }
        this.f41632h.setLayoutManager(new LinearLayoutManager(this.f41629e));
        ChapterDecoration chapterDecoration = new ChapterDecoration();
        this.f41638n = chapterDecoration;
        chapterDecoration.m46537a(this.f41629e.getResources().getColor(C8207R.color.gray_color));
        this.f41638n.m46538b(1);
        this.f41632h.addItemDecoration(this.f41638n);
        ChapterDownloadAdapter chapterDownloadAdapter = new ChapterDownloadAdapter(this.f41629e, this.f41639o);
        this.f41637m = chapterDownloadAdapter;
        this.f41632h.setAdapter(chapterDownloadAdapter);
        if (this.f41648x == 1) {
            this.f41637m.m46546u(true);
        }
        this.f41627C.m25063c(this.f41629e);
        m46632C9();
        m46643s9();
    }

    /* renamed from: N9 */
    private void m46621N9() {
        if (m46619K9()) {
            this.f41640p.clear();
        } else {
            this.f41640p.clear();
            Iterator<ChildrenBean> it = this.f41639o.iterator();
            while (it.hasNext()) {
                ChildrenBean next = it.next();
                int i11 = this.f41648x;
                if (i11 == 1) {
                    if (next.getLayer() != 1) {
                        this.f41640p.add(next);
                    }
                } else if (i11 == 0 && next.getDownUrl() != null && !next.isDownload() && !TextUtils.isEmpty(next.getDownUrl())) {
                    this.f41640p.add(next);
                }
            }
        }
        m46643s9();
        this.f41637m.notifyDataSetChanged();
    }

    /* renamed from: H9 */
    public final void m46636H9(List<DownloadTask> downloadtask) {
        for (DownloadTask downloadTask : downloadtask) {
            DownloadState downloadState = downloadTask.getDownloadState();
            DownloadState downloadState2 = DownloadState.FINISHED;
            if (downloadState != downloadState2 && downloadTask.getTotalSize() > 0 && downloadTask.getTotalSize() == downloadTask.getFinishedSize()) {
                downloadTask.setDownloadState(downloadState2);
            }
        }
    }

    /* renamed from: P9 */
    public final void m46639P9(long fileSize) {
        if (isAdded()) {
            String strM4387b = C2974a.m4387b(fileSize);
            CustomerDialog customerDialog = new CustomerDialog(this.f41629e);
            customerDialog.m24858C("当前专题包大小为" + strM4387b + ",由于手机存储空间不足导致无法下载，请前去清理!");
            customerDialog.m24869N(this.f41629e.getString(C8207R.string.dialog_btn_add_group_cancel), null).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f41629e = activity;
        this.f41641q = C12049g.m46431n(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws InterruptedException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            this.f41629e.finish();
        } else if (id2 == C8207R.id.btnLeft2) {
            m46621N9();
        } else if (id2 == C8207R.id.edit_container) {
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                if (this.f41628D) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                m46645u9();
            }
        } else if (id2 == C8207R.id.btnRight) {
            m46634E9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_downloadchapter, container, false);
        this.f41630f = viewInflate;
        ViewGroup viewGroup = (ViewGroup) viewInflate.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f41630f);
        }
        m46618J9();
        m46616G9();
        m46617I9();
        View view = this.f41630f;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f41648x == 0) {
            m46637M9();
            m46643s9();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: t9 */
    public final boolean m46644t9(long fileSize) {
        long jM91389b = C22781m0.m91389b(getContext());
        if (jM91389b != -1 && fileSize != -1 && fileSize > jM91389b) {
            m46639P9(fileSize);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d A[ORIG_RETURN, RETURN] */
    /* renamed from: v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m46646v9(ChildrenBean bean, List<DownloadTask> downloadtask) {
        boolean z11;
        boolean z12;
        List<ChildrenBean> children;
        Iterator<DownloadTask> it = downloadtask.iterator();
        while (true) {
            z11 = false;
            if (it.hasNext()) {
                DownloadTask next = it.next();
                if (next.getId().equals(String.valueOf(bean.getId()))) {
                    bean.setDownload(true);
                    bean.setTask(next);
                    if (this.f41648x == 0) {
                        this.f41644t++;
                    }
                    z12 = false;
                }
            } else {
                z12 = true;
                break;
            }
        }
        int i11 = this.f41648x;
        if (i11 == 0) {
            if (bean.getDownUrl() == null || TextUtils.isEmpty(bean.getDownUrl())) {
                this.f41644t++;
            }
            bean.setPosition(this.f41639o.size());
            if (z11) {
                this.f41640p.add(bean);
            }
            this.f41639o.add(bean);
            children = bean.getChildren();
            if (children == null) {
                Iterator<ChildrenBean> it2 = children.iterator();
                while (it2.hasNext()) {
                    m46646v9(it2.next(), downloadtask);
                }
                return;
            }
            return;
        }
        if (i11 == 1 && bean.getLayer() == 1) {
            this.f41644t++;
        }
        z11 = z12;
        bean.setPosition(this.f41639o.size());
        if (z11) {
        }
        this.f41639o.add(bean);
        children = bean.getChildren();
        if (children == null) {
        }
    }
}
