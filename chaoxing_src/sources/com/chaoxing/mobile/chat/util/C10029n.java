package com.chaoxing.mobile.chat.util;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.chaoxing.core.FragmentContainerActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8739k2;
import com.chaoxing.mobile.chat.p217ui.SelectChatFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10029n {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.util.n$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$applicationContext;
        final /* synthetic */ String val$bbsid;
        final /* synthetic */ Topic val$topic;

        public b(final Topic val$topic, final Context val$applicationContext, final String val$bbsid) {
            this.val$topic = val$topic;
            this.val$applicationContext = val$applicationContext;
            this.val$bbsid = val$bbsid;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        
            com.chaoxing.mobile.chat.util.C10029n.m38292c(r2.clazzList, r5.val$applicationContext, r0);
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Attachment attachmentM51853n = C13449m.m51853n(this.val$topic);
                List<Course> listM33005o = C8698c2.m32992l(this.val$applicationContext).m33005o();
                if (listM33005o != null && !listM33005o.isEmpty()) {
                    Iterator<Course> it = listM33005o.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Course next = it.next();
                        if (this.val$bbsid.equals(next.bbsid)) {
                            break;
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    public static void m38292c(List<Clazz> clazzList, Context context, Attachment attachment) {
        if (clazzList == null || clazzList.isEmpty() || context == null || attachment == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Clazz clazz : clazzList) {
            ConversationInfo conversationInfo = new ConversationInfo();
            conversationInfo.setId(clazz.chatid);
            conversationInfo.setTitle(clazz.course.name + "(" + clazz.name + ")");
            conversationInfo.setContent(new SpannableString(clazz.name));
            conversationInfo.setType(11);
            conversationInfo.setPic(clazz.course.imageurl);
            arrayList.add(conversationInfo);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(attachment);
        C8739k2 c8739k2 = new C8739k2(context);
        c8739k2.m33499e(arrayList);
        c8739k2.m33504j(arrayList3, arrayList2, new c());
    }

    /* renamed from: d */
    public static void m38293d(Context context, Group groupInfo, Topic topic) {
        if (context == null || groupInfo == null || topic == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String groupChatId = groupInfo.getGroupChatId();
        if (TextUtils.isEmpty(groupChatId)) {
            return;
        }
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setId(groupChatId);
        conversationInfo.setTitle(groupInfo.getName());
        conversationInfo.setContent(new SpannableString(groupInfo.getName()));
        conversationInfo.setType(2);
        conversationInfo.setPic(groupInfo.getLogo());
        arrayList.add(conversationInfo);
        arrayList2.add(C13449m.m51853n(topic));
        C8739k2 c8739k2 = new C8739k2(context);
        c8739k2.m33499e(arrayList);
        c8739k2.m33504j(arrayList2, arrayList3, new a());
    }

    /* renamed from: e */
    public static void m38294e(Context context, final Topic topic, final String bbsid) {
        if (topic == null || TextUtils.isEmpty(bbsid) || context == null) {
            return;
        }
        new Thread(new b(topic, context.getApplicationContext(), bbsid)).start();
    }

    /* renamed from: b */
    public static void m38291b(Context context, String imgPath) {
        if (!TextUtils.isEmpty(imgPath)) {
            Intent intent = new Intent(context, (Class<?>) SelectChatFragment.class);
            Bundle bundle = new Bundle();
            bundle.putInt(C10883e.f36843a, C10883e.f36861j);
            bundle.putInt(C10883e.f36845b, C10883e.f36861j);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
            forwardPictureInfo.setLocalPath(imgPath);
            arrayList.add(forwardPictureInfo);
            bundle.putParcelableArrayList("pictureList", arrayList);
            intent.putExtras(bundle);
            m38295f(context, intent);
        }
    }

    /* renamed from: f */
    public static void m38295f(Context context, Intent intent) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            intent.setClassName(component.getPackageName(), FragmentContainerActivity.class.getName());
            intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, component.getClassName());
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        throw new IllegalArgumentException("intent must has a ComponentName with class is instance of Fragment");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.n$a */
    public class a extends C26058b {
        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.n$c */
    public class c extends C26058b {
        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
        }
    }
}
