// sub_316820 at 0x316820, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_316820()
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
    stack_20 = x30;
    stack_8 = x29;
    w3 = *(uint64_t*)0x6ec680;
    if (((w3 >> 0) & 1) == 0) {
        x3 = 1;
    } else {
        x3 += 0x61c;
        w3 = *(uint64_t*)0x6e561c;
        __asm("cset x3, ne");
    }
    if (((w3 >> 0) & 1) != 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w3 = *(uint64_t*)0x6e5600;
        if (w3 == 0) {
            if (x0 == 0) {
                x0 += 0x960;
                x0 = sub_320f30();
                x1 += 0x9c8;
                x1 = *(uint64_t*)0x6e69c8;
                __asm("cset x0, ls");
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                if (x0 != 1) {
                    if (x0 != 2) {
                        x0 = 1;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x1 += 0xba8;
                        w1 = *(uint64_t*)0x6bbba8;
                        x1 = x2 - x1;
                        __asm("cset x0, gt");
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                } else {
                    x2 += 0x960;
                    w2 = *(uint64_t*)0x6e6960;
                    if (((w2 >> 31) & 1) != 0) {
                        x0 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x2 += 0xbd0;
                        x2 = *(uint64_t*)0x6ebbd0;
                        if (x2 == 0) {
                            x1 = xzr;
                        } else {
                            x1 -= x2;
                            x2 = *(uint64_t*)0x697488;
                            __asm("cset x1, lt");
                        }
                        x0 = x1;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            }
        } else {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

