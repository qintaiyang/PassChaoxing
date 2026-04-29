package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.C18497c0;
import com.chaoxing.mobile.note.viewmodel.NoteListViewModel;
import com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32607e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import p548ek.C32825f;
import p571fa.HandlerC33023b;
import p678j9.C35109t;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MoveFolderFragment extends BaseSearchFragment implements View.OnClickListener, AdapterView.OnItemClickListener, C18497c0.b, InterfaceC0165e {

    /* renamed from: J */
    public static final int f63968J = 259;

    /* renamed from: K */
    public static final int f63969K = 65304;

    /* renamed from: L */
    public static final int f63970L = 101;

    /* renamed from: A */
    public TextView f63971A;

    /* renamed from: B */
    public View f63972B;

    /* renamed from: C */
    public ImageView f63973C;

    /* renamed from: D */
    public int f63974D;

    /* renamed from: E */
    public View f63975E;

    /* renamed from: F */
    public View f63976F;

    /* renamed from: G */
    public View f63977G;

    /* renamed from: I */
    public NoteMoveViewModel f63979I;

    /* renamed from: h */
    public SwipeListView f63980h;

    /* renamed from: i */
    public View f63981i;

    /* renamed from: j */
    public TextView f63982j;

    /* renamed from: k */
    public C18497c0 f63983k;

    /* renamed from: l */
    public C17334f f63984l;

    /* renamed from: m */
    public C17337i f63985m;

    /* renamed from: n */
    public ArrayList<Note> f63986n;

    /* renamed from: o */
    public ArrayList<NoteBook> f63987o;

    /* renamed from: p */
    public NoteBook f63988p;

    /* renamed from: q */
    public NoteBook f63989q;

    /* renamed from: r */
    public String f63990r;

    /* renamed from: s */
    public C17386t f63991s;

    /* renamed from: u */
    public Activity f63993u;

    /* renamed from: v */
    public Bundle f63994v;

    /* renamed from: w */
    public View f63995w;

    /* renamed from: x */
    public InterfaceC0162b f63996x;

    /* renamed from: y */
    public View f63997y;

    /* renamed from: z */
    public TextView f63998z;

    /* renamed from: t */
    public Note f63992t = null;

    /* renamed from: H */
    public Handler f63978H = new HandlerC33023b(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$a */
    public class C17800a implements Observer<C35109t<TData<String>>> {
        public C17800a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<TData<String>> tDataResponse) {
            if (tDataResponse.isSuccessful()) {
                TData<String> tDataM139286g = tDataResponse.m139286g();
                if (tDataM139286g != null && tDataM139286g.getResult() == 1) {
                    MoveFolderFragment.this.f63977G.setVisibility(0);
                } else {
                    MoveFolderFragment.this.f63977G.setVisibility(8);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$b */
    public class RunnableC17801b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17801b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MoveFolderFragment.this.f63980h.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$c */
    public class RunnableC17802c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17802c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MoveFolderFragment.this.f63980h.m107074y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$d */
    public class C17803d implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64000a;

        public C17803d(final NoteBook val$newNoteBook) {
            this.f64000a = val$newNoteBook;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean aBoolean) {
            if (aBoolean == null || !aBoolean.booleanValue()) {
                C6518a.m23606k(MoveFolderFragment.this.getContext(), "移动失败，专题内最多支持三级单元").m23623s();
            } else {
                MoveFolderFragment.this.m69584ea(this.f64000a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$e */
    public class C17804e implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f64002a;

        public C17804e(final MediatorLiveData val$liveData) {
            this.f64002a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f64002a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$f */
    public class C17805f implements InterfaceC40498c<Boolean> {
        public C17805f() {
        }

        /* renamed from: a */
        public Boolean m69590a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (MoveFolderFragment.this.f63987o != null && !MoveFolderFragment.this.f63987o.isEmpty()) {
                Iterator it = MoveFolderFragment.this.f63987o.iterator();
                while (it.hasNext()) {
                    NoteBook noteBook = (NoteBook) it.next();
                    if (noteBook != null && noteBook.getCategory() != 5 && !MoveFolderFragment.this.f63984l.m67203g(noteBook.getCid(), 0)) {
                        Boolean bool = Boolean.FALSE;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return bool;
                    }
                }
                Boolean bool2 = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
            Boolean bool3 = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool3;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM69590a = m69590a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM69590a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$g */
    public class DialogInterfaceOnClickListenerC17806g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64005a;

        public DialogInterfaceOnClickListenerC17806g(final NoteBook val$mNoteBook) {
            this.f64005a = val$mNoteBook;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MoveFolderFragment.this.m69578Y9(this.f64005a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$h */
    public class DialogInterfaceOnClickListenerC17807h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17807h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$i */
    public class DialogInterfaceOnClickListenerC17808i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64008a;

        public DialogInterfaceOnClickListenerC17808i(final NoteBook val$mNoteBook) {
            this.f64008a = val$mNoteBook;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MoveFolderFragment.this.m69578Y9(this.f64008a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$j */
    public class DialogInterfaceOnClickListenerC17809j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17809j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$k */
    public class ViewOnTouchListenerC17810k implements View.OnTouchListener {
        public ViewOnTouchListenerC17810k() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            MoveFolderFragment.this.m69548T9();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$l */
    public class C17811l implements InterfaceC40499d<ArrayList<NoteInfo>> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64012a;

        public C17811l(final NoteBook val$newNoteBook) {
            this.f64012a = val$newNoteBook;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<NoteInfo> noteInfos) {
            MoveFolderFragment.this.f63981i.setVisibility(8);
            C17373o.m67576n(MoveFolderFragment.this.f63993u).m67591w();
            C17373o.m67576n(MoveFolderFragment.this.f63993u).m67592x();
            if (MoveFolderFragment.this.f63974D == C10883e.f36861j && this.f64012a.getCategory() == 5) {
                new C15932u().m61540h(MoveFolderFragment.this.getContext(), this.f64012a);
            }
            if (MoveFolderFragment.this.f63992t != null) {
                Intent intent = new Intent();
                intent.putExtra("note", MoveFolderFragment.this.f63992t);
                MoveFolderFragment.this.f63993u.setResult(-1, intent);
                ArrayList arrayList = new ArrayList();
                if (MoveFolderFragment.this.f63987o != null && !MoveFolderFragment.this.f63987o.isEmpty()) {
                    Iterator it = MoveFolderFragment.this.f63987o.iterator();
                    while (it.hasNext()) {
                        arrayList.add(MoveFolderFragment.m69546M9((NoteBook) it.next(), this.f64012a));
                    }
                }
                EventBus.getDefault().post(new C32607e(noteInfos, arrayList));
            } else {
                ArrayList arrayList2 = new ArrayList();
                if (MoveFolderFragment.this.f63987o != null && !MoveFolderFragment.this.f63987o.isEmpty()) {
                    Iterator it2 = MoveFolderFragment.this.f63987o.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(MoveFolderFragment.m69546M9((NoteBook) it2.next(), this.f64012a));
                    }
                }
                EventBus.getDefault().post(new C32607e(noteInfos, arrayList2));
                MoveFolderFragment.this.f63993u.setResult(-1);
            }
            MoveFolderFragment.this.f63993u.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$m */
    public class C17812m implements InterfaceC40498c<ArrayList<NoteInfo>> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64014a;

        public C17812m(final NoteBook val$newNoteBook) {
            this.f64014a = val$newNoteBook;
        }

        /* renamed from: a */
        public ArrayList<NoteInfo> m69592a() throws SQLiteException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            MoveFolderFragment moveFolderFragment = MoveFolderFragment.this;
            ArrayList<NoteInfo> arrayListM69580aa = moveFolderFragment.m69580aa(moveFolderFragment.f63986n, this.f64014a);
            MoveFolderFragment moveFolderFragment2 = MoveFolderFragment.this;
            moveFolderFragment2.m69579Z9(moveFolderFragment2.f63987o, this.f64014a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM69580aa;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<NoteInfo> doInBackground() throws SQLiteException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteInfo> arrayListM69592a = m69592a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM69592a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$n */
    public class ViewOnClickListenerC17813n implements View.OnClickListener {
        public ViewOnClickListenerC17813n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(MoveFolderFragment.this.f63993u, (Class<?>) MoveFolderSearchActivity.class);
            intent.putExtras((Bundle) MoveFolderFragment.this.f63994v.clone());
            MoveFolderFragment.this.startActivityForResult(intent, 65304);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$o */
    public class C17814o implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C17814o() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(MoveFolderFragment.this.getActivity())) {
                return;
            }
            MoveFolderFragment.this.m69577X9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$p */
    public class ViewOnClickListenerC17815p implements View.OnClickListener {
        public ViewOnClickListenerC17815p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MoveFolderFragment.this.m69547P9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$q */
    public class ViewOnClickListenerC17816q implements View.OnClickListener {
        public ViewOnClickListenerC17816q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MoveFolderFragment moveFolderFragment = MoveFolderFragment.this;
            moveFolderFragment.m69581ca(moveFolderFragment.f63989q);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$r */
    public class C17817r implements Observer<NoteBook> {
        public C17817r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(MoveFolderFragment.this.getContext(), (Class<?>) CreateNoteHeJiActivity.class);
            if (noteBook != null && (noteBook.getCategory() == 5 || noteBook.getCategory() == 6)) {
                noteBook = null;
            }
            intent.putExtra("pNoteBook", noteBook);
            MoveFolderFragment.this.startActivityForResult(intent, 101);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$s */
    public class C17818s implements Observer<List<NoteBook>> {
        public C17818s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            MoveFolderFragment.this.f63981i.setVisibility(8);
            if (MoveFolderFragment.this.f63980h.m107122f()) {
                MoveFolderFragment.this.f63980h.m107125i();
            }
            MoveFolderFragment.this.f63980h.setHasMoreData(false);
            MoveFolderFragment.this.m69553ha();
            MoveFolderFragment moveFolderFragment = MoveFolderFragment.this;
            moveFolderFragment.m69583da(moveFolderFragment.f63979I.m73918v());
            MoveFolderFragment.this.m69552ga();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$t */
    public class C17819t implements Observer<TListNewData<NoteBook>> {
        public C17819t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TListNewData<NoteBook> noteBookTDataList) {
            MoveFolderFragment.this.f63981i.setVisibility(8);
            if (MoveFolderFragment.this.f63980h.m107122f()) {
                MoveFolderFragment.this.f63980h.m107125i();
            }
            MoveFolderFragment.this.f63980h.setHasMoreData(MoveFolderFragment.this.f63979I.m73912p() != 1);
            if (noteBookTDataList == null || noteBookTDataList.getResult() != 1) {
                MoveFolderFragment.this.f63980h.setHasMoreData(false);
                if (MoveFolderFragment.this.f63979I.m73922z()) {
                    MoveFolderFragment.this.f63975E.setVisibility(0);
                } else {
                    MoveFolderFragment.this.f63975E.setVisibility(8);
                }
                C6518a.m23606k(MoveFolderFragment.this.getContext(), (noteBookTDataList == null || TextUtils.isEmpty(noteBookTDataList.getErrorMsg())) ? "加载失败" : noteBookTDataList.getErrorMsg()).m23623s();
            } else {
                MoveFolderFragment.this.m69553ha();
                MoveFolderFragment moveFolderFragment = MoveFolderFragment.this;
                moveFolderFragment.m69583da(moveFolderFragment.f63979I.m73918v());
            }
            MoveFolderFragment.this.m69552ga();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveFolderFragment$u */
    public class C17820u implements Observer<List<NoteBook>> {
        public C17820u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            MoveFolderFragment.this.f63981i.setVisibility(8);
            if (MoveFolderFragment.this.f27009e) {
                MoveFolderFragment.this.m69553ha();
                MoveFolderFragment.this.m69583da(noteBooks);
            } else {
                MoveFolderFragment.this.f63998z.setVisibility(8);
                MoveFolderFragment.this.m69549U9();
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* renamed from: M9 */
    public static NoteBook m69546M9(NoteBook noteBook, NoteBook parent) {
        NoteBook noteBook2 = new NoteBook();
        noteBook2.setName(noteBook.getName());
        noteBook2.setAuthorName(noteBook.getAuthorName());
        noteBook2.setLogo(noteBook.getLogo());
        noteBook2.setGroupInfos(noteBook.getGroupInfos());
        noteBook2.setParent(parent);
        noteBook2.setNumCount(noteBook.getNumCount());
        noteBook2.setVersion(noteBook.getVersion());
        noteBook2.setTop(noteBook.getTop());
        noteBook2.setCategory(noteBook.getCategory());
        noteBook2.setTag(noteBook.getTag());
        noteBook2.setSort(noteBook.getSort());
        noteBook2.setCid(noteBook.getCid());
        noteBook2.setPcid(parent == null ? "" : parent.getCid());
        noteBook2.setCreaterName(noteBook.getCreaterName());
        noteBook2.setCreaterPuid(noteBook.getCreaterPuid());
        noteBook2.setCreaterPic(noteBook.getCreaterPic());
        noteBook2.setCircleGroupIds(noteBook.getCircleGroupIds());
        noteBook2.setFriendsGroupIds(noteBook.getFriendsGroupIds());
        noteBook2.setIntroduce(noteBook.getIntroduce());
        noteBook2.setEditStatus(noteBook.getEditStatus());
        noteBook2.setOpenedState(noteBook.getOpenedState());
        noteBook2.setUpdateTime(noteBook.getUpdateTime());
        noteBook2.setCreateTime(noteBook.getCreateTime());
        noteBook2.setDeptIds(noteBook.getDeptIds());
        noteBook2.setPraiseCount(noteBook.getPraiseCount());
        noteBook2.setReadCount(noteBook.getReadCount());
        noteBook2.setReplyCount(noteBook.getReplyCount());
        noteBook2.setS_readcount(noteBook.getS_readcount());
        noteBook2.setS_praisecount(noteBook.getS_praisecount());
        noteBook2.setS_replycount(noteBook.getS_replycount());
        noteBook2.setDeleted(noteBook.getDeleted());
        noteBook2.setIsPraise(noteBook.getIsPraise());
        noteBook2.setDisplayable(noteBook.getDisplayable());
        return noteBook2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m69548T9() {
        C8162a.m31301a(this.f63993u.getCurrentFocus());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m69549U9() {
        NoteBook noteBook = this.f63989q;
        if (noteBook == null) {
            this.f63979I.m73918v().add(0, m69572O9());
            if (this.f63979I.m73921y()) {
                this.f63979I.m73918v().add(1, m69573Q9());
            }
        } else if (!m69576W9(noteBook)) {
            this.f63979I.m73918v().add(0, m69571N9());
        }
        this.f63983k.m72546h(m69575S9());
        this.f63983k.notifyDataSetChanged();
    }

    /* renamed from: V9 */
    private void m69550V9(View view) {
        this.f63980h = (SwipeListView) view.findViewById(C8207R.id.listView);
        this.f63981i = view.findViewById(C8207R.id.vLoading);
        this.f63982j = (TextView) view.findViewById(C8207R.id.tvLoading);
        this.f63995w = view.findViewById(C8207R.id.rlMoveTop);
        View viewFindViewById = view.findViewById(C8207R.id.viewReload);
        this.f63975E = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f63998z = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f63971A = (TextView) view.findViewById(C8207R.id.tvMoveTitle);
        this.f63998z.setVisibility(8);
        if (this.f63996x != null) {
            this.f63995w.setVisibility(8);
        }
        if (this.f63996x == null) {
            View viewInflate = LayoutInflater.from(this.f63993u).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            this.f63997y = viewInflate;
            viewInflate.setOnClickListener(new ViewOnClickListenerC17813n());
            this.f63980h.addHeaderView(this.f63997y);
        }
        this.f63980h.setHasMoreData(false);
        this.f63980h.setLoadNextPageListener(new C17814o());
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.ivCreateFolder);
        this.f63973C = imageView;
        imageView.setVisibility(0);
        this.f63973C.setOnClickListener(this);
        this.f63982j.setText("正在保存，请稍后...");
        view.findViewById(C8207R.id.btnLeft).setOnClickListener(this);
        this.f63980h.setOnItemClickListener(this);
        this.f63972B.setOnClickListener(new ViewOnClickListenerC17815p());
        View viewFindViewById2 = this.f63976F.findViewById(C8207R.id.cooperateContainer);
        this.f63977G = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f63976F.setOnClickListener(new ViewOnClickListenerC17816q());
    }

    /* renamed from: ba */
    public static MoveFolderFragment m69551ba(Bundle args) {
        MoveFolderFragment moveFolderFragment = new MoveFolderFragment();
        moveFolderFragment.setArguments(args);
        return moveFolderFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m69552ga() {
        if (this.f63979I.m73922z()) {
            this.f63978H.postDelayed(new RunnableC17802c(), 500L);
        } else {
            this.f63978H.postDelayed(new RunnableC17801b(), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m69553ha() {
        if (!this.f63979I.m73922z()) {
            this.f63998z.setVisibility(8);
        } else if (this.f63979I.m73887D()) {
            this.f63998z.setText("暂无搜索结果");
            this.f63998z.setVisibility(0);
        } else {
            this.f63998z.setText("暂无数据");
            this.f63998z.setVisibility(0);
        }
    }

    /* renamed from: L9 */
    public LiveData<Boolean> m69569L9(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (noteBook == null) {
            mediatorLiveData.postValue(Boolean.TRUE);
            return mediatorLiveData;
        }
        if (noteBook.getCategory() != 5) {
            mediatorLiveData.postValue(Boolean.TRUE);
            return mediatorLiveData;
        }
        ArrayList<NoteBook> arrayList = this.f63987o;
        if (arrayList == null || arrayList.isEmpty()) {
            mediatorLiveData.postValue(Boolean.TRUE);
            return mediatorLiveData;
        }
        if (noteBook.getCategory() != 5) {
            mediatorLiveData.postValue(Boolean.TRUE);
            return mediatorLiveData;
        }
        try {
            C40496a.m164886b().mo31222a(new C17805f()).mo31204a(getViewLifecycleOwner(), new C17804e(mediatorLiveData));
            return mediatorLiveData;
        } catch (Exception e11) {
            e11.printStackTrace();
            return mediatorLiveData;
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18497c0.b
    /* renamed from: M1 */
    public void mo69570M1(NoteBook noteBook) {
        if (noteBook != null && noteBook.getCategory() == 5) {
            m69574R9(noteBook);
            return;
        }
        Intent intent = new Intent(this.f63993u, (Class<?>) MoveFolderActivity.class);
        Bundle bundle = new Bundle(this.f63994v);
        bundle.putParcelable("pNoteBook", noteBook);
        intent.putExtras(bundle);
        startActivityForResult(intent, 259);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f63979I.clear();
        this.f63979I.m73899P("");
        this.f63983k.notifyDataSetChanged();
        m69582d(keyword);
    }

    /* renamed from: N9 */
    public final NoteBook m69571N9() {
        NoteBook noteBookM67176C = this.f63984l.m67176C(this.f63990r);
        noteBookM67176C.setName(noteBookM67176C.getName());
        noteBookM67176C.setShowIcon(false);
        return noteBookM67176C;
    }

    /* renamed from: O9 */
    public final NoteBook m69572O9() {
        NoteBook noteBook = new NoteBook();
        noteBook.setCid("");
        noteBook.setName(getString(C8207R.string.note_root));
        noteBook.setShowIcon(false);
        return noteBook;
    }

    /* renamed from: Q9 */
    public final NoteBook m69573Q9() {
        NoteBook noteBook = new NoteBook();
        noteBook.setCid(NoteListViewModel.f67886y);
        noteBook.setName(getString(C8207R.string.comment_note_subject_lib));
        noteBook.setShowIcon(true);
        return noteBook;
    }

    /* renamed from: R9 */
    public final void m69574R9(NoteBook noteBook) {
        Intent intent = new Intent(this.f63993u, (Class<?>) MoveNoteToHeJiActivity.class);
        Bundle bundle = new Bundle(this.f63994v);
        bundle.putParcelable("noteBook", noteBook);
        bundle.putBoolean("isMove", true);
        intent.putExtras(bundle);
        startActivityForResult(intent, 259);
    }

    /* renamed from: S9 */
    public final Map<String, Boolean> m69575S9() {
        HashMap map = new HashMap();
        Iterator<NoteBook> it = this.f63987o.iterator();
        while (it.hasNext()) {
            NoteBook next = it.next();
            map.put(next.getPcid() == null ? "" : next.getPcid(), Boolean.TRUE);
            map.put(next.getCid(), Boolean.FALSE);
        }
        return map;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f63996x = listener;
    }

    /* renamed from: W9 */
    public boolean m69576W9(NoteBook mNoteBook) {
        return mNoteBook != null && TextUtils.equals(mNoteBook.getCid(), NoteListViewModel.f67886y);
    }

    /* renamed from: X9 */
    public final void m69577X9() {
        if (this.f63979I.m73887D() && TextUtils.isEmpty(this.f63979I.m73911o())) {
            return;
        }
        this.f63998z.setVisibility(8);
        this.f63975E.setVisibility(8);
        if (this.f63979I.m73922z()) {
            this.f63981i.setVisibility(0);
        }
        if (!m69576W9(this.f63989q)) {
            try {
                this.f63979I.m73890G().observe(getViewLifecycleOwner(), new C17820u());
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (!this.f63979I.m73885B()) {
            try {
                this.f63979I.m73889F().observe(getViewLifecycleOwner(), new C17819t());
                return;
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        try {
            if (!this.f63979I.m73887D()) {
                m69585fa();
            }
            this.f63979I.m73892I().observe(getViewLifecycleOwner(), new C17818s());
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: Y9 */
    public final void m69578Y9(NoteBook newNoteBook) {
        this.f63981i.setVisibility(0);
        C40496a.m164886b().mo31222a(new C17812m(newNoteBook)).mo31204a(this, new C17811l(newNoteBook));
    }

    /* renamed from: Z9 */
    public final void m69579Z9(List<NoteBook> noteBooks, NoteBook newNoteBook) throws SQLiteException, InterruptedException {
        NoteBook noteBookM67176C;
        if (noteBooks == null || noteBooks.isEmpty()) {
            return;
        }
        NoteBook noteBookM67176C2 = this.f63984l.m67176C(noteBooks.get(0).getCid());
        if (noteBookM67176C2 != null) {
            String pcid = noteBookM67176C2.getPcid();
            if (!C26117w.m106867s(pcid) && (noteBookM67176C = this.f63984l.m67176C(pcid)) != null) {
                noteBookM67176C.setCanSync(1);
                this.f63984l.m67208i0(noteBookM67176C);
            }
        }
        if (newNoteBook != null && newNoteBook.getCategory() == 5) {
            new C17386t(getContext(), C17334f.m67173u(getContext()).m67228v(newNoteBook.getPcid())).m67726B();
        } else if (C26117w.m106854f(newNoteBook.getCid(), this.f63990r)) {
            this.f63991s.m67730i(noteBooks);
        } else {
            C17386t c17386t = new C17386t(getContext(), this.f63984l.m67228v(newNoteBook.getPcid()));
            c17386t.m67726B();
            c17386t.m67730i(noteBooks);
        }
        double dM67232z = C17334f.m67173u(getContext()).m67232z(newNoteBook.getCid());
        for (int i11 = 0; i11 < noteBooks.size(); i11++) {
            NoteBook noteBook = noteBooks.get(i11);
            if (noteBook != null && noteBook.getCategory() == 5 && newNoteBook.getCategory() == 5) {
                List<Note> listM67336x = this.f63985m.m67336x(noteBook.getCid());
                List<NoteBook> listM67228v = this.f63984l.m67228v(noteBook.getCid());
                m69580aa(listM67336x, newNoteBook);
                m69579Z9(listM67228v, newNoteBook);
                noteBook.setCanSync(1);
                noteBook.setEditStatus(2);
                this.f63984l.m67208i0(noteBook);
                C6335d.m22919d().mo22909i("NoteSyncLoader1", "---moveNoteBookToNoteBook222----noteBookcid=" + noteBook.getCid());
            } else {
                noteBook.setPcid(newNoteBook.getCid());
                if (!C26117w.m106867s(newNoteBook.getCid())) {
                    noteBook.setOpenedState(newNoteBook.getOpenedState());
                    noteBook.setFriendsGroupIds(newNoteBook.getFriendsGroupIds());
                    noteBook.setCircleGroupIds(newNoteBook.getCircleGroupIds());
                    noteBook.setDeptIds(newNoteBook.getDeptIds());
                    noteBook.setUsersGroupId(newNoteBook.getUsersGroupId());
                    noteBook.setIntroduce(newNoteBook.getIntroduce());
                    noteBook.setTag(newNoteBook.getTag());
                    noteBook.setOperable(newNoteBook.getOperable());
                    noteBook.setDisplayable(newNoteBook.getDisplayable());
                }
                if (noteBook.getCategory() != 5) {
                    if (newNoteBook.getCategory() == 5) {
                        noteBook.setCategory(6);
                        noteBook.setSort(i11 + dM67232z + 1.0d);
                    } else {
                        noteBook.setCategory(newNoteBook.getCategory());
                    }
                }
                this.f63984l.m67210j0(noteBook);
            }
        }
    }

    /* renamed from: aa */
    public final ArrayList<NoteInfo> m69580aa(List<Note> notes, NoteBook noteBook) throws SQLiteException, InterruptedException {
        NoteBook noteBookM67176C;
        ArrayList<NoteInfo> arrayList = new ArrayList<>();
        if (notes != null && !notes.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Note note : notes) {
                if (note != null) {
                    String notebookCid = note.getNotebookCid();
                    if (!C26117w.m106867s(notebookCid) && !arrayList2.contains(notebookCid)) {
                        arrayList2.add(notebookCid);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!C26117w.m106867s(str) && (noteBookM67176C = C17334f.m67173u(getContext()).m67176C(str)) != null) {
                        noteBookM67176C.setCanSync(1);
                        C17334f.m67173u(getContext()).m67208i0(noteBookM67176C);
                    }
                }
            }
            if (noteBook == null || noteBook.getCategory() != 5) {
                for (Note note2 : notes) {
                    note2.setNotebookCid(noteBook.getCid());
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(note2);
                    noteInfoConvertFromNote.setNotebookCid(noteBook.getCid());
                    noteInfoConvertFromNote.setNotebookName(noteBook.getName());
                    noteInfoConvertFromNote.setOpenedState(noteBook.getOpenedState());
                    arrayList.add(noteInfoConvertFromNote);
                }
                this.f63985m.m67303N(notes, noteBook.getCid());
            } else {
                NoteBook noteBookM67174A = this.f63984l.m67174A(noteBook.getCid());
                if (noteBookM67174A != null) {
                    for (Note note3 : notes) {
                        note3.setNotebookCid(noteBookM67174A.getCid());
                        NoteInfo noteInfoConvertFromNote2 = NoteInfo.convertFromNote(note3);
                        noteInfoConvertFromNote2.setParent(noteBook);
                        noteInfoConvertFromNote2.setNotebookCid(noteBookM67174A.getCid());
                        noteInfoConvertFromNote2.setNotebookName(noteBookM67174A.getName());
                        noteInfoConvertFromNote2.setOpenedState(noteBookM67174A.getOpenedState());
                        arrayList.add(noteInfoConvertFromNote2);
                    }
                    this.f63985m.m67303N(notes, noteBookM67174A.getCid());
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: ca */
    public void m69581ca(NoteBook noteBook) {
        Intent intent = new Intent(this.f63993u, (Class<?>) MoveFolderActivity.class);
        Bundle bundle = new Bundle(this.f63994v);
        bundle.putParcelable("pNoteBook", noteBook);
        bundle.putBoolean("isMy", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 259);
    }

    /* renamed from: da */
    public final void m69583da(List<NoteBook> noteBookList) {
        this.f63983k.m72546h(m69575S9());
        this.f63991s.m67738z(noteBookList);
        this.f63991s.m67726B();
        this.f63983k.notifyDataSetChanged();
    }

    /* renamed from: ea */
    public final void m69584ea(NoteBook mNoteBook) {
        if (mNoteBook == null) {
            return;
        }
        if (mNoteBook.getCategory() == 5) {
            if (mo69586i5()) {
                m69574R9(mNoteBook);
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(getContext());
            customerDialog.m24858C("确定转发至专题？");
            customerDialog.m24869N(getString(C8207R.string.f26861ok), new DialogInterfaceOnClickListenerC17806g(mNoteBook));
            customerDialog.m24864I(getString(C8207R.string.validate_listview_Cancel), new DialogInterfaceOnClickListenerC17807h());
            customerDialog.setCancelable(false);
            customerDialog.show();
            return;
        }
        ArrayList<NoteBook> arrayList = this.f63987o;
        if (arrayList == null || arrayList.isEmpty()) {
            m69578Y9(mNoteBook);
            return;
        }
        CustomerDialog customerDialog2 = new CustomerDialog(getContext());
        customerDialog2.m24858C("确认移动文件夹？");
        customerDialog2.m24869N(getString(C8207R.string.f26861ok), new DialogInterfaceOnClickListenerC17808i(mNoteBook));
        customerDialog2.m24864I(getString(C8207R.string.validate_listview_Cancel), new DialogInterfaceOnClickListenerC17809j());
        customerDialog2.setCancelable(false);
        customerDialog2.show();
    }

    /* renamed from: fa */
    public final void m69585fa() {
        try {
            this.f63979I.m73909m(AccountManager.m97946E().m97969F().getPuid()).observe(getViewLifecycleOwner(), new C17800a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18497c0.b
    /* renamed from: i5 */
    public boolean mo69586i5() {
        ArrayList<NoteBook> arrayList = this.f63987o;
        return arrayList == null || arrayList.isEmpty();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 101) {
            m69577X9();
        } else if (requestCode == 259 && resultCode == -1) {
            this.f63993u.setResult(-1, data);
            this.f63993u.finish();
        }
        if (requestCode == 65304 && resultCode == -1) {
            this.f63993u.setResult(-1, data);
            this.f63993u.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m69547P9() {
        C32825f.m133578j().m133591i(getContext().getApplicationContext(), NoteBook.SHARE_TO_PERSONAL).observe(this, new C17817r());
    }

    /* renamed from: d */
    public void m69582d(String keyword) {
        this.f63979I.m73897N(keyword.trim());
        m69577X9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f63984l = C17334f.m67173u(this.f63993u);
        this.f63985m = C17337i.m67293t(this.f63993u);
        this.f63991s = new C17386t(this.f63993u, this.f63979I.m73918v());
        Bundle arguments = getArguments();
        this.f63994v = arguments;
        if (arguments == null) {
            this.f63994v = new Bundle();
        }
        boolean z11 = true;
        boolean z12 = this.f63994v.getBoolean("canSelectHeji", true);
        this.f63986n = this.f63994v.getParcelableArrayList("selNoteList");
        int i11 = this.f63994v.getInt(C10883e.f36843a);
        this.f63974D = i11;
        if (i11 == C10883e.f36861j) {
            this.f63971A.setText(getString(C8207R.string.forward_forward));
        } else {
            this.f63971A.setText(getString(C8207R.string.sub_moveToFolder));
        }
        if (this.f63986n == null) {
            this.f63986n = new ArrayList<>();
        }
        if (this.f63986n.isEmpty()) {
            Note note = (Note) this.f63994v.getParcelable("selNote");
            this.f63992t = note;
            if (note != null) {
                this.f63986n.add(note);
            }
        }
        this.f63989q = (NoteBook) this.f63994v.getParcelable("pNoteBook");
        this.f63979I.m73901R(this.f63994v.getBoolean("isMy", true));
        this.f63979I.m73904U(this.f63989q);
        this.f63979I.m73895L(z12);
        NoteMoveViewModel noteMoveViewModel = this.f63979I;
        if (this.f63996x == null) {
            z11 = false;
        }
        noteMoveViewModel.m73903T(z11);
        this.f63983k = new C18497c0(this.f63993u, this.f63979I.m73918v());
        if (m69576W9(this.f63989q) && this.f63996x == null) {
            if (this.f63979I.m73885B()) {
                this.f63980h.addHeaderView(this.f63972B);
                this.f63980h.addHeaderView(this.f63976F);
            }
            this.f63973C.setVisibility(8);
        }
        this.f63980h.setAdapter((BaseAdapter) this.f63983k);
        this.f63983k.m72545g(this);
        ArrayList<NoteBook> parcelableArrayList = this.f63994v.getParcelableArrayList("selNoteBookList");
        this.f63987o = parcelableArrayList;
        if (parcelableArrayList == null) {
            this.f63987o = new ArrayList<>();
        }
        NoteBook noteBook = (NoteBook) this.f63994v.getParcelable("selNoteBook");
        this.f63988p = noteBook;
        if (noteBook != null) {
            this.f63987o.add(noteBook);
        }
        if (this.f63986n.isEmpty() && this.f63987o.isEmpty()) {
            this.f63993u.finish();
            return;
        }
        NoteBook noteBook2 = this.f63989q;
        if (noteBook2 != null) {
            this.f63990r = noteBook2.getCid();
        }
        if (this.f63996x != null) {
            this.f63980h.setOnTouchListener(new ViewOnTouchListenerC17810k());
        } else {
            m69577X9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f63993u = (Activity) context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            this.f63993u.finish();
        } else if (v11.getId() == C8207R.id.ivCreateFolder) {
            if (m69576W9(this.f63989q)) {
                m69547P9();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NoteBookEditActivity.m69960T4(this, null, this.f63989q, 101);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f63979I = (NoteMoveViewModel) new ViewModelProvider(this).get(NoteMoveViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.move_note_folder_layout, (ViewGroup) null);
        this.f63972B = inflater.inflate(C8207R.layout.fragment_note_heji_list_header, (ViewGroup) null);
        this.f63976F = inflater.inflate(C8207R.layout.header_cooperate_subject, (ViewGroup) null);
        m69550V9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        ArrayList<NoteBook> arrayList;
        NoteBook noteBook;
        NBSActionInstrumentation.onItemClickEnter(view, position);
        NoteBook noteBook2 = (NoteBook) parent.getItemAtPosition(position);
        if (C26117w.m106867s(noteBook2.getCid()) && (noteBook = this.f63989q) != null) {
            noteBook2 = noteBook;
        }
        if (m69576W9(noteBook2)) {
            mo69570M1(noteBook2);
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        if (!this.f63983k.m72541b(noteBook2)) {
            C6518a.m23605j(this.f63993u, C8207R.string.can_not_move_to_dir).m23623s();
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        InterfaceC0162b interfaceC0162b = this.f63996x;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo914w8();
        }
        if (noteBook2 != null && noteBook2.getCategory() == 5 && !C26117w.m106852d(noteBook2.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) && (arrayList = this.f63987o) != null && !arrayList.isEmpty()) {
            C6518a.m23606k(getContext(), "暂不支持").m23623s();
            NBSActionInstrumentation.onItemClickExit();
        } else {
            try {
                m69569L9(noteBook2).observe(getViewLifecycleOwner(), new C17803d(noteBook2));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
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

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
