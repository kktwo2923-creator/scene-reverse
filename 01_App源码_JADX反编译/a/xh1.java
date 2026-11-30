package a;

import android.content.Context;
import com.omarea.Scene;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class xh1 extends nu0 {
    public final Context e;
    public final String[] f;

    public xh1(p5 p5Var) {
        xk1.A(p5Var, "context");
        this.e = p5Var;
        this.f = new String[]{"random_id2", "user_name", "activate_v2_type", "CLOUD_PROFILE_VERSION", "CLOUD_PROFILE_BRANCH", "scene_profile_source", "daemon_build_time", "daemon_version_name"};
    }

    public static final LinkedHashMap m(xh1 xh1Var, String str) {
        xh1Var.getClass();
        fq fqVar = Scene.e;
        Map<String, ?> all = nv1.u().getSharedPreferences(str, 0).getAll();
        xk1.z(all, "Scene.context.getSharedP…ODE_PRIVATE\n        ).all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() != null && !sq.Z1(xh1Var.f, entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static Object[] n(hw0 hw0Var) {
        int size = hw0Var.f227a.size();
        Object[] objArr = new Object[size];
        for (int i = 0; i < size; i++) {
            objArr[i] = hw0Var.a(i);
        }
        return objArr;
    }
}
