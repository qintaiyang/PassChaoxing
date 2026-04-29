package com.umeng.socialize.editorpage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.chaoxing.mobile.clouddisk.p219ui.CategoryDocumentsListActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.common.ResContainer;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeUtils;
import com.umeng.socialize.utils.UmengText;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ShareActivity extends Activity implements View.OnClickListener {

    /* renamed from: c */
    private static final String f120683c = "ShareActivity";

    /* renamed from: d */
    private static int f120684d = 140;

    /* renamed from: a */
    protected ImageView f120685a;

    /* renamed from: f */
    private String f120688f;

    /* renamed from: g */
    private String f120689g;

    /* renamed from: h */
    private String f120690h;

    /* renamed from: i */
    private ResContainer f120691i;

    /* renamed from: j */
    private EditText f120692j;

    /* renamed from: k */
    private TextView f120693k;

    /* renamed from: l */
    private Context f120694l;

    /* renamed from: m */
    private boolean f120695m;

    /* renamed from: n */
    private SHARE_MEDIA f120696n;

    /* renamed from: p */
    private ImageView f120698p;

    /* renamed from: q */
    private TextView f120699q;

    /* renamed from: e */
    private String f120687e = "7.3.7";

    /* renamed from: o */
    private boolean f120697o = false;

    /* renamed from: b */
    TextWatcher f120686b = new TextWatcher() { // from class: com.umeng.socialize.editorpage.ShareActivity.1
        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            ShareActivity shareActivity = ShareActivity.this;
            shareActivity.f120695m = shareActivity.m127116e();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    };

    /* renamed from: b */
    private String m127112b(String str) {
        return str.equals("TENCENT") ? getResources().getString(this.f120691i.string("umeng_socialize_sharetotencent")) : str.equals("RENREN") ? getResources().getString(this.f120691i.string("umeng_socialize_sharetorenren")) : str.equals("DOUBAN") ? getResources().getString(this.f120691i.string("umeng_socialize_sharetodouban")) : str.equals("TWITTER") ? getResources().getString(this.f120691i.string("umeng_socialize_sharetotwitter")) : str.equals("LINKEDIN") ? getResources().getString(this.f120691i.string("umeng_socialize_sharetolinkin")) : getResources().getString(this.f120691i.string("umeng_socialize_sharetosina"));
    }

    /* renamed from: d */
    private void m127115d() {
        this.f120690h = null;
        findViewById(this.f120691i.m127108id("root")).setBackgroundColor(Color.parseColor("#D4E0E5"));
        findViewById(this.f120691i.m127108id("umeng_socialize_share_bottom_area")).setVisibility(8);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 == 4 && keyEvent.getRepeatCount() == 0) {
            setResult(1000);
        }
        return super.onKeyDown(i11, keyEvent);
    }

    /* renamed from: c */
    private void m127114c() {
        SHARE_MEDIA share_media;
        String string = this.f120692j.getText().toString();
        if (TextUtils.isEmpty(string.trim()) && this.f120696n == SHARE_MEDIA.SINA && (TextUtils.isEmpty(this.f120690h) || this.f120690h.equals("web") || this.f120690h.equals("video") || this.f120690h.equals(CategoryDocumentsListActivity.f35260r))) {
            Toast.makeText(this.f120694l, UmengText.SHARE.CONTEXT_EMPTY, 0).show();
            return;
        }
        if (SocializeUtils.countContentLength(string) <= f120684d || (share_media = this.f120696n) == SHARE_MEDIA.TWITTER || share_media == SHARE_MEDIA.LINKEDIN) {
            if (this.f120695m && this.f120696n != SHARE_MEDIA.TWITTER) {
                Toast.makeText(this.f120694l, UmengText.SHARE.CONTEXT_LONG, 0).show();
                return;
            }
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putString("txt", string);
            bundle.putString("pic", this.f120690h);
            intent.putExtras(bundle);
            setResult(-1, intent);
            m127117a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m127116e() {
        int iCountContentLength = f120684d - SocializeUtils.countContentLength(this.f120692j.getText().toString());
        this.f120693k.setText(SocializeUtils.countContentLength(this.f120692j.getText().toString()) + "/" + f120684d);
        return iCountContentLength < 0;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!SocializeConstants.BACKKEY_COMPLETE_CLOSE || keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        new Handler().postDelayed(new Runnable() { // from class: com.umeng.socialize.editorpage.ShareActivity.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShareActivity.this.setResult(1000);
                ShareActivity.this.finish();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 400L);
        return true;
    }

    public void onCancel(View view) {
        setResult(1000);
        m127117a();
    }

    @Override // android.app.Activity
    public void onResume() {
        this.f120692j.requestFocus();
        super.onResume();
    }

    /* renamed from: a */
    private SHARE_MEDIA m127109a(String str) {
        if (str.equals("DOUBAN")) {
            return SHARE_MEDIA.DOUBAN;
        }
        if (str.equals("TWITTER")) {
            return SHARE_MEDIA.TWITTER;
        }
        if (str.equals("LINKEDIN")) {
            return SHARE_MEDIA.LINKEDIN;
        }
        return SHARE_MEDIA.SINA;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == this.f120691i.m127108id("umeng_back")) {
            onCancel(view);
        } else if (id2 == this.f120691i.m127108id("umeng_share_btn")) {
            m127114c();
        } else if (id2 == this.f120691i.m127108id("umeng_del")) {
            m127115d();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f120691i = ResContainer.get(this);
        this.f120697o = SocializeUtils.isFloatWindowStyle(this);
        super.onCreate(bundle);
        this.f120694l = this;
        setContentView(this.f120691i.layout("umeng_socialize_share"));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.softInputMode = 32;
        if (this.f120697o) {
            int[] floatWindowSize = SocializeUtils.getFloatWindowSize(this.f120694l);
            attributes.width = floatWindowSize[0];
            attributes.height = floatWindowSize[1];
        }
        getWindow().setAttributes(attributes);
        SLog.m127187E(UmengText.SHARE.SHAREVIEWV + this.f120687e);
        Bundle extras = getIntent().getExtras();
        this.f120696n = m127109a(extras.getString(SocializeConstants.KEY_PLATFORM));
        f120684d = 140;
        this.f120688f = extras.getString("txt");
        this.f120690h = extras.getString("pic");
        this.f120689g = extras.getString("title");
        m127113b();
        this.f120698p = (ImageView) findViewById(this.f120691i.m127108id("umeng_del"));
        this.f120692j.addTextChangedListener(this.f120686b);
        ((TextView) findViewById(this.f120691i.m127108id("umeng_title"))).setText(m127112b(extras.getString(SocializeConstants.KEY_PLATFORM)));
        findViewById(this.f120691i.m127108id("umeng_back")).setOnClickListener(this);
        findViewById(this.f120691i.m127108id("umeng_share_btn")).setOnClickListener(this);
        this.f120698p.setOnClickListener(this);
        this.f120693k = (TextView) findViewById(this.f120691i.m127108id("umeng_socialize_share_word_num"));
        this.f120695m = m127116e();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
    }

    /* renamed from: a */
    public void m127117a() {
        finish();
    }

    /* renamed from: b */
    private void m127113b() {
        this.f120692j = (EditText) findViewById(this.f120691i.m127108id("umeng_socialize_share_edittext"));
        if (!TextUtils.isEmpty(this.f120688f)) {
            this.f120692j.setText(this.f120688f);
            this.f120692j.setSelection(this.f120688f.length());
        }
        this.f120699q = (TextView) findViewById(this.f120691i.m127108id("umeng_web_title"));
        this.f120685a = (ImageView) findViewById(this.f120691i.m127108id("umeng_share_icon"));
        if (this.f120690h != null) {
            findViewById(this.f120691i.m127108id("umeng_socialize_share_bottom_area")).setVisibility(0);
            ImageView imageView = (ImageView) findViewById(this.f120691i.m127108id("umeng_share_icon"));
            this.f120685a = imageView;
            imageView.setVisibility(0);
            if (this.f120690h.equals("video")) {
                this.f120685a.setImageResource(ResContainer.getResourceId(this.f120694l, "drawable", "umeng_socialize_share_video"));
            } else if (this.f120690h.equals(CategoryDocumentsListActivity.f35260r)) {
                this.f120685a.setImageResource(ResContainer.getResourceId(this.f120694l, "drawable", "umeng_socialize_share_music"));
            } else if (this.f120690h.equals("web")) {
                this.f120685a.setImageResource(ResContainer.getResourceId(this.f120694l, "drawable", "umeng_socialize_share_web"));
            } else {
                this.f120685a.setImageURI(Uri.fromFile(new File(this.f120690h)));
            }
            if (!TextUtils.isEmpty(this.f120689g)) {
                this.f120699q.setVisibility(0);
                this.f120699q.setText(this.f120689g);
            }
            findViewById(this.f120691i.m127108id("root")).setBackgroundColor(-1);
            return;
        }
        if (TextUtils.isEmpty(this.f120689g)) {
            return;
        }
        this.f120685a.setImageResource(ResContainer.getResourceId(this.f120694l, "drawable", "umeng_socialize_share_web"));
        this.f120699q.setVisibility(0);
        this.f120699q.setText(this.f120689g);
    }
}
