package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import bi.C2979d;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.C17381o;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.C18553q0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import p899qv.C39327a;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShowNoteHeJiPageFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: D */
    public static final int f66370D = 65300;

    /* renamed from: A */
    public boolean f66371A = false;

    /* renamed from: B */
    public CToolbar.InterfaceC8173c f66372B = new C18451a();

    /* renamed from: C */
    public final ViewPager2.OnPageChangeCallback f66373C = new C18455e();

    /* renamed from: e */
    public ViewPager2 f66374e;

    /* renamed from: f */
    public ActionView f66375f;

    /* renamed from: g */
    public ActionView f66376g;

    /* renamed from: h */
    public ActionView f66377h;

    /* renamed from: i */
    public AppCompatTextView f66378i;

    /* renamed from: j */
    public CToolbar f66379j;

    /* renamed from: k */
    public ShowNoteHeJiPagePagerAdapter f66380k;

    /* renamed from: l */
    public ArrayList<NoteInfo> f66381l;

    /* renamed from: m */
    public String f66382m;

    /* renamed from: n */
    public NoteBook f66383n;

    /* renamed from: o */
    public NoteBook f66384o;

    /* renamed from: p */
    public int f66385p;

    /* renamed from: q */
    public int f66386q;

    /* renamed from: r */
    public View f66387r;

    /* renamed from: s */
    public TextView f66388s;

    /* renamed from: t */
    public Button f66389t;

    /* renamed from: u */
    public Button f66390u;

    /* renamed from: v */
    public TextView f66391v;

    /* renamed from: w */
    public TextView f66392w;

    /* renamed from: x */
    public Button f66393x;

    /* renamed from: y */
    public ImageView f66394y;

    /* renamed from: z */
    public View f66395z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPageFragment$a */
    public class C18451a implements CToolbar.InterfaceC8173c {
        public C18451a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == ShowNoteHeJiPageFragment.this.f66379j.getLeftAction()) {
                ShowNoteHeJiPageFragment.this.getActivity().onBackPressed();
                return;
            }
            if (actionView == ShowNoteHeJiPageFragment.this.f66379j.getRightAction2()) {
                ShowNoteHeJiPageFragment.this.m72335ia();
                return;
            }
            if (actionView == ShowNoteHeJiPageFragment.this.f66379j.getTitleView()) {
                if (ShowNoteHeJiPageFragment.this.f66383n != null) {
                    ShowNoteHeJiPageFragment showNoteHeJiPageFragment = ShowNoteHeJiPageFragment.this;
                    showNoteHeJiPageFragment.m72333Y9(showNoteHeJiPageFragment.f66383n);
                } else if (ShowNoteHeJiPageFragment.this.f66384o == null || ShowNoteHeJiPageFragment.this.f66384o.getCategory() != 5) {
                    NoteListResultFragment.m70746Ya(ShowNoteHeJiPageFragment.this.getActivity(), ShowNoteHeJiPageFragment.this.f66384o);
                } else {
                    ShowNoteHeJiPageFragment showNoteHeJiPageFragment2 = ShowNoteHeJiPageFragment.this;
                    showNoteHeJiPageFragment2.m72333Y9(showNoteHeJiPageFragment2.f66384o);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPageFragment$b */
    public class C18452b implements C18553q0.c {
        public C18452b() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18553q0.c
        /* renamed from: a */
        public void mo72378a(NoteInfo noteInfo) {
            ShowNoteHeJiPageFragment.this.m72326M9();
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18553q0.c
        /* renamed from: b */
        public void mo72379b(NoteInfo noteInfo) {
            ShowNoteHeJiPageFragment.this.m72325L9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPageFragment$c */
    public class C18453c extends C17381o {
        public C18453c() {
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: a */
        public void mo67674a(NoteInfo mNote, int visible) {
            if (mNote == null || ShowNoteHeJiPageFragment.this.m72362J9(mNote) != ShowNoteHeJiPageFragment.this.f66374e.getCurrentItem()) {
                return;
            }
            ShowNoteHeJiPageFragment.this.m72375ga(mNote, visible == 0);
            ShowNoteHeJiPageFragment.this.f66395z.setVisibility(visible == 0 ? 8 : 0);
            if (visible == 0) {
                ShowNoteHeJiPageFragment.this.f66374e.setUserInputEnabled(true);
            } else {
                ShowNoteHeJiPageFragment.this.f66374e.setUserInputEnabled(false);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: b */
        public void mo67675b(NoteInfo mNote) {
            int iM72362J9;
            if (mNote == null || (iM72362J9 = ShowNoteHeJiPageFragment.this.m72362J9(mNote)) < 0 || iM72362J9 > ShowNoteHeJiPageFragment.this.f66381l.size() - 1) {
                return;
            }
            int currentItem = ShowNoteHeJiPageFragment.this.f66374e.getCurrentItem();
            ShowNoteHeJiPageFragment.this.f66381l.remove(iM72362J9);
            ShowNoteHeJiPageFragment.this.f66380k.m72390v(iM72362J9);
            if (ShowNoteHeJiPageFragment.this.f66381l == null || ShowNoteHeJiPageFragment.this.f66381l.isEmpty()) {
                ShowNoteHeJiPageFragment.this.getActivity().finish();
                return;
            }
            if (currentItem == iM72362J9) {
                int i11 = currentItem - 1;
                ShowNoteHeJiPageFragment.this.f66374e.setCurrentItem(i11 >= 0 ? i11 : 0);
            } else {
                if (iM72362J9 > currentItem) {
                    return;
                }
                int i12 = currentItem - 1;
                ShowNoteHeJiPageFragment.this.f66374e.setCurrentItem(i12 >= 0 ? i12 : 0);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: c */
        public void mo67676c(NoteInfo mNote, boolean isLocal) {
            if (mNote == null || ShowNoteHeJiPageFragment.this.m72362J9(mNote) != ShowNoteHeJiPageFragment.this.f66374e.getCurrentItem()) {
                return;
            }
            ShowNoteHeJiPageFragment.this.m72373ea(isLocal);
            ShowNoteHeJiPageFragment.this.m72369aa(isLocal);
            ShowNoteHeJiPageFragment.this.m72370ba(mNote);
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: d */
        public void mo67677d(NoteInfo mNote) {
            if (mNote == null || ShowNoteHeJiPageFragment.this.m72362J9(mNote) != ShowNoteHeJiPageFragment.this.f66374e.getCurrentItem()) {
                return;
            }
            ShowNoteHeJiPageFragment.this.m72370ba(mNote);
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: e */
        public void mo67678e(String cid, int marginBottom) {
            if (!C26117w.m106867s(cid) && ShowNoteHeJiPageFragment.this.m72363K9(cid) == ShowNoteHeJiPageFragment.this.f66374e.getCurrentItem()) {
                ShowNoteHeJiPageFragment.this.m72371ca(marginBottom);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: f */
        public void mo67679f(String cid, CharSequence imageCount, CharSequence hint) {
            if (!C26117w.m106867s(cid) && ShowNoteHeJiPageFragment.this.m72363K9(cid) == ShowNoteHeJiPageFragment.this.f66374e.getCurrentItem()) {
                ShowNoteHeJiPageFragment.this.m72372da(imageCount, hint);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPageFragment$d */
    public class ViewOnClickListenerC18454d implements View.OnClickListener {
        public ViewOnClickListenerC18454d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShowNoteHeJiPageFragment.this.m72328O9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPageFragment$e */
    public class C18455e extends ViewPager2.OnPageChangeCallback {
        public C18455e() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            boolean zM72228ke;
            NoteInfo noteInfoM72131Ad;
            Fragment fragmentM72359G9 = ShowNoteHeJiPageFragment.this.m72359G9();
            if (fragmentM72359G9 == null) {
                return;
            }
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                ShowNoteFragmentNew showNoteFragmentNew = (ShowNoteFragmentNew) fragmentM72359G9;
                zM72228ke = showNoteFragmentNew.m71824xf();
                noteInfoM72131Ad = showNoteFragmentNew.m71753He();
                showNoteFragmentNew.m71769Tf();
            } else if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                ShowNoteFragmentNew2 showNoteFragmentNew2 = (ShowNoteFragmentNew2) fragmentM72359G9;
                zM72228ke = showNoteFragmentNew2.m72228ke();
                noteInfoM72131Ad = showNoteFragmentNew2.m72131Ad();
                showNoteFragmentNew2.m72151He();
            } else {
                zM72228ke = false;
                noteInfoM72131Ad = null;
            }
            ShowNoteHeJiPageFragment.this.m72377ja(position);
            ShowNoteHeJiPageFragment.this.f66380k.m72391x(position);
            ShowNoteHeJiPageFragment.this.m72373ea(zM72228ke);
            ShowNoteHeJiPageFragment.this.m72369aa(zM72228ke);
            ShowNoteHeJiPageFragment.this.m72370ba(noteInfoM72131Ad);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            C6335d.m22919d().mo22909i("onPageScrolled", "---position--" + position + "---positionOffset=" + positionOffset + "---positionOffsetPixels=" + positionOffsetPixels);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int state) {
        }
    }

    /* renamed from: ba */
    public void m72370ba(NoteInfo mNote) {
        if (mNote == null || mNote.getIsPraise() != 0) {
            this.f66389t.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f66389t.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        m72340la(mNote);
    }

    /* renamed from: ja */
    public final void m72377ja(int position) {
        for (int i11 = 0; i11 < this.f66380k.getItemCount(); i11++) {
            long itemId = this.f66380k.getItemId(i11);
            if (itemId == 0) {
                return;
            }
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(C39598f.f143720f + itemId);
            if (fragmentFindFragmentByTag != null) {
                if (fragmentFindFragmentByTag instanceof ShowNoteFragmentNew) {
                    ((ShowNoteFragmentNew) fragmentFindFragmentByTag).m71752Gg(position);
                } else if (fragmentFindFragmentByTag instanceof ShowNoteFragmentNew2) {
                    ((ShowNoteFragmentNew2) fragmentFindFragmentByTag).m72261wf(position);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m72325L9() {
        int currentItem = this.f66374e.getCurrentItem();
        if (currentItem == this.f66380k.getItemCount() - 1) {
            return;
        }
        this.f66374e.setCurrentItem(currentItem + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m72326M9() {
        int currentItem = this.f66374e.getCurrentItem();
        if (currentItem <= 0) {
            return;
        }
        this.f66374e.setCurrentItem(currentItem - 1);
    }

    /* renamed from: Q9 */
    private void m72329Q9() {
        this.f66374e.setOffscreenPageLimit(1);
        this.f66380k = new ShowNoteHeJiPagePagerAdapter(this);
        m72374fa();
        this.f66374e.setAdapter(this.f66380k);
        m72330R9();
    }

    /* renamed from: S9 */
    private void m72331S9() {
        if (this.f66383n != null) {
            this.f66378i.setTextColor(-13421773);
            this.f66378i.setText(this.f66383n.getName());
            this.f66378i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_subject_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        NoteBook noteBook = this.f66384o;
        if (noteBook == null || C26117w.m106867s(noteBook.getCid()) || C26117w.m106852d(this.f66384o.getCid(), "-1")) {
            this.f66378i.setText(C8207R.string.note_root);
        } else {
            this.f66378i.setText(this.f66384o.getName());
        }
        if (this.f66371A) {
            this.f66378i.setTextColor(-16737793);
        } else {
            this.f66378i.setTextColor(-13421773);
        }
        NoteBook noteBook2 = this.f66384o;
        if (noteBook2 != null && noteBook2.getCategory() == 5) {
            this.f66378i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_subject_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        NoteBook noteBook3 = this.f66384o;
        if (noteBook3 == null || noteBook3.getOpenedState() <= 0) {
            this.f66378i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f66378i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_public_icon), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: X9 */
    public static ShowNoteHeJiPageFragment m72332X9(Bundle args) {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = new ShowNoteHeJiPageFragment();
        showNoteHeJiPageFragment.setArguments(args);
        return showNoteHeJiPageFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m72333Y9(NoteBook noteBook) {
        Intent intent = new Intent(getContext(), (Class<?>) NoteHeJiInfoActivity.class);
        intent.putExtra("noteBook", noteBook);
        startActivityForResult(intent, 65300);
    }

    /* renamed from: ka */
    private void m72338ka(int count) {
        if (count <= 0) {
            this.f66391v.setVisibility(8);
        } else {
            this.f66391v.setText(C2979d.m4411b(count));
            this.f66391v.setVisibility(0);
        }
    }

    /* renamed from: la */
    private void m72340la(NoteInfo mNote) {
        if (mNote == null || !mNote.isShowPraiseCount2()) {
            this.f66391v.setVisibility(8);
        } else {
            this.f66391v.setText(mNote.getShowSpraisecount());
            this.f66391v.setVisibility(0);
        }
    }

    /* renamed from: D9 */
    public int m72356D9() {
        ArrayList<NoteInfo> arrayList = this.f66381l;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* renamed from: E9 */
    public SelectNoteData m72357E9(ArrayList<NoteInfo> hejiNotes) {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(hejiNotes);
        return selectNoteData;
    }

    /* renamed from: G9 */
    public final Fragment m72359G9() {
        long itemId = this.f66380k.getItemId(this.f66374e.getCurrentItem());
        if (itemId == 0) {
            return null;
        }
        return getChildFragmentManager().findFragmentByTag(C39598f.f143720f + itemId);
    }

    /* renamed from: H9 */
    public int m72360H9() {
        ViewPager2 viewPager2 = this.f66374e;
        if (viewPager2 == null) {
            return 0;
        }
        return viewPager2.getCurrentItem();
    }

    /* renamed from: I9 */
    public final DataHolder m72361I9(ArrayList<NoteInfo> hejiNotes) {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(m72357E9(hejiNotes)).m31238j(true);
    }

    /* renamed from: J9 */
    public final int m72362J9(Note mNote) {
        ArrayList<NoteInfo> arrayList = this.f66381l;
        if (arrayList == null || arrayList.isEmpty() || mNote == null) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f66381l.size(); i11++) {
            if (C26117w.m106852d(mNote.getCid(), this.f66381l.get(i11).getCid())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: K9 */
    public final int m72363K9(String cid) {
        ArrayList<NoteInfo> arrayList = this.f66381l;
        if (arrayList == null || arrayList.isEmpty() || C26117w.m106867s(cid)) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f66381l.size(); i11++) {
            if (C26117w.m106852d(cid, this.f66381l.get(i11).getCid())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: W9 */
    public boolean m72368W9() {
        ViewPager2 viewPager2 = this.f66374e;
        if (viewPager2 != null) {
            return viewPager2.isUserInputEnabled();
        }
        return true;
    }

    /* renamed from: aa */
    public final void m72369aa(boolean isLocal) {
        if (isLocal) {
            this.f66387r.setVisibility(8);
        } else if (C39327a.f143019Y) {
            this.f66387r.setVisibility(0);
        } else {
            this.f66387r.setVisibility(8);
        }
    }

    /* renamed from: ca */
    public final void m72371ca(int marginBottom) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f66395z.getLayoutParams();
        if (layoutParams != null) {
            int iM23592a = (int) C6514d.m23592a(getContext(), 44.0f);
            if (marginBottom < iM23592a) {
                marginBottom = iM23592a;
            }
            layoutParams.bottomMargin = marginBottom;
            this.f66395z.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: da */
    public void m72372da(CharSequence imageCount, CharSequence hint) {
        this.f66388s.setHint(hint);
        if (imageCount != null) {
            this.f66392w.setText(imageCount);
            this.f66392w.setVisibility(0);
        } else {
            this.f66392w.setVisibility(8);
            this.f66392w.setText("");
        }
    }

    /* renamed from: fa */
    public final void m72374fa() {
        this.f66380k.m72393z(new C18452b());
        this.f66380k.m72385A(new C18453c());
    }

    /* renamed from: ga */
    public void m72375ga(NoteInfo mNote, boolean showBottomBar) {
        if (!C39327a.f143019Y) {
            this.f66387r.setVisibility(8);
        } else if (mNote == null || mNote.getShowReplyPart() != 1) {
            this.f66387r.setVisibility(8);
        } else {
            this.f66387r.setVisibility(showBottomBar ? 0 : 8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f66374e.unregisterOnPageChangeCallback(this.f66373C);
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f66374e = (ViewPager2) view.findViewById(C8207R.id.vp_main_page);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.mainToolbar);
        this.f66379j = cToolbar;
        this.f66378i = cToolbar.getTitleView();
        this.f66375f = this.f66379j.getLeftAction();
        ActionView rightAction = this.f66379j.getRightAction();
        this.f66376g = rightAction;
        rightAction.setTextSize(13.0f);
        ViewGroup.LayoutParams layoutParams = this.f66376g.getLayoutParams();
        layoutParams.width = (int) C6514d.m23592a(getContext(), 44.0f);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 22.0f);
        this.f66376g.setVisibility(8);
        ActionView rightAction2 = this.f66379j.getRightAction2();
        this.f66377h = rightAction2;
        rightAction2.setVisibility(0);
        if (this.f66385p == C10883e.f36858h0) {
            this.f66377h.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.home_menu_left), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f66377h.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_shared), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.f66377h.setEnabled(false);
        this.f66377h.setClickable(false);
        this.f66377h.setVisibility(8);
        this.f66379j.setOnActionClickListener(this.f66372B);
        this.f66374e.registerOnPageChangeCallback(this.f66373C);
        View viewFindViewById = view.findViewById(C8207R.id.mainBottomBar);
        this.f66387r = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.reply_bg);
        this.f66395z = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) view.findViewById(C8207R.id.etReplyText);
        this.f66388s = textView;
        textView.setHint(getString(C8207R.string.reply_note_hint));
        this.f66388s.setFocusable(false);
        this.f66388s.setClickable(true);
        this.f66391v = (TextView) view.findViewById(C8207R.id.tv_praise_count);
        this.f66390u = (Button) view.findViewById(C8207R.id.btnShare);
        this.f66389t = (Button) view.findViewById(C8207R.id.btnPraise);
        this.f66394y = (ImageView) view.findViewById(C8207R.id.btnSelectImage);
        this.f66392w = (TextView) view.findViewById(C8207R.id.tvImageCount);
        this.f66390u.setVisibility(8);
        this.f66394y.setOnClickListener(this);
        this.f66388s.setOnClickListener(this);
        this.f66389t.setOnClickListener(this);
        this.f66390u.setOnClickListener(this);
        Button button = (Button) this.f66387r.findViewById(C8207R.id.btn_smilies);
        this.f66393x = button;
        button.setVisibility(8);
        this.f66393x.setOnClickListener(this);
        this.f66395z.setOnClickListener(this);
        m72329Q9();
    }

    /* renamed from: N9 */
    private void m72327N9(int inputType, int position) {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                ((ShowNoteFragmentNew) fragmentM72359G9).m71782bf(inputType, position, false);
            } else if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                ((ShowNoteFragmentNew2) fragmentM72359G9).m72179Ud(inputType, position);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m72328O9() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                ((ShowNoteFragmentNew) fragmentM72359G9).m71793ff();
            } else if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                ((ShowNoteFragmentNew2) fragmentM72359G9).m72183Vd();
            }
        }
    }

    /* renamed from: R9 */
    private void m72330R9() {
        Bundle arguments;
        int i11;
        if (AccountManager.m97946E().m98012c0() || (arguments = getArguments()) == null) {
            return;
        }
        this.f66382m = arguments.getString("noteId");
        this.f66383n = (NoteBook) arguments.getParcelable("hejiNoteBook");
        this.f66384o = (NoteBook) arguments.getParcelable("pNoteBook");
        this.f66385p = arguments.getInt(C10883e.f36843a, 0);
        this.f66386q = arguments.getInt("from", 0);
        this.f66371A = arguments.getBoolean("canClickTitle", false);
        m72376ha(arguments.getString("_note_heji_data_holder_id"));
        this.f66380k.m72392y(this.f66381l);
        ArrayList<NoteInfo> arrayList = this.f66381l;
        if (arrayList != null && !arrayList.isEmpty() && !C26117w.m106867s(this.f66382m)) {
            i11 = 0;
            while (i11 < this.f66381l.size()) {
                if (C26117w.m106852d(this.f66381l.get(i11).getCid(), this.f66382m)) {
                    break;
                } else {
                    i11++;
                }
            }
            i11 = 0;
        } else {
            i11 = 0;
        }
        this.f66380k.m72391x(i11);
        this.f66374e.setCurrentItem(i11, false);
        m72331S9();
        m72373ea(true);
        m72369aa(true);
    }

    /* renamed from: Z9 */
    private void m72334Z9() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                ((ShowNoteFragmentNew) fragmentM72359G9).m71802lg();
            } else if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                ((ShowNoteFragmentNew2) fragmentM72359G9).m72194Ye();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m72335ia() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                ((ShowNoteFragmentNew) fragmentM72359G9).m71770Tg();
            } else if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                ((ShowNoteFragmentNew2) fragmentM72359G9).m72160Mf();
            }
        }
    }

    /* renamed from: C9 */
    public void m72355C9() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                ((ShowNoteFragmentNew) fragmentM72359G9).m71790ee();
            } else if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                ((ShowNoteFragmentNew2) fragmentM72359G9).m72204cd();
            }
        }
    }

    /* renamed from: F9 */
    public Intent m72358F9() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                return ((ShowNoteFragmentNew) fragmentM72359G9).m71740Be();
            }
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                return ((ShowNoteFragmentNew2) fragmentM72359G9).m72263xd();
            }
            return null;
        }
        return null;
    }

    /* renamed from: P9 */
    public void m72364P9() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                ((ShowNoteFragmentNew) fragmentM72359G9).m71801lf();
            } else if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                ((ShowNoteFragmentNew2) fragmentM72359G9).m72203be();
            }
        }
    }

    /* renamed from: T9 */
    public boolean m72365T9() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                return ((ShowNoteFragmentNew) fragmentM72359G9).m71817tf();
            }
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                return ((ShowNoteFragmentNew2) fragmentM72359G9).m72219he();
            }
            return false;
        }
        return false;
    }

    /* renamed from: U9 */
    public boolean m72366U9() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                return ((ShowNoteFragmentNew) fragmentM72359G9).m71827yf();
            }
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                return ((ShowNoteFragmentNew2) fragmentM72359G9).m72231le();
            }
            return false;
        }
        return false;
    }

    /* renamed from: V9 */
    public boolean m72367V9() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                return ((ShowNoteFragmentNew) fragmentM72359G9).m71738Af();
            }
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                return ((ShowNoteFragmentNew2) fragmentM72359G9).m72239ne();
            }
            return false;
        }
        return false;
    }

    /* renamed from: ea */
    public final void m72373ea(boolean isLocal) {
        NoteInfo noteInfoM72131Ad;
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 == null) {
            return;
        }
        if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
            noteInfoM72131Ad = ((ShowNoteFragmentNew) fragmentM72359G9).m71753He();
        } else if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
            noteInfoM72131Ad = ((ShowNoteFragmentNew2) fragmentM72359G9).m72131Ad();
        } else {
            noteInfoM72131Ad = null;
        }
        if (noteInfoM72131Ad != null && !isLocal) {
            if (C26117w.m106852d(noteInfoM72131Ad.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                this.f66376g.setVisibility(8);
                this.f66377h.setVisibility(0);
                this.f66377h.setClickable(true);
                this.f66377h.setEnabled(true);
                return;
            }
            this.f66376g.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f66376g.setText(C8207R.string.save);
            this.f66376g.setTextColor(-16737793);
            this.f66376g.setBackgroundResource(C8096R.drawable.cl_toolbar_action_background_border_blue);
            this.f66376g.setPadding(1, 1, 1, 1);
            this.f66376g.setOnClickListener(new ViewOnClickListenerC18454d());
            this.f66376g.setVisibility(0);
            this.f66376g.setEnabled(true);
            this.f66377h.setVisibility(0);
            this.f66377h.setClickable(true);
            this.f66377h.setEnabled(true);
            return;
        }
        this.f66376g.setVisibility(8);
        this.f66377h.setVisibility(8);
    }

    /* renamed from: ha */
    public void m72376ha(String holderId) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (!C26117w.m106867s(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null && !selectNoteData.isEmpty()) {
            this.f66381l = new ArrayList<>();
            Iterator<Parcelable> it = selectNoteData.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next instanceof NoteInfo) {
                    this.f66381l.add((NoteInfo) next);
                }
            }
        }
    }

    public boolean onBackPressed() {
        Fragment fragmentM72359G9 = m72359G9();
        if (fragmentM72359G9 != null) {
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew) {
                return ((ShowNoteFragmentNew) fragmentM72359G9).onBackPressed();
            }
            if (fragmentM72359G9 instanceof ShowNoteFragmentNew2) {
                return ((ShowNoteFragmentNew2) fragmentM72359G9).onBackPressed();
            }
            return true;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137133i()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 != C8207R.id.btnPraise && v11 != this.f66389t) {
            if (v11 == this.f66390u) {
                m72335ia();
            } else if (v11 == this.f66388s) {
                m72327N9(0, -1);
            } else if (id2 == C8207R.id.btnSelectImage) {
                m72327N9(1, -1);
            } else if (v11 == this.f66393x) {
                m72327N9(3, -1);
            } else if (id2 == C8207R.id.reply_bg) {
                m72355C9();
            }
        } else {
            m72334Z9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_show_note_heji_page, container, false);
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
