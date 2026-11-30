package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class bi0 extends om1 implements as0 {
    public Object g;
    public ed1 h;
    public long i;
    public int j;
    public final /* synthetic */ gi0 k;
    public final /* synthetic */ Context l;
    public final /* synthetic */ ed1 m;
    public final /* synthetic */ View n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi0(Context context, View view, gi0 gi0Var, kz kzVar, ed1 ed1Var) {
        super(2, kzVar);
        this.k = gi0Var;
        this.l = context;
        this.m = ed1Var;
        this.n = view;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        gi0 gi0Var = this.k;
        return new bi0(this.l, this.n, gi0Var, kzVar, this.m);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:127|35|36|(1:38)(1:121)|39|(2:40|(2:42|(2:44|45)(1:118))(2:119|120))|46|(1:116)|49|(22:51|(1:113)(1:54)|55|56|57|58|(1:60)(1:110)|61|62|63|(1:65)(1:107)|66|(1:68)|69|(1:105)(1:73)|74|(2:102|(1:104))(1:(1:79)(3:92|(4:94|(1:96)(1:100)|97|(1:99))|101))|80|81|(5:83|(2:86|84)|87|88|(1:90)(2:91|29))|30|(1:32)(11:33|25|(1:27)|19|(1:21)|(1:23)|15|(1:17)|9|(2:11|(1:13))|7))|114|(0)|113|55|56|57|58|(0)(0)|61|62|63|(0)(0)|66|(0)|69|(1:71)|105|74|(1:76)|102|(0)|80|81|(0)|30|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0192, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0196, code lost:
    
        r0 = a.xk1.R(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0165, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0124, code lost:
    
        if (a.nv1.E().getBoolean("daemon_auto", false) != false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0352 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0344 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0313 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0189 A[Catch: all -> 0x0192, TRY_LEAVE, TryCatch #0 {all -> 0x0192, blocks: (B:63:0x0179, B:65:0x0189), top: B:62:0x0179 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x025a  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        ed1 ed1Var;
        String str;
        ed1 ed1Var2;
        Object L;
        Iterator<AccessibilityServiceInfo> it;
        boolean z;
        boolean g;
        boolean z2;
        String k;
        String str2;
        long currentTimeMillis;
        Object R;
        long j;
        String obj2;
        y01 y01Var;
        zh0 zh0Var;
        long j2;
        gi0 gi0Var;
        Object g2;
        Object c;
        gi0 gi0Var2;
        String str3 = "";
        m00 m00Var = m00.c;
        int i = this.j;
        ur1 ur1Var = ur1.f627a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.B1(obj);
                ed1Var = new ed1();
                str = jt0.j;
                if (str.length() == 0) {
                    f30 f30Var = f30.f142a;
                    this.g = ed1Var;
                    this.h = ed1Var;
                    this.j = 1;
                    L = f30.L(f30Var, "focused-activity", "", null, this, 12);
                    if (L == m00Var) {
                        return m00Var;
                    }
                    ed1Var2 = ed1Var;
                    str = (String) ww.w2(am1.w2((CharSequence) L, new String[]{"/"}, 0, 6));
                    ed1Var.c = str;
                    if (((CharSequence) ed1Var2.c).length() == 0) {
                        ed1Var2.c = "android";
                    } else {
                        new q01(this.k.f187a, false, 6).b2((String) ed1Var2.c);
                    }
                    Context context = this.l;
                    xk1.A(context, "context");
                    Object systemService = context.getSystemService("accessibility");
                    xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                    it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String id = it.next().getId();
                            xk1.z(id, "serviceInfo.id");
                            if (am1.e2(id, "AccessibilitySceneMode", false)) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                    }
                    g = xk1.g(new bk(this.l).c((String) ed1Var2.c), Boolean.TRUE);
                    boolean p = mz.p("/dev/fas_rs/mode");
                    if ((g || !p) && !z) {
                        fq fqVar = Scene.e;
                        break;
                    }
                    fq fqVar2 = Scene.e;
                    if (nv1.E().getBoolean("dynamic_control", false)) {
                        z2 = true;
                        if (g || !p) {
                            ql qlVar = a41.c;
                            k = ga1.k();
                        } else {
                            lx0 lx0Var = lx0.f363a;
                            k = lx0.d("/dev/fas_rs/mode");
                        }
                        str2 = k;
                        currentTimeMillis = System.currentTimeMillis();
                        gi0 gi0Var3 = this.k;
                        gi0Var3.d = currentTimeMillis;
                        gi0Var3.e = 0;
                        String str4 = this.l.getPackageManager().getPackageInfo((String) ed1Var2.c, 0).versionName;
                        String str5 = str4 != null ? "" : str4;
                        gi0 gi0Var4 = this.k;
                        h81 h81Var = gi0Var4.b;
                        String str6 = (String) ed1Var2.c;
                        Context context2 = this.l;
                        ApplicationInfo applicationInfo = context2.getPackageManager().getPackageInfo((String) ed1Var2.c, 0).applicationInfo;
                        R = applicationInfo == null ? applicationInfo.loadLabel(context2.getPackageManager()) : null;
                        if (R instanceof se1) {
                            R = null;
                        }
                        CharSequence charSequence = (CharSequence) R;
                        String str7 = (charSequence != null || (obj2 = charSequence.toString()) == null) ? "" : obj2;
                        int i2 = Build.VERSION.SDK_INT;
                        String B = mz.B();
                        String w = mz.w();
                        this.k.v.getClass();
                        String o = rt.o("");
                        xk1.z(o, "cpuUtils.getScheme(\"\")");
                        String str8 = Build.MODEL;
                        xk1.z(str8, "MODEL");
                        String y = mz.y();
                        if (z2 || str2.length() <= 0) {
                            if (str2.length() > 0) {
                                ql qlVar2 = a41.c;
                                str3 = wk1.f(ga1.l(), "#", str2);
                            }
                        } else if (p) {
                            str3 = "FAS_RS#".concat(str2);
                        } else {
                            ql qlVar3 = a41.c;
                            String l = ga1.l();
                            if (xk1.g(l, "SOURCE_OUTSIDE")) {
                                rw b = a41.b();
                                if (xk1.g(b != null ? b.g : null, "吟惋兮")) {
                                    str3 = "UGT#".concat(str2);
                                }
                            }
                            str3 = wk1.f(l, "#", str2);
                        }
                        String str9 = str3;
                        f30 f30Var2 = f30.f142a;
                        gi0Var4.c = h81Var.a(str6, str7, str5, i2, B, w, o, str8, y, str9, f30.u());
                        uh0 uh0Var = gi0.z;
                        gi0.C = this.k.c;
                        this.k.g = (String) ed1Var2.c;
                        if (!((Set) r0.l.a()).isEmpty()) {
                            Set set = (Set) this.k.l.a();
                            ArrayList arrayList = new ArrayList(sq.Y1(set, 10));
                            Iterator it2 = set.iterator();
                            while (it2.hasNext()) {
                                arrayList.add("'" + ((String) it2.next()) + "'");
                            }
                            String[] strArr = (String[]) arrayList.toArray(new String[0]);
                            String str10 = sg0.f545a;
                            String d = sg0.d(this.l, "/perf_monitor/" + this.k.c);
                            this.g = ed1Var2;
                            this.h = null;
                            this.i = currentTimeMillis;
                            this.j = 2;
                            if (f30Var2.I(783374998, strArr, d, this) == m00Var) {
                                return m00Var;
                            }
                            j = currentTimeMillis;
                            currentTimeMillis = j;
                        }
                        j40 j40Var = za0.f763a;
                        y01Var = a11.f10a;
                        zh0Var = new zh0(this.l, this.n, this.k, null, this.m);
                        this.g = ed1Var2;
                        this.h = null;
                        this.i = currentTimeMillis;
                        this.j = 3;
                        if (q30.L1(y01Var, zh0Var, this) == m00Var) {
                            return m00Var;
                        }
                        j2 = currentTimeMillis;
                        gi0Var = this.k;
                        ga1 ga1Var = new ga1(0);
                        String str11 = (String) ed1Var2.c;
                        this.g = gi0Var;
                        this.i = j2;
                        this.j = 4;
                        g2 = ga1Var.g(str11, this);
                        if (g2 == m00Var) {
                            return m00Var;
                        }
                        gi0Var.h = (Integer) g2;
                        gi0 gi0Var5 = this.k;
                        gi0Var5.getClass();
                        q30.K0(q30.b(za0.b), null, new xh0(gi0Var5, null), 3);
                        l41 l41Var = this.k.w;
                        this.g = null;
                        this.i = j2;
                        this.j = 5;
                        c = l41Var.f340a.c(this);
                        if (c != m00Var) {
                            c = ur1Var;
                        }
                        if (c == m00Var) {
                            return m00Var;
                        }
                        this.i = j2;
                        this.j = 6;
                        if (q30.I(5000L, this) == m00Var) {
                            return m00Var;
                        }
                        gi0Var2 = this.k;
                        if (j2 == gi0Var2.d) {
                            j40 j40Var2 = za0.f763a;
                            y01 y01Var2 = a11.f10a;
                            ai0 ai0Var = new ai0(gi0Var2, null);
                            this.j = 7;
                            if (q30.L1(y01Var2, ai0Var, this) == m00Var) {
                                return m00Var;
                            }
                        }
                        return ur1Var;
                    }
                    z2 = false;
                    if (g) {
                    }
                    ql qlVar4 = a41.c;
                    k = ga1.k();
                    str2 = k;
                    currentTimeMillis = System.currentTimeMillis();
                    gi0 gi0Var32 = this.k;
                    gi0Var32.d = currentTimeMillis;
                    gi0Var32.e = 0;
                    String str42 = this.l.getPackageManager().getPackageInfo((String) ed1Var2.c, 0).versionName;
                    if (str42 != null) {
                    }
                    gi0 gi0Var42 = this.k;
                    h81 h81Var2 = gi0Var42.b;
                    String str62 = (String) ed1Var2.c;
                    Context context22 = this.l;
                    ApplicationInfo applicationInfo2 = context22.getPackageManager().getPackageInfo((String) ed1Var2.c, 0).applicationInfo;
                    if (applicationInfo2 == null) {
                    }
                    if (R instanceof se1) {
                    }
                    CharSequence charSequence2 = (CharSequence) R;
                    if (charSequence2 != null) {
                    }
                    int i22 = Build.VERSION.SDK_INT;
                    String B2 = mz.B();
                    String w2 = mz.w();
                    this.k.v.getClass();
                    String o2 = rt.o("");
                    xk1.z(o2, "cpuUtils.getScheme(\"\")");
                    String str82 = Build.MODEL;
                    xk1.z(str82, "MODEL");
                    String y2 = mz.y();
                    if (z2) {
                    }
                    if (str2.length() > 0) {
                    }
                    String str92 = str3;
                    f30 f30Var22 = f30.f142a;
                    gi0Var42.c = h81Var2.a(str62, str7, str5, i22, B2, w2, o2, str82, y2, str92, f30.u());
                    uh0 uh0Var2 = gi0.z;
                    gi0.C = this.k.c;
                    this.k.g = (String) ed1Var2.c;
                    if (!((Set) r0.l.a()).isEmpty()) {
                    }
                    j40 j40Var3 = za0.f763a;
                    y01Var = a11.f10a;
                    zh0Var = new zh0(this.l, this.n, this.k, null, this.m);
                    this.g = ed1Var2;
                    this.h = null;
                    this.i = currentTimeMillis;
                    this.j = 3;
                    if (q30.L1(y01Var, zh0Var, this) == m00Var) {
                    }
                } else {
                    ed1Var2 = ed1Var;
                    ed1Var.c = str;
                    if (((CharSequence) ed1Var2.c).length() == 0) {
                    }
                    Context context3 = this.l;
                    xk1.A(context3, "context");
                    Object systemService2 = context3.getSystemService("accessibility");
                    xk1.y(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                    it = ((AccessibilityManager) systemService2).getEnabledAccessibilityServiceList(-1).iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    g = xk1.g(new bk(this.l).c((String) ed1Var2.c), Boolean.TRUE);
                    boolean p2 = mz.p("/dev/fas_rs/mode");
                    if (g) {
                    }
                    fq fqVar3 = Scene.e;
                }
            case 1:
                ed1Var = this.h;
                ed1 ed1Var3 = (ed1) this.g;
                xk1.B1(obj);
                ed1Var2 = ed1Var3;
                L = obj;
                str = (String) ww.w2(am1.w2((CharSequence) L, new String[]{"/"}, 0, 6));
                ed1Var.c = str;
                if (((CharSequence) ed1Var2.c).length() == 0) {
                }
                Context context32 = this.l;
                xk1.A(context32, "context");
                Object systemService22 = context32.getSystemService("accessibility");
                xk1.y(systemService22, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                it = ((AccessibilityManager) systemService22).getEnabledAccessibilityServiceList(-1).iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                g = xk1.g(new bk(this.l).c((String) ed1Var2.c), Boolean.TRUE);
                boolean p22 = mz.p("/dev/fas_rs/mode");
                if (g) {
                }
                fq fqVar32 = Scene.e;
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                j = this.i;
                ed1Var2 = (ed1) this.g;
                xk1.B1(obj);
                currentTimeMillis = j;
                j40 j40Var32 = za0.f763a;
                y01Var = a11.f10a;
                zh0Var = new zh0(this.l, this.n, this.k, null, this.m);
                this.g = ed1Var2;
                this.h = null;
                this.i = currentTimeMillis;
                this.j = 3;
                if (q30.L1(y01Var, zh0Var, this) == m00Var) {
                }
                break;
            case 3:
                j2 = this.i;
                ed1Var2 = (ed1) this.g;
                xk1.B1(obj);
                gi0Var = this.k;
                ga1 ga1Var2 = new ga1(0);
                String str112 = (String) ed1Var2.c;
                this.g = gi0Var;
                this.i = j2;
                this.j = 4;
                g2 = ga1Var2.g(str112, this);
                if (g2 == m00Var) {
                }
                gi0Var.h = (Integer) g2;
                gi0 gi0Var52 = this.k;
                gi0Var52.getClass();
                q30.K0(q30.b(za0.b), null, new xh0(gi0Var52, null), 3);
                l41 l41Var2 = this.k.w;
                this.g = null;
                this.i = j2;
                this.j = 5;
                c = l41Var2.f340a.c(this);
                if (c != m00Var) {
                }
                if (c == m00Var) {
                }
                this.i = j2;
                this.j = 6;
                if (q30.I(5000L, this) == m00Var) {
                }
                gi0Var2 = this.k;
                if (j2 == gi0Var2.d) {
                }
                return ur1Var;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                j2 = this.i;
                gi0 gi0Var6 = (gi0) this.g;
                xk1.B1(obj);
                gi0Var = gi0Var6;
                g2 = obj;
                gi0Var.h = (Integer) g2;
                gi0 gi0Var522 = this.k;
                gi0Var522.getClass();
                q30.K0(q30.b(za0.b), null, new xh0(gi0Var522, null), 3);
                l41 l41Var22 = this.k.w;
                this.g = null;
                this.i = j2;
                this.j = 5;
                c = l41Var22.f340a.c(this);
                if (c != m00Var) {
                }
                if (c == m00Var) {
                }
                this.i = j2;
                this.j = 6;
                if (q30.I(5000L, this) == m00Var) {
                }
                gi0Var2 = this.k;
                if (j2 == gi0Var2.d) {
                }
                return ur1Var;
            case 5:
                j2 = this.i;
                xk1.B1(obj);
                this.i = j2;
                this.j = 6;
                if (q30.I(5000L, this) == m00Var) {
                }
                gi0Var2 = this.k;
                if (j2 == gi0Var2.d) {
                }
                return ur1Var;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                j2 = this.i;
                xk1.B1(obj);
                gi0Var2 = this.k;
                if (j2 == gi0Var2.d) {
                }
                return ur1Var;
            case 7:
                xk1.B1(obj);
                return ur1Var;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((bi0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
