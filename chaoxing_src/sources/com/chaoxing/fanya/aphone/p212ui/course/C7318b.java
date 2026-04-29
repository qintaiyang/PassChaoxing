package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.FragmentContainerActivity;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.p219ui.UploadListActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.MyClassListFragment;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.p238ui.VideoSelectActivity;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import com.tencent.open.SocialConstants;
import de.C32535s;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p20.C38876c;
import p584ft.C33154n;
import p716kf.C35305a;
import p746lm.InterfaceC37478d;
import p899qv.C39327a;
import p963tb.C40267b;
import r40.InterfaceC39432g;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7318b {

    /* renamed from: A */
    public static final int f23246A = 65078;

    /* renamed from: B */
    public static final int f23247B = 65079;

    /* renamed from: C */
    public static final int f23248C = 65080;

    /* renamed from: D */
    public static final int f23249D = 9;

    /* renamed from: s */
    public static final String f23250s = "b";

    /* renamed from: t */
    public static final int f23251t = 65057;

    /* renamed from: u */
    public static final int f23252u = 65058;

    /* renamed from: v */
    public static final int f23253v = 65061;

    /* renamed from: w */
    public static final int f23254w = 65073;

    /* renamed from: x */
    public static final int f23255x = 65074;

    /* renamed from: y */
    public static final int f23256y = 65076;

    /* renamed from: z */
    public static final int f23257z = 65077;

    /* renamed from: a */
    public final String f23258a;

    /* renamed from: b */
    public final String f23259b;

    /* renamed from: c */
    public final MirrorConfig f23260c;

    /* renamed from: d */
    public Fragment f23261d;

    /* renamed from: e */
    public String f23262e;

    /* renamed from: f */
    public String f23263f;

    /* renamed from: g */
    public String f23264g;

    /* renamed from: h */
    public int f23265h;

    /* renamed from: i */
    public String f23266i;

    /* renamed from: j */
    public File f23267j;

    /* renamed from: k */
    public ArrayList<Uri> f23268k;

    /* renamed from: l */
    public C13436b f23269l;

    /* renamed from: m */
    public g f23270m;

    /* renamed from: n */
    public C23017d f23271n;

    /* renamed from: o */
    public h f23272o;

    /* renamed from: p */
    public boolean f23273p;

    /* renamed from: q */
    public String f23274q;

    /* renamed from: r */
    public C21592x.a f23275r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.b$a */
    public class a implements C40279a.h {
        public a() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d("本校云盘", item)) {
                C7318b c7318b = C7318b.this;
                c7318b.m27191v(1, c7318b.f23259b);
            } else if (C26117w.m106852d("公网云盘", item)) {
                C7318b.this.m27191v(0, "");
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.b$b */
    public class b implements C40279a.h {
        public b() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, C7318b.this.f23261d.getResources().getString(C8207R.string.pupop_window_local_file))) {
                C7318b.this.m27172A();
            } else if (C26117w.m106852d(item, C7318b.this.f23261d.getResources().getString(C8207R.string.pc_file))) {
                C7318b.this.m27190u();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.b$c */
    public class c implements Observer<List<Object>> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList == null || selectedCloudList.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : selectedCloudList) {
                if (obj instanceof CloudDiskFile1) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                    if (!C10355f0.m39491l0(cloudDiskFile1)) {
                        cloudDiskFile1.setResid("");
                        cloudDiskFile1.setPreview("");
                    }
                    arrayList.add(C7318b.this.f23269l.m51764a(cloudDiskFile1, AccountManager.m97946E().m97969F()));
                } else if (obj instanceof Resource) {
                    arrayList.add((Resource) obj);
                }
            }
            C7318b.this.m27177F(C41243d.m166798a().m107913D(arrayList));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.b$d */
    public class d implements C21592x.a {
        public d() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            if (!C22766f.m91330a(selectedResource)) {
                C7318b.this.m27177F(C41243d.m166798a().m107913D(selectedResource));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.b$e */
    public class e implements InterfaceC39534f<String> {
        public e() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    if (new JSONObject(response.m160413a()).getBoolean("status")) {
                        C6518a.m23606k(C7318b.this.f23261d.getContext(), C7318b.this.f23261d.getContext().getResources().getString(C8207R.string.add_success)).m23623s();
                    } else {
                        C6518a.m23606k(C7318b.this.f23261d.getContext(), C7318b.this.f23261d.getContext().getResources().getString(C8207R.string.add_fail)).m23623s();
                    }
                    C7318b.this.m27187q();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.b$f */
    public class f implements InterfaceC39534f<String> {
        public f() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    if (new JSONObject(response.m160413a()).getBoolean("status")) {
                        C6518a.m23606k(C7318b.this.f23261d.getContext(), C7318b.this.f23261d.getContext().getResources().getString(C8207R.string.add_success)).m23623s();
                    } else {
                        C6518a.m23606k(C7318b.this.f23261d.getContext(), C7318b.this.f23261d.getContext().getResources().getString(C8207R.string.add_fail)).m23623s();
                    }
                    C7318b.this.m27187q();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.b$g */
    public interface g {
        /* renamed from: I7 */
        void mo27022I7();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.b$h */
    public class h implements i {
        public h() {
        }

        public /* synthetic */ h(C7318b c7318b, a aVar) {
            this();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7318b.i
        /* renamed from: a */
        public void mo27197a(String json) {
            if (!C26117w.m106867s(json)) {
                try {
                    JSONObject jSONObject = new JSONObject(json);
                    ArrayList arrayList = new ArrayList();
                    CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
                    cloudDiskFile1.setSize(jSONObject.getString("datasize"));
                    cloudDiskFile1.setObjectId(jSONObject.getString("objectid"));
                    cloudDiskFile1.setIsfile(true);
                    cloudDiskFile1.setSuffix(jSONObject.getString("type"));
                    cloudDiskFile1.setName(jSONObject.getString("name"));
                    arrayList.add(C13436b.m51763g().m51764a(cloudDiskFile1, AccountManager.m97946E().m97969F()));
                    C7318b.this.m27177F(C41243d.m166798a().m107913D(arrayList));
                } catch (Exception e11) {
                    C6335d.m22919d().mo22908e(C7318b.f23250s, (String) null, e11);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.b$i */
    public interface i {
        /* renamed from: a */
        void mo27197a(String json);
    }

    public C7318b(Fragment fragment, String courseId, String courseName, String mRootId, String unitId, int isMirror, String fid) {
        this.f23268k = new ArrayList<>();
        this.f23273p = false;
        this.f23275r = new d();
        this.f23261d = fragment;
        this.f23262e = courseId;
        this.f23258a = courseName;
        this.f23263f = mRootId;
        this.f23264g = unitId;
        this.f23265h = isMirror;
        this.f23259b = fid;
        this.f23260c = new MirrorConfig(fid, isMirror, "");
        this.f23269l = C13436b.m51763g();
        C23017d c23017d = new C23017d();
        this.f23271n = c23017d;
        c23017d.m92387U(isMirror);
        this.f23271n.m92386T(fid);
        this.f23272o = new h(this, null);
    }

    /* renamed from: p */
    public void m27186p(int requestCode, int resultCode, Intent data, View parentView) {
        Parcelable[] parcelableArrayExtra;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        List<Uri> imageUris;
        if (resultCode != -1) {
            return;
        }
        if (requestCode == 65057) {
            this.f23268k.clear();
            JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
            if (jCameraResult == null || jCameraResult.getOptMode() != 1 || (imageUris = jCameraResult.getImageUris()) == null || imageUris.isEmpty()) {
                return;
            }
            this.f23268k.addAll(imageUris);
            this.f23271n.m92409z(this.f23261d, this.f23260c, imageUris, f23255x);
            return;
        }
        if (requestCode == 65058 && data != null) {
            if (resultCode == -1) {
                List<Uri> selectedList = AlbumSelector.m27595e(data).getSelectedList();
                if (selectedList.isEmpty()) {
                    return;
                }
                m27179I(selectedList);
                return;
            }
            return;
        }
        if (requestCode == 65074 && data != null) {
            try {
                this.f23268k.clear();
                ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("data");
                ArrayList arrayList = new ArrayList();
                Iterator it = parcelableArrayListExtra.iterator();
                while (it.hasNext()) {
                    arrayList.add(C13436b.m51763g().m51764a((CloudDiskFile1) it.next(), AccountManager.m97946E().m97969F()));
                }
                if (C22766f.m91330a(arrayList)) {
                    return;
                }
                m27177F(C41243d.m166798a().m107913D(arrayList));
                return;
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(f23250s, (String) null, e11);
                return;
            }
        }
        if (requestCode == 65061 && data != null) {
            String stringExtra = data.getStringExtra("_note_data_holder_id");
            ArrayList arrayList2 = new ArrayList();
            if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                arrayList2.addAll(selectNoteData);
            }
            ArrayList arrayList3 = new ArrayList();
            if (C22766f.m91330a(arrayList2)) {
                return;
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Parcelable parcelable = (Parcelable) it2.next();
                if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote((Note) parcelable);
                    noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                    noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                    noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                    arrayList3.add(C13436b.m51763g().m51769h(noteInfoConvertFromNote));
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            m27177F(C41243d.m166798a().m107913D(arrayList3));
            return;
        }
        if (requestCode == 65076) {
            if (resultCode != -1 || data == null || (parcelableArrayExtra = data.getParcelableArrayExtra("files")) == null || parcelableArrayExtra.length <= 0) {
                return;
            }
            CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
            ArrayList arrayList4 = new ArrayList();
            for (CxFile cxFile : cxFileArr) {
                arrayList4.add(cxFile.uri());
            }
            UploadParams uploadParams = new UploadParams();
            uploadParams.setDestination("/Upload-Files");
            uploadParams.setMode(2);
            uploadParams.setMirrorConfig(this.f23260c);
            this.f23261d.startActivityForResult(C10363n.m39540a(this.f23261d.getContext(), arrayList4, uploadParams), 65080);
            return;
        }
        if (requestCode == 65080) {
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("data");
            if (C22766f.m91330a(parcelableArrayListExtra2)) {
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it3 = parcelableArrayListExtra2.iterator();
            while (it3.hasNext()) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) it3.next();
                if (cloudDiskFile1 != null) {
                    arrayList5.add(this.f23269l.m51764a(cloudDiskFile1, AccountManager.m97946E().m97969F()));
                }
            }
            m27177F(C41243d.m166798a().m107913D(arrayList5));
            return;
        }
        if (requestCode == 65073 && data != null) {
            this.f23271n.m92376J(this.f23261d.getActivity(), Uri.parse(data.getStringExtra("video_uri")), this.f23272o, parentView);
            return;
        }
        if (requestCode == 65077 && data != null) {
            m27185o(data);
            return;
        }
        if (requestCode == 65079 && resultCode == -1 && data != null) {
            ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("attachmentList");
            ArrayList arrayList6 = new ArrayList();
            if (parcelableArrayListExtra3 == null || parcelableArrayListExtra3.isEmpty()) {
                return;
            }
            Iterator it4 = parcelableArrayListExtra3.iterator();
            while (it4.hasNext()) {
                Attachment attachment = (Attachment) it4.next();
                if (attachment.getAtt_micro_course() != null) {
                    arrayList6.add(ForwardHeader.m51629y(attachment, null));
                }
            }
            if (arrayList6.isEmpty()) {
                return;
            }
            m27177F(C41243d.m166798a().m107913D(arrayList6));
        }
    }

    /* renamed from: G */
    public static void m27161G(Fragment mFragment, int other_requestCode) {
        Intent intent = new Intent(mFragment.getContext(), (Class<?>) VideoSelectActivity.class);
        intent.putExtra(AndroidReferenceMatchers.MEIZU, 3);
        intent.putExtra("compress", false);
        intent.putExtra("limitVideoSize", false);
        mFragment.startActivityForResult(intent, other_requestCode);
    }

    /* renamed from: r */
    public static List<String> m27171r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000019");
        arrayList.add("100000020");
        arrayList.add("100000021");
        arrayList.add("100000015");
        arrayList.add("100000028");
        arrayList.add("100000022");
        arrayList.add("100000026");
        return arrayList;
    }

    /* renamed from: A */
    public final void m27172A() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22694g(10).m22691d();
        Intent intent = new Intent(this.f23261d.getContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        this.f23261d.startActivityForResult(intent, 65076);
    }

    /* renamed from: C */
    public final void m27174C() {
        Intent intent = new Intent(this.f23261d.getContext(), (Class<?>) FragmentContainerActivity.class);
        intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, NoteListResultFragment.class.getName());
        intent.putExtra("choiceModel", true);
        intent.putExtra("limitCount", 10);
        intent.putExtra(C10883e.f36843a, C10883e.f36826J);
        this.f23261d.startActivityForResult(intent, 65061);
    }

    /* renamed from: D */
    public final void m27175D() {
        Intent intentM84927ya = ResourceSelectorFragment.m84927ya(this.f23261d.getContext(), ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false, 100);
        C21592x.m85366d().m85374i(this.f23275r);
        this.f23261d.startActivity(intentM84927ya);
    }

    /* renamed from: E */
    public void m27176E(g callBack) {
        this.f23270m = callBack;
    }

    /* renamed from: F */
    public void m27177F(String resourceStr) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("selectInfo", resourceStr);
            m27192w(jSONObject.toString());
            C6335d.m22919d().mo22907e(f23250s, jSONObject.toString());
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(f23250s, (String) null, e11);
        }
    }

    /* renamed from: H */
    public final void m27178H() {
        new C38876c(this.f23261d).m158743q("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.fanya.aphone.ui.course.a
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C7318b.m27162a(this.f23245a, (Boolean) obj);
            }
        });
    }

    /* renamed from: I */
    public final void m27179I(List<Uri> list) {
        UploadListActivity.m40963r6(this.f23261d, list, this.f23260c, f23255x);
    }

    /* renamed from: j */
    public final void m27180j(View parentView) {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this.f23261d.getContext(), m27188s());
        c40279a.m163576z(parentView);
        c40279a.m163574x(new b());
    }

    /* renamed from: k */
    public final void m27181k() {
        this.f23261d.startActivityForResult(new Intent(this.f23261d.getContext(), (Class<?>) NoteLinkerActivity.class), 65077);
    }

    /* renamed from: l */
    public void m27182l(String item, View parentView) {
        if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_aubum))) {
            m27173B();
            return;
        }
        if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_take_pic))) {
            m27178H();
            return;
        }
        if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_note))) {
            m27174C();
            return;
        }
        if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_my))) {
            m27175D();
            return;
        }
        if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_yun_pan))) {
            if (this.f23265h == 1) {
                m27184n(parentView);
                return;
            } else {
                m27191v(0, "");
                return;
            }
        }
        if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_mirror_yun_pan))) {
            return;
        }
        if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_resource))) {
            m27195z();
            return;
        }
        if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_file))) {
            m27180j(parentView);
            return;
        }
        if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_linker))) {
            m27181k();
        } else if (C26117w.m106852d(item, this.f23261d.getString(C7662R.string.course_teach_res_lib))) {
            m27194y();
        } else if (C26117w.m106852d(item, this.f23261d.getString(C8207R.string.attach_microcourse))) {
            m27183m();
        }
    }

    /* renamed from: m */
    public final void m27183m() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelableArrayList("mSelectedFixedItemList", new ArrayList<>());
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C8107h.m31050e(this.f23261d, MyClassListFragment.class, bundle, 65079);
    }

    /* renamed from: n */
    public final void m27184n(View view) {
        C40279a c40279a = new C40279a();
        c40279a.m163562l(this.f23261d.getContext(), m27189t(), true);
        c40279a.m163574x(new a());
        c40279a.m163576z(view);
    }

    /* renamed from: o */
    public final void m27185o(Intent data) {
        String stringExtra = data.getStringExtra("title");
        String stringExtra2 = data.getStringExtra("text");
        String stringExtra3 = data.getStringExtra(SocialConstants.PARAM_IMG_URL);
        String stringExtra4 = data.getStringExtra("linker_url");
        ResWeb resWeb = new ResWeb();
        resWeb.setResTitle(stringExtra + "");
        resWeb.setResContent(stringExtra2 + "");
        resWeb.setResLogo(stringExtra3 + "");
        resWeb.setResUrl(stringExtra4 + "");
        resWeb.setToolbarType(2);
        Resource resource = new Resource();
        resource.setCataid("100000015");
        resource.setKey(stringExtra4.lastIndexOf("/") == stringExtra4.length() + (-1) ? C33154n.m134641f(stringExtra4.substring(0, stringExtra4.length() - 1)) : C33154n.m134641f(stringExtra4));
        resource.setContent(C41243d.m166798a().m107914E(resWeb, ResWeb.class));
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m27177F(C41243d.m166798a().m107913D(arrayList));
    }

    /* renamed from: q */
    public final void m27187q() {
        g gVar = this.f23270m;
        if (gVar != null) {
            gVar.mo27022I7();
        }
    }

    /* renamed from: s */
    public final List<String> m27188s() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(this.f23261d.getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(this.f23261d.getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* renamed from: t */
    public final List<String> m27189t() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("本校云盘");
        arrayList.add("公网云盘");
        return arrayList;
    }

    /* renamed from: u */
    public final void m27190u() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140488s(C2987b.m4496q(this.f23260c.getFid(), this.f23260c.getIsMirror()), null, 10, "", this.f23260c.getFid()));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this.f23261d.getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f23261d.startActivity(intent);
    }

    /* renamed from: v */
    public final void m27191v(int isMirror, String fid) {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(10);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setTitleClickAble(0);
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(m27171r());
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setIsMirror(isMirror);
        cloudSelectRules.setFid(fid);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(this.f23261d, cloudSelectRules).observe(this.f23261d, new c());
    }

    /* renamed from: w */
    public void m27192w(String dataStr) {
        try {
            if (this.f23273p) {
                ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154163m1(this.f23262e, this.f23263f, dataStr, this.f23274q).mo160392i(new e());
            } else {
                ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154180s0(this.f23262e, this.f23263f, dataStr).mo160392i(new f());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: x */
    public final void m27193x() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52641p(257);
        C23913a c23913aM97492h0 = C23913a.m97492h0();
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (c23913aM97492h0 != null && c23913aM97492h0.m97565n0() == 1) {
            c13697b.m52640o("正在录音，请稍后再试");
        }
        JCameraActivity.m58701k6(this.f23261d, c13697b.m52626a(), 65057);
    }

    /* renamed from: y */
    public final void m27194y() {
        try {
            Intent intent = new Intent(this.f23261d.getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("url", C21883s.m87248s7(this.f23262e, URLEncoder.encode(this.f23258a, "utf-8")));
            intent.putExtra("useClientTool", 1);
            this.f23261d.startActivityForResult(intent, 65078);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: z */
    public final void m27195z() {
        Intent intent = new Intent(this.f23261d.getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("url", C21883s.m86603A7());
        intent.putExtra("useClientTool", 1);
        this.f23261d.startActivity(intent);
    }

    /* renamed from: a */
    public static /* synthetic */ void m27162a(C7318b c7318b, Boolean bool) {
        c7318b.getClass();
        if (bool.booleanValue()) {
            c7318b.m27193x();
        } else {
            C6518a.m23605j(c7318b.f23261d.getContext(), C25727R.string.fz_permission_camera).m23623s();
        }
    }

    /* renamed from: B */
    public final void m27173B() {
        AlbumSelector.m27593c().m27601d(2).m27604g(9).m27605h(true).m27603f(this.f23268k).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this.f23261d, 65058);
    }

    public C7318b(Fragment fragment, String courseId, String courseName, String mRootId, String unitId, int isMirror, String fid, boolean isFromKnowledgeGraph, String microTopicId) {
        this.f23268k = new ArrayList<>();
        this.f23273p = false;
        this.f23275r = new d();
        this.f23261d = fragment;
        this.f23262e = courseId;
        this.f23258a = courseName;
        this.f23263f = mRootId;
        this.f23264g = unitId;
        this.f23265h = isMirror;
        this.f23259b = fid;
        this.f23273p = isFromKnowledgeGraph;
        this.f23274q = microTopicId;
        this.f23260c = new MirrorConfig(fid, isMirror, "");
        this.f23269l = C13436b.m51763g();
        C23017d c23017d = new C23017d();
        this.f23271n = c23017d;
        c23017d.m92387U(isMirror);
        this.f23271n.m92386T(fid);
        this.f23272o = new h(this, null);
    }
}
