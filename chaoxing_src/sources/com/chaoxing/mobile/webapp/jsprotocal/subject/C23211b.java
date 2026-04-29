package com.chaoxing.mobile.webapp.jsprotocal.subject;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37773j;
import org.json.JSONArray;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p745ll.InterfaceC37474b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WEBPAGE_INFOLDER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23211b extends AbstractC22898a {

    /* renamed from: l */
    public static final String f85655l = "name";

    /* renamed from: m */
    public static final String f85656m = "link";

    /* renamed from: n */
    public static final String f85657n = "description";

    /* renamed from: k */
    public Handler f85658k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ long val$folderId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.b$a$a, reason: collision with other inner class name */
        public class RunnableC42167a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONObject val$joResponse;

            public RunnableC42167a(final JSONObject val$joResponse) {
                this.val$joResponse = val$joResponse;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C23211b.this.f84533d != null) {
                    C23211b.this.f84533d.m106555y(C23211b.this.f84532c, this.val$joResponse.toString());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final Context val$appContext, final long val$folderId) {
            this.val$appContext = val$appContext;
            this.val$folderId = val$folderId;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM155421u = C37773j.m155402w(this.val$appContext).m155421u(AccountManager.m97946E().m97969F().getUid(), this.val$folderId);
            List listM93083b0 = C23211b.this.m93083b0(listM155421u);
            List listM93081X = C23211b.this.m93081X(listM155421u);
            JSONArray jSONArray = new JSONArray();
            Iterator it = listM93083b0.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM93080W = C23211b.this.m93080W((Resource) it.next());
                if (jSONObjectM93080W != null) {
                    jSONArray.put(jSONObjectM93080W);
                }
            }
            Iterator it2 = listM93081X.iterator();
            while (it2.hasNext()) {
                Object objM82675A = ResourceClassBridge.m82675A((Resource) it2.next());
                if (objM82675A instanceof FolderInfo) {
                    FolderInfo folderInfo = (FolderInfo) objM82675A;
                    List listM93083b02 = C23211b.this.m93083b0(C37773j.m155402w(this.val$appContext).m155421u(AccountManager.m97946E().m97969F().getUid(), folderInfo.getCfid()));
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it3 = listM93083b02.iterator();
                    while (it3.hasNext()) {
                        JSONObject jSONObjectM93080W2 = C23211b.this.m93080W((Resource) it3.next());
                        if (jSONObjectM93080W2 != null) {
                            jSONArray2.put(jSONObjectM93080W2);
                        }
                    }
                    try {
                        if (jSONArray2.length() > 0) {
                            jSONObject = new JSONObject();
                            jSONObject.put("name", folderInfo.getFolderName());
                            jSONObject.put("second-level", jSONArray2);
                        } else {
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            jSONArray.put(jSONObject);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
            if (jSONArray.length() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("jsonResult", jSONArray.toString());
                    C23211b.this.f85658k.post(new RunnableC42167a(jSONObject2));
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.b$b */
    public class b implements Observer<C32518b<TDataList<NoteInfo>>> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<NoteInfo>> response) {
            if (response.m132375f()) {
                C23211b.this.f84533d.m106528K();
                return;
            }
            if (response.m132376g()) {
                C23211b.this.f84533d.m106547q();
                TDataList<NoteInfo> tDataList = response.f125855c;
                if (tDataList.getResult() == 1) {
                    String strM93082Y = C23211b.this.m93082Y(tDataList.getData().getList());
                    if (!C26117w.m106867s(strM93082Y)) {
                        C23211b.this.f84533d.m106555y(C23211b.this.f84532c, strM93082Y);
                        return;
                    }
                    return;
                }
                String errorMsg = tDataList.getErrorMsg();
                if (!C26117w.m106867s(errorMsg)) {
                    C6518a.m23606k(C23211b.this.f84530a, errorMsg).m23623s();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                C23211b.this.f84533d.m106547q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public JSONObject m93080W(Resource resource) {
        JSONObject jSONObject = new JSONObject();
        try {
            Object objM82675A = ResourceClassBridge.m82675A(resource);
            if (objM82675A instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) objM82675A;
                jSONObject.put("name", appInfo.getName());
                jSONObject.put("link", appInfo.getUrl());
                return jSONObject;
            }
            if (objM82675A instanceof RssChannelInfo) {
                RssChannelInfo rssChannelInfo = (RssChannelInfo) objM82675A;
                jSONObject.put("name", rssChannelInfo.getChannel());
                if (resource.getCataid().equals("100000005")) {
                    jSONObject.put("link", String.format("https://learn.chaoxing.com/webapp/scribe/index?skey=%s&stype=np", rssChannelInfo.getUuid()));
                    return jSONObject;
                }
                if (resource.getCataid().equals("100000008")) {
                    jSONObject.put("link", String.format("https://learn.chaoxing.com/webapp/scribe/index?skey=%s&stype=rss", rssChannelInfo.getUuid()));
                    return jSONObject;
                }
            } else {
                if (!(objM82675A instanceof ResWeb)) {
                    if (objM82675A instanceof ResTopic) {
                        ResTopic resTopic = (ResTopic) objM82675A;
                        jSONObject.put("name", resTopic.getTitle());
                        jSONObject.put("link", resTopic.getShareUrl());
                        return jSONObject;
                    }
                    if (!(objM82675A instanceof ResNote)) {
                        return null;
                    }
                    ResNote resNote = (ResNote) objM82675A;
                    jSONObject.put("name", resNote.getTitle());
                    jSONObject.put("link", resNote.getShareUrl());
                    return jSONObject;
                }
                ResWeb resWeb = (ResWeb) objM82675A;
                jSONObject.put("name", resWeb.getResTitle());
                jSONObject.put("link", resWeb.getResUrl());
                if (resWeb.getSourceConfig() != null) {
                    jSONObject.put("description", C41243d.m166798a().m107913D(resWeb.getSourceConfig()));
                }
            }
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public List<Resource> m93081X(List<Resource> resourceList) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                arrayList.add(resource);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public String m93082Y(List<NoteInfo> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (NoteInfo noteInfo : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", noteInfo.getTitle());
                jSONObject2.put("link", noteInfo.getUrl());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("jsonResult", jSONArray.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public List<Resource> m93083b0(List<Resource> resourceList) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            if (C26117w.m106852d(resource.getCataid(), "100000001") || C26117w.m106852d(resource.getCataid(), "100000005") || C26117w.m106852d(resource.getCataid(), "100000006") || C26117w.m106852d(resource.getCataid(), "100000008") || C26117w.m106852d(resource.getCataid(), "100000015") || C26117w.m106852d(resource.getCataid(), "100000020") || C26117w.m106852d(resource.getCataid(), "100000021")) {
                arrayList.add(resource);
            }
        }
        return arrayList;
    }

    /* renamed from: a0 */
    public final List<Resource> m93086a0(long folderId) {
        return C37773j.m155402w(this.f84530a).m155421u(AccountManager.m97946E().m97969F().getUid(), folderId);
    }

    public C23211b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85658k = new Handler(Looper.getMainLooper());
    }

    /* renamed from: U */
    public final void m93084U(final long folderId) {
        new Thread(new a(m91909j().getApplicationContext(), folderId)).start();
    }

    /* renamed from: V */
    public final String m93085V(long folderId) {
        List<Resource> listM93086a0 = m93086a0(folderId);
        if (listM93086a0 != null && !listM93086a0.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                for (Resource resource : listM93086a0) {
                    if (C26117w.m106852d(resource.getCataid(), "100000001") || C26117w.m106852d(resource.getCataid(), "100000005") || C26117w.m106852d(resource.getCataid(), "100000006") || C26117w.m106852d(resource.getCataid(), "100000008") || C26117w.m106852d(resource.getCataid(), "100000015") || C26117w.m106852d(resource.getCataid(), "100000020") || C26117w.m106852d(resource.getCataid(), "100000021")) {
                        Object objM82675A = ResourceClassBridge.m82675A(resource);
                        JSONObject jSONObject2 = new JSONObject();
                        if (objM82675A instanceof AppInfo) {
                            AppInfo appInfo = (AppInfo) objM82675A;
                            jSONObject2.put("name", appInfo.getName());
                            jSONObject2.put("link", appInfo.getUrl());
                        } else if (objM82675A instanceof RssChannelInfo) {
                            RssChannelInfo rssChannelInfo = (RssChannelInfo) objM82675A;
                            jSONObject2.put("name", rssChannelInfo.getChannel());
                            if (resource.getCataid().equals("100000005")) {
                                jSONObject2.put("link", String.format("https://learn.chaoxing.com/webapp/scribe/index?skey=%s&stype=np", rssChannelInfo.getUuid()));
                            } else if (resource.getCataid().equals("100000008")) {
                                jSONObject2.put("link", String.format("https://learn.chaoxing.com/webapp/scribe/index?skey=%s&stype=rss", rssChannelInfo.getUuid()));
                            }
                        } else if (objM82675A instanceof ResWeb) {
                            ResWeb resWeb = (ResWeb) objM82675A;
                            jSONObject2.put("name", resWeb.getResTitle());
                            jSONObject2.put("link", resWeb.getResUrl());
                            if (resWeb.getSourceConfig() != null) {
                                jSONObject2.put("description", C41243d.m166798a().m107913D(resWeb.getSourceConfig()));
                            }
                        } else if (objM82675A instanceof ResTopic) {
                            ResTopic resTopic = (ResTopic) objM82675A;
                            jSONObject2.put("name", resTopic.getTitle());
                            jSONObject2.put("link", resTopic.getShareUrl());
                        } else if (objM82675A instanceof ResNote) {
                            ResNote resNote = (ResNote) objM82675A;
                            jSONObject2.put("name", resNote.getTitle());
                            jSONObject2.put("link", resNote.getShareUrl());
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("jsonResult", jSONArray.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return jSONObject.toString();
        }
        return "";
    }

    /* renamed from: c0 */
    public final void m93087c0(String noteBookCid) {
        ((InterfaceC37474b) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC37474b.class)).m154028k(AccountManager.m97946E().m97969F().getPuid(), noteBookCid).observe(m91910k(), new b());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                String strTrim = new JSONObject(value).optString(JoinGroupWithDialogHelper.f46537m).trim();
                if (C26117w.m106865q(strTrim)) {
                    return;
                }
                if (strTrim.startsWith("notebook_")) {
                    m93087c0(strTrim.substring(9));
                } else {
                    m93084U(Long.parseLong(strTrim));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
