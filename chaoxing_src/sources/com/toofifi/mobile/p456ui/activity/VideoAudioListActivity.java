package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import c30.C3091b;
import c30.C3102m;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.BaseActivity;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.component.net.C30539l;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.component.view.sticky.StickyListView;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30689e;
import com.toofifi.mobile.utils.C30690f;
import com.toofifi.mobile.utils.C30692h;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;
import t20.C40131b;
import t20.C40137h;
import t20.C40141l;
import t20.C40142m;
import u20.C40423c;
import u20.C40425e;
import u20.C40428h;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoAudioListActivity extends BaseActivity implements C3102m.a, C3091b.a, View.OnClickListener {

    /* renamed from: X */
    public static final String f117208X = "VideoAudioListActivity";

    /* renamed from: Y */
    public static String[] f117209Y = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: G */
    public C3102m f117216G;

    /* renamed from: H */
    public C3102m f117217H;

    /* renamed from: I */
    public C3091b f117218I;

    /* renamed from: J */
    public String f117219J;

    /* renamed from: K */
    public SimpleDateFormat f117220K;

    /* renamed from: L */
    public int f117221L;

    /* renamed from: M */
    public int f117222M;

    /* renamed from: N */
    public C30689e f117223N;

    /* renamed from: W */
    public boolean f117232W;

    /* renamed from: o */
    public ImageView f117233o;

    /* renamed from: p */
    public TextView f117234p;

    /* renamed from: q */
    public TextView f117235q;

    /* renamed from: r */
    public ImageView f117236r;

    /* renamed from: s */
    public TextView f117237s;

    /* renamed from: t */
    public LinearLayout f117238t;

    /* renamed from: u */
    public TextView f117239u;

    /* renamed from: v */
    public LinearLayout f117240v;

    /* renamed from: w */
    public TextView f117241w;

    /* renamed from: x */
    public StickyListView f117242x;

    /* renamed from: y */
    public StickyListView f117243y;

    /* renamed from: z */
    public StickyListView f117244z;

    /* renamed from: A */
    public List<C40142m> f117210A = new ArrayList();

    /* renamed from: B */
    public List<C40142m> f117211B = new ArrayList();

    /* renamed from: C */
    public List<C40131b> f117212C = new ArrayList();

    /* renamed from: D */
    public LinkedHashMap<String, C40137h> f117213D = new LinkedHashMap<>();

    /* renamed from: E */
    public LinkedHashMap<String, C40137h> f117214E = new LinkedHashMap<>();

    /* renamed from: F */
    public LinkedHashMap<String, String> f117215F = new LinkedHashMap<>();

    /* renamed from: O */
    public int f117224O = 0;

    /* renamed from: P */
    public Handler f117225P = null;

    /* renamed from: Q */
    public long f117226Q = 0;

    /* renamed from: R */
    public long f117227R = 0;

    /* renamed from: S */
    public long f117228S = 0;

    /* renamed from: T */
    public long f117229T = 0;

    /* renamed from: U */
    public long f117230U = 0;

    /* renamed from: V */
    public long f117231V = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.VideoAudioListActivity$a */
    public class C30640a implements Comparator<C40131b> {
        @Override // java.util.Comparator
        public int compare(C40131b c40131b, C40131b c40131b2) {
            C40131b c40131b3 = c40131b;
            C40131b c40131b4 = c40131b2;
            if (c40131b3.f146242b.equals("@") || c40131b4.f146242b.equals("#")) {
                return -1;
            }
            if (c40131b3.f146242b.equals("#") || c40131b4.f146242b.equals("@")) {
                return 1;
            }
            return c40131b3.f146242b.compareTo(c40131b4.f146242b);
        }

        public C30640a(VideoAudioListActivity videoAudioListActivity) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.VideoAudioListActivity$b */
    public class RunnableC30641b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30641b() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            VideoAudioListActivity.this.f117224O = C40428h.m164320e();
            C30685a.m124438h("after f_permission=" + VideoAudioListActivity.this.f117224O, new Object[0]);
            VideoAudioListActivity videoAudioListActivity = VideoAudioListActivity.this;
            if (videoAudioListActivity.f117224O == 0) {
                videoAudioListActivity.m124380A5();
            } else {
                C30496d.m123640d().m123646g(4110);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: I5 */
    private boolean m124383I5() {
        if (!this.f117232W) {
            this.f117242x.setVisibility(8);
            this.f117243y.setVisibility(8);
            this.f117244z.setVisibility(8);
            this.f117238t.setVisibility(0);
            this.f117239u.setVisibility(0);
            this.f117240v.setVisibility(8);
            return false;
        }
        if (this.f117222M == C30454R.string.media_video && this.f117213D.get(this.f117219J).f146295f == 0) {
            this.f117242x.setVisibility(8);
            this.f117243y.setVisibility(8);
            this.f117244z.setVisibility(8);
            this.f117238t.setVisibility(0);
            this.f117239u.setVisibility(8);
            this.f117240v.setVisibility(0);
            this.f117241w.setText(C30454R.string.media_novideo);
            return false;
        }
        if (this.f117222M != C30454R.string.media_audio || this.f117214E.get(this.f117219J).f146295f != 0) {
            this.f117238t.setVisibility(8);
            return true;
        }
        this.f117242x.setVisibility(8);
        this.f117243y.setVisibility(8);
        this.f117244z.setVisibility(8);
        this.f117238t.setVisibility(0);
        this.f117239u.setVisibility(8);
        this.f117240v.setVisibility(0);
        this.f117241w.setText(C30454R.string.media_noaudio);
        return false;
    }

    /* renamed from: K5 */
    private void m124384K5() {
        startActivity(new Intent(this, (Class<?>) PlayVideoActivity.class));
    }

    /* renamed from: E5 */
    public final void m124385E5(int i11, String str) {
        if (i11 == UdpService.EnumMovieType.video.value) {
            m123587t5();
            ApplicationC0064a.m247b().f216a.m123774U0(C40428h.f147602n, str);
        } else if (i11 == UdpService.EnumMovieType.music.value) {
            m123587t5();
            ApplicationC0064a.m247b().f216a.m123753I0(C40428h.f147602n, str);
        }
    }

    /* renamed from: J5 */
    public void m124388J5() {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivityForResult(intent, 1001);
    }

    /* renamed from: L5 */
    public void m124389L5() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            C30685a.m124438h("We don't have permission so prompt the user", new Object[0]);
            this.f117232W = false;
            ActivityCompat.requestPermissions(this, f117209Y, 1);
            return;
        }
        C30685a.m124438h("We have permission so try again", new Object[0]);
        this.f117232W = true;
        int i11 = this.f117222M;
        if (i11 == C30454R.string.media_video) {
            C30692h.m124491j(this, this.f117213D);
        } else if (i11 == C30454R.string.media_audio) {
            C30692h.m124488g(this, this.f117214E);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m124380A5() throws IOException {
        if (AppStatusManager.m123665i() || AppStatusManager.m123664h()) {
            ApplicationC0064a.m247b().f216a.m123807q1();
            ApplicationC0064a.m247b().f216a.m123801n1();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f117231V = jCurrentTimeMillis;
        if (jCurrentTimeMillis - this.f117230U >= 1000) {
            this.f117230U = jCurrentTimeMillis;
            C40141l c40141l = C40428h.f147603o;
            String str = c40141l.f146330c;
            int i11 = c40141l.f146335h;
            String str2 = c40141l.f146329b;
            boolean zM123863e = C30539l.m123859a().m123863e(str);
            if (!zM123863e) {
                C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
                return;
            }
            C30685a.m124438h("serverStartedSuccess=" + zM123863e, new Object[0]);
            if (C40428h.m164331p() > 0) {
                DeviceInfo deviceInfoM164321f = C40428h.m164321f(C40428h.f147602n);
                if (deviceInfoM164321f != null) {
                    if (C40428h.m164329n(deviceInfoM164321f)) {
                        m124385E5(i11, str2);
                        return;
                    } else {
                        if (deviceInfoM164321f.isUsePinCode == 1) {
                            C30496d.m123640d().m123652m(4105, 1);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            m123591x5(C30454R.string.device_unsearched);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0194  */
    /* renamed from: C5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m124381C5(int i11) {
        StickyListView stickyListView;
        ListAdapter listAdapter;
        String upperCase;
        String string;
        int i12;
        C40142m c40142m;
        int i13;
        int i14;
        if (m124383I5()) {
            if (i11 == 0) {
                this.f117242x.setVisibility(0);
                this.f117243y.setVisibility(8);
                this.f117244z.setVisibility(8);
                if (this.f117216G == null) {
                    this.f117215F.clear();
                    int i15 = this.f117213D.get(this.f117219J).f146295f;
                    C40142m c40142m2 = null;
                    int i16 = 0;
                    for (int i17 = 0; i17 < i15; i17++) {
                        C40137h.c cVar = this.f117213D.get(this.f117219J).f146293d.get(i17);
                        String string2 = this.f117220K.format(Long.valueOf(cVar.f146311e));
                        String str = this.f117220K.format(Long.valueOf(System.currentTimeMillis()));
                        String str2 = this.f117220K.format(Long.valueOf(System.currentTimeMillis() - 86400000));
                        if (string2.equals(str)) {
                            i13 = C30454R.string.data_format_today;
                        } else {
                            if (string2.equals(str2)) {
                                i13 = C30454R.string.data_format_yestoday;
                            }
                            if (!this.f117215F.containsKey(string2)) {
                                this.f117215F.put(string2, string2);
                                this.f117210A.add(new C40142m(1, string2));
                                i16 = 0;
                            }
                            i14 = i16 % 2;
                            if (i14 != 0) {
                                i16++;
                                c40142m2 = new C40142m(0, null);
                                c40142m2.m163125a(cVar, cVar.f146310d, i16);
                                this.f117210A.add(c40142m2);
                            } else if (i14 == 1) {
                                i16++;
                                c40142m2.m163125a(cVar, cVar.f146310d, i16);
                            }
                        }
                        string2 = getText(i13).toString();
                        if (!this.f117215F.containsKey(string2)) {
                        }
                        i14 = i16 % 2;
                        if (i14 != 0) {
                        }
                    }
                    C3102m c3102m = new C3102m(this, this.f117210A, C30454R.layout.item_video_chart);
                    this.f117216G = c3102m;
                    c3102m.m5032c(0);
                    this.f117216G.m5033d(this);
                    stickyListView = this.f117242x;
                    listAdapter = this.f117216G;
                } else {
                    return;
                }
            } else if (i11 == 1) {
                this.f117242x.setVisibility(8);
                this.f117243y.setVisibility(0);
                this.f117244z.setVisibility(8);
                if (this.f117217H == null) {
                    this.f117215F.clear();
                    int i18 = this.f117213D.get(this.f117219J).f146295f;
                    for (int i19 = 0; i19 < i18; i19++) {
                        C40137h.c cVar2 = this.f117213D.get(this.f117219J).f146293d.get(i19);
                        String str3 = this.f117220K.format(Long.valueOf(cVar2.f146311e));
                        String str4 = this.f117220K.format(Long.valueOf(System.currentTimeMillis()));
                        String str5 = this.f117220K.format(Long.valueOf(System.currentTimeMillis() - 86400000));
                        if (str3.equals(str4)) {
                            i12 = C30454R.string.data_format_today;
                        } else if (str3.equals(str5)) {
                            i12 = C30454R.string.data_format_yestoday;
                        } else {
                            string = str3;
                            if (!this.f117215F.containsKey(string)) {
                                this.f117215F.put(string, string);
                                this.f117211B.add(new C40142m(1, string));
                            }
                            if (i19 != i18 - 1) {
                                c40142m = new C40142m(0, null);
                            } else {
                                if (str3.equals(this.f117220K.format(Long.valueOf(this.f117213D.get(this.f117219J).f146293d.get(i19 + 1).f146311e)))) {
                                    c40142m = new C40142m(0, null);
                                    c40142m.m163125a(cVar2, cVar2.f146310d, 0);
                                    this.f117211B.add(c40142m);
                                } else {
                                    c40142m = new C40142m(0, null);
                                }
                            }
                            c40142m.m163125a(cVar2, cVar2.f146310d, 1);
                            this.f117211B.add(c40142m);
                        }
                        string = getText(i12).toString();
                        if (!this.f117215F.containsKey(string)) {
                        }
                        if (i19 != i18 - 1) {
                        }
                        c40142m.m163125a(cVar2, cVar2.f146310d, 1);
                        this.f117211B.add(c40142m);
                    }
                    C3102m c3102m2 = new C3102m(this, this.f117211B, C30454R.layout.item_video_list);
                    this.f117217H = c3102m2;
                    c3102m2.m5032c(1);
                    this.f117217H.m5033d(this);
                    stickyListView = this.f117243y;
                    listAdapter = this.f117217H;
                } else {
                    return;
                }
            } else if (i11 == 2) {
                this.f117242x.setVisibility(8);
                this.f117243y.setVisibility(8);
                this.f117244z.setVisibility(0);
                if (this.f117218I == null) {
                    this.f117215F.clear();
                    int i21 = this.f117214E.get(this.f117219J).f146295f;
                    for (int i22 = 0; i22 < i21; i22++) {
                        C40137h.a aVar = this.f117214E.get(this.f117219J).f146294e.get(i22);
                        String upperCase2 = this.f117223N.m124472b(aVar.f146297b).substring(0, 1).toUpperCase();
                        if (upperCase2.matches("[A-Z]")) {
                            upperCase = upperCase2.toUpperCase();
                        } else {
                            upperCase = "#";
                        }
                        if (!this.f117215F.containsKey(upperCase)) {
                            this.f117215F.put(upperCase, upperCase);
                            this.f117212C.add(new C40131b(1, upperCase));
                        }
                        C40131b c40131b = new C40131b(0, upperCase);
                        c40131b.m163123a(aVar, aVar.f146301f);
                        this.f117212C.add(c40131b);
                        Collections.sort(this.f117212C, new C30640a(this));
                    }
                    C3091b c3091b = new C3091b(this, this.f117212C, C30454R.layout.item_audio_list);
                    this.f117218I = c3091b;
                    c3091b.m5012c(this);
                    this.f117218I.m5013d(this.f117212C);
                    stickyListView = this.f117244z;
                    listAdapter = this.f117218I;
                } else {
                    return;
                }
            } else {
                return;
            }
            stickyListView.setAdapter(listAdapter);
        }
    }

    /* renamed from: G5 */
    public void m124386G5(C40137h.a aVar) throws IOException {
        m123572U4();
        if (!C30690f.m124480h(aVar.f146296a)) {
            m123591x5(C30454R.string.unsupport_mp3);
            return;
        }
        C30685a.m124438h("click touping...,path=" + aVar.f146296a, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f117229T = jCurrentTimeMillis;
        if (jCurrentTimeMillis - this.f117228S >= 500) {
            this.f117228S = jCurrentTimeMillis;
            if (C40428h.m164331p() <= 0) {
                m123591x5(C30454R.string.device_unsearched);
                return;
            }
            if (ApplicationC0064a.m247b().f216a != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.f117227R = jCurrentTimeMillis2;
                if (jCurrentTimeMillis2 - this.f117226Q < C23470c.f86893b) {
                    C30685a.m124438h("-----你点击过快-----,space_time=" + (this.f117227R - this.f117226Q), new Object[0]);
                    return;
                }
                this.f117226Q = jCurrentTimeMillis2;
                boolean zEquals = aVar.f146296a.equals(C40428h.f147603o.f146330c);
                boolean z11 = !zEquals;
                if (!zEquals) {
                    C40428h.f147603o.f146331d = 0;
                }
                C40428h.f147603o.f146328a = getText(C30454R.string.media_audio_title);
                C40141l c40141l = C40428h.f147603o;
                c40141l.f146329b = aVar.f146297b;
                c40141l.f146330c = aVar.f146296a;
                c40141l.f146332e = aVar.f146301f;
                c40141l.f146333f = z11;
                c40141l.f146334g = C30454R.string.audio_playing_tips;
                c40141l.f146335h = UdpService.EnumMovieType.music.value;
                C40141l c40141l2 = C40428h.f147603o;
                c40141l2.f146336i = aVar.f146298c;
                c40141l2.f146337j = aVar.f146299d;
                c40141l2.f146338k = aVar.f146300e;
                if (zEquals && !AppStatusManager.m123663g()) {
                    m124384K5();
                    return;
                }
                int iM164320e = C40428h.m164320e();
                this.f117224O = iM164320e;
                if (iM164320e == 0) {
                    m124380A5();
                } else {
                    m124388J5();
                    Toast.makeText(this, C30454R.string.haveno_float_permission, 0).show();
                }
            }
        }
    }

    /* renamed from: H5 */
    public void m124387H5(C40137h.c cVar) throws IOException {
        m123572U4();
        if (!C30690f.m124480h(cVar.f146308b)) {
            m123591x5(C30454R.string.unsupport_mv);
            return;
        }
        C30685a.m124438h("click touping...,path=" + cVar.f146308b, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f117229T = jCurrentTimeMillis;
        if (jCurrentTimeMillis - this.f117228S >= 500) {
            this.f117228S = jCurrentTimeMillis;
            if (C40428h.m164331p() <= 0) {
                m123591x5(C30454R.string.device_unsearched);
                return;
            }
            if (ApplicationC0064a.m247b().f216a != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.f117227R = jCurrentTimeMillis2;
                if (jCurrentTimeMillis2 - this.f117226Q < C23470c.f86893b) {
                    C30685a.m124438h("-----你点击过快-----,space_time=" + (this.f117227R - this.f117226Q), new Object[0]);
                    return;
                }
                this.f117226Q = jCurrentTimeMillis2;
                boolean zEquals = cVar.f146308b.equals(C40428h.f147603o.f146330c);
                boolean z11 = !zEquals;
                if (!zEquals) {
                    C40428h.f147603o.f146331d = 0;
                }
                C40428h.f147603o.f146328a = getText(C30454R.string.media_video_title);
                C40141l c40141l = C40428h.f147603o;
                c40141l.f146329b = cVar.f146309c;
                c40141l.f146330c = cVar.f146308b;
                c40141l.f146332e = cVar.f146310d;
                c40141l.f146333f = z11;
                c40141l.f146334g = C30454R.string.video_playing_tips;
                c40141l.f146335h = UdpService.EnumMovieType.video.value;
                if (zEquals && !AppStatusManager.m123663g()) {
                    m124384K5();
                    return;
                }
                int iM164320e = C40428h.m164320e();
                this.f117224O = iM164320e;
                if (iM164320e == 0) {
                    m124380A5();
                } else {
                    m124388J5();
                    Toast.makeText(this, C30454R.string.haveno_float_permission, 0).show();
                }
            }
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: a5 */
    public void mo123575a5(Message message, int i11) throws Resources.NotFoundException {
        super.mo123575a5(message, i11);
        if (!this.f116033e) {
            if (i11 != 4098) {
                if (i11 != 4210) {
                    if (i11 != 4211) {
                        if (i11 != 4297) {
                            if (i11 != 4298) {
                                switch (i11) {
                                    case InterfaceC40426f.f147481Y /* 4397 */:
                                        m123588u5(C30454R.string.videos_scanning);
                                        return;
                                    case InterfaceC40426f.f147483Z /* 4398 */:
                                        m123571T4();
                                        int i12 = this.f117222M;
                                        if (i12 == C30454R.string.media_video) {
                                            m124381C5(0);
                                            return;
                                        } else {
                                            if (i12 == C30454R.string.media_audio) {
                                                m124381C5(2);
                                                return;
                                            }
                                            return;
                                        }
                                    case InterfaceC40426f.f147486a0 /* 4399 */:
                                        m123591x5(C30454R.string.haveno_permission);
                                        m123571T4();
                                        this.f117242x.setVisibility(8);
                                        m124383I5();
                                        return;
                                    default:
                                        return;
                                }
                            }
                            m123571T4();
                            C40428h.f147603o.m163124a();
                            TextView textView = this.f117237s;
                            if (textView != null) {
                                textView.setVisibility(8);
                            }
                            synchronized (C40423c.m164300a()) {
                                String str = f117208X;
                                C30685a.m124438h(str, str + " handleMessages() case What.STOP_MOVIE");
                                C40423c.m164300a().m164301b(1);
                                C40423c.m164300a().notify();
                            }
                            return;
                        }
                        m123571T4();
                        m124384K5();
                        return;
                    }
                    m123591x5(C30454R.string.pincode_input_error);
                    return;
                }
                C40141l c40141l = C40428h.f147603o;
                m124385E5(c40141l.f146335h, c40141l.f146329b);
                return;
            }
            m123571T4();
            C30539l c30539lM123859a = C30539l.m123859a();
            StringBuilder sb2 = new StringBuilder();
            String str2 = f117208X;
            sb2.append(str2);
            sb2.append(" case What.REQUEST_TIMEOUT");
            c30539lM123859a.m123861c(sb2.toString());
            m123591x5(C30454R.string.request_timeout);
            synchronized (C40425e.m164302a()) {
                C30685a.m124438h(str2, str2 + " handleMessages() case What.REQUEST_TIMEOUT");
                C40425e.m164302a().m164303b(1);
                C40425e.m164302a().notify();
            }
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: b5 */
    public void mo123576b5() {
        this.f117225P = m123573W4();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) throws IOException {
        long j11;
        super.onActivityResult(i11, i12, intent);
        C30685a.m124434d("requestCode=" + i11 + ", resultCode=" + i12 + ", data=" + intent);
        if (1001 == i11) {
            this.f117224O = C40428h.m164320e();
            C30685a.m124438h("before f_permission=" + this.f117224O, new Object[0]);
            Handler handler = this.f117225P;
            if (handler != null) {
                RunnableC30641b runnableC30641b = new RunnableC30641b();
                if (this.f117224O != 0) {
                    j11 = 500;
                } else {
                    j11 = 0;
                }
                handler.postDelayed(runnableC30641b, j11);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i11;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C30454R.id.back_imageView) {
            finish();
        } else if (id2 == C30454R.id.tv_video_tips) {
            m124384K5();
        } else if (id2 == C30454R.id.title_video_textView) {
            this.f117219J = getText(C30454R.string.video_all).toString();
            this.f117222M = C30454R.string.media_video;
            this.f117234p.setTextColor(getResources().getColor(C30454R.color.bg_top));
            this.f117235q.setTextColor(getResources().getColor(C30454R.color.white));
            this.f117234p.setBackgroundResource(C30454R.drawable.bg_video_press);
            this.f117235q.setBackgroundResource(C30454R.drawable.bg_audio_normal);
            this.f117236r.setVisibility(0);
            if (this.f117221L == C30454R.drawable.bg_video_list) {
                m124381C5(0);
            } else {
                m124381C5(1);
            }
        } else if (id2 == C30454R.id.title_audio_textView) {
            this.f117219J = getText(C30454R.string.audio_all).toString();
            this.f117222M = C30454R.string.media_audio;
            this.f117234p.setTextColor(getResources().getColor(C30454R.color.white));
            this.f117235q.setTextColor(getResources().getColor(C30454R.color.bg_top));
            this.f117234p.setBackgroundResource(C30454R.drawable.bg_video_normal);
            this.f117235q.setBackgroundResource(C30454R.drawable.bg_audio_press);
            this.f117236r.setVisibility(8);
            if (this.f117214E.size() <= 0) {
                m124389L5();
            } else {
                m124381C5(2);
            }
        } else if (id2 == C30454R.id.pattern_ImageView) {
            if (this.f117221L == C30454R.drawable.bg_video_list) {
                m124381C5(1);
                i11 = C30454R.drawable.bg_video_chart;
            } else {
                m124381C5(0);
                i11 = C30454R.drawable.bg_video_list;
            }
            this.f117221L = i11;
            this.f117236r.setImageResource(i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C30454R.layout.activity_av_list);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getText(C30454R.string.data_format_ymd).toString());
        this.f117220K = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+0"));
        this.f117223N = C30689e.m124471a();
        this.f117233o = (ImageView) findViewById(C30454R.id.back_imageView);
        this.f117234p = (TextView) findViewById(C30454R.id.title_video_textView);
        this.f117235q = (TextView) findViewById(C30454R.id.title_audio_textView);
        this.f117236r = (ImageView) findViewById(C30454R.id.pattern_ImageView);
        TextView textView = (TextView) findViewById(C30454R.id.tv_video_tips);
        this.f117237s = textView;
        textView.setVisibility(8);
        this.f117238t = (LinearLayout) findViewById(C30454R.id.document_list_empty_view);
        this.f117240v = (LinearLayout) findViewById(C30454R.id.list_empty_view);
        this.f117239u = (TextView) findViewById(C30454R.id.list_retry);
        this.f117241w = (TextView) findViewById(C30454R.id.empty_file_hint_view);
        this.f117239u.setOnClickListener(new ViewOnClickListenerC30652f(this));
        this.f117242x = (StickyListView) findViewById(C30454R.id.sticky_listview_video_chart);
        this.f117243y = (StickyListView) findViewById(C30454R.id.sticky_listview_video_list);
        this.f117244z = (StickyListView) findViewById(C30454R.id.sticky_listview_audio_list);
        this.f117233o.setOnClickListener(this);
        this.f117237s.setOnClickListener(this);
        this.f117234p.setOnClickListener(this);
        this.f117235q.setOnClickListener(this);
        this.f117236r.setOnClickListener(this);
        this.f117222M = C30454R.string.media_video;
        this.f117221L = C30454R.drawable.bg_video_list;
        this.f117219J = getText(C30454R.string.video_all).toString();
        this.f117238t.setVisibility(8);
        this.f117242x.setShadowVisible(false);
        this.f117243y.setShadowVisible(false);
        this.f117244z.setShadowVisible(false);
        this.f117242x.setFastScrollAlwaysVisible(false);
        this.f117243y.setFastScrollAlwaysVisible(false);
        this.f117244z.setFastScrollAlwaysVisible(true);
        this.f117242x.setVisibility(0);
        this.f117243y.setVisibility(8);
        this.f117244z.setVisibility(8);
        m124389L5();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) throws IOException {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        C30685a.m124434d("requestCode=" + i11 + ", permissions=" + strArr + ", grantResults=" + iArr);
        if (i11 == 1) {
            if (iArr.length > 0 && iArr[0] == 0) {
                C30685a.m124438h("获得权限，继续对应的操作", new Object[0]);
                this.f117232W = true;
                int i12 = this.f117222M;
                if (i12 == C30454R.string.media_video) {
                    C30692h.m124491j(this, this.f117213D);
                    return;
                } else {
                    if (i12 == C30454R.string.media_audio) {
                        C30692h.m124488g(this, this.f117214E);
                        return;
                    }
                    return;
                }
            }
            C30685a.m124438h("未能获得权限，取消该操作但不要让应用退出", new Object[0]);
            this.f117232W = false;
            m123580h5(InterfaceC40426f.f147486a0);
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C40141l c40141l = C40428h.f147603o;
        int i11 = c40141l.f146334g;
        String str = c40141l.f146329b;
        if (!AppStatusManager.m123662f() && !AppStatusManager.m123661e()) {
            C40428h.f147603o.m163124a();
            TextView textView = this.f117237s;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.f117237s;
        if (textView2 != null) {
            textView2.setVisibility(0);
            if (i11 != 0 && str != null) {
                this.f117237s.setText(String.format(getText(i11).toString(), str));
            } else {
                this.f117237s.setVisibility(8);
            }
        }
    }
}
