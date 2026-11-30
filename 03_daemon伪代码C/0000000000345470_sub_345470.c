// sub_345470 at 0x345470, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_345470()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    if (((w2 >> 0) & 1) == 0) {
label_345490:
        stack_38 = x0;
        stack_20 = x1;
        while (true) {
            x27 = *(void*)(x0);
            x4 = x0 + 0x190;
            w2 = *(void*)(x4);
            w3 = *(void*)(x0 + 0x194);
            x4 = x3 - x2;
            if (w4 < 0x100 /* unsigned */) {
                goto label_3454d4;
            } else {
                x0 = sub_345580();
                if (((w0 >> 0) & 1) == 0) {
                    x0 = stack_38;
                    x1 = stack_20;
                    continue;
                } else {
                    break;
                }
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        while (true) {
label_3454fc:
            x4 = *(void*)(x0 + 0x998);
            x5 = x0 + 0x998;
            x6 = x1;
            w7 = *(uint64_t*)0x6e65b0;
            if (((w7 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x27, [x5]");
                    if (x27 != x4) {
                        break;
                    } else {
                        __asm("stlxr w27, x1, [x5]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x7, eq");
            } else {
                x27 = x4;
                __asm("casal x27, x1, [x5]");
                __asm("cset x7, eq");
            }
        }
label_345544:
        if (x4 == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x1 = x4;
            goto label_345490;
        }
    }
label_3454d4:
    x2 = x0 + 0x198;
    x4 = x3 & 0xff;
    x0 += 0x194;
    x3 += 1;
    *(void*)(x2 + (x4 << 3)) = x1;
    *(void*)(x0) = w3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3454f8:
    x1 = x6;
    goto label_3454fc;
    if (((w7 >> 0) & 1) == 0) {
        goto label_3454f8;
    }
    goto label_345544;
}

