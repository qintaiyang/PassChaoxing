package com.chaoxing.mobile.notify;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import bw.C3030c;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.library.async.job.C8144o;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupImage;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.notify.C19066f;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.NoticeDraft;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.bean.NoticeRemindInfo;
import com.chaoxing.mobile.notify.bean.TListDraft;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.rklive.C21760v1;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelDataInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import hk.C33654c;
import hk.C33658g;
import hk.C33668q;
import ie.C33960f;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ne.InterfaceC37924t;
import org.android.agoo.message.MessageService;
import org.apache.http.entity.mime.content.ByteArrayBody;
import org.apache.http.entity.mime.content.ContentBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p658ik.C33980b;
import p688jk.C35159e;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.notify.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19066f {

    /* renamed from: j */
    public static final String f69663j = "NoticeDraftManager";

    /* renamed from: k */
    public static C19066f f69664k = null;

    /* renamed from: l */
    public static final String f69665l = "notice_draft_last_update_time_";

    /* renamed from: m */
    public static final int f69666m = 65535;

    /* renamed from: n */
    public static final int f69667n = 1920;

    /* renamed from: o */
    public static final String f69668o = "notice_draft_tag_time_";

    /* renamed from: a */
    public Context f69669a;

    /* renamed from: b */
    public C33658g f69670b;

    /* renamed from: c */
    public List<String> f69671c = new ArrayList();

    /* renamed from: d */
    public boolean f69672d = false;

    /* renamed from: e */
    public boolean f69673e = false;

    /* renamed from: f */
    public Handler f69674f = new Handler();

    /* renamed from: g */
    public boolean f69675g = false;

    /* renamed from: h */
    public String f69676h = "";

    /* renamed from: i */
    public v f69677i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$a */
    public class a implements Observer<C32518b<TData<TListDraft>>> {

        /* renamed from: a */
        public final /* synthetic */ long f69678a;

        /* renamed from: b */
        public final /* synthetic */ String f69679b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.f$a$a, reason: collision with other inner class name */
        public class C42118a implements InterfaceC40499d<Integer> {
            public C42118a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Integer lastPage) {
                EventBus eventBus = EventBus.getDefault();
                boolean z11 = true;
                if (lastPage.intValue() == 1) {
                    z11 = false;
                }
                eventBus.post(new C33980b(z11));
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
                C6335d.m22919d().m23008u().mo22908e(C19066f.f69663j, "syncNoticeDraft error", throwable);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.f$a$b */
        public class b implements InterfaceC40498c<Integer> {

            /* renamed from: a */
            public final /* synthetic */ TData f69682a;

            public b(final TData val$tDataList) {
                this.f69682a = val$tDataList;
            }

            /* renamed from: a */
            public Integer m75032a() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                Integer numValueOf = Integer.valueOf(C19066f.this.m75014a(this.f69682a, aVar.f69678a, aVar.f69679b));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return numValueOf;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Integer doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Integer numM75032a = m75032a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return numM75032a;
            }
        }

        public a(final long val$finalUpdateTime, final String val$puid) {
            this.f69678a = val$finalUpdateTime;
            this.f69679b = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<TListDraft>> response) {
            if (response.m132376g()) {
                TData<TListDraft> tData = response.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    C40496a.m164886b().mo31222a(new b(tData)).mo31204a((LifecycleOwner) C19066f.this.f69669a, new C42118a());
                }
                C19066f.this.f69672d = false;
                return;
            }
            if (response.m132373d()) {
                C19066f.this.f69672d = false;
                EventBus.getDefault().postSticky(new C33980b(false));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.f$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$noticeInfo1;

        public b(final NoticeInfo val$noticeInfo1) {
            this.val$noticeInfo1 = val$noticeInfo1;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C19066f.this.m75017c0(this.val$noticeInfo1.getUu_id());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.f$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$noticeInfo1;

        public c(final NoticeInfo val$noticeInfo1) {
            this.val$noticeInfo1 = val$noticeInfo1;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C19066f.this.m75017c0(this.val$noticeInfo1.getUu_id());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.f$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$noticeInfo1;

        public d(final NoticeInfo val$noticeInfo1) {
            this.val$noticeInfo1 = val$noticeInfo1;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C19066f.this.m75017c0(this.val$noticeInfo1.getUu_id());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$e */
    public class e implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f69684a;

        public e(final NoticeInfo val$noticeInfo) {
            this.f69684a = val$noticeInfo;
        }

        /* renamed from: a */
        public static /* synthetic */ Object m75033a(e eVar, NoticeInfo noticeInfo) throws InterruptedException {
            C19066f.this.f69670b.m136079u(noticeInfo.getUu_id());
            return null;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> response) {
            if (response.m132376g()) {
                TData<String> tData = response.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    C8144o c8144oM164886b = C40496a.m164886b();
                    final NoticeInfo noticeInfo = this.f69684a;
                    c8144oM164886b.mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.notify.g
                        @Override // p985ud.InterfaceC40498c
                        public final Object doInBackground() {
                            return C19066f.e.m75033a(this.f69715a, noticeInfo);
                        }
                    }).execute();
                }
                C19066f.this.f69673e = false;
                if (!C19066f.this.f69671c.isEmpty()) {
                    C19066f.this.m75017c0((String) C19066f.this.f69671c.remove(0));
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                C19066f.this.f69673e = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$f */
    public class f implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f69686a;

        public f(final Observer val$observer) {
            this.f69686a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> response) {
            Observer observer = this.f69686a;
            if (observer != null) {
                observer.onChanged(response);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$g */
    public class g implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f69688a;

        /* renamed from: b */
        public final /* synthetic */ String f69689b;

        /* renamed from: c */
        public final /* synthetic */ String f69690c;

        /* renamed from: d */
        public final /* synthetic */ String f69691d;

        public g(final NoticeInfo val$noticeInfo, final String val$files_url, final String val$attachment_json, final String val$rtf_content) {
            this.f69688a = val$noticeInfo;
            this.f69689b = val$files_url;
            this.f69690c = val$attachment_json;
            this.f69691d = val$rtf_content;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> response) {
            if (C19066f.this.f69677i != null) {
                C19066f.this.f69677i.mo75044a(response, this.f69688a, this.f69689b, this.f69690c, this.f69691d);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$h */
    public class h extends C2815a<NoticeInfo> {
        public h() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$i */
    public class i extends C2815a<List<TopicImage>> {
        public i() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$j */
    public class j extends C2815a<ExtendParam> {
        public j() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$k */
    public class k implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f69696a;

        public k(final InterfaceC40499d val$callback) {
            this.f69696a = val$callback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (this.f69696a != null) {
                C6335d.m22919d().m23008u().mo22909i(C19066f.f69663j, "uploadNoticeImage onComplete aBoolean---" + aBoolean);
                this.f69696a.onComplete(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (this.f69696a != null) {
                C6335d.m22919d().m23008u().mo22909i(C19066f.f69663j, "uploadNoticeImage onError---");
                this.f69696a.onComplete(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.f$l */
    public class l implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f69698a;

        public l(final NoticeInfo val$noticeInfo) {
            this.f69698a = val$noticeInfo;
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x00b9 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0065 A[SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean m75038a() {
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentItems contentItems = new ContentItems(C19066f.this.f69669a);
            contentItems.setContentText(this.f69698a.getRtf_content());
            ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
            if (noteImages.isEmpty()) {
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            boolean z11 = true;
            if (this.f69698a.getDelete() != 1) {
                ArrayList arrayList = new ArrayList();
                if (noteImages.size() > 0) {
                    for (NoteImage noteImage : noteImages) {
                        if (C26117w.m106867s(noteImage.getImgUrl())) {
                            arrayList.add(noteImage);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    Boolean bool2 = Boolean.TRUE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool2;
                }
                while (arrayList.size() > 0) {
                    NoteImage noteImage2 = (NoteImage) arrayList.remove(0);
                    if (!C26117w.m106867s(noteImage2.getLocalPath())) {
                        try {
                            file = new File(noteImage2.getLocalPath());
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        if (file.exists()) {
                            if (!noteImage2.isUploadOriginal() && file.length() > 204800) {
                                String strM91543h = C22802x.m91543h(noteImage2.getLocalPath());
                                if (!TextUtils.isEmpty(strM91543h)) {
                                    if (!new File(strM91543h).exists()) {
                                        z11 = false;
                                    } else {
                                        noteImage2.setLocalPath(strM91543h);
                                        if (!TextUtils.isEmpty(C22798v.m91501r(C19066f.this.f69669a, noteImage2, null))) {
                                        }
                                    }
                                }
                            } else if (!TextUtils.isEmpty(C22798v.m91501r(C19066f.this.f69669a, noteImage2, null))) {
                                z11 = false;
                            }
                        }
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM75038a = m75038a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM75038a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$m */
    public class m implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f69700a;

        public m(final Observer val$observer) {
            this.f69700a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> response) {
            Observer observer = this.f69700a;
            if (observer != null) {
                observer.onChanged(response);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.f$n */
    public class n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C19066f.this.m75012Y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$o */
    public class o extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public o() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$p */
    public class p extends C2815a<ArrayList<String>> {
        public p() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$q */
    public class q implements InterfaceC40499d<NoticeInfo> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f69704a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.f$q$a */
        public class a implements InterfaceC37924t {

            /* renamed from: a */
            public final /* synthetic */ UploadAttachment f69706a;

            public a(final UploadAttachment val$uploadAttachment) {
                this.f69706a = val$uploadAttachment;
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: n1 */
            public void mo29611n1(UploadAttachment attachment) {
                q qVar = q.this;
                C19066f.this.m75004P(qVar.f69704a, this.f69706a);
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: t1 */
            public void mo29639t1(UploadAttachment attachment) {
                q qVar = q.this;
                C19066f.this.m75003O(qVar.f69704a, this.f69706a);
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: e0 */
            public void mo29573e0(UploadAttachment attachment) {
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: v1 */
            public void mo29650v1(UploadAttachment attachment) {
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: l0 */
            public void mo29602l0(UploadAttachment attachment, int upload, int total) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.f$q$b */
        public class b implements InterfaceC37924t {

            /* renamed from: a */
            public final /* synthetic */ UploadAttachment f69708a;

            public b(final UploadAttachment val$uploadAttachment) {
                this.f69708a = val$uploadAttachment;
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: n1 */
            public void mo29611n1(UploadAttachment attachment) {
                q qVar = q.this;
                C19066f.this.m75002N(qVar.f69704a, this.f69708a);
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: t1 */
            public void mo29639t1(UploadAttachment attachment) {
                q qVar = q.this;
                C19066f.this.m75001M(qVar.f69704a, this.f69708a);
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: e0 */
            public void mo29573e0(UploadAttachment attachment) {
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: v1 */
            public void mo29650v1(UploadAttachment attachment) {
            }

            @Override // ne.InterfaceC37924t
            /* renamed from: l0 */
            public void mo29602l0(UploadAttachment attachment, int upload, int total) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.f$q$c */
        public class c implements InterfaceC40499d<Boolean> {
            public c() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Boolean aBoolean) {
                String string;
                if (aBoolean == null || !aBoolean.booleanValue()) {
                    if (!C19066f.this.f69671c.isEmpty()) {
                        C19066f.this.m75017c0((String) C19066f.this.f69671c.remove(0));
                    }
                    C19066f.this.f69673e = false;
                    C6335d.m22919d().m23008u().mo22911w(C19066f.f69663j, "uploadNoticeDraft return 6---");
                    return;
                }
                ContentItems contentItems = new ContentItems(C19066f.this.f69669a);
                contentItems.setContentText(q.this.f69704a.getRtf_content());
                ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
                String attachment = "";
                if (noteImages == null || noteImages.size() <= 0) {
                    string = "";
                } else {
                    JSONObject jSONObject = new JSONObject();
                    for (NoteImage noteImage : noteImages) {
                        if (!C26117w.m106867s(noteImage.getImgUrl())) {
                            try {
                                jSONObject.put(noteImage.getCode(), noteImage.getImgUrl());
                            } catch (JSONException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (!C26117w.m106867s(jSONObject.toString()) && jSONObject.toString().length() > 65535) {
                        C19066f.this.f69673e = false;
                        if (!C19066f.this.f69671c.isEmpty()) {
                            C19066f.this.m75017c0((String) C19066f.this.f69671c.remove(0));
                        }
                        C6335d.m22919d().m23008u().mo22911w(C19066f.f69663j, "uploadNoticeDraft return 7---");
                        return;
                    }
                    string = jSONObject.toString();
                }
                if (q.this.f69704a.getAttachment() != null) {
                    if (q.this.f69704a.getAttachment().length() > 65535) {
                        C19066f.this.f69673e = false;
                        if (!C19066f.this.f69671c.isEmpty()) {
                            C19066f.this.m75017c0((String) C19066f.this.f69671c.remove(0));
                        }
                        C6335d.m22919d().m23008u().mo22911w(C19066f.f69663j, "uploadNoticeDraft return 8---");
                        return;
                    }
                    attachment = q.this.f69704a.getAttachment();
                }
                String rtf_content = q.this.f69704a.getRtf_content();
                q qVar = q.this;
                C19066f.this.m75016b0(qVar.f69704a, string, attachment, rtf_content);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        public q(final NoticeInfo val$mNotice) {
            this.f69704a = val$mNotice;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoticeInfo noticeInfo) {
            boolean z11;
            if (noticeInfo == null) {
                C19066f.this.f69673e = false;
                if (!C19066f.this.f69671c.isEmpty()) {
                    C19066f.this.m75017c0((String) C19066f.this.f69671c.remove(0));
                }
                C6335d.m22919d().m23008u().mo22911w(C19066f.f69663j, "uploadNoticeDraft return 4---");
                return;
            }
            ArrayList<Attachment> list_attachment = this.f69704a.getList_attachment();
            if (list_attachment == null || list_attachment.isEmpty()) {
                z11 = false;
            } else {
                Iterator<Attachment> it = list_attachment.iterator();
                z11 = false;
                while (it.hasNext()) {
                    Attachment next = it.next();
                    if (next.getAttachmentType() == 26) {
                        if (next.getAtt_voice() == null || next.getAtt_voice().getStatus() != 2) {
                            if (!C26117w.m106867s(next.getAtt_voice().getObjectId2()) || C26117w.m106867s(next.getAtt_voice().getLocal_Path())) {
                                next.getAtt_voice().setLocal_Path(null);
                            } else {
                                UploadAttachment uploadAttachment = new UploadAttachment();
                                uploadAttachment.setAttachment(next);
                                uploadAttachment.setIsUploaded(0);
                                uploadAttachment.setAttachmentType(26);
                                C8700c4.m33018k(C19066f.this.f69669a).m33023h(uploadAttachment, new a(uploadAttachment));
                                z11 = true;
                            }
                        }
                    } else if (next.getAttachmentType() == 29 && (next.getAtt_video() == null || next.getAtt_video().getStatus() != 2)) {
                        if (!C26117w.m106867s(next.getAtt_video().getObjectId2()) || C26117w.m106867s(next.getAtt_video().getFile_path())) {
                            next.getAtt_video().setFile_path(null);
                        } else {
                            UploadAttachment uploadAttachment2 = new UploadAttachment();
                            uploadAttachment2.setAttachment(next);
                            uploadAttachment2.setIsUploaded(0);
                            uploadAttachment2.setAttachmentType(29);
                            C8780s3.m34062s(C19066f.this.f69669a).m34071n(new b(uploadAttachment2));
                            C8780s3.m34062s(C19066f.this.f69669a).m34069l(uploadAttachment2);
                            z11 = true;
                        }
                    }
                }
            }
            if (!z11) {
                C19066f.this.m75018d0(this.f69704a, new c());
                return;
            }
            C19066f.this.f69673e = false;
            if (!C19066f.this.f69671c.isEmpty()) {
                C19066f.this.m75017c0((String) C19066f.this.f69671c.remove(0));
            }
            C6335d.m22919d().m23008u().mo22911w(C19066f.f69663j, "uploadNoticeDraft return 5---");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22908e(C19066f.f69663j, "uploadNoticeDraft deleteData ---", throwable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.f$r */
    public class r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$mNotice;

        public r(final NoticeInfo val$mNotice) {
            this.val$mNotice = val$mNotice;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C19066f.this.m75026w(this.val$mNotice);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$s */
    public class s implements InterfaceC40499d<NoticeInfo> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f69711a;

        public s(final InterfaceC40499d val$callback) {
            this.f69711a = val$callback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoticeInfo info) {
            if (this.f69711a != null) {
                C6335d.m22919d().m23008u().mo22909i(C19066f.f69663j, "convertImage onComplete-");
                this.f69711a.onComplete(info);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (this.f69711a != null) {
                C6335d.m22919d().m23008u().mo22909i(C19066f.f69663j, "convertImage onError-");
                this.f69711a.onComplete(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.f$t */
    public class t implements InterfaceC40498c<NoticeInfo> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f69713a;

        public t(final NoticeInfo val$noticeInfo) {
            this.f69713a = val$noticeInfo;
        }

        /* renamed from: a */
        public NoticeInfo m75043a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106867s(this.f69713a.getRtf_content())) {
                NoticeInfo noticeInfo = this.f69713a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return noticeInfo;
            }
            String strM29099m = C7684a.m29093o(C19066f.this.f69669a).m29099m(this.f69713a.getRtf_content());
            if (C26117w.m106867s(strM29099m)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            this.f69713a.setRtf_content(strM29099m);
            NoticeInfo noticeInfo2 = this.f69713a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfo2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoticeInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeInfo noticeInfoM75043a = m75043a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfoM75043a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.f$u */
    public class u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$noticeInfo1;

        public u(final NoticeInfo val$noticeInfo1) {
            this.val$noticeInfo1 = val$noticeInfo1;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C19066f.this.m75017c0(this.val$noticeInfo1.getUu_id());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.f$v */
    public interface v {
        /* renamed from: a */
        void mo75044a(C32518b<TData<String>> response, NoticeInfo noticeInfo, String files_url, String attachment_json, String rtf_content);
    }

    /* renamed from: U */
    public static int m74975U(String path) {
        try {
            File file = new File(path);
            if (file.isFile() && file.exists()) {
                int attributeInt = new ExifInterface(path).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    return 180;
                }
                if (attributeInt == 6) {
                    return 90;
                }
                if (attributeInt == 8) {
                    return 270;
                }
            }
            return 0;
        } catch (IOException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: G */
    public final String m74995G(NoticeInfo noticeInfo) {
        JSONObject jSONObject;
        String str;
        String str2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ExtendParam extendParam;
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        try {
            String tag = noticeInfo.getTag();
            if (C26117w.m106867s(tag)) {
                str = "2";
                str2 = "send_wx_time";
            } else if (tag.startsWith("fyjxcourseId")) {
                str = "2";
                StringBuilder sb2 = new StringBuilder();
                str2 = "send_wx_time";
                sb2.append(tag.substring(12));
                sb2.append("");
                jSONObject4.put(C21760v1.f80264f, sb2.toString());
            } else {
                str = "2";
                str2 = "send_wx_time";
                if (tag.startsWith("courseId")) {
                    jSONObject4.put(C21760v1.f80264f, tag.substring(8) + "");
                }
            }
            if (!C26117w.m106867s(noticeInfo.getCourse_name())) {
                jSONObject4.put("course_name", noticeInfo.getCourse_name() + "");
            }
            jSONObject4.put("sendType", noticeInfo.getSendType() + "");
            if (!C26117w.m106867s(noticeInfo.getLetterMode())) {
                jSONObject5.put("letterMode", noticeInfo.getLetterMode() + "");
            }
            jSONObject5.put("allowComments", noticeInfo.getAllowComments() + "");
            NoticeRemindInfo noticeRemindInfo = (NoticeRemindInfo) C40262a.m163448a(noticeInfo.getRemindInfo(), NoticeRemindInfo.class);
            if (noticeRemindInfo != null) {
                try {
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("send_msg_email", noticeRemindInfo.getSend_msg_email() + "");
                    StringBuilder sb3 = new StringBuilder();
                    jSONObject = jSONObject4;
                    try {
                        sb3.append(noticeRemindInfo.getSend_email_time());
                        sb3.append("");
                        jSONObject7.put("send_email_time", sb3.toString());
                        jSONObject7.put("send_msg_sms", noticeRemindInfo.getSend_msg_sms() + "");
                        jSONObject7.put("send_msg_time", noticeRemindInfo.getSend_msg_time() + "");
                        jSONObject7.put("send_msg_voice", noticeRemindInfo.getSend_msg_voice() + "");
                        jSONObject7.put("send_voice_time", noticeRemindInfo.getSend_voice_time() + "");
                        jSONObject7.put("send_msg_app", noticeRemindInfo.getSend_msg_app() + "");
                        jSONObject7.put("send_app_time", noticeRemindInfo.getSend_app_time() + "");
                        jSONObject7.put("send_msg_wx", noticeRemindInfo.getSend_msg_wx() + "");
                        String str3 = str2;
                        jSONObject7.put(str3, noticeRemindInfo.getSend_wx_time() + "");
                        jSONObject.put("receiveNe", jSONObject7);
                        JSONObject jSONObject8 = new JSONObject();
                        jSONObject8.put("send_msg_email", noticeRemindInfo.getSend_msg_email_self() + "");
                        StringBuilder sb4 = new StringBuilder();
                        jSONObject2 = jSONObject5;
                        sb4.append(noticeRemindInfo.getSend_email_time_self());
                        sb4.append("");
                        jSONObject8.put("send_email_time", sb4.toString());
                        jSONObject8.put("send_msg_sms", noticeRemindInfo.getSend_msg_sms_self() + "");
                        jSONObject8.put("send_msg_time", noticeRemindInfo.getSend_msg_time_self() + "");
                        jSONObject8.put("send_msg_voice", noticeRemindInfo.getSend_msg_voice_self() + "");
                        jSONObject8.put("send_voice_time", noticeRemindInfo.getSend_voice_time_self() + "");
                        jSONObject8.put("send_msg_app", noticeRemindInfo.getSend_msg_app_self() + "");
                        jSONObject8.put("send_app_time", noticeRemindInfo.getSend_app_time_self() + "");
                        jSONObject8.put("send_msg_wx", noticeRemindInfo.getSend_msg_wx_self() + "");
                        jSONObject8.put(str3, noticeRemindInfo.getSend_wx_time_self() + "");
                        jSONObject.put("sendNe", jSONObject8);
                    } catch (JSONException e11) {
                        e = e11;
                        e.printStackTrace();
                        return jSONObject.toString();
                    }
                } catch (JSONException e12) {
                    e = e12;
                    jSONObject = jSONObject4;
                }
            } else {
                jSONObject = jSONObject4;
                jSONObject2 = jSONObject5;
            }
            if (noticeInfo.getSourceType() == 1000) {
                if (C26117w.m106852d("1", noticeInfo.getType_notice())) {
                    jSONObject.put("operType", "21");
                } else {
                    String str4 = str;
                    if (C26117w.m106852d(str4, noticeInfo.getType_notice())) {
                        jSONObject.put("operType", "22");
                    } else {
                        jSONObject.put("operType", str4);
                    }
                }
            } else if (noticeInfo.getSourceType() == 14) {
                if (C26117w.m106852d("1", noticeInfo.getType_notice())) {
                    jSONObject.put("operType", "13");
                } else {
                    jSONObject.put("operType", "12");
                    jSONObject.put("flag", "course_activity");
                    SelPersonInfo selPersonInfo = (SelPersonInfo) C40262a.m163448a(noticeInfo.getSelPersonInfo(), SelPersonInfo.class);
                    if (selPersonInfo != null && selPersonInfo.getSize() > 0) {
                        jSONObject.put("noticeTarget", C35159e.m139530c(selPersonInfo));
                    }
                }
            } else if (C26117w.m106852d("1", noticeInfo.getType_notice())) {
                jSONObject.put("operType", "13");
            } else {
                jSONObject.put("operType", "1");
            }
            try {
                if (!C26117w.m106867s(this.f69676h)) {
                    jSONObject.put("pcode", this.f69676h);
                }
                if (noticeInfo.getSendTime() > 0) {
                    jSONObject.put("sendTime", noticeInfo.getSendTime());
                }
                if (C26117w.m106867s(noticeInfo.getExtendParamStr()) || (extendParam = (ExtendParam) C40262a.m163449b(noticeInfo.getExtendParamStr(), new j().m2969g())) == null) {
                    jSONObject3 = jSONObject6;
                } else {
                    jSONObject3 = jSONObject6;
                    jSONObject3.put(NoticeSettingsActivity.f70937C0, extendParam.getShowRead() + "");
                    jSONObject3.put(NoticeSettingsActivity.f70942Y0, extendParam.getShowComments() + "");
                    jSONObject3.put("nonRecCanReadAttachment", extendParam.getNonRecCanReadAttachment() + "");
                    jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, extendParam.getVisible() + "");
                }
                jSONObject.put("noticeSubmeterExtend", jSONObject2);
                jSONObject.put("extendParams", jSONObject3);
            } catch (JSONException e13) {
                e = e13;
                e.printStackTrace();
                return jSONObject.toString();
            }
        } catch (JSONException e14) {
            e = e14;
            jSONObject = jSONObject4;
        }
        return jSONObject.toString();
    }

    /* renamed from: L */
    public final HashMap<String, String> m75000L(NoticeInfo noticeInfo, String files_url, String attachment_json, String rtf_content) {
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        if (!C26117w.m106867s(noticeInfo.getUu_id())) {
            map.put("uuid", noticeInfo.getUu_id() + "");
        }
        if (!C26117w.m106867s(noticeInfo.getIssuingId())) {
            map.put("issuingPuid", noticeInfo.getIssuingId() + "");
        }
        if (!C26117w.m106867s(noticeInfo.getIdCode())) {
            map.put("noticeIdCode", noticeInfo.getIdCode() + "");
        }
        if (!C26117w.m106867s(noticeInfo.getTitle())) {
            map.put("title", noticeInfo.getTitle() + "");
        }
        if (!C26117w.m106867s(noticeInfo.getContent())) {
            map.put("content", noticeInfo.getContent() + "");
        }
        if (!C26117w.m106867s(m74998J(noticeInfo.getSelPersonInfo()))) {
            map.put("toreceiver", m74998J(noticeInfo.getSelPersonInfo()) + "");
        }
        if (!C26117w.m106867s(m74998J(noticeInfo.getSelPersonInfoCs()))) {
            map.put("tocc", m74998J(noticeInfo.getSelPersonInfoCs()) + "");
        }
        if (!C26117w.m106867s(attachment_json)) {
            map.put("attachment", attachment_json + "");
        }
        if (!C26117w.m106867s(noticeInfo.getImgStr())) {
            map.put("imgs", m74993D(noticeInfo.getImgStr()) + "");
        }
        map.put("isRtf", noticeInfo.getIsRtf() + "");
        if (!C26117w.m106867s(rtf_content)) {
            map.put("rtf_content", rtf_content + "");
        }
        map.put(C33654c.a.f128542f, noticeInfo.getSourceType() + "");
        map.put("noticeDraftParamVo", m74995G(noticeInfo));
        if (noticeInfo.getSendTime() > 0) {
            map.put("sendTime", noticeInfo.getSendTime() + "");
        }
        NoticeInfo noticeInfo2 = (NoticeInfo) C40262a.m163449b(noticeInfo.getReplyStr(), new h().m2969g());
        if (noticeInfo2 != null && !C26117w.m106867s(noticeInfo2.getIdCode())) {
            map.put("replyFloor", noticeInfo2.getIdCode() + "");
        }
        if (!C26117w.m106867s(noticeInfo.getTag())) {
            map.put("tag", noticeInfo.getTag() + "");
        }
        if (C26117w.m106852d(noticeInfo.getType_notice(), "1")) {
            map.put(C33668q.f128738h, noticeInfo.getId() + "");
            if (!C26117w.m106867s(noticeInfo.getIdCode())) {
                map.put("noticeIdCode", noticeInfo.getIdCode() + "");
            }
        }
        map.put("opType", "0");
        return map;
    }

    /* renamed from: Q */
    public void m75005Q(NoticeInfo noticeInfo) {
        noticeInfo.setIsSync(1);
        this.f69670b.m136078t(noticeInfo);
    }

    /* renamed from: T */
    public void m75008T() {
        this.f69673e = false;
    }

    /* renamed from: q */
    public final ContentBody m75020q(String fileName, String filePath) throws IOException {
        try {
            Bitmap bitmapM75009V = m75009V(m75025v(filePath));
            if (bitmapM75009V == null) {
                return null;
            }
            int iM74975U = m74975U(filePath);
            if (iM74975U > 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(iM74975U);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapM75009V, 0, 0, bitmapM75009V.getWidth(), bitmapM75009V.getHeight(), matrix, true);
                bitmapM75009V.recycle();
                bitmapM75009V = bitmapCreateBitmap;
            }
            ByteArrayOutputStream byteArrayOutputStreamM75022s = m75022s(bitmapM75009V, filePath);
            ByteArrayBody byteArrayBody = new ByteArrayBody(byteArrayOutputStreamM75022s.toByteArray(), fileName);
            bitmapM75009V.recycle();
            try {
                byteArrayOutputStreamM75022s.flush();
                byteArrayOutputStreamM75022s.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            System.gc();
            return byteArrayBody;
        } catch (OutOfMemoryError unused) {
            C6335d.m22919d().mo22907e("TopicUploadTask", "out of memory");
            System.gc();
            return null;
        }
    }

    /* renamed from: E */
    public static C19066f m74974E(Context context) {
        if (f69664k == null) {
            f69664k = new C19066f(context.getApplicationContext());
        }
        return f69664k;
    }

    /* renamed from: A */
    public final HashMap<String, String> m74990A(NoticeInfo noticeInfo) {
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("uuids", noticeInfo.getUu_id() + "");
        map.put("opType", "1");
        return map;
    }

    /* renamed from: B */
    public final String m74991B(String path) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        String str = options.outMimeType;
        return TextUtils.isEmpty(str) ? "" : str.substring(6, str.length());
    }

    /* renamed from: H */
    public final SelPersonInfo m74996H(String receiverStr) {
        char c11;
        ArrayList<String> arrayList;
        C19066f c19066f = this;
        ArrayList arrayList2 = (ArrayList) C41243d.m166798a().m107936s(receiverStr, c19066f.new o().m2969g());
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        if (!C33960f.m137131g(arrayList2)) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                NoticePersonnelInfo noticePersonnelInfo = (NoticePersonnelInfo) it.next();
                int type = noticePersonnelInfo.getType();
                String name = noticePersonnelInfo.getName();
                String puid = noticePersonnelInfo.getPuid();
                String circleId = noticePersonnelInfo.getCircleId();
                String deptId = noticePersonnelInfo.getDeptId();
                String clazzId = noticePersonnelInfo.getClazzId();
                noticePersonnelInfo.getPic();
                String recentReceiverPic = noticePersonnelInfo.getRecentReceiverPic();
                String funDept = noticePersonnelInfo.getFunDept();
                try {
                    arrayList = !C26117w.m106867s(recentReceiverPic) ? (ArrayList) C40262a.m163449b(recentReceiverPic, c19066f.new p().m2969g()) : null;
                    c11 = 0;
                } catch (Exception e11) {
                    c11 = 0;
                    C6335d.m22919d().m23008u().mo22908e(f69663j, " getReceiver ", e11);
                    arrayList = null;
                }
                String chatId = noticePersonnelInfo.getChatId();
                int opt = noticePersonnelInfo.getOpt();
                String id2 = noticePersonnelInfo.getId();
                String ext = noticePersonnelInfo.getExt();
                Iterator it2 = it;
                if (type == 1) {
                    ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                    contactPersonInfo.setName(name);
                    contactPersonInfo.setPuid(puid);
                    contactPersonInfo.setOpen(C26117w.m106852d(funDept, "1") ? 2 : 0);
                    Collection[] collectionArr = new Collection[1];
                    collectionArr[c11] = arrayList;
                    if (!C33960f.m137131g(collectionArr)) {
                        contactPersonInfo.setPic(arrayList.get(0));
                    }
                    selPersonInfo.list_person.add((SelPersonInfo.ArrayListObj<ContactPersonInfo>) contactPersonInfo);
                } else if (type == 2) {
                    Group group = new Group();
                    group.setName(name);
                    group.setId(circleId);
                    GroupImage groupImage = new GroupImage();
                    if (!C33960f.m137131g(arrayList)) {
                        groupImage.setLitimg(arrayList.get(0));
                    }
                    group.setLogo_img(groupImage);
                    selPersonInfo.list_group.add((SelPersonInfo.ArrayListObj<Group>) group);
                } else if (type == 3) {
                    ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
                    contactsDepartmentInfo.setName(name);
                    contactsDepartmentInfo.setId(deptId);
                    contactsDepartmentInfo.setOpen(C26117w.m106852d(funDept, "1") ? 2 : 0);
                    selPersonInfo.list_dept.add((SelPersonInfo.ArrayListObj<ContactsDepartmentInfo>) contactsDepartmentInfo);
                } else if (type == 4) {
                    Clazz clazz = new Clazz();
                    clazz.name = name;
                    clazz.f23564id = clazzId;
                    selPersonInfo.list_clazz.add((SelPersonInfo.ArrayListObj<Clazz>) clazz);
                } else {
                    if (type == 6) {
                        AttChatGroup attChatGroup = new AttChatGroup();
                        attChatGroup.setGroupName(name);
                        attChatGroup.setGroupId(chatId);
                        if (!C33960f.m137131g(arrayList)) {
                            attChatGroup.setListPic(arrayList);
                        }
                        selPersonInfo.list_chat_group.add((SelPersonInfo.ArrayListObj<AttChatGroup>) attChatGroup);
                    } else {
                        CommonReceiver commonReceiver = new CommonReceiver();
                        commonReceiver.setId(id2);
                        commonReceiver.setName(name);
                        commonReceiver.setType(type);
                        commonReceiver.setExt(ext);
                        commonReceiver.setOpt(opt);
                        selPersonInfo.list_common.add((SelPersonInfo.ArrayListObj<CommonReceiver>) commonReceiver);
                    }
                    c19066f = this;
                    it = it2;
                }
                c19066f = this;
                it = it2;
            }
        }
        return selPersonInfo;
    }

    /* renamed from: I */
    public final String m74997I(SelDataInfo selDataInfo) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < selDataInfo.size(); i11++) {
            Parcelable obj = selDataInfo.get(i11).getObj();
            if (obj instanceof ContactPersonInfo) {
                sb2.append(((ContactPersonInfo) obj).getName());
                sb2.append("、");
            } else if (obj instanceof Group) {
                sb2.append(((Group) obj).getName());
                sb2.append("、");
            } else if (obj instanceof ContactsDepartmentInfo) {
                sb2.append(((ContactsDepartmentInfo) obj).getName());
                sb2.append("、");
            } else if (obj instanceof Clazz) {
                sb2.append(((Clazz) obj).name);
                sb2.append("、");
            } else if (obj instanceof AttChatGroup) {
                sb2.append(((AttChatGroup) obj).getGroupName());
                sb2.append("、");
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: J */
    public final String m74998J(String receiverInfo) {
        SelPersonInfo selPersonInfo = (SelPersonInfo) C40262a.m163448a(receiverInfo, SelPersonInfo.class);
        return (selPersonInfo == null || selPersonInfo.getSize() == 0) ? "" : C35159e.m139538k(selPersonInfo);
    }

    /* renamed from: K */
    public final HashMap<String, String> m74999K(long updateTime) {
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("pageSize", MessageService.MSG_DB_COMPLETE);
        map.put("updateTime", updateTime + "");
        long jM91365d = C22775j0.m91365d(this.f69669a, f69668o + AccountManager.m97946E().m97969F().getPuid(), 0L);
        if (jM91365d > 0) {
            map.put("tagTime", jM91365d + "");
        }
        return map;
    }

    /* renamed from: M */
    public final void m75001M(NoticeInfo noticeInfo, UploadAttachment uploadAttachment) {
        ArrayList<Attachment> list_attachment;
        NoticeInfo noticeInfoM136073n = this.f69670b.m136073n(noticeInfo.getUu_id());
        if (noticeInfoM136073n == null || (list_attachment = noticeInfoM136073n.getList_attachment()) == null || list_attachment.isEmpty()) {
            return;
        }
        Iterator<Attachment> it = list_attachment.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            if (next.getAttachmentType() == 29) {
                AttVideo att_video = next.getAtt_video();
                AttVideo att_video2 = uploadAttachment.getAttachment().getAtt_video();
                if (att_video != null && C26117w.m106852d(att_video.getFile_path(), att_video2.getFile_path())) {
                    att_video.setStatus(2);
                    noticeInfoM136073n.setList_attachment(list_attachment);
                    this.f69670b.m136078t(noticeInfoM136073n);
                    this.f69674f.post(new b(noticeInfoM136073n));
                    return;
                }
            }
        }
    }

    /* renamed from: N */
    public final void m75002N(NoticeInfo noticeInfo, UploadAttachment uploadAttachment) {
        ArrayList<Attachment> list_attachment;
        NoticeInfo noticeInfoM136073n = this.f69670b.m136073n(noticeInfo.getUu_id());
        if (noticeInfoM136073n == null || noticeInfoM136073n.getAttachment() == null || (list_attachment = noticeInfoM136073n.getList_attachment()) == null || list_attachment.isEmpty()) {
            return;
        }
        Iterator<Attachment> it = list_attachment.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            if (next.getAttachmentType() == 29) {
                AttVideo att_video = next.getAtt_video();
                AttVideo att_video2 = uploadAttachment.getAttachment().getAtt_video();
                if (att_video != null && C26117w.m106852d(next.getAtt_video().getFile_path(), att_video2.getFile_path())) {
                    att_video.setResid(att_video2.getResid());
                    att_video.setUrl(null);
                    att_video.setObjectId(null);
                    att_video.setObjectId2(att_video2.getObjectId2());
                    att_video.setFile_path(null);
                    att_video.setCoverUrl(att_video2.getCoverUrl());
                    att_video.setFileLength(att_video2.getFileLength());
                    att_video.setVideoLength(att_video2.getVideoLength());
                    att_video.setCreateTime(att_video2.getCreateTime());
                    next.setAtt_video(att_video);
                    noticeInfoM136073n.setList_attachment(list_attachment);
                    this.f69670b.m136078t(noticeInfoM136073n);
                    this.f69674f.post(new d(noticeInfoM136073n));
                    return;
                }
            }
        }
    }

    /* renamed from: O */
    public final void m75003O(NoticeInfo noticeInfo, UploadAttachment uploadAttachment) {
        ArrayList<Attachment> list_attachment;
        NoticeInfo noticeInfoM136073n = this.f69670b.m136073n(noticeInfo.getUu_id());
        if (noticeInfoM136073n == null || (list_attachment = noticeInfoM136073n.getList_attachment()) == null || list_attachment.isEmpty()) {
            return;
        }
        Iterator<Attachment> it = list_attachment.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            if (next.getAttachmentType() == 26) {
                AttVoice att_voice = next.getAtt_voice();
                AttVoice att_voice2 = uploadAttachment.getAttachment().getAtt_voice();
                if (att_voice != null && C26117w.m106852d(next.getAtt_voice().getLocal_Path(), att_voice2.getLocal_Path())) {
                    next.getAtt_voice().setStatus(2);
                    noticeInfoM136073n.setList_attachment(list_attachment);
                    this.f69670b.m136078t(noticeInfoM136073n);
                    this.f69674f.post(new u(noticeInfoM136073n));
                    return;
                }
            }
        }
    }

    /* renamed from: P */
    public final void m75004P(NoticeInfo noticeInfo, UploadAttachment uploadAttachment) {
        ArrayList<Attachment> list_attachment;
        NoticeInfo noticeInfoM136073n = this.f69670b.m136073n(noticeInfo.getUu_id());
        if (noticeInfoM136073n == null || (list_attachment = noticeInfoM136073n.getList_attachment()) == null || list_attachment.isEmpty()) {
            return;
        }
        Iterator<Attachment> it = list_attachment.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            if (next.getAttachmentType() == 26) {
                AttVoice att_voice = next.getAtt_voice();
                AttVoice att_voice2 = uploadAttachment.getAttachment().getAtt_voice();
                if (att_voice != null && C26117w.m106852d(next.getAtt_voice().getLocal_Path(), att_voice2.getLocal_Path())) {
                    att_voice.setUrl(null);
                    att_voice.setObjectId(null);
                    att_voice.setObjectId2(att_voice2.getObjectId2());
                    att_voice.setType(att_voice2.getType());
                    att_voice.setLocal_Path(null);
                    next.setAtt_voice(att_voice);
                    noticeInfoM136073n.setList_attachment(list_attachment);
                    this.f69670b.m136078t(noticeInfoM136073n);
                    this.f69674f.post(new c(noticeInfoM136073n));
                    return;
                }
            }
        }
    }

    /* renamed from: S */
    public void m75007S() {
        if (!this.f69671c.isEmpty()) {
            m75017c0(this.f69671c.remove(0));
        }
        this.f69673e = false;
    }

    /* renamed from: V */
    public final Bitmap m75009V(Bitmap photoBM) {
        if (photoBM == null) {
            return null;
        }
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        return height < width ? height > 1920 ? C26097c.m106592r(photoBM, 1920) : photoBM : width > 1920 ? C26097c.m106594t(photoBM, 1920) : photoBM;
    }

    /* renamed from: W */
    public void m75010W(v noticeDraftDataListener) {
        this.f69677i = noticeDraftDataListener;
    }

    /* renamed from: X */
    public void m75011X(String value) {
        this.f69676h = value;
    }

    /* renamed from: Y */
    public void m75012Y() {
        if (this.f69672d) {
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        this.f69672d = true;
        long j11 = 0;
        try {
            String strM91367f = C22775j0.m91367f(this.f69669a, f69665l + puid, "");
            if (!C26117w.m106867s(strM91367f)) {
                j11 = Long.parseLong(strM91367f);
            }
        } catch (Exception unused) {
            C22775j0.m91372k(this.f69669a, f69665l + puid);
        }
        ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74861c(m74999K(j11)).observeForever(new a(j11, puid));
    }

    /* renamed from: Z */
    public final void m75013Z(final NoteImage serverNoteImage) {
        if (serverNoteImage == null || C26117w.m106867s(serverNoteImage.getCode())) {
            return;
        }
        NoteImage noteImageM163666m = C40302u.m163653k(this.f69669a).m163666m(serverNoteImage.getCode());
        if (noteImageM163666m != null) {
            if (C26117w.m106852d(serverNoteImage.getImgUrl(), noteImageM163666m.getImgUrl())) {
                serverNoteImage = noteImageM163666m;
            } else {
                serverNoteImage.setLocalPath(noteImageM163666m.getLocalPath());
                C40302u.m163653k(this.f69669a).m163676y(serverNoteImage);
            }
            String localPath = serverNoteImage.getLocalPath();
            if (!C26117w.m106867s(localPath) && new File(localPath).isFile()) {
                return;
            }
        }
        serverNoteImage.setLocalPath(C3030c.m4697f(serverNoteImage.getImgUrl()));
        C40302u.m163653k(this.f69669a).m163676y(serverNoteImage);
    }

    /* renamed from: a0 */
    public final void m75015a0(JSONArray ja2) {
        if (ja2 == null || ja2.length() == 0) {
            return;
        }
        for (int i11 = 0; i11 < ja2.length(); i11++) {
            m75013Z((NoteImage) C41243d.m166798a().m107935r(ja2.optJSONObject(i11).toString(), NoteImage.class));
        }
    }

    /* renamed from: p */
    public void m75019p(String uuids, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74870l(m75028y(uuids)).observeForever(new f(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public void m75021r(Context mContext, String sourceType, String tag, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74870l(m75029z(sourceType, tag)).observe((LifecycleOwner) mContext, new m(observer));
    }

    /* renamed from: t */
    public final NoticeInfo m75023t(NoticeDraft noticeDraft, String extendParamStr) {
        NoticeInfo noticeInfo;
        String str;
        String str2;
        if (noticeDraft == null) {
            return null;
        }
        NoticeInfo noticeInfo2 = new NoticeInfo();
        noticeInfo2.setUu_id(noticeDraft.getUuid());
        noticeInfo2.setId(noticeDraft.getNoticeId());
        noticeInfo2.setIdCode(noticeDraft.getNoticeIdCode());
        noticeInfo2.setLogo(noticeDraft.getLogo());
        noticeInfo2.setTitle(noticeDraft.getTitle());
        noticeInfo2.setContent(noticeDraft.getContent());
        noticeInfo2.setSendTime(noticeDraft.getSendTime());
        noticeInfo2.setIssuingId(noticeDraft.getIssuingPuid());
        noticeInfo2.setExtendParamStr(extendParamStr);
        noticeInfo2.setCreaterPuid(Integer.parseInt(noticeDraft.getPuid()));
        noticeInfo2.setInsertTime(noticeDraft.getUpdateTime());
        noticeInfo2.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noticeInfo2.setAttachment(noticeDraft.getAttachment());
        noticeInfo2.setSourceType(noticeDraft.getSourceType());
        noticeInfo2.setTag(noticeDraft.getTag());
        try {
            ArrayList<NoticeInfo> reply = noticeDraft.getReply();
            if (reply != null && reply.size() > 0) {
                NoticeInfo noticeInfoRemove = reply.remove(0);
                noticeInfoRemove.setReply(reply);
                noticeInfo2.setReplyStr(C40262a.m163454g(noticeInfoRemove));
            }
        } catch (Exception unused) {
        }
        SelPersonInfo selPersonInfoM74996H = m74996H(noticeDraft.getToreceiver());
        noticeInfo2.setSelPersonInfo(C41243d.m166798a().m107913D(selPersonInfoM74996H));
        noticeInfo2.setToNameStr(m74997I(selPersonInfoM74996H.getSelDataInfo()));
        noticeInfo2.setSelPersonInfoCs(C41243d.m166798a().m107913D(m74996H(noticeDraft.getTocc())));
        noticeInfo2.setImgStr(m74992C(noticeDraft.getContent_imgs()));
        noticeInfo2.setDraft_type(0);
        noticeInfo2.setIsNormalSave(0);
        noticeInfo2.setIsRtf(noticeDraft.getIsRtf());
        noticeInfo2.setRtf_content(noticeDraft.getRtf_content());
        noticeInfo2.setIsSync(1);
        String noticeDraftParamVo = noticeDraft.getNoticeDraftParamVo();
        if (C26117w.m106867s(noticeDraftParamVo)) {
            return noticeInfo2;
        }
        try {
            JSONObject jSONObject = new JSONObject(noticeDraftParamVo);
            noticeInfo2.setCourse_name(jSONObject.optString("course_name"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("noticeSubmeterExtend");
            noticeInfo2.setSendType(jSONObject.optInt("sendType", 0));
            if (jSONObjectOptJSONObject != null) {
                noticeInfo2.setLetterMode(jSONObjectOptJSONObject.optInt("letterMode", 1) + "");
                noticeInfo2.setAllowComments(jSONObjectOptJSONObject.optInt("allowComments", 0));
            } else {
                if (jSONObject.optInt("letterMode", -1) > -1) {
                    noticeInfo2.setLetterMode(jSONObject.optInt("letterMode") + "");
                } else {
                    noticeInfo2.setLetterMode("1");
                }
                if (jSONObject.optInt("allowComments", -1) > -1) {
                    noticeInfo2.setAllowComments(jSONObject.optInt("allowComments"));
                } else {
                    noticeInfo2.setAllowComments(0);
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("receiveNe");
            NoticeRemindInfo noticeRemindInfo = new NoticeRemindInfo();
            if (jSONObjectOptJSONObject2 != null) {
                str = "2";
                noticeRemindInfo.setSend_msg_email(jSONObjectOptJSONObject2.optInt("send_msg_email"));
                str2 = "send_msg_email";
                noticeRemindInfo.setSend_email_time(jSONObjectOptJSONObject2.optLong("send_email_time"));
                noticeRemindInfo.setSend_msg_sms(jSONObjectOptJSONObject2.optInt("send_msg_sms"));
                noticeRemindInfo.setSend_msg_time(jSONObjectOptJSONObject2.optLong("send_msg_time"));
                noticeRemindInfo.setSend_msg_voice(jSONObjectOptJSONObject2.optInt("send_msg_voice"));
                noticeRemindInfo.setSend_voice_time(jSONObjectOptJSONObject2.optLong("send_voice_time"));
                noticeRemindInfo.setSend_msg_app(jSONObjectOptJSONObject2.optInt("send_msg_app"));
                noticeRemindInfo.setSend_app_time(jSONObjectOptJSONObject2.optLong("send_app_time"));
                noticeRemindInfo.setSend_msg_wx(jSONObjectOptJSONObject2.optInt("send_msg_wx"));
                noticeRemindInfo.setSend_wx_time(jSONObjectOptJSONObject2.optLong("send_wx_time"));
            } else {
                str = "2";
                str2 = "send_msg_email";
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sendNe");
            if (jSONObjectOptJSONObject3 != null) {
                noticeRemindInfo.setSend_msg_email_self(jSONObjectOptJSONObject3.optInt(str2));
                noticeInfo = noticeInfo2;
                try {
                    noticeRemindInfo.setSend_email_time_self(jSONObjectOptJSONObject3.optLong("send_email_time"));
                    noticeRemindInfo.setSend_msg_sms_self(jSONObjectOptJSONObject3.optInt("send_msg_sms"));
                    noticeRemindInfo.setSend_msg_time_self(jSONObjectOptJSONObject3.optLong("send_msg_time"));
                    noticeRemindInfo.setSend_msg_voice_self(jSONObjectOptJSONObject3.optInt("send_msg_voice"));
                    noticeRemindInfo.setSend_voice_time_self(jSONObjectOptJSONObject3.optLong("send_voice_time"));
                    noticeRemindInfo.setSend_msg_app_self(jSONObjectOptJSONObject3.optInt("send_msg_app"));
                    noticeRemindInfo.setSend_app_time_self(jSONObjectOptJSONObject3.optLong("send_app_time"));
                    noticeRemindInfo.setSend_msg_wx_self(jSONObjectOptJSONObject3.optInt("send_msg_wx"));
                    noticeRemindInfo.setSend_wx_time_self(jSONObjectOptJSONObject3.optLong("send_wx_time"));
                } catch (JSONException e11) {
                    e = e11;
                    e.printStackTrace();
                    return noticeInfo;
                }
            } else {
                noticeInfo = noticeInfo2;
            }
            noticeInfo.setRemindInfo(C40262a.m163454g(noticeRemindInfo));
            String strOptString = jSONObject.optString("operType");
            if (C26117w.m106867s(strOptString)) {
                return noticeInfo;
            }
            if (C26117w.m106852d("1", strOptString)) {
                noticeInfo.setType_notice("0");
                return noticeInfo;
            }
            if (C26117w.m106852d("12", strOptString)) {
                noticeInfo.setType_notice("0");
                return noticeInfo;
            }
            if (C26117w.m106852d("13", strOptString)) {
                noticeInfo.setType_notice("1");
                return noticeInfo;
            }
            String str3 = str;
            if (C26117w.m106852d(str3, strOptString)) {
                noticeInfo.setType_notice("0");
                return noticeInfo;
            }
            if (C26117w.m106852d("21", strOptString)) {
                noticeInfo.setType_notice("1");
                return noticeInfo;
            }
            if (!C26117w.m106852d("22", strOptString)) {
                return noticeInfo;
            }
            noticeInfo.setType_notice(str3);
            return noticeInfo;
        } catch (JSONException e12) {
            e = e12;
            noticeInfo = noticeInfo2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m75025v(String path) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > 1920 ? i13 / 1920 : 1;
        } else if (i12 > 1920) {
            i11 = i12 / 1920;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* renamed from: w */
    public final void m75026w(NoticeInfo noticeInfo) {
        ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74870l(m74990A(noticeInfo)).observeForever(new e(noticeInfo));
    }

    /* renamed from: y */
    public final HashMap<String, String> m75028y(String uuids) {
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("uuids", uuids);
        map.put("opType", "1");
        return map;
    }

    /* renamed from: z */
    public final HashMap<String, String> m75029z(String sourceType, String tag) {
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("opType", "0");
        if (!C26117w.m106867s(sourceType)) {
            map.put("sourceType", sourceType + "");
        }
        if (!C26117w.m106867s(tag)) {
            map.put("tag", tag + "");
        }
        return map;
    }

    public C19066f(Context context) {
        this.f69669a = context;
        this.f69670b = C33658g.m136067o(context);
    }

    /* renamed from: C */
    public final String m74992C(String content_imgs) {
        if (C26117w.m106867s(content_imgs)) {
            return null;
        }
        String[] strArrSplit = content_imgs.split(";");
        if (C33960f.m137130f(strArrSplit)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            TopicImage topicImage = new TopicImage();
            topicImage.setImgUrl(str);
            topicImage.setLitimg(str);
            arrayList.add(topicImage);
        }
        return C40262a.m163454g(arrayList);
    }

    /* renamed from: D */
    public final String m74993D(String imgStr) {
        if (C26117w.m106867s(imgStr)) {
            return "";
        }
        List list = (List) C40262a.m163449b(imgStr, new i().m2969g());
        if (C33960f.m137129e(imgStr)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb2.append(((TopicImage) it.next()).getImgUrl());
            sb2.append(";");
        }
        return sb2.toString();
    }

    /* renamed from: F */
    public String m74994F(String uuid) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = Calendar.getInstance().get(1); i11 > 0; i11 /= 10) {
            sb2.insert(0, (char) ((i11 % 10) + 65));
        }
        sb2.insert(0, "$");
        sb2.append("$");
        sb2.append(uuid);
        return sb2.toString();
    }

    /* renamed from: R */
    public void m75006R(NoticeInfo noticeInfo, String files_url, String attachment_json, String rtf_content) {
        m75016b0(noticeInfo, files_url, attachment_json, rtf_content);
    }

    /* renamed from: a */
    public final int m75014a(TData<TListDraft> tDataList, long finalUpdateTime, String puid) throws IllegalAccessException, SQLiteException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        String extendParamStr;
        TListDraft data = tDataList.getData();
        if (data == null) {
            return 0;
        }
        if (finalUpdateTime == 0) {
            long j11 = data.getsTagTime();
            if (j11 > 0) {
                C22775j0.m91370i(this.f69669a, f69668o + AccountManager.m97946E().m97969F().getPuid(), Long.valueOf(j11));
            }
        }
        int lastPage = data.getLastPage();
        String lastValue = data.getLastValue();
        List<NoticeDraft> list = data.getList();
        if (list != null && !list.isEmpty()) {
            for (NoticeDraft noticeDraft : list) {
                if (!C26117w.m106867s(noticeDraft.getUuid())) {
                    if (noticeDraft.getDeleted() == 1) {
                        if (this.f69670b.exist(noticeDraft.getUuid())) {
                            this.f69670b.m136079u(noticeDraft.getUuid());
                        }
                    } else {
                        NoticeInfo noticeInfoM136073n = this.f69670b.m136073n(noticeDraft.getUuid());
                        if (noticeInfoM136073n != null) {
                            extendParamStr = noticeInfoM136073n.getExtendParamStr();
                        } else {
                            extendParamStr = "";
                        }
                        NoticeInfo noticeInfoM75023t = m75023t(noticeDraft, extendParamStr);
                        if (noticeInfoM136073n != null) {
                            if (noticeInfoM136073n.getDelete() != 1) {
                                this.f69670b.m136078t(noticeInfoM75023t);
                            }
                        } else {
                            this.f69670b.m136078t(noticeInfoM75023t);
                        }
                    }
                }
            }
        }
        this.f69672d = false;
        if (!C26117w.m106867s(lastValue)) {
            C22775j0.m91371j(this.f69669a, f69665l + puid, lastValue);
        }
        if (lastPage != 1) {
            this.f69674f.post(new n());
            return lastPage;
        }
        List<NoticeInfo> listM136074p = this.f69670b.m136074p();
        if (listM136074p != null && !listM136074p.isEmpty()) {
            Iterator<NoticeInfo> it = listM136074p.iterator();
            while (it.hasNext()) {
                m75017c0(it.next().getUu_id());
            }
        }
        return lastPage;
    }

    /* renamed from: b0 */
    public final void m75016b0(NoticeInfo noticeInfo, String files_url, String attachment_json, String rtf_content) {
        C6335d.m22919d().m23008u().mo22909i(f69663j, "uploadData --");
        ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74869k(m75000L(noticeInfo, files_url, attachment_json, rtf_content)).observeForever(new g(noticeInfo, files_url, attachment_json, rtf_content));
    }

    /* renamed from: c0 */
    public void m75017c0(String uu_id) {
        C6335d.m22919d().m23008u().mo22909i(f69663j, "uploadNoticeDraft abc-" + uu_id + ",isUpload-" + this.f69673e);
        if (C26117w.m106867s(uu_id)) {
            if (!this.f69671c.isEmpty()) {
                m75017c0(this.f69671c.remove(0));
            }
            C6335d.m22919d().m23008u().mo22911w(f69663j, "uploadNoticeDraft return 1-");
            return;
        }
        if (this.f69673e) {
            if (!this.f69671c.contains(uu_id)) {
                this.f69671c.add(uu_id);
            }
            C6335d.m22919d().m23008u().mo22911w(f69663j, "uploadNoticeDraft return 2-");
            return;
        }
        NoticeInfo noticeInfoM136073n = this.f69670b.m136073n(uu_id);
        if (noticeInfoM136073n != null && noticeInfoM136073n.getIsNormalSave() != 1) {
            this.f69673e = true;
            if (noticeInfoM136073n.getDelete() == 0) {
                m75024u(noticeInfoM136073n, new q(noticeInfoM136073n));
                return;
            } else {
                C6335d.m22919d().m23008u().mo22909i(f69663j, "uploadNoticeDraft deleteData ---");
                this.f69674f.post(new r(noticeInfoM136073n));
                return;
            }
        }
        this.f69673e = false;
        if (!this.f69671c.isEmpty()) {
            m75017c0(this.f69671c.remove(0));
        }
        C6335d.m22919d().m23008u().mo22911w(f69663j, "uploadNoticeDraft return 3-");
    }

    /* renamed from: d0 */
    public final void m75018d0(NoticeInfo noticeInfo, InterfaceC40499d<Boolean> callback) {
        C40496a.m164887c().mo31222a(new l(noticeInfo)).mo31205b(new k(callback));
    }

    /* renamed from: s */
    public final ByteArrayOutputStream m75022s(Bitmap photoBM, String path) {
        String strM74991B = m74991B(path);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (TextUtils.equals(strM74991B, "png")) {
            photoBM.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
            return byteArrayOutputStream;
        }
        if (TextUtils.equals(strM74991B, "jpeg")) {
            photoBM.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            return byteArrayOutputStream;
        }
        photoBM.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    /* renamed from: u */
    public final void m75024u(NoticeInfo noticeInfo, InterfaceC40499d<NoticeInfo> callback) {
        C40496a.m164887c().mo31222a(new t(noticeInfo)).mo31205b(new s(callback));
    }

    /* renamed from: x */
    public LiveData<C32518b<TData<String>>> m75027x(String uuid) {
        return ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74862d(AccountManager.m97946E().m97969F().getPuid(), uuid);
    }
}
