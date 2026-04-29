package com.bangcle.everisk.core;

import androidx.annotation.Keep;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface StepInfoType {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Keep
    public enum LogTypeEnum {
        login(0),
        coupon(1),
        pay(2),
        comments(3),
        prize(4),
        userinfo(5),
        reserved_pn(6);

        public int code;

        public int getCode() {
            return this.code;
        }

        LogTypeEnum(int i11) {
            this.code = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Keep
    public enum LoginTypeEnum {
        phone(1),
        account(2),
        email(3),
        e_bank(4),
        phone_bank(5),
        wechat(6),
        alipay(7),
        app_account(8),
        other(9);

        public int code;

        public int getCode() {
            return this.code;
        }

        LoginTypeEnum(int i11) {
            this.code = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Keep
    public enum PrizeOrCouponTypeEnum {
        RMB(0),
        scores(1);

        public int code;

        public int getCode() {
            return this.code;
        }

        PrizeOrCouponTypeEnum(int i11) {
            this.code = i11;
        }
    }
}
