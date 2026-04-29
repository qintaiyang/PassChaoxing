package com.chaoxing.mobile.chat.util;

import af.C0139f;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.Vibrator;
import androidx.core.app.NotificationCompat;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.util.C22760c;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EasyUtils;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1163zo.C41966a;
import p578fh.C33063a;
import p693js.C35189c;
import u70.C40483d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10030o {

    /* renamed from: o */
    public static final String f33527o = "notify";

    /* renamed from: t */
    public static C10030o f33532t;

    /* renamed from: f */
    public Context f33539f;

    /* renamed from: g */
    public String f33540g;

    /* renamed from: h */
    public String[] f33541h;

    /* renamed from: i */
    public long f33542i;

    /* renamed from: j */
    public AudioManager f33543j;

    /* renamed from: k */
    public Vibrator f33544k;

    /* renamed from: l */
    public b f33545l;

    /* renamed from: n */
    public String f33547n;

    /* renamed from: p */
    public static final String[] f33528p = {"sent a message", "sent a picture", "sent a voice", "sent location message", "sent a video", "sent a file", "%1 contacts sent %2 messages"};

    /* renamed from: q */
    public static final String[] f33529q = {"发来一条消息", "发来一张图片", "发来一段语音", "发来位置信息", "发来一个视频", "发来一个文件", "%1个联系人发来%2条消息"};

    /* renamed from: r */
    public static int f33530r = 341;

    /* renamed from: s */
    public static int f33531s = 365;

    /* renamed from: u */
    public static int f33533u = 0;

    /* renamed from: a */
    public Ringtone f33534a = null;

    /* renamed from: b */
    public NotificationManager f33535b = null;

    /* renamed from: c */
    public HashSet<String> f33536c = new HashSet<>();

    /* renamed from: d */
    public int f33537d = 0;

    /* renamed from: e */
    public List<EMMessage> f33538e = new ArrayList();

    /* renamed from: m */
    public Set<String> f33546m = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.o$a */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                Thread.sleep(3000L);
                if (C10030o.this.f33534a.isPlaying()) {
                    C10030o.this.f33534a.stop();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.o$b */
    public interface b {
        /* renamed from: a */
        String mo33382a(EMMessage message);

        /* renamed from: b */
        Intent mo33383b(EMMessage message);

        /* renamed from: c */
        int mo33384c(EMMessage message);

        /* renamed from: d */
        String mo33385d(EMMessage message, int fromUsersNum, int messageNum);

        /* renamed from: e */
        String mo33386e(EMMessage message);
    }

    /* renamed from: g */
    public synchronized void m38302g(List<EMMessage> messages) {
        try {
            ArrayList arrayList = new ArrayList();
            for (EMMessage eMMessage : messages) {
                if (eMMessage.direct() == EMMessage.Direct.RECEIVE) {
                    arrayList.add(eMMessage);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            if (m38300d(arrayList.get(arrayList.size() - 1))) {
                return;
            }
            if (!EasyUtils.isAppRunningForeground(this.f33539f) || m38297e(this.f33539f)) {
                EMLog.m113210d("notify", "app is running in backgroud");
                m38307l(arrayList, false);
            } else {
                m38307l(arrayList, true);
            }
            m38312q(arrayList.get(arrayList.size() - 1));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: j */
    public void m38305j(EMMessage message, boolean isForeground) {
        m38306k(message, isForeground, true);
    }

    /* renamed from: p */
    public synchronized void m38311p(EMMessage emMessage) {
        Iterator<EMMessage> it = this.f33538e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EMMessage next = it.next();
            if (C26117w.m106852d(next.getMsgId(), emMessage.getMsgId())) {
                this.f33538e.remove(next);
                this.f33537d--;
                if (this.f33538e.isEmpty()) {
                    m38303h();
                    return;
                }
                this.f33536c.clear();
                Iterator<EMMessage> it2 = this.f33538e.iterator();
                while (it2.hasNext()) {
                    this.f33536c.add(it2.next().getFrom());
                }
                f33533u -= 2;
                if (!EasyUtils.isAppRunningForeground(this.f33539f) || m38297e(this.f33539f)) {
                    List<EMMessage> list = this.f33538e;
                    m38306k(list.get(list.size() - 1), false, false);
                } else {
                    List<EMMessage> list2 = this.f33538e;
                    m38306k(list2.get(list2.size() - 1), true, false);
                }
            }
        }
    }

    /* renamed from: b */
    public static C10030o m38296b(Context context) {
        if (f33532t == null) {
            f33532t = new C10030o(context.getApplicationContext());
        }
        return f33532t;
    }

    /* renamed from: e */
    public static final boolean m38297e(Context context) {
        return !((PowerManager) context.getSystemService("power")).isScreenOn();
    }

    /* renamed from: a */
    public void m38298a() {
        NotificationManager notificationManager = this.f33535b;
        if (notificationManager != null) {
            notificationManager.cancel(f33530r);
            Iterator<String> it = this.f33546m.iterator();
            while (it.hasNext()) {
                this.f33535b.cancel(it.next(), f33530r);
                it.remove();
            }
        }
    }

    /* renamed from: c */
    public final C10030o m38299c(Context context) {
        this.f33539f = context;
        this.f33535b = (NotificationManager) context.getSystemService("notification");
        this.f33540g = this.f33539f.getApplicationInfo().packageName;
        if (Locale.getDefault().getLanguage().equals("zh")) {
            this.f33541h = f33529q;
        } else {
            this.f33541h = f33528p;
        }
        this.f33543j = (AudioManager) this.f33539f.getSystemService("audio");
        this.f33544k = (Vibrator) this.f33539f.getSystemService("vibrator");
        C41966a.m169945b();
        EventBus.getDefault().register(this);
        return this;
    }

    /* renamed from: f */
    public boolean m38301f() {
        int ringerMode = this.f33543j.getRingerMode();
        return ringerMode == 2 || ringerMode == 1;
    }

    /* renamed from: i */
    public void m38304i() {
        this.f33538e.clear();
        this.f33537d = 0;
        this.f33536c.clear();
        C22760c.m91301b(this.f33539f);
    }

    /* renamed from: m */
    public void m38308m(String curChatId) {
        this.f33547n = curChatId;
    }

    /* renamed from: n */
    public void m38309n(b provider) {
        this.f33545l = provider;
    }

    /* renamed from: r */
    public void m38313r(boolean isCurChat) throws IllegalArgumentException {
        if (isCurChat) {
            m38310o();
            C41966a.m169945b().m169950f();
            return;
        }
        if (System.currentTimeMillis() - this.f33542i < 1500) {
            return;
        }
        try {
            this.f33542i = System.currentTimeMillis();
            if (this.f33543j.getRingerMode() == 0) {
                EMLog.m113211e("notify", "in slient mode now");
                return;
            }
            m38310o();
            if (this.f33534a == null) {
                Uri defaultUri = RingtoneManager.getDefaultUri(2);
                Ringtone ringtone = RingtoneManager.getRingtone(this.f33539f, defaultUri);
                this.f33534a = ringtone;
                if (ringtone == null) {
                    EMLog.m113210d("notify", "cant find ringtone at:" + defaultUri.getPath());
                    return;
                }
                ringtone.setAudioAttributes(new AudioAttributes.Builder().setUsage(5).build());
            }
            if (this.f33534a.isPlaying()) {
                return;
            }
            String str = Build.MANUFACTURER;
            this.f33534a.play();
            if (str == null || !str.toLowerCase().contains(AndroidReferenceMatchers.SAMSUNG)) {
                return;
            }
            new a().run();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C10030o(Context context) {
        m38299c(context);
    }

    /* renamed from: d */
    public final boolean m38300d(EMMessage emMessage) {
        return C20714f.m81889s(emMessage);
    }

    /* renamed from: h */
    public void m38303h() {
        m38304i();
        m38298a();
    }

    /* renamed from: k */
    public void m38306k(EMMessage message, boolean isForeground, boolean numIncrease) {
        String from;
        ContactPersonInfo contactPersonInfoM139874Q;
        CharSequence charSequenceReplaceFirst;
        boolean z11;
        int iMo33384c;
        String strMo33382a;
        ChatCourseInfo chatCourseInfoM32999h;
        String string = null;
        if (message.getChatType() == EMMessage.ChatType.GroupChat) {
            from = message.getTo();
            C0139f c0139fM33295m0 = C8717g0.m33295m0(from);
            if (c0139fM33295m0 != null) {
                from = (!C8768q1.m33755k1(c0139fM33295m0) || C8717g0.m33258X0(c0139fM33295m0)) ? (!C8768q1.m33765o1(c0139fM33295m0) || (chatCourseInfoM32999h = C8698c2.m32992l(this.f33539f).m32999h(from)) == null || C26117w.m106867s(chatCourseInfoM32999h.coursename)) ? C8768q1.m33733O0(this.f33539f).m33799E0(c0139fM33295m0) : chatCourseInfoM32999h.coursename : c0139fM33295m0.m694f();
            }
        } else {
            from = message.getFrom();
            try {
                contactPersonInfoM139874Q = C35189c.m139842N(this.f33539f).m139874Q(from);
            } catch (Throwable th2) {
                th2.printStackTrace();
                contactPersonInfoM139874Q = null;
            }
            if (contactPersonInfoM139874Q != null) {
                from = contactPersonInfoM139874Q.getName();
            } else {
                try {
                    UserProfile userProfileM33727E2 = C8768q1.m33727E2(this.f33539f, from, true);
                    if (userProfileM33727E2 != null && !C26117w.m106867s(userProfileM33727E2.getName())) {
                        from = userProfileM33727E2.getName();
                    }
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22908e("notify", "getPushName error", e11);
                }
            }
        }
        try {
            String str = (String) this.f33539f.getPackageManager().getApplicationLabel(this.f33539f.getApplicationInfo());
            b bVar = this.f33545l;
            if (bVar != null && (strMo33382a = bVar.mo33382a(message)) != null) {
                str = strMo33382a;
            }
            NotificationCompat.Builder autoCancel = new NotificationCompat.Builder(this.f33539f, NotificationChannelInfo.CHANNEL_MESSAGE.getChannelId()).setSmallIcon(this.f33539f.getApplicationInfo().icon).setWhen(System.currentTimeMillis()).setAutoCancel(true);
            Intent launchIntentForPackage = this.f33539f.getPackageManager().getLaunchIntentForPackage(this.f33540g);
            b bVar2 = this.f33545l;
            if (bVar2 != null) {
                launchIntentForPackage = bVar2.mo33383b(message);
            }
            if (C16961r.f60297b == 1) {
                string = this.f33539f.getString(C8207R.string.conversation_notifier_tag);
            }
            PendingIntent activity = PendingIntent.getActivity(this.f33539f, f33530r, launchIntentForPackage, 134217728);
            if (numIncrease && !isForeground) {
                this.f33537d++;
                this.f33536c.add(message.getFrom());
            }
            int size = this.f33536c.size();
            if (C16961r.f60297b == 1) {
                C6335d.m22919d().m23008u().mo22909i("notify", "summaryBody state_noticeDetail 1");
                charSequenceReplaceFirst = C8768q1.m33733O0(this.f33539f).m33846S0(message, new ArrayList(), true, true);
                if (charSequenceReplaceFirst == null) {
                    C6335d.m22919d().m23008u().mo22909i("notify", "summaryBody null = " + message);
                }
            } else {
                charSequenceReplaceFirst = this.f33541h[6].replaceFirst("%1", Integer.toString(size)).replaceFirst("%2", Integer.toString(this.f33537d));
                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("summaryBody else null = ");
                if (charSequenceReplaceFirst == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                sb2.append(z11);
                abstractC6346oM23008u.mo22909i("notify", sb2.toString());
            }
            b bVar3 = this.f33545l;
            if (bVar3 != null && (iMo33384c = bVar3.mo33384c(message)) != 0) {
                autoCancel.setSmallIcon(iMo33384c);
            }
            if (charSequenceReplaceFirst == null) {
                C6335d.m22919d().m23008u().mo22907e("notify", "summaryBody final null = " + message);
            }
            if (C16961r.f60297b == 1) {
                autoCancel.setContentTitle(from);
            } else {
                autoCancel.setContentTitle(str);
            }
            autoCancel.setTicker(str);
            autoCancel.setContentText(charSequenceReplaceFirst);
            autoCancel.setContentIntent(activity);
            Notification notificationBuild = autoCancel.build();
            if (!isForeground) {
                this.f33546m.add(string);
                int i11 = f33533u + 1;
                f33533u = i11;
                C40483d.m164577c(this.f33539f, notificationBuild, i11);
                this.f33535b.notify(string, f33530r, notificationBuild);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: l */
    public void m38307l(List<EMMessage> messages, boolean isForeground) {
        for (EMMessage eMMessage : messages) {
            if (!isForeground) {
                this.f33538e.add(eMMessage);
                this.f33537d++;
                this.f33536c.add(eMMessage.getFrom());
            }
        }
        m38306k(messages.get(messages.size() - 1), isForeground, false);
    }

    /* renamed from: o */
    public final void m38310o() {
        try {
            if (m38301f()) {
                this.f33544k.vibrate(500L);
            }
        } catch (Exception unused) {
        }
    }

    @Subscribe
    public void onClearNotification(C33063a event) {
        m38304i();
    }

    /* renamed from: q */
    public void m38312q(EMMessage message) throws IllegalArgumentException {
        m38313r(C26117w.m106852d(message.conversationId(), this.f33547n));
    }
}
