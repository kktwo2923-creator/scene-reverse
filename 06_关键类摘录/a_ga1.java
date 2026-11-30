package a;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.view.accessibility.AccessibilityNodeInfo;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.io.File;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public class ga1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f175a;

    public /* synthetic */ ga1(int i) {
        this.f175a = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ga1(int i, int i2) {
        this(2);
        this.f175a = i;
        switch (i) {
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                this(4);
                break;
            case 5:
                this(5);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
            case 8:
            case 9:
            case 15:
            default:
                break;
            case 7:
                this(7);
                break;
            case 10:
                this(10);
                break;
            case 11:
                this(11);
                break;
            case 12:
                this(12);
                break;
            case 13:
                this(13);
                break;
            case 14:
                this(14);
                break;
            case 16:
                this(16);
                break;
            case 17:
                this(17);
                break;
            case 18:
                this(18);
                break;
            case 19:
                this(19);
                break;
            case 20:
                this(20);
                break;
            case 21:
                this(21);
                break;
            case 22:
                this(22);
                break;
            case 23:
                this(23);
                break;
            case 24:
                this(24);
                break;
            case 25:
                this(25);
                break;
            case 26:
                this(26);
                break;
            case 27:
                this(27);
                break;
            case 28:
                this(28);
                break;
            case 29:
                this(29);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(ga1 ga1Var, kz kzVar) {
        zg1 zg1Var;
        int i;
        ArrayList arrayList;
        Object obj;
        Object obj2;
        ga1Var.getClass();
        if (kzVar instanceof zg1) {
            zg1Var = (zg1) kzVar;
            int i2 = zg1Var.i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zg1Var.i = i2 - Integer.MIN_VALUE;
                Object obj3 = zg1Var.g;
                m00 m00Var = m00.c;
                i = zg1Var.i;
                if (i != 0) {
                    xk1.B1(obj3);
                    ArrayList arrayList2 = new ArrayList();
                    if (Build.VERSION.SDK_INT < 28) {
                        return arrayList2;
                    }
                    zg1Var.f = arrayList2;
                    zg1Var.i = 1;
                    Object i3 = f30.f142a.i("activity", new String[]{"lru"}, zg1Var);
                    if (i3 == m00Var) {
                        return m00Var;
                    }
                    arrayList = arrayList2;
                    obj3 = i3;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    arrayList = zg1Var.f;
                    xk1.B1(obj3);
                }
                String[] strArr = {"fg", "fore", "vis", "vis+", "TOP", "IMPF"};
                int i4 = 0;
                for (String str : am1.w2((CharSequence) obj3, new String[]{"\n"}, 0, 6)) {
                    int i5 = i4 + 1;
                    if (i4 >= 10) {
                        return arrayList;
                    }
                    List d = kh1.q.d(str);
                    Iterator it = d.iterator();
                    while (true) {
                        obj = null;
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (sq.Z1(strArr, (String) obj2)) {
                            break;
                        }
                    }
                    if (obj2 != null) {
                        ListIterator listIterator = d.listIterator(d.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                break;
                            }
                            Object previous = listIterator.previous();
                            if (am1.d2((String) previous, "/")) {
                                obj = previous;
                                break;
                            }
                        }
                        String str2 = (String) obj;
                        if (str2 != null) {
                            String substring = str2.substring(am1.j2(str2, ":", 0, false, 6) + 1, am1.n2(str2, "/", 6));
                            xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                            arrayList.add(substring);
                        }
                    }
                    i4 = i5;
                }
                return arrayList;
            }
        }
        zg1Var = new zg1(ga1Var, kzVar);
        Object obj32 = zg1Var.g;
        m00 m00Var2 = m00.c;
        i = zg1Var.i;
        if (i != 0) {
        }
        String[] strArr2 = {"fg", "fore", "vis", "vis+", "TOP", "IMPF"};
        int i42 = 0;
        while (r10.hasNext()) {
        }
        return arrayList;
    }

    public static void b(ga1 ga1Var, Context context, int i) {
        xk1.A(context, "context");
        new Thread(new ai1(ga1Var, i, null, context, new Handler(Looper.getMainLooper()))).start();
    }

    public static boolean c(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo.getActionList().contains(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK)) {
            return accessibilityNodeInfo.performAction(16);
        }
        return false;
    }

    public static AccessibilityNodeInfo d(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo.isClickable()) {
            AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
            return (parent == null || !xk1.g(parent.getClassName(), "android.widget.Button")) ? accessibilityNodeInfo : parent;
        }
        AccessibilityNodeInfo parent2 = accessibilityNodeInfo.getParent();
        if (parent2 != null) {
            return d(parent2);
        }
        return null;
    }

    public static void e(String str) {
        xk1.A(str, "app");
        if (kh1.o.c(str)) {
            if (xk1.g(str, "com.android.vending")) {
                mz.l(new mz());
                return;
            }
            f30 f30Var = f30.f142a;
            String i = xk1.g(f30.u(), "adb") ? dl1.i("pm disable-user ", str, " 2>/dev/null") : dl1.i("pm disable ", str, " 2>/dev/null");
            xk1.A(i, "shell");
            f30.m(i);
        }
    }

    public static String f() {
        Object obj;
        f30 f30Var = f30.f142a;
        jw0 p = f30.p(1000L, "device-id", "");
        if (p != null) {
            String[] strArr = {"serial_id", "serial_no", "cpu_id", "gid"};
            ArrayList arrayList = new ArrayList(4);
            for (int i = 0; i < 4; i++) {
                String str = strArr[i];
                arrayList.add(p.f295a.containsKey(str) ? p.h(str) : "");
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                String str2 = (String) obj;
                xk1.z(str2, "it");
                if (str2.length() > 0) {
                    break;
                }
            }
            String str3 = (String) obj;
            if (str3 != null) {
                return str3;
            }
        }
        return "";
    }

    public static int h() {
        return ((Number) jv.f.a()).intValue();
    }

    public static int i() {
        return ((Number) jv.g.a()).intValue();
    }

    public static String j() {
        fq fqVar = Scene.e;
        String F = nv1.F("area", "cn");
        return xk1.g(F, "gb") ? "https://vtools.online" : xk1.g(F, "cn2") ? "http://scene7.omarea.com:8080" : "https://omarea.com";
    }

    public static String k() {
        String obj;
        ql qlVar = a41.c;
        if (qlVar.r() == null) {
            rw b = a41.b();
            String str = b != null ? b.j : null;
            if (str == null || str.length() == 0) {
                qlVar.V();
            } else {
                if (am1.z2(str, "/")) {
                    lx0 lx0Var = lx0.f363a;
                    obj = lx0.d(str);
                } else {
                    try {
                        String property = System.getProperty(str);
                        if (property != null && property.length() != 0) {
                            obj = am1.E2(property).toString();
                        }
                    } catch (Exception unused) {
                    }
                    f30 f30Var = f30.f142a;
                    String M = f30.M("get-prop", str, null);
                    obj = xk1.g(M, "error") ? "" : am1.E2(M).toString();
                }
                qlVar.d = obj;
            }
        }
        String r = qlVar.r();
        return r == null ? "" : r;
    }

    public static String l() {
        if (r()) {
            return "SOURCE_OUTSIDE";
        }
        fq fqVar = Scene.e;
        String F = nv1.F("scene_profile_source", "UNKNOWN");
        if (!xk1.g(F, "SOURCE_SCENE_CUSTOM") && !p()) {
            return "SOURCE_NONE";
        }
        xk1.x(F);
        return F;
    }

    public static Drawable m(String str) {
        if (xk1.g(str, a41.i)) {
            fq fqVar = Scene.e;
            return nv1.u().getDrawable(R.drawable.powercfg_powersave);
        }
        if (xk1.g(str, a41.l)) {
            fq fqVar2 = Scene.e;
            return nv1.u().getDrawable(R.drawable.powercfg_balance);
        }
        if (xk1.g(str, a41.j)) {
            fq fqVar3 = Scene.e;
            return nv1.u().getDrawable(R.drawable.powercfg_performance);
        }
        if (xk1.g(str, a41.k)) {
            fq fqVar4 = Scene.e;
            return nv1.u().getDrawable(R.drawable.powercfg_fast);
        }
        if (!xk1.g(str, a41.m)) {
            return null;
        }
        fq fqVar5 = Scene.e;
        return nv1.u().getDrawable(R.drawable.powercfg_pedestal);
    }

    public static vw0 n(Context context, String str) {
        xk1.A(context, "context");
        xk1.A(str, "dbName");
        if (!xk1.g(str, "default_cloud.db")) {
            String absolutePath = context.getDatabasePath(str).getAbsolutePath();
            xk1.z(absolutePath, "targetPath");
            String packageName = context.getPackageName();
            xk1.z(packageName, "context.packageName");
            String t2 = am1.t2(absolutePath, packageName, "com.xiaomi.joyose");
            String str2 = "cp -f " + t2 + " " + absolutePath + " && chmod 777 " + absolutePath + "\ncp -f " + t2 + "-journal " + absolutePath + "-journal && chmod 777 " + absolutePath + "-journal";
            xk1.A(str2, "shell");
            f30 f30Var = f30.f142a;
            f30.m(str2);
        }
        return new vw0(context, str);
    }

    public static String o(String str) {
        xk1.A(str, "mode");
        if (xk1.g(str, a41.i)) {
            fq fqVar = Scene.e;
            String string = nv1.u().getString(R.string.powersave);
            xk1.z(string, "Scene.context.getString(R.string.powersave)");
            return string;
        }
        if (xk1.g(str, a41.j)) {
            fq fqVar2 = Scene.e;
            String string2 = nv1.u().getString(R.string.performance);
            xk1.z(string2, "Scene.context.getString(R.string.performance)");
            return string2;
        }
        if (xk1.g(str, a41.k)) {
            fq fqVar3 = Scene.e;
            String string3 = nv1.u().getString(R.string.fast);
            xk1.z(string3, "Scene.context.getString(R.string.fast)");
            return string3;
        }
        if (xk1.g(str, a41.l)) {
            fq fqVar4 = Scene.e;
            String string4 = nv1.u().getString(R.string.balance);
            xk1.z(string4, "Scene.context.getString(R.string.balance)");
            return string4;
        }
        if (xk1.g(str, a41.m)) {
            fq fqVar5 = Scene.e;
            String string5 = nv1.u().getString(R.string.pedestal);
            xk1.z(string5, "Scene.context.getString(R.string.pedestal)");
            return string5;
        }
        if (xk1.g(str, a41.o)) {
            fq fqVar6 = Scene.e;
            String string6 = nv1.u().getString(R.string.kepp_state);
            xk1.z(string6, "Scene.context.getString(R.string.kepp_state)");
            return string6;
        }
        if (xk1.g(str, a41.n)) {
            fq fqVar7 = Scene.e;
            String string7 = nv1.u().getString(R.string.uperf_auto);
            xk1.z(string7, "Scene.context.getString(R.string.uperf_auto)");
            return string7;
        }
        if (xk1.g(str, "")) {
            fq fqVar8 = Scene.e;
            String string8 = nv1.u().getString(R.string.global_default);
            xk1.z(string8, "Scene.context.getString(R.string.global_default)");
            return string8;
        }
        fq fqVar9 = Scene.e;
        String string9 = nv1.u().getString(R.string.unknown_mode);
        xk1.z(string9, "Scene.context.getString(R.string.unknown_mode)");
        return string9;
    }

    public static boolean p() {
        String str = sg0.f545a;
        fq fqVar = Scene.e;
        return new File(sg0.d(nv1.u(), "profile.json")).exists();
    }

    public static void q(Activity activity, Bitmap bitmap, boolean z) {
        xk1.A(activity, "activity");
        int hashCode = activity.hashCode();
        if (bitmap == null) {
            bt.f = null;
            bt.h.put(Integer.valueOf(hashCode), null);
            return;
        }
        int hashCode2 = bitmap.hashCode();
        bt.h.put(Integer.valueOf(hashCode), Integer.valueOf(hashCode2));
        LruCache lruCache = bt.g;
        Bitmap bitmap2 = (Bitmap) lruCache.get(Integer.valueOf(hashCode2));
        if (bitmap2 != null) {
            bt.f = bitmap2;
            return;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 192, (int) (bitmap.getHeight() / (bitmap.getWidth() / 192.0f)), false);
        xk1.z(createScaledBitmap, "createScaledBitmap(\n    …lse\n                    )");
        Boolean valueOf = Boolean.valueOf(z);
        int height = createScaledBitmap.getHeight();
        int width = createScaledBitmap.getWidth();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        ColorMatrix colorMatrix = new ColorMatrix();
        float f = valueOf.booleanValue() ? 0.7f : 1.2f;
        colorMatrix.set(new float[]{f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(createScaledBitmap, 0.0f, 0.0f, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(valueOf.booleanValue() ? -16777216 : Color.rgb(220, 220, 220));
        paint.setAlpha(valueOf.booleanValue() ? 80 : 120);
        canvas.drawRect(0.0f, 0.0f, width, height, paint);
        if (z) {
            bt.k.setColor(bt.i);
        } else {
            bt.k.setColor(bt.j);
        }
        bt.f = xk1.Z(createBitmap, 16, false);
        lruCache.put(Integer.valueOf(hashCode2), bt.f);
    }

    public static boolean r() {
        if (ma1.b == null) {
            f30 f30Var = f30.f142a;
            if (xk1.g(f30.u(), "root")) {
                Boolean valueOf = Boolean.valueOf(mz.o("/data/powercfg.sh", true));
                ma1.b = valueOf;
                if (xk1.g(valueOf, Boolean.TRUE)) {
                    ma1 ma1Var = new ma1();
                    ma1Var.a();
                    new kd0(false);
                    jw0 jw0Var = new jw0();
                    jw0Var.o(new jw0(), "alias");
                    jw0Var.o(new jw0(), "presets");
                    jw0 jw0Var2 = new jw0();
                    String str = a41.i;
                    jw0 jw0Var3 = new jw0();
                    jw0Var3.o(kd0.f(str), "call");
                    jw0Var2.o(jw0Var3, str);
                    String str2 = a41.l;
                    jw0 jw0Var4 = new jw0();
                    jw0Var4.o(kd0.f(str2), "call");
                    jw0Var2.o(jw0Var4, str2);
                    String str3 = a41.j;
                    jw0 jw0Var5 = new jw0();
                    jw0Var5.o(kd0.f(str3), "call");
                    jw0Var2.o(jw0Var5, str3);
                    String str4 = a41.k;
                    jw0 jw0Var6 = new jw0();
                    jw0Var6.o(kd0.f(str4), "call");
                    jw0Var2.o(jw0Var6, str4);
                    String str5 = a41.m;
                    jw0 jw0Var7 = new jw0();
                    jw0Var7.o(new hw0(), "call");
                    jw0Var2.o(jw0Var7, str5);
                    jw0Var.o(jw0Var2, "schemes");
                    jw0Var.o(kd0.d(), "apps");
                    jw0Var.o(kd0.d(), "games");
                    String r = jw0Var.r(2);
                    xk1.z(r, "json");
                    String str6 = sg0.f545a;
                    Charset charset = gv.f197a;
                    byte[] bytes = r.getBytes(charset);
                    xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                    Application application = ma1Var.f370a;
                    sg0.i(application, "profile.json", bytes);
                    if (mz.p("/data/powercfg.json")) {
                        byte[] bytes2 = lx0.d("/data/powercfg.json").getBytes(charset);
                        xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
                        sg0.i(application, "manifest.json", bytes2);
                    } else {
                        sg0.h(application, "outside.json", "manifest.json");
                    }
                    byte[] bytes3 = "sh /data/powercfg.sh \"$@\"".getBytes(charset);
                    xk1.z(bytes3, "this as java.lang.String).getBytes(charset)");
                    sg0.i(application, "powercfg.sh", bytes3);
                    ma1.b(ma1Var);
                }
            }
        }
        return xk1.g(ma1.b, Boolean.TRUE);
    }

    public static void s(String str) {
        xk1.A(str, "app");
        if (kh1.o.c(str)) {
            if (xk1.g(str, "com.android.vending")) {
                mz.l(new mz());
                return;
            }
            String str2 = "pm suspend " + str + "\nam force-stop " + str + " || am kill current " + str;
            xk1.A(str2, "shell");
            f30 f30Var = f30.f142a;
            f30.m(str2);
        }
    }

    public static boolean t() {
        if (dl1.w("/sbin/busybox") || dl1.w("/system/xbin/busybox") || dl1.w("/system/sbin/busybox") || dl1.w("/system/bin/busybox") || dl1.w("/vendor/bin/busybox") || dl1.w("/vendor/xbin/busybox") || dl1.w("/odm/bin/busybox")) {
            return true;
        }
        try {
            Runtime.getRuntime().exec("busybox --help").destroy();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean u(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityService accessibilityService) {
        xk1.A(accessibilityService, "service");
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        Point point = new Point(((rect.right - rect.left) / 2) + rect.left, ((rect.bottom - rect.top) / 2) + rect.top);
        GestureDescription.Builder builder = new GestureDescription.Builder();
        Path path = new Path();
        path.moveTo(point.x, point.y);
        builder.addStroke(new GestureDescription.StrokeDescription(path, 0L, 20L));
        GestureDescription build = builder.build();
        xk1.z(build, "gesture");
        return accessibilityService.dispatchGesture(build, new xq(), null);
    }

    public static void v(String str) {
        xk1.A(str, "app");
        if (kh1.o.c(str)) {
            kh1 kh1Var = kh1.p;
            if (kh1Var != null) {
                kh1Var.m(str);
            }
            if (xk1.g(str, "com.android.vending") || xk1.g(str, "com.google.android.googlequicksearchbox")) {
                String j = dl1.j("pm enable com.google.android.gsf 2> /dev/null\npm enable com.google.android.gsf.login 2> /dev/null\npm enable com.google.android.gms 2> /dev/null\npm enable ", str, " 2> /dev/null\npm enable-user ", str, " 2> /dev/null\npm enable com.google.android.play.games 2> /dev/null\npm enable com.google.android.syncadapters.contacts 2> /dev/null");
                xk1.A(j, "shell");
                f30 f30Var = f30.f142a;
                f30.m(j);
            }
            String str2 = "pm unsuspend " + str + "\nsu 1000 -c 'pm unsuspend " + str + "' 2>/dev/null\npm enable " + str;
            xk1.A(str2, "shell");
            f30 f30Var2 = f30.f142a;
            f30.m(str2);
        }
    }

    public static void w(Context context, jw0 jw0Var) {
        int i = w80.f674a;
        nv1.j(context, dl1.i("下载新版本", jw0Var.h("versionName"), " ？"), "更新内容：\n\n".concat(jw0Var.h("message")), new vp(jw0Var, 7, context), null).b(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015d A[EDGE_INSN: B:47:0x015d->B:38:0x015d BREAK  A[LOOP:2: B:32:0x0149->B:46:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, kz kzVar) {
        fa1 fa1Var;
        int i;
        ArrayList arrayList;
        Iterator it;
        Integer Z1;
        String str2;
        Object obj;
        if (kzVar instanceof fa1) {
            fa1Var = (fa1) kzVar;
            int i2 = fa1Var.i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fa1Var.i = i2 - Integer.MIN_VALUE;
                Object obj2 = fa1Var.g;
                Object obj3 = m00.c;
                i = fa1Var.i;
                Object obj4 = null;
                if (i != 0) {
                    xk1.B1(obj2);
                    if (str == null) {
                        return null;
                    }
                    f30 f30Var = f30.f142a;
                    String M = f30.M("pidof", str, new Long(1000L));
                    if (M.length() == 0 || xk1.g(M, "error")) {
                        return null;
                    }
                    List w2 = am1.w2(M, new String[]{" "}, 0, 6);
                    if (w2.size() <= 1) {
                        return new Integer(Integer.parseInt((String) ww.w2(w2)));
                    }
                    lx0 lx0Var = lx0.f363a;
                    List w22 = am1.w2(am1.D2(lx0.d("/dev/cpuset/top-app/cgroup.procs")).toString(), new String[]{"\n"}, 0, 6);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : w2) {
                        if (w22.contains((String) obj5)) {
                            arrayList2.add(obj5);
                        }
                    }
                    if (arrayList2.size() <= 1) {
                        String str3 = (String) ww.y2(arrayList2);
                        if (str3 != null) {
                            return new Integer(Integer.parseInt(str3));
                        }
                        return null;
                    }
                    lx0 lx0Var2 = lx0.f363a;
                    ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add("/proc/" + ((String) it2.next()) + "/status");
                    }
                    String[] strArr = (String[]) arrayList3.toArray(new String[0]);
                    fa1Var.f = arrayList2;
                    fa1Var.i = 1;
                    obj2 = lx0Var2.f(strArr, fa1Var);
                    if (obj2 == obj3) {
                        return obj3;
                    }
                    arrayList = arrayList2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    arrayList = fa1Var.f;
                    xk1.B1(obj2);
                }
                Object[] objArr = (Object[]) obj2;
                ArrayList arrayList4 = new ArrayList(objArr.length);
                for (Object obj6 : objArr) {
                    String str4 = (String) obj6;
                    if (str4 != null) {
                        Iterator it3 = am1.w2(str4, new String[]{"\n"}, 0, 6).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it3.next();
                            if (am1.z2((String) obj, "PPid:")) {
                                break;
                            }
                        }
                        String str5 = (String) obj;
                        if (str5 != null) {
                            String substring = str5.substring(5);
                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                            str2 = am1.D2(substring).toString();
                            arrayList4.add(str2);
                        }
                    }
                    str2 = null;
                    arrayList4.add(str2);
                }
                it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (arrayList4.contains((String) next)) {
                        obj4 = next;
                        break;
                    }
                }
                String str6 = (String) obj4;
                return (str6 != null || (Z1 = yl1.Z1(str6)) == null) ? new Integer(-1) : Z1;
            }
        }
        fa1Var = new fa1(this, kzVar);
        Object obj22 = fa1Var.g;
        Object obj32 = m00.c;
        i = fa1Var.i;
        Object obj42 = null;
        if (i != 0) {
        }
        Object[] objArr2 = (Object[]) obj22;
        ArrayList arrayList42 = new ArrayList(objArr2.length);
        while (r2 < r1) {
        }
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        String str62 = (String) obj42;
        if (str62 != null) {
        }
    }

    public final String toString() {
        switch (this.f175a) {
            case 1:
                return f();
            default:
                return super.toString();
        }
    }
}
