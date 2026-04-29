package af;

import android.text.TextUtils;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: af.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0140g {

    /* renamed from: a */
    public String f432a;

    /* renamed from: b */
    public String f433b;

    /* renamed from: c */
    public List<ExpressionInfo> f434c = new ArrayList();

    /* renamed from: a */
    public void m699a(ExpressionInfo expressionInfo) {
        this.f434c.add(expressionInfo);
    }

    /* renamed from: b */
    public String m700b() {
        return this.f433b;
    }

    /* renamed from: c */
    public ExpressionInfo m701c(String resName) {
        for (ExpressionInfo expressionInfo : this.f434c) {
            if (TextUtils.equals(expressionInfo.getResName(), resName)) {
                return expressionInfo;
            }
        }
        return null;
    }

    /* renamed from: d */
    public List<ExpressionInfo> m702d() {
        return this.f434c;
    }

    /* renamed from: e */
    public String m703e() {
        return this.f432a;
    }

    /* renamed from: f */
    public void m704f(String description) {
        this.f433b = description;
    }

    /* renamed from: g */
    public void m705g(List<ExpressionInfo> listExpression) {
        this.f434c = listExpression;
    }

    /* renamed from: h */
    public void m706h(String name) {
        this.f432a = name;
    }
}
