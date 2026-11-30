// sub_31bf40 at 0x31bf40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31bf40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x1 = *(uint64_t*)0x6bbb50;
    if (x1 == 0) {
        w1 = *(uint64_t*)0x6e55b0;
        if (((w1 >> 0) & 1) == 0) {
            x1 += 0xa18;
            while (true) {
                __asm("ldaxr x2, [x1]");
                x2 += x0;
                __asm("stlxr w27, x2, [x1]");
                if (x27 == 0) break;
            }
        } else {
            x1 += 0xa18;
            __asm("ldaddal x0, x2, [x1]");
            x2 += x0;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        __asm("scvtf d0, x0");
        x1 += 0xa60;
        x1 = *(uint64_t*)0x6e6a60;
        __asm("fmov d1, x1");
        __asm("fmul d0, d0, d1");
        __asm("fcvtzs x1, d0");
        x0 += 0xb48;
        sub_30b8d0(x0, x1);
        x0 = stack_28;
        while (true) {
            x3 = *(uint64_t*)0x6bcb50;
            if (x3 == 0) {
                break;
            } else {
                if (x0 <= 0) {
                    break;
                } else {
                    if (x3 != 0) {
                        x4 = *(void*)(x3 + 0xa0);
                        *(uint64_t*)0x6bcb50 = x4;
                        if (x4 == 0) {
                            *(uint64_t*)0x6bcb58 = xzr;
                        }
                        x4 = *(uint64_t*)0x6bcb60;
                        x4 -= 1;
                        *(uint64_t*)0x6bcb60 = w4;
                    }
                    x4 = *(void*)(x3 + 0x1b8);
                    x4 = x0 + x4;
                    if (((x4 >> 63) & 1) == 0) {
                        *(void*)(x3 + 0x1b8) = xzr;
                        sub_338b90(x3, xzr, xzr, x3, x4);
                        x0 = stack_30;
                        continue;
                    } else {
                        goto label_31c064;
                    }
                    break;
                }
                break;
            }
            break;
        }
label_31c0c0:
        if (x0 > 0) {
            __asm("scvtf d0, x0");
            x1 += 0xa58;
            x1 = *(uint64_t*)0x6e7a58;
            __asm("fmov d1, x1");
            __asm("fmul d0, d0, d1");
            __asm("fcvtzs x1, d0");
            w2 = *(uint64_t*)0x6e65b0;
            if (((w2 >> 0) & 1) == 0) {
                x2 += 0xa18;
                while (true) {
                    __asm("ldaxr x3, [x2]");
                    x3 += x1;
                    __asm("stlxr w27, x3, [x2]");
                    if (x27 == 0) break;
                }
            } else {
                x2 += 0xa18;
                __asm("ldaddal x1, x3, [x2]");
                x3 += x1;
            }
        }
        x0 += 0xb48;
        sub_30bda0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_31c064:
    *(void*)(x3 + 0x1b8) = x4;
    *(void*)(x3 + 0xa0) = xzr;
    x1 = *(uint64_t*)0x6bcb58;
    if (x1 == 0) {
        x1 = x3;
        *(uint64_t*)0x6bcb50 = x3;
        x2 = x1;
    } else {
        x2 = x3;
        *(void*)(x1 + 0xa0) = x3;
    }
    *(uint64_t*)0x6bcb58 = x2;
    x1 = *(uint64_t*)0x6bcb60;
    x1 += 1;
    *(uint64_t*)0x6bcb60 = w1;
    x0 = xzr;
    goto label_31c0c0;
}

