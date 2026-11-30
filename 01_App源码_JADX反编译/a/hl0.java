package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hl0 implements sy {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f216a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hl0(int i, Object obj) {
        this.f216a = i;
        this.b = obj;
    }

    @Override // a.sy
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        switch (this.f216a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                b((il0) obj);
                break;
            default:
                b((il0) obj);
                break;
        }
    }

    public final void b(il0 il0Var) {
        switch (this.f216a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (il0Var == null) {
                    il0Var = new il0(-3);
                }
                ((sn) this.b).B(il0Var);
                return;
            default:
                synchronized (jl0.c) {
                    try {
                        sk1 sk1Var = jl0.d;
                        ArrayList arrayList = (ArrayList) sk1Var.getOrDefault((String) this.b, null);
                        if (arrayList == null) {
                            return;
                        }
                        sk1Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((sy) arrayList.get(i)).a(il0Var);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
