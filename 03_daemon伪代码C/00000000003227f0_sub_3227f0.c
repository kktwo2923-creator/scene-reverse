// sub_3227f0 at 0x3227f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3227f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    while (true) {
        x3 = x0 + 0x30;
        x4 = *(void*)(x3);
        if (((x4 >> 63) & 1) != 0) {
            break;
        } else {
            x5 = *(uint64_t*)0x6e57d8;
            w6 = *(uint64_t*)0x6e55b0;
            if (((w6 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x27, [x3]");
                    if (x27 != x4) {
                        break;
                    } else {
                        __asm("stlxr w27, x5, [x3]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x6, eq");
            } else {
                x27 = x4;
                __asm("casal x27, x5, [x3]");
                __asm("cset x6, eq");
            }
            if (((w6 >> 0) & 1) != 0) break;
            continue;
        }
        break;
    }
    while (true) {
        x3 = x0 + 0x38;
        x4 = *(void*)(x3);
        if (((x4 >> 63) & 1) != 0) {
            break;
        } else {
            x5 = *(uint64_t*)0x6e57d8;
            w6 = *(uint64_t*)0x6e55b0;
            if (((w6 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x27, [x3]");
                    if (x27 != x4) {
                        break;
                    } else {
                        __asm("stlxr w27, x5, [x3]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x6, eq");
            } else {
                x27 = x4;
                __asm("casal x27, x5, [x3]");
                __asm("cset x6, eq");
            }
            if (((w6 >> 0) & 1) != 0) break;
            continue;
        }
        break;
    }
    x3 = *(uint64_t*)0x6e57d8;
    sub_32cc50(x0, w1, x2, x3);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

