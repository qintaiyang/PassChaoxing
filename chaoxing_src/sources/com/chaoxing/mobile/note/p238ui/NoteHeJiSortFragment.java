package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17385s;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.widget.C18983g0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1119yd.C41628a;
import p678j9.C35109t;
import p963tb.C40266a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiSortFragment extends BaseFragment implements View.OnClickListener, DragSortListView.InterfaceC29071j {

    /* renamed from: e */
    public View f64794e;

    /* renamed from: f */
    public View f64795f;

    /* renamed from: g */
    public DragSortListView f64796g;

    /* renamed from: h */
    public Button f64797h;

    /* renamed from: i */
    public Button f64798i;

    /* renamed from: j */
    public TextView f64799j;

    /* renamed from: k */
    public C18501d0 f64800k;

    /* renamed from: o */
    public C17385s f64804o;

    /* renamed from: p */
    public C17334f f64805p;

    /* renamed from: q */
    public C17337i f64806q;

    /* renamed from: r */
    public NoteBook f64807r;

    /* renamed from: s */
    public View f64808s;

    /* renamed from: v */
    public NoteHeJiSortViewModel f64811v;

    /* renamed from: w */
    public Activity f64812w;

    /* renamed from: l */
    public ArrayList<NoteInfo> f64801l = new ArrayList<>();

    /* renamed from: m */
    public ArrayList<NoteBook> f64802m = new ArrayList<>();

    /* renamed from: n */
    public ArrayList<Parcelable> f64803n = new ArrayList<>();

    /* renamed from: t */
    public int f64809t = -1;

    /* renamed from: u */
    public int f64810u = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiSortFragment$a */
    public class C18000a implements Observer<List<Parcelable>> {
        public C18000a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<Parcelable> list) {
            NoteHeJiSortFragment.this.f64795f.setVisibility(8);
            NoteHeJiSortFragment.this.f64803n.clear();
            if (list != null && !list.isEmpty()) {
                NoteHeJiSortFragment.this.f64803n.addAll(list);
            }
            NoteHeJiSortFragment.this.f64800k.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiSortFragment$b */
    public class C18001b implements Observer<C35109t<TData<String>>> {
        public C18001b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<TData<String>> tDataResponse) {
            NoteHeJiSortFragment.this.f64795f.setVisibility(8);
            if (!tDataResponse.isSuccessful()) {
                String strM168537a = C41628a.m168537a(tDataResponse.m139289q());
                if (TextUtils.isEmpty(strM168537a)) {
                    return;
                }
                C6518a.m23606k(NoteHeJiSortFragment.this.getContext(), strM168537a).m23623s();
                return;
            }
            TData<String> tDataM139286g = tDataResponse.m139286g();
            if (tDataM139286g == null || tDataM139286g.getResult() != 1) {
                C6518a.m23606k(NoteHeJiSortFragment.this.getContext(), (tDataM139286g == null || TextUtils.isEmpty(tDataM139286g.getErrorMsg())) ? C40266a.f146609h : tDataM139286g.getErrorMsg()).m23623s();
            } else {
                NoteHeJiSortFragment.this.m70548K9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiSortFragment$c */
    public class C18002c implements InterfaceC40499d<Object> {
        public C18002c() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            C17373o.m67576n(NoteHeJiSortFragment.this.f64812w).m67592x();
            C17373o.m67576n(NoteHeJiSortFragment.this.f64812w).m67591w();
            NoteHeJiSortFragment.this.f64812w.setResult(-1);
            NoteHeJiSortFragment.this.f64812w.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiSortFragment$d */
    public class C18003d implements InterfaceC40498c<Object> {
        public C18003d() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (Parcelable parcelable : NoteHeJiSortFragment.this.f64811v.m70614q()) {
                if (parcelable instanceof NoteBook) {
                    NoteBook noteBook = (NoteBook) parcelable;
                    if (TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        C17334f.m67173u(NoteHeJiSortFragment.this.getContext()).m67220o0(noteBook);
                    }
                } else if (parcelable instanceof NoteInfo) {
                    NoteInfo noteInfo = (NoteInfo) parcelable;
                    if (TextUtils.equals(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        C17337i.m67293t(NoteHeJiSortFragment.this.getContext()).m67320e0(noteInfo);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiSortFragment$e */
    public class C18004e implements C18983g0.i {
        public C18004e() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.i
        /* renamed from: a */
        public void mo70578a() {
            if (NoteHeJiSortFragment.this.f64810u == 2) {
                return;
            }
            NoteHeJiSortFragment.this.f64799j.setText(NoteHeJiSortFragment.this.getString(C8207R.string.note_unit_PresstoMove));
            NoteHeJiSortFragment.this.f64810u = 2;
            NoteHeJiSortFragment noteHeJiSortFragment = NoteHeJiSortFragment.this;
            noteHeJiSortFragment.m70570u9(noteHeJiSortFragment.f64810u);
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.i
        /* renamed from: b */
        public void mo70579b() {
            if (NoteHeJiSortFragment.this.f64810u == 1) {
                return;
            }
            NoteHeJiSortFragment.this.f64810u = 1;
            NoteHeJiSortFragment.this.f64799j.setText(NoteHeJiSortFragment.this.getString(C8207R.string.note_PresstoMove));
            NoteHeJiSortFragment noteHeJiSortFragment = NoteHeJiSortFragment.this;
            noteHeJiSortFragment.m70570u9(noteHeJiSortFragment.f64810u);
        }
    }

    /* renamed from: t9 */
    public final boolean m70569t9(NoteBook oldPosNoteBook, NoteBook newPosNoteBook) {
        return (oldPosNoteBook == null || newPosNoteBook == null || (newPosNoteBook.getHejiLevel() + m70575z9(oldPosNoteBook)) - 1 > 3 || m70565H9(oldPosNoteBook, newPosNoteBook)) ? false : true;
    }

    /* renamed from: u9 */
    public final void m70570u9(int sortMode) {
        if (sortMode == 1) {
            this.f64800k.m72601p(1);
            this.f64803n.clear();
            this.f64803n.addAll(this.f64811v.m70614q());
            this.f64800k.notifyDataSetChanged();
            return;
        }
        if (sortMode == 2) {
            this.f64800k.m72601p(2);
            this.f64803n.clear();
            this.f64803n.addAll(m70561C9());
            this.f64800k.notifyDataSetChanged();
        }
    }

    /* renamed from: G9 */
    private void m70545G9(View rootView) {
        this.f64796g = (DragSortListView) rootView.findViewById(C8207R.id.listView);
        this.f64799j = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f64797h = (Button) rootView.findViewById(C8207R.id.btnLeft);
        Button button = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f64798i = button;
        button.setText(getString(C8207R.string.grouplist_PresstoMoveFinish));
        this.f64798i.setTextColor(Color.parseColor("#999999"));
        this.f64798i.setOnClickListener(this);
        this.f64798i.setClickable(false);
        this.f64798i.setVisibility(0);
        this.f64795f = rootView.findViewById(C8207R.id.vsWait);
        this.f64808s = rootView.findViewById(C8207R.id.edit_container);
        this.f64799j.setText(getString(C8207R.string.note_PresstoMove));
        this.f64799j.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f64799j.setCompoundDrawablePadding(12);
        this.f64799j.setOnClickListener(this);
        this.f64797h.setVisibility(0);
        this.f64797h.setOnClickListener(this);
        this.f64796g.setDropListener(this);
    }

    /* renamed from: J9 */
    public static NoteHeJiSortFragment m70547J9(Bundle bundle) {
        NoteHeJiSortFragment noteHeJiSortFragment = new NoteHeJiSortFragment();
        noteHeJiSortFragment.setArguments(bundle);
        return noteHeJiSortFragment;
    }

    /* renamed from: A9 */
    public final double m70559A9(NoteBook newNoteBook) {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        double dMax = 1.0d;
        if (arrayListM70614q != null && !arrayListM70614q.isEmpty()) {
            for (Parcelable parcelable : arrayListM70614q) {
                if (parcelable instanceof NoteBook) {
                    NoteBook noteBook = (NoteBook) parcelable;
                    if (TextUtils.equals(noteBook.getPcid(), newNoteBook.getCid())) {
                        dMax = Math.max(noteBook.getSort(), dMax);
                    }
                } else if (parcelable instanceof Note) {
                    Note note = (Note) parcelable;
                    if (TextUtils.equals(note.getNotebookCid(), newNoteBook.getCid())) {
                        dMax = Math.max(note.getSort(), dMax);
                    }
                }
            }
        }
        return dMax;
    }

    /* renamed from: B9 */
    public final double m70560B9(NoteBook newNoteBook, boolean isPre) {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        double sort = 0.0d;
        if (arrayListM70614q != null && !arrayListM70614q.isEmpty()) {
            boolean z11 = false;
            for (Parcelable parcelable : arrayListM70614q) {
                if (parcelable instanceof NoteBook) {
                    NoteBook noteBook = (NoteBook) parcelable;
                    if (TextUtils.equals(noteBook.getPcid(), newNoteBook.getPcid()) && !TextUtils.equals(noteBook.getCid(), newNoteBook.getCid())) {
                        sort = noteBook.getSort();
                        if (z11) {
                            return sort;
                        }
                    } else if (TextUtils.equals(noteBook.getCid(), newNoteBook.getCid())) {
                        if (isPre) {
                            break;
                        }
                        z11 = true;
                    }
                    if (z11 && noteBook.getHejiLevel() < newNoteBook.getHejiLevel()) {
                        return sort;
                    }
                } else if (parcelable instanceof Note) {
                    Note note = (Note) parcelable;
                    if (TextUtils.equals(note.getNotebookCid(), newNoteBook.getPcid())) {
                        sort = note.getSort();
                    }
                }
            }
        }
        return sort;
    }

    /* renamed from: C9 */
    public final List<Parcelable> m70561C9() {
        ArrayList arrayList = new ArrayList();
        Iterator<Parcelable> it = this.f64811v.m70614q().iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: D9 */
    public final NoteBook m70562D9(String pcid) {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        if (arrayListM70614q == null || arrayListM70614q.isEmpty()) {
            return null;
        }
        for (Parcelable parcelable : arrayListM70614q) {
            if (parcelable instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) parcelable;
                if (TextUtils.equals(noteBook.getCid(), pcid)) {
                    return noteBook;
                }
            }
        }
        return null;
    }

    /* renamed from: E9 */
    public final int m70563E9(Parcelable mParcelable) {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        if (arrayListM70614q == null || arrayListM70614q.isEmpty()) {
            return -1;
        }
        for (int i11 = 0; i11 < arrayListM70614q.size(); i11++) {
            if (mParcelable.equals(arrayListM70614q.get(i11))) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: F9 */
    public final String m70564F9() {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        if (arrayListM70614q == null || arrayListM70614q.isEmpty()) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        for (Parcelable parcelable : arrayListM70614q) {
            if (parcelable instanceof Note) {
                Note note = (Note) parcelable;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cid", note.getCid());
                    jSONObject.put("resourceType", 0);
                    jSONObject.put("sort", note.getSort());
                    jSONObject.put("pcid", note.getNotebookCid());
                    jSONArray.put(jSONObject);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            } else if (parcelable instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) parcelable;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("cid", noteBook.getCid());
                    jSONObject2.put("resourceType", 3);
                    jSONObject2.put("sort", noteBook.getSort());
                    jSONObject2.put("pcid", noteBook.getPcid());
                    jSONArray.put(jSONObject2);
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
        }
        return jSONArray.toString();
    }

    /* renamed from: H9 */
    public final boolean m70565H9(NoteBook oldPosNoteBook, NoteBook newPosNoteBook) {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        if (arrayListM70614q == null || arrayListM70614q.isEmpty()) {
            return false;
        }
        int i11 = -1;
        for (Parcelable parcelable : arrayListM70614q) {
            if (parcelable instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) parcelable;
                int hejiLevel = noteBook.getHejiLevel();
                if (TextUtils.equals(noteBook.getCid(), oldPosNoteBook.getCid())) {
                    i11 = hejiLevel;
                } else if (i11 < 0) {
                    continue;
                } else {
                    if (hejiLevel <= i11) {
                        return false;
                    }
                    if (TextUtils.equals(noteBook.getCid(), newPosNoteBook.getCid())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: L9 */
    public final void m70566L9(View v11) {
        C18983g0 c18983g0 = new C18983g0();
        c18983g0.m74735m(new C18004e());
        PopupWindow popupWindowM74729g = c18983g0.m74729g(getActivity());
        popupWindowM74729g.showAsDropDown(v11, (int) C6514d.m23592a(getContext(), -5.0f), (int) C6514d.m23592a(getContext(), -10.0f), 81);
        C6778g.m24682d().m24684b(popupWindowM74729g);
    }

    /* renamed from: N9 */
    public final void m70568N9() {
        if (this.f64811v.m70610m() == null) {
            this.f64812w.finish();
            return;
        }
        this.f64795f.setVisibility(0);
        try {
            NoteHeJiSortViewModel noteHeJiSortViewModel = this.f64811v;
            noteHeJiSortViewModel.m70597Q(noteHeJiSortViewModel.m70610m().getCreaterPuid(), m70564F9(), this.f64811v.m70610m().getCid()).observe(getViewLifecycleOwner(), new C18001b());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        Parcelable parcelable;
        if (from == to2) {
            return;
        }
        Parcelable parcelable2 = this.f64803n.get(from);
        Parcelable parcelable3 = this.f64803n.get(to2);
        if (parcelable2 instanceof Note) {
            if (to2 == 0) {
                return;
            }
            Note note = (Note) parcelable2;
            if (parcelable3 instanceof Note) {
                Note note2 = (Note) parcelable3;
                if (to2 > from) {
                    int i11 = to2 + 1;
                    parcelable = i11 <= this.f64803n.size() - 1 ? this.f64803n.get(i11) : null;
                    note.setNotebookCid(note2.getNotebookCid());
                    note.setHejiLevel(note2.getHejiLevel());
                    double sort = note2.getSort();
                    if (parcelable == null) {
                        note.setSort(sort + 1.0d);
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    } else if (parcelable instanceof Note) {
                        note.setSort((((Note) parcelable).getSort() + sort) / 2.0d);
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    } else if (parcelable instanceof NoteBook) {
                        NoteBook noteBook = (NoteBook) parcelable;
                        if (note2.getHejiLevel() == noteBook.getHejiLevel()) {
                            note.setSort((note2.getSort() + noteBook.getSort()) / 2.0d);
                        } else {
                            note.setSort(note2.getSort() + 1.0d);
                        }
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    }
                } else {
                    Parcelable parcelable4 = this.f64803n.get(to2 - 1);
                    double sort2 = note2.getSort();
                    if (parcelable4 instanceof Note) {
                        note.setSort((((Note) parcelable4).getSort() + sort2) / 2.0d);
                        note.setNotebookCid(note2.getNotebookCid());
                        note.setHejiLevel(note2.getHejiLevel());
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    } else if (parcelable4 instanceof NoteBook) {
                        NoteBook noteBook2 = (NoteBook) parcelable4;
                        note.setNotebookCid(noteBook2.getCid());
                        note.setHejiLevel(noteBook2.getHejiLevel() + 1);
                        if (noteBook2.getHejiLevel() >= note2.getHejiLevel()) {
                            note.setSort(1.0d);
                        } else {
                            note.setSort(sort2 / 2.0d);
                        }
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    }
                }
            } else if (parcelable3 instanceof NoteBook) {
                NoteBook noteBook3 = (NoteBook) parcelable3;
                if (to2 > from) {
                    int i12 = to2 + 1;
                    parcelable = i12 <= this.f64803n.size() - 1 ? this.f64803n.get(i12) : null;
                    if (parcelable == null) {
                        note.setNotebookCid(noteBook3.getCid());
                        note.setHejiLevel(noteBook3.getHejiLevel() + 1);
                        note.setSort(1.0d);
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    } else if (parcelable instanceof Note) {
                        Note note3 = (Note) parcelable;
                        note.setNotebookCid(note3.getNotebookCid());
                        note.setHejiLevel(note3.getHejiLevel());
                        note.setSort(note3.getSort() / 2.0d);
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    } else if (parcelable instanceof NoteBook) {
                        NoteBook noteBook4 = (NoteBook) parcelable;
                        note.setNotebookCid(noteBook3.getCid());
                        note.setHejiLevel(noteBook3.getHejiLevel() + 1);
                        if (noteBook3.getHejiLevel() >= noteBook4.getHejiLevel()) {
                            note.setSort(1.0d);
                        } else {
                            note.setSort(noteBook4.getSort() / 2.0d);
                        }
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    }
                } else {
                    Parcelable parcelable5 = this.f64803n.get(to2 - 1);
                    if (parcelable5 instanceof Note) {
                        Note note4 = (Note) parcelable5;
                        note.setNotebookCid(note4.getNotebookCid());
                        note.setHejiLevel(note4.getHejiLevel());
                        if (note4.getHejiLevel() == noteBook3.getHejiLevel()) {
                            note.setSort((note4.getSort() + noteBook3.getSort()) / 2.0d);
                        } else {
                            note.setSort(note4.getSort() + 1.0d);
                        }
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    } else if (parcelable5 instanceof NoteBook) {
                        NoteBook noteBook5 = (NoteBook) parcelable5;
                        if (noteBook5.getHejiLevel() >= noteBook3.getHejiLevel()) {
                            note.setSort(1.0d);
                        } else if (noteBook5.getHejiLevel() < noteBook3.getHejiLevel()) {
                            note.setSort(noteBook3.getSort() / 2.0d);
                        }
                        note.setHejiLevel(noteBook5.getHejiLevel() + 1);
                        note.setNotebookCid(noteBook5.getCid());
                        m70572w9(m70563E9(parcelable2), m70563E9(parcelable3));
                    }
                }
            }
        } else if (parcelable2 instanceof NoteBook) {
            NoteBook noteBook6 = (NoteBook) parcelable2;
            if (parcelable3 instanceof Note) {
                return;
            }
            if (parcelable3 instanceof NoteBook) {
                NoteBook noteBook7 = (NoteBook) parcelable3;
                if (to2 == 0) {
                    if (noteBook6.getHejiLevel() != noteBook7.getHejiLevel() || !m70569t9(noteBook6, noteBook7)) {
                        C6518a.m23606k(getContext(), "无效操作").m23623s();
                        return;
                    } else {
                        noteBook6.setPcid(noteBook7.getPcid());
                        noteBook6.setSort(noteBook7.getSort() / 2.0d);
                        m70571v9(noteBook6, noteBook7, 0, true);
                    }
                } else if (to2 > from) {
                    int i13 = to2 + 1;
                    parcelable = i13 <= this.f64803n.size() - 1 ? this.f64803n.get(i13) : null;
                    if (parcelable == null) {
                        if (m70565H9(noteBook6, noteBook7)) {
                            C6518a.m23606k(getContext(), "无效操作").m23623s();
                            return;
                        }
                        if (noteBook6.getHejiLevel() == noteBook7.getHejiLevel()) {
                            noteBook6.setSort(noteBook7.getSort() + 1.0d);
                            noteBook6.setPcid(noteBook7.getPcid());
                            m70571v9(noteBook6, noteBook7, 0, false);
                        } else if (noteBook6.getHejiLevel() - noteBook7.getHejiLevel() == 1) {
                            noteBook6.setSort(m70559A9(noteBook7) + 1.0d);
                            noteBook6.setPcid(noteBook7.getCid());
                            m70571v9(noteBook6, noteBook7, 0, false);
                        } else {
                            if (noteBook7.getHejiLevel() - noteBook6.getHejiLevel() != 1) {
                                C6518a.m23606k(getContext(), "无效操作").m23623s();
                                return;
                            }
                            NoteBook noteBookM70562D9 = m70562D9(noteBook7.getPcid());
                            if (noteBookM70562D9 != null) {
                                noteBook6.setPcid(noteBookM70562D9.getPcid());
                                noteBook6.setSort(m70560B9(noteBookM70562D9, false) + 1.0d);
                                m70571v9(noteBook6, noteBookM70562D9, 0, false);
                            }
                        }
                    } else if (parcelable instanceof NoteBook) {
                        if (m70565H9(noteBook6, noteBook7)) {
                            C6518a.m23606k(getContext(), "无效操作").m23623s();
                            return;
                        } else if (!m70567M9(noteBook7, (NoteBook) parcelable, noteBook6)) {
                            C6518a.m23606k(getContext(), "无效操作").m23623s();
                            return;
                        }
                    }
                } else {
                    Parcelable parcelable6 = this.f64803n.get(to2 - 1);
                    if (parcelable6 instanceof NoteBook) {
                        if (m70565H9(noteBook6, noteBook7)) {
                            C6518a.m23606k(getContext(), "无效操作").m23623s();
                            return;
                        } else if (!m70567M9((NoteBook) parcelable6, noteBook7, noteBook6)) {
                            C6518a.m23606k(getContext(), "无效操作").m23623s();
                            return;
                        }
                    }
                }
            }
        }
        this.f64798i.setTextColor(Color.parseColor("#0099ff"));
        this.f64798i.setClickable(true);
        m70570u9(this.f64810u);
    }

    /* renamed from: v9 */
    public final void m70571v9(NoteBook oldNoteBook, NoteBook newNoteBook, int diffLevel, boolean isAddBefore) {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        if (arrayListM70614q == null || arrayListM70614q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = -1;
        int i12 = 0;
        while (i12 < arrayListM70614q.size()) {
            Parcelable parcelable = arrayListM70614q.get(i12);
            if (parcelable instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) parcelable;
                int hejiLevel = noteBook.getHejiLevel();
                if (TextUtils.equals(noteBook.getCid(), oldNoteBook.getCid())) {
                    noteBook.setHejiLevel(noteBook.getHejiLevel() + diffLevel);
                    arrayListM70614q.remove(parcelable);
                    arrayList.add(parcelable);
                    i12--;
                    i11 = hejiLevel;
                } else if (i11 < 0) {
                    continue;
                } else {
                    if (hejiLevel <= i11) {
                        break;
                    }
                    noteBook.setHejiLevel(noteBook.getHejiLevel() + diffLevel);
                    arrayListM70614q.remove(parcelable);
                    arrayList.add(parcelable);
                    i12--;
                }
            } else if (i11 >= 0) {
                if (parcelable instanceof Note) {
                    Note note = (Note) parcelable;
                    note.setHejiLevel(note.getHejiLevel() + diffLevel);
                }
                arrayListM70614q.remove(parcelable);
                arrayList.add(parcelable);
                i12--;
            }
            i12++;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (isAddBefore) {
            int iM70563E9 = m70563E9(newNoteBook);
            if (iM70563E9 >= 0) {
                arrayListM70614q.addAll(iM70563E9, arrayList);
                return;
            }
            return;
        }
        int iM70573x9 = m70573x9(newNoteBook);
        if (iM70573x9 >= 0) {
            arrayListM70614q.addAll(iM70573x9 + 1, arrayList);
        }
    }

    /* renamed from: w9 */
    public final void m70572w9(int oldIndex, int newIndex) {
        ArrayList<Parcelable> arrayListM70614q;
        if (oldIndex < 0 || newIndex < 0 || (arrayListM70614q = this.f64811v.m70614q()) == null || arrayListM70614q.isEmpty()) {
            return;
        }
        Parcelable parcelable = arrayListM70614q.get(oldIndex);
        Parcelable parcelable2 = arrayListM70614q.get(newIndex);
        if (((parcelable instanceof Note) || (parcelable2 instanceof Note)) && oldIndex < arrayListM70614q.size()) {
            arrayListM70614q.add(newIndex, arrayListM70614q.remove(oldIndex));
        }
    }

    /* renamed from: x9 */
    public final int m70573x9(NoteBook noteBook) {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        if (arrayListM70614q == null || arrayListM70614q.isEmpty()) {
            return -1;
        }
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < arrayListM70614q.size(); i13++) {
            Parcelable parcelable = arrayListM70614q.get(i13);
            if (parcelable instanceof NoteBook) {
                NoteBook noteBook2 = (NoteBook) parcelable;
                int hejiLevel = noteBook2.getHejiLevel();
                if (!TextUtils.equals(noteBook2.getCid(), noteBook.getCid())) {
                    if (i11 >= 0 && hejiLevel <= i11) {
                        break;
                    }
                } else {
                    i11 = hejiLevel;
                }
            }
            i12 = i13;
        }
        return i12;
    }

    /* renamed from: y9 */
    public final NoteBook m70574y9(NoteBook preNoteBook, NoteBook destNoteBook) {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        NoteBook noteBook = null;
        if (arrayListM70614q != null && !arrayListM70614q.isEmpty()) {
            for (Parcelable parcelable : arrayListM70614q) {
                if (parcelable instanceof NoteBook) {
                    NoteBook noteBook2 = (NoteBook) parcelable;
                    if (TextUtils.equals(noteBook2.getCid(), preNoteBook.getCid())) {
                        break;
                    }
                    if (noteBook2.getHejiLevel() == destNoteBook.getHejiLevel() && !TextUtils.equals(noteBook2.getCid(), destNoteBook.getCid())) {
                        noteBook = noteBook2;
                    }
                }
            }
        }
        return noteBook;
    }

    /* renamed from: z9 */
    public final int m70575z9(NoteBook noteBook) {
        ArrayList<Parcelable> arrayListM70614q = this.f64811v.m70614q();
        int i11 = 1;
        if (arrayListM70614q != null && !arrayListM70614q.isEmpty()) {
            int i12 = -1;
            int i13 = -1;
            for (Parcelable parcelable : arrayListM70614q) {
                if (parcelable instanceof NoteBook) {
                    NoteBook noteBook2 = (NoteBook) parcelable;
                    int hejiLevel = noteBook2.getHejiLevel();
                    if (TextUtils.equals(noteBook2.getCid(), noteBook.getCid())) {
                        i12 = hejiLevel;
                        i13 = i12;
                    } else if (i12 >= 0 && i13 >= 0) {
                        if (hejiLevel <= i12) {
                            break;
                        }
                        if (hejiLevel > i13) {
                            i11++;
                            i13 = hejiLevel;
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* renamed from: I9 */
    private void m70546I9() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        if (this.f64811v.m70614q().isEmpty()) {
            this.f64795f.setVisibility(0);
        }
        try {
            this.f64811v.m70581A().observe(getViewLifecycleOwner(), new C18000a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m70548K9() {
        try {
            C40496a.m164886b().mo31222a(new C18003d()).mo31204a(getViewLifecycleOwner(), new C18002c());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: M9 */
    public final boolean m70567M9(NoteBook preNoteBook, NoteBook nextNoteBook, NoteBook destNoteBook) {
        double sort;
        double sort2;
        if (destNoteBook.getHejiLevel() == preNoteBook.getHejiLevel()) {
            if (preNoteBook.getHejiLevel() == nextNoteBook.getHejiLevel()) {
                destNoteBook.setPcid(preNoteBook.getPcid());
                destNoteBook.setSort((nextNoteBook.getSort() + m70560B9(nextNoteBook, true)) / 2.0d);
                m70571v9(destNoteBook, nextNoteBook, 0, true);
                return true;
            }
            if (preNoteBook.getHejiLevel() < nextNoteBook.getHejiLevel()) {
                destNoteBook.setPcid(preNoteBook.getPcid());
                double dM70560B9 = m70560B9(preNoteBook, false);
                if (dM70560B9 == preNoteBook.getSort()) {
                    sort2 = dM70560B9 + 1.0d;
                } else {
                    sort2 = (preNoteBook.getSort() + dM70560B9) / 2.0d;
                }
                destNoteBook.setSort(sort2);
                m70571v9(destNoteBook, preNoteBook, 0, false);
                return true;
            }
            if (preNoteBook.getHejiLevel() > nextNoteBook.getHejiLevel()) {
                destNoteBook.setPcid(preNoteBook.getPcid());
                destNoteBook.setSort(m70560B9(nextNoteBook, false) + 1.0d);
                m70571v9(destNoteBook, nextNoteBook, 0, true);
                return true;
            }
        } else {
            if (destNoteBook.getHejiLevel() - preNoteBook.getHejiLevel() == 1) {
                if (nextNoteBook.getHejiLevel() == destNoteBook.getHejiLevel()) {
                    destNoteBook.setSort((m70560B9(nextNoteBook, true) + nextNoteBook.getSort()) / 2.0d);
                    destNoteBook.setPcid(preNoteBook.getCid());
                    m70571v9(destNoteBook, nextNoteBook, 0, true);
                    return true;
                }
                destNoteBook.setSort(m70559A9(preNoteBook) + 1.0d);
                destNoteBook.setPcid(preNoteBook.getCid());
                m70571v9(destNoteBook, preNoteBook, 0, false);
                return true;
            }
            if (destNoteBook.getHejiLevel() - preNoteBook.getHejiLevel() >= 2) {
                return false;
            }
            NoteBook noteBookM70574y9 = m70574y9(preNoteBook, destNoteBook);
            if (noteBookM70574y9 != null) {
                destNoteBook.setPcid(noteBookM70574y9.getPcid());
                double dM70560B92 = m70560B9(noteBookM70574y9, false);
                if (dM70560B92 == noteBookM70574y9.getSort()) {
                    sort = dM70560B92 + 1.0d;
                } else {
                    sort = (noteBookM70574y9.getSort() + dM70560B92) / 2.0d;
                }
                destNoteBook.setSort(sort);
                m70571v9(destNoteBook, noteBookM70574y9, 0, false);
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f64811v = (NoteHeJiSortViewModel) new ViewModelProvider(this).get(NoteHeJiSortViewModel.class);
        this.f64804o = new C17385s(this.f64812w);
        this.f64805p = C17334f.m67173u(this.f64812w);
        this.f64806q = C17337i.m67293t(this.f64812w);
        Bundle arguments = getArguments();
        if (arguments != null) {
            NoteBook noteBook = (NoteBook) arguments.getParcelable("noteBook");
            this.f64807r = noteBook;
            this.f64811v.m70592L(noteBook);
            this.f64811v.m70586F(arguments.getString(NoteHeJiInfoFragment.f64441M));
        }
        if (this.f64807r == null) {
            getActivity().finish();
            return;
        }
        C18501d0 c18501d0 = new C18501d0(this.f64812w);
        this.f64800k = c18501d0;
        c18501d0.m72597l(this.f64803n);
        this.f64800k.m72601p(this.f64810u);
        this.f64800k.m72593h(this.f64801l);
        this.f64800k.m72594i(this.f64802m);
        this.f64796g.setAdapter((ListAdapter) this.f64800k);
        m70546I9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.f64812w = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f64797h) {
            this.f64812w.finish();
        } else if (v11 == this.f64798i) {
            m70568N9();
        } else {
            TextView textView = this.f64799j;
            if (v11 == textView) {
                m70566L9(textView);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_heji_sort, (ViewGroup) null);
        m70545G9(viewInflate);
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
}
