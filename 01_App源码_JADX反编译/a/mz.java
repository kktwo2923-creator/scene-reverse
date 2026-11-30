package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ServiceInfo;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.model.BatteryStatus;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
public class mz implements b00, wn1, a5, ku1 {
    public static final /* synthetic */ mz c = new mz();
    public static final /* synthetic */ mz d = new mz();
    public static final mz e = new mz();
    public static final /* synthetic */ mz f = new mz();
    public static final mz g = new mz();
    public static final mz h = new mz();
    public static final mz i = new mz();
    public static final mz j = new mz();
    public static final mz k = new mz();
    public static String l = "";
    public static HashMap m = null;
    public static Long n = null;
    public static boolean o = false;
    public static Boolean p = null;
    public static float q = -1.0f;
    public static mz r;

    public mz(int[] iArr, ValueAnimator valueAnimator) {
    }

    public static boolean A(Context context) {
        HashSet hashSet;
        Object obj = u51.b;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (u51.b) {
            if (string != null) {
                try {
                    if (!string.equals(u51.c)) {
                        String[] split = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(split.length);
                        for (String str : split) {
                            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                            if (unflattenFromString != null) {
                                hashSet2.add(unflattenFromString.getPackageName());
                            }
                        }
                        u51.d = hashSet2;
                        u51.c = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hashSet = u51.d;
        }
        xk1.z(hashSet, "getEnabledListenerPackages(context)");
        return hashSet.contains(context.getPackageName());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String B() {
        String obj;
        String l2;
        String property;
        if (q30.K == null) {
            try {
                property = System.getProperty("ro.board.platform");
            } catch (Exception unused) {
            }
            if (property != null && property.length() != 0) {
                obj = am1.E2(property).toString();
                Locale locale = Locale.ENGLISH;
                l2 = dl1.l(locale, "ENGLISH", obj, locale, "this as java.lang.String).toLowerCase(locale)");
                if (l2.length() > 0) {
                    switch (l2.hashCode()) {
                        case -1065597082:
                            if (l2.equals("mt6885")) {
                                lx0 lx0Var = lx0.f363a;
                                String d2 = lx0.d("/sys/devices/system/cpu/cpu4/cpufreq/scaling_available_frequencies");
                                q30.K = (xk1.g(d2, "error") || am1.d2(d2, "2600000")) ? "mt6889" : "mt6885";
                                break;
                            }
                            q30.K = l2;
                            break;
                        case -1065597053:
                            String str = "mt6893";
                            if (l2.equals("mt6893")) {
                                lx0 lx0Var2 = lx0.f363a;
                                String d3 = lx0.d("/sys/devices/system/cpu/cpu7/cpufreq/scaling_available_frequencies");
                                if (!xk1.g(d3, "error") && !am1.d2(d3, "3000000")) {
                                    str = "mt6891";
                                }
                                q30.K = str;
                                break;
                            }
                            q30.K = l2;
                            break;
                        case -795277737:
                            if (l2.equals("waipio")) {
                                q30.K = "taro";
                                break;
                            }
                            q30.K = l2;
                            break;
                        case -57782290:
                            if (l2.equals("lahaina")) {
                                String w = w();
                                return xk1.g(w, "sm8350") ? "lahaina" : w;
                            }
                            q30.K = l2;
                            break;
                        case 3322040:
                            if (l2.equals("lito")) {
                                return w();
                            }
                            q30.K = l2;
                            break;
                        default:
                            q30.K = l2;
                            break;
                    }
                }
            }
            f30 f30Var = f30.f142a;
            String M = f30.M("get-prop", "ro.board.platform", null);
            obj = xk1.g(M, "error") ? "" : am1.E2(M).toString();
            Locale locale2 = Locale.ENGLISH;
            l2 = dl1.l(locale2, "ENGLISH", obj, locale2, "this as java.lang.String).toLowerCase(locale)");
            if (l2.length() > 0) {
            }
        }
        String str2 = q30.K;
        return str2 == null ? "" : str2;
    }

    public static String C(String str, List list) {
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (am1.z2((String) obj, str.concat("="))) {
                break;
            }
        }
        String str2 = (String) obj;
        return str2 != null ? str2.subSequence(str.length() + 1, str2.length()).toString() : "";
    }

    public static boolean E() {
        String str = Build.MANUFACTURER;
        xk1.z(str, "MANUFACTURER");
        Locale locale = Locale.ENGLISH;
        String l2 = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
        return xk1.g(l2, "vivo") || xk1.g(l2, "iqoo");
    }

    public static CharSequence F(String str, String str2) {
        xk1.A(str, "str");
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        SpannableString spannableString = new SpannableString(str);
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String lowerCase2 = str2.toLowerCase(locale);
        xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int j2 = am1.j2(lowerCase, lowerCase2, 0, false, 6);
        if (j2 < 0) {
            return spannableString;
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0094ff")), j2, str2.length() + j2, 33);
        return spannableString;
    }

    public static String G(double d2) {
        return (((int) (d2 / 6)) / 10.0d) + "h";
    }

    public static boolean H() {
        String obj;
        String property;
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "root")) {
            if (dl1.w("/sys/class/kgsl/kgsl-3d0")) {
                return true;
            }
            String M = f30.M("path-basic-info", "/sys/class/kgsl/kgsl-3d0", 10000L);
            return am1.z2(M, "dir") || am1.z2(M, "file");
        }
        try {
            property = System.getProperty("ro.baseband");
        } catch (Exception unused) {
        }
        if (property != null && property.length() != 0) {
            obj = am1.E2(property).toString();
            Locale locale = Locale.ENGLISH;
            String l2 = dl1.l(locale, "ENGLISH", obj, locale, "this as java.lang.String).toLowerCase(locale)");
            return !xk1.g(l2, "msm") || xk1.g(l2, "sdm");
        }
        f30 f30Var2 = f30.f142a;
        String M2 = f30.M("get-prop", "ro.baseband", null);
        obj = xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
        Locale locale2 = Locale.ENGLISH;
        String l22 = dl1.l(locale2, "ENGLISH", obj, locale2, "this as java.lang.String).toLowerCase(locale)");
        if (xk1.g(l22, "msm")) {
        }
    }

    public static boolean I() {
        Pattern compile = Pattern.compile("mt[0-9]{2,}");
        xk1.z(compile, "compile(pattern)");
        return compile.matcher(B()).matches();
    }

    public static boolean J(String str) {
        xk1.A(str, "path");
        if (new File(str).exists()) {
            return true;
        }
        f30 f30Var = f30.f142a;
        String M = f30.M("path-basic-info", str, 10000L);
        return am1.z2(M, "dir") || am1.z2(M, "file");
    }

    public static ArrayList K(String str, boolean z) {
        ArrayList arrayList;
        xk1.A(str, "path");
        ag0 N = N(str, "", z);
        return (N == null || (arrayList = (ArrayList) N.d) == null) ? new ArrayList() : arrayList;
    }

    public static boolean L(String str, String str2) {
        xk1.A(str, "src");
        xk1.A(str2, "dst");
        f30 f30Var = f30.f142a;
        return xk1.g(f30.M("move", str + ":" + str2, null), "true");
    }

    public static String M(String str) {
        try {
            Pattern compile = Pattern.compile("\r\n");
            xk1.z(compile, "compile(pattern)");
            String replaceAll = compile.matcher(str).replaceAll("\n");
            xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
            Pattern compile2 = Pattern.compile("\r\t");
            xk1.z(compile2, "compile(pattern)");
            String replaceAll2 = compile2.matcher(replaceAll).replaceAll("\t");
            xk1.z(replaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
            return replaceAll2;
        } catch (Exception e2) {
            Log.e("Dos2Unix", e2.getMessage());
            return "";
        }
    }

    public static ag0 N(String str, String str2, boolean z) {
        xk1.A(str, "path");
        xk1.A(str2, "suffix");
        f30 f30Var = f30.f142a;
        jw0 jw0Var = new jw0();
        jw0Var.o(str, "dir");
        jw0Var.o(str2, "suffix");
        jw0Var.q("getSize", z);
        String jw0Var2 = jw0Var.toString();
        xk1.z(jw0Var2, "JSONObject().apply {\n   …ize)\n        }.toString()");
        String M = f30.M("path-list", jw0Var2, Long.valueOf(z ? 120000L : 10000L));
        if (M.length() <= 0 || xk1.g(M, "error")) {
            return null;
        }
        try {
            return new ag0(new jw0(M));
        } catch (Exception unused) {
            return null;
        }
    }

    public static HashMap P(String str) {
        jw0 jw0Var;
        xk1.A(str, "path");
        try {
            f30 f30Var = f30.f142a;
            jw0Var = new jw0(f30.M("path-tree", str, 2000L));
        } catch (Exception unused) {
            jw0Var = null;
        }
        HashMap hashMap = new HashMap();
        if (jw0Var != null) {
            Iterator j2 = jw0Var.j();
            xk1.z(j2, "tree.keys()");
            while (j2.hasNext()) {
                String str2 = (String) j2.next();
                Object a2 = jw0Var.a(str2);
                if (a2 instanceof String) {
                    hashMap.put(str + "/" + str2, a2);
                }
            }
        }
        return hashMap;
    }

    public static boolean Q(Context context) {
        xk1.A(context, "context");
        Object systemService = context.getSystemService("accessibility");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            xk1.z(id, "serviceInfo.id");
            if (am1.e2(id, "AccessibilitySceneMode", false)) {
                return true;
            }
        }
        return false;
    }

    public static void R(SharedPreferences sharedPreferences) {
        String[] strArr = (String[]) am1.w2(lx0.d("/data/swap_config.conf"), new String[]{"\n"}, 0, 6).toArray(new String[0]);
        if (strArr.length > 1) {
            T(strArr, "swap", Boolean.valueOf(sharedPreferences.getBoolean("swap", false)));
            T(strArr, "swap_size", Integer.valueOf(sharedPreferences.getInt("swap_size", 0)));
            T(strArr, "swap_priority", Integer.valueOf(sharedPreferences.getInt("swap_priority", 0)));
            T(strArr, "swap_use_loop", Boolean.valueOf(sharedPreferences.getBoolean("swap_use_loop", false)));
            T(strArr, "zram", Boolean.valueOf(sharedPreferences.getBoolean("zram", false)));
            T(strArr, "zram_size", Integer.valueOf(sharedPreferences.getInt("zram_size", 0)));
            T(strArr, "comp_algorithm", sharedPreferences.getString("comp_algorithm", "lzo"));
            T(strArr, "swappiness", Integer.valueOf(sharedPreferences.getInt("swappiness", 100)));
            T(strArr, "extra_free_kbytes", Integer.valueOf(sharedPreferences.getInt("extra_free_kbytes", 29615)));
            T(strArr, "watermark_scale_factor", Integer.valueOf(sharedPreferences.getInt("watermark_scale", 100)));
            Y("/data/swap_config.conf", sq.g2(strArr, "\n"));
        }
    }

    public static void T(String[] strArr, String str, Object obj) {
        String concat = str.concat("=");
        String str2 = concat + obj;
        int i2 = 0;
        for (String str3 : strArr) {
            if (am1.z2(str3, concat)) {
                strArr[i2] = str2;
                return;
            }
            i2++;
        }
    }

    public static void U(Context context) {
        xk1.A(context, "context");
        String str = context.getPackageName() + "/" + AccessibilitySceneMode.class.getName();
        xk1.A(str, "serviceName");
        f30 f30Var = f30.f142a;
        String l2 = f30.l(2000L, "settings get secure enabled_accessibility_services");
        if (am1.d2(l2, str)) {
            StringBuilder sb = new StringBuilder();
            for (String str2 : am1.w2(l2, new String[]{":"}, 0, 6)) {
                if (!xk1.g(str2, str)) {
                    if (sb.length() > 0) {
                        sb.append(":");
                    }
                    sb.append(str2);
                }
            }
            String str3 = "settings put secure enabled_accessibility_services " + ((Object) sb) + "\nsettings put secure accessibility_enabled 1";
            xk1.A(str3, "cmd");
            f30 f30Var2 = f30.f142a;
            f30.l(2000L, str3);
        }
        Object systemService = context.getSystemService("accessibility");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        for (AccessibilityServiceInfo accessibilityServiceInfo : ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1)) {
            String id = accessibilityServiceInfo.getId();
            xk1.z(id, "serviceInfo.id");
            if (am1.e2(id, "AccessibilitySceneMode", false)) {
                ServiceInfo serviceInfo = accessibilityServiceInfo.getResolveInfo().serviceInfo;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
                context.stopService(intent);
                return;
            }
        }
    }

    public static int W(String str) {
        if (str == null || str.length() == 0) {
            return Integer.MAX_VALUE;
        }
        Integer Z1 = yl1.Z1(str);
        if (Z1 != null) {
            return Z1.intValue();
        }
        LinkedHashMap linkedHashMap = ia1.g;
        Locale locale = Locale.ENGLISH;
        Integer num = (Integer) linkedHashMap.get(dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)"));
        if (num == null) {
            return Integer.MAX_VALUE;
        }
        return num.intValue();
    }

    public static boolean Y(String str, String str2) {
        xk1.A(str, "path");
        xk1.A(str2, "text");
        try {
            File file = new File(str);
            Charset charset = gv.f197a;
            xk1.A(charset, "charset");
            byte[] bytes = str2.getBytes(charset);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            xk1.R1(file, bytes);
            return true;
        } catch (Exception unused) {
            f30 f30Var = f30.f142a;
            jw0 jw0Var = new jw0();
            jw0Var.o(str, "path");
            jw0Var.o(str2, "text");
            String jw0Var2 = jw0Var.toString();
            xk1.z(jw0Var2, "JSONObject().apply {\n   …ext)\n        }.toString()");
            return xk1.g(f30.M("text-write", jw0Var2, 20000L), "true");
        }
    }

    public static void a0(File file, String str, ZipOutputStream zipOutputStream) {
        if (file.isHidden()) {
            return;
        }
        if (file.isDirectory()) {
            if (!str.isEmpty()) {
                if (str.endsWith("/")) {
                    zipOutputStream.putNextEntry(new ZipEntry(str));
                    zipOutputStream.closeEntry();
                } else {
                    zipOutputStream.putNextEntry(new ZipEntry(str.concat("/")));
                    zipOutputStream.closeEntry();
                }
            }
            for (File file2 : file.listFiles()) {
                StringBuilder sb = new StringBuilder();
                sb.append(str.isEmpty() ? "" : str.concat("/"));
                sb.append(file2.getName());
                a0(file2, sb.toString(), zipOutputStream);
            }
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        zipOutputStream.putNextEntry(new ZipEntry(str));
        byte[] bArr = new byte[1024];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read < 0) {
                fileInputStream.close();
                return;
            }
            zipOutputStream.write(bArr, 0, read);
        }
    }

    public static void e(SeekBar seekBar, TextView textView, p4 p4Var) {
        seekBar.setOnSeekBarChangeListener(new n71(textView, p4Var, 1));
        textView.setText((CharSequence) p4Var.i(Integer.valueOf(seekBar.getProgress())));
    }

    public static /* synthetic */ Object g(String str, String str2, xe1 xe1Var, kz kzVar, int i2) {
        mz mzVar = g;
        if ((i2 & 4) != 0) {
            xe1Var = null;
        }
        return mzVar.f(str, str2, xe1Var, null, kzVar);
    }

    public static l90 h(RunnableNode runnableNode, Runnable runnable, Runnable runnable2, String str, HashMap hashMap, boolean z) {
        xk1.A(runnableNode, "nodeInfo");
        xk1.A(runnable, "onExit");
        xk1.A(str, "script");
        l90 l90Var = new l90();
        l90Var.u0 = runnableNode;
        l90Var.v0 = runnable;
        l90Var.w0 = str;
        l90Var.x0 = hashMap;
        l90Var.y0 = z ? R.style.kr_full_screen_dialog_dark : R.style.kr_full_screen_dialog_light;
        l90Var.z0 = runnable2;
        return l90Var;
    }

    public static String i(long j2) {
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(Long.valueOf(j2));
        xk1.z(format, "SimpleDateFormat(\"yyyy-MM-dd HH:mm\").format(time)");
        return format;
    }

    public static boolean j(String str) {
        xk1.A(str, "path");
        if (str.length() <= 0) {
            return false;
        }
        File file = new File(str);
        if (file.isFile()) {
            try {
                if (file.canWrite()) {
                    if (file.isDirectory() ? tg0.X1(file) : file.delete()) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        f30 f30Var = f30.f142a;
        return xk1.g(f30.M("path-remove", str, 60000L), "true");
    }

    public static boolean k(String str) {
        xk1.A(str, "path");
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        f30 f30Var = f30.f142a;
        return am1.z2(f30.M("path-basic-info", str, 10000L), "dir");
    }

    public static void l(mz mzVar) {
        String i2 = dl1.i("pm disable com.google.android.gsf 2> /dev/null\npm disable com.google.android.gsf.login 2> /dev/null\npm disable com.google.android.gms 2> /dev/null\npm disable ", "com.android.vending", " 2> /dev/null\npm disable com.google.android.play.games 2> /dev/null\npm disable com.google.android.syncadapters.contacts 2> /dev/null");
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "adb")) {
            Pattern compile = Pattern.compile("disable");
            xk1.z(compile, "compile(pattern)");
            xk1.A(i2, "input");
            i2 = compile.matcher(i2).replaceAll("disable-user");
            xk1.z(i2, "nativePattern.matcher(in…).replaceAll(replacement)");
        }
        xk1.A(i2, "shell");
        f30.m(i2);
    }

    public static ag0 n(String str) {
        xk1.A(str, "shell");
        ag0 ag0Var = new ag0();
        f30 f30Var = f30.f142a;
        String M = f30.M("exec-shell2", str, null);
        if (xk1.g(M, "error")) {
            ag0Var.d = "error";
        } else {
            try {
                jw0 jw0Var = new jw0(M);
                ag0Var.f22a = jw0Var.h("stdout");
                ag0Var.b = jw0Var.h("stderr");
                ag0Var.d = jw0Var.h("error");
                ag0Var.c = jw0Var.b("succeed");
            } catch (Exception unused) {
            }
        }
        return ag0Var;
    }

    public static boolean o(String str, boolean z) {
        f30 f30Var = f30.f142a;
        String M = f30.M("path-basic-info", str, 10000L);
        if (!am1.z2(M, "file")) {
            return false;
        }
        if (!z) {
            return true;
        }
        String substring = M.substring(am1.i2(M, ',', false, 6) + 1);
        xk1.z(substring, "this as java.lang.String).substring(startIndex)");
        return Long.parseLong(substring) > 0;
    }

    public static boolean p(String str) {
        xk1.A(str, "path");
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return true;
        }
        return o(str, false);
    }

    public static String q(double d2) {
        if (d2 >= 1440.0d) {
            double d3 = 1440;
            int i2 = (int) ((d2 % d3) / 60);
            return ((int) (d2 / d3)) + "d" + (i2 > 0 ? dl1.d(i2, "h") : "");
        }
        if (d2 > 60.0d) {
            double d4 = 60;
            int i3 = (int) (d2 % d4);
            return ((int) (d2 / d4)) + "h" + (i3 > 0 ? dl1.d(i3, "m") : "");
        }
        if (d2 == 0.0d) {
            return "0";
        }
        if (d2 < 1.0d) {
            return dl1.d((int) (d2 * 60), "s");
        }
        int i4 = (int) ((d2 % 1) * 60);
        return ((int) d2) + "m" + (i4 > 0 ? dl1.d(i4, "s") : "");
    }

    public static double r(Context context) {
        try {
            return (int) ((Double) Class.forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", new Class[0]).invoke(Class.forName("com.android.internal.os.PowerProfile").getConstructor(Context.class).newInstance(context), new Object[0])).doubleValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0d;
        }
    }

    public static boolean s() {
        if (rs.i == null) {
            f30 f30Var = f30.f142a;
            String M = f30.M("charge-control", "status", null);
            rs.i = xk1.g(M, "error") ? null : Boolean.valueOf(xk1.g(M, "true"));
        }
        return xk1.g(rs.i, Boolean.TRUE);
    }

    public static int t(String[] strArr) {
        if (strArr[0].equals("cpu")) {
            return -1;
        }
        return Integer.parseInt(strArr[0].substring(3));
    }

    public static HashMap u() {
        String[] strArr;
        synchronized ("/proc/stat") {
            try {
                if (m != null && System.currentTimeMillis() - n.longValue() < 500) {
                    return m;
                }
                HashMap hashMap = new HashMap();
                String v = v();
                if (v.equals("error") || !v.startsWith("cpu")) {
                    return hashMap;
                }
                try {
                    if (l.isEmpty()) {
                        l = v;
                        Thread.sleep(100L);
                        return u();
                    }
                    String[] split = v.split("\n");
                    String[] split2 = l.split("\n");
                    int length = split.length;
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < length) {
                        String[] split3 = split[i3].replaceAll(" {2}", " ").split(" ");
                        int length2 = split2.length;
                        int i4 = i2;
                        while (true) {
                            if (i4 >= length2) {
                                strArr = null;
                                break;
                            }
                            String str = split2[i4];
                            if (str.startsWith(split3[i2] + " ")) {
                                strArr = str.replaceAll(" {2}", " ").split(" ");
                                break;
                            }
                            i4++;
                        }
                        if (strArr == null || strArr.length == 0) {
                            hashMap.put(Integer.valueOf(t(split3)), Double.valueOf(0.0d));
                        } else {
                            long j2 = 0;
                            if (split3.length == 11) {
                                for (int i5 = 1; i5 < 8; i5++) {
                                    j2 = Long.parseLong(split3[i5]) + j2;
                                }
                            }
                            long parseLong = Long.parseLong(split3[5]) + Long.parseLong(split3[4]);
                            long j3 = 0;
                            if (strArr.length == 11) {
                                for (int i6 = 1; i6 < 8; i6++) {
                                    j3 = Long.parseLong(strArr[i6]) + j3;
                                }
                            }
                            long parseLong2 = Long.parseLong(strArr[5]) + Long.parseLong(strArr[4]);
                            if (j2 - j3 == 0) {
                                hashMap.put(Integer.valueOf(t(split3)), Double.valueOf(0.0d));
                            } else {
                                if (parseLong - parseLong2 < 1) {
                                    hashMap.put(Integer.valueOf(t(split3)), Double.valueOf(100.0d));
                                } else {
                                    hashMap.put(Integer.valueOf(t(split3)), Double.valueOf(((int) ((100.0d - ((r14 * 100.0d) / r11)) * 1000.0d)) / 1000.0d));
                                }
                            }
                        }
                        i3++;
                        i2 = 0;
                    }
                    String str2 = l;
                    l = "";
                    n = 0L;
                    m = null;
                    Iterator it = hashMap.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((Double) it.next()).doubleValue() > 0.0d) {
                            l = v;
                            n = Long.valueOf(System.currentTimeMillis());
                            m = hashMap;
                            break;
                        }
                        Log.e("@Scene - prev", str2);
                        Log.e("@Scene - current", v);
                    }
                    return hashMap;
                } catch (Exception e2) {
                    l = "";
                    n = 0L;
                    m = null;
                    Log.e("@Scene", v + "\n" + e2.getMessage());
                    return hashMap;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String v() {
        lx0 lx0Var = lx0.f363a;
        String[] split = lx0.d("/proc/stat").split("\n");
        StringBuilder sb = new StringBuilder();
        for (String str : split) {
            if (str.startsWith("cpu")) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(str);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
    
        if (r0.equals("cliffsp") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008a, code lost:
    
        r0 = "cliffs";
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0093, code lost:
    
        if (r0.equals("cliffs7") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b8, code lost:
    
        if (r0.equals("pineapplep") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bb, code lost:
    
        r0 = "pineapple";
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c3, code lost:
    
        if (r0.equals("sm8650") == false) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String w() {
        String str;
        if (q30.L == null) {
            if (xk1.g(Build.MANUFACTURER, "Google")) {
                str = null;
            } else {
                lx0 lx0Var = lx0.f363a;
                str = lx0.d("/sys/devices/soc0/machine");
            }
            if (str == null || str.length() == 0) {
                try {
                    String property = System.getProperty("ro.board.platform");
                    if (property != null && property.length() != 0) {
                        str = am1.E2(property).toString();
                    }
                } catch (Exception unused) {
                }
                f30 f30Var = f30.f142a;
                String M = f30.M("get-prop", "ro.board.platform", null);
                str = xk1.g(M, "error") ? "" : am1.E2(M).toString();
            }
            if (str.length() > 0) {
                Locale locale = Locale.ENGLISH;
                String l2 = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
                switch (l2.hashCode()) {
                    case -1367712886:
                        if (l2.equals("canoep")) {
                            l2 = "canoe";
                            break;
                        }
                        if (am1.d2(l2, "based on")) {
                            l2 = (String) ww.D2(am1.w2(l2, new String[]{" "}, 0, 6));
                            break;
                        }
                        break;
                    case -1065538429:
                        if (l2.equals("mt8796")) {
                            l2 = "mt6989";
                            break;
                        }
                        if (am1.d2(l2, "based on")) {
                        }
                        break;
                    case -1065538426:
                        if (l2.equals("mt8799")) {
                            l2 = "mt6991";
                            break;
                        }
                        if (am1.d2(l2, "based on")) {
                        }
                        break;
                    case -1065536761:
                        if (l2.equals("mt8910")) {
                            l2 = "mt6993";
                            break;
                        }
                        if (am1.d2(l2, "based on")) {
                        }
                        break;
                    case -941588431:
                        if (l2.equals("kalamap")) {
                            l2 = "kalama";
                            break;
                        }
                        if (am1.d2(l2, "based on")) {
                        }
                        break;
                    case -900229261:
                        break;
                    case -575760954:
                        break;
                    case 3541924:
                        if (l2.equals("sunp")) {
                            l2 = "sun";
                            break;
                        }
                        if (am1.d2(l2, "based on")) {
                        }
                        break;
                    case 94429181:
                        if (l2.equals("capep")) {
                            l2 = "cape";
                            break;
                        }
                        if (am1.d2(l2, "based on")) {
                        }
                        break;
                    case 860609540:
                        break;
                    case 860609597:
                        break;
                    case 1116194041:
                        if (l2.equals("waipiop")) {
                            l2 = "waipio";
                            break;
                        }
                        if (am1.d2(l2, "based on")) {
                        }
                        break;
                    default:
                        if (am1.d2(l2, "based on")) {
                        }
                        break;
                }
                q30.L = l2;
            }
        }
        String str2 = q30.L;
        if (str2 == null || str2.length() == 0) {
            return "";
        }
        String str3 = q30.L;
        xk1.x(str3);
        return str3;
    }

    public static boolean x() {
        String obj;
        String property;
        if (p == null) {
            if (p("/data/swap_config.conf")) {
                try {
                    property = System.getProperty("vtools.swap.controller");
                } catch (Exception unused) {
                }
                if (property != null && property.length() != 0) {
                    obj = am1.E2(property).toString();
                    p = Boolean.valueOf(!xk1.g(obj, "magisk") || xk1.g(obj, "module"));
                }
                f30 f30Var = f30.f142a;
                String M = f30.M("get-prop", "vtools.swap.controller", null);
                obj = xk1.g(M, "error") ? "" : am1.E2(M).toString();
                p = Boolean.valueOf(!xk1.g(obj, "magisk") || xk1.g(obj, "module"));
            } else {
                p = Boolean.FALSE;
            }
        }
        Boolean bool = p;
        xk1.x(bool);
        return bool.booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x00c1, code lost:
    
        r2 = java.lang.System.getProperty("ro.product.marketname");
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x00c5, code lost:
    
        if (r2 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00cb, code lost:
    
        if (r2.length() != 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ce, code lost:
    
        r1 = a.am1.E2(r2).toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0030, code lost:
    
        if (r0.equals("vivo") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004a, code lost:
    
        r2 = java.lang.System.getProperty("ro.vivo.market.name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004e, code lost:
    
        if (r2 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0054, code lost:
    
        if (r2.length() != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0057, code lost:
    
        r1 = a.am1.E2(r2).toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003a, code lost:
    
        if (r0.equals("poco") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0044, code lost:
    
        if (r0.equals("iqoo") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bc, code lost:
    
        if (r0.equals("xiaomi") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0026, code lost:
    
        if (r0.equals("redmi") == false) goto L76;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String y() {
        String str;
        String property;
        String str2 = Build.MANUFACTURER;
        String str3 = "";
        if (str2 != null) {
            Locale locale = Locale.ENGLISH;
            str = dl1.l(locale, "ENGLISH", str2, locale, "this as java.lang.String).toLowerCase(locale)");
        } else {
            str = "";
        }
        switch (str.hashCode()) {
            case -1320380160:
                if (str.equals("oneplus")) {
                    try {
                        property = System.getProperty("ro.vendor.oplus.market.enname");
                    } catch (Exception unused) {
                    }
                    if (property != null && property.length() != 0) {
                        str3 = am1.E2(property).toString();
                        if (str3.length() == 0) {
                            break;
                        }
                    }
                    f30 f30Var = f30.f142a;
                    String M = f30.M("get-prop", "ro.vendor.oplus.market.enname", null);
                    if (!xk1.g(M, "error")) {
                        str3 = am1.E2(M).toString();
                    }
                    if (str3.length() == 0) {
                    }
                }
                break;
            case -759499589:
                break;
            case -151542385:
                if (str.equals("motorola")) {
                    try {
                        String property2 = System.getProperty("ro.vendor.product.display");
                        if (property2 != null && property2.length() != 0) {
                            break;
                        }
                    } catch (Exception unused2) {
                    }
                    f30 f30Var2 = f30.f142a;
                    String M2 = f30.M("get-prop", "ro.vendor.product.display", null);
                    if (!xk1.g(M2, "error")) {
                        break;
                    }
                }
                break;
            case 3240200:
                break;
            case 3446443:
                break;
            case 3620012:
                break;
            case 108389869:
                break;
        }
        return str3;
        f30 f30Var3 = f30.f142a;
        String M3 = f30.M("get-prop", "ro.vivo.market.name", null);
        if (!xk1.g(M3, "error")) {
            str3 = am1.E2(M3).toString();
        }
        if (str3.length() == 0) {
            return null;
        }
        return str3;
        f30 f30Var4 = f30.f142a;
        String M4 = f30.M("get-prop", "ro.product.marketname", null);
        if (!xk1.g(M4, "error")) {
            str3 = am1.E2(M4).toString();
        }
        if (str3.length() == 0) {
            return null;
        }
        return str3;
    }

    public static fe1 z() {
        return (fe1) fe1.d.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object D(kz kzVar) {
        hg0 hg0Var;
        int i2;
        try {
            if (kzVar instanceof hg0) {
                hg0Var = (hg0) kzVar;
                int i3 = hg0Var.h;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    hg0Var.h = i3 - Integer.MIN_VALUE;
                    hg0 hg0Var2 = hg0Var;
                    Object obj = hg0Var2.f;
                    m00 m00Var = m00.c;
                    i2 = hg0Var2.h;
                    if (i2 != 0) {
                        xk1.B1(obj);
                        f30 f30Var = f30.f142a;
                        hg0Var2.h = 1;
                        obj = f30.L(f30Var, "share-status", "", null, hg0Var2, 12);
                        if (obj == m00Var) {
                            return m00Var;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        xk1.B1(obj);
                    }
                    return nv1.q((String) obj);
                }
            }
            return nv1.q((String) obj);
        } catch (Exception unused) {
            return null;
        }
        hg0Var = new hg0(this, kzVar);
        hg0 hg0Var22 = hg0Var;
        Object obj2 = hg0Var22.f;
        m00 m00Var2 = m00.c;
        i2 = hg0Var22.h;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object O(kz kzVar) {
        ig0 ig0Var;
        int i2;
        try {
            if (kzVar instanceof ig0) {
                ig0Var = (ig0) kzVar;
                int i3 = ig0Var.h;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    ig0Var.h = i3 - Integer.MIN_VALUE;
                    ig0 ig0Var2 = ig0Var;
                    Object obj = ig0Var2.f;
                    m00 m00Var = m00.c;
                    i2 = ig0Var2.h;
                    if (i2 != 0) {
                        xk1.B1(obj);
                        f30 f30Var = f30.f142a;
                        ig0Var2.h = 1;
                        obj = f30.L(f30Var, "pull-offer", "", null, ig0Var2, 12);
                        if (obj == m00Var) {
                            return m00Var;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        xk1.B1(obj);
                    }
                    return nv1.r((String) obj);
                }
            }
            if (i2 != 0) {
            }
            return nv1.r((String) obj);
        } catch (Exception unused) {
            return null;
        }
        ig0Var = new ig0(this, kzVar);
        ig0 ig0Var22 = ig0Var;
        Object obj2 = ig0Var22.f;
        m00 m00Var2 = m00.c;
        i2 = ig0Var22.h;
    }

    public void S(float f2, sn snVar) {
        gf1 gf1Var = (gf1) ((Drawable) snVar.d);
        boolean useCompatPadding = ((CardView) snVar.e).getUseCompatPadding();
        boolean preventCornerOverlap = ((CardView) snVar.e).getPreventCornerOverlap();
        if (f2 != gf1Var.e || gf1Var.f != useCompatPadding || gf1Var.g != preventCornerOverlap) {
            gf1Var.e = f2;
            gf1Var.f = useCompatPadding;
            gf1Var.g = preventCornerOverlap;
            gf1Var.b(null);
            gf1Var.invalidateSelf();
        }
        if (!((CardView) snVar.e).getUseCompatPadding()) {
            snVar.F(0, 0, 0, 0);
            return;
        }
        gf1 gf1Var2 = (gf1) ((Drawable) snVar.d);
        float f3 = gf1Var2.e;
        float f4 = gf1Var2.f183a;
        int ceil = (int) Math.ceil(hf1.a(f3, f4, ((CardView) snVar.e).getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil(hf1.b(f3, f4, ((CardView) snVar.e).getPreventCornerOverlap()));
        snVar.F(ceil, ceil2, ceil, ceil2);
    }

    public void V(xm0 xm0Var, Runnable runnable) {
        q30.K0(q30.b(za0.b), null, new d1(this, xm0Var, runnable, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object X(String str, String str2, wr0 wr0Var, kz kzVar) {
        bf1 bf1Var;
        int i2;
        if (kzVar instanceof bf1) {
            bf1Var = (bf1) kzVar;
            int i3 = bf1Var.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bf1Var.h = i3 - Integer.MIN_VALUE;
                bf1 bf1Var2 = bf1Var;
                Object obj = bf1Var2.f;
                m00 m00Var = m00.c;
                i2 = bf1Var2.h;
                int i4 = 1;
                if (i2 != 0) {
                    xk1.B1(obj);
                    xw0 xw0Var = new xw0(new cf1(0, str, str2));
                    f30 f30Var = f30.f142a;
                    String jw0Var = xw0Var.toString();
                    xk1.z(jw0Var, "task.toString()");
                    ze1 ze1Var = new ze1(wr0Var, i4);
                    bf1Var2.h = 1;
                    obj = f30Var.K("path-unzip", jw0Var, null, ze1Var, bf1Var2);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                return Boolean.valueOf(xk1.g(obj, "true"));
            }
        }
        bf1Var = new bf1(this, kzVar);
        bf1 bf1Var22 = bf1Var;
        Object obj2 = bf1Var22.f;
        m00 m00Var2 = m00.c;
        i2 = bf1Var22.h;
        int i42 = 1;
        if (i2 != 0) {
        }
        return Boolean.valueOf(xk1.g(obj2, "true"));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Z(ArrayList arrayList, String str, wr0 wr0Var, kz kzVar) {
        df1 df1Var;
        int i2;
        if (kzVar instanceof df1) {
            df1Var = (df1) kzVar;
            int i3 = df1Var.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                df1Var.h = i3 - Integer.MIN_VALUE;
                df1 df1Var2 = df1Var;
                Object obj = df1Var2.f;
                m00 m00Var = m00.c;
                i2 = df1Var2.h;
                if (i2 != 0) {
                    xk1.B1(obj);
                    xw0 xw0Var = new xw0(new ef1(arrayList, 0, str));
                    f30 f30Var = f30.f142a;
                    String jw0Var = xw0Var.toString();
                    xk1.z(jw0Var, "task.toString()");
                    ze1 ze1Var = new ze1(wr0Var, 2);
                    df1Var2.h = 1;
                    obj = f30Var.K("path-zip", jw0Var, null, ze1Var, df1Var2);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                return Boolean.valueOf(xk1.g(obj, "true"));
            }
        }
        df1Var = new df1(this, kzVar);
        df1 df1Var22 = df1Var;
        Object obj2 = df1Var22.f;
        m00 m00Var2 = m00.c;
        i2 = df1Var22.h;
        if (i2 != 0) {
        }
        return Boolean.valueOf(xk1.g(obj2, "true"));
    }

    @Override // a.a5
    public void a() {
    }

    public hu1 b(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            xk1.z(newInstance, "{\n                modelC…wInstance()\n            }");
            return (hu1) newInstance;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }

    @Override // a.wn1
    public int c(CharSequence charSequence, int i2) {
        int i3 = 2;
        for (int i4 = 0; i4 < i2 && i3 == 2; i4++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i4));
            yn1 yn1Var = zn1.f774a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            i3 = 2;
                            break;
                    }
                }
                i3 = 0;
            }
            i3 = 1;
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(String str, String str2, xe1 xe1Var, wr0 wr0Var, kz kzVar) {
        ye1 ye1Var;
        int i2;
        if (kzVar instanceof ye1) {
            ye1Var = (ye1) kzVar;
            int i3 = ye1Var.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ye1Var.h = i3 - Integer.MIN_VALUE;
                ye1 ye1Var2 = ye1Var;
                Object obj = ye1Var2.f;
                m00 m00Var = m00.c;
                i2 = ye1Var2.h;
                if (i2 != 0) {
                    xk1.B1(obj);
                    int i4 = 0;
                    xw0 xw0Var = new xw0(new af1(str, str2, xe1Var, i4));
                    f30 f30Var = f30.f142a;
                    String jw0Var = xw0Var.toString();
                    xk1.z(jw0Var, "task.toString()");
                    ze1 ze1Var = new ze1(wr0Var, i4);
                    ye1Var2.h = 1;
                    obj = f30Var.K("path-copy", jw0Var, null, ze1Var, ye1Var2);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                return Boolean.valueOf(xk1.g(obj, "true"));
            }
        }
        ye1Var = new ye1(this, kzVar);
        ye1 ye1Var22 = ye1Var;
        Object obj2 = ye1Var22.f;
        m00 m00Var2 = m00.c;
        i2 = ye1Var22.h;
        if (i2 != 0) {
        }
        return Boolean.valueOf(xk1.g(obj2, "true"));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m(kz kzVar) {
        os osVar;
        int i2;
        Iterator it;
        double d2;
        if (kzVar instanceof os) {
            osVar = (os) kzVar;
            int i3 = osVar.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                osVar.h = i3 - Integer.MIN_VALUE;
                Object obj = osVar.f;
                m00 m00Var = m00.c;
                i2 = osVar.h;
                if (i2 != 0) {
                    xk1.B1(obj);
                    osVar.h = 1;
                    obj = f30.f142a.i("battery", new String[0], osVar);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                List w2 = am1.w2((CharSequence) obj, new String[]{"\n"}, 0, 6);
                BatteryStatus batteryStatus = new BatteryStatus();
                it = w2.iterator();
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                while (it.hasNext()) {
                    String obj2 = am1.D2((String) it.next()).toString();
                    int j2 = am1.j2(obj2, ":", 0, false, 6);
                    if (j2 > Integer.MIN_VALUE && j2 < obj2.length() - 1) {
                        String substring = obj2.substring(am1.j2(obj2, ":", 0, false, 6) + 1);
                        xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                        String obj3 = am1.D2(substring).toString();
                        try {
                            if (am1.z2(obj2, "status")) {
                                if (!z) {
                                    batteryStatus.statusText = obj3;
                                    z = true;
                                }
                            } else if (am1.z2(obj2, "level")) {
                                if (!z2) {
                                    batteryStatus.capacity = Integer.parseInt(obj3);
                                    z2 = true;
                                }
                            } else if (am1.z2(obj2, "voltage")) {
                                if (obj3.length() > 1) {
                                    char charAt = obj3.charAt(0);
                                    String substring2 = obj3.substring(1);
                                    xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                                    d2 = Double.parseDouble(charAt + "." + substring2);
                                } else {
                                    d2 = 0.0d;
                                }
                                batteryStatus.voltage = d2;
                            } else if (am1.z2(obj2, "temperature") && !z3) {
                                try {
                                    batteryStatus.temperature = Float.parseFloat(obj3) / 10.0d;
                                } catch (Exception unused) {
                                }
                                z3 = true;
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                return batteryStatus;
            }
        }
        osVar = new os(this, kzVar);
        Object obj4 = osVar.f;
        m00 m00Var2 = m00.c;
        i2 = osVar.h;
        if (i2 != 0) {
        }
        List w22 = am1.w2((CharSequence) obj4, new String[]{"\n"}, 0, 6);
        BatteryStatus batteryStatus2 = new BatteryStatus();
        it = w22.iterator();
        boolean z4 = false;
        boolean z22 = false;
        boolean z32 = false;
        while (it.hasNext()) {
        }
        return batteryStatus2;
    }
}
