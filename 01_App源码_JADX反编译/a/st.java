package a;

import android.app.Application;
import com.omarea.Scene;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class st {
    public static final LinkedHashMap b = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f558a = "pro_key_expire_date";

    public st(Application application) {
    }

    public final String a() {
        LinkedHashMap linkedHashMap = b;
        String str = this.f558a;
        if (!linkedHashMap.containsKey(str)) {
            f30 f30Var = f30.f142a;
            fq fqVar = Scene.e;
            String string = nv1.E().getString("random_id2", "");
            xk1.x(string);
            String g = f30.g(string);
            if (g != null && g.length() > 0 && !xk1.g(g, "error")) {
                linkedHashMap.put(str, g);
            }
        }
        if (linkedHashMap.containsKey(str)) {
            return (String) linkedHashMap.get(str);
        }
        return null;
    }

    public final void b() {
        LinkedHashMap linkedHashMap = b;
        String str = this.f558a;
        if (linkedHashMap.containsKey(str)) {
            linkedHashMap.remove(str);
        }
        a();
    }

    public final String toString() {
        String a2 = a();
        return a2 == null ? "" : a2;
    }
}
