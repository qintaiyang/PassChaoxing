package com.chaoxing.widget;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.reader.util.C23875a0;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import mm.C37784b;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.AbstractC33148h;
import p584ft.C33150j;
import p637hx.C33715o;
import p994uo.C40550a;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Login extends DefaultActivity {
    private static final String TAG = "Login";
    private Button btnCancel;
    private Button btnOk;
    private EditText edtPassword;
    private EditText edtUserName;
    private int fromType;
    private JSONObject loginObject;
    private Context mContext;
    private String ssid;
    private LinearLayout tipLayout;
    private TextView tipText;
    private String userNameIn;
    private String uniqueId = C37784b.m155439e();
    final View.OnClickListener okOnClick = new View.OnClickListener() { // from class: com.chaoxing.widget.Login.1
        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            String strTrim;
            NBSActionInstrumentation.onClickEventEnter(v11);
            Editable text = Login.this.edtUserName.getText();
            String strTrim2 = "";
            if (text == null) {
                strTrim = "";
            } else {
                strTrim = text.toString().trim();
                if (C6782k.m24737l(strTrim)) {
                    Login login = Login.this;
                    C6518a.m23606k(login, login.getString(C25727R.string.input_username)).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            Editable text2 = Login.this.edtPassword.getText();
            if (text2 != null) {
                strTrim2 = text2.toString().trim();
                if (C6782k.m24737l(strTrim2)) {
                    Login login2 = Login.this;
                    C6518a.m23606k(login2, login2.getString(C25727R.string.input_password)).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            Login login3 = Login.this;
            if (login3.startLogin(strTrim, strTrim2, login3.uniqueId) == 0) {
                Login login4 = Login.this;
                C6518a.m23606k(login4, login4.getString(C25727R.string.login_succ)).m23623s();
                Intent intent = new Intent();
                intent.putExtra("fromType", Login.this.fromType);
                intent.putExtra("ssid", Login.this.ssid);
                Login.this.startActivity(intent);
                Login.this.finish();
            } else {
                Login login5 = Login.this;
                C6518a.m23606k(login5, login5.getString(C25727R.string.login_failed)).m23623s();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    };
    final View.OnClickListener cancelOnClick = new View.OnClickListener() { // from class: com.chaoxing.widget.Login.2
        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Login.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    };

    private String convertStream2String(InputStream istream) throws IOException {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(istream, C33715o.f129071g));
        } catch (Exception e11) {
            e11.printStackTrace();
            bufferedReader = null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (bufferedReader == null) {
            return sb2.toString();
        }
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
                try {
                    break;
                } catch (IOException e13) {
                }
            } finally {
                try {
                    istream.close();
                } catch (IOException e132) {
                    e132.printStackTrace();
                }
            }
        }
        return sb2.toString();
    }

    private void injectViews() {
        this.edtUserName = (EditText) C6783l.m24760j(this, C25727R.id.username_edit);
        this.edtPassword = (EditText) C6783l.m24760j(this, C25727R.id.password_edit);
        this.btnOk = (Button) C6783l.m24760j(this, C25727R.id.btn_login_ok);
        this.btnCancel = (Button) C6783l.m24760j(this, C25727R.id.btn_login_cancel);
        this.tipLayout = (LinearLayout) C6783l.m24760j(this, C25727R.id.login_tip_layout);
        this.tipText = (TextView) C6783l.m24760j(this, C25727R.id.login_tip_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int startLogin(String userName, String password, String hddInfo) throws IOException {
        String strEncode;
        C33150j c33150j = new C33150j();
        try {
            strEncode = URLEncoder.encode(userName, C33715o.f129071g);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = null;
        }
        InputStream inputStreamM134626c = c33150j.m134626c(getString(C25727R.string.login_url) + ((((((("UserName=" + strEncode) + "&UserPwd=") + password) + "&Hddinfo=") + hddInfo) + "&Proc=3&SSVer=") + AbstractC33148h.f127435f));
        if (inputStreamM134626c == null) {
            return -1;
        }
        String strConvertStream2String = convertStream2String(inputStreamM134626c);
        try {
            JSONObject jSONObject = new JSONObject(strConvertStream2String);
            this.loginObject = jSONObject;
            int iOptInt = jSONObject.optInt("result");
            if (iOptInt == 1 || iOptInt == 20) {
                return -3;
            }
            C23875a0.m96883z(userName, strConvertStream2String);
            String str = this.userNameIn;
            if (str == null || str.endsWith(userName)) {
                return 0;
            }
            C23875a0.m96883z(this.userNameIn, strConvertStream2String);
            return 0;
        } catch (JSONException e12) {
            e12.printStackTrace();
            return -500;
        }
    }

    private void judgeLoginType() {
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.getInt(C40550a.f147934l, 0) == 1) {
            String string = extras.getString(C41199a.f149530c);
            if (string != null) {
                this.userNameIn = string;
                this.edtUserName.setText(string);
            }
            this.ssid = extras.getString("ssid");
            this.fromType = extras.getInt("fromType");
        }
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        this.mContext = this;
        setContentView(C25727R.layout.login_readerex);
        injectViews();
        this.btnOk.setOnClickListener(this.okOnClick);
        this.btnCancel.setOnClickListener(this.cancelOnClick);
        judgeLoginType();
    }
}
