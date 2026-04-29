package com.chaoxing.reserveseat.p265ui;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.reserveseat.C23985R;
import com.google.android.material.timepicker.TimeModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import p633hq.ViewOnClickListenerC33682a;
import p691jq.InterfaceC35179a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reserveseat.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24018b {

    /* renamed from: a */
    public List<String> f90536a = new ArrayList();

    /* renamed from: b */
    public List<ArrayList<String>> f90537b = new ArrayList();

    /* renamed from: c */
    public List<ArrayList<ArrayList<String>>> f90538c = new ArrayList();

    /* renamed from: d */
    public ViewOnClickListenerC33682a f90539d;

    /* renamed from: e */
    public Activity f90540e;

    /* renamed from: f */
    public int f90541f;

    /* renamed from: g */
    public int f90542g;

    /* renamed from: h */
    public int f90543h;

    /* renamed from: i */
    public c f90544i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.b$a */
    public class a implements InterfaceC35179a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reserveseat.ui.b$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC42173a implements View.OnClickListener {
            public ViewOnClickListenerC42173a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws NumberFormatException, ParseException {
                NBSActionInstrumentation.onClickEventEnter(view);
                C24018b.this.f90539d.m136229y();
                C24018b.this.m97930c();
                C24018b.this.f90539d.m94428d();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reserveseat.ui.b$a$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                C24018b.this.f90539d.m94428d();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public a() {
        }

        @Override // p691jq.InterfaceC35179a
        /* renamed from: a */
        public void mo97835a(View view) {
            TextView textView = (TextView) view.findViewById(C23985R.id.tvOk);
            TextView textView2 = (TextView) view.findViewById(C23985R.id.tvCancel);
            textView.setOnClickListener(new ViewOnClickListenerC42173a());
            textView2.setOnClickListener(new b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.b$b */
    public class b implements ViewOnClickListenerC33682a.b {
        public b() {
        }

        @Override // p633hq.ViewOnClickListenerC33682a.b
        /* renamed from: a */
        public void mo80376a(int i11, int i12, int i13, View view) {
            C24018b c24018b = C24018b.this;
            c24018b.f90541f = i11;
            c24018b.f90542g = i12;
            c24018b.f90543h = i13;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.b$c */
    public interface c {
        /* renamed from: a */
        void mo97834a(String str, long j11, long j12);
    }

    /* renamed from: c */
    public final void m97930c() throws NumberFormatException, ParseException {
        try {
            String str = this.f90536a.get(this.f90541f);
            String strSubstring = this.f90537b.get(this.f90541f).get(this.f90542g);
            String strSubstring2 = this.f90538c.get(this.f90541f).get(this.f90542g).get(this.f90543h);
            String str2 = str + " " + strSubstring + Constants.ACCEPT_TIME_SEPARATOR_SERVER + strSubstring2;
            if (strSubstring.contains(Constants.COLON_SEPARATOR)) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf(Constants.COLON_SEPARATOR));
            }
            if (strSubstring2.contains(Constants.COLON_SEPARATOR)) {
                strSubstring2 = strSubstring2.substring(0, strSubstring2.indexOf(Constants.COLON_SEPARATOR));
            }
            int i11 = Integer.parseInt(strSubstring);
            int i12 = Integer.parseInt(strSubstring2);
            if (i11 > i12) {
                C6518a.m23606k(this.f90540e, "开始时间要小于结束时间").m23623s();
                return;
            }
            Date date = new SimpleDateFormat("MM月dd日").parse(str);
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            int i13 = calendar.get(1);
            int i14 = calendar2.get(1);
            calendar.setTime(date);
            calendar2.setTime(date);
            calendar.set(1, i13);
            calendar2.set(1, i14);
            calendar.set(11, i11);
            calendar2.set(11, i12);
            long timeInMillis = calendar.getTimeInMillis();
            long timeInMillis2 = calendar2.getTimeInMillis();
            c cVar = this.f90544i;
            if (cVar != null) {
                cVar.mo97834a(str2, timeInMillis, timeInMillis2);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public final ArrayList<String> m97931d() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i11 = 10; i11 < 23; i11++) {
            arrayList.add(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i11)) + ":00");
        }
        return arrayList;
    }

    /* renamed from: g */
    public void m97934g(c cVar) {
        this.f90544i = cVar;
    }

    public C24018b(Activity activity) {
        this.f90540e = activity;
        m97932e();
    }

    /* renamed from: e */
    public final void m97932e() {
        int i11;
        Calendar calendar = Calendar.getInstance();
        int i12 = calendar.get(11);
        if (i12 > 20) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        ArrayList<String> arrayListM97931d = m97931d();
        int i13 = i11;
        while (true) {
            int i14 = 9;
            if (i13 >= i11 + 3) {
                break;
            }
            calendar.add(5, i13);
            this.f90536a.add(new SimpleDateFormat("MM月dd日").format(calendar.getTime()));
            ArrayList<String> arrayList = new ArrayList<>();
            if (i12 >= 9 && i13 <= 0) {
                i14 = i12 + 1;
            }
            ArrayList<ArrayList<String>> arrayList2 = new ArrayList<>();
            while (i14 < 22) {
                arrayList.add(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i14)) + ":00");
                arrayList2.add(arrayListM97931d);
                i14++;
            }
            this.f90537b.add(arrayList);
            this.f90538c.add(arrayList2);
            i13++;
        }
        if (i12 >= 9 && i12 <= 20) {
            for (int i15 = 0; i15 < arrayListM97931d.size(); i15++) {
                if (((i12 + 1) + ":00").equals(arrayListM97931d.get(i15))) {
                    this.f90543h = i15 + 1;
                    return;
                }
            }
            return;
        }
        this.f90543h = 0;
    }

    /* renamed from: f */
    public final boolean m97933f() {
        Calendar calendar = Calendar.getInstance();
        String str = new SimpleDateFormat("MM月dd日").format(calendar.getTime());
        int i11 = calendar.get(11);
        if (!this.f90537b.isEmpty()) {
            if (!this.f90537b.isEmpty() && this.f90536a.get(0).equals(str)) {
                if (this.f90537b.get(0).get(0).equals(i11 + "")) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public void m97935h() {
        if (m97933f()) {
            m97932e();
        }
        ViewOnClickListenerC33682a viewOnClickListenerC33682aM136265I = new ViewOnClickListenerC33682a.a(this.f90540e, new b()).m136276T(C23985R.layout.quick_seat_pickerview, new a()).m136267K(true).m136265I();
        this.f90539d = viewOnClickListenerC33682aM136265I;
        viewOnClickListenerC33682aM136265I.m136223C(this.f90536a, this.f90537b, this.f90538c);
        this.f90539d.m136226F(this.f90541f, this.f90542g, this.f90543h);
        this.f90539d.m94443t();
    }
}
