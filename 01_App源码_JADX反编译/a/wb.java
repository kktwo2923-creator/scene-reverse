package a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityApplications;
import com.omarea.vtools.activities.ActivityMain;
import com.omarea.vtools.activities.ActivityProcess;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class wb extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityMain h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(ActivityMain activityMain, kz kzVar) {
        super(2, kzVar);
        this.h = activityMain;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new wb(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        List list;
        String str;
        List list2;
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityMain activityMain = this.h;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            String u = f30.u();
            if (!xk1.g(u, "basic")) {
                Context applicationContext = activityMain.getApplicationContext();
                xk1.z(applicationContext, "applicationContext");
                vh1 vh1Var = new vh1(applicationContext);
                fq fqVar = Scene.e;
                SharedPreferences E = nv1.E();
                String str2 = vh1Var.b;
                if (!E.contains(str2)) {
                    nv1.P(str2, sq.g2(new String[]{vh1Var.c, ActivityApplications.class.getName(), ActivityProcess.class.getName(), null}, ","));
                    Iterator it = vh1Var.a().iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            xk1.A1();
                            throw null;
                        }
                        vh1Var.d(i2, (mj1) next);
                        i2 = i3;
                    }
                }
            }
            f30 f30Var2 = f30.f142a;
            if (f30.r() && xk1.g(u, "root")) {
                this.g = 1;
                obj = f30Var2.x(this);
                if (obj == m00Var) {
                    return m00Var;
                }
            }
            return ur1.f627a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        xk1.B1(obj);
        if (!((Boolean) obj).booleanValue()) {
            f30 f30Var3 = f30.f142a;
            f30.h();
        }
        a41.c.V();
        fq fqVar2 = Scene.e;
        String str3 = "";
        String string = nv1.E().getString("random_id2", "");
        if (string != null && string.length() > 0) {
            f30 f30Var4 = f30.f142a;
            String g = f30.g(string);
            int hashCode = g.hashCode();
            if (hashCode == -1309235419 ? g.equals("expired") : hashCode == 1959784951 ? g.equals("invalid") : !(hashCode != 2127581733 || !g.equals("not-you"))) {
                nv1.Y(activityMain.getString(R.string.license_expired) + " [" + g + "]", 0);
                xk1.o1(null);
                xk1.p1(null);
            }
        }
        if (xk1.L0() && xk1.K0()) {
            fq fqVar3 = Scene.e;
            Application u2 = nv1.u();
            try {
                String str4 = xk1.n0() + "module.prop";
                xk1.A(str4, "path");
                lx0 lx0Var = lx0.f363a;
                String d = lx0.d(str4);
                Pattern compile = Pattern.compile("\n");
                xk1.z(compile, "compile(pattern)");
                xk1.A(d, "input");
                am1.u2(0);
                Matcher matcher = compile.matcher(d);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int i4 = 0;
                    do {
                        arrayList.add(d.subSequence(i4, matcher.start()).toString());
                        i4 = matcher.end();
                    } while (matcher.find());
                    arrayList.add(d.subSequence(i4, d.length()).toString());
                    list = arrayList;
                } else {
                    list = xk1.D0(d.toString());
                }
                String[] strArr = (String[]) list.toArray(new String[0]);
                int length = strArr.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    String str5 = strArr[i5];
                    if (am1.z2(str5, "versionCode")) {
                        Pattern compile2 = Pattern.compile("=");
                        xk1.z(compile2, "compile(pattern)");
                        am1.u2(0);
                        Matcher matcher2 = compile2.matcher(str5);
                        if (matcher2.find()) {
                            ArrayList arrayList2 = new ArrayList(10);
                            int i6 = 0;
                            do {
                                arrayList2.add(str5.subSequence(i6, matcher2.start()).toString());
                                i6 = matcher2.end();
                            } while (matcher2.find());
                            arrayList2.add(str5.subSequence(i6, str5.length()).toString());
                            list2 = arrayList2;
                        } else {
                            list2 = xk1.D0(str5.toString());
                        }
                        if (Integer.parseInt(((String[]) list2.toArray(new String[0]))[1]) < 140) {
                        }
                    } else {
                        i5++;
                    }
                }
                xk1.W1("id=scene_systemless\nname=Scene的附加模块\nversion=v1.5.0\nversionCode=150\nauthor=嘟嘟ski\ndescription=Scene的辅助模块，使用Scene部分功能时可免于直接操作系统文件\nminMagisk=17000\n", "module.prop");
                byte[] a2 = sg0.a(u2, "addin/magisk_mount.sh");
                Charset defaultCharset = Charset.defaultCharset();
                xk1.z(defaultCharset, "defaultCharset()");
                mz.Y(xk1.n0() + "magisk_mount.sh", new String(a2, defaultCharset));
                if (xk1.K0()) {
                    String str6 = xk1.n0() + "post-fs-data.sh";
                    xk1.A(str6, "path");
                    lx0 lx0Var2 = lx0.f363a;
                    str3 = lx0.d(str6);
                }
                if (!am1.d2(str3, "magisk_mount.sh")) {
                    if (am1.z2(str3, "#!/system/bin/sh")) {
                        str = am1.t2(str3, "#!/system/bin/sh", "#!/system/bin/sh\nsh ${0%/*}/magisk_mount.sh\n");
                    } else {
                        str = "sh ${0%/*}/magisk_mount.sh\n" + str3;
                    }
                    str3 = str;
                }
                String str7 = xk1.n0() + "post-fs-data.sh";
                xk1.x(str3);
                mz.Y(str7, str3);
            } catch (Exception unused) {
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((wb) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
