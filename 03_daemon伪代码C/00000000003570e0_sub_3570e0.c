// sub_3570e0 at 0x3570e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3570e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3571b0:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_35713c:
    x5 = *(void*)(x5 + (x4 << 3));
    x4 -= 1;
    sub_357a60(x5, x1, x2, x3, x4);
    x2 = stack_48;
    x1 = stack_40;
    x0 = xzr;
    while (true) {
        if (x2 <= x0) {
            goto label_357198;
        } else {
            x3 = *(void*)(x1 + (x0 << 3));
            if (x3 != 0) {
                x0 += 1;
                continue;
            } else {
                break;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_40 = x1;
    x4 = *(uint64_t*)0x6b9b98;
    if (x4 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = *(uint64_t*)0x6a69f8;
        if (x4 == 0) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x4 = *(void*)(x0);
            w4 = *(void*)(x4 + 0x28);
            if (w4 != 4) {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x4 = *(void*)(x0 + 0x50);
                if (((x4 >> 63) & 1) != 0) {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x5 = *(void*)(x0 + 0x48);
                    x5 = *(void*)(x5 + 0x148)[0]; x6 = *(void*)(x5 + 0x148)[1];
                    if (x6 <= x4 /* unsigned */) {
                        sub_36bea0();
                        goto label_3571b0;
                    } else {
                        goto label_35713c;
                    }
                }
            }
        }
    }
label_357198:
    x0 = x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

