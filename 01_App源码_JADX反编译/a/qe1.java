package a;

/* loaded from: classes.dex */
public abstract class qe1 extends nr {
    public qe1(kz kzVar) {
        super(kzVar);
        if (kzVar != null && kzVar.h() != sd0.c) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // a.kz
    public final c00 h() {
        return sd0.c;
    }
}
