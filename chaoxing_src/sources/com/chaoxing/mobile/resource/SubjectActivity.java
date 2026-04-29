package com.chaoxing.mobile.resource;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.upload.C10816k;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ChapterAdapter;
import com.chaoxing.mobile.resource.bean.SubjectList;
import com.chaoxing.mobile.resource.bean.SubjectResponse;
import com.chaoxing.mobile.resource.bean.SubjectResponse2;
import com.chaoxing.mobile.resource.p246ui.CreateSubjectActivity;
import com.chaoxing.mobile.resource.viewmodel.SubjectViewModel;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.mobile.webapp.jsprotocal.note.C23129w;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.C26167c;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37773j;
import okhttp3.MultipartBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41241b;
import p1063wv.C41243d;
import p1063wv.C41244e;
import p1119yd.C41628a;
import p740le.C37442g;
import p878q9.C39258a;
import p899qv.C39327a;
import p963tb.C40267b;
import p983ub.C40492a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectActivity extends BaseActivity {

    /* renamed from: A */
    public static final int f77169A = 3671;

    /* renamed from: B */
    public static final int f77170B = 37009;

    /* renamed from: C */
    public static final int f77171C = 37010;

    /* renamed from: D */
    public static final int f77172D = 35200;

    /* renamed from: E */
    public static final int f77173E = 35201;

    /* renamed from: z */
    public static final int f77174z = 3670;

    /* renamed from: a */
    public String f77175a;

    /* renamed from: b */
    public String f77176b;

    /* renamed from: c */
    public View f77177c;

    /* renamed from: d */
    public CToolbar f77178d;

    /* renamed from: e */
    public ImageView f77179e;

    /* renamed from: f */
    public SwipeListView f77180f;

    /* renamed from: g */
    public TextView f77181g;

    /* renamed from: h */
    public View f77182h;

    /* renamed from: i */
    public View f77183i;

    /* renamed from: j */
    public SearchBar f77184j;

    /* renamed from: k */
    public Subject f77185k;

    /* renamed from: m */
    public ChapterAdapter f77187m;

    /* renamed from: n */
    public AddChapterFooter f77188n;

    /* renamed from: o */
    public ListFooter f77189o;

    /* renamed from: p */
    public File f77190p;

    /* renamed from: q */
    public SubjectViewModel f77191q;

    /* renamed from: w */
    public File f77197w;

    /* renamed from: l */
    public List<Chapter> f77186l = new ArrayList();

    /* renamed from: r */
    public CToolbar.InterfaceC8173c f77192r = new C21039j();

    /* renamed from: s */
    public View.OnClickListener f77193s = new ViewOnClickListenerC21041l();

    /* renamed from: t */
    public AdapterView.OnItemClickListener f77194t = new C21042m();

    /* renamed from: u */
    public AdapterView.OnItemLongClickListener f77195u = new C21043n();

    /* renamed from: v */
    public ChapterAdapter.InterfaceC20790k f77196v = new C21044o();

    /* renamed from: x */
    public C40279a.h f77198x = new C21034e();

    /* renamed from: y */
    public C21592x.a f77199y = new C21038i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$a */
    public class C21030a implements Observer<CallData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f77200a;

        public C21030a(final MediatorLiveData val$liveData) {
            this.f77200a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<String> callData) {
            this.f77200a.postValue(callData != null ? callData.getData() : null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$b */
    public class C21031b implements InterfaceC40731c<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f77202a;

        /* renamed from: b */
        public final /* synthetic */ Uri f77203b;

        public C21031b(final Context val$appContext, final Uri val$imageUri) {
            this.f77202a = val$appContext;
            this.f77203b = val$imageUri;
        }

        /* renamed from: a */
        public String m83026a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM166804f = C41244e.m166804f(this.f77202a, this.f77203b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM166804f;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ String doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM83026a = m83026a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM83026a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$c */
    public class C21032c implements InterfaceC10812g {
        public C21032c() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$d */
    public class C21033d implements Observer<C32518b<String>> {
        public C21033d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132375f()) {
                SubjectActivity.this.f77182h.setVisibility(0);
            } else if (response.m132376g()) {
                SubjectActivity.this.m83008a6(response.f125855c);
            } else if (response.m132373d()) {
                SubjectActivity.this.f77182h.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$e */
    public class C21034e implements C40279a.h {
        public C21034e() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, SubjectActivity.this.getString(C8207R.string.import_subject_chapter))) {
                SubjectActivity.this.m83016k6();
                return;
            }
            if (C26117w.m106852d(item, SubjectActivity.this.getString(C8207R.string.import_notes))) {
                SubjectActivity.this.m83014i6();
                return;
            }
            if (C26117w.m106852d(item, SubjectActivity.this.getResources().getString(C8207R.string.take_photo))) {
                SubjectActivity.this.m82993x6();
            } else if (C26117w.m106852d(item, SubjectActivity.this.getResources().getString(C8207R.string.choose_local_image))) {
                SubjectActivity.this.m82984q6();
            } else if (C26117w.m106852d(item, SubjectActivity.this.getResources().getString(C8207R.string.view_original_image))) {
                SubjectActivity.this.m83024z6();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$f */
    public class C21035f implements Observer<C32518b<SubjectResponse2>> {
        public C21035f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubjectResponse2> response) {
            if (response.m132376g()) {
                SubjectActivity.this.m83007Z5(response.f125855c);
            } else if (response.m132373d()) {
                SubjectActivity.this.m83007Z5(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$g */
    public class C21036g implements Observer<C32518b<SubjectResponse2>> {
        public C21036g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubjectResponse2> response) {
            if (response.m132376g()) {
                SubjectActivity.this.m83006Y5(response.f125855c);
            } else if (response.m132373d()) {
                SubjectActivity.this.m83006Y5(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$h */
    public class C21037h implements Observer<List<Object>> {
        public C21037h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof Resource) {
                        arrayList.add((Resource) obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                SubjectActivity.this.m83012e6(arrayList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$i */
    public class C21038i implements C21592x.a {
        public C21038i() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            C21592x.m85366d().m85374i(null);
            if (!selectedResource.isEmpty()) {
                SubjectActivity.this.m83012e6(selectedResource);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$j */
    public class C21039j implements CToolbar.InterfaceC8173c {
        public C21039j() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                SubjectActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                SubjectActivity.this.m82981o6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$k */
    public class C21040k extends ClickableSpan {
        public C21040k() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            SubjectActivity.this.m82997J5(null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$l */
    public class ViewOnClickListenerC21041l implements View.OnClickListener {
        public ViewOnClickListenerC21041l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws UnsupportedEncodingException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.iv_cover) {
                SubjectActivity.this.m83018n6();
            } else if (id2 == C8207R.id.reload) {
                SubjectActivity.this.m83013g6(true, 0L);
            } else if (v11.equals(SubjectActivity.this.f77188n)) {
                SubjectActivity.this.m82996I5(null);
            } else if (v11.equals(SubjectActivity.this.f77184j)) {
                SubjectActivity.this.m83017m6();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$m */
    public class C21042m implements AdapterView.OnItemClickListener {
        public C21042m() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws UnsupportedEncodingException {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            Chapter chapter = (Chapter) parent.getItemAtPosition(position);
            if (chapter.getLayer() != 1) {
                SubjectActivity.this.m83000P5(chapter);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$n */
    public class C21043n implements AdapterView.OnItemLongClickListener {
        public C21043n() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            Chapter chapter = (Chapter) parent.getItemAtPosition(position);
            if (chapter != null) {
                SubjectActivity.this.m83022w6(chapter.getLayer());
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$o */
    public class C21044o implements ChapterAdapter.InterfaceC20790k {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$o$a */
        public class a implements C41241b.d {

            /* renamed from: a */
            public final /* synthetic */ Chapter f77218a;

            public a(final Chapter val$chapter) {
                this.f77218a = val$chapter;
            }

            @Override // p1063wv.C41241b.d
            /* renamed from: a */
            public void mo83031a(String option) throws UnsupportedEncodingException {
                if (C26117w.m106852d(option, "加同级单元")) {
                    SubjectActivity.this.m82997J5(this.f77218a);
                } else if (C26117w.m106852d(option, "加子级章节")) {
                    SubjectActivity.this.m82996I5(this.f77218a);
                }
            }

            @Override // p1063wv.C41241b.d
            public void onCancel() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$o$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Chapter f77220a;

            public b(final Chapter val$chapter) {
                this.f77220a = val$chapter;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                SubjectActivity.this.m82999O5(this.f77220a);
                SubjectActivity.this.f77180f.m107220N();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$o$c */
        public class c implements DialogInterface.OnClickListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                SubjectActivity.this.f77180f.m107220N();
            }
        }

        public C21044o() {
        }

        @Override // com.chaoxing.mobile.resource.ChapterAdapter.InterfaceC20790k
        /* renamed from: a */
        public void mo82205a(Chapter chapter) throws UnsupportedEncodingException {
            SubjectActivity.this.f77180f.m107220N();
            SubjectActivity.this.m82996I5(chapter);
        }

        @Override // com.chaoxing.mobile.resource.ChapterAdapter.InterfaceC20790k
        /* renamed from: c */
        public void mo82207c(final Chapter chapter) {
            C41241b c41241b = new C41241b();
            ArrayList arrayList = new ArrayList();
            arrayList.add("加同级单元");
            arrayList.add("加子级章节");
            SubjectActivity subjectActivity = SubjectActivity.this;
            c41241b.m166796a(subjectActivity, subjectActivity.f77177c, arrayList, EditorForHtmlFragment.f41743O1, new a(chapter));
        }

        @Override // com.chaoxing.mobile.resource.ChapterAdapter.InterfaceC20790k
        /* renamed from: d */
        public void mo82208d(Chapter chapter) {
            String str;
            SubjectActivity.this.f77180f.m107220N();
            int i11 = 1;
            if (chapter.getLayer() == 1) {
                str = "单元设置";
            } else {
                i11 = 0;
                str = "章节设置";
            }
            C6934g.m25647g().m25674q(SubjectActivity.this, str, 2, C40492a.m164769g(SubjectActivity.this.f77176b, chapter.getId() + "", i11));
        }

        @Override // com.chaoxing.mobile.resource.ChapterAdapter.InterfaceC20790k
        /* renamed from: e */
        public void mo82209e(Chapter chapter) throws UnsupportedEncodingException {
            SubjectActivity.this.f77180f.m107220N();
            if (chapter.getLayer() != 1) {
                SubjectActivity.this.m83000P5(chapter);
                return;
            }
            String name = chapter.getName();
            if (name == null) {
                name = "";
            }
            String strEncode = SubjectActivity.this.f77175a;
            if (strEncode == null) {
                strEncode = "";
            }
            try {
                name = URLEncoder.encode(name, "UTF-8");
                strEncode = URLEncoder.encode(strEncode, "UTF-8");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            C6934g.m25647g().m25674q(SubjectActivity.this, "修改单元名称", 2, C40492a.m164783i3(SubjectActivity.this.f77176b, chapter.getId() + "", name, strEncode));
        }

        @Override // com.chaoxing.mobile.resource.ChapterAdapter.InterfaceC20790k
        /* renamed from: f */
        public boolean mo82210f(Chapter chapter) {
            for (int size = SubjectActivity.this.f77186l.size() - 1; size >= 0; size--) {
                Chapter chapter2 = (Chapter) SubjectActivity.this.f77186l.get(size);
                if (chapter2.getLayer() == 1) {
                    return chapter2.getId() == chapter.getId();
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.resource.ChapterAdapter.InterfaceC20790k
        /* renamed from: b */
        public void mo82206b(final Chapter chapter) {
            String string;
            if (chapter.getLayer() == 1) {
                string = SubjectActivity.this.getString(C8207R.string.course_delete_chapter);
            } else {
                string = SubjectActivity.this.getString(C8207R.string.course_delete_chapter_sure);
            }
            CustomerDialog customerDialog = new CustomerDialog(SubjectActivity.this);
            customerDialog.setTitle("提示");
            customerDialog.m24858C(string);
            customerDialog.m24869N(SubjectActivity.this.getString(C25727R.string.common_delete), new b(chapter));
            customerDialog.m24864I(SubjectActivity.this.getString(C8207R.string.comment_cancle), new c());
            customerDialog.show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$p */
    public class C21045p implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f77223a;

        /* renamed from: b */
        public final /* synthetic */ String f77224b;

        /* renamed from: c */
        public final /* synthetic */ String f77225c;

        /* renamed from: d */
        public final /* synthetic */ String f77226d;

        public C21045p(final C26167c val$pwMenu, final String val$menu2, final String val$menu4, final String val$menu5) {
            this.f77223a = val$pwMenu;
            this.f77224b = val$menu2;
            this.f77225c = val$menu4;
            this.f77226d = val$menu5;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) throws UnsupportedEncodingException {
            if (!CommonUtils.isFastClick()) {
                this.f77223a.m107252f();
                if (C26117w.m106852d(item, "新建单元")) {
                    SubjectActivity.this.m82996I5(null);
                    return;
                }
                if (C26117w.m106852d(item, this.f77224b)) {
                    SubjectActivity subjectActivity = SubjectActivity.this;
                    C23366y.m93669c(subjectActivity, subjectActivity.f77175a, C21883s.m87118jc(SubjectActivity.this.f77176b));
                } else if (C26117w.m106852d(item, "新增框架")) {
                    SubjectActivity subjectActivity2 = SubjectActivity.this;
                    C23366y.m93669c(subjectActivity2, "新建一期", C21883s.m87341ya(subjectActivity2.f77176b));
                } else if (C26117w.m106852d(item, this.f77225c)) {
                    SubjectActivity.this.m83022w6(0);
                } else if (C26117w.m106852d(item, this.f77226d)) {
                    SubjectActivity.this.m83015j6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$q */
    public class C21046q implements Observer<C32518b<SubjectList>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f77228a;

        public C21046q(final boolean val$showLoading) {
            this.f77228a = val$showLoading;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubjectList> response) {
            if (response.m132375f()) {
                if (this.f77228a) {
                    SubjectActivity.this.f77182h.setVisibility(0);
                }
            } else {
                if (response.m132376g()) {
                    SubjectList subjectList = response.f125855c;
                    SubjectResponse subjectResponse = new SubjectResponse();
                    if (subjectList != null) {
                        subjectResponse.setData(subjectList);
                        subjectResponse.setResult(1);
                    }
                    SubjectActivity.this.m82967V5(subjectResponse, false);
                    return;
                }
                if (response.m132373d()) {
                    SubjectResponse subjectResponse2 = new SubjectResponse();
                    subjectResponse2.setResult(0);
                    subjectResponse2.setErrorMsg(C41628a.m168537a(response.f125856d));
                    SubjectActivity.this.m82967V5(subjectResponse2, false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectActivity$r */
    public class C21047r implements Observer<C32518b<SubjectResponse>> {

        /* renamed from: a */
        public final /* synthetic */ Chapter f77230a;

        public C21047r(final Chapter val$chapter) {
            this.f77230a = val$chapter;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubjectResponse> response) {
            if (response.m132376g()) {
                SubjectActivity.this.m83004W5(response.f125855c, this.f77230a);
            } else if (response.m132373d()) {
                SubjectResponse subjectResponse = new SubjectResponse();
                subjectResponse.setResult(0);
                subjectResponse.setErrorMsg(C41628a.m168537a(response.f125856d));
                SubjectActivity.this.m83004W5(response.f125855c, this.f77230a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x6 */
    public void m82993x6() {
        File directory = C39258a.m159705g(this, "image", new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        JCameraConfig.CutImageConfig cutImageConfig = new JCameraConfig.CutImageConfig();
        cutImageConfig.aspectX = CreateSubjectActivity.f78513L;
        cutImageConfig.aspectY = CreateSubjectActivity.f78514M;
        c13697b.m52631f(cutImageConfig);
        c13697b.m52629d(1);
        c13697b.m52641p(257);
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 35200);
    }

    /* renamed from: L5 */
    private List<Chapter> m82964L5(List<Chapter> chapterList) {
        ArrayList arrayList = new ArrayList();
        Iterator<Chapter> it = chapterList.iterator();
        while (it.hasNext()) {
            Chapter next = it.next();
            if (next.getLayer() == 1) {
                arrayList.add(next);
                it.remove();
            }
        }
        m82990v6(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Chapter chapter : arrayList) {
            arrayList2.add(chapter);
            m82988u6(chapter, chapterList, arrayList2);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V5 */
    public void m82967V5(SubjectResponse result, boolean showLoading) {
        List<Subject> data;
        this.f77182h.setVisibility(8);
        if (result.getResult() != 1) {
            if (showLoading) {
                C6518a.m23606k(this, result.getErrorMsg()).m23623s();
                this.f77183i.setVisibility(0);
                return;
            }
            return;
        }
        if (result.getData() == null || (data = ((SubjectList) result.getData()).getData()) == null || data.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Subject subject = data.get(0);
        this.f77185k = subject;
        if (subject.getKnowledge() != null && this.f77185k.getKnowledge().getData() != null) {
            arrayList.addAll(this.f77185k.getKnowledge().getData());
        }
        m82982p6(arrayList);
        m83019r6();
    }

    private void initView() {
        this.f77177c = findViewById(C8207R.id.content_view);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f77178d = cToolbar;
        cToolbar.setTitle(this.f77175a);
        this.f77178d.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        this.f77178d.getRightAction().setVisibility(0);
        this.f77178d.setOnActionClickListener(this.f77192r);
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.lv_chapter);
        this.f77180f = swipeListView;
        swipeListView.m107073x(false);
        this.f77180f.m107217F(SwipeListView.f100641V0);
        this.f77180f.setOnItemClickListener(this.f77194t);
        this.f77180f.setOnItemLongClickListener(this.f77195u);
        SearchBar searchBar = new SearchBar(getApplicationContext());
        this.f77184j = searchBar;
        searchBar.setSearchText(C8207R.string.chaoxing_finding);
        this.f77184j.setOnClickListener(this.f77193s);
        this.f77180f.addHeaderView(this.f77184j);
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.header_subject_cover, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.iv_cover);
        this.f77179e = imageView;
        imageView.setOnClickListener(this.f77193s);
        this.f77180f.addHeaderView(viewInflate);
        AddChapterFooter addChapterFooter = new AddChapterFooter(this);
        this.f77188n = addChapterFooter;
        addChapterFooter.m82165a();
        this.f77188n.setOnClickListener(this.f77193s);
        this.f77180f.addFooterView(this.f77188n);
        ListFooter listFooter = new ListFooter(this);
        this.f77189o = listFooter;
        listFooter.setLoadEnable(false);
        this.f77180f.addFooterView(this.f77189o);
        ChapterAdapter chapterAdapter = new ChapterAdapter(this, this.f77186l);
        this.f77187m = chapterAdapter;
        chapterAdapter.m82198g(this.f77196v);
        this.f77180f.setAdapter((BaseAdapter) this.f77187m);
        this.f77181g = (TextView) findViewById(C8207R.id.tv_prompt_message);
        m83020s6();
        this.f77181g.setVisibility(8);
        this.f77182h = findViewById(C8207R.id.loading_transparent);
        View viewFindViewById = findViewById(C8207R.id.reload);
        this.f77183i = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f77193s);
        m83019r6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o6 */
    public void m82981o6() {
        String string = getString(C8207R.string.comment_detil);
        String string2 = getString(C8207R.string.sort_chapter);
        String string3 = getString(C8207R.string.course_chapter_inport);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        arrayList.add(string2);
        arrayList.add(string3);
        C26167c c26167c = new C26167c();
        c26167c.m107249c(this, arrayList);
        c26167c.m107257k(this.f77178d.getRightAction(), 53);
        c26167c.m107256j(new C21045p(c26167c, string, string2, string3));
    }

    /* renamed from: u6 */
    private void m82988u6(Chapter parent, List<Chapter> chapterList, List<Chapter> sortedList) {
        ArrayList arrayList = new ArrayList();
        Iterator<Chapter> it = chapterList.iterator();
        while (it.hasNext()) {
            Chapter next = it.next();
            if (next.getLayer() == parent.getLayer() + 1 && next.getParentnodeid() == parent.getId()) {
                arrayList.add(next);
                it.remove();
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m82990v6(arrayList);
        for (Chapter chapter : arrayList) {
            sortedList.add(chapter);
            m82988u6(chapter, chapterList, sortedList);
        }
    }

    /* renamed from: I5 */
    public final void m82996I5(Chapter chapter) throws UnsupportedEncodingException {
        if (chapter == null) {
            try {
                chapter = m83003U5();
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        String strM83010c6 = m83010c6(true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("courseid", this.f77176b);
        if (chapter != null) {
            jSONObject.put("layer", chapter.getLayer());
            jSONObject.put("pid", chapter.getId());
        }
        jSONObject.put("cardid", 0);
        jSONObject.put("knowledgeid", 0);
        String string = jSONObject.toString();
        String strEncode = URLEncoder.encode(strM83010c6, "UTF-8");
        String strEncode2 = URLEncoder.encode(string, "UTF-8");
        C6934g.m25647g().m25677t(this, String.format(C40267b.f146632v + "ananas/editor-inner.html?conf=%s&params=%s&t=%s", strEncode, strEncode2, System.currentTimeMillis() + ""), getString(C8207R.string.course_chapter_add_chapter_title), 37009, string, strM83010c6);
    }

    /* renamed from: J5 */
    public final void m82997J5(Chapter chapter) {
        Intent intent = new Intent(this, (Class<?>) AddSubjectUnitActivity.class);
        intent.putExtra("courseId", this.f77185k.getId());
        if (chapter == null) {
            intent.putExtra("chapterId", "");
        } else {
            intent.putExtra("chapterId", chapter.getId() + "");
        }
        startActivityForResult(intent, f77174z);
    }

    /* renamed from: K5 */
    public final LiveData<String> m82998K5(Context context, Uri imageUri) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (imageUri == null) {
            mediatorLiveData.postValue(null);
            return mediatorLiveData;
        }
        mediatorLiveData.addSource(C40729a.m165576b(new C21031b(context.getApplicationContext(), imageUri)).execute(), new C21030a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: O5 */
    public final void m82999O5(Chapter chapter) {
        this.f77191q.m85338a(this.f77176b, chapter.getId() + "").observe(this, new C21047r(chapter));
    }

    /* renamed from: P5 */
    public final void m83000P5(Chapter chapter) throws UnsupportedEncodingException {
        try {
            int iM83001R5 = m83001R5(chapter);
            String strM83010c6 = m83010c6(true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseid", this.f77176b);
            jSONObject.put("knowledgeid", chapter.getId());
            jSONObject.put("cardid", iM83001R5);
            String string = jSONObject.toString();
            String strEncode = URLEncoder.encode(strM83010c6, "UTF-8");
            String strEncode2 = URLEncoder.encode(string, "UTF-8");
            C6934g.m25647g().m25677t(this, String.format(C40267b.f146632v + "ananas/editor-inner.html?conf=%s&params=%s&t=%s", strEncode, strEncode2, System.currentTimeMillis() + ""), getString(C8207R.string.course_chapter_edit_title), 37009, string, strM83010c6);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: T5 */
    public final List<BottomItem> m83002T5() {
        ArrayList arrayList = new ArrayList();
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(getResources().getString(C8207R.string.take_photo));
        arrayList.add(bottomItem);
        BottomItem bottomItem2 = new BottomItem();
        bottomItem2.setTitle(getResources().getString(C8207R.string.choose_local_image));
        arrayList.add(bottomItem2);
        BottomItem bottomItem3 = new BottomItem();
        bottomItem3.setTitle(getResources().getString(C8207R.string.view_original_image));
        arrayList.add(bottomItem3);
        return arrayList;
    }

    /* renamed from: U5 */
    public final Chapter m83003U5() {
        for (int size = this.f77186l.size() - 1; size >= 0; size--) {
            Chapter chapter = this.f77186l.get(size);
            if (chapter.getLayer() == 1) {
                return chapter;
            }
        }
        return null;
    }

    /* renamed from: W5 */
    public final void m83004W5(SubjectResponse result, Chapter chapter) {
        if (result == null) {
            return;
        }
        if (result.getResult() != 1) {
            C6518a.m23606k(this, result.getErrorMsg()).m23623s();
            return;
        }
        Iterator<Chapter> it = this.f77185k.getKnowledge().getData().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (chapter.getId() == it.next().getId()) {
                it.remove();
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f77185k.getKnowledge().getData());
        m82982p6(arrayList);
    }

    /* renamed from: X5 */
    public final void m83005X5(Result result) {
        this.f77178d.getRightAction().setEnabled(true);
        String rawData = result.getRawData();
        if (!C26117w.m106865q(rawData)) {
            try {
                result.setStatus(new JSONObject(rawData).optInt("status", 0));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (result.getStatus() != 1) {
            C6518a.m23606k(this, "导入失败").m23623s();
        } else {
            C6518a.m23606k(this, "导入成功").m23623s();
            m83013g6(true, C23470c.f86893b);
        }
    }

    /* renamed from: Y5 */
    public final void m83006Y5(SubjectResponse2 result) {
        this.f77182h.setVisibility(8);
        this.f77178d.getRightAction().setEnabled(true);
        if (result == null) {
            result = new SubjectResponse2();
        }
        if (result.getStatus() != 1) {
            C6518a.m23606k(this, "导入失败").m23623s();
        } else {
            C6518a.m23606k(this, "导入成功").m23623s();
            m83013g6(true, C23470c.f86893b);
        }
    }

    /* renamed from: Z5 */
    public final void m83007Z5(SubjectResponse2 result) {
        this.f77182h.setVisibility(8);
        this.f77178d.getRightAction().setEnabled(true);
        if (result == null) {
            result = new SubjectResponse2();
            result.setMsg("导入失败");
        }
        String msg = result.getMsg();
        if (result.getStatus() != 1) {
            C6518a.m23606k(this, C26117w.m106867s(msg) ? "导入失败" : msg).m23623s();
            return;
        }
        if (C26117w.m106867s(msg)) {
            msg = "导入成功";
        }
        C6518a.m23606k(this, msg).m23623s();
        m83013g6(true, C23470c.f86893b);
    }

    /* renamed from: a6 */
    public final void m83008a6(String json) {
        Resource resource;
        Resource resourceM155420t;
        Subject subject;
        this.f77182h.setVisibility(8);
        if (C26117w.m106865q(json)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("imageUrl");
            if (!C26117w.m106865q(strOptString) && (subject = this.f77185k) != null) {
                subject.setImageurl(strOptString);
                m83019r6();
            }
            String strOptString2 = jSONObject.optString("ztdata");
            if (C26117w.m106865q(strOptString2) || (resource = (Resource) C41243d.m166798a().m107935r(strOptString2, Resource.class)) == null || (resourceM155420t = C37773j.m155402w(this).m155420t(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey())) == null) {
                return;
            }
            resourceM155420t.setContent(resource.getContent());
            C37773j.m155402w(this).m155425z(resourceM155420t);
            C21249s.m83936c().m83938e();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b6 */
    public final void m83009b6() {
        this.f77189o.setLoadEnable(false);
        this.f77181g.setVisibility(0);
    }

    /* renamed from: c6 */
    public final String m83010c6(boolean nojob) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("image");
            jSONArray.put("camera");
            jSONArray.put("audio");
            jSONArray.put("cloud");
            jSONArray.put("file");
            jSONArray.put("note");
            jSONArray.put("qa");
            jSONArray.put("cx_copy_link");
            jSONArray.put("bbs");
            jSONArray.put("chapter");
            jSONArray.put("work");
            if (nojob) {
                jSONObject.put("nojob", nojob);
            }
            jSONObject.put("tools", jSONArray);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: d6 */
    public final void m83011d6(List<Note> selectedList) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (Note note : selectedList) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", note.getTitle());
                jSONObject.put("link", String.format("https://groupyd.chaoxing.com/share/note/%s/note_detail?from=special", note.getCid()));
                jSONObject.put("cid", note.getCid());
                jSONArray.put(jSONObject);
            }
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            type.addFormDataPart("courseId", this.f77176b);
            type.addFormDataPart("data", jSONArray.toString());
            this.f77182h.setVisibility(0);
            this.f77178d.getRightAction().setEnabled(false);
            this.f77191q.m85340c(type.build()).observe(this, new C21036g());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e6 */
    public final void m83012e6(List<Resource> selectedList) {
        try {
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            type.addFormDataPart("id", this.f77176b);
            type.addFormDataPart("data", C41243d.m166798a().m107913D(selectedList));
            this.f77178d.getRightAction().setEnabled(false);
            this.f77182h.setVisibility(0);
            this.f77191q.m85341d(type.build()).observe(this, new C21035f());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g6 */
    public final void m83013g6(boolean showLoading, long delayTime) {
        this.f77183i.setVisibility(8);
        this.f77191q.m85339b(this.f77176b).observe(this, new C21046q(showLoading));
    }

    /* renamed from: i6 */
    public final void m83014i6() {
        Intent intent = new Intent(this, (Class<?>) NoteListResultFragment.class);
        intent.putExtra("choiceModel", true);
        intent.putExtra(C10883e.f36843a, C10883e.f36826J);
        C37442g.m153805c(this, intent, C23129w.f85292m);
    }

    /* renamed from: j6 */
    public final void m83015j6() {
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.import_subject_chapter));
        if (C39327a.f143003I) {
            arrayList.add(getResources().getString(C8207R.string.import_notes));
        }
        c40279a.m163559i(this, arrayList);
        c40279a.m163574x(this.f77198x);
        c40279a.m163576z(getWindow().getDecorView());
    }

    /* renamed from: k6 */
    public final void m83016k6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("noSuffix");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("100000001");
        arrayList2.add("100000017");
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(100);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setSupportExp(arrayList);
        cloudSelectRules.setContainZTChapter(1);
        cloudSelectRules.setSubscribeSupportExp(arrayList2);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C21037h());
    }

    /* renamed from: n6 */
    public final void m83018n6() {
        C40279a c40279a = new C40279a();
        c40279a.m163557B(this, m83002T5(), "", true);
        c40279a.m163574x(this.f77198x);
        c40279a.m163576z(getWindow().getDecorView());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        JCameraResult jCameraResult;
        List<Uri> imageUris;
        if (requestCode == 3670) {
            return;
        }
        if (requestCode == 35200) {
            if (resultCode != -1 || data == null || (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) == null || jCameraResult.getOptMode() != 1 || (imageUris = jCameraResult.getImageUris()) == null || imageUris.isEmpty()) {
                return;
            }
            m83023y6(imageUris.get(0));
            return;
        }
        if (requestCode == 37010) {
            if (resultCode == -1) {
                m83013g6(true, 0L);
                return;
            }
            return;
        }
        if (requestCode != C23129w.f85292m) {
            if (requestCode == 35201 && resultCode == -1 && data != null) {
                AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
                if (albumResultM27595e.getSelectedList().isEmpty()) {
                    return;
                }
                m83023y6(albumResultM27595e.getSelectedList().get(0));
                return;
            }
            return;
        }
        if (resultCode != -1 || data == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String stringExtra = data.getStringExtra("_note_data_holder_id");
        ArrayList arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            arrayList2.addAll(selectNoteData);
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Parcelable parcelable = (Parcelable) it.next();
                if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                    arrayList.add((Note) parcelable);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m83011d6(arrayList);
    }

    /* renamed from: r6 */
    public final void m83019r6() {
        Subject subject = this.f77185k;
        if (subject == null) {
            return;
        }
        C26119y.m106942q(this, ImageUrlBuilder.m98169l(subject.getImageurl()).m98180k(C6515e.m23596a(this).getWidth()).m98174e((int) C6514d.m23592a(this, 202.0f)).m98171b(), this.f77179e, C8207R.drawable.ic_course_cover);
    }

    /* renamed from: s6 */
    public final void m83020s6() {
        String string = getString(C8207R.string.course_create_unit_tag1);
        String string2 = getString(C8207R.string.course_create_unit_tag2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + string2 + getString(C8207R.string.course_create_unit_tag3));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-16737793), string.length(), string.length() + string2.length(), 33);
        spannableStringBuilder.setSpan(new C21040k(), string.length(), string.length() + string2.length(), 33);
        this.f77181g.setText(spannableStringBuilder);
        this.f77181g.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: t6 */
    public final void m83021t6() {
        this.f77189o.setLoadEnable(true);
        this.f77189o.m107020f(getString(C8207R.string.comment_slide_left_delete));
        this.f77181g.setVisibility(8);
    }

    /* renamed from: w6 */
    public final void m83022w6(int layer) {
        Intent intent = new Intent(this, (Class<?>) EditSubjectActivity.class);
        intent.putExtra("title", "排序");
        intent.putExtra("id", this.f77176b);
        intent.putExtra("position", this.f77180f.getFirstVisiblePosition());
        if (layer == 1) {
            intent.putExtra("sortMode", 1);
        } else {
            intent.putExtra("sortMode", 0);
        }
        startActivityForResult(intent, f77171C);
    }

    /* renamed from: z6 */
    public final void m83024z6() {
        if (this.f77185k != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f77185k.getImageurl());
            C6934g.m25647g().m25658K(this, arrayList, 0);
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m82965T4(SubjectActivity subjectActivity, String str) {
        subjectActivity.getClass();
        if (str == null) {
            return;
        }
        try {
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            type.addFormDataPart("courseId", subjectActivity.f77176b);
            type.addFormDataPart("knowledgeId", subjectActivity.f77176b);
            File file = new File(str);
            type.addFormDataPart("file", file.getName(), new C10816k(file, subjectActivity.new C21032c()));
            subjectActivity.f77191q.m85342e(type.build()).observe(subjectActivity, subjectActivity.new C21033d());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: p6 */
    private void m82982p6(List<Chapter> chapterList) {
        List<Chapter> listM82964L5 = m82964L5(chapterList);
        this.f77186l.clear();
        this.f77186l.addAll(listM82964L5);
        this.f77187m.notifyDataSetChanged();
        listM82964L5.clear();
        if (this.f77186l.isEmpty()) {
            this.f77188n.m82165a();
            m83009b6();
        } else {
            this.f77188n.m82166b();
            m83021t6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q6 */
    public void m82984q6() {
        AlbumSelector.m27593c().m27601d(0).m27604g(1).m27598a(CropConfig.create(true).setSupportSettingSize(false).setAspectRatioX(CreateSubjectActivity.f78513L).setAspectRatioY(CreateSubjectActivity.f78514M)).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, 35201);
    }

    /* renamed from: v6 */
    private void m82990v6(List<Chapter> chapterList) {
        for (int size = chapterList.size() - 1; size > 0; size--) {
            int i11 = 0;
            while (i11 < size) {
                int i12 = i11 + 1;
                if (chapterList.get(i12).getIndexorder() < chapterList.get(i11).getIndexorder()) {
                    chapterList.add(i11, chapterList.remove(i12));
                }
                i11 = i12;
            }
        }
    }

    /* renamed from: R5 */
    public final int m83001R5(Chapter chapter) {
        CardData card = chapter.getCard();
        if (card == null || card.getData() == null || card.getData().isEmpty()) {
            return 0;
        }
        return card.getData().get(0).getId();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: m6 */
    public final void m83017m6() {
        C12265d.m47318b().m47322e("subjectChapters", this.f77186l);
        Bundle bundle = new Bundle();
        bundle.putString("subjectId", this.f77176b);
        Intent intent = new Intent(this, (Class<?>) SubjectChapterSearchActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        WebViewerUtil.m93623c().m93628g();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_subject);
        this.f77175a = getIntent().getStringExtra("title");
        this.f77176b = getIntent().getStringExtra("id");
        this.f77191q = (SubjectViewModel) new ViewModelProvider(this).get(SubjectViewModel.class);
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C21592x.m85366d().m85374i(null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        if (this.f77185k == null) {
            m83013g6(true, 0L);
        } else {
            m83013g6(false, C23470c.f86893b);
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: y6 */
    public final void m83023y6(Uri imageUri) {
        m82998K5(this, imageUri).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SubjectActivity.m82965T4(this.f77343a, (String) obj);
            }
        });
    }
}
