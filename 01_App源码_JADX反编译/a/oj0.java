package a;

/* loaded from: classes.dex */
public final class oj0 extends tx0 implements wr0 {
    public static final oj0 d = new oj0(1);

    @Override // a.wr0
    public final Object i(Object obj) {
        int intValue = ((Number) obj).intValue();
        if (intValue <= -50) {
            return "Auto";
        }
        return (intValue < 0 ? "" : "+") + intValue + "%";
    }
}
