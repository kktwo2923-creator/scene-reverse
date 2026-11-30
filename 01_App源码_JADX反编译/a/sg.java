package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final class sg implements n90 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f544a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sg(int i, Object obj) {
        this.f544a = i;
        this.b = obj;
    }

    public final Object a(String str, kz kzVar, boolean z) {
        ur1 ur1Var = ur1.f627a;
        m00 m00Var = m00.c;
        int i = this.f544a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (str == null) {
                    fq fqVar = Scene.e;
                    nv1.E().edit().remove("user_name").apply();
                } else {
                    fq fqVar2 = Scene.e;
                    nv1.E().edit().putString("user_name", str).apply();
                }
                j40 j40Var = za0.f763a;
                Object L1 = q30.L1(a11.f10a, new rg((ActivityStartSplash) obj, null, z), kzVar);
                return L1 == m00Var ? L1 : ur1Var;
            case 1:
                if (str == null) {
                    fq fqVar3 = Scene.e;
                    nv1.E().edit().remove("user_name").apply();
                } else {
                    fq fqVar4 = Scene.e;
                    nv1.E().edit().putString("user_name", str).apply();
                }
                j40 j40Var2 = za0.f763a;
                Object L12 = q30.L1(a11.f10a, new b70((c70) obj, null), kzVar);
                return L12 == m00Var ? L12 : ur1Var;
            default:
                if (str == null) {
                    fq fqVar5 = Scene.e;
                    nv1.E().edit().remove("user_name").apply();
                } else {
                    fq fqVar6 = Scene.e;
                    nv1.E().edit().putString("user_name", str).apply();
                }
                j40 j40Var3 = za0.f763a;
                Object L13 = q30.L1(a11.f10a, new nq0((zq0) obj, null), kzVar);
                return L13 == m00Var ? L13 : ur1Var;
        }
    }
}
