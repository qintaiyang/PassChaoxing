package com.toofifi.mobile.smallball;

import a30.ApplicationC0064a;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.p456ui.dialog.GiveupHostPermissionDialogActivity;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30694j;
import java.io.IOException;
import java.util.List;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PapaDeviceAdapter2 extends RecyclerView.Adapter {

    /* renamed from: h */
    public List<C30610c> f116849h;

    /* renamed from: a */
    public View f116842a = null;

    /* renamed from: b */
    public int f116843b = -1;

    /* renamed from: c */
    public int f116844c = -1;

    /* renamed from: d */
    public int f116845d = 0;

    /* renamed from: e */
    public long f116846e = 0;

    /* renamed from: f */
    public int f116847f = 0;

    /* renamed from: g */
    public int f116848g = 0;

    /* renamed from: i */
    public Handler f116850i = new HandlerC30606a(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.smallball.PapaDeviceAdapter2$a */
    public class HandlerC30606a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC30606a(PapaDeviceAdapter2 papaDeviceAdapter2) {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string;
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            if (message.what == 4111) {
                C30610c c30610c = (C30610c) message.obj;
                Log.e("GiveupHostDialog", "PapaDeviceAdapter2 mHandler deal case What.DIALOG_GIVEUP_HOST_PERMISSION:");
                int i11 = message.arg1;
                if (i11 == 0) {
                    string = ApplicationC0064a.m247b().getText(C30454R.string.giveup_host_permission).toString();
                } else if (1 == i11) {
                    string = String.format(ApplicationC0064a.m247b().getText(C30454R.string.switch_host_permission).toString(), c30610c.f116864c);
                } else {
                    string = null;
                }
                C40428h.f147614z = true;
                Intent intent = new Intent(ApplicationC0064a.m247b(), (Class<?>) GiveupHostPermissionDialogActivity.class);
                intent.setFlags(268435456);
                intent.putExtra("dlg_title", string);
                intent.putExtra("dev_ip_3", c30610c.f116862a);
                intent.putExtra("dev_ip_4", c30610c.f116863b);
                intent.putExtra("dev_zk_lock", c30610c.f116867f);
                intent.putExtra("dev_zk_host", c30610c.f116868g);
                ApplicationC0064a.m247b().startActivity(intent);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.smallball.PapaDeviceAdapter2$b */
    public class ViewOnClickListenerC30607b extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a */
        public TextView f116851a;

        /* renamed from: b */
        public Button f116852b;

        /* renamed from: c */
        public ImageView f116853c;

        /* renamed from: d */
        public ImageView f116854d;

        /* renamed from: e */
        public ImageView f116855e;

        /* renamed from: f */
        public LinearLayout f116856f;

        /* renamed from: g */
        public LinearLayout f116857g;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.toofifi.mobile.smallball.PapaDeviceAdapter2$b$a */
        public class a implements View.OnTouchListener {
            public a(PapaDeviceAdapter2 papaDeviceAdapter2) {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) throws IOException {
                C30610c c30610c;
                int iIntValue = ((Integer) view.getTag()).intValue();
                if (motionEvent.getAction() == 0) {
                    C30685a.m124438h("tv_client_name_ontouch", "event.getAction()=" + motionEvent.getAction());
                    PapaDeviceAdapter2.this.f116842a = view;
                } else if (motionEvent.getAction() == 1) {
                    C30685a.m124438h("tv_client_name_ontouch", "event.getAction()=" + motionEvent.getAction());
                    if (iIntValue < PapaDeviceAdapter2.this.f116849h.size() && (c30610c = (C30610c) PapaDeviceAdapter2.this.f116849h.get(iIntValue)) != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i11 = c30610c.f116862a;
                        int i12 = c30610c.f116863b;
                        if (i11 == PapaDeviceAdapter2.this.f116847f && i12 == PapaDeviceAdapter2.this.f116848g) {
                            if (jCurrentTimeMillis - PapaDeviceAdapter2.this.f116846e >= 1200) {
                                PapaDeviceAdapter2.this.f116846e = jCurrentTimeMillis;
                            } else {
                                C30685a.m124438h("tv_client_name_ontouch", "setOnTouchListener() difftime < 1200 ");
                                return false;
                            }
                        }
                        PapaDeviceAdapter2.this.f116847f = i11;
                        PapaDeviceAdapter2.this.f116848g = i12;
                        PapaDeviceAdapter2.this.f116843b = iIntValue;
                        PapaDeviceAdapter2.this.f116844c = c30610c.f116866e;
                        PapaDeviceAdapter2 papaDeviceAdapter2 = PapaDeviceAdapter2.this;
                        papaDeviceAdapter2.f116845d = papaDeviceAdapter2.getItemCount();
                        ApplicationC0064a.m247b().f216a.m123815u((byte) 1, c30610c.f116862a, c30610c.f116863b, c30610c.f116867f, c30610c.f116868g);
                    }
                }
                return false;
            }
        }

        public ViewOnClickListenerC30607b(View view) {
            super(view);
            view.findViewById(C30454R.id.ll_root);
            this.f116852b = (Button) view.findViewById(C30694j.m124496a("btn_dev_number"));
            this.f116851a = (TextView) view.findViewById(C30694j.m124496a("tv_client_name"));
            this.f116853c = (ImageView) view.findViewById(C30694j.m124496a("img_lock"));
            this.f116854d = (ImageView) view.findViewById(C30694j.m124496a("img_host"));
            this.f116855e = (ImageView) view.findViewById(C30694j.m124496a("line_divider"));
            this.f116856f = (LinearLayout) view.findViewById(C30694j.m124496a("ll_img_lock"));
            this.f116857g = (LinearLayout) view.findViewById(C30694j.m124496a("ll_img_host"));
            ImageView imageView = this.f116853c;
            if (imageView != null) {
                imageView.setClickable(false);
            }
            ImageView imageView2 = this.f116854d;
            if (imageView2 != null) {
                imageView2.setClickable(false);
            }
            LinearLayout linearLayout = this.f116856f;
            if (linearLayout != null) {
                linearLayout.setOnClickListener(this);
            }
            LinearLayout linearLayout2 = this.f116857g;
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(this);
            }
            TextView textView = this.f116851a;
            if (textView != null) {
                textView.setOnTouchListener(new a(PapaDeviceAdapter2.this));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IOException {
            C30610c c30610c;
            Message messageObtain;
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (iIntValue >= PapaDeviceAdapter2.this.f116849h.size()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            C30610c c30610c2 = (C30610c) PapaDeviceAdapter2.this.f116849h.get(iIntValue);
            if (c30610c2 != null) {
                C30685a.m124438h("smallball_click", "tv_client_name click papaDevice=" + c30610c2.toString());
                if (id2 == C30694j.m124496a("ll_img_lock")) {
                    ApplicationC0064a.m247b().f216a.m123815u((byte) 2, c30610c2.f116862a, c30610c2.f116863b, c30610c2.f116867f, c30610c2.f116868g);
                    if (c30610c2.f116867f == 0) {
                        c30610c2.f116867f = 1;
                    } else {
                        c30610c2.f116867f = 0;
                    }
                    PapaDeviceAdapter2.this.notifyDataSetChanged();
                } else if (id2 == C30694j.m124496a("ll_img_host")) {
                    if (ApplicationC0064a.m247b().f217b != null) {
                        ApplicationC0064a.m247b().f217b.m124182l(2);
                    }
                    if (1 == c30610c2.f116868g) {
                        c30610c = new C30610c(c30610c2.f116862a, c30610c2.f116863b);
                        c30610c.f116864c = c30610c2.f116864c;
                        c30610c.f116868g = c30610c2.f116868g;
                        messageObtain = Message.obtain();
                        messageObtain.what = 4111;
                        messageObtain.arg1 = 0;
                    } else {
                        c30610c = new C30610c(c30610c2.f116862a, c30610c2.f116863b);
                        c30610c.f116864c = c30610c2.f116864c;
                        c30610c.f116868g = c30610c2.f116868g;
                        messageObtain = Message.obtain();
                        messageObtain.what = 4111;
                        messageObtain.arg1 = 1;
                    }
                    messageObtain.obj = c30610c;
                    PapaDeviceAdapter2.this.f116850i.removeMessages(4111);
                    PapaDeviceAdapter2.this.f116850i.sendMessageDelayed(messageObtain, 100L);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f116849h.size();
    }

    /* renamed from: t */
    public boolean m124199t() {
        View view = this.f116842a;
        if (view != null) {
            return view.isPressed();
        }
        return false;
    }

    public PapaDeviceAdapter2(List<C30610c> list) {
        this.f116849h = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) throws IOException {
        String str;
        String str2;
        int i12;
        TextView textView;
        Resources resources;
        int i13;
        boolean z11;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (this.f116849h.size() <= i11) {
            return;
        }
        ViewOnClickListenerC30607b viewOnClickListenerC30607b = (ViewOnClickListenerC30607b) viewHolder;
        C30610c c30610c = this.f116849h.get(i11);
        viewOnClickListenerC30607b.f116851a.setText(c30610c.f116864c);
        Button button = viewOnClickListenerC30607b.f116852b;
        StringBuilder sb2 = new StringBuilder();
        int i14 = i11 + 1;
        sb2.append(i14);
        sb2.append("");
        button.setText(sb2.toString());
        viewOnClickListenerC30607b.f116851a.setTag(Integer.valueOf(i11));
        viewOnClickListenerC30607b.f116856f.setTag(Integer.valueOf(i11));
        viewOnClickListenerC30607b.f116857g.setTag(Integer.valueOf(i11));
        int i15 = c30610c.f116865d;
        if (this.f116845d != getItemCount()) {
            this.f116845d = getItemCount();
            this.f116843b = -1;
            this.f116844c = -1;
        }
        if (1 == c30610c.f116866e) {
            viewOnClickListenerC30607b.f116852b.setBackgroundResource(C30694j.m124498c("zk_playing_icon"));
            if (this.f116843b != i11) {
                viewOnClickListenerC30607b.f116851a.setTextColor(ApplicationC0064a.m247b().getResources().getColorStateList(C30454R.drawable.text_font_style));
                viewOnClickListenerC30607b.f116851a.setSelected(true);
            }
        } else {
            viewOnClickListenerC30607b.f116852b.setBackgroundResource(C30694j.m124498c("zk_connected_icon"));
            if (this.f116843b != i11) {
                viewOnClickListenerC30607b.f116851a.setTextColor(ApplicationC0064a.m247b().getResources().getColorStateList(C30454R.drawable.text_font_style));
                viewOnClickListenerC30607b.f116851a.setSelected(false);
            }
        }
        if (this.f116843b == i11) {
            if (this.f116844c != c30610c.f116866e) {
                C30685a.m124438h("tv_client_name_ontouch", "onBindViewHolder() cur_click_playstatus=" + this.f116844c + ",papaDevice.status=" + c30610c.f116866e + ",i=" + i11);
                if (i15 == 10) {
                    textView = viewOnClickListenerC30607b.f116851a;
                    resources = ApplicationC0064a.m247b().getApplicationContext().getResources();
                    i13 = C30454R.drawable.text_font_style2;
                } else {
                    textView = viewOnClickListenerC30607b.f116851a;
                    resources = ApplicationC0064a.m247b().getApplicationContext().getResources();
                    i13 = C30454R.drawable.text_font_style;
                }
                textView.setTextColor(resources.getColorStateList(i13));
                TextView textView2 = viewOnClickListenerC30607b.f116851a;
                if (c30610c.f116866e == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                textView2.setSelected(z11);
                this.f116843b = -1;
                this.f116844c = -1;
            } else {
                viewOnClickListenerC30607b.f116851a.setTextColor(ApplicationC0064a.m247b().getResources().getColor(C30454R.color.floatview_content_pressed));
            }
        }
        ImageView imageView = viewOnClickListenerC30607b.f116853c;
        if (1 == c30610c.f116867f) {
            str = "zk_lock";
        } else {
            str = "zk_unlock";
        }
        imageView.setBackgroundResource(C30694j.m124498c(str));
        ImageView imageView2 = viewOnClickListenerC30607b.f116854d;
        if (1 == c30610c.f116868g) {
            str2 = "zk_host";
        } else {
            str2 = "zk_nonhost";
        }
        imageView2.setBackgroundResource(C30694j.m124498c(str2));
        if (i15 != 5 && i15 != 6 && i15 != 7) {
            viewOnClickListenerC30607b.f116856f.setVisibility(0);
        } else {
            LinearLayout linearLayout = viewOnClickListenerC30607b.f116856f;
            if (1 == c30610c.f116866e) {
                i12 = 0;
            } else {
                i12 = 4;
            }
            linearLayout.setVisibility(i12);
        }
        if (i15 != 0 && i15 != 7) {
            viewOnClickListenerC30607b.f116857g.setVisibility(8);
        } else {
            viewOnClickListenerC30607b.f116857g.setVisibility(0);
        }
        int size = this.f116849h.size();
        ImageView imageView3 = viewOnClickListenerC30607b.f116855e;
        if (size == i14) {
            imageView3.setVisibility(8);
        } else {
            imageView3.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C30454R.layout.floatview_item, (ViewGroup) null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.height = ApplicationC0064a.m247b().getApplicationContext().getResources().getDimensionPixelOffset(C30454R.dimen.float_item_height);
        viewInflate.setLayoutParams(layoutParams);
        return new ViewOnClickListenerC30607b(viewInflate);
    }
}
