package com.chaoxing.mobile.note.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.note.EditRecord;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity4Meeting;
import com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.router.reader.bean.CBook;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41243d;
import p548ek.C32825f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18599q {

    /* renamed from: b */
    public static m f67479b;

    /* renamed from: a */
    public Context f67480a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.util.q$a */
    public class a implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f67481a;

        /* renamed from: b */
        public final /* synthetic */ Context f67482b;

        /* renamed from: c */
        public final /* synthetic */ NoteBook f67483c;

        public a(final NoteBook val$readingNoteBook, final Context val$context, final NoteBook val$noteBook) {
            this.f67481a = val$readingNoteBook;
            this.f67482b = val$context;
            this.f67483c = val$noteBook;
        }

        /* renamed from: a */
        public NoteBook m73240a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f67481a != null) {
                C17334f.m67173u(this.f67482b).m67190S(this.f67481a);
            }
            NoteBook noteBookM67176C = this.f67483c;
            if (noteBookM67176C != null) {
                C17334f.m67173u(this.f67482b).m67190S(noteBookM67176C);
            } else {
                EditRecord editRecordM73073a = C18588f.m73073a(this.f67482b, 1);
                if (editRecordM73073a != null) {
                    String info_json = editRecordM73073a.getInfo_json();
                    if (!C26117w.m106867s(info_json)) {
                        try {
                            NoteBook noteBook = (NoteBook) C41243d.m166798a().m107935r(info_json, NoteBook.class);
                            if (noteBook != null) {
                                noteBookM67176C = noteBook;
                            } else {
                                String cid = editRecordM73073a.getCid();
                                if (!"-1".equals(cid) && !TextUtils.isEmpty(cid)) {
                                    noteBookM67176C = C17334f.m67173u(this.f67482b).m67176C(cid);
                                } else {
                                    NoteBook noteBook2 = new NoteBook();
                                    try {
                                        noteBook2.setCid("");
                                    } catch (Exception unused) {
                                    }
                                    noteBookM67176C = noteBook2;
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    } else {
                        String cid2 = editRecordM73073a.getCid();
                        if (!"-1".equals(cid2) && !TextUtils.isEmpty(cid2)) {
                            noteBookM67176C = C17334f.m67173u(this.f67482b).m67176C(cid2);
                        } else {
                            noteBookM67176C = new NoteBook();
                            noteBookM67176C.setCid("");
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67176C;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM73240a = m73240a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM73240a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$b */
    public class b implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67484a;

        public b(final MediatorLiveData val$liveData) {
            this.f67484a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            this.f67484a.postValue(noteBook);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.util.q$c */
    public class c implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f67485a;

        /* renamed from: b */
        public final /* synthetic */ Context f67486b;

        public c(final NoteBook val$noteBook, final Context val$context) {
            this.f67485a = val$noteBook;
            this.f67486b = val$context;
        }

        /* renamed from: a */
        public NoteBook m73242a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67176C = this.f67485a;
            if (noteBookM67176C != null) {
                C17334f.m67173u(this.f67486b).m67190S(noteBookM67176C);
            } else {
                EditRecord editRecordM73073a = C18588f.m73073a(this.f67486b, 1);
                if (editRecordM73073a != null) {
                    String info_json = editRecordM73073a.getInfo_json();
                    if (!C26117w.m106867s(info_json)) {
                        try {
                            NoteBook noteBook = (NoteBook) C41243d.m166798a().m107935r(info_json, NoteBook.class);
                            if (noteBook != null) {
                                noteBookM67176C = noteBook;
                            } else {
                                String cid = editRecordM73073a.getCid();
                                if (!"-1".equals(cid) && !TextUtils.isEmpty(cid)) {
                                    noteBookM67176C = C17334f.m67173u(this.f67486b).m67176C(cid);
                                } else {
                                    NoteBook noteBook2 = new NoteBook();
                                    try {
                                        noteBook2.setCid("");
                                    } catch (Exception unused) {
                                    }
                                    noteBookM67176C = noteBook2;
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    } else {
                        String cid2 = editRecordM73073a.getCid();
                        if (!"-1".equals(cid2) && !TextUtils.isEmpty(cid2)) {
                            noteBookM67176C = C17334f.m67173u(this.f67486b).m67176C(cid2);
                        } else {
                            noteBookM67176C = new NoteBook();
                            noteBookM67176C.setCid("");
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67176C;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM73242a = m73242a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM73242a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$d */
    public class d implements C7685b.f {

        /* renamed from: a */
        public final /* synthetic */ CBook f67487a;

        /* renamed from: b */
        public final /* synthetic */ Intent f67488b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f67489c;

        /* renamed from: d */
        public final /* synthetic */ int f67490d;

        /* renamed from: e */
        public final /* synthetic */ Context f67491e;

        public d(final CBook val$cBook, final Intent val$intent, final Fragment val$fragment, final int val$resultCode, final Context val$finalContext) {
            this.f67487a = val$cBook;
            this.f67488b = val$intent;
            this.f67489c = val$fragment;
            this.f67490d = val$resultCode;
            this.f67491e = val$finalContext;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7685b.f
        /* renamed from: a */
        public void mo29145a() {
            CBook cBook = this.f67487a;
            if (cBook != null) {
                this.f67488b.putExtra(CReader.ARGS_CBOOK, cBook);
            }
            Fragment fragment = this.f67489c;
            if (fragment != null) {
                fragment.startActivityForResult(this.f67488b, this.f67490d);
            } else {
                Context context = this.f67491e;
                if (context instanceof Activity) {
                    ((Activity) context).startActivityForResult(this.f67488b, this.f67490d);
                } else {
                    this.f67488b.addFlags(268435456);
                    this.f67491e.startActivity(this.f67488b);
                }
            }
            if (C18599q.f67479b != null) {
                C18599q.f67479b.mo63898a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$e */
    public class e implements Observer<C32518b<TData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f67492a;

        /* renamed from: b */
        public final /* synthetic */ Observer f67493b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.util.q$e$a */
        public class a implements Observer<NoteBook> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                Observer observer = e.this.f67493b;
                if (observer != null) {
                    observer.onChanged(noteBook);
                }
            }
        }

        public e(final Context val$context, final Observer val$observer) {
            this.f67492a = val$context;
            this.f67493b = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> tDataApiResponse) {
            Observer observer;
            TData<NoteBook> tData;
            NoteBook data = null;
            if (tDataApiResponse.m132376g()) {
                if (!C26119y.m106919e0(this.f67492a) && (tData = tDataApiResponse.f125855c) != null) {
                    if (tData.getResult() == 1) {
                        data = tData.getData();
                    }
                    try {
                        C32825f.m133578j().m133580B(this.f67492a.getApplicationContext(), data, true).observe((LifecycleOwner) this.f67492a, new a());
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (tDataApiResponse.m132373d() && (observer = this.f67493b) != null) {
                observer.onChanged(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$f */
    public class f implements Observer<C32518b<TData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f67495a;

        /* renamed from: b */
        public final /* synthetic */ int f67496b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f67497c;

        /* renamed from: d */
        public final /* synthetic */ String f67498d;

        /* renamed from: e */
        public final /* synthetic */ ArrayList f67499e;

        /* renamed from: f */
        public final /* synthetic */ boolean f67500f;

        /* renamed from: g */
        public final /* synthetic */ boolean f67501g;

        /* renamed from: h */
        public final /* synthetic */ boolean f67502h;

        /* renamed from: i */
        public final /* synthetic */ boolean f67503i;

        /* renamed from: j */
        public final /* synthetic */ boolean f67504j;

        /* renamed from: k */
        public final /* synthetic */ ArrayList f67505k;

        /* renamed from: l */
        public final /* synthetic */ boolean f67506l;

        /* renamed from: m */
        public final /* synthetic */ int f67507m;

        /* renamed from: n */
        public final /* synthetic */ String f67508n;

        /* renamed from: o */
        public final /* synthetic */ PageMark f67509o;

        /* renamed from: p */
        public final /* synthetic */ CBook f67510p;

        /* renamed from: q */
        public final /* synthetic */ String f67511q;

        /* renamed from: r */
        public final /* synthetic */ String f67512r;

        /* renamed from: s */
        public final /* synthetic */ int f67513s;

        /* renamed from: t */
        public final /* synthetic */ String f67514t;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.util.q$f$a */
        public class a implements Observer<NoteBook> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                f fVar = f.this;
                if (fVar.f67496b != 8) {
                    C18599q.m73225l(fVar.f67495a, fVar.f67497c, noteBook, fVar.f67498d, fVar.f67499e, fVar.f67500f, fVar.f67501g, fVar.f67502h, fVar.f67503i, fVar.f67504j, fVar.f67505k, fVar.f67506l, fVar.f67507m, "", fVar.f67508n, fVar.f67509o, fVar.f67510p, fVar.f67511q, fVar.f67512r, fVar.f67513s, fVar.f67514t, "");
                    return;
                }
                Context context = fVar.f67495a;
                Fragment fragment = fVar.f67497c;
                String str = fVar.f67498d;
                ArrayList arrayList = fVar.f67499e;
                boolean z11 = fVar.f67500f;
                boolean z12 = fVar.f67501g;
                boolean z13 = fVar.f67502h;
                boolean z14 = fVar.f67503i;
                boolean z15 = fVar.f67504j;
                ArrayList arrayList2 = fVar.f67505k;
                boolean z16 = fVar.f67506l;
                int i11 = fVar.f67507m;
                String string = context.getString(C8207R.string.attach_note);
                f fVar2 = f.this;
                C18599q.m73225l(context, fragment, noteBook, str, arrayList, z11, z12, z13, z14, z15, arrayList2, z16, i11, string, fVar2.f67508n, fVar2.f67509o, fVar2.f67510p, fVar2.f67511q, fVar2.f67512r, fVar2.f67513s, fVar2.f67514t, "");
            }
        }

        public f(final Context val$finalContext, final int val$noteBookType, final Fragment val$fragment, final String val$releateId, final ArrayList val$attachmentList, final boolean val$showNoteDetail, final boolean val$canChangeFolder, final boolean val$isSaveDraft, final boolean val$isShowSaveDraftPmt, final boolean val$isReadNoteDraft, final ArrayList val$pictureInfos, final boolean val$needReturnData, final int val$resultCode, final String val$content, final PageMark val$pageMark, final CBook val$cBook, final String val$courseId, final String val$classId, final int val$from, final String val$extention) {
            this.f67495a = val$finalContext;
            this.f67496b = val$noteBookType;
            this.f67497c = val$fragment;
            this.f67498d = val$releateId;
            this.f67499e = val$attachmentList;
            this.f67500f = val$showNoteDetail;
            this.f67501g = val$canChangeFolder;
            this.f67502h = val$isSaveDraft;
            this.f67503i = val$isShowSaveDraftPmt;
            this.f67504j = val$isReadNoteDraft;
            this.f67505k = val$pictureInfos;
            this.f67506l = val$needReturnData;
            this.f67507m = val$resultCode;
            this.f67508n = val$content;
            this.f67509o = val$pageMark;
            this.f67510p = val$cBook;
            this.f67511q = val$courseId;
            this.f67512r = val$classId;
            this.f67513s = val$from;
            this.f67514t = val$extention;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> tDataApiResponse) {
            NoteBook data;
            if (tDataApiResponse.m132375f() || C26119y.m106919e0(this.f67495a)) {
                return;
            }
            TData<NoteBook> tData = tDataApiResponse.f125855c;
            if (tData != null && tData.getResult() == 1) {
                data = tData.getData();
            } else {
                data = null;
            }
            try {
                C18599q.m73211O(data, this.f67495a.getApplicationContext()).observe((LifecycleOwner) this.f67495a, new a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$g */
    public class g implements Observer<C32518b<TData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f67516a;

        /* renamed from: b */
        public final /* synthetic */ Bundle f67517b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f67518c;

        /* renamed from: d */
        public final /* synthetic */ int f67519d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.util.q$g$a */
        public class a implements Observer<NoteBook> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                g.this.f67517b.putParcelable("noteBook", noteBook);
                g gVar = g.this;
                C18599q.m73221h(gVar.f67516a, gVar.f67518c, gVar.f67517b, gVar.f67519d);
            }
        }

        public g(final Context val$finalContext, final Bundle val$mBundle, final Fragment val$fragment, final int val$resultCode) {
            this.f67516a = val$finalContext;
            this.f67517b = val$mBundle;
            this.f67518c = val$fragment;
            this.f67519d = val$resultCode;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> tDataApiResponse) {
            NoteBook data;
            if (tDataApiResponse.m132375f() || C26119y.m106919e0(this.f67516a)) {
                return;
            }
            TData<NoteBook> tData = tDataApiResponse.f125855c;
            if (tData != null && tData.getResult() == 1) {
                data = tData.getData();
            } else {
                data = null;
            }
            try {
                C18599q.m73211O(data, this.f67516a.getApplicationContext()).observe((LifecycleOwner) this.f67516a, new a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$j */
    public class j implements Observer<C32518b<TData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f67552a;

        /* renamed from: b */
        public final /* synthetic */ int f67553b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f67554c;

        /* renamed from: d */
        public final /* synthetic */ String f67555d;

        /* renamed from: e */
        public final /* synthetic */ ArrayList f67556e;

        /* renamed from: f */
        public final /* synthetic */ boolean f67557f;

        /* renamed from: g */
        public final /* synthetic */ boolean f67558g;

        /* renamed from: h */
        public final /* synthetic */ boolean f67559h;

        /* renamed from: i */
        public final /* synthetic */ boolean f67560i;

        /* renamed from: j */
        public final /* synthetic */ boolean f67561j;

        /* renamed from: k */
        public final /* synthetic */ ArrayList f67562k;

        /* renamed from: l */
        public final /* synthetic */ boolean f67563l;

        /* renamed from: m */
        public final /* synthetic */ int f67564m;

        /* renamed from: n */
        public final /* synthetic */ String f67565n;

        /* renamed from: o */
        public final /* synthetic */ PageMark f67566o;

        /* renamed from: p */
        public final /* synthetic */ CBook f67567p;

        /* renamed from: q */
        public final /* synthetic */ String f67568q;

        /* renamed from: r */
        public final /* synthetic */ String f67569r;

        /* renamed from: s */
        public final /* synthetic */ int f67570s;

        /* renamed from: t */
        public final /* synthetic */ String f67571t;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.util.q$j$a */
        public class a implements Observer<NoteBook> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                j jVar = j.this;
                if (jVar.f67553b != 8) {
                    C18599q.m73232s(jVar.f67552a, jVar.f67554c, noteBook, jVar.f67555d, jVar.f67556e, jVar.f67557f, jVar.f67558g, jVar.f67559h, jVar.f67560i, jVar.f67561j, jVar.f67562k, jVar.f67563l, jVar.f67564m, "", jVar.f67565n, jVar.f67566o, jVar.f67567p, jVar.f67568q, jVar.f67569r, jVar.f67570s, jVar.f67571t);
                    return;
                }
                Context context = jVar.f67552a;
                Fragment fragment = jVar.f67554c;
                String str = jVar.f67555d;
                ArrayList arrayList = jVar.f67556e;
                boolean z11 = jVar.f67557f;
                boolean z12 = jVar.f67558g;
                boolean z13 = jVar.f67559h;
                boolean z14 = jVar.f67560i;
                boolean z15 = jVar.f67561j;
                ArrayList arrayList2 = jVar.f67562k;
                boolean z16 = jVar.f67563l;
                int i11 = jVar.f67564m;
                String string = context.getString(C8207R.string.attach_note);
                j jVar2 = j.this;
                C18599q.m73232s(context, fragment, noteBook, str, arrayList, z11, z12, z13, z14, z15, arrayList2, z16, i11, string, jVar2.f67565n, jVar2.f67566o, jVar2.f67567p, jVar2.f67568q, jVar2.f67569r, jVar2.f67570s, jVar2.f67571t);
            }
        }

        public j(final Context val$finalContext, final int val$noteBookType, final Fragment val$fragment, final String val$releateId, final ArrayList val$attachmentList, final boolean val$showNoteDetail, final boolean val$canChangeFolder, final boolean val$isSaveDraft, final boolean val$isShowSaveDraftPmt, final boolean val$isReadNoteDraft, final ArrayList val$pictureInfos, final boolean val$needReturnData, final int val$resultCode, final String val$content, final PageMark val$pageMark, final CBook val$cBook, final String val$courseId, final String val$classId, final int val$from, final String val$extention) {
            this.f67552a = val$finalContext;
            this.f67553b = val$noteBookType;
            this.f67554c = val$fragment;
            this.f67555d = val$releateId;
            this.f67556e = val$attachmentList;
            this.f67557f = val$showNoteDetail;
            this.f67558g = val$canChangeFolder;
            this.f67559h = val$isSaveDraft;
            this.f67560i = val$isShowSaveDraftPmt;
            this.f67561j = val$isReadNoteDraft;
            this.f67562k = val$pictureInfos;
            this.f67563l = val$needReturnData;
            this.f67564m = val$resultCode;
            this.f67565n = val$content;
            this.f67566o = val$pageMark;
            this.f67567p = val$cBook;
            this.f67568q = val$courseId;
            this.f67569r = val$classId;
            this.f67570s = val$from;
            this.f67571t = val$extention;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> tDataApiResponse) {
            NoteBook data;
            if (tDataApiResponse.m132375f() || C26119y.m106919e0(this.f67552a)) {
                return;
            }
            TData<NoteBook> tData = tDataApiResponse.f125855c;
            if (tData != null && tData.getResult() == 1) {
                data = tData.getData();
            } else {
                data = null;
            }
            try {
                C18599q.m73211O(data, this.f67552a).observe((LifecycleOwner) this.f67552a, new a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$k */
    public class k implements Observer<C32518b<TData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f67573a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f67574b;

        /* renamed from: c */
        public final /* synthetic */ boolean f67575c;

        /* renamed from: d */
        public final /* synthetic */ String f67576d;

        /* renamed from: e */
        public final /* synthetic */ boolean f67577e;

        /* renamed from: f */
        public final /* synthetic */ boolean f67578f;

        /* renamed from: g */
        public final /* synthetic */ boolean f67579g;

        /* renamed from: h */
        public final /* synthetic */ String f67580h;

        /* renamed from: i */
        public final /* synthetic */ String f67581i;

        /* renamed from: j */
        public final /* synthetic */ Fragment f67582j;

        /* renamed from: k */
        public final /* synthetic */ int f67583k;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.util.q$k$a */
        public class a implements Observer<NoteBook> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("noteBook", noteBook);
                bundle.putParcelableArrayList("listAttachment", k.this.f67574b);
                bundle.putBoolean("canChangeFolder", k.this.f67575c);
                bundle.putBoolean("isReadNoteDraft", false);
                bundle.putString("other", k.this.f67576d);
                bundle.putBoolean("needReturnData", k.this.f67577e);
                bundle.putBoolean("showNoteDetail", k.this.f67578f);
                bundle.putBoolean("useNewEditor", true);
                bundle.putBoolean("needupload", k.this.f67579g);
                if (C26117w.m106867s(k.this.f67580h) && C26117w.m106867s(k.this.f67581i)) {
                    k kVar = k.this;
                    C18599q.m73221h(kVar.f67573a, kVar.f67582j, bundle, kVar.f67583k);
                    return;
                }
                Note note = new Note();
                note.setTitle(k.this.f67580h);
                String string = UUID.randomUUID().toString();
                note.setCid(string);
                EditorData editorData = new EditorData();
                editorData.setId(string);
                editorData.setContent(k.this.f67581i);
                editorData.setTitle(k.this.f67580h);
                note.setEditorData(editorData);
                note.setIsRtf(1);
                k kVar2 = k.this;
                LifecycleOwner lifecycleOwner = kVar2.f67582j;
                if (lifecycleOwner == null) {
                    lifecycleOwner = (LifecycleOwner) kVar2.f67573a;
                }
                bundle.putString("_note_holder_id", DataHolder.m31235r(lifecycleOwner, Note.class).m31239k(note).m31238j(true).m31237g());
                k kVar3 = k.this;
                C18599q.m73221h(kVar3.f67573a, kVar3.f67582j, bundle, kVar3.f67583k);
            }
        }

        public k(final Context val$finalContext, final ArrayList val$attachmentList, final boolean val$canChangeFolder, final String val$other, final boolean val$needReturnData, final boolean val$showNoteDetail, final boolean val$needupload, final String val$title, final String val$content, final Fragment val$fragment, final int val$resultCode) {
            this.f67573a = val$finalContext;
            this.f67574b = val$attachmentList;
            this.f67575c = val$canChangeFolder;
            this.f67576d = val$other;
            this.f67577e = val$needReturnData;
            this.f67578f = val$showNoteDetail;
            this.f67579g = val$needupload;
            this.f67580h = val$title;
            this.f67581i = val$content;
            this.f67582j = val$fragment;
            this.f67583k = val$resultCode;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> tDataApiResponse) {
            NoteBook data;
            if (tDataApiResponse.m132375f() || C26119y.m106919e0(this.f67573a)) {
                return;
            }
            TData<NoteBook> tData = tDataApiResponse.f125855c;
            if (tData != null && tData.getResult() == 1) {
                data = tData.getData();
            } else {
                data = null;
            }
            try {
                C18599q.m73211O(data, this.f67573a).observe((LifecycleOwner) this.f67573a, new a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$l */
    public class l implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67585a;

        public l(final MediatorLiveData val$liveData) {
            this.f67585a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            this.f67585a.postValue(noteBook);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$m */
    public interface m {
        /* renamed from: a */
        void mo63898a();
    }

    /* renamed from: B */
    public static void m73198B(Context context, Fragment fragment, int noteBookType, String releateId, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft) {
        m73200D(context, fragment, noteBookType, releateId, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, false, -1);
    }

    /* renamed from: C */
    public static void m73199C(Context context, Fragment fragment, int noteBookType, String releateId, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, String extention) {
        m73236y(context, fragment, noteBookType, releateId, null, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, null, false, -1, null, null, null, null, extention);
    }

    /* renamed from: D */
    public static void m73200D(Context context, Fragment fragment, int noteBookType, String releateId, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, boolean needReturnData, int resultCode) {
        m73235x(context, fragment, noteBookType, releateId, null, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, null, needReturnData, resultCode, null, null, null, null);
    }

    /* renamed from: G */
    public static void m73203G(Context context, Fragment fragment, String bookId, String noteBookName, String noteBookIntro, int openState, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String content, PageMark pageMark, CBook cBook, String tag) {
        if (context == null && fragment == null) {
            return;
        }
        Context context2 = context == null ? fragment.getContext() : context;
        C18590h.m73076a((LifecycleOwner) context2, bookId, noteBookName, noteBookIntro, openState, tag, new h(context2, fragment, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, content, pageMark, cBook));
    }

    /* renamed from: H */
    public static void m73204H(Context context, Fragment fragment, NoteBook noteBook, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String title, String content, PageMark pageMark, CBook cBook, String noteId) {
        if (context == null && fragment == null) {
            return;
        }
        if (context == null) {
            context = fragment.getContext();
        }
        Intent intent = new Intent(context, (Class<?>) CreateNoteActivity.class);
        if (attachmentList != null) {
            intent.putExtra("listAttachment", attachmentList);
        }
        intent.putExtra("noteBook", noteBook);
        intent.putExtra("noteId", noteId);
        intent.putExtra("showNoteDetail", showNoteDetail);
        intent.putExtra("releateId", releateId);
        intent.putExtra("canChangeFolder", canChangeFolder);
        intent.putExtra("isSaveDraft", isSaveDraft);
        intent.putExtra("isShowSaveDraftPmt", isShowSaveDraftPmt);
        intent.putExtra("isReadNoteDraft", isReadNoteDraft);
        intent.putExtra("needReturnData", needReturnData);
        if (pictureInfos != null) {
            intent.putExtra("pictureList", pictureInfos);
        }
        if (!C26117w.m106867s(title)) {
            intent.putExtra("title", title);
        }
        if (!C26117w.m106867s(content)) {
            intent.putExtra("content", content);
        }
        if (pageMark != null) {
            intent.putExtra(CReader.ARGS_PAGE_MARK, pageMark);
        }
        if (context instanceof Activity) {
            C7685b.m29117f(context).m29130d(fragment != null ? fragment.getActivity() : (Activity) context, new d(cBook, intent, fragment, resultCode, context));
            return;
        }
        intent.addFlags(268435456);
        context.startActivity(intent);
        m mVar = f67479b;
        if (mVar != null) {
            mVar.mo63898a();
        }
    }

    /* renamed from: I */
    public static void m73205I(Context context, Fragment fragment, String bookId, String noteBookName, String noteBookIntro, int openState, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String content, PageMark pageMark, CBook cBook, String noteId) {
        if (context == null && fragment == null) {
            return;
        }
        Context context2 = context == null ? fragment.getContext() : context;
        C18590h.m73076a((LifecycleOwner) context2, bookId, noteBookName, noteBookIntro, openState, "", new i(context2, fragment, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, content, pageMark, cBook, noteId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J */
    public static void m73206J(int type, Context context, Observer<NoteBook> observer) {
        C18590h.m73078c((LifecycleOwner) context, type, "", new e(context, observer));
    }

    /* renamed from: K */
    public static void m73207K(Activity activity, int note_requestCode, int noteBook_requestCode, ArrayList<Parcelable> listSelected) {
        m73209M(activity, null, note_requestCode, noteBook_requestCode, listSelected, 0);
    }

    /* renamed from: L */
    public static void m73208L(Activity activity, Fragment fragment, int note_requestCode, int noteBook_requestCode, ArrayList<Parcelable> listSelected) {
        m73209M(activity, fragment, note_requestCode, noteBook_requestCode, listSelected, 0);
    }

    /* renamed from: M */
    public static void m73209M(Activity activity, Fragment fragment, int note_requestCode, int noteBook_requestCode, ArrayList<Parcelable> listSelected, int from) {
        m73210N(activity, fragment, note_requestCode, noteBook_requestCode, listSelected, from, 0);
    }

    /* renamed from: f */
    public static void m73219f() {
        f67479b = null;
    }

    /* renamed from: m */
    public static void m73226m(Context context, Fragment fragment, NoteBook noteBook, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String title, String content, PageMark pageMark, CBook cBook, String courseId, String classId, int from, String extension, String other, String ocrText) {
        if (context == null && fragment == null) {
            return;
        }
        if (context == null) {
            context = fragment.getContext();
        }
        Intent intent = new Intent(context, (Class<?>) CreateNoteActivity.class);
        if (attachmentList != null) {
            intent.putExtra("listAttachment", attachmentList);
        }
        intent.putExtra("noteBook", noteBook);
        intent.putExtra("showNoteDetail", showNoteDetail);
        intent.putExtra("releateId", releateId);
        intent.putExtra("canChangeFolder", canChangeFolder);
        intent.putExtra("isSaveDraft", isSaveDraft);
        intent.putExtra("isShowSaveDraftPmt", isShowSaveDraftPmt);
        intent.putExtra("isReadNoteDraft", isReadNoteDraft);
        intent.putExtra("needReturnData", needReturnData);
        intent.putExtra("useNewEditor", true);
        intent.putExtra("courseId", courseId);
        intent.putExtra("classId", classId);
        intent.putExtra("extension", extension);
        intent.putExtra("other", other);
        intent.putExtra("ocr_text", ocrText);
        intent.putExtra(C10883e.f36843a, from);
        if (pictureInfos != null) {
            intent.putExtra("pictureList", pictureInfos);
        }
        if (!C26117w.m106867s(title)) {
            intent.putExtra("title", title);
        }
        if (!C26117w.m106867s(content)) {
            intent.putExtra("content", content);
        }
        if (pageMark != null) {
            intent.putExtra(CReader.ARGS_PAGE_MARK, pageMark);
        }
        if (cBook != null) {
            intent.putExtra(CReader.ARGS_CBOOK, cBook);
        }
        if (!C26117w.m106867s(releateId) && C26117w.m106852d(releateId, CreateNoteEditorFragment.f63083M1)) {
            C6335d.m22919d().mo22909i("createNewNote", "---releateId-" + releateId + "--------onEditRelateId====" + CreateNoteEditorFragment.f63083M1);
            intent.addFlags(131072);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, resultCode);
        } else if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, resultCode);
        } else {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
        m mVar = f67479b;
        if (mVar != null) {
            mVar.mo63898a();
        }
    }

    /* renamed from: n */
    public static void m73227n(Context context, Fragment fragment, boolean isSaveDraft, boolean isShowSaveDraftPmt, ArrayList<ForwardPictureInfo> pictureInfos, String content) {
        m73229p(context, fragment, false, true, isSaveDraft, isShowSaveDraftPmt, false, pictureInfos, false, 0, "", content);
    }

    /* renamed from: p */
    public static void m73229p(Context context, Fragment fragment, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String title, String content) {
        m73222i(context, fragment, null, "", null, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, title, content, null, null);
    }

    /* renamed from: s */
    public static void m73232s(Context context, Fragment fragment, NoteBook noteBook, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String title, String content, PageMark pageMark, CBook cBook, String courseId, String classId, int from, String extension) {
        if (context == null && fragment == null) {
            return;
        }
        if (context == null) {
            context = fragment.getContext();
        }
        Intent intent = new Intent(context, (Class<?>) CreateNoteActivity4Meeting.class);
        if (attachmentList != null) {
            intent.putExtra("listAttachment", attachmentList);
        }
        intent.putExtra("noteBook", noteBook);
        intent.putExtra("showNoteDetail", showNoteDetail);
        intent.putExtra("releateId", releateId);
        intent.putExtra("canChangeFolder", canChangeFolder);
        intent.putExtra("isSaveDraft", isSaveDraft);
        intent.putExtra("isShowSaveDraftPmt", isShowSaveDraftPmt);
        intent.putExtra("isReadNoteDraft", isReadNoteDraft);
        intent.putExtra("needReturnData", needReturnData);
        intent.putExtra("useNewEditor", true);
        intent.putExtra("courseId", courseId);
        intent.putExtra("classId", classId);
        intent.putExtra("extension", extension);
        intent.putExtra(C10883e.f36843a, from);
        intent.addFlags(131072);
        if (pictureInfos != null) {
            intent.putExtra("pictureList", pictureInfos);
        }
        if (!C26117w.m106867s(title)) {
            intent.putExtra("title", title);
        }
        if (!C26117w.m106867s(content)) {
            intent.putExtra("content", content);
        }
        if (pageMark != null) {
            intent.putExtra(CReader.ARGS_PAGE_MARK, pageMark);
        }
        if (cBook != null) {
            intent.putExtra(CReader.ARGS_CBOOK, cBook);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, resultCode);
        } else if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, resultCode);
        } else {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
        m mVar = f67479b;
        if (mVar != null) {
            mVar.mo63898a();
        }
    }

    /* renamed from: w */
    public static void m73234w(Context context, Fragment fragment, int noteBookType, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode) {
        m73235x(context, fragment, noteBookType, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, null, null, null, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$h */
    public class h implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f67521a;

        /* renamed from: b */
        public final /* synthetic */ Fragment f67522b;

        /* renamed from: c */
        public final /* synthetic */ ArrayList f67523c;

        /* renamed from: d */
        public final /* synthetic */ boolean f67524d;

        /* renamed from: e */
        public final /* synthetic */ boolean f67525e;

        /* renamed from: f */
        public final /* synthetic */ boolean f67526f;

        /* renamed from: g */
        public final /* synthetic */ boolean f67527g;

        /* renamed from: h */
        public final /* synthetic */ boolean f67528h;

        /* renamed from: i */
        public final /* synthetic */ ArrayList f67529i;

        /* renamed from: j */
        public final /* synthetic */ boolean f67530j;

        /* renamed from: k */
        public final /* synthetic */ int f67531k;

        /* renamed from: l */
        public final /* synthetic */ String f67532l;

        /* renamed from: m */
        public final /* synthetic */ PageMark f67533m;

        /* renamed from: n */
        public final /* synthetic */ CBook f67534n;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.util.q$h$a */
        public class a implements Observer<NoteBook> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                h hVar = h.this;
                C18599q.m73222i(hVar.f67521a, hVar.f67522b, noteBook, "", hVar.f67523c, hVar.f67524d, hVar.f67525e, hVar.f67526f, hVar.f67527g, hVar.f67528h, hVar.f67529i, hVar.f67530j, hVar.f67531k, "", hVar.f67532l, hVar.f67533m, hVar.f67534n);
            }
        }

        public h(final Context val$finalContext, final Fragment val$fragment, final ArrayList val$attachmentList, final boolean val$showNoteDetail, final boolean val$canChangeFolder, final boolean val$isSaveDraft, final boolean val$isShowSaveDraftPmt, final boolean val$isReadNoteDraft, final ArrayList val$pictureInfos, final boolean val$needReturnData, final int val$resultCode, final String val$content, final PageMark val$pageMark, final CBook val$cBook) {
            this.f67521a = val$finalContext;
            this.f67522b = val$fragment;
            this.f67523c = val$attachmentList;
            this.f67524d = val$showNoteDetail;
            this.f67525e = val$canChangeFolder;
            this.f67526f = val$isSaveDraft;
            this.f67527g = val$isShowSaveDraftPmt;
            this.f67528h = val$isReadNoteDraft;
            this.f67529i = val$pictureInfos;
            this.f67530j = val$needReturnData;
            this.f67531k = val$resultCode;
            this.f67532l = val$content;
            this.f67533m = val$pageMark;
            this.f67534n = val$cBook;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            NoteBook noteBook;
            String strOptString;
            if (!tDataApiResponse.m132375f() && !C26119y.m106919e0(this.f67521a)) {
                TData<String> tData = tDataApiResponse.f125855c;
                NoteBook noteBook2 = null;
                if (tData != null && tData.getResult() == 1) {
                    String data = tData.getData();
                    if (!C26117w.m106867s(data)) {
                        try {
                            JSONObject jSONObject = new JSONObject(data);
                            strOptString = jSONObject.optString("notebook");
                            String strOptString2 = jSONObject.optString("readingNotebook");
                            if (!C26117w.m106867s(strOptString2)) {
                                noteBook = (NoteBook) C41243d.m166798a().m107935r(strOptString2, NoteBook.class);
                            } else {
                                noteBook = null;
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            noteBook = null;
                        }
                        try {
                            if (!C26117w.m106867s(strOptString)) {
                                noteBook2 = (NoteBook) C41243d.m166798a().m107935r(strOptString, NoteBook.class);
                            }
                        } catch (JSONException e12) {
                            e = e12;
                            e.printStackTrace();
                            C18599q.m73212P(noteBook2, noteBook, this.f67521a.getApplicationContext()).observe((LifecycleOwner) this.f67521a, new a());
                        }
                    }
                } else {
                    noteBook = null;
                }
                try {
                    C18599q.m73212P(noteBook2, noteBook, this.f67521a.getApplicationContext()).observe((LifecycleOwner) this.f67521a, new a());
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.q$i */
    public class i implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f67536a;

        /* renamed from: b */
        public final /* synthetic */ Fragment f67537b;

        /* renamed from: c */
        public final /* synthetic */ ArrayList f67538c;

        /* renamed from: d */
        public final /* synthetic */ boolean f67539d;

        /* renamed from: e */
        public final /* synthetic */ boolean f67540e;

        /* renamed from: f */
        public final /* synthetic */ boolean f67541f;

        /* renamed from: g */
        public final /* synthetic */ boolean f67542g;

        /* renamed from: h */
        public final /* synthetic */ boolean f67543h;

        /* renamed from: i */
        public final /* synthetic */ ArrayList f67544i;

        /* renamed from: j */
        public final /* synthetic */ boolean f67545j;

        /* renamed from: k */
        public final /* synthetic */ int f67546k;

        /* renamed from: l */
        public final /* synthetic */ String f67547l;

        /* renamed from: m */
        public final /* synthetic */ PageMark f67548m;

        /* renamed from: n */
        public final /* synthetic */ CBook f67549n;

        /* renamed from: o */
        public final /* synthetic */ String f67550o;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.util.q$i$a */
        public class a implements Observer<NoteBook> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                i iVar = i.this;
                C18599q.m73204H(iVar.f67536a, iVar.f67537b, noteBook, "", iVar.f67538c, iVar.f67539d, iVar.f67540e, iVar.f67541f, iVar.f67542g, iVar.f67543h, iVar.f67544i, iVar.f67545j, iVar.f67546k, "", iVar.f67547l, iVar.f67548m, iVar.f67549n, iVar.f67550o);
            }
        }

        public i(final Context val$finalContext, final Fragment val$fragment, final ArrayList val$attachmentList, final boolean val$showNoteDetail, final boolean val$canChangeFolder, final boolean val$isSaveDraft, final boolean val$isShowSaveDraftPmt, final boolean val$isReadNoteDraft, final ArrayList val$pictureInfos, final boolean val$needReturnData, final int val$resultCode, final String val$content, final PageMark val$pageMark, final CBook val$cBook, final String val$noteId) {
            this.f67536a = val$finalContext;
            this.f67537b = val$fragment;
            this.f67538c = val$attachmentList;
            this.f67539d = val$showNoteDetail;
            this.f67540e = val$canChangeFolder;
            this.f67541f = val$isSaveDraft;
            this.f67542g = val$isShowSaveDraftPmt;
            this.f67543h = val$isReadNoteDraft;
            this.f67544i = val$pictureInfos;
            this.f67545j = val$needReturnData;
            this.f67546k = val$resultCode;
            this.f67547l = val$content;
            this.f67548m = val$pageMark;
            this.f67549n = val$cBook;
            this.f67550o = val$noteId;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            NoteBook noteBook;
            String strOptString;
            if (!tDataApiResponse.m132375f() && !C26119y.m106919e0(this.f67536a)) {
                TData<String> tData = tDataApiResponse.f125855c;
                NoteBook noteBook2 = null;
                if (tData != null && tData.getResult() == 1) {
                    String data = tData.getData();
                    if (!C26117w.m106867s(data)) {
                        try {
                            JSONObject jSONObject = new JSONObject(data);
                            strOptString = jSONObject.optString("notebook");
                            String strOptString2 = jSONObject.optString("readingNotebook");
                            if (!C26117w.m106867s(strOptString2)) {
                                noteBook = (NoteBook) C41243d.m166798a().m107935r(strOptString2, NoteBook.class);
                            } else {
                                noteBook = null;
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            noteBook = null;
                        }
                        try {
                            if (!C26117w.m106867s(strOptString)) {
                                noteBook2 = (NoteBook) C41243d.m166798a().m107935r(strOptString, NoteBook.class);
                            }
                        } catch (JSONException e12) {
                            e = e12;
                            e.printStackTrace();
                            C18599q.m73212P(noteBook2, noteBook, this.f67536a.getApplicationContext()).observe((LifecycleOwner) this.f67536a, new a());
                        }
                    }
                } else {
                    noteBook = null;
                }
                try {
                    C18599q.m73212P(noteBook2, noteBook, this.f67536a.getApplicationContext()).observe((LifecycleOwner) this.f67536a, new a());
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
    }

    /* renamed from: A */
    public static void m73197A(Context context, Fragment fragment, int noteBookType, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String content, PageMark pageMark, CBook cBook, String tag, String courseId, String classId, int from, String extention) {
        if (context == null && fragment == null) {
            return;
        }
        Context context2 = context == null ? fragment.getContext() : context;
        C18590h.m73078c((LifecycleOwner) context2, noteBookType, tag, new f(context2, noteBookType, fragment, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, content, pageMark, cBook, courseId, classId, from, extention));
    }

    /* renamed from: E */
    public static void m73201E(Context context, Fragment fragment, int noteBookType, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String content, PageMark pageMark, CBook cBook, String tag, String courseId, String classId, int from, String extention) {
        if (context == null && fragment == null) {
            return;
        }
        Context context2 = context == null ? fragment.getContext() : context;
        try {
            C18590h.m73078c((LifecycleOwner) context2, noteBookType, tag, new j(context2, noteBookType, fragment, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, content, pageMark, cBook, courseId, classId, from, extention));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F */
    public static void m73202F(Context context, Fragment fragment, int noteBookType, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean needReturnData, boolean needupload, int resultCode, String content, String title, String other) {
        if (context == null && fragment == null) {
            return;
        }
        if (context == null) {
            context = fragment.getContext();
        }
        Context context2 = context;
        try {
            C18590h.m73078c((LifecycleOwner) context2, noteBookType, "", new k(context2, attachmentList, canChangeFolder, other, needReturnData, showNoteDetail, needupload, title, content, fragment, resultCode));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public static void m73210N(Activity activity, Fragment fragment, int note_requestCode, int noteBook_requestCode, ArrayList<Parcelable> listSelected, int from, int selMaxCount) {
        if (activity == null && fragment == null) {
            return;
        }
        if (activity == null) {
            activity = fragment.getActivity();
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putInt(C10883e.f36843a, from);
        if (listSelected != null && !listSelected.isEmpty()) {
            SelectNoteData selectNoteData = new SelectNoteData();
            selectNoteData.addAll(listSelected);
            bundle.putString("_note_data_holder_id", DataHolder.m31235r(fragment != null ? fragment : (LifecycleOwner) activity, SelectNoteData.class).m31239k(selectNoteData).m31238j(true).m31237g());
        }
        bundle.putInt("limitCount", selMaxCount);
        if (fragment != null) {
            C8107h.m31050e(fragment, NoteListResultFragment.class, bundle, noteBook_requestCode);
        } else {
            C8107h.m31048c(activity, NoteListResultFragment.class, bundle, noteBook_requestCode);
        }
    }

    /* renamed from: O */
    public static LiveData<NoteBook> m73211O(NoteBook noteBook, Context context) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new c(noteBook, context)).mo31205b(new b(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: P */
    public static LiveData<NoteBook> m73212P(NoteBook noteBook, NoteBook readingNoteBook, Context context) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new a(readingNoteBook, context, noteBook)).mo31205b(new l(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: Q */
    public static void m73213Q(m listener) {
        f67479b = listener;
    }

    /* renamed from: h */
    public static void m73221h(Context context, Fragment fragment, Bundle bundle, int resultCode) {
        if (context == null && fragment == null) {
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (context == null) {
            context = fragment.getContext();
        }
        Intent intent = new Intent(context, (Class<?>) CreateNoteActivity.class);
        bundle.putParcelable("noteBook", (NoteBook) bundle.getParcelable("noteBook"));
        intent.putExtras(bundle);
        if (fragment != null) {
            fragment.startActivityForResult(intent, resultCode);
        } else if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, resultCode);
        } else {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
        m mVar = f67479b;
        if (mVar != null) {
            mVar.mo63898a();
        }
    }

    /* renamed from: i */
    public static void m73222i(Context context, Fragment fragment, NoteBook noteBook, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String title, String content, PageMark pageMark, CBook cBook) {
        m73223j(context, fragment, noteBook, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, title, content, pageMark, cBook, null);
    }

    /* renamed from: j */
    public static void m73223j(Context context, Fragment fragment, NoteBook noteBook, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String title, String content, PageMark pageMark, CBook cBook, String extention) {
        m73225l(context, fragment, noteBook, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, title, content, pageMark, cBook, null, null, 0, extention, null);
    }

    /* renamed from: k */
    public static void m73224k(Context context, Fragment fragment, NoteBook noteBook, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String title, String content, PageMark pageMark, CBook cBook, String courseId, String classId, int from) {
        m73225l(context, fragment, noteBook, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, title, content, pageMark, cBook, courseId, classId, from, null, null);
    }

    /* renamed from: l */
    public static void m73225l(Context context, Fragment fragment, NoteBook noteBook, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String title, String content, PageMark pageMark, CBook cBook, String courseId, String classId, int from, String extension, String other) {
        m73226m(context, fragment, noteBook, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, title, content, pageMark, cBook, courseId, classId, from, extension, other, "");
    }

    /* renamed from: o */
    public static void m73228o(Context context, Fragment fragment, boolean isSaveDraft, boolean isShowSaveDraftPmt, ArrayList<ForwardPictureInfo> pictureInfos, String content, String ocrText) {
        m73226m(context, fragment, null, "", null, false, true, isSaveDraft, isShowSaveDraftPmt, false, pictureInfos, false, 0, "", content, null, null, "", "", 0, null, null, ocrText);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static Intent m73230q(Context context, Uri fileUri, String firefly_share_title) {
        Intent intent = new Intent(context, (Class<?>) CreateNoteActivity.class);
        intent.putExtra("useNewEditor", true);
        intent.putExtra("isSaveDraft", true);
        intent.putExtra(NewCommonHtmlEditorFragment.f25584f2, firefly_share_title);
        intent.putExtra(CommonHtmlEditorFragment.f25104Y1, fileUri);
        intent.putExtra(CommonHtmlEditorFragment.f25075E3, true);
        if (C18586d.m73064c(context) || C0112b.m563d()) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
            return intent;
        }
        try {
            if (StringUtils.isEmpty(firefly_share_title)) {
                return intent;
            }
            Note note = new Note();
            note.setTitle(firefly_share_title);
            String string = UUID.randomUUID().toString();
            note.setCid(string);
            EditorData editorData = new EditorData();
            editorData.setId(string);
            editorData.setTitle(firefly_share_title);
            note.setEditorData(editorData);
            note.setIsRtf(1);
            intent.putExtra("_note_holder_id", DataHolder.m31235r((LifecycleOwner) context, Note.class).m31239k(note).m31238j(true).m31237g());
            return intent;
        } catch (Exception e11) {
            e11.printStackTrace();
            return intent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public static Intent m73231r(Context context, String content, String firefly_share_title) {
        String strReplaceAll = firefly_share_title.replaceAll("\n", "<br>");
        String strReplaceAll2 = content.replaceAll("\n", "<br>");
        Intent intent = new Intent(context, (Class<?>) CreateNoteActivity.class);
        intent.putExtra("useNewEditor", true);
        intent.putExtra("isSaveDraft", true);
        intent.putExtra(NewCommonHtmlEditorFragment.f25584f2, strReplaceAll);
        intent.putExtra(CommonHtmlEditorFragment.f25075E3, true);
        intent.putExtra("content", strReplaceAll2);
        if (C18586d.m73064c(context) || C0112b.m563d()) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
            return intent;
        }
        try {
            if (StringUtils.isEmpty(strReplaceAll)) {
                return intent;
            }
            Note note = new Note();
            note.setTitle(strReplaceAll);
            String string = UUID.randomUUID().toString();
            note.setCid(string);
            EditorData editorData = new EditorData();
            editorData.setId(string);
            editorData.setTitle(strReplaceAll);
            note.setEditorData(editorData);
            note.setIsRtf(1);
            intent.putExtra("_note_holder_id", DataHolder.m31235r((LifecycleOwner) context, Note.class).m31239k(note).m31238j(true).m31237g());
            return intent;
        } catch (Exception e11) {
            e11.printStackTrace();
            return intent;
        }
    }

    /* renamed from: v */
    public static void m73233v(Context context, Fragment fragment, int noteBookType, String tag, Bundle bundle, int resultCode) {
        if (context == null && fragment == null) {
            return;
        }
        if (context == null) {
            context = fragment.getContext();
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        C18590h.m73078c((LifecycleOwner) context, noteBookType, tag, new g(context, bundle, fragment, resultCode));
    }

    /* renamed from: x */
    public static void m73235x(Context context, Fragment fragment, int noteBookType, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String content, PageMark pageMark, CBook cBook, String tag) {
        m73236y(context, fragment, noteBookType, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, content, pageMark, cBook, tag, null);
    }

    /* renamed from: y */
    public static void m73236y(Context context, Fragment fragment, int noteBookType, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String content, PageMark pageMark, CBook cBook, String tag, String extention) {
        m73197A(context, fragment, noteBookType, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, content, pageMark, cBook, tag, null, null, 0, extention);
    }

    /* renamed from: z */
    public static void m73237z(Context context, Fragment fragment, int noteBookType, String releateId, ArrayList<Attachment> attachmentList, boolean showNoteDetail, boolean canChangeFolder, boolean isSaveDraft, boolean isShowSaveDraftPmt, boolean isReadNoteDraft, ArrayList<ForwardPictureInfo> pictureInfos, boolean needReturnData, int resultCode, String content, PageMark pageMark, CBook cBook, String tag, String courseId, String classId, int from) {
        m73197A(context, fragment, noteBookType, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, needReturnData, resultCode, content, pageMark, cBook, tag, courseId, classId, from, null);
    }

    /* renamed from: t */
    public void m73238t(int noteBookType, final String releateId, final ArrayList<Attachment> attachmentList, final boolean showNoteDetail, final boolean canChangeFolder, final boolean isSaveDraft, final boolean isShowSaveDraftPmt, final boolean isReadNoteDraft, final ArrayList<ForwardPictureInfo> pictureInfos) {
        m73235x(this.f67480a, null, noteBookType, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, false, 0, null, null, null, null);
    }

    /* renamed from: u */
    public void m73239u(int noteBookType, final String releateId, final ArrayList<Attachment> attachmentList, final boolean showNoteDetail, final boolean canChangeFolder, final boolean isSaveDraft, final boolean isShowSaveDraftPmt, final boolean isReadNoteDraft, final ArrayList<ForwardPictureInfo> pictureInfos, int from) {
        m73237z(this.f67480a, null, noteBookType, releateId, attachmentList, showNoteDetail, canChangeFolder, isSaveDraft, isShowSaveDraftPmt, isReadNoteDraft, pictureInfos, false, 0, null, null, null, null, null, null, from);
    }

    public C18599q(Context context) {
        this.f67480a = context;
    }

    /* renamed from: g */
    public static void m73220g(Context context, int resultCode) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) CreateNoteActivity.class);
        intent.putExtra("useNewEditor", true);
        intent.putExtra("isSaveDraft", true);
        intent.putExtra(CommonHtmlEditorFragment.f25075E3, true);
        if (C18586d.m73064c(context) || C0112b.m563d()) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, resultCode);
        } else {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }
}
