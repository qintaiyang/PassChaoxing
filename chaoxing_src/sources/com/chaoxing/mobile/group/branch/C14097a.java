package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.C15954z1;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.p238ui.SelectNoteActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p1063wv.C41243d;
import p624he.C33627c;
import p716kf.C35305a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14097a {

    /* renamed from: i */
    public static final int f48365i = 43690;

    /* renamed from: j */
    public static final int f48366j = 43691;

    /* renamed from: k */
    public static final int f48367k = 43692;

    /* renamed from: a */
    public final Group f48368a;

    /* renamed from: b */
    public final Account f48369b;

    /* renamed from: c */
    public final Context f48370c;

    /* renamed from: d */
    public Resource f48371d;

    /* renamed from: e */
    public Activity f48372e;

    /* renamed from: h */
    public e f48375h;

    /* renamed from: g */
    public C21592x.a f48374g = new b();

    /* renamed from: f */
    public C13436b f48373f = C13436b.m51763g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.a$a */
    public class a implements C15954z1.h {

        /* renamed from: a */
        public final /* synthetic */ Context f48376a;

        public a(final Context val$context) {
            this.f48376a = val$context;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: b */
        public void mo54179b() {
            C14097a.this.m54171g();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: c */
        public void mo54180c() {
            C14097a.this.m54172h(this.f48376a);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: a */
        public void mo54178a() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: d */
        public void mo54181d() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15954z1.h
        /* renamed from: e */
        public void mo54182e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.a$b */
    public class b implements C21592x.a {
        public b() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            if (selectedResource == null || selectedResource.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedResource);
            selectedResource.clear();
            C14097a.this.m54177m(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.a$c */
    public class c implements InterfaceC40499d<Result> {

        /* renamed from: a */
        public final /* synthetic */ List f48379a;

        public c(final List val$selectedResource) {
            this.f48379a = val$selectedResource;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Result result) {
            if (C14097a.this.f48375h == null) {
                return;
            }
            if (result.getStatus() == 1) {
                C14097a.this.f48375h.mo53578c(C14097a.this.f48371d, this.f48379a);
            } else {
                C14097a.this.f48375h.mo53576a(C14097a.this.f48371d, result.getMessage());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.a$d */
    public class d implements InterfaceC40498c<Result> {

        /* renamed from: a */
        public final /* synthetic */ String f48381a;

        /* renamed from: b */
        public final /* synthetic */ Map f48382b;

        public d(final String val$apiUrl, final Map val$entity) {
            this.f48381a = val$apiUrl;
            this.f48382b = val$entity;
        }

        /* renamed from: a */
        public Result m54184a() {
            Map map;
            NBSRunnableInstrumentation.preRunMethod(this);
            Result result = new Result();
            result.setStatus(0);
            result.setMessage(C14097a.this.f48370c.getString(C25727R.string.exception_data_get_error));
            if (!C26117w.m106867s(this.f48381a) && (map = this.f48382b) != null) {
                try {
                    String strM135960h = C33627c.m135960h(this.f48381a, map);
                    if (C26117w.m106867s(strM135960h)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return result;
                    }
                    result.setRawData(strM135960h);
                    DataParser.parseResultStatus(C14097a.this.f48370c, result);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return result;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    Result resultProcessError = DataParser.processError(C14097a.this.f48370c, result, e11, null);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return resultProcessError;
                }
            }
            Result resultProcessError2 = DataParser.processError(C14097a.this.f48370c, result, null, C14097a.this.f48370c.getString(C25727R.string.exception_url_is_empty));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return resultProcessError2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Result doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultM54184a = m54184a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return resultM54184a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.a$e */
    public interface e {
        /* renamed from: a */
        void mo53576a(Resource folder, String errorMsg);

        /* renamed from: b */
        void mo53577b();

        /* renamed from: c */
        void mo53578c(Resource folder, List<Resource> resources);

        /* renamed from: d */
        void mo53579d();
    }

    /* renamed from: g */
    public final void m54171g() {
        Intent intent = new Intent(this.f48372e, (Class<?>) SelectNoteActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putInt(C10883e.f36843a, C10883e.f36826J);
        intent.putExtras(bundle);
        this.f48372e.startActivityForResult(intent, f48367k);
    }

    /* renamed from: h */
    public final void m54172h(Context context) {
        Intent intentM84917ta = ResourceSelectorFragment.m84917ta(context, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), Integer.MAX_VALUE, 20);
        C21592x.m85366d().m85374i(this.f48374g);
        if (!Activity.class.isInstance(context)) {
            intentM84917ta.addFlags(268435456);
        }
        context.startActivity(intentM84917ta);
    }

    /* renamed from: i */
    public final void m54173i() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this.f48372e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f48372e.startActivityForResult(intent, 43690);
    }

    /* renamed from: k */
    public void m54175k(e onAddGroupResourceListener) {
        this.f48375h = onAddGroupResourceListener;
    }

    /* renamed from: l */
    public void m54176l(final Context context, final View parentView, final Resource folderInfo) {
        this.f48371d = folderInfo;
        C15954z1 c15954z1 = new C15954z1(context, parentView);
        c15954z1.m61592b(new a(context));
        c15954z1.m61593c();
    }

    /* renamed from: m */
    public final void m54177m(List<Resource> selectedResource) {
        if ((selectedResource != null && selectedResource.isEmpty()) || this.f48371d == null || this.f48368a == null || this.f48369b == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("ownertype", String.valueOf(1));
            map.put("ownerId", this.f48368a.getId());
            if (!C26117w.m106865q(this.f48369b.getPuid())) {
                map.put(NoticeSettingsActivity.f70939V0, this.f48369b.getPuid());
            }
            map.put("cfid", String.valueOf(((FolderInfo) this.f48371d.getContents()).getCfid()));
            map.put("atTop", String.valueOf(0));
            map.put("data", C41243d.m166798a().m107913D(selectedResource));
            String strM87148lc = C21883s.m87148lc();
            e eVar = this.f48375h;
            if (eVar != null) {
                eVar.mo53577b();
            }
            C40496a.m164887c().mo31222a(new d(strM87148lc, map)).mo31205b(new c(selectedResource));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C14097a(Group group, Account userInfo, Activity activity) {
        this.f48370c = activity.getApplicationContext();
        this.f48372e = activity;
        this.f48368a = group;
        this.f48369b = userInfo;
    }

    /* renamed from: j */
    public void m54174j(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        ArrayList parcelableArrayList;
        e eVar;
        if (requestCode == 43690) {
            if (resultCode == -1 && (eVar = this.f48375h) != null) {
                eVar.mo53579d();
                return;
            }
            return;
        }
        if (requestCode == 43691) {
            if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null && (parcelableArrayList = bundleExtra.getParcelableArrayList("selectedCloudList")) != null && !parcelableArrayList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) it.next();
                    if (cloudDiskFile1 != null) {
                        arrayList.add(this.f48373f.m51764a(cloudDiskFile1, this.f48369b));
                    }
                }
                if (!arrayList.isEmpty()) {
                    m54177m(arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 43692 && resultCode == -1) {
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("listSelectedNote");
            ArrayList arrayList2 = new ArrayList();
            if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                Iterator it2 = parcelableArrayListExtra.iterator();
                while (it2.hasNext()) {
                    Note note = (Note) it2.next();
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(note);
                    noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                    noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                    noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                    if (note != null) {
                        arrayList2.add(this.f48373f.m51769h(noteInfoConvertFromNote));
                    }
                }
                if (!arrayList2.isEmpty()) {
                    m54177m(arrayList2);
                }
            }
        }
    }
}
