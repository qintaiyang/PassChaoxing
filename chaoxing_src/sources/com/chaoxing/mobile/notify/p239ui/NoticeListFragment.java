package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteException;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.C19064d;
import com.chaoxing.mobile.notify.C19066f;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.InterfaceC19020b;
import com.chaoxing.mobile.notify.IssuingArray;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.bean.NoticeFolderOperInfo;
import com.chaoxing.mobile.notify.bean.NoticeOperInfo;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.persistence.C19075a;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.notify.widget.C19726b;
import com.chaoxing.mobile.notify.widget.C19728d;
import com.chaoxing.mobile.notify.widget.NoticeDraftsHeader;
import com.chaoxing.mobile.notify.widget.NoticeListMySendHeader;
import com.chaoxing.mobile.notify.widget.NoticeSyncHeader;
import com.chaoxing.mobile.notify.widget.NoticeToBeSendHeader;
import com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem;
import com.chaoxing.mobile.notify.widget.ViewNoticeItem;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.AutoSizeTextView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.taobao.accs.common.Constants;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import e20.InterfaceC32703g;
import hk.C33655d;
import hk.C33656e;
import hk.C33658g;
import hk.C33659h;
import hk.C33660i;
import hk.C33662k;
import hk.C33665n;
import hk.C33668q;
import i20.InterfaceC33815h;
import ie.C33960f;
import ie.C33961g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p047bk.C2986a;
import p065ce.C3185a;
import p1063wv.C41243d;
import p624he.C33627c;
import p658ik.C33979a;
import p658ik.C33981c;
import p658ik.C33982d;
import p658ik.C33985g;
import p658ik.C33986h;
import p658ik.C33987i;
import p658ik.C33988j;
import p658ik.C33989k;
import p658ik.C33990l;
import p658ik.C33991m;
import p658ik.C33992n;
import p688jk.C35157c;
import p816oj.C38152b;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeListFragment extends BaseSearchFragment implements View.OnClickListener, ViewNoticeItem.InterfaceC19711h, ViewNoticeFolderItem.InterfaceC19703e {

    /* renamed from: A1 */
    public static final int f70566A1 = 26;

    /* renamed from: B1 */
    public static final int f70567B1 = 27;

    /* renamed from: C1 */
    public static final int f70568C1 = 28;

    /* renamed from: D1 */
    public static final int f70569D1 = 29;

    /* renamed from: E1 */
    public static final int f70570E1 = 30;

    /* renamed from: F1 */
    public static final int f70571F1 = 31;

    /* renamed from: G1 */
    public static final int f70572G1 = 32;

    /* renamed from: H1 */
    public static int f70573H1 = 20;

    /* renamed from: t1 */
    public static final String f70574t1 = "NoticeListFragment";

    /* renamed from: u1 */
    public static final int f70575u1 = 20;

    /* renamed from: v1 */
    public static final int f70576v1 = 21;

    /* renamed from: w1 */
    public static final int f70577w1 = 22;

    /* renamed from: x1 */
    public static final int f70578x1 = 23;

    /* renamed from: y1 */
    public static final int f70579y1 = 24;

    /* renamed from: z1 */
    public static final int f70580z1 = 25;

    /* renamed from: A */
    public C19728d f70581A;

    /* renamed from: B */
    public CustomerDialog f70582B;

    /* renamed from: C */
    public NoticeSyncHeader f70583C;

    /* renamed from: C0 */
    public int f70584C0;

    /* renamed from: D */
    public NoticeDraftsHeader f70585D;

    /* renamed from: E */
    public NoticeDraftsHeader f70586E;

    /* renamed from: F */
    public NoticeDraftsHeader f70587F;

    /* renamed from: G */
    public NoticeListMySendHeader f70588G;

    /* renamed from: H */
    public NoticeToBeSendHeader f70589H;

    /* renamed from: I */
    public C33658g f70590I;

    /* renamed from: J */
    public C33655d f70591J;

    /* renamed from: K */
    public C33659h f70592K;

    /* renamed from: L */
    public C33660i f70593L;

    /* renamed from: M */
    public C33656e f70594M;

    /* renamed from: N */
    public C19073m f70595N;

    /* renamed from: O */
    public NoticeViewModel f70596O;

    /* renamed from: S */
    public String f70601S;

    /* renamed from: T */
    public int f70602T;

    /* renamed from: U */
    public String f70603U;

    /* renamed from: V0 */
    public boolean f70605V0;

    /* renamed from: W0 */
    public boolean f70607W0;

    /* renamed from: X */
    public int f70608X;

    /* renamed from: X0 */
    public int f70609X0;

    /* renamed from: Y */
    public int f70610Y;

    /* renamed from: Z */
    public String f70612Z;

    /* renamed from: a0 */
    public int f70614a0;

    /* renamed from: b0 */
    public String f70616b0;

    /* renamed from: c0 */
    public String f70618c0;

    /* renamed from: d1 */
    public String f70620d1;

    /* renamed from: e1 */
    public Group f70621e1;

    /* renamed from: h */
    public FragmentActivity f70624h;

    /* renamed from: h1 */
    public Course f70625h1;

    /* renamed from: i */
    public C8814z2 f70626i;

    /* renamed from: i1 */
    public int f70627i1;

    /* renamed from: j1 */
    public int f70629j1;

    /* renamed from: k */
    public SwipeRecyclerView f70630k;

    /* renamed from: k1 */
    public int f70631k1;

    /* renamed from: l */
    public NoticeListNewAdapter f70632l;

    /* renamed from: m */
    public SmartRefreshLayout f70634m;

    /* renamed from: n */
    public LoadMoreFooter f70636n;

    /* renamed from: o */
    public View f70638o;

    /* renamed from: p */
    public TextView f70640p;

    /* renamed from: q */
    public View f70642q;

    /* renamed from: r */
    public AutoSizeTextView f70644r;

    /* renamed from: r1 */
    public boolean f70645r1;

    /* renamed from: s */
    public View f70646s;

    /* renamed from: t */
    public Button f70648t;

    /* renamed from: u */
    public Button f70649u;

    /* renamed from: v */
    public View f70650v;

    /* renamed from: w */
    public View f70651w;

    /* renamed from: x */
    public NoDataTipView f70652x;

    /* renamed from: y */
    public View f70653y;

    /* renamed from: z */
    public RelativeLayout f70654z;

    /* renamed from: j */
    public Handler f70628j = new Handler();

    /* renamed from: P */
    public Executor f70597P = C10881c.m41487g();

    /* renamed from: Q */
    public Executor f70599Q = C10881c.m41487g();

    /* renamed from: R */
    public List<Parcelable> f70600R = new ArrayList();

    /* renamed from: V */
    public int f70604V = 0;

    /* renamed from: W */
    public boolean f70606W = false;

    /* renamed from: P0 */
    public int f70598P0 = 0;

    /* renamed from: Y0 */
    public int f70611Y0 = 0;

    /* renamed from: Z0 */
    public int f70613Z0 = 0;

    /* renamed from: a1 */
    public long f70615a1 = 0;

    /* renamed from: b1 */
    public int f70617b1 = 0;

    /* renamed from: c1 */
    public int f70619c1 = 0;

    /* renamed from: f1 */
    public NoticeInfo f70622f1 = null;

    /* renamed from: g1 */
    public int f70623g1 = 0;

    /* renamed from: l1 */
    public int f70633l1 = 0;

    /* renamed from: m1 */
    public final SwipeRecyclerView.InterfaceC32249g f70635m1 = new C19287c();

    /* renamed from: n1 */
    public boolean f70637n1 = false;

    /* renamed from: o1 */
    public final InterfaceC37626h f70639o1 = new C19290d();

    /* renamed from: p1 */
    public final InterfaceC37623e f70641p1 = new C19293e();

    /* renamed from: q1 */
    public C19728d.h f70643q1 = new C19330r();

    /* renamed from: s1 */
    public InterfaceC24057a f70647s1 = new C19313k1();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$a */
    public class C19281a implements InterfaceC37622d {
        public C19281a() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int adapterPosition) {
            if (NoticeListFragment.this.f70608X == C10883e.f36826J || NoticeListFragment.this.f70625h1 != null || NoticeListFragment.this.f70608X == C10883e.f36861j || NoticeListFragment.this.f70617b1 == 5) {
                return;
            }
            Object obj = NoticeListFragment.this.f70600R.get(adapterPosition);
            NoticeListFragment noticeListFragment = NoticeListFragment.this;
            noticeListFragment.f70631k1 = noticeListFragment.m76092Db(view);
            NoticeListFragment.this.f70629j1 = adapterPosition;
            C6335d.m22919d().m23008u().mo22909i(NoticeListFragment.f70574t1, "mScrollOffset = " + NoticeListFragment.this.f70631k1 + ";mLongClickDataIndex = " + NoticeListFragment.this.f70629j1);
            boolean z11 = obj instanceof NoticeInfo;
            if (z11 || (obj instanceof Folders)) {
                NoticeListFragment.this.m76119kb(z11 ? ((NoticeInfo) obj).getId() : 0, obj instanceof Folders ? ((Folders) obj).getId() : 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$a0 */
    public class RunnableC19282a0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19282a0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeListFragment.this.f70632l.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$a1 */
    public class C19283a1 implements Observer<C32518b<TDataList<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f70656a;

        public C19283a1(final boolean val$reload) {
            this.f70656a = val$reload;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<NoticeInfo>> response) throws Resources.NotFoundException {
            TList<NoticeInfo> data;
            if (response.m132376g()) {
                NoticeListFragment.this.f70634m.mo121849V();
                NoticeListFragment.this.f70650v.setVisibility(8);
                TDataList<NoticeInfo> tDataList = response.f125855c;
                if (tDataList != null && tDataList.getResult() == 1 && (data = tDataList.getData()) != null) {
                    String lastValue = data.getLastValue();
                    if (C26117w.m106867s(lastValue)) {
                        NoticeListFragment.this.f70618c0 = lastValue;
                    }
                    if (this.f70656a) {
                        NoticeListFragment.this.f70600R = new ArrayList();
                        NoticeListFragment.this.f70632l.m76184r(NoticeListFragment.this.f70600R);
                    }
                    List<NoticeInfo> list = data.getList();
                    if (list != null && list.size() >= 20) {
                        NoticeListFragment.this.f70636n.mo31685g(false, true);
                    } else {
                        NoticeListFragment.this.f70636n.mo31685g(false, false);
                    }
                    if (list != null) {
                        NoticeListFragment.this.f70600R.addAll(list);
                    }
                    if (NoticeListFragment.this.f70600R.isEmpty()) {
                        NoticeListFragment.this.m76136sc();
                        NoticeListFragment.this.f70636n.mo31685g(false, false);
                        NoticeListFragment.this.f70632l.notifyDataSetChanged();
                        return;
                    } else {
                        NoticeListFragment.this.f70632l.notifyDataSetChanged();
                        NoticeListFragment.this.f70637n1 = false;
                        return;
                    }
                }
                return;
            }
            if (response.m132373d()) {
                NoticeListFragment.this.f70634m.mo121849V();
                NoticeListFragment.this.f70650v.setVisibility(8);
            } else if (response.m132375f()) {
                NoticeListFragment.this.f70650v.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$b */
    public class C19284b implements InterfaceC37621c {
        public C19284b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            NoticeListFragment noticeListFragment = NoticeListFragment.this;
            noticeListFragment.f70623g1 = noticeListFragment.f70633l1;
            if (NoticeListFragment.this.f70605V0) {
                C24204b.m98690L();
            } else if (NoticeListFragment.this.f70604V == 1) {
                C24204b.m98698T();
            } else if (NoticeListFragment.this.f70604V == 3) {
                C24204b.m98744y();
            }
            if (CommonUtils.isFastClick(500L)) {
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(NoticeListFragment.f70574t1, "mRecycleView onItemClick...");
            NoticeListFragment.this.m31678w8();
            Object obj = NoticeListFragment.this.f70600R.get(adapterPosition);
            if (!(obj instanceof NoticeInfo)) {
                if (!(obj instanceof Folders)) {
                    C6335d.m22919d().m23008u().mo22907e(NoticeListFragment.f70574t1, "onItemClick = object error = " + obj);
                    return;
                }
                if ((NoticeListFragment.this.f70624h instanceof InterfaceC2923f) && (NoticeListFragment.this.f70624h instanceof InterfaceC2922e)) {
                    C19064d.m74961a().m74964d(1);
                    Folders folders = (Folders) obj;
                    Bundle bundle = new Bundle();
                    bundle.putString("folderName", folders.getFolderName());
                    bundle.putInt("folderId", folders.getId());
                    bundle.putInt(C33662k.f128578o, folders.getSendFolder());
                    ((InterfaceC2923f) NoticeListFragment.this.f70624h).mo4108a1().m22179j9(NoticeListFragment.m76026Wb(bundle));
                    return;
                }
                if (!(NoticeListFragment.this.f70624h instanceof NoticeListActivity)) {
                    C6335d.m22919d().m23008u().mo22907e(NoticeListFragment.f70574t1, "onItemClick = Folders error");
                    return;
                }
                C19064d.m74961a().m74964d(1);
                Folders folders2 = (Folders) obj;
                Intent intent = new Intent(NoticeListFragment.this.f70624h, (Class<?>) NoticeListActivity.class);
                Bundle bundle2 = new Bundle();
                bundle2.putString("folderName", folders2.getFolderName());
                bundle2.putInt("folderId", folders2.getId());
                bundle2.putInt(C33662k.f128578o, folders2.getSendFolder());
                intent.putExtras(bundle2);
                NoticeListFragment.this.f70624h.startActivityForResult(intent, 30);
                return;
            }
            NoticeInfo noticeInfo = (NoticeInfo) obj;
            if (noticeInfo.getSourceType() == 3) {
                return;
            }
            if (NoticeListFragment.this.f70613Z0 != 1) {
                NoticeListFragment.this.m76107Yb(noticeInfo, adapterPosition);
                return;
            }
            if (noticeInfo.getFoldId() <= 0 || !((noticeInfo.getFoldTag() == 0 || NoticeListFragment.this.f70604V == 4) && noticeInfo.getSendTag() == 0)) {
                NoticeListFragment.this.m76107Yb(noticeInfo, adapterPosition);
                return;
            }
            if (NoticeListFragment.this.f70604V == 5) {
                NoticeListFragment.this.m76107Yb(noticeInfo, adapterPosition);
                FragmentActivity fragmentActivity = NoticeListFragment.this.f70624h;
                FragmentActivity unused = NoticeListFragment.this.f70624h;
                fragmentActivity.setResult(-1);
                return;
            }
            List<NoticeInfo> listM136137p = noticeInfo.getFolderId() != 0 ? NoticeListFragment.this.f70592K.m136137p(noticeInfo.getFoldId(), noticeInfo.getFolderId()) : NoticeListFragment.this.f70592K.m136123h0(noticeInfo.getFoldId());
            if (C33960f.m137131g(listM136137p)) {
                NoticeListFragment.this.m76107Yb(noticeInfo, adapterPosition);
                return;
            }
            if (listM136137p.size() <= 1) {
                if (listM136137p.size() == 1) {
                    NoticeListFragment.this.m76107Yb(noticeInfo, adapterPosition);
                    return;
                }
                return;
            }
            Intent intent2 = new Intent(NoticeListFragment.this.f70624h, (Class<?>) NoticeListActivity.class);
            Bundle bundle3 = new Bundle();
            bundle3.putInt("notice_type", 5);
            bundle3.putLong("foldId", noticeInfo.getFoldId());
            bundle3.putInt("folderId", noticeInfo.getFolderId());
            bundle3.putInt("notice_fold_mode_show", 5);
            intent2.putExtras(bundle3);
            NoticeListFragment.this.startActivityForResult(intent2, 31);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$b0 */
    public class RunnableC19285b0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19285b0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeListFragment.this.f70632l.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$b1 */
    public class C19286b1 implements InterfaceC40499d<List<Parcelable>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f70659a;

        public C19286b1(final boolean val$reload) {
            this.f70659a = val$reload;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Parcelable> list) throws Resources.NotFoundException {
            if (!NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(NoticeListFragment.f70574t1, "loadData onComplete = ");
            NoticeListFragment.this.f70650v.setVisibility(8);
            NoticeListFragment.this.f70651w.setVisibility(8);
            NoticeListFragment.this.f70652x.setVisibility(8);
            NoticeListFragment.this.f70634m.mo121849V();
            if (this.f70659a) {
                NoticeListFragment.this.f70600R.clear();
            }
            if (list == null || list.size() < NoticeListFragment.f70573H1) {
                NoticeListFragment.this.f70636n.mo31685g(false, false);
            } else {
                NoticeListFragment.this.f70636n.mo31685g(false, true);
            }
            if (list != null) {
                NoticeListFragment.this.m76102Qb(list);
                NoticeListFragment.this.f70600R.addAll(list);
            }
            if (NoticeListFragment.this.f70600R.isEmpty()) {
                NoticeListFragment.this.m76136sc();
                NoticeListFragment.this.f70636n.mo31685g(false, false);
                NoticeListFragment.this.f70632l.notifyDataSetChanged();
            } else {
                NoticeListFragment.this.f70632l.notifyDataSetChanged();
                int iM74962b = C19064d.m74961a().m74962b();
                C6335d.m22919d().m23008u().mo22909i(NoticeListFragment.f70574t1, " loadData... position= " + iM74962b + " --- " + NoticeListFragment.this.f70632l.getItemCount());
                if (iM74962b > 15) {
                    C19064d.m74961a().m74965e(0);
                    try {
                        if (iM74962b <= NoticeListFragment.this.f70630k.getAdapter().getItemCount()) {
                            NoticeListFragment.this.f70630k.scrollToPosition(iM74962b + 1);
                        }
                    } catch (Exception e11) {
                        C6335d.m22919d().m23008u().mo22908e(NoticeListFragment.f70574t1, "loadData...", e11);
                    }
                }
                NoticeListFragment.this.f70637n1 = false;
            }
            C6335d.m22919d().m23008u().mo22909i(NoticeListFragment.f70574t1, "loadData onComplete finish = " + NoticeListFragment.this.f70632l.getItemCount());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) throws Resources.NotFoundException {
            NoticeListFragment.this.f70650v.setVisibility(8);
            NoticeListFragment.this.f70651w.setVisibility(8);
            if (NoticeListFragment.this.f70600R.isEmpty()) {
                NoticeListFragment.this.m76136sc();
            }
            NoticeListFragment.this.f70634m.mo121849V();
            NoticeListFragment.this.f70632l.notifyDataSetChanged();
            C6335d.m22919d().m23008u().mo22909i(NoticeListFragment.f70574t1, "loadData onError = " + throwable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$c */
    public class C19287c implements SwipeRecyclerView.InterfaceC32249g {
        public C19287c() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            C6335d.m22919d().m23008u().mo22909i(NoticeListFragment.f70574t1, "LoadMoreListener loadData");
            NoticeListFragment.this.m76015Rb(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$c0 */
    public class DialogInterfaceOnClickListenerC19288c0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70662a;

        public DialogInterfaceOnClickListenerC19288c0(final NoticeInfo val$noticeInfo) {
            this.f70662a = val$noticeInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeListFragment.this.m76109ac(this.f70662a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$c1 */
    public class ViewOnClickListenerC19289c1 implements View.OnClickListener {
        public ViewOnClickListenerC19289c1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            String str;
            NBSActionInstrumentation.onClickEventEnter(v11);
            C19064d.m74961a().m74964d(1);
            Intent intent = new Intent(NoticeListFragment.this.f70624h, (Class<?>) NoticeDraftListActivity.class);
            if (NoticeListFragment.this.f70625h1 == null) {
                str = "";
            } else {
                str = NoticeListFragment.this.f70625h1.f23564id;
            }
            intent.putExtra("courseId", str);
            intent.putExtra("groupId", NoticeListFragment.this.f70620d1);
            intent.putExtra(C10883e.f36843a, NoticeListFragment.this.f70608X);
            NoticeListFragment.this.startActivityForResult(intent, 27);
            C24204b.m98684F();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$d */
    public class C19290d implements InterfaceC37626h {
        public C19290d() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            if (NoticeListFragment.this.f70632l.getItem(position) instanceof Folders) {
                Folders folders = (Folders) NoticeListFragment.this.f70632l.getItem(position);
                int top2 = folders.getTop();
                if (folders.getSendFolder() != 1) {
                    NoticeListFragment noticeListFragment = NoticeListFragment.this;
                    rightMenu.m154641a(noticeListFragment.m76093Eb(noticeListFragment.getString(top2 == 0 ? C8207R.string.note_top : C8207R.string.grouplist_Unpin), NoticeListFragment.this.getResources().getColor(C8207R.color.color_commen_edit), top2 == 0 ? 56 : 86));
                    NoticeListFragment noticeListFragment2 = NoticeListFragment.this;
                    rightMenu.m154641a(noticeListFragment2.m76093Eb(noticeListFragment2.getString(C8207R.string.common_modify), NoticeListFragment.this.getResources().getColor(C8207R.color.color_commen_addgroup), 56));
                }
                NoticeListFragment noticeListFragment3 = NoticeListFragment.this;
                rightMenu.m154641a(noticeListFragment3.m76093Eb(noticeListFragment3.getString(C8207R.string.gTimeline_Delete), NoticeListFragment.this.getResources().getColor(C8207R.color.color_commen_del), 56));
                return;
            }
            if (!(NoticeListFragment.this.f70632l.getItem(position) instanceof NoticeInfo) || NoticeListFragment.this.f70608X == C10883e.f36861j) {
                return;
            }
            NoticeInfo noticeInfo = (NoticeInfo) NoticeListFragment.this.f70632l.getItem(position);
            if (NoticeListFragment.this.f70608X != C10883e.f36853f && NoticeListFragment.this.f70617b1 != 5) {
                int top3 = noticeInfo.getTop();
                NoticeListFragment noticeListFragment4 = NoticeListFragment.this;
                rightMenu.m154641a(noticeListFragment4.m76093Eb(noticeListFragment4.getString(top3 == 0 ? C8207R.string.note_top : C8207R.string.grouplist_Unpin), NoticeListFragment.this.getResources().getColor(C8207R.color.color_commen_edit), top3 == 0 ? 56 : 86));
            }
            if (noticeInfo.getSendTag() == 1 && noticeInfo.getStatus() != 1 && NoticeListFragment.this.f70617b1 != 5) {
                NoticeListFragment noticeListFragment5 = NoticeListFragment.this;
                rightMenu.m154641a(noticeListFragment5.m76093Eb(noticeListFragment5.getString(C8207R.string.message_notice_recall), NoticeListFragment.this.getResources().getColor(C8207R.color.color_commen_addgroup), 56));
            }
            if (noticeInfo.getSendTag() != 1 && NoticeListFragment.this.f70608X != C10883e.f36826J && NoticeListFragment.this.f70608X != C10883e.f36853f && NoticeListFragment.this.f70617b1 != 5) {
                NoticeListFragment noticeListFragment6 = NoticeListFragment.this;
                rightMenu.m154641a(noticeListFragment6.m76093Eb(noticeListFragment6.getString(C8207R.string.bookCollections_Move), NoticeListFragment.this.getResources().getColor(C8207R.color.color_3e9cfa), 56));
            }
            if (noticeInfo.getSendTag() == 0 && noticeInfo.getRedDot() == 1 && NoticeListFragment.this.f70617b1 != 5) {
                NoticeListFragment noticeListFragment7 = NoticeListFragment.this;
                rightMenu.m154641a(noticeListFragment7.m76093Eb(noticeListFragment7.getString(C8207R.string.sign_notice_unread), NoticeListFragment.this.getResources().getColor(C8207R.color.color_commen_addgroup), 86));
            }
            NoticeListFragment noticeListFragment8 = NoticeListFragment.this;
            rightMenu.m154641a(noticeListFragment8.m76093Eb(noticeListFragment8.getString(C8207R.string.bookCollections_Delete), NoticeListFragment.this.getResources().getColor(C8207R.color.color_commen_del), 56));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$d0 */
    public class C19291d0 implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70666a;

        public C19291d0(final NoticeInfo val$noticeInfo) {
            this.f70666a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132373d()) {
                NoticeListFragment.this.m76043dc(this.f70666a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<NoticeInfo> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeListFragment.this.m76043dc(this.f70666a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$d1 */
    public class C19292d1 implements InterfaceC40498c<List<Parcelable>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f70668a;

        public C19292d1(final boolean val$reload) {
            this.f70668a = val$reload;
        }

        /* renamed from: a */
        public List<Parcelable> m76148a() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Parcelable> listM76103Sb = NoticeListFragment.this.m76103Sb(this.f70668a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM76103Sb;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Parcelable> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Parcelable> listM76148a = m76148a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM76148a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$e */
    public class C19293e implements InterfaceC37623e {
        public C19293e() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) throws InterruptedException {
            if (!CommonUtils.isFastClick()) {
                int iM154651c = menuBridge.m154651c();
                if (NoticeListFragment.this.f70632l.getItem(position) instanceof Folders) {
                    Folders folders = (Folders) NoticeListFragment.this.f70632l.getItem(position);
                    if (folders.getSendFolder() != 1) {
                        if (iM154651c == 0) {
                            if (folders.getTop() == 0) {
                                NoticeListFragment.this.mo76099L8(folders);
                                return;
                            } else {
                                NoticeListFragment.this.mo76143x5(folders);
                                return;
                            }
                        }
                        if (iM154651c == 1) {
                            NoticeListFragment.this.mo76111e2(folders);
                            return;
                        } else {
                            if (iM154651c == 2) {
                                NoticeListFragment.this.mo76130q4(folders);
                                return;
                            }
                            return;
                        }
                    }
                    if (iM154651c == 0) {
                        NoticeListFragment.this.mo76130q4(folders);
                        return;
                    }
                    return;
                }
                if (NoticeListFragment.this.f70632l.getItem(position) instanceof NoticeInfo) {
                    NoticeInfo noticeInfo = (NoticeInfo) NoticeListFragment.this.f70632l.getItem(position);
                    if (NoticeListFragment.this.f70617b1 == 5) {
                        if (iM154651c == 0) {
                            NoticeListFragment.this.mo75715H0(noticeInfo);
                            return;
                        }
                        return;
                    }
                    NoticeListFragment.this.m76096Hb(noticeInfo, iM154651c);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$e0 */
    public class C19294e0 implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70671a;

        public C19294e0(final NoticeInfo val$noticeInfo) {
            this.f70671a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132373d()) {
                NoticeListFragment.this.m76043dc(this.f70671a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<NoticeInfo> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeListFragment.this.m76043dc(this.f70671a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$e1 */
    public class C19295e1 extends C2815a<ArrayList<String>> {
        public C19295e1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$f */
    public class ViewOnClickListenerC19296f implements View.OnClickListener {
        public ViewOnClickListenerC19296f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoticeListFragment.this.f70605V0) {
                C24204b.m98693O();
            } else if (NoticeListFragment.this.f70604V == 3) {
                C24204b.m98681C();
            }
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(NoticeListFragment.this.f70624h, (Class<?>) NoticeSearchActivity.class);
            Bundle arguments = NoticeListFragment.this.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt("notice_type", NoticeListFragment.this.f70604V);
            arguments.putBoolean("isSearch", true);
            if (NoticeListFragment.this.f70625h1 != null) {
                C12265d.m47318b().m47322e("course", NoticeListFragment.this.f70625h1);
            }
            intent.putExtras(arguments);
            NoticeListFragment.this.startActivityForResult(intent, 23);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$f0 */
    public class C19297f0 implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70675a;

        public C19297f0(final NoticeInfo val$noticeInfo) {
            this.f70675a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            if (!NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= NoticeListFragment.this.f70600R.size()) {
                    break;
                }
                Parcelable parcelable = (Parcelable) NoticeListFragment.this.f70600R.get(i11);
                if (parcelable instanceof NoticeInfo) {
                    if (this.f70675a.equals((NoticeInfo) parcelable)) {
                        NoticeListFragment.this.f70600R.remove(i11);
                        NoticeListFragment.this.f70600R.add(i11, this.f70675a);
                        NoticeListFragment.this.f70632l.notifyDataSetChanged();
                        break;
                    }
                }
                i11++;
            }
            C35157c.m139515a(NoticeListFragment.this.f70624h.getApplicationContext(), "===onReadNotice===" + this.f70675a.getId() + "---" + this.f70675a.getIsread());
            NoticeListFragment.this.f70626i.m34278L(1, this.f70675a.getIsread() == 0);
            if (this.f70675a.getIsread() == 0) {
                EventBus.getDefault().post(new C33982d(this.f70675a, 5));
            }
            if (C33960f.m137136l(NoticeListFragment.this.f70624h)) {
                NoticeListFragment.this.m76123mc(this.f70675a);
            } else {
                NoticeListFragment.this.m76043dc(this.f70675a, 1);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$f1 */
    public class C19298f1 extends C2815a<ExtendParam> {
        public C19298f1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$g */
    public class DialogInterfaceOnClickListenerC19299g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f70678a;

        public DialogInterfaceOnClickListenerC19299g(final List val$recentNotice) {
            this.f70678a = val$recentNotice;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeInfo noticeInfo = (NoticeInfo) this.f70678a.get(0);
            Intent intent = new Intent(NoticeListFragment.this.f70624h, (Class<?>) CreateNoticeActivity2.class);
            if (noticeInfo.getIsRtf() == 1) {
                intent = new Intent(NoticeListFragment.this.f70624h, (Class<?>) CreateNoticeEditorActivity.class);
            }
            Bundle bundle = new Bundle();
            bundle.putInt(C10883e.f36843a, C10883e.f36848c0);
            C12265d.m47318b().m47322e("noticeInfo", C22765e0.m91329a(noticeInfo));
            intent.putExtras(bundle);
            NoticeListFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$g0 */
    public class ViewOnClickListenerC19300g0 implements View.OnClickListener {
        public ViewOnClickListenerC19300g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C19064d.m74961a().m74964d(1);
            Intent intent = new Intent(NoticeListFragment.this.f70624h, (Class<?>) NoticeTrashListActivity.class);
            intent.putExtra(C10883e.f36843a, NoticeListFragment.this.f70608X);
            NoticeListFragment.this.getActivity().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$g1 */
    public class C19301g1 extends C2815a<ArrayList<IssuingArray>> {
        public C19301g1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$h */
    public class RunnableC19302h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$recentNotice;

        public RunnableC19302h(final List val$recentNotice) {
            this.val$recentNotice = val$recentNotice;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (NoticeInfo noticeInfo : this.val$recentNotice) {
                noticeInfo.setIsNormalSave(0);
                NoticeListFragment.this.f70590I.m136078t(noticeInfo);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$h0 */
    public class C19303h0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70682a;

        public C19303h0(final NoticeInfo val$noticeInfo) {
            this.f70682a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws SQLiteException {
            int iM136147v;
            List<NoticeInfo> listM136123h0;
            NBSRunnableInstrumentation.preRunMethod(this);
            int size = 0;
            if (this.f70682a.getIsread() == 0) {
                if (this.f70682a.getRedDot() == 1) {
                    this.f70682a.setRedDot(0);
                }
            } else {
                this.f70682a.setIsread(0);
                this.f70682a.setRedDot(0);
            }
            NoticeListFragment.this.f70592K.m136144s0(this.f70682a, AccountManager.m97946E().m97969F().getPuid());
            if (this.f70682a.getFoldId() > 0) {
                if (this.f70682a.getFolderId() > 0) {
                    listM136123h0 = NoticeListFragment.this.f70592K.m136137p(this.f70682a.getFoldId(), this.f70682a.getFolderId());
                } else {
                    listM136123h0 = NoticeListFragment.this.f70592K.m136123h0(this.f70682a.getFoldId());
                }
                if (!C33960f.m137131g(listM136123h0)) {
                    size = listM136123h0.size();
                }
                this.f70682a.setAllCount(size);
            }
            if (this.f70682a.getFolderId() > 0) {
                iM136147v = NoticeListFragment.this.f70592K.m136145u(this.f70682a.getFoldId(), this.f70682a.getFolderId());
            } else {
                iM136147v = NoticeListFragment.this.f70592K.m136147v(this.f70682a.getFoldId());
            }
            this.f70682a.setUnReadCount(iM136147v);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$h1 */
    public class C19304h1 extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public C19304h1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$i */
    public class C19305i implements InterfaceC40499d<Integer> {
        public C19305i() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer sendNoticeCount) {
            String str;
            if (sendNoticeCount == null || !NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                return;
            }
            if (sendNoticeCount.intValue() <= 0 || NoticeListFragment.this.f70607W0 || NoticeListFragment.this.f70610Y != 0 || NoticeListFragment.this.f70605V0 || NoticeListFragment.this.f70625h1 != null || NoticeListFragment.this.f70608X == C10883e.f36826J || !C26117w.m106867s(NoticeListFragment.this.f70620d1)) {
                NoticeListFragment.this.f70588G.m77541a();
                return;
            }
            NoticeListMySendHeader noticeListMySendHeader = NoticeListFragment.this.f70588G;
            if (sendNoticeCount.intValue() > 10000) {
                str = "10000+";
            } else {
                str = sendNoticeCount + "";
            }
            noticeListMySendHeader.setTvTime(str);
            NoticeListFragment.this.f70588G.m77549i();
            NoticeListFragment.this.f70588G.m77548h();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$i0 */
    public class RunnableC19306i0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$info;

        public RunnableC19306i0(final NoticeInfo val$info) {
            this.val$info = val$info;
        }

        @Override // java.lang.Runnable
        public void run() {
            TData<String> tDataM160413a;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<TData<String>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74863e(AccountManager.m97946E().m97969F().getPuid(), this.val$info.getIdCode(), this.val$info.getUuid()).execute();
                if (!c39533e0Execute.m160417g() || (tDataM160413a = c39533e0Execute.m160413a()) == null || tDataM160413a.getResult() != 1) {
                    NoticeListFragment.this.m76043dc(this.val$info, 1);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$i1 */
    public class RunnableC19307i1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19307i1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeListFragment.this.f70583C.m77559a();
            NoticeListFragment.this.f70634m.mo121881n0(true);
            NoticeListFragment.this.f70642q.setVisibility(0);
            NoticeListFragment.this.f70646s.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$j */
    public class C19308j implements InterfaceC40498c<Integer> {
        public C19308j() {
        }

        /* renamed from: a */
        public Integer m76151a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(NoticeListFragment.this.f70592K.m136134n0());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM76151a = m76151a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM76151a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$j0 */
    public class C19309j0 implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70687a;

        public C19309j0(final NoticeInfo val$noticeInfo) {
            this.f70687a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            TData<NoticeInfo> tData;
            if (response.m132376g() && (tData = response.f125855c) != null) {
                if (tData.getResult() == 1) {
                    NoticeInfo data = tData.getData();
                    this.f70687a.setStatus(1);
                    if (!C26117w.m106867s(data.getLogo())) {
                        this.f70687a.setLogo(data.getLogo());
                    }
                    NoticeListFragment.this.f70632l.notifyDataSetChanged();
                    NoticeListFragment.this.f70592K.m136144s0(this.f70687a, AccountManager.m97946E().m97969F().getPuid());
                    C6518a.m23606k(NoticeListFragment.this.f70624h, tData.getMsg()).m23623s();
                    return;
                }
                C6518a.m23606k(NoticeListFragment.this.f70624h, tData.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$j1 */
    public class RunnableC19310j1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C33989k val$event;

        public RunnableC19310j1(final C33989k val$event) {
            this.val$event = val$event;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C19073m.m75081t(NoticeListFragment.this.f70624h).m75095N(this.val$event.m137280a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$k */
    public class C19311k implements SwipeBackLayout.InterfaceC26159c {
        public C19311k() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            NoticeListFragment.this.f70624h.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$k0 */
    public class C19312k0 implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ Folders f70690a;

        public C19312k0(final Folders val$folders) {
            this.f70690a = val$folders;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (response.m132373d()) {
                NoticeListFragment.this.m76112ec(this.f70690a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeListFragment.this.m76112ec(this.f70690a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$k1 */
    public class C19313k1 extends C24062c0 {
        public C19313k1() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            NoticeListFragment.this.m76015Rb(true);
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$l */
    public class C19314l implements InterfaceC40499d<List<NoticeInfo>> {
        public C19314l() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoticeInfo> listSend) {
            if (!NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                return;
            }
            if (listSend.size() <= 0) {
                NoticeListFragment.this.f70589H.m77562a();
                return;
            }
            if (NoticeListFragment.this.f70625h1 != null || NoticeListFragment.this.f70607W0 || !C26117w.m106867s(NoticeListFragment.this.f70620d1)) {
                NoticeListFragment.this.f70589H.m77562a();
                return;
            }
            if (NoticeListFragment.this.f70608X != C10883e.f36883u) {
                NoticeListFragment.this.f70589H.m77562a();
                return;
            }
            NoticeListFragment.this.f70589H.m77566e();
            NoticeListFragment.this.f70589H.setNumber(listSend.size() + "");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$l0 */
    public class C19315l0 implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ Folders f70694a;

        public C19315l0(final Folders val$folders) {
            this.f70694a = val$folders;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (response.m132373d()) {
                NoticeListFragment.this.m76112ec(this.f70694a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeListFragment.this.m76112ec(this.f70694a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$l1 */
    public class ViewOnClickListenerC19316l1 implements View.OnClickListener {
        public ViewOnClickListenerC19316l1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeListFragment.this.startActivityForResult(new Intent(NoticeListFragment.this.f70624h, (Class<?>) NoticeToBeSendActivity.class), 29);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$m */
    public class C19317m implements InterfaceC40498c<List<NoticeInfo>> {
        public C19317m() {
        }

        /* renamed from: a */
        public List<NoticeInfo> m76156a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM136071l = NoticeListFragment.this.f70590I.m136071l(1);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM136071l;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoticeInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM76156a = m76156a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM76156a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$m0 */
    public class DialogInterfaceOnClickListenerC19318m0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Folders f70698a;

        public DialogInterfaceOnClickListenerC19318m0(final Folders val$folders) {
            this.f70698a = val$folders;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            NoticeListFragment.this.m76144xb(this.f70698a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$m1 */
    public class ViewOnClickListenerC19319m1 implements View.OnClickListener {
        public ViewOnClickListenerC19319m1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if ((NoticeListFragment.this.f70624h instanceof InterfaceC2923f) && (NoticeListFragment.this.f70624h instanceof InterfaceC2922e)) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("isSendNotice", true);
                ((InterfaceC2923f) NoticeListFragment.this.f70624h).mo4108a1().m22179j9(NoticeListFragment.m76026Wb(bundle));
                C24204b.m98689K();
            }
            if (NoticeListFragment.this.f70624h instanceof NoticeListActivity) {
                Intent intent = new Intent(NoticeListFragment.this.f70624h, (Class<?>) NoticeListActivity.class);
                intent.putExtra("isSendNotice", true);
                NoticeListFragment.this.startActivityForResult(intent, 28);
                C24204b.m98689K();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$n */
    public class C19320n implements Observer<Integer> {
        public C19320n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer collectCount) {
            if (collectCount == null || collectCount.intValue() <= 0) {
                NoticeListFragment.this.f70586E.m77531a();
                return;
            }
            if (NoticeListFragment.this.f70607W0) {
                NoticeListFragment.this.f70586E.m77531a();
                return;
            }
            if (NoticeListFragment.this.f70608X != C10883e.f36883u) {
                NoticeListFragment.this.f70586E.m77531a();
                return;
            }
            NoticeListFragment.this.f70586E.m77535e();
            NoticeListFragment.this.f70586E.setNumber(collectCount + "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$n0 */
    public class C19321n0 implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ Folders f70702a;

        public C19321n0(final Folders val$folders) {
            this.f70702a = val$folders;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            TData<Folders> tData;
            if (response.m132373d()) {
                NoticeListFragment.this.m76112ec(this.f70702a, 2);
            } else if (response.m132376g() && (tData = response.f125855c) != null) {
                tData.getResult();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$n1 */
    public class RunnableC19322n1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19322n1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeListFragment.this.f70640p.setFocusableInTouchMode(true);
            NoticeListFragment.this.f70640p.requestFocus();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$o */
    public class C19323o implements Observer<Integer> {
        public C19323o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer collectCount) {
            if (collectCount == null || collectCount.intValue() <= 0) {
                NoticeListFragment.this.f70587F.m77531a();
                return;
            }
            if (NoticeListFragment.this.f70607W0) {
                NoticeListFragment.this.f70587F.m77531a();
                return;
            }
            if (NoticeListFragment.this.f70608X != C10883e.f36883u) {
                NoticeListFragment.this.f70587F.m77531a();
                return;
            }
            NoticeListFragment.this.f70587F.m77535e();
            NoticeListFragment.this.f70587F.setNumber(collectCount + "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$o0 */
    public class DialogInterfaceOnClickListenerC19324o0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70705a;

        public DialogInterfaceOnClickListenerC19324o0(final NoticeInfo val$noticeInfo) {
            this.f70705a = val$noticeInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeListFragment.this.m76085yb(this.f70705a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$o1 */
    public class C19325o1 extends RecyclerView.OnScrollListener {
        public C19325o1() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int scrollState) {
            super.onScrollStateChanged(recyclerView, scrollState);
            NoticeListFragment.this.f70627i1 = scrollState;
            NoticeListFragment.this.m76029Xb();
            if (scrollState == 1) {
                C6414o.m23258P();
                if (!C26119y.m106919e0(NoticeListFragment.this.getActivity())) {
                    C8162a.m31301a(NoticeListFragment.this.getActivity().getCurrentFocus());
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            int iFindLastVisibleItemPosition;
            int iFindLastVisibleItemPosition2;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            if (linearLayoutManager != null) {
                NoticeListFragment.this.f70633l1 = linearLayoutManager.findFirstVisibleItemPosition();
                int itemCount = linearLayoutManager.getItemCount();
                if (itemCount > 0 && (iFindLastVisibleItemPosition2 = itemCount - (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) < 3 && iFindLastVisibleItemPosition2 >= 0) {
                    if (NoticeListFragment.this.f70627i1 == 1 || NoticeListFragment.this.f70627i1 == 2) {
                        if (NoticeListFragment.this.f70604V == 5 && iFindLastVisibleItemPosition == NoticeListFragment.this.f70600R.size()) {
                            NoticeListFragment.this.f70636n.mo31685g(false, false);
                        } else {
                            NoticeListFragment.this.m76089Ab();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$p */
    public class C19326p implements InterfaceC40499d<List<NoticeInfo>> {
        public C19326p() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoticeInfo> mList) {
            if (!NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                return;
            }
            if (mList.size() <= 0) {
                NoticeListFragment.this.f70585D.m77531a();
                return;
            }
            if (NoticeListFragment.this.f70607W0) {
                NoticeListFragment.this.f70585D.m77531a();
                return;
            }
            if (NoticeListFragment.this.f70608X == C10883e.f36883u) {
                NoticeListFragment.this.f70585D.m77535e();
                NoticeListFragment.this.f70585D.setNumber(mList.size() + "");
                return;
            }
            int i11 = 0;
            if (NoticeListFragment.this.f70625h1 != null) {
                for (NoticeInfo noticeInfo : mList) {
                    if (!C26117w.m106867s(noticeInfo.getTag()) && noticeInfo.getTag().contains(NoticeListFragment.this.f70625h1.f23564id)) {
                        i11++;
                    }
                }
                if (i11 <= 0) {
                    NoticeListFragment.this.f70585D.m77531a();
                    return;
                }
                NoticeListFragment.this.f70585D.m77535e();
                NoticeListFragment.this.f70585D.setNumber(i11 + "");
                return;
            }
            if (!C26117w.m106867s(NoticeListFragment.this.f70620d1)) {
                for (NoticeInfo noticeInfo2 : mList) {
                    if (!C26117w.m106867s(noticeInfo2.getTag()) && noticeInfo2.getTag().contains(NoticeListFragment.this.f70620d1)) {
                        i11++;
                    }
                }
                if (i11 <= 0) {
                    NoticeListFragment.this.f70585D.m77531a();
                    return;
                }
                NoticeListFragment.this.f70585D.m77535e();
                NoticeListFragment.this.f70585D.setNumber(i11 + "");
                return;
            }
            if (NoticeListFragment.this.f70608X != C10883e.f36826J || NoticeListFragment.this.f70604V != 1) {
                NoticeListFragment.this.f70585D.m77531a();
                return;
            }
            int i12 = 0;
            while (i11 < mList.size()) {
                if (mList.get(i11).getSourceType() == 1000) {
                    i12++;
                }
                i11++;
            }
            if (mList.size() <= i12) {
                NoticeListFragment.this.f70585D.m77531a();
                return;
            }
            NoticeListFragment.this.f70585D.m77535e();
            NoticeListFragment.this.f70585D.setNumber((mList.size() - i12) + "");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$p0 */
    public class C19327p0 implements InterfaceC40499d<JSONArray> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70709a;

        public C19327p0(final NoticeInfo val$noticeInfo) {
            this.f70709a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(JSONArray s11) {
            if (!NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                return;
            }
            NoticeListFragment.this.f70600R.remove(this.f70709a);
            NoticeListFragment.this.m76120kc();
            NoticeListFragment.this.f70632l.notifyDataSetChanged();
            NoticeListFragment.this.m76088zb(this.f70709a, s11);
            EventBus.getDefault().post(new C33991m(1001));
            C6518a.m23606k(NoticeListFragment.this.f70624h, "操作成功").m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$q */
    public class C19328q implements InterfaceC40498c<List<NoticeInfo>> {
        public C19328q() {
        }

        /* renamed from: a */
        public List<NoticeInfo> m76162a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM136071l = NoticeListFragment.this.f70590I.m136071l(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM136071l;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoticeInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM76162a = m76162a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM76162a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$q0 */
    public class C19329q0 implements InterfaceC40498c<JSONArray> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70712a;

        public C19329q0(final NoticeInfo val$noticeInfo) {
            this.f70712a = val$noticeInfo;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x017b  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x01b4  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public JSONArray m76163a() throws SQLiteException {
            int i11;
            int size;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> arrayList = new ArrayList<>();
            JSONArray jSONArray = new JSONArray();
            int i12 = 0;
            if (NoticeListFragment.this.f70613Z0 == 0) {
                if (this.f70712a.getIsread() == 0 || this.f70712a.getReadStatus() == 1) {
                    NoticeListFragment.this.f70626i.m34278L(1, false);
                    i12 = 1;
                }
                NoticeListFragment.this.m76050hb(jSONArray, this.f70712a);
                NoticeListFragment.this.f70592K.m136090B0(this.f70712a, 1);
                if (this.f70712a.getFoldId() > 0) {
                    NoticeListFragment.this.f70592K.m136148v0(this.f70712a.getFolderId(), this.f70712a.getFoldId());
                }
            } else {
                if (this.f70712a.getSendTag() == 1) {
                    NoticeListFragment.this.m76050hb(jSONArray, this.f70712a);
                    NoticeListFragment.this.f70592K.m136090B0(this.f70712a, 1);
                    size = 1;
                    i12 = 1;
                } else if (this.f70712a.getFoldId() == 0) {
                    if (this.f70712a.getIsread() == 0 || this.f70712a.getReadStatus() == 1) {
                        NoticeListFragment.this.f70626i.m34278L(1, false);
                        i12 = 1;
                    }
                    NoticeListFragment.this.m76050hb(jSONArray, this.f70712a);
                    NoticeListFragment.this.f70592K.m136090B0(this.f70712a, 1);
                } else {
                    if (this.f70712a.getFolderId() != 0) {
                        arrayList = NoticeListFragment.this.f70592K.m136137p(this.f70712a.getFoldId(), this.f70712a.getFolderId());
                    } else if (NoticeListFragment.this.f70617b1 == 5) {
                        NoticeListFragment.this.m76050hb(jSONArray, this.f70712a);
                        NoticeListFragment.this.f70592K.m136090B0(this.f70712a, 1);
                        List<NoticeInfo> listM136123h0 = NoticeListFragment.this.f70592K.m136123h0(this.f70712a.getFoldId());
                        if (!C33960f.m137131g(listM136123h0)) {
                            NoticeListFragment.this.f70622f1 = listM136123h0.get(0);
                            int iM136125i0 = NoticeListFragment.this.f70592K.m136125i0(NoticeListFragment.this.f70622f1.getFoldId());
                            int iM136147v = NoticeListFragment.this.f70592K.m136147v(this.f70712a.getFoldId());
                            NoticeListFragment.this.f70622f1.setAllCount(iM136125i0);
                            NoticeListFragment.this.f70622f1.setUnReadCount(iM136147v);
                        }
                        i11 = 1;
                        size = 1;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            for (NoticeInfo noticeInfo : arrayList) {
                                if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                                    NoticeListFragment.this.f70626i.m34278L(1, false);
                                    i11++;
                                }
                                NoticeListFragment.this.m76050hb(jSONArray, noticeInfo);
                                NoticeListFragment.this.f70592K.m136090B0(noticeInfo, 1);
                            }
                            size = arrayList.size();
                        }
                        i12 = i11;
                    } else {
                        arrayList = NoticeListFragment.this.f70592K.m136123h0(this.f70712a.getFoldId());
                    }
                    i11 = 0;
                    size = 0;
                    if (arrayList != null) {
                        while (r3.hasNext()) {
                        }
                        size = arrayList.size();
                    }
                    i12 = i11;
                }
                if (this.f70712a.getFolderId() != 0) {
                    Folders foldersM136035n = NoticeListFragment.this.f70591J.m136035n(this.f70712a.getFolderId() + "");
                    if (foldersM136035n != null) {
                        foldersM136035n.setNoticeCount(foldersM136035n.getNoticeCount() - size);
                        if (this.f70712a.getIsread() == 0 || this.f70712a.getReadStatus() == 1) {
                            foldersM136035n.setNoReadCount(foldersM136035n.getNoReadCount() - i12);
                        }
                        NoticeListFragment.this.f70591J.m136038q(foldersM136035n);
                        Iterator it = NoticeListFragment.this.f70600R.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Parcelable parcelable = (Parcelable) it.next();
                            if (parcelable instanceof Folders) {
                                Folders folders = (Folders) parcelable;
                                if (folders.getId() == foldersM136035n.getId()) {
                                    folders.setNoticeCount(foldersM136035n.getNoticeCount());
                                    folders.setNoReadCount(foldersM136035n.getNoReadCount());
                                    break;
                                }
                            }
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return jSONArray;
            }
            size = 1;
            if (this.f70712a.getFolderId() != 0) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return jSONArray;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ JSONArray doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONArray jSONArrayM76163a = m76163a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return jSONArrayM76163a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$r */
    public class C19330r implements C19728d.h {
        public C19330r() {
        }

        @Override // com.chaoxing.mobile.notify.widget.C19728d.h
        /* renamed from: a */
        public void mo76164a() {
            NoticeListFragment.this.m76131qb();
        }

        @Override // com.chaoxing.mobile.notify.widget.C19728d.h
        /* renamed from: b */
        public void mo76165b() {
            NoticeListFragment.this.m76135sb();
        }

        @Override // com.chaoxing.mobile.notify.widget.C19728d.h
        /* renamed from: c */
        public void mo76166c() {
            NoticeListFragment.this.m76124nb();
        }

        @Override // com.chaoxing.mobile.notify.widget.C19728d.h
        /* renamed from: d */
        public void mo76167d() {
            NoticeListFragment.this.m76126ob();
        }

        @Override // com.chaoxing.mobile.notify.widget.C19728d.h
        /* renamed from: e */
        public void mo76168e() {
            NoticeListFragment.this.m76133rb();
        }

        @Override // com.chaoxing.mobile.notify.widget.C19728d.h
        /* renamed from: f */
        public void mo76169f() {
            NoticeListFragment.this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        }

        @Override // com.chaoxing.mobile.notify.widget.C19728d.h
        /* renamed from: g */
        public void mo76170g() {
            NoticeListFragment.this.m76128pb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$r0 */
    public class ViewOnClickListenerC19331r0 implements View.OnClickListener {
        public ViewOnClickListenerC19331r0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C19064d.m74961a().m74964d(1);
            Intent intent = new Intent(NoticeListFragment.this.f70624h, (Class<?>) NoticeCollectListActivity.class);
            intent.putExtra(C10883e.f36843a, NoticeListFragment.this.f70608X);
            NoticeListFragment.this.getActivity().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$s */
    public class C19332s implements C3185a.c {
        public C19332s() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (!CommonUtils.isFastClick()) {
                if (C26117w.m106852d(item, NoticeListFragment.this.getString(C8207R.string.public_new_folder))) {
                    NoticeListFragment.this.m76142wb();
                    return;
                }
                if (C26117w.m106852d(item, NoticeListFragment.this.getString(C8207R.string.menu_group_list_edit))) {
                    NoticeListFragment.this.m76119kb(0, 0);
                    return;
                }
                if (C26117w.m106852d(item, NoticeListFragment.this.getString(C8207R.string.forward_shard))) {
                    NoticeListFragment.this.m76091Cb();
                    return;
                }
                if (C26117w.m106852d(item, NoticeListFragment.this.getString(C8207R.string.message_btn_clear_dot))) {
                    NoticeListFragment.this.m76139ub();
                } else if (C26117w.m106852d(item, NoticeListFragment.this.getString(C8207R.string.public_settings))) {
                    NoticeListFragment.this.startActivityForResult(new Intent(NoticeListFragment.this.getActivity(), (Class<?>) NoticeSessionModelActivity.class), 32);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$s0 */
    public class C19333s0 implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70717a;

        public C19333s0(final NoticeInfo val$noticeInfo) {
            this.f70717a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (response.m132373d()) {
                NoticeListFragment.this.m76038bc(this.f70717a);
                return;
            }
            if (response.m132376g()) {
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeListFragment.this.m76038bc(this.f70717a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$t */
    public class C19334t implements InterfaceC40499d<List<NoticeInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$t$a */
        public class a implements InterfaceC24110v {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$t$a$a, reason: collision with other inner class name */
            public class C42121a implements InterfaceC40499d<List<NoticeInfo>> {
                public C42121a() {
                }

                @Override // p985ud.InterfaceC40499d
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onComplete(List<NoticeInfo> noticeInfoList) {
                    if (!NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                        return;
                    }
                    if (noticeInfoList != null && !noticeInfoList.isEmpty()) {
                        NoticeListFragment.this.m76141vb(noticeInfoList);
                    } else {
                        NoticeListFragment.this.f70626i.m34279M();
                        NoticeListFragment.this.m76015Rb(true);
                    }
                }

                @Override // p985ud.InterfaceC40499d
                public void onError(Throwable throwable) {
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$t$a$b */
            public class b implements InterfaceC40498c<List<NoticeInfo>> {

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$t$a$b$a, reason: collision with other inner class name */
                public class C42122a extends C2815a<TData<String>> {
                    public C42122a() {
                    }
                }

                public b() {
                }

                /* renamed from: a */
                public List<NoticeInfo> m76174a() throws InterruptedException {
                    TData tData;
                    String strM135959g;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    int iM136155z = C33659h.m136085t(NoticeListFragment.this.f70624h).m136155z();
                    String strM136087A = C33659h.m136085t(NoticeListFragment.this.f70624h).m136087A();
                    List<NoticeInfo> listM136121g0 = C33659h.m136085t(NoticeListFragment.this.f70624h).m136121g0(0, 0);
                    C33659h.m136085t(NoticeListFragment.this.f70624h).m136156z0();
                    C33655d.m136028m(NoticeListFragment.this.f70624h).m136041t();
                    try {
                        strM135959g = C33627c.m135959g(C21883s.m87016d0(NoticeListFragment.this.f70624h, iM136155z + "", strM136087A));
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(strM135959g)) {
                        tData = (TData) C41243d.m166798a().m107936s(strM135959g, new C42122a().m2969g());
                    } else {
                        tData = null;
                    }
                    if (tData != null && tData.getResult() == 1) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return listM136121g0;
                }

                @Override // p985ud.InterfaceC40498c
                public /* bridge */ /* synthetic */ List<NoticeInfo> doInBackground() throws InterruptedException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    List<NoticeInfo> listM76174a = m76174a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return listM76174a;
                }
            }

            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                C40496a.m164887c().m31224b(new b(), NoticeListFragment.this.f70597P).mo31205b(new C42121a());
            }
        }

        public C19334t() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoticeInfo> noticeInfoList) {
            if (!NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                return;
            }
            if (noticeInfoList.size() <= 0) {
                C6518a.m23606k(NoticeListFragment.this.f70624h, NoticeListFragment.this.getString(C8207R.string.message_tip_no_unread)).m23623s();
            } else {
                NoticeListFragment noticeListFragment = NoticeListFragment.this;
                noticeListFragment.m76127oc(noticeListFragment.getString(C8207R.string.message_tip_clear_notice_unread), new a());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$t0 */
    public class C19335t0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70724a;

        public C19335t0(final NoticeInfo val$noticeInfo) {
            this.f70724a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws SQLiteException {
            List<NoticeInfo> listM136123h0;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NoticeListFragment.this.f70613Z0 == 0) {
                NoticeOperInfo noticeOperInfoM75105w = NoticeListFragment.this.f70595N.m75105w(this.f70724a, 2);
                if (noticeOperInfoM75105w != null) {
                    NoticeListFragment.this.f70593L.m136166n(noticeOperInfoM75105w);
                    C35157c.m139515a(NoticeListFragment.this.f70624h.getApplicationContext(), "===insertUnreadRecord===" + noticeOperInfoM75105w.getId() + "---" + noticeOperInfoM75105w.getIsread());
                }
            } else if (this.f70724a.getFoldId() == 0) {
                NoticeOperInfo noticeOperInfoM75105w2 = NoticeListFragment.this.f70595N.m75105w(this.f70724a, 2);
                if (noticeOperInfoM75105w2 != null) {
                    NoticeListFragment.this.f70593L.m136166n(noticeOperInfoM75105w2);
                    C35157c.m139515a(NoticeListFragment.this.f70624h.getApplicationContext(), "===insertUnreadRecord===" + noticeOperInfoM75105w2.getId() + "---" + noticeOperInfoM75105w2.getIsread());
                }
            } else {
                if (this.f70724a.getFolderId() != 0) {
                    listM136123h0 = NoticeListFragment.this.f70592K.m136137p(this.f70724a.getFoldId(), this.f70724a.getFolderId());
                } else {
                    listM136123h0 = NoticeListFragment.this.f70592K.m136123h0(this.f70724a.getFoldId());
                }
                Iterator<NoticeInfo> it = listM136123h0.iterator();
                while (it.hasNext()) {
                    NoticeOperInfo noticeOperInfoM75105w3 = NoticeListFragment.this.f70595N.m75105w(it.next(), 2);
                    if (noticeOperInfoM75105w3 != null) {
                        NoticeListFragment.this.f70593L.m136166n(noticeOperInfoM75105w3);
                    }
                    C35157c.m139515a(NoticeListFragment.this.f70624h.getApplicationContext(), "===insertUnreadRecord===" + noticeOperInfoM75105w3.getId() + "---" + noticeOperInfoM75105w3.getIsread());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$u */
    public class C19336u implements InterfaceC40498c<List<NoticeInfo>> {
        public C19336u() {
        }

        /* renamed from: a */
        public List<NoticeInfo> m76175a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM136121g0 = C33659h.m136085t(NoticeListFragment.this.f70624h).m136121g0(0, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM136121g0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoticeInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM76175a = m76175a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM76175a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$u0 */
    public class RunnableC19337u0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19337u0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeListFragment.this.f70632l.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$v */
    public class C19338v implements InterfaceC33815h {
        public C19338v() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            NoticeListFragment.this.f70636n.m31681c();
            if (!C33960f.m137136l(NoticeListFragment.this.f70624h) || NoticeListFragment.this.f70607W0 || NoticeListFragment.this.f70610Y != 0 || NoticeListFragment.this.f70605V0 || NoticeListFragment.this.f70595N.m75084C()) {
                NoticeListFragment.this.m76015Rb(true);
            } else {
                NoticeListFragment.this.f70595N.m75095N("0");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$v0 */
    public class C19339v0 implements InterfaceC40499d<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70728a;

        /* renamed from: b */
        public final /* synthetic */ Folders f70729b;

        public C19339v0(final NoticeInfo val$noticeInfo1, final Folders val$folders1) {
            this.f70728a = val$noticeInfo1;
            this.f70729b = val$folders1;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<String> s11) {
            String str;
            String str2;
            if (!NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                return;
            }
            NoticeListFragment.this.f70600R.remove(this.f70728a);
            NoticeListFragment.this.f70632l.notifyDataSetChanged();
            if (s11 == null || s11.size() <= 1) {
                str = "";
                str2 = "";
            } else {
                str = s11.get(0);
                str2 = s11.get(1);
            }
            NoticeListFragment.this.m76106Vb(this.f70729b, str, str2);
            C6518a.m23606k(NoticeListFragment.this.f70624h, "操作成功").m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$w */
    public class DialogInterfaceOnClickListenerC19340w implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f70731a;

        public DialogInterfaceOnClickListenerC19340w(final InterfaceC24110v val$operable) {
            this.f70731a = val$operable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC24110v interfaceC24110v = this.f70731a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$w0 */
    public class C19341w0 implements InterfaceC40498c<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70733a;

        /* renamed from: b */
        public final /* synthetic */ Folders f70734b;

        public C19341w0(final NoticeInfo val$noticeInfo1, final Folders val$folders1) {
            this.f70733a = val$noticeInfo1;
            this.f70734b = val$folders1;
        }

        /* renamed from: a */
        public List<String> m76177a() throws SQLiteException {
            List<NoticeInfo> listM136127j0;
            int i11;
            int id2;
            int id3;
            int id4;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            int size = 1;
            int id5 = 0;
            if (NoticeListFragment.this.f70613Z0 == 0) {
                arrayList.add(this.f70733a);
                if (this.f70733a.getIsread() != 0 && this.f70733a.getReadStatus() != 1) {
                    i11 = 0;
                } else {
                    i11 = 1;
                }
                sb2.append(this.f70733a.getId());
                sb3.append(this.f70733a.getIdCode());
                C33659h c33659h = NoticeListFragment.this.f70592K;
                Folders folders = this.f70734b;
                if (folders == null) {
                    id4 = 0;
                } else {
                    id4 = folders.getId();
                }
                c33659h.m136152x0(arrayList, id4);
            } else if (this.f70733a.getFoldId() == 0) {
                arrayList.add(this.f70733a);
                if (this.f70733a.getIsread() != 0 && this.f70733a.getReadStatus() != 1) {
                    i11 = 0;
                } else {
                    i11 = 1;
                }
                sb2.append(this.f70733a.getId());
                sb3.append(this.f70733a.getIdCode());
                C33659h c33659h2 = NoticeListFragment.this.f70592K;
                Folders folders2 = this.f70734b;
                if (folders2 == null) {
                    id3 = 0;
                } else {
                    id3 = folders2.getId();
                }
                c33659h2.m136152x0(arrayList, id3);
            } else {
                if (this.f70733a.getFolderId() != 0) {
                    listM136127j0 = NoticeListFragment.this.f70592K.m136137p(this.f70733a.getFoldId(), this.f70733a.getFolderId());
                } else {
                    listM136127j0 = NoticeListFragment.this.f70592K.m136127j0(this.f70733a.getFoldId());
                }
                if (listM136127j0 != null && !listM136127j0.isEmpty()) {
                    int i12 = 0;
                    for (NoticeInfo noticeInfo : listM136127j0) {
                        if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                            i12++;
                        }
                        sb2.append(noticeInfo.getId());
                        sb2.append(",");
                        sb3.append(noticeInfo.getIdCode());
                        sb3.append(",");
                    }
                    C6335d.m22919d().m23008u().mo22909i(NoticeListFragment.f70574t1, sb2.toString() + " --- " + ((Object) sb3));
                    C33659h c33659h3 = NoticeListFragment.this.f70592K;
                    Folders folders3 = this.f70734b;
                    if (folders3 == null) {
                        id2 = 0;
                    } else {
                        id2 = folders3.getId();
                    }
                    int iM136152x0 = c33659h3.m136152x0(listM136127j0, id2);
                    C6335d.m22919d().m23008u().mo22909i(NoticeListFragment.f70574t1, "result===" + iM136152x0);
                    size = listM136127j0.size();
                    i11 = i12;
                } else {
                    i11 = 0;
                    size = 0;
                }
            }
            if (this.f70733a.getFoldId() > 0) {
                NoticeListFragment.this.f70592K.m136148v0(this.f70733a.getFolderId(), this.f70733a.getFoldId());
                C33659h c33659h4 = NoticeListFragment.this.f70592K;
                Folders folders4 = this.f70734b;
                if (folders4 != null) {
                    id5 = folders4.getId();
                }
                c33659h4.m136148v0(id5, this.f70733a.getFoldId());
            }
            NoticeInfo noticeInfo2 = this.f70733a;
            if (noticeInfo2 != null) {
                if (noticeInfo2.getFolderId() != 0) {
                    Folders foldersM136035n = NoticeListFragment.this.f70591J.m136035n(this.f70733a.getFolderId() + "");
                    if (foldersM136035n != null) {
                        foldersM136035n.setNoticeCount(foldersM136035n.getNoticeCount() - size);
                        foldersM136035n.setNoReadCount(foldersM136035n.getNoReadCount() - i11);
                        NoticeListFragment.this.f70591J.m136038q(foldersM136035n);
                        Iterator it = NoticeListFragment.this.f70600R.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Parcelable parcelable = (Parcelable) it.next();
                            if (parcelable instanceof Folders) {
                                Folders folders5 = (Folders) parcelable;
                                if (folders5.getId() == foldersM136035n.getId()) {
                                    folders5.setNoticeCount(foldersM136035n.getNoticeCount());
                                    folders5.setNoReadCount(foldersM136035n.getNoReadCount());
                                    break;
                                }
                            }
                        }
                    }
                }
                Folders folders6 = this.f70734b;
                if (folders6 != null) {
                    folders6.setNoticeCount(folders6.getNoticeCount() + size);
                    Folders folders7 = this.f70734b;
                    folders7.setNoReadCount(folders7.getNoReadCount() + i11);
                    NoticeListFragment.this.f70591J.m136038q(this.f70734b);
                    Iterator it2 = NoticeListFragment.this.f70600R.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Parcelable parcelable2 = (Parcelable) it2.next();
                        if (parcelable2 instanceof Folders) {
                            Folders folders8 = (Folders) parcelable2;
                            if (folders8.getId() == this.f70734b.getId()) {
                                folders8.setNoticeCount(this.f70734b.getNoticeCount());
                                folders8.setNoReadCount(this.f70734b.getNoReadCount());
                                break;
                            }
                        }
                    }
                }
            }
            arrayList2.add(sb2.toString());
            arrayList2.add(sb3.toString());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<String> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listM76177a = m76177a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM76177a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$x */
    public class C19342x implements InterfaceC40499d<Object> {
        public C19342x() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            if (!NoticeListFragment.this.isAdded() || NoticeListFragment.this.getContext() == null) {
                return;
            }
            NoticeListFragment.this.f70595N.m75095N("0");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$x0 */
    public class C19343x0 implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ String f70737a;

        public C19343x0(final String val$idCodes) {
            this.f70737a = val$idCodes;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (response.m132373d()) {
                NoticeListFragment.this.m76110cc(this.f70737a);
                return;
            }
            if (response.m132376g()) {
                NoticeListFragment.this.f70595N.m75095N("0");
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeListFragment.this.m76110cc(this.f70737a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$y */
    public class C19344y implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f70739a;

        public C19344y(final List val$noticeInfoList) {
            this.f70739a = val$noticeInfoList;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NoticeOperInfo noticeOperInfoM76094Fb;
            NBSRunnableInstrumentation.preRunMethod(this);
            for (NoticeInfo noticeInfo : this.f70739a) {
                if (noticeInfo != null && (noticeOperInfoM76094Fb = NoticeListFragment.this.m76094Fb(noticeInfo, 1)) != null) {
                    NoticeListFragment.this.f70593L.m136166n(noticeOperInfoM76094Fb);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$y0 */
    public class C19345y0 extends ClickableSpan {
        public C19345y0() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            NoticeListFragment.this.m76058lc();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$z */
    public class RunnableC19346z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19346z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeListFragment.this.f70632l.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListFragment$z0 */
    public class C19347z0 extends ClickableSpan {
        public C19347z0() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            NoticeListFragment.this.m76058lc();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* renamed from: Db */
    public final int m76092Db(View clickedView) {
        SwipeRecyclerView swipeRecyclerView;
        if (clickedView != null && (swipeRecyclerView = this.f70630k) != null) {
            try {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                swipeRecyclerView.getLocationInWindow(iArr);
                clickedView.getLocationInWindow(iArr2);
                return iArr2[1] - iArr[1];
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f70574t1, "计算相对位置失败: " + e11.getMessage());
            }
        }
        return 0;
    }

    /* renamed from: Sb */
    public final List<Parcelable> m76103Sb(boolean reload) throws SQLiteException {
        StringBuilder sb2;
        String str;
        int i11;
        NoticeListNewAdapter noticeListNewAdapter = this.f70632l;
        if (noticeListNewAdapter != null) {
            noticeListNewAdapter.m76187u(this.f70604V);
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid= = loadDataLocal...= " + reload + "; isSHow =" + this.f70604V + ";notice_session_mode = " + this.f70613Z0);
        ArrayList arrayList = new ArrayList();
        if (reload) {
            try {
                if (!this.f70607W0 && this.f70610Y == 0 && this.f70625h1 == null && this.f70608X != C10883e.f36826J && this.f70604V != 5 && C26117w.m106867s(this.f70620d1)) {
                    C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid=loadDataLocal Folders...");
                    List<Folders> listM136034l = this.f70591J.m136034l();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (Folders folders : listM136034l) {
                        folders.setNoticeCount(this.f70592K.m136091C(folders));
                        folders.setNoReadCount(this.f70592K.m136138p0(folders));
                        if (folders.getSendFolder() == 1) {
                            arrayList4.add(folders);
                        } else if (folders.getTop() == 1) {
                            arrayList2.add(folders);
                        } else {
                            arrayList3.add(folders);
                        }
                        this.f70591J.m136038q(folders);
                    }
                    if (this.f70605V0) {
                        arrayList.addAll(arrayList4);
                    } else {
                        arrayList.addAll(arrayList2);
                        arrayList.addAll(arrayList3);
                    }
                    C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid= = list Folders = " + arrayList.size());
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid= = loadDataLocal e1 = " + e11);
            }
        }
        List<NoticeInfo> listM136098J = null;
        if (reload) {
            this.f70601S = null;
            this.f70602T = 0;
        }
        if (this.f70605V0) {
            C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid=" + this.f70607W0 + "isSendNotice = " + this.f70605V0);
            listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 7, 0, null, this.f70602T) : this.f70592K.m136118d0(this.f70601S);
        } else if (this.f70610Y != 0) {
            C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid=" + this.f70607W0 + " = loadDataLocal courseId = " + this.f70604V + " ; folderId= " + this.f70610Y);
            if (this.f70607W0) {
                listM136098J = this.f70592K.m136099K(this.f27011g, 6, this.f70610Y, null, this.f70604V, this.f70602T);
            } else if (this.f70613Z0 == 0) {
                listM136098J = this.f70592K.m136103O(this.f70601S, this.f70610Y, this.f70604V);
            } else {
                int i12 = this.f70604V;
                if (i12 == 5) {
                    listM136098J = this.f70592K.m136137p(this.f70615a1, this.f70610Y);
                } else {
                    List<NoticeInfo> listM136103O = this.f70592K.m136103O(this.f70601S, this.f70610Y, i12);
                    if (C33960f.m137131g(listM136103O) || listM136103O.size() <= 0) {
                        i11 = 0;
                    } else {
                        Iterator<NoticeInfo> it = listM136103O.iterator();
                        i11 = 0;
                        while (it.hasNext()) {
                            if (it.next().getFoldId() > 0) {
                                i11++;
                            }
                        }
                        listM136103O.clear();
                    }
                    listM136098J = i11 > 1 ? this.f70592K.m136102N(this.f70601S, this.f70610Y, this.f70604V) : this.f70592K.m136103O(this.f70601S, this.f70610Y, this.f70604V);
                }
            }
        } else if (this.f70625h1 != null) {
            C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid=" + this.f70607W0 + " = loadDataLocal courseId = " + this.f70604V);
            if (this.f70625h1.isMirror == 1) {
                sb2 = new StringBuilder();
                str = "fyjxcourseId";
            } else {
                sb2 = new StringBuilder();
                str = "courseId";
            }
            sb2.append(str);
            sb2.append(this.f70625h1.f23564id);
            String string = sb2.toString();
            listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 5, 0, string, this.f70602T) : this.f70592K.m136096H(this.f70601S, this.f70625h1.clazzList == null ? "0" : "1", string);
        } else if (!C26117w.m106867s(this.f70620d1)) {
            String str2 = "circleId" + this.f70620d1;
            C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid=" + this.f70607W0 + " = loadDataLocal groupId = " + this.f70620d1);
            listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 8, 0, str2, this.f70602T) : this.f70592K.m136096H(this.f70601S, "", str2);
            Iterator<NoticeInfo> it2 = listM136098J.iterator();
            while (it2.hasNext()) {
                NoticeInfo next = it2.next();
                if (next.getSend_sign() == 1 && next.getSendTag() == 0) {
                    it2.remove();
                }
            }
        } else if (this.f70608X == C10883e.f36826J) {
            C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid=" + this.f70607W0 + " = loadDataLocal FROM_JS_EXECUTOR = " + this.f70604V);
            int i13 = this.f70604V;
            if (i13 == 0) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 0, 0, null, this.f70602T) : this.f70592K.m136107S(this.f70601S);
            } else if (i13 == 1) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 1, 0, null, this.f70602T) : this.f70592K.m136106R(this.f70601S);
            } else if (i13 == 2) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 2, 0, null, this.f70602T) : this.f70592K.m136104P(this.f70601S, 1000);
            } else if (i13 == 3) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 3, 0, null, this.f70602T) : this.f70592K.m136105Q(this.f70601S);
            } else if (i13 == 6) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 9, 0, null, this.f70602T) : this.f70592K.m136116b0(this.f70601S);
            }
        } else {
            C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid=" + this.f70607W0 + " = loadDataLocal 5 = " + this.f70604V);
            int i14 = this.f70604V;
            if (i14 == 0) {
                if (this.f70607W0) {
                    listM136098J = this.f70592K.m136098J(this.f27011g, 0, 0, null, this.f70602T);
                } else if (this.f70613Z0 == 0) {
                    int iM74962b = C19064d.m74961a().m74962b();
                    listM136098J = this.f70592K.m136110V(this.f70601S, iM74962b > 20 ? iM74962b + "" : "20");
                } else {
                    listM136098J = this.f70592K.m136108T(this.f70601S);
                }
            } else if (i14 == 1) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 1, 0, null, this.f70602T) : this.f70592K.m136115a0(this.f70601S);
            } else if (i14 == 2) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 2, 0, null, this.f70602T) : this.f70613Z0 == 0 ? this.f70592K.m136113Y(this.f70601S, 1000) : this.f70592K.m136109U(this.f70601S, 1000);
            } else if (i14 == 3) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 3, 0, null, this.f70602T) : this.f70592K.m136114Z(this.f70601S);
            } else if (i14 == 4) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 4, 0, null, this.f70602T) : this.f70613Z0 == 0 ? this.f70592K.m136112X(this.f70601S, 0) : this.f70592K.m136111W(this.f70601S, 0);
            } else if (i14 == 5) {
                listM136098J = this.f70592K.m136123h0(this.f70615a1);
            } else if (i14 == 6) {
                listM136098J = this.f70607W0 ? this.f70592K.m136098J(this.f27011g, 9, 0, null, this.f70602T) : this.f70592K.m136116b0(this.f70601S);
            }
        }
        if (!C33960f.m137131g(listM136098J)) {
            for (NoticeInfo noticeInfo : listM136098J) {
                if (noticeInfo != null) {
                    noticeInfo.setToNames((List) C40262a.m163449b(noticeInfo.getToNameStr(), new C19295e1().m2969g()));
                    noticeInfo.setExtendParam((ExtendParam) C40262a.m163449b(noticeInfo.getExtendParamStr(), new C19298f1().m2969g()));
                    noticeInfo.setIssuingArray((List) C40262a.m163449b(noticeInfo.getIssuingArrayStr(), new C19301g1().m2969g()));
                    noticeInfo.setReceiverArray((ArrayList) C40262a.m163449b(noticeInfo.getReceiverArrayStr(), new C19304h1().m2969g()));
                }
            }
            arrayList.addAll(listM136098J);
            this.f70601S = listM136098J.get(listM136098J.size() - 1).getId() + "";
            this.f70602T = this.f70602T + listM136098J.size();
        }
        C6335d.m22919d().m23008u().mo22909i(f70574t1, uuidRandomUUID + "=uuid=loadDataLocal finish = " + arrayList.size() + "; inpage = " + isAdded() + ";lastid = " + this.f70601S);
        return arrayList;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    @Subscribe
    public void updateUnReadNoticeCount(C33992n event) {
        m76015Rb(true);
    }

    /* renamed from: Jb */
    private void m75995Jb() {
        NoticeListNewAdapter noticeListNewAdapter = new NoticeListNewAdapter(this.f70624h, this.f70600R);
        this.f70632l = noticeListNewAdapter;
        noticeListNewAdapter.m76186t(this.f70608X);
        this.f70632l.m76190x(this.f70617b1);
        this.f70632l.m76191y(this.f70613Z0);
        this.f70632l.m76185s(this);
        this.f70632l.m76189w(this);
        this.f70630k.setAdapter(this.f70632l);
    }

    /* renamed from: Nb */
    private void m76005Nb() {
        this.f70630k.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f70630k.setFocusableInTouchMode(false);
        this.f70630k.setFocusable(false);
        this.f70630k.setHasFixedSize(true);
        this.f70630k.getItemAnimator().setAddDuration(0L);
        this.f70630k.getItemAnimator().setChangeDuration(0L);
        this.f70630k.getItemAnimator().setMoveDuration(0L);
        this.f70630k.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f70630k.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f70630k.setSwipeMenuCreator(this.f70639o1);
        this.f70630k.setOnItemMenuClickListener(this.f70641p1);
        this.f70630k.addOnScrollListener(new C19325o1());
        this.f70630k.setOnItemLongClickListener(new C19281a());
        this.f70630k.setOnItemClickListener(new C19284b());
    }

    /* renamed from: Ob */
    private void m76008Ob() {
        this.f70640p.setVisibility(0);
        this.f70640p.setOnClickListener(this);
        if (!this.f70607W0) {
            new Handler().postDelayed(new RunnableC19322n1(), 300L);
        }
        if (C26117w.m106867s(this.f70616b0)) {
            this.f70648t.setVisibility(0);
            this.f70648t.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8096R.drawable.cl_ic_write_topic_24dp, 0);
            this.f70648t.setOnClickListener(this);
        }
        if (this.f70608X != C10883e.f36883u || this.f70607W0) {
            this.f70644r.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f70644r.setEnabled(false);
            this.f70649u.setVisibility(8);
            Course course = this.f70625h1;
            if (!C26117w.m106867s(course == null ? "" : course.f23564id)) {
                this.f70644r.setText(getResources().getString(C8207R.string.pcenter_contents_Notice));
                this.f70648t.setContentDescription("写通知");
            } else if (!C26117w.m106867s(this.f70620d1)) {
                this.f70644r.setText(getResources().getString(C8207R.string.pcenter_group_Notice));
                this.f70648t.setContentDescription("写通知");
            } else if (this.f70605V0) {
                this.f70644r.setText(getResources().getString(C8207R.string.message_notice_sendNotice));
                this.f70648t.setContentDescription("写站内信函");
            } else if (this.f70610Y == 0 || C26117w.m106867s(this.f70612Z)) {
                int i11 = this.f70604V;
                if (i11 == 0) {
                    this.f70644r.setText(getResources().getString(C8207R.string.pcenter_notes_all));
                } else if (i11 == 1) {
                    this.f70644r.setText(getResources().getString(C8207R.string.pcenter_contents_Notice));
                    this.f70648t.setContentDescription("写通知");
                } else if (i11 == 2) {
                    this.f70644r.setText(getResources().getString(C8207R.string.pcenter_letter));
                } else if (i11 == 3) {
                    this.f70644r.setText(getResources().getString(C8207R.string.pcenter_notice_shenpi));
                } else if (i11 == 4) {
                    this.f70644r.setText(getResources().getString(C8207R.string.pcenter_notice_unread));
                } else if (i11 == 5) {
                    this.f70644r.setText(getResources().getString(C8207R.string.notice_correspondence));
                    this.f70648t.setVisibility(8);
                    this.f70649u.setVisibility(8);
                } else if (i11 == 6) {
                    this.f70644r.setText(getResources().getString(C8207R.string.pcenter_notice_official));
                }
            } else {
                this.f70644r.setText(this.f70612Z);
                if (C26117w.m106867s(this.f70616b0)) {
                    this.f70644r.setEnabled(true);
                    this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
                    this.f70644r.setCompoundDrawablePadding((int) C6514d.m23592a(this.f70624h, 5.0f));
                    this.f70644r.setOnClickListener(this);
                    this.f70581A = new C19728d(getActivity(), this.f70644r);
                    this.f70649u.setVisibility(0);
                    this.f70649u.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
                    this.f70649u.setOnClickListener(this);
                }
            }
        } else {
            this.f70644r.setText(getResources().getString(C8207R.string.pcenter_notes_all));
            this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            this.f70644r.setCompoundDrawablePadding((int) C6514d.m23592a(this.f70624h, 5.0f));
            this.f70644r.setOnClickListener(this);
            this.f70649u.setVisibility(0);
            this.f70649u.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
            this.f70649u.setOnClickListener(this);
            this.f70648t.setContentDescription("写站内信函");
            this.f70581A = new C19728d(getActivity(), this.f70644r);
        }
        if (ServiceAppConfig.getCurConfig().getNoSendXxtMail() == 1) {
            this.f70648t.setVisibility(4);
        }
        if (C26117w.m106867s(this.f70620d1)) {
            return;
        }
        Group group = this.f70621e1;
        if (group == null || group.getGroupAuth().getShowActivityManage() == 1) {
            this.f70648t.setVisibility(0);
        } else {
            this.f70648t.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rb */
    public void m76015Rb(boolean reload) {
        if (this.f70616b0 != null) {
            m76104Tb(reload);
            return;
        }
        m76113fc();
        m76115gc();
        m76116hc();
        m76118jc();
        m76120kc();
        C40496a.m164886b().mo31222a(new C19292d1(reload)).mo31204a(this, new C19286b1(reload));
    }

    /* renamed from: Wb */
    public static NoticeListFragment m76026Wb(Bundle args) {
        NoticeListFragment noticeListFragment = new NoticeListFragment();
        noticeListFragment.setArguments(args);
        return noticeListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xb */
    public void m76029Xb() {
        if (this.f70636n.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f70630k.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (((this.f70630k.getAdapter().getItemCount() - this.f70630k.getHeaderCount()) - this.f70630k.getFooterCount()) - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f70636n.m31681c();
        } else {
            this.f70636n.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dc */
    public void m76043dc(NoticeInfo noticeInfo, int status) {
        NoticeOperInfo noticeOperInfoM75105w = this.f70595N.m75105w(noticeInfo, status);
        if (noticeOperInfoM75105w != null) {
            this.f70593L.m136166n(noticeOperInfoM75105w);
            C35157c.m139515a(this.f70624h.getApplicationContext(), "===insertUnreadRecord===" + noticeOperInfoM75105w.getId() + "---" + noticeOperInfoM75105w.getIsread());
        }
    }

    /* renamed from: fb */
    private void m76047fb() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f70636n = loadMoreFooter;
        this.f70630k.m131409b(loadMoreFooter);
        this.f70630k.setLoadMoreView(this.f70636n);
        this.f70630k.setAutoLoadMore(true);
        this.f70636n.mo31679a(this.f70635m1);
        this.f70630k.setLoadMoreListener(this.f70635m1);
        this.f70636n.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m76050hb(JSONArray array, NoticeInfo noticeInfo) {
        if (array == null || noticeInfo == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C33668q.f128738h, noticeInfo.getId());
            jSONObject.put("idCode", noticeInfo.getIdCode());
            jSONObject.put("sendTag", noticeInfo.getSendTag());
            array.put(jSONObject);
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22907e(f70574t1, "addNoticeToArray e = " + e11);
        }
    }

    /* renamed from: ib */
    private void m76052ib() {
        if (this.f27010f != null) {
            this.f70638o.setVisibility(8);
            return;
        }
        m76114gb();
        View viewInflate = LayoutInflater.from(this.f70624h).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f70653y = viewInflate;
        if (viewInflate != null) {
            if (this.f70608X == C10883e.f36883u) {
                ((TextView) viewInflate.findViewById(C8207R.id.tvSearchText)).setText(C8207R.string.notice_search_bar_text);
            }
            this.f70653y.setOnClickListener(new ViewOnClickListenerC19296f());
        }
        if (this.f70604V != 5) {
            this.f70630k.m131410c(this.f70653y);
        }
    }

    /* renamed from: jb */
    private void m76054jb(View view) {
        this.f70638o = C6783l.m24761k(view, C8207R.id.rl_titleBar);
        this.f70640p = (TextView) C6783l.m24761k(view, C8207R.id.btnLeft);
        this.f70642q = C6783l.m24761k(view, C8207R.id.ll_title);
        this.f70644r = (AutoSizeTextView) C6783l.m24761k(view, C8207R.id.tvTitle);
        this.f70646s = C6783l.m24761k(view, C8207R.id.ll_status);
        this.f70648t = (Button) C6783l.m24761k(view, C8207R.id.btnRight2);
        this.f70649u = (Button) C6783l.m24761k(view, C8207R.id.btnRight);
        this.f70630k = (SwipeRecyclerView) C6783l.m24761k(view, C8207R.id.listView);
        this.f70650v = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f70651w = C6783l.m24761k(view, C8207R.id.viewReload);
        this.f70652x = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
        this.f70654z = (RelativeLayout) C6783l.m24761k(view, C8207R.id.listBackground);
        this.f70650v.setVisibility(8);
        this.f70644r.setAutoSizeEnable(true);
        this.f70634m = (SmartRefreshLayout) C6783l.m24761k(view, C8207R.id.refresh_layout);
        if (!C26117w.m106867s(this.f70620d1)) {
            this.f70654z.setBackgroundResource(C8207R.color.color_f5f6f8);
        }
        this.f70634m.mo121848U(new C19338v());
        m76047fb();
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m76056l9(NoticeListFragment noticeListFragment, List list, List list2) {
        if (list2 == list) {
            noticeListFragment.f70632l.notifyDataSetChanged();
        } else {
            noticeListFragment.getClass();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lc */
    public void m76058lc() {
        if (this.f70605V0) {
            C24204b.m98696R();
        } else if (this.f70604V == 0) {
            C24204b.m98742w();
        }
        if (this.f70625h1 != null) {
            Intent intent = new Intent(this.f70624h, (Class<?>) CreateNoticeEditorActivity.class);
            Bundle bundle = new Bundle();
            C12265d.m47318b().m47322e("course", this.f70625h1);
            bundle.putInt("mFrom", 1);
            intent.putExtra("args", bundle);
            startActivityForResult(intent, 21);
            return;
        }
        if (!C26117w.m106867s(this.f70620d1)) {
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f70621e1);
            selPersonInfo.list_group.addAll(arrayList);
            Intent intent2 = new Intent(this.f70624h, (Class<?>) CreateNoticeEditorActivity.class);
            intent2.putExtra(C33665n.f128666z, selPersonInfo);
            intent2.putExtra("canChangeReceiver", false);
            intent2.putExtra(C10883e.f36843a, C10883e.f36833Q);
            intent2.putExtra("tag", "circleId" + this.f70620d1);
            startActivityForResult(intent2, 21);
            return;
        }
        if (!C26117w.m106865q(this.f70603U)) {
            Intent intent3 = new Intent(this.f70624h, (Class<?>) CreateNoticeEditorActivity.class);
            Bundle bundleExtra = this.f70624h.getIntent().getBundleExtra("extraArgs");
            if (bundleExtra != null) {
                intent3.putExtras(bundleExtra);
            }
            startActivityForResult(intent3, 21);
            return;
        }
        Intent intent4 = new Intent(this.f70624h, (Class<?>) CreateNoticeEditorActivity.class);
        if ((this.f70604V == 1 && this.f70611Y0 == 1) || this.f70598P0 == 1) {
            intent4.putExtra("from_common", 1);
        }
        if (this.f70608X == C10883e.f36826J) {
            intent4.putExtra("receiver_type", this.f70619c1);
        }
        intent4.putExtra(C10883e.f36843a, C10883e.f36887w);
        startActivityForResult(intent4, 21);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yb */
    public void m76085yb(final NoticeInfo noticeInfo) {
        if (noticeInfo == null) {
            return;
        }
        if (this.f70605V0) {
            C24204b.m98691M();
        } else {
            int i11 = this.f70604V;
            if (i11 == 1) {
                C24204b.m98699U();
            } else if (i11 == 3) {
                C24204b.m98745z();
            }
        }
        this.f70630k.m131421s();
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            C40496a.m164886b().mo31222a(new C19329q0(noticeInfo)).mo31204a(this, new C19327p0(noticeInfo));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zb */
    public void m76088zb(NoticeInfo noticeInfo, JSONArray sb2) {
        if (C33960f.m137136l(this.f70624h)) {
            C19075a.m75128q().m75161k(this, null, sb2, new C19333s0(noticeInfo));
        } else {
            m76038bc(noticeInfo);
        }
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: A1 */
    public void mo75712A1(final NoticeInfo noticeInfo) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.message_notice_recall_message)).m24869N(getString(C8207R.string.message_notice_recall), new DialogInterfaceOnClickListenerC19288c0(noticeInfo)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* renamed from: Ab */
    public void m76089Ab() {
        if (this.f70637n1 || !this.f70636n.m31680b()) {
            return;
        }
        this.f70637n1 = true;
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f70635m1;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
    }

    /* renamed from: Bb */
    public final void m76090Bb(List<Runnable> actions, int position) {
        if (position < 0 || position >= actions.size()) {
            return;
        }
        actions.get(position).run();
    }

    /* renamed from: Cb */
    public final void m76091Cb() {
        Folders foldersM136035n = this.f70591J.m136035n(this.f70610Y + "");
        if (foldersM136035n == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(52);
        sourceData.setFolders(foldersM136035n);
        C13449m.m51823M(this.f70624h, sourceData);
    }

    /* renamed from: Fb */
    public NoticeOperInfo m76094Fb(NoticeInfo noticeInfo, int status) {
        if (noticeInfo == null) {
            return null;
        }
        NoticeOperInfo noticeOperInfo = new NoticeOperInfo();
        noticeOperInfo.setId(noticeInfo.getId());
        noticeOperInfo.setStatus(status);
        noticeOperInfo.setInsert_time(System.currentTimeMillis());
        noticeOperInfo.setIdCode(noticeInfo.getIdCode());
        noticeOperInfo.setTop(noticeInfo.getTop());
        noticeOperInfo.setIsread(noticeInfo.getIsread());
        noticeOperInfo.setFolderId(noticeInfo.getFolderId());
        noticeOperInfo.setSendTag(noticeInfo.getSendTag());
        noticeOperInfo.setRedDot(1);
        return noticeOperInfo;
    }

    /* renamed from: Gb */
    public final void m76095Gb(final NoticeInfo noticeInfo, int menuPosition) {
        ArrayList arrayList = new ArrayList();
        if (noticeInfo.getSendTag() == 1) {
            if (noticeInfo.getStatus() != 1) {
                arrayList.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f71906a.mo75712A1(noticeInfo);
                    }
                });
                arrayList.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f71909a.mo75715H0(noticeInfo);
                    }
                });
            } else {
                arrayList.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f71913a.mo75715H0(noticeInfo);
                    }
                });
            }
        } else if (noticeInfo.getRedDot() == 1) {
            arrayList.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.i0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71922a.mo75724l1(noticeInfo);
                }
            });
            arrayList.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71930a.mo75715H0(noticeInfo);
                }
            });
        } else {
            arrayList.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f72070a.mo75715H0(noticeInfo);
                }
            });
        }
        m76090Bb(arrayList, menuPosition);
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: H0 */
    public void mo75715H0(final NoticeInfo noticeInfo) {
        new CustomerDialog(this.f70624h).m24858C(getString(C8207R.string.notice_trash_delete_tip)).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C8207R.string.delete_resource), new DialogInterfaceOnClickListenerC19324o0(noticeInfo)).show();
    }

    /* renamed from: Hb */
    public void m76096Hb(NoticeInfo noticeInfo, int menuPosition) {
        if (this.f70608X == C10883e.f36853f) {
            m76095Gb(noticeInfo, menuPosition);
        } else {
            m76097Ib(noticeInfo, menuPosition);
        }
    }

    /* renamed from: Ib */
    public final void m76097Ib(NoticeInfo noticeInfo, int menuPosition) {
        if (menuPosition == 0) {
            m76134rc(noticeInfo);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f70608X == C10883e.f36826J) {
            m76122mb(noticeInfo, arrayList);
        } else {
            m76121lb(noticeInfo, arrayList);
        }
        m76090Bb(arrayList, menuPosition - 1);
    }

    /* renamed from: Kb */
    public final void m76098Kb() {
        NoticeDraftsHeader noticeDraftsHeader = new NoticeDraftsHeader(getContext());
        this.f70586E = noticeDraftsHeader;
        noticeDraftsHeader.setIcon(C8207R.drawable.ic_notice_list_collect_folder);
        this.f70586E.setLabel(getString(C8207R.string.common_collection));
        this.f70586E.setLabelTextColor(getResources().getColor(C8207R.color.color_333333));
        this.f70586E.setOnClickListener(new ViewOnClickListenerC19331r0());
        this.f70586E.m77531a();
        if (this.f70604V != 5) {
            this.f70630k.m131410c(this.f70586E);
        }
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem.InterfaceC19703e
    /* renamed from: L8 */
    public void mo76099L8(Folders folders) {
        this.f70630k.m131421s();
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        folders.setTop(1);
        this.f70591J.m136038q(folders);
        this.f70600R.remove(folders);
        this.f70600R.add(0, folders);
        this.f70632l.notifyDataSetChanged();
        if (C33960f.m137136l(this.f70624h)) {
            C19075a.m75128q().m75148T(this, folders.getUuid(), null, "1", new C19315l0(folders));
        } else {
            m76112ec(folders, 1);
        }
    }

    /* renamed from: Mb */
    public final void m76100Mb() {
        this.f70652x.m41461a();
        this.f70652x.setTipText(getString(C8207R.string.has_no_data));
        TextView textView = (TextView) this.f70652x.findViewById(C8207R.id.tv_no_data_tip);
        textView.setTextColor(Color.parseColor(WheelView.f45511y));
        textView.setTextSize(16.0f);
    }

    /* renamed from: Pb */
    public final void m76101Pb() {
        NoticeDraftsHeader noticeDraftsHeader = new NoticeDraftsHeader(getContext());
        this.f70587F = noticeDraftsHeader;
        noticeDraftsHeader.setIcon(C8207R.drawable.ic_notice_recycle);
        this.f70587F.setLabel(getString(C8207R.string.common_trash));
        this.f70587F.setLabelTextColor(getResources().getColor(C8207R.color.color_333333));
        this.f70587F.setOnClickListener(new ViewOnClickListenerC19300g0());
        this.f70587F.m77531a();
        if (this.f70604V != 5) {
            this.f70630k.m131410c(this.f70587F);
        }
    }

    /* renamed from: Qb */
    public final void m76102Qb(final List<Parcelable> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C19073m.m75081t(getContext()).m75085D(UUID.randomUUID().toString(), list).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.notify.ui.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NoticeListFragment.m76056l9(this.f72072a, list, (List) obj);
            }
        });
    }

    /* renamed from: Tb */
    public final void m76104Tb(boolean reload) {
        ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74868j(AccountManager.m97946E().m97969F().getPuid(), this.f70616b0, this.f27011g, reload ? "0" : this.f70618c0, "20").observe(getViewLifecycleOwner(), new C19283a1(reload));
    }

    /* renamed from: Ub */
    public final void m76105Ub(NoticeInfo noticeInfo1, Folders folders1) {
        if (noticeInfo1 == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new C19341w0(noticeInfo1, folders1)).mo31204a(this, new C19339v0(noticeInfo1, folders1));
    }

    /* renamed from: Vb */
    public final void m76106Vb(Folders folders, String noticeIds, String idCodes) {
        if (C33960f.m137136l(this.f70624h)) {
            C19075a.m75128q().m75154d(this, folders == null ? null : folders.getUuid(), noticeIds, idCodes, new C19343x0(idCodes));
        } else {
            m76110cc(idCodes);
        }
    }

    /* renamed from: Zb */
    public final void m76108Zb() {
        new C3185a().m5473g(Arrays.asList(this.f70614a0 == 1 ? new String[]{getString(C8207R.string.forward_shard)} : (this.f70610Y == 0 || C26117w.m106867s(this.f70612Z)) ? new String[]{getString(C8207R.string.public_new_folder), getString(C8207R.string.menu_group_list_edit), getString(C8207R.string.message_btn_clear_dot), getString(C8207R.string.public_settings)} : new String[]{getString(C8207R.string.forward_shard), getString(C8207R.string.menu_group_list_edit)})).m5471e(getResources().getDrawable(C8096R.mipmap.cl_toolbar_menu_background_r20dp)).m5475i(new C19332s()).m5479m(this.f70649u, 0, -C33961g.m137143a(this.f70624h, 2.0f), 8388693);
    }

    /* renamed from: ac */
    public final void m76109ac(NoticeInfo noticeInfo) {
        if (this.f70605V0) {
            C24204b.m98695Q();
        }
        this.f70630k.m131421s();
        if (!C33960f.m137136l(this.f70624h)) {
            C6518a.m23605j(this.f70624h, C25727R.string.message_no_network).m23623s();
            return;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        this.f70596O.m77455H(noticeInfo.getId() + "", noticeInfo.getUuid(), noticeInfo.getIdCode()).observe(this, new C19309j0(noticeInfo));
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: b1 */
    public void mo75721b1(NoticeInfo noticeInfo) {
        if (this.f70605V0) {
            C24204b.m98692N();
        } else {
            int i11 = this.f70604V;
            if (i11 == 1) {
                C24204b.m98701W();
            } else if (i11 == 3) {
                C24204b.m98680B();
            }
        }
        this.f70630k.m131421s();
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        noticeInfo.setTop(0);
        this.f70592K.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
        m76015Rb(true);
        if (!C33960f.m137136l(this.f70624h)) {
            m76043dc(noticeInfo, 1);
            return;
        }
        this.f70596O.m77472g(noticeInfo.getId() + "", noticeInfo.getIdCode(), noticeInfo.getUuid()).observe(this, new C19294e0(noticeInfo));
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem.InterfaceC19703e
    /* renamed from: e2 */
    public void mo76111e2(Folders folders) {
        this.f70630k.m131421s();
        Intent intent = new Intent(getActivity(), (Class<?>) NoticeListFolderActivity.class);
        intent.putExtra("noticeFolder", folders);
        startActivityForResult(intent, 26);
    }

    /* renamed from: ec */
    public final void m76112ec(Folders folders, int status) {
        NoticeFolderOperInfo noticeFolderOperInfoM75102s = this.f70595N.m75102s(folders, status);
        if (noticeFolderOperInfoM75102s != null) {
            this.f70594M.m136050n(noticeFolderOperInfoM75102s);
        }
    }

    /* renamed from: gb */
    public final void m76114gb() {
        NoticeSyncHeader noticeSyncHeader = new NoticeSyncHeader(getContext());
        this.f70583C = noticeSyncHeader;
        this.f70630k.m131410c(noticeSyncHeader);
    }

    /* renamed from: gc */
    public final void m76115gc() {
        if (this.f70604V == 5 || ServiceAppConfig.getCurConfig().getNoSendXxtMail() == 1) {
            this.f70585D.m77531a();
        } else {
            C40496a.m164886b().mo31222a(new C19328q()).mo31204a(this, new C19326p());
        }
    }

    /* renamed from: hc */
    public final void m76116hc() {
        if (C26119y.m106919e0(this.f70624h)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C19308j()).mo31204a(this, new C19305i());
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: i0 */
    public void mo75723i0(NoticeInfo noticeInfo) {
        if (this.f70605V0) {
            C24204b.m98694P();
        } else {
            int i11 = this.f70604V;
            if (i11 == 1) {
                C24204b.m98702X();
            } else if (i11 == 3) {
                C24204b.m98682D();
            }
        }
        this.f70630k.m131421s();
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        noticeInfo.setTop(1);
        this.f70600R.remove(noticeInfo);
        Iterator<Parcelable> it = this.f70600R.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            if (it.next() instanceof Folders) {
                i12++;
            }
        }
        this.f70600R.add(i12, noticeInfo);
        this.f70632l.notifyDataSetChanged();
        this.f70592K.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
        if (!C33960f.m137136l(this.f70624h)) {
            m76043dc(noticeInfo, 1);
            return;
        }
        this.f70596O.m77463P(noticeInfo.getId() + "", noticeInfo.getUuid(), noticeInfo.getIdCode()).observe(this, new C19291d0(noticeInfo));
    }

    /* renamed from: ic */
    public final void m76117ic() {
        if (this.f70609X0 != 0) {
            NoticeInfo noticeInfoM136094F = this.f70592K.m136094F(this.f70609X0 + "");
            if (noticeInfoM136094F != null) {
                Iterator<Parcelable> it = this.f70600R.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Parcelable next = it.next();
                    if (next instanceof NoticeInfo) {
                        NoticeInfo noticeInfo = (NoticeInfo) next;
                        if (noticeInfo.getId() == this.f70609X0) {
                            noticeInfo.setIsread(noticeInfoM136094F.getIsread());
                            noticeInfo.setRedDot(noticeInfoM136094F.getRedDot());
                            noticeInfo.setCount_read(noticeInfoM136094F.getCount_read());
                            noticeInfo.setLogo(noticeInfoM136094F.getLogo());
                            noticeInfo.setIsProcess(noticeInfoM136094F.getIsProcess());
                            break;
                        }
                    }
                }
            }
            this.f70632l.notifyDataSetChanged();
        }
    }

    /* renamed from: jc */
    public final void m76118jc() {
        if (this.f70604V == 5) {
            this.f70589H.m77562a();
        } else {
            C40496a.m164886b().mo31222a(new C19317m()).mo31204a(this, new C19314l());
        }
    }

    /* renamed from: kb */
    public final void m76119kb(int noticeId, int folderId) {
        Intent intent = new Intent(getActivity(), (Class<?>) NoticeFolderBatchEditingActivity.class);
        intent.putExtra("lastGetId", this.f70601S);
        intent.putExtra("isShow", this.f70604V);
        Course course = this.f70625h1;
        intent.putExtra("courseId", course == null ? 0 : course.getId());
        intent.putExtra("groupId", this.f70620d1);
        Course course2 = this.f70625h1;
        intent.putParcelableArrayListExtra("clazzList", course2 == null ? null : course2.clazzList);
        intent.putExtra("tag", this.f70603U);
        intent.putExtra("from", this.f70608X);
        intent.putExtra("folderId", folderId);
        intent.putExtra("isSendNotice", this.f70605V0);
        intent.putExtra("longClickNoticeID", noticeId);
        intent.putExtra("longClickFolderID", folderId);
        intent.putExtra("KEY_SCROLL_POSITION", this.f70629j1);
        intent.putExtra("KEY_SCROLL_OFFSET", this.f70631k1);
        C12265d.m47318b().m47322e("mListData", new ArrayList(this.f70600R));
        startActivityForResult(intent, 24);
        C24204b.m98740u();
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: l1 */
    public void mo75724l1(NoticeInfo noticeInfo) {
        int i11 = this.f70604V;
        if (i11 == 1) {
            C24204b.m98707b();
        } else if (i11 == 3) {
            C24204b.m98683E();
        }
        this.f70630k.m131421s();
        C40496a.m164886b().mo31222a(new C19303h0(noticeInfo)).mo31204a(this, new C19297f0(noticeInfo));
    }

    /* renamed from: mc */
    public void m76123mc(NoticeInfo info) {
        this.f70597P.execute(new RunnableC19306i0(info));
    }

    /* renamed from: nb */
    public final void m76124nb() {
        if (this.f70610Y == 0 || C26117w.m106867s(this.f70612Z)) {
            this.f70644r.setText(getResources().getString(C8207R.string.pcenter_notes_all));
        } else {
            this.f70644r.setText(this.f70612Z);
        }
        this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f70604V = 0;
        m76015Rb(true);
    }

    /* renamed from: nc */
    public final void m76125nc() {
        int i11 = this.f70604V;
        if (i11 == 0) {
            m76129pc(0);
            return;
        }
        if (i11 == 1) {
            m76129pc(1);
            return;
        }
        if (i11 == 2) {
            m76129pc(2);
            return;
        }
        if (i11 == 3) {
            m76129pc(3);
        } else if (i11 == 4) {
            m76129pc(4);
        } else if (i11 == 6) {
            m76129pc(5);
        }
    }

    /* renamed from: ob */
    public final void m76126ob() {
        this.f70644r.setText(getResources().getString(C8207R.string.pcenter_notice_shenpi));
        this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f70604V = 3;
        m76015Rb(true);
        C24204b.m98743x();
    }

    /* renamed from: oc */
    public void m76127oc(String msg, InterfaceC24110v operable) {
        CustomerDialog customerDialog = new CustomerDialog(this.f70624h);
        customerDialog.m24858C(msg);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.message_btn_clear, new DialogInterfaceOnClickListenerC19340w(operable));
        customerDialog.show();
    }

    @Subscribe
    public void onCreateNoticeFolder(C33979a event) {
        if (this.f70610Y != 0) {
            return;
        }
        Folders foldersM137258a = event.m137258a();
        if (this.f70600R.contains(foldersM137258a)) {
            return;
        }
        for (int i11 = 0; i11 < this.f70600R.size(); i11++) {
            Parcelable parcelable = this.f70600R.get(i11);
            if (parcelable instanceof Folders) {
                if (((Folders) parcelable).getTop() == 0) {
                    this.f70600R.add(i11, foldersM137258a);
                    return;
                }
            } else if (parcelable instanceof NoticeInfo) {
                this.f70600R.add(i11, foldersM137258a);
                return;
            }
        }
    }

    @Subscribe
    public void onGoToTop(C38152b event) {
        if (!this.f70606W && event.m157074a() == 4 && getUserVisibleHint()) {
            this.f70606W = true;
            this.f70624h.onBackPressed();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onNoticeSync(C33985g event) throws Resources.NotFoundException {
        if (this.f27010f != null || event == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f70574t1, "NoticeSyncEvent = " + event);
        if (event.m137271b() == 0) {
            if (this.f70605V0 || this.f70610Y != 0) {
                return;
            }
            this.f70634m.mo121881n0(false);
            if (event.m137273d()) {
                this.f70583C.setStatus(0);
                return;
            }
            if (this.f70634m.mo121860d()) {
                return;
            }
            if (!C26117w.m106852d(event.m137272c(), "0")) {
                this.f70650v.setVisibility(0);
                return;
            } else {
                this.f70642q.setVisibility(8);
                this.f70646s.setVisibility(0);
                return;
            }
        }
        if (event.m137271b() == 1) {
            if (!this.f70605V0 && this.f70610Y == 0 && event.m137273d()) {
                m76015Rb(true);
                return;
            }
            return;
        }
        if (event.m137271b() == 2) {
            if (C26117w.m106852d(event.m137272c(), "0") || this.f70605V0 || this.f70625h1 != null || this.f70608X == C10883e.f36826J || !C26117w.m106867s(this.f70620d1)) {
                int iM137270a = event.m137270a();
                if (!this.f70645r1 || this.f70633l1 < 20) {
                    C6335d.m22919d().m23008u().mo22909i(f70574t1, "SYNC_FINISH count== " + iM137270a);
                    if (iM137270a > 0) {
                        m76015Rb(true);
                    } else {
                        this.f70650v.setVisibility(8);
                        this.f70651w.setVisibility(8);
                        if (this.f70600R.isEmpty()) {
                            m76136sc();
                        } else {
                            this.f70652x.setVisibility(8);
                        }
                        this.f70634m.mo121849V();
                        this.f70632l.notifyDataSetChanged();
                    }
                    this.f70645r1 = true;
                } else {
                    C6335d.m22919d().m23008u().mo22909i(f70574t1, "onceSync mFirstVisibleItem else");
                }
            } else if (C26117w.m106852d(event.m137272c(), "1")) {
                m76117ic();
                m76116hc();
                this.f70650v.setVisibility(8);
            }
            if (this.f70605V0 || this.f70610Y != 0) {
                return;
            }
            if (event.m137273d()) {
                this.f70583C.setStatus(1);
            }
            this.f70628j.postDelayed(new RunnableC19307i1(), 150L);
        }
    }

    @Subscribe
    public void onRefreshNoticeListSync(C33989k event) {
        if (this.f27010f == null && this.f70610Y == 0 && !this.f70605V0) {
            this.f70628j.postDelayed(new RunnableC19310j1(event), 500L);
        }
    }

    /* renamed from: pb */
    public final void m76128pb() {
        this.f70644r.setText(getResources().getString(C8207R.string.pcenter_letter));
        this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f70604V = 2;
        m76015Rb(true);
    }

    /* renamed from: pc */
    public final void m76129pc(int type) {
        int i11;
        this.f70581A.m77711d(this.f70643q1);
        if (this.f70581A.m77710c()) {
            i11 = C8207R.drawable.blue_ic_down;
            this.f70581A.m77709b();
        } else {
            int i12 = C8207R.drawable.blue_ic_up;
            this.f70581A.m77712e(type);
            i11 = i12;
        }
        this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, i11, 0);
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem.InterfaceC19703e
    /* renamed from: q4 */
    public void mo76130q4(Folders folders) throws InterruptedException {
        if (folders == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f70574t1, " deleteNoticeFolders " + folders.getNoticeCount());
        if (folders.getNoticeCount() == 0) {
            m76144xb(folders);
        } else {
            new CustomerDialog(this.f70624h).m24858C(getString(C8207R.string.pcenter_folder_delete)).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C8207R.string.delete_resource), new DialogInterfaceOnClickListenerC19318m0(folders)).show();
        }
    }

    /* renamed from: qb */
    public final void m76131qb() {
        this.f70644r.setText(getResources().getString(C8207R.string.pcenter_contents_Notice));
        this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f70604V = 1;
        m76015Rb(true);
        C24204b.m98697S();
    }

    /* renamed from: qc */
    public final void m76132qc() {
        CustomerDialog customerDialog = this.f70582B;
        if (customerDialog != null && customerDialog.isShowing()) {
            this.f70582B.dismiss();
        }
        List<NoticeInfo> listM136075q = this.f70590I.m136075q();
        if (listM136075q == null || listM136075q.isEmpty()) {
            return;
        }
        CustomerDialog customerDialog2 = new CustomerDialog(this.f70624h);
        this.f70582B = customerDialog2;
        customerDialog2.m24858C("你有一篇未完成的通知/站内信函已保存至草稿箱，是否继续编辑？");
        this.f70582B.m24864I("暂不编辑", null).m24869N("继续编辑", new DialogInterfaceOnClickListenerC19299g(listM136075q));
        this.f70582B.show();
        m76138tc(listM136075q);
    }

    /* renamed from: rb */
    public final void m76133rb() {
        this.f70644r.setText(getResources().getString(C8207R.string.pcenter_notice_official));
        this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f70604V = 6;
        m76015Rb(true);
    }

    @Subscribe
    public void refreshNoticeTrashList(C33991m event) {
        int i11 = event.f129490a;
        if (i11 == 0 || i11 == 1001) {
            m76120kc();
            this.f70632l.notifyDataSetChanged();
        } else if (i11 == 1) {
            m76015Rb(true);
        }
    }

    /* renamed from: sb */
    public final void m76135sb() {
        this.f70644r.setText(getResources().getString(C8207R.string.pcenter_notice_unread));
        this.f70644r.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f70604V = 4;
        m76015Rb(true);
        C24204b.m98706a0();
    }

    /* renamed from: tb */
    public final void m76137tb() {
        List<NoticeInfo> listM136071l = this.f70590I.m136071l(1);
        if (!C33960f.m137136l(this.f70624h) || listM136071l.size() <= 0) {
            return;
        }
        Intent intent = new Intent(this.f70624h, (Class<?>) NoticeToBeSendActivity.class);
        intent.putExtra("autoSend", true);
        startActivityForResult(intent, 29);
    }

    /* renamed from: tc */
    public final void m76138tc(List<NoticeInfo> recentNotice) {
        this.f70597P.execute(new RunnableC19302h(recentNotice));
    }

    /* renamed from: uc */
    public final void m76140uc() {
        for (Parcelable parcelable : this.f70600R) {
            if (parcelable instanceof NoticeInfo) {
                NoticeInfo noticeInfo = (NoticeInfo) parcelable;
                if (noticeInfo.getRedDot() == 0) {
                    noticeInfo.setRedDot(1);
                }
            } else if (parcelable instanceof Folders) {
                ((Folders) parcelable).setNoReadCount(0);
            }
        }
        this.f70632l.notifyDataSetChanged();
    }

    @Subscribe
    public void updateUnReadNoticeCount(C33990l event) {
        C6335d.m22919d().m23008u().mo22909i(f70574t1, " RefreshNoticeNameEvent ");
        m76015Rb(true);
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: w0 */
    public void mo75725w0(NoticeInfo noticeInfo) {
        int i11 = this.f70604V;
        if (i11 == 1) {
            C24204b.m98700V();
        } else if (i11 == 3) {
            C24204b.m98679A();
        }
        Intent intent = new Intent(this.f70624h, (Class<?>) MoveNoticeFolderActivity.class);
        C12265d.m47318b().m47322e("noticeInfo", C22765e0.m91329a(noticeInfo));
        intent.putExtra("folderId", noticeInfo.getFolderId());
        startActivityForResult(intent, 22);
    }

    /* renamed from: wb */
    public final void m76142wb() {
        startActivityForResult(new Intent(getActivity(), (Class<?>) NoticeListFolderActivity.class), 25);
        C24204b.m98741v();
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem.InterfaceC19703e
    /* renamed from: x5 */
    public void mo76143x5(Folders folders) {
        this.f70630k.m131421s();
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        folders.setTop(0);
        this.f70591J.m136038q(folders);
        m76015Rb(true);
        if (C33960f.m137136l(this.f70624h)) {
            C19075a.m75128q().m75148T(this, folders.getUuid(), null, "0", new C19312k0(folders));
        } else {
            m76112ec(folders, 1);
        }
    }

    /* renamed from: xb */
    public final void m76144xb(Folders folders) throws InterruptedException {
        this.f70630k.m131421s();
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        this.f70600R.remove(folders);
        C6335d.m22919d().m23008u().mo22909i(f70574t1, "delFolders");
        this.f70591J.delete(folders.getId() + "");
        this.f70592K.m136130l(folders.getId() + "");
        this.f70632l.notifyDataSetChanged();
        this.f70626i.m34277K(3, folders.getNoReadCount());
        if (!C33960f.m137136l(this.f70624h)) {
            m76112ec(folders, 2);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C33662k.f128575l, folders.getUuid());
            jSONObject.put("sendTag", folders.getSendFolder());
            jSONArray.put(jSONObject);
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22907e(f70574t1, "addNoticeToArray e = " + e11);
        }
        C19075a.m75128q().m75161k(this, jSONArray, null, new C19321n0(folders));
    }

    /* renamed from: Lb */
    private void m76000Lb() {
        m76052ib();
        NoticeDraftsHeader noticeDraftsHeader = new NoticeDraftsHeader(getContext());
        this.f70585D = noticeDraftsHeader;
        noticeDraftsHeader.setIcon(C8207R.drawable.ic_folder_draft);
        this.f70585D.setLabel(getString(C8207R.string.comment_draftbox));
        this.f70585D.setLabelTextColor(getResources().getColor(C8207R.color.color_333333));
        this.f70585D.setOnClickListener(new ViewOnClickListenerC19289c1());
        this.f70585D.m77531a();
        if (this.f70604V != 5) {
            this.f70630k.m131410c(this.f70585D);
        }
        m76098Kb();
        NoticeToBeSendHeader noticeToBeSendHeader = new NoticeToBeSendHeader(getContext());
        this.f70589H = noticeToBeSendHeader;
        noticeToBeSendHeader.setIcon(C8207R.drawable.ic_notice_folder_to_be_send);
        this.f70589H.setLabel("待发送");
        this.f70589H.setLabelTextColor(getResources().getColor(C8207R.color.color_333333));
        this.f70589H.setOnClickListener(new ViewOnClickListenerC19316l1());
        this.f70589H.m77562a();
        if (this.f70604V != 5) {
            this.f70630k.m131410c(this.f70589H);
        }
        m76101Pb();
        NoticeListMySendHeader noticeListMySendHeader = new NoticeListMySendHeader(getContext());
        this.f70588G = noticeListMySendHeader;
        noticeListMySendHeader.setIcon(C25727R.drawable.ic_folder_private);
        this.f70588G.setLabel(getString(C8207R.string.message_notice_sendNotice));
        this.f70588G.setLabelTextColor(getResources().getColor(C8207R.color.color_333333));
        this.f70588G.setOnClickListener(new ViewOnClickListenerC19319m1());
        this.f70588G.m77541a();
        if (this.f70604V != 5) {
            this.f70630k.m131410c(this.f70588G);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bc */
    public void m76038bc(NoticeInfo noticeInfo) {
        C40496a.m164886b().mo31222a(new C19335t0(noticeInfo)).execute();
    }

    /* renamed from: Eb */
    public final C37627i m76093Eb(String menu, int backgroundColor, int width) {
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) C6514d.m23592a(getContext(), width)).m154666o(-1);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        NoticeListNewAdapter noticeListNewAdapter = this.f70632l;
        if (noticeListNewAdapter != null) {
            noticeListNewAdapter.m76188v(keyword);
        }
        m76015Rb(true);
    }

    /* renamed from: Yb */
    public final void m76107Yb(NoticeInfo noticeInfo, int adapterPosition) {
        C19064d.m74961a().m74964d(1);
        String strM91367f = C22775j0.m91367f(getActivity(), "floatingWindowViewNoticeId_" + AccountManager.m97946E().m97969F().getPuid(), "");
        if (!C26117w.m106867s(strM91367f) && Integer.parseInt(strM91367f) == noticeInfo.getId()) {
            C19726b.m77693f(getActivity()).m77696g();
        }
        if (!C26117w.m106867s(noticeInfo.getSourceUrl())) {
            if (noticeInfo.getIsread() != 0 && (noticeInfo.getIsread() != 0 || noticeInfo.getRedDot() != 1)) {
                if (noticeInfo.getReadStatus() == 1) {
                    noticeInfo.setReadStatus(0);
                    this.f70592K.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
                    this.f70626i.m34278L(1, false);
                }
            } else {
                noticeInfo.setIsread(1);
                noticeInfo.setRedDot(1);
                noticeInfo.setCount_read(noticeInfo.getCount_read() + 1);
                this.f70592K.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
                this.f70626i.m34276J(3);
            }
            Intent intent = new Intent(this.f70624h, (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setTitle("");
            webViewerParams.setUseClientTool(1);
            webViewerParams.setUrl(noticeInfo.getSourceUrl());
            intent.putExtra("webViewerParams", webViewerParams);
            this.f70624h.startActivity(intent);
            return;
        }
        if (noticeInfo.getIsread() == 0) {
            noticeInfo.setIsread(1);
            noticeInfo.setRedDot(1);
            if (this.f70613Z0 != 0 && noticeInfo.getFoldId() > 0 && ((noticeInfo.getFoldTag() == 0 || this.f70604V == 4) && noticeInfo.getSendTag() == 0)) {
                noticeInfo.setUnReadCount(Math.max(0, noticeInfo.getUnReadCount() - 1));
            }
            this.f70626i.m34276J(3);
            this.f70632l.notifyItemChanged(adapterPosition);
        }
        Intent intent2 = new Intent(this.f70624h, (Class<?>) NoticeBodyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("sendTag", noticeInfo.getSendTag());
        bundle.putInt(C33668q.f128738h, noticeInfo.getId());
        bundle.putInt("folderId", noticeInfo.getFolderId());
        bundle.putInt("sourceType", noticeInfo.getSourceType());
        bundle.putString("noticeUUID", noticeInfo.getUuid());
        bundle.putString("idCode", noticeInfo.getIdCode());
        intent2.putExtras(bundle);
        this.f70624h.startActivityForResult(intent2, 20);
    }

    /* renamed from: cc */
    public final void m76110cc(String idCodes) {
        NoticeOperInfo noticeOperInfoM75105w;
        if (!C26117w.m106867s(idCodes)) {
            for (String str : idCodes.split(",")) {
                NoticeInfo noticeInfoM136095G = this.f70592K.m136095G(str);
                if (noticeInfoM136095G != null && (noticeOperInfoM75105w = this.f70595N.m75105w(noticeInfoM136095G, 1)) != null) {
                    this.f70593L.m136166n(noticeOperInfoM75105w);
                }
            }
        }
    }

    /* renamed from: fc */
    public final void m76113fc() {
        C6335d.m22919d().m23008u().mo22909i(f70574t1, "refreshCollectHeader = " + this.f70604V);
        if (this.f70604V == 5) {
            this.f70586E.m77531a();
        } else {
            if (!isAdded()) {
                return;
            }
            this.f70596O.m77481p(getContext()).observe(getViewLifecycleOwner(), new C19320n());
        }
    }

    /* renamed from: kc */
    public final void m76120kc() {
        C6335d.m22919d().m23008u().mo22909i(f70574t1, "refreshTrashHeader = " + this.f70604V);
        if (this.f70604V == 5) {
            this.f70587F.m77531a();
        } else {
            if (!isAdded()) {
                return;
            }
            this.f70596O.m77487v(getContext()).observe(getViewLifecycleOwner(), new C19323o());
        }
    }

    /* renamed from: lb */
    public final void m76121lb(final NoticeInfo noticeInfo, List<Runnable> actions) {
        if (noticeInfo.getSendTag() == 1) {
            if (noticeInfo.getStatus() != 1) {
                actions.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f72067a.mo75712A1(noticeInfo);
                    }
                });
            }
            actions.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.b0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71889a.mo75715H0(noticeInfo);
                }
            });
        } else {
            actions.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71894a.mo75725w0(noticeInfo);
                }
            });
            if (noticeInfo.getRedDot() == 1) {
                actions.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f71897a.mo75724l1(noticeInfo);
                    }
                });
            }
            actions.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71900a.mo75715H0(noticeInfo);
                }
            });
        }
    }

    /* renamed from: mb */
    public final void m76122mb(final NoticeInfo noticeInfo, List<Runnable> actions) {
        if (noticeInfo.getSendTag() == 1) {
            if (noticeInfo.getStatus() != 1) {
                actions.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f72074a.mo75712A1(noticeInfo);
                    }
                });
            }
            actions.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f72076a.mo75715H0(noticeInfo);
                }
            });
        } else {
            if (noticeInfo.getRedDot() == 1) {
                actions.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f72080a.mo75724l1(noticeInfo);
                    }
                });
            }
            actions.add(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71884a.mo75715H0(noticeInfo);
                }
            });
        }
    }

    @Subscribe
    public void noticeListRefreshDraft(C33981c event) {
        m76115gc();
        this.f70632l.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f70613Z0 = C22775j0.m91364c(this.f70624h, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), 0);
        m76005Nb();
        m76008Ob();
        m76000Lb();
        m76100Mb();
        m75995Jb();
        if (C33960f.m137136l(this.f70624h) && !this.f70607W0 && this.f70610Y == 0 && !this.f70605V0) {
            C6335d.m22919d().m23008u().mo22909i(f70574t1, "getNoticeUpdateTime == " + this.f70595N.m75104v() + ";notice_fold_mode_show = " + this.f70617b1);
            if (this.f70595N.m75104v() == 0) {
                this.f70650v.setVisibility(0);
            } else {
                m76015Rb(true);
            }
            if (this.f70617b1 == 0) {
                if (this.f70595N.m75084C()) {
                    this.f70642q.setVisibility(8);
                    this.f70646s.setVisibility(0);
                } else {
                    this.f70595N.m75095N("0");
                }
                C19066f.m74974E(this.f70624h).m75012Y();
            }
        } else if (!this.f70607W0) {
            m76015Rb(true);
        }
        if (this.f70608X == C10883e.f36883u && !this.f70607W0) {
            m76137tb();
            m76132qc();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        NoticeInfo noticeInfo;
        super.onActivityResult(requestCode, resultCode, data);
        int i11 = 0;
        if (requestCode == 20 && resultCode == -1) {
            NoticeInfo noticeInfo2 = (NoticeInfo) C12265d.m47318b().m47321d("notice");
            if (noticeInfo2 != null) {
                C12265d.m47318b().m47320c("notice");
            }
            if (noticeInfo2 != null) {
                while (i11 < this.f70600R.size()) {
                    Parcelable parcelable = this.f70600R.get(i11);
                    if ((parcelable instanceof NoticeInfo) && ((NoticeInfo) parcelable).equals(noticeInfo2)) {
                        this.f70600R.remove(i11);
                        this.f70600R.add(i11, noticeInfo2);
                        this.f70632l.notifyDataSetChanged();
                        return;
                    }
                    i11++;
                }
                return;
            }
            return;
        }
        if (requestCode == 25 && resultCode == -1) {
            Folders folders = (Folders) data.getParcelableExtra("folders");
            while (i11 < this.f70600R.size()) {
                Parcelable parcelable2 = this.f70600R.get(i11);
                if (parcelable2 instanceof Folders) {
                    if (((Folders) parcelable2).getTop() == 0) {
                        this.f70600R.add(i11, folders);
                        this.f70632l.notifyDataSetChanged();
                        return;
                    }
                } else if (parcelable2 instanceof NoticeInfo) {
                    this.f70600R.add(i11, folders);
                    this.f70632l.notifyDataSetChanged();
                    return;
                }
                i11++;
            }
            this.f70600R.add(folders);
            this.f70632l.notifyDataSetChanged();
            return;
        }
        if (requestCode == 24 && resultCode == -1) {
            if (data.getBooleanExtra("isRefreshed", false)) {
                this.f70595N.m75095N("0");
                m76015Rb(true);
                return;
            }
            return;
        }
        if (requestCode == 22 && resultCode == -1) {
            NoticeInfo noticeInfo3 = (NoticeInfo) C12265d.m47318b().m47321d("noticeInfo");
            if (noticeInfo3 != null) {
                C12265d.m47318b().m47320c("noticeInfo");
            }
            m76105Ub(noticeInfo3, (Folders) data.getParcelableExtra("folder"));
            return;
        }
        if (requestCode == 26 && resultCode == -1) {
            Folders folders2 = (Folders) data.getParcelableExtra("folders");
            while (i11 < this.f70600R.size()) {
                Parcelable parcelable3 = this.f70600R.get(i11);
                if (parcelable3 instanceof Folders) {
                    Folders folders3 = (Folders) parcelable3;
                    if (folders2.getId() == folders3.getId()) {
                        folders3.setFolderName(folders2.getFolderName());
                        folders3.setNoticeFilters(folders2.getNoticeFilters());
                        this.f70632l.notifyDataSetChanged();
                    }
                }
                i11++;
            }
            return;
        }
        if (requestCode == 27 && resultCode == -1) {
            m76115gc();
            this.f70632l.notifyDataSetChanged();
            return;
        }
        if (requestCode == 21) {
            m76115gc();
            this.f70632l.notifyDataSetChanged();
            return;
        }
        if (requestCode == 28) {
            m76015Rb(true);
            return;
        }
        if (requestCode == 30) {
            this.f70595N.m75095N("0");
            m76015Rb(true);
            return;
        }
        if (requestCode == 29) {
            m76115gc();
            m76118jc();
            this.f70632l.notifyDataSetChanged();
            return;
        }
        if (requestCode == 31 && resultCode == -1) {
            if (data != null && (noticeInfo = (NoticeInfo) data.getParcelableExtra("notice_fold")) != null) {
                if (!C33960f.m137131g(this.f70600R)) {
                    while (true) {
                        if (i11 >= this.f70600R.size()) {
                            break;
                        }
                        Parcelable parcelable4 = this.f70600R.get(i11);
                        if ((parcelable4 instanceof NoticeInfo) && ((NoticeInfo) parcelable4).getFoldId() == noticeInfo.getFoldId()) {
                            this.f70600R.remove(i11);
                            this.f70600R.add(i11, noticeInfo);
                            break;
                        }
                        i11++;
                    }
                }
                this.f70622f1 = null;
                new Handler().postDelayed(new RunnableC19337u0(), 500L);
                return;
            }
            return;
        }
        if (requestCode == 32) {
            int iM91364c = C22775j0.m91364c(this.f70624h, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), 0);
            this.f70613Z0 = iM91364c;
            NoticeListNewAdapter noticeListNewAdapter = this.f70632l;
            if (noticeListNewAdapter != null) {
                noticeListNewAdapter.m76191y(iM91364c);
            }
            m76015Rb(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f70624h = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(500L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f70648t) {
            m76058lc();
        } else if (v11 == this.f70649u) {
            m76108Zb();
        } else if (v11 == this.f70640p) {
            if (this.f70617b1 == 5) {
                Intent intent = new Intent();
                intent.putExtra("notice_fold", this.f70622f1);
                this.f70624h.setResult(-1, intent);
            }
            this.f70624h.onBackPressed();
        } else if (v11 == this.f70644r) {
            m76125nc();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f70626i = new C8814z2(this.f70624h);
        this.f70590I = C33658g.m136067o(this.f70624h);
        this.f70591J = C33655d.m136028m(this.f70624h);
        this.f70592K = C33659h.m136085t(this.f70624h);
        this.f70593L = C33660i.m136161l(this.f70624h);
        this.f70594M = C33656e.m136045l(this.f70624h);
        this.f70595N = C19073m.m75081t(this.f70624h);
        this.f70596O = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        AccountManager.m97946E().m98021l(this, this.f70647s1);
        Bundle arguments = getArguments();
        C6335d.m22919d().m23008u().mo22909i(f70574t1, "onCreate...");
        if (arguments != null) {
            int i11 = arguments.getInt("notice_type");
            this.f70604V = i11;
            this.f70611Y0 = i11;
            this.f70584C0 = arguments.getInt("noticelist_type");
            this.f70620d1 = arguments.getString("groupId", "");
            this.f70621e1 = (Group) arguments.getParcelable("group");
            this.f70610Y = arguments.getInt("folderId");
            this.f70612Z = arguments.getString("folderName");
            this.f70614a0 = arguments.getInt(C33662k.f128578o);
            this.f70616b0 = arguments.getString("folder_uuid");
            this.f27011g = arguments.getString("kw");
            this.f70603U = arguments.getString("tag");
            this.f70608X = arguments.getInt(C10883e.f36843a, 0);
            this.f70598P0 = arguments.getInt(Constants.KEY_SEND_TYPE);
            this.f70607W0 = arguments.getBoolean("isSearch");
            this.f70605V0 = arguments.getBoolean("isSendNotice", false);
            this.f70615a1 = arguments.getLong("foldId", 0L);
            this.f70617b1 = arguments.getInt("notice_fold_mode_show", 0);
            this.f70619c1 = arguments.getInt("receiver_type");
        }
        this.f70625h1 = (Course) C12265d.m47318b().m47320c("course");
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notice_list, (ViewGroup) null);
        m76054jb(viewInflate);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C19311k());
        View viewM107188m = swipeBackLayout.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C6335d.m22919d().m23008u().mo22909i(f70574t1, "onDestroy...");
        CustomerDialog customerDialog = this.f70582B;
        if (customerDialog != null && customerDialog.isShowing()) {
            this.f70582B.dismiss();
        }
        C19073m.m75081t(getContext()).m75094M(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C6335d.m22919d().m23008u().mo22909i(f70574t1, "onDetach...");
        EventBus.getDefault().unregister(this);
    }

    @Subscribe
    public void onNoticeOper(C33982d noticeOperEvent) {
        Object objValueOf;
        int size;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onNoticeOper = ");
        if (noticeOperEvent == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(noticeOperEvent.m137262b());
        }
        sb2.append(objValueOf);
        abstractC6346oM23008u.mo22909i(f70574t1, sb2.toString());
        NoticeInfo noticeInfoM137261a = noticeOperEvent.m137261a();
        if (noticeOperEvent.m137262b() == 1) {
            List<Parcelable> list = this.f70600R;
            if (list != null) {
                Iterator<Parcelable> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Parcelable next = it.next();
                    if (next instanceof NoticeInfo) {
                        NoticeInfo noticeInfo = (NoticeInfo) next;
                        if (noticeInfoM137261a.equals(noticeInfo)) {
                            this.f70600R.remove(noticeInfo);
                            break;
                        }
                    }
                }
                if (noticeInfoM137261a.getFolderId() != 0) {
                    Iterator<Parcelable> it2 = this.f70600R.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Parcelable next2 = it2.next();
                        if (next2 instanceof Folders) {
                            Folders folders = (Folders) next2;
                            if (folders.getId() == noticeInfoM137261a.getFolderId()) {
                                folders.setNoticeCount(folders.getNoticeCount() - 1);
                                break;
                            }
                        }
                    }
                }
                this.f70632l.notifyDataSetChanged();
                return;
            }
            return;
        }
        int i11 = 0;
        if (noticeOperEvent.m137262b() == 2) {
            AbstractC6346o abstractC6346oM23008u2 = C6335d.m22919d().m23008u();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(" NoticeOperEvent.OPER_READ size==");
            List<Parcelable> list2 = this.f70600R;
            if (list2 == null) {
                size = -1;
            } else {
                size = list2.size();
            }
            sb3.append(size);
            abstractC6346oM23008u2.mo22909i(f70574t1, sb3.toString());
            if (this.f70600R != null) {
                while (true) {
                    if (i11 < this.f70600R.size()) {
                        Parcelable parcelable = this.f70600R.get(i11);
                        if ((parcelable instanceof NoticeInfo) && ((NoticeInfo) parcelable).equals(noticeInfoM137261a)) {
                            this.f70600R.remove(i11);
                            this.f70600R.add(i11, noticeInfoM137261a);
                            break;
                        }
                        i11++;
                    } else {
                        C6335d.m22919d().m23008u().mo22907e(f70574t1, " NoticeOperEvent.OPER_READ error id==" + noticeInfoM137261a.getId());
                        break;
                    }
                }
                if (noticeInfoM137261a.getFolderId() != 0) {
                    Iterator<Parcelable> it3 = this.f70600R.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Parcelable next3 = it3.next();
                        if (next3 instanceof Folders) {
                            Folders folders2 = (Folders) next3;
                            if (folders2.getId() == noticeInfoM137261a.getFolderId()) {
                                folders2.setNoReadCount(folders2.getNoReadCount() - 1);
                                break;
                            }
                        }
                    }
                }
                new Handler().postDelayed(new RunnableC19346z(), 300L);
                return;
            }
            return;
        }
        if (noticeOperEvent.m137262b() != 3) {
            if (noticeOperEvent.m137262b() == 4) {
                m76015Rb(true);
                return;
            }
            if (noticeOperEvent.m137262b() == 5) {
                if (this.f70600R != null) {
                    if (noticeInfoM137261a != null && noticeInfoM137261a.getFolderId() != 0) {
                        Iterator<Parcelable> it4 = this.f70600R.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            Parcelable next4 = it4.next();
                            if (next4 instanceof Folders) {
                                Folders folders3 = (Folders) next4;
                                if (folders3.getId() == noticeInfoM137261a.getFolderId()) {
                                    folders3.setNoReadCount(folders3.getNoReadCount() + 1);
                                    break;
                                }
                            }
                        }
                    }
                    new Handler().postDelayed(new RunnableC19282a0(), 300L);
                    return;
                }
                return;
            }
            if (noticeOperEvent.m137262b() == 6 && this.f70600R != null) {
                while (true) {
                    if (i11 >= this.f70600R.size()) {
                        break;
                    }
                    Parcelable parcelable2 = this.f70600R.get(i11);
                    if ((parcelable2 instanceof NoticeInfo) && ((NoticeInfo) parcelable2).equals(noticeInfoM137261a)) {
                        this.f70600R.remove(i11);
                        this.f70600R.add(i11, noticeInfoM137261a);
                        break;
                    }
                    i11++;
                }
                new Handler().postDelayed(new RunnableC19285b0(), 300L);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C6335d.m22919d().m23008u().mo22909i(f70574t1, "onResume...");
        C19064d.m74961a().m74964d(0);
        SwipeRecyclerView swipeRecyclerView = this.f70630k;
        if (swipeRecyclerView != null) {
            swipeRecyclerView.m131421s();
            NoticeListNewAdapter noticeListNewAdapter = this.f70632l;
            if (noticeListNewAdapter != null) {
                noticeListNewAdapter.notifyDataSetChanged();
            }
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("abnormalPosition", this.f70623g1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            C19064d.m74961a().m74965e(savedInstanceState.getInt("abnormalPosition"));
        }
    }

    /* renamed from: rc */
    public final void m76134rc(NoticeInfo noticeInfo) {
        if (noticeInfo.getTop() == 1) {
            mo75721b1(noticeInfo);
        } else {
            mo75723i0(noticeInfo);
        }
    }

    @Subscribe
    public void refreshList(C33988j event) {
        this.f70609X0 = event.m137278a();
        int iM137278a = event.m137278a();
        if (iM137278a != 0) {
            Iterator<Parcelable> it = this.f70600R.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Parcelable next = it.next();
                if (next instanceof NoticeInfo) {
                    NoticeInfo noticeInfo = (NoticeInfo) next;
                    if (noticeInfo.getId() == iM137278a) {
                        noticeInfo.setIsProcess(1);
                        break;
                    }
                }
            }
            this.f70632l.notifyDataSetChanged();
        }
    }

    @Subscribe
    public void refreshNoticeCollectList(C33986h event) {
        m76113fc();
        this.f70632l.notifyDataSetChanged();
    }

    @Subscribe
    public void refreshNoticeDraftList(C33987i event) {
        m76115gc();
        m76118jc();
        this.f70632l.notifyDataSetChanged();
    }

    /* renamed from: sc */
    public final void m76136sc() throws Resources.NotFoundException {
        if (!C26119y.m106919e0(getContext())) {
            if (this.f70600R.isEmpty() && !this.f70585D.m77534d() && !this.f70588G.m77547g() && !this.f70589H.m77565d()) {
                this.f70652x.setVisibility(0);
            } else {
                this.f70652x.setVisibility(8);
            }
            if (this.f70607W0) {
                this.f70652x.setTipText(getString(C25727R.string.common_no_search_result));
                return;
            }
            if (this.f70625h1 != null) {
                String string = getResources().getString(C8207R.string.no_notice_tip1);
                SpannableString spannableString = new SpannableString(string + getResources().getString(C8207R.string.no_notice_tip2));
                spannableString.setSpan(new C19345y0(), string.length(), spannableString.length(), 33);
                this.f70652x.f36767b.setMovementMethod(LinkMovementMethod.getInstance());
                this.f70652x.f36767b.setText(spannableString);
                return;
            }
            if (!C26117w.m106867s(this.f70620d1)) {
                Group group = this.f70621e1;
                if (group != null && group.getGroupAuth().getShowActivityManage() != 1) {
                    this.f70652x.f36767b.setText("此小组暂无通知");
                    return;
                }
                String string2 = getResources().getString(C8207R.string.no_notice_tip3);
                SpannableString spannableString2 = new SpannableString(string2 + getResources().getString(C8207R.string.no_notice_tip2));
                spannableString2.setSpan(new C19347z0(), string2.length(), spannableString2.length(), 33);
                this.f70652x.f36767b.setMovementMethod(LinkMovementMethod.getInstance());
                this.f70652x.f36767b.setText(spannableString2);
                return;
            }
            int i11 = this.f70604V;
            if (i11 == 0) {
                this.f70652x.setTipText("暂无内容");
                return;
            }
            if (i11 == 1) {
                this.f70652x.setTipText("暂无通知");
                return;
            }
            if (i11 == 2) {
                this.f70652x.setTipText("暂无信件");
                return;
            }
            if (i11 == 3) {
                this.f70652x.setTipText("暂无审批");
            } else if (i11 == 4) {
                this.f70652x.setTipText("暂无未读");
            } else if (i11 == 6) {
                this.f70652x.setTipText("暂无公文");
            }
        }
    }

    /* renamed from: ub */
    public final void m76139ub() {
        C40496a.m164887c().m31224b(new C19336u(), this.f70597P).mo31205b(new C19334t());
    }

    /* renamed from: vb */
    public final void m76141vb(List<NoticeInfo> noticeInfoList) {
        C40496a.m164886b().mo31222a(new C19344y(noticeInfoList)).mo31204a(this, new C19342x());
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: h5 */
    public void mo75722h5(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: y4 */
    public void mo75726y4(NoticeInfo noticeInfo) {
    }
}
