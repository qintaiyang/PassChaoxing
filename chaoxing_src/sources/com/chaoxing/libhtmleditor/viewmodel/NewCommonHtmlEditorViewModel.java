package com.chaoxing.libhtmleditor.viewmodel;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import ca.C3168a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.bean.CreatePptActiveResponse;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.libhtmleditor.manager.C7692i;
import com.chaoxing.libhtmleditor.manager.C7693j;
import com.chaoxing.libhtmleditor.manager.C7694k;
import com.chaoxing.libhtmleditor.manager.C7695l;
import com.chaoxing.libhtmleditor.p215ui.C8019u1;
import com.chaoxing.libhtmleditor.p215ui.C8025w1;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.libhtmleditor.utils.NetworkHelper;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.activity.EpubSharedNoteActivity;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.UserToken;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17346r;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22800w;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.C26861d;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import de.C32518b;
import de.C32535s;
import fj.InterfaceC33088a;
import fj.InterfaceC33091d;
import ie.C33960f;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;
import md.AbstractC37734d;
import md.C37732b;
import ne.C37914j;
import ne.C37916l;
import ne.InterfaceC37920p;
import ne.InterfaceC37924t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p624he.C33627c;
import p783nd.InterfaceC37904a;
import p858pd.C38979a;
import p881qd.C39277c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NewCommonHtmlEditorViewModel extends AndroidViewModel implements C7694k.a, InterfaceC37924t, InterfaceC37920p, C7693j.a {

    /* renamed from: o1 */
    public static final int f26123o1 = 1;

    /* renamed from: p1 */
    public static String f26124p1 = null;

    /* renamed from: q1 */
    public static int f26125q1 = 20;

    /* renamed from: r1 */
    public static final int f26126r1 = 1080;

    /* renamed from: A */
    public int f26127A;

    /* renamed from: B */
    public String f26128B;

    /* renamed from: C */
    public int f26129C;

    /* renamed from: C0 */
    public boolean f26130C0;

    /* renamed from: D */
    public boolean f26131D;

    /* renamed from: E */
    public float f26132E;

    /* renamed from: F */
    public float f26133F;

    /* renamed from: G */
    public float f26134G;

    /* renamed from: H */
    public float f26135H;

    /* renamed from: I */
    public String f26136I;

    /* renamed from: J */
    public boolean f26137J;

    /* renamed from: K */
    public String f26138K;

    /* renamed from: L */
    public String f26139L;

    /* renamed from: M */
    public boolean f26140M;

    /* renamed from: N */
    public ArrayList<Object> f26141N;

    /* renamed from: O */
    public boolean f26142O;

    /* renamed from: P */
    public boolean f26143P;

    /* renamed from: P0 */
    public String f26144P0;

    /* renamed from: Q */
    public boolean f26145Q;

    /* renamed from: R */
    public String f26146R;

    /* renamed from: S */
    public int[][] f26147S;

    /* renamed from: T */
    public String f26148T;

    /* renamed from: U */
    public String f26149U;

    /* renamed from: V */
    public String f26150V;

    /* renamed from: V0 */
    public String f26151V0;

    /* renamed from: W */
    public Group f26152W;

    /* renamed from: W0 */
    public String f26153W0;

    /* renamed from: X */
    public long f26154X;

    /* renamed from: X0 */
    public Note f26155X0;

    /* renamed from: Y */
    public int f26156Y;

    /* renamed from: Y0 */
    public String f26157Y0;

    /* renamed from: Z */
    public String f26158Z;

    /* renamed from: Z0 */
    public int f26159Z0;

    /* renamed from: a */
    public EditorData f26160a;

    /* renamed from: a0 */
    public NoteBook f26161a0;

    /* renamed from: a1 */
    public C8019u1 f26162a1;

    /* renamed from: b */
    public NewCommonHtmlEditorFragment.InterfaceC7836a1 f26163b;

    /* renamed from: b0 */
    public NetworkHelper f26164b0;

    /* renamed from: b1 */
    public Handler f26165b1;

    /* renamed from: c */
    public boolean f26166c;

    /* renamed from: c0 */
    public boolean f26167c0;

    /* renamed from: c1 */
    public boolean f26168c1;

    /* renamed from: d */
    public C7694k f26169d;

    /* renamed from: d1 */
    public MediatorLiveData<int[]> f26170d1;

    /* renamed from: e */
    public ArrayList<ForwardPictureInfo> f26171e;

    /* renamed from: e1 */
    public MediatorLiveData<Boolean> f26172e1;

    /* renamed from: f */
    public ArrayList<Attachment> f26173f;

    /* renamed from: f1 */
    public MediatorLiveData<String> f26174f1;

    /* renamed from: g */
    public String f26175g;

    /* renamed from: g1 */
    public MediatorLiveData<String> f26176g1;

    /* renamed from: h */
    public String f26177h;

    /* renamed from: h1 */
    public MediatorLiveData<String> f26178h1;

    /* renamed from: i */
    public String f26179i;

    /* renamed from: i1 */
    public MediatorLiveData<String> f26180i1;

    /* renamed from: j */
    public String f26181j;

    /* renamed from: j1 */
    public MediatorLiveData<Boolean> f26182j1;

    /* renamed from: k */
    public String f26183k;

    /* renamed from: k1 */
    public final NetworkHelper.InterfaceC8035a f26184k1;

    /* renamed from: l */
    public int f26185l;

    /* renamed from: l1 */
    public InterfaceC33088a f26186l1;

    /* renamed from: m */
    public int f26187m;

    /* renamed from: m1 */
    public InterfaceC33091d f26188m1;

    /* renamed from: n */
    public String f26189n;

    /* renamed from: n1 */
    public int f26190n1;

    /* renamed from: o */
    public Long f26191o;

    /* renamed from: p */
    public int[] f26192p;

    /* renamed from: q */
    public Attachment f26193q;

    /* renamed from: r */
    public C8025w1 f26194r;

    /* renamed from: s */
    public SimpleDateFormat f26195s;

    /* renamed from: t */
    public int f26196t;

    /* renamed from: u */
    public boolean f26197u;

    /* renamed from: v */
    public String f26198v;

    /* renamed from: w */
    public int f26199w;

    /* renamed from: x */
    public String f26200x;

    /* renamed from: y */
    public boolean f26201y;

    /* renamed from: z */
    public boolean f26202z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$a */
    public class RunnableC8036a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ FragmentActivity val$activity;

        public RunnableC8036a(FragmentActivity fragmentActivity) {
            this.val$activity = fragmentActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel.this.m30727H(this.val$activity);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$a0 */
    public class RunnableC8037a0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8037a0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorViewModel.this;
            C8019u1 c8019u1 = newCommonHtmlEditorViewModel.f26162a1;
            if (c8019u1 != null) {
                c8019u1.m30434A1(newCommonHtmlEditorViewModel.f26136I);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$b */
    public class C8038b implements Observer<String> {

        /* renamed from: a */
        public final /* synthetic */ List f26203a;

        /* renamed from: b */
        public final /* synthetic */ String f26204b;

        /* renamed from: c */
        public final /* synthetic */ FragmentActivity f26205c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$b$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        public C8038b(List list, String str, FragmentActivity fragmentActivity) {
            this.f26203a = list;
            this.f26204b = str;
            this.f26205c = fragmentActivity;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String str) {
            int size;
            if (!C26117w.m106867s(str)) {
                ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str, new a().m2969g());
                if (arrayList == null) {
                    size = 0;
                } else {
                    size = arrayList.size();
                }
                if (this.f26203a.size() + size > NewCommonHtmlEditorViewModel.f26125q1) {
                    NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorViewModel.this;
                    MediatorLiveData<String> mediatorLiveData = newCommonHtmlEditorViewModel.f26174f1;
                    if (mediatorLiveData != null) {
                        mediatorLiveData.postValue(newCommonHtmlEditorViewModel.getApplication().getString(C7662R.string.choose_pic_max_count_tip));
                    }
                    int i11 = NewCommonHtmlEditorViewModel.f26125q1 - size;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i12 = 0; i12 < i11; i12++) {
                        arrayList2.add((AlbumItem) this.f26203a.get(i12));
                    }
                    if (!C26117w.m106867s(this.f26204b)) {
                        NewCommonHtmlEditorViewModel.this.m30747L(arrayList2, false, this.f26204b, this.f26205c);
                        return;
                    } else {
                        NewCommonHtmlEditorViewModel.this.m30742K(arrayList2, false, this.f26205c);
                        return;
                    }
                }
                if (!C26117w.m106867s(this.f26204b)) {
                    NewCommonHtmlEditorViewModel.this.m30747L(this.f26203a, false, this.f26204b, this.f26205c);
                } else {
                    NewCommonHtmlEditorViewModel.this.m30742K(this.f26203a, false, this.f26205c);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$b0 */
    public class RunnableC8039b0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8039b0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorViewModel.this;
            C8019u1 c8019u1 = newCommonHtmlEditorViewModel.f26162a1;
            if (c8019u1 != null) {
                c8019u1.m30438B1(newCommonHtmlEditorViewModel.f26153W0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$c */
    public class C8040c implements InterfaceC40499d<List<Parcelable>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f26208a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f26209b;

        /* renamed from: c */
        public final /* synthetic */ String f26210c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public a(UploadAttachment uploadAttachment) {
                this.val$uploadAttachment = uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C40307a.m163711e().mo63263l(this.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$c$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26117w.m106867s(C8040c.this.f26210c)) {
                    NewCommonHtmlEditorViewModel.this.f26162a1.m30449E0();
                    C8040c c8040c = C8040c.this;
                    NewCommonHtmlEditorViewModel.this.f26162a1.m30615t1(c8040c.f26210c);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$c$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NewCommonHtmlEditorViewModel.this.f26162a1.m30530Y();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8040c(boolean z11, FragmentActivity fragmentActivity, String str) {
            this.f26208a = z11;
            this.f26209b = fragmentActivity;
            this.f26210c = str;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Parcelable> list) {
            String string;
            if (list == null || list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (Parcelable parcelable : list) {
                if (parcelable instanceof NoteImage) {
                    NoteImage noteImage = (NoteImage) parcelable;
                    if (C26117w.m106867s(noteImage.getLocalPath())) {
                        string = noteImage.getImgUrl();
                    } else {
                        String localPath = noteImage.getLocalPath();
                        string = (new File(localPath).isFile() || C26117w.m106867s(noteImage.getImgUrl())) ? Uri.fromFile(new File(localPath)).toString() : noteImage.getImgUrl();
                    }
                    NewCommonHtmlEditorViewModel.this.f26162a1.m30619u1(string, noteImage.getCode(), noteImage.getWidth(), noteImage.getHeight(), NewCommonHtmlEditorViewModel.this.f26130C0, size, this.f26208a);
                    if (NewCommonHtmlEditorViewModel.this.f26130C0) {
                        if (C26117w.m106867s(noteImage.getImgUrl())) {
                            C40307a.m163719m().mo63322b(noteImage);
                        } else {
                            NewCommonHtmlEditorViewModel.this.f26162a1.m30472J3(noteImage.getImgUrl(), noteImage.getCode());
                        }
                    }
                } else if (parcelable instanceof UploadAttachment) {
                    UploadAttachment uploadAttachment = (UploadAttachment) parcelable;
                    NewCommonHtmlEditorViewModel.this.m30909y1(uploadAttachment.getAttachment(), this.f26209b);
                    Handler handler = NewCommonHtmlEditorViewModel.this.f26165b1;
                    if (handler != null) {
                        handler.postDelayed(new a(uploadAttachment), 500L);
                    }
                }
                SystemClock.sleep(50L);
            }
            Handler handler2 = NewCommonHtmlEditorViewModel.this.f26165b1;
            if (handler2 != null) {
                handler2.postDelayed(new b(), 100L);
                NewCommonHtmlEditorViewModel.this.f26165b1.postDelayed(new c(), 200L);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
            C6335d.m22917b().m22960c("addImageList" + th2.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$c0 */
    public class RunnableC8041c0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$insertMethod;

        public RunnableC8041c0(String str) {
            this.val$insertMethod = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1 c8019u1 = NewCommonHtmlEditorViewModel.this.f26162a1;
            if (c8019u1 != null) {
                c8019u1.m30638z0(this.val$insertMethod);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$d */
    public class C8042d implements InterfaceC40498c<List<Parcelable>> {

        /* renamed from: a */
        public final /* synthetic */ List f26212a;

        public C8042d(List list) {
            this.f26212a = list;
        }

        /* renamed from: a */
        public List<Parcelable> m30917a() {
            UploadAttachment uploadAttachmentM30694y2;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (AlbumItem albumItem : this.f26212a) {
                if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                    NoteImage noteImageM30692x2 = NewCommonHtmlEditorViewModel.this.m30692x2(albumItem);
                    if (noteImageM30692x2 != null) {
                        arrayList.add(noteImageM30692x2);
                    }
                } else if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal() && (uploadAttachmentM30694y2 = NewCommonHtmlEditorViewModel.this.m30694y2(albumItem)) != null) {
                    arrayList.add(uploadAttachmentM30694y2);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Parcelable> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Parcelable> listM30917a = m30917a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM30917a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$d0 */
    public class C8043d0 implements InterfaceC33088a {
        public C8043d0() {
        }

        @Override // fj.InterfaceC33088a
        /* renamed from: a */
        public void mo29675a(Attachment attachment, int i11, int i12) {
            ArrayList<Integer> times;
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorViewModel.this;
            C8019u1 c8019u1 = newCommonHtmlEditorViewModel.f26162a1;
            if (c8019u1 == null) {
                return;
            }
            if (i11 == i12) {
                c8019u1.m30604q2(attachment.getCid(), 0L, i12 / 1000);
            } else {
                int i13 = i11 / 1000;
                if (i13 != newCommonHtmlEditorViewModel.f26129C / 1000) {
                    NewCommonHtmlEditorViewModel.this.f26162a1.m30604q2(attachment.getCid(), i13, i12 / 1000);
                }
            }
            NewCommonHtmlEditorViewModel.this.f26129C = i11;
            List<PlayVoiceAttachment> listMo63177k = C40307a.m163728v().mo63177k();
            if (listMo63177k == null || listMo63177k.isEmpty()) {
                times = null;
            } else {
                for (PlayVoiceAttachment playVoiceAttachment : listMo63177k) {
                    if (C26117w.m106852d(playVoiceAttachment.getAttachment().getCid(), attachment.getCid())) {
                        times = playVoiceAttachment.getTimes();
                        break;
                    }
                }
                times = null;
            }
            if (times == null || times.isEmpty()) {
                return;
            }
            for (int i14 = 0; i14 < times.size(); i14++) {
                if (times.get(i14).intValue() == i11 / 1000) {
                    NewCommonHtmlEditorViewModel.this.f26162a1.m30528X1(attachment.getCid(), i14);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$e */
    public class C8044e implements Observer<C32518b<CreatePptActiveResponse>> {

        /* renamed from: a */
        public final /* synthetic */ List f26215a;

        /* renamed from: b */
        public final /* synthetic */ NewCommonHtmlEditorFragment.InterfaceC7839b1 f26216b;

        public C8044e(List list, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1) {
            this.f26215a = list;
            this.f26216b = interfaceC7839b1;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CreatePptActiveResponse> c32518b) {
            if (!c32518b.m132375f()) {
                if (c32518b.m132376g()) {
                    CreatePptActiveResponse createPptActiveResponse = c32518b.f125855c;
                    if (createPptActiveResponse != null) {
                        NewCommonHtmlEditorViewModel.this.m30889s1(createPptActiveResponse, this.f26215a, this.f26216b);
                        return;
                    }
                    return;
                }
                if (c32518b.m132373d()) {
                    NewCommonHtmlEditorViewModel.this.m30734I1(this.f26215a, this.f26216b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$e0 */
    public class C8045e0 implements InterfaceC33091d {
        public C8045e0() {
        }

        @Override // fj.InterfaceC33091d
        public void onChanged() {
            MediatorLiveData<String> mediatorLiveData = NewCommonHtmlEditorViewModel.this.f26180i1;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(UUID.randomUUID().toString());
            }
        }

        @Override // fj.InterfaceC33091d
        /* renamed from: a */
        public void mo29707a(int i11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$f */
    public class C8046f extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f26219b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ StringBuilder val$aids;

            public a(StringBuilder sb2) {
                this.val$aids = sb2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NewCommonHtmlEditorViewModel.this.m30799W0(this.val$aids.toString(), C8046f.this.f26219b);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8046f(FragmentActivity fragmentActivity) {
            this.f26219b = fragmentActivity;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            AttChatCourse att_chat_course;
            if (!C26117w.m106867s(str)) {
                try {
                    ArrayList<Attachment> arrayListM156011c = C37914j.m156011c(str);
                    if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder();
                        for (Attachment attachment : arrayListM156011c) {
                            if (attachment != null && attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getAtype() == 41) {
                                sb2.append(att_chat_course.getAid() + "");
                                sb2.append(",");
                            }
                        }
                        Handler handler = NewCommonHtmlEditorViewModel.this.f26165b1;
                        if (handler != null) {
                            handler.post(new a(sb2));
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$f0 */
    public class RunnableC8047f0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8047f0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MediatorLiveData<String> mediatorLiveData = NewCommonHtmlEditorViewModel.this.f26178h1;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(UUID.randomUUID().toString());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$g */
    public class C8048g implements Observer<C32518b<TData<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONArray val$pptActiveData;

            public a(JSONArray jSONArray) {
                this.val$pptActiveData = jSONArray;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8019u1 c8019u1 = NewCommonHtmlEditorViewModel.this.f26162a1;
                if (c8019u1 != null) {
                    c8019u1.m30546c0(this.val$pptActiveData.toString());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8048g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) {
            TData<String> tData;
            Handler handler;
            if (c32518b.m132376g() && (tData = c32518b.f125855c) != null && tData.getResult() == 1) {
                String data = tData.getData();
                if (!C26117w.m106867s(data)) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(data).optJSONArray("pptActiveData");
                        if (jSONArrayOptJSONArray != null && (handler = NewCommonHtmlEditorViewModel.this.f26165b1) != null) {
                            handler.postDelayed(new a(jSONArrayOptJSONArray), 500L);
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$g0 */
    public class C8049g0 implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f26222a;

        /* renamed from: b */
        public final /* synthetic */ LifecycleOwner f26223b;

        public C8049g0(String str, LifecycleOwner lifecycleOwner) {
            this.f26222a = str;
            this.f26223b = lifecycleOwner;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<String> c32518b) {
            if (!c32518b.m132375f()) {
                String str = c32518b.f125855c;
                if (C26117w.m106867s(str)) {
                    str = "{}";
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("cid", this.f26222a);
                    jSONObject.put(C14138b0.f48542x, true);
                    jSONObject.put("isCreator", C26117w.m106852d(NewCommonHtmlEditorViewModel.this.f26144P0, AccountManager.m97946E().m97969F().getPuid()));
                    jSONObject.put("createrPuid", NewCommonHtmlEditorViewModel.this.f26144P0);
                    NewCommonHtmlEditorViewModel.this.f26162a1.m30602q0(str, jSONObject.toString());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                NewCommonHtmlEditorViewModel.this.m30719F(this.f26222a, this.f26223b);
                if (NewCommonHtmlEditorViewModel.this.f26163b != null) {
                    NewCommonHtmlEditorViewModel.this.f26163b.mo30041e0();
                }
                if (NewCommonHtmlEditorViewModel.this.f26160a != null) {
                    NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorViewModel.this;
                    newCommonHtmlEditorViewModel.m30846g3(newCommonHtmlEditorViewModel.f26160a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$h */
    public class RunnableC8050h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8050h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel.this.m30899v2();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$h0 */
    public class C8051h0 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$h0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26117w.m106867s(NewCommonHtmlEditorViewModel.this.f26148T)) {
                    NewCommonHtmlEditorViewModel.this.f26148T = "classBefore";
                }
                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorViewModel.this;
                newCommonHtmlEditorViewModel.m30784T(newCommonHtmlEditorViewModel.f26148T);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8051h0() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            C6335d.m22919d().mo22935D("------sendPanelStatus-------onGetJsResult===" + str);
            if (!C26117w.m106867s(str)) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    if (jSONArray.length() > 0) {
                        NewCommonHtmlEditorViewModel.this.f26147S = new int[jSONArray.length()][];
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            JSONArray jSONArray2 = jSONArray.getJSONArray(i11);
                            if (jSONArray2 != null && jSONArray2.length() > 0) {
                                NewCommonHtmlEditorViewModel.this.f26147S[i11] = new int[jSONArray2.length()];
                                for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                                    NewCommonHtmlEditorViewModel.this.f26147S[i11][i12] = jSONArray2.optInt(i12);
                                }
                            }
                        }
                        Handler handler = NewCommonHtmlEditorViewModel.this.f26165b1;
                        if (handler != null) {
                            handler.post(new a());
                        }
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$i */
    public class RunnableC8052i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8052i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel.this.m30730H2();
            NewCommonHtmlEditorViewModel.this.m30899v2();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$i0 */
    public class DialogInterfaceOnClickListenerC8053i0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8053i0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$j */
    public class C8054j extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f26227b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$j$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment2;

            public a(Attachment attachment) {
                this.val$attachment2 = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8054j c8054j = C8054j.this;
                NewCommonHtmlEditorViewModel.this.m30709D(this.val$attachment2, c8054j.f26227b);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$j$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public b(UploadAttachment uploadAttachment) {
                this.val$uploadAttachment = uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8054j c8054j = C8054j.this;
                NewCommonHtmlEditorViewModel.this.m30714E(this.val$uploadAttachment, c8054j.f26227b);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8054j(FragmentActivity fragmentActivity) {
            this.f26227b = fragmentActivity;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            try {
                ArrayList<Attachment> arrayListM156011c = C37914j.m156011c(str);
                if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                    for (int size = NewCommonHtmlEditorViewModel.this.f26173f.size(); size > 0; size--) {
                        Attachment attachment = (Attachment) NewCommonHtmlEditorViewModel.this.f26173f.get(size - 1);
                        Iterator<Attachment> it = arrayListM156011c.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Attachment next = it.next();
                            if (next != null && attachment.compareTo(next)) {
                                NewCommonHtmlEditorViewModel.this.f26173f.remove(attachment);
                                break;
                            }
                        }
                    }
                    for (Attachment attachment2 : arrayListM156011c) {
                        if (attachment2 != null) {
                            if (attachment2.getAttachmentType() == 29 && attachment2.getAtt_video() != null && C26117w.m106867s(attachment2.getAtt_video().getObjectId2()) && C26117w.m106867s(attachment2.getAtt_video().getObjectId2())) {
                                Handler handler = NewCommonHtmlEditorViewModel.this.f26165b1;
                                if (handler != null) {
                                    handler.post(new a(attachment2));
                                }
                            } else if (attachment2.getAttachmentType() == 26 && attachment2.getAtt_voice() != null && C26117w.m106867s(attachment2.getAtt_voice().getObjectId2()) && C26117w.m106867s(attachment2.getAtt_voice().getObjectId2())) {
                                UploadAttachment uploadAttachmentM30793V = NewCommonHtmlEditorViewModel.this.m30793V(attachment2);
                                Handler handler2 = NewCommonHtmlEditorViewModel.this.f26165b1;
                                if (handler2 != null) {
                                    handler2.post(new b(uploadAttachmentM30793V));
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            if (NewCommonHtmlEditorViewModel.this.f26173f == null || NewCommonHtmlEditorViewModel.this.f26173f.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = NewCommonHtmlEditorViewModel.this.f26173f.iterator();
            while (it2.hasNext()) {
                Attachment attachment3 = (Attachment) it2.next();
                attachment3.getCid();
                arrayList.add(attachment3.getCid());
                if (attachment3.getAttachmentType() == 29 && attachment3.getAtt_video() != null && C26117w.m106867s(attachment3.getAtt_video().getObjectId()) && C26117w.m106867s(attachment3.getAtt_video().getObjectId2())) {
                    NewCommonHtmlEditorViewModel.this.m30709D(attachment3, this.f26227b);
                }
            }
            String strM107913D = new C26861d().m107980f().m107979e().m107913D(NewCommonHtmlEditorViewModel.this.f26173f);
            String strM107913D2 = new C26861d().m107980f().m107979e().m107913D(arrayList);
            C8019u1 c8019u1 = NewCommonHtmlEditorViewModel.this.f26162a1;
            if (c8019u1 != null) {
                c8019u1.m30595o1(strM107913D2, strM107913D);
            }
            NewCommonHtmlEditorViewModel.this.f26169d.m29275j(NewCommonHtmlEditorViewModel.this.f26173f);
            NewCommonHtmlEditorViewModel.this.f26173f.clear();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$j0 */
    public class DialogInterfaceOnClickListenerC8055j0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f26229a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f26230b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$j0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C40307a.m163711e().mo63263l(DialogInterfaceOnClickListenerC8055j0.this.f26229a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public DialogInterfaceOnClickListenerC8055j0(UploadAttachment uploadAttachment, FragmentActivity fragmentActivity) {
            this.f26229a = uploadAttachment;
            this.f26230b = fragmentActivity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            NewCommonHtmlEditorViewModel.this.m30909y1(this.f26229a.getAttachment(), this.f26230b);
            Handler handler = NewCommonHtmlEditorViewModel.this.f26165b1;
            if (handler != null) {
                handler.postDelayed(new a(), 500L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$k */
    public class C8056k implements InterfaceC40499d<NoteImage> {

        /* renamed from: a */
        public final /* synthetic */ String f26232a;

        public C8056k(String str) {
            this.f26232a = str;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteImage noteImage) {
            C8019u1 c8019u1 = NewCommonHtmlEditorViewModel.this.f26162a1;
            if (c8019u1 == null || noteImage == null) {
                return;
            }
            c8019u1.m30472J3(this.f26232a, noteImage.getCode());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$k0 */
    public class RunnableC8057k0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public RunnableC8057k0(UploadAttachment uploadAttachment) {
            this.val$uploadAttachment = uploadAttachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40307a.m163711e().mo63263l(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$l */
    public class C8058l extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f26234b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment2;

            public a(Attachment attachment) {
                this.val$attachment2 = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8058l c8058l = C8058l.this;
                NewCommonHtmlEditorViewModel.this.m30709D(this.val$attachment2, c8058l.f26234b);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$l$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public b(UploadAttachment uploadAttachment) {
                this.val$uploadAttachment = uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8058l c8058l = C8058l.this;
                NewCommonHtmlEditorViewModel.this.m30714E(this.val$uploadAttachment, c8058l.f26234b);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8058l(FragmentActivity fragmentActivity) {
            this.f26234b = fragmentActivity;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            try {
                ArrayList<Attachment> arrayListM156011c = C37914j.m156011c(str);
                if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                    for (Attachment attachment : arrayListM156011c) {
                        if (attachment != null) {
                            if (attachment.getAttachmentType() == 29 && attachment.getAtt_video() != null && C26117w.m106867s(attachment.getAtt_video().getObjectId2()) && C26117w.m106867s(attachment.getAtt_video().getObjectId2()) && !C26117w.m106867s(attachment.getAtt_video().getFile_path())) {
                                Handler handler = NewCommonHtmlEditorViewModel.this.f26165b1;
                                if (handler != null) {
                                    handler.post(new a(attachment));
                                }
                            } else if (attachment.getAttachmentType() == 26 && attachment.getAtt_voice() != null && C26117w.m106867s(attachment.getAtt_voice().getObjectId2()) && C26117w.m106867s(attachment.getAtt_voice().getObjectId2())) {
                                UploadAttachment uploadAttachmentM30793V = NewCommonHtmlEditorViewModel.this.m30793V(attachment);
                                Handler handler2 = NewCommonHtmlEditorViewModel.this.f26165b1;
                                if (handler2 != null) {
                                    handler2.post(new b(uploadAttachmentM30793V));
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$l0 */
    public class RunnableC8059l0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public RunnableC8059l0(UploadAttachment uploadAttachment) {
            this.val$uploadAttachment = uploadAttachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40307a.m163711e().mo63263l(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$m */
    public class C8060m implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ Attachment f26236a;

        public C8060m(Attachment attachment) {
            this.f26236a = attachment;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(UriFile uriFile) {
            if (uriFile == null || !uriFile.isFile()) {
                return;
            }
            UploadAttachment uploadAttachment = new UploadAttachment();
            uploadAttachment.setAttachment(this.f26236a);
            uploadAttachment.setAttachmentType(this.f26236a.getAttachmentType());
            uploadAttachment.setId(NewCommonHtmlEditorViewModel.this.f26160a.getId());
            uploadAttachment.setFrom(C10883e.f36841Y);
            C40307a.m163711e().mo63263l(uploadAttachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$m0 */
    public class C8061m0 implements Observer<String> {

        /* renamed from: a */
        public final /* synthetic */ String f26238a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f26239b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$m0$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        public C8061m0(String str, FragmentActivity fragmentActivity) {
            this.f26238a = str;
            this.f26239b = fragmentActivity;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String str) {
            int size;
            if (!C26117w.m106867s(str)) {
                ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str, new a().m2969g());
                if (arrayList == null) {
                    size = 0;
                } else {
                    size = arrayList.size();
                }
                if (size < NewCommonHtmlEditorViewModel.f26125q1) {
                    NewCommonHtmlEditorViewModel.this.m30763O2(this.f26238a, this.f26239b);
                    return;
                }
                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorViewModel.this;
                MediatorLiveData<String> mediatorLiveData = newCommonHtmlEditorViewModel.f26174f1;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(newCommonHtmlEditorViewModel.getApplication().getString(C7662R.string.choose_pic_max_count_tip));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$n */
    public class C8062n implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f26242a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$n$a */
        public class a implements InterfaceC40499d<UploadAttachment> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(UploadAttachment uploadAttachment) {
                C8062n c8062n = C8062n.this;
                NewCommonHtmlEditorViewModel.this.m30895u1(uploadAttachment, c8062n.f26242a);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable th2) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$n$b */
        public class b implements InterfaceC40498c<UploadAttachment> {

            /* renamed from: a */
            public final /* synthetic */ UriFile f26245a;

            public b(UriFile uriFile) {
                this.f26245a = uriFile;
            }

            /* renamed from: a */
            public UploadAttachment m30926a() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachmentM159848c = C39277c.m159848c(NewCommonHtmlEditorViewModel.this.getApplication(), this.f26245a, NewCommonHtmlEditorViewModel.this.f26160a.getId(), C10883e.f36841Y);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uploadAttachmentM159848c;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ UploadAttachment doInBackground() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachmentM30926a = m30926a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uploadAttachmentM30926a;
            }
        }

        public C8062n(FragmentActivity fragmentActivity) {
            this.f26242a = fragmentActivity;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            C40496a.m164886b().mo31222a(new b(uriFile)).mo31204a(this.f26242a, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$n0 */
    public class C8063n0 extends C2815a<ArrayList<String>> {
        public C8063n0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$o */
    public class C8064o implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f26248a;

        public C8064o(MutableLiveData mutableLiveData) {
            this.f26248a = mutableLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            this.f26248a.postValue(uriFile);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$o0 */
    public class C8065o0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f26250a;

        public C8065o0(NoteImage noteImage) {
            this.f26250a = noteImage;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40302u.m163653k(NewCommonHtmlEditorViewModel.this.getApplication()).m163676y(this.f26250a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p */
    public class C8066p implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f26252a;

        public C8066p(UploadAttachment uploadAttachment) {
            this.f26252a = uploadAttachment;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(UriFile uriFile) {
            if (uriFile == null || !uriFile.isFile()) {
                return;
            }
            C40307a.m163711e().mo63271t(this.f26252a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p0 */
    public class C8067p0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f26254a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f26255b;

        /* renamed from: c */
        public final /* synthetic */ NewCommonHtmlEditorFragment.InterfaceC7839b1 f26256c;

        /* renamed from: d */
        public final /* synthetic */ String f26257d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public a(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8067p0 c8067p0 = C8067p0.this;
                NewCommonHtmlEditorViewModel.this.m30909y1(this.val$attachment, c8067p0.f26255b);
                NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1 = C8067p0.this.f26256c;
                if (interfaceC7839b1 != null) {
                    interfaceC7839b1.mo30047a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public b(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8067p0 c8067p0 = C8067p0.this;
                NewCommonHtmlEditorViewModel.this.m30909y1(this.val$attachment, c8067p0.f26255b);
                NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1 = C8067p0.this.f26256c;
                if (interfaceC7839b1 != null) {
                    interfaceC7839b1.mo30047a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p0$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public c(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8067p0 c8067p0 = C8067p0.this;
                NewCommonHtmlEditorViewModel.this.m30909y1(this.val$attachment, c8067p0.f26255b);
                NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1 = C8067p0.this.f26256c;
                if (interfaceC7839b1 != null) {
                    interfaceC7839b1.mo30047a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p0$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;
            final /* synthetic */ String val$cover;
            final /* synthetic */ long val$finalDuration;
            final /* synthetic */ int val$heigth;
            final /* synthetic */ int val$width;

            public d(Attachment attachment, long j11, String str, int i11, int i12) {
                this.val$attachment = attachment;
                this.val$finalDuration = j11;
                this.val$cover = str;
                this.val$width = i11;
                this.val$heigth = i12;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8067p0 c8067p0 = C8067p0.this;
                NewCommonHtmlEditorViewModel.this.m30806Y(this.val$attachment, this.val$finalDuration, this.val$cover, this.val$width, this.val$heigth, c8067p0.f26255b);
                NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1 = C8067p0.this.f26256c;
                if (interfaceC7839b1 != null) {
                    interfaceC7839b1.mo30047a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p0$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ NoteImage val$finalNoteImage;

            public e(NoteImage noteImage) {
                this.val$finalNoteImage = noteImage;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NewCommonHtmlEditorViewModel.this.f26162a1.m30619u1(this.val$finalNoteImage.getImgUrl(), this.val$finalNoteImage.getCode(), this.val$finalNoteImage.getWidth(), this.val$finalNoteImage.getHeight(), NewCommonHtmlEditorViewModel.this.f26130C0, 1, false);
                NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1 = C8067p0.this.f26256c;
                if (interfaceC7839b1 != null) {
                    interfaceC7839b1.mo30047a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p0$f */
        public class f implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public f(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8067p0 c8067p0 = C8067p0.this;
                NewCommonHtmlEditorViewModel.this.m30909y1(this.val$attachment, c8067p0.f26255b);
                NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1 = C8067p0.this.f26256c;
                if (interfaceC7839b1 != null) {
                    interfaceC7839b1.mo30047a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p0$g */
        public class g implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public g(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8067p0 c8067p0 = C8067p0.this;
                NewCommonHtmlEditorViewModel.this.m30909y1(this.val$attachment, c8067p0.f26255b);
                NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1 = C8067p0.this.f26256c;
                if (interfaceC7839b1 != null) {
                    interfaceC7839b1.mo30047a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$p0$h */
        public class h implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public h(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8067p0 c8067p0 = C8067p0.this;
                NewCommonHtmlEditorViewModel.this.m30909y1(this.val$attachment, c8067p0.f26255b);
                NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1 = C8067p0.this.f26256c;
                if (interfaceC7839b1 != null) {
                    interfaceC7839b1.mo30047a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8067p0(ArrayList arrayList, FragmentActivity fragmentActivity, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, String str) {
            this.f26254a = arrayList;
            this.f26255b = fragmentActivity;
            this.f26256c = interfaceC7839b1;
            this.f26257d = str;
        }

        /* renamed from: a */
        public Void m30929a() throws NumberFormatException {
            JSONObject jSONObject;
            int i11;
            int i12;
            NBSRunnableInstrumentation.preRunMethod(this);
            int i13 = 0;
            while (true) {
                String strM135959g = null;
                if (i13 >= this.f26254a.size()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                Attachment attachment = (Attachment) this.f26254a.get(i13);
                if (attachment.getAttachmentType() != 18) {
                    Handler handler = NewCommonHtmlEditorViewModel.this.f26165b1;
                    if (handler != null) {
                        handler.post(new a(attachment));
                    }
                } else if (C40307a.m163711e().mo63259h(attachment.getAtt_clouddisk()) || C40307a.m163711e().mo63267p(attachment.getAtt_clouddisk())) {
                    try {
                        strM135959g = C33627c.m135959g(C21883s.m86917W2(attachment.getAtt_clouddisk().getResid(), this.f26257d));
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (C26117w.m106867s(strM135959g)) {
                        Handler handler2 = NewCommonHtmlEditorViewModel.this.f26165b1;
                        if (handler2 != null) {
                            handler2.post(new b(attachment));
                        }
                    } else {
                        try {
                            jSONObject = new JSONObject(strM135959g);
                        } catch (JSONException e12) {
                            e = e12;
                        }
                        if (jSONObject.optBoolean("result")) {
                            String strOptString = jSONObject.optString("data");
                            if (!C26117w.m106867s(strOptString)) {
                                JSONArray jSONArray = new JSONArray(strOptString);
                                if (jSONArray.length() <= 0) {
                                    Handler handler3 = NewCommonHtmlEditorViewModel.this.f26165b1;
                                    if (handler3 != null) {
                                        handler3.post(new c(attachment));
                                    }
                                } else {
                                    for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                                        JSONObject jSONObject2 = new JSONObject(jSONArray.getString(i14));
                                        if (C40307a.m163711e().mo63267p(attachment.getAtt_clouddisk())) {
                                            long jOptLong = jSONObject2.optLong("duration");
                                            if (jOptLong == 0 && attachment.getAtt_clouddisk().getDuration() > 0) {
                                                jOptLong = attachment.getAtt_clouddisk().getDuration();
                                            }
                                            String strOptString2 = jSONObject2.optString("screenshot");
                                            int iOptInt = jSONObject2.optInt("sd_width");
                                            int iOptInt2 = jSONObject2.optInt("sd_height");
                                            Handler handler4 = NewCommonHtmlEditorViewModel.this.f26165b1;
                                            if (handler4 != null) {
                                                try {
                                                    try {
                                                        handler4.post(new d(attachment, jOptLong, strOptString2, iOptInt, iOptInt2));
                                                    } catch (JSONException e13) {
                                                        e = e13;
                                                        e.printStackTrace();
                                                        i13++;
                                                    }
                                                } catch (JSONException e14) {
                                                    e = e14;
                                                    e.printStackTrace();
                                                    i13++;
                                                }
                                            }
                                        } else if (C40307a.m163711e().mo63259h(attachment.getAtt_clouddisk())) {
                                            String strOptString3 = jSONObject2.optString("http");
                                            String strOptString4 = jSONObject2.optString("size");
                                            if (C26117w.m106867s(strOptString4) || !strOptString4.contains("x")) {
                                                i11 = 0;
                                                i12 = 0;
                                            } else {
                                                String[] strArrSplit = strOptString4.split("x");
                                                i12 = Integer.parseInt(strArrSplit[0]);
                                                i11 = Integer.parseInt(strArrSplit[1]);
                                            }
                                            NoteImage noteImageM163671r = C40302u.m163653k(NewCommonHtmlEditorViewModel.this.getApplication()).m163671r(strOptString3);
                                            if (noteImageM163671r == null) {
                                                noteImageM163671r = new NoteImage();
                                                noteImageM163671r.setImgUrl(strOptString3);
                                                noteImageM163671r.setWidth(i12);
                                                noteImageM163671r.setCode(UUID.randomUUID().toString());
                                                noteImageM163671r.setHeight(i11);
                                                C40302u.m163653k(NewCommonHtmlEditorViewModel.this.getApplication()).m163676y(noteImageM163671r);
                                            }
                                            Handler handler5 = NewCommonHtmlEditorViewModel.this.f26165b1;
                                            if (handler5 != null) {
                                                handler5.post(new e(noteImageM163671r));
                                            }
                                        } else {
                                            Handler handler6 = NewCommonHtmlEditorViewModel.this.f26165b1;
                                            if (handler6 != null) {
                                                handler6.post(new f(attachment));
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            Handler handler7 = NewCommonHtmlEditorViewModel.this.f26165b1;
                            if (handler7 != null) {
                                handler7.post(new g(attachment));
                            }
                            i13++;
                        }
                    }
                } else {
                    Handler handler8 = NewCommonHtmlEditorViewModel.this.f26165b1;
                    if (handler8 != null) {
                        handler8.post(new h(attachment));
                    }
                }
                i13++;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws NumberFormatException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM30929a = m30929a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM30929a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$q */
    public class C8068q extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ boolean f26259b;

        /* renamed from: c */
        public final /* synthetic */ int f26260c;

        /* renamed from: d */
        public final /* synthetic */ FragmentActivity f26261d;

        public C8068q(boolean z11, int i11, FragmentActivity fragmentActivity) {
            this.f26259b = z11;
            this.f26260c = i11;
            this.f26261d = fragmentActivity;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            boolean z11;
            C6335d.m22919d().mo22909i("CommonHtmlEditor", "------isContentChange--------result===" + str);
            if (C26117w.m106852d(str, "false") && !(z11 = this.f26259b)) {
                int i11 = this.f26260c;
                if (i11 != 1 && i11 != 4) {
                    if (i11 != 2 && NewCommonHtmlEditorViewModel.this.f26163b != null) {
                        NewCommonHtmlEditorViewModel.this.f26163b.mo30036a0(true, this.f26260c);
                        return;
                    }
                    return;
                }
                NewCommonHtmlEditorViewModel.this.m30880q0(i11, z11, this.f26261d);
                return;
            }
            NewCommonHtmlEditorViewModel.this.m30880q0(this.f26260c, this.f26259b, this.f26261d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$q0 */
    public class C8069q0 implements Observer<C32518b<UserToken>> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f26263a;

        /* renamed from: b */
        public final /* synthetic */ NewCommonHtmlEditorFragment.InterfaceC7839b1 f26264b;

        /* renamed from: c */
        public final /* synthetic */ FragmentActivity f26265c;

        public C8069q0(ArrayList arrayList, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, FragmentActivity fragmentActivity) {
            this.f26263a = arrayList;
            this.f26264b = interfaceC7839b1;
            this.f26265c = fragmentActivity;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<UserToken> c32518b) {
            if (!c32518b.m132375f()) {
                if (c32518b.m132376g()) {
                    UserToken userToken = c32518b.f125855c;
                    if (userToken != null) {
                        NewCommonHtmlEditorViewModel.this.m30798W(this.f26263a, userToken.get_token(), this.f26264b, this.f26265c);
                        return;
                    } else {
                        NewCommonHtmlEditorViewModel.this.m30798W(this.f26263a, null, this.f26264b, this.f26265c);
                        return;
                    }
                }
                if (c32518b.m132373d()) {
                    NewCommonHtmlEditorViewModel.this.m30798W(this.f26263a, null, this.f26264b, this.f26265c);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$r */
    public class C8070r implements Observer<List<Attachment>> {

        /* renamed from: a */
        public final /* synthetic */ int f26267a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f26268b;

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<Attachment> list) {
            if (list != null && !list.isEmpty()) {
                for (Attachment attachment : list) {
                    if ((attachment.getAtt_voice() != null && C26117w.m106867s(attachment.getAtt_voice().getObjectId()) && C26117w.m106867s(attachment.getAtt_voice().getObjectId2()) && NewCommonHtmlEditorViewModel.this.m30817a2(attachment)) || (attachment.getAtt_video() != null && C26117w.m106867s(attachment.getAtt_video().getObjectId()) && C26117w.m106867s(attachment.getAtt_video().getObjectId2()) && NewCommonHtmlEditorViewModel.this.m30808Y1(attachment))) {
                        MediatorLiveData<String> mediatorLiveData = NewCommonHtmlEditorViewModel.this.f26174f1;
                        if (mediatorLiveData != null) {
                            mediatorLiveData.postValue("有附件未完成上传");
                        }
                        if (NewCommonHtmlEditorViewModel.this.f26163b != null) {
                            NewCommonHtmlEditorViewModel.this.f26163b.mo30042f0(true);
                            return;
                        }
                        return;
                    }
                }
            }
            if (!C40307a.m163719m().mo63323c()) {
                NewCommonHtmlEditorViewModel.this.m30754M2(this.f26267a, this.f26268b);
                return;
            }
            MediatorLiveData<String> mediatorLiveData2 = NewCommonHtmlEditorViewModel.this.f26174f1;
            if (mediatorLiveData2 != null) {
                mediatorLiveData2.postValue("有图片未完成上传");
            }
            if (NewCommonHtmlEditorViewModel.this.f26163b != null) {
                NewCommonHtmlEditorViewModel.this.f26163b.mo30042f0(true);
            }
        }

        public C8070r(int i11, FragmentActivity fragmentActivity) {
            this.f26267a = i11;
            this.f26268b = fragmentActivity;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$r0 */
    public class C8071r0 implements Observer<String> {
        public C8071r0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (!C26117w.m106867s(str)) {
                NewCommonHtmlEditorViewModel.this.f26163b.mo30042f0(true);
            } else {
                NewCommonHtmlEditorViewModel.this.f26163b.mo30042f0(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$s */
    public class C8072s implements Observer<String> {

        /* renamed from: a */
        public final /* synthetic */ int f26271a;

        /* renamed from: b */
        public final /* synthetic */ boolean f26272b;

        public C8072s(int i11, boolean z11) {
            this.f26271a = i11;
            this.f26272b = z11;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (!C26117w.m106867s(str)) {
                C6335d.m22919d().mo22905d("CommonHtmlEditor", "getAllData---result===" + str);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("draftCid");
                    jSONObject.optString("noteCid");
                    String strOptString2 = jSONObject.optString("title");
                    String strOptString3 = jSONObject.optString("content");
                    jSONObject.optString("files_url");
                    String strOptString4 = jSONObject.optString("attachment");
                    String strOptString5 = jSONObject.optString("rtf_content");
                    jSONObject.optInt("isRichText");
                    jSONObject.optInt("isCooperate");
                    jSONObject.optInt("notebookType");
                    jSONObject.optString("notebookCid");
                    String strOptString6 = jSONObject.optString("extension");
                    int iOptInt = jSONObject.optInt(C17346r.f61989K);
                    String strOptString7 = jSONObject.optString(C17346r.f61987I);
                    String strOptString8 = jSONObject.optString("additionCoopResource");
                    int iOptInt2 = jSONObject.optInt(C17346r.f61990L);
                    NewCommonHtmlEditorViewModel.this.f26160a.setTitle(strOptString2);
                    NewCommonHtmlEditorViewModel.this.f26160a.setContent(strOptString5);
                    NewCommonHtmlEditorViewModel.this.f26160a.setNoteContent(strOptString3);
                    if (!C26117w.m106867s(strOptString4)) {
                        NewCommonHtmlEditorViewModel.this.f26160a.setAttachmentListStr(strOptString4);
                        ArrayList<Attachment> attachmentList = NewCommonHtmlEditorViewModel.this.f26160a.getAttachmentList();
                        if (attachmentList != null && !attachmentList.isEmpty()) {
                            JSONArray jSONArray = new JSONArray();
                            Iterator<Attachment> it = attachmentList.iterator();
                            while (it.hasNext()) {
                                Attachment next = it.next();
                                String strMo63295g = C40307a.m163716j().mo63295g(next);
                                if (!C26117w.m106867s(strMo63295g)) {
                                    jSONArray.put(strMo63295g);
                                }
                                if (next.getAtt_voice() != null && (!C26117w.m106867s(next.getAtt_voice().getObjectId2()) || !C26117w.m106867s(next.getAtt_voice().getObjectId()))) {
                                    next.setName("");
                                } else if (next.getAtt_video() != null && !C26117w.m106867s(next.getAtt_video().getObjectId2())) {
                                    next.setName("");
                                }
                            }
                            NewCommonHtmlEditorViewModel.this.f26160a.setAttachmentList(attachmentList);
                            NewCommonHtmlEditorViewModel.this.f26160a.setAttachmentListStr(C41243d.m166798a().m107913D(attachmentList));
                            if (jSONArray.length() > 0) {
                                NewCommonHtmlEditorViewModel.this.f26160a.setAttachTitles(jSONArray.toString());
                            }
                        }
                    } else {
                        NewCommonHtmlEditorViewModel.this.f26160a.setAttachmentListStr(null);
                        NewCommonHtmlEditorViewModel.this.f26160a.setAttachTitles("");
                    }
                    if (this.f26271a == 1 && NewCommonHtmlEditorViewModel.this.f26130C0) {
                        NewCommonHtmlEditorViewModel.this.f26162a1.m30487N2(null);
                    }
                    if (NewCommonHtmlEditorViewModel.this.f26163b != null) {
                        NewCommonHtmlEditorViewModel.this.f26163b.mo30037b(NewCommonHtmlEditorViewModel.this.f26160a, this.f26272b, this.f26271a, strOptString7, strOptString8, iOptInt, iOptInt2, strOptString6, strOptString);
                        return;
                    }
                    return;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (NewCommonHtmlEditorViewModel.this.f26163b != null) {
                NewCommonHtmlEditorViewModel.this.f26163b.mo30036a0(true, this.f26271a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$s0 */
    public class RunnableC8073s0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;

        public RunnableC8073s0(Attachment attachment) {
            this.val$attachment = attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$attachment.getAttachmentType() == 29) {
                C40307a.m163711e().mo63269r(this.val$attachment, NewCommonHtmlEditorViewModel.this.f26160a.getId(), C10883e.f36841Y);
            } else if (this.val$attachment.getAttachmentType() == 26) {
                C40307a.m163711e().mo63270s(this.val$attachment, NewCommonHtmlEditorViewModel.this.f26160a.getId(), C10883e.f36841Y);
            }
            NewCommonHtmlEditorViewModel.this.m30717E2();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$t */
    public class C8074t extends AbstractC37734d {
        public C8074t() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$t0 */
    public class RunnableC8075t0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8075t0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106867s(NewCommonHtmlEditorViewModel.this.f26198v)) {
                NewCommonHtmlEditorViewModel.this.f26162a1.m30461H0("");
            } else {
                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorViewModel.this;
                newCommonHtmlEditorViewModel.f26162a1.m30461H0(newCommonHtmlEditorViewModel.f26198v);
            }
            MediatorLiveData<Boolean> mediatorLiveData = NewCommonHtmlEditorViewModel.this.f26172e1;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(Boolean.TRUE);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$u */
    public class RunnableC8076u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$action;
        final /* synthetic */ FragmentActivity val$mActivity;

        public RunnableC8076u(int i11, FragmentActivity fragmentActivity) {
            this.val$action = i11;
            this.val$mActivity = fragmentActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$action == 1) {
                Intent intent = new Intent();
                if (NewCommonHtmlEditorViewModel.this.f26160a != null) {
                    intent.putExtra("noteCid", NewCommonHtmlEditorViewModel.this.f26160a.getId());
                }
                FragmentActivity fragmentActivity = this.val$mActivity;
                if (fragmentActivity != null) {
                    fragmentActivity.setResult(-1, intent);
                }
            }
            if (NewCommonHtmlEditorViewModel.this.f26163b != null) {
                NewCommonHtmlEditorViewModel.this.f26163b.mo30036a0(true, this.val$action);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$u0 */
    public class RunnableC8077u0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8077u0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel.this.f26162a1.m30530Y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$v */
    public class C8078v implements InterfaceC40498c<NoteImage> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f26275a;

        /* renamed from: b */
        public final /* synthetic */ String f26276b;

        public C8078v(NoteImage noteImage, String str) {
            this.f26275a = noteImage;
            this.f26276b = str;
        }

        /* renamed from: a */
        public NoteImage m30934a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage noteImageM163666m = C40302u.m163653k(NewCommonHtmlEditorViewModel.this.getApplication()).m163666m(this.f26275a.getCode());
            if (noteImageM163666m == null) {
                noteImageM163666m = this.f26275a;
            }
            noteImageM163666m.setImgUrl(this.f26276b);
            C40302u.m163653k(NewCommonHtmlEditorViewModel.this.getApplication()).m163676y(noteImageM163666m);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteImageM163666m;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteImage doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage noteImageM30934a = m30934a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteImageM30934a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$v0 */
    public class C8079v0 implements Observer<C32518b<TData<NoteInfo>>> {
        public C8079v0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteInfo>> c32518b) {
            TData<NoteInfo> tData;
            EditorData editorData;
            if (c32518b.m132376g() && (tData = c32518b.f125855c) != null && tData.getResult() == 1 && tData.getData() != null && (editorData = tData.getData().getEditorData()) != null) {
                NewCommonHtmlEditorViewModel.this.m30662N3(editorData);
                NewCommonHtmlEditorViewModel.this.m30665X2(editorData, null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$w */
    public class C8080w extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f26279b;

        public C8080w(MediatorLiveData mediatorLiveData) {
            this.f26279b = mediatorLiveData;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            if (!C26117w.m106867s(str)) {
                try {
                    this.f26279b.postValue(C37914j.m156011c(str));
                    return;
                } catch (Exception unused) {
                    this.f26279b.postValue(null);
                    return;
                }
            }
            this.f26279b.postValue(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$w0 */
    public class C8081w0 implements Observer<C32518b<TData<String>>> {
        public C8081w0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> c32518b) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$x */
    public class C8082x implements Observer<C32518b<String>> {
        public C8082x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<String> c32518b) {
            c32518b.m132375f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$x0 */
    public class RunnableC8083x0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public RunnableC8083x0(UploadAttachment uploadAttachment) {
            this.val$uploadAttachment = uploadAttachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40307a.m163711e().mo63271t(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$y */
    public class RunnableC8084y implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ FragmentActivity val$mActivity;

        public RunnableC8084y(FragmentActivity fragmentActivity) {
            this.val$mActivity = fragmentActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel.this.m30794V0(this.val$mActivity);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel$z */
    public class RunnableC8085z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ FragmentActivity val$mActivity;

        public RunnableC8085z(FragmentActivity fragmentActivity) {
            this.val$mActivity = fragmentActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel.this.m30723G(this.val$mActivity);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: A1 */
    public void m30697A1(List<Attachment> list, FragmentActivity fragmentActivity) {
        m30701B1(list, false, fragmentActivity);
    }

    /* renamed from: K */
    public void m30742K(List<AlbumItem> list, boolean z11, FragmentActivity fragmentActivity) {
        m30747L(list, z11, null, fragmentActivity);
    }

    /* renamed from: K2 */
    public void m30745K2(int i11, boolean z11, FragmentActivity fragmentActivity) {
        m30750L2(i11, false, z11, fragmentActivity);
    }

    /* renamed from: Y1 */
    public boolean m30808Y1(Attachment attachment) {
        return (attachment == null || attachment.getAtt_video() == null || C37916l.m156014b().mo31786a(attachment, C10883e.f36841Y, this.f26160a.getId()) < 0) ? false : true;
    }

    /* renamed from: a2 */
    public boolean m30817a2(Attachment attachment) {
        return (attachment == null || attachment.getAtt_voice() == null || C37916l.m156015c().mo31786a(attachment, C10883e.f36841Y, this.f26160a.getId()) < 0) ? false : true;
    }

    /* renamed from: q0 */
    public void m30880q0(int i11, boolean z11, FragmentActivity fragmentActivity) {
        if (i11 == 2) {
            return;
        }
        if (!this.f26130C0 || C26117w.m106852d(this.f26144P0, AccountManager.m97946E().m97969F().getPuid())) {
            m30740J2(i11, z11, fragmentActivity);
        } else if (i11 != 1) {
            m30754M2(i11, fragmentActivity);
        } else {
            m30873o0().observe(fragmentActivity, new C8070r(i11, fragmentActivity));
        }
    }

    /* renamed from: w1 */
    public void m30902w1(Bundle bundle) {
        DataHolder dataHolderM31229e;
        if (bundle != null) {
            String string = bundle.getString(NewCommonHtmlEditorFragment.f25545Q);
            if (!C26117w.m106867s(string) && (dataHolderM31229e = DataHolder.m31229e(string, Note.class)) != null) {
                Note note = (Note) dataHolderM31229e.m31236f();
                this.f26155X0 = note;
                if (note != null) {
                    this.f26160a = note.getEditorData();
                }
            }
            if (this.f26160a == null) {
                EditorData editorData = new EditorData();
                this.f26160a = editorData;
                editorData.setId(UUID.randomUUID().toString());
            }
            this.f26139L = bundle.getString("contentPlaceholder", "");
            this.f26138K = bundle.getString("titleplaceholder", "");
            this.f26140M = bundle.getBoolean("titleDiv", false);
            this.f26173f = bundle.getParcelableArrayList("listAttachment");
            this.f26171e = bundle.getParcelableArrayList("pictureList");
            this.f26177h = bundle.getString(NewCommonHtmlEditorFragment.f25584f2);
            this.f26175g = bundle.getString("content");
            this.f26167c0 = bundle.getBoolean(C14138b0.f48542x, false);
            this.f26149U = bundle.getString("ocr_text");
            this.f26181j = bundle.getString("courseId");
            this.f26130C0 = bundle.getBoolean(NewCommonHtmlEditorFragment.f25582e2);
            this.f26151V0 = bundle.getString(NewCommonHtmlEditorFragment.f25600q1);
            this.f26144P0 = bundle.getString("createrPuid", AccountManager.m97946E().m97969F().getPuid());
            this.f26150V = bundle.getString("labelTag");
            this.f26153W0 = bundle.getString("proIdStr", "");
            this.f26185l = bundle.getInt("role");
            this.f26187m = bundle.getInt("isMirror");
            this.f26189n = bundle.getString("classId");
            this.f26183k = bundle.getString("teachPlanId");
            this.f26191o = Long.valueOf(bundle.getLong("folderId"));
            this.f26146R = bundle.getString("other", null);
            this.f26148T = bundle.getString("classtime", "");
            this.f26162a1.m30525W2(this.f26189n);
            this.f26162a1.m30541a3(this.f26181j);
            this.f26162a1.m30625v3(this.f26185l);
            this.f26162a1.m30537Z2(this.f26130C0);
            this.f26162a1.m30545b3(this.f26144P0);
            this.f26192p = bundle.getIntArray("list_tools");
            this.f26152W = (Group) bundle.getParcelable(CreateTopicActivityNew.f51311b1);
            this.f26198v = bundle.getString("focusPosition");
            this.f26128B = bundle.getString("action");
            this.f26193q = (Attachment) bundle.getParcelable("tempAttachment");
            this.f26131D = bundle.getBoolean("isFromFloatView", false);
            this.f26136I = bundle.getString("templateType");
            this.f26199w = bundle.getInt(C10883e.f36843a);
            this.f26137J = bundle.getBoolean("canRecord", true);
            this.f26200x = (String) C37732b.m155205b().m155208d("replyNotice");
            this.f26143P = bundle.getBoolean(NewCommonHtmlEditorFragment.f25548R1, true);
            this.f26145Q = bundle.getBoolean("isLiveNote", false);
            if (this.f26200x != null) {
                C37732b.m155205b().m155207c("replyNotice");
            }
            this.f26142O = bundle.getBoolean("cancelFloatView", false);
        } else {
            this.f26167c0 = false;
            this.f26160a = new EditorData();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            this.f26144P0 = puid;
            this.f26162a1.m30545b3(puid);
            this.f26160a.setId(UUID.randomUUID().toString());
        }
        f26124p1 = this.f26160a.getId();
    }

    /* renamed from: F1 */
    private void m30659F1(NoteImage noteImage) {
        if (noteImage == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new C8065o0(noteImage)).execute();
    }

    /* renamed from: G0 */
    public static int m30660G0() {
        return f26125q1;
    }

    /* renamed from: L3 */
    private void m30661L3() {
        Handler handler;
        Handler handler2;
        if (!C26117w.m106867s(this.f26136I) && (handler2 = this.f26165b1) != null) {
            handler2.postDelayed(new RunnableC8037a0(), 50L);
        }
        if (!C26117w.m106867s(this.f26153W0) && !this.f26167c0 && (handler = this.f26165b1) != null) {
            handler.postDelayed(new RunnableC8039b0(), 50L);
        }
        if (C26117w.m106867s(this.f26146R)) {
            return;
        }
        try {
            String strOptString = new JSONObject(this.f26146R).optString("insertMethod");
            Handler handler3 = this.f26165b1;
            if (handler3 != null) {
                handler3.postDelayed(new RunnableC8041c0(strOptString), 50L);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: T0 */
    public static String m30663T0() {
        return f26124p1;
    }

    /* renamed from: X */
    private LiveData<UriFile> m30664X(Uri uri, FragmentActivity fragmentActivity) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (uri == null) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        UriFile.factory().mo22841d().mo22828a(getApplication(), uri).observe(fragmentActivity, new C8064o(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: b */
    public static /* synthetic */ void m30667b(NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel, int i11) {
        C8019u1 c8019u1;
        if (newCommonHtmlEditorViewModel.f26130C0) {
            if (i11 == 0) {
                C8019u1 c8019u12 = newCommonHtmlEditorViewModel.f26162a1;
                if (c8019u12 != null) {
                    c8019u12.m30486N1();
                    return;
                }
                return;
            }
            if ((i11 == 1 || i11 == 2) && (c8019u1 = newCommonHtmlEditorViewModel.f26162a1) != null) {
                c8019u1.m30564g2();
            }
        }
    }

    /* renamed from: p3 */
    public static void m30682p3(int i11) {
        f26125q1 = i11;
    }

    /* renamed from: t2 */
    private void m30687t2(Attachment attachment, int i11, int i12) {
        int i13 = (i11 * 100) / i12;
        if (this.f26190n1 == i13) {
            return;
        }
        this.f26190n1 = i13;
        this.f26162a1.m30484M3(C41243d.m166798a().m107913D(attachment), i11, i12, 1);
    }

    /* renamed from: A0 */
    public String m30696A0() {
        return this.f26198v;
    }

    /* renamed from: A3 */
    public void m30699A3(String str) {
        this.f26149U = str;
    }

    /* renamed from: B0 */
    public int m30700B0() {
        return this.f26199w;
    }

    /* renamed from: B1 */
    public final void m30701B1(List<Attachment> list, boolean z11, FragmentActivity fragmentActivity) {
        if (this.f26199w == C10883e.f36860i0) {
            if (list == null || list.isEmpty()) {
                return;
            }
            m30779S(list, null, fragmentActivity);
            return;
        }
        if (list != null && !list.isEmpty()) {
            for (Attachment attachment : list) {
                this.f26169d.m29274i(attachment);
                this.f26162a1.m30599p1(attachment, z11);
            }
        }
        m30717E2();
    }

    /* renamed from: B2 */
    public void m30702B2() {
        Attachment attachmentMo63168b;
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null && c8019u1.m30442C1() && (attachmentMo63168b = C40307a.m163728v().mo63168b()) != null) {
            C40307a.m163728v().mo63167a(attachmentMo63168b);
        }
        if (this.f26130C0) {
            C40307a.m163719m().release();
        }
    }

    /* renamed from: B3 */
    public void m30703B3(String str) {
        this.f26146R = str;
    }

    /* renamed from: C */
    public void m30704C(Uri uri, FragmentActivity fragmentActivity) {
        if (uri == null) {
            return;
        }
        m30664X(uri, fragmentActivity).observe(fragmentActivity, new C8062n(fragmentActivity));
    }

    /* renamed from: C0 */
    public Group m30705C0() {
        return this.f26152W;
    }

    /* renamed from: C1 */
    public void m30706C1(CloudDiskFile1 cloudDiskFile1, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, FragmentActivity fragmentActivity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cloudDiskFile1);
        m30711D1(arrayList, interfaceC7839b1, fragmentActivity);
    }

    /* renamed from: C2 */
    public void m30707C2() {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30636y2();
        }
    }

    /* renamed from: D */
    public void m30709D(Attachment attachment, FragmentActivity fragmentActivity) {
        if (attachment == null || attachment.getAtt_video() == null) {
            return;
        }
        String file_path = attachment.getAtt_video().getFile_path();
        if (C26117w.m106867s(file_path)) {
            return;
        }
        File file = new File(file_path);
        UriFile.factory().mo22841d().mo22828a(getApplication(), file.exists() ? Uri.fromFile(file) : Uri.parse(file_path)).observe(fragmentActivity, new C8060m(attachment));
    }

    /* renamed from: D0 */
    public C8019u1 m30710D0() {
        return this.f26162a1;
    }

    /* renamed from: D1 */
    public void m30711D1(List<CloudDiskFile1> list, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, FragmentActivity fragmentActivity) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList<Attachment> arrayList = new ArrayList<>();
        Iterator<CloudDiskFile1> it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            Attachment attachmentMo63299k = C40307a.m163716j().mo63299k(it.next());
            if (!z11 && attachmentMo63299k.getAtt_clouddisk() != null && (C40307a.m163711e().mo63259h(attachmentMo63299k.getAtt_clouddisk()) || C40307a.m163711e().mo63267p(attachmentMo63299k.getAtt_clouddisk()))) {
                z11 = true;
            }
            arrayList.add(attachmentMo63299k);
        }
        if (z11) {
            m30822b2(arrayList, interfaceC7839b1, fragmentActivity);
        } else {
            m30798W(arrayList, null, interfaceC7839b1, fragmentActivity);
        }
    }

    /* renamed from: D2 */
    public void m30712D2(int i11) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30435A2(i11);
        }
    }

    /* renamed from: D3 */
    public void m30713D3(String str, FragmentActivity fragmentActivity) {
        if (this.f26202z) {
            this.f26162a1.m30477L0().observe(fragmentActivity, new C8061m0(str, fragmentActivity));
        } else {
            m30763O2(str, fragmentActivity);
        }
    }

    /* renamed from: E */
    public void m30714E(UploadAttachment uploadAttachment, FragmentActivity fragmentActivity) {
        if (uploadAttachment == null || uploadAttachment.getAttachment() == null || uploadAttachment.getAttachment().getAtt_voice() == null) {
            return;
        }
        String local_Path = uploadAttachment.getAttachment().getAtt_voice().getLocal_Path();
        if (C26117w.m106867s(local_Path)) {
            return;
        }
        File file = new File(local_Path);
        UriFile.factory().mo22841d().mo22828a(getApplication(), file.exists() ? Uri.fromFile(file) : Uri.parse(local_Path)).observe(fragmentActivity, new C8066p(uploadAttachment));
    }

    /* renamed from: E0 */
    public NewCommonHtmlEditorFragment.InterfaceC7836a1 m30715E0() {
        return this.f26163b;
    }

    /* renamed from: E1 */
    public void m30716E1(ArrayList<Group> arrayList, FragmentActivity fragmentActivity) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<Group> it = arrayList.iterator();
        while (it.hasNext()) {
            m30909y1(C40307a.m163716j().mo63302n(it.next()), fragmentActivity);
        }
    }

    /* renamed from: E2 */
    public void m30717E2() {
        Handler handler;
        if (this.f26197u || (handler = this.f26165b1) == null) {
            return;
        }
        handler.postDelayed(new RunnableC8050h(), 100L);
    }

    /* renamed from: E3 */
    public void m30718E3(boolean z11) {
        this.f26197u = z11;
    }

    /* renamed from: F */
    public void m30719F(String str, @NonNull LifecycleOwner lifecycleOwner) {
        if (C26117w.m106867s(this.f26151V0)) {
            return;
        }
        ((InterfaceC37904a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC37904a.class)).m155906f(str, this.f26151V0, this.f26144P0).observe(lifecycleOwner, new C8081w0());
    }

    /* renamed from: F0 */
    public int m30720F0() {
        return this.f26127A;
    }

    /* renamed from: F2 */
    public void m30721F2() {
        Handler handler;
        if (this.f26197u || (handler = this.f26165b1) == null) {
            return;
        }
        handler.postDelayed(new RunnableC8052i(), 100L);
    }

    /* renamed from: F3 */
    public void m30722F3(String str) {
        this.f26200x = str;
    }

    /* renamed from: G3 */
    public void m30726G3(ArrayList<Object> arrayList) {
        this.f26141N = arrayList;
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: G6 */
    public void mo29479G6(NoteImage noteImage) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30476K3(noteImage, 0L, 1L, 0);
        }
    }

    /* renamed from: H0 */
    public int m30728H0() {
        return this.f26187m;
    }

    /* renamed from: H1 */
    public void m30729H1(ArrayList<Parcelable> arrayList, FragmentActivity fragmentActivity) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<Parcelable> it = arrayList.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                m30909y1(C40307a.m163716j().mo63306r((NoteBook) next), fragmentActivity);
            } else if ((next instanceof Note) || (next instanceof NoteInfo)) {
                m30909y1(C40307a.m163716j().mo63300l(fragmentActivity, (Note) next, AccountManager.m97946E().m97969F()), fragmentActivity);
            }
        }
    }

    /* renamed from: H2 */
    public void m30730H2() {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30467I2();
        }
    }

    /* renamed from: H3 */
    public void m30731H3(long j11) {
        this.f26154X = j11;
    }

    /* renamed from: I */
    public void m30732I(String str, FragmentActivity fragmentActivity) {
        ArrayList arrayList = new ArrayList();
        if (this.f26171e != null) {
            for (int i11 = 0; i11 < this.f26171e.size(); i11++) {
                ForwardPictureInfo forwardPictureInfo = this.f26171e.get(i11);
                if (!TextUtils.isEmpty(forwardPictureInfo.getLocalPath())) {
                    String localPath = forwardPictureInfo.getLocalPath();
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setMediaPath(localPath);
                    albumItem.setUploadOriginal(false);
                    albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                    arrayList.add(albumItem);
                }
            }
        }
        if (this.f26202z) {
            this.f26162a1.m30477L0().observe(fragmentActivity, new C8038b(arrayList, str, fragmentActivity));
        } else if (C26117w.m106867s(str)) {
            m30742K(arrayList, false, fragmentActivity);
        } else {
            m30747L(arrayList, false, str, fragmentActivity);
        }
        this.f26171e.clear();
    }

    /* renamed from: I0 */
    public C8025w1 m30733I0() {
        return this.f26194r;
    }

    /* renamed from: I2 */
    public void m30735I2(final List<AlbumItem> list, final String str, final FragmentActivity fragmentActivity) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f26202z) {
            this.f26162a1.m30477L0().observe(fragmentActivity, new Observer() { // from class: com.chaoxing.libhtmleditor.viewmodel.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    NewCommonHtmlEditorViewModel.m30666a(this.f26283a, list, str, fragmentActivity, (String) obj);
                }
            });
        } else {
            m30747L(list, false, str, fragmentActivity);
        }
    }

    /* renamed from: I3 */
    public void m30736I3(String str) {
        this.f26183k = str;
    }

    /* renamed from: J0 */
    public void m30738J0(AbstractC37734d abstractC37734d) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30515U0(abstractC37734d);
        }
    }

    /* renamed from: J1 */
    public void m30739J1(Resource resource, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, FragmentActivity fragmentActivity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m30744K1(arrayList, interfaceC7839b1, fragmentActivity);
    }

    /* renamed from: J2 */
    public void m30740J2(int i11, boolean z11, FragmentActivity fragmentActivity) {
        this.f26162a1.m30469J0().observe(fragmentActivity, new C8072s(i11, z11));
    }

    /* renamed from: J3 */
    public void m30741J3(Attachment attachment) {
        this.f26193q = attachment;
    }

    /* renamed from: K0 */
    public ArrayList<Attachment> m30743K0() {
        return this.f26173f;
    }

    /* renamed from: K1 */
    public void m30744K1(List<Resource> list, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, FragmentActivity fragmentActivity) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = list.iterator();
        while (it.hasNext()) {
            Attachment attachmentMo63308t = C40307a.m163716j().mo63308t(it.next(), AccountManager.m97946E().m97969F());
            if (attachmentMo63308t != null) {
                arrayList.add(attachmentMo63308t);
            }
        }
        if (this.f26199w == C10883e.f36860i0) {
            m30779S(arrayList, interfaceC7839b1, fragmentActivity);
            return;
        }
        m30697A1(arrayList, fragmentActivity);
        if (interfaceC7839b1 != null) {
            interfaceC7839b1.mo30047a();
        }
    }

    /* renamed from: K3 */
    public void m30746K3(String str) {
        this.f26179i = str;
    }

    @Override // com.chaoxing.libhtmleditor.manager.C7693j.a
    /* renamed from: K4 */
    public void mo29270K4(ArrayList<ForwardPictureInfo> arrayList, ArrayList<Attachment> arrayList2) {
        this.f26171e.addAll(arrayList);
        this.f26173f.addAll(arrayList2);
        ArrayList<ForwardPictureInfo> arrayList3 = this.f26171e;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            MediatorLiveData<String> mediatorLiveData = this.f26178h1;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(UUID.randomUUID().toString());
                return;
            }
            return;
        }
        MediatorLiveData<String> mediatorLiveData2 = this.f26176g1;
        if (mediatorLiveData2 != null) {
            mediatorLiveData2.postValue("");
        }
        Handler handler = this.f26165b1;
        if (handler != null) {
            handler.postDelayed(new RunnableC8047f0(), 100L);
        }
    }

    /* renamed from: L */
    public void m30747L(List<AlbumItem> list, boolean z11, String str, FragmentActivity fragmentActivity) {
        MediatorLiveData<Boolean> mediatorLiveData = this.f26182j1;
        if (mediatorLiveData != null) {
            mediatorLiveData.postValue(Boolean.FALSE);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        if (z11 || list.size() > 1 || !C26117w.m106867s(str)) {
            m30737J(true, list, z11, str, fragmentActivity);
        } else if (list.get(0).getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
            m30737J(true, list, z11, str, fragmentActivity);
        } else {
            m30737J(true, list, z11, str, fragmentActivity);
        }
    }

    /* renamed from: L0 */
    public ArrayList<ForwardPictureInfo> m30748L0() {
        return this.f26171e;
    }

    /* renamed from: L1 */
    public void m30749L1(ArrayList<TopicFolder> arrayList, List<Group> list, FragmentActivity fragmentActivity) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<TopicFolder> it = arrayList.iterator();
        Group group = null;
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (list != null && list.size() > 0) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (list.get(i11).getId().equals(String.valueOf(next.getCircleId()))) {
                        group = list.get(i11);
                    }
                }
            }
            if (group != null) {
                m30909y1(C40307a.m163716j().mo63293e(next, group), fragmentActivity);
            }
        }
    }

    /* renamed from: L2 */
    public void m30750L2(int i11, boolean z11, boolean z12, FragmentActivity fragmentActivity) {
        if (!this.f26130C0 || C26117w.m106852d(this.f26144P0, AccountManager.m97946E().m97969F().getPuid())) {
            this.f26162a1.m30446D1(new C8068q(z12, i11, fragmentActivity));
            return;
        }
        if (i11 == 2) {
            return;
        }
        if (!z12) {
            m30880q0(i11, z12, fragmentActivity);
            return;
        }
        MediatorLiveData<String> mediatorLiveData = this.f26174f1;
        if (mediatorLiveData != null) {
            mediatorLiveData.postValue("正在录音...");
        }
    }

    /* renamed from: M */
    public void m30751M() {
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30031V();
        }
    }

    /* renamed from: M0 */
    public int[] m30752M0() {
        return this.f26192p;
    }

    /* renamed from: M1 */
    public void m30753M1(ArrayList<Topic> arrayList, FragmentActivity fragmentActivity) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<Topic> it = arrayList.iterator();
        while (it.hasNext()) {
            m30909y1(C40307a.m163716j().mo63290b(it.next()), fragmentActivity);
        }
    }

    /* renamed from: M2 */
    public void m30754M2(int i11, FragmentActivity fragmentActivity) {
        Handler handler;
        this.f26162a1.m30487N2(new C8074t());
        if (i11 == 2 || (handler = this.f26165b1) == null) {
            return;
        }
        handler.postDelayed(new RunnableC8076u(i11, fragmentActivity), 500L);
    }

    /* renamed from: M3 */
    public void m30755M3(String str) {
        this.f26136I = str;
    }

    /* renamed from: N */
    public void m30756N(String str, boolean z11) {
        if (this.f26130C0 || C26117w.m106867s(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("draftCid");
            jSONObject.optString("noteCid");
            String strOptString2 = jSONObject.optString("title");
            String strOptString3 = jSONObject.optString("content");
            jSONObject.optString("files_url");
            String strOptString4 = jSONObject.optString("attachment");
            String strOptString5 = jSONObject.optString("rtf_content");
            jSONObject.optInt("isRichText");
            jSONObject.optInt("isCooperate");
            jSONObject.optInt("notebookType");
            jSONObject.optString("notebookCid");
            String strOptString6 = jSONObject.optString("extension");
            int iOptInt = jSONObject.optInt(C17346r.f61989K);
            String strOptString7 = jSONObject.optString(C17346r.f61987I);
            String strOptString8 = jSONObject.optString("additionCoopResource");
            int iOptInt2 = jSONObject.optInt(C17346r.f61990L);
            this.f26160a.setTitle(strOptString2);
            this.f26160a.setContent(strOptString5);
            this.f26160a.setNoteContent(strOptString3);
            if (C26117w.m106867s(strOptString4)) {
                this.f26160a.setAttachmentListStr(null);
                this.f26160a.setAttachTitles("");
            } else {
                this.f26160a.setAttachmentListStr(strOptString4);
                ArrayList<Attachment> attachmentList = this.f26160a.getAttachmentList();
                if (attachmentList != null && !attachmentList.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<Attachment> it = attachmentList.iterator();
                    while (it.hasNext()) {
                        Attachment next = it.next();
                        String strMo63295g = C40307a.m163716j().mo63295g(next);
                        if (!C26117w.m106867s(strMo63295g)) {
                            jSONArray.put(strMo63295g);
                        }
                        if (next.getAtt_voice() != null && (!C26117w.m106867s(next.getAtt_voice().getObjectId2()) || !C26117w.m106867s(next.getAtt_voice().getObjectId()))) {
                            next.setName("");
                        } else if (next.getAtt_video() != null && !C26117w.m106867s(next.getAtt_video().getObjectId2())) {
                            next.setName("");
                        }
                    }
                    if (jSONArray.length() > 0) {
                        this.f26160a.setAttachTitles(jSONArray.toString());
                    }
                }
            }
            NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
            if (interfaceC7836a1 != null) {
                interfaceC7836a1.mo30037b(this.f26160a, z11, 2, strOptString7, strOptString8, iOptInt, iOptInt2, strOptString6, strOptString);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N0 */
    public LiveStatus m30757N0(Attachment attachment) {
        return this.f26169d.m29273h(attachment.getCid());
    }

    /* renamed from: N1 */
    public boolean m30758N1() {
        return this.f26201y;
    }

    /* renamed from: O0 */
    public C7694k m30761O0() {
        return this.f26169d;
    }

    /* renamed from: O1 */
    public boolean m30762O1() {
        return this.f26137J;
    }

    /* renamed from: O2 */
    public final void m30763O2(String str, FragmentActivity fragmentActivity) {
        AlbumItem albumItem = new AlbumItem();
        albumItem.setMediaPath(str);
        albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
        ArrayList arrayList = new ArrayList();
        arrayList.add(albumItem);
        m30742K(arrayList, true, fragmentActivity);
    }

    /* renamed from: O3 */
    public void m30764O3(String str) {
        this.f26177h = str;
    }

    /* renamed from: P */
    public void m30765P() {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30530Y();
        }
    }

    /* renamed from: P0 */
    public Note m30766P0() {
        return this.f26155X0;
    }

    /* renamed from: P1 */
    public boolean m30767P1() {
        return this.f26142O;
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: P2 */
    public void mo29514P2(NoteImage noteImage, long j11, long j12) {
        if (noteImage != null) {
            m30824b4(noteImage, j11, j12);
        }
    }

    /* renamed from: P3 */
    public void m30768P3(int i11) {
        this.f26185l = i11;
    }

    /* renamed from: Q */
    public void m30769Q(boolean z11) {
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30042f0(z11);
        }
    }

    /* renamed from: Q0 */
    public NoteBook m30770Q0() {
        return this.f26161a0;
    }

    /* renamed from: Q1 */
    public boolean m30771Q1() {
        return this.f26130C0;
    }

    /* renamed from: Q2 */
    public void m30772Q2(String str) {
        this.f26128B = str;
    }

    /* renamed from: Q3 */
    public void m30773Q3(int i11) {
        this.f26159Z0 = i11;
    }

    /* renamed from: R */
    public void m30774R(String str, String str2) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30554e0(str, str2);
        }
    }

    /* renamed from: R1 */
    public boolean m30776R1() {
        return this.f26143P;
    }

    /* renamed from: R2 */
    public void m30777R2(boolean z11) {
        this.f26201y = z11;
    }

    /* renamed from: R3 */
    public void m30778R3(int i11) {
        this.f26129C = i11;
    }

    /* renamed from: S */
    public final void m30779S(List<Attachment> list, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, FragmentActivity fragmentActivity) {
        ArrayList arrayList = new ArrayList();
        Iterator<Attachment> it = list.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            if (next.getAttachmentType() == 18 && C40307a.m163711e().mo63258g(next)) {
                arrayList.add(next);
                it.remove();
            }
        }
        m30855j0(arrayList, list, interfaceC7839b1, fragmentActivity);
    }

    /* renamed from: S0 */
    public String m30780S0() {
        return this.f26149U;
    }

    /* renamed from: S1 */
    public boolean m30781S1() {
        return this.f26167c0;
    }

    /* renamed from: S2 */
    public void m30782S2(int i11) {
        this.f26196t = i11;
    }

    /* renamed from: S3 */
    public void m30783S3(float f11) {
        this.f26132E = f11;
    }

    /* renamed from: T */
    public void m30784T(String str) {
        int[][] iArr;
        if (C26117w.m106852d(str, "classBefore")) {
            int[][] iArr2 = this.f26147S;
            if (iArr2 == null || iArr2.length <= 0) {
                return;
            }
            this.f26170d1.postValue(iArr2[0]);
            return;
        }
        if (C26117w.m106852d(str, "classCenter")) {
            int[][] iArr3 = this.f26147S;
            if (iArr3 == null || iArr3.length <= 1) {
                return;
            }
            this.f26170d1.postValue(iArr3[1]);
            return;
        }
        if (!C26117w.m106852d(str, "classAfter") || (iArr = this.f26147S) == null || iArr.length <= 2) {
            return;
        }
        this.f26170d1.postValue(iArr[2]);
    }

    /* renamed from: T1 */
    public void m30785T1(boolean z11) {
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30032X(z11);
        }
    }

    /* renamed from: T2 */
    public void m30786T2(boolean z11) {
        this.f26137J = z11;
    }

    /* renamed from: T3 */
    public void m30787T3(float f11) {
        this.f26133F = f11;
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: T6 */
    public void mo29532T6(NoteImage noteImage) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30476K3(noteImage, 0L, 1L, 1);
        }
    }

    /* renamed from: U */
    public void m30788U() {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30574j0();
        }
    }

    /* renamed from: U0 */
    public String m30789U0() {
        return this.f26146R;
    }

    /* renamed from: U1 */
    public boolean m30790U1() {
        return this.f26131D;
    }

    /* renamed from: U2 */
    public void m30791U2(boolean z11) {
        this.f26142O = z11;
    }

    /* renamed from: U3 */
    public void m30792U3(float f11) {
        this.f26134G = f11;
    }

    /* renamed from: V */
    public UploadAttachment m30793V(Attachment attachment) {
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setId(this.f26160a.getId());
        uploadAttachment.setFrom(C10883e.f36841Y);
        uploadAttachment.setAttachmentType(26);
        return uploadAttachment;
    }

    /* renamed from: V0 */
    public void m30794V0(FragmentActivity fragmentActivity) {
        C8019u1 c8019u1;
        int i11 = this.f26199w;
        if ((i11 == C10883e.f36856g0 || i11 == C10883e.f36860i0) && (c8019u1 = this.f26162a1) != null) {
            c8019u1.m30489O0(new C8046f(fragmentActivity));
        }
    }

    /* renamed from: V1 */
    public boolean m30795V1() {
        return this.f26202z;
    }

    /* renamed from: V2 */
    public void m30796V2(String str) {
        this.f26189n = str;
    }

    /* renamed from: V3 */
    public void m30797V3(float f11) {
        this.f26135H = f11;
    }

    /* renamed from: W */
    public final void m30798W(ArrayList<Attachment> arrayList, String str, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, FragmentActivity fragmentActivity) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (this.f26199w == C10883e.f36860i0) {
            m30779S(arrayList, interfaceC7839b1, fragmentActivity);
        } else {
            C40496a.m164886b().mo31222a(new C8067p0(arrayList, fragmentActivity, interfaceC7839b1, str)).execute();
        }
    }

    /* renamed from: W1 */
    public boolean m30800W1() {
        return C26117w.m106852d(this.f26144P0, AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: W2 */
    public void m30801W2(String str) {
        this.f26148T = str;
    }

    /* renamed from: X0 */
    public MediatorLiveData<String> m30803X0() {
        return this.f26180i1;
    }

    /* renamed from: X1 */
    public boolean m30804X1() {
        return this.f26197u;
    }

    /* renamed from: X3 */
    public void m30805X3() {
        NetworkHelper networkHelper = this.f26164b0;
        if (networkHelper != null) {
            networkHelper.m30655e();
        }
    }

    /* renamed from: Y */
    public final void m30806Y(Attachment attachment, long j11, String str, int i11, int i12, FragmentActivity fragmentActivity) {
        Attachment attachment2 = new Attachment();
        attachment2.setAttachmentType(29);
        AttVideo attVideo = new AttVideo();
        AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
        attVideo.setResid(att_clouddisk.getResid());
        attVideo.setObjectId2(att_clouddisk.getFileId());
        attVideo.setFileTitle(att_clouddisk.getName());
        attVideo.setType(att_clouddisk.getSuffix());
        if (!C26117w.m106867s(att_clouddisk.getSize())) {
            attVideo.setFileLength(Long.parseLong(att_clouddisk.getSize()));
        }
        attVideo.setCoverUrl(str);
        attVideo.setVideoLength(j11);
        attVideo.setVideoWidth(i11);
        attVideo.setVideoHeight(i12);
        attachment2.setAtt_video(attVideo);
        m30909y1(attachment2, fragmentActivity);
    }

    /* renamed from: Y0 */
    public String m30807Y0() {
        return this.f26200x;
    }

    /* renamed from: Y2 */
    public void m30809Y2(String str) {
        this.f26175g = str;
    }

    /* renamed from: Y3 */
    public void m30810Y3(String str, int i11) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30456F3(str, i11);
        }
    }

    /* renamed from: Z */
    public void m30811Z() {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30598p0();
        }
    }

    /* renamed from: Z0 */
    public ArrayList<Object> m30812Z0() {
        return this.f26141N;
    }

    /* renamed from: Z2 */
    public void m30813Z2(boolean z11) {
        this.f26130C0 = z11;
    }

    /* renamed from: Z3 */
    public void m30814Z3(String str, String str2) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30468I3(str, str2);
        }
    }

    /* renamed from: a1 */
    public MediatorLiveData<Boolean> m30816a1() {
        return this.f26172e1;
    }

    /* renamed from: a3 */
    public void m30818a3(String str) {
        this.f26181j = str;
    }

    /* renamed from: a4 */
    public void m30819a4(List<AlbumItem> list) {
        int i11;
        int i12;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            AlbumItem albumItem = list.get(size);
            if (albumItem.getResult() != null) {
                if (albumItem.getResult().getOpt() == 1) {
                    C8019u1 c8019u1 = this.f26162a1;
                    if (c8019u1 != null) {
                        c8019u1.m30435A2(albumItem.getResult().getPosition());
                    }
                    C6335d.m22919d().mo22909i("HtmlEditor", "已删除的图片：" + albumItem.getResult().getPosition() + "，" + albumItem.getResult().getUrl());
                } else if (albumItem.getResult().getOpt() == 2) {
                    String mediaPath = albumItem.getMediaPath();
                    if (!C26117w.m106865q(mediaPath)) {
                        if (this.f26162a1 != null) {
                            String string = UUID.randomUUID().toString();
                            NoteImage noteImage = new NoteImage();
                            noteImage.setCode(string);
                            noteImage.setLocalPath(mediaPath);
                            m30659F1(noteImage);
                            Uri uriFromFile = Uri.fromFile(new File(mediaPath));
                            int[] iArrM91549n = C22802x.m91549n(mediaPath);
                            int iM91545j = C22802x.m91545j(mediaPath);
                            if (iM91545j == 90 || iM91545j == 270) {
                                i11 = iArrM91549n[1];
                                i12 = iArrM91549n[0];
                            } else {
                                i11 = iArrM91549n[0];
                                i12 = iArrM91549n[1];
                            }
                            this.f26162a1.m30447D2(albumItem.getId(), noteImage.getCode(), uriFromFile.toString(), i11, i12, this.f26130C0);
                            if (this.f26130C0) {
                                C40307a.m163719m().mo63322b(noteImage);
                            }
                        }
                        C6335d.m22919d().mo22909i("HtmlEditor", "已替换的图片：" + albumItem.getResult().getPosition() + "，" + mediaPath);
                    }
                }
            }
        }
    }

    /* renamed from: b1 */
    public MediatorLiveData<Boolean> m30821b1() {
        return this.f26182j1;
    }

    /* renamed from: b3 */
    public void m30823b3(String str) {
        this.f26144P0 = str;
    }

    /* renamed from: b4 */
    public void m30824b4(NoteImage noteImage, long j11, long j12) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 == null || noteImage == null) {
            return;
        }
        c8019u1.m30476K3(noteImage, j11, j12, 1);
    }

    /* renamed from: c1 */
    public long m30826c1() {
        return this.f26154X;
    }

    /* renamed from: c2 */
    public void m30827c2(String str) {
        if (this.f26162a1 == null || C23913a.m97492h0() == null || C23913a.m97492h0().m97565n0() != 1) {
            return;
        }
        this.f26162a1.m30466I1(str, C23913a.m97492h0().m97553f0() / 1000);
    }

    /* renamed from: c3 */
    public void m30828c3(String str) {
        this.f26157Y0 = str;
    }

    /* renamed from: c4 */
    public final void m30829c4(NoteBook noteBook, LifecycleOwner lifecycleOwner) {
        if (this.f26130C0) {
            String str = C2986a.f3177c + "apis/note_note/moveNoteInBulk";
            HashMap map = new HashMap();
            map.put("newNotebookCid", noteBook == null ? "root" : noteBook.getCid());
            map.put(EpubSharedNoteActivity.f26865a, f26124p1);
            map.put("puid", AccountManager.m97946E().m97969F().getPuid());
            C38979a.m158959d().m158961b(str, map).observe(lifecycleOwner, new C8082x());
        }
    }

    /* renamed from: d0 */
    public void m30830d0(Attachment attachment, String str) {
        if (attachment != null) {
            this.f26162a1.m30614t0(str);
        }
    }

    /* renamed from: d1 */
    public String m30831d1() {
        return this.f26183k;
    }

    /* renamed from: d2 */
    public void m30832d2(String str, int i11, String str2, int i12, int i13) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30470J1(str, i11, str2, i12, i13);
        }
    }

    /* renamed from: d3 */
    public void m30833d3(boolean z11) {
        this.f26167c0 = z11;
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: e0 */
    public void mo29573e0(UploadAttachment uploadAttachment) {
        if (this.f26160a == null || !C26117w.m106852d(uploadAttachment.getId(), this.f26160a.getId())) {
            return;
        }
        uploadAttachment.getAttachment().getCid();
        this.f26162a1.m30484M3(C41243d.m166798a().m107913D(uploadAttachment.getAttachment()), 0, uploadAttachment.getAttachment().getAtt_video() != null ? uploadAttachment.getAttachment().getAtt_video().getFileLength() : uploadAttachment.getAttachment().getAtt_voice() != null ? uploadAttachment.getAttachment().getAtt_voice().getFileLength() : 0L, 0);
    }

    /* renamed from: e1 */
    public Attachment m30835e1() {
        return this.f26193q;
    }

    /* renamed from: e2 */
    public void m30836e2() {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30482M1();
        }
    }

    /* renamed from: e3 */
    public void m30837e3(String str) {
        this.f26158Z = str;
    }

    /* renamed from: e4 */
    public void m30838e4(String str, long j11, int i11) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30496P3(str, j11, i11);
        }
    }

    /* renamed from: f0 */
    public void m30839f0(String str) {
        int i11;
        int i12;
        if (this.f26162a1 == null || C26117w.m106867s(str)) {
            return;
        }
        String string = UUID.randomUUID().toString();
        NoteImage noteImage = new NoteImage();
        noteImage.setCode(string);
        noteImage.setLocalPath(str);
        Uri uriFromFile = Uri.fromFile(new File(str));
        int[] iArrM91549n = C22802x.m91549n(str);
        int iM91545j = C22802x.m91545j(str);
        if (iM91545j == 90 || iM91545j == 270) {
            i11 = iArrM91549n[1];
            i12 = iArrM91549n[0];
        } else {
            i11 = iArrM91549n[0];
            i12 = iArrM91549n[1];
        }
        int i13 = i11;
        int i14 = i12;
        noteImage.setWidth(i13);
        noteImage.setHeight(i14);
        m30659F1(noteImage);
        noteImage.setPosition(this.f26156Y);
        this.f26162a1.m30447D2(this.f26158Z, noteImage.getCode(), uriFromFile.toString(), i13, i14, this.f26130C0);
        if (this.f26130C0) {
            C40307a.m163719m().mo63322b(noteImage);
        }
    }

    /* renamed from: f1 */
    public String m30840f1() {
        return this.f26179i;
    }

    /* renamed from: f2 */
    public void m30841f2(Intent intent, FragmentActivity fragmentActivity) {
        String stringExtra = intent.getStringExtra("title");
        String stringExtra2 = intent.getStringExtra("text");
        String stringExtra3 = intent.getStringExtra(SocialConstants.PARAM_IMG_URL);
        String stringExtra4 = intent.getStringExtra("linker_url");
        AttWebPage attWebPage = new AttWebPage();
        attWebPage.setTitle(stringExtra);
        attWebPage.setContent(stringExtra2);
        attWebPage.setLogo(stringExtra3);
        attWebPage.setUrl(stringExtra4);
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(25);
        attachment.setAtt_web(attWebPage);
        m30909y1(attachment, fragmentActivity);
    }

    /* renamed from: f3 */
    public void m30842f3(int i11) {
        this.f26156Y = i11;
    }

    /* renamed from: g0 */
    public void m30843g0() {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30622v0();
        }
    }

    /* renamed from: g1 */
    public String m30844g1() {
        return this.f26136I;
    }

    /* renamed from: g3 */
    public void m30846g3(EditorData editorData) {
        this.f26160a = editorData;
        if (!C26117w.m106867s(this.f26150V)) {
            this.f26162a1.m30581k3(this.f26150V, null);
        }
        if (this.f26199w == C10883e.f36860i0) {
            this.f26162a1.m30517U2(new C8051h0());
        }
        this.f26162a1.m30597o3(this.f26138K, this.f26139L);
    }

    /* renamed from: h0 */
    public void m30847h0() {
        Handler handler;
        if (this.f26162a1 == null || (handler = this.f26165b1) == null) {
            return;
        }
        handler.postDelayed(new RunnableC8075t0(), 100L);
        this.f26165b1.postDelayed(new RunnableC8077u0(), 150L);
    }

    /* renamed from: h1 */
    public String m30848h1() {
        return this.f26177h;
    }

    /* renamed from: h2 */
    public void m30849h2() {
        C8025w1 c8025w1 = this.f26194r;
        if (c8025w1 != null) {
            c8025w1.mo30389b();
        }
    }

    /* renamed from: h3 */
    public void m30850h3(String str) {
        this.f26198v = str;
    }

    /* renamed from: i0 */
    public String m30851i0(long j11) {
        long j12 = j11 / 1024;
        if (j12 <= 0) {
            return "" + j11 + NBSSpanMetricUnit.Byte;
        }
        long j13 = j11 / 1048576;
        if (j13 > 0) {
            return "" + j13 + C3734b.f7400h + (((j11 % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j12 + C3734b.f7400h + (((j11 % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: i1 */
    public MediatorLiveData<String> m30852i1() {
        return this.f26174f1;
    }

    /* renamed from: i3 */
    public void m30854i3(int i11) {
        this.f26199w = i11;
    }

    /* renamed from: j1 */
    public MediatorLiveData<int[]> m30856j1() {
        return this.f26170d1;
    }

    /* renamed from: j2 */
    public void m30857j2(int i11) {
        if (i11 == C7662R.string.note_richtext_font_a1) {
            this.f26162a1.m30549c3(0);
            return;
        }
        if (i11 == C7662R.string.note_richtext_font_a2) {
            this.f26162a1.m30549c3(1);
            return;
        }
        if (i11 == C7662R.string.note_richtext_font_a3) {
            this.f26162a1.m30549c3(2);
        } else if (i11 == C7662R.string.note_richtext_font_a4) {
            this.f26162a1.m30549c3(3);
        } else if (i11 == C7662R.string.note_richtext_font_a5) {
            this.f26162a1.m30549c3(4);
        }
    }

    /* renamed from: j3 */
    public void m30858j3(Group group) {
        this.f26152W = group;
    }

    /* renamed from: k0 */
    public String m30859k0() {
        return this.f26128B;
    }

    /* renamed from: k1 */
    public int m30860k1() {
        return this.f26185l;
    }

    /* renamed from: k2 */
    public void m30861k2(String str, int i11) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30528X1(str, i11);
        }
    }

    /* renamed from: k3 */
    public void m30862k3(Handler handler) {
        this.f26165b1 = handler;
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: l0 */
    public void mo29602l0(UploadAttachment uploadAttachment, int i11, int i12) {
        if (this.f26160a == null || !C26117w.m106852d(uploadAttachment.getId(), this.f26160a.getId())) {
            return;
        }
        m30687t2(uploadAttachment.getAttachment(), i11, i12);
    }

    /* renamed from: l1 */
    public int m30863l1() {
        return this.f26159Z0;
    }

    /* renamed from: l3 */
    public void m30865l3(String str, String str2, boolean z11) {
        if (this.f26162a1 != null) {
            if (C26117w.m106867s(str2)) {
                str2 = "";
            }
            this.f26162a1.m30569h3(str, str2, z11);
        }
    }

    /* renamed from: m0 */
    public MediatorLiveData<String> m30866m0() {
        return this.f26178h1;
    }

    /* renamed from: m1 */
    public int m30867m1() {
        return this.f26129C;
    }

    /* renamed from: m2 */
    public void m30868m2() {
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30038b0();
        }
    }

    /* renamed from: m3 */
    public void m30869m3(C8019u1 c8019u1) {
        this.f26162a1 = c8019u1;
    }

    /* renamed from: n0 */
    public MediatorLiveData<String> m30870n0() {
        return this.f26176g1;
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: n1 */
    public void mo29611n1(UploadAttachment uploadAttachment) {
        if (this.f26160a == null || !C26117w.m106852d(uploadAttachment.getId(), this.f26160a.getId())) {
            return;
        }
        long fileLength = uploadAttachment.getAttachment().getAtt_video() != null ? uploadAttachment.getAttachment().getAtt_video().getFileLength() : uploadAttachment.getAttachment().getAtt_voice() != null ? uploadAttachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        if (fileLength == 0) {
            fileLength = 1;
        }
        int i11 = (int) fileLength;
        mo29602l0(uploadAttachment, i11, i11);
        Attachment attachment = uploadAttachment.getAttachment();
        if (attachment != null) {
            String strM107913D = null;
            if (attachment.getAttachmentType() == 26) {
                if (attachment.getAtt_voice() != null) {
                    attachment.getAtt_voice().setLocal_Path(null);
                }
            } else if (attachment.getAttachmentType() == 29 && attachment.getAtt_video() != null) {
                attachment.getAtt_video().setFile_path(null);
            }
            try {
                strM107913D = C41243d.m166798a().m107913D(attachment);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C26117w.m106867s(strM107913D)) {
                return;
            }
            if (uploadAttachment.getAttachment().getAttachmentType() == 29) {
                this.f26162a1.m30455F2(strM107913D, uploadAttachment.getAttachment().getCid());
            } else {
                this.f26162a1.m30443C2(strM107913D, uploadAttachment.getAttachment().getCid());
            }
        }
    }

    /* renamed from: n2 */
    public void m30871n2(FragmentActivity fragmentActivity) {
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30044q();
            C8019u1 c8019u1 = this.f26162a1;
            if (c8019u1 != null) {
                c8019u1.m30469J0().observe(fragmentActivity, new C8071r0());
            }
        }
    }

    /* renamed from: n3 */
    public void m30872n3(NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1) {
        this.f26163b = interfaceC7836a1;
    }

    /* renamed from: o0 */
    public final LiveData<List<Attachment>> m30873o0() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.f26162a1.m30489O0(new C8080w(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: o1 */
    public float m30874o1() {
        return this.f26132E;
    }

    /* renamed from: o2 */
    public void m30875o2() {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30628w2();
        }
    }

    /* renamed from: o3 */
    public void m30876o3(int i11) {
        this.f26127A = i11;
    }

    /* renamed from: p0 */
    public LiveData<String> m30877p0() {
        return this.f26162a1.m30469J0();
    }

    /* renamed from: p1 */
    public float m30878p1() {
        return this.f26133F;
    }

    /* renamed from: p2 */
    public void m30879p2(boolean z11) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30638z0("cxeditor.setUnorderedList()");
        }
    }

    /* renamed from: q1 */
    public float m30881q1() {
        return this.f26134G;
    }

    /* renamed from: q2 */
    public void m30882q2(boolean z11) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30638z0("cxeditor.setOrderedList()");
        }
    }

    /* renamed from: q3 */
    public void m30883q3(int i11) {
        this.f26187m = i11;
    }

    /* renamed from: r0 */
    public LiveData<String> m30884r0() {
        return this.f26162a1.m30473K0();
    }

    /* renamed from: r1 */
    public float m30885r1() {
        return this.f26135H;
    }

    /* renamed from: r2 */
    public void m30886r2(Attachment attachment) {
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30045z(attachment);
        }
    }

    /* renamed from: r3 */
    public void m30887r3(C8025w1 c8025w1) {
        this.f26194r = c8025w1;
    }

    /* renamed from: s0 */
    public void m30888s0(String str, AbstractC37734d abstractC37734d) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30481M0(str, abstractC37734d);
        }
    }

    /* renamed from: s1 */
    public void m30889s1(CreatePptActiveResponse createPptActiveResponse, List<Attachment> list, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1) {
        MediatorLiveData<String> mediatorLiveData;
        if (createPptActiveResponse != null && createPptActiveResponse.getResult() == 1) {
            if (createPptActiveResponse.getData() != null) {
                List<Attachment> message = createPptActiveResponse.getData().getMessage();
                if (message != null) {
                    list.addAll(message);
                }
                m30734I1(list, interfaceC7839b1);
                return;
            }
            return;
        }
        if (interfaceC7839b1 != null) {
            interfaceC7839b1.mo30047a();
        }
        if (createPptActiveResponse == null || C26117w.m106867s(createPptActiveResponse.getErrorMsg()) || (mediatorLiveData = this.f26174f1) == null) {
            return;
        }
        mediatorLiveData.postValue(createPptActiveResponse.getErrorMsg());
    }

    /* renamed from: s2 */
    public void m30890s2() {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30440B3();
        }
    }

    /* renamed from: s3 */
    public void m30891s3(String str, AbstractC37734d abstractC37734d) {
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30581k3(str, abstractC37734d);
        }
    }

    /* renamed from: t0 */
    public int m30892t0() {
        return this.f26196t;
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: t1 */
    public void mo29639t1(UploadAttachment uploadAttachment) {
        if (this.f26160a == null || !C26117w.m106852d(uploadAttachment.getId(), this.f26160a.getId())) {
            return;
        }
        uploadAttachment.getAttachment().getCid();
        this.f26162a1.m30484M3(C41243d.m166798a().m107913D(uploadAttachment.getAttachment()), 0, uploadAttachment.getAttachment().getAtt_video() != null ? uploadAttachment.getAttachment().getAtt_video().getFileLength() : uploadAttachment.getAttachment().getAtt_voice() != null ? uploadAttachment.getAttachment().getAtt_voice().getFileLength() : 0L, 2);
    }

    /* renamed from: t3 */
    public void m30893t3(boolean z11) {
        this.f26202z = z11;
    }

    /* renamed from: u0 */
    public String m30894u0() {
        return this.f26189n;
    }

    /* renamed from: u1 */
    public final void m30895u1(UploadAttachment uploadAttachment, FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        if (uploadAttachment == null || uploadAttachment.getAttachmentType() != 29) {
            MediatorLiveData<String> mediatorLiveData = this.f26174f1;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue("无效视频文件");
                return;
            }
            return;
        }
        if (C33960f.m137142r(fragmentActivity) || !C33960f.m137136l(fragmentActivity)) {
            m30909y1(uploadAttachment.getAttachment(), fragmentActivity);
            Handler handler = this.f26165b1;
            if (handler != null) {
                handler.postDelayed(new RunnableC8059l0(uploadAttachment), 500L);
                return;
            }
            return;
        }
        String file_path = uploadAttachment.getAttachment().getAtt_video().getFile_path();
        long fileLength = uploadAttachment.getAttachment().getAtt_video().getFileLength();
        if (!C26117w.m106867s(file_path)) {
            fileLength = C39277c.m159847b(fragmentActivity, Uri.parse(file_path), 540, fileLength);
        }
        if (fileLength <= C28841g.f108548g) {
            m30909y1(uploadAttachment.getAttachment(), fragmentActivity);
            Handler handler2 = this.f26165b1;
            if (handler2 != null) {
                handler2.postDelayed(new RunnableC8057k0(uploadAttachment), 500L);
                return;
            }
            return;
        }
        String str = "正在使用非WiFi环境，将消耗" + m30851i0(fileLength) + "流量，是否继续";
        DialogC12073b dialogC12073b = new DialogC12073b(fragmentActivity);
        dialogC12073b.setCanceledOnTouchOutside(false);
        dialogC12073b.m46576p(str).m46566A(fragmentActivity.getString(C8279R.string.lib_attachment_continuation), new DialogInterfaceOnClickListenerC8055j0(uploadAttachment, fragmentActivity)).m46582v(fragmentActivity.getString(R.string.cancel), new DialogInterfaceOnClickListenerC8053i0()).show();
    }

    /* renamed from: u2 */
    public void m30896u2(int i11, String str, String str2) {
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30029O(i11, str, str2);
        }
    }

    /* renamed from: u3 */
    public void m30897u3(ArrayList<Attachment> arrayList) {
        this.f26173f = arrayList;
    }

    /* renamed from: v0 */
    public String m30898v0() {
        return this.f26148T;
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: v1 */
    public void mo29650v1(UploadAttachment uploadAttachment) {
        if (this.f26160a == null || !C26117w.m106852d(uploadAttachment.getId(), this.f26160a.getId())) {
            return;
        }
        long fileLength = uploadAttachment.getAttachment().getAtt_video() != null ? uploadAttachment.getAttachment().getAtt_video().getFileLength() : uploadAttachment.getAttachment().getAtt_voice() != null ? uploadAttachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        if (fileLength == 0) {
            fileLength = 1;
        }
        mo29602l0(uploadAttachment, 0, (int) fileLength);
    }

    /* renamed from: v2 */
    public void m30899v2() {
        MediatorLiveData<Boolean> mediatorLiveData;
        if (this.f26197u || (mediatorLiveData = this.f26172e1) == null) {
            return;
        }
        mediatorLiveData.postValue(Boolean.TRUE);
    }

    /* renamed from: v3 */
    public void m30900v3(ArrayList<ForwardPictureInfo> arrayList) {
        this.f26171e = arrayList;
    }

    /* renamed from: w0 */
    public String m30901w0() {
        return this.f26175g;
    }

    /* renamed from: w2 */
    public void m30903w2(String str) {
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30030T(str);
        }
    }

    /* renamed from: w3 */
    public void m30904w3(int[] iArr) {
        this.f26192p = iArr;
    }

    /* renamed from: x0 */
    public String m30905x0() {
        return this.f26181j;
    }

    /* renamed from: x3 */
    public void m30907x3(C7694k c7694k) {
        this.f26169d = c7694k;
        if (c7694k != null) {
            c7694k.m29276k(this);
        }
    }

    /* renamed from: y0 */
    public String m30908y0() {
        return this.f26144P0;
    }

    /* renamed from: y1 */
    public void m30909y1(Attachment attachment, FragmentActivity fragmentActivity) {
        if (this.f26199w != C10883e.f36860i0) {
            m30912z1(attachment, false);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        m30779S(arrayList, null, fragmentActivity);
    }

    /* renamed from: y3 */
    public void m30910y3(Note note) {
        this.f26155X0 = note;
    }

    /* renamed from: z0 */
    public EditorData m30911z0() {
        return this.f26160a;
    }

    /* renamed from: z1 */
    public void m30912z1(Attachment attachment, boolean z11) {
        if (attachment != null) {
            this.f26169d.m29274i(attachment);
            this.f26162a1.m30599p1(attachment, z11);
        }
        m30717E2();
    }

    /* renamed from: z2 */
    public void m30913z2(Attachment attachment) {
        Handler handler;
        if (attachment == null || (handler = this.f26165b1) == null) {
            return;
        }
        handler.post(new RunnableC8073s0(attachment));
    }

    /* renamed from: z3 */
    public void m30914z3(NoteBook noteBook, LifecycleOwner lifecycleOwner) {
        this.f26161a0 = noteBook;
        m30829c4(noteBook, lifecycleOwner);
    }

    public NewCommonHtmlEditorViewModel(@NonNull Application application) {
        super(application);
        this.f26166c = false;
        this.f26171e = null;
        this.f26173f = null;
        this.f26179i = null;
        this.f26196t = -1;
        this.f26197u = false;
        this.f26201y = true;
        this.f26128B = "";
        this.f26137J = true;
        this.f26140M = false;
        this.f26141N = new ArrayList<>();
        this.f26143P = true;
        this.f26154X = 0L;
        this.f26153W0 = "";
        this.f26159Z0 = 0;
        this.f26168c1 = true;
        this.f26170d1 = new MediatorLiveData<>();
        this.f26172e1 = new MediatorLiveData<>();
        this.f26174f1 = new MediatorLiveData<>();
        this.f26176g1 = new MediatorLiveData<>();
        this.f26178h1 = new MediatorLiveData<>();
        this.f26180i1 = new MediatorLiveData<>();
        this.f26182j1 = new MediatorLiveData<>();
        this.f26184k1 = new NetworkHelper.InterfaceC8035a() { // from class: com.chaoxing.libhtmleditor.viewmodel.b
            @Override // com.chaoxing.libhtmleditor.utils.NetworkHelper.InterfaceC8035a
            /* renamed from: a */
            public final void mo30656a(int i11) {
                NewCommonHtmlEditorViewModel.m30667b(this.f26287a, i11);
            }
        };
        this.f26186l1 = new C8043d0();
        this.f26188m1 = new C8045e0();
        this.f26190n1 = -1;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("H:mm:ss");
        this.f26195s = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N3 */
    public void m30662N3(EditorData editorData) {
        String title = editorData.getTitle();
        if (!C26117w.m106867s(title)) {
            this.f26162a1.m30613s3(title);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X2 */
    public void m30665X2(EditorData editorData, ValueCallback<String> valueCallback) {
        String content;
        if (!C26117w.m106865q(editorData.getContent())) {
            content = editorData.getContent();
        } else {
            content = "";
        }
        if (!C26117w.m106867s(content)) {
            this.f26162a1.m30615t1(content);
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m30666a(NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel, List list, String str, FragmentActivity fragmentActivity, String str2) {
        int size;
        newCommonHtmlEditorViewModel.getClass();
        if (C26117w.m106867s(str2)) {
            return;
        }
        ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str2, newCommonHtmlEditorViewModel.new C8063n0().m2969g());
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            AlbumItem albumItem = (AlbumItem) it.next();
            if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                arrayList2.add(albumItem);
            } else {
                if (size + i11 < f26125q1) {
                    arrayList2.add(albumItem);
                }
                i11++;
            }
        }
        if (size + i11 > f26125q1) {
            MediatorLiveData<String> mediatorLiveData = newCommonHtmlEditorViewModel.f26174f1;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(newCommonHtmlEditorViewModel.getApplication().getString(C7662R.string.choose_pic_max_count_tip));
            }
            newCommonHtmlEditorViewModel.m30747L(arrayList2, false, str, fragmentActivity);
            return;
        }
        newCommonHtmlEditorViewModel.m30747L(arrayList2, false, str, fragmentActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x2 */
    public NoteImage m30692x2(AlbumItem albumItem) {
        Uri uriFromFile;
        String strM91531f;
        String mediaPath = albumItem.getMediaPath();
        if (!C26117w.m106867s(mediaPath)) {
            File file = new File(mediaPath);
            if (file.exists()) {
                uriFromFile = Uri.fromFile(file);
            } else {
                uriFromFile = Uri.parse(mediaPath);
            }
            UriFile uriFileMo22838a = UriFile.factory().mo22838a(getApplication(), uriFromFile);
            if (uriFileMo22838a == null) {
                return null;
            }
            if (albumItem.isUploadOriginal() || uriFileMo22838a.length() < 204800) {
                strM91531f = C22800w.m91531f(getApplication(), uriFileMo22838a);
            } else {
                strM91531f = C22800w.m91527b(getApplication(), uriFileMo22838a);
            }
            if (C33960f.m137139o(strM91531f)) {
                NoteImage noteImageM163669p = C40302u.m163653k(getApplication()).m163669p(strM91531f);
                File file2 = new File(Uri.parse(strM91531f).toString());
                if (noteImageM163669p == null) {
                    noteImageM163669p = new NoteImage();
                    noteImageM163669p.setCode(UUID.randomUUID().toString());
                    noteImageM163669p.setLocalPath(strM91531f);
                    C40302u.m163653k(getApplication()).m163676y(noteImageM163669p);
                }
                if ((noteImageM163669p.getWidth() == 0 || noteImageM163669p.getHeight() == 0) && file2.isFile()) {
                    int[] iArrM91549n = C22802x.m91549n(strM91531f);
                    noteImageM163669p.setWidth(iArrM91549n[0]);
                    noteImageM163669p.setHeight(iArrM91549n[1]);
                    C40302u.m163653k(getApplication()).m163676y(noteImageM163669p);
                }
                return noteImageM163669p;
            }
        } else if (C33960f.m137139o(albumItem.getMediaUrl())) {
            NoteImage noteImageM163671r = C40302u.m163653k(getApplication()).m163671r(albumItem.getMediaUrl());
            if (noteImageM163671r == null) {
                NoteImage noteImage = new NoteImage();
                noteImage.setCode(UUID.randomUUID().toString());
                noteImage.setImgUrl(albumItem.getMediaUrl());
                noteImage.setWidth(albumItem.getWidth());
                noteImage.setHeight(albumItem.getHeight());
                C40302u.m163653k(getApplication()).m163676y(noteImage);
                return noteImage;
            }
            return noteImageM163671r;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y2 */
    public UploadAttachment m30694y2(AlbumItem albumItem) {
        Uri uriFromFile;
        String mediaPath = albumItem.getMediaPath();
        if (C26117w.m106867s(mediaPath)) {
            return null;
        }
        File file = new File(mediaPath);
        if (file.exists()) {
            uriFromFile = Uri.fromFile(file);
        } else {
            uriFromFile = Uri.parse(mediaPath);
        }
        UriFile uriFileMo22838a = UriFile.factory().mo22838a(getApplication(), uriFromFile);
        if (uriFileMo22838a == null) {
            return null;
        }
        return C39277c.m159848c(getApplication(), uriFileMo22838a, this.f26160a.getId(), C10883e.f36841Y);
    }

    /* renamed from: A2 */
    public void m30698A2(Activity activity) {
        if (C26119y.m106919e0(activity)) {
            return;
        }
        if (this.f26164b0 == null) {
            this.f26164b0 = new NetworkHelper(activity);
        }
        this.f26164b0.m30654d(this.f26184k1);
        this.f26164b0.m30653c();
    }

    /* renamed from: C3 */
    public void m30708C3(FragmentActivity fragmentActivity, InterfaceC24110v interfaceC24110v) {
        C6335d.m22919d().mo22909i("insertAnnex", "---setOtherData---timemill=" + System.currentTimeMillis());
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30034Z();
        }
        if (this.f26168c1) {
            if (this.f26199w == C10883e.f36860i0 && C26117w.m106867s(this.f26160a.getTitle()) && C26117w.m106867s(this.f26160a.getContent())) {
                this.f26168c1 = false;
                this.f26162a1.m30605q3();
            }
            m30661L3();
            m30853i2();
            this.f26168c1 = false;
        }
        Handler handler = this.f26165b1;
        if (handler != null) {
            handler.postDelayed(new RunnableC8084y(fragmentActivity), 300L);
            this.f26165b1.postDelayed(new RunnableC8085z(fragmentActivity), 200L);
        }
        if (this.f26145Q) {
            C7693j.m29267a().m29269c(this);
        }
        if (interfaceC24110v != null) {
            interfaceC24110v.mo30046a();
        }
        if (this.f26162a1 != null && this.f26199w == C10883e.f36854f0) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (!C26117w.m106867s(puid)) {
                this.f26162a1.m30568h2(this.f26189n, puid);
            }
        }
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null && this.f26143P) {
            c8019u1.m30572i2(this.f26160a.getId(), AccountManager.m97946E().m97969F().getPuid());
        }
        this.f26169d.m29275j(this.f26160a.getAttachmentList());
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: D6 */
    public void mo29468D6(NoteImage noteImage, String str) {
        if (!C26117w.m106867s(str) && !C26117w.m106867s(noteImage.getCode())) {
            C40496a.m164886b().mo31222a(new C8078v(noteImage, str)).mo31205b(new C8056k(str));
        }
    }

    /* renamed from: G */
    public final void m30723G(FragmentActivity fragmentActivity) {
        C6335d.m22919d().mo22909i("insertAnnex", "---addForward---timemill=" + System.currentTimeMillis());
        m30724G1(fragmentActivity);
        Attachment attachment = this.f26193q;
        if (attachment != null && attachment.getAttachmentType() == 26) {
            this.f26193q.getCid();
            this.f26162a1.m30599p1(this.f26193q, false);
            UploadAttachment uploadAttachmentM30793V = m30793V(this.f26193q);
            Handler handler = this.f26165b1;
            if (handler != null) {
                handler.postDelayed(new RunnableC8083x0(uploadAttachmentM30793V), 500L);
            }
        }
    }

    /* renamed from: G1 */
    public final void m30724G1(FragmentActivity fragmentActivity) {
        C8019u1 c8019u1;
        C8019u1 c8019u12;
        C6335d.m22919d().mo22909i("insertAnnex", "---insertIntentData---timemill=" + System.currentTimeMillis());
        if (!C26117w.m106867s(this.f26175g) && (c8019u12 = this.f26162a1) != null) {
            c8019u12.m30615t1(this.f26175g);
            this.f26175g = null;
        }
        if (!C26117w.m106867s(this.f26177h) && (c8019u1 = this.f26162a1) != null) {
            c8019u1.m30613s3(this.f26177h);
            this.f26177h = null;
        }
        ArrayList<ForwardPictureInfo> arrayList = this.f26171e;
        if (arrayList != null && !arrayList.isEmpty()) {
            m30732I(this.f26149U, fragmentActivity);
            Handler handler = this.f26165b1;
            if (handler != null) {
                handler.postDelayed(new RunnableC8036a(fragmentActivity), 500L);
                return;
            }
            return;
        }
        m30727H(fragmentActivity);
    }

    /* renamed from: G2 */
    public void m30725G2(EditorData editorData) {
        this.f26160a = (EditorData) C22765e0.m91329a(editorData);
        f26124p1 = editorData.getId();
        this.f26131D = false;
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            c8019u1.m30533Y2();
        }
    }

    /* renamed from: H */
    public void m30727H(FragmentActivity fragmentActivity) {
        C6335d.m22919d().mo22909i("insertAnnex", "---addForwardAttachment---timemill=" + System.currentTimeMillis());
        ArrayList<Attachment> arrayList = this.f26173f;
        if (arrayList != null && !arrayList.isEmpty()) {
            C8019u1 c8019u1 = this.f26162a1;
            if (c8019u1 != null) {
                c8019u1.m30489O0(new C8054j(fragmentActivity));
                return;
            }
            return;
        }
        C8019u1 c8019u12 = this.f26162a1;
        if (c8019u12 != null) {
            c8019u12.m30489O0(new C8058l(fragmentActivity));
        }
    }

    /* renamed from: I1 */
    public final void m30734I1(List<Attachment> list, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1) {
        Iterator<Attachment> it = list.iterator();
        while (it.hasNext()) {
            this.f26162a1.m30599p1(it.next(), false);
            if (interfaceC7839b1 != null) {
                interfaceC7839b1.mo30047a();
            }
        }
        m30717E2();
    }

    /* renamed from: J */
    public void m30737J(boolean z11, List<AlbumItem> list, boolean z12, String str, FragmentActivity fragmentActivity) {
        C40496a.m164886b().mo31222a(new C8042d(list)).mo31205b(new C8040c(z12, fragmentActivity, str));
    }

    /* renamed from: N2 */
    public void m30759N2(String str, boolean z11) {
        if (!C26117w.m106867s(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("draftCid");
                jSONObject.optString("noteCid");
                String strOptString2 = jSONObject.optString("title");
                String strOptString3 = jSONObject.optString("content");
                jSONObject.optString("files_url");
                String strOptString4 = jSONObject.optString("attachment");
                String strOptString5 = jSONObject.optString("rtf_content");
                jSONObject.optInt("isRichText");
                jSONObject.optInt("isCooperate");
                jSONObject.optInt("notebookType");
                jSONObject.optString("notebookCid");
                String strOptString6 = jSONObject.optString("extension");
                int iOptInt = jSONObject.optInt(C17346r.f61989K);
                String strOptString7 = jSONObject.optString(C17346r.f61987I);
                String strOptString8 = jSONObject.optString("additionCoopResource");
                int iOptInt2 = jSONObject.optInt(C17346r.f61990L);
                this.f26160a.setTitle(strOptString2);
                this.f26160a.setContent(strOptString5);
                this.f26160a.setNoteContent(strOptString3);
                if (!C26117w.m106867s(strOptString4)) {
                    this.f26160a.setAttachmentListStr(strOptString4);
                    ArrayList<Attachment> attachmentList = this.f26160a.getAttachmentList();
                    if (attachmentList != null && !attachmentList.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<Attachment> it = attachmentList.iterator();
                        while (it.hasNext()) {
                            Attachment next = it.next();
                            String strMo63295g = C40307a.m163716j().mo63295g(next);
                            if (!C26117w.m106867s(strMo63295g)) {
                                jSONArray.put(strMo63295g);
                            }
                            if (next.getAtt_voice() != null && (!C26117w.m106867s(next.getAtt_voice().getObjectId2()) || !C26117w.m106867s(next.getAtt_voice().getObjectId()))) {
                                next.setName("");
                            } else if (next.getAtt_video() != null && !C26117w.m106867s(next.getAtt_video().getObjectId2())) {
                                next.setName("");
                            }
                        }
                        if (jSONArray.length() > 0) {
                            this.f26160a.setAttachTitles(jSONArray.toString());
                        }
                    }
                } else {
                    this.f26160a.setAttachmentListStr(null);
                    this.f26160a.setAttachTitles("");
                }
                NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
                if (interfaceC7836a1 != null) {
                    interfaceC7836a1.mo30037b(this.f26160a, z11, 2, strOptString7, strOptString8, iOptInt, iOptInt2, strOptString6, strOptString);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: O */
    public long m30760O(List<AlbumItem> list, int i11) {
        long jM5384c = 0;
        for (AlbumItem albumItem : list) {
            if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                try {
                    jM5384c += C3168a.m5384c(getApplication(), Uri.parse(albumItem.getMediaPath()), i11);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        return jM5384c;
    }

    /* renamed from: R0 */
    public void m30775R0(FragmentActivity fragmentActivity) {
        C40307a.m163722p().mo63336e(fragmentActivity, 1080, this.f26160a.getId(), 1, new C8079v0());
    }

    /* renamed from: W0 */
    public final void m30799W0(String str, FragmentActivity fragmentActivity) {
        if (C26117w.m106867s(str)) {
            return;
        }
        C7692i.m29265a(fragmentActivity, str, new C8048g());
    }

    /* renamed from: W3 */
    public String m30802W3(long j11) {
        if (j11 >= 3600000) {
            this.f26195s.applyPattern("H:mm:ss");
            return this.f26195s.format(Long.valueOf(j11));
        }
        this.f26195s.applyPattern("mm:ss");
        return this.f26195s.format(Long.valueOf(j11));
    }

    /* renamed from: a0 */
    public void m30815a0(String str, @NonNull LifecycleOwner lifecycleOwner) {
        String cid;
        String resultData;
        C6335d.m22919d().m23008u().mo22909i("console", "-----createNewNote----cid=" + str);
        if (this.f26167c0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cid", str);
                jSONObject.put(C14138b0.f48542x, true);
                jSONObject.put("isCreator", C26117w.m106852d(this.f26144P0, AccountManager.m97946E().m97969F().getPuid()));
                Note note = this.f26155X0;
                if (note != null && !C26117w.m106867s(note.getAdditionCoopResource())) {
                    jSONObject.put("additionCoopResource", this.f26155X0.getAdditionCoopResource());
                }
                jSONObject.put("createrPuid", this.f26144P0);
                C8019u1 c8019u1 = this.f26162a1;
                if (C26117w.m106867s(this.f26160a.getResultData())) {
                    resultData = "{}";
                } else {
                    resultData = this.f26160a.getResultData();
                }
                c8019u1.m30602q0(resultData, jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
            if (interfaceC7836a1 != null) {
                interfaceC7836a1.mo30041e0();
                return;
            }
            return;
        }
        String str2 = C2986a.f3177c + "apis/note_note/createNote?cid=" + str;
        HashMap map = new HashMap();
        map.put("_t", System.currentTimeMillis() + "");
        map.put("attachment", "");
        map.put("content", "");
        map.put("extension", "{\"cooperateVersion\":1}");
        map.put("files_url", "");
        map.put("isCooperate", "1");
        map.put("isRichText", "1");
        NoteBook noteBook = this.f26161a0;
        if (noteBook == null) {
            cid = "root";
        } else {
            cid = noteBook.getCid();
        }
        map.put("notebookCid", cid);
        map.put("rtf_content", "");
        map.put("title", "无标题笔记");
        map.put("puid", this.f26144P0);
        C38979a.m158959d().m158961b(str2, map).observe(lifecycleOwner, new C8049g0(str, lifecycleOwner));
    }

    /* renamed from: b0 */
    public void m30820b0(String str, boolean z11) {
        String resultData;
        int i11;
        C6335d.m22919d().m23008u().mo22909i("console", "-----createNoteDraft----");
        if ((!this.f26131D || C26117w.m106867s(this.f26160a.getResultData())) && this.f26167c0) {
            resultData = this.f26160a.getResultData();
        } else {
            resultData = this.f26160a.getResultData();
        }
        C8019u1 c8019u1 = this.f26162a1;
        if (c8019u1 != null) {
            if (this.f26167c0) {
                i11 = 2;
            } else {
                i11 = 1;
            }
            c8019u1.m30583l1(str, resultData, i11);
        }
        EditorData editorData = this.f26160a;
        if (editorData != null) {
            m30846g3(editorData);
        }
        NewCommonHtmlEditorFragment.InterfaceC7836a1 interfaceC7836a1 = this.f26163b;
        if (interfaceC7836a1 != null) {
            interfaceC7836a1.mo30041e0();
        }
    }

    /* renamed from: b2 */
    public final void m30822b2(ArrayList<Attachment> arrayList, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, FragmentActivity fragmentActivity) {
        C40307a.m163711e().mo63261j(fragmentActivity, new C8069q0(arrayList, interfaceC7839b1, fragmentActivity));
    }

    /* renamed from: c0 */
    public void m30825c0(int i11, boolean z11) {
        C7695l c7695lM29279c = C7695l.m29279c(getApplication());
        EditingItemStatus editingItemStatusM29283e = c7695lM29279c.m29283e();
        if (editingItemStatusM29283e == null) {
            this.f26162a1.m30622v0();
            return;
        }
        if (i11 == C7662R.string.note_richtext_bold) {
            this.f26162a1.m30521V2();
        } else if (i11 == C7662R.string.note_richtext_underline) {
            this.f26162a1.m30617t3();
        } else if (i11 == C7662R.string.note_richtext_italic) {
            this.f26162a1.m30577j3();
        } else if (i11 == C7662R.string.note_richtext_line_middleline) {
            this.f26162a1.m30601p3();
        } else if (i11 == C7662R.string.note_richtext_highlight) {
            this.f26162a1.m30573i3(!editingItemStatusM29283e.isHighlight());
        } else if (i11 == C7662R.string.note_richtext_checkbox) {
            this.f26162a1.m30638z0("cxeditor.todo()");
        } else if (i11 == C7662R.string.note_richtext_toleft) {
            c7695lM29279c.m29291m(0);
            this.f26162a1.m30638z0("cxeditor.setJustifyLeft()");
        } else if (i11 == C7662R.string.note_richtext_middle) {
            c7695lM29279c.m29291m(1);
            this.f26162a1.m30638z0("cxeditor.setJustifyCenter()");
        } else if (i11 == C7662R.string.note_richtext_toright) {
            c7695lM29279c.m29291m(2);
            this.f26162a1.m30638z0("cxeditor.setJustifyRight()");
        } else if (i11 == C7662R.string.note_richtext_line_toright) {
            this.f26162a1.m30638z0("cxeditor.setIndent()");
        } else if (i11 == C7662R.string.note_richtext_line_toleft) {
            this.f26162a1.m30638z0("cxeditor.setOutdent()");
        } else if (i11 == C7662R.string.note_richtext_font_a1) {
            this.f26162a1.m30561f3(0);
        } else if (i11 == C7662R.string.note_richtext_font_a2) {
            this.f26162a1.m30561f3(1);
        } else if (i11 == C7662R.string.note_richtext_font_a3) {
            this.f26162a1.m30561f3(2);
        } else if (i11 == C7662R.string.note_richtext_font_a4) {
            this.f26162a1.m30561f3(3);
        } else if (i11 == C7662R.string.note_richtext_font_a5) {
            this.f26162a1.m30561f3(4);
        } else if (i11 == C7662R.string.note_richtext_title_h1) {
            if (editingItemStatusM29283e.getTitleSize() == 1) {
                this.f26162a1.m30565g3(0);
            } else {
                this.f26162a1.m30565g3(1);
            }
        } else if (i11 == C7662R.string.note_richtext_title_h2) {
            if (editingItemStatusM29283e.getTitleSize() == 2) {
                this.f26162a1.m30565g3(0);
            } else {
                this.f26162a1.m30565g3(2);
            }
        } else if (i11 == C7662R.string.note_richtext_title_h3) {
            if (editingItemStatusM29283e.getTitleSize() == 3) {
                this.f26162a1.m30565g3(0);
            } else {
                this.f26162a1.m30565g3(3);
            }
        } else if (i11 == C7662R.string.note_richtext_title_h4) {
            if (editingItemStatusM29283e.getTitleSize() == 4) {
                this.f26162a1.m30565g3(0);
            } else {
                this.f26162a1.m30565g3(4);
            }
        } else if (i11 == C7662R.string.note_richtext_red) {
            c7695lM29279c.m29294p(1);
            this.f26162a1.m30609r3(1);
        } else if (i11 == C7662R.string.note_richtext_yellow) {
            c7695lM29279c.m29294p(2);
            this.f26162a1.m30609r3(2);
        } else if (i11 == C7662R.string.note_richtext_green) {
            c7695lM29279c.m29294p(3);
            this.f26162a1.m30609r3(3);
        } else if (i11 == C7662R.string.note_richtext_purple) {
            c7695lM29279c.m29294p(4);
            this.f26162a1.m30609r3(4);
        } else if (i11 == C7662R.string.note_richtext_gray) {
            c7695lM29279c.m29294p(5);
            this.f26162a1.m30609r3(5);
        } else if (i11 == C7662R.string.note_richtext_black) {
            c7695lM29279c.m29294p(0);
            this.f26162a1.m30609r3(0);
        } else if (i11 == C7662R.string.note_richtext_redo) {
            this.f26162a1.m30628w2();
        } else if (i11 == C7662R.string.note_richtext_undo) {
            this.f26162a1.m30440B3();
        } else if (i11 == C7662R.string.note_richtext_no_order) {
            m30879p2(true);
        }
        if (z11 && !C26117w.m106867s(null)) {
            this.f26162a1.m30638z0(null);
        }
    }

    /* renamed from: d4 */
    public void m30834d4() {
        C8019u1 c8019u1;
        if (C40307a.m163728v().mo63169c()) {
            String str = this.f26179i;
            if (str != null) {
                C8019u1 c8019u12 = this.f26162a1;
                if (c8019u12 != null) {
                    c8019u12.m30578k0(str);
                    this.f26162a1.m30534Z(this.f26179i);
                }
                this.f26179i = null;
                return;
            }
            return;
        }
        Attachment attachmentMo63168b = C40307a.m163728v().mo63168b();
        if (attachmentMo63168b == null) {
            return;
        }
        String cid = attachmentMo63168b.getCid();
        if (C40307a.m163728v().mo63173g(attachmentMo63168b) == 1) {
            if (!C26117w.m106867s(this.f26179i) && !C26117w.m106852d(this.f26179i, cid) && (c8019u1 = this.f26162a1) != null) {
                c8019u1.m30578k0(this.f26179i);
                this.f26162a1.m30534Z(this.f26179i);
            }
            C8019u1 c8019u13 = this.f26162a1;
            if (c8019u13 != null) {
                c8019u13.m30596o2(cid);
            }
            this.f26179i = cid;
            return;
        }
        C8019u1 c8019u14 = this.f26162a1;
        if (c8019u14 != null) {
            c8019u14.m30578k0(cid);
            this.f26162a1.m30534Z(cid);
        }
        this.f26179i = null;
    }

    @Override // com.chaoxing.libhtmleditor.manager.C7694k.a
    /* renamed from: e8 */
    public void mo29277e8(String str, LiveStatus liveStatus) {
        String strM107913D;
        try {
            strM107913D = C41243d.m166798a().m107913D(liveStatus);
        } catch (Exception e11) {
            e11.printStackTrace();
            strM107913D = "";
        }
        if (!C26117w.m106867s(strM107913D)) {
            this.f26162a1.m30480L3(str, strM107913D);
        }
    }

    /* renamed from: g2 */
    public void m30845g2() {
        C40307a.m163711e().mo63254c(this);
        C40307a.m163711e().mo63265n(this);
        C40307a.m163719m().mo63321a(null);
        C40307a.m163719m().release();
        C40307a.m163728v().mo63172f(this.f26188m1);
        C40307a.m163728v().mo63171e(this.f26186l1);
        f26124p1 = null;
        this.f26169d.mo29272c();
        this.f26169d.m29276k(null);
        if (this.f26145Q) {
            C7693j.m29267a().m29269c(null);
        }
    }

    /* renamed from: j0 */
    public final void m30855j0(List<Attachment> list, List<Attachment> list2, NewCommonHtmlEditorFragment.InterfaceC7839b1 interfaceC7839b1, FragmentActivity fragmentActivity) {
        String str;
        String str2;
        if (!list.isEmpty()) {
            String strM107913D = C41243d.m166798a().m107913D(C40307a.m163711e().mo63253b(list));
            HashMap map = new HashMap();
            if (C26117w.m106867s(this.f26181j)) {
                str = "";
            } else {
                str = this.f26181j;
            }
            map.put("courseId", str);
            if (C26117w.m106867s(this.f26189n)) {
                str2 = "";
            } else {
                str2 = this.f26189n;
            }
            map.put("classId", str2);
            map.put("pptData", strM107913D);
            map.put("fid", AccountManager.m97946E().m97969F().getFid());
            map.put("parentFolderId", this.f26191o + "");
            map.put("isTeachingCalendar", "1");
            map.put("hiddenTeachPlan", "1");
            C38979a.m158959d().m158962c(map).observe(fragmentActivity, new C8044e(list2, interfaceC7839b1));
            return;
        }
        m30734I1(list2, interfaceC7839b1);
    }

    /* renamed from: l2 */
    public void m30864l2(Intent intent, FragmentActivity fragmentActivity) {
        Bundle extras;
        C6335d.m22919d().mo22909i("insertAnnex", "---onNewIntent---timemill=" + System.currentTimeMillis());
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.f26175g = extras.getString("content", null);
            this.f26177h = extras.getString(NewCommonHtmlEditorFragment.f25584f2, null);
            this.f26149U = extras.getString("ocr_text", null);
            this.f26146R = extras.getString("other", null);
            this.f26173f = extras.getParcelableArrayList("listAttachment");
            this.f26171e = extras.getParcelableArrayList("pictureList");
            if (this.f26162a1 != null) {
                m30724G1(fragmentActivity);
            }
        }
    }

    /* renamed from: x1 */
    public void m30906x1(LifecycleOwner lifecycleOwner) {
        C40307a.m163711e().mo63264m(this);
        C40307a.m163711e().mo63272u(this);
        C40307a.m163728v().mo63178l(this.f26188m1);
        C40307a.m163719m().mo63321a(this);
        this.f26188m1.onChanged();
        C40307a.m163728v().mo63170d(lifecycleOwner, this.f26186l1);
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: Z1 */
    public void mo29557Z1(NoteImage noteImage) {
    }

    /* renamed from: i2 */
    public void m30853i2() {
    }
}
