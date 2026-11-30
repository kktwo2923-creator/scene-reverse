package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityAppConfig2;
import com.omarea.vtools.activities.ActivityAppXposedConfig;
import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class y3 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f734a;
    public final /* synthetic */ as0 b;

    public /* synthetic */ y3(c4 c4Var, int i) {
        this.f734a = i;
        this.b = c4Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f734a;
        as0 as0Var = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityAppConfig2.s;
                xk1.A(as0Var, "$tmp0");
                break;
            default:
                ex0[] ex0VarArr2 = ActivityAppXposedConfig.o;
                xk1.A(as0Var, "$tmp0");
                break;
        }
        return ((Number) as0Var.g(obj, obj2)).intValue();
    }
}
