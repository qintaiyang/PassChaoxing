package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.bean.NoticeRemindInfo;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.reminder.dialog.DateTimeDialog;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.widget.Switch;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import lr.ViewOnClickListenerC37550a;
import nr.C37996a;
import nr.C37997b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeUnreadRemindActivity extends BaseActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: M */
    public static final int f71200M = 101;

    /* renamed from: A */
    public RelativeLayout f71201A;

    /* renamed from: B */
    public Switch f71202B;

    /* renamed from: C */
    public View f71203C;

    /* renamed from: D */
    public RelativeLayout f71204D;

    /* renamed from: E */
    public TextView f71205E;

    /* renamed from: F */
    public Calendar f71206F;

    /* renamed from: G */
    public Date f71207G;

    /* renamed from: H */
    public Date f71208H;

    /* renamed from: I */
    public Date f71209I;

    /* renamed from: J */
    public Date f71210J;

    /* renamed from: K */
    public Date f71211K;

    /* renamed from: L */
    public NoticeViewModel f71212L;

    /* renamed from: a */
    public TextView f71213a;

    /* renamed from: b */
    public TextView f71214b;

    /* renamed from: c */
    public RelativeLayout f71215c;

    /* renamed from: d */
    public Switch f71216d;

    /* renamed from: e */
    public View f71217e;

    /* renamed from: f */
    public RelativeLayout f71218f;

    /* renamed from: g */
    public TextView f71219g;

    /* renamed from: h */
    public View f71220h;

    /* renamed from: i */
    public RelativeLayout f71221i;

    /* renamed from: j */
    public Switch f71222j;

    /* renamed from: k */
    public View f71223k;

    /* renamed from: l */
    public RelativeLayout f71224l;

    /* renamed from: m */
    public TextView f71225m;

    /* renamed from: n */
    public View f71226n;

    /* renamed from: o */
    public RelativeLayout f71227o;

    /* renamed from: p */
    public Switch f71228p;

    /* renamed from: q */
    public View f71229q;

    /* renamed from: r */
    public RelativeLayout f71230r;

    /* renamed from: s */
    public TextView f71231s;

    /* renamed from: t */
    public View f71232t;

    /* renamed from: u */
    public RelativeLayout f71233u;

    /* renamed from: v */
    public Switch f71234v;

    /* renamed from: w */
    public View f71235w;

    /* renamed from: x */
    public RelativeLayout f71236x;

    /* renamed from: y */
    public TextView f71237y;

    /* renamed from: z */
    public View f71238z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadRemindActivity$a */
    public class C19455a implements DateTimeDialog.InterfaceC23973a {
        public C19455a() {
        }

        @Override // com.chaoxing.reminder.dialog.DateTimeDialog.InterfaceC23973a
        /* renamed from: a */
        public void mo76683a(Date date) {
            NoticeUnreadRemindActivity.this.f71211K = date;
            if (date.getTime() < System.currentTimeMillis()) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间已过，请重新选择");
                Date date2 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date2);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity.f71211K = noticeUnreadRemindActivity.f71206F.getTime();
                return;
            }
            long time = date.getTime() - System.currentTimeMillis();
            Long l11 = C37996a.f140407b;
            if (time > l11.longValue() * 365) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间不能超过1年，请重新选择");
                Date date3 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date3);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity2 = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity2.f71211K = noticeUnreadRemindActivity2.f71206F.getTime();
                return;
            }
            long time2 = (date.getTime() - System.currentTimeMillis()) / l11.longValue();
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(NoticeUnreadRemindActivity.this.f71211K);
            int i11 = (calendar2.get(2) - calendar.get(2)) + ((calendar2.get(1) - calendar.get(1)) * 12);
            calendar.set(1, 0);
            calendar2.set(1, 0);
            calendar.set(2, 0);
            calendar2.set(2, 0);
            if (calendar2.getTimeInMillis() - calendar.getTimeInMillis() < 0) {
                i11--;
            }
            String str = C37997b.f140411a.format(date);
            if (i11 >= 1) {
                NoticeUnreadRemindActivity.this.f71205E.setText(i11 + "个月后 " + str);
            } else if (time2 >= 1) {
                NoticeUnreadRemindActivity.this.f71205E.setText(((date.getTime() - System.currentTimeMillis()) / l11.longValue()) + " 天后 " + str);
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 60) {
                NoticeUnreadRemindActivity.this.f71205E.setText(((date.getTime() - System.currentTimeMillis()) / 3600000) + " 小时后");
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 1) {
                NoticeUnreadRemindActivity.this.f71205E.setText(((date.getTime() - System.currentTimeMillis()) / 60000) + " 分钟后");
            } else {
                NoticeUnreadRemindActivity.this.f71205E.setText("半分钟后");
            }
            if (date.getTime() >= System.currentTimeMillis()) {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#0099ff"));
                NoticeUnreadRemindActivity.this.f71205E.setTextColor(Color.parseColor("#0099ff"));
            } else {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#000000"));
                NoticeUnreadRemindActivity.this.f71205E.setTextColor(Color.parseColor("#000000"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadRemindActivity$b */
    public class C19456b implements DateTimeDialog.InterfaceC23973a {
        public C19456b() {
        }

        @Override // com.chaoxing.reminder.dialog.DateTimeDialog.InterfaceC23973a
        /* renamed from: a */
        public void mo76683a(Date date) {
            NoticeUnreadRemindActivity.this.f71210J = date;
            if (date.getTime() < System.currentTimeMillis()) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间已过，请重新选择");
                Date date2 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date2);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity.f71210J = noticeUnreadRemindActivity.f71206F.getTime();
                return;
            }
            long time = date.getTime() - System.currentTimeMillis();
            Long l11 = C37996a.f140407b;
            if (time > l11.longValue() * 365) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间不能超过1年，请重新选择");
                Date date3 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date3);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity2 = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity2.f71210J = noticeUnreadRemindActivity2.f71206F.getTime();
                return;
            }
            long time2 = (date.getTime() - System.currentTimeMillis()) / l11.longValue();
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(NoticeUnreadRemindActivity.this.f71210J);
            int i11 = (calendar2.get(2) - calendar.get(2)) + ((calendar2.get(1) - calendar.get(1)) * 12);
            calendar.set(1, 0);
            calendar2.set(1, 0);
            calendar.set(2, 0);
            calendar2.set(2, 0);
            if (calendar2.getTimeInMillis() - calendar.getTimeInMillis() < 0) {
                i11--;
            }
            String str = C37997b.f140411a.format(date);
            if (i11 >= 1) {
                NoticeUnreadRemindActivity.this.f71237y.setText(i11 + "个月后 " + str);
            } else if (time2 >= 1) {
                NoticeUnreadRemindActivity.this.f71237y.setText(((date.getTime() - System.currentTimeMillis()) / l11.longValue()) + " 天后 " + str);
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 60) {
                NoticeUnreadRemindActivity.this.f71237y.setText(((date.getTime() - System.currentTimeMillis()) / 3600000) + " 小时后");
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 1) {
                NoticeUnreadRemindActivity.this.f71237y.setText(((date.getTime() - System.currentTimeMillis()) / 60000) + " 分钟后");
            } else {
                NoticeUnreadRemindActivity.this.f71237y.setText("半分钟后");
            }
            if (date.getTime() >= System.currentTimeMillis()) {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#0099ff"));
                NoticeUnreadRemindActivity.this.f71237y.setTextColor(Color.parseColor("#0099ff"));
            } else {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#000000"));
                NoticeUnreadRemindActivity.this.f71237y.setTextColor(Color.parseColor("#000000"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadRemindActivity$c */
    public class C19457c implements DateTimeDialog.InterfaceC23973a {
        public C19457c() {
        }

        @Override // com.chaoxing.reminder.dialog.DateTimeDialog.InterfaceC23973a
        /* renamed from: a */
        public void mo76683a(Date date) {
            NoticeUnreadRemindActivity.this.f71209I = date;
            if (date.getTime() < System.currentTimeMillis()) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间已过，请重新选择");
                Date date2 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date2);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity.f71209I = noticeUnreadRemindActivity.f71206F.getTime();
                return;
            }
            long time = date.getTime() - System.currentTimeMillis();
            Long l11 = C37996a.f140407b;
            if (time > l11.longValue() * 365) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间不能超过1年，请重新选择");
                Date date3 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date3);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity2 = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity2.f71209I = noticeUnreadRemindActivity2.f71206F.getTime();
                return;
            }
            long time2 = (date.getTime() - System.currentTimeMillis()) / l11.longValue();
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(NoticeUnreadRemindActivity.this.f71209I);
            int i11 = (calendar2.get(2) - calendar.get(2)) + ((calendar2.get(1) - calendar.get(1)) * 12);
            calendar.set(1, 0);
            calendar2.set(1, 0);
            calendar.set(2, 0);
            calendar2.set(2, 0);
            if (calendar2.getTimeInMillis() - calendar.getTimeInMillis() < 0) {
                i11--;
            }
            String str = C37997b.f140411a.format(date);
            if (i11 >= 1) {
                NoticeUnreadRemindActivity.this.f71231s.setText(i11 + "个月后 " + str);
            } else if (time2 >= 1) {
                NoticeUnreadRemindActivity.this.f71231s.setText(((date.getTime() - System.currentTimeMillis()) / l11.longValue()) + " 天后 " + str);
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 60) {
                NoticeUnreadRemindActivity.this.f71231s.setText(((date.getTime() - System.currentTimeMillis()) / 3600000) + " 小时后");
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 1) {
                NoticeUnreadRemindActivity.this.f71231s.setText(((date.getTime() - System.currentTimeMillis()) / 60000) + " 分钟后");
            } else {
                NoticeUnreadRemindActivity.this.f71231s.setText("半分钟后");
            }
            if (date.getTime() >= System.currentTimeMillis()) {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#0099ff"));
                NoticeUnreadRemindActivity.this.f71231s.setTextColor(Color.parseColor("#0099ff"));
            } else {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#000000"));
                NoticeUnreadRemindActivity.this.f71231s.setTextColor(Color.parseColor("#000000"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadRemindActivity$d */
    public class C19458d implements DateTimeDialog.InterfaceC23973a {
        public C19458d() {
        }

        @Override // com.chaoxing.reminder.dialog.DateTimeDialog.InterfaceC23973a
        /* renamed from: a */
        public void mo76683a(Date date) {
            NoticeUnreadRemindActivity.this.f71208H = date;
            if (date.getTime() < System.currentTimeMillis()) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间已过，请重新选择");
                Date date2 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date2);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity.f71208H = noticeUnreadRemindActivity.f71206F.getTime();
                return;
            }
            long time = date.getTime() - System.currentTimeMillis();
            Long l11 = C37996a.f140407b;
            if (time > l11.longValue() * 365) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间不能超过1年，请重新选择");
                Date date3 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date3);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity2 = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity2.f71208H = noticeUnreadRemindActivity2.f71206F.getTime();
                return;
            }
            long time2 = (date.getTime() - System.currentTimeMillis()) / l11.longValue();
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(NoticeUnreadRemindActivity.this.f71208H);
            int i11 = (calendar2.get(2) - calendar.get(2)) + ((calendar2.get(1) - calendar.get(1)) * 12);
            calendar.set(1, 0);
            calendar2.set(1, 0);
            calendar.set(2, 0);
            calendar2.set(2, 0);
            if (calendar2.getTimeInMillis() - calendar.getTimeInMillis() < 0) {
                i11--;
            }
            String str = C37997b.f140411a.format(date);
            if (i11 >= 1) {
                NoticeUnreadRemindActivity.this.f71225m.setText(i11 + "个月后 " + str);
            } else if (time2 >= 1) {
                NoticeUnreadRemindActivity.this.f71225m.setText(((date.getTime() - System.currentTimeMillis()) / l11.longValue()) + " 天后 " + str);
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 60) {
                NoticeUnreadRemindActivity.this.f71225m.setText(((date.getTime() - System.currentTimeMillis()) / 3600000) + " 小时后");
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 1) {
                NoticeUnreadRemindActivity.this.f71225m.setText(((date.getTime() - System.currentTimeMillis()) / 60000) + " 分钟后");
            } else {
                NoticeUnreadRemindActivity.this.f71225m.setText("半分钟后");
            }
            if (date.getTime() >= System.currentTimeMillis()) {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#0099ff"));
                NoticeUnreadRemindActivity.this.f71225m.setTextColor(Color.parseColor("#0099ff"));
            } else {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#000000"));
                NoticeUnreadRemindActivity.this.f71225m.setTextColor(Color.parseColor("#000000"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadRemindActivity$e */
    public class C19459e implements DateTimeDialog.InterfaceC23973a {
        public C19459e() {
        }

        @Override // com.chaoxing.reminder.dialog.DateTimeDialog.InterfaceC23973a
        /* renamed from: a */
        public void mo76683a(Date date) {
            NoticeUnreadRemindActivity.this.f71207G = date;
            if (date.getTime() < System.currentTimeMillis()) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间已过，请重新选择");
                Date date2 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date2);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity.f71207G = noticeUnreadRemindActivity.f71206F.getTime();
                return;
            }
            long time = date.getTime() - System.currentTimeMillis();
            Long l11 = C37996a.f140407b;
            if (time > l11.longValue() * 365) {
                new ViewOnClickListenerC37550a(NoticeUnreadRemindActivity.this, "亲，提醒时间不能超过1年，请重新选择");
                Date date3 = new Date();
                NoticeUnreadRemindActivity.this.f71206F = Calendar.getInstance();
                NoticeUnreadRemindActivity.this.f71206F.setTime(date3);
                NoticeUnreadRemindActivity.this.f71206F.add(12, 30);
                NoticeUnreadRemindActivity noticeUnreadRemindActivity2 = NoticeUnreadRemindActivity.this;
                noticeUnreadRemindActivity2.f71207G = noticeUnreadRemindActivity2.f71206F.getTime();
                return;
            }
            long time2 = (date.getTime() - System.currentTimeMillis()) / l11.longValue();
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(NoticeUnreadRemindActivity.this.f71207G);
            int i11 = (calendar2.get(2) - calendar.get(2)) + ((calendar2.get(1) - calendar.get(1)) * 12);
            calendar.set(1, 0);
            calendar2.set(1, 0);
            calendar.set(2, 0);
            calendar2.set(2, 0);
            if (calendar2.getTimeInMillis() - calendar.getTimeInMillis() < 0) {
                i11--;
            }
            String str = C37997b.f140411a.format(date);
            if (i11 >= 1) {
                NoticeUnreadRemindActivity.this.f71219g.setText(i11 + "个月后 " + str);
            } else if (time2 >= 1) {
                NoticeUnreadRemindActivity.this.f71219g.setText(((date.getTime() - System.currentTimeMillis()) / l11.longValue()) + " 天后 " + str);
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 60) {
                NoticeUnreadRemindActivity.this.f71219g.setText(((date.getTime() - System.currentTimeMillis()) / 3600000) + " 小时后");
            } else if ((date.getTime() - System.currentTimeMillis()) / 60000 >= 1) {
                NoticeUnreadRemindActivity.this.f71219g.setText(((date.getTime() - System.currentTimeMillis()) / 60000) + " 分钟后");
            } else {
                NoticeUnreadRemindActivity.this.f71219g.setText("半分钟后");
            }
            if (date.getTime() >= System.currentTimeMillis()) {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#0099ff"));
                NoticeUnreadRemindActivity.this.f71219g.setTextColor(Color.parseColor("#0099ff"));
            } else {
                NoticeUnreadRemindActivity.this.f71214b.setTextColor(Color.parseColor("#000000"));
                NoticeUnreadRemindActivity.this.f71219g.setTextColor(Color.parseColor("#000000"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeUnreadRemindActivity$f */
    public class C19460f implements Observer<C32518b<TData<NoticeSendAuthInfo>>> {
        public C19460f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeSendAuthInfo>> tDataApiResponse) {
            Throwable th2;
            if (tDataApiResponse.m132376g()) {
                TData<NoticeSendAuthInfo> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        NoticeSendAuthInfo data = tData.getData();
                        if (data.getShowSmsRemindSet() == 1) {
                            NoticeUnreadRemindActivity.this.f71221i.setVisibility(0);
                            NoticeUnreadRemindActivity.this.f71223k.setVisibility(0);
                            NoticeUnreadRemindActivity.this.f71226n.setVisibility(0);
                        }
                        if (data.getShowEmailRemindSet() == 1) {
                            NoticeUnreadRemindActivity.this.f71215c.setVisibility(0);
                            NoticeUnreadRemindActivity.this.f71217e.setVisibility(0);
                            NoticeUnreadRemindActivity.this.f71220h.setVisibility(0);
                        }
                        if (data.getShowVoiceRemindSet() == 1) {
                            NoticeUnreadRemindActivity.this.f71227o.setVisibility(0);
                            NoticeUnreadRemindActivity.this.f71229q.setVisibility(0);
                            NoticeUnreadRemindActivity.this.f71232t.setVisibility(0);
                        }
                        if (data.getShowAppRemindSet() == 1) {
                            NoticeUnreadRemindActivity.this.f71233u.setVisibility(0);
                            NoticeUnreadRemindActivity.this.f71235w.setVisibility(0);
                            NoticeUnreadRemindActivity.this.f71238z.setVisibility(0);
                        }
                        if (data.getShowWxRemindSet() == 1) {
                            NoticeUnreadRemindActivity.this.f71201A.setVisibility(0);
                            NoticeUnreadRemindActivity.this.f71203C.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    C6518a.m23606k(NoticeUnreadRemindActivity.this, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && (th2 = tDataApiResponse.f125856d) != null) {
                C6518a.m23606k(NoticeUnreadRemindActivity.this, th2.getMessage()).m23623s();
            }
        }
    }

    /* renamed from: X5 */
    private void m76651X5() {
        new DateTimeDialog(this, this.f71210J, new C19456b()).show();
    }

    /* renamed from: Z5 */
    private void m76652Z5() {
        new DateTimeDialog(this, this.f71211K, new C19455a()).show();
    }

    private void initView() {
        this.f71213a = (TextView) findViewById(C8207R.id.tvCancel);
        this.f71214b = (TextView) findViewById(C8207R.id.tvSend);
        this.f71215c = (RelativeLayout) findViewById(C8207R.id.rl_email);
        this.f71216d = (Switch) findViewById(C8207R.id.em_cbConditions);
        this.f71217e = findViewById(C8207R.id.view_email);
        this.f71218f = (RelativeLayout) findViewById(C8207R.id.rl_time_em);
        this.f71219g = (TextView) findViewById(C8207R.id.tvTime_em);
        this.f71220h = findViewById(C8207R.id.view_email_view);
        this.f71221i = (RelativeLayout) findViewById(C8207R.id.rl_note);
        this.f71222j = (Switch) findViewById(C8207R.id.no_cbConditions);
        this.f71223k = findViewById(C8207R.id.view_sms);
        this.f71224l = (RelativeLayout) findViewById(C8207R.id.rl_time);
        this.f71225m = (TextView) findViewById(C8207R.id.tvTime);
        this.f71226n = findViewById(C8207R.id.view_sms_view);
        this.f71227o = (RelativeLayout) findViewById(C8207R.id.rl_call);
        this.f71228p = (Switch) findViewById(C8207R.id.call_cbConditions);
        this.f71229q = findViewById(C8207R.id.view_call);
        this.f71230r = (RelativeLayout) findViewById(C8207R.id.rl_time_call);
        this.f71231s = (TextView) findViewById(C8207R.id.tvTime_call);
        this.f71232t = findViewById(C8207R.id.view_app_view);
        this.f71233u = (RelativeLayout) findViewById(C8207R.id.rl_app);
        this.f71234v = (Switch) findViewById(C8207R.id.app_cbConditions);
        this.f71235w = findViewById(C8207R.id.view_app);
        this.f71236x = (RelativeLayout) findViewById(C8207R.id.rl_time_app);
        this.f71237y = (TextView) findViewById(C8207R.id.tvTime_app);
        this.f71238z = findViewById(C8207R.id.view_divider_app);
        this.f71201A = (RelativeLayout) findViewById(C8207R.id.rl_wx);
        this.f71202B = (Switch) findViewById(C8207R.id.wx_cbConditions);
        this.f71203C = findViewById(C8207R.id.view_wx);
        this.f71204D = (RelativeLayout) findViewById(C8207R.id.rl_time_wx);
        this.f71205E = (TextView) findViewById(C8207R.id.tvTime_wx);
        this.f71213a.setOnClickListener(this);
        this.f71214b.setOnClickListener(this);
        this.f71216d.setOnCheckedChangeListener(this);
        this.f71222j.setOnCheckedChangeListener(this);
        this.f71228p.setOnCheckedChangeListener(this);
        this.f71234v.setOnCheckedChangeListener(this);
        this.f71202B.setOnCheckedChangeListener(this);
        m76676R5();
        m76677T5();
        m76675P5();
        m76674O5();
        m76678U5();
        this.f71219g.setOnClickListener(this);
        this.f71225m.setOnClickListener(this);
        this.f71231s.setOnClickListener(this);
        this.f71237y.setOnClickListener(this);
        this.f71205E.setOnClickListener(this);
    }

    /* renamed from: K5 */
    public final void m76673K5() {
        if (this.f71222j.isChecked()) {
            this.f71224l.setVisibility(0);
        } else {
            this.f71224l.setVisibility(8);
        }
        if (this.f71216d.isChecked()) {
            this.f71218f.setVisibility(0);
        } else {
            this.f71218f.setVisibility(8);
        }
        if (this.f71228p.isChecked()) {
            this.f71230r.setVisibility(0);
        } else {
            this.f71230r.setVisibility(8);
        }
        if (this.f71234v.isChecked()) {
            this.f71236x.setVisibility(0);
        } else {
            this.f71236x.setVisibility(8);
        }
        if (this.f71202B.isChecked()) {
            this.f71204D.setVisibility(0);
        } else {
            this.f71204D.setVisibility(8);
        }
    }

    /* renamed from: O5 */
    public final void m76674O5() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getString(C8207R.string.time_formart));
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(12, 30);
        this.f71237y.setText(simpleDateFormat.format(calendar.getTime()));
    }

    /* renamed from: P5 */
    public final void m76675P5() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getString(C8207R.string.time_formart));
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(12, 30);
        this.f71231s.setText(simpleDateFormat.format(calendar.getTime()));
    }

    /* renamed from: R5 */
    public final void m76676R5() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getString(C8207R.string.time_formart));
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(12, 30);
        this.f71219g.setText(simpleDateFormat.format(calendar.getTime()));
    }

    /* renamed from: T5 */
    public final void m76677T5() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getString(C8207R.string.time_formart));
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(12, 30);
        this.f71225m.setText(simpleDateFormat.format(calendar.getTime()));
    }

    /* renamed from: U5 */
    public final void m76678U5() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getString(C8207R.string.time_formart));
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(12, 30);
        this.f71205E.setText(simpleDateFormat.format(calendar.getTime()));
    }

    /* renamed from: V5 */
    public final void m76679V5() {
        String strM91367f = C22775j0.m91367f(this, "ds", null);
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            this.f71212L.m77485t(!TextUtils.isEmpty(strM91367f) ? "14" : null, null, null, null).observe(this, new C19460f());
        }
    }

    /* renamed from: W5 */
    public void m76680W5() {
        new DateTimeDialog(this, this.f71208H, new C19458d()).show();
    }

    /* renamed from: Y5 */
    public final void m76681Y5() {
        new DateTimeDialog(this, this.f71209I, new C19457c()).show();
    }

    /* renamed from: a6 */
    public void m76682a6() {
        new DateTimeDialog(this, this.f71207G, new C19459e()).show();
    }

    /* renamed from: L5 */
    private void m76646L5() {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        NoticeRemindInfo noticeRemindInfo = (NoticeRemindInfo) getIntent().getParcelableExtra("noticeRemindInfo");
        if (noticeRemindInfo != null) {
            if (noticeRemindInfo.getSend_email_time() == 0) {
                noticeRemindInfo.setSend_email_time(System.currentTimeMillis());
            }
            if (noticeRemindInfo.getSend_msg_time() == 0) {
                noticeRemindInfo.setSend_msg_time(System.currentTimeMillis());
            }
            if (noticeRemindInfo.getSend_voice_time() == 0) {
                noticeRemindInfo.setSend_voice_time(System.currentTimeMillis());
            }
            if (noticeRemindInfo.getSend_app_time() == 0) {
                noticeRemindInfo.setSend_app_time(System.currentTimeMillis());
            }
            if (noticeRemindInfo.getSend_wx_time() == 0) {
                noticeRemindInfo.setSend_wx_time(System.currentTimeMillis());
            }
            Switch r12 = this.f71216d;
            boolean z15 = true;
            if (noticeRemindInfo.getSend_msg_email() == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            r12.setChecked(z11);
            this.f71207G = new Date(noticeRemindInfo.getSend_email_time());
            this.f71219g.setText(new SimpleDateFormat(getString(C8207R.string.time_formart)).format(this.f71207G));
            Switch r13 = this.f71222j;
            if (noticeRemindInfo.getSend_msg_sms() == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            r13.setChecked(z12);
            this.f71208H = new Date(noticeRemindInfo.getSend_msg_time());
            this.f71225m.setText(new SimpleDateFormat(getString(C8207R.string.time_formart)).format(this.f71208H));
            Switch r14 = this.f71228p;
            if (noticeRemindInfo.getSend_msg_voice() == 1) {
                z13 = true;
            } else {
                z13 = false;
            }
            r14.setChecked(z13);
            this.f71209I = new Date(noticeRemindInfo.getSend_voice_time());
            this.f71231s.setText(new SimpleDateFormat(getString(C8207R.string.time_formart)).format(this.f71209I));
            Switch r15 = this.f71234v;
            if (noticeRemindInfo.getSend_msg_app() == 1) {
                z14 = true;
            } else {
                z14 = false;
            }
            r15.setChecked(z14);
            this.f71210J = new Date(noticeRemindInfo.getSend_app_time());
            this.f71237y.setText(new SimpleDateFormat(getString(C8207R.string.time_formart)).format(this.f71210J));
            Switch r16 = this.f71202B;
            if (noticeRemindInfo.getSend_msg_wx() != 1) {
                z15 = false;
            }
            r16.setChecked(z15);
            this.f71211K = new Date(noticeRemindInfo.getSend_wx_time());
            this.f71205E.setText(new SimpleDateFormat(getString(C8207R.string.time_formart)).format(this.f71211K));
            if (noticeRemindInfo.getSend_msg_email() == 0) {
                this.f71218f.setVisibility(8);
            } else {
                this.f71218f.setVisibility(0);
            }
            if (noticeRemindInfo.getSend_msg_sms() == 0) {
                this.f71224l.setVisibility(8);
            } else {
                this.f71224l.setVisibility(0);
            }
            if (noticeRemindInfo.getSend_msg_voice() == 0) {
                this.f71230r.setVisibility(8);
            } else {
                this.f71230r.setVisibility(0);
            }
            if (noticeRemindInfo.getSend_msg_app() == 0) {
                this.f71236x.setVisibility(8);
            } else {
                this.f71236x.setVisibility(0);
            }
            if (noticeRemindInfo.getSend_msg_wx() == 0) {
                this.f71204D.setVisibility(8);
            } else {
                this.f71204D.setVisibility(0);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        m76673K5();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C8207R.id.tvCancel) {
            finish();
        } else if (id2 == C8207R.id.tvSend) {
            Intent intent = new Intent();
            NoticeRemindInfo noticeRemindInfo = new NoticeRemindInfo();
            noticeRemindInfo.setSend_msg_email(this.f71216d.isChecked() ? 1 : 0);
            noticeRemindInfo.setSend_msg_sms(this.f71222j.isChecked() ? 1 : 0);
            noticeRemindInfo.setSend_msg_voice(this.f71228p.isChecked() ? 1 : 0);
            noticeRemindInfo.setSend_msg_app(this.f71234v.isChecked() ? 1 : 0);
            noticeRemindInfo.setSend_msg_wx(this.f71202B.isChecked() ? 1 : 0);
            if (noticeRemindInfo.getSend_msg_email() == 1) {
                noticeRemindInfo.setSend_email_time(this.f71207G.getTime());
            }
            if (noticeRemindInfo.getSend_msg_sms() == 1) {
                noticeRemindInfo.setSend_msg_time(this.f71208H.getTime());
            }
            if (noticeRemindInfo.getSend_msg_voice() == 1) {
                noticeRemindInfo.setSend_voice_time(this.f71209I.getTime());
            }
            if (noticeRemindInfo.getSend_msg_app() == 1) {
                noticeRemindInfo.setSend_app_time(this.f71210J.getTime());
            }
            if (noticeRemindInfo.getSend_msg_wx() == 1) {
                noticeRemindInfo.setSend_wx_time(this.f71211K.getTime());
            }
            intent.putExtra("noticeRemindInfo", noticeRemindInfo);
            setResult(101, intent);
            finish();
        } else if (id2 == C8207R.id.tvTime_em) {
            m76682a6();
        } else if (id2 == C8207R.id.tvTime) {
            m76680W5();
        } else if (id2 == C8207R.id.tvTime_call) {
            m76681Y5();
        } else if (id2 == C8207R.id.tvTime_app) {
            m76651X5();
        } else if (id2 == C8207R.id.tvTime_wx) {
            m76652Z5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_notice_unread_remind_time);
        this.f71212L = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        this.f71207G = new Date();
        Calendar calendar = Calendar.getInstance();
        this.f71206F = calendar;
        calendar.setTime(this.f71207G);
        this.f71206F.add(12, 30);
        this.f71207G = this.f71206F.getTime();
        this.f71208H = new Date();
        Calendar calendar2 = Calendar.getInstance();
        this.f71206F = calendar2;
        calendar2.setTime(this.f71208H);
        this.f71206F.add(12, 30);
        this.f71208H = this.f71206F.getTime();
        this.f71209I = new Date();
        Calendar calendar3 = Calendar.getInstance();
        this.f71206F = calendar3;
        calendar3.setTime(this.f71209I);
        this.f71206F.add(12, 30);
        this.f71209I = this.f71206F.getTime();
        this.f71210J = new Date();
        Calendar calendar4 = Calendar.getInstance();
        this.f71206F = calendar4;
        calendar4.setTime(this.f71210J);
        this.f71206F.add(12, 30);
        this.f71210J = this.f71206F.getTime();
        this.f71211K = new Date();
        Calendar calendar5 = Calendar.getInstance();
        this.f71206F = calendar5;
        calendar5.setTime(this.f71211K);
        this.f71206F.add(12, 30);
        this.f71211K = this.f71206F.getTime();
        initView();
        m76679V5();
        m76646L5();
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
}
