package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class ze0 {
    public static final ym1 i = new ym1(yl.f);

    /* renamed from: a, reason: collision with root package name */
    public final ym1 f766a = new ym1(yl.g);
    public final ql b;
    public final ql c;
    public final ql d;
    public final ql e;
    public final ql f;
    public final ql g;
    public final ym1 h;

    public ze0() {
        fq fqVar = Scene.e;
        this.b = new ql(nv1.u(), "features/fas_blacklist.conf");
        this.c = new ql(nv1.u(), "features/fas_whitelist.conf");
        this.d = new ql(nv1.u(), "features/fas_fps_offset.conf");
        this.e = new ql(nv1.u(), "features/fas_middle_offset.conf");
        this.f = new ql(nv1.u(), "fas_offset.conf");
        this.g = new ql(nv1.u(), "features/fas_fps_levels.conf");
        this.h = new ym1(new wf1(4, this));
    }

    public static Integer[] d() {
        return new Integer[]{240, 185, 165, 144, 120, 90, 72, 60, 50, 48, 45, 40, 30, 24};
    }

    public static boolean f() {
        fq fqVar = Scene.e;
        return !xk1.g(nv1.F("CLOUD_PROFILE_BRANCH", ""), "lp");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean h() {
        boolean z;
        fq fqVar = Scene.e;
        if (xk1.g(nv1.F("CLOUD_PROFILE_BRANCH", ""), "lp")) {
            ql qlVar = a41.c;
            if (xk1.g(ga1.l(), "SOURCE_SCENE_ONLINE")) {
                z = true;
                rw b = a41.b();
                Boolean bool = b == null ? b.m : null;
                return (!(z || xk1.g(bool, Boolean.FALSE)) || xk1.g(bool, Boolean.TRUE)) && ((String) i.a()).length() > 0;
            }
        }
        z = false;
        rw b2 = a41.b();
        if (b2 == null) {
        }
        if (z) {
        }
        return false;
    }

    public final Set a() {
        ql qlVar = this.c;
        String str = (String) qlVar.d;
        xk1.A(str, "path");
        if (!new File(str).exists()) {
            f30 f30Var = f30.f142a;
            String M = f30.M("path-basic-info", str, 10000L);
            if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                fq fqVar = Scene.e;
                String[] stringArray = nv1.u().getResources().getStringArray(R.array.config_fas_whitelist);
                xk1.z(stringArray, "Scene.context.resources.…ray.config_fas_whitelist)");
                for (String str2 : stringArray) {
                    qlVar.N(str2, "1");
                }
            }
        }
        Set keySet = ((HashMap) qlVar.e).keySet();
        xk1.z(keySet, "whiteListFile.exists().r…teListFile.keys\n        }");
        return keySet;
    }

    public final Integer b(String str) {
        xk1.A(str, "app");
        fq fqVar = Scene.e;
        String d = sg0.d(nv1.u(), "features/fas.conf");
        HashMap hashMap = new HashMap();
        xk1.A(d, "path");
        lx0 lx0Var = lx0.f363a;
        for (String str2 : lx0.d(d).split("\n")) {
            if (str2.contains("=")) {
                String[] split = str2.split("=");
                if (split.length > 1) {
                    hashMap.put(split[0], split[1]);
                } else {
                    hashMap.put(split[0], "");
                }
            }
        }
        String B = this.d.B(str, hashMap.containsKey("target_fps_offset") ? (String) hashMap.get("target_fps_offset") : "0");
        xk1.z(B, "getFPSOffset$lambda$2");
        return yl1.Z1(B);
    }

    public final ArrayList c(String str) {
        xk1.A(str, "app");
        String B = this.g.B(str, sq.g2(d(), ","));
        xk1.z(B, "fasFPSLevels.getValue(ap…vels().joinToString(\",\"))");
        List w2 = am1.w2(B, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = w2.iterator();
        while (it.hasNext()) {
            Integer Z1 = yl1.Z1((String) it.next());
            if (Z1 != null) {
                arrayList.add(Z1);
            }
        }
        return arrayList;
    }

    public final boolean e() {
        return ((Boolean) this.f766a.a()).booleanValue();
    }

    public final boolean g(String str) {
        return f() ? a().contains(str) : !this.b.B(str, "0").equals("1");
    }

    public final void i(String str, boolean z) {
        if (f()) {
            ql qlVar = this.c;
            if (z) {
                qlVar.getClass();
                qlVar.N(str, "1");
                return;
            } else {
                ((HashMap) qlVar.e).remove(str);
                qlVar.M();
                return;
            }
        }
        boolean z2 = !z;
        ql qlVar2 = this.b;
        if (z2) {
            qlVar2.getClass();
            qlVar2.N(str, "1");
        } else {
            ((HashMap) qlVar2.e).remove(str);
            qlVar2.M();
        }
    }
}
