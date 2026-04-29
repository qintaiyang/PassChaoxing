package com.fanzhou.scholarship.p293ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26023n {

    /* renamed from: a */
    public EditText f99848a;

    /* renamed from: b */
    public ImageView f99849b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.n$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C26023n.this.m106267d(C32308d.f124828q0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.n$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C26023n.this.m106267d(C32308d.f124828q0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.n$c */
    public class c implements InterfaceC40499d<Bitmap> {
        public c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Bitmap bmp) {
            if (bmp != null) {
                C26023n.this.f99849b.setImageBitmap(bmp);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.scholarship.ui.n$d */
    public class d implements InterfaceC40498c<Bitmap> {

        /* renamed from: a */
        public final /* synthetic */ String f99853a;

        public d(final String val$url) {
            this.f99853a = val$url;
        }

        /* renamed from: a */
        public Bitmap m106271a() {
            byte[] bArrM135956d;
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapDecodeByteArray = null;
            try {
                bArrM135956d = C33627c.m135956d(this.f99853a);
            } catch (Exception e11) {
                e11.printStackTrace();
                bArrM135956d = null;
            }
            if (bArrM135956d != null) {
                bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArrM135956d, 0, bArrM135956d.length);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bitmapDecodeByteArray;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Bitmap doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapM106271a = m106271a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bitmapM106271a;
        }
    }

    /* renamed from: b */
    public String m106265b() {
        return this.f99848a.getText().toString();
    }

    /* renamed from: c */
    public void m106266c() {
        m106267d(C32308d.f124828q0);
        this.f99848a.setText("");
    }

    /* renamed from: e */
    public void m106268e(Activity activity) {
        this.f99848a = (EditText) activity.findViewById(C25727R.id.etVerifyCode);
        ImageView imageView = (ImageView) activity.findViewById(C25727R.id.ivVerifyCode);
        this.f99849b = imageView;
        imageView.setOnClickListener(new a());
    }

    /* renamed from: f */
    public void m106269f(View parent) {
        this.f99848a = (EditText) parent.findViewById(C25727R.id.etVerifyCode);
        ImageView imageView = (ImageView) parent.findViewById(C25727R.id.ivVerifyCode);
        this.f99849b = imageView;
        imageView.setOnClickListener(new b());
    }

    /* renamed from: d */
    public void m106267d(final String url) {
        C40496a.m164887c().mo31222a(new d(url)).mo31205b(new c());
    }
}
