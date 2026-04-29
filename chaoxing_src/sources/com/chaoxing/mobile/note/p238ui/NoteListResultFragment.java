package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.C17353h;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.InterfaceC17352g;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.NoteListData;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.viewmodel.NoteListViewModel;
import com.chaoxing.mobile.note.widget.C18983g0;
import com.chaoxing.mobile.note.widget.NewNoteItem;
import com.chaoxing.mobile.note.widget.NoteBookHeJiItem;
import com.chaoxing.mobile.note.widget.NoteBookItem;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.resource.p246ui.C21572l;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import dk.C32615m;
import dk.C32617o;
import dk.C32622t;
import dk.C32625w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import jm.C35167g;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p509d9.InterfaceC32467c;
import p548ek.C32825f;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListResultFragment extends BaseSearchFragment implements InterfaceC32467c, InterfaceC17352g, C18578y0.a, View.OnClickListener, NewNoteItem.InterfaceC18800h {

    /* renamed from: C0 */
    public static final int f64899C0 = 65314;

    /* renamed from: Q */
    public static final String f64900Q = "_note_data_holder_id";

    /* renamed from: R */
    public static final String f64901R = "NoteListResultFragment";

    /* renamed from: S */
    public static final int f64902S = 588;

    /* renamed from: T */
    public static final int f64903T = 599;

    /* renamed from: U */
    public static final int f64904U = 662;

    /* renamed from: V */
    public static final int f64905V = 636;

    /* renamed from: W */
    public static final int f64906W = 678;

    /* renamed from: X */
    public static final int f64907X = 679;

    /* renamed from: Y */
    public static final int f64908Y = 680;

    /* renamed from: Z */
    public static final int f64909Z = 688;

    /* renamed from: a0 */
    public static final int f64910a0 = 689;

    /* renamed from: b0 */
    public static final int f64911b0 = 65288;

    /* renamed from: c0 */
    public static final int f64912c0 = 65289;

    /* renamed from: A */
    public ActionView f64913A;

    /* renamed from: B */
    public AppCompatTextView f64914B;

    /* renamed from: C */
    public View f64915C;

    /* renamed from: D */
    public View f64916D;

    /* renamed from: E */
    public View f64917E;

    /* renamed from: F */
    public View f64918F;

    /* renamed from: G */
    public View f64919G;

    /* renamed from: H */
    public View f64920H;

    /* renamed from: I */
    public InterfaceC18052i1 f64921I;

    /* renamed from: J */
    public NoteBook f64922J;

    /* renamed from: K */
    public NoteBook f64923K;

    /* renamed from: L */
    public View f64924L;

    /* renamed from: M */
    public Handler f64925M = new Handler(Looper.getMainLooper());

    /* renamed from: N */
    public InterfaceC24057a f64926N = new C18077v();

    /* renamed from: O */
    public CToolbar.InterfaceC8173c f64927O = new C18043f1();

    /* renamed from: P */
    public boolean f64928P;

    /* renamed from: h */
    public View f64929h;

    /* renamed from: i */
    public SwipeListView f64930i;

    /* renamed from: j */
    public C18578y0 f64931j;

    /* renamed from: k */
    public View f64932k;

    /* renamed from: l */
    public View f64933l;

    /* renamed from: m */
    public TextView f64934m;

    /* renamed from: n */
    public View f64935n;

    /* renamed from: o */
    public SearchBar f64936o;

    /* renamed from: p */
    public View f64937p;

    /* renamed from: q */
    public ImageView f64938q;

    /* renamed from: r */
    public TextView f64939r;

    /* renamed from: s */
    public View f64940s;

    /* renamed from: t */
    public View f64941t;

    /* renamed from: u */
    public AnimationDrawable f64942u;

    /* renamed from: v */
    public CustomerDialog f64943v;

    /* renamed from: w */
    public NoteListViewModel f64944w;

    /* renamed from: x */
    public CToolbar f64945x;

    /* renamed from: y */
    public ActionView f64946y;

    /* renamed from: z */
    public ActionView f64947z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$a */
    public class RunnableC18026a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18026a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteListResultFragment.this.f64930i.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$a0 */
    public class C18027a0 implements Observer<TData<String>> {
        public C18027a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && data.getResult() == 0 && !TextUtils.isEmpty(data.getErrorMsg())) {
                C6518a.m23606k(NoteListResultFragment.this.getContext(), data.getErrorMsg()).m23623s();
            } else {
                NoteListResultFragment.this.notifyDataSetChanged();
                NoteListResultFragment.this.m70796Ib();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$a1 */
    public class DialogInterfaceOnClickListenerC18028a1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18028a1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteListResultFragment.this.f64944w.m73788V();
            NoteListResultFragment.this.m70714Gb();
            NoteListResultFragment.this.m70760hb();
            NoteListResultFragment.this.m70716Hb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$b */
    public class C18029b implements Observer<Boolean> {
        public C18029b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean aBoolean) {
            if (aBoolean == null || !aBoolean.booleanValue()) {
                NoteListResultFragment.this.getActivity().setResult(1);
            } else {
                NoteListResultFragment.this.getActivity().setResult(-1);
            }
            NoteListResultFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$b0 */
    public class C18030b0 implements Observer<TData<String>> {
        public C18030b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && data.getResult() == 0 && !TextUtils.isEmpty(data.getErrorMsg())) {
                C6518a.m23606k(NoteListResultFragment.this.getContext(), data.getErrorMsg()).m23623s();
            } else {
                NoteListResultFragment.this.notifyDataSetChanged();
                NoteListResultFragment.this.m70796Ib();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$b1 */
    public class DialogInterfaceOnClickListenerC18031b1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18031b1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteListResultFragment.this.m70779ua();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$c */
    public class C18032c implements AdapterView.OnItemLongClickListener {
        public C18032c() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (!NoteListResultFragment.this.f64944w.m73756H0() && position >= NoteListResultFragment.this.f64930i.getHeaderViewsCount()) {
                if (NoteListResultFragment.this.f64944w.m73822o0() == null) {
                    boolean unused = NoteListResultFragment.this.f27009e;
                }
                Object itemAtPosition = parent.getItemAtPosition(position);
                boolean z11 = itemAtPosition instanceof NoteBook;
                if (z11) {
                    NoteBook noteBook = (NoteBook) itemAtPosition;
                    if (TextUtils.equals(noteBook.getCid(), "-2") || TextUtils.equals(noteBook.getCid(), "-3") || TextUtils.equals(noteBook.getCid(), "-4") || TextUtils.equals(noteBook.getCid(), NoteListViewModel.f67886y)) {
                        return true;
                    }
                }
                if (itemAtPosition instanceof Note) {
                    NoteListResultFragment noteListResultFragment = NoteListResultFragment.this;
                    noteListResultFragment.m70805db((Note) itemAtPosition, (NewNoteItem) view);
                    return true;
                }
                if (z11) {
                    if (((NoteBook) itemAtPosition).getCategory() == 5) {
                        NoteListResultFragment.this.f64930i.m107220N();
                        return true;
                    }
                    if (!NoteListResultFragment.this.f27009e) {
                        NoteListResultFragment.this.f64930i.m107220N();
                        NoteListResultFragment.this.m70829zb();
                        return true;
                    }
                }
                NoteListResultFragment.this.f64930i.setSlidePosition(position);
                NoteListResultFragment.this.mo69637F3();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$c0 */
    public class C18033c0 implements C18983g0.l {
        public C18033c0() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: a */
        public void mo70057a() {
            NoteListResultFragment.this.m70829zb();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: b */
        public void mo70058b() {
            NoteListResultFragment noteListResultFragment = NoteListResultFragment.this;
            noteListResultFragment.m70827ya(noteListResultFragment.f64944w.m73822o0());
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: d */
        public void mo70060d() {
            NoteListResultFragment.this.m70814na();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: e */
        public void mo70061e() {
            NoteListResultFragment.this.m70791Ca();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: f */
        public void mo70062f() {
            NoteListResultFragment.this.m70816oa();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: k */
        public void mo70067k() {
            NoteListResultFragment.this.m70817pa("");
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: l */
        public void mo70068l() {
            if (NoteListResultFragment.this.f64944w.m73822o0() == null) {
                return;
            }
            C35167g.m139739e();
            NoteListResultFragment.this.m70820ra();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: m */
        public void mo70069m() {
            NoteListResultFragment.this.m70813ma(false);
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: j */
        public void mo70066j() {
            C35167g.m139735a();
            NoteListResultFragment.this.m70809ka();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: c */
        public void mo70059c() {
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
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$c1 */
    public class DialogInterfaceOnClickListenerC18034c1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Note f64955a;

        public DialogInterfaceOnClickListenerC18034c1(final Note val$note) {
            this.f64955a = val$note;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteListResultFragment.this.m70826xa(this.f64955a);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$d */
    public class C18035d implements PullToRefreshListView.InterfaceC26152c {
        public C18035d() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoteListResultFragment.this.m70732Pa();
            if (NoteListResultFragment.this.f64944w.m73758I0() && NoteListResultFragment.this.getActivity() != null) {
                C17353h.m67404p(NoteListResultFragment.this.getActivity()).m67411r();
            } else {
                NoteListResultFragment.this.f64944w.m73759I1();
                NoteListResultFragment.this.f64944w.m73757H1();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$d0 */
    public class C18036d0 implements Observer<NoteBook> {
        public C18036d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteBook noteBook) {
            C6335d.m22919d().m23008u().mo22909i("ShareRange", "-----onChanged----notebookCid---");
            NoteListResultFragment noteListResultFragment = NoteListResultFragment.this;
            NoteBookEditActivity.m69963X4(noteListResultFragment, null, noteListResultFragment.f64944w.m73822o0(), noteBook, 636);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$d1 */
    public class C18037d1 implements Observer<C32518b<TData<String>>> {
        public C18037d1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            if (apiResponse.m132376g()) {
                NoteListResultFragment.this.f64929h.setVisibility(8);
                TData<String> tData = apiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        NoteListResultFragment.this.notifyDataSetChanged();
                        NoteListResultFragment.this.m70716Hb();
                        NoteListResultFragment.this.m70760hb();
                        NoteListResultFragment.this.m70714Gb();
                        return;
                    }
                    if (!TextUtils.isEmpty(tData.getErrorMsg())) {
                        C6518a.m23606k(NoteListResultFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                        return;
                    } else {
                        C6518a.m23606k(NoteListResultFragment.this.getContext(), "清空失败!").m23623s();
                        return;
                    }
                }
                C6518a.m23606k(NoteListResultFragment.this.getContext(), "清空失败!").m23623s();
                return;
            }
            if (apiResponse.m132373d()) {
                if (apiResponse.f125856d != null) {
                    C6518a.m23606k(NoteListResultFragment.this.getActivity(), apiResponse.f125856d.getMessage()).m23623s();
                } else {
                    C6518a.m23606k(NoteListResultFragment.this.getContext(), "清空失败!").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$e */
    public class C18038e implements AdapterView.OnItemClickListener {
        public C18038e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NoteBookItem noteBookItem;
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C33960f.m137134j(500L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (position < NoteListResultFragment.this.f64930i.getHeaderViewsCount()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (NoteListResultFragment.this.f27009e) {
                NoteListResultFragment.this.m31678w8();
            }
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) itemAtPosition;
                if (view instanceof NoteBookItem) {
                    noteBookItem = (NoteBookItem) view;
                } else {
                    noteBookItem = null;
                }
                if (NoteListResultFragment.this.f64922J != null && noteBookItem != null && noteBookItem.f68651p.isChecked()) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                } else {
                    if (noteBook.getCategory() == 5 && NoteListResultFragment.this.f64944w.m73756H0()) {
                        NoteListResultFragment.this.mo69642J(noteBook);
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    }
                    NoteListResultFragment.this.mo67393W6(noteBook);
                }
            } else if (itemAtPosition instanceof Note) {
                Note note = (Note) itemAtPosition;
                if (NoteListResultFragment.this.f64944w.m73756H0()) {
                    NoteListResultFragment.this.m70810kb(note);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                if (!NoteListResultFragment.this.f64944w.m73758I0()) {
                    NoteListResultFragment.this.m70785xb(note);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                } else if (note.getCategory() != 2 || note.getExtension() == null) {
                    NoteListResultFragment.this.m70826xa(note);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                } else {
                    NoteListResultFragment.this.m70792Da(note);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$e0 */
    public class C18039e0 implements Observer<NoteListData> {
        public C18039e0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteListData noteListData) {
            NoteListResultFragment.this.f64929h.setVisibility(8);
            if (NoteListResultFragment.this.f64930i.m107122f()) {
                NoteListResultFragment.this.f64930i.m107125i();
            }
            NoteListResultFragment.this.f64930i.setHasMoreData(false);
            if (NoteListResultFragment.this.f64921I != null) {
                NoteListResultFragment.this.f64921I.mo70839e(!NoteListResultFragment.this.f64944w.m73763K0());
            }
            NoteListResultFragment.this.m70714Gb();
            NoteListResultFragment.this.m70760hb();
            NoteListResultFragment.this.m70716Hb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$e1 */
    public class C18040e1 extends ClickableSpan {
        public C18040e1() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            NoteListResultFragment.this.m70814na();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$f */
    public class C18041f implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (NoteListResultFragment.this.f27010f == null || scrollState == 0) {
                return;
            }
            C8162a.m31301a(NoteListResultFragment.this.getActivity().getCurrentFocus());
        }

        public C18041f() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$f0 */
    public class RunnableC18042f0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18042f0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteListResultFragment.this.f64930i.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$f1 */
    public class C18043f1 implements CToolbar.InterfaceC8173c {
        public C18043f1() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == NoteListResultFragment.this.f64945x.getLeftAction()) {
                NoteListResultFragment.this.getActivity().onBackPressed();
                return;
            }
            if (actionView == NoteListResultFragment.this.f64945x.getRightAction()) {
                if (NoteListResultFragment.this.f64944w.m73756H0()) {
                    NoteListResultFragment.this.m70705Cb();
                    return;
                } else {
                    NoteListResultFragment.this.m70814na();
                    return;
                }
            }
            if (actionView == NoteListResultFragment.this.f64945x.getRightAction2()) {
                if (NoteListResultFragment.this.f64944w.m73758I0()) {
                    NoteListResultFragment.this.m70777tb();
                } else {
                    NoteListResultFragment noteListResultFragment = NoteListResultFragment.this;
                    noteListResultFragment.m70828yb(noteListResultFragment.f64913A);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$g */
    public class C18044g implements PopupWindow.OnDismissListener {
        public C18044g() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$g0 */
    public class C18045g0 implements Observer<ArrayList<Parcelable>> {
        public C18045g0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ArrayList<Parcelable> parcelables) {
            NoteListResultFragment.this.notifyDataSetChanged();
            NoteListResultFragment.this.m70796Ib();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$g1 */
    public class C18046g1 implements Observer<Integer> {
        public C18046g1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer integer) {
            if (integer == null) {
                NoteListResultFragment noteListResultFragment = NoteListResultFragment.this;
                noteListResultFragment.m70811la(noteListResultFragment.getActivity());
                return;
            }
            int iIntValue = integer.intValue();
            if (iIntValue <= 0) {
                if (iIntValue <= 0) {
                    NoteListResultFragment.this.f64937p.setVisibility(8);
                    NoteListResultFragment noteListResultFragment2 = NoteListResultFragment.this;
                    noteListResultFragment2.m70811la(noteListResultFragment2.getActivity());
                    return;
                }
                return;
            }
            if (iIntValue <= 20) {
                if (iIntValue <= 20) {
                    NoteListResultFragment.this.f64937p.setVisibility(8);
                    return;
                }
                return;
            }
            NoteListResultFragment.this.f64938q.setImageResource(C8207R.drawable.icon_note_update);
            if (iIntValue > 99) {
                NoteListResultFragment.this.f64939r.setText("您有99+条笔记未同步，点击同步");
            } else {
                NoteListResultFragment.this.f64939r.setText("您有" + iIntValue + "条笔记未同步，点击同步");
            }
            NoteListResultFragment.this.f64939r.setTextColor(NoteListResultFragment.this.getActivity().getResources().getColor(C8207R.color.blue_0099ff));
            NoteListResultFragment.this.f64937p.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$h */
    public class ViewOnClickListenerC18047h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f64968a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f64969b;

        public ViewOnClickListenerC18047h(final PopupWindow val$pw, final NoteBook val$noteBook) {
            this.f64968a = val$pw;
            this.f64969b = val$noteBook;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f64968a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f64968a.dismiss();
            }
            C17351f.m67369e(NoteListResultFragment.this.getActivity(), C13449m.m51855p(this.f64969b));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$h0 */
    public class RunnableC18048h0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18048h0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteListResultFragment.this.f64930i.m107074y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$h1 */
    public class C18049h1 implements Observer<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f64971a;

        public C18049h1(final Context val$context) {
            this.f64971a = val$context;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer integer) {
            if (AccountManager.m97946E().m98013d0()) {
                if (integer != null && integer.intValue() > 0) {
                    return;
                }
                C17373o.m67576n(this.f64971a).m67592x();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$i */
    public class ViewOnClickListenerC18050i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f64973a;

        public ViewOnClickListenerC18050i(final PopupWindow val$pw) {
            this.f64973a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f64973a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f64973a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$i0 */
    public class C18051i0 implements C7685b.f {
        public C18051i0() {
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7685b.f
        /* renamed from: a */
        public void mo29145a() {
            Intent intent = new Intent(NoteListResultFragment.this.getActivity(), (Class<?>) CreateNoteActivity.class);
            intent.putExtra("noteBook", NoteListResultFragment.this.f64944w.m73822o0());
            intent.putExtra("useNewEditor", true);
            intent.putExtra("isSaveDraft", true);
            if (NoteListResultFragment.this.f64944w.m73824p0() == 6) {
                intent.putExtra(C10883e.f36843a, C10883e.f36854f0);
            }
            if (C18586d.m73064c(NoteListResultFragment.this.getContext())) {
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
            }
            intent.putExtra("classId", NoteListResultFragment.this.f64944w.m73798a0());
            intent.putExtra("courseId", NoteListResultFragment.this.f64944w.m73801c0());
            NoteListResultFragment.this.startActivityForResult(intent, CreateNoteFragment.f63269f2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$i1 */
    public interface InterfaceC18052i1 {
        /* renamed from: e */
        void mo70839e(boolean has);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$j */
    public class ViewOnClickListenerC18053j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f64976a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f64977b;

        public ViewOnClickListenerC18053j(final PopupWindow val$pw, final NoteBook val$noteBook) {
            this.f64976a = val$pw;
            this.f64977b = val$noteBook;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f64976a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f64976a.dismiss();
            }
            NoteListResultFragment.this.mo69650S2(this.f64977b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$j0 */
    public class C18054j0 implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Bundle f64979a;

        public C18054j0(final Bundle val$finalArgs) {
            this.f64979a = val$finalArgs;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            this.f64979a.putParcelable("pNoteBook", noteBook);
            this.f64979a.putBoolean("canNewHeJi", true);
            this.f64979a.putString("_note_data_holder_id", NoteListResultFragment.this.m70701Aa().m31237g());
            NoteListResultFragment noteListResultFragment = NoteListResultFragment.this;
            Bundle bundle = this.f64979a;
            noteListResultFragment.m70802Wa(bundle, 689, NoteHeJiListFragment.m70487ba(bundle));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$k */
    public class C18055k implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Activity f64981a;

        public C18055k(final Activity val$activity) {
            this.f64981a = val$activity;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (noteBook == null) {
                return;
            }
            NoteListResultFragment.m70746Ya(this.f64981a, noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$k0 */
    public class C18056k0 implements Observer<TData<String>> {
        public C18056k0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && !TextUtils.isEmpty(data.getErrorMsg())) {
                C6518a.m23606k(NoteListResultFragment.this.getActivity(), data.getErrorMsg()).m23623s();
            } else {
                if (data == null || data.getResult() != 1) {
                    return;
                }
                NoteListResultFragment.this.notifyDataSetChanged();
                NoteListResultFragment.this.m70796Ib();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$l */
    public class ViewOnClickListenerC18057l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f64983a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f64984b;

        public ViewOnClickListenerC18057l(final PopupWindow val$pw, final NoteBook val$noteBook) {
            this.f64983a = val$pw;
            this.f64984b = val$noteBook;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f64983a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f64983a.dismiss();
            }
            NoteListResultFragment.this.mo69673p3(this.f64984b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$l0 */
    public class C18058l0 implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ boolean f64986a;

        /* renamed from: b */
        public final /* synthetic */ String f64987b;

        public C18058l0(final boolean val$isReload, final String val$notebookCid) {
            this.f64986a = val$isReload;
            this.f64987b = val$notebookCid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteBook noteBook) {
            if (noteBook != null) {
                NoteListResultFragment.this.f64944w.m73843z1(noteBook);
                if (this.f64986a) {
                    NoteListResultFragment.this.m70732Pa();
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(this.f64987b) || this.f64986a) {
                return;
            }
            C6518a.m23605j(NoteListResultFragment.this.getContext(), C8207R.string.notebook_note_exist).m23623s();
            NoteListResultFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$m */
    public class ViewOnClickListenerC18059m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f64989a;

        public ViewOnClickListenerC18059m(final PopupWindow val$pw) {
            this.f64989a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f64989a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f64989a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$m0 */
    public class C18060m0 implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64991a;

        public C18060m0(final NoteBook val$noteBook) {
            this.f64991a = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (!aBoolean.booleanValue()) {
                NoteListResultFragment.this.m70723Kb(this.f64991a.getCid(), true);
            } else {
                NoteListResultFragment.this.f64944w.m73757H1();
            }
            NoteListResultFragment.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$n */
    public class ViewOnClickListenerC18061n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f64993a;

        public ViewOnClickListenerC18061n(final PopupWindow val$pw) {
            this.f64993a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f64993a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f64993a.dismiss();
            }
            NoteListResultFragment.this.m70809ka();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$n0 */
    public class C18062n0 implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Note f64995a;

        public C18062n0(final Note val$note) {
            this.f64995a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (!aBoolean.booleanValue()) {
                NoteListResultFragment.this.m70797Jb(this.f64995a.getCid(), true);
            }
            NoteListResultFragment.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$o */
    public class ViewOnTouchListenerC18063o implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ int f64997a;

        /* renamed from: b */
        public final /* synthetic */ int f64998b;

        /* renamed from: c */
        public final /* synthetic */ PopupWindow f64999c;

        public ViewOnTouchListenerC18063o(final int val$finalW, final int val$finalH, final PopupWindow val$pw) {
            this.f64997a = val$finalW;
            this.f64998b = val$finalH;
            this.f64999c = val$pw;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int x11 = (int) event.getX();
            int y11 = (int) event.getY();
            int i11 = this.f64997a;
            int i12 = this.f64998b;
            if (event.getAction() == 0 && (x11 < 0 || x11 >= i11 || y11 < 0 || y11 >= i12)) {
                PopupWindow popupWindow = this.f64999c;
                if (popupWindow != null && popupWindow.isShowing()) {
                    this.f64999c.dismiss();
                }
                return true;
            }
            if (event.getAction() == 4) {
                PopupWindow popupWindow2 = this.f64999c;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.f64999c.dismiss();
                }
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$o0 */
    public class DialogInterfaceOnClickListenerC18064o0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f65001a;

        public DialogInterfaceOnClickListenerC18064o0(final NoteBook val$noteBook) {
            this.f65001a = val$noteBook;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteListResultFragment.this.m70776ta(this.f65001a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$p */
    public class C18065p implements C7685b.f {

        /* renamed from: a */
        public final /* synthetic */ Note f65003a;

        public C18065p(final Note val$note) {
            this.f65003a = val$note;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7685b.f
        /* renamed from: a */
        public void mo29145a() {
            Intent intent = new Intent(NoteListResultFragment.this.getActivity(), (Class<?>) CreateNoteActivity.class);
            intent.putExtra("editMode", true);
            intent.putExtra("editPos", -1);
            intent.putExtra("noteId", this.f65003a.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, this.f65003a.isCooperateNote());
            intent.putExtra("useNewEditor", this.f65003a.getIsRtf() == 1);
            intent.putExtra("isSaveDraft", true);
            intent.putExtra("isShowSaveDraftPmt", true);
            NoteListResultFragment.this.startActivityForResult(intent, 679);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$p0 */
    public class C18066p0 implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f65005a;

        public C18066p0(final NoteBook val$noteBook) {
            this.f65005a = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object o11) {
            NoteListResultFragment.this.m70723Kb(this.f65005a.getCid(), false);
            NoteListResultFragment.this.m70714Gb();
            NoteListResultFragment.this.m70760hb();
            NoteListResultFragment.this.m70716Hb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$q */
    public class C18067q implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Note f65007a;

        /* renamed from: b */
        public final /* synthetic */ NewNoteItem f65008b;

        public C18067q(final Note val$note, final NewNoteItem val$newNoteItem) {
            this.f65007a = val$note;
            this.f65008b = val$newNoteItem;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteBook noteBook) {
            NoteListResultFragment.this.m70803ab(this.f65007a, this.f65008b, noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$q0 */
    public class C18068q0 implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f65010a;

        public C18068q0(final boolean val$needReload) {
            this.f65010a = val$needReload;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data == null || data.getResult() != 1) {
                return;
            }
            if (this.f65010a) {
                NoteListResultFragment.this.m70732Pa();
            } else {
                NoteListResultFragment.this.m70799Qa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$r */
    public class C18069r implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ NewNoteItem f65012a;

        public C18069r(final NewNoteItem val$newNoteItem) {
            this.f65012a = val$newNoteItem;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f65012a.f68505C.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$r0 */
    public class C18070r0 implements Observer<List<Note>> {
        public C18070r0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Note> notes) {
            if (notes != null && !notes.isEmpty()) {
                if (NoteListResultFragment.this.isResumed()) {
                    NoteListResultFragment.this.m70824vb(notes.get(0));
                }
            } else {
                if (NoteListResultFragment.this.f64943v == null || !NoteListResultFragment.this.f64943v.isShowing()) {
                    return;
                }
                NoteListResultFragment.this.f64943v.dismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$s */
    public class ViewOnClickListenerC18071s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65015a;

        /* renamed from: b */
        public final /* synthetic */ Note f65016b;

        public ViewOnClickListenerC18071s(final PopupWindow val$pw, final Note val$note) {
            this.f65015a = val$pw;
            this.f65016b = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65015a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65015a.dismiss();
            }
            C17351f.m67369e(NoteListResultFragment.this.getActivity(), C13449m.m51837a(NoteListResultFragment.this.getActivity(), this.f65016b, AccountManager.m97946E().m97969F()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$s0 */
    public class DialogInterfaceOnClickListenerC18072s0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Note f65018a;

        public DialogInterfaceOnClickListenerC18072s0(final Note val$note) {
            this.f65018a = val$note;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteListResultFragment.this.m70821sa(this.f65018a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$t */
    public class ViewOnClickListenerC18073t implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65020a;

        /* renamed from: b */
        public final /* synthetic */ Note f65021b;

        public ViewOnClickListenerC18073t(final PopupWindow val$pw, final Note val$note) {
            this.f65020a = val$pw;
            this.f65021b = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65020a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65020a.dismiss();
            }
            NoteListResultFragment.this.mo69640H6(this.f65021b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$t0 */
    public class C18074t0 implements Observer<C32518b<TData<PraiseResult>>> {
        public C18074t0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<PraiseResult>> tDataApiResponse) {
            if (!tDataApiResponse.m132375f()) {
                NoteListResultFragment.this.f64928P = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$u */
    public class ViewOnClickListenerC18075u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65024a;

        /* renamed from: b */
        public final /* synthetic */ Note f65025b;

        public ViewOnClickListenerC18075u(final PopupWindow val$pw, final Note val$note) {
            this.f65024a = val$pw;
            this.f65025b = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65024a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65024a.dismiss();
            }
            NoteListResultFragment.this.mo69655X4(this.f65025b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$u0 */
    public class C18076u0 implements Observer<C32518b<TData<PraiseResult>>> {
        public C18076u0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<PraiseResult>> tDataApiResponse) {
            if (!tDataApiResponse.m132375f()) {
                NoteListResultFragment.this.f64928P = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$v */
    public class C18077v extends C24062c0 {
        public C18077v() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            if (NoteListResultFragment.this.f64944w != null) {
                NoteListResultFragment.this.f64944w.clear();
                NoteListResultFragment.this.f64930i.setRlWaitMoreVisibility(8);
                if (!NoteListResultFragment.this.f64944w.m73756H0() && NoteListResultFragment.this.f64931j != null) {
                    NoteListResultFragment.this.f64944w.m73755H();
                    NoteListResultFragment.this.m70765mb();
                }
            }
            NoteListResultFragment.this.notifyDataSetChanged();
            NoteListResultFragment.this.m70732Pa();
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
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$v0 */
    public class C18078v0 implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ Note f65029a;

        public C18078v0(final Note val$note) {
            this.f65029a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object o11) {
            if (!NoteListResultFragment.this.f64944w.m73758I0()) {
                NoteListResultFragment.this.m70797Jb(this.f65029a.getCid(), false);
            }
            NoteListResultFragment.this.m70714Gb();
            NoteListResultFragment.this.m70760hb();
            NoteListResultFragment.this.m70716Hb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$w */
    public class ViewOnClickListenerC18079w implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65031a;

        /* renamed from: b */
        public final /* synthetic */ Note f65032b;

        public ViewOnClickListenerC18079w(final PopupWindow val$pw, final Note val$note) {
            this.f65031a = val$pw;
            this.f65032b = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65031a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65031a.dismiss();
            }
            NoteListResultFragment.this.mo69635B4(this.f65032b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$w0 */
    public class C18080w0 implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f65034a;

        public C18080w0(final boolean val$needReload) {
            this.f65034a = val$needReload;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data == null || data.getResult() != 1) {
                return;
            }
            if (this.f65034a) {
                NoteListResultFragment.this.m70732Pa();
            } else {
                NoteListResultFragment.this.m70756fb();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$x */
    public class ViewOnClickListenerC18081x implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65036a;

        /* renamed from: b */
        public final /* synthetic */ Note f65037b;

        public ViewOnClickListenerC18081x(final PopupWindow val$pw, final Note val$note) {
            this.f65036a = val$pw;
            this.f65037b = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65036a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65036a.dismiss();
            }
            NoteListResultFragment.this.m70800Ua(this.f65037b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$x0 */
    public class C18082x0 implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65039a;

        public C18082x0(final NoteInfo val$noteInfo) {
            this.f65039a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            this.f65039a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f65039a.isPraiseing(), NotifyFrom.TOPICBODY, this.f65039a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$y */
    public class ViewOnClickListenerC18083y implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65041a;

        public ViewOnClickListenerC18083y(final PopupWindow val$pw) {
            this.f65041a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65041a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65041a.dismiss();
            }
            NoteListResultFragment.this.m70809ka();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$y0 */
    public class C18084y0 implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65043a;

        public C18084y0(final NoteInfo val$mNote) {
            this.f65043a = val$mNote;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Note note) {
            if (note != null && (note.getEditStatus() == 5 || note.getEditStatus() == 3)) {
                C6518a.m23606k(NoteListResultFragment.this.getActivity(), NoteListResultFragment.this.getString(C8207R.string.forward_note_sync_message)).m23623s();
                return;
            }
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(9);
            sourceData.setChatAttachment(C13449m.m51839b(NoteListResultFragment.this.getActivity(), this.f65043a));
            C13449m.m51823M(NoteListResultFragment.this.getActivity(), sourceData);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$z */
    public class ViewOnTouchListenerC18085z implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ int f65045a;

        /* renamed from: b */
        public final /* synthetic */ int f65046b;

        /* renamed from: c */
        public final /* synthetic */ PopupWindow f65047c;

        public ViewOnTouchListenerC18085z(final int val$finalW, final int val$finalH, final PopupWindow val$pw) {
            this.f65045a = val$finalW;
            this.f65046b = val$finalH;
            this.f65047c = val$pw;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int x11 = (int) event.getX();
            int y11 = (int) event.getY();
            int i11 = this.f65045a;
            int i12 = this.f65046b;
            if (event.getAction() == 0 && (x11 < 0 || x11 >= i11 || y11 < 0 || y11 >= i12)) {
                PopupWindow popupWindow = this.f65047c;
                if (popupWindow != null && popupWindow.isShowing()) {
                    this.f65047c.dismiss();
                }
                return true;
            }
            if (event.getAction() == 4) {
                PopupWindow popupWindow2 = this.f65047c;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.f65047c.dismiss();
                }
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListResultFragment$z0 */
    public class C18086z0 implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ boolean f65049a;

        public C18086z0(final boolean val$isOnkeyCreate) {
            this.f65049a = val$isOnkeyCreate;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (noteBook != null && (noteBook.getCategory() == 5 || noteBook.getCategory() == 6)) {
                noteBook = NoteListResultFragment.this.f64944w.m73822o0();
            }
            Intent intent = new Intent(NoteListResultFragment.this.getContext(), (Class<?>) CreateNoteHeJiActivity.class);
            if (this.f65049a) {
                intent.putExtra("_note_data_holder_id", NoteListResultFragment.this.m70701Aa().m31237g());
            }
            intent.putExtra("pNoteBook", noteBook);
            NoteListResultFragment.this.startActivityForResult(intent, 636);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public DataHolder m70701Aa() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(this.f64944w.m73835v0()).m31238j(true);
    }

    /* renamed from: Ba */
    private void m70703Ba() {
        Intent intent = new Intent(getActivity(), (Class<?>) NoteSearchActivity.class);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putInt("selCount", this.f64944w.m73814j0().size());
        arguments.putString("_note_data_holder_id", m70701Aa().m31237g());
        intent.putExtras(arguments);
        startActivityForResult(intent, 588);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cb */
    public void m70705Cb() {
        if (this.f64922J == null || this.f64944w.m73840y0() > 0) {
            Intent intent = getActivity().getIntent();
            intent.putExtra("_note_data_holder_id", m70701Aa().m31237g());
            getActivity().setResult(-1, intent);
            getActivity().finish();
            return;
        }
        NoteBook noteBook = this.f64923K;
        if (noteBook != null) {
            try {
                this.f64944w.m73795Y0(noteBook).observe(getViewLifecycleOwner(), new C18029b());
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        Intent intent2 = new Intent(getContext(), (Class<?>) MoveNoteToHeJiActivity.class);
        intent2.putExtra("noteBook", this.f64922J);
        intent2.putExtra("_note_data_holder_id", m70701Aa().m31237g());
        startActivityForResult(intent2, 65314);
    }

    /* renamed from: Db */
    private void m70707Db() {
        SwipeListView swipeListView = this.f64930i;
        if (swipeListView != null) {
            int firstVisiblePosition = swipeListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f64930i.getLastVisiblePosition();
            if (firstVisiblePosition == 0) {
                return;
            }
            if (lastVisiblePosition > 10) {
                this.f64930i.setSelection(10);
            }
            this.f64930i.postDelayed(new RunnableC18026a(), 20L);
        }
    }

    /* renamed from: Ea */
    private void m70709Ea() {
        C18578y0 c18578y0 = new C18578y0(getActivity());
        this.f64931j = c18578y0;
        c18578y0.m73021f(this);
        this.f64931j.m73029n(this);
        this.f64931j.m73031p(this.f64944w.m73826q0());
        this.f64931j.m73030o(this.f64944w.m73822o0());
        this.f64931j.m73019d(this.f64944w.m73756H0());
        this.f64931j.m73028m(true);
        this.f64931j.m73025j(this.f64944w.m73814j0());
        this.f64931j.m73023h(this.f64944w.m73803d0());
        this.f64930i.setAdapter((BaseAdapter) this.f64931j);
        this.f64931j.m73032q(this.f64944w.m73772N0());
    }

    /* renamed from: Fa */
    private void m70711Fa() {
        this.f64930i.setHasMoreData(false);
        this.f64930i.setFooterBackground(-657672);
        this.f64930i.setFooterPaddingBottom((int) C6514d.m23592a(getActivity(), 8.0f));
        if (!this.f64944w.m73756H0()) {
            this.f64930i.m107217F(SwipeListView.f100641V0);
        }
        this.f64930i.mo107119c();
        if (!this.f64944w.m73772N0()) {
            this.f64930i.addHeaderView(this.f64935n);
            if (this.f64944w.m73756H0() && this.f64944w.m73769M0()) {
                this.f64930i.addHeaderView(this.f64924L);
            }
        }
        this.f64930i.setOpenLongClickMod(true);
    }

    /* renamed from: Ga */
    private void m70713Ga() {
        if (this.f27009e) {
            this.f64934m.setText(getString(C25727R.string.common_no_search_result));
            return;
        }
        if (this.f64944w.m73822o0() == null) {
            this.f64934m.setText("没有笔记文件夹,新建一个吧");
            return;
        }
        if (this.f64944w.m73756H0()) {
            this.f64934m.setText("还没有任何笔记哦");
            return;
        }
        if (TextUtils.equals(this.f64944w.m73822o0().getCid(), "-2")) {
            this.f64934m.setText("草稿箱空空如也");
            return;
        }
        String string = getString(C8207R.string.note_nonoteandwrite);
        int iIndexOf = string.indexOf("写一条");
        if (iIndexOf < 0) {
            this.f64934m.setText(string);
            return;
        }
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new C18040e1(), iIndexOf, iIndexOf + 3, 33);
        this.f64934m.setText(spannableString);
        this.f64934m.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gb */
    public void m70714Gb() {
        if (this.f64944w.m73763K0()) {
            this.f64925M.postDelayed(new RunnableC18048h0(), 500L);
        } else {
            this.f64925M.postDelayed(new RunnableC18042f0(), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Hb */
    public void m70716Hb() {
        if (!this.f64944w.m73763K0()) {
            if (this.f64944w.m73758I0()) {
                this.f64913A.setTextColor(-16737793);
                this.f64913A.setClickable(true);
            }
            this.f64932k.setVisibility(8);
            return;
        }
        if (this.f64944w.m73772N0() || this.f64944w.m73756H0() || this.f64944w.m73822o0() != null) {
            this.f64933l.setVisibility(8);
        } else {
            this.f64933l.setVisibility(0);
        }
        if (this.f64944w.m73758I0()) {
            this.f64913A.setTextColor(-10066330);
            this.f64913A.setClickable(false);
        }
        this.f64932k.setVisibility(0);
    }

    /* renamed from: Ja */
    private void m70720Ja() {
        this.f64947z.setVisibility(0);
        if (this.f64944w.m73756H0() || this.f64944w.m73772N0()) {
            this.f64947z.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            this.f64947z.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
        }
    }

    /* renamed from: Ka */
    private void m70722Ka() {
        this.f64913A.setVisibility(8);
        if (!this.f64944w.m73756H0() && !this.f64944w.m73772N0()) {
            this.f64913A.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
            this.f64913A.setVisibility(0);
        }
        if (this.f64944w.m73758I0()) {
            this.f64914B.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_draft_title_icon, 0, 0, 0);
            this.f64913A.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f64947z.setVisibility(8);
            this.f64913A.setVisibility(0);
            this.f64913A.setText(C8207R.string.common_clear);
            C35167g.m139728K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kb */
    public void m70723Kb(String cid, boolean needReload) {
        this.f64944w.m73782R1(cid).observe(this, new C18068q0(needReload));
    }

    /* renamed from: La */
    private void m70725La() {
        this.f64914B.setCompoundDrawablesWithIntrinsicBounds(this.f64944w.m73739B0(), 0, 0, 0);
    }

    /* renamed from: Ma */
    private void m70727Ma() {
        this.f64914B.setText(this.f64944w.m73736A0());
    }

    /* renamed from: Na */
    private void m70729Na() {
        this.f64915C.setVisibility(this.f64944w.m73748E0() ? 0 : 8);
        this.f64945x.setVisibility(this.f64944w.m73772N0() ? 8 : 0);
        this.f64940s.setVisibility(8);
        this.f64941t.setVisibility(8);
        m70795Ha();
        m70720Ja();
        m70722Ka();
        m70727Ma();
        m70725La();
        m70711Fa();
        m70709Ea();
        m70713Ga();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m70732Pa() {
        if (this.f64944w.m73772N0() && TextUtils.isEmpty(this.f64944w.m73810h0())) {
            InterfaceC18052i1 interfaceC18052i1 = this.f64921I;
            if (interfaceC18052i1 != null) {
                interfaceC18052i1.mo70839e(!this.f64944w.m73763K0());
                return;
            }
            return;
        }
        if (this.f64944w.m73766L0()) {
            return;
        }
        if (this.f64944w.m73763K0()) {
            this.f64929h.setVisibility(0);
        }
        try {
            this.f64944w.m73783S0().observe(getViewLifecycleOwner(), new C18039e0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ra */
    private void m70735Ra() {
        if (this.f64944w.m73775O0()) {
            C6518a.m23606k(getActivity(), "请选择要移动的笔记或文件夹").m23623s();
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("selNoteBookList", this.f64944w.m73838x0());
        NoteListViewModel noteListViewModel = this.f64944w;
        intent.putExtra("selNoteList", noteListViewModel.m73771N(noteListViewModel.m73836w0()));
        intent.putExtra("isSearchMove", this.f27009e);
        startActivityForResult(intent, 662);
    }

    /* renamed from: Sa */
    public static NoteListResultFragment m70737Sa(Bundle args) {
        NoteListResultFragment noteListResultFragment = new NoteListResultFragment();
        noteListResultFragment.setArguments(args);
        return noteListResultFragment;
    }

    /* renamed from: Ta */
    private void m70739Ta() {
        try {
            this.f64944w.m73828r0().observe(getViewLifecycleOwner(), new C18045g0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ya */
    public static void m70746Ya(Context context, NoteBook noteBook) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("noteBook", noteBook);
        C8107h.m31046a(context, NoteListResultFragment.class, bundle);
    }

    /* renamed from: Za */
    public static void m70748Za(Context context, NoteBook noteBook, int notebookType, String classId, String courseId) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("noteBook", noteBook);
        bundle.putInt("notebookType", notebookType);
        bundle.putString("classId", classId);
        bundle.putString("courseId", courseId);
        C8107h.m31046a(context, NoteListResultFragment.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m70756fb() {
        this.f64944w.m73797Z0();
    }

    /* renamed from: gb */
    private void m70758gb() {
        this.f64919G.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m70760hb() {
        if (this.f64944w.m73763K0()) {
            this.f64940s.setVisibility(8);
            this.f64941t.setVisibility(8);
        } else {
            this.f64940s.setVisibility(0);
            this.f64941t.setVisibility(0);
        }
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f64945x = cToolbar;
        this.f64914B = cToolbar.getTitleView();
        this.f64946y = this.f64945x.getLeftAction();
        this.f64947z = this.f64945x.getRightAction();
        this.f64913A = this.f64945x.getRightAction2();
        this.f64915C = view.findViewById(C8207R.id.edit_container);
        this.f64916D = view.findViewById(C8207R.id.rl_delete);
        this.f64917E = view.findViewById(C8207R.id.rl_move);
        this.f64918F = view.findViewById(C8207R.id.rl_Share);
        this.f64919G = view.findViewById(C8207R.id.rl_subject);
        this.f64920H = view.findViewById(C8207R.id.subCover);
        this.f64930i = (SwipeListView) view.findViewById(C8207R.id.lvTopic);
        this.f64937p = view.findViewById(C8207R.id.rl_updateHeader);
        this.f64938q = (ImageView) view.findViewById(C8207R.id.ivImage);
        this.f64939r = (TextView) view.findViewById(C8207R.id.tv_Notice);
        this.f64929h = view.findViewById(C8207R.id.viewLoading);
        this.f64932k = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f64933l = view.findViewById(C8207R.id.tv_no_data_arrow);
        this.f64934m = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f64940s = this.f64936o.findViewById(C8207R.id.container);
        this.f64941t = this.f64924L.findViewById(C8207R.id.rl_new_heji);
        this.f64945x.setOnActionClickListener(this.f64927O);
        this.f64936o.setOnClickListener(this);
        this.f64945x.setOnClickListener(this);
        this.f64917E.setOnClickListener(this);
        this.f64916D.setOnClickListener(this);
        this.f64918F.setOnClickListener(this);
        this.f64919G.setOnClickListener(this);
        this.f64937p.setOnClickListener(this);
        this.f64924L.setOnClickListener(this);
        m70768ob();
    }

    /* renamed from: jb */
    private void m70762jb(NoteBook selNoteBook) {
        NoteListViewModel noteListViewModel = this.f64944w;
        if (noteListViewModel == null) {
            return;
        }
        noteListViewModel.m73813i1(selNoteBook).observe(this, new C18030b0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mb */
    public void m70765mb() {
        NoteListViewModel noteListViewModel = this.f64944w;
        if (noteListViewModel == null) {
            return;
        }
        if (noteListViewModel.m73756H0()) {
            this.f64915C.setVisibility(8);
        } else if (this.f64944w.m73775O0()) {
            this.f64915C.setVisibility(8);
        } else {
            this.f64915C.setVisibility(0);
            m70758gb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDataSetChanged() {
        this.f64931j.notifyDataSetChanged();
    }

    /* renamed from: ob */
    private void m70768ob() {
        this.f64930i.setOnItemLongClickListener(new C18032c());
        this.f64930i.setOnRefreshListener(new C18035d());
        this.f64930i.setOnItemClickListener(new C18038e());
        this.f64930i.setOnScrollListener(new C18041f());
    }

    /* renamed from: qb */
    private void m70771qb() {
        if (this.f64944w.m73775O0()) {
            return;
        }
        if (this.f64944w.m73842z0() > 20) {
            C6518a.m23606k(getActivity(), "一次最多可转发20条笔记").m23623s();
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        C13449m.m51820J(getActivity(), 1, sourceData, this.f64944w.m73832t0());
    }

    /* renamed from: rb */
    private void m70773rb(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        this.f64944w.m73816k0(mNote.getCid()).observe(this, new C18084y0(mNote));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m70776ta(NoteBook noteBook) {
        this.f64930i.m107220N();
        this.f64944w.m73776P(noteBook).observe(this, new C18066p0(noteBook));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tb */
    public void m70777tb() {
        new CustomerDialog(getActivity()).m24883z(C8207R.string.note_draft_clear_notice).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.comment_clear, new DialogInterfaceOnClickListenerC18031b1()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m70779ua() {
        this.f64929h.setVisibility(0);
        this.f64944w.m73750F().observe(this, new C18037d1());
    }

    /* renamed from: wa */
    private void m70783wa(NoteBook noteBook) {
        Intent intent = new Intent(getContext(), (Class<?>) CreateNoteHeJiActivity.class);
        intent.putExtra("noteBook", noteBook);
        startActivityForResult(intent, 636);
    }

    /* renamed from: za */
    private DataHolder m70788za() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(this.f64944w.m73794Y()).m31238j(true);
    }

    /* renamed from: Ab */
    public final void m70789Ab() {
        this.f64939r.setText("正在同步......");
        this.f64939r.setTextColor(getResources().getColor(C8207R.color.gray_868686));
        this.f64938q.setImageResource(C8207R.drawable.note_update_anim);
        AnimationDrawable animationDrawable = (AnimationDrawable) this.f64938q.getDrawable();
        this.f64942u = animationDrawable;
        animationDrawable.start();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: B4 */
    public void mo69635B4(final Note note) {
        String string = getString(C8207R.string.note_deletenoteinfo);
        if (note.getEditStatus() == 5) {
            string = getString(C8207R.string.note_draft_deletenoteinfo);
        }
        new CustomerDialog(getActivity()).m24858C(string).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC18072s0(note)).show();
    }

    /* renamed from: Bb */
    public final void m70790Bb() {
        AnimationDrawable animationDrawable = this.f64942u;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        this.f64938q.setImageResource(C8207R.drawable.icon_note_updating);
    }

    /* renamed from: Ca */
    public final void m70791Ca() {
        if (this.f64944w.m73822o0() == null) {
            C6335d.m22919d().m23008u().mo22909i("ShareRange", "-----gotoShareRange----noteListViewModel.getNoteBook() == null---");
        } else {
            NoteListViewModel noteListViewModel = this.f64944w;
            noteListViewModel.m73819m0(noteListViewModel.m73822o0().getPcid()).observe(this, new C18036d0());
        }
    }

    /* renamed from: Da */
    public final void m70792Da(Note mNote) {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra("editMode", true);
        intent.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(mNote).m31238j(true).m31237g());
        String extension = mNote.getExtension();
        String strOptString = null;
        try {
            if (!TextUtils.isEmpty(extension)) {
                JSONObject jSONObject = new JSONObject(extension);
                String strOptString2 = jSONObject.optString("receiveParams");
                String strOptString3 = jSONObject.optString("ccParams");
                intent.putExtra("sends", strOptString2);
                intent.putExtra("toccs", strOptString3);
                strOptString = jSONObject.optString("summaryUuid");
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        intent.putExtra("summary_uuid", strOptString);
        intent.putExtra("noteBookCid", mNote.getNotebookCid());
        intent.putExtra(C10883e.f36843a, C10883e.f36870n0);
        startActivityForResult(intent, 65288);
    }

    /* renamed from: Eb */
    public final void m70793Eb() {
        if (this.f64944w.m73756H0() || this.f27010f != null) {
            return;
        }
        try {
            this.f64944w.m73767L1().observe(getViewLifecycleOwner(), new C18070r0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: F3 */
    public void mo69637F3() {
        this.f64930i.m107219M();
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: F4 */
    public void mo69638F4(Note note, View view) {
        m70805db(note, (NewNoteItem) view);
    }

    /* renamed from: Fb */
    public final void m70794Fb(boolean isReload) {
        if (this.f64944w.m73758I0() || this.f64944w.m73769M0() || this.f64944w.m73761J0()) {
            if (isReload) {
                m70732Pa();
            }
        } else {
            String cid = this.f64944w.m73822o0() == null ? "" : this.f64944w.m73822o0().getCid();
            try {
                this.f64944w.m73819m0(cid).observe(getViewLifecycleOwner(), new C18058l0(isReload, cid));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: H6 */
    public void mo69640H6(Note note) {
        this.f64930i.m107220N();
        this.f64944w.m73762J1(note).observe(this, new C18062n0(note));
    }

    /* renamed from: Ha */
    public final void m70795Ha() {
        if (this.f27010f == null && !this.f64944w.m73756H0() && this.f64944w.m73822o0() == null && this.f64944w.m73779Q0()) {
            C6335d.m22919d().mo22935D("isOnSync..");
            m70801Va();
        } else {
            try {
                this.f64944w.m73830s0().observe(getViewLifecycleOwner(), new C18046g1());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Ib */
    public void m70796Ib() {
        int iM73833u0 = this.f64944w.m73833u0();
        if (iM73833u0 < 0) {
            return;
        }
        if (this.f64922J == null || this.f64944w.m73840y0() > 0) {
            m31677k9(this.f64947z, iM73833u0);
        } else {
            ActionView actionView = this.f64947z;
            if (actionView != null) {
                if (this.f64923K != null) {
                    m31677k9(actionView, iM73833u0);
                } else if (iM73833u0 == 0) {
                    actionView.setTextColor(Color.parseColor("#999999"));
                    this.f64947z.setText(getString(C8207R.string.login_regist_next));
                    this.f64947z.setClickable(false);
                } else {
                    actionView.setTextColor(Color.parseColor("#0099ff"));
                    this.f64947z.setText(getString(C8207R.string.login_regist_next) + "(" + iM73833u0 + ")");
                    this.f64947z.setClickable(true);
                }
            }
        }
        m70765mb();
    }

    /* renamed from: Jb */
    public final void m70797Jb(String cid, boolean needReload) {
        this.f64944w.m73780Q1(cid).observe(this, new C18080w0(needReload));
    }

    /* renamed from: Oa */
    public boolean m70798Oa() {
        NoteListViewModel noteListViewModel = this.f64944w;
        if (noteListViewModel == null) {
            return false;
        }
        return noteListViewModel.m73745D0();
    }

    /* renamed from: Qa */
    public void m70799Qa() {
        this.f64944w.m73791W0();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: S2 */
    public void mo69650S2(NoteBook noteBook) {
        this.f64930i.m107220N();
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("selNoteBook", noteBook);
        startActivityForResult(intent, 662);
    }

    /* renamed from: Ua */
    public final void m70800Ua(Note note) {
        if (note == null) {
            return;
        }
        C17267s.m66914h(getActivity(), 1, new Gson().m107913D(C13449m.m51837a(getActivity(), note, AccountManager.m97946E().m97969F())));
    }

    /* renamed from: Wa */
    public final void m70802Wa(Bundle args, int requestCode, Fragment mFragment) {
        if (args == null) {
            args = new Bundle();
        }
        KeyEventDispatcher.Component activity = getActivity();
        if (activity == null) {
            return;
        }
        if (!(activity instanceof InterfaceC2923f) || !(activity instanceof InterfaceC2922e)) {
            C6335d.m22919d().m23008u().mo22909i(f64901R, "toNoteListResultActivity...");
            C8107h.m31050e(this, mFragment.getClass(), args, requestCode);
            return;
        }
        HubFragment hubFragmentMo4108a1 = ((InterfaceC2923f) activity).mo4108a1();
        if (hubFragmentMo4108a1 == null) {
            C6335d.m22919d().m23008u().mo22909i(f64901R, "---hubFragment == null...");
            C8107h.m31050e(this, mFragment.getClass(), args, requestCode);
        } else {
            C6335d.m22919d().m23008u().mo22909i(f64901R, "toNoteListResultFragment...");
            hubFragmentMo4108a1.m22179j9(mFragment);
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: X4 */
    public void mo69655X4(Note note) {
        this.f64930i.m107220N();
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("selNote", C32825f.m133578j().m133584b(note));
        startActivityForResult(intent, 662);
    }

    /* renamed from: ab */
    public final void m70803ab(final Note note, final NewNoteItem newNoteItem, NoteBook noteBook) {
        FragmentActivity activity;
        int i11;
        NewNoteItem newNoteItem2;
        if (note == null) {
            return;
        }
        newNoteItem.f68505C.setVisibility(0);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C8207R.layout.pw_toolbar_3_3, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getActivity().getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C18069r(newNoteItem));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn0_0);
        button.setVisibility(0);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.line0_0);
        viewFindViewById.setVisibility(0);
        button.setText(getActivity().getString(C8207R.string.forward_copy));
        button.setOnClickListener(new ViewOnClickListenerC18071s(popupWindow, note));
        Button button2 = (Button) viewInflate.findViewById(C8207R.id.btn0);
        if (note.getTop() == 1) {
            activity = getActivity();
            i11 = C8207R.string.grouplist_Unpin;
        } else {
            activity = getActivity();
            i11 = C8207R.string.grouplist_Top;
        }
        button2.setText(activity.getString(i11));
        button2.setOnClickListener(new ViewOnClickListenerC18073t(popupWindow, note));
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.line0);
        View viewFindViewById3 = viewInflate.findViewById(C8207R.id.line1);
        View viewFindViewById4 = viewInflate.findViewById(C8207R.id.line2);
        Button button3 = (Button) viewInflate.findViewById(C8207R.id.btn1);
        button3.setText(getString(C8207R.string.common_move));
        button3.setOnClickListener(new ViewOnClickListenerC18075u(popupWindow, note));
        Button button4 = (Button) viewInflate.findViewById(C8207R.id.btn2);
        button4.setText(getString(C25727R.string.common_delete));
        button4.setOnClickListener(new ViewOnClickListenerC18079w(popupWindow, note));
        Button button5 = (Button) viewInflate.findViewById(C8207R.id.btn3);
        button5.setText(getString(C8207R.string.pcenter_notice_daiban));
        button5.setOnClickListener(new ViewOnClickListenerC18081x(popupWindow, note));
        View viewFindViewById5 = viewInflate.findViewById(C8207R.id.line3);
        Button button6 = (Button) viewInflate.findViewById(C8207R.id.btn4);
        button6.setText(getString(C8207R.string.common_batch_edit));
        button6.setOnClickListener(new ViewOnClickListenerC18083y(popupWindow));
        button2.setVisibility(0);
        button3.setVisibility(0);
        button4.setVisibility(0);
        viewFindViewById2.setVisibility(0);
        viewFindViewById3.setVisibility(0);
        button5.setVisibility(8);
        viewFindViewById4.setVisibility(8);
        viewFindViewById5.setVisibility(0);
        button6.setVisibility(0);
        if (note.getEditStatus() == 5) {
            button2.setVisibility(8);
            button3.setVisibility(8);
            viewFindViewById2.setVisibility(8);
            viewFindViewById3.setVisibility(8);
            button5.setVisibility(8);
            viewFindViewById4.setVisibility(8);
            button.setVisibility(8);
            viewFindViewById.setVisibility(8);
            viewFindViewById5.setVisibility(8);
            button6.setVisibility(8);
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        popupWindow.setTouchInterceptor(new ViewOnTouchListenerC18085z(measuredWidth, measuredHeight, popupWindow));
        Rect rect = new Rect();
        if (newNoteItem.getVisibility() == 0) {
            newNoteItem2 = newNoteItem;
            newNoteItem2.getGlobalVisibleRect(rect);
        } else {
            newNoteItem2 = newNoteItem;
        }
        int i12 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (i12 < iM23592a) {
            i12 = iM23592a;
        }
        popupWindow.showAtLocation(newNoteItem2, 48, 0, i12);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: cb */
    public final void m70804cb(NoteBook noteBook) {
        if (this.f64928P || noteBook == null) {
            return;
        }
        if (noteBook.getIsPraise() == 0) {
            noteBook.setIsPraise(1);
            noteBook.setPraiseCount(noteBook.getPraiseCount() + 1);
            noteBook.addS_praisecount(1);
            this.f64928P = true;
            try {
                this.f64944w.m73735A(noteBook).observe(getViewLifecycleOwner(), new C18074t0());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            noteBook.setIsPraise(0);
            if (noteBook.getPraiseCount() > 0) {
                noteBook.setPraiseCount(noteBook.getPraiseCount() - 1);
                noteBook.delS_praisecount(1);
            }
            try {
                this.f64944w.m73744D(noteBook).observe(getViewLifecycleOwner(), new C18076u0());
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        C18578y0 c18578y0 = this.f64931j;
        if (c18578y0 != null) {
            c18578y0.notifyDataSetChanged();
        }
    }

    /* renamed from: db */
    public final void m70805db(Note note, NewNoteItem newNoteItem) {
        NoteListViewModel noteListViewModel = this.f64944w;
        if (noteListViewModel == null) {
            return;
        }
        noteListViewModel.m73819m0(note.getNotebookCid()).observe(this, new C18067q(note, newNoteItem));
    }

    /* renamed from: eb */
    public final void m70806eb(NoteBook noteBook, NoteBookHeJiItem newHeJiItem) {
        if (noteBook == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C8207R.layout.pw_toolbar_3_3, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getActivity().getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C18044g());
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn0_0);
        button.setVisibility(0);
        viewInflate.findViewById(C8207R.id.line0_0).setVisibility(0);
        button.setText(getActivity().getString(C8207R.string.forward_copy));
        button.setOnClickListener(new ViewOnClickListenerC18047h(popupWindow, noteBook));
        Button button2 = (Button) viewInflate.findViewById(C8207R.id.btn0);
        button2.setOnClickListener(new ViewOnClickListenerC18050i(popupWindow));
        View viewFindViewById = viewInflate.findViewById(C8207R.id.line0);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.line1);
        View viewFindViewById3 = viewInflate.findViewById(C8207R.id.line2);
        Button button3 = (Button) viewInflate.findViewById(C8207R.id.btn1);
        button3.setText(getString(C8207R.string.common_move));
        button3.setOnClickListener(new ViewOnClickListenerC18053j(popupWindow, noteBook));
        button2.setVisibility(8);
        button3.setVisibility(0);
        viewFindViewById.setVisibility(8);
        Button button4 = (Button) viewInflate.findViewById(C8207R.id.btn2);
        button4.setText(getString(C25727R.string.common_delete));
        button4.setOnClickListener(new ViewOnClickListenerC18057l(popupWindow, noteBook));
        button4.setVisibility(0);
        viewFindViewById2.setVisibility(0);
        Button button5 = (Button) viewInflate.findViewById(C8207R.id.btn3);
        button5.setText(getString(C8207R.string.pcenter_notice_daiban));
        button5.setOnClickListener(new ViewOnClickListenerC18059m(popupWindow));
        button5.setVisibility(8);
        viewFindViewById3.setVisibility(8);
        View viewFindViewById4 = viewInflate.findViewById(C8207R.id.line3);
        Button button6 = (Button) viewInflate.findViewById(C8207R.id.btn4);
        button6.setText(getString(C8207R.string.common_batch_edit));
        button6.setOnClickListener(new ViewOnClickListenerC18061n(popupWindow));
        viewFindViewById4.setVisibility(0);
        button6.setVisibility(0);
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        popupWindow.setTouchInterceptor(new ViewOnTouchListenerC18063o(measuredWidth, measuredHeight, popupWindow));
        Rect rect = new Rect();
        if (newHeJiItem.getVisibility() == 0) {
            newHeJiItem.getGlobalVisibleRect(rect);
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(newHeJiItem, 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (this.f64944w.m73756H0()) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            getActivity().setResult(12, intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0) {
            return true;
        }
        m70808ja();
        return false;
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: j0 */
    public void mo69667j0(NoteInfo noteInfo) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", noteInfo.getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
        intent.putExtra("createrPuId", noteInfo.getCreaterPuid());
        intent.putExtra("createrId", noteInfo.getCreaterId());
        intent.putExtra("notebookCid", noteInfo.getNotebookCid());
        intent.putExtra("notebookName", noteInfo.getNotebookName());
        intent.putExtra("isScrollToReply", true);
        intent.putExtra("canClickTitle", true);
        getActivity().startActivity(intent);
    }

    /* renamed from: ja */
    public void m70808ja() {
        Intent intent = new Intent();
        intent.putExtra("_note_data_holder_id", m70701Aa().m31237g());
        getActivity().setResult(0, intent);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: k2 */
    public void mo69669k2(NoteBook noteBook) {
        this.f64930i.m107220N();
        this.f64944w.m73764K1(noteBook).observe(this, new C18060m0(noteBook));
    }

    /* renamed from: ka */
    public final void m70809ka() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("pNoteBook", this.f64944w.m73822o0());
        C8107h.m31050e(this, NoteBatchEditFragment.class, bundle, 678);
    }

    /* renamed from: kb */
    public final void m70810kb(Note selNote) {
        NoteListViewModel noteListViewModel = this.f64944w;
        if (noteListViewModel == null) {
            return;
        }
        noteListViewModel.m73815j1(selNote).observe(this, new C18027a0());
    }

    /* renamed from: la */
    public void m70811la(Context context) {
        this.f64944w.m73790W().observe(this, new C18049h1(context));
    }

    /* renamed from: lb */
    public void m70812lb(boolean batchEdit) {
        NoteListViewModel noteListViewModel = this.f64944w;
        if (noteListViewModel == null || batchEdit == noteListViewModel.m73745D0()) {
            return;
        }
        if (!batchEdit) {
            this.f64944w.m73814j0().clear();
            m70765mb();
        }
        this.f64944w.m73817k1(batchEdit);
        C18578y0 c18578y0 = this.f64931j;
        if (c18578y0 != null) {
            c18578y0.m73018c(batchEdit);
            this.f64931j.notifyDataSetChanged();
        }
    }

    /* renamed from: ma */
    public final void m70813ma(boolean isOnkeyCreate) {
        if (this.f64944w.m73822o0() == null) {
            C32825f.m133578j().m133591i(getContext().getApplicationContext(), "").observe(this, new C18086z0(isOnkeyCreate));
            return;
        }
        NoteBook noteBookM73822o0 = this.f64944w.m73822o0();
        Intent intent = new Intent(getContext(), (Class<?>) CreateNoteHeJiActivity.class);
        if (isOnkeyCreate) {
            intent.putExtra("_note_data_holder_id", m70701Aa().m31237g());
        }
        intent.putExtra("pNoteBook", noteBookM73822o0);
        startActivityForResult(intent, 636);
    }

    /* renamed from: na */
    public void m70814na() {
        if (!C33960f.m137134j(1000L) && C16758f.m64957a(getContext(), false)) {
            C7685b.m29117f(getContext()).m29130d(getActivity(), new C18051i0());
        }
    }

    /* renamed from: nb */
    public void m70815nb(String keyword) {
        this.f27011g = keyword;
    }

    /* renamed from: oa */
    public void m70816oa() {
        NoteBookEditActivity.m69960T4(this, null, this.f64944w.m73822o0(), 636);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, final int resultCode, Intent data) {
        if (requestCode == 662 && resultCode == -1) {
            this.f64930i.m107220N();
            C6518a.m23606k(getContext(), "移动成功").m23623s();
            m70732Pa();
            return;
        }
        if (requestCode == 588 || requestCode == 688 || requestCode == 689) {
            if (resultCode == -1) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            } else if (resultCode == 3) {
                if (this.f27009e || this.f64944w.m73822o0() != null) {
                    getActivity().setResult(resultCode);
                    getActivity().finish();
                    return;
                }
            } else if (data != null) {
                this.f64944w.m73738B(data.getStringExtra("_note_data_holder_id")).observe(this, new C18056k0());
                return;
            }
        } else if (requestCode == 636) {
            if (resultCode == -1) {
                m70794Fb(true);
                return;
            }
        } else {
            if (requestCode == 62226) {
                return;
            }
            if (requestCode == 678) {
                if (resultCode == -1) {
                    m70732Pa();
                    return;
                }
            } else {
                if (requestCode == 679) {
                    m70732Pa();
                    return;
                }
                if (requestCode != 680) {
                    if (requestCode == 65288) {
                        if (resultCode == -1) {
                            m70732Pa();
                            return;
                        }
                    } else if (requestCode == 65289) {
                        if (resultCode == -1 && data != null) {
                            NoteBook noteBook = (NoteBook) data.getParcelableExtra("hejiNoteBook");
                            if (noteBook != null) {
                                this.f64944w.m73778P1(noteBook);
                                return;
                            }
                            return;
                        }
                    } else if (requestCode == 65314 && resultCode == -1) {
                        getActivity().setResult(-1, data);
                        getActivity().finish();
                        return;
                    }
                }
            }
        }
        m70756fb();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSyncFinish(C32617o noteSyncFinishEvent) {
        if (this.f64930i.m107122f()) {
            this.f64930i.m107125i();
        }
        m70790Bb();
        if (noteSyncFinishEvent.m132588d()) {
            this.f64939r.setText("同步完成");
            this.f64939r.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            this.f64938q.setImageResource(C8207R.drawable.icon_note_updated_blue);
            this.f64925M.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.note.ui.z0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f67371a.f64937p.setVisibility(8);
                }
            }, C23470c.f86893b);
        } else {
            this.f64939r.setText("笔记同步失败，请点击重试");
            this.f64939r.setTextColor(getResources().getColor(C8207R.color.color_ff3b30));
            this.f64938q.setImageResource(C8207R.drawable.icon_note_updated_failed);
            this.f64937p.setBackgroundColor(getResources().getColor(C8207R.color.color_11ff3b30));
        }
        this.f64937p.setClickable(true);
        if (isResumed() && noteSyncFinishEvent.m132587c()) {
            m70732Pa();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: p3 */
    public void mo69673p3(final NoteBook noteBook) {
        new CustomerDialog(getActivity()).m24858C(noteBook.getNumCount() == 0 ? getString(C8207R.string.notebook_without_note_delete_notice) : String.format(getString(C8207R.string.note_notedeleteinfo), Integer.valueOf(noteBook.getNumCount()))).m24864I(getString(C8207R.string.something_xuexitong_cancle), null).m24869N(getString(C8207R.string.something_xuexitong_delete), new DialogInterfaceOnClickListenerC18064o0(noteBook)).show();
    }

    /* renamed from: pa */
    public final void m70817pa(String templateType) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSaveDraft", true);
        bundle.putBoolean("isShowSaveDraftPmt", true);
        bundle.putString("templateType", templateType);
        C8107h.m31046a(getContext(), CreateNoteEditorFragment.class, bundle);
    }

    /* renamed from: pb */
    public void m70818pb(InterfaceC18052i1 onSearchDataListener) {
        this.f64921I = onSearchDataListener;
    }

    /* renamed from: qa */
    public final void m70819qa() {
        if (this.f64944w.m73742C0()) {
            C6518a.m23606k(getActivity(), "暂不支持").m23623s();
        } else {
            C21572l.m85065c(getActivity(), this.f64944w.m73838x0(), this.f64944w.m73836w0());
        }
    }

    /* renamed from: ra */
    public final void m70820ra() {
        if (this.f64944w.m73763K0()) {
            C21572l.m85064b(getActivity(), this.f64944w.m73822o0());
        } else {
            C21572l.m85065c(getActivity(), this.f64944w.m73796Z(), this.f64944w.m73792X());
        }
    }

    /* renamed from: sa */
    public final void m70821sa(Note note) {
        this.f64930i.m107220N();
        this.f64944w.m73774O(note).observe(this, new C18078v0(note));
    }

    /* renamed from: sb */
    public final void m70822sb() {
        if (this.f64944w == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24879v("脚本版本号:" + this.f64944w.m73800b0());
        customerDialog.m24867L(C8207R.string.f26861ok, null);
        customerDialog.show();
    }

    /* renamed from: ub */
    public final void m70823ub() {
        if (this.f64944w == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24879v("脚本版本号:" + this.f64944w.m73808g0());
        customerDialog.m24867L(C8207R.string.f26861ok, null);
        customerDialog.show();
    }

    /* renamed from: vb */
    public final void m70824vb(Note note) {
        CustomerDialog customerDialog = this.f64943v;
        if (customerDialog != null && customerDialog.isShowing()) {
            this.f64943v.dismiss();
        }
        CustomerDialog customerDialog2 = new CustomerDialog(getActivity());
        this.f64943v = customerDialog2;
        customerDialog2.m24858C("你有一篇未完成的笔记已保存至草稿箱，是否继续编辑？");
        this.f64943v.m24864I("暂不编辑", null).m24869N("继续编辑", new DialogInterfaceOnClickListenerC18034c1(note));
        this.f64943v.show();
    }

    /* renamed from: wb */
    public void m70825wb() {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.note_batch_edit_delete_notice)).m24864I(getString(C8207R.string.cancel), null).m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC18028a1()).show();
    }

    /* renamed from: ya */
    public final void m70827ya(NoteBook book) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(10);
        sourceData.setNoteBook(book);
        C13449m.m51823M(getActivity(), sourceData);
    }

    /* renamed from: yb */
    public void m70828yb(View v11) {
        PopupWindow popupWindowM74730h;
        C18983g0 c18983g0 = new C18983g0();
        c18983g0.m74736n(new C18033c0());
        boolean z11 = !this.f64944w.m73763K0();
        if (this.f64944w.m73822o0() == null) {
            popupWindowM74730h = c18983g0.m74728f(getActivity(), z11);
        } else {
            boolean z12 = TextUtils.isEmpty(this.f64944w.m73822o0().getPcid()) && !TextUtils.equals(this.f64944w.m73822o0().getPcid(), "-1");
            popupWindowM74730h = this.f64944w.m73822o0().getOpenedState() == 2 ? c18983g0.m74730h(getActivity(), true, true, z12, this.f64944w.m73822o0(), z11) : c18983g0.m74730h(getActivity(), true, true, z12, this.f64944w.m73822o0(), z11);
        }
        popupWindowM74730h.showAsDropDown(v11, (int) C6514d.m23592a(getContext(), 7.0f), (int) C6514d.m23592a(getContext(), 1.0f), 8388693);
        C6778g.m24682d().m24684b(popupWindowM74730h);
    }

    /* renamed from: Ia */
    private void m70718Ia() {
        NoteBook noteBook;
        Bundle arguments = getArguments();
        if (arguments != null) {
            noteBook = (NoteBook) arguments.getParcelable("noteBook");
            int i11 = arguments.getInt(C10883e.f36843a);
            boolean z11 = arguments.getBoolean("choiceModel", false);
            int i12 = arguments.getInt("limitCount", 0);
            boolean z12 = arguments.getBoolean("onlyCanSelectOne", false);
            boolean z13 = arguments.getBoolean("canSelectOperateNote", true);
            boolean z14 = arguments.getBoolean("canSelectHeJiNote", true);
            int i13 = arguments.getInt("notebookType", 0);
            this.f64922J = (NoteBook) arguments.getParcelable("hejiNoteBook");
            this.f64923K = (NoteBook) arguments.getParcelable("hejiChildNoteBook");
            String string = arguments.getString("classId");
            String string2 = arguments.getString("courseId");
            this.f64944w.m73831s1(arguments.getString("_note_data_holder_id"));
            this.f64944w.m73825p1(string);
            this.f64944w.m73827q1(string2);
            this.f64944w.m73740B1(i13);
            this.f64944w.m73823o1(z11);
            this.f64944w.m73837w1(i12);
            this.f64944w.m73818l1(z14);
            this.f64944w.m73820m1(z13);
            this.f64944w.m73829r1(i11);
            this.f64944w.m73749E1(this.f27009e);
            if (this.f27009e && !TextUtils.isEmpty(this.f27011g)) {
                this.f64944w.m73834u1(this.f27011g);
            }
            this.f64944w.m73746D1(z12);
        } else {
            noteBook = null;
        }
        this.f64944w.m73843z1(noteBook);
        m70794Fb(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Xa */
    public static void m70744Xa(Activity activity, String noteBookCid) {
        if (TextUtils.isEmpty(noteBookCid)) {
            return;
        }
        C32825f.m133578j().m133594m(activity.getApplicationContext(), noteBookCid).observe((LifecycleOwner) activity, new C18055k(activity));
    }

    /* renamed from: bb */
    private void m70751bb(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.isPraiseing()) {
            return;
        }
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(getActivity(), noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(getActivity(), noteInfo.getCid());
        }
        if (noteInfo.getIsPraise() == 0) {
            noteInfo.setIsPraise(1);
            noteInfo.setPraise_count(noteInfo.getPraise_count() + 1);
            noteInfo.addS_praisecount(1);
        } else {
            noteInfo.setIsPraise(0);
            noteInfo.setPraise_count(noteInfo.getPraise_count() - 1);
            noteInfo.delS_praisecount(1);
        }
        this.f64931j.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(getActivity());
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this, strM86830Q, new C18082x0(noteInfo));
    }

    /* renamed from: va */
    private void m70781va() {
        m70825wb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xb */
    public void m70785xb(Note note) {
        if (note.getEditStatus() != 0) {
            m70797Jb(note.getCid(), false);
        }
        if (this.f27009e) {
            Intent intent = new Intent(getActivity(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", note.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
            if (this.f64944w.m73822o0() != null) {
                intent.putExtra("notebookCid", this.f64944w.m73822o0().getCid());
                intent.putExtra("notebookName", this.f64944w.m73822o0().getName());
            }
            intent.putExtra("canClickTitle", true);
            startActivity(intent);
            return;
        }
        Intent intent2 = new Intent(getActivity(), (Class<?>) ShowNoteHeJiActivity.class);
        intent2.putExtra("noteId", note.getCid());
        intent2.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
        NoteBook noteBookM73822o0 = this.f64944w.m73822o0();
        if (noteBookM73822o0 != null) {
            intent2.putExtra("notebookCid", noteBookM73822o0.getCid());
            intent2.putExtra("notebookName", noteBookM73822o0.getName());
        } else {
            intent2.putExtra("notebookCid", "");
            intent2.putExtra("notebookName", "根目录");
        }
        intent2.putExtra("pNoteBook", noteBookM73822o0);
        intent2.putExtra("_note_heji_data_holder_id", m70788za().m31237g());
        intent2.putExtra("canClickTitle", true);
        startActivity(intent2);
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: B1 */
    public void mo69634B1(NoteInfo noteInfo) {
        m70751bb(noteInfo);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a, com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem.InterfaceC18787c
    /* renamed from: J */
    public void mo69642J(NoteBook noteBook) {
        m70762jb(noteBook);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        NoteListViewModel noteListViewModel = this.f64944w;
        if (noteListViewModel == null) {
            return;
        }
        noteListViewModel.m73834u1(keyword);
        if (TextUtils.equals(keyword, "richtexteditor_version")) {
            m70823ub();
            return;
        }
        if (TextUtils.equals(keyword, "##cpeditor")) {
            m70822sb();
            return;
        }
        this.f64944w.clear();
        this.f64930i.setRlWaitMoreVisibility(8);
        if (!this.f64944w.m73756H0() && this.f64931j != null) {
            this.f64944w.m73755H();
            m70765mb();
        }
        notifyDataSetChanged();
        m70732Pa();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: T8 */
    public void mo69651T8(NoteBook noteBook) {
        m70827ya(noteBook);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
        NoteListViewModel noteListViewModel = this.f64944w;
        if (noteListViewModel != null) {
            noteListViewModel.m73749E1(this.f27009e);
        }
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: V1 */
    public void mo69653V1(NoteInfo note) {
        m70810kb(note);
    }

    /* renamed from: Va */
    public final void m70801Va() {
        m70789Ab();
        this.f64939r.setText("正在同步...");
        this.f64939r.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
        this.f64937p.setClickable(false);
        this.f64937p.setVisibility(0);
        this.f64937p.setBackgroundColor(getResources().getColor(C8207R.color.white));
    }

    @Override // com.chaoxing.mobile.note.InterfaceC17352g
    /* renamed from: W6 */
    public void mo67393W6(NoteBook noteBook) {
        Bundle bundle;
        Bundle arguments = getArguments();
        if (arguments == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(arguments);
        }
        if (TextUtils.equals(noteBook.getCid(), NoteListViewModel.f67886y)) {
            C32825f.m133578j().m133591i(getContext().getApplicationContext(), "").observe(this, new C18054j0(bundle));
            return;
        }
        if (TextUtils.equals(noteBook.getCid(), "-4")) {
            bundle.putParcelable("noteBook", noteBook);
            bundle.putString("_note_data_holder_id", m70701Aa().m31237g());
            m70802Wa(bundle, 688, NoteListCooperateFragment.m70656M9(bundle));
            return;
        }
        if (TextUtils.equals(noteBook.getCid(), "-3")) {
            bundle.putParcelable("noteBook", noteBook);
            m70802Wa(bundle, 680, NoteListRubbishFragment.m70878ba(bundle));
            return;
        }
        if (TextUtils.equals(noteBook.getCid(), "-2")) {
            bundle.putParcelable("noteBook", noteBook);
            m70802Wa(bundle, 680, m70737Sa(bundle));
        } else if (noteBook.getCategory() == 5) {
            Intent intent = new Intent(getContext(), (Class<?>) NoteHeJiInfoActivity.class);
            intent.putExtra("noteBook", noteBook);
            startActivityForResult(intent, 65289);
        } else {
            bundle.putParcelable("noteBook", noteBook);
            bundle.putString("_note_data_holder_id", m70701Aa().m31237g());
            m70802Wa(bundle, 588, m70737Sa(bundle));
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: Z7 */
    public void mo69656Z7(NoteBook noteBook) {
        m70804cb(noteBook);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: f9 */
    public void mo69660f9(NoteInfo noteInfo) {
        m70751bb(noteInfo);
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: g0 */
    public void mo69662g0(NoteInfo noteInfo) {
        m70773rb(noteInfo);
    }

    /* renamed from: ib */
    public List<Note> m70807ib(String kw2, NoteBook noteBook) {
        return C17373o.m67576n(getActivity()).m67586r(kw2, noteBook);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        super.mo31676j9(btnSubmit, selCount);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m70718Ia();
        m70793Eb();
        m70729Na();
        AccountManager.m97946E().m98021l(this, this.f64926N);
        m70739Ta();
        m70732Pa();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f64937p) {
            m70801Va();
            this.f64944w.m73759I1();
        } else if (v11 == this.f64917E) {
            m70735Ra();
        } else if (v11 == this.f64916D) {
            m70781va();
        } else if (v11 == this.f64918F) {
            m70771qb();
        } else if (v11 == this.f64919G) {
            m70813ma(true);
        } else if (v11 == this.f64936o) {
            m70703Ba();
        } else if (v11 == this.f64945x) {
            m70707Db();
        } else if (v11 == this.f64924L) {
            m70813ma(false);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f64944w = (NoteListViewModel) new ViewModelProvider(this).get(NoteListViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notebook_result_list, container, false);
        View viewInflate2 = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f64935n = viewInflate2;
        this.f64936o = (SearchBar) viewInflate2.findViewById(C8207R.id.searchBar);
        this.f64924L = inflater.inflate(C8207R.layout.fragment_note_heji_list_header, (ViewGroup) null);
        EventBus.getDefault().register(this);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        AccountManager.m97946E().m97972G0(this.f64926N);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Subscribe
    public void onNotifyDataSetChanged(C32625w event) {
        Note noteM132613a;
        if (!C26119y.m106919e0(getActivity()) && (noteM132613a = event.m132613a()) != null) {
            this.f64944w.m73784T(noteM132613a);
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
    }

    @Subscribe
    public void refreshNoteList(C32615m event) {
        if (isResumed()) {
            m70732Pa();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: s3 */
    public void mo69675s3(NoteBook noteBook) {
        if (noteBook.getCategory() == 5) {
            m70783wa(noteBook);
        } else {
            NoteBookEditActivity.m69963X4(this, null, noteBook, this.f64944w.m73822o0(), 636);
        }
        this.f64930i.m107220N();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m70705Cb();
    }

    @Subscribe
    public void toNoteBook(C32622t event) {
        if (getActivity() == event.m132611a() && event.m132612b() == null) {
            if (this.f64944w.m73803d0() == C10883e.f36828L) {
                C8107h.m31046a(getActivity(), NoteListResultFragment.class, new Bundle());
                getActivity().setResult(3);
                getActivity().finish();
                EventBus.getDefault().cancelEventDelivery(event);
                return;
            }
            getActivity().setResult(3);
            getActivity().finish();
        }
    }

    /* renamed from: xa */
    public final void m70826xa(Note note) {
        C7685b.m29117f(getContext()).m29130d(getActivity(), new C18065p(note));
    }

    /* renamed from: zb */
    public final void m70829zb() {
        m70809ka();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: E8 */
    public void mo69636E8(final Note note) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: G3 */
    public void mo69639G3(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: h4 */
    public void mo69664h4(final Note note) {
    }
}
