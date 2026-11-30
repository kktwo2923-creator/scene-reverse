package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.omarea.ui.charge.ChargeCurveView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class av extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ChargeCurveView h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Bitmap j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av(ChargeCurveView chargeCurveView, int i, Bitmap bitmap, kz kzVar) {
        super(2, kzVar);
        this.h = chargeCurveView;
        this.i = i;
        this.j = bitmap;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new av(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ChargeCurveView chargeCurveView = this.h;
            fv fvVar = chargeCurveView.c;
            int i2 = this.i;
            fvVar.n();
            ArrayList arrayList = new ArrayList();
            try {
                Cursor rawQuery = ((SQLiteDatabase) fvVar.d).rawQuery("select capacity, current, (current * voltage / 1000) as power, temperature, voltage, time from records where session = ?", new String[]{"" + i2});
                while (rawQuery.moveToNext()) {
                    arrayList.add(new dv(rawQuery));
                }
                rawQuery.close();
            } catch (Exception unused) {
            }
            Bitmap bitmap = this.j;
            Canvas canvas = new Canvas(bitmap);
            ql b = chargeCurveView.u ? ChargeCurveView.b(chargeCurveView, canvas, arrayList) : ChargeCurveView.a(chargeCurveView, canvas, arrayList);
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            zu zuVar = new zu(chargeCurveView, bitmap, b, null);
            this.g = 1;
            if (q30.L1(y01Var, zuVar, this) == m00Var) {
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
        return ((av) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
