package a;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.SceneConfigInfo;
import com.omarea.vtools.activities.ActivityOtherSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class ld implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityOtherSettings d;

    public /* synthetic */ ld(int i, ActivityOtherSettings activityOtherSettings) {
        this.c = i;
        this.d = activityOtherSettings;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public final void run() {
        String jw0Var;
        int i = this.c;
        int i2 = 2;
        ActivityOtherSettings activityOtherSettings = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityOtherSettings.t;
                xk1.A(activityOtherSettings, "this$0");
                activityOtherSettings.finishAffinity();
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            case 1:
                ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                xk1.A(activityOtherSettings, "this$0");
                xh1 xh1Var = new xh1(activityOtherSettings);
                String f = ga1.f();
                if (f.length() > 0) {
                    fv fvVar = new fv(xh1Var.e, 2);
                    HashMap hashMap = new HashMap();
                    Iterator it = fvVar.e().iterator();
                    while (true) {
                        String str = "";
                        if (it.hasNext()) {
                            String str2 = (String) it.next();
                            xk1.z(str2, "app");
                            String str3 = (String) hashMap.get(str2);
                            if (str3 != null) {
                                str = str3;
                            }
                            hashMap.put(str2, str.concat("F,"));
                        } else {
                            ArrayList arrayList = new ArrayList();
                            try {
                                SQLiteDatabase readableDatabase = fvVar.getReadableDatabase();
                                Cursor rawQuery = readableDatabase.rawQuery("select * from scene_config3 where gps_on == 1", null);
                                while (rawQuery.moveToNext()) {
                                    arrayList.add(rawQuery.getString(0));
                                }
                                rawQuery.close();
                                readableDatabase.close();
                            } catch (Exception unused) {
                            }
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                String str4 = (String) it2.next();
                                xk1.z(str4, "app");
                                String str5 = (String) hashMap.get(str4);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                hashMap.put(str4, str5.concat("L,"));
                            }
                            String concat = ga1.j().concat("/sync-upload");
                            af1 af1Var = new af1(f, hashMap, xh1Var, i2);
                            xw0 xw0Var = new xw0();
                            af1Var.i(xw0Var);
                            jw0 h = nu0.h(xh1Var, concat, xw0Var);
                            if (h != null && (jw0Var = h.toString()) != null && am1.d2(jw0Var, "true")) {
                                fq fqVar = Scene.e;
                                nv1.Y("^_^", 0);
                                return;
                            }
                        }
                    }
                }
                fq fqVar2 = Scene.e;
                nv1.Y(">_<!", 0);
                return;
            default:
                ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                xk1.A(activityOtherSettings, "this$0");
                xh1 xh1Var2 = new xh1(activityOtherSettings);
                String f2 = ga1.f();
                if (f2.length() > 0) {
                    String concat2 = ga1.j().concat("/sync-download");
                    lh1 lh1Var = new lh1(f2, 2);
                    xw0 xw0Var2 = new xw0();
                    lh1Var.i(xw0Var2);
                    jw0 h2 = nu0.h(xh1Var2, concat2, xw0Var2);
                    if (h2 != null) {
                        Iterator j = h2.j();
                        xk1.z(j, "response.keys()");
                        while (j.hasNext()) {
                            String str6 = (String) j.next();
                            Object a2 = h2.a(str6);
                            if ((a2 instanceof jw0) && str6 != null) {
                                switch (str6.hashCode()) {
                                    case -1274708295:
                                        if (str6.equals("fields")) {
                                            jw0 jw0Var2 = (jw0) a2;
                                            Iterator j2 = jw0Var2.j();
                                            xk1.z(j2, "subItem.keys()");
                                            while (j2.hasNext()) {
                                                String str7 = (String) j2.next();
                                                Object a3 = jw0Var2.a(str7);
                                                try {
                                                    if (xk1.g(str7, "refresh")) {
                                                        new pd1().e((String) a3);
                                                    }
                                                } catch (Throwable th) {
                                                    xk1.R(th);
                                                }
                                            }
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 107868:
                                        if (str6.equals("map")) {
                                            jw0 jw0Var3 = (jw0) a2;
                                            Iterator j3 = jw0Var3.j();
                                            xk1.z(j3, "subItem.keys()");
                                            while (j3.hasNext()) {
                                                String str8 = (String) j3.next();
                                                Object a4 = jw0Var3.a(str8);
                                                try {
                                                    if (xk1.g(str8, "scenes")) {
                                                        fv fvVar2 = new fv(xh1Var2.e, 2);
                                                        Iterator j4 = ((jw0) a4).j();
                                                        xk1.z(j4, "value as JSONObject).keys()");
                                                        while (j4.hasNext()) {
                                                            String str9 = (String) j4.next();
                                                            List w2 = am1.w2(((jw0) a4).h(str9), new String[]{","}, 0, 6);
                                                            SceneConfigInfo d = fvVar2.d(str9);
                                                            d.freeze = w2.contains("F");
                                                            d.gpsOn = w2.contains("L");
                                                            fvVar2.p(d);
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    xk1.R(th2);
                                                }
                                            }
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 114089:
                                        if (str6.equals("spf")) {
                                            jw0 jw0Var4 = (jw0) a2;
                                            Iterator j5 = jw0Var4.j();
                                            xk1.z(j5, "subItem.keys()");
                                            while (j5.hasNext()) {
                                                String str10 = (String) j5.next();
                                                jw0 f3 = jw0Var4.f(str10);
                                                xk1.z(str10, "spf");
                                                fq fqVar3 = Scene.e;
                                                SharedPreferences.Editor edit = nv1.u().getSharedPreferences(str10, 0).edit();
                                                Iterator j6 = f3.j();
                                                xk1.z(j6, "obj.keys()");
                                                while (j6.hasNext()) {
                                                    String str11 = (String) j6.next();
                                                    Object a5 = f3.a(str11);
                                                    if (a5 instanceof String) {
                                                        edit.putString(str11, (String) a5);
                                                    } else if (a5 instanceof Boolean) {
                                                        edit.putBoolean(str11, ((Boolean) a5).booleanValue());
                                                    } else if (a5 instanceof Integer) {
                                                        edit.putInt(str11, ((Number) a5).intValue());
                                                    } else if (a5 instanceof Long) {
                                                        edit.putLong(str11, ((Number) a5).longValue());
                                                    } else if (a5 instanceof Float) {
                                                        edit.putFloat(str11, ((Number) a5).floatValue());
                                                    }
                                                }
                                                edit.apply();
                                            }
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 93090393:
                                        if (str6.equals("array")) {
                                            jw0 jw0Var5 = (jw0) a2;
                                            Iterator j7 = jw0Var5.j();
                                            xk1.z(j7, "subItem.keys()");
                                            while (j7.hasNext()) {
                                                String str12 = (String) j7.next();
                                                Object a6 = jw0Var5.a(str12);
                                                if (str12 != null) {
                                                    try {
                                                        int hashCode = str12.hashCode();
                                                        if (hashCode != -873090890) {
                                                            if (hashCode == 97486081) {
                                                                str12.equals("uninstalled");
                                                            } else if (hashCode == 435013600 && str12.equals("fas_whitelist")) {
                                                                ql qlVar = new ze0().c;
                                                                Object[] n = xh1.n((hw0) a6);
                                                                ArrayList arrayList2 = new ArrayList(n.length);
                                                                for (Object obj : n) {
                                                                    arrayList2.add(String.valueOf(obj));
                                                                }
                                                                qlVar.getClass();
                                                                Iterator it3 = arrayList2.iterator();
                                                                while (it3.hasNext()) {
                                                                    ((HashMap) qlVar.e).put((String) it3.next(), "1");
                                                                }
                                                                qlVar.M();
                                                            }
                                                        } else if (str12.equals("fas_blacklist")) {
                                                            ql qlVar2 = new ze0().b;
                                                            Object[] n2 = xh1.n((hw0) a6);
                                                            ArrayList arrayList3 = new ArrayList(n2.length);
                                                            for (Object obj2 : n2) {
                                                                arrayList3.add(String.valueOf(obj2));
                                                            }
                                                            qlVar2.getClass();
                                                            Iterator it4 = arrayList3.iterator();
                                                            while (it4.hasNext()) {
                                                                ((HashMap) qlVar2.e).put((String) it4.next(), "1");
                                                            }
                                                            qlVar2.M();
                                                        }
                                                    } catch (Throwable th3) {
                                                        xk1.R(th3);
                                                    }
                                                }
                                            }
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                    }
                }
                f30.A("custom-cache");
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }
}
