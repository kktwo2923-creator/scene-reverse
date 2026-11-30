// sub_5ca3d0 at 0x5ca3d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca3d0(int64_t x0, int64_t x1)
{
    stack_20[0] = x22; stack_20[1] = x21;
    stack_30[0] = x20; stack_30[1] = x19;
    x20 = x1;
    x19 = x0;
    x0 = sub_5cb300("ternal/runtime/atomic.(*Uint64).Load", 1);
    if (x0 == 0) {
        sub_5ca2fc(".internal/runtime/maps.Map");
        sub_5ca2fc("ernal/godebugs.Info", w0);
        return sub_5cb5b0(); /* tail call */
    } else {
        x21 = x0;
        x0 = sub_5cb310(x0, "yteorder.LEUint64");
        x22 = x0;
        sub_5cb350(x21);
        if (x22 == 0) {
label_5ca43c:
            x0 = sub_5cb590(x29 - 4, xzr);
            if (w0 != 0) {
                sub_5ca2fc("ernal/godebugs.Info", w0);
                return sub_5cb5b0(); /* tail call */
            } else {
                x21 = 0x23581321345589;
                sub_5cb5a0(var_4, 0x23581321345589);
                x8 = xzr;
                while (true) {
                    x9 = *(void*)(x20 + x8);
                    if (x9 == x21) {
                        break;
                    } else {
                        x8 += 8;
                        if (x8 != 0xc00) {
                            continue;
                        } else {
                            goto label_5ca490;
                        }
                        break;
                    }
                    break;
                }
label_5ca49c:
                *(void*)(x19) = x8;
                sub_5cb5a0(var_4, xzr);
                x20 = stack_30[0]; x19 = stack_30[1];
                x22 = stack_20[0]; x21 = stack_20[1];
                return x0;
            }
        } else {
            x1 = *(void*)(x19);
            if (x1 == 16) {
                x20 = stack_30[0]; x19 = stack_30[1];
                x22 = stack_20[0]; x21 = stack_20[1];
                return x0;
            } else {
                sub_5ca2fc("nal/chacha8rand.State", x1, 16);
                goto label_5ca43c;
            }
        }
    }
label_5ca490:
    sub_5ca2fc("al/stringslite.Clone");
    goto label_5ca49c;
}

