package com.chaoxing.mobile.fanya.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import iq.C34949a;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.DateTimeConstants;
import p691jq.InterfaceC35181c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.view.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13269b {

    /* renamed from: m */
    public static final String f45537m = "0分钟";

    /* renamed from: a */
    public final Context f45538a;

    /* renamed from: b */
    public com.chaoxing.pickerview.lib.WheelView f45539b;

    /* renamed from: c */
    public com.chaoxing.pickerview.lib.WheelView f45540c;

    /* renamed from: d */
    public com.chaoxing.pickerview.lib.WheelView f45541d;

    /* renamed from: e */
    public Dialog f45542e;

    /* renamed from: i */
    public View f45546i;

    /* renamed from: j */
    public View f45547j;

    /* renamed from: l */
    public g f45549l;

    /* renamed from: f */
    public List<String> f45543f = new ArrayList();

    /* renamed from: g */
    public List<String> f45544g = new ArrayList();

    /* renamed from: h */
    public List<String> f45545h = new ArrayList();

    /* renamed from: k */
    public int f45548k = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.b$a */
    public class a implements DialogInterface.OnDismissListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (C13269b.this.f45549l != null) {
                C13269b.this.f45549l.onDismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C13269b.this.m51023k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.b$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13269b.this.f45549l != null) {
                int currentItem = C13269b.this.f45539b.getCurrentItem();
                int currentItem2 = C13269b.this.f45540c.getCurrentItem();
                int currentItem3 = C13269b.this.f45541d.getCurrentItem();
                int i11 = 0;
                if (!C26117w.m106852d((String) C13269b.this.f45545h.get(0), C13269b.f45537m)) {
                    currentItem3++;
                }
                if (currentItem == 0) {
                    currentItem2 = 0;
                } else {
                    i11 = currentItem3;
                }
                C13269b.this.f45549l.mo50733a(currentItem, currentItem2, i11);
            }
            C13269b.this.m51023k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.b$d */
    public class d implements InterfaceC35181c {
        public d() {
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            if (index == 0) {
                C13269b.this.f45546i.setVisibility(0);
                C13269b.this.f45540c.setVisibility(8);
                C13269b.this.f45547j.setVisibility(0);
                C13269b.this.f45541d.setVisibility(8);
                return;
            }
            if (index == 1) {
                if (C13269b.this.f45540c.getCurrentItem() == 0 && C26117w.m106852d((String) C13269b.this.f45545h.get(0), C13269b.f45537m)) {
                    C13269b.this.f45545h.remove(0);
                    C13269b c13269b = C13269b.this;
                    c13269b.m51028p(c13269b.f45541d, C13269b.this.f45545h);
                    if (C13269b.this.f45548k == 0) {
                        C13269b.this.f45541d.setCurrentItem(0);
                    } else {
                        C13269b.this.f45541d.setCurrentItem(C13269b.this.f45548k - 1);
                    }
                }
            } else if (!C26117w.m106852d((String) C13269b.this.f45545h.get(0), C13269b.f45537m)) {
                C13269b.this.f45545h.add(0, C13269b.f45537m);
                C13269b c13269b2 = C13269b.this;
                c13269b2.m51028p(c13269b2.f45541d, C13269b.this.f45545h);
                C13269b.this.f45541d.setCurrentItem(C13269b.this.f45548k);
            }
            C13269b.this.f45546i.setVisibility(8);
            C13269b.this.f45540c.setVisibility(0);
            C13269b.this.f45547j.setVisibility(8);
            C13269b.this.f45541d.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.b$e */
    public class e implements InterfaceC35181c {
        public e() {
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            if (index != 0) {
                if (C26117w.m106852d((String) C13269b.this.f45545h.get(0), C13269b.f45537m)) {
                    return;
                }
                C13269b.this.f45545h.add(0, C13269b.f45537m);
                C13269b c13269b = C13269b.this;
                c13269b.m51028p(c13269b.f45541d, C13269b.this.f45545h);
                C13269b.this.f45541d.setCurrentItem(C13269b.this.f45548k);
                return;
            }
            if (C13269b.this.f45539b.getCurrentItem() == 1 && C26117w.m106852d((String) C13269b.this.f45545h.get(0), C13269b.f45537m)) {
                C13269b.this.f45545h.remove(0);
                C13269b c13269b2 = C13269b.this;
                c13269b2.m51028p(c13269b2.f45541d, C13269b.this.f45545h);
                if (C13269b.this.f45548k == 0) {
                    C13269b.this.f45541d.setCurrentItem(C13269b.this.f45548k);
                } else {
                    C13269b.this.f45541d.setCurrentItem(C13269b.this.f45548k - 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.b$f */
    public class f implements InterfaceC35181c {
        public f() {
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            C13269b.this.f45548k = index;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.b$g */
    public interface g {
        /* renamed from: a */
        void mo50733a(int day, int hour, int mins);

        void onDismiss();
    }

    /* renamed from: k */
    public void m51023k() {
        Dialog dialog = this.f45542e;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: l */
    public final void m51024l() {
        View viewInflate = LayoutInflater.from(this.f45538a).inflate(C8207R.layout.dialog_topic_discussion_time_setting, (ViewGroup) null);
        Dialog dialog = new Dialog(this.f45538a, C8207R.style.NoBoundDialog);
        this.f45542e = dialog;
        Window window = dialog.getWindow();
        this.f45542e.setContentView(viewInflate);
        this.f45542e.setCanceledOnTouchOutside(true);
        this.f45542e.setOnDismissListener(new a());
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        viewInflate.findViewById(C8207R.id.btnCancle).setOnClickListener(new b());
        this.f45539b = (com.chaoxing.pickerview.lib.WheelView) viewInflate.findViewById(C8207R.id.wvDay);
        this.f45540c = (com.chaoxing.pickerview.lib.WheelView) viewInflate.findViewById(C8207R.id.wvHour);
        this.f45541d = (com.chaoxing.pickerview.lib.WheelView) viewInflate.findViewById(C8207R.id.wvMin);
        this.f45546i = viewInflate.findViewById(C8207R.id.tvHourCoverView);
        this.f45547j = viewInflate.findViewById(C8207R.id.tvMinCoverView);
        viewInflate.findViewById(C8207R.id.btnSure).setOnClickListener(new c());
        this.f45539b.setOnItemSelectedListener(new d());
        this.f45540c.setOnItemSelectedListener(new e());
        this.f45541d.setOnItemSelectedListener(new f());
    }

    /* renamed from: m */
    public final void m51025m() {
        this.f45543f.add(C6759c.m24571b(C8207R.string.stop_by_self));
        for (int i11 = 0; i11 <= 30; i11++) {
            this.f45543f.add(i11 + C6759c.m24571b(C8207R.string.persioninfo_userflower_day));
        }
        for (int i12 = 0; i12 < 24; i12++) {
            this.f45544g.add(i12 + C6759c.m24571b(C8207R.string.persioninfo_userflower_hour));
        }
        for (int i13 = 0; i13 < 60; i13++) {
            this.f45545h.add(i13 + C6759c.m24571b(C8207R.string.persioninfo_userflower_min));
        }
        m51028p(this.f45539b, this.f45543f);
        m51028p(this.f45540c, this.f45544g);
        m51028p(this.f45541d, this.f45545h);
    }

    /* renamed from: n */
    public void m51026n(g onChangeTimeListener) {
        this.f45549l = onChangeTimeListener;
    }

    /* renamed from: o */
    public void m51027o(long time) {
        long j11 = 0;
        if (time < 0) {
            this.f45539b.setCurrentItem(0);
            this.f45546i.setVisibility(0);
            this.f45540c.setVisibility(8);
            this.f45540c.setCurrentItem(0);
            this.f45547j.setVisibility(0);
            this.f45541d.setVisibility(8);
            this.f45541d.setCurrentItem(0);
            return;
        }
        long j12 = DateTimeConstants.MILLIS_PER_DAY;
        long j13 = time >= j12 ? time / j12 : 0L;
        long j14 = j13 > 0 ? 1 + j13 : 1L;
        long j15 = time % j12;
        long j16 = DateTimeConstants.MILLIS_PER_HOUR;
        long j17 = j15 >= j16 ? j15 / j16 : 0L;
        long j18 = j15 % j16;
        long j19 = 60000;
        if (j18 >= j19) {
            j11 = j18 / j19;
            this.f45548k = (int) j11;
        }
        this.f45541d.setCurrentItem((int) j11);
        this.f45539b.setCurrentItem((int) j14);
        this.f45540c.setCurrentItem((int) j17);
    }

    /* renamed from: p */
    public final void m51028p(com.chaoxing.pickerview.lib.WheelView wheelView, List<String> datas) {
        if (wheelView == null || datas == null || datas.isEmpty()) {
            return;
        }
        wheelView.setAdapter(new C34949a(datas, datas.size()));
        wheelView.setCyclic(false);
        wheelView.setGravity(17);
        wheelView.setTextColorOut(Color.parseColor(WheelView.f45510x));
        wheelView.setTextColorCenter(Color.parseColor("#0099ff"));
        wheelView.setTextSize(20.0f);
        wheelView.setDividerColor(Color.parseColor("#FFFFFFFF"));
    }

    /* renamed from: q */
    public void m51029q() {
        Dialog dialog = this.f45542e;
        if (dialog != null) {
            dialog.show();
        }
    }

    public C13269b(@NonNull Context context) {
        this.f45538a = context;
        m51024l();
        m51025m();
    }
}
