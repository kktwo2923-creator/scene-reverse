// sub_326240 at 0x326240, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_326240()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    w3 = *(void*)(x26 + 8);
    stack_2f = w3;
    x2 = *(void*)(x2 + 0xb8);
    stack_40 = x2;
    x0 = xzr;
    while (true) {
        if (x0 >= 0x40) {
            break;
        } else {
            if (((w3 >> 0) & 1) == 0) {
label_3262c0:
                x1 = *(uint64_t*)0x6bc938;
                if (x1 != 0) {
                    stack_38 = x0;
                    x0 += 0x938;
                    sub_328700(x0, x1);
                    x0 += 0xd60;
                    sub_3281b0(x0, stack_30, 2);
                    x2 = stack_38;
                    x0 = x2 + 1;
                    x2 = stack_40;
                    w3 = stack_2f;
                    continue;
                } else {
                    break;
                }
                break;
            } else {
                w4 = *(void*)(x2 + 0xb1);
                if (((w4 >> 0) & 1) != 0) {
                    break;
                } else {
                    goto label_3262c0;
                }
                break;
            }
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

