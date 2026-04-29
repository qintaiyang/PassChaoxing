package cn.fly.verify.p088ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.fly.FlySDK;
import cn.fly.tools.FakeActivity;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.C3634v;
import cn.fly.verify.util.C3616e;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BasePage extends FakeActivity implements View.OnClickListener {
    protected ViewGroup bodyRl;
    protected TextView centerTv;
    protected ViewGroup container;
    protected ImageView leftIv;
    protected ImageView rightIv;
    protected RelativeLayout titleBarRl;

    public class TitleStyle {
        public boolean showLeft = true;
        public boolean showRight = false;
        public String titleResName;

        public TitleStyle() {
        }
    }

    public abstract int getContentViewId();

    public abstract void getTitleStyle(TitleStyle titleStyle);

    public boolean onLeftEvent() {
        return false;
    }

    public abstract void onViewCreated(Throwable th2);

    private void initView(Context context) {
        ImageView imageView;
        int stringRes;
        TitleStyle titleStyle = new TitleStyle();
        getTitleStyle(titleStyle);
        this.titleBarRl = (RelativeLayout) findViewByResName("fly_verify_title_bar_container");
        ImageView imageView2 = (ImageView) findViewByResName("fly_verify_title_bar_left");
        this.leftIv = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) findViewByResName("fly_verify_title_bar_right");
        this.rightIv = imageView3;
        imageView3.setOnClickListener(this);
        this.centerTv = (TextView) findViewByResName("fly_verify_title_bar_center");
        int i11 = 0;
        if (titleStyle.showLeft) {
            this.leftIv.setVisibility(0);
        } else {
            this.leftIv.setVisibility(8);
        }
        if (titleStyle.showRight) {
            imageView = this.rightIv;
        } else {
            imageView = this.rightIv;
            i11 = 4;
        }
        imageView.setVisibility(i11);
        if (TextUtils.isEmpty(titleStyle.titleResName) || (stringRes = ResHelper.getStringRes(context, titleStyle.titleResName)) <= 0) {
            return;
        }
        this.centerTv.setText(stringRes);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == this.leftIv.getId()) {
            if (!onLeftEvent()) {
                finish();
            }
        } else if (id2 == this.rightIv.getId()) {
            onRightEvent();
        } else {
            onViewClicked(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // cn.fly.tools.FakeActivity
    public void onCreate() {
        try {
            Context context = getContext();
            if (context == null) {
                C3634v.m9147a("getContext is null,maybe fragment detach from activity");
                context = FlySDK.getContext();
                if (context == null) {
                    return;
                }
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            this.container = (ViewGroup) layoutInflaterFrom.inflate(ResHelper.getLayoutRes(context, "fly_verify_container"), (ViewGroup) null);
            int contentViewId = getContentViewId();
            if (contentViewId > 0) {
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                View viewInflate = layoutInflaterFrom.inflate(contentViewId, (ViewGroup) null);
                this.bodyRl = (ViewGroup) viewInflate;
                this.container.addView(viewInflate, layoutParams);
            }
            if (this.activity == null) {
                return;
            }
            if (this.container.getParent() != null) {
                ((ViewGroup) this.container.getParent()).removeView(this.container);
            }
            this.activity.setContentView(this.container);
            C3616e.m9050m();
            initView(context);
            onViewCreated(null);
        } catch (Throwable th2) {
            onViewCreated(th2);
            finish();
        }
    }

    public void onRightEvent() {
    }

    public void onViewClicked(View view) {
    }
}
