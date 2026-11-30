package a;

/* loaded from: classes.dex */
public final class g91 extends tx0 implements wr0 {
    public final /* synthetic */ Long d;
    public final /* synthetic */ double e;
    public final /* synthetic */ float f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(Long l, double d, float f) {
        super(1);
        this.d = l;
        this.e = d;
        this.f = f;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        return Float.valueOf(((float) (((((Number) obj).longValue() - this.d.longValue()) / 60000.0f) * this.e)) + this.f);
    }
}
