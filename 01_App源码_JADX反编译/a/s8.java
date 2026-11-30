package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFiles;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class s8 extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ List h;
    public final /* synthetic */ ActivityFiles i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(v80 v80Var, List list, ActivityFiles activityFiles, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = list;
        this.i = activityFiles;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new s8(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        List<String> list = this.h;
        boolean z = !list.isEmpty();
        ActivityFiles activityFiles = this.i;
        if (z) {
            int i = w80.f674a;
            String string = activityFiles.getString(R.string.fs_delete_failed);
            xk1.z(string, "getString(R.string.fs_delete_failed)");
            ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
            for (String str : list) {
                String substring = str.substring(am1.n2(str, "/", 6) + 1);
                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                arrayList.add(substring);
            }
            nv1.G(activityFiles, string, ww.B2(arrayList, "\n", null, null, null, 62), new e8(activityFiles, 3));
        } else {
            ActivityFiles.q(activityFiles);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        s8 s8Var = (s8) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        s8Var.e(ur1Var);
        return ur1Var;
    }
}
