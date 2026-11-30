package a;

import java.util.Map;

/* loaded from: classes.dex */
public final class v71 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wm1 f637a;

    public v71(wm1 wm1Var) {
        this.f637a = wm1Var;
    }

    public final String a(String str) {
        wm1 wm1Var = this.f637a;
        return wm1Var.m.containsKey(str) ? (String) wm1Var.m.get(str) : str;
    }

    public final String b(String str) {
        wm1 wm1Var = this.f637a;
        if (!wm1Var.m.containsValue(str)) {
            return str;
        }
        for (Map.Entry entry : wm1Var.m.entrySet()) {
            if (xk1.g(entry.getValue(), str)) {
                return (String) entry.getKey();
            }
        }
        return str;
    }
}
