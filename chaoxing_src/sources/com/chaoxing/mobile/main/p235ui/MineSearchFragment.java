package com.chaoxing.mobile.main.p235ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.C10885g;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.C14104d0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupSearchActivity;
import com.chaoxing.mobile.main.C16888b;
import com.chaoxing.mobile.main.C16965c;
import com.chaoxing.mobile.main.C16966d;
import com.chaoxing.mobile.main.InterfaceC16967e;
import com.chaoxing.mobile.main.p235ui.MineSearchAdapter;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.p238ui.NoteSearchActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.MyCourseSearchActivity;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.ContactPersonSearchActivity;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32622t;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MineSearchFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: c1 */
    public static final int f60889c1 = 32912;

    /* renamed from: d1 */
    public static final int f60890d1 = 3;

    /* renamed from: A */
    public C16965c f60891A;

    /* renamed from: B */
    public C16966d f60892B;

    /* renamed from: C */
    public C14104d0 f60893C;

    /* renamed from: D */
    public C16888b f60895D;

    /* renamed from: E */
    public C17373o f60896E;

    /* renamed from: F */
    public LoaderManager f60897F;

    /* renamed from: W0 */
    public boolean f60917W0;

    /* renamed from: X0 */
    public boolean f60919X0;

    /* renamed from: Y0 */
    public boolean f60921Y0;

    /* renamed from: Z0 */
    public boolean f60923Z0;

    /* renamed from: a1 */
    public boolean f60925a1;

    /* renamed from: b1 */
    public boolean f60927b1;

    /* renamed from: e */
    public SwipeListView f60929e;

    /* renamed from: f */
    public TextView f60930f;

    /* renamed from: g */
    public Activity f60931g;

    /* renamed from: z */
    public MineSearchAdapter f60950z;

    /* renamed from: h */
    public List<Resource> f60932h = new ArrayList();

    /* renamed from: i */
    public List<Resource> f60933i = new ArrayList();

    /* renamed from: j */
    public List<Resource> f60934j = new ArrayList();

    /* renamed from: k */
    public List<Resource> f60935k = new ArrayList();

    /* renamed from: l */
    public List<Resource> f60936l = new ArrayList();

    /* renamed from: m */
    public List<Resource> f60937m = new ArrayList();

    /* renamed from: n */
    public List<Group> f60938n = new ArrayList();

    /* renamed from: o */
    public List<Group> f60939o = new ArrayList();

    /* renamed from: p */
    public List<Group> f60940p = new ArrayList();

    /* renamed from: q */
    public List<NoteBook> f60941q = new ArrayList();

    /* renamed from: r */
    public List<NoteBook> f60942r = new ArrayList();

    /* renamed from: s */
    public List<Note> f60943s = new ArrayList();

    /* renamed from: t */
    public List<Note> f60944t = new ArrayList();

    /* renamed from: u */
    public List<ContactPersonInfo> f60945u = new ArrayList();

    /* renamed from: v */
    public List<ContactPersonInfo> f60946v = new ArrayList();

    /* renamed from: w */
    public String f60947w = "";

    /* renamed from: x */
    public Handler f60948x = new Handler();

    /* renamed from: y */
    public C21234p f60949y = new C21234p();

    /* renamed from: G */
    public C10885g f60898G = new C10885g(SeparatorId.BOOK_ROOM.ordinal(), "书房");

    /* renamed from: H */
    public C10885g f60899H = new C10885g(SeparatorId.MORE_RESOURCE.ordinal(), "查看更多资料");

    /* renamed from: I */
    public C10885g f60900I = new C10885g(SeparatorId.COURSE.ordinal(), "课程");

    /* renamed from: J */
    public C10885g f60901J = new C10885g(SeparatorId.MORE_COURSE.ordinal(), "查看更多课程");

    /* renamed from: K */
    public C10885g f60902K = new C10885g(SeparatorId.NOTE.ordinal(), "笔记");

    /* renamed from: L */
    public C10885g f60903L = new C10885g(SeparatorId.MORE_NOTE.ordinal(), "查看更多笔记");

    /* renamed from: M */
    public C10885g f60904M = new C10885g(SeparatorId.GROUP.ordinal(), "小组");

    /* renamed from: N */
    public C10885g f60905N = new C10885g(SeparatorId.MORE_GROUP.ordinal(), "查看更多小组");

    /* renamed from: O */
    public C10885g f60906O = new C10885g(SeparatorId.CONTACT.ordinal(), "通讯录");

    /* renamed from: P */
    public C10885g f60907P = new C10885g(SeparatorId.MORE_CONTACT.ordinal(), "查看更多联系人");

    /* renamed from: Q */
    public List<C10885g> f60909Q = new ArrayList();

    /* renamed from: R */
    public List<C10885g> f60910R = new ArrayList();

    /* renamed from: S */
    public List<C10885g> f60911S = new ArrayList();

    /* renamed from: T */
    public List<C10885g> f60912T = new ArrayList();

    /* renamed from: U */
    public List<C10885g> f60913U = new ArrayList();

    /* renamed from: V */
    public List<C10885g> f60914V = new ArrayList();

    /* renamed from: W */
    public List<C10885g> f60916W = new ArrayList();

    /* renamed from: X */
    public List<C10885g> f60918X = new ArrayList();

    /* renamed from: Y */
    public List<C10885g> f60920Y = new ArrayList();

    /* renamed from: Z */
    public List<C10885g> f60922Z = new ArrayList();

    /* renamed from: a0 */
    public MineSearchAdapter.InterfaceC17072i f60924a0 = new C17080f();

    /* renamed from: b0 */
    public AdapterView.OnItemClickListener f60926b0 = new C17081g();

    /* renamed from: c0 */
    public InterfaceC16967e f60928c0 = new C17082h();

    /* renamed from: C0 */
    public InterfaceC16967e f60894C0 = new C17083i();

    /* renamed from: P0 */
    public InterfaceC16967e f60908P0 = new C17084j();

    /* renamed from: V0 */
    public InterfaceC16967e f60915V0 = new C17085k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SeparatorId {
        BOOK_ROOM,
        MORE_RESOURCE,
        NOTE,
        MORE_NOTE,
        GROUP,
        MORE_GROUP,
        COURSE,
        MORE_COURSE,
        CONTACT,
        MORE_CONTACT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$a */
    public class RunnableC17075a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$key;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultList;

            public a(final List val$resultList) {
                this.val$resultList = val$resultList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MineSearchFragment.this.f60937m.clear();
                MineSearchFragment.this.f60936l.clear();
                MineSearchFragment.this.f60936l.addAll(this.val$resultList);
                List list = this.val$resultList;
                if (list != null && list.size() < 3) {
                    MineSearchFragment.this.f60937m.addAll(this.val$resultList);
                } else {
                    MineSearchFragment.this.f60937m.addAll(this.val$resultList.subList(0, 3));
                }
                MineSearchFragment.this.f60911S.clear();
                MineSearchFragment.this.f60912T.clear();
                if (!MineSearchFragment.this.f60937m.isEmpty()) {
                    MineSearchFragment.this.f60911S.add(MineSearchFragment.this.f60900I);
                }
                if (this.val$resultList.size() > 3) {
                    MineSearchFragment.this.f60912T.add(MineSearchFragment.this.f60901J);
                }
                MineSearchFragment.this.f60950z.notifyDataSetChanged();
                MineSearchFragment.this.m66196oa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC17075a(final String val$key) {
            this.val$key = val$key;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String str;
            String str2;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (Resource resource : MineSearchFragment.this.f60935k) {
                if (!C26117w.m106852d(this.val$key, MineSearchFragment.this.f60947w)) {
                    MineSearchFragment.this.f60919X0 = false;
                    MineSearchFragment mineSearchFragment = MineSearchFragment.this;
                    mineSearchFragment.m66215qa(mineSearchFragment.f60947w);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Object objM82675A = ResourceClassBridge.m82675A(resource);
                boolean z11 = objM82675A instanceof Course;
                if (z11) {
                    str = ((Course) objM82675A).name;
                } else if (!(objM82675A instanceof Clazz)) {
                    str = "";
                } else {
                    str = ((Clazz) objM82675A).course.name;
                }
                if (!resource.getCataid().equals("100000002")) {
                    str2 = "";
                } else if (z11) {
                    str2 = ((Course) objM82675A).teacherfactor;
                } else if (objM82675A instanceof Clazz) {
                    str2 = ((Clazz) objM82675A).course.teacherfactor;
                }
                StringBuilder sb2 = new StringBuilder("");
                if (!C26117w.m106865q(str)) {
                    sb2.append(str);
                }
                if (!C26117w.m106865q(str2)) {
                    sb2.append(" " + str2);
                }
                if (sb2.toString().toUpperCase().contains(this.val$key.toUpperCase())) {
                    arrayList.add(resource);
                }
            }
            MineSearchFragment.this.f60919X0 = false;
            if (!C26117w.m106852d(this.val$key, MineSearchFragment.this.f60947w)) {
                MineSearchFragment.this.f60919X0 = false;
                MineSearchFragment mineSearchFragment2 = MineSearchFragment.this;
                mineSearchFragment2.m66215qa(mineSearchFragment2.f60947w);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            MineSearchFragment.this.f60948x.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$b */
    public class RunnableC17076b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$key;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultList;

            public a(final List val$resultList) {
                this.val$resultList = val$resultList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MineSearchFragment.this.f60940p.clear();
                MineSearchFragment.this.f60939o.clear();
                MineSearchFragment.this.f60939o.addAll(this.val$resultList);
                List list = this.val$resultList;
                if (list != null && list.size() < 3) {
                    MineSearchFragment.this.f60940p.addAll(this.val$resultList);
                } else {
                    MineSearchFragment.this.f60940p.addAll(this.val$resultList.subList(0, 3));
                }
                MineSearchFragment.this.f60916W.clear();
                MineSearchFragment.this.f60918X.clear();
                if (!MineSearchFragment.this.f60940p.isEmpty()) {
                    MineSearchFragment.this.f60916W.add(MineSearchFragment.this.f60904M);
                }
                if (this.val$resultList.size() > 3) {
                    MineSearchFragment.this.f60918X.add(MineSearchFragment.this.f60905N);
                }
                MineSearchFragment.this.f60950z.notifyDataSetChanged();
                MineSearchFragment.this.m66196oa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC17076b(final String val$key) {
            this.val$key = val$key;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (Group group : MineSearchFragment.this.f60938n) {
                if (group.getName().toUpperCase().contains(this.val$key.toUpperCase())) {
                    if (!C26117w.m106852d(this.val$key, MineSearchFragment.this.f60947w)) {
                        MineSearchFragment.this.f60921Y0 = false;
                        MineSearchFragment mineSearchFragment = MineSearchFragment.this;
                        mineSearchFragment.m66216ra(mineSearchFragment.f60947w);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    arrayList.add(group);
                }
            }
            MineSearchFragment.this.f60921Y0 = false;
            if (!C26117w.m106852d(this.val$key, MineSearchFragment.this.f60947w)) {
                MineSearchFragment.this.f60921Y0 = false;
                MineSearchFragment mineSearchFragment2 = MineSearchFragment.this;
                mineSearchFragment2.m66216ra(mineSearchFragment2.f60947w);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            MineSearchFragment.this.f60948x.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$c */
    public class RunnableC17077c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$key;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultNoteBookList;
            final /* synthetic */ List val$resultNoteList;

            public a(final List val$resultNoteBookList, final List val$resultNoteList) {
                this.val$resultNoteBookList = val$resultNoteBookList;
                this.val$resultNoteList = val$resultNoteList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MineSearchFragment.this.f60941q.clear();
                MineSearchFragment.this.f60943s.clear();
                MineSearchFragment.this.f60914V.clear();
                MineSearchFragment.this.f60913U.clear();
                MineSearchFragment.this.f60942r.clear();
                MineSearchFragment.this.f60944t.clear();
                MineSearchFragment.this.f60942r.addAll(this.val$resultNoteBookList);
                MineSearchFragment.this.f60944t.addAll(this.val$resultNoteList);
                if (MineSearchFragment.this.f60944t.size() + MineSearchFragment.this.f60942r.size() > 0) {
                    MineSearchFragment.this.f60914V.add(MineSearchFragment.this.f60902K);
                }
                if (MineSearchFragment.this.f60944t.size() + MineSearchFragment.this.f60942r.size() > 3) {
                    MineSearchFragment.this.f60913U.add(MineSearchFragment.this.f60903L);
                }
                if (MineSearchFragment.this.f60942r.size() > 3) {
                    MineSearchFragment.this.f60941q.addAll(MineSearchFragment.this.f60942r.subList(0, 3));
                } else {
                    MineSearchFragment.this.f60941q.addAll(MineSearchFragment.this.f60942r);
                    if (!MineSearchFragment.this.f60944t.isEmpty() && MineSearchFragment.this.f60944t.size() > 3 - MineSearchFragment.this.f60942r.size()) {
                        MineSearchFragment.this.f60943s.addAll(MineSearchFragment.this.f60944t.subList(0, 3 - MineSearchFragment.this.f60942r.size()));
                    } else {
                        MineSearchFragment.this.f60943s.addAll(MineSearchFragment.this.f60944t);
                    }
                }
                MineSearchFragment.this.f60923Z0 = false;
                MineSearchFragment.this.f60950z.notifyDataSetChanged();
                MineSearchFragment.this.m66196oa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC17077c(final String val$key) {
            this.val$key = val$key;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MineSearchFragment.this.f60948x.post(new a(MineSearchFragment.this.f60896E.m67588t(this.val$key), MineSearchFragment.this.f60896E.m67585q(this.val$key)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$d */
    public class C17078d implements MineSearchAdapter.InterfaceC17070g {
        public C17078d() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.MineSearchAdapter.InterfaceC17070g
        /* renamed from: a */
        public Resource mo66151a(Resource src) {
            if (src == null) {
                return null;
            }
            return MineSearchFragment.this.m66209ha(src);
        }

        @Override // com.chaoxing.mobile.main.p235ui.MineSearchAdapter.InterfaceC17070g
        /* renamed from: b */
        public void mo66152b(Resource folder) {
            if (folder != null) {
                MineSearchFragment.this.m66213na(folder);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$e */
    public class C17079e implements MineSearchAdapter.InterfaceC17071h {
        public C17079e() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.MineSearchAdapter.InterfaceC17071h
        /* renamed from: c */
        public void mo66153c(ContactPersonInfo personInfo, boolean add) {
            ValidateFriendActivity.m100022q5(MineSearchFragment.this.f60931g, 32912, personInfo.getUid(), !add);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$f */
    public class C17080f implements MineSearchAdapter.InterfaceC17072i {
        public C17080f() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.MineSearchAdapter.InterfaceC17072i
        /* renamed from: a */
        public void mo66154a(C10885g listSeparation) {
            if (listSeparation.m41490a() == SeparatorId.MORE_RESOURCE.ordinal()) {
                Intent intent = new Intent(MineSearchFragment.this.getActivity(), (Class<?>) MySubDataSearchActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("key", MineSearchFragment.this.f60947w);
                intent.putExtra("args", bundle);
                MineSearchFragment.this.getActivity().startActivity(intent);
                return;
            }
            if (listSeparation.m41490a() == SeparatorId.MORE_COURSE.ordinal()) {
                Intent intent2 = new Intent(MineSearchFragment.this.getActivity(), (Class<?>) MyCourseSearchActivity.class);
                Bundle bundle2 = new Bundle();
                bundle2.putString("key", MineSearchFragment.this.f60947w);
                intent2.putExtra("args", bundle2);
                MineSearchFragment.this.getActivity().startActivity(intent2);
                return;
            }
            if (listSeparation.m41490a() == SeparatorId.MORE_GROUP.ordinal()) {
                Intent intent3 = new Intent(MineSearchFragment.this.getActivity(), (Class<?>) GroupSearchActivity.class);
                Bundle bundle3 = new Bundle();
                bundle3.putString("keyword", MineSearchFragment.this.f60947w);
                intent3.putExtras(bundle3);
                MineSearchFragment.this.getActivity().startActivity(intent3);
                return;
            }
            if (listSeparation.m41490a() == SeparatorId.MORE_NOTE.ordinal()) {
                Intent intent4 = new Intent(MineSearchFragment.this.getActivity(), (Class<?>) NoteSearchActivity.class);
                Bundle bundle4 = new Bundle();
                bundle4.putString("key", MineSearchFragment.this.f60947w);
                bundle4.putInt(C10883e.f36843a, C10883e.f36828L);
                intent4.putExtra("args", bundle4);
                intent4.putExtras(bundle4);
                MineSearchFragment.this.getActivity().startActivity(intent4);
                return;
            }
            if (listSeparation.m41490a() == SeparatorId.MORE_CONTACT.ordinal()) {
                Intent intent5 = new Intent(MineSearchFragment.this.getActivity(), (Class<?>) ContactPersonSearchActivity.class);
                Bundle bundle5 = new Bundle();
                bundle5.putString("key", MineSearchFragment.this.f60947w);
                intent5.putExtra("args", bundle5);
                intent5.putExtras(bundle5);
                MineSearchFragment.this.getActivity().startActivity(intent5);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$g */
    public class C17081g implements AdapterView.OnItemClickListener {
        public C17081g() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof Resource) {
                MineSearchFragment.this.m66213na((Resource) itemAtPosition);
            } else if (itemAtPosition instanceof Group) {
                MineSearchFragment.this.m66191ka((Group) itemAtPosition);
            } else if (itemAtPosition instanceof NoteBook) {
                MineSearchFragment.this.m66212ma((NoteBook) itemAtPosition);
            } else if (itemAtPosition instanceof Note) {
                MineSearchFragment.this.m66211la((Note) itemAtPosition);
            } else if (itemAtPosition instanceof ContactPersonInfo) {
                MineSearchFragment.this.m66210ja((ContactPersonInfo) itemAtPosition);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$h */
    public class C17082h implements InterfaceC16967e<Resource> {
        public C17082h() {
        }

        @Override // com.chaoxing.mobile.main.InterfaceC16967e
        /* renamed from: a */
        public void mo65716a(List<Resource> data) {
            MineSearchFragment.this.f60932h.clear();
            MineSearchFragment.this.f60932h.addAll(data);
            MineSearchFragment mineSearchFragment = MineSearchFragment.this;
            mineSearchFragment.m66218ta(mineSearchFragment.f60947w);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$i */
    public class C17083i implements InterfaceC16967e<Resource> {
        public C17083i() {
        }

        @Override // com.chaoxing.mobile.main.InterfaceC16967e
        /* renamed from: a */
        public void mo65716a(List<Resource> data) {
            MineSearchFragment.this.f60935k.clear();
            MineSearchFragment.this.f60935k.addAll(data);
            MineSearchFragment mineSearchFragment = MineSearchFragment.this;
            mineSearchFragment.m66215qa(mineSearchFragment.f60947w);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$j */
    public class C17084j implements InterfaceC16967e<ContactPersonInfo> {
        public C17084j() {
        }

        @Override // com.chaoxing.mobile.main.InterfaceC16967e
        /* renamed from: a */
        public void mo65716a(List<ContactPersonInfo> data) {
            MineSearchFragment.this.f60946v.clear();
            MineSearchFragment.this.f60946v.addAll(data);
            MineSearchFragment mineSearchFragment = MineSearchFragment.this;
            mineSearchFragment.f60927b1 = true;
            mineSearchFragment.f60925a1 = false;
            mineSearchFragment.m66214pa(mineSearchFragment.f60947w);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$k */
    public class C17085k implements InterfaceC16967e<Group> {
        public C17085k() {
        }

        @Override // com.chaoxing.mobile.main.InterfaceC16967e
        /* renamed from: a */
        public void mo65716a(List<Group> data) {
            MineSearchFragment.this.f60938n.clear();
            MineSearchFragment.this.f60938n.addAll(data);
            MineSearchFragment mineSearchFragment = MineSearchFragment.this;
            mineSearchFragment.m66216ra(mineSearchFragment.f60947w);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$l */
    public class RunnableC17086l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$key;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MineSearchFragment.this.f60917W0 = false;
                MineSearchFragment mineSearchFragment = MineSearchFragment.this;
                mineSearchFragment.m66218ta(mineSearchFragment.f60947w);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$l$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MineSearchFragment.this.f60917W0 = false;
                MineSearchFragment mineSearchFragment = MineSearchFragment.this;
                mineSearchFragment.m66218ta(mineSearchFragment.f60947w);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.ui.MineSearchFragment$l$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultList;

            public c(final List val$resultList) {
                this.val$resultList = val$resultList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MineSearchFragment.this.f60934j.clear();
                MineSearchFragment.this.f60933i.clear();
                MineSearchFragment.this.f60933i.addAll(this.val$resultList);
                List list = this.val$resultList;
                if (list != null && list.size() < 3) {
                    MineSearchFragment.this.f60934j.addAll(this.val$resultList);
                } else {
                    MineSearchFragment.this.f60934j.addAll(this.val$resultList.subList(0, 3));
                }
                MineSearchFragment.this.f60909Q.clear();
                MineSearchFragment.this.f60910R.clear();
                if (!MineSearchFragment.this.f60934j.isEmpty()) {
                    MineSearchFragment.this.f60909Q.add(MineSearchFragment.this.f60898G);
                }
                if (this.val$resultList.size() > 3) {
                    MineSearchFragment.this.f60910R.add(MineSearchFragment.this.f60899H);
                }
                MineSearchFragment.this.f60950z.notifyDataSetChanged();
                MineSearchFragment.this.m66196oa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC17086l(final String val$key) {
            this.val$key = val$key;
        }

        @Override // java.lang.Runnable
        public void run() {
            String name;
            String author;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (Resource resource : MineSearchFragment.this.f60932h) {
                if (!C26117w.m106852d(this.val$key, MineSearchFragment.this.f60947w)) {
                    MineSearchFragment.this.f60948x.post(new a());
                }
                Object contents = resource.getContents();
                if (contents instanceof AppInfo) {
                    name = ((AppInfo) contents).getName();
                } else if (contents instanceof RssChannelInfo) {
                    name = ((RssChannelInfo) contents).getChannel();
                } else if (contents instanceof ResVideo) {
                    name = ((ResVideo) contents).getTitle();
                } else if (contents instanceof ResWeb) {
                    name = ((ResWeb) contents).getResTitle();
                } else if (contents instanceof FolderInfo) {
                    name = ((FolderInfo) contents).getFolderName();
                } else if (contents instanceof Region) {
                    name = ((Region) contents).getName();
                } else if (contents instanceof ResTopic) {
                    name = ((ResTopic) contents).getTitle();
                } else if (contents instanceof ResNote) {
                    name = ((ResNote) contents).getTitle();
                } else if (!(contents instanceof YunPan)) {
                    name = "";
                } else {
                    name = ((YunPan) contents).getName();
                }
                if (resource.getCataid().equals("100000001")) {
                    author = ((AppInfo) contents).getAuthor();
                } else if (resource.getCataid().equals("100000011")) {
                    author = ((RssChannelInfo) contents).getVideoOwner();
                } else if (resource.getCataid().equals("100000016")) {
                    author = ((ResVideo) contents).getCreator();
                } else if (C26117w.m106852d(resource.getCataid(), "100000018")) {
                    author = ((Region) contents).getCreatorName();
                } else if (C26117w.m106852d(resource.getCataid(), "100000020")) {
                    author = ((ResTopic) contents).getCreaterName();
                } else if (C26117w.m106852d(resource.getCataid(), "100000021")) {
                    author = ((ResNote) contents).getCreaterName();
                } else if (!C26117w.m106852d(resource.getCataid(), "100000019")) {
                    author = "";
                } else {
                    author = ((YunPan) contents).getAuthor();
                }
                StringBuilder sb2 = new StringBuilder("");
                if (!C26117w.m106865q(name)) {
                    sb2.append(name);
                }
                if (!C26117w.m106865q(author)) {
                    sb2.append(" " + author);
                }
                String string = sb2.toString();
                if (!C26117w.m106865q(string) && string.toUpperCase().contains(this.val$key.toUpperCase())) {
                    arrayList.add(resource);
                }
            }
            MineSearchFragment.this.f60917W0 = false;
            if (!C26117w.m106852d(this.val$key, MineSearchFragment.this.f60947w)) {
                MineSearchFragment.this.f60948x.post(new b());
            }
            MineSearchFragment.this.f60948x.post(new c(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: ha */
    public final Resource m66209ha(Resource src) {
        List<Resource> list;
        FolderInfo folderInfoM82692k;
        if (src != null && src.getCfid() > 0 && (list = this.f60932h) != null && !list.isEmpty()) {
            for (Resource resource : this.f60932h) {
                if (resource != null && C26117w.m106852d("100000017", resource.getCataid()) && (folderInfoM82692k = ResourceClassBridge.m82692k(resource)) != null && src.getCfid() == folderInfoM82692k.getCfid()) {
                    return resource;
                }
            }
        }
        return null;
    }

    /* renamed from: ia */
    public static MineSearchFragment m66188ia(Bundle args) {
        MineSearchFragment mineSearchFragment = new MineSearchFragment();
        mineSearchFragment.setArguments(args);
        return mineSearchFragment;
    }

    private void initView(View view) {
        this.f60930f = (TextView) view.findViewById(C8207R.id.tv_empty_list_tip);
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C8207R.id.lv_mine);
        this.f60929e = swipeListView;
        swipeListView.m107073x(false);
        MineSearchAdapter mineSearchAdapter = new MineSearchAdapter(this.f60931g, this.f60933i, this.f60934j, this.f60909Q, this.f60910R, this.f60911S, this.f60936l, this.f60937m, this.f60912T, this.f60916W, this.f60939o, this.f60940p, this.f60918X, this.f60914V, this.f60944t, this.f60943s, this.f60942r, this.f60941q, this.f60913U, this.f60920Y, this.f60946v, this.f60945u, this.f60922Z);
        this.f60950z = mineSearchAdapter;
        mineSearchAdapter.m66135i(new C17078d());
        this.f60929e.setAdapter((BaseAdapter) this.f60950z);
        this.f60929e.setOnItemClickListener(this.f60926b0);
        this.f60950z.m66141o(this.f60924a0);
        this.f60950z.m66140n(new C17079e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m66196oa() {
        if (!this.f60934j.isEmpty() || !this.f60937m.isEmpty() || !this.f60943s.isEmpty() || !this.f60941q.isEmpty() || !this.f60945u.isEmpty() || !this.f60940p.isEmpty()) {
            this.f60930f.setVisibility(8);
        } else {
            this.f60930f.setText("没有找到检索内容，换个关键词试试吧");
            this.f60930f.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f60891A.m65699m();
        this.f60892B.m65710k();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    /* renamed from: pa */
    public final void m66214pa(final String kw2) {
        if (this.f60925a1) {
            return;
        }
        this.f60925a1 = true;
        if (C26117w.m106865q(kw2)) {
            return;
        }
        if (!this.f60927b1) {
            this.f60895D.m65411m(kw2);
            return;
        }
        this.f60945u.clear();
        this.f60920Y.clear();
        this.f60922Z.clear();
        List<ContactPersonInfo> list = this.f60946v;
        if (list == null || list.size() >= 3) {
            this.f60945u.addAll(this.f60946v.subList(0, 3));
        } else {
            this.f60945u.addAll(this.f60946v);
        }
        if (!this.f60945u.isEmpty()) {
            this.f60920Y.add(this.f60906O);
        }
        if (this.f60946v.size() > 3) {
            this.f60922Z.add(this.f60907P);
        }
        this.f60925a1 = false;
        this.f60927b1 = false;
        this.f60950z.notifyDataSetChanged();
        m66196oa();
    }

    /* renamed from: qa */
    public final void m66215qa(String kw2) {
        if (this.f60919X0) {
            return;
        }
        this.f60919X0 = true;
        if (C26117w.m106865q(kw2)) {
            return;
        }
        if (!this.f60935k.isEmpty()) {
            new Thread(new RunnableC17075a(kw2)).start();
        } else {
            this.f60919X0 = false;
            this.f60891A.m65695i();
        }
    }

    /* renamed from: ra */
    public final void m66216ra(String kw2) {
        if (this.f60921Y0) {
            return;
        }
        this.f60921Y0 = true;
        if (C26117w.m106865q(kw2)) {
            return;
        }
        if (!this.f60938n.isEmpty()) {
            new Thread(new RunnableC17076b(kw2)).start();
        } else {
            this.f60921Y0 = false;
            this.f60893C.m54190c();
        }
    }

    /* renamed from: sa */
    public final void m66217sa(final String kw2) {
        if (this.f60923Z0) {
            return;
        }
        this.f60923Z0 = true;
        if (C26117w.m106865q(kw2)) {
            return;
        }
        new Thread(new RunnableC17077c(kw2)).start();
    }

    /* renamed from: ta */
    public final void m66218ta(String kw2) {
        if (this.f60917W0) {
            return;
        }
        this.f60917W0 = true;
        if (C26117w.m106865q(kw2)) {
            this.f60917W0 = false;
        } else if (!this.f60932h.isEmpty()) {
            new Thread(new RunnableC17086l(kw2)).start();
        } else {
            this.f60917W0 = false;
            this.f60892B.m65707h();
        }
    }

    @Subscribe
    public void toNoteBook(C32622t event) {
        if (this.f60931g == event.m132611a() && event.m132612b() == null) {
            C8107h.m31046a(getContext(), NoteListResultFragment.class, new Bundle());
            EventBus.getDefault().cancelEventDelivery(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m66191ka(Group group) {
        C14125v.m54295j(getActivity(), group);
    }

    /* renamed from: N8 */
    public void m66208N8(String kw2) {
        if (!C26117w.m106865q(kw2)) {
            this.f60947w = kw2.trim();
            if (!isAdded()) {
                return;
            }
            m66218ta(kw2);
            m66215qa(kw2);
            m66216ra(kw2);
            m66214pa(kw2);
            m66217sa(kw2);
        }
    }

    /* renamed from: ja */
    public final void m66210ja(ContactPersonInfo personInfo) {
        startActivity(C24702w.m101055b(getContext(), null, personInfo.getUid()));
    }

    /* renamed from: la */
    public final void m66211la(Note note) {
        if (note.getEditStatus() != 0) {
            UUID.randomUUID().toString();
            C17373o.m67576n(this.f60931g).m67579j(note.getCid(), null);
        }
        Intent intent = new Intent(this.f60931g, (Class<?>) ShowNoteActivity.class);
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
        intent.putExtra("noteId", note.getCid());
        startActivity(intent);
    }

    /* renamed from: ma */
    public final void m66212ma(NoteBook noteBook) {
        Bundle bundle;
        Bundle arguments = getArguments();
        if (arguments == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(arguments);
        }
        bundle.putParcelable("noteBook", noteBook);
        bundle.remove("kw");
        C8107h.m31046a(getContext(), NoteListResultFragment.class, bundle);
    }

    /* renamed from: na */
    public final void m66213na(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("resource", resource);
            Intent intent = new Intent(this.f60931g, (Class<?>) FolderShelfParentActivity.class);
            intent.putExtra("data", bundle);
            this.f60931g.startActivity(intent);
            return;
        }
        this.f60949y.m83857i(getContext(), this, resource);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 32912 && resultCode == -1) {
            this.f60950z.notifyDataSetChanged();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f60931g = activity;
        this.f60897F = getLoaderManager();
        this.f60891A = new C16965c(getActivity(), this, this.f60894C0);
        this.f60892B = new C16966d(this.f60928c0, getActivity());
        this.f60893C = new C14104d0(this.f60915V0, getActivity());
        this.f60895D = new C16888b(getActivity(), this.f60908P0, this.f60897F);
        this.f60896E = C17373o.m67576n(activity);
        EventBus.getDefault().register(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            getActivity().onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_mine_search, container, false);
        initView(viewInflate);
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
