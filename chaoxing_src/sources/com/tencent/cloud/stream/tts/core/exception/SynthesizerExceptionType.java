package com.tencent.cloud.stream.tts.core.exception;

import anet.channel.util.ErrorConstant;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum SynthesizerExceptionType {
    CLIENT_CANNOT_BE_NULL(ErrorConstant.ERROR_CONN_TIME_OUT, "client cannot be null"),
    CREDENTIAL_CANNOT_BE_NULL(ErrorConstant.ERROR_SOCKET_TIME_OUT, "credential cannot be null"),
    REQUEST_CANNOT_BE_NULL(ErrorConstant.ERROR_SSL_ERROR, "request cannot be null"),
    LISTENER_CANNOT_BE_NULL(ErrorConstant.ERROR_HOST_NOT_VERIFY_ERROR, "listener cannot be null"),
    APPID_IS_EMPTY(-404, "appId cannot be empty"),
    SECRETID_IS_EMPTY(ErrorConstant.ERROR_UNKNOWN_HOST_EXCEPTION, "secretId cannot be empty"),
    SECRETKEY_IS_EMPTY(ErrorConstant.ERROR_CONNECT_EXCEPTION, "secretKey cannot be empty"),
    START_SYNTHESIZER_FAIL(ErrorConstant.ERROR_OPEN_CONNECTION_NULL, "fail to start synthesizer"),
    SEND_TEXT_FAIL(-408, "fail to send text"),
    CONNECT_SERVER_FAIL(-409, "fail to connect server"),
    INCORRECT_STATE(-410, "");

    final int code;
    final String message;

    SynthesizerExceptionType(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
