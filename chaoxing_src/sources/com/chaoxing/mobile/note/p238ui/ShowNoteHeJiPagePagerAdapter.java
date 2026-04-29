package com.chaoxing.mobile.note.p238ui;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.note.C17381o;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.C18553q0;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShowNoteHeJiPagePagerAdapter extends FragmentStateAdapter {

    /* renamed from: a */
    public ArrayList<NoteInfo> f66401a;

    /* renamed from: b */
    public Fragment f66402b;

    /* renamed from: c */
    public C18553q0.c f66403c;

    /* renamed from: d */
    public C17381o f66404d;

    /* renamed from: e */
    public int f66405e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPagePagerAdapter$a */
    public class C18456a implements C18553q0.c {
        public C18456a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18553q0.c
        /* renamed from: a */
        public void mo72378a(NoteInfo noteInfo) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66403c != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66403c.mo72378a(noteInfo);
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18553q0.c
        /* renamed from: b */
        public void mo72379b(NoteInfo noteInfo) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66403c != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66403c.mo72379b(noteInfo);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPagePagerAdapter$b */
    public class C18457b extends C17381o {
        public C18457b() {
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: a */
        public void mo67674a(NoteInfo mNote, int visible) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67674a(mNote, visible);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: b */
        public void mo67675b(NoteInfo mNote) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67675b(mNote);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: c */
        public void mo67676c(NoteInfo mNote, boolean isOpenLocal) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67676c(mNote, isOpenLocal);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: d */
        public void mo67677d(NoteInfo mNote) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67677d(mNote);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: e */
        public void mo67678e(String noteCid, int marginBottom) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67678e(noteCid, marginBottom);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: f */
        public void mo67679f(String noteCid, CharSequence imageCount, CharSequence hint) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67679f(noteCid, imageCount, hint);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPagePagerAdapter$c */
    public class C18458c implements C18553q0.c {
        public C18458c() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18553q0.c
        /* renamed from: a */
        public void mo72378a(NoteInfo noteInfo) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66403c != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66403c.mo72378a(noteInfo);
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18553q0.c
        /* renamed from: b */
        public void mo72379b(NoteInfo noteInfo) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66403c != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66403c.mo72379b(noteInfo);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPagePagerAdapter$d */
    public class C18459d extends C17381o {
        public C18459d() {
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: a */
        public void mo67674a(NoteInfo mNote, int visible) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67674a(mNote, visible);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: b */
        public void mo67675b(NoteInfo mNote) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67675b(mNote);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: c */
        public void mo67676c(NoteInfo mNote, boolean isOpenLocal) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67676c(mNote, isOpenLocal);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: d */
        public void mo67677d(NoteInfo mNote) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67677d(mNote);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: e */
        public void mo67678e(String noteCid, int marginBottom) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67678e(noteCid, marginBottom);
            }
        }

        @Override // com.chaoxing.mobile.note.C17381o
        /* renamed from: f */
        public void mo67679f(String noteCid, CharSequence imageCount, CharSequence hint) {
            if (ShowNoteHeJiPagePagerAdapter.this.f66404d != null) {
                ShowNoteHeJiPagePagerAdapter.this.f66404d.mo67679f(noteCid, imageCount, hint);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteHeJiPagePagerAdapter$e */
    public class RunnableC18460e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18460e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ShowNoteHeJiPagePagerAdapter.this.notifyDataSetChanged();
            } catch (IllegalStateException unused) {
                if (ShowNoteHeJiPagePagerAdapter.this.f66402b != null && ShowNoteHeJiPagePagerAdapter.this.f66402b.getView() != null) {
                    ShowNoteHeJiPagePagerAdapter.this.f66402b.getView().postDelayed(this, 100L);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ShowNoteHeJiPagePagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f66401a = new ArrayList<>();
    }

    /* renamed from: s */
    private DataHolder m72383s(ArrayList<NoteInfo> hejiNotes) {
        return DataHolder.m31235r(this.f66402b, SelectNoteData.class).m31239k(m72386q(hejiNotes)).m31238j(true);
    }

    /* renamed from: w */
    private void m72384w() {
        Fragment fragment = this.f66402b;
        if (fragment == null || fragment.getView() == null) {
            notifyDataSetChanged();
        } else {
            this.f66402b.getView().post(new RunnableC18460e());
        }
    }

    /* renamed from: A */
    public void m72385A(C17381o onNoteHeJiUiRefreshListener) {
        this.f66404d = onNoteHeJiUiRefreshListener;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public boolean containsItem(long itemId) {
        ArrayList<NoteInfo> arrayList = this.f66401a;
        if (arrayList == null) {
            return false;
        }
        Iterator<NoteInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            if (itemId == it.next().getHashId()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int position) {
        if (position < 0 || position > getItemCount() - 1 || this.f66402b == null) {
            return null;
        }
        NoteInfo noteInfo = this.f66401a.get(position);
        if (noteInfo == null || !noteInfo.isCooperateNote()) {
            Bundle bundle = new Bundle(this.f66402b.getArguments());
            bundle.putString("noteId", noteInfo.getCid());
            bundle.putBoolean("showToolBar", false);
            bundle.putBoolean("showBottomBar", false);
            bundle.putString("_note_heji_data_holder_id", m72383s(this.f66401a).m31237g());
            ShowNoteFragmentNew2 showNoteFragmentNew2M72129ze = ShowNoteFragmentNew2.m72129ze(bundle);
            showNoteFragmentNew2M72129ze.m72261wf(this.f66405e);
            showNoteFragmentNew2M72129ze.m72147Ff(new C18458c());
            showNoteFragmentNew2M72129ze.m72150Gf(new C18459d());
            return showNoteFragmentNew2M72129ze;
        }
        Bundle bundle2 = new Bundle(this.f66402b.getArguments());
        bundle2.putString("noteId", noteInfo.getCid());
        bundle2.putString("_note_heji_data_holder_id", m72383s(this.f66401a).m31237g());
        bundle2.putBoolean("showToolBar", false);
        bundle2.putBoolean("showBottomBar", false);
        ShowNoteFragmentNew showNoteFragmentNewM71470Lf = ShowNoteFragmentNew.m71470Lf(bundle2);
        showNoteFragmentNewM71470Lf.m71752Gg(this.f66405e);
        showNoteFragmentNewM71470Lf.m71759Mg(new C18456a());
        showNoteFragmentNewM71470Lf.m71761Ng(new C18457b());
        return showNoteFragmentNewM71470Lf;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<NoteInfo> arrayList = this.f66401a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        ArrayList<NoteInfo> arrayList = this.f66401a;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0L;
        }
        return this.f66401a.get(position).getHashId();
    }

    /* renamed from: q */
    public SelectNoteData m72386q(ArrayList<NoteInfo> hejiNotes) {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(hejiNotes);
        return selectNoteData;
    }

    /* renamed from: r */
    public int m72387r() {
        return this.f66405e;
    }

    /* renamed from: t */
    public ArrayList<NoteInfo> m72388t() {
        return this.f66401a;
    }

    /* renamed from: u */
    public C17381o m72389u() {
        return this.f66404d;
    }

    /* renamed from: v */
    public void m72390v(int position) {
        if (position < 0 || position > getItemCount() - 1) {
            return;
        }
        this.f66401a.remove(position);
        m72384w();
    }

    /* renamed from: x */
    public void m72391x(int currentPosition) {
        this.f66405e = currentPosition;
    }

    /* renamed from: y */
    public void m72392y(ArrayList<NoteInfo> list) {
        this.f66401a.clear();
        if (list != null) {
            this.f66401a.addAll(list);
        }
        m72384w();
    }

    /* renamed from: z */
    public void m72393z(C18553q0.c onHeJiControlListener) {
        this.f66403c = onHeJiControlListener;
    }

    public ShowNoteHeJiPagePagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
        this.f66401a = new ArrayList<>();
        this.f66402b = fragment;
    }

    public ShowNoteHeJiPagePagerAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
        this.f66401a = new ArrayList<>();
    }
}
