package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ne.C37914j;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_EDITOR_CHANGE_MEDIA_TITLE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23088j extends AbstractC22898a {

    /* renamed from: k */
    public CustomerDialog f85209k;

    /* renamed from: l */
    public Handler f85210l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.j$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.j$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f85212a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f85213b;

        public b(final String val$title, final Attachment val$mAttachment) {
            this.f85212a = val$title;
            this.f85213b = val$mAttachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            String strM24873o = C23088j.this.f85209k.m24873o();
            if (!C26117w.m106852d(strM24873o, this.f85212a)) {
                C23088j.this.m92608P(strM24873o, this.f85213b);
            }
            C23088j.this.f85209k.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.j$c */
    public class c implements DialogInterface.OnShowListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.j$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8162a.m31305e(C23088j.this.f85209k.m24874p());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialog) {
            C23088j.this.f85209k.m24874p().requestFocus();
            if (C23088j.this.f84531b.m31661k9()) {
                return;
            }
            C23088j.this.f85210l.postDelayed(new a(), 100L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.j$d */
    public class d implements TextWatcher {

        /* renamed from: d */
        public static final int f85216d = 16;

        /* renamed from: a */
        public int f85217a;

        /* renamed from: b */
        public int f85218b;

        public d() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            this.f85217a = start;
            this.f85218b = count;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strSubstring;
            String string = s11.toString();
            if (C23088j.this.f85209k != null) {
                if (!C26117w.m106867s(s11.toString())) {
                    C23088j.this.f85209k.m24872n().setClickable(true);
                    C23088j.this.f85209k.m24872n().setTextColor(C23088j.this.f84530a.getResources().getColor(C25727R.color.normal_blue));
                    if (string.length() > 16) {
                        int i11 = this.f85217a;
                        int i12 = this.f85218b;
                        if (i11 + i12 < 16) {
                            strSubstring = string.substring(i11 + i12);
                        } else {
                            strSubstring = "";
                        }
                        String strSubstring2 = string.substring(0, 16 - strSubstring.length());
                        C23088j.this.f85209k.m24874p().setText(strSubstring2 + strSubstring);
                        C23088j.this.f85209k.m24874p().setSelection(strSubstring2.length());
                        C6518a.m23606k(C23088j.this.f84530a, "最多输入16个字").m23618n(17, 0, 0).m23623s();
                        return;
                    }
                    return;
                }
                C23088j.this.f85209k.m24872n().setClickable(false);
                C23088j.this.f85209k.m24872n().setTextColor(C23088j.this.f84530a.getResources().getColor(C25727R.color.normal_gray));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* renamed from: O */
    private void m92606O(Attachment mAttachment, String name) {
        String string;
        String str;
        if (mAttachment == null) {
            return;
        }
        int attachmentType = mAttachment.getAttachmentType();
        if (attachmentType == 26) {
            str = mAttachment.getAtt_voice().getTitleEdited() != 0 ? name : "";
            string = this.f84530a.getString(C25727R.string.voiceattachment_update_title);
        } else if (attachmentType == 29) {
            str = mAttachment.getAtt_video().getTitleEdited() != 0 ? name : "";
            string = this.f84530a.getString(C25727R.string.videoattachment_update_title);
        } else {
            string = null;
            str = name;
        }
        if (this.f85209k == null) {
            this.f85209k = new CustomerDialog(this.f84530a);
        }
        this.f85209k.m24882y(false);
        this.f85209k.m24879v(string).m24880w(str).m24867L(C25727R.string.ok_button, new b(name, mAttachment)).m24862G(C25727R.string.cancel, new a());
        if (attachmentType == 26) {
            if (mAttachment.getAtt_voice().getTitleEdited() == 0) {
                this.f85209k.m24872n().setClickable(false);
                this.f85209k.m24872n().setTextColor(this.f84530a.getResources().getColor(C25727R.color.normal_gray));
            }
        } else if (attachmentType == 29 && mAttachment.getAtt_video().getTitleEdited() == 0) {
            this.f85209k.m24872n().setClickable(false);
            this.f85209k.m24872n().setTextColor(this.f84530a.getResources().getColor(C25727R.color.normal_gray));
        }
        m92607N(this.f85209k.m24874p());
        this.f85209k.show();
        this.f85209k.setOnShowListener(new c());
    }

    /* renamed from: N */
    public final void m92607N(EditText etContent) {
        etContent.addTextChangedListener(new d());
    }

    /* renamed from: P */
    public final void m92608P(String content, Attachment mAttachment) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("title", content);
            jSONObject.put("cid", mAttachment.getCid());
            m91916q(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23088j(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85210l = new Handler(Looper.getMainLooper());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        Attachment attachmentM156009a;
        if (!C26117w.m106865q(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("attachment");
                String strOptString2 = jSONObject.optString("title");
                if (!C26117w.m106867s(strOptString) && (attachmentM156009a = C37914j.m156009a(strOptString)) != null) {
                    m92606O(attachmentM156009a, strOptString2);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
