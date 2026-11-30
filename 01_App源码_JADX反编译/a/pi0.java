package a;

import com.omarea.ui.fw.FloatMonitorRender;

/* loaded from: classes.dex */
public final class pi0 extends lz {
    public FloatMonitorRender f;
    public long g;
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ FloatMonitorRender j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi0(FloatMonitorRender floatMonitorRender, kz kzVar) {
        super(kzVar);
        this.j = floatMonitorRender;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        ex0[] ex0VarArr = FloatMonitorRender.T;
        return this.j.k(this);
    }
}
