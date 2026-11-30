package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t70 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ a80 e;
    public final /* synthetic */ ff1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t70(a80 a80Var, ff1 ff1Var, int i) {
        super(1);
        this.d = i;
        this.e = a80Var;
        this.f = ff1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t70(ff1 ff1Var, a80 a80Var, int i) {
        super(1);
        this.d = i;
        this.f = ff1Var;
        this.e = a80Var;
    }

    public final Boolean a(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        int i = this.d;
        a80 a80Var = this.e;
        ff1 ff1Var = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "value");
                String obj = am1.D2(str).toString();
                boolean c = a80Var.g.c(obj);
                pm pmVar = a80Var.f17a;
                if (!c) {
                    if (!xk1.g(obj, ff1Var.b)) {
                        if (mz.J(ff1Var.a() + "/" + obj)) {
                            fq fqVar = Scene.e;
                            dl1.o(pmVar, R.string.fs_name_conflict, "activity.getString(R.string.fs_name_conflict)", 0);
                        } else {
                            if (mz.L(ff1Var.c, ff1Var.a() + "/" + obj)) {
                                lr0 lr0Var = a80Var.b;
                                if (lr0Var != null) {
                                    lr0Var.b();
                                }
                            } else {
                                fq fqVar2 = Scene.e;
                                dl1.o(pmVar, R.string.fs_op_failed, "activity.getString(R.string.fs_op_failed)", 0);
                            }
                        }
                    }
                    z = true;
                    return Boolean.valueOf(z);
                }
                fq fqVar3 = Scene.e;
                dl1.o(pmVar, R.string.fs_invalid_file_name, "activity.getString(R.string.fs_invalid_file_name)", 0);
                z = false;
                return Boolean.valueOf(z);
            case 3:
                xk1.A(str, "value");
                String f = wk1.f(ff1Var.a(), "/", str);
                boolean c2 = a80Var.g.c(str);
                pm pmVar2 = a80Var.f17a;
                if (c2) {
                    fq fqVar4 = Scene.e;
                    dl1.o(pmVar2, R.string.fs_invalid_file_name, "activity.getString(R.string.fs_invalid_file_name)", 0);
                } else {
                    xk1.A(f, "path");
                    if (!new File(f).exists()) {
                        f30 f30Var = f30.f142a;
                        String M = f30.M("path-basic-info", f, 10000L);
                        if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                            String str2 = ff1Var.c;
                            int i2 = w80.f674a;
                            q30.K0(q30.b(za0.b), null, new x70(str2, f, nv1.K(pmVar2, null), a80Var, null), 3);
                            z2 = true;
                            return Boolean.valueOf(z2);
                        }
                    }
                    fq fqVar5 = Scene.e;
                    dl1.o(pmVar2, R.string.fs_path_exists, "activity.getString(R.string.fs_path_exists)", 0);
                }
                z2 = false;
                return Boolean.valueOf(z2);
            default:
                xk1.A(str, "value");
                String f2 = wk1.f(ff1Var.a(), "/", str);
                boolean c3 = a80Var.g.c(str);
                pm pmVar3 = a80Var.f17a;
                if (c3) {
                    fq fqVar6 = Scene.e;
                    dl1.o(pmVar3, R.string.fs_invalid_file_name, "activity.getString(R.string.fs_invalid_file_name)", 0);
                } else {
                    xk1.A(f2, "path");
                    if (!new File(f2).exists()) {
                        f30 f30Var2 = f30.f142a;
                        String M2 = f30.M("path-basic-info", f2, 10000L);
                        if (!am1.z2(M2, "dir") && !am1.z2(M2, "file")) {
                            ArrayList h = xk1.h(ff1Var.c);
                            int i3 = w80.f674a;
                            q30.K0(q30.b(za0.b), null, new z70(nv1.K(pmVar3, null), a80Var, f2, h, null), 3);
                            z3 = true;
                            return Boolean.valueOf(z3);
                        }
                    }
                    fq fqVar7 = Scene.e;
                    dl1.o(pmVar3, R.string.fs_zip_exists, "activity.getString(R.string.fs_zip_exists)", 0);
                }
                z3 = false;
                return Boolean.valueOf(z3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(String str) {
        ff1 ff1Var;
        boolean z;
        String str2;
        String str3;
        ff1 ff1Var2;
        int i = this.d;
        String str4 = "activity.getString(R.string.fs_name_conflict)";
        ff1 ff1Var3 = this.f;
        a80 a80Var = this.e;
        switch (i) {
            case 1:
                xk1.A(str, "destDir");
                if (a80Var.c(ff1Var3, str)) {
                    String str5 = ff1Var3.b;
                    ed1 ed1Var = new ed1();
                    ed1Var.c = wk1.f(str, "/", str5);
                    boolean g = xk1.g(ff1Var3.a(), str);
                    boolean z2 = ff1Var3.f154a;
                    if (g) {
                        int i2 = 1;
                        while (true) {
                            String str6 = (String) ed1Var.c;
                            xk1.A(str6, "path");
                            if (!new File(str6).exists()) {
                                f30 f30Var = f30.f142a;
                                String M = f30.M("path-basic-info", str6, 10000L);
                                if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                                }
                            }
                            if (z2) {
                                ed1Var.c = wk1.f(str, "/", ff1Var3.b + " (" + i2 + ")");
                                str2 = str4;
                                z = z2;
                            } else {
                                String str7 = ff1Var3.b;
                                xk1.A(str7, "<this>");
                                z = z2;
                                int m2 = am1.m2(str7, '.');
                                if (m2 != -1) {
                                    str7 = str7.substring(0, m2);
                                    xk1.z(str7, "this as java.lang.String…ing(startIndex, endIndex)");
                                }
                                str2 = str4;
                                String B2 = am1.B2(ff1Var3.b, '.', "");
                                if (B2.length() > 0) {
                                    str3 = str7 + " (" + i2 + ")." + B2;
                                } else {
                                    str3 = str7 + " (" + i2 + ")";
                                }
                                ed1Var.c = wk1.f(str, "/", str3);
                            }
                            i2++;
                            z2 = z;
                            str4 = str2;
                        }
                    }
                    String str8 = str4;
                    boolean z3 = z2;
                    String str9 = (String) ed1Var.c;
                    xk1.A(str9, "path");
                    f30 f30Var2 = f30.f142a;
                    String M2 = f30.M("path-detail-info", str9, 10000L);
                    if (M2.length() > 0 && !xk1.g(M2, "error")) {
                        try {
                            ff1Var = new ff1(new jw0(M2));
                        } catch (Exception unused) {
                        }
                        if (ff1Var == null) {
                            zt ztVar = new zt(a80Var, ff1Var3, ed1Var, 6, 0);
                            if (!ff1Var.e) {
                                ztVar.run();
                                break;
                            } else {
                                boolean z4 = ff1Var.f154a;
                                pm pmVar = a80Var.f17a;
                                if (z4 == z3) {
                                    if (!z3 || !z4) {
                                        int i3 = w80.f674a;
                                        String string = pmVar.getString(R.string.fs_file_exists);
                                        xk1.z(string, "activity.getString(R.string.fs_file_exists)");
                                        String string2 = pmVar.getString(R.string.fs_file_exists_msg, ed1Var.c);
                                        xk1.z(string2, "activity.getString(R.str…e_exists_msg, outAbsPath)");
                                        nv1.j(pmVar, string, string2, new zb(ed1Var, 11, ztVar), null);
                                        break;
                                    } else {
                                        int i4 = w80.f674a;
                                        String string3 = pmVar.getString(R.string.fs_dir_exists);
                                        xk1.z(string3, "activity.getString(R.string.fs_dir_exists)");
                                        String string4 = pmVar.getString(R.string.fs_dir_exists_msg, ed1Var.c);
                                        xk1.z(string4, "activity.getString(R.str…r_exists_msg, outAbsPath)");
                                        nv1.j(pmVar, string3, string4, ztVar, null);
                                        break;
                                    }
                                } else {
                                    fq fqVar = Scene.e;
                                    dl1.o(pmVar, R.string.fs_name_conflict, str8, 0);
                                    break;
                                }
                            }
                        }
                    }
                    ff1Var = null;
                    if (ff1Var == null) {
                    }
                }
                break;
            default:
                xk1.A(str, "destDir");
                if (a80Var.c(ff1Var3, str)) {
                    boolean g2 = xk1.g(ff1Var3.a(), str);
                    pm pmVar2 = a80Var.f17a;
                    if (g2) {
                        fq fqVar2 = Scene.e;
                        dl1.o(pmVar2, R.string.fs_already_here, "activity.getString(R.string.fs_already_here)", 0);
                        break;
                    } else {
                        String str10 = str + "/" + ff1Var3.b;
                        xk1.A(str10, "path");
                        f30 f30Var3 = f30.f142a;
                        String M3 = f30.M("path-detail-info", str10, 10000L);
                        if (M3.length() > 0 && !xk1.g(M3, "error")) {
                            try {
                                ff1Var2 = new ff1(new jw0(M3));
                            } catch (Exception unused2) {
                            }
                            if (ff1Var2 == null) {
                                if (!ff1Var2.e) {
                                    int i5 = w80.f674a;
                                    q30.K0(q30.b(za0.b), null, new q70(ff1Var3, str10, a80Var, nv1.K(pmVar2, null), str, null), 3);
                                    break;
                                } else {
                                    fq fqVar3 = Scene.e;
                                    dl1.o(pmVar2, R.string.fs_name_conflict, "activity.getString(R.string.fs_name_conflict)", 0);
                                    break;
                                }
                            }
                        }
                        ff1Var2 = null;
                        if (ff1Var2 == null) {
                        }
                    }
                }
                break;
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case 1:
                c((String) obj);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                c((String) obj);
                break;
        }
        return a((String) obj);
    }
}
