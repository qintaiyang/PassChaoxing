package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivity;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.note.EditRecord;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.mobile.note.dao.C17332d;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;
import p1063wv.C41243d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18504e {

    /* renamed from: a */
    public static Executor f66699a = C10881c.m41487g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.e$a */
    public class a implements C7685b.f {

        /* renamed from: a */
        public final /* synthetic */ Activity f66700a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f66701b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f66702c;

        public a(final Activity val$finalActivity, final NoteBook val$noteBook, final Fragment val$fragment) {
            this.f66700a = val$finalActivity;
            this.f66701b = val$noteBook;
            this.f66702c = val$fragment;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7685b.f
        /* renamed from: a */
        public void mo29145a() {
            Intent intent = new Intent(this.f66700a, (Class<?>) CreateNoteActivity.class);
            intent.putExtra("noteBook", this.f66701b);
            intent.putExtra(C10883e.f36843a, C10883e.f36814A);
            intent.putExtra("useNewEditor", true);
            Fragment fragment = this.f66702c;
            if (fragment != null) {
                fragment.startActivity(intent);
            } else {
                this.f66700a.startActivity(intent);
            }
            C18504e.m72616j(this.f66700a, this.f66701b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.e$b */
    public class b implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ boolean f66703a;

        /* renamed from: b */
        public final /* synthetic */ Activity f66704b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f66705c;

        /* renamed from: d */
        public final /* synthetic */ d f66706d;

        /* renamed from: e */
        public final /* synthetic */ ForwardHistory f66707e;

        public b(final boolean val$fromNote, final Activity val$finalActivity, final Fragment val$fragment, final d val$chanageFolderListener, final ForwardHistory val$forwardHistory) {
            this.f66703a = val$fromNote;
            this.f66704b = val$finalActivity;
            this.f66705c = val$fragment;
            this.f66706d = val$chanageFolderListener;
            this.f66707e = val$forwardHistory;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            if (noteBook != null && noteBook.getEditStatus() != 2) {
                if (!this.f66703a) {
                    C18504e.m72607a(this.f66704b, this.f66705c, noteBook);
                }
                d dVar = this.f66706d;
                if (dVar != null) {
                    dVar.mo57059b(noteBook, true);
                    return;
                }
                return;
            }
            C6518a.m23606k(this.f66704b, "笔记文件夹不存在").m23623s();
            new C15932u().m61550r(this.f66704b, this.f66707e);
            new C17329a().m67120m(this.f66704b, this.f66707e);
            d dVar2 = this.f66706d;
            if (dVar2 != null) {
                dVar2.mo57059b(noteBook, false);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.e$c */
    public class c implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ ForwardHistory f66708a;

        /* renamed from: b */
        public final /* synthetic */ Activity f66709b;

        public c(final ForwardHistory val$forwardHistory, final Activity val$finalActivity) {
            this.f66708a = val$forwardHistory;
            this.f66709b = val$finalActivity;
        }

        /* renamed from: a */
        public NoteBook m72618a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!TextUtils.equals("-1", this.f66708a.getId()) && !TextUtils.isEmpty(this.f66708a.getId())) {
                if (this.f66708a.getNoteBook() == null) {
                    this.f66708a.setNoteBook((NoteBook) C41243d.m166798a().m107935r(this.f66708a.getJson(), NoteBook.class));
                }
                if (this.f66708a.getNoteBook() != null && this.f66708a.getNoteBook().getParent() != null && this.f66708a.getNoteBook().getParent().getCategory() == 5) {
                    NoteBook noteBook = this.f66708a.getNoteBook();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return noteBook;
                }
                NoteBook noteBookM67176C = C17334f.m67173u(this.f66709b).m67176C(this.f66708a.getId());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return noteBookM67176C;
            }
            NoteBook noteBook2 = new NoteBook();
            noteBook2.setCid("");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBook2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM72618a = m72618a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM72618a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.e$d */
    public interface d {
        /* renamed from: a */
        void mo57058a(Group group, boolean success);

        /* renamed from: b */
        void mo57059b(NoteBook noteBook, boolean success);
    }

    /* renamed from: a */
    public static void m72607a(Activity activity, Fragment fragment, NoteBook noteBook) {
        if (activity == null && fragment != null) {
            activity = fragment.getActivity();
        }
        C7685b.m29117f(activity).m29130d(activity, new a(activity, noteBook, fragment));
    }

    /* renamed from: b */
    public static void m72608b(Activity activity, Fragment fragment, Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putInt("from", C10883e.f36814A);
        Intent intent = new Intent(activity, (Class<?>) CreateTopicActivity.class);
        intent.putExtra("args", bundle);
        if (fragment != null) {
            fragment.startActivity(intent);
        } else {
            activity.startActivity(intent);
        }
        new C15932u().m61535c(activity, group);
        new C17329a().m67108a(activity, group);
    }

    /* renamed from: c */
    public static void m72609c(Activity activity, Fragment fragment, ForwardHistory forwardHistory, d chanageFolderListener, boolean fromNote) {
        if (activity == null && fragment == null) {
            return;
        }
        if (activity == null) {
            activity = fragment.getActivity();
        }
        Group group = forwardHistory.getGroup();
        if (group != null && fromNote) {
            m72608b(activity, fragment, group);
        }
        if (chanageFolderListener != null) {
            chanageFolderListener.mo57058a(group, group != null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static void m72612f(Activity activity, Fragment fragment, ForwardHistory forwardHistory, d chanageFolderListener, boolean fromNote) {
        if (activity == null && fragment == null) {
            return;
        }
        if (activity == null) {
            activity = fragment.getActivity();
        }
        Activity activity2 = activity;
        C40496a.m164886b().mo31222a(new c(forwardHistory, activity2)).mo31204a((LifecycleOwner) activity2, new b(fromNote, activity2, fragment, chanageFolderListener, forwardHistory));
    }

    /* renamed from: g */
    public static void m72613g(Activity activity, Fragment fragment) {
        m72614h(activity, fragment, "-3");
    }

    /* renamed from: h */
    public static void m72614h(Activity activity, Fragment fragment, String curNoteBookCid) {
        Intent intent = new Intent(activity, (Class<?>) NoteBookSelectorActivity.class);
        intent.putExtra("curNoteBookCid", curNoteBookCid);
        intent.putExtra("title", activity.getString(C8207R.string.dynamic_my_note));
        intent.putExtra(C10883e.f36843a, C10883e.f36814A);
        activity.startActivityForResult(intent, CreateNoteFragment.f63272i2);
    }

    /* renamed from: i */
    public static void m72615i(Activity activity, Fragment fragment, String curNoteBookCid, boolean canSelectHeji) {
        Intent intent = new Intent(activity, (Class<?>) NoteBookSelectorActivity.class);
        intent.putExtra("curNoteBookCid", curNoteBookCid);
        intent.putExtra("canSelectHeji", canSelectHeji);
        intent.putExtra("title", activity.getString(C8207R.string.dynamic_my_note));
        intent.putExtra(C10883e.f36843a, C10883e.f36814A);
        activity.startActivityForResult(intent, CreateNoteFragment.f63272i2);
    }

    /* renamed from: j */
    public static void m72616j(Context context, NoteBook noteBook) {
        EditRecord editRecord = new EditRecord();
        editRecord.setType(1);
        if (noteBook == null) {
            editRecord.setCid("");
        } else {
            editRecord.setCid(noteBook.getCid());
            if (noteBook.getCategory() == 6) {
                try {
                    editRecord.setInfo_json(C41243d.m166798a().m107913D(noteBook));
                } catch (Exception unused) {
                }
            }
        }
        editRecord.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        C17332d.m67146k(context).m67154o(editRecord);
    }

    /* renamed from: d */
    public static boolean m72610d(Activity activity, Fragment fragment, ForwardHistory forwardHistory, d chanageFolderListener, boolean fromNote) {
        if (forwardHistory.getTargetType() == 1) {
            m72609c(activity, fragment, forwardHistory, chanageFolderListener, fromNote);
        } else if (forwardHistory.getTargetType() == 2) {
            m72612f(activity, fragment, forwardHistory, chanageFolderListener, fromNote);
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m72611e(Activity activity, ForwardHistory forwardHistory, d chanageFolderListener, boolean fromNote) {
        if (forwardHistory.getTargetType() == 1) {
            m72609c(activity, null, forwardHistory, chanageFolderListener, fromNote);
        } else if (forwardHistory.getTargetType() == 2) {
            m72612f(activity, null, forwardHistory, chanageFolderListener, fromNote);
        }
        return true;
    }
}
