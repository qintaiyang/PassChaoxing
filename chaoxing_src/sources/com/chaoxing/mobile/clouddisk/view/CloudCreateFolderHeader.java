package com.chaoxing.mobile.clouddisk.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudCreateFolderHeader extends RelativeLayout {

    /* renamed from: a */
    public ImageView f36503a;

    /* renamed from: b */
    public EditText f36504b;

    /* renamed from: c */
    public RadioGroup f36505c;

    /* renamed from: d */
    public View f36506d;

    /* renamed from: e */
    public View f36507e;

    /* renamed from: f */
    public ImageView f36508f;

    /* renamed from: g */
    public InterfaceC10822c f36509g;

    /* renamed from: h */
    public TextWatcher f36510h;

    /* renamed from: i */
    public View.OnClickListener f36511i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.view.CloudCreateFolderHeader$a */
    public class C10820a implements TextWatcher {
        public C10820a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (CloudCreateFolderHeader.this.f36509g != null) {
                CloudCreateFolderHeader.this.f36509g.mo40300e();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.view.CloudCreateFolderHeader$b */
    public class ViewOnClickListenerC10821b implements View.OnClickListener {
        public ViewOnClickListenerC10821b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == CloudCreateFolderHeader.this.f36503a) {
                if (CloudCreateFolderHeader.this.f36509g != null) {
                    CloudCreateFolderHeader.this.f36509g.mo40298c();
                }
            } else if (v11 == CloudCreateFolderHeader.this.f36507e) {
                if (CloudCreateFolderHeader.this.f36509g != null) {
                    CloudCreateFolderHeader.this.f36509g.mo40296a();
                }
            } else if (v11 == CloudCreateFolderHeader.this.f36506d) {
                if (CloudCreateFolderHeader.this.f36509g != null) {
                    CloudCreateFolderHeader.this.f36509g.mo40297b();
                }
            } else if (v11 == CloudCreateFolderHeader.this.f36508f && CloudCreateFolderHeader.this.f36509g != null) {
                CloudCreateFolderHeader.this.f36509g.mo40299d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.view.CloudCreateFolderHeader$c */
    public interface InterfaceC10822c {
        /* renamed from: a */
        void mo40296a();

        /* renamed from: b */
        void mo40297b();

        /* renamed from: c */
        void mo40298c();

        /* renamed from: d */
        void mo40299d();

        /* renamed from: e */
        void mo40300e();
    }

    public CloudCreateFolderHeader(Context context) {
        this(context, null);
    }

    public CloudCreateFolderHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public String getEditContent() {
        return this.f36504b.getText().toString().trim();
    }

    public InterfaceC10822c getOnOptionListener() {
        return this.f36509g;
    }

    public void setEditContent(String text) {
        this.f36504b.setText(text);
        EditText editText = this.f36504b;
        editText.setSelection(editText.getText().length());
    }

    public void setEditHint(String text) {
        this.f36504b.setHint(getResources().getString(C8207R.string.rename_cloud_folder));
    }

    public void setOnOptionListener(InterfaceC10822c onOptionListener) {
        this.f36509g = onOptionListener;
    }

    public void setPublicChecked(int id2) {
        this.f36505c.check(id2);
    }

    public void setPublicVisibility(int visibility) {
        this.f36505c.setVisibility(visibility);
    }

    public CloudCreateFolderHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f36510h = new C10820a();
        this.f36511i = new ViewOnClickListenerC10821b();
        m41198f();
    }

    /* renamed from: f */
    public final void m41198f() {
        View.inflate(getContext(), C8207R.layout.header_cloud_create_folder, this);
        this.f36503a = (ImageView) findViewById(C8207R.id.iv_delete);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_add);
        this.f36508f = imageView;
        imageView.setOnClickListener(this.f36511i);
        this.f36503a.setOnClickListener(this.f36511i);
        EditText editText = (EditText) findViewById(C8207R.id.editFileName);
        this.f36504b = editText;
        editText.requestFocus();
        this.f36504b.addTextChangedListener(this.f36510h);
        this.f36505c = (RadioGroup) findViewById(C8207R.id.rg_public_state);
        View viewFindViewById = findViewById(C8207R.id.private_state);
        this.f36506d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f36511i);
        View viewFindViewById2 = findViewById(C8207R.id.share_state);
        this.f36507e = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f36511i);
    }
}
