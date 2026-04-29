package com.chaoxing.mobile.forward;

import ai.C0148a;
import android.app.LoaderManager;
import android.content.Intent;
import android.content.Loader;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.course.C7321e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.manager.C8739k2;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.C21562b;
import com.chaoxing.mobile.resource.p246ui.CourseListHubFragment;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardCourseActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: k */
    public static final int f45894k = 26640;

    /* renamed from: l */
    public static final int f45895l = 26641;

    /* renamed from: m */
    public static final int f45896m = 26642;

    /* renamed from: n */
    public static final int f45897n = 26643;

    /* renamed from: o */
    public static final int f45898o = 26644;

    /* renamed from: p */
    public static final int f45899p = 34305;

    /* renamed from: c */
    public ForwardParams f45902c;

    /* renamed from: d */
    public SourceData f45903d;

    /* renamed from: e */
    public List<ConversationInfo> f45904e;

    /* renamed from: f */
    public View f45905f;

    /* renamed from: g */
    public TextView f45906g;

    /* renamed from: h */
    public CourseListHubFragment f45907h;

    /* renamed from: i */
    public View f45908i;

    /* renamed from: a */
    public List<Course> f45900a = new ArrayList();

    /* renamed from: b */
    public ArrayList<Attachment> f45901b = new ArrayList<>();

    /* renamed from: j */
    public C21562b.g f45909j = new C13353a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardCourseActivity$a */
    public class C13353a implements C21562b.g {
        public C13353a() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21562b.g
        /* renamed from: a */
        public void mo51460a(Object object) {
            Course course = (Course) object;
            if (!ForwardCourseActivity.this.m51452n5() || ForwardCourseActivity.this.f45902c.getForwardMode() == 4) {
                C6518a.m23606k(ForwardCourseActivity.this, "暂不支持的转发类型").m23623s();
            } else {
                ForwardCourseActivity.this.m51459z5(course);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21562b.g
        /* renamed from: b */
        public void mo51461b(Object object) {
            if (!(object instanceof Course)) {
                ForwardCourseActivity.this.m51455t5((Clazz) object);
                return;
            }
            Course course = (Course) object;
            ArrayList<Clazz> arrayList = course.clazzList;
            if (arrayList != null && arrayList.size() > 1) {
                ForwardCourseActivity.this.m51447I5(course);
                return;
            }
            ArrayList<Clazz> arrayList2 = course.clazzList;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                C6518a.m23606k(ForwardCourseActivity.this, "暂无班级").m23623s();
            } else {
                ForwardCourseActivity.this.m51455t5(course.clazzList.get(0));
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21562b.g
        /* renamed from: c */
        public void mo51462c(Object object) {
            if (!(object instanceof Course)) {
                Clazz clazz = (Clazz) object;
                ForwardCourseActivity.this.m51457v5(clazz.bbsid, clazz.course, clazz);
                return;
            }
            Course course = (Course) object;
            ArrayList<Clazz> arrayList = course.clazzList;
            if (arrayList == null || (arrayList != null && arrayList.isEmpty())) {
                ForwardCourseActivity.this.m51453q5(course);
            } else {
                ForwardCourseActivity.this.m51457v5(course.bbsid, course, null);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21562b.g
        /* renamed from: d */
        public void mo51463d(Object object) {
            ForwardCourseActivity.this.m51458y5((Course) object);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardCourseActivity$b */
    public class C13354b implements C7321e.a {

        /* renamed from: a */
        public final /* synthetic */ Course f45911a;

        public C13354b(final Course val$course) {
            this.f45911a = val$course;
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7321e.a
        /* renamed from: a */
        public void mo27217a(Resource chooseFolder) {
            ForwardCourseActivity.this.m51450j5(this.f45911a, chooseFolder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardCourseActivity$c */
    public class C13355c implements InterfaceC39534f<String> {
        public C13355c() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    if (new JSONObject(response.m160413a()).optBoolean("status")) {
                        C6518a.m23605j(ForwardCourseActivity.this, C8207R.string.forward_successful).m23623s();
                        ForwardCourseActivity.this.setResult(-1);
                        ForwardCourseActivity.this.finish();
                        return;
                    } else {
                        ForwardCourseActivity forwardCourseActivity = ForwardCourseActivity.this;
                        C6518a.m23606k(forwardCourseActivity, forwardCourseActivity.getString(C8207R.string.forward_failed)).m23623s();
                        return;
                    }
                }
                ForwardCourseActivity forwardCourseActivity2 = ForwardCourseActivity.this;
                C6518a.m23606k(forwardCourseActivity2, forwardCourseActivity2.getString(C8207R.string.forward_failed)).m23623s();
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
    /* renamed from: com.chaoxing.mobile.forward.ForwardCourseActivity$d */
    public class C13356d implements Observer<C32518b<TData<Group>>> {

        /* renamed from: a */
        public final /* synthetic */ Course f45914a;

        /* renamed from: b */
        public final /* synthetic */ Clazz f45915b;

        public C13356d(final Course val$course, final Clazz val$clazz) {
            this.f45914a = val$course;
            this.f45915b = val$clazz;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Group>> apiResponse) {
            if (apiResponse.m132375f()) {
                ForwardCourseActivity.this.f45905f.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ForwardCourseActivity.this.f45905f.setVisibility(8);
                TData<Group> tData = apiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    ForwardCourseActivity.this.m51456u5(apiResponse.f125855c.getData(), this.f45914a, this.f45915b);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                ForwardCourseActivity.this.f45905f.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardCourseActivity$e */
    public class C13357e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f45917a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                new C15932u().m61537e(ForwardCourseActivity.this, this.f45917a);
                C6518a.m23605j(ForwardCourseActivity.this, C8207R.string.forward_successful).m23623s();
            } else if (obj.equals(2)) {
                ForwardCourseActivity forwardCourseActivity = ForwardCourseActivity.this;
                C6518a.m23606k(forwardCourseActivity, forwardCourseActivity.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(ForwardCourseActivity.this, "该班级已禁言").m23623s();
            }
            ForwardCourseActivity.this.setResult(-1);
            ForwardCourseActivity.this.finish();
        }

        public C13357e(final ConversationInfo val$conversationInfo) {
            this.f45917a = val$conversationInfo;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardCourseActivity$f */
    public class C13358f extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f45919a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f45919a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(ForwardCourseActivity.this, (ConversationInfo) it.next());
                }
                C6518a.m23605j(ForwardCourseActivity.this, C8207R.string.forward_successful).m23623s();
            } else if (obj.equals(2)) {
                ForwardCourseActivity forwardCourseActivity = ForwardCourseActivity.this;
                C6518a.m23606k(forwardCourseActivity, forwardCourseActivity.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(ForwardCourseActivity.this, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(ForwardCourseActivity.this, "不能跟自己聊天").m23623s();
            }
            ForwardCourseActivity.this.setResult(-1);
            ForwardCourseActivity.this.finish();
        }

        public C13358f(final List val$list_selected) {
            this.f45919a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardCourseActivity$g */
    public class C13359g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f45921a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f45921a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(ForwardCourseActivity.this, (ConversationInfo) it.next());
                }
                C6518a.m23605j(ForwardCourseActivity.this, C8207R.string.forward_successful).m23623s();
            } else if (obj.equals(2)) {
                ForwardCourseActivity forwardCourseActivity = ForwardCourseActivity.this;
                C6518a.m23606k(forwardCourseActivity, forwardCourseActivity.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(ForwardCourseActivity.this, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(ForwardCourseActivity.this, "不能跟自己聊天").m23623s();
            }
            ForwardCourseActivity.this.setResult(-1);
            ForwardCourseActivity.this.finish();
        }

        public C13359g(final List val$list_selected) {
            this.f45921a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardCourseActivity$h */
    public class C13360h implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public Course f45923a;

        public C13360h(Course course) {
            this.f45923a = course;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(ForwardCourseActivity.this, args);
            dataLoader.setOnCompleteListener(new C13361i(ForwardCourseActivity.this, null));
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            ForwardCourseActivity.this.getLoaderManager().destroyLoader(loader.getId());
            ForwardCourseActivity.this.f45905f.setVisibility(8);
            ForwardCourseActivity.this.m51445G5(loader.getId(), data, this.f45923a);
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardCourseActivity$i */
    public class C13361i implements DataLoader.OnCompleteListener {
        public C13361i() {
        }

        public /* synthetic */ C13361i(ForwardCourseActivity forwardCourseActivity, C13353a c13353a) {
            this();
        }

        @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
        public void onCompleteInBackground(int loaderId, Result result) {
            if (loaderId != 34305) {
                return;
            }
            DataParser.parseResultStatus(ForwardCourseActivity.this, result);
        }
    }

    /* renamed from: n5 */
    public final boolean m51452n5() {
        return true;
    }

    /* renamed from: C5 */
    private String m51427C5(List<String> textContent) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < textContent.size(); i11++) {
            if (i11 == textContent.size() - 1) {
                sb2.append(textContent.get(i11));
            } else {
                sb2.append(textContent.get(i11));
                sb2.append("<br>");
            }
        }
        return sb2.toString();
    }

    private void initView() {
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f45905f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f45906g = (TextView) this.f45905f.findViewById(C8207R.id.tvLoading);
        this.f45908i = findViewById(C8207R.id.flContainer);
    }

    /* renamed from: w5 */
    private void m51440w5(final ConversationInfo conversationInfo) {
        ArrayList<Attachment> arrayList = this.f45901b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        C8739k2 c8739k2 = new C8739k2(this);
        c8739k2.m33510p(conversationInfo);
        c8739k2.m33503i(this.f45901b, new C13357e(conversationInfo));
    }

    /* renamed from: x5 */
    private void m51441x5(final List<ConversationInfo> list_selected, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        ArrayList arrayList = new ArrayList();
        if (content != null && !content.isEmpty()) {
            Iterator<SourceData.ContentInfo> it = content.iterator();
            while (it.hasNext()) {
                arrayList.add(C13449m.m51819I(it.next()));
            }
        }
        if (listPic != null && !listPic.isEmpty()) {
            Iterator<AlbumItem> it2 = listPic.iterator();
            while (it2.hasNext()) {
                ChatMessageBody chatMessageBodyM51817G = C13449m.m51817G(it2.next());
                if (chatMessageBodyM51817G != null) {
                    arrayList.add(chatMessageBodyM51817G);
                }
            }
        }
        ArrayList<Attachment> arrayList2 = this.f45901b;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this);
            c8739k2.m33499e(list_selected);
            c8739k2.m33504j(this.f45901b, arrayList, new C13358f(list_selected));
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            C8739k2 c8739k22 = new C8739k2(this);
            c8739k22.m33499e(list_selected);
            c8739k22.m33507m(arrayList, new C13359g(list_selected));
        }
    }

    /* renamed from: A5 */
    public final void m51442A5(List<Clazz> clazzList) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (Clazz clazz : clazzList) {
            ConversationInfo conversationInfo = new ConversationInfo();
            conversationInfo.setId(clazz.chatid);
            conversationInfo.setTitle(clazz.course.name + "(" + clazz.name + ")");
            conversationInfo.setContent(new SpannableString(clazz.name));
            conversationInfo.setType(11);
            conversationInfo.setPic(clazz.course.imageurl);
            arrayList.add(conversationInfo);
        }
        this.f45904e = arrayList;
        Intent intent = new Intent(this, (Class<?>) ShareToChatActivity.class);
        intent.putExtra("title", "确认发送");
        intent.putParcelableArrayListExtra("listSelected", arrayList);
        intent.putParcelableArrayListExtra("attachment", this.f45901b);
        ArrayList<? extends Parcelable> arrayList2 = (ArrayList) this.f45902c.getSourceData().getPictureInfoList();
        if (!C33960f.m137131g(arrayList2)) {
            intent.putParcelableArrayListExtra("pictureList", arrayList2);
        }
        ArrayList<? extends Parcelable> arrayList3 = (ArrayList) this.f45902c.getSourceData().getTextContent();
        if (!C33960f.m137131g(arrayList3)) {
            intent.putParcelableArrayListExtra("textContent", arrayList3);
        }
        startActivityForResult(intent, f45898o);
    }

    /* renamed from: E5 */
    public final CourseGroupClassItem m51443E5(Course course, Clazz clazz) {
        CourseGroupClassItem courseGroupClassItem = new CourseGroupClassItem();
        if (clazz == null) {
            return CourseTopicListTitleBarDialog.m61812h(course.f23564id, course.role);
        }
        courseGroupClassItem.setRule(1);
        courseGroupClassItem.setChatId(clazz.chatid);
        courseGroupClassItem.setClassBbsid(clazz.bbsid);
        courseGroupClassItem.setClassId(clazz.f23564id);
        courseGroupClassItem.setbName(clazz.name);
        courseGroupClassItem.setCourseId(course.f23564id);
        return courseGroupClassItem;
    }

    /* renamed from: F5 */
    public final String m51444F5(List<Resource> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("selectInfo", C41243d.m166798a().m107913D(list));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: I5 */
    public final void m51447I5(Course course) {
        Intent intent = new Intent(this, (Class<?>) ClazzSelectorActivity.class);
        Bundle bundle = new Bundle();
        course.chapterList = new ArrayList<>();
        ArrayList<Clazz> arrayList = course.clazzList;
        ArrayList<Clazz> arrayList2 = new ArrayList<>();
        Iterator<Clazz> it = arrayList.iterator();
        while (it.hasNext()) {
            Clazz clazzCopy = it.next().copy();
            if (clazzCopy != null) {
                clazzCopy.course = null;
                arrayList2.add(clazzCopy);
            }
        }
        course.clazzList = arrayList2;
        bundle.putParcelable("course", course);
        bundle.putParcelableArrayList("clazzList", arrayList2);
        intent.putExtras(bundle);
        startActivityForResult(intent, f45894k);
    }

    /* renamed from: J5 */
    public final void m51448J5(final ConversationInfo conversationInfo, Clazz clazz) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversationInfo);
        this.f45904e = arrayList;
        Intent intent = new Intent(this, (Class<?>) ShareToChatActivity.class);
        if (C26117w.m106865q(clazz.name)) {
            intent.putExtra("title", "发送给 默认班级(" + clazz.studentcount + " 人)");
        } else {
            intent.putExtra("title", getString(C8207R.string.comment_send_to) + clazz.name + "(" + clazz.studentcount + "人)");
        }
        intent.putParcelableArrayListExtra("attachment", this.f45901b);
        ArrayList<? extends Parcelable> arrayList2 = (ArrayList) this.f45902c.getSourceData().getPictureInfoList();
        if (!C33960f.m137131g(arrayList2)) {
            intent.putParcelableArrayListExtra("pictureList", arrayList2);
        }
        ArrayList<? extends Parcelable> arrayList3 = (ArrayList) this.f45902c.getSourceData().getTextContent();
        if (!C33960f.m137131g(arrayList3)) {
            intent.putParcelableArrayListExtra("textContent", arrayList3);
        }
        startActivityForResult(intent, f45898o);
    }

    /* renamed from: K5 */
    public final void m51449K5(Object object, int type) {
        C21562b c21562b = new C21562b(object, this.f45908i, this, type, this.f45902c.getForwardMode() == 2 ? 1 : 0);
        c21562b.m85062d();
        c21562b.m85061c(this.f45909j);
    }

    /* renamed from: l5 */
    public final boolean m51451l5() {
        if (this.f45902c.getForwardMode() == 2) {
            return false;
        }
        int attachmentType = this.f45901b.get(0).getAttachmentType();
        return attachmentType == 18 || attachmentType == 2 || attachmentType == 3 || attachmentType == 4 || attachmentType == 6 || attachmentType == 17 || attachmentType == 29 || attachmentType == 26;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 26640) {
            if (resultCode != -1 || data == null) {
                return;
            }
            Bundle bundleExtra = data.getBundleExtra("data");
            Course course = (Course) bundleExtra.get("course");
            ArrayList parcelableArrayList = bundleExtra.getParcelableArrayList("clazzList");
            Iterator<Clazz> it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                it.next().course = course;
            }
            m51442A5(parcelableArrayList);
            return;
        }
        if (requestCode == 26641) {
            if (resultCode == -1) {
                setResult(-1, null);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 26642 || requestCode == 26643) {
            if (resultCode == -1) {
                finish();
            }
        } else if (requestCode == 26644 && resultCode == -1 && data != null) {
            m51441x5(this.f45904e, data.getParcelableArrayListExtra("content"), data.getParcelableArrayListExtra(C41240a.f149751n));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f45907h.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    /* renamed from: q5 */
    public final void m51453q5(Course course) {
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C40492a.m164774h(course.f23564id));
        getLoaderManager().destroyLoader(f45899p);
        this.f45905f.setVisibility(0);
        this.f45906g.setText("话题正在加载…");
        getLoaderManager().initLoader(f45899p, bundle, new C13360h(course));
    }

    /* renamed from: t5 */
    public final void m51455t5(Clazz clazz) {
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setId(clazz.chatid);
        if (C26117w.m106865q(clazz.name)) {
            conversationInfo.setTitle(clazz.course.name + "默认班级");
            conversationInfo.setContent(new SpannableString("默认班级"));
        } else {
            conversationInfo.setTitle(clazz.course.name + "(" + clazz.name + ")");
            conversationInfo.setContent(new SpannableString(clazz.name));
        }
        conversationInfo.setType(11);
        conversationInfo.setPic(clazz.course.imageurl);
        m51448J5(conversationInfo, clazz);
    }

    /* renamed from: u5 */
    public final void m51456u5(Group group, Course course, Clazz clazz) {
        Intent intent = new Intent(this, (Class<?>) CreateTopicActivityNew.class);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(group);
        Bundle bundle = new Bundle();
        bundle.putParcelable("forwardParams", this.f45902c);
        bundle.putParcelableArrayList("selectedGroups", arrayList);
        bundle.putInt("from", C10883e.f36861j);
        bundle.putParcelable("courseGroupClassInfo", m51443E5(course, clazz));
        if (this.f45903d.getPictureInfoList() != null) {
            bundle.putParcelableArrayList("pictureList", new ArrayList<>(this.f45903d.getPictureInfoList()));
        }
        List<SourceData.ContentInfo> textContent = this.f45903d.getTextContent();
        if (textContent != null && !textContent.isEmpty()) {
            bundle.putString(CreateTopicActivityNew.f51321l1, ForwardActivity.m51247k7(textContent));
        }
        intent.putExtra("args", bundle);
        intent.putExtras(bundle);
        startActivityForResult(intent, f45895l);
    }

    /* renamed from: z5 */
    public final void m51459z5(Course course) {
        C7321e.m27214a(this, course.f23564id, course.name, new C13354b(course));
    }

    /* renamed from: G5 */
    public final void m51445G5(int id2, Result data, Course course) {
        if (id2 != 34305) {
            return;
        }
        m51446H5(data, course);
    }

    /* renamed from: H5 */
    public final void m51446H5(Result result, Course course) {
        if (result.getStatus() == 1) {
            m51457v5(course.bbsid, course, null);
        } else {
            C6518a.m23606k(this, result.getMessage()).m23623s();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j5 */
    public final void m51450j5(Course course, Resource chooseFolder) {
        String str;
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(chooseFolder);
        List<Resource> listM51767d = C13436b.m51763g().m51767d(this.f45903d, this.f45902c);
        if (listM51767d.isEmpty()) {
            C6518a.m23606k(this, "暂不支持的转发类型").m23623s();
            return;
        }
        String strM51444F5 = m51444F5(listM51767d);
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class);
        String str2 = course.f23564id;
        if (folderInfoM82692k.getCfid() == -1) {
            str = "0";
        } else {
            str = folderInfoM82692k.getCfid() + "";
        }
        interfaceC37478d.m154155k(str2, str, strM51444F5, false).mo160392i(new C13355c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_forward_course);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            ForwardParams forwardParams = (ForwardParams) extras.getParcelable("forwardParams");
            this.f45902c = forwardParams;
            List<Attachment> attachmentList = forwardParams.getAttachmentList();
            this.f45903d = (SourceData) extras.getParcelable(ForwardActivity.f45700A1);
            this.f45901b.addAll(attachmentList);
        }
        this.f45907h = CourseListHubFragment.m84146o9(extras);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.flContainer, this.f45907h).commit();
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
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

    /* renamed from: s5 */
    public void m51454s5(Resource resource) {
        if (!CommonUtils.isFastClick()) {
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                ArrayList<Attachment> arrayList = this.f45901b;
                if (arrayList != null) {
                    if (arrayList.size() == 1) {
                        if (m51452n5()) {
                            m51449K5(contents, 0);
                            return;
                        } else {
                            m51449K5(contents, 1);
                            return;
                        }
                    }
                    m51449K5(contents, 0);
                    return;
                }
                return;
            }
            m51449K5(contents, 1);
        }
    }

    /* renamed from: v5 */
    public final void m51457v5(String bbsid, Course course, Clazz clazz) {
        if (C26117w.m106865q(bbsid)) {
            C6518a.m23606k(this, "小组bbsid不能为空").m23623s();
        } else {
            C0148a.m757c().m759b(bbsid, 256, new HashMap()).observe(this, new C13356d(course, clazz));
        }
    }

    /* renamed from: y5 */
    public final void m51458y5(Course course) {
        if (!m51451l5()) {
            C6518a.m23606k(this, "暂不支持的转发类型").m23623s();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("courseId", course.f23564id);
        bundle.putString("classId", "");
        bundle.putInt("mode", 3);
        bundle.putInt("from", 0);
        bundle.putParcelable("forwardParams", this.f45902c);
        C8107h.m31048c(this, EditorForTaskFragment.class, bundle, f45896m);
    }

    private void initData() {
    }
}
