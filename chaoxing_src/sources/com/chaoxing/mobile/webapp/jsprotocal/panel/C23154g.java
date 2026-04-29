package com.chaoxing.mobile.webapp.jsprotocal.panel;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import ax.C2815a;
import be.C2947a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.ThirdCloudData;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.exam.collect.C12178b;
import com.chaoxing.mobile.fanya.C12276j;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.C15916q;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.AudioRecordActivity;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ResCourseFragment;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.BottomTool;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.RightConfig;
import com.chaoxing.mobile.webapp.ToolInfo;
import com.chaoxing.mobile.webapp.ToolType;
import com.chaoxing.mobile.webapp.ViewOnClickListenerC22876a;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.chaoxing.mobile.webapp.jsprotocal.course.C22984e;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.tencent.open.SocialConstants;
import ie.C33960f;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p047bk.C2987b;
import p1063wv.C41243d;
import p20.C38876c;
import p584ft.C33154n;
import p716kf.C35305a;
import p740le.C37442g;
import p899qv.C39327a;
import p983ub.C40492a;
import r40.InterfaceC39432g;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SELECT_OPTION_BAR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23154g extends AbstractC22898a {

    /* renamed from: E */
    public static final int f85485E = 65057;

    /* renamed from: F */
    public static final int f85486F = 65058;

    /* renamed from: G */
    public static final int f85487G = 65061;

    /* renamed from: H */
    public static final int f85488H = 65062;

    /* renamed from: I */
    public static final int f85489I = 65064;

    /* renamed from: J */
    public static final int f85490J = 65065;

    /* renamed from: K */
    public static int f85491K = 65072;

    /* renamed from: L */
    public static int f85492L = 65073;

    /* renamed from: M */
    public static int f85493M = 65074;

    /* renamed from: N */
    public static final int f85494N = 65076;

    /* renamed from: O */
    public static final int f85495O = 65077;

    /* renamed from: P */
    public static final int f85496P = 65078;

    /* renamed from: Q */
    public static final int f85497Q = 65079;

    /* renamed from: R */
    public static final int f85498R = 65080;

    /* renamed from: S */
    public static int f85499S = 65081;

    /* renamed from: T */
    public static final int f85500T = 65088;

    /* renamed from: U */
    public static int f85501U = 3;

    /* renamed from: V */
    public static int f85502V = 7;

    /* renamed from: W */
    public static int f85503W = 8;

    /* renamed from: A */
    public C21592x.a f85504A;

    /* renamed from: B */
    public C14123t.a f85505B;

    /* renamed from: C */
    public double f85506C;

    /* renamed from: D */
    public boolean f85507D;

    /* renamed from: k */
    public int f85508k;

    /* renamed from: l */
    public int f85509l;

    /* renamed from: m */
    public ArrayList<Uri> f85510m;

    /* renamed from: n */
    public String f85511n;

    /* renamed from: o */
    public File f85512o;

    /* renamed from: p */
    public ViewOnClickListenerC22876a f85513p;

    /* renamed from: q */
    public C23017d f85514q;

    /* renamed from: r */
    public Handler f85515r;

    /* renamed from: s */
    public int f85516s;

    /* renamed from: t */
    public List<BottomTool> f85517t;

    /* renamed from: u */
    public int f85518u;

    /* renamed from: v */
    public String f85519v;

    /* renamed from: w */
    public String f85520w;

    /* renamed from: x */
    public String f85521x;

    /* renamed from: y */
    public int f85522y;

    /* renamed from: z */
    public MirrorConfig f85523z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.g$a */
    public class a extends C2815a<List<BottomTool>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.g$b */
    public class b implements ViewOnClickListenerC22876a.d {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x00a9  */
        @Override // com.chaoxing.mobile.webapp.ViewOnClickListenerC22876a.d
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo91866a(BottomTool item) {
            double d11;
            int i11;
            int i12;
            int i13;
            int i14;
            int clickRecord;
            if (C26117w.m106852d(item.getName(), ToolType.cx_image.name())) {
                C23154g.this.f85516s = item.getInfo().getCamera();
                C23154g.this.m92923F0(item);
                C12178b.m46969d().m46970a(C23365x.m93659c().m93663e(C23154g.this.m91910k()), "bottom_panel_cx_image");
            } else {
                if (C26117w.m106852d(item.getName(), ToolType.cx_camera.name())) {
                    C12178b.m46969d().m46970a(C23365x.m93659c().m93663e(C23154g.this.m91910k()), "bottom_panel_cx_camera");
                    int i15 = 257;
                    if (item.getInfo() != null) {
                        C23154g.this.f85516s = item.getInfo().getCamera();
                        if (item.getInfo().getCamera() != 3) {
                            if (item.getInfo().getCamera() != 4) {
                                if (item.getInfo().getCamera() != 7) {
                                    if (item.getInfo().getCamera() == 8 && item.getInfo().getCaptureType() != 0) {
                                        if (item.getInfo().getCaptureType() == 1) {
                                            i15 = 258;
                                        } else if (item.getInfo().getCaptureType() == 2) {
                                            i15 = 260;
                                        }
                                    }
                                }
                            }
                        }
                        int cameraQuality = item.getInfo().getCameraQuality();
                        int saveGallery = item.getInfo().getSaveGallery();
                        double compressQuality = item.getInfo().getCompressQuality();
                        int maxVideoDuration = item.getInfo().getMaxVideoDuration();
                        clickRecord = item.getInfo().getClickRecord();
                        d11 = compressQuality;
                        i13 = saveGallery;
                        i12 = cameraQuality;
                        i11 = i15;
                        i14 = maxVideoDuration;
                    } else {
                        d11 = -1.0d;
                        i11 = 257;
                        i12 = 2;
                        i13 = 1;
                        i14 = 0;
                        clickRecord = 0;
                    }
                    C23154g.this.f85514q.m92394k(C23154g.this.m91910k(), 9, 0, i11, i12, i13, d11, i14, clickRecord, 65057);
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_note.name())) {
                    C23154g.this.f85522y = item.getInfo() != null ? item.getInfo().getCanSelectFile() : 0;
                    C23154g c23154g = C23154g.this;
                    c23154g.m92877G0(c23154g.f85522y);
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_subscribe.name())) {
                    C23154g.this.m92879H0();
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_cloud.name())) {
                    C12178b.m46969d().m46970a(C23365x.m93659c().m93663e(C23154g.this.m91910k()), "bottom_panel_cx_cloud");
                    C23154g.this.m92920y0(item);
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_video.name())) {
                    C23017d.m92360W(C23154g.this.m91910k(), C23154g.f85491K, C23154g.f85492L);
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_file.name())) {
                    C12178b.m46969d().m46970a(C23365x.m93659c().m93663e(C23154g.this.m91910k()), "bottom_panel_cx_file");
                    C23154g.this.m92910l0(item);
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_record.name())) {
                    C23154g.this.m92884L0(item);
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_group.name())) {
                    C23154g.this.m92912o0(item);
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_organization_chat.name())) {
                    C23154g.this.m92913p0(item);
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_copy_link.name())) {
                    C23154g.this.m92911m0();
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_chapter.name())) {
                    C23154g.this.m92909k0(item);
                } else if (C26117w.m106852d(item.getName(), ToolType.cx_web.name())) {
                    if (C26117w.m106852d(item.getInfo().getTitle(), C23154g.this.f84530a.getString(C8207R.string.attach_resource))) {
                        C23154g.this.m92872A0();
                    } else {
                        C23154g.this.m92874C0(item);
                    }
                }
            }
            if (C23154g.this.f84530a == null || C23154g.this.f84530a.isFinishing()) {
                return;
            }
            C23154g.this.f85513p.m91860c();
        }

        @Override // com.chaoxing.mobile.webapp.ViewOnClickListenerC22876a.d
        /* renamed from: b */
        public void mo91867b(RightConfig config) {
            C23154g.this.f85513p.m91860c();
            C23154g.this.f84533d.m106535e(config.getOption());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.g$c */
    public class c implements C13188j0.a {
        public c() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            C23154g.this.m92875D0(course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.g$d */
    public class d implements C21592x.a {
        public d() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            C23154g.this.f85514q.m92372F(selectedResource, C23154g.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.g$e */
    public class e implements C14123t.a {
        public e() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            C23154g.this.f85514q.m92398o(selectedGroup, C23154g.this);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            C23154g.this.f85514q.m92398o(selectedGroup, C23154g.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.g$f */
    public class f implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ BottomTool f85529a;

        public f(final BottomTool val$bottomTool) {
            this.f85529a = val$bottomTool;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, C23154g.this.f84530a.getResources().getString(C8207R.string.pupop_window_local_file))) {
                C23154g.this.m92873B0();
            } else if (C26117w.m106852d(item, C23154g.this.f84530a.getResources().getString(C8207R.string.pc_file))) {
                C23154g.this.m92919x0(this.f85529a);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.g$g */
    public class g implements Observer<List<Object>> {
        public g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                C23154g.this.f85514q.m92382P(selectedCloudList, C23154g.this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.g$h */
    public class h implements Observer<List<Object>> {
        public h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                C23154g.this.f85514q.m92382P(selectedCloudList, C23154g.this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A0 */
    public void m92872A0() {
        Intent intent = new Intent(this.f84530a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("url", C21883s.m86603A7());
        intent.putExtra("useClientTool", 1);
        this.f84531b.startActivityForResult(intent, 65065);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B0 */
    public void m92873B0() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(m91910k().requireContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        m91904D(intent, 65076);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D0 */
    public void m92875D0(Course course, ArrayList<Knowledge> chapterList) {
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject = new JSONObject();
            jSONObject2.put("id", course.f23564id);
            jSONObject2.put("imageurl", course.imageurl);
            jSONObject2.put("name", course.name);
            JSONArray jSONArray = new JSONArray();
            if (chapterList != null && !chapterList.isEmpty()) {
                Iterator<Knowledge> it = chapterList.iterator();
                while (it.hasNext()) {
                    Knowledge next = it.next();
                    JSONObject jSONObject3 = new JSONObject();
                    String strM164724W0 = C40492a.m164724W0("", course.f23564id, next.f23564id, 0, 1, "false", "");
                    jSONObject3.put("id", next.f23564id);
                    jSONObject3.put("name", next.name);
                    jSONObject3.put("label", next.label);
                    jSONObject3.put("url", strM164724W0);
                    jSONObject3.put("layer", next.layer);
                    jSONArray.put(jSONObject3);
                }
            }
            jSONObject2.put("chapterList", jSONArray);
            jSONObject.put("selectInfo", jSONObject2.toString());
        } catch (JSONException e11) {
            e = e11;
        }
        try {
            m91917r("CLIENT_LESSON_CHOOSECHPATER", jSONObject.toString());
        } catch (JSONException e12) {
            e = e12;
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G0 */
    public void m92877G0(int canselectFile) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putInt("limitCount", 10);
        if (canselectFile == 0) {
            bundle.putInt(C10883e.f36843a, C10883e.f36826J);
        }
        C8107h.m31050e(this.f84531b, NoteListResultFragment.class, bundle, 65061);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public void m92879H0() {
        Intent intentM84927ya = ResourceSelectorFragment.m84927ya(this.f84530a, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false, 20);
        if (intentM84927ya != null) {
            this.f84531b.startActivityForResult(intentM84927ya, 65062);
        }
        C21592x.m85366d().m85374i(this.f85504A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public void m92884L0(BottomTool tool) {
        Intent intent = new Intent(this.f84530a, (Class<?>) AudioRecordActivity.class);
        Bundle bundle = new Bundle();
        if (tool.getInfo() != null) {
            bundle.putInt("from", tool.getInfo().getFrom());
        }
        bundle.putString("record_uuid", this.f85519v);
        bundle.putString("uploadConfig", this.f85521x);
        bundle.putString("uploadParams", this.f85520w);
        bundle.putParcelable("mirrorConfig", this.f85523z);
        intent.putExtras(bundle);
        this.f84531b.startActivityForResult(intent, 65077);
        this.f84530a.overridePendingTransition(0, 0);
    }

    /* renamed from: M0 */
    private void m92886M0() {
        new C38876c((FragmentActivity) m91909j()).m158743q("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.webapp.jsprotocal.panel.f
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C23154g.m92876G(this.f85484a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l0 */
    public void m92910l0(BottomTool bottomTool) {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this.f84530a, m92917u0());
        c40279a.m163576z(this.f84536g);
        c40279a.m163574x(new f(bottomTool));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m0 */
    public void m92911m0() {
        m91910k().startActivityForResult(new Intent(m91909j(), (Class<?>) NoteLinkerActivity.class), 65079);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p0 */
    public void m92913p0(BottomTool item) {
        Intent intent = new Intent(m91909j(), (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        if (item.getInfo() != null) {
            intent.putExtra("maxcount", item.getInfo().getMaxSelectLimitCount());
        }
        m91910k().startActivityForResult(intent, 65078);
    }

    /* renamed from: q0 */
    private void m92914q0(Intent data) {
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
        this.f85514q.m92372F(arrayList, this);
    }

    /* renamed from: r0 */
    private BottomTool m92915r0(String type, String name, String logo) {
        BottomTool bottomTool = new BottomTool();
        bottomTool.setName(type);
        ToolInfo toolInfo = new ToolInfo();
        toolInfo.setLogo(logo);
        toolInfo.setTitle(name);
        bottomTool.setInfo(toolInfo);
        if (!C26117w.m106852d(type, ToolType.cx_image.name()) && !C26117w.m106852d(type, ToolType.cx_camera.name())) {
            return bottomTool;
        }
        toolInfo.setCamera(this.f85516s);
        return bottomTool;
    }

    /* renamed from: t0 */
    private BottomTool m92916t0(BottomTool bottomTool, String type, String name, String logo) {
        if (bottomTool == null) {
            return new BottomTool();
        }
        bottomTool.setName(type);
        ToolInfo info = bottomTool.getInfo();
        if (info == null) {
            info = new ToolInfo();
        }
        info.setLogo(logo);
        info.setTitle(name);
        bottomTool.setInfo(info);
        return bottomTool;
    }

    /* renamed from: u0 */
    private List<String> m92917u0() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(this.f84530a.getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(this.f84530a.getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* renamed from: v0 */
    private List<BottomTool> m92918v0() {
        ArrayList arrayList = new ArrayList();
        for (BottomTool bottomTool : this.f85517t) {
            if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_camera.name())) {
                arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_take_pic), "photograph_icon"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_image.name())) {
                arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_picture), "image_icon"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_cloud.name())) {
                arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_yun_pan), "item_att_cloud_file"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_file.name())) {
                arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_file), "item_att_file"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_record.name())) {
                arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_voice), "item_voice"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_video.name())) {
                arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_video), "item_chat_video"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_subscribe.name())) {
                arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_my), "item_chat_my"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_note.name())) {
                if (C39327a.f143003I) {
                    arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_note), "item_chat_note"));
                }
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_group.name())) {
                arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_grouplist), "item_wechat"));
            } else if (!C26117w.m106852d(bottomTool.getName(), ToolType.cx_organization_chat.name())) {
                if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_copy_link.name())) {
                    arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_linker), "item_chat_linkers"));
                } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_chapter.name())) {
                    arrayList.add(m92916t0(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_select_chapter), "item_chat_knowledge"));
                } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_web.name())) {
                    arrayList.add(bottomTool);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public void m92919x0(BottomTool item) {
        WebViewerParams webViewerParams = new WebViewerParams();
        StringBuilder sb2 = new StringBuilder();
        if (item.getInfo() != null) {
            item.getInfo().getMaxSelectLimitCount();
            if (C33960f.m137141q(item.getInfo().getSupports())) {
                for (int i11 = 0; i11 < item.getInfo().getSupports().size(); i11++) {
                    String str = item.getInfo().getSupports().get(i11);
                    if (i11 == item.getInfo().getSupports().size() - 1) {
                        sb2.append(str);
                    } else {
                        sb2.append(str + ",");
                    }
                }
            }
        }
        webViewerParams.setUrl(C35305a.m140486q(C2987b.m4497r(this.f85523z.getFid(), this.f85523z.getIsMirror(), this.f85523z.getMirrorConfig()), null, 10, sb2.toString()));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this.f84530a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f84531b.startActivityForResult(intent, 65064);
    }

    /* renamed from: z0 */
    private void m92921z0() {
        if (ContextCompat.checkSelfPermission(this.f84530a, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f84530a, new String[]{"android.permission.CAMERA"}, 0);
            return;
        }
        String strM61442h = C15916q.m61442h();
        this.f85511n = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + C19747o.f72588d;
        File file = new File(strM61442h, this.f85511n);
        this.f85512o = file;
        if (!file.getParentFile().exists()) {
            this.f85512o.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(this.f84530a, C0112b.m560a() + ".appFileProvider", this.f85512o);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        m91910k().startActivityForResult(intent, 65057);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: F0 */
    public final void m92923F0(BottomTool item) {
        int maxImageCount = this.f85509l;
        if (item != null && item.getInfo() != null && item.getInfo().getMaxImageCount() > 0) {
            maxImageCount = item.getInfo().getMaxImageCount();
        }
        this.f85506C = item.getInfo().getCompressQuality();
        AlbumSelector.m27593c().m27604g(maxImageCount).m27605h(true).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(m91910k(), 65058);
    }

    /* renamed from: J0 */
    public void m92924J0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000017");
        Intent intentM84850Ba = ResourceSelectorFragment.m84850Ba(m91909j(), ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false, arrayList, null, 0, false);
        C21592x.m85366d().m85374i(this.f85504A);
        m91910k().startActivity(intentM84850Ba);
    }

    /* renamed from: K0 */
    public void m92925K0(int showToolBar, RightConfig config) throws Resources.NotFoundException {
        new ArrayList();
        List<BottomTool> listM92926w0 = this.f85517t.isEmpty() ? m92926w0() : m92918v0();
        if (listM92926w0 == null || listM92926w0.isEmpty()) {
            return;
        }
        ViewOnClickListenerC22876a viewOnClickListenerC22876a = new ViewOnClickListenerC22876a(showToolBar == 1, config, true);
        this.f85513p = viewOnClickListenerC22876a;
        viewOnClickListenerC22876a.m91862e(new b());
        View view = this.f84536g;
        if (view != null) {
            this.f85513p.m91864g(this.f84530a, view, listM92926w0);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        ArrayList<CloudDiskFile1> parcelableArrayListExtra;
        Parcelable[] parcelableArrayExtra;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 65057) {
            if (resultCode != -1 || data == null) {
                return;
            }
            this.f85510m.clear();
            JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
            if (jCameraResult != null) {
                if (jCameraResult.getOptMode() != 1) {
                    Uri videoUri = jCameraResult.getVideoUri();
                    int i11 = this.f85516s;
                    if (i11 != f85503W) {
                        this.f85514q.m92378L(this.f84530a, this.f85523z, videoUri, i11, 0L, this);
                        return;
                    } else {
                        this.f85510m.add(videoUri);
                        this.f85514q.m92401r(m91910k(), this.f85523z, this.f85510m, f85499S, this.f85520w, this.f85521x);
                        return;
                    }
                }
                List<Uri> imageUris = jCameraResult.getImageUris();
                if (imageUris == null || imageUris.isEmpty()) {
                    return;
                }
                this.f85510m.addAll(imageUris);
                if (this.f85516s == f85503W) {
                    this.f85514q.m92401r(m91910k(), this.f85523z, this.f85510m, f85499S, this.f85520w, this.f85521x);
                    return;
                } else {
                    this.f85514q.m92367A(m91910k(), this.f85523z, this.f85510m, f85493M, this.f85520w, this.f85521x);
                    return;
                }
            }
            return;
        }
        if (requestCode == 65058) {
            if (resultCode != -1 || data == null) {
                if (resultCode == 0) {
                    C2947a.m4223g(C22984e.f84846m).postValue("102");
                    return;
                }
                return;
            }
            AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
            if (albumResultM27595e == null || albumResultM27595e.getSelectedList() == null) {
                return;
            }
            List<Uri> selectedList = albumResultM27595e.getSelectedList();
            this.f85507D = albumResultM27595e.isChooseOriginal();
            this.f85510m.clear();
            this.f85510m.addAll(selectedList);
            int i12 = this.f85516s;
            if (i12 == f85501U) {
                this.f85514q.m92408y(m91910k(), this.f85523z, this.f85507D ? 1.0d : this.f85506C, this.f85510m, f85493M, this.f85520w, this.f85521x);
                return;
            } else if (i12 == f85503W) {
                this.f85514q.m92400q(m91910k(), this.f85523z, 1.0d, this.f85510m, f85499S, this.f85520w, this.f85521x);
                return;
            } else {
                this.f85514q.m92368B(m91909j(), this.f85510m, this);
                return;
            }
        }
        if (requestCode == 65061) {
            if (resultCode != -1 || data == null) {
                return;
            }
            String stringExtra = data.getStringExtra("_note_data_holder_id");
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                arrayList.addAll(selectNoteData);
            }
            this.f85514q.m92370D(this.f84530a, arrayList, this, this.f85522y);
            return;
        }
        if (requestCode == 65076) {
            if (resultCode != -1 || data == null || (parcelableArrayExtra = data.getParcelableArrayExtra("files")) == null || parcelableArrayExtra.length <= 0) {
                return;
            }
            CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
            ArrayList arrayList2 = new ArrayList();
            int length = cxFileArr.length;
            while (i < length) {
                arrayList2.add(cxFileArr[i].uri());
                i++;
            }
            UploadParams uploadParams = new UploadParams();
            uploadParams.setDestination("/Upload-Files");
            uploadParams.setUploadParams(this.f85520w);
            uploadParams.setUploadConfig(this.f85521x);
            uploadParams.setMode(2);
            uploadParams.setMirrorConfig(this.f85523z);
            m91904D(C10363n.m39540a(m91910k().getContext(), arrayList2, uploadParams), f85500T);
            return;
        }
        if (requestCode == 65088) {
            if (resultCode != -1 || data == null || (parcelableArrayListExtra = data.getParcelableArrayListExtra("data")) == null || parcelableArrayListExtra.isEmpty()) {
                return;
            }
            this.f85514q.m92383Q(parcelableArrayListExtra, this);
            return;
        }
        if (requestCode == 65064) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m91917r("CLIENT_WEB_EXTRAINFO", data.getStringExtra("value"));
            return;
        }
        if (requestCode == 65065) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m91917r("CLIENT_WEB_EXTRAINFO", data.getStringExtra("value"));
            return;
        }
        if (requestCode == f85491K) {
            if (resultCode != -1 || data == null) {
                return;
            }
            this.f85514q.m92381O(this.f84530a, this.f85523z, data.getData(), this, this.f85521x, this.f85520w);
            return;
        }
        if (requestCode == f85492L) {
            if (resultCode != -1 || data == null) {
                return;
            }
            this.f85514q.m92381O(this.f84530a, this.f85523z, Uri.parse(data.getStringExtra("video_uri")), this, this.f85521x, this.f85520w);
            return;
        }
        if (requestCode == f85493M) {
            if (resultCode == -1 && data != null) {
                this.f85514q.m92404u(data.getStringExtra("images"), this.f85516s, this);
                this.f85510m.clear();
                return;
            } else {
                if (resultCode == 0) {
                    C2947a.m4223g(C22984e.f84846m).postValue("102");
                    return;
                }
                return;
            }
        }
        if (requestCode == f85499S) {
            if (resultCode != -1 || data == null) {
                if (resultCode == 0) {
                    C2947a.m4223g(C22984e.f84846m).postValue("102");
                    return;
                }
                return;
            } else {
                ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("data");
                if (parcelableArrayListExtra2 == null || parcelableArrayListExtra2.isEmpty()) {
                    return;
                }
                this.f85514q.m92374H(parcelableArrayListExtra2, this.f85516s, this);
                this.f85510m.clear();
                return;
            }
        }
        if (requestCode == 65077) {
            if (resultCode != -1 || data == null) {
                return;
            }
            if (this.f85518u == 1) {
                ThirdCloudData thirdCloudData = (ThirdCloudData) data.getExtras().getParcelable("resultData");
                if (thirdCloudData != null) {
                    this.f85514q.m92373G(thirdCloudData, this);
                    return;
                }
                return;
            }
            Attachment attachment = (Attachment) data.getParcelableExtra("attachment");
            if (attachment != null) {
                this.f85514q.m92397n(C41243d.m166798a().m107913D(attachment), this);
                return;
            }
            return;
        }
        if (requestCode != 65078) {
            if (requestCode == 65079 && resultCode == -1 && data != null) {
                m92914q0(data);
                return;
            }
            return;
        }
        if (resultCode != -1 || data == null) {
            return;
        }
        ArrayList<ConversationInfo> parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
        if ((parcelableArrayListExtra3 != null ? parcelableArrayListExtra3.size() : 0) > 10) {
            C6518a.m23606k(this.f84530a, "选择群聊数最多为10").m23623s();
        } else {
            this.f85514q.m92371E(parcelableArrayListExtra3, this);
        }
    }

    /* renamed from: w0 */
    public List<BottomTool> m92926w0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m92915r0(ToolType.cx_cloud.name(), this.f84530a.getString(C8207R.string.attach_yun_pan), "item_att_cloud_file"));
        arrayList.add(m92915r0(ToolType.cx_file.name(), this.f84530a.getString(C8207R.string.attach_file), "item_att_file"));
        arrayList.add(m92915r0(ToolType.cx_image.name(), this.f84530a.getString(C8207R.string.attach_picture), "image_icon"));
        arrayList.add(m92915r0(ToolType.cx_camera.name(), this.f84530a.getString(C8207R.string.attach_take_pic), "photograph_icon"));
        arrayList.add(m92915r0(ToolType.cx_video.name(), this.f84530a.getString(C8207R.string.attach_video), "item_chat_video"));
        if (C39327a.f143003I) {
            arrayList.add(m92915r0(ToolType.cx_note.name(), this.f84530a.getString(C8207R.string.attach_note), "item_chat_note"));
        }
        arrayList.add(m92915r0(ToolType.cx_web.name(), this.f84530a.getString(C8207R.string.attach_resource), "item_att_reslib"));
        return arrayList;
    }

    public C23154g(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85508k = 1;
        this.f85509l = 9;
        this.f85510m = new ArrayList<>();
        this.f85515r = new Handler(Looper.getMainLooper());
        this.f85517t = new ArrayList();
        this.f85518u = 0;
        this.f85504A = new d();
        this.f85505B = new e();
        this.f85506C = -1.0d;
        this.f85507D = false;
        this.f85519v = UUID.randomUUID().toString();
        this.f85514q = new C23017d();
        this.f85519v = UUID.randomUUID().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C0 */
    public void m92874C0(BottomTool item) {
        if (item.getInfo() != null) {
            if (!C26117w.m106867s(item.getInfo().getOption())) {
                this.f84533d.m106535e(item.getInfo().getOption());
                return;
            }
            if (!C26117w.m106865q(item.getInfo().getUrl())) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(item.getInfo().getUrl());
                webViewerParams.setUseClientTool(1);
                webViewerParams.setTitle(item.getInfo().getTitle());
                webViewerParams.setToolbarType(item.getInfo().getToolbarType());
                Intent intent = new Intent(m91909j(), (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                this.f84531b.startActivityForResult(intent, 65065);
            }
        }
    }

    /* renamed from: G */
    public static /* synthetic */ void m92876G(C23154g c23154g, Boolean bool) {
        c23154g.getClass();
        if (bool.booleanValue()) {
            c23154g.m92921z0();
        } else {
            C6518a.m23605j(c23154g.m91909j(), C25727R.string.fz_permission_camera).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k0 */
    public void m92909k0(BottomTool item) {
        m92922E0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o0 */
    public void m92912o0(BottomTool item) {
        C14123t.m54263b().m54276n(this.f85505B);
        C14123t.m54265g(this.f84530a, null, item.getInfo().getMaxSelectLimitCount());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y0 */
    public void m92920y0(BottomTool item) {
        List<String> supports;
        int i11;
        if (item.getInfo().getMaxSize() == 0) {
            item.getInfo().setMaxSize(10);
        }
        if (item.getInfo() == null) {
            supports = C12276j.m47397g();
        } else {
            supports = item.getInfo().getSupports();
        }
        int i12 = 0;
        if (item.getInfo() == null) {
            CloudSelectRules cloudSelectRules = new CloudSelectRules();
            cloudSelectRules.setMaxCount(10);
            cloudSelectRules.setFolderEnable(1);
            cloudSelectRules.setTitleClickAble(0);
            cloudSelectRules.setChooseResource(0);
            cloudSelectRules.setSupportExp(supports);
            cloudSelectRules.setIsMirror(this.f85523z.getIsMirror());
            cloudSelectRules.setFid(this.f85523z.getFid());
            cloudSelectRules.setMirrorConfig(this.f85523z.getMirrorConfig());
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(m91910k(), cloudSelectRules).observe(m91910k(), new g());
            return;
        }
        CloudSelectRules cloudSelectRules2 = new CloudSelectRules();
        cloudSelectRules2.setMaxCount(item.getInfo().getMaxSize());
        cloudSelectRules2.setSupportExp(supports);
        cloudSelectRules2.setFolderEnable(1);
        cloudSelectRules2.setTitleClickAble(0);
        if (item.getInfo().getIsSelectSuke() == -1 || item.getInfo().getIsSelectSuke() == 1) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        cloudSelectRules2.setChooseSuKe(i11);
        if (item.getInfo().getIsSelectRes() == -1 || item.getInfo().getIsSelectRes() == 1) {
            i12 = 1;
        }
        cloudSelectRules2.setChooseResource(i12);
        cloudSelectRules2.setSubscribeSupportExp(item.getInfo().getCataInfoList());
        cloudSelectRules2.setIsMirror(this.f85523z.getIsMirror());
        cloudSelectRules2.setFid(this.f85523z.getFid());
        cloudSelectRules2.setMirrorConfig(this.f85523z.getMirrorConfig());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(m91910k(), cloudSelectRules2).observe(m91910k(), new h());
    }

    /* renamed from: E0 */
    public void m92922E0() {
        C13188j0.m50812b().m50816e(new c());
        Intent intent = new Intent(m91909j(), (Class<?>) ResCourseFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 1);
        bundle.putInt("mode", 26929);
        intent.putExtras(bundle);
        C37442g.m153804b(m91909j(), intent);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        RightConfig rightConfig;
        if (!C26117w.m106865q(value)) {
            C12178b.m46969d().m46970a(C23365x.m93659c().m93663e(m91910k()), "bottom_panel");
            this.f85510m.clear();
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("show");
                this.f85520w = jSONObject.optString("uploadParams");
                this.f85521x = jSONObject.optString("uploadConfig");
                this.f85523z = new MirrorConfig(jSONObject.optString("fid"), jSONObject.optInt("isMirror", 0), jSONObject.optString("mirrorConfig", ""));
                this.f85516s = jSONObject.optInt("camera", 0);
                try {
                    rightConfig = (RightConfig) C41243d.m166798a().m107935r(jSONObject.optJSONObject("menuButton").toString(), RightConfig.class);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    rightConfig = null;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tools");
                if (jSONArrayOptJSONArray != null) {
                    List list = (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new a().m2969g());
                    this.f85517t.clear();
                    this.f85517t.addAll(list);
                }
                if (iOptInt == 1) {
                    m92925K0(iOptInt, rightConfig);
                    return;
                }
                ViewOnClickListenerC22876a viewOnClickListenerC22876a = this.f85513p;
                if (viewOnClickListenerC22876a != null) {
                    viewOnClickListenerC22876a.m91860c();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }
}
