package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.SelectPersonFragment;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.p230ui.C15936v;
import com.chaoxing.mobile.note.C17350e;
import com.chaoxing.mobile.note.C17385s;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.C18537m0;
import com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel;
import com.chaoxing.mobile.note.viewmodel.NoteListViewModel;
import com.chaoxing.mobile.note.widget.C18983g0;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.mobile.util.C22765e0;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import p548ek.C32825f;
import p571fa.HandlerC33023b;
import p678j9.C35109t;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBookSelectorFragment extends BaseFragment implements C18537m0.b, InterfaceC0165e {

    /* renamed from: L */
    public static final int f64332L = 65304;

    /* renamed from: M */
    public static final int f64333M = 65312;

    /* renamed from: N */
    public static final int f64334N = 65314;

    /* renamed from: O */
    public static final int f64335O = 65315;

    /* renamed from: P */
    public static final int f64336P = 259;

    /* renamed from: A */
    public TextView f64337A;

    /* renamed from: B */
    public Attachment f64338B;

    /* renamed from: C */
    public NoteInfo f64339C;

    /* renamed from: D */
    public Topic f64340D;

    /* renamed from: E */
    public View f64341E;

    /* renamed from: F */
    public View f64342F;

    /* renamed from: G */
    public View f64343G;

    /* renamed from: H */
    public View f64344H;

    /* renamed from: J */
    public TextView f64346J;

    /* renamed from: K */
    public NoteBookSelectViewModel f64347K;

    /* renamed from: e */
    public FragmentActivity f64348e;

    /* renamed from: f */
    public Bundle f64349f;

    /* renamed from: g */
    public int f64350g;

    /* renamed from: h */
    public Button f64351h;

    /* renamed from: i */
    public TextView f64352i;

    /* renamed from: j */
    public Button f64353j;

    /* renamed from: k */
    public SwipeListView f64354k;

    /* renamed from: l */
    public View f64355l;

    /* renamed from: m */
    public View f64356m;

    /* renamed from: n */
    public View f64357n;

    /* renamed from: o */
    public View f64358o;

    /* renamed from: p */
    public C18537m0 f64359p;

    /* renamed from: q */
    public C17334f f64360q;

    /* renamed from: r */
    public NoteBook f64361r;

    /* renamed from: t */
    public C17350e f64363t;

    /* renamed from: u */
    public C17385s f64364u;

    /* renamed from: v */
    public String f64365v;

    /* renamed from: w */
    public String f64366w;

    /* renamed from: x */
    public int f64367x;

    /* renamed from: y */
    public InterfaceC0162b f64368y;

    /* renamed from: z */
    public boolean f64369z;

    /* renamed from: s */
    public Handler f64362s = new HandlerC33023b(this);

    /* renamed from: I */
    public boolean f64345I = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$a */
    public class C17893a implements C18983g0.l {
        public C17893a() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: f */
        public void mo70062f() {
            NoteBookSelectorFragment.this.m70045H9();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: m */
        public void mo70069m() {
            NoteBookSelectorFragment.this.m70021I9();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: a */
        public void mo70057a() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: b */
        public void mo70058b() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: c */
        public void mo70059c() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: d */
        public void mo70060d() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: e */
        public void mo70061e() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: g */
        public void mo70063g() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: h */
        public void mo70064h() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: i */
        public void mo70065i() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: j */
        public void mo70066j() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: k */
        public void mo70067k() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: l */
        public void mo70068l() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$b */
    public class C17894b implements Observer<NoteBook> {
        public C17894b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(NoteBookSelectorFragment.this.getContext(), (Class<?>) CreateNoteHeJiActivity.class);
            if (noteBook != null && (noteBook.getCategory() == 5 || noteBook.getCategory() == 6)) {
                noteBook = NoteBookSelectorFragment.this.f64361r;
            }
            intent.putExtra("pNoteBook", noteBook);
            NoteBookSelectorFragment.this.startActivityForResult(intent, 65315);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$c */
    public class C17895c implements Observer<List<NoteBook>> {
        public C17895c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            NoteBookSelectorFragment.this.f64357n.setVisibility(8);
            NoteBookSelectorFragment.this.f64354k.setHasMoreData(false);
            NoteBookSelectorFragment.this.m70027X9();
            NoteBookSelectorFragment.this.f64359p.notifyDataSetChanged();
            NoteBookSelectorFragment.this.m70026W9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$d */
    public class C17896d implements Observer<TListNewData<NoteBook>> {
        public C17896d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TListNewData<NoteBook> noteBookTDataList) {
            NoteBookSelectorFragment.this.f64357n.setVisibility(8);
            NoteBookSelectorFragment.this.f64354k.setHasMoreData(NoteBookSelectorFragment.this.f64347K.m73515q() != 1);
            if (noteBookTDataList == null || noteBookTDataList.getResult() != 1) {
                NoteBookSelectorFragment.this.f64354k.setHasMoreData(false);
                if (NoteBookSelectorFragment.this.f64347K.m73485C()) {
                    NoteBookSelectorFragment.this.f64358o.setVisibility(0);
                } else {
                    NoteBookSelectorFragment.this.f64358o.setVisibility(8);
                }
                C6518a.m23606k(NoteBookSelectorFragment.this.getContext(), (noteBookTDataList == null || TextUtils.isEmpty(noteBookTDataList.getErrorMsg())) ? "加载失败" : noteBookTDataList.getErrorMsg()).m23623s();
            } else {
                NoteBookSelectorFragment.this.m70027X9();
                NoteBookSelectorFragment.this.f64359p.notifyDataSetChanged();
            }
            NoteBookSelectorFragment.this.m70026W9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$e */
    public class C17897e implements Observer<List<NoteBook>> {
        public C17897e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            NoteBookSelectorFragment.this.f64357n.setVisibility(8);
            NoteBookSelectorFragment.this.f64359p.notifyDataSetChanged();
            if (NoteBookSelectorFragment.this.f64347K.m73489G()) {
                NoteBookSelectorFragment.this.m70027X9();
            } else {
                NoteBookSelectorFragment.this.f64346J.setVisibility(8);
            }
            NoteBookSelectorFragment.this.m70026W9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$f */
    public class C17898f implements Observer<C35109t<TData<String>>> {
        public C17898f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<TData<String>> tDataResponse) {
            if (tDataResponse.isSuccessful()) {
                TData<String> tDataM139286g = tDataResponse.m139286g();
                if (tDataM139286g != null && tDataM139286g.getResult() == 1) {
                    NoteBookSelectorFragment.this.f64343G.setVisibility(0);
                } else {
                    NoteBookSelectorFragment.this.f64343G.setVisibility(8);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$g */
    public class RunnableC17899g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17899g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBookSelectorFragment.this.f64354k.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$h */
    public class RunnableC17900h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17900h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBookSelectorFragment.this.f64354k.m107074y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$i */
    public class C17901i implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64376a;

        public C17901i(final NoteBook val$noteBook) {
            this.f64376a = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook book) {
            if (book == null) {
                Intent intent = new Intent(NoteBookSelectorFragment.this.f64348e, (Class<?>) MoveNoteToHeJiActivity.class);
                Bundle bundle = new Bundle(NoteBookSelectorFragment.this.f64349f);
                if (NoteBookSelectorFragment.this.f64339C != null) {
                    bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(NoteBookSelectorFragment.this.f64348e, NoteInfo.class).m31239k((NoteInfo) C22765e0.m91329a(NoteBookSelectorFragment.this.f64339C)).m31238j(true).m31237g());
                } else if (NoteBookSelectorFragment.this.f64340D != null) {
                    bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(NoteBookSelectorFragment.this.f64348e, Topic.class).m31239k((Topic) C22765e0.m91329a(NoteBookSelectorFragment.this.f64340D)).m31238j(true).m31237g());
                }
                bundle.putParcelable("noteBook", this.f64376a);
                bundle.putBoolean("isNoteBookSelect", true);
                intent.putExtras(bundle);
                NoteBookSelectorFragment.this.startActivityForResult(intent, 259);
                return;
            }
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            book.setParent(this.f64376a);
            book.setChildList(null);
            arrayList.add(book);
            Bundle bundle2 = new Bundle();
            bundle2.putParcelableArrayList("selectedNotebooks", arrayList);
            Intent intent2 = new Intent();
            intent2.putExtras(bundle2);
            NoteBookSelectorFragment.this.getActivity().setResult(-1, intent2);
            NoteBookSelectorFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$j */
    public class C17902j implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64378a;

        public C17902j(final NoteBook val$mNoteBook) {
            this.f64378a = val$mNoteBook;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            NoteBookSelectorFragment.this.m70051Q9(noteBook, this.f64378a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$k */
    public class ViewOnTouchListenerC17903k implements View.OnTouchListener {
        public ViewOnTouchListenerC17903k() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            NoteBookSelectorFragment.this.m70023K9();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$l */
    public class C17904l implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64381a;

        public C17904l(final NoteBook val$mNoteBook) {
            this.f64381a = val$mNoteBook;
        }

        /* renamed from: a */
        public NoteBook m70077a() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67174A = NoteBookSelectorFragment.this.f64360q.m67174A(this.f64381a.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67174A;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM70077a = m70077a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM70077a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$m */
    public class C17905m implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64383a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f64384b;

        public C17905m(final NoteBook val$hejiNoteBook, final NoteBook val$noteBook) {
            this.f64383a = val$hejiNoteBook;
            this.f64384b = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note != null) {
                C17373o.m67576n(NoteBookSelectorFragment.this.f64348e).m67579j(note.getCid(), null);
            }
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            NoteBook noteBook = this.f64383a;
            if (noteBook != null) {
                arrayList.add(noteBook);
            } else {
                arrayList.add(this.f64384b);
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("selectedNotebooks", arrayList);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            NoteBookSelectorFragment.this.f64348e.setResult(-1, intent);
            NoteBookSelectorFragment.this.f64348e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$n */
    public class C17906n implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64386a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f64387b;

        public C17906n(final NoteBook val$hejiNoteBook, final NoteBook val$noteBook) {
            this.f64386a = val$hejiNoteBook;
            this.f64387b = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note != null) {
                C17373o.m67576n(NoteBookSelectorFragment.this.f64348e).m67579j(note.getCid(), null);
            }
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            NoteBook noteBook = this.f64386a;
            if (noteBook != null) {
                arrayList.add(noteBook);
            } else {
                arrayList.add(this.f64387b);
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("selectedNotebooks", arrayList);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            NoteBookSelectorFragment.this.f64348e.setResult(-1, intent);
            NoteBookSelectorFragment.this.f64348e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$o */
    public class ViewOnClickListenerC17907o implements View.OnClickListener {
        public ViewOnClickListenerC17907o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteBookSelectorFragment.this.f64348e.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$p */
    public class ViewOnClickListenerC17908p implements View.OnClickListener {
        public ViewOnClickListenerC17908p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteBookSelectorFragment.this.m70045H9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$q */
    public class ViewOnClickListenerC17909q implements View.OnClickListener {
        public ViewOnClickListenerC17909q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteBookSelectorFragment noteBookSelectorFragment = NoteBookSelectorFragment.this;
            noteBookSelectorFragment.m70055U9(noteBookSelectorFragment.f64353j);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$r */
    public class ViewOnClickListenerC17910r implements View.OnClickListener {
        public ViewOnClickListenerC17910r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(NoteBookSelectorFragment.this.f64348e, (Class<?>) NoteBookSelectorSearchActivity.class);
            Bundle bundle = (Bundle) NoteBookSelectorFragment.this.f64349f.clone();
            if (NoteBookSelectorFragment.this.f64339C != null) {
                bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(NoteBookSelectorFragment.this.f64348e, NoteInfo.class).m31239k((NoteInfo) C22765e0.m91329a(NoteBookSelectorFragment.this.f64339C)).m31238j(true).m31237g());
            } else if (NoteBookSelectorFragment.this.f64340D != null) {
                bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(NoteBookSelectorFragment.this.f64348e, Topic.class).m31239k((Topic) C22765e0.m91329a(NoteBookSelectorFragment.this.f64340D)).m31238j(true).m31237g());
            }
            intent.putExtras(bundle);
            NoteBookSelectorFragment.this.startActivityForResult(intent, 65304);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$s */
    public class C17911s implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C17911s() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(NoteBookSelectorFragment.this.getActivity())) {
                return;
            }
            NoteBookSelectorFragment.this.m70049N9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$t */
    public class ViewOnClickListenerC17912t implements View.OnClickListener {
        public ViewOnClickListenerC17912t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteBookSelectorFragment.this.m70021I9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$u */
    public class ViewOnClickListenerC17913u implements View.OnClickListener {
        public ViewOnClickListenerC17913u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteBookSelectorFragment noteBookSelectorFragment = NoteBookSelectorFragment.this;
            noteBookSelectorFragment.m70050P9(noteBookSelectorFragment.f64361r);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$v */
    public class ViewOnClickListenerC17914v implements View.OnClickListener {
        public ViewOnClickListenerC17914v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteBookSelectorFragment.this.m70049N9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$w */
    public final class C17915w implements C15936v.b {
        public C17915w() {
        }

        public /* synthetic */ C17915w(NoteBookSelectorFragment noteBookSelectorFragment, ViewOnTouchListenerC17903k viewOnTouchListenerC17903k) {
            this();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15936v.b
        public void onComplete() {
            NoteBookSelectorFragment.this.f64353j.setEnabled(true);
            NoteBookSelectorFragment.this.f64357n.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15936v.b
        public void onStart() {
            NoteBookSelectorFragment.this.f64353j.setEnabled(false);
            NoteBookSelectorFragment.this.f64357n.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15936v.b
        public void onSuccess() {
            NoteBookSelectorFragment.this.f64348e.setResult(-1);
            NoteBookSelectorFragment.this.f64348e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookSelectorFragment$x */
    public final class C17916x implements AdapterView.OnItemClickListener {
        public C17916x() {
        }

        public /* synthetic */ C17916x(NoteBookSelectorFragment noteBookSelectorFragment, ViewOnTouchListenerC17903k viewOnTouchListenerC17903k) {
            this();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            NoteBook noteBook = (NoteBook) parent.getItemAtPosition(position);
            if (noteBook == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (noteBook.getCid().equals(NoteBookSelectorFragment.this.f64365v)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (C26117w.m106852d(noteBook.getCid(), NoteListViewModel.f67886y)) {
                NoteBookSelectorFragment.this.mo70047M1(noteBook);
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (NoteBookSelectorFragment.this.f64368y != null) {
                NoteBookSelectorFragment.this.f64368y.mo914w8();
            }
            if (noteBook.getCategory() == 5) {
                NoteBookSelectorFragment.this.m70022J9(noteBook);
            } else {
                NoteBookSelectorFragment.this.m70051Q9(noteBook, null);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m70022J9(NoteBook noteBook) {
        if (noteBook != null && C26117w.m106852d(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            try {
                this.f64347K.m73522x(noteBook.getCid()).observe(getViewLifecycleOwner(), new C17901i(noteBook));
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        Intent intent = new Intent(this.f64348e, (Class<?>) MoveNoteToHeJiActivity.class);
        Bundle bundle = new Bundle(this.f64349f);
        if (this.f64339C != null) {
            bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(this.f64348e, NoteInfo.class).m31239k((NoteInfo) C22765e0.m91329a(this.f64339C)).m31238j(true).m31237g());
        } else if (this.f64340D != null) {
            bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(this.f64348e, Topic.class).m31239k((Topic) C22765e0.m91329a(this.f64340D)).m31238j(true).m31237g());
        }
        bundle.putParcelable("noteBook", noteBook);
        bundle.putBoolean("isNoteBookSelect", true);
        intent.putExtras(bundle);
        startActivityForResult(intent, 259);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m70023K9() {
        C8162a.m31301a(this.f64348e.getCurrentFocus());
    }

    /* renamed from: O9 */
    public static NoteBookSelectorFragment m70024O9(Bundle args) {
        NoteBookSelectorFragment noteBookSelectorFragment = new NoteBookSelectorFragment();
        noteBookSelectorFragment.setArguments(args);
        return noteBookSelectorFragment;
    }

    /* renamed from: V9 */
    private void m70025V9() {
        try {
            this.f64347K.m73512n(AccountManager.m97946E().m97969F().getPuid()).observe(getViewLifecycleOwner(), new C17898f());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m70026W9() {
        if (this.f64347K.m73485C()) {
            this.f64362s.postDelayed(new RunnableC17900h(), 500L);
        } else {
            this.f64362s.postDelayed(new RunnableC17899g(), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m70027X9() {
        if (!this.f64347K.m73485C()) {
            this.f64346J.setVisibility(8);
        } else if (this.f64347K.m73489G()) {
            this.f64346J.setText("暂无搜索结果");
            this.f64346J.setVisibility(0);
        } else {
            this.f64346J.setText("暂无数据");
            this.f64346J.setVisibility(0);
        }
    }

    private void initView(View view) {
        if (this.f64368y != null) {
            view.findViewById(C8207R.id.viewToolbar).setVisibility(8);
        }
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f64351h = button;
        button.setVisibility(0);
        this.f64351h.setOnClickListener(new ViewOnClickListenerC17907o());
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f64352i = textView;
        textView.setText(C8207R.string.note_foward_to);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f64353j = button2;
        if (this.f64345I) {
            button2.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
            this.f64353j.setOnClickListener(new ViewOnClickListenerC17909q());
        } else {
            button2.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.create_folder, 0, 0, 0);
            this.f64353j.setOnClickListener(new ViewOnClickListenerC17908p());
        }
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvTip);
        this.f64337A = textView2;
        if (this.f64369z) {
            textView2.setVisibility(0);
            this.f64352i.setText(C8207R.string.dynamic_my_note);
        } else {
            textView2.setVisibility(8);
        }
        this.f64346J = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f64354k = (SwipeListView) view.findViewById(C8207R.id.lvNoteBook);
        ViewOnTouchListenerC17903k viewOnTouchListenerC17903k = null;
        if (this.f64368y == null) {
            View viewInflate = LayoutInflater.from(this.f64348e).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            this.f64355l = viewInflate;
            viewInflate.setOnClickListener(new ViewOnClickListenerC17910r());
            if (!this.f64369z) {
                this.f64354k.addHeaderView(this.f64355l);
            }
            if (m70046L9(this.f64361r)) {
                this.f64353j.setVisibility(8);
                if (this.f64347K.m73487E() && !this.f64369z) {
                    this.f64354k.addHeaderView(this.f64341E);
                    this.f64354k.addHeaderView(this.f64342F);
                }
            } else {
                this.f64353j.setVisibility(0);
            }
        }
        this.f64354k.setHasMoreData(false);
        this.f64354k.setLoadNextPageListener(new C17911s());
        this.f64354k.setOnItemClickListener(new C17916x(this, viewOnTouchListenerC17903k));
        this.f64344H = this.f64341E.findViewById(C8207R.id.rl_new_heji);
        this.f64356m = view.findViewById(C8207R.id.viewLoading);
        this.f64357n = view.findViewById(C8207R.id.viewLoading2);
        this.f64358o = view.findViewById(C8207R.id.viewReload);
        this.f64341E.setOnClickListener(new ViewOnClickListenerC17912t());
        View viewFindViewById = this.f64342F.findViewById(C8207R.id.cooperateContainer);
        this.f64343G = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f64342F.setOnClickListener(new ViewOnClickListenerC17913u());
        this.f64358o.setOnClickListener(new ViewOnClickListenerC17914v());
    }

    /* renamed from: H9 */
    public final void m70045H9() {
        NoteBookEditActivity.m69961U4(this, null, this.f64361r, this.f64347K.m73523y(), C10883e.f36861j, 65314);
    }

    /* renamed from: L9 */
    public boolean m70046L9(NoteBook mNoteBook) {
        return mNoteBook != null && TextUtils.equals(mNoteBook.getCid(), NoteListViewModel.f67886y);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18537m0.b
    /* renamed from: M1 */
    public void mo70047M1(NoteBook noteBook) {
        if (noteBook != null && noteBook.getCategory() == 5) {
            m70022J9(noteBook);
            return;
        }
        Bundle bundle = new Bundle();
        Bundle arguments = getArguments();
        if (arguments != null) {
            bundle.putAll(arguments);
        }
        if (bundle.containsKey(SelectPersonFragment.f36769E)) {
            bundle.remove(SelectPersonFragment.f36769E);
        }
        if (this.f64339C != null) {
            bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(this.f64348e, NoteInfo.class).m31239k((NoteInfo) C22765e0.m91329a(this.f64339C)).m31238j(true).m31237g());
        } else if (this.f64340D != null) {
            bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(this.f64348e, Topic.class).m31239k((Topic) C22765e0.m91329a(this.f64340D)).m31238j(true).m31237g());
        }
        bundle.putParcelable("pNoteBook", noteBook);
        C8107h.m31050e(this, NoteBookSelectorFragment.class, bundle, 65312);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f64347K.clear();
        this.f64347K.m73501S("");
        this.f64359p.notifyDataSetChanged();
        m70056d(keyword);
    }

    /* renamed from: N9 */
    public final void m70049N9() {
        if (this.f64347K.m73489G() && TextUtils.isEmpty(this.f64347K.m73514p())) {
            return;
        }
        this.f64346J.setVisibility(8);
        this.f64358o.setVisibility(8);
        if (this.f64347K.m73485C()) {
            this.f64357n.setVisibility(0);
        }
        if (!m70046L9(this.f64361r)) {
            try {
                this.f64347K.m73492J().observe(getViewLifecycleOwner(), new C17897e());
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (!this.f64347K.m73487E()) {
            try {
                this.f64347K.m73491I().observe(getViewLifecycleOwner(), new C17896d());
                return;
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        try {
            if (!this.f64347K.m73489G()) {
                m70025V9();
            }
            this.f64347K.m73494L().observe(getViewLifecycleOwner(), new C17895c());
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: P9 */
    public void m70050P9(NoteBook noteBook) {
        Bundle bundle = new Bundle();
        Bundle arguments = getArguments();
        if (arguments != null) {
            bundle.putAll(arguments);
        }
        if (bundle.containsKey(SelectPersonFragment.f36769E)) {
            bundle.remove(SelectPersonFragment.f36769E);
        }
        if (this.f64339C != null) {
            bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(this.f64348e, NoteInfo.class).m31239k((NoteInfo) C22765e0.m91329a(this.f64339C)).m31238j(true).m31237g());
        } else if (this.f64340D != null) {
            bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r(this.f64348e, Topic.class).m31239k((Topic) C22765e0.m91329a(this.f64340D)).m31238j(true).m31237g());
        }
        bundle.putParcelable("pNoteBook", noteBook);
        bundle.putBoolean("isMy", false);
        C8107h.m31050e(this, NoteBookSelectorFragment.class, bundle, 65312);
    }

    /* renamed from: Q9 */
    public final void m70051Q9(final NoteBook noteBook, NoteBook hejiNoteBook) {
        if (this.f64369z) {
            m70052R9(noteBook, hejiNoteBook);
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (hejiNoteBook != null) {
            arrayList.add(hejiNoteBook);
        } else {
            arrayList.add(noteBook);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectedNotebooks", arrayList);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        this.f64348e.setResult(-1, intent);
        this.f64348e.finish();
    }

    /* renamed from: R9 */
    public void m70052R9(NoteBook noteBook, NoteBook hejiNoteBook) {
        NoteInfo noteInfo = this.f64339C;
        if (noteInfo != null) {
            m70054T9(noteInfo, noteBook).observe(this, new C17905m(hejiNoteBook, noteBook));
            return;
        }
        Topic topic = this.f64340D;
        if (topic != null) {
            m70053S9(topic, noteBook).observe(this, new C17906n(hejiNoteBook, noteBook));
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (hejiNoteBook != null) {
            arrayList.add(hejiNoteBook);
        } else {
            arrayList.add(noteBook);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectedNotebooks", arrayList);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        this.f64348e.setResult(-1, intent);
        this.f64348e.finish();
    }

    /* renamed from: S9 */
    public final MediatorLiveData<Note> m70053S9(Topic topic, NoteBook noteBook) {
        Note note = new Note();
        String string = UUID.randomUUID().toString();
        if (C26117w.m106867s(noteBook.getCid()) || C26117w.m106852d(noteBook.getCid(), "-1")) {
            note.setNotebookCid("");
        } else {
            note.setNotebookCid(noteBook.getCid());
        }
        note.setCid(string);
        note.setTitle(topic.getTitle());
        note.setContent(topic.getContent());
        if (topic.getAttachment() != null) {
            ArrayList<Attachment> arrayList = new ArrayList<>(topic.getAttachment());
            note.setAttachment(arrayList);
            if (!arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Attachment> it = arrayList.iterator();
                while (it.hasNext()) {
                    String strM31747b = C8280a.m31747b(it.next());
                    if (!C26117w.m106867s(strM31747b)) {
                        jSONArray.put(strM31747b);
                    }
                }
                if (jSONArray.length() > 0) {
                    note.setAttachTitles(jSONArray.toString());
                }
            }
        }
        note.setEditStatus(3);
        note.setCreateTime(System.currentTimeMillis());
        note.setUserId(AccountManager.m97946E().m97969F().getUid());
        Attachment attachment = this.f64338B;
        if (attachment != null) {
            note.setTransInfo(C40262a.m163454g(attachment));
        }
        if (topic.getEditorData() != null) {
            topic.getEditorData().setId(string);
            note.setEditorId(string);
            note.setEditorData(topic.getEditorData());
            note.setIsRtf(1);
        }
        return C32825f.m133578j().m133600s(note, this.f64348e.getApplicationContext());
    }

    /* renamed from: T9 */
    public final MediatorLiveData<Note> m70054T9(NoteInfo noteInfo, NoteBook noteBook) {
        Note note = new Note();
        String string = UUID.randomUUID().toString();
        if (C26117w.m106867s(noteBook.getCid()) || C26117w.m106852d(noteBook.getCid(), "-1")) {
            note.setNotebookCid("");
        } else {
            note.setNotebookCid(noteBook.getCid());
        }
        note.setCid(string);
        note.setTitle(noteInfo.getTitle());
        note.setContent(noteInfo.getContent());
        note.setCoopResource(noteInfo.getCoopResource());
        ArrayList<Attachment> attachment = noteInfo.getAttachment();
        note.setAttachment(noteInfo.getAttachment());
        if (attachment != null && !attachment.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Attachment> it = attachment.iterator();
            while (it.hasNext()) {
                String strM31747b = C8280a.m31747b(it.next());
                if (!C26117w.m106867s(strM31747b)) {
                    jSONArray.put(strM31747b);
                }
            }
            if (jSONArray.length() > 0) {
                note.setAttachTitles(jSONArray.toString());
            }
        }
        note.setEditStatus(3);
        ArrayList<NoteImage> imgs = noteInfo.getImgs();
        note.setImgs(imgs);
        if (imgs != null && !imgs.isEmpty()) {
            Iterator<NoteImage> it2 = imgs.iterator();
            while (it2.hasNext()) {
                NoteImage next = it2.next();
                if (!C26117w.m106867s(next.getImgUrl())) {
                    C40302u.m163653k(this.f64348e).m163676y(next);
                }
            }
        }
        note.setIsNewNote(noteInfo.isCooperateNote() ? 1 : 0);
        note.setCreateTime(System.currentTimeMillis());
        note.setUserId(AccountManager.m97946E().m97969F().getUid());
        note.setExtension(noteInfo.getExtension());
        Attachment attachment2 = this.f64338B;
        if (attachment2 != null) {
            note.setTransInfo(C40262a.m163454g(attachment2));
        }
        if (noteInfo.getEditorData() != null) {
            noteInfo.getEditorData().setId(string);
            note.setEditorId(string);
            note.setEditorData(noteInfo.getEditorData());
            note.setIsRtf(1);
        }
        return C32825f.m133578j().m133600s(note, this.f64348e.getApplicationContext());
    }

    /* renamed from: U9 */
    public void m70055U9(View v11) {
        C18983g0 c18983g0 = new C18983g0();
        c18983g0.m74736n(new C17893a());
        PopupWindow popupWindowM74727e = c18983g0.m74727e(getContext());
        popupWindowM74727e.showAsDropDown(v11, (int) C6514d.m23592a(getContext(), 7.0f), (int) C6514d.m23592a(getContext(), 1.0f), 8388693);
        C6778g.m24682d().m24684b(popupWindowM74727e);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f64368y = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m70021I9() {
        C32825f.m133578j().m133591i(getContext().getApplicationContext(), "").observe(this, new C17894b());
    }

    /* renamed from: M9 */
    public final void m70048M9(NoteBook mNoteBook) {
        try {
            C40496a.m164886b().mo31222a(new C17904l(mNoteBook)).mo31204a(getViewLifecycleOwner(), new C17902j(mNoteBook));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public void m70056d(String keyword) {
        this.f64347K.m73499Q(keyword.trim());
        m70049N9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65304 && resultCode == -1) {
            this.f64348e.setResult(-1, data);
            this.f64348e.finish();
            return;
        }
        if (requestCode == 65312 && resultCode == -1) {
            this.f64348e.setResult(-1, data);
            this.f64348e.finish();
            return;
        }
        if (requestCode == 65315 && resultCode == -1) {
            m70049N9();
            return;
        }
        if (requestCode == 259 && resultCode == -1) {
            this.f64348e.setResult(-1, data);
            this.f64348e.finish();
        } else if (requestCode == 65314 && resultCode == -1) {
            m70049N9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity context) {
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        this.f64348e = activity;
        this.f64360q = C17334f.m67173u(activity);
        this.f64364u = new C17385s(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f64347K = (NoteBookSelectViewModel) new ViewModelProvider(this).get(NoteBookSelectViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        DataHolder dataHolderM31229e;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        ViewOnTouchListenerC17903k viewOnTouchListenerC17903k = null;
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notebook_selector, (ViewGroup) null);
        this.f64341E = inflater.inflate(C8207R.layout.fragment_note_heji_list_header, (ViewGroup) null);
        this.f64342F = inflater.inflate(C8207R.layout.header_cooperate_subject, (ViewGroup) null);
        Bundle arguments = getArguments();
        this.f64349f = arguments;
        if (arguments == null) {
            this.f64349f = new Bundle();
        }
        this.f64350g = this.f64349f.getInt("from");
        this.f64361r = (NoteBook) this.f64349f.getParcelable("pNoteBook");
        boolean z11 = true;
        this.f64345I = this.f64349f.getBoolean("canSelectHeji", true);
        boolean z12 = this.f64349f.getBoolean("isMy", true);
        int i11 = this.f64349f.getInt("openedState", -1);
        this.f64347K.m73503U(z12);
        this.f64347K.m73505W(i11);
        this.f64347K.m73507Y(this.f64361r);
        this.f64347K.m73497O(this.f64345I);
        NoteBookSelectViewModel noteBookSelectViewModel = this.f64347K;
        if (this.f64368y == null) {
            z11 = false;
        }
        noteBookSelectViewModel.m73506X(z11);
        this.f64365v = this.f64349f.getString("curNoteBookCid", "-2");
        this.f64366w = this.f64349f.getString("title");
        this.f64369z = this.f64349f.getBoolean("isSave", false);
        this.f64338B = (Attachment) this.f64349f.getParcelable("attachment");
        this.f64367x = this.f64349f.getInt(C10883e.f36843a);
        String string = this.f64349f.getString(SelectPersonFragment.f36769E);
        if (!C26117w.m106867s(string) && this.f64369z) {
            int i12 = this.f64367x;
            if (i12 == C10883e.f36851e) {
                DataHolder dataHolderM31229e2 = DataHolder.m31229e(string, NoteInfo.class);
                if (dataHolderM31229e2 != null) {
                    this.f64339C = (NoteInfo) dataHolderM31229e2.m31236f();
                }
            } else if (i12 == C10883e.f36853f && (dataHolderM31229e = DataHolder.m31229e(string, Topic.class)) != null) {
                this.f64340D = (Topic) dataHolderM31229e.m31236f();
            }
        }
        C17350e c17350e = new C17350e(this.f64348e, this.f64349f);
        this.f64363t = c17350e;
        c17350e.m67360f(new C17915w(this, viewOnTouchListenerC17903k));
        C18537m0 c18537m0 = new C18537m0(this.f64348e, this.f64347K.m73521w());
        this.f64359p = c18537m0;
        c18537m0.m72793e(this);
        this.f64359p.m72794f(this.f64365v);
        initView(viewInflate);
        if (!TextUtils.isEmpty(this.f64366w)) {
            this.f64352i.setText(this.f64366w);
        }
        this.f64354k.setAdapter((BaseAdapter) this.f64359p);
        if (this.f64368y != null) {
            this.f64354k.setOnTouchListener(new ViewOnTouchListenerC17903k());
        } else {
            m70049N9();
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
