package a;

import com.omarea.model.PowerStatAVG;

/* loaded from: classes.dex */
public final class xi extends yi {

    /* renamed from: a, reason: collision with root package name */
    public final PowerStatAVG f713a;

    public xi(PowerStatAVG powerStatAVG) {
        xk1.A(powerStatAVG, "data");
        this.f713a = powerStatAVG;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xi) && xk1.g(this.f713a, ((xi) obj).f713a);
    }

    public final int hashCode() {
        return this.f713a.hashCode();
    }

    public final String toString() {
        return "Item(data=" + this.f713a + ")";
    }
}
