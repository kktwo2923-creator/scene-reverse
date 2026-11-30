package a;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.omarea.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ip0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ph1 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ pp0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip0(ph1 ph1Var, String str, boolean z, boolean z2, pp0 pp0Var, kz kzVar) {
        super(2, kzVar);
        this.h = ph1Var;
        this.i = str;
        this.j = z;
        this.k = z2;
        this.l = pp0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ip0(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0271  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var;
        String str;
        rw rwVar;
        int i;
        long j;
        m00 m00Var2 = m00.c;
        int i2 = this.g;
        pp0 pp0Var = this.l;
        if (i2 == 0) {
            xk1.B1(obj);
            ph1 ph1Var = this.h;
            ph1Var.getClass();
            String str2 = this.i;
            xk1.A(str2, "type");
            rw rwVar2 = new rw();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str3 = "lp";
            if (!xk1.g(str2, "lp")) {
                str3 = "ep";
                if (!xk1.g(str2, "ep")) {
                    str3 = "hp";
                }
            }
            String concat = "sceneN1/1.0/".concat(str3);
            Context context = ph1Var.e;
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            try {
                f30 f30Var = f30.f142a;
                String o = f30.o();
                String concat2 = ga1.j().concat("/cloud-scheduler2");
                str = concat;
                m00Var = m00Var2;
                rwVar = rwVar2;
                try {
                    nh1 nh1Var = new nh1(concat, o, packageInfo, ph1Var, 0);
                    xw0 xw0Var = new xw0();
                    nh1Var.i(xw0Var);
                    jw0 jw0Var = new jw0(ph1Var.f(ph1Var.g(xw0Var, concat2)));
                    rwVar.d = 0L;
                    if (jw0Var.f295a.containsKey("files") && !xk1.g(jw0Var.a("files"), jw0.c)) {
                        jw0 f = jw0Var.f("files");
                        Iterator j2 = f.j();
                        xk1.z(j2, "files.keys()");
                        while (j2.hasNext()) {
                            String str4 = (String) j2.next();
                            String M = mz.M(f.h(str4));
                            xk1.z(str4, "key");
                            linkedHashMap.put(str4, M);
                        }
                    }
                    if (linkedHashMap.containsKey("powercfg.sh") && linkedHashMap.containsKey("manifest.json")) {
                        new ma1().a();
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            if (xk1.g(entry.getKey(), "manifest.json")) {
                                try {
                                    rwVar.c(new jw0((String) entry.getValue()));
                                    a41.g = null;
                                    a41.f = null;
                                    f30 f30Var2 = f30.f142a;
                                    f30.A("version-update");
                                } catch (Exception unused) {
                                }
                            }
                            String str5 = sg0.f545a;
                            byte[] bytes = ((String) entry.getValue()).getBytes(gv.f197a);
                            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                            if (!sg0.i(context, (String) entry.getKey(), bytes)) {
                                fq fqVar = Scene.e;
                                nv1.Y("Unable to save the profile: " + entry.getKey(), 0);
                            }
                        }
                    }
                    i = 0;
                } catch (Exception unused2) {
                    i = 0;
                    f30 f30Var3 = f30.f142a;
                    String str6 = str;
                    xk1.A(str6, "branchDir");
                    try {
                        rwVar.c(new jw0(f30.M("download-profile", str6, 15000L)));
                    } catch (Exception unused3) {
                    }
                    j = rwVar.d;
                    boolean z = this.j;
                    if (j <= 0) {
                    }
                }
            } catch (Exception unused4) {
                m00Var = m00Var2;
                str = concat;
                rwVar = rwVar2;
            }
            j = rwVar.d;
            boolean z2 = this.j;
            if (j <= 0) {
                fq fqVar2 = Scene.e;
                nv1.E().edit().putString("scene_profile_source", "SOURCE_SCENE_ONLINE").putLong("CLOUD_PROFILE_VERSION", rwVar.d).putString("CLOUD_PROFILE_BRANCH", str2).putString("machine", mz.w()).apply();
                if (!xk1.g(str2, "normal")) {
                    ze0 ze0Var = new ze0();
                    if (ze0.f()) {
                        ze0Var.a();
                    } else {
                        String[] a2 = new bk(nv1.u()).a();
                        xk1.z(((HashMap) ze0Var.b.e).keySet(), "blackListFile.keys");
                        ArrayList arrayList = new ArrayList();
                        int length = a2.length;
                        while (i < length) {
                            String str7 = a2[i];
                            if (!r1.contains(str7)) {
                                arrayList.add(str7);
                            }
                            i++;
                        }
                        ww.S2(arrayList);
                    }
                }
                if (!z2 && this.k && !pp0Var.C) {
                    pp0Var.u0.getClass();
                    rw b = a41.b();
                    if (b != null && b.c) {
                        j40 j40Var = za0.f763a;
                        y01 y01Var = a11.f10a;
                        fp0 fp0Var = new fp0(pp0Var, null);
                        this.g = 1;
                        m00 m00Var3 = m00Var;
                        if (q30.L1(y01Var, fp0Var, this) == m00Var3) {
                            return m00Var3;
                        }
                    }
                }
                ex0[] ex0VarArr = pp0.x0;
                pp0Var.getClass();
                j40 j40Var2 = za0.f763a;
                q30.K0(q30.b(a11.f10a), null, new ep0(pp0Var, null), 3);
                ArrayList arrayList2 = ge0.f180a;
                ge0.a(ne0.u, null);
            } else {
                m00 m00Var4 = m00Var;
                if (j == 0) {
                    if (!pp0Var.C && !z2) {
                        j40 j40Var3 = za0.f763a;
                        y01 y01Var2 = a11.f10a;
                        gp0 gp0Var = new gp0(pp0Var, null);
                        this.g = 2;
                        if (q30.L1(y01Var2, gp0Var, this) == m00Var4) {
                            return m00Var4;
                        }
                    }
                } else if (!pp0Var.C && !z2) {
                    j40 j40Var4 = za0.f763a;
                    y01 y01Var3 = a11.f10a;
                    hp0 hp0Var = new hp0(pp0Var, null);
                    this.g = 3;
                    if (q30.L1(y01Var3, hp0Var, this) == m00Var4) {
                        return m00Var4;
                    }
                }
            }
        } else if (i2 == 1) {
            xk1.B1(obj);
            ex0[] ex0VarArr2 = pp0.x0;
            pp0Var.getClass();
            j40 j40Var22 = za0.f763a;
            q30.K0(q30.b(a11.f10a), null, new ep0(pp0Var, null), 3);
            ArrayList arrayList22 = ge0.f180a;
            ge0.a(ne0.u, null);
        } else {
            if (i2 != 2 && i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ip0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
