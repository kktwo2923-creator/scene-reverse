package a;

import android.content.SharedPreferences;
import android.os.Build;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ZramMMStat;
import com.omarea.model.ZramWriteBackStat;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.ui.ZRamStateView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivitySwap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ch extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivitySwap e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ch(ActivitySwap activitySwap, int i) {
        super(0);
        this.d = i;
        this.e = activitySwap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0583 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0663  */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        String str;
        ArrayList arrayList;
        String str2;
        String str3;
        String str4;
        String obj;
        Iterator it;
        ArrayList arrayList2;
        String str5;
        String str6;
        String str7;
        ZramWriteBackStat zramWriteBackStat;
        List list;
        String str8;
        String str9;
        String f;
        String m;
        String str10;
        String obj2;
        String str11;
        final String str12;
        int i;
        int size;
        int i2;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String property;
        int i3 = this.d;
        ActivitySwap activitySwap = this.e;
        switch (i3) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                activitySwap.Q.getClass();
                final boolean d2 = am1.d2(lx0.d("/proc/swaps"), "/block/zram0");
                lx0 lx0Var = lx0.f363a;
                String d = lx0.d("/proc/sys/vm/swappiness");
                String d3 = lx0.d("/proc/sys/vm/watermark_scale_factor");
                final String d4 = lx0.d("/proc/meminfo");
                sm1 sm1Var = activitySwap.Q;
                final boolean e = sm1Var.e();
                final String d5 = sm1Var.d();
                ArrayList c = sm1.c();
                final String d6 = lx0.d("/proc/sys/vm/extra_free_kbytes");
                final String a2 = sm1.a();
                if (mz.p("/proc/zraminfo")) {
                    obj = lx0.d("/proc/zraminfo");
                    str = "/block/zram0";
                    arrayList = c;
                    str4 = " ";
                    str2 = d;
                    str3 = d3;
                } else {
                    String str18 = "%";
                    if (sm1Var.b()) {
                        List w2 = am1.w2(lx0.d(sm1Var.f), new String[]{" "}, 0, 6);
                        str2 = d;
                        long j = 1024;
                        long parseLong = (Long.parseLong((String) w2.get(0)) / j) / j;
                        str = "/block/zram0";
                        arrayList = c;
                        long parseLong2 = (Long.parseLong((String) w2.get(1)) / j) / j;
                        long parseLong3 = (Long.parseLong((String) w2.get(2)) / j) / j;
                        String string = activitySwap.getString(R.string.swap_memcompress_stat_format);
                        xk1.z(string, "getString(R.string.swap_memcompress_stat_format)");
                        Object[] objArr = new Object[6];
                        objArr[0] = lx0.d(sm1Var.g);
                        StringBuilder sb = new StringBuilder();
                        sb.append(parseLong);
                        str3 = d3;
                        sb.append("MB");
                        objArr[1] = sb.toString();
                        objArr[2] = parseLong2 + "MB";
                        objArr[3] = parseLong3 + "MB";
                        objArr[4] = parseLong2 > 0 ? dl1.d((int) ((parseLong2 / parseLong) * 100), "%") : "0%";
                        objArr[5] = sm1Var.d();
                        obj = dl1.m(objArr, 6, string, "format(format, *args)");
                        str4 = " ";
                    } else {
                        str = "/block/zram0";
                        arrayList = c;
                        String str19 = " ";
                        str2 = d;
                        str3 = d3;
                        StringBuilder sb2 = new StringBuilder();
                        String d7 = lx0.d("/proc/swaps");
                        String[] strArr = {"zram0", "zram1", "zram2", "zram3"};
                        ArrayList arrayList3 = new ArrayList();
                        for (int i4 = 0; i4 < 4; i4++) {
                            String str20 = strArr[i4];
                            if (am1.d2(d7, str20)) {
                                arrayList3.add(str20);
                            }
                        }
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            String str21 = (String) it2.next();
                            if (arrayList3.size() > 1) {
                                sb2.append("[");
                                sb2.append(str21);
                                sb2.append("]\n");
                            }
                            lx0 lx0Var2 = lx0.f363a;
                            String d8 = lx0.d("/sys/block/" + str21 + "/comp_algorithm");
                            if (am1.d2(d8, "[")) {
                                d8 = d8.substring(am1.j2(d8, "[", 0, false, 6) + 1, am1.n2(d8, "]", 6));
                                xk1.z(d8, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                            String str22 = d8;
                            ZramMMStat m2 = sm1.m(str21);
                            if (m2 != null) {
                                String str23 = m2.getAbnormal() ? "< " : "";
                                String origDataSize = m2.getOrigDataSize();
                                it = it2;
                                String comprDataSize = m2.getComprDataSize();
                                try {
                                    arrayList2 = arrayList3;
                                    str9 = "< ";
                                    str5 = "this as java.lang.String…ing(startIndex, endIndex)";
                                } catch (Exception unused) {
                                    arrayList2 = arrayList3;
                                    str9 = "< ";
                                    str5 = "this as java.lang.String…ing(startIndex, endIndex)";
                                }
                                try {
                                    f = (((Long.parseLong(comprDataSize) * 1000) / Long.parseLong(origDataSize)) / 10.0d) + str18;
                                } catch (Exception unused2) {
                                    f = wk1.f(comprDataSize, "/", origDataSize);
                                    String e2 = wk1.e(str23, f);
                                    m2.setOrigDataSize(ActivitySwap.v(m2.getOrigDataSize()));
                                    if (!m2.getAbnormal()) {
                                    }
                                    m2.setComprDataSize(r13 + ActivitySwap.v(m2.getComprDataSize()));
                                    m2.setMemUsed(ActivitySwap.v(m2.getMemUsed()));
                                    m2.setMemLimit(!xk1.g(m2.getMemLimit(), "0") ? "∞" : ActivitySwap.v(m2.getMemLimit()));
                                    if (m2.getMemUsedMax().length() <= 0) {
                                    }
                                    sb2.append(m);
                                    if (xk1.g(str21, "zram0")) {
                                    }
                                    String str24 = str19;
                                    str6 = str18;
                                    str7 = str24;
                                    zramWriteBackStat = null;
                                    if (zramWriteBackStat == null) {
                                    }
                                    sb2.append("\n\n");
                                    it2 = it;
                                    arrayList3 = arrayList2;
                                    String str25 = str6;
                                    str19 = str7;
                                    str18 = str25;
                                }
                                String e22 = wk1.e(str23, f);
                                m2.setOrigDataSize(ActivitySwap.v(m2.getOrigDataSize()));
                                String str26 = !m2.getAbnormal() ? str9 : "";
                                m2.setComprDataSize(str26 + ActivitySwap.v(m2.getComprDataSize()));
                                m2.setMemUsed(ActivitySwap.v(m2.getMemUsed()));
                                m2.setMemLimit(!xk1.g(m2.getMemLimit(), "0") ? "∞" : ActivitySwap.v(m2.getMemLimit()));
                                if (m2.getMemUsedMax().length() <= 0) {
                                    m2.setMemUsedMax(ActivitySwap.v(m2.getMemUsedMax()));
                                    String string2 = activitySwap.getString(R.string.swap_zram_stat_format);
                                    xk1.z(string2, "getString(R.string.swap_zram_stat_format)");
                                    m = dl1.m(new Object[]{str22, m2.getOrigDataSize(), m2.getComprDataSize(), m2.getMemUsed(), m2.getMemUsedMax(), m2.getMemLimit(), e22}, 7, string2, "format(format, *args)");
                                } else {
                                    String string3 = activitySwap.getString(R.string.swap_zram_stat_format2);
                                    xk1.z(string3, "getString(R.string.swap_zram_stat_format2)");
                                    m = dl1.m(new Object[]{str22, m2.getOrigDataSize(), m2.getComprDataSize(), m2.getMemUsed(), m2.getMemLimit(), e22}, 6, string3, "format(format, *args)");
                                }
                                sb2.append(m);
                            } else {
                                it = it2;
                                arrayList2 = arrayList3;
                                str5 = "this as java.lang.String…ing(startIndex, endIndex)";
                            }
                            if (xk1.g(str21, "zram0")) {
                                lx0 lx0Var3 = lx0.f363a;
                                if (lx0.a(new String[]{sm1Var.c, sm1Var.d, sm1Var.e}) != null) {
                                    zramWriteBackStat = new ZramWriteBackStat();
                                    zramWriteBackStat.setBackingDev(sm1Var.k());
                                    String obj3 = am1.D2(lx0.d("/sys/block/zram0/bd_stat")).toString();
                                    Pattern compile = Pattern.compile(" +");
                                    xk1.z(compile, "compile(pattern)");
                                    xk1.A(obj3, "input");
                                    am1.u2(0);
                                    Matcher matcher = compile.matcher(obj3);
                                    if (matcher.find()) {
                                        ArrayList arrayList4 = new ArrayList(10);
                                        int i5 = 0;
                                        while (true) {
                                            arrayList4.add(obj3.subSequence(i5, matcher.start()).toString());
                                            i5 = matcher.end();
                                            if (matcher.find()) {
                                                str19 = str19;
                                                str18 = str18;
                                            } else {
                                                arrayList4.add(obj3.subSequence(i5, obj3.length()).toString());
                                                list = arrayList4;
                                            }
                                        }
                                    } else {
                                        list = xk1.D0(obj3.toString());
                                    }
                                    if (list.size() != 3) {
                                        String str27 = Build.MANUFACTURER;
                                        xk1.z(str27, "MANUFACTURER");
                                        Locale locale = Locale.ENGLISH;
                                        if (!xk1.g(dl1.l(locale, "ENGLISH", str27, locale, "this as java.lang.String).toLowerCase(locale)"), "xiaomi") || list.size() <= 3) {
                                            y61 a3 = lx0.a(new String[]{"/sys/class/block/zram0/zram_wb/stat_readable", "/sys/block/zram0/smartswap_meminfo", "/sys/block/zram0/hybridswap_meminfo"});
                                            if (a3 != null) {
                                                Object obj4 = a3.c;
                                                boolean g = xk1.g(obj4, "/sys/class/block/zram0/zram_wb/stat_readable");
                                                Object obj5 = a3.d;
                                                if (g) {
                                                    ?? r11 = 0;
                                                    Iterator it3 = am1.w2((CharSequence) obj5, new String[]{"\n"}, 0, 6).iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            String str28 = (String) it3.next();
                                                            if (am1.z2(str28, "orig_in_backing_dev")) {
                                                                String obj6 = am1.D2((String) am1.w2(str28, new String[]{":"}, r11, 6).get(1)).toString();
                                                                str8 = str19;
                                                                String substring = obj6.substring(r11, am1.j2(obj6, str8, r11, r11, 6));
                                                                xk1.z(substring, str5);
                                                                str6 = str18;
                                                                zramWriteBackStat.setBacked((int) (Long.parseLong(substring) / 1024));
                                                            } else {
                                                                r11 = 0;
                                                            }
                                                        } else {
                                                            str8 = str19;
                                                            str6 = str18;
                                                        }
                                                    }
                                                    str7 = str8;
                                                } else {
                                                    String str29 = str5;
                                                    String str30 = str19;
                                                    str6 = str18;
                                                    str7 = str30;
                                                    if (xk1.g(obj4, "/sys/block/zram0/smartswap_meminfo") || xk1.g(obj4, "/sys/block/zram0/hybridswap_meminfo")) {
                                                        Iterator it4 = am1.w2((CharSequence) obj5, new String[]{"\n"}, 0, 6).iterator();
                                                        while (true) {
                                                            if (it4.hasNext()) {
                                                                String str31 = (String) it4.next();
                                                                if (am1.z2(str31, "ESU_O")) {
                                                                    String obj7 = am1.D2((String) am1.w2(str31, new String[]{":"}, 0, 6).get(1)).toString();
                                                                    String substring2 = obj7.substring(0, am1.j2(obj7, str7, 0, false, 6));
                                                                    xk1.z(substring2, str29);
                                                                    zramWriteBackStat.setBacked(Integer.parseInt(substring2));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                String str32 = str19;
                                                str6 = str18;
                                                str7 = str32;
                                            }
                                            if (zramWriteBackStat == null) {
                                                String backingDev = zramWriteBackStat.getBackingDev();
                                                if ((backingDev.length() > 0 && !xk1.g(backingDev, "none")) || zramWriteBackStat.getBackWrites() > 0) {
                                                    if (zramWriteBackStat.getBackWrites() > 0) {
                                                        sb2.append("\n\n");
                                                        String string4 = activitySwap.getString(R.string.swap_zram_writback_stat);
                                                        xk1.z(string4, "getString(R.string.swap_zram_writback_stat)");
                                                        String format = String.format(string4, Arrays.copyOf(new Object[]{zramWriteBackStat.getBackingDev(), Integer.valueOf(zramWriteBackStat.getBacked() / 1024), Integer.valueOf(zramWriteBackStat.getBackReads() / 1024), Integer.valueOf(zramWriteBackStat.getBackWrites() / 1024)}, 4));
                                                        xk1.z(format, "format(format, *args)");
                                                        sb2.append(format);
                                                    } else {
                                                        sb2.append("\n\n");
                                                        String string5 = activitySwap.getString(R.string.swap_zram_extm);
                                                        xk1.z(string5, "getString(R.string.swap_zram_extm)");
                                                        String format2 = String.format(string5, Arrays.copyOf(new Object[]{zramWriteBackStat.getBackingDev(), Integer.valueOf(zramWriteBackStat.getBacked() / 1024)}, 2));
                                                        xk1.z(format2, "format(format, *args)");
                                                        sb2.append(format2);
                                                    }
                                                }
                                            }
                                            sb2.append("\n\n");
                                            it2 = it;
                                            arrayList3 = arrayList2;
                                            String str252 = str6;
                                            str19 = str7;
                                            str18 = str252;
                                        }
                                    }
                                    String str33 = str19;
                                    str6 = str18;
                                    str7 = str33;
                                    zramWriteBackStat.setBacked(Integer.parseInt((String) list.get(0)) * 4);
                                    zramWriteBackStat.setBackReads(Integer.parseInt((String) list.get(1)) * 4);
                                    zramWriteBackStat.setBackWrites(Integer.parseInt((String) list.get(2)) * 4);
                                    if (zramWriteBackStat == null) {
                                    }
                                    sb2.append("\n\n");
                                    it2 = it;
                                    arrayList3 = arrayList2;
                                    String str2522 = str6;
                                    str19 = str7;
                                    str18 = str2522;
                                }
                            }
                            String str242 = str19;
                            str6 = str18;
                            str7 = str242;
                            zramWriteBackStat = null;
                            if (zramWriteBackStat == null) {
                            }
                            sb2.append("\n\n");
                            it2 = it;
                            arrayList3 = arrayList2;
                            String str25222 = str6;
                            str19 = str7;
                            str18 = str25222;
                        }
                        str4 = str19;
                        String sb3 = sb2.toString();
                        xk1.z(sb3, "builder.toString()");
                        obj = am1.D2(sb3).toString();
                    }
                }
                int f2 = sm1Var.f();
                try {
                    property = System.getProperty("vtools.swap.loop");
                } catch (Exception unused3) {
                }
                if (property != null && property.length() != 0) {
                    obj2 = am1.E2(property).toString();
                    str10 = null;
                    str11 = (String) ww.E2(am1.w2(obj2, new String[]{"/"}, 0, 6));
                    if (str11 != null && !am1.d2(str11, "loop")) {
                        str11 = str10;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    String str34 = "used";
                    String str35 = "size";
                    if (activitySwap.U == null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("path", activitySwap.getString(R.string.path));
                        linkedHashMap.put("type", activitySwap.getString(R.string.type));
                        linkedHashMap.put("size", activitySwap.getString(R.string.size));
                        linkedHashMap.put("used", activitySwap.getString(R.string.used));
                        linkedHashMap.put("priority", activitySwap.getString(R.string.order));
                        activitySwap.U = linkedHashMap;
                    }
                    LinkedHashMap linkedHashMap2 = activitySwap.U;
                    xk1.x(linkedHashMap2);
                    arrayList5.add(linkedHashMap2);
                    final bd1 bd1Var = new bd1();
                    final bd1 bd1Var2 = new bd1();
                    if (d2) {
                        str12 = obj;
                        i = 0;
                    } else {
                        i = sm1.h();
                        str12 = obj;
                    }
                    final bd1 bd1Var3 = new bd1();
                    size = arrayList.size();
                    final int i6 = i;
                    i2 = 1;
                    while (i2 < size) {
                        int i7 = size;
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        int i8 = f2;
                        ArrayList arrayList6 = arrayList;
                        ActivitySwap activitySwap2 = activitySwap;
                        String str36 = str4;
                        ArrayList Q2 = ww.Q2(am1.w2((CharSequence) arrayList6.get(i2), new String[]{str4}, 0, 6));
                        String str37 = (String) Q2.get(0);
                        linkedHashMap3.put("path", str37);
                        linkedHashMap3.put("type", Q2.get(1));
                        String str38 = (String) Q2.get(2);
                        try {
                            str13 = str34;
                            try {
                                str38 = String.valueOf(Long.parseLong(str38) / 1024);
                            } catch (Exception unused4) {
                            }
                        } catch (Exception unused5) {
                            str13 = str34;
                        }
                        String str39 = str38;
                        linkedHashMap3.put(str35, str39);
                        String str40 = (String) Q2.get(3);
                        try {
                            str14 = str40;
                            str15 = str35;
                            try {
                                str16 = String.valueOf(Long.parseLong(str40) / 1024);
                            } catch (Exception unused6) {
                                str16 = str14;
                                String str41 = str13;
                                linkedHashMap3.put(str41, str16);
                                linkedHashMap3.put("priority", Q2.get(4));
                                arrayList5.add(linkedHashMap3);
                                if (am1.z2(str37, "/swapfile")) {
                                }
                                str17 = str;
                                bd1Var.c = Float.parseFloat(str39);
                                bd1Var2.c = Float.parseFloat(str39) - Float.parseFloat(str16);
                                i2++;
                                str = str17;
                                str34 = str41;
                                size = i7;
                                activitySwap = activitySwap2;
                                str35 = str15;
                                str4 = str36;
                                f2 = i8;
                                arrayList = arrayList6;
                            }
                        } catch (Exception unused7) {
                            str14 = str40;
                            str15 = str35;
                        }
                        String str412 = str13;
                        linkedHashMap3.put(str412, str16);
                        linkedHashMap3.put("priority", Q2.get(4));
                        arrayList5.add(linkedHashMap3);
                        if (!am1.z2(str37, "/swapfile") || str37.equals("/data/swapfile") || (str11 != null && am1.d2(str37, str11))) {
                            str17 = str;
                            bd1Var.c = Float.parseFloat(str39);
                            bd1Var2.c = Float.parseFloat(str39) - Float.parseFloat(str16);
                        } else {
                            str17 = str;
                            if (am1.z2(str37, str17) || am1.z2(str37, "/dev/block/zram0")) {
                                try {
                                    bd1Var3.c = Float.parseFloat(str39) - Float.parseFloat(str16);
                                } catch (Exception unused8) {
                                }
                            }
                        }
                        i2++;
                        str = str17;
                        str34 = str412;
                        size = i7;
                        activitySwap = activitySwap2;
                        str35 = str15;
                        str4 = str36;
                        f2 = i8;
                        arrayList = arrayList6;
                    }
                    final int i9 = f2;
                    final il ilVar = new il(activitySwap, arrayList5);
                    fq fqVar = Scene.e;
                    final ActivitySwap activitySwap3 = this.e;
                    final String str42 = str2;
                    final String str43 = str3;
                    nv1.M(new Runnable() { // from class: a.bh
                        /* JADX WARN: Removed duplicated region for block: B:34:0x028e  */
                        /* JADX WARN: Removed duplicated region for block: B:38:0x030a A[Catch: Exception -> 0x036b, TRY_ENTER, TryCatch #0 {Exception -> 0x036b, blocks: (B:3:0x005e, B:22:0x01f8, B:23:0x0217, B:26:0x022a, B:29:0x023f, B:31:0x024a, B:32:0x027a, B:35:0x0291, B:38:0x030a, B:40:0x0316, B:42:0x031e, B:43:0x0327, B:44:0x033c, B:46:0x034c, B:48:0x0354, B:49:0x035d, B:52:0x0359, B:53:0x0361, B:54:0x0364, B:55:0x0323, B:56:0x032b, B:57:0x032e, B:58:0x032f, B:60:0x026d, B:61:0x0365, B:62:0x0368, B:63:0x0208, B:67:0x01d6, B:68:0x01e2), top: B:2:0x005e }] */
                        /* JADX WARN: Removed duplicated region for block: B:46:0x034c A[Catch: Exception -> 0x036b, TryCatch #0 {Exception -> 0x036b, blocks: (B:3:0x005e, B:22:0x01f8, B:23:0x0217, B:26:0x022a, B:29:0x023f, B:31:0x024a, B:32:0x027a, B:35:0x0291, B:38:0x030a, B:40:0x0316, B:42:0x031e, B:43:0x0327, B:44:0x033c, B:46:0x034c, B:48:0x0354, B:49:0x035d, B:52:0x0359, B:53:0x0361, B:54:0x0364, B:55:0x0323, B:56:0x032b, B:57:0x032e, B:58:0x032f, B:60:0x026d, B:61:0x0365, B:62:0x0368, B:63:0x0208, B:67:0x01d6, B:68:0x01e2), top: B:2:0x005e }] */
                        /* JADX WARN: Removed duplicated region for block: B:53:0x0361 A[Catch: Exception -> 0x036b, TryCatch #0 {Exception -> 0x036b, blocks: (B:3:0x005e, B:22:0x01f8, B:23:0x0217, B:26:0x022a, B:29:0x023f, B:31:0x024a, B:32:0x027a, B:35:0x0291, B:38:0x030a, B:40:0x0316, B:42:0x031e, B:43:0x0327, B:44:0x033c, B:46:0x034c, B:48:0x0354, B:49:0x035d, B:52:0x0359, B:53:0x0361, B:54:0x0364, B:55:0x0323, B:56:0x032b, B:57:0x032e, B:58:0x032f, B:60:0x026d, B:61:0x0365, B:62:0x0368, B:63:0x0208, B:67:0x01d6, B:68:0x01e2), top: B:2:0x005e }] */
                        /* JADX WARN: Removed duplicated region for block: B:58:0x032f A[Catch: Exception -> 0x036b, TryCatch #0 {Exception -> 0x036b, blocks: (B:3:0x005e, B:22:0x01f8, B:23:0x0217, B:26:0x022a, B:29:0x023f, B:31:0x024a, B:32:0x027a, B:35:0x0291, B:38:0x030a, B:40:0x0316, B:42:0x031e, B:43:0x0327, B:44:0x033c, B:46:0x034c, B:48:0x0354, B:49:0x035d, B:52:0x0359, B:53:0x0361, B:54:0x0364, B:55:0x0323, B:56:0x032b, B:57:0x032e, B:58:0x032f, B:60:0x026d, B:61:0x0365, B:62:0x0368, B:63:0x0208, B:67:0x01d6, B:68:0x01e2), top: B:2:0x005e }] */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x0290  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            bh bhVar;
                            int i10;
                            int length;
                            SharedPreferences sharedPreferences;
                            int i11 = i9;
                            int i12 = i6;
                            ActivitySwap activitySwap4 = ActivitySwap.this;
                            xk1.A(activitySwap4, "this$0");
                            bd1 bd1Var4 = bd1Var;
                            xk1.A(bd1Var4, "$swapSize");
                            bd1 bd1Var5 = bd1Var2;
                            xk1.A(bd1Var5, "$swapFree");
                            bd1 bd1Var6 = bd1Var3;
                            xk1.A(bd1Var6, "$zramFree");
                            String str44 = str42;
                            xk1.A(str44, "$swappiness");
                            String str45 = str43;
                            xk1.A(str45, "$watermarkScale");
                            il ilVar2 = ilVar;
                            xk1.A(ilVar2, "$swaps");
                            String str46 = d4;
                            xk1.A(str46, "$memInfo");
                            String str47 = d5;
                            xk1.A(str47, "$currentSwap");
                            String str48 = d6;
                            xk1.A(str48, "$extraFreeKbytes");
                            String str49 = str12;
                            xk1.A(str49, "$zramStatus");
                            String str50 = a2;
                            xk1.A(str50, "$compAlgorithm");
                            try {
                                ex0[] ex0VarArr = ActivitySwap.X;
                                ((TextView) activitySwap4.l.a(ex0VarArr[10])).setText(i11 + "MB");
                                ((ZRamStateView) activitySwap4.i.a(ex0VarArr[7])).a(bd1Var4.c, bd1Var5.c);
                                float f3 = (float) i12;
                                ((ZRamStateView) activitySwap4.q.a(ex0VarArr[15])).a(f3, bd1Var6.c);
                                float f4 = bd1Var4.c;
                                gu1 gu1Var = activitySwap4.j;
                                try {
                                    if (f4 > 0.0f) {
                                        ((TextView) gu1Var.a(ex0VarArr[8])).setText((100 - ((int) ((bd1Var5.c * 100) / bd1Var4.c))) + "%");
                                    } else {
                                        ((TextView) gu1Var.a(ex0VarArr[8])).setText("0%");
                                    }
                                    gu1 gu1Var2 = activitySwap4.r;
                                    if (i12 <= 0 || bd1Var6.c <= 0.0f) {
                                        ((TextView) gu1Var2.a(ex0VarArr[16])).setText("0%");
                                    } else {
                                        ((TextView) gu1Var2.a(ex0VarArr[16])).setText((100 - ((int) ((bd1Var6.c * 100) / f3))) + "%");
                                    }
                                    if (activitySwap4.Q.b()) {
                                        ((TextView) activitySwap4.I.a(ex0VarArr[33])).setText(activitySwap4.getString(R.string.swao_memcompress_stat));
                                        ((TextView) activitySwap4.K.a(ex0VarArr[35])).setVisibility(8);
                                    }
                                    ((TextView) activitySwap4.x.a(ex0VarArr[22])).setText(str44);
                                    ((TextView) activitySwap4.A.a(ex0VarArr[25])).setText(str45);
                                    ((ListView) activitySwap4.G.a(ex0VarArr[31])).setAdapter((ListAdapter) ilVar2);
                                    ((TextView) activitySwap4.M.a(ex0VarArr[37])).setText(str46);
                                    if (str47.length() > 0) {
                                        activitySwap4.r().setVisibility(0);
                                        activitySwap4.s().setVisibility(8);
                                        ActivitySwap.p(activitySwap4).setText(activitySwap4.getString(R.string.swap_state_using));
                                        bhVar = this;
                                    } else {
                                        activitySwap4.r().setVisibility(8);
                                        activitySwap4.s().setVisibility(0);
                                        bhVar = this;
                                        if (e) {
                                            ActivitySwap.p(activitySwap4).setText(activitySwap4.getString(R.string.swap_state_created));
                                        } else {
                                            ActivitySwap.p(activitySwap4).setText(activitySwap4.getString(R.string.swap_state_undefined));
                                        }
                                    }
                                    boolean z = d2;
                                    gu1 gu1Var3 = activitySwap4.s;
                                    if (z) {
                                        ((TextView) gu1Var3.a(ex0VarArr[17])).setText(activitySwap4.getString(R.string.swap_state_using));
                                    } else {
                                        ((TextView) gu1Var3.a(ex0VarArr[17])).setText(activitySwap4.getString(R.string.swap_state_created));
                                    }
                                    Switch r1 = (Switch) activitySwap4.E.a(ex0VarArr[29]);
                                    SharedPreferences sharedPreferences2 = activitySwap4.O;
                                    if (sharedPreferences2 == null) {
                                        xk1.C1("swapConfig");
                                        throw null;
                                    }
                                    r1.setChecked(sharedPreferences2.getBoolean("auto_lmk", false));
                                    boolean p = mz.p("/sys/module/lowmemorykiller/parameters/minfree");
                                    gu1 gu1Var4 = activitySwap4.D;
                                    if (p) {
                                        activitySwap4.R.getClass();
                                        if (!mz.x()) {
                                            TextView textView = (TextView) activitySwap4.F.a(ex0VarArr[30]);
                                            lx0 lx0Var4 = lx0.f363a;
                                            textView.setText(lx0.d("/sys/module/lowmemorykiller/parameters/minfree"));
                                            ((BlurViewLinearLayout) gu1Var4.a(ex0VarArr[28])).setVisibility(0);
                                            i10 = 8;
                                            ((LinearLayout) activitySwap4.y.a(ex0VarArr[23])).setVisibility(!mz.p("/proc/sys/vm/extra_free_kbytes") ? 0 : i10);
                                            ((TextView) activitySwap4.z.a(ex0VarArr[24])).setText(str48);
                                            ((TextView) activitySwap4.J.a(ex0VarArr[34])).setText(str49);
                                            ((TextView) activitySwap4.L.a(ex0VarArr[36])).setText(ActivitySwap.q(activitySwap4));
                                            ((TextView) activitySwap4.t.a(ex0VarArr[18])).setText(i12 + "MB");
                                            ((TextView) activitySwap4.u.a(ex0VarArr[19])).setText(str50);
                                            length = str47.length();
                                            gu1 gu1Var5 = activitySwap4.m;
                                            if (length <= 0) {
                                                TextView textView2 = (TextView) gu1Var5.a(ex0VarArr[11]);
                                                SharedPreferences sharedPreferences3 = activitySwap4.O;
                                                if (sharedPreferences3 == null) {
                                                    xk1.C1("swapConfig");
                                                    throw null;
                                                }
                                                textView2.setText(sharedPreferences3.getBoolean("swap", false) ? activitySwap4.getString(R.string.swap_restart_retain) : activitySwap4.getString(R.string.swap_restart_restore));
                                            } else {
                                                ((TextView) gu1Var5.a(ex0VarArr[11])).setText("--");
                                            }
                                            TextView textView3 = (TextView) activitySwap4.v.a(ex0VarArr[20]);
                                            sharedPreferences = activitySwap4.O;
                                            if (sharedPreferences == null) {
                                                textView3.setText(sharedPreferences.getBoolean("zram", false) ? activitySwap4.getString(R.string.swap_restart_retain) : activitySwap4.getString(R.string.swap_restart_restore));
                                                return;
                                            } else {
                                                xk1.C1("swapConfig");
                                                throw null;
                                            }
                                        }
                                    }
                                    i10 = 8;
                                    ((BlurViewLinearLayout) gu1Var4.a(ex0VarArr[28])).setVisibility(8);
                                    ((LinearLayout) activitySwap4.y.a(ex0VarArr[23])).setVisibility(!mz.p("/proc/sys/vm/extra_free_kbytes") ? 0 : i10);
                                    ((TextView) activitySwap4.z.a(ex0VarArr[24])).setText(str48);
                                    ((TextView) activitySwap4.J.a(ex0VarArr[34])).setText(str49);
                                    ((TextView) activitySwap4.L.a(ex0VarArr[36])).setText(ActivitySwap.q(activitySwap4));
                                    ((TextView) activitySwap4.t.a(ex0VarArr[18])).setText(i12 + "MB");
                                    ((TextView) activitySwap4.u.a(ex0VarArr[19])).setText(str50);
                                    length = str47.length();
                                    gu1 gu1Var52 = activitySwap4.m;
                                    if (length <= 0) {
                                    }
                                    TextView textView32 = (TextView) activitySwap4.v.a(ex0VarArr[20]);
                                    sharedPreferences = activitySwap4.O;
                                    if (sharedPreferences == null) {
                                    }
                                } catch (Exception unused9) {
                                }
                            } catch (Exception unused10) {
                            }
                        }
                    });
                    return;
                }
                f30 f30Var = f30.f142a;
                str10 = null;
                String M = f30.M("get-prop", "vtools.swap.loop", null);
                obj2 = xk1.g(M, "error") ? "" : am1.E2(M).toString();
                str11 = (String) ww.E2(am1.w2(obj2, new String[]{"/"}, 0, 6));
                if (str11 != null) {
                    str11 = str10;
                }
                ArrayList arrayList52 = new ArrayList();
                String str342 = "used";
                String str352 = "size";
                if (activitySwap.U == null) {
                }
                LinkedHashMap linkedHashMap22 = activitySwap.U;
                xk1.x(linkedHashMap22);
                arrayList52.add(linkedHashMap22);
                final bd1 bd1Var4 = new bd1();
                final bd1 bd1Var22 = new bd1();
                if (d2) {
                }
                final bd1 bd1Var32 = new bd1();
                size = arrayList.size();
                final int i62 = i;
                i2 = 1;
                while (i2 < size) {
                }
                final int i92 = f2;
                final il ilVar2 = new il(activitySwap, arrayList52);
                fq fqVar2 = Scene.e;
                final ActivitySwap activitySwap32 = this.e;
                final String str422 = str2;
                final String str432 = str3;
                nv1.M(new Runnable() { // from class: a.bh
                    /* JADX WARN: Removed duplicated region for block: B:34:0x028e  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x030a A[Catch: Exception -> 0x036b, TRY_ENTER, TryCatch #0 {Exception -> 0x036b, blocks: (B:3:0x005e, B:22:0x01f8, B:23:0x0217, B:26:0x022a, B:29:0x023f, B:31:0x024a, B:32:0x027a, B:35:0x0291, B:38:0x030a, B:40:0x0316, B:42:0x031e, B:43:0x0327, B:44:0x033c, B:46:0x034c, B:48:0x0354, B:49:0x035d, B:52:0x0359, B:53:0x0361, B:54:0x0364, B:55:0x0323, B:56:0x032b, B:57:0x032e, B:58:0x032f, B:60:0x026d, B:61:0x0365, B:62:0x0368, B:63:0x0208, B:67:0x01d6, B:68:0x01e2), top: B:2:0x005e }] */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x034c A[Catch: Exception -> 0x036b, TryCatch #0 {Exception -> 0x036b, blocks: (B:3:0x005e, B:22:0x01f8, B:23:0x0217, B:26:0x022a, B:29:0x023f, B:31:0x024a, B:32:0x027a, B:35:0x0291, B:38:0x030a, B:40:0x0316, B:42:0x031e, B:43:0x0327, B:44:0x033c, B:46:0x034c, B:48:0x0354, B:49:0x035d, B:52:0x0359, B:53:0x0361, B:54:0x0364, B:55:0x0323, B:56:0x032b, B:57:0x032e, B:58:0x032f, B:60:0x026d, B:61:0x0365, B:62:0x0368, B:63:0x0208, B:67:0x01d6, B:68:0x01e2), top: B:2:0x005e }] */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0361 A[Catch: Exception -> 0x036b, TryCatch #0 {Exception -> 0x036b, blocks: (B:3:0x005e, B:22:0x01f8, B:23:0x0217, B:26:0x022a, B:29:0x023f, B:31:0x024a, B:32:0x027a, B:35:0x0291, B:38:0x030a, B:40:0x0316, B:42:0x031e, B:43:0x0327, B:44:0x033c, B:46:0x034c, B:48:0x0354, B:49:0x035d, B:52:0x0359, B:53:0x0361, B:54:0x0364, B:55:0x0323, B:56:0x032b, B:57:0x032e, B:58:0x032f, B:60:0x026d, B:61:0x0365, B:62:0x0368, B:63:0x0208, B:67:0x01d6, B:68:0x01e2), top: B:2:0x005e }] */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x032f A[Catch: Exception -> 0x036b, TryCatch #0 {Exception -> 0x036b, blocks: (B:3:0x005e, B:22:0x01f8, B:23:0x0217, B:26:0x022a, B:29:0x023f, B:31:0x024a, B:32:0x027a, B:35:0x0291, B:38:0x030a, B:40:0x0316, B:42:0x031e, B:43:0x0327, B:44:0x033c, B:46:0x034c, B:48:0x0354, B:49:0x035d, B:52:0x0359, B:53:0x0361, B:54:0x0364, B:55:0x0323, B:56:0x032b, B:57:0x032e, B:58:0x032f, B:60:0x026d, B:61:0x0365, B:62:0x0368, B:63:0x0208, B:67:0x01d6, B:68:0x01e2), top: B:2:0x005e }] */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x0290  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        bh bhVar;
                        int i10;
                        int length;
                        SharedPreferences sharedPreferences;
                        int i11 = i92;
                        int i12 = i62;
                        ActivitySwap activitySwap4 = ActivitySwap.this;
                        xk1.A(activitySwap4, "this$0");
                        bd1 bd1Var42 = bd1Var4;
                        xk1.A(bd1Var42, "$swapSize");
                        bd1 bd1Var5 = bd1Var22;
                        xk1.A(bd1Var5, "$swapFree");
                        bd1 bd1Var6 = bd1Var32;
                        xk1.A(bd1Var6, "$zramFree");
                        String str44 = str422;
                        xk1.A(str44, "$swappiness");
                        String str45 = str432;
                        xk1.A(str45, "$watermarkScale");
                        il ilVar22 = ilVar2;
                        xk1.A(ilVar22, "$swaps");
                        String str46 = d4;
                        xk1.A(str46, "$memInfo");
                        String str47 = d5;
                        xk1.A(str47, "$currentSwap");
                        String str48 = d6;
                        xk1.A(str48, "$extraFreeKbytes");
                        String str49 = str12;
                        xk1.A(str49, "$zramStatus");
                        String str50 = a2;
                        xk1.A(str50, "$compAlgorithm");
                        try {
                            ex0[] ex0VarArr = ActivitySwap.X;
                            ((TextView) activitySwap4.l.a(ex0VarArr[10])).setText(i11 + "MB");
                            ((ZRamStateView) activitySwap4.i.a(ex0VarArr[7])).a(bd1Var42.c, bd1Var5.c);
                            float f3 = (float) i12;
                            ((ZRamStateView) activitySwap4.q.a(ex0VarArr[15])).a(f3, bd1Var6.c);
                            float f4 = bd1Var42.c;
                            gu1 gu1Var = activitySwap4.j;
                            try {
                                if (f4 > 0.0f) {
                                    ((TextView) gu1Var.a(ex0VarArr[8])).setText((100 - ((int) ((bd1Var5.c * 100) / bd1Var42.c))) + "%");
                                } else {
                                    ((TextView) gu1Var.a(ex0VarArr[8])).setText("0%");
                                }
                                gu1 gu1Var2 = activitySwap4.r;
                                if (i12 <= 0 || bd1Var6.c <= 0.0f) {
                                    ((TextView) gu1Var2.a(ex0VarArr[16])).setText("0%");
                                } else {
                                    ((TextView) gu1Var2.a(ex0VarArr[16])).setText((100 - ((int) ((bd1Var6.c * 100) / f3))) + "%");
                                }
                                if (activitySwap4.Q.b()) {
                                    ((TextView) activitySwap4.I.a(ex0VarArr[33])).setText(activitySwap4.getString(R.string.swao_memcompress_stat));
                                    ((TextView) activitySwap4.K.a(ex0VarArr[35])).setVisibility(8);
                                }
                                ((TextView) activitySwap4.x.a(ex0VarArr[22])).setText(str44);
                                ((TextView) activitySwap4.A.a(ex0VarArr[25])).setText(str45);
                                ((ListView) activitySwap4.G.a(ex0VarArr[31])).setAdapter((ListAdapter) ilVar22);
                                ((TextView) activitySwap4.M.a(ex0VarArr[37])).setText(str46);
                                if (str47.length() > 0) {
                                    activitySwap4.r().setVisibility(0);
                                    activitySwap4.s().setVisibility(8);
                                    ActivitySwap.p(activitySwap4).setText(activitySwap4.getString(R.string.swap_state_using));
                                    bhVar = this;
                                } else {
                                    activitySwap4.r().setVisibility(8);
                                    activitySwap4.s().setVisibility(0);
                                    bhVar = this;
                                    if (e) {
                                        ActivitySwap.p(activitySwap4).setText(activitySwap4.getString(R.string.swap_state_created));
                                    } else {
                                        ActivitySwap.p(activitySwap4).setText(activitySwap4.getString(R.string.swap_state_undefined));
                                    }
                                }
                                boolean z = d2;
                                gu1 gu1Var3 = activitySwap4.s;
                                if (z) {
                                    ((TextView) gu1Var3.a(ex0VarArr[17])).setText(activitySwap4.getString(R.string.swap_state_using));
                                } else {
                                    ((TextView) gu1Var3.a(ex0VarArr[17])).setText(activitySwap4.getString(R.string.swap_state_created));
                                }
                                Switch r1 = (Switch) activitySwap4.E.a(ex0VarArr[29]);
                                SharedPreferences sharedPreferences2 = activitySwap4.O;
                                if (sharedPreferences2 == null) {
                                    xk1.C1("swapConfig");
                                    throw null;
                                }
                                r1.setChecked(sharedPreferences2.getBoolean("auto_lmk", false));
                                boolean p = mz.p("/sys/module/lowmemorykiller/parameters/minfree");
                                gu1 gu1Var4 = activitySwap4.D;
                                if (p) {
                                    activitySwap4.R.getClass();
                                    if (!mz.x()) {
                                        TextView textView = (TextView) activitySwap4.F.a(ex0VarArr[30]);
                                        lx0 lx0Var4 = lx0.f363a;
                                        textView.setText(lx0.d("/sys/module/lowmemorykiller/parameters/minfree"));
                                        ((BlurViewLinearLayout) gu1Var4.a(ex0VarArr[28])).setVisibility(0);
                                        i10 = 8;
                                        ((LinearLayout) activitySwap4.y.a(ex0VarArr[23])).setVisibility(!mz.p("/proc/sys/vm/extra_free_kbytes") ? 0 : i10);
                                        ((TextView) activitySwap4.z.a(ex0VarArr[24])).setText(str48);
                                        ((TextView) activitySwap4.J.a(ex0VarArr[34])).setText(str49);
                                        ((TextView) activitySwap4.L.a(ex0VarArr[36])).setText(ActivitySwap.q(activitySwap4));
                                        ((TextView) activitySwap4.t.a(ex0VarArr[18])).setText(i12 + "MB");
                                        ((TextView) activitySwap4.u.a(ex0VarArr[19])).setText(str50);
                                        length = str47.length();
                                        gu1 gu1Var52 = activitySwap4.m;
                                        if (length <= 0) {
                                            TextView textView2 = (TextView) gu1Var52.a(ex0VarArr[11]);
                                            SharedPreferences sharedPreferences3 = activitySwap4.O;
                                            if (sharedPreferences3 == null) {
                                                xk1.C1("swapConfig");
                                                throw null;
                                            }
                                            textView2.setText(sharedPreferences3.getBoolean("swap", false) ? activitySwap4.getString(R.string.swap_restart_retain) : activitySwap4.getString(R.string.swap_restart_restore));
                                        } else {
                                            ((TextView) gu1Var52.a(ex0VarArr[11])).setText("--");
                                        }
                                        TextView textView32 = (TextView) activitySwap4.v.a(ex0VarArr[20]);
                                        sharedPreferences = activitySwap4.O;
                                        if (sharedPreferences == null) {
                                            textView32.setText(sharedPreferences.getBoolean("zram", false) ? activitySwap4.getString(R.string.swap_restart_retain) : activitySwap4.getString(R.string.swap_restart_restore));
                                            return;
                                        } else {
                                            xk1.C1("swapConfig");
                                            throw null;
                                        }
                                    }
                                }
                                i10 = 8;
                                ((BlurViewLinearLayout) gu1Var4.a(ex0VarArr[28])).setVisibility(8);
                                ((LinearLayout) activitySwap4.y.a(ex0VarArr[23])).setVisibility(!mz.p("/proc/sys/vm/extra_free_kbytes") ? 0 : i10);
                                ((TextView) activitySwap4.z.a(ex0VarArr[24])).setText(str48);
                                ((TextView) activitySwap4.J.a(ex0VarArr[34])).setText(str49);
                                ((TextView) activitySwap4.L.a(ex0VarArr[36])).setText(ActivitySwap.q(activitySwap4));
                                ((TextView) activitySwap4.t.a(ex0VarArr[18])).setText(i12 + "MB");
                                ((TextView) activitySwap4.u.a(ex0VarArr[19])).setText(str50);
                                length = str47.length();
                                gu1 gu1Var522 = activitySwap4.m;
                                if (length <= 0) {
                                }
                                TextView textView322 = (TextView) activitySwap4.v.a(ex0VarArr[20]);
                                sharedPreferences = activitySwap4.O;
                                if (sharedPreferences == null) {
                                }
                            } catch (Exception unused9) {
                            }
                        } catch (Exception unused10) {
                        }
                    }
                });
                return;
            default:
                Toast.makeText(activitySwap.getContext(), activitySwap.getString(R.string.executed), 1).show();
                ta1 ta1Var = activitySwap.N;
                if (ta1Var != null) {
                    ta1Var.a();
                    return;
                } else {
                    xk1.C1("processBarDialog");
                    throw null;
                }
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a();
                break;
            default:
                a();
                break;
        }
        return ur1Var;
    }
}
