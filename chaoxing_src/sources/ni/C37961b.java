package ni;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.bean.DeviceInfo;
import java.util.List;
import p886qi.C39290b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ni.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37961b extends BaseAdapter {

    /* renamed from: f */
    public static final String f140291f = "b";

    /* renamed from: a */
    public Context f140292a;

    /* renamed from: b */
    public List<DeviceInfo> f140293b;

    /* renamed from: c */
    public LayoutInflater f140294c;

    /* renamed from: d */
    public b f140295d;

    /* renamed from: e */
    public boolean f140296e = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ni.b$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ c f140297a;

        /* renamed from: b */
        public final /* synthetic */ DeviceInfo f140298b;

        public a(final c val$holder, final DeviceInfo val$deviceInfo) {
            this.f140297a = val$holder;
            this.f140298b = val$deviceInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!C37961b.this.f140296e) {
                C37961b.this.f140296e = true;
                this.f140297a.f140303d.setImageResource(C8207R.drawable.connetbtn_loading);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(C37961b.this.f140292a, C8207R.anim.music_cover_anim);
                animationLoadAnimation.setInterpolator(new LinearInterpolator());
                this.f140297a.f140303d.startAnimation(animationLoadAnimation);
                C37961b.this.f140295d.m156404a(this.f140298b);
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            C30496d.m123640d().m123646g(C39290b.f142887y);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ni.b$b */
    public interface b {
        /* renamed from: a */
        void m156404a(DeviceInfo deviceInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ni.b$c */
    public static final class c {

        /* renamed from: a */
        public RelativeLayout f140300a;

        /* renamed from: b */
        public TextView f140301b;

        /* renamed from: c */
        public ImageView f140302c;

        /* renamed from: d */
        public ImageView f140303d;

        /* renamed from: e */
        public TextView f140304e;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: e */
    public void m156401e(List<DeviceInfo> list) {
        this.f140293b = list;
    }

    /* renamed from: f */
    public void m156402f(boolean bool) {
        this.f140296e = bool;
    }

    /* renamed from: g */
    public void m156403g(b listener) {
        this.f140295d = listener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f140293b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f140293b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        c cVar;
        DeviceInfo deviceInfo = this.f140293b.get(position);
        if (convertView == null) {
            convertView = this.f140294c.inflate(C8207R.layout.feitu_device_list_layout, (ViewGroup) null);
            cVar = new c();
            cVar.f140300a = (RelativeLayout) convertView.findViewById(C8207R.id.rl_root_item);
            cVar.f140301b = (TextView) convertView.findViewById(C8207R.id.dev_name_text);
            cVar.f140302c = (ImageView) convertView.findViewById(C8207R.id.iv_pin_code_status);
            cVar.f140303d = (ImageView) convertView.findViewById(C8207R.id.iv_connect);
            cVar.f140304e = (TextView) convertView.findViewById(C8207R.id.ip_text);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        if (deviceInfo != null) {
            cVar.f140301b.setText(deviceInfo.devname);
            cVar.f140304e.setText(deviceInfo.f116086ip);
            if (1 == deviceInfo.isUsePinCode) {
                cVar.f140302c.setImageResource(C8207R.drawable.lock_on);
            } else {
                cVar.f140302c.setImageResource(0);
            }
        }
        cVar.f140300a.setOnClickListener(new a(cVar, deviceInfo));
        if (!this.f140296e) {
            cVar.f140303d.clearAnimation();
            cVar.f140303d.setImageResource(C8207R.drawable.connect_btn_selector);
        }
        return convertView;
    }

    public C37961b(Context context, List<DeviceInfo> list) {
        this.f140292a = context;
        this.f140293b = list;
        this.f140294c = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
