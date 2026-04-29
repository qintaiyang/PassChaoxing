package com.chaoxing.mobile.librarys.common;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.attachment.model.UserForwordInfo;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.manager.C8739k2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.CreateChatOrAddMemberActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.ShareToChatActivity;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.player.attachment.C20401o;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.controllerpanel.C24774e;
import com.chaoxing.study.screencast.controllerpanel.MediaData;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.task.C26058b;
import fj.InterfaceC33089b;
import hk.C33665n;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ne.C37905a;
import ne.C37911g;
import ne.C37913i;
import ne.C37923s;
import p047bk.C2987b;
import p1063wv.C41240a;
import p716kf.C35305a;
import p716kf.C35309e;
import p990uj.InterfaceC40528k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16371k implements InterfaceC40528k {

    /* renamed from: g */
    public static final int f58474g = 65281;

    /* renamed from: b */
    public Activity f58475b;

    /* renamed from: c */
    public Fragment f58476c;

    /* renamed from: d */
    public Bundle f58477d;

    /* renamed from: e */
    public ContactPersonInfo f58478e;

    /* renamed from: f */
    public int f58479f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.k$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f58480a;

        public a(final CustomerDialog val$cd) {
            this.f58480a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f58480a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.k$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f58482a;

        /* renamed from: b */
        public final /* synthetic */ ContactPersonInfo f58483b;

        /* renamed from: c */
        public final /* synthetic */ Activity f58484c;

        /* renamed from: d */
        public final /* synthetic */ Fragment f58485d;

        /* renamed from: e */
        public final /* synthetic */ Bundle f58486e;

        /* renamed from: f */
        public final /* synthetic */ ArrayList f58487f;

        /* renamed from: g */
        public final /* synthetic */ int f58488g;

        public b(final CustomerDialog val$cd, final ContactPersonInfo val$personInfo, final Activity val$fActivity, final Fragment val$fragment, final Bundle val$args, final ArrayList val$pictureList, final int val$requestCode) {
            this.f58482a = val$cd;
            this.f58483b = val$personInfo;
            this.f58484c = val$fActivity;
            this.f58485d = val$fragment;
            this.f58486e = val$args;
            this.f58487f = val$pictureList;
            this.f58488g = val$requestCode;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f58482a.dismiss();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f58483b);
            C16371k.this.m63309v(this.f58484c, this.f58485d, this.f58486e, arrayList, null, this.f58487f, null, this.f58488g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.k$c */
    public class c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ Activity f58490a;

        /* renamed from: b */
        public final /* synthetic */ ConversationInfo f58491b;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                new C15932u().m61537e(this.f58490a, this.f58491b);
                C6518a.m23605j(this.f58490a, C8207R.string.forward_successful).m23623s();
            } else if (obj.equals(2)) {
                Activity activity = this.f58490a;
                C6518a.m23606k(activity, activity.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(this.f58490a, "该班级已禁言").m23623s();
            }
            this.f58490a.setResult(-1);
            this.f58490a.finish();
        }

        public c(final Activity val$activity, final ConversationInfo val$conversationInfo) {
            this.f58490a = val$activity;
            this.f58491b = val$conversationInfo;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.k$d */
    public class d implements C20401o.f {

        /* renamed from: a */
        public final /* synthetic */ Attachment f58493a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f58494b;

        public d(final Attachment val$attachment, final MutableLiveData val$liveData) {
            this.f58493a = val$attachment;
            this.f58494b = val$liveData;
        }

        @Override // com.chaoxing.mobile.player.attachment.C20401o.f
        /* renamed from: a */
        public void mo63311a(String path, String hd2, String sd2, String md2, String objectId) {
            this.f58493a.getAtt_video().setUrl(path);
            this.f58494b.postValue(this.f58493a);
        }

        @Override // com.chaoxing.mobile.player.attachment.C20401o.f
        public void onError() {
        }
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: c */
    public LiveData<Attachment> mo63291c(Context context, Attachment attachment) {
        Attachment attachmentM39510v;
        Intent intent;
        AttChatCourse att_chat_course;
        if ((context instanceof Activity) && (intent = ((Activity) context).getIntent()) != null) {
            String stringExtra = intent.getStringExtra("classId");
            if (!TextUtils.isEmpty(stringExtra) && attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getCourseInfo() != null) {
                att_chat_course.getCourseInfo().setClassid(stringExtra);
            }
        }
        if (attachment.getAtt_video() != null && (context instanceof FragmentActivity)) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            C20401o c20401o = new C20401o((Activity) context);
            c20401o.m80776v(new d(attachment, mutableLiveData));
            c20401o.m80768n((FragmentActivity) context, attachment);
            return mutableLiveData;
        }
        if (!C10355f0.m39454M(attachment) || (attachmentM39510v = C10355f0.m39510v(attachment)) == null) {
            C37913i.m155997r(context, attachment);
            return null;
        }
        PlayVoiceAttachment playVoiceAttachment = new PlayVoiceAttachment();
        playVoiceAttachment.setAttachment(attachmentM39510v);
        ArrayList arrayList = new ArrayList();
        arrayList.add(playVoiceAttachment);
        mo63297i(context, arrayList, 0, null);
        return null;
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: d */
    public void mo63292d(Activity activity, ConversationInfo conversationInfo) {
        ArrayList parcelableArrayListExtra;
        if (activity == null || (parcelableArrayListExtra = activity.getIntent().getParcelableArrayListExtra("attachmentList")) == null || parcelableArrayListExtra.isEmpty()) {
            return;
        }
        C8739k2 c8739k2 = new C8739k2(activity);
        c8739k2.m33510p(conversationInfo);
        c8739k2.m33503i(parcelableArrayListExtra, new c(activity, conversationInfo));
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: i */
    public void mo63297i(Context context, List<PlayVoiceAttachment> attachments, int position, int[][] recordPositions) {
        if (attachments == null || attachments.isEmpty()) {
            return;
        }
        for (PlayVoiceAttachment playVoiceAttachment : attachments) {
            Attachment attachmentM39510v = C10355f0.m39510v(playVoiceAttachment.getAttachment());
            if (attachmentM39510v != null) {
                playVoiceAttachment.setAttachment(attachmentM39510v);
            }
        }
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            C24774e.m101290s().m101301w(C8104e.m30969l().m30980n(), m63310w(attachments), position);
        } else {
            C37923s.m156063c(C8104e.m30969l().m30980n(), attachments, position, recordPositions != null ? recordPositions[0][1] : 0);
        }
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: j */
    public void mo63298j(Context context, Attachment attachment) {
        Attachment attachmentM39510v;
        Intent intent;
        AttChatCourse att_chat_course;
        if ((context instanceof Activity) && (intent = ((Activity) context).getIntent()) != null) {
            String stringExtra = intent.getStringExtra("classId");
            if (!TextUtils.isEmpty(stringExtra) && attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getCourseInfo() != null) {
                att_chat_course.getCourseInfo().setClassid(stringExtra);
            }
        }
        if (!C10355f0.m39454M(attachment) || (attachmentM39510v = C10355f0.m39510v(attachment)) == null) {
            C37913i.m155997r(context, attachment);
            return;
        }
        PlayVoiceAttachment playVoiceAttachment = new PlayVoiceAttachment();
        playVoiceAttachment.setAttachment(attachmentM39510v);
        ArrayList arrayList = new ArrayList();
        arrayList.add(playVoiceAttachment);
        mo63297i(context, arrayList, 0, null);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: o */
    public void mo63303o(Activity activity, Fragment fragment, ContactPersonInfo personInfo, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        Activity activity2 = activity;
        if (activity2 == null || args == null || personInfo == null) {
            return;
        }
        String name = personInfo.getName();
        ArrayList<? extends Parcelable> parcelableArrayList = args.getParcelableArrayList("attachmentList");
        ArrayList<? extends Parcelable> parcelableArrayList2 = args.getParcelableArrayList("pictureList");
        ArrayList<? extends Parcelable> parcelableArrayList3 = args.getParcelableArrayList("textContent");
        if (C33960f.m137131g(parcelableArrayList) && C33960f.m137131g(parcelableArrayList2) && C33960f.m137131g(parcelableArrayList3)) {
            CustomerDialog customerDialog = new CustomerDialog(activity2);
            customerDialog.m24858C("确定转发给：\n\n" + name);
            customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new a(customerDialog));
            customerDialog.m24869N(C7649b.f24733I, new b(customerDialog, personInfo, activity2, fragment, args, parcelableArrayList2, requestCode));
            customerDialog.show();
            return;
        }
        this.f58475b = activity2;
        this.f58476c = fragment;
        this.f58477d = args;
        this.f58478e = personInfo;
        this.f58479f = requestCode;
        Intent intent = new Intent(activity2, (Class<?>) ShareToChatActivity.class);
        intent.putExtra("title", activity2.getString(C8207R.string.comment_send_to));
        if (parcelableArrayList != null && parcelableArrayList.size() > 0) {
            intent.putParcelableArrayListExtra("attachment", parcelableArrayList);
        }
        ConversationInfo conversationInfoM33880h0 = C8768q1.m33732N0().m33880h0(personInfo);
        if (conversationInfoM33880h0 != null) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            arrayList.add(conversationInfoM33880h0);
            intent.putParcelableArrayListExtra("listSelected", arrayList);
        }
        if (parcelableArrayList2 != null && parcelableArrayList2.size() > 0) {
            intent.putParcelableArrayListExtra("pictureList", parcelableArrayList2);
        }
        if (parcelableArrayList3 != null && parcelableArrayList3.size() > 0) {
            intent.putParcelableArrayListExtra("textContent", parcelableArrayList3);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, 65281);
        } else {
            activity2.startActivityForResult(intent, 65281);
        }
    }

    /* renamed from: w */
    public final List<MediaData> m63310w(List<PlayVoiceAttachment> attachments) {
        ArrayList arrayList = new ArrayList();
        Iterator<PlayVoiceAttachment> it = attachments.iterator();
        while (it.hasNext()) {
            AttVoice att_voice = it.next().getAttachment().getAtt_voice();
            if (att_voice != null) {
                String strM86847R2 = C21883s.m86847R2(att_voice.getObjectId2());
                C35309e.m140620e().m140628k(att_voice.getIsMirror());
                C35309e.m140620e().m140627j(att_voice.getFid());
                if (att_voice.getIsMirror() == 1) {
                    strM86847R2 = C35305a.m140478i(C2987b.m4497r(att_voice.getFid(), att_voice.getIsMirror(), att_voice.getMirrorConfig()), AccountManager.m97946E().m97969F().getPuid(), "", att_voice.getObjectId2(), C35309e.m140620e().m140625h());
                }
                MediaData mediaData = new MediaData(null, strM86847R2, att_voice.getFileTitle());
                mediaData.setObjectId(att_voice.getObjectId2());
                mediaData.setDuration(att_voice.getVoiceLength() * 1000);
                arrayList.add(mediaData);
            }
        }
        return arrayList;
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: a */
    public boolean mo63289a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65281 && resultCode == -1 && data != null) {
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("content");
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra(C41240a.f149751n);
            ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
            arrayList.add(this.f58478e);
            m63309v(this.f58475b, this.f58476c, this.f58477d, arrayList, parcelableArrayListExtra, null, parcelableArrayListExtra2, this.f58479f);
            return false;
        }
        return false;
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: b */
    public Attachment mo63290b(Topic topic) {
        return C13449m.m51853n(topic);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: e */
    public Attachment mo63293e(TopicFolder topic, Group group) {
        return C13449m.m51854o(topic, group);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: f */
    public Attachment mo63294f(ConversationInfo conversationInfo) {
        return C13449m.m51850k(conversationInfo);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: g */
    public String mo63295g(Attachment attachment) {
        return C8280a.m31747b(attachment);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: h */
    public void mo63296h(Activity activity, List<Attachment> attachmentList, int playIndex) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (attachmentList.isEmpty()) {
            return;
        }
        Attachment attachment = attachmentList.get(playIndex);
        if (C37911g.m155910D(activity).m155936w(attachmentList)) {
            if (C37911g.m155910D(activity).m155933t(attachment)) {
                if (C37911g.m155910D(activity).m155932q().m23292J().m23064M()) {
                    C37911g.m155910D(activity).m155932q().m23292J().m23066O();
                    return;
                } else {
                    C37911g.m155910D(activity).m155932q().m23292J().m23067P();
                    return;
                }
            }
            C37911g.m155910D(activity).m155937x(activity, attachmentList, playIndex);
            return;
        }
        C37911g.m155910D(activity).m155937x(activity, attachmentList, playIndex);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: k */
    public Attachment mo63299k(CloudDiskFile1 cloudFile) {
        return C13449m.m51851l(cloudFile);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: l */
    public Attachment mo63300l(Context context, Note note, Account account) {
        return C13449m.m51837a(context, note, account);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: m */
    public void mo63301m(Context context, UserProfile userProfile) {
        UserForwordInfo userForwordInfoM155907a = C37905a.m155907a(userProfile);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(20);
        sourceData.setUserForwordInfo(userForwordInfoM155907a);
        C13449m.m51823M(context, sourceData);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: n */
    public Attachment mo63302n(Group group) {
        return C13449m.m51852m(group);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: p */
    public PopupWindow mo63304p(View view, Attachment attachment, int y11, String id2, Context context, boolean candel, InterfaceC33089b listener) {
        return C17351f.m67378n(view, attachment, y11, id2, context, candel, listener);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: q */
    public Attachment mo63305q(Context context, NoteInfo noteInfo) {
        return C13449m.m51839b(context, noteInfo);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: r */
    public Attachment mo63306r(NoteBook noteBook) {
        return C13449m.m51855p(noteBook);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: s */
    public Attachment mo63307s(Attachment attachment) {
        return C10355f0.m39510v(attachment);
    }

    @Override // p990uj.InterfaceC40528k
    /* renamed from: t */
    public Attachment mo63308t(Resource resource, Account account) {
        return C13449m.m51860u(resource, account);
    }

    /* renamed from: v */
    public final void m63309v(Activity activity, Fragment fragment, Bundle args, ArrayList<ContactPersonInfo> selectedItems, List<SourceData.ContentInfo> content, List<ForwardPictureInfo> pictureList, List<AlbumItem> listPic, int requestCode) {
        if (selectedItems.isEmpty()) {
            C6518a.m23606k(activity, "请选择联系人").m23623s();
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) CreateChatOrAddMemberActivity.class);
        if (args == null) {
            args = new Bundle();
        }
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        selPersonInfo.list_person.addAll(selectedItems);
        args.putParcelable(C33665n.f128666z, selPersonInfo);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (!C33960f.m137131g(content)) {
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
        if (pictureList != null && pictureList.size() > 0) {
            Iterator<ForwardPictureInfo> it3 = pictureList.iterator();
            while (it3.hasNext()) {
                ChatMessageBody chatMessageBodyM51818H = C13449m.m51818H(it3.next().getLocalPath());
                if (chatMessageBodyM51818H != null) {
                    arrayList.add(chatMessageBodyM51818H);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            args.putParcelableArrayList("chatMessageBodyList", arrayList);
        }
        intent.putExtras(args);
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }
}
