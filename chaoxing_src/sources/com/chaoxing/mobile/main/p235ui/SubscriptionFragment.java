package com.chaoxing.mobile.main.p235ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.AppApplication;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.login.p231ui.InvitationCodeActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.main.p235ui.C17123k;
import com.chaoxing.mobile.push.C20729q;
import com.chaoxing.mobile.rss.RssCloudService;
import com.chaoxing.mobile.scan.CaptureISBNLoading;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.settings.C22007t;
import com.chaoxing.mobile.widget.DragGridView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.fanzhou.C25727R;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import me.C37736a;
import p1000uv.C40582j;
import p1161zl.C41950c;
import p740le.C37437b;
import p740le.C37438c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubscriptionFragment extends ChildFragment implements View.OnClickListener, C17123k.c {

    /* renamed from: K */
    public static SubscriptionFragment f61005K;

    /* renamed from: A */
    public TextView f61006A;

    /* renamed from: B */
    public TextView f61007B;

    /* renamed from: E */
    public InterfaceC17106j f61010E;

    /* renamed from: F */
    public boolean f61011F;

    /* renamed from: G */
    public int f61012G;

    /* renamed from: H */
    public C17117e f61013H;

    /* renamed from: i */
    public Activity f61017i;

    /* renamed from: j */
    public DragGridView f61018j;

    /* renamed from: k */
    public C17123k f61019k;

    /* renamed from: l */
    public C17124l f61020l;

    /* renamed from: m */
    public ArrayList<AppInfo> f61021m;

    /* renamed from: n */
    public SearchBar f61022n;

    /* renamed from: o */
    public C37438c f61023o;

    /* renamed from: p */
    public C37736a f61024p;

    /* renamed from: r */
    public AppApplication f61026r;

    /* renamed from: s */
    public TextView f61027s;

    /* renamed from: t */
    public RssCloudService.BinderC21835c f61028t;

    /* renamed from: u */
    public Button f61029u;

    /* renamed from: v */
    public Button f61030v;

    /* renamed from: w */
    public View f61031w;

    /* renamed from: x */
    public EditText f61032x;

    /* renamed from: y */
    public Button f61033y;

    /* renamed from: z */
    public Button f61034z;

    /* renamed from: h */
    public String f61016h = SubscriptionFragment.class.getSimpleName();

    /* renamed from: q */
    public long f61025q = 0;

    /* renamed from: C */
    public Animation f61008C = null;

    /* renamed from: D */
    public Animation f61009D = null;

    /* renamed from: I */
    public InterfaceC24057a f61014I = new C17104h();

    /* renamed from: J */
    public DragGridView.InterfaceC23375d f61015J = new C17105i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$a */
    public class C17097a implements InterfaceC26057a {
        public C17097a() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (SubscriptionFragment.this.m24547l9() || obj == null) {
                SubscriptionFragment.this.f61021m.add(null);
                SubscriptionFragment.this.m66271W9();
            } else {
                SubscriptionFragment.this.f61021m.addAll((List) obj);
                SubscriptionFragment.this.f61021m.add(null);
                SubscriptionFragment.this.m66271W9();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            SubscriptionFragment.this.f61021m.clear();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$b */
    public class C17098b implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
                SubscriptionFragment.this.m66276ca();
            }
            return true;
        }

        public C17098b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$c */
    public class C17099c implements C37437b.a {
        public C17099c() {
        }

        @Override // p740le.C37437b.a
        /* renamed from: a */
        public void mo65839a(Boolean result) {
            if (result.booleanValue()) {
                SubscriptionFragment.this.m66269U9();
                SubscriptionFragment.this.f61011F = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$d */
    public class C17100d extends C17122j {
        public C17100d() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: g */
        public void mo66284g() {
            SubscriptionFragment.this.m66275ba();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: l */
        public void mo66285l() {
            if (!AccountManager.m97946E().m98012c0()) {
                SubscriptionFragment.this.m66261ka();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$e */
    public class DialogInterfaceOnClickListenerC17101e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17101e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SubscriptionFragment.this.m66275ba();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$f */
    public class DialogInterfaceOnClickListenerC17102f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17102f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SubscriptionFragment.this.m66266P9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$g */
    public class C17103g extends TimerTask {
        public C17103g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ((InputMethodManager) SubscriptionFragment.this.getActivity().getSystemService("input_method")).showSoftInput(SubscriptionFragment.this.f61032x, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$h */
    public class C17104h extends C24062c0 {
        public C17104h() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            SubscriptionFragment.this.m66280ga();
            C20729q.m81990m().m81991f(SubscriptionFragment.this.f61017i);
            SubscriptionFragment.this.m66258T9();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            SubscriptionFragment.this.m66258T9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$i */
    public class C17105i implements DragGridView.InterfaceC23375d {
        public C17105i() {
        }

        @Override // com.chaoxing.mobile.widget.DragGridView.InterfaceC23375d
        /* renamed from: a */
        public void mo66286a(int startPostion, int stopPosition) {
            SubscriptionFragment.this.f61019k.m66360d(startPostion, stopPosition);
            SubscriptionFragment.this.m66271W9();
            SubscriptionFragment.this.m66262la();
        }

        @Override // com.chaoxing.mobile.widget.DragGridView.InterfaceC23375d
        /* renamed from: c */
        public void mo66288c(int startPosition) {
            if (SubscriptionFragment.this.f61019k.m66361e()) {
                return;
            }
            SubscriptionFragment.this.m66277da(true);
            C26112r.m106729M(SubscriptionFragment.this.f61017i);
        }

        @Override // com.chaoxing.mobile.widget.DragGridView.InterfaceC23375d
        /* renamed from: b */
        public void mo66287b(int moveX, int moveY) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.SubscriptionFragment$j */
    public interface InterfaceC17106j {
        /* renamed from: a */
        void m66289a(boolean editMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public synchronized void m66258T9() {
        if (this.f61011F) {
            return;
        }
        this.f61011F = true;
        C37437b c37437b = new C37437b(getActivity());
        c37437b.m153774w(new C17099c());
        c37437b.m106456f(m66255L9());
    }

    /* renamed from: ea */
    public final void m66278ea(boolean b11) {
        if (b11) {
            if (this.f61008C == null) {
                this.f61008C = AnimationUtils.loadAnimation(this.f61017i, R.anim.fade_in);
            }
            this.f61031w.setVisibility(0);
            this.f61031w.startAnimation(this.f61008C);
            return;
        }
        if (this.f61009D == null) {
            this.f61009D = AnimationUtils.loadAnimation(this.f61017i, R.anim.fade_out);
        }
        this.f61031w.setVisibility(8);
        this.f61031w.startAnimation(this.f61009D);
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        if (inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(this.f61032x.getWindowToken(), 0);
        }
    }

    /* renamed from: ja */
    public boolean m66282ja() {
        return false;
    }

    /* renamed from: L9 */
    private String m66255L9() {
        return "0";
    }

    /* renamed from: M9 */
    public static SubscriptionFragment m66256M9() {
        SubscriptionFragment subscriptionFragment = new SubscriptionFragment();
        f61005K = subscriptionFragment;
        return subscriptionFragment;
    }

    /* renamed from: Q9 */
    private void m66257Q9() {
        getActivity().startActivity(new Intent(getActivity(), (Class<?>) FaxianSearchActivity.class));
    }

    /* renamed from: Z9 */
    private void m66259Z9(View v11) throws Resources.NotFoundException {
        if (this.f61013H == null) {
            this.f61013H = new C17117e(getActivity());
        }
        this.f61013H.m66330f(new C17100d());
        this.f61013H.m66331g(v11);
    }

    /* renamed from: ha */
    private void m66260ha() {
        new CustomerDialog(getActivity()).m24883z(C25727R.string.already_add_to_bookshelf).m24862G(C25727R.string.goto_bookshelf, new DialogInterfaceOnClickListenerC17102f()).m24867L(C25727R.string.continue_to_scan, new DialogInterfaceOnClickListenerC17101e()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m66261ka() {
        Intent intent = new Intent(getActivity(), (Class<?>) InvitationCodeActivity.class);
        intent.putExtra("fromWhere", InvitationCodeFragment.f59880r);
        getActivity().startActivityForResult(intent, C17118f.f61098j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m66262la() {
        if (this.f61021m == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AppInfo> it = this.f61021m.iterator();
        while (it.hasNext()) {
            AppInfo next = it.next();
            if (next != null) {
                arrayList.add(next.getAppId());
            }
        }
        C37736a c37736a = this.f61024p;
        if (c37736a != null) {
            c37736a.m155226v(arrayList, AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
        }
    }

    /* renamed from: K9 */
    public void m66263K9() {
        this.f61017i.startService(new Intent(this.f61017i, (Class<?>) RssCloudService.class));
        C8104e.m30969l().m30972e(RssCloudService.class);
    }

    /* renamed from: P9 */
    public void m66266P9() {
        Intent intent = new Intent(getContext(), (Class<?>) BookShelf.class);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* renamed from: S9 */
    public void m66268S9(LayoutInflater inflater, View view) {
        this.f61018j = (DragGridView) view.findViewById(C8207R.id.dgvSubscriptions);
        this.f61027s = (TextView) view.findViewById(C8207R.id.tvAppTitle);
        Button button = (Button) m24555u9(view, C8207R.id.btnMy);
        this.f61029u = button;
        button.setOnClickListener(this);
        Button button2 = (Button) m24555u9(view, C8207R.id.btnScan);
        this.f61030v = button2;
        button2.setOnClickListener(this);
        View viewFindViewById = view.findViewById(C8207R.id.manualInputIsbn);
        this.f61031w = viewFindViewById;
        this.f61032x = (EditText) viewFindViewById.findViewById(C8207R.id.etISBN);
        this.f61033y = (Button) this.f61031w.findViewById(C8207R.id.btnCancel);
        this.f61034z = (Button) this.f61031w.findViewById(C8207R.id.btnSearch);
        this.f61006A = (TextView) this.f61031w.findViewById(C8207R.id.tvTop);
        this.f61007B = (TextView) this.f61031w.findViewById(C8207R.id.tvBottom);
        this.f61033y.setOnClickListener(this);
        this.f61034z.setOnClickListener(this);
        this.f61006A.setOnClickListener(this);
        this.f61007B.setOnClickListener(this);
        this.f61032x.setOnEditorActionListener(new C17098b());
        SearchBar searchBar = new SearchBar(this.f61017i);
        this.f61022n = searchBar;
        searchBar.setSearchText(C8207R.string.chaoxing_finding);
        this.f61022n.setOnClickListener(this);
        this.f61018j.m93763a(this.f61022n);
    }

    /* renamed from: U9 */
    public void m66269U9() {
        C37438c c37438c = this.f61023o;
        if (c37438c == null || c37438c.m106461l() || this.f61023o.m106460k()) {
            C37438c c37438c2 = new C37438c(this.f61017i);
            this.f61023o = c37438c2;
            c37438c2.mo890t(new C17097a());
            this.f61023o.m153778x(this.f61024p);
            this.f61023o.m106456f(10, 0);
        }
    }

    /* renamed from: V9 */
    public C17123k m66270V9(Context context, ArrayList<AppInfo> channelList) {
        return new C17123k(context, channelList);
    }

    /* renamed from: W9 */
    public final void m66271W9() {
        this.f61019k.notifyDataSetChanged();
        this.f61018j.requestLayout();
        this.f61018j.setUndragablePositions(new int[]{this.f61019k.getCount() - 1});
    }

    /* renamed from: Y9 */
    public final void m66273Y9() {
        new Timer().schedule(new C17103g(), 300L);
    }

    /* renamed from: aa */
    public final void m66274aa() {
        if (this.f61028t != null) {
            this.f61028t = null;
        }
    }

    /* renamed from: ca */
    public final void m66276ca() {
        String string = this.f61032x.getText().toString();
        if (C6782k.m24737l(string)) {
            C6518a.m23605j(this.f61017i, C8207R.string.scan_please_input_isbn).m23623s();
            return;
        }
        m66278ea(false);
        Intent intent = new Intent(this.f61017i, (Class<?>) CaptureISBNLoading.class);
        intent.putExtra("CaptureIsbn", string);
        startActivity(intent);
    }

    /* renamed from: da */
    public void m66277da(boolean editMode) {
        InterfaceC17106j interfaceC17106j = this.f61010E;
        if (interfaceC17106j != null) {
            interfaceC17106j.m66289a(editMode);
        }
        this.f61019k.m66364h(editMode);
        m66271W9();
    }

    /* renamed from: fa */
    public void m66279fa(InterfaceC17106j onEditModeChangedListener) {
        this.f61010E = onEditModeChangedListener;
    }

    @Override // com.chaoxing.core.DefaultFragment
    /* renamed from: i9 */
    public boolean mo24544i9() {
        if (this.f61019k.m66361e() || this.f61031w.getVisibility() == 0) {
            return true;
        }
        return super.mo24544i9();
    }

    @Override // com.chaoxing.core.ChildFragment, com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        if (this.f61031w.getVisibility() == 0) {
            m66278ea(false);
        } else if (this.f61019k.m66361e()) {
            m66277da(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 992) {
            return;
        }
        if (requestCode == 993 && resultCode == 1) {
            m66260ha();
        } else if (requestCode == 887 && resultCode == -1) {
            m66261ka();
        }
    }

    @Override // com.chaoxing.mobile.main.p235ui.C17123k.c
    /* renamed from: y5 */
    public void mo66283y5(AppInfo appInfo, int position) {
        if (position < 0 || appInfo == null) {
            return;
        }
        this.f61021m.remove(appInfo);
        m66271W9();
        this.f61024p.m155213h(appInfo.getAid(), m66264N9(), m66265O9());
        RssCloudService.BinderC21835c binderC21835c = this.f61028t;
        if (binderC21835c != null) {
            binderC21835c.m86340d(appInfo.getCataId(), appInfo.getAid(), appInfo.getResourceType());
        }
        String strM4697f = C3030c.m4697f(appInfo.getLogoUrl());
        if (!C26117w.m106867s(strM4697f)) {
            File file = new File(strM4697f);
            if (file.exists()) {
                file.delete();
            }
        }
        m66272X9();
    }

    private void initViews() {
        m66280ga();
        ArrayList<AppInfo> arrayList = new ArrayList<>();
        this.f61021m = arrayList;
        C17123k c17123kM66270V9 = m66270V9(this.f61017i, arrayList);
        this.f61019k = c17123kM66270V9;
        c17123kM66270V9.m66365i(this);
        C17124l c17124l = new C17124l(this.f61017i);
        this.f61020l = c17124l;
        c17124l.m66370d(this.f20927g);
        this.f61020l.m66369c(this.f61019k);
        this.f61018j.setOnItemClickListener(this.f61020l);
        this.f61018j.setOnDragListener(this.f61015J);
        this.f61018j.setAdapter((ListAdapter) this.f61019k);
    }

    /* renamed from: N9 */
    public String m66264N9() {
        return AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: O9 */
    public String m66265O9() {
        return AccountManager.m97946E().m97969F().getFid();
    }

    /* renamed from: ga */
    public void m66280ga() {
        if (!C26117w.m106867s(AccountManager.m97946E().m97969F().getSchoolname())) {
            this.f61027s.setText(AccountManager.m97946E().m97969F().getSchoolname());
        } else {
            this.f61027s.setText(C8207R.string.this_app_name);
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        AccountManager.m97946E().m98021l(this, this.f61014I);
        m66263K9();
        m66281ia(getActivity().getIntent());
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f61017i = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnCancel) {
            m66278ea(false);
        } else if (id2 == C8207R.id.btnSearch) {
            m66276ca();
        } else if (id2 == C8207R.id.tvTop || id2 == C8207R.id.tvBottom) {
            m66278ea(false);
        } else if (id2 == C8207R.id.btnScan) {
            m66259Z9(v11);
        } else if (id2 == this.f61022n.getId()) {
            m66257Q9();
        } else if (id2 == C8207R.id.btnMy) {
            m66267R9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f61026r = (AppApplication) getActivity().getApplication();
        int iM169850d = C41950c.m169850d(this.f61017i);
        C22007t.f81273a = iM169850d;
        this.f61012G = iM169850d;
        this.f61025q = C41950c.m169852f(this.f61017i);
        this.f61024p = C37736a.m155211o(this.f61017i.getApplicationContext(), m66255L9());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        if (view == null) {
            view = inflater.inflate(C8207R.layout.subsription, container, false);
            m66268S9(inflater, view);
            initViews();
            m66269U9();
            m66258T9();
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        AccountManager.m97946E().m97972G0(this.f61014I);
        C37438c c37438c = this.f61023o;
        if (c37438c != null) {
            if (!c37438c.m106460k()) {
                this.f61023o.m106455d(true);
            }
            this.f61023o = null;
        }
        m66262la();
        m66274aa();
        C40582j.m165150b(this.f61017i, "", "");
        super.onDestroyView();
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (this.f61019k.getCount() == 0) {
            m66269U9();
            m66258T9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        long jM169852f = C41950c.m169852f(this.f61017i);
        C26108n.f100230d = AccountManager.m97946E().m97969F().getFid();
        if (jM169852f != this.f61025q) {
            m66269U9();
            this.f61025q = jM169852f;
        }
        int i11 = this.f61012G;
        int i12 = C22007t.f81273a;
        if (i11 != i12) {
            this.f61012G = i12;
            m66271W9();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: ia */
    public void m66281ia(Intent data) {
    }

    /* renamed from: R9 */
    public final void m66267R9() {
    }

    /* renamed from: X9 */
    public void m66272X9() {
    }

    /* renamed from: ba */
    public void m66275ba() {
    }
}
