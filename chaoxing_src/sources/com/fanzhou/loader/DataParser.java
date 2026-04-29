package com.fanzhou.loader;

import android.content.Context;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p1063wv.C41243d;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DataParser {
    public static void newParseList(Context context, Result result, Class dataModel) {
        if (context == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            Data5 data5 = (Data5) C41243d.m166798a().m107936s(result.getRawData(), type(Data5.class, dataModel));
            if (data5 != null) {
                if (data5.getResult() != 1) {
                    result.setStatus(0);
                    result.setMessage(data5.getErrorMsg());
                    return;
                }
                if (data5.getData() == null) {
                    result.setStatus(0);
                    result.setMessage(C26119y.m106895L(applicationContext, new JsonSyntaxException("")));
                    return;
                }
                result.setStatus(1);
                result.setResult(1);
                result.setData(data5.getData());
                result.setMessage(data5.getMsg());
                if (result.getData() == null) {
                    result.setData(new ListData());
                }
                NewListData newListData = (NewListData) result.getData();
                if (newListData.getList() == null) {
                    newListData.setList(new ArrayList());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    public static void parseList(Context context, Result result, Class dataModel) {
        if (context == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            Data2 data2 = (Data2) C41243d.m166798a().m107936s(result.getRawData(), type(Data2.class, dataModel));
            if (data2 != null) {
                if (data2.getResult() != 1) {
                    result.setStatus(0);
                    result.setMessage(data2.getErrorMsg());
                    return;
                }
                if (data2.getData() == null) {
                    result.setStatus(0);
                    result.setMessage(C26119y.m106895L(applicationContext, new JsonSyntaxException("")));
                    return;
                }
                result.setStatus(1);
                result.setData(data2.getData());
                result.setMessage(data2.getMsg());
                if (result.getData() == null) {
                    result.setData(new ListData());
                }
                ListData listData = (ListData) result.getData();
                if (listData.getList() == null) {
                    listData.setList(new ArrayList());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    public static void parseList3(Context context, Result result, Class dataModel) {
        if (context == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            Data3 data3 = (Data3) C41243d.m166798a().m107936s(result.getRawData(), type(Data3.class, dataModel));
            if (data3 != null) {
                if (data3.getResult() != 1) {
                    result.setStatus(0);
                    result.setMessage(data3.getErrorMsg());
                    return;
                }
                if (data3.getData() == null) {
                    result.setStatus(0);
                    result.setMessage(C26119y.m106895L(applicationContext, new JsonSyntaxException("")));
                    return;
                }
                result.setStatus(1);
                result.setData(data3.getData());
                result.setMessage(data3.getMsg());
                result.set_from(data3.get_from());
                if (result.getData() == null) {
                    result.setData(new ArrayList());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    public static void parseList4(Context context, Result result, Class dataModel) {
        if (context == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            Data4 data4 = (Data4) C41243d.m166798a().m107936s(result.getRawData(), type(Data4.class, dataModel));
            if (data4 != null) {
                if (data4.getResult() != 1) {
                    result.setStatus(0);
                    result.setMessage(data4.getErrorMsg());
                } else {
                    if (data4.getMsg() == null) {
                        result.setStatus(0);
                        result.setMessage(C26119y.m106895L(applicationContext, new JsonSyntaxException("")));
                        return;
                    }
                    result.setStatus(1);
                    result.setData(data4.getMsg());
                    if (result.getData() == null) {
                        result.setData(new ArrayList());
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    public static void parseMsgObject(Result result, Class dataModel) {
        parseMsgObject(null, result, dataModel);
    }

    public static void parseObject(Context context, Result result, Class dataModel) {
        if (context == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            Data1 data1 = (Data1) C41243d.m166798a().m107936s(result.getRawData(), type(Data1.class, dataModel));
            if (data1 != null) {
                if (data1.getResult() != 1) {
                    result.setStatus(0);
                    result.setMessage(data1.getErrorMsg());
                } else if (data1.getData() == null) {
                    result.setStatus(0);
                    result.setMessage(C26119y.m106895L(applicationContext, new JsonSyntaxException("")));
                } else {
                    result.setStatus(1);
                    result.setData(data1.getData());
                    result.setMessage(data1.getMsg());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    public static void parseOffsetList(Context context, Result result, Class dataModel) {
        if (context == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            OffsetDataList offsetDataList = (OffsetDataList) C41243d.m166798a().m107936s(result.getRawData(), type(OffsetDataList.class, dataModel));
            if (offsetDataList != null) {
                if (offsetDataList.getResult() != 1) {
                    result.setStatus(0);
                    result.setErrorCode(offsetDataList.getErrorCode());
                    result.setMessage(offsetDataList.getErrorMsg());
                } else {
                    if (offsetDataList.getData() == null) {
                        result.setStatus(0);
                        result.setErrorCode(offsetDataList.getErrorCode());
                        result.setMessage(C26119y.m106895L(applicationContext, new JsonSyntaxException("")));
                        return;
                    }
                    result.setStatus(1);
                    result.setData(offsetDataList.getData());
                    result.setMessage(offsetDataList.getMsg());
                    if (result.getData() == null) {
                        result.setData(new ListData());
                    }
                    OffsetData offsetData = (OffsetData) result.getData();
                    if (offsetData.getList() == null) {
                        offsetData.setList(new ArrayList());
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    public static void parseResultStatus(Context context, Result result) {
        if (context == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            SimpleData simpleData = (SimpleData) C41243d.m166798a().m107935r(result.getRawData(), SimpleData.class);
            if (simpleData != null) {
                if (simpleData.getResult() == 1) {
                    result.setStatus(1);
                    result.setMessage(simpleData.getMsg());
                } else {
                    result.setStatus(0);
                    result.setMessage(simpleData.getErrorMsg());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    public static void parseMsgObject(Context context, Result result, Class dataModel) {
        try {
            TMsg tMsg = (TMsg) C41243d.m166798a().m107936s(result.getRawData(), type(TMsg.class, dataModel));
            if (tMsg != null) {
                if (tMsg.getResult() != 1) {
                    result.setStatus(0);
                    result.setMessage(tMsg.getErrorMsg());
                } else if (tMsg.getMsg() != null) {
                    result.setStatus(1);
                    result.setData(tMsg.getMsg());
                } else {
                    result.setStatus(0);
                    result.setMessage(C41628a.m168537a(new ApiDataEmptyException()));
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C41628a.m168537a(e11));
        }
    }

    public static Result processError(Context context, Result result, Exception e11, String errorMessage) {
        if (e11 != null) {
            result.setMessage(C41628a.m168537a(e11));
            return result;
        }
        if (!C26117w.m106865q(errorMessage)) {
            result.setMessage(errorMessage);
        }
        return result;
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new ParameterizedType() { // from class: com.fanzhou.loader.DataParser.1
            @Override // java.lang.reflect.ParameterizedType
            public Type getOwnerType() {
                return null;
            }

            @Override // java.lang.reflect.ParameterizedType
            public Type[] getActualTypeArguments() {
                return args;
            }

            @Override // java.lang.reflect.ParameterizedType
            public Type getRawType() {
                return raw;
            }
        };
    }

    public static void parseList5(Context context, Result result, Class dataModel) {
        Context applicationContext = context.getApplicationContext();
        try {
            Data3 data3 = (Data3) C41243d.m166798a().m107936s(result.getRawData(), type(Data3.class, dataModel));
            if (data3 != null) {
                if (data3.getMsg().equalsIgnoreCase("success") && data3.getData() != null) {
                    result.setStatus(1);
                    result.setData(data3.getData());
                    result.setMessage(data3.getMsg());
                    if (result.getData() == null) {
                        result.setData(new ArrayList());
                        return;
                    }
                    return;
                }
                result.setStatus(0);
                result.setMessage(C26119y.m106895L(applicationContext, new JsonSyntaxException("")));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }
}
