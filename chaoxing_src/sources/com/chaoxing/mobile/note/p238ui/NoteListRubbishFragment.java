package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.InterfaceC17352g;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.RecycleBean;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.note.util.C18597o;
import com.chaoxing.mobile.note.widget.C18983g0;
import com.chaoxing.mobile.note.widget.NewNoteItem;
import com.chaoxing.mobile.note.widget.NoteListTitleBar;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm.C35167g;
import p509d9.InterfaceC32467c;
import p548ek.C32825f;
import p571fa.HandlerC33023b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListRubbishFragment extends BaseSearchFragment implements InterfaceC32467c, InterfaceC17352g, C18578y0.a, View.OnClickListener, NewNoteItem.InterfaceC18800h {

    /* renamed from: C0 */
    public static final int f65051C0 = 65286;

    /* renamed from: P0 */
    public static final int f65052P0 = 5;

    /* renamed from: V0 */
    public static int f65053V0 = 100;

    /* renamed from: W0 */
    public static int f65054W0 = 40;

    /* renamed from: X */
    public static final int f65055X = 65281;

    /* renamed from: Y */
    public static final int f65056Y = 65283;

    /* renamed from: Z */
    public static final int f65057Z = 65282;

    /* renamed from: a0 */
    public static final int f65058a0 = 662;

    /* renamed from: b0 */
    public static final int f65059b0 = 65284;

    /* renamed from: c0 */
    public static final int f65060c0 = 65285;

    /* renamed from: E */
    public C17373o f65065E;

    /* renamed from: F */
    public View f65066F;

    /* renamed from: G */
    public TextView f65067G;

    /* renamed from: H */
    public View f65068H;

    /* renamed from: I */
    public UserFlower f65069I;

    /* renamed from: J */
    public int f65070J;

    /* renamed from: K */
    public int f65071K;

    /* renamed from: L */
    public String f65072L;

    /* renamed from: N */
    public View f65074N;

    /* renamed from: O */
    public ViewOnClickListenerC18493b0 f65075O;

    /* renamed from: P */
    public CToolbar f65076P;

    /* renamed from: Q */
    public ActionView f65077Q;

    /* renamed from: R */
    public ActionView f65078R;

    /* renamed from: S */
    public ActionView f65079S;

    /* renamed from: T */
    public AppCompatTextView f65080T;

    /* renamed from: h */
    public Activity f65084h;

    /* renamed from: i */
    public LoaderManager f65085i;

    /* renamed from: j */
    public View f65086j;

    /* renamed from: k */
    public SwipeListView f65087k;

    /* renamed from: l */
    public C18578y0 f65088l;

    /* renamed from: m */
    public int f65089m;

    /* renamed from: n */
    public View f65090n;

    /* renamed from: o */
    public View f65091o;

    /* renamed from: p */
    public TextView f65092p;

    /* renamed from: q */
    public Bundle f65093q;

    /* renamed from: r */
    public int f65094r;

    /* renamed from: s */
    public View f65095s;

    /* renamed from: t */
    public SearchBar f65096t;

    /* renamed from: u */
    public NoteListTitleBar f65097u;

    /* renamed from: v */
    public C17337i f65098v;

    /* renamed from: w */
    public C17334f f65099w;

    /* renamed from: x */
    public NoteBook f65100x;

    /* renamed from: y */
    public String f65101y;

    /* renamed from: z */
    public boolean f65102z;

    /* renamed from: A */
    public ArrayList<Note> f65061A = new ArrayList<>();

    /* renamed from: B */
    public ArrayList<NoteBook> f65062B = new ArrayList<>();

    /* renamed from: C */
    public ArrayList<Parcelable> f65063C = new ArrayList<>();

    /* renamed from: D */
    public int f65064D = -1;

    /* renamed from: M */
    public boolean f65073M = false;

    /* renamed from: U */
    public Handler f65081U = new HandlerC18097k(this);

    /* renamed from: V */
    public InterfaceC24057a f65082V = new C18105s();

    /* renamed from: W */
    public CToolbar.InterfaceC8173c f65083W = new C18109w();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$a */
    public class C18087a implements PullToRefreshListView.InterfaceC26152c {
        public C18087a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoteListRubbishFragment.this.m70879ea();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$b */
    public class C18088b implements AdapterView.OnItemClickListener {
        public C18088b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (position < NoteListRubbishFragment.this.f65087k.getHeaderViewsCount()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (NoteListRubbishFragment.this.f27009e) {
                NoteListRubbishFragment.this.m31678w8();
            }
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof NoteBook) {
                NoteListRubbishFragment.this.mo67393W6((NoteBook) itemAtPosition);
            } else if (itemAtPosition instanceof Note) {
                Note note = (Note) itemAtPosition;
                if (NoteListRubbishFragment.this.f65102z) {
                    NoteListRubbishFragment.this.m70883ia(note);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                NoteListRubbishFragment.this.m70911la(note);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$c */
    public class C18089c implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Note f65105a;

        public C18089c(final Note val$note) {
            this.f65105a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(NoteListRubbishFragment.this.f65084h, (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", this.f65105a.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, this.f65105a.isCooperateNote());
            intent.putExtra(C10883e.f36843a, C10883e.f36858h0);
            if (noteBook != null) {
                intent.putExtra("notebookCid", noteBook.getCid());
                intent.putExtra("notebookName", noteBook.getName());
            } else {
                intent.putExtra("notebookCid", "");
                intent.putExtra("notebookName", "根目录");
            }
            intent.putExtra("canClickTitle", true);
            NoteListRubbishFragment.this.startActivityForResult(intent, 65286);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$d */
    public class C18090d implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ NewNoteItem f65107a;

        public C18090d(final NewNoteItem val$newNoteItem) {
            this.f65107a = val$newNoteItem;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f65107a.f68505C.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$e */
    public class ViewOnClickListenerC18091e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65109a;

        /* renamed from: b */
        public final /* synthetic */ Note f65110b;

        public ViewOnClickListenerC18091e(final PopupWindow val$pw, final Note val$note) {
            this.f65109a = val$pw;
            this.f65110b = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65109a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65109a.dismiss();
            }
            NoteListRubbishFragment.this.mo69635B4(this.f65110b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$f */
    public class ViewOnClickListenerC18092f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65112a;

        /* renamed from: b */
        public final /* synthetic */ Note f65113b;

        public ViewOnClickListenerC18092f(final PopupWindow val$pw, final Note val$note) {
            this.f65112a = val$pw;
            this.f65113b = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65112a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65112a.dismiss();
            }
            NoteListRubbishFragment.this.m70909da(this.f65113b.getCid());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$g */
    public class ViewOnTouchListenerC18093g implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ int f65115a;

        /* renamed from: b */
        public final /* synthetic */ int f65116b;

        /* renamed from: c */
        public final /* synthetic */ PopupWindow f65117c;

        public ViewOnTouchListenerC18093g(final int val$finalW, final int val$finalH, final PopupWindow val$pw) {
            this.f65115a = val$finalW;
            this.f65116b = val$finalH;
            this.f65117c = val$pw;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int x11 = (int) event.getX();
            int y11 = (int) event.getY();
            int i11 = this.f65115a;
            int i12 = this.f65116b;
            if (event.getAction() == 0 && (x11 < 0 || x11 >= i11 || y11 < 0 || y11 >= i12)) {
                PopupWindow popupWindow = this.f65117c;
                if (popupWindow != null && popupWindow.isShowing()) {
                    this.f65117c.dismiss();
                }
                return true;
            }
            if (event.getAction() == 4) {
                PopupWindow popupWindow2 = this.f65117c;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.f65117c.dismiss();
                }
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$h */
    public class C18094h implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f65119a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoteListRubbishFragment.this.f65087k.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18094h(final String val$cids) {
            this.f65119a = val$cids;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            String cid;
            if (!apiResponse.m132375f()) {
                String str = "还原失败,请稍后重试";
                if (apiResponse.m132376g()) {
                    TData<String> tData = apiResponse.f125855c;
                    if (tData != null && tData.getResult() == 1) {
                        if (NoteListRubbishFragment.this.f65063C != null && !NoteListRubbishFragment.this.f65063C.isEmpty()) {
                            String[] strArrSplit = this.f65119a.split(",");
                            if (strArrSplit.length > 0) {
                                for (String str2 : strArrSplit) {
                                    if (!TextUtils.isEmpty(str2)) {
                                        int size = NoteListRubbishFragment.this.f65063C.size() - 1;
                                        while (true) {
                                            if (size >= 0) {
                                                Parcelable parcelable = (Parcelable) NoteListRubbishFragment.this.f65063C.get(size);
                                                if (parcelable instanceof Note) {
                                                    cid = ((Note) parcelable).getCid();
                                                } else if (parcelable instanceof NoteBook) {
                                                    cid = ((NoteBook) parcelable).getCid();
                                                } else {
                                                    cid = null;
                                                }
                                                if (TextUtils.equals(str2, cid)) {
                                                    NoteListRubbishFragment.this.f65063C.remove(parcelable);
                                                    break;
                                                }
                                                size--;
                                            }
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                        }
                        if (NoteListRubbishFragment.this.f65088l != null) {
                            NoteListRubbishFragment.this.f65088l.notifyDataSetChanged();
                        }
                        if (!NoteListRubbishFragment.this.f65063C.isEmpty()) {
                            NoteListRubbishFragment.this.f65079S.setVisibility(0);
                            NoteListRubbishFragment.this.f65068H.setVisibility(0);
                            NoteListRubbishFragment.this.f65081U.postDelayed(new a(), 1000L);
                        } else {
                            NoteListRubbishFragment.this.f65079S.setVisibility(8);
                            NoteListRubbishFragment.this.f65068H.setVisibility(8);
                            NoteListRubbishFragment.this.f65087k.m107074y();
                        }
                        NoteListRubbishFragment.this.m70892pa();
                        C17373o.m67576n(NoteListRubbishFragment.this.f65084h).m67592x();
                        C17373o.m67576n(NoteListRubbishFragment.this.f65084h).m67591w();
                        return;
                    }
                    if (tData != null && !C26117w.m106867s(tData.getErrorMsg())) {
                        errorMsg = tData.getErrorMsg();
                    } else {
                        errorMsg = "";
                    }
                    if (!TextUtils.isEmpty(errorMsg)) {
                        str = errorMsg;
                    }
                    C6518a.m23606k(NoteListRubbishFragment.this.f65084h, str).m23623s();
                    return;
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(NoteListRubbishFragment.this.f65084h, "还原失败,请稍后重试").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$i */
    public class C18095i implements C18983g0.l {
        public C18095i() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: i */
        public void mo70065i() {
            NoteListRubbishFragment.this.m70910ka();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: j */
        public void mo70066j() {
            NoteListRubbishFragment.this.m70875U9();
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
        /* renamed from: f */
        public void mo70062f() {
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
        /* renamed from: k */
        public void mo70067k() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: l */
        public void mo70068l() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: m */
        public void mo70069m() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$j */
    public class DialogInterfaceOnClickListenerC18096j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18096j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteListRubbishFragment.this.m70906X9(null, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$k */
    public class HandlerC18097k extends HandlerC33023b {
        public HandlerC18097k(LifecycleOwner lifecycleOwner) {
            super(lifecycleOwner);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 5 || NoteListRubbishFragment.this.f65088l == null) {
                return;
            }
            NoteListRubbishFragment.this.f65088l.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$l */
    public class C18098l implements Observer<C32518b<TDataList<RecycleBean>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoteListRubbishFragment.this.f65087k.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$l$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoteListRubbishFragment.this.f65087k.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18098l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<RecycleBean>> apiResponse) {
            boolean z11;
            NoteBook notebook;
            if (apiResponse.m132375f()) {
                if (NoteListRubbishFragment.this.f65063C == null || NoteListRubbishFragment.this.f65063C.isEmpty()) {
                    NoteListRubbishFragment.this.f65086j.setVisibility(0);
                }
                NoteListRubbishFragment.this.f65090n.setVisibility(8);
                NoteListRubbishFragment.this.f65074N.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                NoteListRubbishFragment.this.f65086j.setVisibility(8);
                NoteListRubbishFragment.this.f65087k.m107125i();
                TDataList<RecycleBean> tDataList = apiResponse.f125855c;
                if (tDataList.getResult() == 1) {
                    if (TextUtils.isEmpty(NoteListRubbishFragment.this.f65072L)) {
                        NoteListRubbishFragment.this.f65063C.clear();
                    }
                    TList<RecycleBean> data = tDataList.getData();
                    if (data != null) {
                        List<RecycleBean> list = data.getList();
                        if (list != null && !list.isEmpty()) {
                            for (RecycleBean recycleBean : list) {
                                if (recycleBean.getType() == 0) {
                                    Note note = recycleBean.getNote();
                                    if (note != null) {
                                        if (TextUtils.isEmpty(note.getTitle()) && TextUtils.isEmpty(note.getContent()) && (note.getAttachment() == null || note.getAttachment().isEmpty())) {
                                            NoteListRubbishFragment.this.m70906X9(note.getCid(), false);
                                        } else {
                                            note.setTextContent(note.getContent());
                                            NoteListRubbishFragment.this.f65063C.add(note);
                                        }
                                    }
                                } else if (recycleBean.getType() == 1 && (notebook = recycleBean.getNotebook()) != null) {
                                    NoteListRubbishFragment.this.f65063C.add(notebook);
                                }
                            }
                            NoteListRubbishFragment.this.m70880fa();
                        }
                        NoteListRubbishFragment.this.f65072L = data.getLastValue();
                        NoteListRubbishFragment noteListRubbishFragment = NoteListRubbishFragment.this;
                        if (data.getLastPage() == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        noteListRubbishFragment.f65073M = z11;
                        if (NoteListRubbishFragment.this.f65073M) {
                            NoteListRubbishFragment.this.f65087k.setHasMoreData(false);
                        } else {
                            NoteListRubbishFragment.this.f65087k.setHasMoreData(true);
                        }
                    }
                }
                if (NoteListRubbishFragment.this.f65088l != null) {
                    NoteListRubbishFragment.this.f65088l.notifyDataSetChanged();
                }
                if (!NoteListRubbishFragment.this.f65063C.isEmpty()) {
                    NoteListRubbishFragment.this.f65079S.setVisibility(0);
                    NoteListRubbishFragment.this.f65068H.setVisibility(0);
                    NoteListRubbishFragment.this.f65081U.postDelayed(new a(), 1000L);
                } else {
                    NoteListRubbishFragment.this.f65079S.setVisibility(8);
                    NoteListRubbishFragment.this.f65068H.setVisibility(8);
                    NoteListRubbishFragment.this.f65087k.m107074y();
                }
                NoteListRubbishFragment.this.f65074N.setVisibility(8);
                NoteListRubbishFragment.this.m70892pa();
                return;
            }
            if (apiResponse.m132373d()) {
                NoteListRubbishFragment.this.f65086j.setVisibility(8);
                NoteListRubbishFragment.this.f65087k.m107125i();
                if (!NoteListRubbishFragment.this.f65063C.isEmpty()) {
                    NoteListRubbishFragment.this.f65079S.setVisibility(0);
                    NoteListRubbishFragment.this.f65068H.setVisibility(0);
                    NoteListRubbishFragment.this.f65081U.postDelayed(new b(), 1000L);
                } else {
                    NoteListRubbishFragment.this.f65079S.setVisibility(8);
                    NoteListRubbishFragment.this.f65068H.setVisibility(8);
                    NoteListRubbishFragment.this.f65087k.m107074y();
                }
                if (NoteListRubbishFragment.this.f65088l != null) {
                    NoteListRubbishFragment.this.f65088l.notifyDataSetChanged();
                }
                if (NoteListRubbishFragment.this.f65063C == null || NoteListRubbishFragment.this.f65063C.isEmpty()) {
                    NoteListRubbishFragment.this.f65074N.setVisibility(0);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$m */
    public class C18099m implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f65124a;

        public C18099m(final NoteBook val$noteBook) {
            this.f65124a = val$noteBook;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            NoteListRubbishFragment.this.mo69673p3(this.f65124a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            NoteListRubbishFragment.this.mo69639G3(this.f65124a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$n */
    public class DialogInterfaceOnClickListenerC18100n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f65126a;

        public DialogInterfaceOnClickListenerC18100n(final NoteBook val$noteBook) {
            this.f65126a = val$noteBook;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteListRubbishFragment.this.m70906X9(this.f65126a.getCid(), false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$o */
    public class DialogInterfaceOnClickListenerC18101o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Note f65128a;

        public DialogInterfaceOnClickListenerC18101o(final Note val$note) {
            this.f65128a = val$note;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteListRubbishFragment.this.m70906X9(this.f65128a.getCid(), false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$p */
    public class C18102p implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f65130a;

        /* renamed from: b */
        public final /* synthetic */ String f65131b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$p$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoteListRubbishFragment.this.f65087k.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18102p(final boolean val$isClearData, final String val$cids) {
            this.f65130a = val$isClearData;
            this.f65131b = val$cids;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            String cid;
            if (!apiResponse.m132375f()) {
                String str = "删除失败,请稍后重试";
                if (apiResponse.m132376g()) {
                    TData<String> tData = apiResponse.f125855c;
                    if (tData != null && tData.getResult() == 1) {
                        if (this.f65130a) {
                            NoteListRubbishFragment.this.f65063C.clear();
                            if (NoteListRubbishFragment.this.f65088l != null) {
                                NoteListRubbishFragment.this.f65088l.notifyDataSetChanged();
                            }
                            NoteListRubbishFragment.this.f65079S.setVisibility(8);
                            NoteListRubbishFragment.this.m70892pa();
                            if (!NoteListRubbishFragment.this.f65063C.isEmpty()) {
                                NoteListRubbishFragment.this.f65068H.setVisibility(0);
                            } else {
                                NoteListRubbishFragment.this.f65068H.setVisibility(8);
                            }
                            NoteListRubbishFragment.this.f65087k.m107074y();
                            return;
                        }
                        if (NoteListRubbishFragment.this.f65063C != null && !NoteListRubbishFragment.this.f65063C.isEmpty()) {
                            String[] strArrSplit = this.f65131b.split(",");
                            if (strArrSplit.length > 0) {
                                for (String str2 : strArrSplit) {
                                    if (!TextUtils.isEmpty(str2)) {
                                        int size = NoteListRubbishFragment.this.f65063C.size() - 1;
                                        while (true) {
                                            if (size >= 0) {
                                                Parcelable parcelable = (Parcelable) NoteListRubbishFragment.this.f65063C.get(size);
                                                if (parcelable instanceof Note) {
                                                    cid = ((Note) parcelable).getCid();
                                                } else if (parcelable instanceof NoteBook) {
                                                    cid = ((NoteBook) parcelable).getCid();
                                                } else {
                                                    cid = null;
                                                }
                                                if (TextUtils.equals(str2, cid)) {
                                                    NoteListRubbishFragment.this.f65063C.remove(parcelable);
                                                    break;
                                                }
                                                size--;
                                            }
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                        }
                        if (NoteListRubbishFragment.this.f65088l != null) {
                            NoteListRubbishFragment.this.f65088l.notifyDataSetChanged();
                        }
                        if (!NoteListRubbishFragment.this.f65063C.isEmpty()) {
                            NoteListRubbishFragment.this.f65079S.setVisibility(0);
                            NoteListRubbishFragment.this.f65068H.setVisibility(0);
                            NoteListRubbishFragment.this.f65081U.postDelayed(new a(), 1000L);
                        } else {
                            NoteListRubbishFragment.this.f65079S.setVisibility(8);
                            NoteListRubbishFragment.this.f65068H.setVisibility(8);
                            NoteListRubbishFragment.this.f65087k.m107074y();
                        }
                        NoteListRubbishFragment.this.m70892pa();
                        return;
                    }
                    if (tData != null && !C26117w.m106867s(tData.getErrorMsg())) {
                        errorMsg = tData.getErrorMsg();
                    } else {
                        errorMsg = "";
                    }
                    if (!TextUtils.isEmpty(errorMsg)) {
                        str = errorMsg;
                    }
                    C6518a.m23606k(NoteListRubbishFragment.this.f65084h, str).m23623s();
                    return;
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(NoteListRubbishFragment.this.f65084h, "删除失败,请稍后重试").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$q */
    public class RunnableC18103q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18103q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteListRubbishFragment.this.f65087k.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$r */
    public class C18104r implements Observer<NoteBook> {
        public C18104r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (noteBook == null || noteBook.getEditStatus() == 2) {
                return;
            }
            NoteListRubbishFragment.this.f65100x = noteBook;
            NoteListRubbishFragment.this.f65093q.putParcelable("noteBook", NoteListRubbishFragment.this.f65100x);
            NoteListRubbishFragment.this.f65080T.setText(NoteListRubbishFragment.this.f65100x.getName());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$s */
    public class C18105s extends C24062c0 {
        public C18105s() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            NoteListRubbishFragment.this.m70877aa();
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$t */
    public class ViewOnClickListenerC18106t implements View.OnClickListener {
        public ViewOnClickListenerC18106t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteListRubbishFragment.this.m70890oa();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$u */
    public class ViewOnClickListenerC18107u implements View.OnClickListener {
        public ViewOnClickListenerC18107u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteListRubbishFragment.this.m70877aa();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$v */
    public class C18108v implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C18108v() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(NoteListRubbishFragment.this.getActivity())) {
                return;
            }
            NoteListRubbishFragment.this.m70877aa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$w */
    public class C18109w implements CToolbar.InterfaceC8173c {
        public C18109w() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == NoteListRubbishFragment.this.f65076P.getLeftAction()) {
                NoteListRubbishFragment.this.f65084h.onBackPressed();
            } else if (actionView != NoteListRubbishFragment.this.f65076P.getRightAction() && actionView == NoteListRubbishFragment.this.f65076P.getRightAction2()) {
                NoteListRubbishFragment noteListRubbishFragment = NoteListRubbishFragment.this;
                noteListRubbishFragment.m70912ma(noteListRubbishFragment.f65079S);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$x */
    public class RunnableC18110x implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18110x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteListRubbishFragment.this.f65087k.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListRubbishFragment$y */
    public class C18111y implements AdapterView.OnItemLongClickListener {
        public C18111y() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (!NoteListRubbishFragment.this.f65102z && position >= NoteListRubbishFragment.this.f65087k.getHeaderViewsCount()) {
                if (NoteListRubbishFragment.this.f65100x == null) {
                    boolean unused = NoteListRubbishFragment.this.f27009e;
                }
                Object itemAtPosition = parent.getItemAtPosition(position);
                if (itemAtPosition instanceof Note) {
                    NoteListRubbishFragment noteListRubbishFragment = NoteListRubbishFragment.this;
                    noteListRubbishFragment.m70908ca((Note) itemAtPosition, (NewNoteItem) view);
                    return true;
                }
                if (!NoteListRubbishFragment.this.f27009e) {
                    NoteListRubbishFragment.this.f65087k.m107220N();
                    NoteListRubbishFragment.this.m70875U9();
                    return true;
                }
                NoteListRubbishFragment.this.f65087k.setSlidePosition(position);
                NoteListRubbishFragment.this.mo69637F3();
            }
            return true;
        }
    }

    /* renamed from: ha */
    private void m70882ha(NoteBook selNoteBook) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f65062B.size()) {
                if (this.f65070J > 0) {
                    if ((this.f65094r != C10883e.f36826J ? this.f65061A.size() + this.f65062B.size() : this.f65061A.size()) >= this.f65070J) {
                        C6518a.m23606k(this.f65084h, "最多只能加" + this.f65070J + "个，不能再加了哦！").m23623s();
                        this.f65088l.notifyDataSetChanged();
                        return;
                    }
                }
                this.f65062B.add(selNoteBook);
            } else {
                if (this.f65062B.get(i11).getCid().equals(selNoteBook.getCid())) {
                    this.f65062B.remove(i11);
                    break;
                }
                i11++;
            }
        }
        this.f65088l.notifyDataSetChanged();
        m70913ra();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m70883ia(Note selNote) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f65061A.size()) {
                if (this.f65070J > 0) {
                    if ((this.f65094r != C10883e.f36826J ? this.f65061A.size() + this.f65062B.size() : this.f65061A.size()) >= this.f65070J) {
                        C6518a.m23606k(this.f65084h, "最多只能加" + this.f65070J + "个，不能再加了哦！").m23623s();
                        return;
                    }
                }
                this.f65061A.add(selNote);
            } else {
                if (this.f65061A.get(i11).getCid().equals(selNote.getCid())) {
                    this.f65061A.remove(i11);
                    break;
                }
                i11++;
            }
        }
        this.f65088l.notifyDataSetChanged();
        m70913ra();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m70875U9() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("pNoteBook", this.f65100x);
        bundle.putString("_note_data_holder_id", m70876Z9().m31237g());
        bundle.putInt(C10883e.f36843a, C10883e.f36858h0);
        C8107h.m31050e(this, NoteBatchEditFragment.class, bundle, 65285);
    }

    /* renamed from: Z9 */
    private DataHolder m70876Z9() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(m70907Y9()).m31238j(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m70877aa() {
        if (this.f27009e && TextUtils.isEmpty(this.f65101y)) {
            return;
        }
        C18597o.m73186c(this.f65084h, this.f65072L, f65053V0, f65054W0, this.f65089m, this.f65101y, new C18098l());
    }

    /* renamed from: ba */
    public static NoteListRubbishFragment m70878ba(Bundle args) {
        NoteListRubbishFragment noteListRubbishFragment = new NoteListRubbishFragment();
        noteListRubbishFragment.setArguments(args);
        return noteListRubbishFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m70879ea() {
        this.f65072L = "";
        this.f65073M = false;
        m70877aa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m70880fa() {
        this.f65088l.notifyDataSetChanged();
        if (this.f65063C.isEmpty()) {
            this.f65068H.setVisibility(8);
        } else {
            this.f65068H.setVisibility(0);
        }
    }

    /* renamed from: ga */
    private void m70881ga() {
        this.f65072L = "";
        this.f65073M = false;
        this.f65063C.clear();
        m70877aa();
    }

    private void initView(View view) {
        this.f65068H = this.f65096t.findViewById(C8207R.id.container);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f65076P = cToolbar;
        this.f65080T = cToolbar.getTitleView();
        this.f65077Q = this.f65076P.getLeftAction();
        ActionView rightAction = this.f65076P.getRightAction();
        this.f65078R = rightAction;
        rightAction.setVisibility(0);
        ActionView rightAction2 = this.f65076P.getRightAction2();
        this.f65079S = rightAction2;
        rightAction2.setVisibility(8);
        this.f65076P.setOnActionClickListener(this.f65083W);
        this.f65076P.setOnClickListener(new ViewOnClickListenerC18106t());
        if (this.f27009e) {
            this.f65076P.setVisibility(8);
        } else {
            this.f65076P.setVisibility(0);
        }
        View viewFindViewById = view.findViewById(C8207R.id.viewReload);
        this.f65074N = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC18107u());
        View viewFindViewById2 = view.findViewById(C8207R.id.rl_updateHeader);
        this.f65066F = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f65067G = (TextView) view.findViewById(C8207R.id.tv_Notice);
        this.f65086j = view.findViewById(C8207R.id.viewLoading);
        this.f65090n = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f65091o = view.findViewById(C8207R.id.tv_no_data_arrow);
        this.f65078R.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        this.f65078R.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f65079S.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        this.f65078R.setVisibility(8);
        this.f65079S.setVisibility(0);
        this.f65080T.setText(this.f65100x.getName());
        this.f65080T.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, 0, 0);
        this.f65080T.setCompoundDrawablePadding(12);
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C8207R.id.lvTopic);
        this.f65087k = swipeListView;
        swipeListView.setFooterBackground(-657672);
        this.f65087k.setFooterPaddingBottom((int) C6514d.m23592a(this.f65084h, 8.0f));
        this.f65087k.mo107119c();
        m70884ja();
        C18578y0 c18578y0 = new C18578y0(this.f65084h);
        this.f65088l = c18578y0;
        c18578y0.m73021f(this);
        this.f65088l.m73029n(this);
        this.f65088l.m73031p(this.f65063C);
        this.f65088l.m73030o(this.f65100x);
        this.f65088l.m73019d(this.f65102z);
        this.f65088l.m73026k(this.f65061A);
        this.f65088l.m73027l(this.f65062B);
        this.f65088l.m73033r(false);
        this.f65088l.m73023h(C10883e.f36858h0);
        this.f65087k.setAdapter((BaseAdapter) this.f65088l);
        this.f65087k.m107073x(true);
        this.f65087k.setLoadNextPageListener(new C18108v());
        this.f65092p = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        if (this.f27010f == null) {
            this.f65087k.addHeaderView(this.f65096t);
            this.f65096t.setOnClickListener(this);
        }
        if (this.f27009e) {
            this.f65088l.m73032q(true);
            this.f65092p.setText(getString(C25727R.string.common_no_search_result));
        } else {
            NoteBook noteBook = this.f65100x;
            if (noteBook == null) {
                this.f65092p.setText("没有笔记文件夹,新建一个吧");
            } else if (this.f65102z) {
                this.f65092p.setText("还没有任何笔记哦");
            } else if (TextUtils.equals(noteBook.getCid(), "-3")) {
                this.f65092p.setText("回收站空空如也");
                return;
            }
        }
        this.f65087k.setOpenLongClickMod(true);
    }

    /* renamed from: ja */
    private void m70884ja() {
        this.f65087k.setOnItemLongClickListener(new C18111y());
        this.f65087k.setOnRefreshListener(new C18087a());
        this.f65087k.setOnItemClickListener(new C18088b());
    }

    /* renamed from: na */
    private void m70888na() {
        Intent intent = this.f65084h.getIntent();
        intent.putParcelableArrayListExtra("listSelectedNote", this.f65061A);
        intent.putParcelableArrayListExtra("listSelectedNoteBook", this.f65062B);
        this.f65084h.setResult(-1, intent);
        this.f65084h.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m70890oa() {
        SwipeListView swipeListView = this.f65087k;
        if (swipeListView != null) {
            int firstVisiblePosition = swipeListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f65087k.getLastVisiblePosition();
            if (firstVisiblePosition == 0) {
                return;
            }
            if (lastVisiblePosition > 10) {
                this.f65087k.setSelection(10);
            }
            this.f65087k.postDelayed(new RunnableC18110x(), 20L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m70892pa() {
        if (this.f65063C.size() > 0) {
            NoteBook noteBook = this.f65100x;
            if (noteBook != null && TextUtils.equals(noteBook.getCid(), "-2")) {
                this.f65079S.setTextColor(-16737793);
                this.f65079S.setClickable(true);
            }
            this.f65090n.setVisibility(8);
            return;
        }
        if (this.f27009e || this.f65102z || this.f65100x != null) {
            this.f65091o.setVisibility(8);
        } else {
            this.f65091o.setVisibility(0);
        }
        this.f65090n.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: B4 */
    public void mo69635B4(Note note) {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.notebook_without_recyclebin_delete_notice)).m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_delete, new DialogInterfaceOnClickListenerC18101o(note)).show();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: F3 */
    public void mo69637F3() {
        this.f65087k.m107219M();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: G3 */
    public void mo69639G3(NoteBook noteBook) {
        this.f65087k.m107220N();
        m70909da(noteBook.getCid());
    }

    @Override // com.chaoxing.mobile.note.InterfaceC17352g
    /* renamed from: W6 */
    public void mo67393W6(NoteBook noteBook) {
        if (this.f65075O == null) {
            this.f65075O = new ViewOnClickListenerC18493b0(getActivity());
        }
        this.f65075O.m72525a(getString(C8207R.string.common_reback));
        this.f65075O.m72528d(getString(C25727R.string.common_delete));
        this.f65075O.m72529e(-50384);
        this.f65075O.m72527c(new C18099m(noteBook));
        this.f65075O.showAtLocation(getView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f65075O);
    }

    /* renamed from: W9 */
    public final List<NoteInfo> m70905W9(List<Note> listNote) {
        if (listNote == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listNote.size(); i11++) {
            arrayList.add(m70904V9(listNote.get(i11)));
        }
        return arrayList;
    }

    /* renamed from: X9 */
    public final void m70906X9(String cids, boolean isClearData) {
        C18597o.m73184a(this.f65084h, cids, isClearData, new C18102p(isClearData, cids));
    }

    /* renamed from: Y9 */
    public SelectNoteData m70907Y9() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f65063C);
        return selectNoteData;
    }

    /* renamed from: ca */
    public final void m70908ca(final Note note, final NewNoteItem newNoteItem) {
        if (note == null) {
            return;
        }
        newNoteItem.f68505C.setVisibility(0);
        View viewInflate = LayoutInflater.from(this.f65084h).inflate(C8207R.layout.pw_toolbar_2, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f65084h.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C18090d(newNoteItem));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(getString(C25727R.string.common_delete));
        button.setOnClickListener(new ViewOnClickListenerC18091e(popupWindow, note));
        viewInflate.findViewById(C8207R.id.deliverline).setVisibility(0);
        Button button2 = (Button) viewInflate.findViewById(C8207R.id.btn1);
        button2.setText(getString(C8207R.string.common_reback));
        button2.setVisibility(0);
        button2.setOnClickListener(new ViewOnClickListenerC18092f(popupWindow, note));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        popupWindow.setTouchInterceptor(new ViewOnTouchListenerC18093g(measuredWidth, measuredHeight, popupWindow));
        Rect rect = new Rect();
        if (newNoteItem.getVisibility() == 0) {
            newNoteItem.getGlobalVisibleRect(rect);
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(newNoteItem, 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: da */
    public final void m70909da(String cids) {
        C18597o.m73187d(this.f65084h, cids, new C18094h(cids));
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (this.f65102z) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            this.f65084h.setResult(12, intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        return fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0;
    }

    /* renamed from: ka */
    public final void m70910ka() {
        ArrayList<Parcelable> arrayList = this.f65063C;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        new CustomerDialog(getActivity()).m24883z(C8207R.string.note_recyclebin_clear_notice).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.comment_clear, new DialogInterfaceOnClickListenerC18096j()).show();
    }

    /* renamed from: ma */
    public void m70912ma(View v11) {
        C18983g0 c18983g0 = new C18983g0();
        c18983g0.m74736n(new C18095i());
        PopupWindow popupWindowM74733k = c18983g0.m74733k(this.f65084h);
        popupWindowM74733k.showAtLocation(v11, 53, (int) C6514d.m23592a(getActivity(), 8.0f), (int) C6514d.m23592a(getActivity(), 64.0f));
        C6778g.m24682d().m24684b(popupWindowM74733k);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: p3 */
    public void mo69673p3(final NoteBook noteBook) {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.notebook_without_recyclebin_delete_notice)).m24864I(getString(C8207R.string.something_xuexitong_cancle), null).m24869N(getString(C8207R.string.comment_delete), new DialogInterfaceOnClickListenerC18100n(noteBook)).show();
    }

    /* renamed from: ra */
    public void m70913ra() {
        if (this.f65102z) {
            if (this.f65094r == C10883e.f36826J) {
                m31677k9(this.f65078R, this.f65061A.size());
            } else {
                m31677k9(this.f65078R, this.f65061A.size() + this.f65062B.size());
            }
        }
    }

    /* renamed from: qa */
    private void m70894qa() {
        C32825f.m133578j().m133594m(getContext().getApplicationContext(), this.f65100x.getCid()).observe(this, new C18104r());
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a, com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem.InterfaceC18787c
    /* renamed from: J */
    public void mo69642J(NoteBook noteBook) {
        m70882ha(noteBook);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        this.f65101y = keyword;
        m70881ga();
    }

    /* renamed from: V9 */
    public final NoteInfo m70904V9(Note note) {
        NoteInfo noteInfoConvertFromNote2 = NoteInfo.convertFromNote2(note);
        noteInfoConvertFromNote2.setCreaterId(AccountManager.m97946E().m97969F().getUid());
        noteInfoConvertFromNote2.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noteInfoConvertFromNote2.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        noteInfoConvertFromNote2.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        return noteInfoConvertFromNote2;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        super.mo31676j9(btnSubmit, selCount);
    }

    /* renamed from: la */
    public void m70911la(Note note) {
        C32825f.m133578j().m133594m(getContext().getApplicationContext(), note.getNotebookCid()).observe(this, new C18089c(note));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C35167g.m139729L();
        AccountManager.m97946E().m98021l(this, this.f65082V);
        m70877aa();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65285) {
            if (resultCode == -1) {
                m70881ga();
                return;
            }
            return;
        }
        if (requestCode == 65286 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("noteCid");
            ArrayList<Parcelable> arrayList = this.f65063C;
            if (arrayList != null && !arrayList.isEmpty() && !TextUtils.isEmpty(stringExtra)) {
                Iterator<Parcelable> it = this.f65063C.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Parcelable next = it.next();
                    if ((next instanceof Note) && TextUtils.equals(((Note) next).getCid(), stringExtra)) {
                        this.f65063C.remove(next);
                        break;
                    }
                }
                this.f65088l.notifyDataSetChanged();
                if (!this.f65063C.isEmpty()) {
                    this.f65079S.setVisibility(0);
                    this.f65068H.setVisibility(0);
                    this.f65081U.postDelayed(new RunnableC18103q(), 1000L);
                } else {
                    this.f65079S.setVisibility(8);
                    this.f65068H.setVisibility(8);
                    this.f65087k.m107074y();
                }
                m70892pa();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f65084h = activity;
        this.f65085i = getLoaderManager();
        this.f65098v = C17337i.m67293t(this.f65084h);
        this.f65099w = C17334f.m67173u(this.f65084h);
        this.f65065E = C17373o.m67576n(this.f65084h);
        Bundle arguments = getArguments();
        this.f65093q = arguments;
        this.f65100x = (NoteBook) arguments.getParcelable("noteBook");
        this.f65064D = this.f65093q.getInt("openedState", -1);
        this.f65102z = this.f65093q.getBoolean("choiceModel", false);
        this.f65070J = this.f65093q.getInt("limitCount", 0);
        this.f65071K = this.f65093q.getInt("notebookType", 0);
        ArrayList<Note> parcelableArrayList = this.f65093q.getParcelableArrayList("listSelectedNote");
        ArrayList<NoteBook> parcelableArrayList2 = this.f65093q.getParcelableArrayList("listSelectedNoteBook");
        if (parcelableArrayList != null) {
            this.f65061A = parcelableArrayList;
        } else {
            this.f65093q.putParcelableArrayList("listSelectedNote", this.f65061A);
        }
        if (parcelableArrayList2 != null) {
            this.f65062B = parcelableArrayList2;
        } else {
            this.f65093q.putParcelableArrayList("listSelectedNoteBook", this.f65062B);
        }
        if (this.f65100x != null) {
            m70894qa();
        }
        this.f65089m = (int) ((C6515e.m23596a(activity).getWidth() - C6514d.m23592a(activity, 36.0f)) / 3.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f65096t) {
            Intent intent = new Intent(getActivity(), (Class<?>) NoteRubbishSearchActivity.class);
            this.f65093q.putInt("selCount", this.f65061A.size() + this.f65062B.size());
            intent.putExtras(this.f65093q);
            startActivityForResult(intent, 65283);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notebook_result_list, container, false);
        View viewInflate2 = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f65095s = viewInflate2;
        this.f65096t = (SearchBar) viewInflate2.findViewById(C8207R.id.searchBar);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AccountManager.m97946E().m97972G0(this.f65082V);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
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
        m70888na();
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: B1 */
    public void mo69634B1(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: E8 */
    public void mo69636E8(final Note note) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: H6 */
    public void mo69640H6(Note note) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: S2 */
    public void mo69650S2(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: T8 */
    public void mo69651T8(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: V1 */
    public void mo69653V1(NoteInfo note) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: X4 */
    public void mo69655X4(Note note) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: Z7 */
    public void mo69656Z7(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: f9 */
    public void mo69660f9(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: g0 */
    public void mo69662g0(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: h4 */
    public void mo69664h4(final Note note) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: j0 */
    public void mo69667j0(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: k2 */
    public void mo69669k2(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: s3 */
    public void mo69675s3(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: F4 */
    public void mo69638F4(Note note, View v11) {
    }
}
