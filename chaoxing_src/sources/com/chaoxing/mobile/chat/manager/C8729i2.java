package com.chaoxing.mobile.chat.manager;

import af.C0140g;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.common.C10880b;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.i2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8729i2 extends C10880b {

    /* renamed from: d */
    public static C8729i2 f28892d;

    /* renamed from: b */
    public List<C0140g> f28893b;

    /* renamed from: c */
    public List<ExpressionInfo> f28894c;

    /* renamed from: d */
    public static C8729i2 m33467d(Context mContext) {
        if (f28892d == null) {
            f28892d = new C8729i2(mContext.getApplicationContext());
        }
        return f28892d;
    }

    /* renamed from: a */
    public final void m33468a(C0140g expressionGroup, int resId, int itemResId, String description) throws Resources.NotFoundException {
        ExpressionInfo expressionInfo = new ExpressionInfo();
        String resourceEntryName = this.f36805a.getResources().getResourceEntryName(resId);
        expressionInfo.setResId(resId);
        expressionInfo.setResName(resourceEntryName.substring(resourceEntryName.indexOf("_") + 1));
        expressionInfo.setItemResId(itemResId);
        expressionInfo.setDescription(description);
        expressionGroup.m699a(expressionInfo);
    }

    /* renamed from: b */
    public final void m33469b(C0140g expressionGroup, int resId, String description) throws Resources.NotFoundException {
        String resourceEntryName = this.f36805a.getResources().getResourceEntryName(resId);
        m33468a(expressionGroup, resId, this.f36805a.getResources().getIdentifier(resourceEntryName + "_png", "drawable", this.f36805a.getPackageName()), description);
    }

    /* renamed from: c */
    public ExpressionInfo m33470c(String resName) {
        String strSubstring = resName.substring(0, resName.indexOf("_"));
        for (C0140g c0140g : this.f28893b) {
            if (TextUtils.equals(c0140g.m703e(), strSubstring)) {
                return c0140g.m701c(resName);
            }
        }
        for (ExpressionInfo expressionInfo : this.f28894c) {
            if (TextUtils.equals(expressionInfo.getResName(), resName)) {
                return expressionInfo;
            }
        }
        return null;
    }

    /* renamed from: e */
    public List<C0140g> m33471e() {
        return this.f28893b;
    }

    /* renamed from: f */
    public final void m33472f() throws Resources.NotFoundException {
        C0140g c0140g = new C0140g();
        c0140g.m706h("chaoxing");
        c0140g.m704f("超星表情");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_1, "笑");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_26, "比心");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_25, "拍手");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_11, "怪笑");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_19, "感谢");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_3, "帅");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_2, "怒");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_5, "哭泣");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_15, "学习");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_22, "亲");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_6, "喜欢");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_23, "撅嘴");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_14, "难堪");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_4, "吃惊");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_12, "晕厥");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_8, "困倦");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_16, "加油");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_20, "馋");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_24, "吃瓜");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_17, "抱歉");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_9, "天啊");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_7, "糟糕");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_13, "求关注");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_18, "感谢学习通");
        m33469b(c0140g, C25727R.drawable.expression_chaoxing_21, "生日快乐");
        this.f28893b.add(c0140g);
        ExpressionInfo expressionInfo = new ExpressionInfo();
        String resourceEntryName = this.f36805a.getResources().getResourceEntryName(C25727R.drawable.expression_chaoxing_10);
        expressionInfo.setResId(C25727R.drawable.expression_chaoxing_10);
        expressionInfo.setResName(resourceEntryName.substring(resourceEntryName.indexOf("_") + 1));
        expressionInfo.setItemResId(this.f36805a.getResources().getIdentifier(resourceEntryName + "_png", "drawable", this.f36805a.getPackageName()));
        expressionInfo.setDescription("史大大");
        this.f28894c.add(expressionInfo);
    }

    public C8729i2(Context mContext) throws Resources.NotFoundException {
        super(mContext);
        this.f28893b = new ArrayList();
        this.f28894c = new ArrayList();
        m33472f();
    }
}
