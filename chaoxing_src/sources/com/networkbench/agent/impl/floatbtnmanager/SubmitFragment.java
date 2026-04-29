package com.networkbench.agent.impl.floatbtnmanager;

import android.R;
import android.annotation.TargetApi;
import android.app.Fragment;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.data.p392a.C29251a;
import com.networkbench.agent.impl.data.p392a.C29252b;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.p430b.C29688c;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SubmitFragment extends Fragment implements View.OnClickListener {

    /* renamed from: d */
    private static Bitmap f110835d = null;

    /* renamed from: e */
    private static final String f110836e = "select.png";

    /* renamed from: f */
    private static final InterfaceC29242e f110837f = C29243f.m117462a();

    /* renamed from: g */
    private static C29368p f110838g = new C29368p();

    /* renamed from: a */
    private Context f110839a;

    /* renamed from: b */
    private EditText f110840b;

    /* renamed from: c */
    private InterfaceC29364l f110841c;

    /* renamed from: h */
    private CheckBox f110842h;

    /* renamed from: i */
    private CheckBox f110843i;

    /* renamed from: j */
    private TextView f110844j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.floatbtnmanager.SubmitFragment$a */
    public class RunnableC29339a implements Runnable {

        /* renamed from: b */
        private String f110851b;

        public RunnableC29339a(String str) {
            this.f110851b = str == null ? "" : str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Harvest.getInstance().getHarvestConnection().sendActionDefinerData(SubmitFragment.this.f110841c, SubmitFragment.f110838g, this.f110851b);
            } catch (Throwable th2) {
                C29245h.m117490q(" SendInfoRunnable run  has an error : " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m118104b(final String str) {
        if (C29355c.m118140a().m118158d() == null || C29355c.m118140a().m118158d().get() == null) {
            return;
        }
        C29355c.m118140a().m118158d().get().runOnUiThread(new Runnable() { // from class: com.networkbench.agent.impl.floatbtnmanager.SubmitFragment.3
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(C29355c.m118140a().m118158d().get(), str, 1).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public int m118105c() {
        boolean zIsChecked = this.f110842h.isChecked();
        boolean zIsChecked2 = this.f110843i.isChecked();
        return (zIsChecked && zIsChecked2) ? C29104R.string.action_tip_show_select_total : zIsChecked ? C29104R.string.action_tip_show_select_content : zIsChecked2 ? C29104R.string.action_tip_show_select_position : C29104R.string.action_tip_show_default;
    }

    /* renamed from: d */
    private void m118106d() throws Throwable {
        String strM117550a = C29252b.f110375a.m117550a(ScreenNameManager.getCurrentScreenName());
        String string = this.f110840b.getText().toString();
        String str = C29357e.m118161a(getActivity()) + File.separator + f110836e;
        C29357e.m118166a(str, f110835d);
        C29368p c29368p = f110838g;
        if (strM117550a == null) {
            strM117550a = "";
        }
        c29368p.m118225h(strM117550a);
        C29368p c29368p2 = f110838g;
        if (string == null) {
            string = "";
        }
        c29368p2.m118223g(string);
        f110838g.m118226i(str);
    }

    static {
        C29688c.m119730a().m119733a(new Runnable() { // from class: com.networkbench.agent.impl.floatbtnmanager.SubmitFragment.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Harvest.getInstance().getHarvestConnection().getActionDefinerHost();
                } catch (Throwable th2) {
                    C29245h.m117490q(" SubmitFragment run  has an error : " + th2.getMessage());
                }
            }
        });
    }

    @Override // android.app.Fragment
    @TargetApi(11)
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            f110835d = ActionFloatingViewItem.f110799c;
            f110838g.m118211a(C29355c.f110899b);
            f110838g.m118213b(C29355c.f110900c);
            f110838g.m118219e(getArguments().getString(ActionFloatingViewItem.f110800d));
            f110838g.m118217d(m118103b());
            f110837f.mo117454a("selectInfo appId:selectInfo.actionFeatures invoke");
            f110838g.f110962a = (C29251a) getArguments().getSerializable(ActionFloatingViewItem.f110798b);
            this.f110841c = new InterfaceC29364l() { // from class: com.networkbench.agent.impl.floatbtnmanager.SubmitFragment.2
                @Override // com.networkbench.agent.impl.floatbtnmanager.InterfaceC29364l
                /* renamed from: a */
                public void mo118107a(int i11) {
                    String str;
                    if (i11 == 200) {
                        str = "上传成功";
                    } else if (i11 != 8888) {
                        switch (i11) {
                            case 500:
                                str = "上传失败-后台逻辑异常";
                                break;
                            case 501:
                                str = "上传失败-Token失效，请刷新页面重新扫描二维码";
                                break;
                            case 502:
                                str = "上传失败-请检查AppID";
                                break;
                            case 503:
                                str = "上传失败-上传图片错误";
                                break;
                            default:
                                str = "上传失败-未知错误";
                                break;
                        }
                    } else {
                        str = "获取上传的URL错误";
                    }
                    SubmitFragment.m118104b(str);
                }
            };
        } catch (Throwable th2) {
            f110837f.mo117455a("error onAttach", th2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String strM117546a;
        try {
            int id2 = view.getId();
            if (id2 == C29104R.id.btn_upload) {
                if (TextUtils.isEmpty(f110838g.m118216d())) {
                    Toast.makeText(C29705p.m119822v().m119833K(), "ID为空， 请设置相应控件ID", 1).show();
                    return;
                }
                m118106d();
                C29688c c29688cM119730a = C29688c.m119730a();
                C29251a c29251a = f110838g.f110962a;
                if (c29251a == null) {
                    strM117546a = "";
                } else {
                    strM117546a = c29251a.m117546a(this.f110842h.isChecked(), this.f110843i.isChecked());
                }
                c29688cM119730a.m119733a(new RunnableC29339a(strM117546a));
                getActivity().getFragmentManager().popBackStack();
                return;
            }
            if (id2 == C29104R.id.tv_cancle) {
                getActivity().getFragmentManager().popBackStack();
            }
        } catch (Throwable th2) {
            f110837f.mo117455a("error onClick", th2);
        }
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f110839a = layoutInflater.getContext();
        View viewInflate = layoutInflater.inflate(C29104R.layout.operation_screen, viewGroup, false);
        try {
            ((TextView) viewInflate.findViewById(C29104R.id.tv_page_name)).setText(getString(C29104R.string.current_page_tag) + ScreenNameManager.getCurrentScreenName());
            ((ImageView) viewInflate.findViewById(C29104R.id.iv_action_img)).setImageBitmap(f110835d);
            this.f110840b = (EditText) viewInflate.findViewById(C29104R.id.et_action_name);
            ((Button) viewInflate.findViewById(C29104R.id.btn_upload)).setOnClickListener(this);
            ((TextView) viewInflate.findViewById(C29104R.id.tv_cancle)).setOnClickListener(this);
            ArrayList arrayList = new ArrayList();
            arrayList.add("点击");
            ArrayAdapter arrayAdapter = new ArrayAdapter(this.f110839a, R.layout.simple_spinner_item, arrayList);
            arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
            ((Spinner) viewInflate.findViewById(C29104R.id.spinner_info)).setAdapter((SpinnerAdapter) arrayAdapter);
            TextView textView = (TextView) viewInflate.findViewById(C29104R.id.tv_action_show);
            if (f110838g != null) {
                textView.setText(f110838g.m118214c() + "&" + f110838g.m118216d());
            }
            viewInflate.setOnTouchListener(new View.OnTouchListener() { // from class: com.networkbench.agent.impl.floatbtnmanager.SubmitFragment.4
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return true;
                }
            });
            this.f110844j = (TextView) viewInflate.findViewById(C29104R.id.tv_tip_show);
            m118099a(C29104R.string.action_tip_show_default);
            this.f110842h = (CheckBox) viewInflate.findViewById(C29104R.id.cb_content);
            C29251a c29251a = f110838g.f110962a;
            if (c29251a == null || C29713x.m120074c(c29251a.m117547b())) {
                this.f110842h.setVisibility(4);
            }
            this.f110842h.setOnClickListener(new View.OnClickListener() { // from class: com.networkbench.agent.impl.floatbtnmanager.SubmitFragment.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    SubmitFragment submitFragment = SubmitFragment.this;
                    submitFragment.m118099a(submitFragment.m118105c());
                }
            });
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(C29104R.id.cb_position);
            this.f110843i = checkBox;
            if (f110838g.f110962a != null) {
                checkBox.setText(getString(C29104R.string.position_pref) + f110838g.f110962a.m117548c() + getString(C29104R.string.position_suff));
            }
            C29251a c29251a2 = f110838g.f110962a;
            if (c29251a2 == null || !c29251a2.m117549d()) {
                this.f110843i.setVisibility(4);
            }
            this.f110843i.setOnClickListener(new View.OnClickListener() { // from class: com.networkbench.agent.impl.floatbtnmanager.SubmitFragment.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    SubmitFragment submitFragment = SubmitFragment.this;
                    submitFragment.m118099a(submitFragment.m118105c());
                }
            });
            C29251a c29251a3 = f110838g.f110962a;
            if (c29251a3 != null && (c29251a3.m117549d() || !C29713x.m120074c(f110838g.f110962a.m117547b()))) {
                return viewInflate;
            }
            viewInflate.findViewById(C29104R.id.lly_filter).setVisibility(4);
            return viewInflate;
        } catch (Throwable th2) {
            f110837f.mo117455a("submitFragment error", th2);
            return viewInflate;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m118099a(int i11) {
        if (f110838g.f110962a != null) {
            this.f110844j.setText(Html.fromHtml(String.format(getString(i11).replace("\n", "<br>"), f110838g.f110962a.m117547b(), f110838g.f110962a.m117548c())));
        }
    }

    /* renamed from: b */
    private String m118103b() {
        String string = getArguments().getString("activity");
        return TextUtils.isEmpty(string) ? ScreenNameManager.getCurrentScreenName() : string;
    }
}
