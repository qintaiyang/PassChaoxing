package com.chaoxing.mobile.forward;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.scan.C6475c;
import com.chaoxing.android.scan.QrCodeGenerator;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.forward.ForwardForQRCodeActivity;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p006a5.C0096f;
import p1100xv.C41488a;
import p620ha.C33617e;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardForQRCodeActivity extends BaseActivity {

    /* renamed from: n */
    public static final String f45999n = "forwardSource";

    /* renamed from: o */
    public static final int f46000o = 416;

    /* renamed from: p */
    public static final int f46001p = 65280;

    /* renamed from: a */
    public ForwardParams f46002a;

    /* renamed from: b */
    public ImageView f46003b;

    /* renamed from: c */
    public TextView f46004c;

    /* renamed from: d */
    public TextView f46005d;

    /* renamed from: e */
    public ImageView f46006e;

    /* renamed from: f */
    public TextView f46007f;

    /* renamed from: g */
    public TextView f46008g;

    /* renamed from: h */
    public Button f46009h;

    /* renamed from: i */
    public String f46010i;

    /* renamed from: j */
    public TextView f46011j;

    /* renamed from: k */
    public View f46012k;

    /* renamed from: l */
    public ConversationAvatar2 f46013l;

    /* renamed from: m */
    public ConversationAvatar2 f46014m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardForQRCodeActivity$a */
    public class C13382a implements Observer<Bitmap> {
        public C13382a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Bitmap bitmap) {
            ForwardForQRCodeActivity.this.f46006e.setImageBitmap(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardForQRCodeActivity$b */
    public class C13383b extends LiveData<Bitmap> {

        /* renamed from: a */
        public AtomicBoolean f46016a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ QrCodeGenerator f46017b;

        public C13383b(final QrCodeGenerator val$generator) {
            this.f46017b = val$generator;
        }

        /* renamed from: a */
        public static /* synthetic */ void m51619a(C13383b c13383b, QrCodeGenerator qrCodeGenerator) {
            c13383b.getClass();
            c13383b.postValue(qrCodeGenerator.m23449b());
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f46016a.compareAndSet(false, true)) {
                final QrCodeGenerator qrCodeGenerator = this.f46017b;
                new Thread(new Runnable() { // from class: com.chaoxing.mobile.forward.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        ForwardForQRCodeActivity.C13383b.m51619a(this.f46204a, qrCodeGenerator);
                    }
                }).start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardForQRCodeActivity$c */
    public class C13384c implements InterfaceC40499d<Boolean> {
        public C13384c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ForwardForQRCodeActivity forwardForQRCodeActivity = ForwardForQRCodeActivity.this;
            forwardForQRCodeActivity.m51610j5(forwardForQRCodeActivity.f46010i);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardForQRCodeActivity$d */
    public class C13385d implements InterfaceC40499d<Boolean> {
        public C13385d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) throws Throwable {
            ForwardForQRCodeActivity forwardForQRCodeActivity = ForwardForQRCodeActivity.this;
            forwardForQRCodeActivity.m51602V5(forwardForQRCodeActivity.f46010i);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardForQRCodeActivity$e */
    public class C13386e implements InterfaceC40498c<Boolean> {
        public C13386e() {
        }

        /* renamed from: a */
        public Boolean m51622a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ForwardForQRCodeActivity forwardForQRCodeActivity = ForwardForQRCodeActivity.this;
            Bitmap bitmapM51612n5 = forwardForQRCodeActivity.m51612n5(forwardForQRCodeActivity.f46012k);
            if (bitmapM51612n5 == null) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            Boolean boolValueOf = Boolean.valueOf(C26119y.m106933l0(bitmapM51612n5, ForwardForQRCodeActivity.this.f46010i, Bitmap.CompressFormat.JPEG, 80));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM51622a = m51622a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM51622a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardForQRCodeActivity$f */
    public class ViewOnClickListenerC13387f implements View.OnClickListener {
        public ViewOnClickListenerC13387f() {
        }

        public /* synthetic */ ViewOnClickListenerC13387f(ForwardForQRCodeActivity forwardForQRCodeActivity, C13382a c13382a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ForwardForQRCodeActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                ForwardForQRCodeActivity.this.m51611l5();
            } else if (id2 == C8207R.id.tvSave) {
                ForwardForQRCodeActivity.this.m51603W5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: T5 */
    public final void m51600T5() {
        setResult(-1);
        finish();
    }

    /* renamed from: n5 */
    public final Bitmap m51612n5(View view) {
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache(true);
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache);
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    private void initData() throws NumberFormatException, UnsupportedEncodingException {
        if (this.f46002a.getForwardMode() == 2) {
            m51616w5(this.f46002a.getSourceData().getPictureInfoList().get(0));
        } else {
            m51615t5();
        }
    }

    /* renamed from: u5 */
    private void m51583u5() {
        C13382a c13382a = null;
        this.f46008g.setOnClickListener(new ViewOnClickListenerC13387f(this, c13382a));
        this.f46009h.setOnClickListener(new ViewOnClickListenerC13387f(this, c13382a));
        this.f46007f.setOnClickListener(new ViewOnClickListenerC13387f(this, c13382a));
    }

    /* renamed from: x5 */
    private void m51585x5() {
        this.f46003b = (ImageView) findViewById(C8207R.id.ivLogo);
        this.f46004c = (TextView) findViewById(C8207R.id.tvTopTitle);
        this.f46005d = (TextView) findViewById(C8207R.id.tvContent);
        this.f46011j = (TextView) findViewById(C8207R.id.tvTitle);
        this.f46006e = (ImageView) findViewById(C8207R.id.ivQRCode);
        this.f46007f = (TextView) findViewById(C8207R.id.tvSave);
        this.f46008g = (TextView) findViewById(C8207R.id.btnLeft);
        this.f46009h = (Button) findViewById(C8207R.id.btnRight);
        this.f46012k = findViewById(C8207R.id.rlContiner);
        this.f46013l = (ConversationAvatar2) findViewById(C8207R.id.chatLogo);
        this.f46014m = (ConversationAvatar2) findViewById(C8207R.id.groupLogo);
    }

    /* renamed from: y5 */
    public static void m51586y5(Activity activity, Bundle data, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) ForwardForQRCodeActivity.class);
        intent.putExtras(data);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: A5 */
    public final void m51587A5(Attachment attachment) {
        if (attachment == null || attachment.getAtt_class_qrcode_info() == null) {
            return;
        }
        AttClassQRCodeInfo att_class_qrcode_info = attachment.getAtt_class_qrcode_info();
        m51605Y5(att_class_qrcode_info.getCourseName(), att_class_qrcode_info.getCourseTeacher(), null, -1, att_class_qrcode_info.getCourseLogo(), att_class_qrcode_info.getUrl(), attachment.getAttachmentType());
    }

    /* renamed from: C5 */
    public final void m51588C5(Attachment attachment) {
        if (attachment == null || attachment.getAtt_clouddisk() == null) {
            return;
        }
        AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
        m51605Y5(att_clouddisk.getName(), !C26117w.m106865q(att_clouddisk.getSize()) ? C10849w.m41364a(Double.parseDouble(att_clouddisk.getSize())) : null, null, C10355f0.m39440D(this, att_clouddisk), null, C13449m.m51835Y(att_clouddisk), attachment.getAttachmentType());
    }

    /* renamed from: F5 */
    public final void m51590F5(Attachment attachment) {
        if (attachment == null || attachment.getAtt_group() == null) {
            return;
        }
        AttGroupInfo att_group = attachment.getAtt_group();
        String groupName = att_group.getGroupName();
        List<String> groupLogo = att_group.getGroupLogo();
        String shareUrl = att_group.getShareUrl();
        if (C26117w.m106867s(groupName)) {
            this.f46011j.setVisibility(8);
        } else {
            this.f46011j.setText(groupName);
            this.f46011j.setVisibility(0);
        }
        this.f46003b.setVisibility(8);
        this.f46014m.setVisibility(0);
        this.f46013l.setVisibility(8);
        if (groupLogo == null) {
            this.f46014m.setImageResource(C25727R.drawable.ic_group_head_item);
        } else {
            this.f46014m.setImage(groupLogo);
        }
        this.f46005d.setVisibility(8);
        m51604X5(shareUrl, attachment.getAttachmentType());
    }

    /* renamed from: G5 */
    public final void m51591G5(Attachment attachment) {
        if (attachment == null || attachment.getAtt_chat_course() == null) {
            return;
        }
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        m51605Y5(C26117w.m106865q(att_chat_course.getTitle()) ? getString(C8207R.string.live) : att_chat_course.getTitle(), att_chat_course.getSubTitle(), null, m51614s5((LiveStatus) att_chat_course.getLiveStatus(LiveStatus.class)), null, C13449m.m51840b0(attachment), attachment.getAttachmentType());
    }

    /* renamed from: I5 */
    public final void m51593I5(Attachment attachment) throws NumberFormatException {
        String str;
        if (attachment == null || attachment.getAtt_note() == null) {
            return;
        }
        AttNote att_note = attachment.getAtt_note();
        String shareUrl = att_note.getShareUrl();
        String contentTxt = att_note.getContentTxt();
        String strM51613q5 = null;
        if (C26117w.m106867s(att_note.getTitle())) {
            if (C26117w.m106867s(contentTxt)) {
                if (att_note.getImages() == null || att_note.getImages().isEmpty() || !C26117w.m106865q(att_note.getTitle()) || !C26117w.m106865q(att_note.getContentTxt())) {
                    str = null;
                } else {
                    contentTxt = C0096f.f297g;
                }
            }
            String creatorName = att_note.getCreatorName();
            String str2 = "来自" + creatorName + "的笔记";
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, str2.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 2, creatorName.length() + 2, 33);
            if (att_note.getImages() != null && !att_note.getImages().isEmpty()) {
                strM51613q5 = m51613q5(att_note.getImages().get(0));
            }
            m51605Y5(str, str2, null, -1, strM51613q5, shareUrl, attachment.getAttachmentType());
        }
        contentTxt = att_note.getTitle();
        str = contentTxt;
        String creatorName2 = att_note.getCreatorName();
        String str22 = "来自" + creatorName2 + "的笔记";
        SpannableString spannableString2 = new SpannableString(str22);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, str22.length(), 33);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 2, creatorName2.length() + 2, 33);
        if (att_note.getImages() != null) {
            strM51613q5 = m51613q5(att_note.getImages().get(0));
        }
        m51605Y5(str, str22, null, -1, strM51613q5, shareUrl, attachment.getAttachmentType());
    }

    /* renamed from: K5 */
    public final void m51595K5(Attachment attachment) {
        String str;
        if (attachment == null || attachment.getAtt_subject() == null || attachment.getAtt_subject().getSettings() == null || attachment.getAtt_subject().getSettings().getSourceConfig() == null) {
            return;
        }
        AttSubject att_subject = attachment.getAtt_subject();
        if (att_subject.getSettings().getSourceConfig().getPageType() == 0) {
            m51605Y5(att_subject.getSubjectTitle(), att_subject.getChapterDescription(), null, -1, att_subject.getChapterLogo(), att_subject.getSubjectLink(), attachment.getAttachmentType());
            return;
        }
        String chapterTitle = att_subject.getChapterTitle();
        String chapterLogo = att_subject.getChapterLogo();
        if (C26117w.m106865q(att_subject.getSubjectTitle())) {
            str = "[期刊]";
        } else {
            str = "《" + att_subject.getSubjectTitle() + "》";
        }
        String str2 = "来自-" + str;
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 3, str2.length(), 33);
        m51605Y5(chapterTitle, str2, null, -1, chapterLogo, att_subject.getChapterLink(), attachment.getAttachmentType());
    }

    /* renamed from: L5 */
    public final void m51596L5(Attachment attachment) {
        String str;
        if (attachment == null || attachment.getAtt_subject() == null) {
            return;
        }
        AttSubject att_subject = attachment.getAtt_subject();
        if (att_subject.getCategory() == 0) {
            m51605Y5(att_subject.getSubjectTitle(), att_subject.getSubjectDescription(), null, -1, att_subject.getSubjectLogo(), att_subject.getSubjectLink(), attachment.getAttachmentType());
            return;
        }
        String chapterTitle = att_subject.getChapterTitle();
        String chapterLogo = att_subject.getChapterLogo();
        if (C26117w.m106865q(att_subject.getSubjectTitle())) {
            str = attachment.getAttachmentType() == 3 ? "[专题]" : attachment.getAttachmentType() == 6 ? "[期刊]" : attachment.getAttachmentType() == 4 ? "[报纸]" : attachment.getAttachmentType() == 5 ? "[网络阅读]" : "";
        } else {
            str = "《" + att_subject.getSubjectTitle() + "》";
        }
        String str2 = "来自-" + str;
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 3, str2.length(), 33);
        m51605Y5(chapterTitle, str2, null, -1, chapterLogo, att_subject.getChapterLink(), attachment.getAttachmentType());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    /* renamed from: O5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m51597O5(Attachment attachment) {
        if (attachment == null || attachment.getAtt_topic() == null) {
            return;
        }
        AttTopic att_topic = attachment.getAtt_topic();
        String shareUrl = att_topic.getShareUrl();
        String title = att_topic.getTitle();
        String content = att_topic.getContent();
        if (C26117w.m106867s(title)) {
            if (C26117w.m106867s(content)) {
                if (att_topic.getImages() != null && !att_topic.getImages().isEmpty()) {
                    title = C0096f.f297g;
                }
            }
            String str = "来自-" + att_topic.getAtt_group().getName();
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 3, str.length(), 33);
            m51605Y5(content, str, null, -1, (att_topic.getImages() != null || att_topic.getImages().isEmpty()) ? null : m51613q5(att_topic.getImages().get(0)), shareUrl, attachment.getAttachmentType());
        }
        title = att_topic.getTitle();
        content = title;
        String str2 = "来自-" + att_topic.getAtt_group().getName();
        SpannableString spannableString2 = new SpannableString(str2);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 3, str2.length(), 33);
        m51605Y5(content, str2, null, -1, (att_topic.getImages() != null || att_topic.getImages().isEmpty()) ? null : m51613q5(att_topic.getImages().get(0)), shareUrl, attachment.getAttachmentType());
    }

    /* renamed from: P5 */
    public final void m51598P5(Attachment attachment) {
        if (attachment == null || attachment.getAtt_video() == null) {
            return;
        }
        AttVideo att_video = attachment.getAtt_video();
        m51605Y5(att_video.getFileTitle(), m51608h5(att_video.getFileLength()), null, -1, att_video.getCoverUrl(), String.format("https://sharewh.chaoxing.com/share/%s/playVideo?version=1", att_video.getObjectId2()), attachment.getAttachmentType());
    }

    /* renamed from: R5 */
    public final void m51599R5(Attachment attachment) {
        if (attachment == null || attachment.getAtt_web() == null) {
            return;
        }
        AttWebPage att_web = attachment.getAtt_web();
        m51605Y5(att_web.getTitle(), att_web.getContent(), null, -1, att_web.getLogo(), att_web.getUrl(), attachment.getAttachmentType());
    }

    /* renamed from: V5 */
    public final void m51602V5(String imageFilePath) throws Throwable {
        C33617e.m135922q(this, new File(imageFilePath), null);
        C6518a.m23606k(this, "保存图片成功").m23623s();
    }

    /* renamed from: W5 */
    public final void m51603W5() {
        m51601U5(new C13385d());
    }

    /* renamed from: f5 */
    public final void m51606f5(String url) {
        if (url != null) {
            new C13383b(C6475c.m23583b(getApplicationContext()).m23458i(416).m23454e(url).m23450a()).observe(this, new C13382a());
        }
    }

    /* renamed from: g5 */
    public final String m51607g5() {
        return System.currentTimeMillis() + C19747o.f72588d;
    }

    /* renamed from: h5 */
    public String m51608h5(long bytes) {
        long j11 = bytes / 1024;
        if (j11 <= 0) {
            return "" + bytes + NBSSpanMetricUnit.Byte;
        }
        long j12 = bytes / 1048576;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((bytes % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j11 + C3734b.f7400h + (((bytes % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: i5 */
    public void m51609i5(int forwardMode, SourceData data, ArrayList<Attachment> attachmentList) {
        Intent intent = new Intent(this, (Class<?>) ForwardActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ForwardActivity.f45700A1, data);
        bundle.putInt(ForwardActivity.f45753z1, forwardMode);
        bundle.putParcelableArrayList("attachments", attachmentList);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65280);
    }

    /* renamed from: j5 */
    public final void m51610j5(String filePath) {
        ArrayList arrayList = new ArrayList();
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(filePath);
        forwardPictureInfo.setNeedForward(0);
        arrayList.add(forwardPictureInfo);
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(arrayList);
        m51609i5(2, sourceData, null);
    }

    /* renamed from: l5 */
    public final void m51611l5() {
        m51601U5(new C13384c());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* renamed from: q5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m51613q5(String imageUrl) throws NumberFormatException {
        int i11;
        int iM23592a = (int) C6514d.m23592a(this, 68.0f);
        if (C26117w.m106865q(imageUrl)) {
            return imageUrl;
        }
        int i12 = 0;
        try {
            String strM167905e = C41488a.m167905e(imageUrl, "rw", "");
            i11 = !C26117w.m106865q(strM167905e) ? Integer.parseInt(strM167905e) : 0;
            try {
                String strM167905e2 = C41488a.m167905e(imageUrl, "rh", "");
                if (!C26117w.m106865q(strM167905e2)) {
                    i12 = Integer.parseInt(strM167905e2);
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                return ImageUrlBuilder.m98169l(imageUrl).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
            }
        } catch (Exception e12) {
            e = e12;
            i11 = 0;
        }
        return ImageUrlBuilder.m98169l(imageUrl).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }

    /* renamed from: s5 */
    public int m51614s5(LiveStatus liveStatus) {
        if (liveStatus == null) {
            liveStatus = new LiveStatus();
            liveStatus.setLivestatus(-1);
        }
        int livestatus = liveStatus.getLivestatus();
        return livestatus == 1 ? C8207R.drawable.icon_live_steaming : livestatus == 3 ? C8207R.drawable.icon_live_end : livestatus == 4 ? liveStatus.getIfreview() == 0 ? C8207R.drawable.icon_live_end : C8207R.drawable.icon_live_not_start : livestatus == 0 ? C8207R.drawable.icon_live_not_start : C8207R.drawable.icon_live_not_start;
    }

    /* renamed from: t5 */
    public final void m51615t5() throws NumberFormatException, UnsupportedEncodingException {
        Attachment attachment = this.f46002a.getAttachmentList().get(0);
        if (attachment == null) {
            return;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 1) {
            m51597O5(attachment);
            return;
        }
        if (attachmentType == 2) {
            m51593I5(attachment);
            return;
        }
        if (attachmentType == 3 || attachmentType == 4 || attachmentType == 5) {
            m51596L5(attachment);
            return;
        }
        if (attachmentType == 6) {
            m51595K5(attachment);
            return;
        }
        if (attachmentType == 15) {
            m51591G5(attachment);
            return;
        }
        if (attachmentType == 18) {
            m51588C5(attachment);
            return;
        }
        if (attachmentType == 29) {
            m51598P5(attachment);
            return;
        }
        if (attachmentType == 23) {
            m51617z5(attachment);
            return;
        }
        if (attachmentType == 7) {
            m51590F5(attachment);
            return;
        }
        if (attachmentType == 25) {
            m51599R5(attachment);
            return;
        }
        if (attachmentType == 17) {
            m51589E5(attachment);
            return;
        }
        if (attachmentType == 41) {
            m51592H5(attachment);
        } else if (attachmentType == 44) {
            m51587A5(attachment);
        } else if (attachmentType == 8) {
            m51594J5(attachment);
        }
    }

    /* renamed from: z5 */
    public final void m51617z5(Attachment attachment) throws UnsupportedEncodingException {
        if (attachment == null || attachment.getAtt_chat_group() == null) {
            return;
        }
        AttChatGroup att_chat_group = attachment.getAtt_chat_group();
        ArrayList<String> listPic = att_chat_group.getListPic();
        this.f46003b.setVisibility(8);
        this.f46014m.setVisibility(8);
        if (C22002o.m87784a().m87790f(getApplication())) {
            this.f46013l.setImageResource(C25727R.drawable.bg_conversation_head_round_night);
        } else {
            this.f46013l.setImageResource(C8207R.drawable.bg_conversation_head_round_new);
        }
        this.f46013l.setVisibility(0);
        String groupName = att_chat_group.getGroupName();
        String strM87318x2 = C21883s.m87318x2(att_chat_group.getGroupId(), att_chat_group.getGroupName(), att_chat_group.getListPic());
        if (listPic != null) {
            this.f46013l.setImage(listPic);
        }
        if (C26117w.m106867s(groupName)) {
            this.f46011j.setVisibility(8);
        } else {
            this.f46011j.setText(groupName);
            this.f46011j.setVisibility(0);
        }
        this.f46005d.setVisibility(8);
        m51604X5(strM87318x2, attachment.getAttachmentType());
    }

    /* renamed from: v5 */
    private boolean m51584v5() {
        this.f46002a = (ForwardParams) getIntent().getParcelableExtra(f45999n);
        this.f46010i = new File(C39258a.m159705g(this, "image", new String[0]).getDirectory(), m51607g5()).getAbsolutePath();
        ForwardParams forwardParams = this.f46002a;
        if (forwardParams == null) {
            return false;
        }
        if (forwardParams.getForwardMode() == 2) {
            if (this.f46002a.getSourceData() == null || this.f46002a.getSourceData().getPictureInfoList() == null || this.f46002a.getSourceData().getPictureInfoList().isEmpty() || this.f46002a.getSourceData().getPictureInfoList().get(0) == null) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* renamed from: E5 */
    public final void m51589E5(Attachment attachment) {
        AttCourse att_course = attachment.getAtt_course();
        if (att_course == null) {
            return;
        }
        String knowledgeUrl = att_course.getKnowledgeUrl();
        m51605Y5(att_course.getKnowledgeLabel(), att_course.getCourseName(), null, -1, att_course.getKnowledgeLogo(), knowledgeUrl, attachment.getAttachmentType());
    }

    /* renamed from: H5 */
    public final void m51592H5(Attachment attachment) {
        MicroCourse att_micro_course = attachment.getAtt_micro_course();
        if (att_micro_course == null) {
            return;
        }
        String url = att_micro_course.getUrl();
        m51605Y5(att_micro_course.getTitle(), null, null, -1, att_micro_course.getCover(), url, attachment.getAttachmentType());
    }

    /* renamed from: J5 */
    public final void m51594J5(Attachment attachment) {
        int i11;
        AttNotice att_notice = attachment.getAtt_notice();
        if (att_notice == null) {
            return;
        }
        if ("topicDiscuss".equals(att_notice.getTag())) {
            i11 = C8207R.drawable.ic_topic_discuss;
        } else if ("homework".equals(att_notice.getTag())) {
            i11 = C8207R.drawable.ic_homework;
        } else if (att_notice.getSourceType() == 1000) {
            i11 = C8207R.drawable.icon_att_letter;
        } else if (att_notice.getSourceType() != 4000 && att_notice.getSourceType() != 4001 && att_notice.getSourceType() != 4002) {
            i11 = C8207R.drawable.icon_att_notice;
        } else {
            i11 = C8207R.drawable.icon_att_approval;
        }
        int i12 = i11;
        String str = "发件人: " + att_notice.getCreaterName();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 5, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 5, str.length(), 33);
        m51605Y5(att_notice.getTitle(), "", spannableString, i12, null, att_notice.getShareUrl(), attachment.getAttachmentType());
    }

    /* renamed from: U5 */
    public final void m51601U5(InterfaceC40499d<Boolean> callback) {
        C40496a.m164887c().mo31222a(new C13386e()).mo31204a(this, callback);
    }

    /* renamed from: X5 */
    public final void m51604X5(String url, int attachementType) {
        if (C26117w.m106867s(url)) {
            C6518a.m23606k(this, "没有找到二维码生成源!").m23623s();
        } else {
            m51606f5(ForwardHeader.m51624P(url, attachementType));
        }
    }

    /* renamed from: Y5 */
    public final void m51605Y5(String title, String content, SpannableString ssContent, int logoId, String logo, String url, int attachmentType) {
        if (C26117w.m106867s(title)) {
            this.f46011j.setVisibility(8);
        } else {
            this.f46011j.setText(title);
            this.f46011j.setVisibility(0);
        }
        if (C26117w.m106867s(content) && ssContent == null) {
            this.f46005d.setVisibility(8);
        } else if (!C26117w.m106867s(content)) {
            this.f46005d.setText(content);
            this.f46005d.setVisibility(0);
        } else if (ssContent != null) {
            this.f46005d.setText(ssContent);
            this.f46005d.setVisibility(0);
        }
        this.f46003b.setVisibility(0);
        this.f46014m.setVisibility(8);
        this.f46013l.setVisibility(8);
        if (C26117w.m106867s(logo) && logoId == -1) {
            this.f46003b.setImageResource(C8207R.drawable.icon_att_app_tag);
        } else if (logoId != -1) {
            this.f46003b.setImageResource(logoId);
        } else {
            C26119y.m106942q(this, logo, this.f46003b, C8207R.drawable.icon_att_app_tag);
        }
        m51604X5(url, attachmentType);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65280 && resultCode == -1) {
            m51600T5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws NumberFormatException, UnsupportedEncodingException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_froward_qrcode);
        if (!m51584v5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m51585x5();
            m51583u5();
            initData();
            NBSAppInstrumentation.activityCreateEndIns();
        }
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

    /* renamed from: w5 */
    public final void m51616w5(ForwardPictureInfo forwardPictureInfo) {
        String imgUrl = forwardPictureInfo.getImgUrl();
        if (C26117w.m106867s(imgUrl)) {
            C6518a.m23606k(this, "图片链接为空").m23623s();
        } else {
            m51605Y5(C0096f.f297g, C10849w.m41364a(new File(forwardPictureInfo.getLocalPath()).length()), null, -1, imgUrl, imgUrl, -1);
        }
    }
}
