package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupViewModel;
import com.chaoxing.pickerview.TimePickerView;
import com.chaoxing.pickerview.view.C23499c;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseGroupAdvancedSetup extends BaseActivity implements View.OnClickListener {

    /* renamed from: x */
    public static final String f50820x = "CourseGroupAdvancedSetup";

    /* renamed from: y */
    public static final String f50821y = "params";

    /* renamed from: a */
    public CToolbar f50822a;

    /* renamed from: b */
    public CheckBox f50823b;

    /* renamed from: c */
    public CheckBox f50824c;

    /* renamed from: d */
    public SwitchButton f50825d;

    /* renamed from: e */
    public SwitchButton f50826e;

    /* renamed from: f */
    public SwitchButton f50827f;

    /* renamed from: g */
    public SwitchButton f50828g;

    /* renamed from: h */
    public SwitchButton f50829h;

    /* renamed from: i */
    public SwitchButton f50830i;

    /* renamed from: j */
    public SwitchButton f50831j;

    /* renamed from: k */
    public SwitchButton f50832k;

    /* renamed from: l */
    public SwitchButton f50833l;

    /* renamed from: m */
    public RelativeLayout f50834m;

    /* renamed from: n */
    public RelativeLayout f50835n;

    /* renamed from: o */
    public Group f50836o;

    /* renamed from: p */
    public GroupAuth f50837p;

    /* renamed from: q */
    public GroupViewModel f50838q;

    /* renamed from: r */
    public View f50839r;

    /* renamed from: t */
    public TextView f50841t;

    /* renamed from: v */
    public boolean f50843v;

    /* renamed from: s */
    public SimpleDateFormat f50840s = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    /* renamed from: u */
    public TimePickerView f50842u = null;

    /* renamed from: w */
    public CToolbar.InterfaceC8173c f50844w = new C14702v();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class MyUpdateCircleExtendObserver implements Observer<C32518b<TData>> {

        /* renamed from: a */
        public String f50845a;

        /* renamed from: b */
        public View f50846b;

        /* renamed from: b */
        public abstract void mo56670b(C32518b<TData> response);

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData> response) {
            try {
                if (response.m132376g()) {
                    C6784m.m24778n(this.f50846b, 8);
                    if (!C26117w.m106867s(response.f125855c.getMsg())) {
                        C6518a.m23606k(C6759c.m24570a(), response.f125855c.getMsg()).m23623s();
                    }
                    mo56670b(response);
                    return;
                }
                if (!response.m132373d()) {
                    if (response.m132375f()) {
                        C6784m.m24778n(this.f50846b, 0);
                    }
                } else {
                    C6784m.m24778n(this.f50846b, 8);
                    C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, this.f50845a + response.toString());
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(CourseGroupAdvancedSetup.f50820x, "MyUpdateCircleExtendObserver e = ", e11);
            }
        }

        public MyUpdateCircleExtendObserver(String funName, View mViewLoading) {
            this.f50845a = funName;
            this.f50846b = mViewLoading;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C14668a();
        public int from;
        public Group group;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$Params$a */
        public class C14668a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel source) {
                return new Params(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
            this.from = in2.readInt();
        }

        public void readFromParcel(Parcel source) {
            this.group = (Group) source.readParcelable(Group.class.getClassLoader());
            this.from = source.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.group, flags);
            dest.writeInt(this.from);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$a */
    public class C14669a implements CompoundButton.OnCheckedChangeListener {
        public C14669a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked && CourseGroupAdvancedSetup.this.f50824c.isChecked()) {
                CourseGroupAdvancedSetup.this.f50824c.setChecked(false);
            }
            CourseGroupAdvancedSetup.this.m56649A5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$a0 */
    public class C14670a0 implements TextView.OnEditorActionListener {
        public C14670a0() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$b */
    public class C14671b implements TextView.OnEditorActionListener {
        public C14671b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$b0 */
    public class C14672b0 implements CompoundButton.OnCheckedChangeListener {
        public C14672b0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            CourseGroupAdvancedSetup.this.f50841t.setText(CourseGroupAdvancedSetup.this.f50840s.format(Long.valueOf(jCurrentTimeMillis)));
            int i11 = 0;
            if (isChecked) {
                CourseGroupAdvancedSetup.this.f50835n.setVisibility(0);
            } else {
                CourseGroupAdvancedSetup.this.f50835n.setVisibility(8);
            }
            if (CourseGroupAdvancedSetup.this.f50836o.getSign_ban() != 1) {
                i11 = 1;
            }
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.m56661X5(jCurrentTimeMillis, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$c */
    public class C14673c implements CompoundButton.OnCheckedChangeListener {
        public C14673c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked && CourseGroupAdvancedSetup.this.f50823b.isChecked()) {
                CourseGroupAdvancedSetup.this.f50823b.setChecked(false);
            }
            CourseGroupAdvancedSetup.this.m56668z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$c0 */
    public class C14674c0 extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50852c;

        /* renamed from: d */
        public final /* synthetic */ long f50853d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14674c0(String funName, View mViewLoading, final int val$status, final long val$time) {
            super(funName, mViewLoading);
            this.f50852c = val$status;
            this.f50853d = val$time;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "swicthUpdateBmodeExtend onSuccess");
            CourseGroupAdvancedSetup.this.f50836o.setSign_ban(this.f50852c);
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setSign_ban(this.f50852c);
            CourseGroupAdvancedSetup.this.f50836o.setSign_ban_startTime(this.f50853d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$d */
    public class C14675d extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50855c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14675d(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50855c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "cbLimitTeacherReply onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setOnlyManagerReply(this.f50855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$d0 */
    public class C14676d0 implements C23499c.e {
        public C14676d0() {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: a */
        public void mo56616a(int month) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: b */
        public void mo56617b(int year) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: c */
        public void mo56618c(int day) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$e */
    public class C14677e extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50858c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14677e(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50858c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "cbLimitStudentReply onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setOnlyStudentsCourseReply(this.f50858c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$e0 */
    public class C14678e0 implements TimePickerView.InterfaceC23491b {
        public C14678e0() {
        }

        @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
        /* renamed from: M */
        public void mo56619M(Date date, View v11) {
            if (date.getTime() < System.currentTimeMillis()) {
                CourseGroupAdvancedSetup courseGroupAdvancedSetup = CourseGroupAdvancedSetup.this;
                C6518a.m23606k(courseGroupAdvancedSetup, courseGroupAdvancedSetup.getString(C8207R.string.pcenter_groupsetting_browseModestartTime)).m23623s();
            } else {
                CourseGroupAdvancedSetup courseGroupAdvancedSetup2 = CourseGroupAdvancedSetup.this;
                courseGroupAdvancedSetup2.m56651F5(date, courseGroupAdvancedSetup2.f50841t);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$f */
    public class C14679f implements TextView.OnEditorActionListener {
        public C14679f() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$f0 */
    public class C14680f0 implements TextView.OnEditorActionListener {
        public C14680f0() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$g */
    public class C14681g implements CompoundButton.OnCheckedChangeListener {
        public C14681g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseGroupAdvancedSetup.this.m56665b6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$g0 */
    public class C14682g0 implements CompoundButton.OnCheckedChangeListener {
        public C14682g0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseGroupAdvancedSetup.this.m56663Z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$h */
    public class C14683h extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50865c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14683h(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50865c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "switchProhibitTopicPasting onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setProhibitTopicPasting(this.f50865c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$h0 */
    public class C14684h0 extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50867c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14684h0(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50867c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "switchAnonymousAddTopic onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setAnonymousAddTopic(this.f50867c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$i */
    public class C14685i implements TextView.OnEditorActionListener {
        public C14685i() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$i0 */
    public class C14686i0 implements TextView.OnEditorActionListener {
        public C14686i0() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$j */
    public class C14687j implements CompoundButton.OnCheckedChangeListener {
        public C14687j() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseGroupAdvancedSetup.this.m56664a6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$j0 */
    public class C14688j0 implements CompoundButton.OnCheckedChangeListener {
        public C14688j0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseGroupAdvancedSetup.this.m56662Y5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$k */
    public class ViewOnClickListenerC14689k implements View.OnClickListener {
        public ViewOnClickListenerC14689k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View pView) {
            NBSActionInstrumentation.onClickEventEnter(pView);
            CourseGroupAdvancedSetup.this.m56627W5(new Date(CourseGroupAdvancedSetup.this.f50836o.getSign_ban_startTime()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$k0 */
    public class C14690k0 extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50874c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14690k0(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50874c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "switchAnonymousAddReply onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setAnonymousAddReply(this.f50874c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$l */
    public class C14691l extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50876c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14691l(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50876c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "switchProhibitReplyPasting onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setProhibitReplyPasting(this.f50876c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$l0 */
    public class C14692l0 implements TextView.OnEditorActionListener {
        public C14692l0() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$m */
    public class C14693m implements TextView.OnEditorActionListener {
        public C14693m() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$n */
    public class C14694n implements CompoundButton.OnCheckedChangeListener {
        public C14694n() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseGroupAdvancedSetup.this.m56625V5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$o */
    public class C14695o extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50881c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14695o(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50881c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "setTopicNeedCheck onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setTopicNeedCheck(this.f50881c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$p */
    public class C14696p implements TextView.OnEditorActionListener {
        public C14696p() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$q */
    public class C14697q implements CompoundButton.OnCheckedChangeListener {
        public C14697q() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseGroupAdvancedSetup.this.m56666c6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$r */
    public class C14698r extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50885c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14698r(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50885c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "switchShowChapterDiscussion onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setShowChapterDiscussion(this.f50885c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$s */
    public class C14699s implements TextView.OnEditorActionListener {
        public C14699s() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$t */
    public class C14700t implements CompoundButton.OnCheckedChangeListener {
        public C14700t() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseGroupAdvancedSetup.this.m56667d6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$u */
    public class C14701u extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50889c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14701u(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50889c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "switchShowReplyByClass onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50836o.setShowReplyByClass(this.f50889c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$v */
    public class C14702v implements CToolbar.InterfaceC8173c {
        public C14702v() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CourseGroupAdvancedSetup.this.f50822a.getLeftAction()) {
                CourseGroupAdvancedSetup.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$w */
    public class C14703w implements TextView.OnEditorActionListener {
        public C14703w() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$x */
    public class C14704x implements CompoundButton.OnCheckedChangeListener {
        public C14704x() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                CourseGroupAdvancedSetup.this.f50834m.setVisibility(0);
            } else {
                CourseGroupAdvancedSetup.this.f50834m.setVisibility(8);
            }
            CourseGroupAdvancedSetup.this.m56633e6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$y */
    public class ViewOnClickListenerC14705y implements View.OnClickListener {
        public ViewOnClickListenerC14705y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, CourseGroupAdvancedSetup.this.f50836o);
            C8107h.m31046a(CourseGroupAdvancedSetup.this, TopicDeleteCauseFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup$z */
    public class C14706z extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f50895c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14706z(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f50895c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.CourseGroupAdvancedSetup.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo56670b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(CourseGroupAdvancedSetup.f50820x, "switchTopicDeleteCause onSuccess");
            CourseGroupAdvancedSetup.this.f50843v = true;
            CourseGroupAdvancedSetup.this.f50837p.setShowDelReason(this.f50895c);
        }
    }

    /* renamed from: E5 */
    private Map m56620E5() {
        Hashtable hashtable = new Hashtable();
        Group group = this.f50836o;
        if (group != null) {
            if (C26117w.m106867s(group.getBbsid())) {
                hashtable.put("circleId", this.f50836o.getId());
            } else {
                hashtable.put("bbsid", this.f50836o.getBbsid());
            }
            hashtable.put("puid", AccountManager.m97946E().m97969F().getPuid());
        }
        return hashtable;
    }

    /* renamed from: G5 */
    public static void m56621G5(Activity context, Bundle data, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) CourseGroupAdvancedSetup.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, requestCode);
    }

    /* renamed from: L5 */
    public static void m56622L5(Intent intent, Params params) {
        intent.putExtra("params", params);
    }

    private void init() {
        this.f50822a.getTitleView().setText("高级设置");
        this.f50822a.setOnActionClickListener(this.f50844w);
    }

    private void initView() {
        this.f50822a = (CToolbar) findViewById(C8207R.id.topBar);
        this.f50839r = findViewById(C8207R.id.viewLoading);
        this.f50825d = (SwitchButton) findViewById(C8207R.id.sw_item_student_post);
        this.f50826e = (SwitchButton) findViewById(C8207R.id.sw_item_student_reply);
        this.f50823b = (CheckBox) findViewById(C8207R.id.cb_teacher);
        this.f50824c = (CheckBox) findViewById(C8207R.id.cb_student);
        this.f50827f = (SwitchButton) findViewById(C8207R.id.sw_limit_student_post_copy);
        this.f50828g = (SwitchButton) findViewById(C8207R.id.sw_limit_student_post_reply);
        this.f50829h = (SwitchButton) findViewById(C8207R.id.sw_limit_student_post_check);
        this.f50830i = (SwitchButton) findViewById(C8207R.id.sw_blank_topic_teacher);
        this.f50831j = (SwitchButton) findViewById(C8207R.id.sw_limit_student_reply_show);
        this.f50832k = (SwitchButton) findViewById(C8207R.id.sw_item_browse_mode);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rlCheckTopic_browseModeTime);
        this.f50835n = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC14689k());
        this.f50841t = (TextView) findViewById(C8207R.id.tv_text_browseMode_time);
        this.f50833l = (SwitchButton) findViewById(C8207R.id.sw_item_delect_reason);
        this.f50834m = (RelativeLayout) findViewById(C8207R.id.item_reason_manager);
    }

    /* renamed from: C5 */
    public final void m56650C5() {
        this.f50823b.setOnCheckedChangeListener(null);
        this.f50824c.setOnCheckedChangeListener(null);
        if (this.f50836o.getOnlyManagerReply() == 1) {
            this.f50823b.setChecked(true);
        } else if (this.f50836o.getOnlyStudentsCourseReply() == 1) {
            this.f50824c.setChecked(true);
        } else {
            this.f50823b.setChecked(false);
            this.f50824c.setChecked(false);
        }
        this.f50823b.setOnEditorActionListener(new C14692l0());
        this.f50823b.setOnCheckedChangeListener(new C14669a());
        this.f50824c.setOnEditorActionListener(new C14671b());
        this.f50824c.setOnCheckedChangeListener(new C14673c());
    }

    /* renamed from: F5 */
    public final void m56651F5(Date date, TextView textView) {
        textView.setText(this.f50840s.format(date));
        m56661X5(date.getTime(), this.f50836o.getSign_ban());
    }

    /* renamed from: H5 */
    public final void m56652H5() {
        this.f50832k.setOnClickListener(null);
        this.f50832k.setOnCheckedChangeListener(null);
        if (this.f50836o.getSign_ban() == 0) {
            this.f50832k.setChecked(false);
            this.f50835n.setVisibility(8);
        } else {
            this.f50832k.setChecked(true);
            this.f50835n.setVisibility(0);
        }
        this.f50832k.setOnEditorActionListener(new C14670a0());
        this.f50832k.setOnCheckedChangeListener(new C14672b0());
        this.f50841t.setText(this.f50840s.format(Long.valueOf(this.f50836o.getSign_ban_startTime())));
    }

    /* renamed from: I5 */
    public final void m56653I5() {
        this.f50829h.setOnCheckedChangeListener(null);
        this.f50829h.setChecked(this.f50836o.getTopicNeedCheck() == 1);
        this.f50829h.setOnEditorActionListener(new C14693m());
        this.f50829h.setOnCheckedChangeListener(new C14694n());
    }

    /* renamed from: J5 */
    public final void m56654J5() {
        this.f50827f.setOnCheckedChangeListener(null);
        if (this.f50836o.getProhibitTopicPasting() == 0) {
            this.f50827f.setChecked(false);
        } else {
            this.f50827f.setChecked(true);
        }
        this.f50827f.setOnEditorActionListener(new C14679f());
        this.f50827f.setOnCheckedChangeListener(new C14681g());
    }

    /* renamed from: K5 */
    public final void m56655K5() {
        this.f50828g.setOnCheckedChangeListener(null);
        if (this.f50836o.getProhibitReplyPasting() == 0) {
            this.f50828g.setChecked(false);
        } else {
            this.f50828g.setChecked(true);
        }
        this.f50828g.setOnEditorActionListener(new C14685i());
        this.f50828g.setOnCheckedChangeListener(new C14687j());
    }

    /* renamed from: O5 */
    public final void m56656O5() {
        this.f50830i.setOnCheckedChangeListener(null);
        if (this.f50836o.getShowChapterDiscussion() == 1) {
            this.f50830i.setChecked(false);
        } else {
            this.f50830i.setChecked(true);
        }
        this.f50830i.setOnEditorActionListener(new C14696p());
        this.f50830i.setOnCheckedChangeListener(new C14697q());
    }

    /* renamed from: P5 */
    public final void m56657P5() {
        this.f50831j.setOnCheckedChangeListener(null);
        if (this.f50836o.getShowReplyByClass() == 0) {
            this.f50831j.setChecked(false);
        } else {
            this.f50831j.setChecked(true);
        }
        this.f50831j.setOnEditorActionListener(new C14699s());
        this.f50831j.setOnCheckedChangeListener(new C14700t());
    }

    /* renamed from: R5 */
    public final void m56658R5() {
        this.f50825d.setOnCheckedChangeListener(null);
        if (this.f50836o.getAnonymousAddTopic() == 0) {
            this.f50825d.setChecked(false);
        } else {
            this.f50825d.setChecked(true);
        }
        this.f50825d.setOnEditorActionListener(new C14680f0());
        this.f50825d.setOnCheckedChangeListener(new C14682g0());
    }

    /* renamed from: T5 */
    public final void m56659T5() {
        this.f50826e.setOnCheckedChangeListener(null);
        if (this.f50836o.getAnonymousAddReply() == 0) {
            this.f50826e.setChecked(false);
        } else {
            this.f50826e.setChecked(true);
        }
        this.f50826e.setOnEditorActionListener(new C14686i0());
        this.f50826e.setOnCheckedChangeListener(new C14688j0());
    }

    /* renamed from: U5 */
    public final void m56660U5() {
        GroupAuth groupAuth = this.f50837p;
        if (groupAuth == null || groupAuth.getShowDelReason() != 0) {
            this.f50833l.setChecked(true);
            this.f50834m.setVisibility(0);
        } else {
            this.f50833l.setChecked(false);
            this.f50834m.setVisibility(8);
        }
        this.f50833l.setOnEditorActionListener(new C14703w());
        this.f50833l.setOnCheckedChangeListener(new C14704x());
        this.f50834m.setOnClickListener(new ViewOnClickListenerC14705y());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f50843v) {
            super.onBackPressed();
            return;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f50836o);
        intent.putExtra("data", bundle);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V5 */
    public void m56625V5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "setTopicNeedCheck");
        Group group = this.f50836o;
        if (group != null && this.f50838q != null) {
            if (group.getTopicNeedCheck() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("topicNeedCheck", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14695o("setTopicNeedCheck", this.f50839r, i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W5 */
    public void m56627W5(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date());
        TimePickerView timePickerViewM94380M = new TimePickerView.C23490a(this, new C14678e0()).m94382O(true).m94397d0(calendar2, null).m94389V(calendar).m94383P(false).m94384Q(false).m94381N(17).m94407n0(getResources().getString(C8207R.string.pcenter_groupsetting_browseMode_time)).m94405l0(getResources().getColor(C8207R.color.color_333333)).m94408o0(TimePickerView.Type.YEAR_MONTH_DAY_HOUR_MIN).m94386S(getResources().getColor(C8207R.color.chaoxing_blue)).m94400g0(getResources().getColor(C8207R.color.chaoxing_blue)).m94395b0(new C14676d0()).m94380M();
        this.f50842u = timePickerViewM94380M;
        timePickerViewM94380M.m94443t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e6 */
    public void m56633e6() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "switchTopicDeleteCause");
        if (this.f50836o != null && this.f50838q != null) {
            if (this.f50837p.getShowDelReason() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("showDelReason", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14706z("switchTopicDeleteCause", this.f50839r, i11));
        }
    }

    private void initData() {
        m56660U5();
        m56652H5();
        m56658R5();
        m56659T5();
        m56653I5();
        m56650C5();
        m56657P5();
        m56654J5();
        m56655K5();
        m56656O5();
    }

    /* renamed from: A5 */
    public final void m56649A5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "cbLimitTeacherReply");
        Group group = this.f50836o;
        if (group != null && this.f50838q != null) {
            if (group.getOnlyManagerReply() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("onlyManagerReply", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14675d("cbLimitTeacherReply", this.f50839r, i11));
        }
    }

    /* renamed from: X5 */
    public final void m56661X5(long time, int status) {
        C6335d.m22919d().m23008u().mo22909i(f50820x, "swicthUpdateBmodeExtend");
        Map<String, Object> mapM56620E5 = m56620E5();
        mapM56620E5.put("sign_ban", String.valueOf(status));
        mapM56620E5.put("sign_ban_startTime", String.valueOf(time));
        this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14674c0("switchAdminBanShareVisible", this.f50839r, status, time));
    }

    /* renamed from: Y5 */
    public final void m56662Y5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "switchAnonymousAddReply");
        Group group = this.f50836o;
        if (group != null && this.f50838q != null) {
            if (group.getAnonymousAddReply() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("anonymousAddReply", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14690k0("switchAnonymousAddReply", this.f50839r, i11));
        }
    }

    /* renamed from: Z5 */
    public final void m56663Z5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "switchAnonymousAddTopic");
        Group group = this.f50836o;
        if (group != null && this.f50838q != null) {
            if (group.getAnonymousAddTopic() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("anonymousAddTopic", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14684h0("switchAnonymousAddTopic", this.f50839r, i11));
        }
    }

    /* renamed from: a6 */
    public final void m56664a6() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "switchProhibitReplyPasting");
        Group group = this.f50836o;
        if (group != null && this.f50838q != null) {
            if (group.getProhibitReplyPasting() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("prohibitReplyPasting", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14691l("switchProhibitReplyPasting", this.f50839r, i11));
        }
    }

    /* renamed from: b6 */
    public final void m56665b6() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "switchProhibitTopicPasting");
        Group group = this.f50836o;
        if (group != null && this.f50838q != null) {
            if (group.getProhibitTopicPasting() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("prohibitTopicPasting", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14683h("switchProhibitTopicPasting", this.f50839r, i11));
        }
    }

    /* renamed from: c6 */
    public final void m56666c6() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "switchShowChapterDiscussion");
        Group group = this.f50836o;
        if (group != null && this.f50838q != null) {
            if (group.getShowChapterDiscussion() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("showChapterDiscussion", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14698r("switchShowChapterDiscussion", this.f50839r, i11));
        }
    }

    /* renamed from: d6 */
    public final void m56667d6() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "switchShowReplyByClass");
        Group group = this.f50836o;
        if (group != null && this.f50838q != null) {
            if (group.getShowReplyByClass() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("showReplyByClass", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14701u("switchShowReplyByClass", this.f50839r, i11));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_advanced_setup);
        initView();
        this.f50838q = (GroupViewModel) new ViewModelProvider(this).get(GroupViewModel.class);
        init();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            Group group = (Group) extras.getParcelable("group");
            this.f50836o = group;
            if (group.getGroupAuth() == null) {
                this.f50836o.setGroupAuth(new GroupAuth());
            }
            this.f50837p = this.f50836o.getGroupAuth();
        }
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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

    /* renamed from: z5 */
    public final void m56668z5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f50820x, "cbLimitStudentReply");
        Group group = this.f50836o;
        if (group != null && this.f50838q != null) {
            if (group.getOnlyStudentsCourseReply() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM56620E5 = m56620E5();
            mapM56620E5.put("onlyStudentsCourseReply", String.valueOf(i11));
            this.f50838q.m52153f(mapM56620E5, this.f50836o.getBbsid()).observe(this, new C14677e("cbLimitStudentReply", this.f50839r, i11));
        }
    }
}
