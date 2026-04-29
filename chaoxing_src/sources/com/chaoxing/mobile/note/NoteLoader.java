package com.chaoxing.mobile.note;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.webapp.preload.persistence.C23290c;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import p1119yd.C41628a;
import p624he.C33627c;
import p961t9.C40262a;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteLoader extends AsyncTaskLoader<TData<NoteInfo>> {

    /* renamed from: a */
    public C17337i f61825a;

    /* renamed from: b */
    public C40302u f61826b;

    /* renamed from: c */
    public Handler f61827c;

    /* renamed from: d */
    public Context f61828d;

    /* renamed from: e */
    public String f61829e;

    /* renamed from: f */
    public Class f61830f;

    /* renamed from: g */
    public String f61831g;

    /* renamed from: h */
    public int f61832h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.NoteLoader$a */
    public class RunnableC17291a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoteInfo val$noteInfo;

        public RunnableC17291a(final NoteInfo val$noteInfo) {
            this.val$noteInfo = val$noteInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17373o.m67576n(NoteLoader.this.getContext()).m67579j(this.val$noteInfo.getCid(), null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteLoader$b */
    public class C17292b implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f61833a;

        /* renamed from: b */
        public final /* synthetic */ Class f61834b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public C17292b(final Type[] val$args, final Class val$raw) {
            this.f61833a = val$args;
            this.f61834b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f61833a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f61834b;
        }
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new C17292b(args, raw);
    }

    public TData<NoteInfo> generateErrorResult(Exception e11, String errorMsg) {
        TData<NoteInfo> tData = new TData<>();
        tData.setResult(0);
        if (e11 != null) {
            tData.setErrorMsg(C41628a.m168537a(e11));
            return tData;
        }
        tData.setErrorMsg(errorMsg);
        return tData;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0142  */
    @Override // androidx.loader.content.AsyncTaskLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TData<NoteInfo> loadInBackground() {
        String str;
        TData<NoteInfo> tData;
        NoteInfo data;
        Note noteM67335w;
        ArrayList<NoteImage> imgs;
        try {
        } catch (Exception e11) {
            e = e11;
            str = null;
        }
        if (C26117w.m106865q(this.f61829e)) {
            return generateErrorResult(null, this.f61828d.getString(C25727R.string.exception_url_is_empty));
        }
        String strM135959g = C33627c.m135959g(this.f61829e);
        try {
        } catch (Exception e12) {
            str = strM135959g;
            e = e12;
            e.printStackTrace();
            TData<NoteInfo> tDataGenerateErrorResult = generateErrorResult(e, null);
            strM135959g = str;
            tData = tDataGenerateErrorResult;
            tData.setJson(strM135959g);
            if (tData.getResult() == 1) {
                data = tData.getData();
                if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), data.getCreaterId())) {
                    noteM67335w = this.f61825a.m67335w(data.getCid());
                    if (noteM67335w != null) {
                        if (noteM67335w.getEditStatus() != 0) {
                            this.f61827c.post(new RunnableC17291a(data));
                        }
                        imgs = data.getImgs();
                        if (imgs != null) {
                        }
                    } else {
                        if (noteM67335w.getEditStatus() != 0) {
                        }
                        imgs = data.getImgs();
                        if (imgs != null) {
                        }
                    }
                }
            }
            return tData;
        }
        if (C33960f.m137127c(strM135959g)) {
            return generateErrorResult(new ApiDataEmptyException(), null);
        }
        tData = (TData) C40262a.m163449b(strM135959g, type(TData.class, this.f61830f));
        tData.setJson(strM135959g);
        if (tData.getResult() == 1 && tData.getData() != null) {
            data = tData.getData();
            if (!TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), data.getCreaterId()) || C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), data.getCreaterPuid())) {
                noteM67335w = this.f61825a.m67335w(data.getCid());
                if ((noteM67335w != null || data.getVersion() <= noteM67335w.getVersion()) && noteM67335w != null && (noteM67335w.getEditorData() != null || data.getEditorData() == null)) {
                    if (noteM67335w.getEditStatus() != 0 && noteM67335w.getEditStatus() != 5) {
                        this.f61827c.post(new RunnableC17291a(data));
                    }
                } else if (noteM67335w == null || data.getUpdateTime() >= noteM67335w.getUpdateTime()) {
                    ArrayList<Attachment> attachment = data.getAttachment();
                    if (attachment != null && !attachment.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<Attachment> it = attachment.iterator();
                        while (it.hasNext()) {
                            String strM31747b = C8280a.m31747b(it.next());
                            if (!C26117w.m106867s(strM31747b)) {
                                jSONArray.put(strM31747b);
                            }
                        }
                        if (jSONArray.length() > 0) {
                            data.setAttachTitles(jSONArray.toString());
                        }
                    }
                    this.f61825a.m67297H(data);
                }
                imgs = data.getImgs();
                if (imgs != null) {
                    for (NoteImage noteImage : imgs) {
                        NoteImage noteImageM163666m = C40302u.m163653k(getContext()).m163666m(noteImage.getCode());
                        if (noteImageM163666m != null) {
                            noteImage.setLocalPath(noteImageM163666m.getLocalPath());
                            noteImage.setLocalFileTime(noteImageM163666m.getLocalFileTime());
                        }
                        this.f61826b.m163676y(noteImage);
                    }
                }
            } else if (C33960f.m137137m(this.f61831g)) {
                C23290c.m93291f().m93301l(data.getCid(), this.f61832h, strM135959g, data.getVersion());
            }
        }
        return tData;
    }

    public NoteLoader(Context context, Bundle paramBundle, Class clazz) {
        super(context);
        this.f61827c = new Handler();
        this.f61828d = context;
        this.f61829e = paramBundle.getString("url");
        this.f61831g = paramBundle.getString("noteId");
        this.f61832h = paramBundle.getInt("preloadNoteVersion");
        this.f61830f = clazz;
        this.f61825a = C17337i.m67293t(context);
        this.f61826b = C40302u.m163653k(context);
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
