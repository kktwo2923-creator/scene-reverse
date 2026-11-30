package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.ArraySet;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class vh0 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ gi0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vh0(gi0 gi0Var, int i) {
        super(0);
        this.d = i;
        this.e = gi0Var;
    }

    public final Set a() {
        int i = this.d;
        gi0 gi0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                Context context = gi0Var.f187a;
                xk1.A(context, "context");
                SharedPreferences sharedPreferences = context.getSharedPreferences("scene_actions_enter", 0);
                ArrayList h = new n1(context, 11).h();
                ArrayList arrayList = new ArrayList(sq.Y1(h, 10));
                Iterator it = h.iterator();
                while (it.hasNext()) {
                    h30 h30Var = (h30) it.next();
                    h30 h30Var2 = new h30();
                    h30Var2.b(h30Var.c);
                    h30Var2.a(h30Var.d);
                    arrayList.add(h30Var2);
                }
                Set<String> stringSet = sharedPreferences.getStringSet("scene:monitor_fps", null);
                if (stringSet == null) {
                    break;
                }
                break;
            default:
                Context context2 = gi0Var.f187a;
                xk1.A(context2, "context");
                SharedPreferences sharedPreferences2 = context2.getSharedPreferences("scene_actions_exit", 0);
                ArrayList h2 = new n1(context2, 11).h();
                ArrayList arrayList2 = new ArrayList(sq.Y1(h2, 10));
                Iterator it2 = h2.iterator();
                while (it2.hasNext()) {
                    h30 h30Var3 = (h30) it2.next();
                    h30 h30Var4 = new h30();
                    h30Var4.b(h30Var3.c);
                    h30Var4.a(h30Var3.d);
                    arrayList2.add(h30Var4);
                }
                Set<String> stringSet2 = sharedPreferences2.getStringSet("scene:monitor_fps", null);
                if (stringSet2 == null) {
                    break;
                }
                break;
        }
        return new ArraySet();
    }

    @Override // a.lr0
    public final Object b() {
        int i = this.d;
        gi0 gi0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                gi0Var.v.getClass();
                break;
            case 1:
                gi0Var.v.getClass();
                break;
        }
        return a();
    }
}
