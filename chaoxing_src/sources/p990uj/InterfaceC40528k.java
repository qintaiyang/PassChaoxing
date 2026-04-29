package p990uj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.ContactPersonInfo;
import fj.InterfaceC33089b;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uj.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC40528k {

    /* renamed from: a */
    public static final InterfaceC40528k f147899a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.k$a */
    public static class a implements InterfaceC40528k {
        @Override // p990uj.InterfaceC40528k
        /* renamed from: a */
        public boolean mo63289a(int requestCode, int resultCode, Intent data) {
            return false;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: b */
        public Attachment mo63290b(Topic topic) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: c */
        public LiveData<Attachment> mo63291c(Context context, Attachment attachment) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: e */
        public Attachment mo63293e(TopicFolder topic, Group group) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: f */
        public Attachment mo63294f(ConversationInfo conversationInfo) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: k */
        public Attachment mo63299k(CloudDiskFile1 cloudFile) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: l */
        public Attachment mo63300l(Context context, Note note, Account account) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: n */
        public Attachment mo63302n(Group group) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: p */
        public PopupWindow mo63304p(View view, Attachment attachment, int y11, String id2, Context context, boolean canDel, InterfaceC33089b listener) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: q */
        public Attachment mo63305q(Context context, NoteInfo noteInfo) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: r */
        public Attachment mo63306r(NoteBook noteBook) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: s */
        public Attachment mo63307s(Attachment attachment) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: t */
        public Attachment mo63308t(Resource resource, Account account) {
            return null;
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: g */
        public String mo63295g(Attachment attachment) {
            return "";
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: d */
        public void mo63292d(Activity activity, ConversationInfo conversationInfo) {
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: j */
        public void mo63298j(Context context, Attachment attachment) {
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: m */
        public void mo63301m(Context context, UserProfile userProfile) {
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: h */
        public void mo63296h(Activity activity, List<Attachment> attachmentList, int playIndex) {
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: i */
        public void mo63297i(Context context, List<PlayVoiceAttachment> attachments, int position, int[][] recordPositions) {
        }

        @Override // p990uj.InterfaceC40528k
        /* renamed from: o */
        public void mo63303o(Activity activity, Fragment fragment, ContactPersonInfo personInfo, Bundle args, int requestCode) {
        }
    }

    /* renamed from: a */
    boolean mo63289a(int requestCode, int resultCode, Intent data);

    /* renamed from: b */
    Attachment mo63290b(Topic topic);

    /* renamed from: c */
    LiveData<Attachment> mo63291c(Context context, Attachment attachment);

    /* renamed from: d */
    void mo63292d(Activity activity, ConversationInfo conversationInfo);

    /* renamed from: e */
    Attachment mo63293e(TopicFolder topic, Group group);

    /* renamed from: f */
    Attachment mo63294f(ConversationInfo conversationInfo);

    /* renamed from: g */
    String mo63295g(Attachment attachment);

    /* renamed from: h */
    void mo63296h(Activity activity, List<Attachment> attachmentList, int playIndex);

    /* renamed from: i */
    void mo63297i(Context context, List<PlayVoiceAttachment> attachments, int position, int[][] recordPositions);

    /* renamed from: j */
    void mo63298j(Context context, Attachment attachment);

    /* renamed from: k */
    Attachment mo63299k(CloudDiskFile1 cloudFile);

    /* renamed from: l */
    Attachment mo63300l(Context context, Note note, Account account);

    /* renamed from: m */
    void mo63301m(Context context, UserProfile userProfile);

    /* renamed from: n */
    Attachment mo63302n(Group group);

    /* renamed from: o */
    void mo63303o(Activity activity, Fragment fragment, ContactPersonInfo personInfo, Bundle args, int requestCode);

    /* renamed from: p */
    PopupWindow mo63304p(View view, Attachment attachment, int y11, String id2, Context context, boolean canDel, InterfaceC33089b listener);

    /* renamed from: q */
    Attachment mo63305q(Context context, NoteInfo noteInfo);

    /* renamed from: r */
    Attachment mo63306r(NoteBook noteBook);

    /* renamed from: s */
    Attachment mo63307s(Attachment attachment);

    /* renamed from: t */
    Attachment mo63308t(Resource resource, Account account);
}
