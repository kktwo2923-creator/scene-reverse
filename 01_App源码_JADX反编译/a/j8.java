package a;

import androidx.recyclerview.widget.GridLayoutManager;
import com.omarea.vtools.activities.ActivityFiles;

/* loaded from: classes.dex */
public final class j8 extends ut0 {
    public final /* synthetic */ ActivityFiles c;
    public final /* synthetic */ GridLayoutManager d;

    public j8(ActivityFiles activityFiles, GridLayoutManager gridLayoutManager) {
        this.c = activityFiles;
        this.d = gridLayoutManager;
    }

    @Override // a.ut0
    public final int c(int i) {
        ex0[] ex0VarArr = ActivityFiles.C;
        al v = this.c.v();
        if (v == null || v.e(i) != 0) {
            return 1;
        }
        return this.d.H;
    }
}
