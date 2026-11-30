package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.view.accessibility.AccessibilityManager;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class d4 extends tx0 implements lr0 {
    public static final d4 e = new d4(0);
    public static final d4 f = new d4(1);
    public static final d4 g = new d4(2);
    public static final d4 h = new d4(3);
    public static final d4 i = new d4(4);
    public static final d4 j = new d4(5);
    public static final d4 k = new d4(6);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d4(int i2) {
        super(0);
        this.d = i2;
    }

    public final Boolean a() {
        boolean z;
        switch (this.d) {
            case 1:
                return Boolean.TRUE;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                f30 f30Var = f30.f142a;
                return Boolean.valueOf(xk1.g(f30.u(), "root"));
            default:
                fq fqVar = Scene.e;
                Object systemService = nv1.u().getSystemService("accessibility");
                xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
                while (true) {
                    z = false;
                    if (it.hasNext()) {
                        String id = it.next().getId();
                        xk1.z(id, "serviceInfo.id");
                        if (am1.e2(id, "AccessibilitySceneMode", false)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    @Override // a.lr0
    public final Object b() {
        ArrayList arrayList;
        List list;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fq fqVar = Scene.e;
                return nv1.u().getSharedPreferences("powercfg", 0);
            case 1:
                return a();
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return a();
            case 3:
                t10 t10Var = new t10();
                lx0 lx0Var = lx0.f363a;
                String str = t10Var.g;
                y61 a2 = lx0.a(new String[]{str, "/sys/devices/system/cpu/bus_dcvs/DDR/available_frequencies"});
                String str2 = a2 != null ? (String) a2.d : null;
                if (str2 == null || str2.length() == 0) {
                    arrayList = new ArrayList();
                } else {
                    xk1.x(a2);
                    CharSequence charSequence = (CharSequence) a2.d;
                    Pattern compile = Pattern.compile("\\s");
                    xk1.z(compile, "compile(pattern)");
                    xk1.A(charSequence, "input");
                    am1.u2(0);
                    Matcher matcher = compile.matcher(charSequence);
                    if (matcher.find()) {
                        ArrayList arrayList2 = new ArrayList(10);
                        int i2 = 0;
                        do {
                            arrayList2.add(charSequence.subSequence(i2, matcher.start()).toString());
                            i2 = matcher.end();
                        } while (matcher.find());
                        arrayList2.add(charSequence.subSequence(i2, charSequence.length()).toString());
                        list = arrayList2;
                    } else {
                        list = xk1.D0(charSequence.toString());
                    }
                    ArrayList arrayList3 = new ArrayList(sq.Y1(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(Long.valueOf(Long.parseLong((String) it.next())));
                    }
                    if (xk1.g(a2.c, str)) {
                        ArrayList arrayList4 = new ArrayList(sq.Y1(arrayList3, 10));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(Integer.valueOf((int) (((Number) it2.next()).longValue() / 1000)));
                        }
                        arrayList = ww.Q2(arrayList4);
                    } else {
                        ArrayList arrayList5 = new ArrayList(sq.Y1(arrayList3, 10));
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            arrayList5.add(Integer.valueOf((int) ((Number) it3.next()).longValue()));
                        }
                        arrayList = ww.Q2(arrayList5);
                    }
                }
                return arrayList.isEmpty() ? xk1.M0(0, 1) : arrayList;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return c();
            case 5:
                return a();
            default:
                return c();
        }
    }

    public final String c() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                String upperCase = mz.B().toUpperCase(Locale.ROOT);
                xk1.z(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                return upperCase;
            default:
                String str = sg0.f545a;
                fq fqVar = Scene.e;
                return sg0.d(nv1.u(), "windowBg.jpg");
        }
    }
}
