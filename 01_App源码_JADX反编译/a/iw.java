package a;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class iw {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f262a = new HashMap();
    public final Map b;

    public iw(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            dy0 dy0Var = (dy0) entry.getValue();
            List list = (List) this.f262a.get(dy0Var);
            if (list == null) {
                list = new ArrayList();
                this.f262a.put(dy0Var, list);
            }
            list.add((jw) entry.getKey());
        }
    }

    public static void a(List list, ly0 ly0Var, dy0 dy0Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                jw jwVar = (jw) list.get(size);
                jwVar.getClass();
                try {
                    int i = jwVar.f294a;
                    Method method = jwVar.b;
                    if (i == 0) {
                        method.invoke(obj, new Object[0]);
                    } else if (i == 1) {
                        method.invoke(obj, ly0Var);
                    } else if (i == 2) {
                        method.invoke(obj, ly0Var, dy0Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
