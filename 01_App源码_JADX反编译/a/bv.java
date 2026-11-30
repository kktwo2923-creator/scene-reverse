package a;

import android.database.sqlite.SQLiteDatabase;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFiles;
import java.util.Timer;

/* loaded from: classes.dex */
public final /* synthetic */ class bv extends ks0 implements lr0 {
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(int i, Object obj) {
        super(0, obj, cv.class, "saveLog", "saveLog()V");
        this.k = i;
        if (i == 1) {
            super(0, obj, a91.class, "saveLog", "saveLog()V");
        } else if (i != 2) {
        } else {
            super(0, obj, ActivityFiles.class, "refresh", "refresh()V");
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        ur1 ur1Var = ur1.f627a;
        switch (this.k) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                j();
                break;
            case 1:
                j();
                break;
            default:
                j();
                break;
        }
        return ur1Var;
    }

    public final void j() {
        int i = this.k;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                cv cvVar = (cv) obj;
                cvVar.getClass();
                ym1 ym1Var = jt0.c;
                cvVar.d = Long.valueOf(jt0.g(5000L));
                if (jt0.i != 2) {
                    ql qlVar = cvVar.f;
                    Timer timer = (Timer) qlVar.f;
                    if (timer != null) {
                        timer.cancel();
                    }
                    qlVar.f = null;
                    break;
                } else if (Math.abs(jt0.h) > 100) {
                    int i2 = cv.h;
                    long j = jt0.h;
                    double f = jt0.f();
                    int i3 = jt0.f;
                    double d = jt0.f292a;
                    fv fvVar = cvVar.c;
                    fvVar.n();
                    try {
                        ((SQLiteDatabase) fvVar.d).execSQL("insert into records(time, session, current, voltage, capacity, temperature) values (?, ?, ?, ?, ?, ?)", new Object[]{Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i2), Long.valueOf(j), Double.valueOf(f), Integer.valueOf(i3), Double.valueOf(d)});
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 1:
                nv1 nv1Var = a91.i;
                ((a91) obj).b();
                break;
            default:
                ActivityFiles.q((ActivityFiles) obj);
                break;
        }
    }
}
