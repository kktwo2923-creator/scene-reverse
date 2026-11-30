package a;

import com.omarea.ui.fw.FloatMonitorRender;

/* loaded from: classes.dex */
public final class si0 extends lz {
    public FloatMonitorRender f;
    public j41 g;
    public ad1 h;
    public cd1 i;
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ FloatMonitorRender l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si0(FloatMonitorRender floatMonitorRender, kz kzVar) {
        super(kzVar);
        this.l = floatMonitorRender;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        return FloatMonitorRender.c(this.l, this);
    }
}
