package a;

import android.util.LruCache;
import com.omarea.ui.fps.ThreadCPUView;
import java.util.List;

/* loaded from: classes.dex */
public final class yo1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ long h;
    public final /* synthetic */ int i;
    public final /* synthetic */ String j;
    public final /* synthetic */ ThreadCPUView k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo1(long j, int i, String str, ThreadCPUView threadCPUView, kz kzVar) {
        super(2, kzVar);
        this.h = j;
        this.i = i;
        this.j = str;
        this.k = threadCPUView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new yo1(this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            StringBuilder sb = new StringBuilder();
            long j = this.h;
            sb.append(j);
            sb.append(",");
            int i2 = this.i;
            sb.append(i2);
            sb.append(",");
            String str = this.j;
            sb.append(str);
            String sb2 = sb.toString();
            LruCache lruCache = ThreadCPUView.t;
            List list = (List) lruCache.get(sb2);
            if (list == null) {
                h81 h81Var = this.k.c;
                if (h81Var == null) {
                    xk1.C1("storage");
                    throw null;
                }
                list = h81Var.j(i2, j, str);
                lruCache.put(sb2, list);
            }
            List list2 = list;
            j40 j40Var = za0.f763a;
            xo1 xo1Var = new xo1(this.k, this.h, this.i, this.j, list2, null);
            this.g = 1;
            if (q30.L1(j40Var, xo1Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((yo1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
