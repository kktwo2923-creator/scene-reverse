package a;

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class zk0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ym1 f770a = new ym1(o00.f);

    public static void a(p5 p5Var, wr0 wr0Var) {
        a90 a90Var = new a90(p5Var.getThemeMode().f553a, c(), false, new y1(0, wr0Var), 0);
        a90Var.t0 = "收藏的路径";
        a90Var.Z();
        if (a90Var.v0) {
            a90Var.v0 = false;
            View view = a90Var.H;
            if (view != null) {
                view.post(new lx(11, a90Var));
            }
        }
        yk0 yk0Var = yk0.e;
        a90Var.x0 = yk0Var;
        dk dkVar = (dk) xk1.f0(a90Var.s0);
        if (dkVar != null) {
            dkVar.k = yk0Var;
        }
        a90Var.W(p5Var.getSupportFragmentManager(), "PathFavorite");
    }

    public static SharedPreferences b() {
        Object a2 = f770a.a();
        xk1.z(a2, "<get-spf>(...)");
        return (SharedPreferences) a2;
    }

    public static List c() {
        Set<Map.Entry<String, ?>> entrySet = b().getAll().entrySet();
        if (!entrySet.isEmpty()) {
            ArrayList arrayList = new ArrayList(sq.Y1(entrySet, 10));
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String valueOf = String.valueOf(entry.getValue());
                Object key = entry.getKey();
                xk1.z(key, "it.key");
                mj1 mj1Var = new mj1(valueOf, (String) key);
                mj1Var.b = (CharSequence) entry.getKey();
                arrayList.add(mj1Var);
            }
            return arrayList;
        }
        SharedPreferences.Editor edit = b().edit();
        String str = sg0.f545a;
        edit.putString(str, "外部存储");
        edit.putString(str + "/DCIM", "DCIM");
        edit.putString(str + "/Pictures", "Pictures");
        edit.putString(sg0.b, "Download");
        edit.putString(str + "/Documents", "Documents");
        edit.putString("/storage/emulated/0/Android/data/com.tencent.mobileqq/Tencent/QQfile_recv", "QQ 收到的文件");
        edit.putString("/storage/emulated/0/Android/data/com.tencent.tmgp.sgame/files/Replay", "王者荣耀 回放文件");
        edit.putString("/", "根目录");
        edit.apply();
        return c();
    }
}
