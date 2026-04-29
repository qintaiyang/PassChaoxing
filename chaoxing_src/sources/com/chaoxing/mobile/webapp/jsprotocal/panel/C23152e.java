package com.chaoxing.mobile.webapp.jsprotocal.panel;

import ae.C0133a;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.volley.DefaultRetryPolicy;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.p212ui.course.FolderChildListActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.clouddisk.ThirdCloudData;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12305n;
import com.chaoxing.mobile.fanya.model.TaskItem;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectorActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.BottomTool;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.ToolInfo;
import com.chaoxing.mobile.webapp.ToolType;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.bean.CourseBottomPanel;
import com.chaoxing.mobile.webapp.bean.ToolsBean;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.tencent.open.SocialConstants;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p20.C38876c;
import p584ft.C33154n;
import p878q9.C39258a;
import p983ub.C40492a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_COURSE_OPTION_PANEL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23152e extends AbstractC22898a {

    /* renamed from: A */
    public static final int f85446A = 65062;

    /* renamed from: B */
    public static final int f85447B = 65064;

    /* renamed from: C */
    public static final int f85448C = 65065;

    /* renamed from: D */
    public static int f85449D = 65072;

    /* renamed from: E */
    public static int f85450E = 65073;

    /* renamed from: F */
    public static int f85451F = 65074;

    /* renamed from: G */
    public static final int f85452G = 65077;

    /* renamed from: H */
    public static final int f85453H = 65078;

    /* renamed from: I */
    public static final int f85454I = 65079;

    /* renamed from: J */
    public static final int f85455J = 32803;

    /* renamed from: K */
    public static final int f85456K = 32804;

    /* renamed from: L */
    public static int f85457L = 3;

    /* renamed from: M */
    public static int f85458M = 7;

    /* renamed from: N */
    public static int f85459N = 0;

    /* renamed from: y */
    public static final int f85460y = 65057;

    /* renamed from: z */
    public static final int f85461z = 65058;

    /* renamed from: k */
    public C17300b f85462k;

    /* renamed from: l */
    public int f85463l;

    /* renamed from: m */
    public int f85464m;

    /* renamed from: n */
    public ArrayList<Uri> f85465n;

    /* renamed from: o */
    public C12305n f85466o;

    /* renamed from: p */
    public C23017d f85467p;

    /* renamed from: q */
    public int f85468q;

    /* renamed from: r */
    public int f85469r;

    /* renamed from: s */
    public boolean f85470s;

    /* renamed from: t */
    public MirrorConfig f85471t;

    /* renamed from: u */
    public List<TaskItem> f85472u;

    /* renamed from: v */
    public C21592x.a f85473v;

    /* renamed from: w */
    public C14123t.a f85474w;

    /* renamed from: x */
    public boolean f85475x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.e$a */
    public class a implements C12305n.f {

        /* renamed from: a */
        public final /* synthetic */ CourseBottomPanel f85476a;

        public a(final CourseBottomPanel val$courseBottomPanel) {
            this.f85476a = val$courseBottomPanel;
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        /* renamed from: a */
        public void mo47499a() {
            C23152e.this.f85470s = false;
            List listM92852V = C23152e.this.m92852V(this.f85476a);
            C23152e.this.f85472u.clear();
            C23152e.this.f85472u.addAll(listM92852V);
            if (C23152e.this.f85466o != null) {
                C23152e.this.f85466o.m47498m(C23152e.this.f85472u);
            }
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        /* renamed from: b */
        public void mo47500b(TaskItem item) {
            C23152e.this.m92861Y(item);
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        /* renamed from: c */
        public void mo47501c() {
            C23152e.this.m92862b0(this.f85476a);
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.e$b */
    public class b implements C6930c.a {
        public b() {
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            C23152e.this.f85467p.m92372F(chooseList, C23152e.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.e$c */
    public class c implements C13188j0.a {
        public c() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            C23152e.this.m92857e0(course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.e$d */
    public class d implements C21592x.a {
        public d() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            C23152e.this.f85467p.m92372F(selectedResource, C23152e.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.e$e */
    public class e implements C14123t.a {
        public e() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            C23152e.this.f85467p.m92398o(selectedGroup, C23152e.this);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            C23152e.this.f85467p.m92398o(selectedGroup, C23152e.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.e$f */
    public class f implements Observer<List<Object>> {
        public f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                C23152e.this.f85467p.m92382P(selectedCloudList, C23152e.this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.e$g */
    public class g implements Observer<List<Object>> {
        public g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                C23152e.this.f85467p.m92382P(selectedCloudList, C23152e.this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m92860X(TaskItem item) {
        double compressQuality;
        int saveGallery;
        int cameraQuality = 2;
        int i11 = 257;
        if (item == null || item.getInfo() == null) {
            compressQuality = -1.0d;
            saveGallery = 1;
        } else {
            this.f85469r = item.getInfo().getCamera();
            if (item.getInfo().getCamera() != 3) {
                if (item.getInfo().getCamera() != 4) {
                    if (item.getInfo().getCamera() == 7) {
                        i11 = item.getInfo().getClickRecord() == 1 ? 259 : 260;
                    } else if (item.getInfo().getCamera() == 8) {
                        if (item.getInfo().getClickRecord() != 1) {
                            if (item.getInfo().getCaptureType() != 0) {
                                if (item.getInfo().getCaptureType() == 1) {
                                    i11 = 258;
                                } else if (item.getInfo().getCaptureType() == 2) {
                                }
                            }
                        }
                    }
                }
            }
            cameraQuality = item.getInfo().getCameraQuality();
            saveGallery = item.getInfo().getSaveGallery();
            compressQuality = item.getInfo().getCompressQuality();
        }
        File directory = C39258a.m159705g(m91909j(), "image", new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9 - f85459N);
        c13697b.m52642q(true);
        c13697b.m52636k(saveGallery);
        m92866k0(cameraQuality, c13697b);
        if (compressQuality == -1.0d || compressQuality > 1.0d) {
            c13697b.m52628c(100);
        } else {
            c13697b.m52628c((int) (compressQuality * 100.0d));
        }
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (this.f85475x) {
            c13697b.m52640o("正在录音，请稍后再试");
        }
        c13697b.m52641p(i11);
        JCameraActivity.m58701k6(m91910k(), c13697b.m52626a(), 65057);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: g0 */
    public final void m92864g0(TaskItem item) {
        int albumShowType = (item == null || item.getInfo() == null) ? 2 : item.getInfo().getAlbumShowType();
        int i11 = this.f85463l;
        if (this.f85469r == f85457L) {
            i11 = this.f85464m;
        }
        AlbumSelector.m27593c().m27601d(2).m27604g(i11).m27605h(true).m27601d(albumShowType).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(m91910k(), 65058);
    }

    /* renamed from: k0 */
    public final void m92866k0(int cameraQuality, JCameraConfig.C13697b builder) {
        if (cameraQuality == 1) {
            builder.m52634i(1200);
        } else if (cameraQuality != 3) {
            builder.m52634i(1900);
        } else {
            builder.m52634i(DefaultRetryPolicy.DEFAULT_TIMEOUT_MS);
        }
    }

    /* renamed from: P */
    private void m92846P() {
        m91910k().startActivityForResult(new Intent(this.f84530a, (Class<?>) NoteLinkerActivity.class), 65079);
    }

    /* renamed from: R */
    private void m92848R(BottomTool item) {
        Intent intent = new Intent(this.f84530a, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        if (item.getInfo() != null) {
            intent.putExtra("maxcount", item.getInfo().getMaxSelectLimitCount());
        }
        m91910k().startActivityForResult(intent, 65078);
    }

    /* renamed from: S */
    private void m92849S(TaskItem item) {
        C6930c.m25608c(this.f84530a, "0", item.getInfo().getCourseId(), item.getInfo().getCourseName(), true, "资料", 0, 36865, false, FolderChildListActivity.f22484B, 0, new b());
    }

    /* renamed from: T */
    private void m92850T(Intent data) {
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
        this.f85467p.m92372F(arrayList, this);
    }

    /* renamed from: U */
    private List<TaskItem> m92851U(CourseBottomPanel courseBottomPanel) {
        TaskItem taskItem;
        ArrayList arrayList = new ArrayList();
        if (courseBottomPanel.getTools() != null && !courseBottomPanel.getTools().isEmpty()) {
            Iterator<ToolsBean> it = courseBottomPanel.getTools().iterator();
            while (it.hasNext()) {
                ToolsBean next = it.next();
                int iIndexOf = courseBottomPanel.getTools().indexOf(next);
                if (iIndexOf == 0 && courseBottomPanel.getMenuButton() != null && courseBottomPanel.getMenuButton().getShow() == 1) {
                    ToolInfo toolInfo = new ToolInfo();
                    toolInfo.setLogo(courseBottomPanel.getMenuButton().getIcon());
                    toolInfo.setOption(courseBottomPanel.getMenuButton().getOption());
                    toolInfo.setShow(courseBottomPanel.getShow());
                    taskItem = new TaskItem(next.getTitle(), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), toolInfo);
                } else {
                    if (iIndexOf == 1 && arrayList.size() > 8) {
                        arrayList.add(new TaskItem(next.getTitle(), TaskItem.ItemType.ITEM_LABEL_MORE.ordinal(), (ToolInfo) null));
                    }
                    TaskItem taskItem2 = new TaskItem(next.getTitle(), TaskItem.ItemType.ITEM_LABEL_2.ordinal(), (ToolInfo) null);
                    taskItem = taskItem2;
                }
                arrayList.add(taskItem);
                if (next.getSubTools() != null && !next.getSubTools().isEmpty()) {
                    for (BottomTool bottomTool : next.getSubTools()) {
                        if (iIndexOf != 0 || arrayList.size() <= 8) {
                            arrayList.add(new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo()));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public List<TaskItem> m92852V(CourseBottomPanel courseBottomPanel) {
        TaskItem taskItem;
        ArrayList arrayList = new ArrayList();
        if (courseBottomPanel.getTools() != null && !courseBottomPanel.getTools().isEmpty()) {
            for (ToolsBean toolsBean : courseBottomPanel.getTools()) {
                int iIndexOf = courseBottomPanel.getTools().indexOf(toolsBean);
                if (iIndexOf == 0 && courseBottomPanel.getMenuButton() != null && courseBottomPanel.getMenuButton().getShow() == 1) {
                    ToolInfo toolInfo = new ToolInfo();
                    toolInfo.setLogo(courseBottomPanel.getMenuButton().getIcon());
                    toolInfo.setOption(courseBottomPanel.getMenuButton().getOption());
                    toolInfo.setShow(courseBottomPanel.getShow());
                    taskItem = new TaskItem(toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), toolInfo);
                } else {
                    taskItem = iIndexOf == 1 ? new TaskItem(toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_2.ordinal(), (ToolInfo) null) : new TaskItem(toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_2.ordinal(), (ToolInfo) null);
                }
                arrayList.add(taskItem);
                if (toolsBean.getSubTools() != null && !toolsBean.getSubTools().isEmpty()) {
                    for (BottomTool bottomTool : toolsBean.getSubTools()) {
                        arrayList.add(new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo()));
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a0 */
    private void m92854a0() {
        Intent intent = new Intent(this.f84530a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("url", C21883s.m86603A7());
        intent.putExtra("useClientTool", 1);
        this.f84531b.startActivityForResult(intent, 65065);
    }

    /* renamed from: c0 */
    private void m92855c0(TaskItem item) {
        Intent intent = new Intent(this.f84530a, (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        ArrayList<Clazz> arrayList = new ArrayList<>();
        Course course = new Course();
        course.f23564id = item.getInfo().getCourseId();
        course.name = item.getInfo().getCourseName();
        Clazz clazz = new Clazz();
        clazz.name = item.getInfo().getClazzName();
        clazz.f23564id = item.getInfo().getClazzId();
        clazz.course = course;
        arrayList.add(clazz);
        course.clazzList = arrayList;
        bundle.putInt("mFrom", 1);
        C12265d.m47318b().m47322e("course", course);
        bundle.putString("clazzId", clazz.f23564id);
        intent.putExtra("args", bundle);
        this.f84530a.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0 */
    public void m92857e0(Course course, ArrayList<Knowledge> chapterList) {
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

    /* renamed from: i0 */
    private void m92859i0() {
        Intent intentM84927ya = ResourceSelectorFragment.m84927ya(this.f84530a, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false, 20);
        if (intentM84927ya != null) {
            m91910k().startActivityForResult(intentM84927ya, 65062);
        }
        C21592x.m85366d().m85374i(this.f85473v);
    }

    /* renamed from: b0 */
    public final void m92862b0(CourseBottomPanel courseBottomPanel) {
        if (courseBottomPanel == null || courseBottomPanel.getMenuButton() == null || courseBottomPanel.getMenuButton().getShow() != 1 || C26117w.m106867s(courseBottomPanel.getMenuButton().getOption())) {
            return;
        }
        this.f84533d.m106535e(courseBottomPanel.getMenuButton().getOption());
    }

    /* renamed from: f0 */
    public void m92863f0(TaskItem item) {
        Course course = new Course();
        course.name = item.getInfo().getCourseName();
        course.f23564id = item.getInfo().getCourseId();
        CourseChapterSelectorActivity.m49261i5(this.f84530a, C6932e.m25626h(course));
        C13188j0.m50812b().m50816e(new c());
    }

    /* renamed from: j0 */
    public void m92865j0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000017");
        Intent intentM84850Ba = ResourceSelectorFragment.m84850Ba(this.f84530a, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false, arrayList, null, 0, false);
        C21592x.m85366d().m85374i(this.f85473v);
        this.f84530a.startActivity(intentM84850Ba);
    }

    /* renamed from: l0 */
    public void m92867l0(int showToolBar, CourseBottomPanel courseBottomPanel) {
        List<TaskItem> listM92851U = this.f85470s ? m92851U(courseBottomPanel) : m92852V(courseBottomPanel);
        this.f85472u.clear();
        this.f85472u.addAll(listM92851U);
        List<TaskItem> list = this.f85472u;
        if (list == null || list.isEmpty()) {
            return;
        }
        C12305n c12305n = new C12305n();
        this.f85466o = c12305n;
        View view = this.f84536g;
        if (view != null) {
            c12305n.m47497l(this.f84530a, this.f85472u, view);
        }
        this.f85466o.m47495j(new a(courseBottomPanel));
    }

    /* renamed from: m0 */
    public final void m92868m0(final TaskItem item) {
        new C38876c((FragmentActivity) m91909j()).m158743q("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.webapp.jsprotocal.panel.d
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C23152e.m92837G(this.f85444a, item, (Boolean) obj);
            }
        });
    }

    public C23152e(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85463l = 1;
        this.f85464m = 9;
        this.f85465n = new ArrayList<>();
        this.f85468q = 0;
        this.f85472u = new ArrayList();
        this.f85473v = new d();
        this.f85474w = new e();
        this.f85467p = new C23017d();
        this.f85462k = new C17300b(this.f84530a);
        this.f85470s = true;
    }

    /* renamed from: G */
    public static /* synthetic */ void m92837G(C23152e c23152e, TaskItem taskItem, Boolean bool) {
        c23152e.getClass();
        if (bool.booleanValue()) {
            c23152e.m92860X(taskItem);
        } else {
            C6518a.m23605j(c23152e.m91909j(), C25727R.string.fz_permission_camera).m23623s();
        }
    }

    /* renamed from: Q */
    private void m92847Q(BottomTool item) {
        C14123t.m54263b().m54276n(this.f85474w);
        C14123t.m54265g(this.f84530a, null, item.getInfo().getMaxSelectLimitCount());
    }

    /* renamed from: W */
    private void m92853W(TaskItem item) {
        int i11;
        int i12;
        if (item.getInfo().getMaxSize() == 0) {
            item.getInfo().setMaxSize(10);
        }
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        if (item.getInfo() == null) {
            cloudSelectRules.setMaxCount(10);
            cloudSelectRules.setFolderEnable(1);
            cloudSelectRules.setTitleClickAble(0);
            cloudSelectRules.setSupportExp(new ArrayList());
            cloudSelectRules.setChooseResource(1);
            cloudSelectRules.setIsMirror(this.f85471t.getIsMirror());
            cloudSelectRules.setFid(this.f85471t.getFid());
            cloudSelectRules.setMirrorConfig(this.f85471t.getMirrorConfig());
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
            cloudSelectRules.setSubscribeSupportExp(arrayList);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(m91910k(), cloudSelectRules).observe(m91910k(), new f());
            return;
        }
        cloudSelectRules.setMaxCount(item.getInfo().getMaxSize());
        if (C33960f.m137141q(item.getInfo().getCataInfoList())) {
            cloudSelectRules.setSubscribeSupportExp(item.getInfo().getCataInfoList());
        } else {
            cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        }
        if (C33960f.m137141q(item.getInfo().getSupports())) {
            cloudSelectRules.setSupportExp(item.getInfo().getSupports());
        } else {
            cloudSelectRules.setSupportExp(new ArrayList());
        }
        if (item.getInfo().getIsSelectSuke() == -1 || item.getInfo().getIsSelectSuke() == 1) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        cloudSelectRules.setChooseSuKe(i11);
        if (item.getInfo().getIsSelectRes() == -1 || item.getInfo().getIsSelectRes() == 1) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        cloudSelectRules.setChooseResource(i12);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setTitleClickAble(0);
        cloudSelectRules.setIsMirror(this.f85471t.getIsMirror());
        cloudSelectRules.setFid(this.f85471t.getFid());
        cloudSelectRules.setMirrorConfig(this.f85471t.getMirrorConfig());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(m91910k(), cloudSelectRules).observe(m91910k(), new g());
    }

    /* renamed from: d0 */
    private void m92856d0(TaskItem item) {
        if (item.getInfo() != null) {
            if (!C26117w.m106867s(item.getInfo().getOption())) {
                this.f84533d.m106535e(item.getInfo().getOption());
                return;
            }
            if (!C26117w.m106865q(item.getInfo().getUrl())) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(item.getInfo().getUrl());
                if (item.getInfo().getToolbarType() == 0) {
                    webViewerParams.setUseClientTool(0);
                } else {
                    webViewerParams.setUseClientTool(1);
                }
                webViewerParams.setToolbarType(item.getInfo().getToolbarType());
                webViewerParams.setTitle(item.getInfo().getTitle());
                Intent intent = new Intent(m91909j(), (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                this.f84531b.startActivityForResult(intent, 65065);
            }
        }
    }

    /* renamed from: h0 */
    private void m92858h0() {
        C18599q.m73209M(m91909j(), m91910k(), 32803, 32804, this.f85462k.m66994h(), C10883e.f36826J);
    }

    /* renamed from: Y */
    public final void m92861Y(TaskItem item) {
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_camera.name())) {
            this.f85469r = item.getInfo().getCamera();
            m92868m0(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_image.name())) {
            this.f85469r = item.getInfo().getCamera();
            m92864g0(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_cloud.name())) {
            m92853W(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_video.name())) {
            C23017d.m92360W(m91910k(), f85449D, f85450E);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_subscribe.name())) {
            m92859i0();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_note.name())) {
            m92858h0();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_copy_link.name())) {
            m92846P();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_chapter.name())) {
            m92863f0(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_clazz_notice.name())) {
            m92855c0(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_course_resource.name())) {
            m92849S(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_web.name())) {
            if (C26117w.m106852d(item.getInfo().getTitle(), this.f84530a.getString(C8207R.string.attach_resource))) {
                m92854a0();
                return;
            } else {
                m92856d0(item);
                return;
            }
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_custom_option.name())) {
            this.f84533d.m106535e(item.getInfo().getOption());
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        Attachment attachment;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        JCameraResult jCameraResult;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 65057) {
            this.f85465n.clear();
            if (resultCode == -1 && data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null) {
                if (jCameraResult.getOptMode() == 1) {
                    m92869o0(jCameraResult);
                    return;
                } else {
                    this.f85467p.m92378L(this.f84530a, this.f85471t, jCameraResult.getVideoUri(), f85458M, 0L, this);
                    return;
                }
            }
            return;
        }
        if (requestCode == 65058) {
            if (resultCode == -1 && data != null) {
                this.f85465n.clear();
                AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
                if (albumResultM27595e != null && albumResultM27595e.getSelectedList() != null) {
                    this.f85465n.addAll(albumResultM27595e.getSelectedList());
                    if (this.f85469r == f85457L) {
                        this.f85467p.m92409z(m91910k(), this.f85471t, this.f85465n, f85451F);
                        return;
                    } else {
                        this.f85467p.m92368B(m91909j(), this.f85465n, this);
                        return;
                    }
                }
                return;
            }
            return;
        }
        int size = 0;
        if (requestCode == 32804) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("_note_data_holder_id");
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                    arrayList.addAll(selectNoteData);
                }
                if (!arrayList.isEmpty()) {
                    this.f85467p.m92370D(this.f84530a, arrayList, this, 0);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 32803) {
            if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(attachment);
                this.f85467p.m92370D(this.f84530a, arrayList2, this, 0);
                return;
            }
            return;
        }
        if (requestCode == 65064) {
            if (resultCode == -1 && data != null) {
                m91917r("CLIENT_WEB_EXTRAINFO", data.getStringExtra("value"));
                return;
            }
            return;
        }
        if (requestCode == 65065) {
            if (resultCode == -1 && data != null) {
                m91917r("CLIENT_WEB_EXTRAINFO", data.getStringExtra("value"));
                return;
            }
            return;
        }
        if (requestCode == f85449D) {
            if (resultCode == -1 && data != null) {
                this.f85467p.m92381O(this.f84530a, this.f85471t, data.getData(), this, null, null);
                return;
            }
            return;
        }
        if (requestCode == f85450E) {
            if (resultCode == -1 && data != null) {
                this.f85467p.m92381O(this.f84530a, this.f85471t, Uri.parse(data.getStringExtra("video_uri")), this, null, null);
                return;
            }
            return;
        }
        if (requestCode == f85451F) {
            if (resultCode == -1 && data != null) {
                this.f85467p.m92404u(data.getStringExtra("images"), this.f85469r, this);
                this.f85465n.clear();
                return;
            }
            return;
        }
        if (requestCode == 65077) {
            if (resultCode == -1 && data != null) {
                if (this.f85468q == 1) {
                    ThirdCloudData thirdCloudData = (ThirdCloudData) data.getExtras().getParcelable("resultData");
                    if (thirdCloudData != null) {
                        this.f85467p.m92373G(thirdCloudData, this);
                        return;
                    }
                    return;
                }
                Attachment attachment2 = (Attachment) data.getParcelableExtra("attachment");
                if (attachment2 != null) {
                    this.f85467p.m92397n(C41243d.m166798a().m107913D(attachment2), this);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65078) {
            if (resultCode == -1 && data != null) {
                ArrayList<ConversationInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra != null) {
                    size = parcelableArrayListExtra.size();
                }
                if (size > 10) {
                    C6518a.m23606k(this.f84530a, "选择群聊数最多为10").m23623s();
                    return;
                } else {
                    this.f85467p.m92371E(parcelableArrayListExtra, this);
                    return;
                }
            }
            return;
        }
        if (requestCode == 65079 && resultCode == -1 && data != null) {
            m92850T(data);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            this.f85465n.clear();
            try {
                CourseBottomPanel courseBottomPanel = (CourseBottomPanel) C0133a.m637b(value, CourseBottomPanel.class);
                this.f85471t = new MirrorConfig(courseBottomPanel.getFid(), courseBottomPanel.getIsMirror(), courseBottomPanel.getMirrorConfig());
                int show = courseBottomPanel.getShow();
                if (show == 1) {
                    m92867l0(show, courseBottomPanel);
                    return;
                }
                C12305n c12305n = this.f85466o;
                if (c12305n != null) {
                    c12305n.m47491f();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: o0 */
    public final void m92869o0(JCameraResult result) {
        List<Uri> imageUris = result.getImageUris();
        if (imageUris != null && !imageUris.isEmpty()) {
            this.f85467p.m92409z(m91910k(), this.f85471t, imageUris, f85451F);
        }
    }
}
