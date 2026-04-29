package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import ax.C2815a;
import bw.C3030c;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.bean.MessageForwardInfo;
import com.chaoxing.mobile.chat.bean.MessageForwardItem;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.widget.C10209f;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import ne.InterfaceC37924t;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import p1063wv.C41243d;
import p678j9.C35095f;
import p678j9.C35096g;
import p693js.C35189c;
import p878q9.C39258a;
import p878q9.C39260c;
import p878q9.C39262e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.chat.manager.w2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8799w2 {

    /* renamed from: d */
    public static C8799w2 f29469d = new C8799w2();

    /* renamed from: e */
    public static int f29470e = 20;

    /* renamed from: a */
    public g f29471a;

    /* renamed from: b */
    public List<MessageForwardInfo> f29472b = new ArrayList();

    /* renamed from: c */
    public Executor f29473c = C10881c.m41487g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.w2$a */
    public class a implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f29474a;

        public a(final EMMessage val$emMessage) {
            this.f29474a = val$emMessage;
        }

        /* renamed from: a */
        public Void m34249a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C10209f.m38994b(this.f29474a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34249a = m34249a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34249a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.w2$b */
    public class b implements InterfaceC37924t {

        /* renamed from: a */
        public final /* synthetic */ List f29476a;

        /* renamed from: b */
        public final /* synthetic */ List f29477b;

        /* renamed from: c */
        public final /* synthetic */ Context f29478c;

        /* renamed from: d */
        public final /* synthetic */ boolean f29479d;

        /* renamed from: e */
        public final /* synthetic */ EMConversation f29480e;

        /* renamed from: f */
        public final /* synthetic */ String f29481f;

        /* renamed from: g */
        public final /* synthetic */ int f29482g;

        /* renamed from: h */
        public final /* synthetic */ int f29483h;

        /* renamed from: i */
        public final /* synthetic */ f f29484i;

        public b(final List val$uploadAttachmentList, final List val$forwardVoiceList, final Context val$context, final boolean val$combine, final EMConversation val$emConversation, final String val$conversionName, final int val$sourceType, final int val$requestCode, final f val$lisenter) {
            this.f29476a = val$uploadAttachmentList;
            this.f29477b = val$forwardVoiceList;
            this.f29478c = val$context;
            this.f29479d = val$combine;
            this.f29480e = val$emConversation;
            this.f29481f = val$conversionName;
            this.f29482g = val$sourceType;
            this.f29483h = val$requestCode;
            this.f29484i = val$lisenter;
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: e0 */
        public void mo29573e0(UploadAttachment attachment) {
            f fVar = this.f29484i;
            if (fVar != null) {
                fVar.mo34253b(null);
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: n1 */
        public void mo29611n1(UploadAttachment attachment) {
            this.f29476a.remove(attachment);
            for (int i11 = 0; i11 < this.f29477b.size(); i11++) {
                MessageForwardInfo messageForwardInfo = (MessageForwardInfo) this.f29477b.get(i11);
                if (TextUtils.equals(messageForwardInfo.getMsgId(), attachment.getId())) {
                    messageForwardInfo.setAttach(attachment.getAttachment());
                    messageForwardInfo.getMessageForwardItem().setType(1);
                    messageForwardInfo.getMessageForwardItem().setContent("[语音消息]");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(attachment.getAttachment());
                    messageForwardInfo.getMessageForwardItem().setAttachment(arrayList);
                }
            }
            if (this.f29476a.isEmpty()) {
                C8799w2.this.m34229f(this.f29478c, this.f29479d, this.f29480e, this.f29481f, this.f29482g, this.f29483h, this.f29484i);
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: t1 */
        public void mo29639t1(UploadAttachment attachment) {
            f fVar = this.f29484i;
            if (fVar != null) {
                fVar.mo34253b(null);
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: v1 */
        public void mo29650v1(UploadAttachment attachment) {
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: l0 */
        public void mo29602l0(UploadAttachment attachment, int upload, int total) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.w2$c */
    public class c implements InterfaceC40499d<TData<AttWebPage>> {

        /* renamed from: a */
        public final /* synthetic */ f f29486a;

        /* renamed from: b */
        public final /* synthetic */ String f29487b;

        /* renamed from: c */
        public final /* synthetic */ Context f29488c;

        /* renamed from: d */
        public final /* synthetic */ int f29489d;

        /* renamed from: e */
        public final /* synthetic */ int f29490e;

        public c(final f val$lisenter, final String val$conversionName, final Context val$context, final int val$sourceType, final int val$requestCode) {
            this.f29486a = val$lisenter;
            this.f29487b = val$conversionName;
            this.f29488c = val$context;
            this.f29489d = val$sourceType;
            this.f29490e = val$requestCode;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            f fVar = this.f29486a;
            if (fVar != null) {
                fVar.mo34253b("");
            }
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<AttWebPage> tData) {
            if (tData.getResult() != 1) {
                f fVar = this.f29486a;
                if (fVar != null) {
                    fVar.mo34253b(tData.getErrorMsg());
                    return;
                }
                return;
            }
            Attachment attachmentM34237n = C8799w2.this.m34237n(tData.getData(), this.f29487b);
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachmentM34237n);
            C8799w2.this.m34227d(this.f29488c, arrayList, null, null, this.f29489d, this.f29490e);
            f fVar2 = this.f29486a;
            if (fVar2 != null) {
                fVar2.mo34252a(arrayList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.w2$d */
    public class d implements InterfaceC40498c<TData<AttWebPage>> {

        /* renamed from: a */
        public final /* synthetic */ Context f29492a;

        /* renamed from: b */
        public final /* synthetic */ String f29493b;

        /* renamed from: c */
        public final /* synthetic */ MultipartBody.Builder f29494c;

        public d(final Context val$context, final String val$url, final MultipartBody.Builder val$requestBodyBuilder) {
            this.f29492a = val$context;
            this.f29493b = val$url;
            this.f29494c = val$requestBodyBuilder;
        }

        /* renamed from: a */
        public TData<AttWebPage> m34251a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<AttWebPage> tDataM34230g = C8799w2.this.m34230g(this.f29492a, this.f29493b, this.f29494c.build());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM34230g;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<AttWebPage> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<AttWebPage> tDataM34251a = m34251a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM34251a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.w2$e */
    public class e extends C2815a<TData<Map<String, String>>> {
        public e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.w2$f */
    public interface f {
        /* renamed from: a */
        void mo34252a(List<Attachment> list);

        /* renamed from: b */
        void mo34253b(String errorMsg);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.w2$g */
    public interface g {
        /* renamed from: H1 */
        void mo34254H1(int count);

        /* renamed from: h6 */
        void mo34255h6(int maxCount);
    }

    /* renamed from: x */
    public boolean m34246x(Attachment attachment) {
        int attachmentType;
        if (attachment == null || (attachmentType = attachment.getAttachmentType()) == 19 || attachmentType == 17 || attachmentType == 21 || attachmentType == 40) {
            return false;
        }
        if (attachmentType == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course != null && (att_chat_course.getType() == 4 || att_chat_course.getAtype() == 14)) {
                if (att_chat_course.getType() == 4) {
                    LiveStatus liveStatus = (LiveStatus) att_chat_course.getLiveStatus(LiveStatus.class);
                    if (liveStatus != null && liveStatus.getForward() == 1) {
                        return true;
                    }
                }
            }
            return false;
        }
        return attachment.getAtt_notice() == null || !"homework".equals(attachment.getAtt_notice().getTag());
    }

    /* renamed from: z */
    public void m34248z(String msgId) {
        for (int i11 = 0; i11 < this.f29472b.size(); i11++) {
            if (TextUtils.equals(msgId, this.f29472b.get(i11).getMsgId())) {
                this.f29472b.remove(i11);
                g gVar = this.f29471a;
                if (gVar != null) {
                    gVar.mo34254H1(this.f29472b.size());
                    return;
                }
                return;
            }
        }
    }

    /* renamed from: r */
    public static C8799w2 m34224r() {
        return f29469d;
    }

    /* renamed from: A */
    public void m34225A(g selectLisenter) {
        this.f29471a = selectLisenter;
    }

    /* renamed from: c */
    public boolean m34226c(EMConversation conversation, EMMessage emMessage, Attachment attachment) {
        int size = this.f29472b.size();
        int i11 = f29470e;
        if (size == i11) {
            g gVar = this.f29471a;
            if (gVar == null) {
                return false;
            }
            gVar.mo34255h6(i11);
            return false;
        }
        this.f29472b.add(m34235l(conversation, emMessage, attachment));
        g gVar2 = this.f29471a;
        if (gVar2 == null) {
            return true;
        }
        gVar2.mo34254H1(this.f29472b.size());
        return true;
    }

    /* renamed from: d */
    public final void m34227d(Context context, ArrayList<Attachment> list, List<ForwardPictureInfo> picList, List<SourceData.ContentInfo> messageList, int sourceType, int requestCode) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(sourceType);
        if (picList != null && !picList.isEmpty()) {
            sourceData.setPictureInfoList(picList);
        }
        if (messageList != null && !messageList.isEmpty()) {
            sourceData.setTextContent(messageList);
        }
        C13449m.m51821K(context, 0, sourceData, list, requestCode);
    }

    /* renamed from: e */
    public void m34228e() {
        this.f29472b.clear();
    }

    /* renamed from: f */
    public void m34229f(Context context, boolean combine, EMConversation emConversation, String conversionName, int sourceType, int requestCode, f lisenter) {
        if (this.f29472b.isEmpty()) {
            if (lisenter != null) {
                lisenter.mo34253b(null);
                return;
            }
            return;
        }
        ArrayList<Attachment> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (MessageForwardInfo messageForwardInfo : this.f29472b) {
            if (messageForwardInfo.getAttach() != null) {
                arrayList.add(messageForwardInfo.getAttach());
            } else {
                MessageForwardItem messageForwardItem = messageForwardInfo.getMessageForwardItem();
                if (messageForwardItem != null && messageForwardItem.getType() == 3) {
                    arrayList3.add(messageForwardInfo);
                } else if (messageForwardItem != null && messageForwardItem.getType() == 2) {
                    File file = messageForwardItem.getFile();
                    if (file == null) {
                        file = m34238o(context);
                    }
                    ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
                    forwardPictureInfo.setLocalPath(file.getPath());
                    forwardPictureInfo.setImgUrl(messageForwardItem.getImageUrl());
                    arrayList4.add(forwardPictureInfo);
                } else if (messageForwardItem != null && messageForwardItem.getType() == 1 && !TextUtils.isEmpty(messageForwardItem.getText())) {
                    SourceData.ContentInfo contentInfo = new SourceData.ContentInfo(messageForwardItem.getText());
                    contentInfo.setTextMixings(messageForwardItem.getTextMixings());
                    arrayList5.add(contentInfo);
                }
            }
            arrayList2.add(messageForwardInfo.getMessageForwardItem());
        }
        if (arrayList3.size() > 0) {
            m34231h(context, combine, emConversation, conversionName, sourceType, requestCode, arrayList3, lisenter);
            return;
        }
        if (combine) {
            m34232i(context, emConversation, conversionName, sourceType, requestCode, arrayList2, lisenter);
            return;
        }
        m34227d(context, arrayList, arrayList4, arrayList5, sourceType, requestCode);
        if (lisenter != null) {
            lisenter.mo34252a(arrayList);
        }
    }

    /* renamed from: g */
    public TData<AttWebPage> m34230g(Context context, String url, RequestBody requestBody) {
        TData<AttWebPage> tData = new TData<>();
        try {
            TData tData2 = (TData) C41243d.m166798a().m107936s(C35095f.m139230l(url).m139280q(requestBody).m139277n().m139179k(), new e().m2969g());
            tData.setResult(tData2.getResult());
            if (tData.getResult() == 1) {
                Map map = (Map) tData2.getData();
                if (map == null) {
                    tData.setResult(0);
                    return tData;
                }
                String str = (String) map.get("url");
                if (TextUtils.isEmpty(str)) {
                    tData.setResult(0);
                    return tData;
                }
                AttWebPage attWebPage = new AttWebPage();
                attWebPage.setUrl(str);
                attWebPage.setLogo((String) map.get("logo"));
                attWebPage.setType(2);
                tData.setData(attWebPage);
            }
            return tData;
        } catch (Exception e11) {
            e11.printStackTrace();
            return tData;
        }
    }

    /* renamed from: h */
    public void m34231h(Context context, boolean combine, EMConversation emConversation, String conversionName, int sourceType, int requestCode, List<MessageForwardInfo> forwardVoiceList, f lisenter) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < forwardVoiceList.size(); i11++) {
            MessageForwardInfo messageForwardInfo = forwardVoiceList.get(i11);
            MessageForwardItem messageForwardItem = messageForwardInfo.getMessageForwardItem();
            ContactPersonInfo contactPersonInfoM139874Q = null;
            if (messageForwardItem == null || messageForwardItem.getFile() == null) {
                if (lisenter != null) {
                    lisenter.mo34253b(null);
                    return;
                }
                return;
            }
            try {
                contactPersonInfoM139874Q = C35189c.m139842N(context).m139874Q(messageForwardItem.getUid());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            String name = contactPersonInfoM139874Q != null ? contactPersonInfoM139874Q.getName() : "未命名";
            Attachment attachmentM34234k = m34234k(messageForwardItem.getFile(), messageForwardItem.getVoiceLength(), name + "的语音消息");
            UploadAttachment uploadAttachment = new UploadAttachment();
            uploadAttachment.setAttachment(attachmentM34234k);
            uploadAttachment.setAttachmentType(26);
            uploadAttachment.setFrom(C10883e.f36879s);
            uploadAttachment.setId(messageForwardInfo.getMsgId());
            arrayList.add(uploadAttachment);
            C8700c4.m33018k(context).m33023h(uploadAttachment, new b(arrayList, forwardVoiceList, context, combine, emConversation, conversionName, sourceType, requestCode, lisenter));
        }
    }

    /* renamed from: i */
    public final void m34232i(Context context, EMConversation emConversation, String conversionName, int sourceType, int requestCode, List<MessageForwardItem> forwardItemList, f lisenter) throws IOException {
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        Collections.sort(forwardItemList);
        StringBuilder sb2 = new StringBuilder();
        for (MessageForwardItem messageForwardItem : forwardItemList) {
            if (messageForwardItem.getType() == 2) {
                File file = messageForwardItem.getFile();
                if (file == null) {
                    file = m34238o(context);
                }
                type.addFormDataPart("files", file.getName(), new C35096g(file, C39262e.m159743e(C39260c.m159709b(file))));
                if (TextUtils.isEmpty(messageForwardItem.getImageUrl())) {
                    sb2.append(C39258a.f142641e);
                    sb2.append(";");
                } else {
                    sb2.append(messageForwardItem.getImageUrl());
                    sb2.append(";");
                }
            }
        }
        String strM107913D = C41243d.m166798a().m107913D(forwardItemList);
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
            type.addFormDataPart("files_url", sb2.toString());
        }
        type.addFormDataPart("trans_info", strM107913D);
        type.addFormDataPart("title", conversionName);
        C40496a.m164887c().m31224b(new d(context, C21883s.m87105j(emConversation.conversationId(), emConversation.getType() != EMConversation.EMConversationType.GroupChat ? 0 : 1), type), this.f29473c).mo31205b(new c(lisenter, conversionName, context, sourceType, requestCode));
    }

    /* renamed from: j */
    public final MessageForwardItem m34233j(EMMessage emMessage, Attachment attachment) {
        MessageForwardItem messageForwardItem = new MessageForwardItem();
        messageForwardItem.setMsgId(emMessage.getMsgId());
        messageForwardItem.setSend_time(emMessage.getMsgTime());
        messageForwardItem.setUid(emMessage.getFrom());
        messageForwardItem.setTextMixings(emMessage.getStringAttribute(C8560b.f28125r0, ""));
        messageForwardItem.setType(1);
        messageForwardItem.setContent("[" + C8280a.m31748c(attachment) + "]");
        return messageForwardItem;
    }

    /* renamed from: k */
    public Attachment m34234k(File recordFile, long voiceLength, String title) {
        if (recordFile == null || !recordFile.exists()) {
            return null;
        }
        AttVoice attVoice = new AttVoice();
        attVoice.setCreateTime(recordFile.lastModified());
        attVoice.setFileLength(recordFile.length());
        attVoice.setVoiceLength(voiceLength);
        attVoice.setUrl("");
        attVoice.setObjectId("");
        attVoice.setObjectId2("");
        attVoice.setTitleEdited(1);
        attVoice.setFileTitle(title);
        attVoice.setLocal_Path(recordFile.getAbsolutePath());
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(26);
        attachment.setAtt_voice(attVoice);
        return attachment;
    }

    /* renamed from: l */
    public final MessageForwardInfo m34235l(EMConversation conversation, EMMessage emMessage, Attachment attachment) {
        MessageForwardInfo messageForwardInfo = new MessageForwardInfo();
        messageForwardInfo.setMsgId(emMessage.getMsgId());
        if (!m34246x(attachment)) {
            messageForwardInfo.setMessageForwardItem(m34236m(conversation, emMessage, attachment));
            return messageForwardInfo;
        }
        messageForwardInfo.setAttach(attachment);
        MessageForwardItem messageForwardItemM34233j = m34233j(emMessage, attachment);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        messageForwardItemM34233j.setAttachment(arrayList);
        messageForwardInfo.setMessageForwardItem(messageForwardItemM34233j);
        return messageForwardInfo;
    }

    /* renamed from: m */
    public final MessageForwardItem m34236m(EMConversation conversation, EMMessage emMessage, Attachment attachment) {
        MessageForwardItem messageForwardItem = new MessageForwardItem();
        messageForwardItem.setMsgId(emMessage.getMsgId());
        messageForwardItem.setSend_time(emMessage.getMsgTime());
        messageForwardItem.setUid(emMessage.getFrom());
        messageForwardItem.setTextMixings(emMessage.getStringAttribute(C8560b.f28125r0, ""));
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            messageForwardItem.setType(2);
            messageForwardItem.setFile(m34239p(conversation, emMessage));
            messageForwardItem.setImageUrl(m34240q(emMessage));
            return messageForwardItem;
        }
        if (emMessage.getType() == EMMessage.Type.VOICE) {
            messageForwardItem.setType(3);
            File fileM34245w = m34245w(emMessage);
            messageForwardItem.setFile(fileM34245w);
            messageForwardItem.setVoiceLength(((EMVoiceMessageBody) emMessage.getBody()).getLength());
            if (fileM34245w == null) {
                C40496a.m164887c().m31224b(new a(emMessage), this.f29473c).execute();
                return messageForwardItem;
            }
        } else {
            messageForwardItem.setType(1);
            messageForwardItem.setContent(m34243u(emMessage, attachment));
            if (emMessage.getType() == EMMessage.Type.TXT && !emMessage.getBooleanAttribute(C8560b.f28094c, false)) {
                messageForwardItem.setText(messageForwardItem.getContent());
            }
        }
        return messageForwardItem;
    }

    /* renamed from: n */
    public final Attachment m34237n(AttWebPage attWebPage, String title) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(25);
        attachment.setAtt_web(attWebPage);
        attWebPage.setTitle(title);
        return attachment;
    }

    /* renamed from: o */
    public final File m34238o(Context context) throws IOException {
        File file = new File(C3030c.m4697f("default_chat_image"));
        if (file.isFile()) {
            return file;
        }
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C8207R.drawable.ic_default_chat_image);
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmapDecodeResource.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file;
        } catch (Exception e11) {
            e11.printStackTrace();
            return file;
        }
    }

    /* renamed from: s */
    public ArrayList<Attachment> m34241s() {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        Iterator<MessageForwardInfo> it = this.f29472b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAttach());
        }
        return arrayList;
    }

    /* renamed from: t */
    public List<MessageForwardInfo> m34242t() {
        return this.f29472b;
    }

    /* renamed from: u */
    public final String m34243u(EMMessage emMessage, Attachment attachment) {
        EMTextMessageBody eMTextMessageBody;
        if (attachment != null) {
            return "[" + C8280a.m31748c(attachment) + "]";
        }
        if (emMessage.getType() == EMMessage.Type.VOICE) {
            return C6759c.m24571b(C8207R.string.pcenter_replyme_voice);
        }
        if (!emMessage.getBooleanAttribute(C8560b.f28094c, false)) {
            return (emMessage.getType() != EMMessage.Type.TXT || (eMTextMessageBody = (EMTextMessageBody) emMessage.getBody()) == null) ? "" : eMTextMessageBody.getMessage();
        }
        return "[" + C6759c.m24571b(C8207R.string.attach_voice_call) + "]";
    }

    /* renamed from: v */
    public g m34244v() {
        return this.f29471a;
    }

    /* renamed from: y */
    public boolean m34247y(String msgId) {
        Iterator<MessageForwardInfo> it = this.f29472b.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(msgId, it.next().getMsgId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public final File m34239p(EMConversation conversation, EMMessage emMessage) {
        if (emMessage.getType() != EMMessage.Type.IMAGE) {
            return null;
        }
        EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) emMessage.getBody();
        if (!TextUtils.isEmpty(eMImageMessageBody.getLocalUrl())) {
            File file = new File(eMImageMessageBody.getLocalUrl());
            if (file.isFile()) {
                return file;
            }
        }
        String remoteUrl = eMImageMessageBody.getRemoteUrl();
        if (!TextUtils.isEmpty(remoteUrl)) {
            File file2 = new File(C10013f.m38218b(conversation, remoteUrl));
            if (file2.isFile()) {
                return file2;
            }
        }
        if (!TextUtils.isEmpty(eMImageMessageBody.thumbnailLocalPath())) {
            File file3 = new File(eMImageMessageBody.thumbnailLocalPath());
            if (file3.isFile()) {
                return file3;
            }
        }
        return null;
    }

    /* renamed from: q */
    public final String m34240q(EMMessage emMessage) {
        if (emMessage.getType() != EMMessage.Type.IMAGE) {
            return null;
        }
        EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) emMessage.getBody();
        if (!TextUtils.isEmpty(eMImageMessageBody.getLocalUrl())) {
            File file = new File(eMImageMessageBody.getLocalUrl());
            if (file.isFile() && file.exists()) {
                return null;
            }
        }
        return eMImageMessageBody.getRemoteUrl();
    }

    /* renamed from: w */
    public final File m34245w(EMMessage emMessage) {
        if (emMessage.getType() != EMMessage.Type.VOICE) {
            return null;
        }
        EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) emMessage.getBody();
        if (!TextUtils.isEmpty(eMVoiceMessageBody.getLocalUrl())) {
            File file = new File(eMVoiceMessageBody.getLocalUrl());
            if (file.isFile()) {
                return file;
            }
        }
        return null;
    }
}
