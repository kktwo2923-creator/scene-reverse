// sub_344790 at 0x344790, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_344790()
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
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 0x30);
    if (x2 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x28 + 0x30);
        if (x2 == x3) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 = *(void*)(x2 + 0xb8);
            if (x3 == 0) {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x4 = *(void*)(x2);
                if (x4 == x3) {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x4 = x3 + 0x90;
                    w4 = *(void*)(x4);
                    x4 &= -0x1001;
                    if (w4 == 3) {
                        x0 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x4 = 1;
                        *(void*)(x3 + 0xb1) = w4;
                        x5 = -0x522;
                        *(void*)(x3 + 16) = x5;
                        x3 = *(uint64_t*)0x6e60ec;
                        if (w3 == 0) {
                            x27 = x0 + 0x3000;
                            *(void*)(x27 + 0x5d0) = w4;
                            x3 = x2 + 0x394;
                            w5 = *(uint64_t*)0x6e55b0;
                            if (((w5 >> 0) & 1) == 0) {
                                x5 = 1;
                                while (true) {
                                    __asm("ldaxr w27, [x3]");
                                    if (w27 != wzr) {
                                        break;
                                    } else {
                                        __asm("stlxr w27, w5, [x3]");
                                        if (x27 == 0) break;
                                        continue;
                                    }
                                    break;
                                }
                                __asm("cset x6, eq");
                            } else {
                                x5 = 1;
                                w27 = wzr;
                                __asm("casal w27, w5, [x3]");
                                __asm("cset x6, eq");
                            }
                            if (((w6 >> 0) & 1) != 0) {
                                sub_332c00(x2, 0x17);
                                x4 = 1;
                            }
                        }
                        x0 = x4;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            }
        }
    }
}

