package com.chaoxing.mobile.group.p230ui;

import android.app.DatePickerDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.dao.C14147i;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.Switch;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.Calendar;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HeaderGroupProfile extends RelativeLayout {

    /* renamed from: A */
    public Switch f52940A;

    /* renamed from: B */
    public RelativeLayout f52941B;

    /* renamed from: C */
    public Switch f52942C;

    /* renamed from: C0 */
    public TextView f52943C0;

    /* renamed from: D */
    public C14147i f52944D;

    /* renamed from: E */
    public RelativeLayout f52945E;

    /* renamed from: F */
    public RelativeLayout f52946F;

    /* renamed from: G */
    public RelativeLayout f52947G;

    /* renamed from: H */
    public Switch f52948H;

    /* renamed from: I */
    public RelativeLayout f52949I;

    /* renamed from: J */
    public Switch f52950J;

    /* renamed from: K */
    public View f52951K;

    /* renamed from: L */
    public Switch f52952L;

    /* renamed from: M */
    public RelativeLayout f52953M;

    /* renamed from: N */
    public Switch f52954N;

    /* renamed from: O */
    public TextView f52955O;

    /* renamed from: P */
    public View f52956P;

    /* renamed from: P0 */
    public boolean f52957P0;

    /* renamed from: Q */
    public Switch f52958Q;

    /* renamed from: R */
    public View f52959R;

    /* renamed from: S */
    public Switch f52960S;

    /* renamed from: T */
    public InterfaceC15179f0 f52961T;

    /* renamed from: U */
    public RelativeLayout f52962U;

    /* renamed from: V */
    public TextView f52963V;

    /* renamed from: V0 */
    public boolean f52964V0;

    /* renamed from: W */
    public TextView f52965W;

    /* renamed from: W0 */
    public RelativeLayout f52966W0;

    /* renamed from: X0 */
    public TextView f52967X0;

    /* renamed from: Y0 */
    public TextView f52968Y0;

    /* renamed from: Z0 */
    public View f52969Z0;

    /* renamed from: a */
    public Group f52970a;

    /* renamed from: a0 */
    public RelativeLayout f52971a0;

    /* renamed from: a1 */
    public TextView f52972a1;

    /* renamed from: b */
    public GroupAuth f52973b;

    /* renamed from: b0 */
    public TextView f52974b0;

    /* renamed from: b1 */
    public RelativeLayout f52975b1;

    /* renamed from: c */
    public Context f52976c;

    /* renamed from: c0 */
    public TextView f52977c0;

    /* renamed from: c1 */
    public RelativeLayout f52978c1;

    /* renamed from: d */
    public C25836a f52979d;

    /* renamed from: d1 */
    public RelativeLayout f52980d1;

    /* renamed from: e */
    public View f52981e;

    /* renamed from: f */
    public RelativeLayout f52982f;

    /* renamed from: g */
    public TextView f52983g;

    /* renamed from: h */
    public RelativeLayout f52984h;

    /* renamed from: i */
    public GroupAvatar f52985i;

    /* renamed from: j */
    public ImageView f52986j;

    /* renamed from: k */
    public RelativeLayout f52987k;

    /* renamed from: l */
    public SwitchButton f52988l;

    /* renamed from: m */
    public RelativeLayout f52989m;

    /* renamed from: n */
    public TextView f52990n;

    /* renamed from: o */
    public RelativeLayout f52991o;

    /* renamed from: p */
    public TextView f52992p;

    /* renamed from: q */
    public ProgressBar f52993q;

    /* renamed from: r */
    public ImageView f52994r;

    /* renamed from: s */
    public Button f52995s;

    /* renamed from: t */
    public TextView f52996t;

    /* renamed from: u */
    public RelativeLayout f52997u;

    /* renamed from: v */
    public TextView f52998v;

    /* renamed from: w */
    public TextView f52999w;

    /* renamed from: x */
    public RelativeLayout f53000x;

    /* renamed from: y */
    public Switch f53001y;

    /* renamed from: z */
    public RelativeLayout f53002z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$a */
    public class ViewOnClickListenerC15168a implements View.OnClickListener {
        public ViewOnClickListenerC15168a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HeaderGroupProfile.this.f52961T != null) {
                HeaderGroupProfile.this.f52961T.mo58271m();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$a0 */
    public class ViewOnClickListenerC15169a0 implements View.OnClickListener {
        public ViewOnClickListenerC15169a0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HeaderGroupProfile.this.f52961T.mo58277s();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$b */
    public class ViewOnLongClickListenerC15170b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC15170b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C26117w.m106850b(HeaderGroupProfile.this.f52976c, HeaderGroupProfile.this.f52970a.getInviteCode());
            C6518a.m23606k(HeaderGroupProfile.this.f52976c, "邀请码已复制到粘贴板").m23623s();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$b0 */
    public class C15171b0 implements TextView.OnEditorActionListener {
        public C15171b0() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$c */
    public class C15172c extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f53007d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$c$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                HeaderGroupProfile.this.m58655k();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$c$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                HeaderGroupProfile.this.m58655k();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15172c(final String val$imagePath) {
            this.f53007d = val$imagePath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            HeaderGroupProfile.this.f52993q.setVisibility(8);
            if (resource == null) {
                HeaderGroupProfile.this.f52992p.setVisibility(0);
                HeaderGroupProfile.this.f52994r.setVisibility(4);
                HeaderGroupProfile.this.f52992p.setOnClickListener(new a());
            } else {
                HeaderGroupProfile.this.f52992p.setVisibility(8);
                HeaderGroupProfile.this.f52994r.setImageBitmap(resource);
                HeaderGroupProfile.this.f52994r.setVisibility(0);
                C26119y.m106935m0(resource, this.f53007d);
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable placeholder) {
            HeaderGroupProfile.this.f52994r.setImageResource(C8207R.drawable.ic_default_image);
            HeaderGroupProfile.this.f52993q.setVisibility(0);
            HeaderGroupProfile.this.f52994r.setOnClickListener(null);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            HeaderGroupProfile.this.f52993q.setVisibility(8);
            HeaderGroupProfile.this.f52992p.setVisibility(0);
            HeaderGroupProfile.this.f52994r.setVisibility(4);
            HeaderGroupProfile.this.f52992p.setOnClickListener(new b());
            if (C26117w.m106865q(this.f53007d)) {
                return;
            }
            File file = new File(this.f53007d);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$c0 */
    public class C15173c0 implements CompoundButton.OnCheckedChangeListener {
        public C15173c0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            HeaderGroupProfile.this.f52961T.mo58267i(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$d */
    public class C15174d implements TextView.OnEditorActionListener {
        public C15174d() {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$d0 */
    public class ViewOnClickListenerC15175d0 implements View.OnClickListener {
        public ViewOnClickListenerC15175d0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HeaderGroupProfile.this.f52961T != null) {
                HeaderGroupProfile.this.f52961T.mo58271m();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$e */
    public class C15176e implements CompoundButton.OnCheckedChangeListener {
        public C15176e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            HeaderGroupProfile.this.f52961T.mo58280v(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$e0 */
    public class ViewOnClickListenerC15177e0 implements View.OnClickListener {
        public ViewOnClickListenerC15177e0() {
        }

        public /* synthetic */ ViewOnClickListenerC15177e0(HeaderGroupProfile headerGroupProfile, ViewOnClickListenerC15185k viewOnClickListenerC15185k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnShare) {
                HeaderGroupProfile.this.f52961T.mo58279u();
            } else if (id2 == C8207R.id.tvScanHint) {
                HeaderGroupProfile.this.f52961T.mo58270l();
            } else if (id2 == C8207R.id.tvInstructions) {
                HeaderGroupProfile.this.f52961T.mo58263e();
            } else if (id2 == C8207R.id.rlAddMember) {
                HeaderGroupProfile.this.f52961T.mo58266h();
            } else if (id2 == C8207R.id.rlCode) {
                HeaderGroupProfile.this.f52961T.mo58271m();
            } else if (id2 == C8207R.id.rlIntroduct) {
                HeaderGroupProfile.this.f52961T.mo58274p();
            } else if (id2 == C8207R.id.ivAvatar) {
                HeaderGroupProfile.this.f52961T.mo58261c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$f */
    public class C15178f implements TextView.OnEditorActionListener {
        public C15178f() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$f0 */
    public interface InterfaceC15179f0 {
        /* renamed from: a */
        void mo58259a(long millis);

        /* renamed from: b */
        void mo58260b();

        /* renamed from: c */
        void mo58261c();

        /* renamed from: d */
        void mo58262d();

        /* renamed from: e */
        void mo58263e();

        /* renamed from: f */
        void mo58264f();

        /* renamed from: g */
        void mo58265g(boolean isChecked);

        /* renamed from: h */
        void mo58266h();

        /* renamed from: i */
        void mo58267i(boolean isChecked);

        /* renamed from: j */
        void mo58268j(boolean isChecked);

        /* renamed from: k */
        void mo58269k();

        /* renamed from: l */
        void mo58270l();

        /* renamed from: m */
        void mo58271m();

        /* renamed from: n */
        void mo58272n(boolean isChecked);

        /* renamed from: o */
        void mo58273o(boolean isChecked);

        /* renamed from: p */
        void mo58274p();

        /* renamed from: q */
        void mo58275q();

        /* renamed from: r */
        void mo58276r(boolean isChecked);

        /* renamed from: s */
        void mo58277s();

        /* renamed from: t */
        void mo58278t();

        /* renamed from: u */
        void mo58279u();

        /* renamed from: v */
        void mo58280v(boolean isChecked);

        /* renamed from: w */
        void mo58281w(boolean isChecked);

        /* renamed from: x */
        void mo58282x();

        /* renamed from: y */
        void mo58283y(boolean isChecked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$g */
    public class C15180g implements CompoundButton.OnCheckedChangeListener {
        public C15180g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            HeaderGroupProfile.this.f52961T.mo58272n(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$g0 */
    public class C15181g0 implements DatePickerDialog.OnDateSetListener {
        public C15181g0() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(year, monthOfYear, dayOfMonth, 23, 59, 0);
            HeaderGroupProfile.this.f52961T.mo58259a(calendar.getTimeInMillis());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$h */
    public class ViewOnClickListenerC15182h implements View.OnClickListener {
        public ViewOnClickListenerC15182h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HeaderGroupProfile.this.f52961T.mo58262d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$i */
    public class ViewOnClickListenerC15183i implements View.OnClickListener {
        public ViewOnClickListenerC15183i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HeaderGroupProfile.this.f52961T != null) {
                HeaderGroupProfile.this.f52961T.mo58275q();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$j */
    public class C15184j implements TextView.OnEditorActionListener {
        public C15184j() {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$k */
    public class ViewOnClickListenerC15185k implements View.OnClickListener {
        public ViewOnClickListenerC15185k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View pView) {
            NBSActionInstrumentation.onClickEventEnter(pView);
            if (HeaderGroupProfile.this.f52961T != null) {
                HeaderGroupProfile.this.f52961T.mo58260b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$l */
    public class C15186l implements CompoundButton.OnCheckedChangeListener {
        public C15186l() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            HeaderGroupProfile.this.f52961T.mo58268j(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$m */
    public class C15187m implements TextView.OnEditorActionListener {
        public C15187m() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$n */
    public class C15188n implements CompoundButton.OnCheckedChangeListener {
        public C15188n() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            HeaderGroupProfile.this.f52961T.mo58273o(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$o */
    public class C15189o implements TextView.OnEditorActionListener {
        public C15189o() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$p */
    public class C15190p implements CompoundButton.OnCheckedChangeListener {
        public C15190p() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (HeaderGroupProfile.this.f52961T != null) {
                HeaderGroupProfile.this.f52961T.mo58276r(isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$q */
    public class C15191q implements TextView.OnEditorActionListener {
        public C15191q() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$r */
    public class C15192r implements CompoundButton.OnCheckedChangeListener {
        public C15192r() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (HeaderGroupProfile.this.f52961T != null) {
                HeaderGroupProfile.this.f52961T.mo58265g(isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$s */
    public class C15193s implements TextView.OnEditorActionListener {
        public C15193s() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$t */
    public class C15194t implements CompoundButton.OnCheckedChangeListener {
        public C15194t() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            HeaderGroupProfile.this.f52961T.mo58281w(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$u */
    public class C15195u implements TextView.OnEditorActionListener {
        public C15195u() {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$v */
    public class ViewOnClickListenerC15196v implements View.OnClickListener {
        public ViewOnClickListenerC15196v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View pView) {
            NBSActionInstrumentation.onClickEventEnter(pView);
            if (HeaderGroupProfile.this.f52961T != null) {
                HeaderGroupProfile.this.f52961T.mo58278t();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$w */
    public class C15197w implements CompoundButton.OnCheckedChangeListener {
        public C15197w() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            HeaderGroupProfile.this.f52961T.mo58283y(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$x */
    public class ViewOnClickListenerC15198x implements View.OnClickListener {
        public ViewOnClickListenerC15198x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View pView) {
            NBSActionInstrumentation.onClickEventEnter(pView);
            if (HeaderGroupProfile.this.f52961T != null) {
                HeaderGroupProfile.this.f52961T.mo58282x();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$y */
    public class ViewOnClickListenerC15199y implements View.OnClickListener {
        public ViewOnClickListenerC15199y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HeaderGroupProfile.this.f52961T != null) {
                HeaderGroupProfile.this.f52961T.mo58269k();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.HeaderGroupProfile$z */
    public class ViewOnClickListenerC15200z implements View.OnClickListener {
        public ViewOnClickListenerC15200z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HeaderGroupProfile.this.f52961T.mo58264f();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public HeaderGroupProfile(Context context) {
        this(context, null);
    }

    public HeaderGroupProfile(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: A */
    public final void m58644A() {
        this.f53001y.setOnCheckedChangeListener(null);
        if (this.f52973b.getModifyVisibleState() == 0) {
            this.f53000x.setVisibility(8);
            return;
        }
        if (this.f52970a.getMemberVisible() == 0) {
            this.f53001y.setChecked(false);
        } else {
            this.f53001y.setChecked(true);
        }
        this.f53001y.setOnEditorActionListener(new C15174d());
        this.f53001y.setOnCheckedChangeListener(new C15176e());
        this.f53000x.setVisibility(0);
    }

    /* renamed from: B */
    public final void m58645B() {
        this.f52942C.setOnCheckedChangeListener(null);
    }

    /* renamed from: C */
    public final void m58646C() {
        if (this.f52973b.getModifyName() == 1 || this.f52973b.getAddMem() != 1 || this.f52970a.getShowQrcode() == 0) {
            this.f52989m.setVisibility(8);
            return;
        }
        this.f52987k.setVisibility(8);
        this.f52989m.setVisibility(0);
        this.f52967X0.setText(this.f52970a.getInviteCode());
        this.f52989m.setOnClickListener(new ViewOnClickListenerC15168a());
    }

    /* renamed from: D */
    public final void m58647D() {
        if (this.f52973b.getShowTopicCheck() != 1) {
            this.f52969Z0.setVisibility(8);
            return;
        }
        this.f52969Z0.setVisibility(8);
        this.f52972a1.setText(this.f52970a.getTopicNeedCheckCount() + "");
        this.f52969Z0.setOnClickListener(new ViewOnClickListenerC15199y());
    }

    /* renamed from: E */
    public final void m58648E() {
        this.f52958Q.setOnCheckedChangeListener(null);
        if (this.f52970a.getShowPic() == 0) {
            this.f52958Q.setChecked(false);
        } else {
            this.f52958Q.setChecked(true);
        }
        this.f52958Q.setOnEditorActionListener(new C15193s());
        this.f52958Q.setOnCheckedChangeListener(new C15194t());
    }

    /* renamed from: F */
    public final void m58649F() {
        this.f52940A.setOnCheckedChangeListener(null);
        if (this.f52973b.getModifyExpose() == 0) {
            this.f53002z.setVisibility(8);
            return;
        }
        if (this.f52970a.getIsCheck() == 0) {
            this.f52940A.setChecked(false);
        } else {
            this.f52940A.setChecked(true);
        }
        this.f52940A.setOnEditorActionListener(new C15178f());
        this.f52940A.setOnCheckedChangeListener(new C15180g());
        if (C39327a.f143039q) {
            this.f53002z.setVisibility(8);
        } else {
            this.f53002z.setVisibility(0);
        }
    }

    /* renamed from: h */
    public final void m58652h(boolean isCreate) {
        if (isCreate) {
            this.f52947G.setVisibility(8);
        }
    }

    /* renamed from: i */
    public final void m58653i() {
        this.f52981e = LayoutInflater.from(this.f52976c).inflate(C8207R.layout.header_group_profile, (ViewGroup) null);
        addView(this.f52981e, new RelativeLayout.LayoutParams(-1, -2));
        m58654j(this.f52981e);
    }

    /* renamed from: j */
    public final void m58654j(View view) {
        this.f52982f = (RelativeLayout) view.findViewById(C8207R.id.rlName);
        this.f52983g = (TextView) view.findViewById(C8207R.id.tvName);
        this.f52985i = (GroupAvatar) view.findViewById(C8207R.id.ivAvatar);
        this.f52987k = (RelativeLayout) view.findViewById(C8207R.id.rlQRCodeSwitch);
        this.f52988l = (SwitchButton) view.findViewById(C8207R.id.cbQRCodeSwitch);
        this.f52989m = (RelativeLayout) view.findViewById(C8207R.id.rlQRCodeSlide);
        this.f52990n = (TextView) view.findViewById(C8207R.id.tvQRCodeSlide);
        this.f52991o = (RelativeLayout) view.findViewById(C8207R.id.rlQRCode);
        this.f52992p = (TextView) view.findViewById(C8207R.id.tvReloadQRCode);
        this.f52993q = (ProgressBar) view.findViewById(C8207R.id.pbLoading);
        this.f52994r = (ImageView) view.findViewById(C8207R.id.ivQRCode);
        this.f52995s = (Button) view.findViewById(C8207R.id.btnShare);
        this.f52996t = (TextView) view.findViewById(C8207R.id.tvScanHint);
        this.f52997u = (RelativeLayout) view.findViewById(C8207R.id.rlCode);
        this.f52998v = (TextView) view.findViewById(C8207R.id.tvCode);
        this.f52999w = (TextView) view.findViewById(C8207R.id.tvInstructions);
        this.f53000x = (RelativeLayout) view.findViewById(C8207R.id.rlQRCodeVisible);
        this.f52940A = (Switch) view.findViewById(C8207R.id.cbValidateSwitch);
        this.f53002z = (RelativeLayout) view.findViewById(C8207R.id.rlValidate);
        this.f53001y = (Switch) view.findViewById(C8207R.id.cbQRCodeVisibleSwitch);
        this.f52941B = (RelativeLayout) view.findViewById(C8207R.id.rlRedHint);
        this.f52942C = (Switch) view.findViewById(C8207R.id.cbRedHint);
        this.f52945E = (RelativeLayout) view.findViewById(C8207R.id.rlAddMember);
        this.f52946F = (RelativeLayout) view.findViewById(C8207R.id.rlGroupSetting);
        this.f52947G = (RelativeLayout) view.findViewById(C8207R.id.rlGroupDynamic);
        this.f52948H = (Switch) view.findViewById(C8207R.id.cbGroupDynamic);
        this.f52963V = (TextView) view.findViewById(C8207R.id.tvIntroductTab);
        this.f52965W = (TextView) view.findViewById(C8207R.id.tvIntroductContent);
        this.f52971a0 = (RelativeLayout) view.findViewById(C8207R.id.rlIntroduct);
        this.f52974b0 = (TextView) view.findViewById(C8207R.id.tvIntroduct);
        this.f52966W0 = (RelativeLayout) view.findViewById(C8207R.id.rlGroupTopicSetting);
        this.f52977c0 = (TextView) view.findViewById(C8207R.id.tvGroupIntroduct_admin);
        this.f52943C0 = (TextView) view.findViewById(C8207R.id.tvNameArrow);
        this.f52967X0 = (TextView) view.findViewById(C8207R.id.tvSlideQRCodeText);
        this.f52968Y0 = (TextView) view.findViewById(C8207R.id.tvSwitchQRCodeText);
        this.f52969Z0 = view.findViewById(C8207R.id.rlTopicCheck);
        this.f52972a1 = (TextView) view.findViewById(C8207R.id.tv_topic_check_count);
        this.f52980d1 = (RelativeLayout) view.findViewById(C8207R.id.rlGroupChating_notify);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlGroupSetting_tj);
        this.f52975b1 = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC15185k());
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C8207R.id.rlGroupSetting_tag);
        this.f52978c1 = relativeLayout2;
        relativeLayout2.setVisibility(8);
        this.f52978c1.setOnClickListener(new ViewOnClickListenerC15196v());
    }

    /* renamed from: k */
    public final void m58655k() {
        String qrcode_img = this.f52970a.getQrcode_img();
        if (C26117w.m106865q(qrcode_img)) {
            this.f52993q.setVisibility(8);
            this.f52992p.setText("二维码加载失败");
            this.f52992p.setVisibility(0);
            this.f52994r.setImageResource(C8207R.drawable.ic_default_image);
            this.f52994r.setOnClickListener(null);
            return;
        }
        String strM4697f = C3030c.m4697f(qrcode_img);
        if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
            qrcode_img = Uri.fromFile(new File(strM4697f)).toString();
        }
        this.f52992p.setVisibility(8);
        ComponentCallbacks2C5403c.m17354E(this.f52976c).mo17592t().load(qrcode_img).m17544j1(new C15172c(strM4697f));
    }

    /* renamed from: l */
    public final void m58656l() {
        ViewOnClickListenerC15185k viewOnClickListenerC15185k = null;
        if (this.f52973b.getAddMem() != 1 || C39327a.f143039q) {
            this.f52945E.setOnClickListener(null);
            this.f52945E.setVisibility(8);
        } else {
            this.f52945E.setOnClickListener(new ViewOnClickListenerC15177e0(this, viewOnClickListenerC15185k));
            this.f52945E.setVisibility(0);
        }
    }

    /* renamed from: m */
    public final void m58657m() {
        this.f52954N.setOnCheckedChangeListener(null);
        if (this.f52973b.getShowLockAddSet() == 0) {
            this.f52953M.setVisibility(8);
            return;
        }
        if (this.f52970a.getLockAdd() == 0) {
            this.f52954N.setChecked(false);
        } else {
            this.f52954N.setChecked(true);
        }
        this.f52954N.setOnEditorActionListener(new C15191q());
        this.f52954N.setOnCheckedChangeListener(new C15192r());
        this.f52953M.setVisibility(0);
    }

    /* renamed from: n */
    public final void m58658n() {
        if (this.f52970a.getLogo_img() != null) {
            this.f52985i.setImage(this.f52970a.getLogo_img().getLitimg());
        } else {
            this.f52985i.setImage(this.f52970a.getPhotoList());
        }
        if (this.f52973b.getModifyName() != 1) {
            this.f52985i.setOnClickListener(new ViewOnClickListenerC15177e0(this, null));
        }
    }

    /* renamed from: o */
    public final void m58659o() {
        this.f52952L.setOnCheckedChangeListener(null);
        if (this.f52973b.getModifyExpose() == 0) {
            this.f52951K.setVisibility(8);
            return;
        }
        if (this.f52970a.getIsShow() == 1) {
            this.f52952L.setChecked(true);
        } else {
            this.f52952L.setChecked(false);
        }
        this.f52952L.setOnEditorActionListener(new C15189o());
        this.f52952L.setOnCheckedChangeListener(new C15190p());
        this.f52951K.setVisibility(0);
    }

    /* renamed from: p */
    public final void m58660p() {
        this.f52950J.setOnCheckedChangeListener(null);
        if (this.f52973b.getShowAttentionSet() == 0) {
            this.f52949I.setVisibility(8);
            return;
        }
        this.f52949I.setVisibility(0);
        if (this.f52970a.getAttention() == 1) {
            this.f52950J.setChecked(true);
        } else {
            this.f52950J.setChecked(false);
        }
        this.f52950J.setOnEditorActionListener(new C15184j());
        this.f52950J.setOnCheckedChangeListener(new C15186l());
    }

    /* renamed from: q */
    public final void m58661q() {
        this.f52960S.setOnCheckedChangeListener(null);
        if (this.f52973b.getShowGroupChatSet() == 0) {
            this.f52959R.setVisibility(8);
            return;
        }
        if (this.f52970a.getShowGroupChat() == 0) {
            this.f52960S.setChecked(false);
        } else {
            this.f52960S.setChecked(true);
        }
        this.f52960S.setOnEditorActionListener(new C15195u());
        this.f52960S.setOnCheckedChangeListener(new C15197w());
        this.f52959R.setVisibility(0);
    }

    /* renamed from: r */
    public final void m58662r() {
        if (this.f52973b.getGroupChat() != 1) {
            this.f52962U.setVisibility(8);
        } else {
            this.f52962U.setOnClickListener(new ViewOnClickListenerC15183i());
            this.f52962U.setVisibility(0);
        }
    }

    /* renamed from: s */
    public final void m58663s() {
        this.f52948H.setOnCheckedChangeListener(null);
        if (this.f52973b.getShowActivitySet() == 0 || this.f52973b.getAddMem() == 1) {
            this.f52947G.setVisibility(8);
            return;
        }
        if (this.f52970a.getShowActivity() == 1) {
            this.f52948H.setChecked(true);
        } else {
            this.f52948H.setChecked(false);
        }
        this.f52948H.setOnEditorActionListener(new C15187m());
        this.f52948H.setOnCheckedChangeListener(new C15188n());
    }

    public void setAvatar(File avatar) {
        if (avatar == null || !avatar.exists()) {
            return;
        }
        this.f52985i.setImage(Uri.fromFile(avatar).toString());
    }

    public void setOnChangedListener(InterfaceC15179f0 onChangedListener) {
        this.f52961T = onChangedListener;
    }

    public void setShowGroupName(boolean showGroupName) {
        this.f52964V0 = showGroupName;
    }

    public void setShowIntroduce(boolean showIntroduce) {
        this.f52957P0 = showIntroduce;
    }

    /* renamed from: t */
    public final void m58664t() {
        if (this.f52973b.getShowCircleSet() != 1) {
            this.f52946F.setVisibility(8);
            return;
        }
        this.f52946F.setOnClickListener(new ViewOnClickListenerC15182h());
        this.f52946F.setVisibility(0);
        this.f52941B.setVisibility(8);
    }

    /* renamed from: u */
    public final void m58665u() {
        if (this.f52973b.getAddTopicFolder() != 1) {
            this.f52966W0.setVisibility(8);
        } else {
            this.f52966W0.setVisibility(0);
            this.f52966W0.setOnClickListener(new ViewOnClickListenerC15200z());
        }
    }

    /* renamed from: v */
    public final void m58666v() {
        if (!this.f52957P0) {
            this.f52971a0.setVisibility(8);
            return;
        }
        this.f52971a0.setVisibility(8);
        this.f52977c0.setVisibility(8);
        String introduce = this.f52970a.getIntroduce();
        if (this.f52973b.getAddMem() == 1) {
            if (C26117w.m106867s(introduce)) {
                return;
            }
            this.f52977c0.setText(this.f52970a.getIntroduce());
            this.f52977c0.setVisibility(0);
            return;
        }
        if (C26117w.m106867s(introduce)) {
            return;
        }
        this.f52965W.setText("" + this.f52970a.getIntroduce());
        this.f52971a0.setVisibility(0);
    }

    /* renamed from: w */
    public final void m58667w() {
        if (!this.f52964V0) {
            this.f52982f.setVisibility(8);
            return;
        }
        this.f52983g.setText(this.f52970a.getName());
        if (this.f52973b.getModifyName() == 1) {
            this.f52982f.setOnClickListener(new ViewOnClickListenerC15169a0());
            this.f52943C0.setVisibility(0);
        } else {
            this.f52983g.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f52943C0.setVisibility(8);
        }
    }

    /* renamed from: x */
    public final void m58668x() {
        GroupAuth groupAuth = this.f52973b;
        if (groupAuth == null || groupAuth.getShowActivityManage() != 1 || this.f52973b.getModifyName() == 1 || this.f52973b.getAddMem() == 1) {
            this.f52980d1.setVisibility(8);
        } else {
            this.f52980d1.setVisibility(8);
        }
        this.f52980d1.setOnClickListener(new ViewOnClickListenerC15198x());
    }

    /* renamed from: y */
    public final void m58669y() {
        this.f52991o.setVisibility(8);
        this.f52997u.setVisibility(8);
    }

    /* renamed from: z */
    public final void m58670z() {
        this.f52988l.setOnCheckedChangeListener(null);
        this.f52987k.setOnClickListener(null);
        if (this.f52973b.getShowBarcode() == 0) {
            this.f52987k.setVisibility(8);
            return;
        }
        if (this.f52970a.getShowQrcode() == 0) {
            this.f52988l.setChecked(false);
            this.f52968Y0.setVisibility(8);
        } else {
            this.f52968Y0.setText(this.f52970a.getInviteCode());
            this.f52968Y0.setVisibility(0);
            this.f52988l.setChecked(true);
        }
        this.f52988l.setOnEditorActionListener(new C15171b0());
        this.f52988l.setOnCheckedChangeListener(new C15173c0());
        this.f52987k.setOnClickListener(new ViewOnClickListenerC15175d0());
        this.f52987k.setVisibility(8);
    }

    public HeaderGroupProfile(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f52979d = C25836a.m105597h();
        this.f52957P0 = true;
        this.f52964V0 = true;
        this.f52976c = context;
        m58653i();
    }

    /* renamed from: G */
    public void m58650G(Group group, boolean isCreate) {
        m58652h(isCreate);
        this.f52970a = group;
        GroupAuth groupAuth = group.getGroupAuth();
        this.f52973b = groupAuth;
        if (groupAuth == null) {
            this.f52973b = new GroupAuth();
        }
        m58667w();
        m58666v();
        m58658n();
        m58670z();
        m58669y();
        m58646C();
        m58656l();
        m58647D();
        if (!isCreate) {
            m58645B();
            m58663s();
            m58664t();
        }
        if (this.f52973b.getShowRank2() == 1) {
            this.f52975b1.setVisibility(0);
        } else {
            this.f52975b1.setVisibility(8);
        }
        m58668x();
    }

    /* renamed from: H */
    public final void m58651H() {
        m58655k();
        this.f52996t.setText(this.f52976c.getString(C8207R.string.something_xuexitong_users));
        ViewOnClickListenerC15185k viewOnClickListenerC15185k = null;
        this.f52996t.setOnClickListener(new ViewOnClickListenerC15177e0(this, viewOnClickListenerC15185k));
        this.f52995s.setOnClickListener(new ViewOnClickListenerC15177e0(this, viewOnClickListenerC15185k));
        if (C26117w.m106865q(this.f52970a.getInviteCode())) {
            this.f52970a.setInviteCode("");
        }
        this.f52998v.setText(this.f52970a.getInviteCode());
        this.f52998v.setOnLongClickListener(new ViewOnLongClickListenerC15170b());
        if (this.f52973b.getShowBarcode() == 0 && this.f52970a.getShowQrcode_img() == 1) {
            return;
        }
        this.f52991o.setVisibility(0);
        this.f52997u.setVisibility(0);
    }
}
