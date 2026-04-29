package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import ax.C2815a;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.dao.C14146h;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.group.p230ui.UserAvatarViewerActivity;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.note.p238ui.NoteHeJiInfoListFragment;
import com.chaoxing.mobile.note.widget.C18981f0;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24680a0;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jp.wasabeef.blurry.Blurry;
import ml.C37777n;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1144z3.C41850c;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiInfoFragment extends BaseFragment implements BaseReplyEditorFragment.InterfaceC14603t, NoteHeJiInfoListFragment.InterfaceC17958z {

    /* renamed from: M */
    public static final String f64441M = "_heji_all_data_holder_id";

    /* renamed from: N */
    public static final int f64442N = 21;

    /* renamed from: O */
    public static final int f64443O = 3;

    /* renamed from: P */
    public static final int f64444P = 1080;

    /* renamed from: Q */
    public static final int f64445Q = 61408;

    /* renamed from: R */
    public static final int f64446R = 61409;

    /* renamed from: S */
    public static final int f64447S = 61410;

    /* renamed from: T */
    public static final int f64448T = 61411;

    /* renamed from: U */
    public static final int f64449U = 61412;

    /* renamed from: V */
    public static final int f64450V = 61413;

    /* renamed from: W */
    public static final int f64451W = 61414;

    /* renamed from: X */
    public static final int f64452X = 65317;

    /* renamed from: Y */
    public static final int f64453Y = 720;

    /* renamed from: A */
    public View f64454A;

    /* renamed from: B */
    public FrameLayout f64455B;

    /* renamed from: C */
    public TextView f64456C;

    /* renamed from: D */
    public Button f64457D;

    /* renamed from: E */
    public ImageView f64458E;

    /* renamed from: H */
    public boolean f64461H;

    /* renamed from: J */
    public NoteHeJiReplyEditorFragment f64463J;

    /* renamed from: K */
    public String f64464K;

    /* renamed from: L */
    public String f64465L;

    /* renamed from: e */
    public ImageView f64466e;

    /* renamed from: f */
    public AppBarLayout f64467f;

    /* renamed from: g */
    public CollapsingToolbarLayout f64468g;

    /* renamed from: h */
    public View f64469h;

    /* renamed from: i */
    public View f64470i;

    /* renamed from: j */
    public TextView f64471j;

    /* renamed from: k */
    public ActionView f64472k;

    /* renamed from: l */
    public ActionView f64473l;

    /* renamed from: m */
    public ActionView f64474m;

    /* renamed from: n */
    public ActionView f64475n;

    /* renamed from: o */
    public ImageView f64476o;

    /* renamed from: p */
    public TextView f64477p;

    /* renamed from: q */
    public TextView f64478q;

    /* renamed from: r */
    public View f64479r;

    /* renamed from: s */
    public NoteHeJiInfoViewModel f64480s;

    /* renamed from: t */
    public NoteHeJiInfoListFragment f64481t;

    /* renamed from: u */
    public NoteBook f64482u;

    /* renamed from: v */
    public TextView f64483v;

    /* renamed from: w */
    public TextView f64484w;

    /* renamed from: x */
    public boolean f64485x;

    /* renamed from: y */
    public View f64486y;

    /* renamed from: z */
    public TextView f64487z;

    /* renamed from: F */
    public AppBarLayout.OnOffsetChangedListener f64459F = new C17922d();

    /* renamed from: G */
    public View.OnClickListener f64460G = new ViewOnClickListenerC17923e();

    /* renamed from: I */
    public String f64462I = "note_reply";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$a */
    public class C17919a extends C2815a<ArrayList<AlbumItem>> {
        public C17919a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$b */
    public class C17920b extends C2815a<List<String>> {
        public C17920b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$c */
    public class ViewOnApplyWindowInsetsListenerC17921c implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ int f64490a;

        /* renamed from: b */
        public final /* synthetic */ int f64491b;

        public ViewOnApplyWindowInsetsListenerC17921c(final int val$paddingBottom, final int val$paddingTop) {
            this.f64490a = val$paddingBottom;
            this.f64491b = val$paddingTop;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View v11, WindowInsets insets) {
            v11.setPadding(v11.getPaddingLeft(), v11.getPaddingTop(), v11.getPaddingRight(), this.f64490a + insets.getSystemWindowInsetBottom());
            NoteHeJiInfoFragment.this.f64470i.setPadding(NoteHeJiInfoFragment.this.f64470i.getPaddingLeft(), this.f64491b + insets.getSystemWindowInsetTop(), NoteHeJiInfoFragment.this.f64470i.getPaddingRight(), NoteHeJiInfoFragment.this.f64470i.getPaddingBottom());
            NoteHeJiInfoFragment.this.f64470i.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = NoteHeJiInfoFragment.this.f64470i.getMeasuredHeight();
            NoteHeJiInfoFragment.this.f64469h.setPadding(NoteHeJiInfoFragment.this.f64469h.getPaddingLeft(), measuredHeight, NoteHeJiInfoFragment.this.f64469h.getPaddingRight(), NoteHeJiInfoFragment.this.f64469h.getPaddingBottom());
            NoteHeJiInfoFragment.this.f64468g.setMinimumHeight(measuredHeight + (-((ViewGroup.MarginLayoutParams) NoteHeJiInfoFragment.this.f64479r.getLayoutParams()).topMargin));
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$d */
    public class C17922d implements AppBarLayout.OnOffsetChangedListener {
        public C17922d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
            float fAbs = Math.abs(verticalOffset) / (appBarLayout.getHeight() - NoteHeJiInfoFragment.this.f64468g.getMinimumHeight());
            NoteHeJiInfoFragment.this.f64471j.setAlpha(fAbs);
            float f11 = 1.0f - fAbs;
            NoteHeJiInfoFragment.this.f64469h.setAlpha(f11);
            if (f11 == 0.0f) {
                NoteHeJiInfoFragment.this.f64471j.setVisibility(0);
                NoteHeJiInfoFragment.this.f64469h.setVisibility(4);
            } else {
                NoteHeJiInfoFragment.this.f64471j.setVisibility(4);
                NoteHeJiInfoFragment.this.f64469h.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$e */
    public class ViewOnClickListenerC17923e implements View.OnClickListener {
        public ViewOnClickListenerC17923e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 == C8207R.id.left_action) {
                NoteHeJiInfoFragment.this.getActivity().onBackPressed();
            } else if (id2 == C8207R.id.right_action3) {
                NoteHeJiInfoFragment.this.m70162ga();
            } else if (id2 != C8207R.id.header_view) {
                if (id2 == C8207R.id.iv_avatar || id2 == C8207R.id.left_avatar) {
                    NoteHeJiInfoFragment.this.m70158X9();
                } else if (id2 == C8207R.id.right_action2) {
                    NoteHeJiInfoFragment noteHeJiInfoFragment = NoteHeJiInfoFragment.this;
                    noteHeJiInfoFragment.m70163ia(noteHeJiInfoFragment.f64474m);
                } else if (v11 == NoteHeJiInfoFragment.this.f64487z) {
                    NoteHeJiInfoFragment.this.m70121M9(0, -1);
                } else if (v11 == NoteHeJiInfoFragment.this.f64454A) {
                    if (NoteHeJiInfoFragment.this.f64463J != null && NoteHeJiInfoFragment.this.f64463J.isAdded()) {
                        NoteHeJiInfoFragment.this.f64463J.onBackPressed();
                    }
                } else if (id2 == C8207R.id.btnPraise || v11 == NoteHeJiInfoFragment.this.f64457D) {
                    NoteHeJiInfoFragment.this.m70128W9();
                } else if (id2 == C8207R.id.btnSelectImage) {
                    NoteHeJiInfoFragment.this.m70155N9(1, -1, null, null);
                } else if (id2 == C8207R.id.tv_readers) {
                    Bundle bundle = new Bundle();
                    bundle.putString("noteBookCid", NoteHeJiInfoFragment.this.f64482u.getCid());
                    bundle.putInt(C37777n.f139418q, NoteHeJiInfoFragment.this.f64482u.getReadCount());
                    bundle.putString("s_readCount", NoteHeJiInfoFragment.this.f64482u.getS_readcount());
                    C8107h.m31046a(NoteHeJiInfoFragment.this.getContext(), NoteBookReaderFragment.class, bundle);
                } else if (id2 == C8207R.id.right_action) {
                    Intent intent = new Intent(NoteHeJiInfoFragment.this.getContext(), (Class<?>) NoteHeJiInfoSearchActivity.class);
                    intent.putExtras(NoteHeJiInfoFragment.this.getArguments());
                    NoteHeJiInfoFragment.this.startActivityForResult(intent, 61414);
                } else if (id2 == C8207R.id.tvAdd && NoteHeJiInfoFragment.this.f64481t != null) {
                    NoteHeJiInfoFragment.this.f64481t.m70303R9();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$f */
    public class C17924f implements Observer<C32518b<TData<PraiseResult>>> {
        public C17924f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<PraiseResult>> tDataApiResponse) {
            if (!tDataApiResponse.m132375f()) {
                NoteHeJiInfoFragment.this.f64461H = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$g */
    public class C17925g implements Observer<C32518b<TData<PraiseResult>>> {
        public C17925g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<PraiseResult>> tDataApiResponse) {
            if (!tDataApiResponse.m132375f()) {
                NoteHeJiInfoFragment.this.f64461H = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$h */
    public class C17926h implements C18981f0.c {
        public C17926h() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18981f0.c
        /* renamed from: a */
        public void mo70176a() {
            NoteHeJiInfoFragment.this.m70164ja();
        }

        @Override // com.chaoxing.mobile.note.widget.C18981f0.c
        /* renamed from: b */
        public void mo70177b() {
            NoteHeJiInfoFragment.this.m70134ha();
        }

        @Override // com.chaoxing.mobile.note.widget.C18981f0.c
        /* renamed from: c */
        public void mo70178c() {
            NoteHeJiInfoFragment.this.m70156T9();
        }

        @Override // com.chaoxing.mobile.note.widget.C18981f0.c
        /* renamed from: d */
        public void mo70179d() {
            NoteHeJiInfoFragment.this.m70126S9();
        }

        @Override // com.chaoxing.mobile.note.widget.C18981f0.c
        public void edit() {
            NoteHeJiInfoFragment.this.m70152I9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$i */
    public class C17927i extends C41850c {
        public C17927i(ImageView view) {
            super(view);
        }

        @Override // p1144z3.C41850c, p1144z3.AbstractC41857j
        /* renamed from: w */
        public void mo53587u(Bitmap bitmap) {
            super.mo53587u(bitmap);
            if (bitmap != null) {
                NoteHeJiInfoFragment.this.m70130ba(bitmap);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$j */
    public class C17928j implements Observer<Boolean> {
        public C17928j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean aBoolean) {
            if (aBoolean == null || !aBoolean.booleanValue()) {
                C6518a.m23606k(NoteHeJiInfoFragment.this.getContext(), "移入失败").m23618n(17, 0, 0).m23623s();
                return;
            }
            C6518a.m23606k(NoteHeJiInfoFragment.this.getContext(), "移入成功").m23618n(17, 0, 0).m23623s();
            if (NoteHeJiInfoFragment.this.f64481t != null) {
                NoteHeJiInfoFragment.this.f64481t.m70294Ha();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoFragment$k */
    public class C17929k implements Observer<UriFile> {
        public C17929k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m70121M9(int inputType, int position) {
        m70155N9(inputType, position, null, null);
    }

    /* renamed from: J9 */
    private DataHolder m70120J9() {
        ArrayList<Parcelable> arrayList = new ArrayList<>();
        NoteHeJiInfoListFragment noteHeJiInfoListFragment = this.f64481t;
        if (noteHeJiInfoListFragment != null) {
            arrayList = noteHeJiInfoListFragment.m70315fa();
        }
        if (arrayList == null) {
            return null;
        }
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(arrayList);
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(selectNoteData).m31238j(true);
    }

    /* renamed from: O9 */
    private void m70122O9() {
        NoteBook noteBook = this.f64482u;
        if (noteBook == null || !C26117w.m106852d(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f64474m.setVisibility(8);
            this.f64478q.setVisibility(8);
        } else {
            this.f64474m.setVisibility(0);
            this.f64478q.setVisibility(0);
        }
        m70132da();
        m70165ka();
        m70157V9();
        m70133ea();
        m70129Z9();
        m70131ca();
        m70159Y9();
        m70161fa();
        Bundle bundle = new Bundle();
        bundle.putParcelable("noteBook", this.f64482u);
        NoteHeJiInfoListFragment noteHeJiInfoListFragmentM70282wa = NoteHeJiInfoListFragment.m70282wa(bundle);
        this.f64481t = noteHeJiInfoListFragmentM70282wa;
        noteHeJiInfoListFragmentM70282wa.m70304Ra(this);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.list_view_layout, this.f64481t).commit();
    }

    /* renamed from: Q9 */
    private void m70124Q9(ArrayList<Parcelable> listSelected) {
        try {
            this.f64480s.m70463l(listSelected).observe(getViewLifecycleOwner(), new C17928j());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0101  */
    /* renamed from: R9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m70125R9() {
        int i11;
        Map<String, String> mapM54417h = C14146h.m54415i(getContext(), AccountManager.m97946E().m97969F().getUid()).m54417h("notebook_" + this.f64482u.getCid());
        if (mapM54417h == null) {
            this.f64487z.setHint(getString(C8207R.string.admin_can_comments));
            this.f64456C.setVisibility(8);
            this.f64456C.setText("");
            return;
        }
        String str = mapM54417h.get("replyContent");
        if (C26117w.m106867s(str)) {
            this.f64487z.setHint(getString(C8207R.string.admin_can_comments));
        } else {
            this.f64487z.setHint(SmileUtils.getSmiledTextByIconSize(getContext(), str, 20));
        }
        String str2 = mapM54417h.get("images");
        if (!C26117w.m106865q(str2)) {
            try {
                ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str2, new C17919a().m2969g());
                if (arrayList == null || arrayList.isEmpty()) {
                    i11 = 0;
                } else {
                    Iterator it = arrayList.iterator();
                    i11 = 0;
                    while (it.hasNext()) {
                        try {
                            if (((AlbumItem) it.next()) != null) {
                                i11++;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            e.printStackTrace();
                            try {
                                List list = (List) C41243d.m166798a().m107936s(str2, new C17920b().m2969g());
                                if (list != null && !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (!C26117w.m106865q((String) it2.next())) {
                                            i11++;
                                        }
                                    }
                                }
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                            if (i11 > 0) {
                            }
                        }
                    }
                }
            } catch (Exception e13) {
                e = e13;
                i11 = 0;
            }
        }
        if (i11 > 0) {
            this.f64456C.setVisibility(8);
            this.f64456C.setText("");
            return;
        }
        this.f64456C.setText(i11 + "");
        this.f64456C.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m70126S9() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelable("hejiNoteBook", this.f64482u);
        bundle.putInt(C10883e.f36843a, C10883e.f36878r0);
        C8107h.m31050e(this, NoteListResultFragment.class, bundle, 65317);
    }

    /* renamed from: U9 */
    public static NoteHeJiInfoFragment m70127U9(Bundle bundle) {
        NoteHeJiInfoFragment noteHeJiInfoFragment = new NoteHeJiInfoFragment();
        noteHeJiInfoFragment.setArguments(bundle);
        return noteHeJiInfoFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m70128W9() {
        NoteBook noteBook;
        if (this.f64461H || (noteBook = this.f64482u) == null) {
            return;
        }
        if (noteBook.getIsPraise() == 0) {
            this.f64482u.setIsPraise(1);
            NoteBook noteBook2 = this.f64482u;
            noteBook2.setPraiseCount(noteBook2.getPraiseCount() + 1);
            this.f64482u.addS_praisecount(1);
            if (this.f64481t != null) {
                PraiseUser praiseUser = new PraiseUser();
                praiseUser.setPuid(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()));
                praiseUser.setUname(AccountManager.m97946E().m97969F().getName());
                this.f64481t.m70305S9(praiseUser);
            }
            this.f64461H = true;
            try {
                this.f64480s.m70453b().observe(getViewLifecycleOwner(), new C17924f());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            this.f64482u.setIsPraise(0);
            if (this.f64482u.getPraiseCount() > 0) {
                NoteBook noteBook3 = this.f64482u;
                noteBook3.setPraiseCount(noteBook3.getPraiseCount() - 1);
                this.f64482u.delS_praisecount(1);
                NoteHeJiInfoListFragment noteHeJiInfoListFragment = this.f64481t;
                if (noteHeJiInfoListFragment != null) {
                    noteHeJiInfoListFragment.m70297Ka(AccountManager.m97946E().m97969F().getPuid());
                }
            }
            try {
                this.f64480s.m70454c().observe(getViewLifecycleOwner(), new C17925g());
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        if (this.f64482u.getIsPraise() == 0) {
            this.f64457D.setCompoundDrawablesWithIntrinsicBounds(getActivity().getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f64457D.setCompoundDrawablesWithIntrinsicBounds(getActivity().getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: Z9 */
    private void m70129Z9() {
        String strM70459h = this.f64480s.m70459h();
        if (C33960f.m137127c(strM70459h)) {
            ComponentCallbacks2C5403c.m17356G(this).mo17512p(Integer.valueOf(C8207R.drawable.icon_note_heji_default_logo)).m17547m1(this.f64476o);
            return;
        }
        if (C26117w.m106852d(strM70459h, this.f64465L)) {
            return;
        }
        this.f64465L = strM70459h;
        C26119y.m106942q(getContext(), this.f64480s.m70456e(this.f64476o.getWidth(), this.f64476o.getHeight()), this.f64476o, C8207R.drawable.icon_note_heji_default_logo);
        if (this.f64480s.m70459h() == null) {
            this.f64480s.m70466p(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m70130ba(Bitmap bitmap) {
        this.f64466e.setImageBitmap(bitmap);
        Blurry.with(getContext()).async().radius(21).sampling(3).from(bitmap).into(this.f64466e);
    }

    /* renamed from: ca */
    private void m70131ca() {
        this.f64477p.setText(this.f64480s.m70460i());
    }

    /* renamed from: ea */
    private void m70133ea() {
        this.f64471j.setText(this.f64480s.m70460i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m70134ha() {
        if (this.f64482u == null) {
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) CooperaterMemberActivity.class);
        intent.putExtra("noteBookCid", this.f64482u.getCid());
        intent.putExtra("createrPuid", this.f64482u.getCreaterPuid());
        startActivity(intent);
    }

    /* renamed from: I9 */
    public final void m70152I9() {
        Intent intent = new Intent(getContext(), (Class<?>) CreateNoteHeJiActivity.class);
        intent.putExtra("noteBook", this.f64482u);
        startActivityForResult(intent, 61411);
    }

    /* renamed from: K9 */
    public Intent m70153K9() {
        Intent intent = new Intent();
        intent.putExtra("hejiNoteBook", this.f64482u);
        return intent;
    }

    /* renamed from: L9 */
    public final Uri m70154L9(JCameraResult result) {
        List<Uri> imageUris;
        if (result == null || result.getOptMode() != 1 || (imageUris = result.getImageUris()) == null || imageUris.isEmpty()) {
            return null;
        }
        return imageUris.get(0);
    }

    /* renamed from: N9 */
    public void m70155N9(int inputType, int position, CooperateNoteReply editReply, CooperateNoteReply mParentReply) {
        Bundle bundle = new Bundle();
        bundle.putString("noteBookCid", this.f64482u.getCid());
        bundle.putInt("resultImageWidth", 720);
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, inputType);
        bundle.putInt("canChooseOriginalImg", 1);
        if (mParentReply != null) {
            bundle.putParcelable("parentReply", mParentReply.converReply());
        }
        if (editReply != null) {
            bundle.putParcelable("editReply", editReply.converReply());
        }
        if (this.f64463J == null) {
            this.f64463J = NoteHeJiReplyEditorFragment.m70544gb(bundle);
        }
        this.f64486y.setVisibility(8);
        this.f64454A.setVisibility(0);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getActivity().getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(getActivity().getWindow(), Integer.MIN_VALUE, true);
        }
        this.f64463J.mo56344Ra(this);
        this.f64455B.setVisibility(0);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_reply, this.f64463J, this.f64462I).commitAllowingStateLoss();
    }

    /* renamed from: T9 */
    public final void m70156T9() {
        Intent intent = new Intent(getContext(), (Class<?>) MoveHeJiToNoteActivity.class);
        intent.putExtra("noteBook", this.f64482u);
        intent.putExtra("choiceModel", true);
        DataHolder dataHolderM70120J9 = m70120J9();
        if (dataHolderM70120J9 == null) {
            C6518a.m23606k(getContext(), "暂无法批量移动").m23623s();
        } else {
            intent.putExtra(f64441M, dataHolderM70120J9.m31237g());
            startActivityForResult(intent, 61412);
        }
    }

    /* renamed from: X9 */
    public final void m70158X9() {
        String strM70459h = this.f64480s.m70459h();
        if (C26117w.m106867s(strM70459h) || !strM70459h.startsWith("http")) {
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) UserAvatarViewerActivity.class);
        Bundle bundle = new Bundle();
        intent.putExtra("args", bundle);
        bundle.putString("imageUrl", strM70459h);
        startActivity(intent);
    }

    /* renamed from: Y9 */
    public final void m70159Y9() {
        String authorName = this.f64482u.getAuthorName();
        if (C26117w.m106867s(authorName) && !C26117w.m106867s(this.f64482u.getTag())) {
            try {
                authorName = new JSONObject(this.f64482u.getTag()).optString(C17342n.f61919C);
                this.f64482u.setAuthorName(authorName);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (C26117w.m106867s(authorName)) {
            this.f64483v.setVisibility(8);
        } else {
            this.f64483v.setText(this.f64482u.getAuthorName());
            this.f64483v.setVisibility(0);
        }
    }

    /* renamed from: aa */
    public final void m70160aa() {
        String strM70459h = this.f64480s.m70459h();
        if (C33960f.m137127c(strM70459h)) {
            m70130ba(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.icon_note_heji_default_logo));
        } else {
            if (C26117w.m106852d(strM70459h, this.f64464K)) {
                return;
            }
            this.f64464K = strM70459h;
            ComponentCallbacks2C5403c.m17356G(this).mo17592t().load(this.f64480s.m70456e(1080, 1080)).m17544j1(new C17927i(this.f64466e));
        }
    }

    /* renamed from: ga */
    public final void m70162ga() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(10);
        sourceData.setNoteBook(this.f64480s.m70457f());
        C13449m.m51823M(getActivity(), sourceData);
    }

    /* renamed from: ia */
    public final void m70163ia(ActionView view) {
        C18981f0 c18981f0 = new C18981f0();
        c18981f0.m74713d(new C17926h());
        PopupWindow popupWindowM74712c = c18981f0.m74712c(getContext(), this.f64480s.m70462k(), this.f64480s.m70461j());
        popupWindowM74712c.showAsDropDown(view, (int) ((view.getLeft() - (view.getWidth() / 2)) - C6514d.m23592a(getContext(), 6.0f)), 0, 8388693);
        C6778g.m24682d().m24684b(popupWindowM74712c);
    }

    /* renamed from: ja */
    public final void m70164ja() {
        Intent intent = new Intent(getContext(), (Class<?>) NoteHeJiSortActivity.class);
        intent.putExtra("noteBook", this.f64482u);
        DataHolder dataHolderM70120J9 = m70120J9();
        if (dataHolderM70120J9 == null) {
            C6518a.m23606k(getContext(), "暂无法排序").m23623s();
        } else {
            intent.putExtra(f64441M, dataHolderM70120J9.m31237g());
            startActivityForResult(intent, 61413);
        }
    }

    /* renamed from: la */
    public final void m70166la() {
        if (this.f64480s.m70462k() || this.f64480s.m70461j()) {
            this.f64478q.setVisibility(0);
            this.f64474m.setVisibility(0);
        } else {
            this.f64478q.setVisibility(8);
            this.f64474m.setVisibility(8);
        }
    }

    /* renamed from: ma */
    public void m70167ma() {
        if (this.f64482u.getIsPraise() == 0) {
            this.f64457D.setCompoundDrawablesWithIntrinsicBounds(getActivity().getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f64457D.setCompoundDrawablesWithIntrinsicBounds(getActivity().getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: na */
    public void m70168na() {
        NoteBook noteBook = this.f64482u;
        if (noteBook == null || !noteBook.isShowReadCount()) {
            this.f64484w.setVisibility(8);
            return;
        }
        this.f64484w.setText(getContext().getResources().getString(C8207R.string.topiclist_code_Read) + this.f64482u.getS_readcount());
        this.f64484w.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.note.p238ui.NoteHeJiInfoListFragment.InterfaceC17958z
    /* renamed from: s6 */
    public void mo70171s6(boolean isCooperate) {
        NoteHeJiInfoViewModel noteHeJiInfoViewModel = this.f64480s;
        if (noteHeJiInfoViewModel != null) {
            noteHeJiInfoViewModel.m70464n(isCooperate);
            m70166la();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.NoteHeJiInfoListFragment.InterfaceC17958z
    /* renamed from: y0 */
    public void mo70172y0(NoteBook noteBook) {
        if (noteBook == null) {
            this.f64486y.setVisibility(8);
            return;
        }
        this.f64482u = noteBook;
        this.f64480s.m70465o(noteBook);
        if (this.f64480s.m70462k() || this.f64480s.m70461j()) {
            this.f64474m.setVisibility(0);
            this.f64478q.setVisibility(0);
        } else {
            this.f64474m.setVisibility(8);
            this.f64478q.setVisibility(8);
        }
        m70129Z9();
        m70160aa();
        m70159Y9();
        m70131ca();
        m70133ea();
        m70167ma();
        m70168na();
        this.f64486y.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.note.p238ui.NoteHeJiInfoListFragment.InterfaceC17958z
    /* renamed from: y1 */
    public void mo70173y1(String text) {
        this.f64487z.setHint(text);
    }

    /* renamed from: P9 */
    private void m70123P9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            getActivity().finish();
            return;
        }
        NoteBook noteBook = (NoteBook) arguments.getParcelable("noteBook");
        this.f64482u = noteBook;
        if (noteBook == null) {
            getActivity().finish();
            return;
        }
        if (C26117w.m106867s(noteBook.getAuthorName()) && !C26117w.m106867s(this.f64482u.getTag())) {
            try {
                this.f64482u.setAuthorName(new JSONObject(this.f64482u.getTag()).optString(C17342n.f61919C, ""));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        C20740h.m82046l().m82054h(getContext(), this.f64482u);
        m70168na();
        this.f64480s.m70465o(this.f64482u);
    }

    /* renamed from: da */
    private void m70132da() {
        Window window = getActivity().getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setNavigationBarColor(0);
        getView().setSystemUiVisibility(1808);
        int paddingTop = this.f64470i.getPaddingTop();
        getView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC17921c(getView().getPaddingBottom(), paddingTop));
    }

    /* renamed from: V9 */
    public final void m70157V9() {
        m70160aa();
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: Z8 */
    public void mo56371Z8(Bundle bundle) {
        C8163b.m31317j(getActivity().getWindow(), getActivity().getResources().getColor(C8207R.color.transparent), true);
        if (this.f64463J != null) {
            getChildFragmentManager().beginTransaction().remove(this.f64463J).commitAllowingStateLoss();
        }
        this.f64455B.setVisibility(8);
        this.f64463J = null;
        this.f64454A.setVisibility(8);
        this.f64486y.setVisibility(0);
        NoteHeJiInfoListFragment noteHeJiInfoListFragment = this.f64481t;
        if (noteHeJiInfoListFragment != null) {
            noteHeJiInfoListFragment.m70310Z8(bundle);
        }
        this.f64487z.setHint(getString(C8207R.string.admin_can_comments));
        m70125R9();
    }

    /* renamed from: fa */
    public final void m70161fa() {
        m70165ka();
    }

    /* renamed from: ka */
    public final void m70165ka() {
        int i11 = -((int) TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        View view = this.f64469h;
        view.setPadding(view.getPaddingLeft(), this.f64469h.getPaddingTop(), this.f64469h.getPaddingRight(), iApplyDimension + (-i11));
    }

    /* renamed from: oa */
    public final void m70169oa(Uri photoUri) {
        if (UriFile.isFileUri(photoUri)) {
            String path = photoUri.getPath();
            if (C33960f.m137127c(path) || !new File(path).exists()) {
                return;
            }
        }
        ComponentCallbacks2C5403c.m17356G(this).mo17592t().mo17509k(photoUri).m17547m1(this.f64466e);
        this.f64469h.setClickable(false);
        UriFile.factory().mo22841d().mo22828a(requireContext(), photoUri).observe(this, new C17929k());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        NoteHeJiInfoListFragment noteHeJiInfoListFragment;
        NoteHeJiInfoListFragment noteHeJiInfoListFragment2;
        NoteHeJiInfoListFragment noteHeJiInfoListFragment3;
        NoteBook noteBook;
        Uri uri;
        Uri uriM70154L9;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61408) {
            String strM101023a = C24680a0.m101023a(getContext(), AccountManager.m97946E().m97969F().getPuid());
            if (strM101023a != null && !strM101023a.equals(this.f64480s.m70458g().getValue())) {
                this.f64480s.m70458g().postValue(strM101023a);
                return;
            }
            return;
        }
        if (requestCode == 57569) {
            return;
        }
        if (requestCode == 61409) {
            if (resultCode == -1 && data != null && (uriM70154L9 = m70154L9((JCameraResult) data.getParcelableExtra("data"))) != null) {
                m70169oa(uriM70154L9);
                return;
            }
            return;
        }
        if (requestCode == 61410) {
            if (resultCode == -1 && data != null) {
                AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
                if (!albumResultM27595e.getSelectedList().isEmpty() && (uri = albumResultM27595e.getSelectedList().get(0)) != null) {
                    m70169oa(uri);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61411) {
            if (resultCode == -1 && data != null && (noteBook = (NoteBook) data.getParcelableExtra("hejiNoteBook")) != null) {
                boolean zM106852d = C26117w.m106852d(this.f64482u.getLogo(), noteBook.getLogo());
                this.f64482u = noteBook;
                this.f64480s.m70465o(noteBook);
                m70133ea();
                if (!zM106852d) {
                    m70129Z9();
                    m70160aa();
                }
                m70131ca();
                m70159Y9();
                this.f64485x = true;
                return;
            }
            return;
        }
        if (requestCode == 61412) {
            if (resultCode == -1 && (noteHeJiInfoListFragment3 = this.f64481t) != null) {
                noteHeJiInfoListFragment3.m70294Ha();
                return;
            }
            return;
        }
        if (requestCode == 65317) {
            if (resultCode == -1) {
                if (data != null) {
                    ArrayList<Parcelable> arrayList = (ArrayList) C40307a.m163713g().mo63281a(data);
                    if (arrayList != null && !arrayList.isEmpty()) {
                        m70124Q9(arrayList);
                        return;
                    }
                    return;
                }
                C6518a.m23606k(getContext(), "移入成功").m23618n(17, 0, 0).m23623s();
                NoteHeJiInfoListFragment noteHeJiInfoListFragment4 = this.f64481t;
                if (noteHeJiInfoListFragment4 != null) {
                    noteHeJiInfoListFragment4.m70294Ha();
                    return;
                }
                return;
            }
            if (resultCode == 1) {
                C6518a.m23606k(getContext(), "移入失败").m23618n(17, 0, 0).m23623s();
                return;
            }
            return;
        }
        if (requestCode == 61413) {
            if (resultCode == -1 && (noteHeJiInfoListFragment2 = this.f64481t) != null) {
                noteHeJiInfoListFragment2.m70294Ha();
                return;
            }
            return;
        }
        if (requestCode == 61414 && resultCode == -1 && (noteHeJiInfoListFragment = this.f64481t) != null) {
            noteHeJiInfoListFragment.m70294Ha();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f64480s = (NoteHeJiInfoViewModel) new ViewModelProvider(getActivity()).get(NoteHeJiInfoViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_heji_info, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m70125R9();
        m22178i9().post(new Runnable() { // from class: com.chaoxing.mobile.note.ui.r0
            @Override // java.lang.Runnable
            public final void run() {
                NoteHeJiInfoFragment.m70135j9();
            }
        });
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
        this.f64466e = (ImageView) view.findViewById(C8207R.id.iv_background);
        m70130ba(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.icon_note_heji_default_logo));
        AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(C8207R.id.app_bar);
        this.f64467f = appBarLayout;
        appBarLayout.addOnOffsetChangedListener(this.f64459F);
        this.f64468g = (CollapsingToolbarLayout) view.findViewById(C8207R.id.collapsing_toolbar);
        View viewFindViewById = view.findViewById(C8207R.id.header_view);
        this.f64469h = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f64460G);
        this.f64470i = view.findViewById(C8207R.id.toolbar);
        this.f64471j = (TextView) view.findViewById(C8207R.id.tv_title);
        ActionView actionView = (ActionView) this.f64470i.findViewById(C8207R.id.left_action);
        this.f64472k = actionView;
        actionView.setOnClickListener(this.f64460G);
        ActionView actionView2 = (ActionView) this.f64470i.findViewById(C8207R.id.right_action);
        this.f64473l = actionView2;
        actionView2.setActionIcon(C8207R.drawable.icon_search_24dp_white);
        this.f64473l.setVisibility(0);
        this.f64473l.setOnClickListener(this.f64460G);
        ActionView actionView3 = (ActionView) this.f64470i.findViewById(C8207R.id.right_action2);
        this.f64474m = actionView3;
        actionView3.setVisibility(8);
        this.f64474m.setActionIcon(C8207R.drawable.icon_menu_24dp_white);
        this.f64474m.setOnClickListener(this.f64460G);
        ActionView actionView4 = (ActionView) this.f64470i.findViewById(C8207R.id.right_action3);
        this.f64475n = actionView4;
        actionView4.setActionIcon(C8207R.drawable.ic_share_white);
        this.f64475n.setOnClickListener(this.f64460G);
        this.f64483v = (TextView) view.findViewById(C8207R.id.tv_author);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_readers);
        this.f64484w = textView;
        textView.setOnClickListener(this.f64460G);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_avatar);
        this.f64476o = imageView;
        imageView.setOnClickListener(this.f64460G);
        this.f64477p = (TextView) view.findViewById(C8207R.id.tv_name);
        this.f64478q = (TextView) view.findViewById(C8207R.id.tvAdd);
        this.f64479r = view.findViewById(C8207R.id.list_view_layout);
        this.f64486y = view.findViewById(C8207R.id.bottomBar);
        this.f64455B = (FrameLayout) view.findViewById(C8207R.id.fl_reply);
        this.f64486y.findViewById(C8207R.id.btnShare).setVisibility(8);
        this.f64486y.setVisibility(0);
        View viewFindViewById2 = view.findViewById(C8207R.id.reply_bg);
        this.f64454A = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f64454A.setOnClickListener(this.f64460G);
        this.f64487z = (TextView) view.findViewById(C8207R.id.etReplyText);
        this.f64456C = (TextView) view.findViewById(C8207R.id.tvImageCount);
        this.f64487z.setHint(getString(C8207R.string.admin_can_comments));
        this.f64457D = (Button) view.findViewById(C8207R.id.btnPraise);
        ImageView imageView2 = (ImageView) view.findViewById(C8207R.id.btnSelectImage);
        this.f64458E = imageView2;
        imageView2.setOnClickListener(this.f64460G);
        this.f64487z.setFocusable(false);
        this.f64487z.setClickable(true);
        this.f64487z.setOnClickListener(this.f64460G);
        this.f64457D.setOnClickListener(this.f64460G);
        this.f64478q.setOnClickListener(this.f64460G);
        m70123P9();
        m70122O9();
    }

    @Override // com.chaoxing.mobile.note.p238ui.NoteHeJiInfoListFragment.InterfaceC17958z
    /* renamed from: r0 */
    public void mo70170r0(int inputType, int position, CooperateNoteReply editReply, CooperateNoteReply mParentReply) {
        m70155N9(inputType, position, editReply, mParentReply);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: g */
    public void mo56372g(boolean state) {
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: l7 */
    public void mo56373l7(int visible) {
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m70135j9() {
    }
}
