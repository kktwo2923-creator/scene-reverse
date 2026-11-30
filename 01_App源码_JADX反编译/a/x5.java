package a;

import android.os.Build;
import android.widget.Button;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityChargeControl;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class x5 extends TimerTask {
    public static final /* synthetic */ int h = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ x5(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:231:0x01ec  */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v38 */
    @Override // java.util.TimerTask, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        String str3;
        ActivityChargeControl activityChargeControl;
        List list;
        List list2;
        int length;
        String str4;
        int i;
        Object obj;
        Object obj2;
        String str5;
        String sb;
        Object obj3;
        int parseInt;
        String str6;
        ed1 ed1Var;
        Object obj4;
        String substring;
        Object valueOf;
        Object obj5;
        List list3;
        String sb2;
        String[] strArr;
        Object obj6;
        String str7;
        Object obj7;
        Object obj8;
        float parseInt2;
        String substring2;
        String str8;
        int i2 = this.c;
        Object obj9 = this.f;
        Object obj10 = this.e;
        Object obj11 = this.d;
        Object obj12 = this.g;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                zc1 zc1Var = new zc1();
                zc1 zc1Var2 = new zc1();
                ActivityChargeControl activityChargeControl2 = (ActivityChargeControl) obj11;
                if (activityChargeControl2.J) {
                    activityChargeControl2.G.getClass();
                    zc1Var.c = xk1.g(lx0.d("/sys/class/power_supply/usb/pd_allowed"), "1");
                    activityChargeControl2.G.getClass();
                    zc1Var2.c = xk1.g(lx0.d("/sys/class/power_supply/usb/pd_active"), "1");
                }
                if (activityChargeControl2.I) {
                    ed1 ed1Var2 = (ed1) obj10;
                    rs rsVar = activityChargeControl2.G;
                    if (rsVar.c == null) {
                        rsVar.c = Boolean.valueOf(mz.p("/sys/class/power_supply/main/constant_charge_current_max"));
                    }
                    if (xk1.g(rsVar.c, Boolean.TRUE)) {
                        lx0 lx0Var = lx0.f363a;
                        str8 = lx0.d("/sys/class/power_supply/main/constant_charge_current_max");
                    } else {
                        lx0 lx0Var2 = lx0.f363a;
                        y61 a2 = lx0.a(new String[]{"/sys/class/xm_power/charger/charger_thermal/wired_chg_curr", "/sys/class/power_supply/battery/constant_charge_current_max", "/sys/class/power_supply/battery/constant_charge_current"});
                        if (a2 == null || (str8 = (String) a2.d) == null) {
                            str8 = "";
                        }
                    }
                    if (str8.length() > 3) {
                        String substring3 = str8.substring(0, str8.length() - 3);
                        xk1.z(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                        str8 = substring3.concat("mA");
                    } else if (str8.length() > 0) {
                        try {
                            if (Integer.parseInt(str8) == 0) {
                                str8 = "0";
                            }
                        } catch (Exception unused) {
                        }
                    } else {
                        str8 = "?mA";
                    }
                    ed1Var2.c = str8;
                }
                ed1 ed1Var3 = (ed1) obj9;
                activityChargeControl2.G.getClass();
                lx0 lx0Var3 = lx0.f363a;
                y61 a3 = lx0.a(new String[]{"/sys/class/power_supply/bms/uevent", "/sys/class/power_supply/battery/uevent"});
                if (a3 == null || (str = (String) a3.d) == null) {
                    str = "";
                }
                String language = Locale.getDefault().getLanguage();
                xk1.z(language, "getDefault().language");
                boolean d2 = am1.d2(language, "zh");
                List list4 = ud0.c;
                String str9 = "当前电压 = ";
                Object obj13 = "1";
                Object obj14 = "0";
                String str10 = "℃";
                if (d2) {
                    Pattern compile = Pattern.compile("\n");
                    xk1.z(compile, "compile(pattern)");
                    am1.u2(0);
                    Matcher matcher = compile.matcher(str);
                    if (matcher.find()) {
                        str2 = "nativePattern.matcher(in…).replaceAll(replacement)";
                        str3 = "compile(pattern)";
                        ArrayList arrayList = new ArrayList(10);
                        activityChargeControl = activityChargeControl2;
                        int i3 = 0;
                        while (true) {
                            arrayList.add(str.subSequence(i3, matcher.start()).toString());
                            i3 = matcher.end();
                            if (matcher.find()) {
                                obj14 = obj14;
                                str9 = str9;
                                str2 = str2;
                                obj12 = obj12;
                                activityChargeControl = activityChargeControl;
                                str10 = str10;
                            } else {
                                arrayList.add(str.subSequence(i3, str.length()).toString());
                                list = arrayList;
                            }
                        }
                    } else {
                        list = xk1.D0(str.toString());
                        str3 = "compile(pattern)";
                        str2 = "nativePattern.matcher(in…).replaceAll(replacement)";
                        activityChargeControl = activityChargeControl2;
                    }
                    if (!list.isEmpty()) {
                        ListIterator listIterator = list.listIterator(list.size());
                        while (listIterator.hasPrevious()) {
                            if (((String) listIterator.previous()).length() != 0) {
                                list2 = ww.M2(list, listIterator.nextIndex() + 1);
                                String[] strArr2 = (String[]) list2.toArray(new String[0]);
                                StringBuilder sb3 = new StringBuilder();
                                length = strArr2.length;
                                str4 = "";
                                i = 0;
                                int i4 = 0;
                                while (i < length) {
                                    int i5 = length;
                                    String str11 = strArr2[i];
                                    String[] strArr3 = strArr2;
                                    try {
                                        obj4 = obj12;
                                    } catch (Exception unused2) {
                                        ed1Var = ed1Var3;
                                        obj4 = obj12;
                                    }
                                    if (am1.z2(str11, "POWER_SUPPLY_CHARGE_FULL=")) {
                                        try {
                                            sb3.append("充满容量 = ");
                                            ed1Var = ed1Var3;
                                        } catch (Exception unused3) {
                                            ed1Var = ed1Var3;
                                        }
                                        try {
                                            String substring4 = str11.substring(25, 29);
                                            xk1.z(substring4, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(substring4);
                                            if (i4 == 0) {
                                                String substring5 = str11.substring(25, str11.length());
                                                xk1.z(substring5, "this as java.lang.String…ing(startIndex, endIndex)");
                                                i4 = substring5.length();
                                            }
                                            sb3.append("mAh");
                                        } catch (Exception unused4) {
                                            sb3.append("\n");
                                            i++;
                                            length = i5;
                                            strArr2 = strArr3;
                                            obj12 = obj4;
                                            ed1Var3 = ed1Var;
                                        }
                                    } else {
                                        ed1Var = ed1Var3;
                                        if (am1.z2(str11, "POWER_SUPPLY_CHARGE_FULL_DESIGN=")) {
                                            sb3.append("设计容量 = ");
                                            String substring6 = str11.substring(32, 36);
                                            xk1.z(substring6, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(substring6);
                                            sb3.append("mAh");
                                            String substring7 = str11.substring(32, str11.length());
                                            xk1.z(substring7, "this as java.lang.String…ing(startIndex, endIndex)");
                                            i4 = substring7.length();
                                        } else if (am1.z2(str11, "POWER_SUPPLY_TEMP=")) {
                                            sb3.append("电池温度 = ");
                                            String substring8 = str11.substring(18, str11.length());
                                            xk1.z(substring8, "this as java.lang.String…ing(startIndex, endIndex)");
                                            String str12 = am1.d2(substring8, "-") ? "-" : "";
                                            String t2 = am1.t2(substring8, "-", "");
                                            sb3.append(str12);
                                            if (t2.length() >= 3) {
                                                xk1.z(t2.substring(0, 3), "this as java.lang.String…ing(startIndex, endIndex)");
                                                valueOf = Float.valueOf(Integer.parseInt(r0) / 10.0f);
                                            } else {
                                                String substring9 = t2.substring(0, 2);
                                                xk1.z(substring9, "this as java.lang.String…ing(startIndex, endIndex)");
                                                valueOf = Integer.valueOf(Integer.parseInt(substring9));
                                            }
                                            sb3.append(valueOf);
                                            sb3.append(str10);
                                        } else if (am1.z2(str11, "POWER_SUPPLY_TEMP_WARM=")) {
                                            sb3.append("警戒温度 = ");
                                            String substring10 = str11.substring(23, str11.length());
                                            xk1.z(substring10, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(Integer.parseInt(substring10) / 10);
                                            sb3.append(str10);
                                        } else if (am1.z2(str11, "POWER_SUPPLY_TEMP_COOL=")) {
                                            sb3.append("低温温度 = ");
                                            String substring11 = str11.substring(23, str11.length());
                                            xk1.z(substring11, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(Integer.parseInt(substring11) / 10);
                                            sb3.append(str10);
                                        } else if (am1.z2(str11, "POWER_SUPPLY_VOLTAGE_NOW=")) {
                                            sb3.append(str9);
                                            String substring12 = str11.substring(25, str11.length());
                                            xk1.z(substring12, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(rs.k(substring12));
                                        } else if (am1.z2(str11, "POWER_SUPPLY_VOLTAGE_MAX_DESIGN=")) {
                                            sb3.append("设计电压 = ");
                                            String substring13 = str11.substring(32, str11.length());
                                            xk1.z(substring13, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(rs.k(substring13));
                                        } else if (am1.z2(str11, "POWER_SUPPLY_VOLTAGE_MIN=")) {
                                            sb3.append("最小电压 = ");
                                            String substring14 = str11.substring(25, str11.length());
                                            xk1.z(substring14, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(rs.k(substring14));
                                        } else if (am1.z2(str11, "POWER_SUPPLY_VOLTAGE_MAX=")) {
                                            sb3.append("最大电压 = ");
                                            String substring15 = str11.substring(25, str11.length());
                                            xk1.z(substring15, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(rs.k(substring15));
                                        } else if (am1.z2(str11, "POWER_SUPPLY_BATTERY_TYPE=")) {
                                            sb3.append("电池类型 = ");
                                            String substring16 = str11.substring(26, str11.length());
                                            xk1.z(substring16, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(substring16);
                                        } else if (am1.z2(str11, "POWER_SUPPLY_TECHNOLOGY=")) {
                                            sb3.append("电池技术 = ");
                                            String substring17 = str11.substring(24, str11.length());
                                            xk1.z(substring17, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(substring17);
                                        } else if (am1.z2(str11, "POWER_SUPPLY_CYCLE_COUNT=")) {
                                            sb3.append("循环次数 = ");
                                            String substring18 = str11.substring(25, str11.length());
                                            xk1.z(substring18, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(substring18);
                                        } else if (am1.z2(str11, "POWER_SUPPLY_CONSTANT_CHARGE_VOLTAGE=")) {
                                            sb3.append("充电电压 = ");
                                            String substring19 = str11.substring(37, str11.length());
                                            xk1.z(substring19, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(rs.k(substring19));
                                        } else if (am1.z2(str11, "POWER_SUPPLY_CAPACITY=")) {
                                            sb3.append("电池电量 = ");
                                            String substring20 = str11.substring(22, str11.length());
                                            xk1.z(substring20, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(substring20);
                                            sb3.append("%");
                                        } else if (am1.z2(str11, "POWER_SUPPLY_MODEL_NAME=")) {
                                            sb3.append("模块/型号 = ");
                                            String substring21 = str11.substring(24, str11.length());
                                            xk1.z(substring21, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(substring21);
                                        } else if (am1.z2(str11, "POWER_SUPPLY_CHARGE_TYPE=")) {
                                            sb3.append("充电类型 = ");
                                            String substring22 = str11.substring(25, str11.length());
                                            xk1.z(substring22, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(substring22);
                                        } else if (am1.z2(str11, "POWER_SUPPLY_RESISTANCE_NOW=")) {
                                            sb3.append("电阻/阻值 = ");
                                            String substring23 = str11.substring(28, str11.length());
                                            xk1.z(substring23, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb3.append(substring23);
                                        } else {
                                            if (am1.z2(str11, "POWER_SUPPLY_CURRENT_NOW=")) {
                                                substring = str11.substring(25, str11.length());
                                                xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                            } else {
                                                if (am1.z2(str11, "POWER_SUPPLY_CONSTANT_CHARGE_CURRENT=") && str4.length() == 0) {
                                                    substring = str11.substring(37, str11.length());
                                                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                                }
                                                i++;
                                                length = i5;
                                                strArr2 = strArr3;
                                                obj12 = obj4;
                                                ed1Var3 = ed1Var;
                                            }
                                            str4 = substring;
                                            i++;
                                            length = i5;
                                            strArr2 = strArr3;
                                            obj12 = obj4;
                                            ed1Var3 = ed1Var;
                                        }
                                    }
                                    sb3.append("\n");
                                    i++;
                                    length = i5;
                                    strArr2 = strArr3;
                                    obj12 = obj4;
                                    ed1Var3 = ed1Var;
                                }
                                ed1 ed1Var4 = ed1Var3;
                                obj = obj12;
                                if (str4.length() > 0 || i4 == 0) {
                                    obj2 = "POWER_SUPPLY_CURRENT_NOW=";
                                    str5 = str10;
                                } else {
                                    if (i4 >= 5) {
                                        String str13 = Build.MANUFACTURER;
                                        if (str13 != null) {
                                            Locale locale = Locale.ROOT;
                                            str6 = dl1.l(locale, "ROOT", str13, locale, "this as java.lang.String).toLowerCase(locale)");
                                        } else {
                                            str6 = null;
                                        }
                                        if (!xk1.g(str6, "oneplus") && !xk1.g(str6, "oppo") && !xk1.g(str6, "realme")) {
                                            obj3 = "POWER_SUPPLY_CURRENT_NOW=";
                                            double d = i4 - 4;
                                            str5 = str10;
                                            parseInt = (int) (Integer.parseInt(str4) / Math.pow(10.0d, d));
                                            sb3.insert(0, "放电速度 = " + parseInt + "mA\n");
                                            obj2 = obj3;
                                        }
                                    }
                                    obj3 = "POWER_SUPPLY_CURRENT_NOW=";
                                    str5 = str10;
                                    parseInt = Integer.parseInt(str4);
                                    sb3.insert(0, "放电速度 = " + parseInt + "mA\n");
                                    obj2 = obj3;
                                }
                                sb = sb3.toString();
                                xk1.z(sb, "stringBuilder.toString()");
                                ed1Var3 = ed1Var4;
                                obj5 = obj2;
                            }
                        }
                    }
                    list2 = list4;
                    String[] strArr22 = (String[]) list2.toArray(new String[0]);
                    StringBuilder sb32 = new StringBuilder();
                    length = strArr22.length;
                    str4 = "";
                    i = 0;
                    int i42 = 0;
                    while (i < length) {
                    }
                    ed1 ed1Var42 = ed1Var3;
                    obj = obj12;
                    if (str4.length() > 0) {
                    }
                    obj2 = "POWER_SUPPLY_CURRENT_NOW=";
                    str5 = str10;
                    sb = sb32.toString();
                    xk1.z(sb, "stringBuilder.toString()");
                    ed1Var3 = ed1Var42;
                    obj5 = obj2;
                } else {
                    Pattern compile2 = Pattern.compile("POWER_SUPPLY_");
                    xk1.z(compile2, "compile(pattern)");
                    sb = compile2.matcher(str).replaceAll("");
                    xk1.z(sb, "nativePattern.matcher(in…).replaceAll(replacement)");
                    str3 = "compile(pattern)";
                    obj = obj12;
                    str2 = "nativePattern.matcher(in…).replaceAll(replacement)";
                    activityChargeControl = activityChargeControl2;
                    obj5 = "POWER_SUPPLY_CURRENT_NOW=";
                    str5 = "℃";
                }
                ed1Var3.c = sb;
                ed1 ed1Var5 = (ed1) obj;
                ActivityChargeControl activityChargeControl3 = activityChargeControl;
                activityChargeControl3.G.getClass();
                lx0 lx0Var4 = lx0.f363a;
                String d3 = lx0.d("/sys/class/power_supply/usb/uevent");
                String language2 = Locale.getDefault().getLanguage();
                xk1.z(language2, "getDefault().language");
                if (am1.d2(language2, "zh")) {
                    Pattern compile3 = Pattern.compile("\n");
                    xk1.z(compile3, str3);
                    xk1.A(d3, "input");
                    am1.u2(0);
                    Matcher matcher2 = compile3.matcher(d3);
                    if (matcher2.find()) {
                        ArrayList arrayList2 = new ArrayList(10);
                        int i6 = 0;
                        do {
                            arrayList2.add(d3.subSequence(i6, matcher2.start()).toString());
                            i6 = matcher2.end();
                        } while (matcher2.find());
                        arrayList2.add(d3.subSequence(i6, d3.length()).toString());
                        list3 = arrayList2;
                    } else {
                        list3 = xk1.D0(d3.toString());
                    }
                    if (!list3.isEmpty()) {
                        ListIterator listIterator2 = list3.listIterator(list3.size());
                        while (true) {
                            if (listIterator2.hasPrevious()) {
                                if (((String) listIterator2.previous()).length() != 0) {
                                    list4 = ww.M2(list3, listIterator2.nextIndex() + 1);
                                }
                            }
                        }
                    }
                    int i7 = 0;
                    String[] strArr4 = (String[]) list4.toArray(new String[0]);
                    StringBuilder sb4 = new StringBuilder();
                    int length2 = strArr4.length;
                    boolean z = false;
                    float f = 0.0f;
                    float f2 = 0.0f;
                    ?? r6 = obj5;
                    while (i7 < length2) {
                        int i8 = length2;
                        String str14 = strArr4[i7];
                        try {
                        } catch (Exception unused5) {
                            strArr = strArr4;
                        }
                        if (am1.z2(str14, "POWER_SUPPLY_VOLTAGE_NOW=")) {
                            sb4.append(str9);
                            strArr = strArr4;
                            try {
                                substring2 = str14.substring(25, str14.length());
                            } catch (Exception unused6) {
                                str7 = str9;
                                obj6 = r6;
                                obj7 = obj13;
                                obj8 = obj14;
                                sb4.append("\n");
                                i7++;
                                obj14 = obj8;
                                obj13 = obj7;
                                length2 = i8;
                                strArr4 = strArr;
                                str9 = str7;
                                r6 = obj6;
                            }
                            try {
                                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                String k = rs.k(substring2);
                                f = Float.parseFloat(am1.t2(k, "v", ""));
                                sb4.append(k);
                                str7 = str9;
                                obj6 = r6;
                                obj7 = obj13;
                                obj8 = obj14;
                                r6 = 25;
                            } catch (Exception unused7) {
                                str7 = str9;
                                obj6 = r6;
                                obj7 = obj13;
                                obj8 = obj14;
                                sb4.append("\n");
                                i7++;
                                obj14 = obj8;
                                obj13 = obj7;
                                length2 = i8;
                                strArr4 = strArr;
                                str9 = str7;
                                r6 = obj6;
                            }
                        } else {
                            strArr = strArr4;
                            str7 = str9;
                            if (am1.z2(str14, "POWER_SUPPLY_CURRENT_MAX=")) {
                                try {
                                    try {
                                        xk1.z(str14.substring(25, str14.length()), "this as java.lang.String…ing(startIndex, endIndex)");
                                        parseInt2 = (Integer.parseInt(r0) / 1000) / 1000.0f;
                                    } catch (Exception unused8) {
                                        obj6 = r6;
                                        obj7 = obj13;
                                        obj8 = obj14;
                                        sb4.append("\n");
                                        i7++;
                                        obj14 = obj8;
                                        obj13 = obj7;
                                        length2 = i8;
                                        strArr4 = strArr;
                                        str9 = str7;
                                        r6 = obj6;
                                    }
                                } catch (Exception unused9) {
                                    obj6 = r6;
                                    obj7 = obj13;
                                    obj8 = obj14;
                                    sb4.append("\n");
                                    i7++;
                                    obj14 = obj8;
                                    obj13 = obj7;
                                    length2 = i8;
                                    strArr4 = strArr;
                                    str9 = str7;
                                    r6 = obj6;
                                }
                                if (parseInt2 > 0.0f) {
                                    sb4.append("最大电流 = ");
                                    sb4.append(parseInt2);
                                    sb4.append("A");
                                    obj6 = r6;
                                    obj8 = obj14;
                                    obj7 = obj13;
                                } else {
                                    obj6 = r6;
                                    obj7 = obj13;
                                    obj8 = obj14;
                                    i7++;
                                    obj14 = obj8;
                                    obj13 = obj7;
                                    length2 = i8;
                                    strArr4 = strArr;
                                    str9 = str7;
                                    r6 = obj6;
                                }
                            } else {
                                if (am1.z2(str14, "POWER_SUPPLY_TYPE=")) {
                                    sb4.append("充电协议 = ");
                                    try {
                                        String substring24 = str14.substring(18, str14.length());
                                        xk1.z(substring24, "this as java.lang.String…ing(startIndex, endIndex)");
                                        sb4.append(substring24);
                                    } catch (Exception unused10) {
                                        obj6 = r6;
                                        obj7 = obj13;
                                        obj8 = obj14;
                                        sb4.append("\n");
                                        i7++;
                                        obj14 = obj8;
                                        obj13 = obj7;
                                        length2 = i8;
                                        strArr4 = strArr;
                                        str9 = str7;
                                        r6 = obj6;
                                    }
                                } else {
                                    try {
                                    } catch (Exception unused11) {
                                        obj6 = r6;
                                        obj7 = obj13;
                                        obj8 = obj14;
                                        sb4.append("\n");
                                        i7++;
                                        obj14 = obj8;
                                        obj13 = obj7;
                                        length2 = i8;
                                        strArr4 = strArr;
                                        str9 = str7;
                                        r6 = obj6;
                                    }
                                    if (am1.z2(str14, "POWER_SUPPLY_PD_VOLTAGE_MAX=")) {
                                        sb4.append("最大电压(PD) = ");
                                        String substring25 = str14.substring(28, str14.length());
                                        xk1.z(substring25, "this as java.lang.String…ing(startIndex, endIndex)");
                                        sb4.append(rs.k(substring25));
                                    } else if (am1.z2(str14, "POWER_SUPPLY_CONNECTOR_TEMP=")) {
                                        sb4.append("接口温度 = ");
                                        xk1.z(str14.substring(28, str14.length()), "this as java.lang.String…ing(startIndex, endIndex)");
                                        sb4.append(Integer.parseInt(r0) / 10.0f);
                                        sb4.append(str5);
                                    } else if (am1.z2(str14, "POWER_SUPPLY_PD_VOLTAGE_MIN=")) {
                                        sb4.append("最小电压(PD) = ");
                                        String substring26 = str14.substring(28, str14.length());
                                        xk1.z(substring26, "this as java.lang.String…ing(startIndex, endIndex)");
                                        sb4.append(rs.k(substring26));
                                    } else if (am1.z2(str14, r6)) {
                                        sb4.append("当前电流 = ");
                                        try {
                                            String substring27 = str14.substring(25, str14.length());
                                            xk1.z(substring27, "this as java.lang.String…ing(startIndex, endIndex)");
                                            sb4.append(substring27);
                                        } catch (Exception unused12) {
                                            obj6 = r6;
                                            obj7 = obj13;
                                            obj8 = obj14;
                                            sb4.append("\n");
                                            i7++;
                                            obj14 = obj8;
                                            obj13 = obj7;
                                            length2 = i8;
                                            strArr4 = strArr;
                                            str9 = str7;
                                            r6 = obj6;
                                        }
                                    } else {
                                        if (am1.z2(str14, "POWER_SUPPLY_PD_CURRENT_MAX=")) {
                                            xk1.z(str14.substring(28, str14.length()), "this as java.lang.String…ing(startIndex, endIndex)");
                                            float parseInt3 = (Integer.parseInt(r0) / 1000) / 1000.0f;
                                            if (parseInt3 > 0.0f) {
                                                sb4.append("最大电流(PD) = ");
                                                sb4.append(parseInt3);
                                                sb4.append("A");
                                            }
                                        } else if (am1.z2(str14, "POWER_SUPPLY_INPUT_CURRENT_NOW=")) {
                                            xk1.z(str14.substring(31, str14.length()), "this as java.lang.String…ing(startIndex, endIndex)");
                                            f2 = (Integer.parseInt(r0) / 1000) / 1000.0f;
                                        } else {
                                            if (am1.z2(str14, "POWER_SUPPLY_QUICK_CHARGE_TYPE=")) {
                                                sb4.append("快充类型 = ");
                                                String substring28 = str14.substring(31, str14.length());
                                                xk1.z(substring28, "this as java.lang.String…ing(startIndex, endIndex)");
                                                Object obj15 = obj14;
                                                try {
                                                    if (xk1.g(substring28, obj15)) {
                                                        sb4.append("慢速充电");
                                                    } else {
                                                        sb4.append("类型");
                                                        sb4.append(substring28);
                                                    }
                                                    obj8 = obj15;
                                                } catch (Exception unused13) {
                                                    obj8 = obj15;
                                                    obj6 = r6;
                                                    obj7 = obj13;
                                                    sb4.append("\n");
                                                    i7++;
                                                    obj14 = obj8;
                                                    obj13 = obj7;
                                                    length2 = i8;
                                                    strArr4 = strArr;
                                                    str9 = str7;
                                                    r6 = obj6;
                                                }
                                            } else {
                                                obj8 = obj14;
                                                try {
                                                } catch (Exception unused14) {
                                                    obj6 = r6;
                                                    obj7 = obj13;
                                                    sb4.append("\n");
                                                    i7++;
                                                    obj14 = obj8;
                                                    obj13 = obj7;
                                                    length2 = i8;
                                                    strArr4 = strArr;
                                                    str9 = str7;
                                                    r6 = obj6;
                                                }
                                                if (am1.z2(str14, "POWER_SUPPLY_REAL_TYPE=")) {
                                                    sb4.append("输电协议 = ");
                                                    String substring29 = str14.substring(23, str14.length());
                                                    xk1.z(substring29, "this as java.lang.String…ing(startIndex, endIndex)");
                                                    sb4.append(substring29);
                                                } else if (am1.z2(str14, "POWER_SUPPLY_HVDCP3_TYPE=")) {
                                                    try {
                                                        sb4.append("高压快充 = ");
                                                        obj6 = r6;
                                                        try {
                                                            String substring30 = str14.substring(25, str14.length());
                                                            xk1.z(substring30, "this as java.lang.String…ing(startIndex, endIndex)");
                                                            if (xk1.g(substring30, obj8)) {
                                                                sb4.append("否");
                                                            } else {
                                                                sb4.append("类型");
                                                                sb4.append(substring30);
                                                            }
                                                            obj7 = obj13;
                                                        } catch (Exception unused15) {
                                                            obj7 = obj13;
                                                            sb4.append("\n");
                                                            i7++;
                                                            obj14 = obj8;
                                                            obj13 = obj7;
                                                            length2 = i8;
                                                            strArr4 = strArr;
                                                            str9 = str7;
                                                            r6 = obj6;
                                                        }
                                                    } catch (Exception unused16) {
                                                        obj6 = r6;
                                                    }
                                                } else {
                                                    obj6 = r6;
                                                    if (am1.z2(str14, "POWER_SUPPLY_PD_AUTHENTICATION=")) {
                                                        sb4.append("PD认证 = ");
                                                        String substring31 = str14.substring(31, str14.length());
                                                        xk1.z(substring31, "this as java.lang.String…ing(startIndex, endIndex)");
                                                        obj7 = obj13;
                                                        try {
                                                            z = xk1.g(substring31, obj7);
                                                            sb4.append(z ? "已认证" : "未认证");
                                                        } catch (Exception unused17) {
                                                            sb4.append("\n");
                                                            i7++;
                                                            obj14 = obj8;
                                                            obj13 = obj7;
                                                            length2 = i8;
                                                            strArr4 = strArr;
                                                            str9 = str7;
                                                            r6 = obj6;
                                                        }
                                                    } else {
                                                        obj7 = obj13;
                                                        i7++;
                                                        obj14 = obj8;
                                                        obj13 = obj7;
                                                        length2 = i8;
                                                        strArr4 = strArr;
                                                        str9 = str7;
                                                        r6 = obj6;
                                                    }
                                                }
                                            }
                                            obj6 = r6;
                                            obj7 = obj13;
                                        }
                                        obj6 = r6;
                                        obj7 = obj13;
                                        obj8 = obj14;
                                        i7++;
                                        obj14 = obj8;
                                        obj13 = obj7;
                                        length2 = i8;
                                        strArr4 = strArr;
                                        str9 = str7;
                                        r6 = obj6;
                                    }
                                }
                                obj6 = r6;
                                obj8 = obj14;
                                obj7 = obj13;
                            }
                        }
                        sb4.append("\n");
                        i7++;
                        obj14 = obj8;
                        obj13 = obj7;
                        length2 = i8;
                        strArr4 = strArr;
                        str9 = str7;
                        r6 = obj6;
                    }
                    if (!z && f > 0.0f) {
                        float f3 = f2;
                        if (f3 > 0.0f) {
                            sb4.append("当前电流 = ");
                            sb4.append(f3);
                            sb4.append("A\n参考功率 = ");
                            sb4.append(((int) (100 * (f * f3))) / 100.0f);
                            sb4.append("W");
                        }
                    }
                    sb2 = sb4.toString();
                    xk1.z(sb2, "stringBuilder.toString()");
                } else {
                    Pattern compile4 = Pattern.compile("POWER_SUPPLY_");
                    xk1.z(compile4, str3);
                    xk1.A(d3, "input");
                    sb2 = compile4.matcher(d3).replaceAll("");
                    xk1.z(sb2, str2);
                }
                ed1Var5.c = sb2;
                q30.K0(q30.b(za0.b), null, new w5(activityChargeControl3, null), 3);
                fq fqVar = Scene.e;
                nv1.M(new v1(activityChargeControl3, (ed1) obj10, ed1Var3, ed1Var5, zc1Var, zc1Var2, 2));
                break;
            default:
                fq fqVar2 = Scene.e;
                nv1.M(new w1((cd1) obj11, (Button) obj10, (Timer) obj9, (ActivityStartSplash) obj12, 4));
                break;
        }
    }
}
