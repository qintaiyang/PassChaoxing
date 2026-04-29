package androidx.room.util;

import androidx.room.ColumnInfo;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import c50.C3132g;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.collections.C35378g0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35395m;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import n50.C37877a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSchemaInfoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,378:1\n774#2:379\n865#2,2:380\n1863#2,2:382\n1053#2:384\n1557#2:385\n1628#2,3:386\n1053#2:389\n1557#2:390\n1628#2,3:391\n774#2:420\n865#2:421\n866#2:424\n1188#3,2:394\n1190#3:419\n108#4:396\n80#4,22:397\n12567#5,2:422\n*S KotlinDebug\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n94#1:379\n94#1:380,2\n95#1:382,2\n256#1:384\n256#1:385\n256#1:386,3\n257#1:389\n257#1:390\n257#1:391,3\n360#1:420\n360#1:421\n360#1:424\n328#1:394,2\n328#1:419\n348#1:396\n348#1:397,22\n360#1:422,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SchemaInfoUtilKt {

    @NotNull
    private static final String[] FTS_OPTIONS = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    @ColumnInfo.SQLiteTypeAffinity
    public static final int findAffinity(@Nullable String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        C35645f0.m144275o(upperCase, "toUpperCase(...)");
        if (C36680l0.m150209n3(upperCase, "INT", false, 2, null)) {
            return 3;
        }
        if (C36680l0.m150209n3(upperCase, "CHAR", false, 2, null) || C36680l0.m150209n3(upperCase, "CLOB", false, 2, null) || C36680l0.m150209n3(upperCase, "TEXT", false, 2, null)) {
            return 2;
        }
        if (C36680l0.m150209n3(upperCase, "BLOB", false, 2, null)) {
            return 5;
        }
        return (C36680l0.m150209n3(upperCase, "REAL", false, 2, null) || C36680l0.m150209n3(upperCase, "FLOA", false, 2, null) || C36680l0.m150209n3(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Set<String> parseFtsOptions(@NotNull String createStatement) {
        Character ch2;
        C35645f0.m144276p(createStatement, "createStatement");
        if (createStatement.length() == 0) {
            return C35424v1.m143436k();
        }
        String strSubstring = createStatement.substring(C36680l0.m150104I3(createStatement, '(', 0, false, 6, null) + 1, C36680l0.m150149X3(createStatement, ')', 0, false, 6, null));
        C35645f0.m144275o(strSubstring, "substring(...)");
        ArrayList arrayList = new ArrayList();
        C35395m c35395m = new C35395m();
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < strSubstring.length()) {
            char cCharAt = strSubstring.charAt(i12);
            int i14 = i13 + 1;
            if (cCharAt == '\"' || cCharAt == '\'') {
                if (c35395m.isEmpty()) {
                    c35395m.addFirst(Character.valueOf(cCharAt));
                } else {
                    Character ch3 = (Character) c35395m.m142691k();
                    if (ch3 != null && ch3.charValue() == cCharAt) {
                        C35396m0.m142720Q0(c35395m);
                    }
                }
            } else if (cCharAt != ',') {
                if (cCharAt != '[') {
                    if (cCharAt != ']') {
                        if (cCharAt != '`') {
                        }
                    } else if (!c35395m.isEmpty() && (ch2 = (Character) c35395m.m142691k()) != null && ch2.charValue() == '[') {
                        C35396m0.m142720Q0(c35395m);
                    }
                } else if (c35395m.isEmpty()) {
                    c35395m.addFirst(Character.valueOf(cCharAt));
                }
            } else if (c35395m.isEmpty()) {
                String strSubstring2 = strSubstring.substring(i11 + 1, i13);
                C35645f0.m144275o(strSubstring2, "substring(...)");
                int length = strSubstring2.length() - 1;
                int i15 = 0;
                boolean z11 = false;
                while (i15 <= length) {
                    boolean z12 = C35645f0.m144280t(strSubstring2.charAt(!z11 ? i15 : length), 32) <= 0;
                    if (z11) {
                        if (!z12) {
                            break;
                        }
                        length--;
                    } else if (z12) {
                        i15++;
                    } else {
                        z11 = true;
                    }
                }
                arrayList.add(strSubstring2.subSequence(i15, length + 1).toString());
                i11 = i13;
            }
            i12++;
            i13 = i14;
        }
        String strSubstring3 = strSubstring.substring(i11 + 1);
        C35645f0.m144275o(strSubstring3, "substring(...)");
        arrayList.add(C36680l0.m150164b6(strSubstring3).toString());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            String[] strArr = FTS_OPTIONS;
            int length2 = strArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length2) {
                    break;
                }
                if (C36670g0.m149884J2(str, strArr[i16], false, 2, null)) {
                    arrayList2.add(obj);
                    break;
                }
                i16++;
            }
        }
        return C35411r0.m143313f6(arrayList2);
    }

    private static final Map<String, TableInfo.Column> readColumns(SQLiteConnection sQLiteConnection, String str) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA table_info(`" + str + "`)");
        try {
            if (!sQLiteStatementPrepare.step()) {
                Map<String, TableInfo.Column> mapM142667z = C35391k1.m142667z();
                C37877a.m155862c(sQLiteStatementPrepare, null);
                return mapM142667z;
            }
            int iColumnIndexOf = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "name");
            int iColumnIndexOf2 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "type");
            int iColumnIndexOf3 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "notnull");
            int iColumnIndexOf4 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "pk");
            int iColumnIndexOf5 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "dflt_value");
            Map mapM142581g = C35388j1.m142581g();
            do {
                String text = sQLiteStatementPrepare.getText(iColumnIndexOf);
                mapM142581g.put(text, new TableInfo.Column(text, sQLiteStatementPrepare.getText(iColumnIndexOf2), sQLiteStatementPrepare.getLong(iColumnIndexOf3) != 0, (int) sQLiteStatementPrepare.getLong(iColumnIndexOf4), sQLiteStatementPrepare.isNull(iColumnIndexOf5) ? null : sQLiteStatementPrepare.getText(iColumnIndexOf5), 2));
            } while (sQLiteStatementPrepare.step());
            Map<String, TableInfo.Column> mapM142578d = C35388j1.m142578d(mapM142581g);
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return mapM142578d;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C37877a.m155862c(sQLiteStatementPrepare, th2);
                throw th3;
            }
        }
    }

    private static final List<ForeignKeyWithSequence> readForeignKeyFieldMappings(SQLiteStatement sQLiteStatement) {
        int iColumnIndexOf = SQLiteStatementUtil.columnIndexOf(sQLiteStatement, "id");
        int iColumnIndexOf2 = SQLiteStatementUtil.columnIndexOf(sQLiteStatement, "seq");
        int iColumnIndexOf3 = SQLiteStatementUtil.columnIndexOf(sQLiteStatement, "from");
        int iColumnIndexOf4 = SQLiteStatementUtil.columnIndexOf(sQLiteStatement, "to");
        List listM142515j = C35378g0.m142515j();
        while (sQLiteStatement.step()) {
            listM142515j.add(new ForeignKeyWithSequence((int) sQLiteStatement.getLong(iColumnIndexOf), (int) sQLiteStatement.getLong(iColumnIndexOf2), sQLiteStatement.getText(iColumnIndexOf3), sQLiteStatement.getText(iColumnIndexOf4)));
        }
        return C35411r0.m143391v5(C35378g0.m142507b(listM142515j));
    }

    private static final Set<TableInfo.ForeignKey> readForeignKeys(SQLiteConnection sQLiteConnection, String str) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iColumnIndexOf = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "id");
            int iColumnIndexOf2 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "seq");
            int iColumnIndexOf3 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "table");
            int iColumnIndexOf4 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "on_delete");
            int iColumnIndexOf5 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "on_update");
            List<ForeignKeyWithSequence> foreignKeyFieldMappings = readForeignKeyFieldMappings(sQLiteStatementPrepare);
            sQLiteStatementPrepare.reset();
            Set setM143429d = C35421u1.m143429d();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.getLong(iColumnIndexOf2) == 0) {
                    int i11 = (int) sQLiteStatementPrepare.getLong(iColumnIndexOf);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<ForeignKeyWithSequence> arrayList3 = new ArrayList();
                    for (Object obj : foreignKeyFieldMappings) {
                        if (((ForeignKeyWithSequence) obj).getId() == i11) {
                            arrayList3.add(obj);
                        }
                    }
                    for (ForeignKeyWithSequence foreignKeyWithSequence : arrayList3) {
                        arrayList.add(foreignKeyWithSequence.getFrom());
                        arrayList2.add(foreignKeyWithSequence.getTo());
                    }
                    setM143429d.add(new TableInfo.ForeignKey(sQLiteStatementPrepare.getText(iColumnIndexOf3), sQLiteStatementPrepare.getText(iColumnIndexOf4), sQLiteStatementPrepare.getText(iColumnIndexOf5), arrayList, arrayList2));
                }
            }
            Set<TableInfo.ForeignKey> setM143426a = C35421u1.m143426a(setM143429d);
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return setM143426a;
        } finally {
        }
    }

    @NotNull
    public static final Set<String> readFtsColumns(@NotNull SQLiteConnection connection, @NotNull String tableName) {
        C35645f0.m144276p(connection, "connection");
        C35645f0.m144276p(tableName, "tableName");
        Set setM143429d = C35421u1.m143429d();
        SQLiteStatement sQLiteStatementPrepare = connection.prepare("PRAGMA table_info(`" + tableName + "`)");
        try {
            if (sQLiteStatementPrepare.step()) {
                int iColumnIndexOf = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "name");
                do {
                    setM143429d.add(sQLiteStatementPrepare.getText(iColumnIndexOf));
                } while (sQLiteStatementPrepare.step());
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return C35421u1.m143426a(setM143429d);
        } finally {
        }
    }

    @NotNull
    public static final Set<String> readFtsOptions(@NotNull SQLiteConnection connection, @NotNull String tableName) {
        C35645f0.m144276p(connection, "connection");
        C35645f0.m144276p(tableName, "tableName");
        SQLiteStatement sQLiteStatementPrepare = connection.prepare("SELECT * FROM sqlite_master WHERE `name` = '" + tableName + '\'');
        try {
            String text = sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getText(SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "sql")) : "";
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return parseFtsOptions(text);
        } finally {
        }
    }

    private static final TableInfo.Index readIndex(SQLiteConnection sQLiteConnection, String str, boolean z11) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iColumnIndexOf = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "seqno");
            int iColumnIndexOf2 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "cid");
            int iColumnIndexOf3 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "name");
            int iColumnIndexOf4 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, SocialConstants.PARAM_APP_DESC);
            if (iColumnIndexOf != -1 && iColumnIndexOf2 != -1 && iColumnIndexOf3 != -1 && iColumnIndexOf4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (sQLiteStatementPrepare.step()) {
                    if (((int) sQLiteStatementPrepare.getLong(iColumnIndexOf2)) >= 0) {
                        int i11 = (int) sQLiteStatementPrepare.getLong(iColumnIndexOf);
                        String text = sQLiteStatementPrepare.getText(iColumnIndexOf3);
                        String str2 = sQLiteStatementPrepare.getLong(iColumnIndexOf4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i11), text);
                        linkedHashMap2.put(Integer.valueOf(i11), str2);
                    }
                }
                List listM143409z5 = C35411r0.m143409z5(linkedHashMap.entrySet(), new Comparator() { // from class: androidx.room.util.SchemaInfoUtilKt$readIndex$lambda$13$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t11, T t12) {
                        return C3132g.m5184l((Integer) ((Map.Entry) t11).getKey(), (Integer) ((Map.Entry) t12).getKey());
                    }
                });
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM143409z5, 10));
                Iterator it = listM143409z5.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listM143288a6 = C35411r0.m143288a6(arrayList);
                List listM143409z52 = C35411r0.m143409z5(linkedHashMap2.entrySet(), new Comparator() { // from class: androidx.room.util.SchemaInfoUtilKt$readIndex$lambda$13$$inlined$sortedBy$2
                    @Override // java.util.Comparator
                    public final int compare(T t11, T t12) {
                        return C3132g.m5184l((Integer) ((Map.Entry) t11).getKey(), (Integer) ((Map.Entry) t12).getKey());
                    }
                });
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(listM143409z52, 10));
                Iterator it2 = listM143409z52.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                TableInfo.Index index = new TableInfo.Index(str, z11, listM143288a6, C35411r0.m143288a6(arrayList2));
                C37877a.m155862c(sQLiteStatementPrepare, null);
                return index;
            }
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return null;
        } finally {
        }
    }

    private static final Set<TableInfo.Index> readIndices(SQLiteConnection sQLiteConnection, String str) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA index_list(`" + str + "`)");
        try {
            int iColumnIndexOf = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "name");
            int iColumnIndexOf2 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "origin");
            int iColumnIndexOf3 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "unique");
            if (iColumnIndexOf != -1 && iColumnIndexOf2 != -1 && iColumnIndexOf3 != -1) {
                Set setM143429d = C35421u1.m143429d();
                while (sQLiteStatementPrepare.step()) {
                    if (C35645f0.m144267g("c", sQLiteStatementPrepare.getText(iColumnIndexOf2))) {
                        TableInfo.Index index = readIndex(sQLiteConnection, sQLiteStatementPrepare.getText(iColumnIndexOf), sQLiteStatementPrepare.getLong(iColumnIndexOf3) == 1);
                        if (index == null) {
                            C37877a.m155862c(sQLiteStatementPrepare, null);
                            return null;
                        }
                        setM143429d.add(index);
                    }
                }
                Set<TableInfo.Index> setM143426a = C35421u1.m143426a(setM143429d);
                C37877a.m155862c(sQLiteStatementPrepare, null);
                return setM143426a;
            }
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return null;
        } finally {
        }
    }

    @NotNull
    public static final TableInfo readTableInfo(@NotNull SQLiteConnection connection, @NotNull String tableName) {
        C35645f0.m144276p(connection, "connection");
        C35645f0.m144276p(tableName, "tableName");
        return new TableInfo(tableName, readColumns(connection, tableName), readForeignKeys(connection, tableName), readIndices(connection, tableName));
    }

    @NotNull
    public static final ViewInfo readViewInfo(@NotNull SQLiteConnection connection, @NotNull String viewName) {
        C35645f0.m144276p(connection, "connection");
        C35645f0.m144276p(viewName, "viewName");
        SQLiteStatement sQLiteStatementPrepare = connection.prepare("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '" + viewName + '\'');
        try {
            ViewInfo viewInfo = sQLiteStatementPrepare.step() ? new ViewInfo(sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.getText(1)) : new ViewInfo(viewName, null);
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return viewInfo;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C37877a.m155862c(sQLiteStatementPrepare, th2);
                throw th3;
            }
        }
    }
}
