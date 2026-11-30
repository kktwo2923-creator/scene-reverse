package a;

import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.omarea.Scene;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class pd1 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f461a;
    public final sd1 b;
    public boolean c;
    public ArrayList d;
    public final ym1 e;
    public final ym1 f;

    public pd1() {
        String str;
        HashMap hashMap = new HashMap();
        this.f461a = hashMap;
        this.b = new sd1("[ ]+");
        this.e = new ym1(o00.g);
        this.f = new ym1(new wf1(7, this));
        String str2 = sg0.f545a;
        fq fqVar = Scene.e;
        String d = sg0.d(nv1.u(), "refresh_rate.conf");
        xk1.A(d, "path");
        e(lx0.d(d));
        if (hashMap.size() == 0) {
            fq fqVar2 = Scene.e;
            try {
                InputStream open = nv1.u().getAssets().open("refresh_rate.txt");
                xk1.z(open, "context.assets.open(fileName)");
                byte[] Y0 = xk1.Y0(open);
                Charset defaultCharset = Charset.defaultCharset();
                xk1.z(defaultCharset, "defaultCharset()");
                String str3 = new String(Y0, defaultCharset);
                Pattern compile = Pattern.compile("\r\n");
                xk1.z(compile, "compile(pattern)");
                String replaceAll = compile.matcher(str3).replaceAll("\n");
                xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
                Pattern compile2 = Pattern.compile("\r\t");
                xk1.z(compile2, "compile(pattern)");
                String replaceAll2 = compile2.matcher(replaceAll).replaceAll("\t");
                xk1.z(replaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
                Pattern compile3 = Pattern.compile("\r");
                xk1.z(compile3, "compile(pattern)");
                str = compile3.matcher(replaceAll2).replaceAll("\n");
                xk1.z(str, "nativePattern.matcher(in…).replaceAll(replacement)");
            } catch (Exception unused) {
                str = "";
            }
            List<String> w2 = am1.w2(str, new String[]{"\n"}, 0, 6);
            List c = c();
            ArrayList arrayList = new ArrayList(sq.Y1(c, 10));
            Iterator it = c.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(xk1.m1(((md1) it.next()).d)));
            }
            int d2 = d();
            for (String str4 : w2) {
                if (!am1.z2(str4, "#")) {
                    List d3 = this.b.d(str4);
                    if (d3.size() == 3) {
                        int parseInt = Integer.parseInt((String) d3.get(1));
                        int parseInt2 = Integer.parseInt((String) d3.get(2));
                        parseInt = arrayList.contains(Integer.valueOf(parseInt)) ? parseInt : parseInt >= 90 ? d2 : 60;
                        parseInt2 = arrayList.contains(Integer.valueOf(parseInt2)) ? parseInt2 : parseInt2 >= 90 ? d2 : 60;
                        Object obj = d3.get(0);
                        nd1 nd1Var = new nd1();
                        nd1Var.b = parseInt;
                        nd1Var.f410a = parseInt2;
                        this.f461a.put(obj, nd1Var);
                    }
                }
            }
            this.c = true;
            h();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|8|(1:(1:11)(2:20|21))(3:22|23|(1:25))|12|(2:14|15)|18|19))|27|6|7|8|(0)(0)|12|(0)|18|19) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060 A[Catch: Exception -> 0x007f, TRY_LEAVE, TryCatch #0 {Exception -> 0x007f, blocks: (B:11:0x0025, B:12:0x004b, B:14:0x0060, B:23:0x0034), top: B:8:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, kz kzVar) {
        od1 od1Var;
        int i;
        List w2;
        if (kzVar instanceof od1) {
            od1Var = (od1) kzVar;
            int i2 = od1Var.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                od1Var.h = i2 - Integer.MIN_VALUE;
                od1 od1Var2 = od1Var;
                Object obj = od1Var2.f;
                m00 m00Var = m00.c;
                i = od1Var2.h;
                if (i != 0) {
                    xk1.B1(obj);
                    f30 f30Var = f30.f142a;
                    od1Var2.h = 1;
                    obj = f30.L(f30Var, "app-refresh-rate", str, new Long(500L), od1Var2, 8);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                w2 = am1.w2((CharSequence) obj, new String[]{" "}, 0, 6);
                if (w2.size() == 3) {
                    nd1 nd1Var = new nd1();
                    nd1Var.b = Integer.parseInt((String) w2.get(1));
                    nd1Var.f410a = Integer.parseInt((String) w2.get(2));
                    return nd1Var;
                }
                return new nd1();
            }
        }
        od1Var = new od1(this, kzVar);
        od1 od1Var22 = od1Var;
        Object obj2 = od1Var22.f;
        m00 m00Var2 = m00.c;
        i = od1Var22.h;
        if (i != 0) {
        }
        w2 = am1.w2((CharSequence) obj2, new String[]{" "}, 0, 6);
        if (w2.size() == 3) {
        }
        return new nd1();
    }

    public final nd1 b(String str) {
        xk1.A(str, "app");
        HashMap hashMap = this.f461a;
        if (!hashMap.containsKey(str)) {
            return null;
        }
        Object obj = hashMap.get(str);
        xk1.x(obj);
        return (nd1) obj;
    }

    public final List c() {
        if (((Boolean) this.f.a()).booleanValue()) {
            return xk1.E0(new md1(60.0f, 60, 1440, 3200), new md1(90.0f, 90, 1440, 3200), new md1(120.0f, 120, 1440, 3200));
        }
        if (this.d == null) {
            fq fqVar = Scene.e;
            Object systemService = nv1.u().getSystemService("window");
            xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
            xk1.z(supportedModes, "display.supportedModes");
            ArrayList arrayList = new ArrayList(supportedModes.length);
            for (Display.Mode mode : supportedModes) {
                arrayList.add(new md1(mode.getRefreshRate(), mode.getModeId(), mode.getPhysicalWidth(), mode.getPhysicalHeight()));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((md1) next).b == point.x) {
                    arrayList2.add(next);
                }
            }
            this.d = arrayList2;
            if (arrayList2.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (((md1) next2).b != point.x) {
                        arrayList3.add(next2);
                    }
                }
                this.d = arrayList3;
            }
        }
        ArrayList arrayList4 = this.d;
        xk1.x(arrayList4);
        return arrayList4;
    }

    public final int d() {
        Iterator it = c().iterator();
        float f = 60.0f;
        while (it.hasNext()) {
            float f2 = ((md1) it.next()).d;
            if (f2 > f) {
                f = f2;
            }
        }
        return xk1.m1(f);
    }

    public final void e(String str) {
        xk1.A(str, "content");
        Iterator it = am1.w2(str, new String[]{"\n"}, 0, 6).iterator();
        while (it.hasNext()) {
            List d = this.b.d((String) it.next());
            if (d.size() == 3) {
                Object obj = d.get(0);
                nd1 nd1Var = new nd1();
                nd1Var.b = Integer.parseInt((String) d.get(1));
                nd1Var.f410a = Integer.parseInt((String) d.get(2));
                this.f461a.put(obj, nd1Var);
            }
        }
    }

    public final String f() {
        String str = sg0.f545a;
        fq fqVar = Scene.e;
        String d = sg0.d(nv1.u(), "refresh_rate.conf");
        xk1.A(d, "path");
        lx0 lx0Var = lx0.f363a;
        return lx0.d(d);
    }

    public final boolean g() {
        Object obj;
        if (d() > 60) {
            Iterator it = c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (xk1.m1(((md1) obj).d) == 60) {
                    break;
                }
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    public final void h() {
        if (this.c) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : this.f461a.entrySet()) {
                sb.append((String) entry.getKey());
                sb.append(" ");
                sb.append(((nd1) entry.getValue()).b);
                sb.append(" ");
                sb.append(((nd1) entry.getValue()).f410a);
                sb.append("\n");
            }
            String str = sg0.f545a;
            String sb2 = sb.toString();
            xk1.z(sb2, "builder.toString()");
            Charset defaultCharset = Charset.defaultCharset();
            xk1.z(defaultCharset, "defaultCharset()");
            byte[] bytes = sb2.getBytes(defaultCharset);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            fq fqVar = Scene.e;
            sg0.i(nv1.u(), "refresh_rate.conf", bytes);
            this.c = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(String str, Integer num, Integer num2) {
        int i;
        xk1.A(str, "app");
        this.c = true;
        HashMap hashMap = this.f461a;
        if ((num != null && num.intValue() == 0) || ((num2 != null && num2.intValue() == 0) || (num == null && num2 == null))) {
            hashMap.remove(str);
            return;
        }
        nd1 b = b(str);
        int i2 = 0;
        if (num == null) {
            num = b != null ? Integer.valueOf(b.b) : null;
            if (num == null) {
                i = 0;
                if (num2 == null) {
                    i2 = num2.intValue();
                } else {
                    Integer valueOf = b != null ? Integer.valueOf(b.f410a) : null;
                    if (valueOf != null) {
                        i2 = valueOf.intValue();
                    }
                }
                nd1 nd1Var = new nd1();
                nd1Var.b = i;
                nd1Var.f410a = i2;
                hashMap.put(str, nd1Var);
            }
        }
        i = num.intValue();
        if (num2 == null) {
        }
        nd1 nd1Var2 = new nd1();
        nd1Var2.b = i;
        nd1Var2.f410a = i2;
        hashMap.put(str, nd1Var2);
    }
}
