package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import jm.C35167g;
import p509d9.InterfaceC32467c;
import p548ek.C32825f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBatchEditFragment extends BaseSearchFragment implements View.OnClickListener, AdapterView.OnItemClickListener, DragSortListView.InterfaceC29071j, InterfaceC32467c {

    /* renamed from: I */
    public static final int f64228I = 662;

    /* renamed from: J */
    public static final int f64229J = 663;

    /* renamed from: K */
    public static final int f64230K = 664;

    /* renamed from: L */
    public static final int f64231L = 665;

    /* renamed from: M */
    public static final int f64232M = 636;

    /* renamed from: A */
    public View f64233A;

    /* renamed from: B */
    public View f64234B;

    /* renamed from: C */
    public View f64235C;

    /* renamed from: D */
    public View f64236D;

    /* renamed from: E */
    public View f64237E;

    /* renamed from: F */
    public View f64238F;

    /* renamed from: G */
    public View f64239G;

    /* renamed from: H */
    public View f64240H;

    /* renamed from: h */
    public View f64241h;

    /* renamed from: i */
    public DragSortListView f64242i;

    /* renamed from: j */
    public Button f64243j;

    /* renamed from: k */
    public Button f64244k;

    /* renamed from: l */
    public TextView f64245l;

    /* renamed from: m */
    public TextView f64246m;

    /* renamed from: n */
    public TextView f64247n;

    /* renamed from: o */
    public TextView f64248o;

    /* renamed from: p */
    public TextView f64249p;

    /* renamed from: q */
    public TextView f64250q;

    /* renamed from: r */
    public C18578y0 f64251r;

    /* renamed from: s */
    public View f64252s;

    /* renamed from: t */
    public CheckBox f64253t;

    /* renamed from: u */
    public View f64254u;

    /* renamed from: v */
    public NoteBatchEditViewModel f64255v;

    /* renamed from: w */
    public View f64256w;

    /* renamed from: x */
    public SearchBar f64257x;

    /* renamed from: y */
    public View f64258y;

    /* renamed from: z */
    public View f64259z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBatchEditFragment$a */
    public class C17874a implements Observer<ArrayList<Parcelable>> {
        public C17874a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ArrayList<Parcelable> parcelables) {
            NoteBatchEditFragment.this.f64241h.setVisibility(8);
            if (NoteBatchEditFragment.this.f64255v.m73390y() <= 1 && NoteBatchEditFragment.this.f64242i.m116595k0()) {
                NoteBatchEditFragment.this.f64251r.m73034s(false);
                NoteBatchEditFragment.this.f64244k.setVisibility(8);
            }
            NoteBatchEditFragment.this.m69953y9();
            NoteBatchEditFragment.this.m69952x9(parcelables.isEmpty());
            NoteBatchEditFragment.this.f64251r.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBatchEditFragment$b */
    public class C17875b extends C18578y0.b {
        public C17875b() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18578y0.b, com.chaoxing.mobile.note.p238ui.C18578y0.a, com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem.InterfaceC18787c
        /* renamed from: J */
        public void mo69642J(NoteBook noteBook) {
            NoteBatchEditFragment.this.m69946Q9(noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBatchEditFragment$c */
    public class C17876c implements Observer<TData<String>> {
        public C17876c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            NoteBatchEditFragment.this.f64256w.setVisibility(8);
            NoteBatchEditFragment.this.getActivity().setResult(-1);
            NoteBatchEditFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBatchEditFragment$d */
    public class C17877d implements Observer<NoteBook> {
        public C17877d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(NoteBatchEditFragment.this.getContext(), (Class<?>) CreateNoteHeJiActivity.class);
            if (noteBook != null && (noteBook.getCategory() == 5 || noteBook.getCategory() == 6)) {
                noteBook = null;
            }
            intent.putExtra("_note_data_holder_id", NoteBatchEditFragment.this.m69917E9().m31237g());
            intent.putExtra("pNoteBook", noteBook);
            NoteBatchEditFragment.this.startActivityForResult(intent, NoteBatchEditFragment.f64231L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBatchEditFragment$e */
    public class DialogInterfaceOnClickListenerC17878e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17878e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteBatchEditFragment.this.m69915C9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBatchEditFragment$f */
    public class C17879f implements Observer<TData<String>> {
        public C17879f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            NoteBatchEditFragment.this.m69928T9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBatchEditFragment$g */
    public class C17880g implements Observer<TData<String>> {
        public C17880g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null) {
                if (data.getResult() == 1) {
                    NoteBatchEditFragment.this.m69953y9();
                    NoteBatchEditFragment.this.f64251r.notifyDataSetChanged();
                    NoteBatchEditFragment.this.onBackPressed();
                } else {
                    C6518a.m23606k(NoteBatchEditFragment.this.getActivity(), "删除失败").m23623s();
                }
            }
            NoteBatchEditFragment.this.f64256w.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBatchEditFragment$h */
    public class C17881h implements Observer<TData<String>> {
        public C17881h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> pStringTData) {
            if (pStringTData != null) {
                if (pStringTData.getResult() == 1) {
                    NoteBatchEditFragment.this.m69953y9();
                    NoteBatchEditFragment.this.f64251r.notifyDataSetChanged();
                    if (NoteBatchEditFragment.this.f64255v.m73357F()) {
                        NoteBatchEditFragment.this.onBackPressed();
                    }
                } else {
                    C6518a.m23606k(NoteBatchEditFragment.this.getActivity(), "还原失败").m23623s();
                }
            }
            NoteBatchEditFragment.this.f64256w.setVisibility(8);
        }
    }

    /* renamed from: J9 */
    private void m69922J9() {
        m69929W9(true);
        this.f64253t.setVisibility(0);
        this.f64244k.setText(getString(C8207R.string.topiclist_code_Sure));
        this.f64244k.setTextColor(Color.parseColor("#999999"));
        this.f64244k.setVisibility(8);
        this.f64244k.setClickable(false);
        this.f64245l.setText(this.f64255v.m73355D());
        if (this.f64255v.m73359H()) {
            this.f64258y.setVisibility(8);
        } else {
            this.f64258y.setVisibility(0);
        }
        if (this.f64255v.m73386u() != C10883e.f36858h0) {
            if (!this.f64255v.m73359H()) {
                this.f64242i.addHeaderView(this.f64257x);
            }
            this.f64242i.setDragEnabled(true);
            this.f64242i.setDropListener(this);
        } else {
            this.f64246m.setText(C8207R.string.common_reback);
        }
        this.f64252s.setVisibility(8);
        if (this.f64255v.m73389x() != null) {
            C35167g.m139736b();
        } else {
            C35167g.m139735a();
        }
        m69953y9();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: A9 */
    private void m69914A9() {
        this.f64255v.m73383r().observe(this, new C17879f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m69915C9() {
        if (this.f64255v.m73386u() != C10883e.f36858h0) {
            m69914A9();
        } else {
            m69944B9();
        }
    }

    /* renamed from: D9 */
    private void m69916D9() {
        if (this.f64255v.m73361J()) {
            C6518a.m23606k(getActivity(), "请选择要删除的笔记或文件夹").m23623s();
        } else {
            m69951Y9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public DataHolder m69917E9() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(this.f64255v.m73354C()).m31238j(true);
    }

    /* renamed from: G9 */
    private void m69919G9() {
        C18578y0 c18578y0 = new C18578y0(getActivity());
        this.f64251r = c18578y0;
        c18578y0.m73033r(false);
        this.f64251r.m73023h(this.f64255v.m73386u());
        if (this.f64255v.m73386u() == C10883e.f36858h0 || this.f64255v.m73359H()) {
            this.f64251r.m73034s(false);
        } else {
            this.f64251r.m73034s(true);
        }
        this.f64251r.m73024i(true);
        this.f64251r.m73031p(this.f64255v.m73352A());
        this.f64251r.m73026k(this.f64255v.m73387v());
        this.f64251r.m73027l(this.f64255v.m73388w());
        this.f64251r.m73021f(new C17875b());
        this.f64251r.m73019d(true);
        this.f64242i.setAdapter((ListAdapter) this.f64251r);
    }

    /* renamed from: H9 */
    private void m69920H9() {
        this.f64243j.setVisibility(0);
        this.f64253t.setOnClickListener(this);
        this.f64244k.setOnClickListener(this);
        this.f64257x.setOnClickListener(this);
        this.f64243j.setOnClickListener(this);
        this.f64246m.setOnClickListener(this);
        this.f64247n.setOnClickListener(this);
        this.f64233A.setOnClickListener(this);
        this.f64259z.setOnClickListener(this);
        this.f64234B.setOnClickListener(this);
        this.f64235C.setOnClickListener(this);
        this.f64242i.setOnItemClickListener(this);
    }

    /* renamed from: K9 */
    private void m69923K9(View rootView) {
        this.f64258y = rootView.findViewById(C8207R.id.viewToolbar);
        this.f64256w = rootView.findViewById(C8207R.id.viewLoading);
        this.f64242i = (DragSortListView) rootView.findViewById(C8207R.id.listView);
        this.f64245l = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f64243j = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f64253t = (CheckBox) rootView.findViewById(C8207R.id.btnAllSel);
        this.f64244k = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f64241h = rootView.findViewById(C8207R.id.vsWait);
        this.f64252s = rootView.findViewById(C8207R.id.edit_container);
        View viewFindViewById = rootView.findViewById(C8207R.id.recycle_edit_container);
        this.f64240H = viewFindViewById;
        this.f64246m = (TextView) viewFindViewById.findViewById(C8207R.id.tvMove);
        this.f64247n = (TextView) this.f64240H.findViewById(C8207R.id.tvDelete);
        this.f64248o = (TextView) this.f64252s.findViewById(C8207R.id.tvMoveFolder);
        this.f64249p = (TextView) this.f64252s.findViewById(C8207R.id.tvDeleteFolder);
        this.f64250q = (TextView) this.f64252s.findViewById(C8207R.id.tvCreateSubject);
        this.f64236D = this.f64252s.findViewById(C8207R.id.deleteCover);
        this.f64237E = this.f64252s.findViewById(C8207R.id.moveCover);
        this.f64238F = this.f64252s.findViewById(C8207R.id.shareCover);
        this.f64239G = this.f64252s.findViewById(C8207R.id.subCover);
        this.f64259z = rootView.findViewById(C8207R.id.rl_delete);
        this.f64233A = rootView.findViewById(C8207R.id.rl_move);
        this.f64234B = rootView.findViewById(C8207R.id.rl_Share);
        this.f64235C = rootView.findViewById(C8207R.id.rl_subject);
        this.f64254u = rootView.findViewById(C8207R.id.viewDivider);
    }

    /* renamed from: L9 */
    private void m69924L9() {
        if (this.f64255v.m73386u() == C10883e.f36858h0) {
            this.f64240H.setVisibility(0);
        } else {
            this.f64240H.setVisibility(8);
            m69925M9();
        }
    }

    /* renamed from: M9 */
    private void m69925M9() {
        if (this.f64255v.m73357F()) {
            this.f64241h.setVisibility(0);
        }
        this.f64255v.m73362K();
    }

    /* renamed from: O9 */
    private void m69926O9() {
        if (this.f64255v.m73361J()) {
            C6518a.m23606k(getActivity(), "请选择要移动的笔记或文件夹").m23623s();
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("selNoteBookList", this.f64255v.m73388w());
        intent.putExtra("selNoteList", this.f64255v.m73382q());
        startActivityForResult(intent, 662);
    }

    /* renamed from: P9 */
    private void m69927P9() {
        try {
            this.f64255v.m73391z().observe(getViewLifecycleOwner(), new C17874a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m69928T9() {
        this.f64255v.m73365N();
        onBackPressed();
    }

    /* renamed from: W9 */
    private void m69929W9(boolean selAll) {
        if (selAll) {
            this.f64253t.setChecked(true);
            this.f64253t.setText(getString(C8207R.string.bookCollections_SelectAll));
        } else {
            this.f64253t.setChecked(false);
            this.f64253t.setText(getString(C8207R.string.bookCollections_canselSelectAll));
        }
    }

    /* renamed from: X9 */
    private void m69930X9() {
        if (this.f64255v.m73361J()) {
            return;
        }
        if (this.f64255v.m73387v().size() > 20) {
            C6518a.m23606k(getActivity(), "一次最多可转发20条笔记").m23623s();
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        C13449m.m51821K(getActivity(), 1, sourceData, this.f64255v.m73381n(), f64230K);
    }

    /* renamed from: B9 */
    public final void m69944B9() {
        this.f64256w.setVisibility(0);
        this.f64255v.m73384s(this.f64253t.getText().equals(getString(C8207R.string.bookCollections_canselSelectAll))).observe(this, new C17880g());
    }

    /* renamed from: N9 */
    public final void m69945N9() {
        if (this.f64255v.m73386u() != C10883e.f36858h0) {
            m69926O9();
        } else {
            m69947R9();
        }
    }

    /* renamed from: Q9 */
    public final void m69946Q9(NoteBook noteBook) {
        this.f64255v.m73379l(noteBook);
        m69953y9();
        if (this.f64255v.m73360I()) {
            m69929W9(false);
        } else {
            m69929W9(true);
        }
        this.f64251r.notifyDataSetChanged();
    }

    /* renamed from: R9 */
    public final void m69947R9() {
        this.f64256w.setVisibility(0);
        this.f64255v.m73364M().observe(this, new C17881h());
    }

    /* renamed from: S9 */
    public final void m69948S9() {
        this.f64235C.setVisibility(8);
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        Parcelable parcelable = this.f64255v.m73352A().get(from);
        Parcelable parcelable2 = this.f64255v.m73352A().get(to2);
        if (parcelable instanceof Note) {
            C6518a.m23606k(getActivity(), "笔记不可手动排序哦").m23623s();
            return;
        }
        if (parcelable2 instanceof Note) {
            C6518a.m23606k(getActivity(), "笔记本不可与笔记混排哦").m23623s();
            return;
        }
        this.f64244k.setTextColor(Color.parseColor("#0099ff"));
        this.f64244k.setVisibility(0);
        this.f64244k.setClickable(true);
        this.f64255v.m73363L(from, to2);
        this.f64251r.notifyDataSetChanged();
    }

    /* renamed from: U9 */
    public final void m69949U9() {
        this.f64256w.setVisibility(0);
        this.f64255v.m73366O().observe(this, new C17876c());
    }

    /* renamed from: V9 */
    public final void m69950V9() {
        m69929W9(this.f64253t.isChecked());
        this.f64255v.m73367P(!this.f64253t.isChecked());
        m69953y9();
        this.f64251r.notifyDataSetChanged();
    }

    /* renamed from: Y9 */
    public void m69951Y9() {
        new CustomerDialog(getActivity()).m24858C(this.f64255v.m73386u() != C10883e.f36858h0 ? getString(C8207R.string.note_batch_edit_delete_notice) : getString(C8207R.string.notebook_without_recyclebin_delete_notice)).m24864I(getString(C8207R.string.cancel), null).m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC17878e()).show();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        NoteBatchEditViewModel noteBatchEditViewModel = this.f64255v;
        if (noteBatchEditViewModel != null && noteBatchEditViewModel.m73358G()) {
            getActivity().setResult(-1);
        }
        getActivity().finish();
        return super.onBackPressed();
    }

    /* renamed from: x9 */
    public final void m69952x9(boolean isEmpty) {
        if (isEmpty) {
            this.f64253t.setClickable(false);
            this.f64253t.setTextColor(-6710887);
        } else {
            this.f64253t.setClickable(true);
            this.f64253t.setTextColor(-16737793);
        }
    }

    /* renamed from: y9 */
    public final void m69953y9() {
        if (this.f64255v.m73361J()) {
            this.f64254u.setBackgroundColor(Color.parseColor(WheelView.f45512z));
            this.f64246m.setClickable(false);
            this.f64247n.setClickable(false);
            this.f64246m.setTextColor(Color.parseColor("#999999"));
            this.f64237E.setVisibility(0);
            this.f64247n.setTextColor(Color.parseColor("#999999"));
            this.f64236D.setVisibility(0);
            this.f64246m.setBackgroundColor(Color.parseColor("#f5f6f8"));
            this.f64247n.setBackgroundColor(Color.parseColor("#f5f6f8"));
            this.f64252s.setVisibility(8);
            return;
        }
        this.f64254u.setBackgroundColor(Color.parseColor("#65a5e5"));
        this.f64246m.setClickable(true);
        this.f64247n.setClickable(true);
        this.f64246m.setTextColor(-1);
        this.f64237E.setVisibility(8);
        this.f64247n.setTextColor(-1);
        this.f64236D.setVisibility(8);
        this.f64246m.setBackgroundColor(getResources().getColor(C8207R.color.download_subscript_text));
        this.f64247n.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
        if (this.f64255v.m73386u() == C10883e.f36858h0) {
            this.f64240H.setVisibility(0);
            this.f64252s.setVisibility(8);
        } else {
            this.f64252s.setVisibility(0);
            this.f64240H.setVisibility(8);
            m69948S9();
        }
    }

    /* renamed from: F9 */
    private void m69918F9() {
        Bundle arguments = getArguments();
        Intent intent = new Intent(getActivity(), (Class<?>) NoteBatchEditSearchActivity.class);
        intent.putExtras(arguments);
        C12265d.m47318b().m47322e("selNoteBookList", this.f64255v.m73388w());
        C12265d.m47318b().m47322e("selNoteList", this.f64255v.m73387v());
        startActivityForResult(intent, f64229J);
    }

    /* renamed from: I9 */
    private void m69921I9() {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        Bundle arguments = getArguments();
        ArrayList arrayList = (ArrayList) C12265d.m47318b().m47321d("selNoteList");
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f64255v.m73387v().addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) C12265d.m47318b().m47321d("selNoteBookList");
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            this.f64255v.m73388w().addAll(arrayList2);
        }
        C12265d.m47318b().m47320c("selNoteBookList");
        C12265d.m47318b().m47320c("selNoteList");
        if (arguments != null) {
            NoteBook noteBook = (NoteBook) arguments.getParcelable("pNoteBook");
            int i11 = arguments.getInt("openedState", -1);
            int i12 = arguments.getInt(C10883e.f36843a);
            ArrayList arrayList3 = new ArrayList();
            String string = arguments.getString("_note_data_holder_id");
            if (!TextUtils.isEmpty(string) && (dataHolderM31229e = DataHolder.m31229e(string, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                arrayList3.addAll(selectNoteData);
            }
            this.f64255v.m73352A().clear();
            this.f64255v.m73352A().addAll(arrayList3);
            this.f64255v.m73373V(noteBook);
            this.f64255v.m73368Q(i12);
            this.f64255v.m73375X(i11);
        }
        this.f64255v.m73376Y(this.f27009e);
    }

    /* renamed from: z9 */
    private void m69943z9() {
        C32825f.m133578j().m133591i(getContext().getApplicationContext(), NoteBook.SHARE_TO_PERSONAL).observe(this, new C17877d());
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        NoteBatchEditViewModel noteBatchEditViewModel = this.f64255v;
        if (noteBatchEditViewModel == null) {
            return;
        }
        noteBatchEditViewModel.m73370S(keyword);
        m69925M9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
        NoteBatchEditViewModel noteBatchEditViewModel = this.f64255v;
        if (noteBatchEditViewModel != null) {
            noteBatchEditViewModel.m73376Y(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m69921I9();
        m69922J9();
        m69920H9();
        m69919G9();
        m69927P9();
        m69924L9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 662) {
            if (resultCode == -1) {
                C6518a.m23606k(getContext(), "移动成功").m23623s();
                m69928T9();
                return;
            }
            return;
        }
        if (requestCode == 663) {
            if (resultCode == -1) {
                this.f64255v.m73369R(true);
                onBackPressed();
                return;
            }
            return;
        }
        if (requestCode == 665) {
            if (resultCode == -1) {
                this.f64255v.m73369R(true);
                onBackPressed();
                return;
            }
            return;
        }
        if (requestCode == 664 && resultCode == -1) {
            this.f64255v.m73369R(true);
            onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f64243j) {
            onBackPressed();
        } else if (v11 == this.f64244k) {
            m69949U9();
        } else if (v11 != this.f64233A && v11 != this.f64246m) {
            if (v11 != this.f64259z && v11 != this.f64247n) {
                if (v11 == this.f64234B) {
                    m69930X9();
                } else if (v11 == this.f64235C) {
                    m69943z9();
                } else if (v11 == this.f64253t) {
                    m69950V9();
                } else if (v11 == this.f64257x) {
                    m69918F9();
                }
            } else {
                m69916D9();
            }
        } else {
            m69945N9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f64255v = (NoteBatchEditViewModel) new ViewModelProvider(this).get(NoteBatchEditViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_batch_edit, (ViewGroup) null);
        SearchBar searchBar = (SearchBar) inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f64257x = searchBar;
        searchBar.setMode(C16970h.m65784f());
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Object itemAtPosition = parent.getItemAtPosition(position);
        if (itemAtPosition == null) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        this.f64255v.m73379l(itemAtPosition);
        m69953y9();
        if (this.f64255v.m73360I()) {
            m69929W9(false);
        } else {
            m69929W9(true);
        }
        this.f64251r.notifyDataSetChanged();
        NBSActionInstrumentation.onItemClickExit();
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
        m69923K9(view);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
