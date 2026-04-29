package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteException;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.notify.C19066f;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.IssuingArray;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.bean.NoticeFolderOperInfo;
import com.chaoxing.mobile.notify.bean.NoticeOperInfo;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.persistence.C19075a;
import com.chaoxing.mobile.notify.widget.NoticeBatchEditingHeader;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import hk.C33655d;
import hk.C33656e;
import hk.C33658g;
import hk.C33659h;
import hk.C33660i;
import hk.C33662k;
import hk.C33668q;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p658ik.C33979a;
import p658ik.C33980b;
import p658ik.C33982d;
import p658ik.C33991m;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeFolderBatchEditingFragment extends BaseFragment implements View.OnClickListener, DragSortListView.InterfaceC29071j {

    /* renamed from: W */
    public static final String f70398W = "NoticeFolderBatchEditingFragment";

    /* renamed from: X */
    public static final int f70399X = 10;

    /* renamed from: Y */
    public static final int f70400Y = 11;

    /* renamed from: A */
    public String f70401A;

    /* renamed from: B */
    public String f70402B;

    /* renamed from: C */
    public String f70403C;

    /* renamed from: D */
    public int f70404D;

    /* renamed from: E */
    public int f70405E;

    /* renamed from: G */
    public ViewTopicListFooter f70407G;

    /* renamed from: H */
    public C33660i f70408H;

    /* renamed from: I */
    public C33656e f70409I;

    /* renamed from: J */
    public C19073m f70410J;

    /* renamed from: L */
    public List<NoticeInfo> f70412L;

    /* renamed from: N */
    public String f70414N;

    /* renamed from: S */
    public int f70419S;

    /* renamed from: T */
    public int f70420T;

    /* renamed from: e */
    public Activity f70423e;

    /* renamed from: f */
    public TitleBarView f70424f;

    /* renamed from: g */
    public DragSortListView f70425g;

    /* renamed from: h */
    public BaseAdapter f70426h;

    /* renamed from: i */
    public LinearLayout f70427i;

    /* renamed from: j */
    public TextView f70428j;

    /* renamed from: k */
    public TextView f70429k;

    /* renamed from: l */
    public TextView f70430l;

    /* renamed from: m */
    public View f70431m;

    /* renamed from: n */
    public View f70432n;

    /* renamed from: o */
    public NoDataTipView f70433o;

    /* renamed from: p */
    public NoticeBatchEditingHeader f70434p;

    /* renamed from: q */
    public C8814z2 f70435q;

    /* renamed from: r */
    public C33655d f70436r;

    /* renamed from: s */
    public C33659h f70437s;

    /* renamed from: t */
    public C33658g f70438t;

    /* renamed from: u */
    public boolean f70439u;

    /* renamed from: v */
    public boolean f70440v;

    /* renamed from: w */
    public int f70441w;

    /* renamed from: x */
    public List<Parcelable> f70442x = new ArrayList();

    /* renamed from: y */
    public List<Folders> f70443y = new ArrayList();

    /* renamed from: z */
    public List<NoticeInfo> f70444z = new ArrayList();

    /* renamed from: F */
    public ArrayList<Clazz> f70406F = null;

    /* renamed from: K */
    public Executor f70411K = C10881c.m41487g();

    /* renamed from: M */
    public int f70413M = 0;

    /* renamed from: O */
    public boolean f70415O = false;

    /* renamed from: P */
    public int f70416P = -1;

    /* renamed from: Q */
    public int f70417Q = -1;

    /* renamed from: R */
    public String f70418R = null;

    /* renamed from: U */
    public AbsListView.OnScrollListener f70421U = new C19254k();

    /* renamed from: V */
    public ViewTopicListFooter.InterfaceC15833c f70422V = new C19255l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$a */
    public class DialogInterfaceOnClickListenerC19244a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19244a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            NoticeFolderBatchEditingFragment.this.m75835fa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$b */
    public class C19245b implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f70446a;

        public C19245b(final boolean val$isClose) {
            this.f70446a = val$isClose;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (response.m132373d()) {
                NoticeFolderBatchEditingFragment.this.m75849wa(this.f70446a, true);
                return;
            }
            if (response.m132376g()) {
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeFolderBatchEditingFragment.this.m75849wa(this.f70446a, true);
                } else {
                    NoticeFolderBatchEditingFragment.this.m75849wa(this.f70446a, false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$c */
    public class C19246c implements Observer<C32518b<TData<String>>> {
        public C19246c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> response) throws InterruptedException {
            if (response.m132375f()) {
                C6784m.m24779o(NoticeFolderBatchEditingFragment.this.f70431m, true);
                return;
            }
            if (response.m132376g()) {
                C6784m.m24779o(NoticeFolderBatchEditingFragment.this.f70431m, false);
                TData<String> tData = response.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        for (NoticeInfo noticeInfo : NoticeFolderBatchEditingFragment.this.f70444z) {
                            if (!C26117w.m106867s(noticeInfo.getUu_id())) {
                                NoticeFolderBatchEditingFragment.this.f70438t.m136079u(noticeInfo.getUu_id());
                            }
                            NoticeFolderBatchEditingFragment.this.f70442x.remove(noticeInfo);
                        }
                        NoticeFolderBatchEditingFragment.this.f70426h.notifyDataSetChanged();
                        EventBus.getDefault().post(new C33980b(true));
                        C6518a.m23606k(NoticeFolderBatchEditingFragment.this.f70423e, "操作成功").m23623s();
                        NoticeFolderBatchEditingFragment.this.m75835fa();
                        return;
                    }
                    C6518a.m23606k(NoticeFolderBatchEditingFragment.this.f70423e, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                C6784m.m24779o(NoticeFolderBatchEditingFragment.this.f70431m, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$d */
    public class C19247d implements Observer<C32518b<TData<Folders>>> {
        public C19247d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) throws InterruptedException, Resources.NotFoundException {
            if (response.m132373d()) {
                NoticeFolderBatchEditingFragment.this.m75848va(true);
                return;
            }
            if (response.m132376g()) {
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeFolderBatchEditingFragment.this.m75848va(true);
                } else {
                    NoticeFolderBatchEditingFragment.this.m75848va(false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$e */
    public class C19248e implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f70450a;

        public C19248e(final boolean val$isDelete) {
            this.f70450a = val$isDelete;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) throws InterruptedException {
            if (c32518b.m132373d()) {
                C6784m.m24779o(NoticeFolderBatchEditingFragment.this.f70431m, false);
                return;
            }
            if (c32518b.m132376g()) {
                NoticeFolderBatchEditingFragment.this.f70439u = true;
                C6784m.m24779o(NoticeFolderBatchEditingFragment.this.f70431m, false);
                TData<String> tData = c32518b.f125855c;
                if (tData != null) {
                    if (tData.getResult() != 1) {
                        C6518a.m23606k(NoticeFolderBatchEditingFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                        return;
                    }
                    for (NoticeInfo noticeInfo : NoticeFolderBatchEditingFragment.this.f70444z) {
                        if (noticeInfo != null) {
                            if (this.f70450a) {
                                C6335d.m22919d().m23008u().mo22909i(NoticeFolderBatchEditingFragment.f70398W, noticeInfo.getSendTag() + " = DELETE_TYPE_DELETE = " + noticeInfo.getId());
                                NoticeFolderBatchEditingFragment.this.f70437s.m136126j(noticeInfo);
                                if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                                    C8814z2.m34267t(NoticeFolderBatchEditingFragment.this.getContext()).m34278L(1, false);
                                }
                            } else {
                                C6335d.m22919d().m23008u().mo22909i(NoticeFolderBatchEditingFragment.f70398W, noticeInfo.getSendTag() + " = updateToRecycle 恢复 = " + noticeInfo.getId());
                                NoticeFolderBatchEditingFragment.this.f70437s.m136090B0(noticeInfo, 0);
                                if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                                    C8814z2.m34267t(NoticeFolderBatchEditingFragment.this.getContext()).m34278L(1, true);
                                }
                            }
                            if (noticeInfo.getFoldId() > 0) {
                                NoticeFolderBatchEditingFragment.this.f70437s.m136148v0(noticeInfo.getFolderId(), noticeInfo.getFoldId());
                            }
                            NoticeFolderBatchEditingFragment.this.f70442x.remove(noticeInfo);
                        }
                    }
                    NoticeFolderBatchEditingFragment.this.f70426h.notifyDataSetChanged();
                    EventBus.getDefault().post(new C33991m(!this.f70450a ? 1 : 0));
                    C6518a.m23606k(NoticeFolderBatchEditingFragment.this.getContext(), "操作成功").m23623s();
                    NoticeFolderBatchEditingFragment.this.m75835fa();
                    return;
                }
                return;
            }
            if (c32518b.m132375f()) {
                C6784m.m24779o(NoticeFolderBatchEditingFragment.this.f70431m, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$f */
    public class C19249f implements InterfaceC40499d<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ Folders f70452a;

        public C19249f(final Folders val$folder) {
            this.f70452a = val$folder;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<String> s11) throws Resources.NotFoundException {
            String str;
            String str2;
            if (!C33960f.m137131g(NoticeFolderBatchEditingFragment.this.f70444z)) {
                for (NoticeInfo noticeInfo : NoticeFolderBatchEditingFragment.this.f70444z) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < NoticeFolderBatchEditingFragment.this.f70442x.size()) {
                            Parcelable parcelable = (Parcelable) NoticeFolderBatchEditingFragment.this.f70442x.get(i11);
                            if ((parcelable instanceof NoticeInfo) && noticeInfo.equals((NoticeInfo) parcelable)) {
                                NoticeFolderBatchEditingFragment.this.f70442x.remove(i11);
                                break;
                            }
                            i11++;
                        }
                    }
                }
            }
            NoticeFolderBatchEditingFragment.this.f70426h.notifyDataSetChanged();
            if (NoticeFolderBatchEditingFragment.this.f70442x.size() == 0) {
                NoticeFolderBatchEditingFragment.this.f70424f.f36803h.setVisibility(8);
            }
            NoticeFolderBatchEditingFragment.this.f70444z.clear();
            NoticeFolderBatchEditingFragment.this.m75803Z9();
            if (s11 == null || s11.size() <= 1) {
                str = "";
                str2 = "";
            } else {
                str = s11.get(0);
                str2 = s11.get(1);
            }
            NoticeFolderBatchEditingFragment.this.m75813pa(this.f70452a, str, str2);
            C6518a.m23606k(NoticeFolderBatchEditingFragment.this.f70423e, "操作成功").m23623s();
            NoticeFolderBatchEditingFragment.this.f70439u = true;
            EventBus.getDefault().post(new C33982d(4));
            NoticeFolderBatchEditingFragment.this.m75835fa();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$g */
    public class C19250g implements InterfaceC40498c<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ Folders f70454a;

        public C19250g(final Folders val$folder) {
            this.f70454a = val$folder;
        }

        /* renamed from: a */
        public List<String> m75857a() throws SQLiteException {
            int i11;
            int id2;
            int id3;
            int id4;
            int id5;
            NBSRunnableInstrumentation.preRunMethod(this);
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            List<NoticeInfo> arrayList = new ArrayList<>();
            ArrayList arrayList2 = new ArrayList();
            int i12 = 0;
            if (!C33960f.m137131g(NoticeFolderBatchEditingFragment.this.f70444z)) {
                i11 = 0;
                for (NoticeInfo noticeInfo : NoticeFolderBatchEditingFragment.this.f70444z) {
                    if (NoticeFolderBatchEditingFragment.this.f70413M == 0) {
                        arrayList.add(noticeInfo);
                        if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                            i11++;
                        }
                        sb2.append(noticeInfo.getId());
                        sb2.append(",");
                        sb3.append(noticeInfo.getIdCode());
                        sb3.append(",");
                        C33659h c33659h = NoticeFolderBatchEditingFragment.this.f70437s;
                        Folders folders = this.f70454a;
                        if (folders == null) {
                            id5 = 0;
                        } else {
                            id5 = folders.getId();
                        }
                        c33659h.m136152x0(arrayList, id5);
                    } else if (noticeInfo.getFoldId() == 0) {
                        arrayList.add(noticeInfo);
                        if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                            i11++;
                        }
                        sb2.append(noticeInfo.getId());
                        sb2.append(",");
                        sb3.append(noticeInfo.getIdCode());
                        sb3.append(",");
                        C33659h c33659h2 = NoticeFolderBatchEditingFragment.this.f70437s;
                        Folders folders2 = this.f70454a;
                        if (folders2 == null) {
                            id3 = 0;
                        } else {
                            id3 = folders2.getId();
                        }
                        c33659h2.m136152x0(arrayList, id3);
                    } else {
                        if (noticeInfo.getFolderId() != 0) {
                            arrayList = NoticeFolderBatchEditingFragment.this.f70437s.m136137p(noticeInfo.getFoldId(), noticeInfo.getFolderId());
                        } else {
                            arrayList = NoticeFolderBatchEditingFragment.this.f70437s.m136127j0(noticeInfo.getFoldId());
                        }
                        if (arrayList != null && !arrayList.isEmpty()) {
                            for (NoticeInfo noticeInfo2 : arrayList) {
                                if (noticeInfo2.getIsread() == 0 || noticeInfo2.getReadStatus() == 1) {
                                    i11++;
                                }
                                sb2.append(noticeInfo2.getId());
                                sb2.append(",");
                                sb3.append(noticeInfo2.getIdCode());
                                sb3.append(",");
                            }
                            C33659h c33659h3 = NoticeFolderBatchEditingFragment.this.f70437s;
                            Folders folders3 = this.f70454a;
                            if (folders3 == null) {
                                id2 = 0;
                            } else {
                                id2 = folders3.getId();
                            }
                            c33659h3.m136152x0(arrayList, id2);
                        }
                    }
                    if (noticeInfo.getFoldId() > 0) {
                        NoticeFolderBatchEditingFragment.this.f70437s.m136148v0(noticeInfo.getFolderId(), noticeInfo.getFoldId());
                        C33659h c33659h4 = NoticeFolderBatchEditingFragment.this.f70437s;
                        Folders folders4 = this.f70454a;
                        if (folders4 == null) {
                            id4 = 0;
                        } else {
                            id4 = folders4.getId();
                        }
                        c33659h4.m136148v0(id4, noticeInfo.getFoldId());
                    }
                }
            } else {
                i11 = 0;
            }
            if (NoticeFolderBatchEditingFragment.this.f70441w != 0) {
                Folders foldersM136035n = NoticeFolderBatchEditingFragment.this.f70436r.m136035n(NoticeFolderBatchEditingFragment.this.f70441w + "");
                foldersM136035n.setNoticeCount(foldersM136035n.getNoticeCount() - NoticeFolderBatchEditingFragment.this.f70444z.size());
                foldersM136035n.setNoReadCount(foldersM136035n.getNoReadCount() - i11);
                NoticeFolderBatchEditingFragment.this.f70436r.m136038q(foldersM136035n);
            }
            Folders folders5 = this.f70454a;
            if (folders5 != null) {
                folders5.setNoticeCount(folders5.getNoticeCount() + NoticeFolderBatchEditingFragment.this.f70444z.size());
                Folders folders6 = this.f70454a;
                folders6.setNoReadCount(folders6.getNoReadCount() + i11);
                NoticeFolderBatchEditingFragment.this.f70436r.m136038q(this.f70454a);
                while (true) {
                    if (i12 >= NoticeFolderBatchEditingFragment.this.f70442x.size()) {
                        break;
                    }
                    Parcelable parcelable = (Parcelable) NoticeFolderBatchEditingFragment.this.f70442x.get(i12);
                    if (parcelable instanceof Folders) {
                        Folders folders7 = (Folders) parcelable;
                        if (folders7.getId() == this.f70454a.getId()) {
                            folders7.setNoticeCount(this.f70454a.getNoticeCount());
                            folders7.setNoReadCount(this.f70454a.getNoReadCount());
                            break;
                        }
                    }
                    i12++;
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
            List<String> listM75857a = m75857a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM75857a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$h */
    public class C19251h implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ String f70456a;

        public C19251h(final String val$idCodes) {
            this.f70456a = val$idCodes;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (response.m132373d()) {
                NoticeFolderBatchEditingFragment.this.m75822xa(this.f70456a);
                return;
            }
            if (response.m132376g()) {
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeFolderBatchEditingFragment.this.m75822xa(this.f70456a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$i */
    public class ViewOnKeyListenerC19252i implements View.OnKeyListener {
        public ViewOnKeyListenerC19252i() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i11, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0 && i11 == 4) {
                NoticeFolderBatchEditingFragment.this.m75850ya();
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$j */
    public class C19253j implements AdapterView.OnItemClickListener {
        public C19253j() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws Resources.NotFoundException {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (itemAtPosition instanceof Folders) {
                NoticeFolderBatchEditingFragment.this.m75844ra((Folders) itemAtPosition);
            } else if (itemAtPosition instanceof NoticeInfo) {
                NoticeFolderBatchEditingFragment.this.m75845sa((NoticeInfo) itemAtPosition);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$k */
    public class C19254k implements AbsListView.OnScrollListener {
        public C19254k() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (NoticeFolderBatchEditingFragment.this.f70407G.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                NoticeFolderBatchEditingFragment.this.f70407G.m61059h(false, true);
            } else {
                NoticeFolderBatchEditingFragment.this.f70407G.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && NoticeFolderBatchEditingFragment.this.f70407G.getState() == 0 && NoticeFolderBatchEditingFragment.this.f70407G.m61057f()) {
                NoticeFolderBatchEditingFragment.this.f70407G.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$l */
    public class C19255l implements ViewTopicListFooter.InterfaceC15833c {
        public C19255l() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            NoticeFolderBatchEditingFragment.this.m75811oa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$m */
    public class C19256m implements InterfaceC40499d<List<NoticeInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$m$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$m$b */
        public class b extends C2815a<ExtendParam> {
            public b() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$m$c */
        public class c extends C2815a<ArrayList<IssuingArray>> {
            public c() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$m$d */
        public class d extends C2815a<ArrayList<NoticePersonnelInfo>> {
            public d() {
            }
        }

        public C19256m() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoticeInfo> list) {
            NoticeFolderBatchEditingFragment.this.f70407G.m61058g();
            if (list == null || list.size() < 20) {
                NoticeFolderBatchEditingFragment.this.f70407G.m61059h(false, true);
            } else {
                NoticeFolderBatchEditingFragment.this.f70407G.m61059h(true, false);
            }
            if (C33960f.m137131g(list)) {
                return;
            }
            for (NoticeInfo noticeInfo : list) {
                if (noticeInfo != null) {
                    noticeInfo.setToNames((List) C40262a.m163449b(noticeInfo.getToNameStr(), new a().m2969g()));
                    noticeInfo.setExtendParam((ExtendParam) C40262a.m163449b(noticeInfo.getExtendParamStr(), new b().m2969g()));
                    noticeInfo.setIssuingArray((List) C40262a.m163449b(noticeInfo.getIssuingArrayStr(), new c().m2969g()));
                    noticeInfo.setReceiverArray((ArrayList) C40262a.m163449b(noticeInfo.getReceiverArrayStr(), new d().m2969g()));
                }
            }
            NoticeFolderBatchEditingFragment.this.f70442x.addAll(list);
            NoticeFolderBatchEditingFragment.this.f70401A = list.get(list.size() - 1).getId() + "";
            NoticeFolderBatchEditingFragment.this.f70426h.notifyDataSetChanged();
            NoticeFolderBatchEditingFragment.this.m75784Da(true);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            NoticeFolderBatchEditingFragment.this.f70407G.m61058g();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$n */
    public class C19257n implements InterfaceC40498c<List<NoticeInfo>> {
        public C19257n() {
        }

        /* JADX WARN: Removed duplicated region for block: B:75:0x0285  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public List<NoticeInfo> m75860a() {
            List<NoticeInfo> listM136116b0;
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NoticeFolderBatchEditingFragment.this.f70415O) {
                listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136118d0(NoticeFolderBatchEditingFragment.this.f70401A);
            } else if (NoticeFolderBatchEditingFragment.this.f70441w != 0) {
                if (NoticeFolderBatchEditingFragment.this.f70413M == 0) {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136103O(NoticeFolderBatchEditingFragment.this.f70401A, NoticeFolderBatchEditingFragment.this.f70441w, NoticeFolderBatchEditingFragment.this.f70405E);
                } else {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136102N(NoticeFolderBatchEditingFragment.this.f70401A, NoticeFolderBatchEditingFragment.this.f70441w, NoticeFolderBatchEditingFragment.this.f70405E);
                }
            } else if (!C26117w.m106867s(NoticeFolderBatchEditingFragment.this.f70402B)) {
                C33659h c33659h = NoticeFolderBatchEditingFragment.this.f70437s;
                String str2 = NoticeFolderBatchEditingFragment.this.f70401A;
                if (NoticeFolderBatchEditingFragment.this.f70406F == null) {
                    str = "0";
                } else {
                    str = "1";
                }
                listM136116b0 = c33659h.m136096H(str2, str, NoticeFolderBatchEditingFragment.this.f70403C);
            } else if (!C26117w.m106867s(NoticeFolderBatchEditingFragment.this.f70414N)) {
                listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136096H(NoticeFolderBatchEditingFragment.this.f70401A, "", "circleId" + NoticeFolderBatchEditingFragment.this.f70414N);
                Iterator<NoticeInfo> it = listM136116b0.iterator();
                while (it.hasNext()) {
                    NoticeInfo next = it.next();
                    if (next.getSend_sign() == 1 && next.getSendTag() == 0) {
                        it.remove();
                    }
                }
            } else if (NoticeFolderBatchEditingFragment.this.f70404D == C10883e.f36826J) {
                if (NoticeFolderBatchEditingFragment.this.f70405E == 0) {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136107S(NoticeFolderBatchEditingFragment.this.f70401A);
                } else if (NoticeFolderBatchEditingFragment.this.f70405E == 1) {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136106R(NoticeFolderBatchEditingFragment.this.f70401A);
                } else if (NoticeFolderBatchEditingFragment.this.f70405E == 2) {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136104P(NoticeFolderBatchEditingFragment.this.f70401A, 1000);
                } else if (NoticeFolderBatchEditingFragment.this.f70405E == 3) {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136105Q(NoticeFolderBatchEditingFragment.this.f70401A);
                } else if (NoticeFolderBatchEditingFragment.this.f70405E == 6) {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136116b0(NoticeFolderBatchEditingFragment.this.f70401A);
                } else {
                    listM136116b0 = null;
                }
            } else if (NoticeFolderBatchEditingFragment.this.f70404D == 4001) {
                listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136117c0();
            } else if (NoticeFolderBatchEditingFragment.this.f70405E == 0) {
                if (NoticeFolderBatchEditingFragment.this.f70413M == 0) {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136110V(NoticeFolderBatchEditingFragment.this.f70401A, "20");
                } else {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136108T(NoticeFolderBatchEditingFragment.this.f70401A);
                }
            } else if (NoticeFolderBatchEditingFragment.this.f70405E == 1) {
                listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136115a0(NoticeFolderBatchEditingFragment.this.f70401A);
            } else if (NoticeFolderBatchEditingFragment.this.f70405E == 2) {
                if (NoticeFolderBatchEditingFragment.this.f70413M == 0) {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136113Y(NoticeFolderBatchEditingFragment.this.f70401A, 1000);
                } else {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136109U(NoticeFolderBatchEditingFragment.this.f70401A, 1000);
                }
            } else if (NoticeFolderBatchEditingFragment.this.f70405E == 3) {
                listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136114Z(NoticeFolderBatchEditingFragment.this.f70401A);
            } else if (NoticeFolderBatchEditingFragment.this.f70405E == 4) {
                if (NoticeFolderBatchEditingFragment.this.f70413M == 0) {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136112X(NoticeFolderBatchEditingFragment.this.f70401A, 0);
                } else {
                    listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136111W(NoticeFolderBatchEditingFragment.this.f70401A, 0);
                }
            } else if (NoticeFolderBatchEditingFragment.this.f70405E == 6) {
                listM136116b0 = NoticeFolderBatchEditingFragment.this.f70437s.m136116b0(NoticeFolderBatchEditingFragment.this.f70401A);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM136116b0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoticeInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM75860a = m75860a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM75860a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$o */
    public class DialogInterfaceOnClickListenerC19258o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JSONArray f70468a;

        /* renamed from: b */
        public final /* synthetic */ JSONArray f70469b;

        public DialogInterfaceOnClickListenerC19258o(final JSONArray val$sb_notice, final JSONArray val$sb_folder) {
            this.f70468a = val$sb_notice;
            this.f70469b = val$sb_folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException, Resources.NotFoundException {
            if (NoticeFolderBatchEditingFragment.this.f70404D == 4001) {
                NoticeFolderBatchEditingFragment.this.m75833da(this.f70468a, true);
            } else if (NoticeFolderBatchEditingFragment.this.f70404D == 4003) {
                NoticeFolderBatchEditingFragment.this.m75829Y9();
            } else {
                NoticeFolderBatchEditingFragment.this.m75832ca(this.f70469b, this.f70468a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$p */
    public class DialogInterfaceOnClickListenerC19259p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JSONArray f70471a;

        public DialogInterfaceOnClickListenerC19259p(final JSONArray val$sb_notice) {
            this.f70471a = val$sb_notice;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeFolderBatchEditingFragment.this.m75833da(this.f70471a, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeFolderBatchEditingFragment$q */
    public class DialogInterfaceOnClickListenerC19260q implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19260q() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeFolderBatchEditingFragment.this.m75826Ea(true);
        }
    }

    /* renamed from: Ba */
    private void m75781Ba() {
        for (int i11 = 0; i11 < this.f70442x.size(); i11++) {
            Parcelable parcelable = this.f70442x.get(i11);
            if (parcelable != null) {
                if (parcelable instanceof Folders) {
                    Folders folders = (Folders) parcelable;
                    if (this.f70443y.contains(folders)) {
                        this.f70443y.remove(folders);
                    } else {
                        this.f70443y.add(folders);
                    }
                } else if (parcelable instanceof NoticeInfo) {
                    NoticeInfo noticeInfo = (NoticeInfo) parcelable;
                    if (this.f70444z.contains(noticeInfo)) {
                        this.f70444z.remove(noticeInfo);
                    } else {
                        this.f70444z.add(noticeInfo);
                    }
                }
            }
        }
        if (this.f70443y.isEmpty()) {
            this.f70434p.m77523a();
        } else {
            this.f70434p.m77525c();
        }
        this.f70443y.clear();
        this.f70444z.clear();
    }

    /* renamed from: ma */
    public final boolean m75841ma() {
        int top2 = 1;
        int order = -1;
        for (int i11 = 0; i11 < this.f70442x.size(); i11++) {
            Parcelable parcelable = this.f70442x.get(i11);
            if (parcelable instanceof Folders) {
                Folders folders = (Folders) parcelable;
                if (top2 != folders.getTop()) {
                    top2 = folders.getTop();
                    order = folders.getOrder();
                } else if (order == -1) {
                    order = folders.getOrder();
                } else {
                    int order2 = folders.getOrder();
                    if (order < order2) {
                        return true;
                    }
                    order = order2;
                }
            }
        }
        return false;
    }

    /* renamed from: na */
    public final boolean m75842na(List<NoticeInfo> list) {
        if (C33960f.m137131g(list)) {
            return false;
        }
        for (NoticeInfo noticeInfo : list) {
            if (noticeInfo != null && noticeInfo.getSendTag() == 1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: wa */
    public final void m75849wa(boolean isClose, boolean needSync) {
        NoticeFolderOperInfo noticeFolderOperInfoM75102s;
        for (int i11 = 0; i11 < this.f70442x.size(); i11++) {
            Parcelable parcelable = this.f70442x.get(i11);
            if (parcelable instanceof Folders) {
                Folders folders = (Folders) parcelable;
                folders.setOrder(this.f70442x.size() - i11);
                this.f70436r.m136038q(folders);
                if (needSync && (noticeFolderOperInfoM75102s = this.f70410J.m75102s(folders, 1)) != null) {
                    this.f70409I.m136050n(noticeFolderOperInfoM75102s);
                }
            }
        }
        this.f70439u = true;
        EventBus.getDefault().post(new C33982d(4));
        this.f70440v = false;
        if (isClose) {
            m75835fa();
        }
    }

    /* renamed from: Aa */
    private void m75779Aa() throws Resources.NotFoundException {
        if (this.f70424f.f36803h.isChecked()) {
            this.f70443y.clear();
            this.f70444z.clear();
            m75784Da(true);
        } else {
            this.f70443y.clear();
            this.f70444z.clear();
            for (Parcelable parcelable : this.f70442x) {
                if (parcelable instanceof NoticeInfo) {
                    this.f70444z.add((NoticeInfo) parcelable);
                } else if (parcelable instanceof Folders) {
                    this.f70443y.add((Folders) parcelable);
                }
            }
            m75784Da(false);
        }
        m75803Z9();
        this.f70426h.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public void m75784Da(boolean selAll) {
        if (selAll) {
            this.f70424f.f36803h.setChecked(true);
            this.f70424f.f36803h.setText(getString(C8207R.string.bookCollections_SelectAll));
        } else {
            this.f70424f.f36803h.setChecked(false);
            this.f70424f.f36803h.setText(getString(C8207R.string.bookCollections_canselSelectAll));
        }
    }

    /* renamed from: W9 */
    private void m75802W9(JSONArray array, NoticeInfo noticeInfo) {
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
            C6335d.m22919d().m23008u().mo22907e(f70398W, "addNoticeToArray e = " + e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m75803Z9() throws Resources.NotFoundException {
        if (this.f70443y.isEmpty() && this.f70444z.isEmpty()) {
            this.f70428j.setClickable(false);
            this.f70429k.setClickable(false);
            this.f70430l.setClickable(false);
            this.f70427i.setVisibility(8);
        } else if (!this.f70443y.isEmpty() || m75842na(this.f70444z)) {
            this.f70428j.setClickable(true);
            this.f70429k.setClickable(true);
            this.f70430l.setClickable(true);
            this.f70427i.setVisibility(0);
            this.f70428j.setBackgroundColor(Color.parseColor("#303E9CFA"));
        } else {
            this.f70428j.setClickable(true);
            this.f70429k.setClickable(true);
            this.f70430l.setClickable(true);
            this.f70427i.setVisibility(0);
            this.f70428j.setBackgroundColor(Color.parseColor("#FF3E9CFA"));
        }
        int i11 = this.f70404D;
        if (i11 == 4001) {
            this.f70428j.setBackgroundColor(Color.parseColor("#FF3E9CFA"));
            C6784m.m24777m(this.f70428j, getString(C8207R.string.clazz_option_recover));
            Drawable drawable = getResources().getDrawable(C8207R.drawable.ic_notice_recycle_recover);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f70428j.setCompoundDrawables(null, drawable, null, null);
        } else if (i11 == C10883e.f36853f || i11 == 4003) {
            this.f70428j.setVisibility(8);
            this.f70430l.setVisibility(8);
            this.f70429k.setBackgroundResource(C8207R.color.color_ff3b30);
            this.f70429k.setCompoundDrawables(null, null, null, null);
            this.f70429k.setTextSize(16.0f);
        }
        if (this.f70415O) {
            this.f70428j.setVisibility(8);
        }
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m75804j9(NoticeFolderBatchEditingFragment noticeFolderBatchEditingFragment, int i11) {
        if (i11 < noticeFolderBatchEditingFragment.f70425g.getCount()) {
            noticeFolderBatchEditingFragment.f70425g.setSelectionFromTop(i11, noticeFolderBatchEditingFragment.f70420T);
        }
    }

    /* renamed from: ka */
    private ArrayList<Attachment> m75806ka() {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        if (!C33960f.m137131g(this.f70443y)) {
            Iterator<Folders> it = this.f70443y.iterator();
            while (it.hasNext()) {
                Attachment attachmentM51857r = C13449m.m51857r(it.next());
                if (attachmentM51857r != null) {
                    arrayList.add(attachmentM51857r);
                }
            }
        }
        if (!C33960f.m137131g(this.f70444z)) {
            Iterator<NoticeInfo> it2 = this.f70444z.iterator();
            while (it2.hasNext()) {
                arrayList.add(C13449m.m51856q(it2.next()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m75811oa() {
        int i11 = this.f70404D;
        if (i11 != 4001 && i11 != 4003) {
            C40496a.m164887c().m31224b(new C19257n(), this.f70411K).mo31205b(new C19256m());
        } else {
            this.f70407G.m61058g();
            this.f70407G.m61059h(false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m75813pa(Folders folders, String noticeIds, String idCodes) {
        if (C33960f.m137136l(this.f70423e)) {
            C19075a.m75128q().m75154d(this, folders == null ? null : folders.getUuid(), noticeIds, idCodes, new C19251h(idCodes));
        } else {
            m75822xa(idCodes);
        }
    }

    /* renamed from: Ca */
    public final void m75825Ca() throws Resources.NotFoundException {
        int i11 = 0;
        if (C33960f.m137131g(this.f70442x)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f70398W, "setOnLongClickData mLongClickFolderID=" + this.f70417Q + ",mLongClickNoticeID=" + this.f70416P + ",mLongClickUuId=" + this.f70418R);
        if (!C26117w.m106867s(this.f70418R)) {
            while (i11 < this.f70442x.size()) {
                Parcelable parcelable = this.f70442x.get(i11);
                if (parcelable instanceof NoticeInfo) {
                    NoticeInfo noticeInfo = (NoticeInfo) parcelable;
                    if (C26117w.m106852d(noticeInfo.getUu_id(), this.f70418R)) {
                        m75851za();
                        m75845sa(noticeInfo);
                        return;
                    }
                }
                i11++;
            }
            return;
        }
        if (this.f70417Q > 0) {
            while (i11 < this.f70442x.size()) {
                Parcelable parcelable2 = this.f70442x.get(i11);
                if (parcelable2 instanceof Folders) {
                    Folders folders = (Folders) parcelable2;
                    if (folders.getId() == this.f70417Q) {
                        m75851za();
                        m75844ra(folders);
                        return;
                    }
                }
                i11++;
            }
            return;
        }
        if (this.f70416P > 0) {
            while (i11 < this.f70442x.size()) {
                Parcelable parcelable3 = this.f70442x.get(i11);
                if (parcelable3 instanceof NoticeInfo) {
                    NoticeInfo noticeInfo2 = (NoticeInfo) parcelable3;
                    if (noticeInfo2.getId() == this.f70416P) {
                        m75851za();
                        m75845sa(noticeInfo2);
                        return;
                    }
                }
                i11++;
            }
        }
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        Parcelable parcelable = this.f70442x.get(from);
        Parcelable parcelable2 = this.f70442x.get(to2);
        if (parcelable instanceof NoticeInfo) {
            C6518a.m23606k(this.f70423e, "通知不可手动排序哦").m23623s();
            return;
        }
        if (parcelable2 instanceof NoticeInfo) {
            C6518a.m23606k(this.f70423e, "文件夹不可与通知混排哦").m23623s();
            return;
        }
        if ((parcelable instanceof Folders) && (parcelable2 instanceof Folders)) {
            Folders folders = (Folders) parcelable;
            Folders folders2 = (Folders) parcelable2;
            if ((folders.getTop() == 0 && folders.getTop() != folders2.getTop()) || (folders.getTop() == 1 && folders.getTop() != folders2.getTop())) {
                C6518a.m23606k(this.f70423e, "置顶文件夹不可与未置顶文件夹混排哦").m23623s();
                return;
            }
        }
        this.f70442x.remove(from);
        this.f70442x.add(to2, parcelable);
        if (m75841ma()) {
            this.f70440v = true;
            this.f70424f.f36802g.setVisibility(0);
        } else {
            this.f70440v = false;
            this.f70424f.f36802g.setVisibility(8);
        }
        this.f70426h.notifyDataSetChanged();
    }

    /* renamed from: V9 */
    public final void m75827V9(JSONArray array, Folders folder) {
        if (array == null || folder == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C33662k.f128575l, folder.getUuid());
            jSONObject.put("sendTag", folder.getSendFolder());
            array.put(jSONObject);
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22907e(f70398W, "addNoticeToArray e = " + e11);
        }
    }

    /* renamed from: X9 */
    public void m75828X9(View view) {
        this.f70424f = (TitleBarView) C6783l.m24761k(view, C8207R.id.viewTitleBar);
        this.f70425g = (DragSortListView) C6783l.m24761k(view, C8207R.id.listView);
        this.f70431m = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f70432n = C6783l.m24761k(view, C8207R.id.viewReload);
        this.f70433o = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
        this.f70427i = (LinearLayout) C6783l.m24761k(view, C8207R.id.ll_edit);
        this.f70429k = (TextView) C6783l.m24761k(view, C8207R.id.tv_delete);
        this.f70428j = (TextView) C6783l.m24761k(view, C8207R.id.tv_move);
        this.f70430l = (TextView) C6783l.m24761k(view, C8207R.id.tv_forward);
    }

    /* renamed from: Y9 */
    public final void m75829Y9() {
        StringBuilder sb2 = new StringBuilder();
        for (NoticeInfo noticeInfo : this.f70444z) {
            if (noticeInfo != null && !C26117w.m106867s(noticeInfo.getUu_id())) {
                sb2.append(noticeInfo.getUu_id());
                sb2.append(",");
            }
        }
        if (sb2.length() > 0) {
            String strSubstring = sb2.substring(0, sb2.length() - 1);
            if (C33960f.m137136l(this.f70423e)) {
                C19066f.m74974E(this.f70423e).m75019p(strSubstring, new C19246c());
            } else {
                C6518a.m23606k(this.f70423e, getString(C6447R.string.cx_exception_unknown_host_exception_network_unavailable)).m23623s();
            }
        }
    }

    /* renamed from: ba */
    public void m75831ba(JSONArray sb_folder, JSONArray sb_notice) {
        if (this.f70443y.size() > 0) {
            for (int i11 = 0; i11 < this.f70443y.size(); i11++) {
                m75827V9(sb_folder, this.f70443y.get(i11));
            }
        }
        if (this.f70444z.size() > 0) {
            for (int i12 = 0; i12 < this.f70444z.size(); i12++) {
                NoticeInfo noticeInfo = this.f70444z.get(i12);
                if (noticeInfo != null) {
                    if (this.f70413M == 0) {
                        m75802W9(sb_notice, noticeInfo);
                    } else if (this.f70444z.get(i12).getFoldId() <= 0 || this.f70404D == 4001) {
                        m75802W9(sb_notice, noticeInfo);
                    } else {
                        if (this.f70444z.get(i12).getFolderId() != 0) {
                            this.f70412L = this.f70437s.m136137p(noticeInfo.getFoldId(), noticeInfo.getFolderId());
                        } else {
                            this.f70412L = this.f70437s.m136123h0(noticeInfo.getFoldId());
                        }
                        List<NoticeInfo> list = this.f70412L;
                        if (list == null || list.size() <= 0) {
                            m75802W9(sb_notice, noticeInfo);
                        } else {
                            Iterator<NoticeInfo> it = this.f70412L.iterator();
                            while (it.hasNext()) {
                                m75802W9(sb_notice, it.next());
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: da */
    public final void m75833da(JSONArray jSONArray, boolean z11) {
        if (jSONArray == null) {
            return;
        }
        if (!C33960f.m137136l(getContext())) {
            C6518a.m23606k(getContext(), getString(C6447R.string.cx_exception_unknown_host_exception_network_unavailable)).m23623s();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f70398W, z11 + "=  = delOrResRecycle = " + jSONArray);
        if (jSONArray.length() == 0) {
            C6335d.m22919d().m23008u().mo22907e(f70398W, z11 + " = delOrResRecycle null= ");
        }
        C19075a.m75128q().m75159i(jSONArray, !z11 ? 1 : 0).observe(this, new C19248e(z11));
    }

    /* renamed from: fa */
    public final void m75835fa() {
        Intent intent = new Intent();
        intent.putExtra("isRefreshed", this.f70439u);
        this.f70423e.setResult(-1, intent);
        this.f70423e.finish();
    }

    /* renamed from: ga */
    public final boolean m75836ga() {
        return this.f70404D == 4001;
    }

    /* renamed from: ha */
    public final void m75837ha() {
        if (C33960f.m137131g(this.f70443y) && C33960f.m137131g(this.f70444z)) {
            return;
        }
        if (this.f70443y.size() + this.f70444z.size() > 20) {
            C6518a.m23606k(this.f70423e, "一次最多可转发20条").m23623s();
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        C13449m.m51821K(getActivity(), 1, sourceData, m75806ka(), 11);
    }

    /* renamed from: ia */
    public final boolean m75838ia() {
        return this.f70404D == 4003;
    }

    /* renamed from: ja */
    public BaseAdapter m75839ja() {
        NoticeListAdapter noticeListAdapter = new NoticeListAdapter(this.f70423e, this.f70442x);
        noticeListAdapter.m75922j(this.f70443y);
        noticeListAdapter.m75923k(this.f70444z);
        noticeListAdapter.m75916d(true);
        return noticeListAdapter;
    }

    /* renamed from: la */
    public final void m75840la() {
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this.f70423e);
        this.f70407G = viewTopicListFooter;
        viewTopicListFooter.m61055d(getString(C8207R.string.public_list_no_more_hint));
        this.f70407G.setTopicListFooterListener(this.f70422V);
        this.f70407G.m61059h(true, false);
        this.f70407G.findViewById(C8207R.id.rlLoadMore).setVisibility(8);
        this.f70425g.addFooterView(this.f70407G);
    }

    @Subscribe
    public void onCreateNoticeFolder(C33979a event) {
        if (this.f70441w != 0) {
            return;
        }
        Folders foldersM137258a = event.m137258a();
        if (this.f70442x.contains(foldersM137258a)) {
            return;
        }
        for (int i11 = 0; i11 < this.f70442x.size(); i11++) {
            Parcelable parcelable = this.f70442x.get(i11);
            if (parcelable instanceof Folders) {
                if (((Folders) parcelable).getTop() == 0) {
                    this.f70442x.add(i11, foldersM137258a);
                    return;
                }
            } else if (parcelable instanceof NoticeInfo) {
                this.f70442x.add(i11, foldersM137258a);
                return;
            }
        }
    }

    /* renamed from: qa */
    public final void m75843qa() throws InterruptedException, Resources.NotFoundException {
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        m75831ba(jSONArray, jSONArray2);
        if (this.f70444z.size() == 0 && this.f70443y.size() == 1 && this.f70443y.get(0).getNoticeCount() == 0) {
            if (this.f70404D == 4001) {
                m75833da(jSONArray2, true);
                return;
            } else {
                m75832ca(jSONArray, jSONArray2);
                return;
            }
        }
        int i11 = C8207R.string.notice_trash_delete_tip;
        if (m75836ga()) {
            i11 = C8207R.string.common_trash_sure_to_delete;
        } else if (m75838ia()) {
            i11 = C8207R.string.message_notice_delete_message;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f70423e);
        if (this.f70443y.size() != 0) {
            i11 = C8207R.string.pcenter_folder_delete;
        }
        customerDialog.m24858C(getString(i11)).m24869N(getString(C8207R.string.delete_resource), new DialogInterfaceOnClickListenerC19258o(jSONArray2, jSONArray)).m24864I(getString(C8207R.string.comment_cancle), null).show();
    }

    /* renamed from: ra */
    public final void m75844ra(Folders folders) throws Resources.NotFoundException {
        if (this.f70443y.contains(folders)) {
            this.f70443y.remove(folders);
        } else {
            this.f70443y.add(folders);
        }
        m75803Z9();
        if (this.f70444z.size() + this.f70443y.size() == this.f70442x.size()) {
            m75784Da(false);
        } else {
            m75784Da(true);
        }
        this.f70426h.notifyDataSetChanged();
    }

    /* renamed from: ta */
    public final void m75846ta() {
        if (this.f70404D != 4001) {
            m75847ua();
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        m75831ba(jSONArray, jSONArray2);
        new CustomerDialog(getContext()).m24858C(getString(C8207R.string.common_trash_sure_to_recover_notice)).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C8207R.string.clazz_option_recover), new DialogInterfaceOnClickListenerC19259p(jSONArray2)).show();
    }

    /* renamed from: ua */
    public void m75847ua() {
        Intent intent = new Intent(this.f70423e, (Class<?>) MoveNoticeFolderActivity.class);
        intent.putExtra("folderId", this.f70441w);
        startActivityForResult(intent, 10);
    }

    /* renamed from: va */
    public final void m75848va(boolean needSync) throws InterruptedException, Resources.NotFoundException {
        NoticeFolderOperInfo noticeFolderOperInfoM75102s;
        Iterator<Folders> it = this.f70443y.iterator();
        while (true) {
            int i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            Folders next = it.next();
            while (true) {
                if (i11 < this.f70442x.size()) {
                    Parcelable parcelable = this.f70442x.get(i11);
                    if ((parcelable instanceof Folders) && next.getId() == ((Folders) parcelable).getId()) {
                        this.f70442x.remove(i11);
                        C6335d.m22919d().m23008u().mo22909i(f70398W, "recordDeleteFolders");
                        this.f70436r.delete(next.getId() + "");
                        this.f70437s.m136130l(next.getId() + "");
                        this.f70435q.m34277K(3, next.getNoReadCount());
                        if (needSync && (noticeFolderOperInfoM75102s = this.f70410J.m75102s(next, 2)) != null) {
                            this.f70409I.m136050n(noticeFolderOperInfoM75102s);
                        }
                    } else {
                        i11++;
                    }
                }
            }
        }
        int i12 = 0;
        for (NoticeInfo noticeInfo : this.f70444z) {
            int i13 = 0;
            while (true) {
                if (i13 < this.f70442x.size()) {
                    Parcelable parcelable2 = this.f70442x.get(i13);
                    if ((parcelable2 instanceof NoticeInfo) && noticeInfo.equals((NoticeInfo) parcelable2)) {
                        this.f70442x.remove(i13);
                        if (noticeInfo.getFoldId() <= 0 || noticeInfo.getFoldTag() != 0 || this.f70413M == 0) {
                            C6335d.m22919d().m23008u().mo22909i(f70398W, noticeInfo.getSendTag() + " = updateToRecycle RECYCLE_TYPE_DELETE 2= " + noticeInfo.getId());
                            this.f70437s.m136090B0(noticeInfo, 1);
                        } else {
                            if (noticeInfo.getFolderId() != 0) {
                                this.f70412L = this.f70437s.m136137p(noticeInfo.getFoldId(), noticeInfo.getFolderId());
                            } else {
                                this.f70412L = this.f70437s.m136123h0(noticeInfo.getFoldId());
                            }
                            if (!C33960f.m137131g(this.f70412L)) {
                                for (NoticeInfo noticeInfo2 : this.f70412L) {
                                    C6335d.m22919d().m23008u().mo22909i(f70398W, noticeInfo2.getSendTag() + " = updateToRecycle RECYCLE_TYPE_DELETE 1= " + noticeInfo2.getId());
                                    this.f70437s.m136090B0(noticeInfo2, 1);
                                }
                            }
                        }
                        if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                            i12++;
                        }
                        if (needSync && !C33960f.m137131g(this.f70412L)) {
                            Iterator<NoticeInfo> it2 = this.f70412L.iterator();
                            while (it2.hasNext()) {
                                NoticeOperInfo noticeOperInfoM75105w = this.f70410J.m75105w(it2.next(), 2);
                                if (noticeOperInfoM75105w != null) {
                                    this.f70408H.m136166n(noticeOperInfoM75105w);
                                }
                            }
                        }
                    } else {
                        i13++;
                    }
                }
            }
        }
        if (i12 > 0) {
            this.f70435q.m34278L(i12, false);
        }
        this.f70443y.clear();
        this.f70444z.clear();
        if (this.f70442x.size() == 0) {
            this.f70424f.f36803h.setVisibility(8);
        }
        m75803Z9();
        this.f70426h.notifyDataSetChanged();
        this.f70439u = true;
        EventBus.getDefault().post(new C33982d(4));
        m75835fa();
    }

    /* renamed from: ya */
    public final void m75850ya() {
        if (this.f70440v) {
            new CustomerDialog(this.f70423e).m24858C(getString(C8207R.string.pcenter_folder_save)).m24864I(getString(C8207R.string.f26860no), new DialogInterfaceOnClickListenerC19244a()).m24869N(getString(C8207R.string.course_edit_save), new DialogInterfaceOnClickListenerC19260q()).show();
        } else {
            m75835fa();
        }
    }

    /* renamed from: za */
    public final void m75851za() {
        if (this.f70423e.getIntent() != null && this.f70419S >= 0) {
            int headerViewsCount = this.f70425g.getHeaderViewsCount();
            final int i11 = this.f70419S + headerViewsCount;
            C6335d.m22919d().m23008u().mo22909i(f70398W, "restoreScrollPosition mScrollPosition=" + this.f70419S + ",listViewHeaderCount=" + headerViewsCount + ",calculatedPosition=" + i11 + ",mScrollOffset=" + this.f70420T + ",mListView.getCount()=" + this.f70425g.getCount());
            if (i11 >= 0) {
                this.f70425g.post(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        NoticeFolderBatchEditingFragment.m75804j9(this.f72004a, i11);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m75822xa(String idCodes) {
        NoticeOperInfo noticeOperInfoM75105w;
        if (!C26117w.m106867s(idCodes)) {
            for (String str : idCodes.split(",")) {
                NoticeInfo noticeInfoM136095G = this.f70437s.m136095G(str);
                if (noticeInfoM136095G != null && (noticeOperInfoM75105w = this.f70410J.m75105w(noticeInfoM136095G, 1)) != null) {
                    this.f70408H.m136166n(noticeOperInfoM75105w);
                }
            }
        }
    }

    /* renamed from: Ea */
    public final void m75826Ea(boolean isClose) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (!C33960f.m137136l(this.f70423e)) {
            m75849wa(isClose, true);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        for (int i11 = 0; i11 < this.f70442x.size(); i11++) {
            Parcelable parcelable = this.f70442x.get(i11);
            if (parcelable instanceof Folders) {
                Folders folders = (Folders) parcelable;
                folders.setOrder(this.f70442x.size() - i11);
                try {
                    if (folders.getTop() == 1) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("uuid", folders.getUuid());
                        jSONObject2.put(C21091c.f77346c, folders.getOrder());
                        jSONArray2.put(jSONObject2);
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("uuid", folders.getUuid());
                        jSONObject3.put(C21091c.f77346c, folders.getOrder());
                        jSONArray.put(jSONObject3);
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
        try {
            jSONObject.put("top", jSONArray2);
            jSONObject.put("default", jSONArray);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        m75830aa(jSONObject.toString(), isClose);
    }

    /* renamed from: aa */
    public final void m75830aa(String jsonString, boolean isClose) {
        C19075a.m75128q().m75164n(this, jsonString, new C19245b(isClose));
    }

    /* renamed from: ca */
    public final void m75832ca(JSONArray folder_uuids, JSONArray noticeIds) throws InterruptedException, Resources.NotFoundException {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f70398W, folder_uuids + " = delFolders = " + noticeIds);
        if (!C33960f.m137136l(this.f70423e)) {
            m75848va(true);
        } else {
            C19075a.m75128q().m75161k(this, folder_uuids, noticeIds, new C19247d());
        }
    }

    /* renamed from: ea */
    public final void m75834ea(Folders folder) {
        C40496a.m164886b().mo31222a(new C19250g(folder)).mo31204a(this, new C19249f(folder));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        this.f70424f.f36802g.setText(getResources().getString(C8207R.string.f26861ok));
        this.f70424f.f36802g.setTextColor(Color.parseColor("#0099ff"));
        this.f70424f.f36803h.setText(getResources().getString(C8207R.string.bookCollections_SelectAll));
        this.f70424f.f36803h.setTextColor(Color.parseColor("#0099ff"));
        this.f70424f.f36798c.setText(getResources().getString(C8207R.string.pcenter_notes_my_reorder));
        this.f70424f.f36798c.setCompoundDrawables(null, null, null, null);
        this.f70424f.f36796a.setVisibility(0);
        this.f70424f.f36803h.setVisibility(0);
        this.f70424f.f36801f.setVisibility(8);
        this.f70424f.f36800e.setVisibility(8);
        this.f70424f.f36796a.setOnClickListener(this);
        this.f70424f.f36803h.setOnClickListener(this);
        this.f70424f.f36802g.setOnClickListener(this);
        this.f70428j.setOnClickListener(this);
        this.f70429k.setOnClickListener(this);
        this.f70430l.setOnClickListener(this);
        this.f70428j.setClickable(false);
        this.f70429k.setClickable(false);
        this.f70430l.setClickable(false);
        NoticeBatchEditingHeader noticeBatchEditingHeader = new NoticeBatchEditingHeader(getContext());
        this.f70434p = noticeBatchEditingHeader;
        this.f70425g.addHeaderView(noticeBatchEditingHeader);
        m75840la();
        this.f70425g.setOnScrollListener(this.f70421U);
        m75781Ba();
        BaseAdapter baseAdapterM75839ja = m75839ja();
        this.f70426h = baseAdapterM75839ja;
        this.f70425g.setAdapter((ListAdapter) baseAdapterM75839ja);
        this.f70425g.setDragEnabled(true);
        this.f70425g.setDropListener(this);
        this.f70425g.setOnItemClickListener(new C19253j());
        m75784Da(true);
        m75825Ca();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10) {
            if (resultCode == -1) {
                m75834ea((Folders) data.getParcelableExtra("folder"));
            }
        } else if (requestCode == 11 && resultCode == -1) {
            m75835fa();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f70423e = activity;
        this.f70435q = new C8814z2(activity);
        this.f70436r = C33655d.m136028m(activity);
        this.f70437s = C33659h.m136085t(activity);
        this.f70438t = C33658g.m136067o(activity);
        this.f70408H = C33660i.m136161l(this.f70423e);
        this.f70409I = C33656e.m136045l(this.f70423e);
        this.f70410J = C19073m.m75081t(this.f70423e);
        this.f70413M = C22775j0.m91364c(this.f70423e, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), 0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ArrayList arrayList = (ArrayList) C12265d.m47318b().m47321d("mListData");
            if (arrayList != null) {
                this.f70442x = arrayList;
                C12265d.m47318b().m47320c("mListData");
            }
            this.f70401A = arguments.getString("lastGetId");
            this.f70405E = arguments.getInt("isShow");
            this.f70402B = arguments.getString("courseId");
            this.f70414N = arguments.getString("groupId");
            this.f70406F = arguments.getParcelableArrayList("clazzList");
            this.f70403C = arguments.getString("tag");
            this.f70404D = arguments.getInt("from");
            this.f70441w = arguments.getInt("folderId");
            this.f70415O = arguments.getBoolean("isSendNotice", false);
            this.f70416P = arguments.getInt("longClickNoticeID", -1);
            this.f70417Q = arguments.getInt("longClickFolderID", -1);
            this.f70418R = arguments.getString("longClickUuId", null);
            this.f70419S = arguments.getInt("KEY_SCROLL_POSITION", -1);
            this.f70420T = arguments.getInt("KEY_SCROLL_OFFSET", 0);
        }
        EventBus.getDefault().register(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws InterruptedException, Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(300L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        TitleBarView titleBarView = this.f70424f;
        if (v11 == titleBarView.f36803h) {
            m75779Aa();
        } else {
            TextView textView = titleBarView.f36802g;
            if (v11 == textView) {
                textView.setVisibility(8);
                m75826Ea(false);
            } else if (v11 == titleBarView.f36796a) {
                m75850ya();
            } else if (v11 == this.f70429k) {
                m75843qa();
            } else {
                TextView textView2 = this.f70428j;
                if (v11 == textView2) {
                    if (C26117w.m106852d(textView2.getText().toString(), getString(C8207R.string.common_move))) {
                        if (!this.f70443y.isEmpty()) {
                            C6518a.m23606k(this.f70423e, getString(C8207R.string.notice_batch_folder_no_move)).m23623s();
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        } else if (m75842na(this.f70444z)) {
                            C6518a.m23606k(this.f70423e, getString(C8207R.string.notice_batch_mysend_no_move)).m23623s();
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                    }
                    m75846ta();
                } else if (v11 == this.f70430l) {
                    m75837ha();
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_noticefolder_batchedit, container, false);
        m75828X9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        getView().setFocusableInTouchMode(true);
        getView().requestFocus();
        getView().setOnKeyListener(new ViewOnKeyListenerC19252i());
        this.f70426h.notifyDataSetChanged();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: sa */
    public final void m75845sa(NoticeInfo noticeInfo) throws Resources.NotFoundException {
        if (!m75838ia()) {
            if (this.f70444z.contains(noticeInfo)) {
                this.f70444z.remove(noticeInfo);
            } else {
                this.f70444z.add(noticeInfo);
            }
        } else if (!this.f70444z.isEmpty()) {
            Iterator<NoticeInfo> it = this.f70444z.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(noticeInfo.getUu_id(), it.next().getUu_id())) {
                    it.remove();
                    break;
                }
            }
            this.f70444z.add(noticeInfo);
        } else {
            this.f70444z.add(noticeInfo);
        }
        m75803Z9();
        if (this.f70444z.size() + this.f70443y.size() == this.f70442x.size()) {
            m75784Da(false);
        } else {
            m75784Da(true);
        }
        this.f70426h.notifyDataSetChanged();
    }
}
